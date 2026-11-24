import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

public final class Validator {
    public static ValidationResult validate(Object object) {
        if (object == null) {
            throw new NullPointerException("Object is null");
        }

        List<ValidationError> errors = new ArrayList<>();
        Class<?> currentClass = object.getClass();
        while (currentClass != Object.class) {
            Field[] fields = currentClass.getDeclaredFields();
            for (Field field : fields) {
                if (field.isSynthetic() || Modifier.isStatic(field.getModifiers())) {
                    continue;
                }

                if (!field.trySetAccessible()) {
                    throw new ValidationConfigurationException("Cannot access field " + field.getName() + " in class " + currentClass.getName());
                }

                try {
                    Object value = field.get(object);

                    if (field.isAnnotationPresent(NotNull.class)) {
                        if (value == null) {
                            errors.add(new ValidationError(field.getName(), "NotNull", field.getAnnotation(NotNull.class).message()));
                        }
                    }

                    if (field.isAnnotationPresent(Size.class)) {
                        if (CharSequence.class.isAssignableFrom(field.getType())) {
                            Size size = field.getAnnotation(Size.class);
                            int min = size.min();
                            int max = size.max();
                            if (min > max || min < 0) {
                                throw new ValidationConfigurationException("Invalid @Size configuration: min must be >= 0 and <= max");
                            }
                            if (value != null) {
                                CharSequence sequence = (CharSequence) value;
                                if (sequence.length() < min || sequence.length() > max) {
                                    errors.add(new ValidationError(field.getName(), "Size", size.message()));
                                }
                            }
                        } else {
                            throw new ValidationConfigurationException("Field " + field.getName() + " in class " + currentClass.getName() + " must implement CharSequence");
                        }
                    }

                    if (field.isAnnotationPresent(Range.class)) {
                        Class<?> type = field.getType();
                        if (type == byte.class
                                || type == short.class
                                || type == int.class
                                || type == long.class
                                || type == float.class
                                || type == double.class
                                || Number.class.isAssignableFrom(type)) {
                            Range range = field.getAnnotation(Range.class);
                            double min = range.min();
                            double max = range.max();
                            if (min > max || Double.isNaN(min) || Double.isNaN(max) || Double.isInfinite(min) || Double.isInfinite(max)) {
                                throw new ValidationConfigurationException("Invalid @Range configuration: bounds must be finite and min <= max");
                            }
                            if (value != null) {
                                Number number = (Number) value;
                                double doubleNumber = number.doubleValue();
                                if (Double.isNaN(doubleNumber) || doubleNumber < min || doubleNumber > max) {
                                    errors.add(new ValidationError(field.getName(), "Range", range.message()));
                                }
                            }
                        } else {
                            throw new ValidationConfigurationException("Field " + field.getName() + " in class " + currentClass.getName() + " must have a numeric type");
                        }
                    }

                    if (field.isAnnotationPresent(Email.class)) {
                        if (CharSequence.class.isAssignableFrom(field.getType())) {
                            if (value != null) {
                                boolean invalidEmail = false;
                                CharSequence sequence = (CharSequence) value;
                                String email = sequence.toString();
                                int atIndex = email.indexOf('@');
                                if (email.isBlank()) {
                                    invalidEmail = true;
                                }
                                if (atIndex == -1 || atIndex == 0 || atIndex == email.length() - 1) {
                                    invalidEmail = true;
                                }
                                if (atIndex != -1 && email.indexOf('.', atIndex) == -1) {
                                    invalidEmail = true;
                                }
                                if (email.contains(" ")) {
                                    invalidEmail = true;
                                }
                                if (invalidEmail) {
                                    errors.add(new ValidationError(field.getName(), "Email", field.getAnnotation(Email.class).message()));
                                }
                            }
                        } else {
                            throw new ValidationConfigurationException("Field " + field.getName() + " in class " + currentClass.getName() + " must implement CharSequence");
                        }
                    }

                } catch (IllegalAccessException e) {
                    throw new ValidationConfigurationException("Cannot access field " + field.getName() + " in class " + currentClass.getName(), e);
                }
            }
            currentClass = currentClass.getSuperclass();
        }

        return new ValidationResult(errors);
    }
}
