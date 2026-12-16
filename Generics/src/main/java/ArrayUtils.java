public class ArrayUtils {
    public static <T> int findFirst(T[] array, T element) {
        int index = -1;
        if (array == null) {
            return index;
        } else if (element == null) {
            for (int i = 0; i < array.length; i++) {
                if(array[i] == null) {
                    index = i;
                    break;
                }
            }
        } else {
            for (int i = 0; i < array.length; i++) {
                if(element.equals(array[i])) {
                    index = i;
                    break;
                }
            }
        }
        return index;
    }

    public static void main(String[] args) {
        final String[] names1 = {"Alice", "Bob", "Charlie", "", null};
        final String[] names2 = null;
        final int index1 = ArrayUtils.findFirst(names1, "Bob");
        System.out.println(index1);
        final int index2 = ArrayUtils.findFirst(names1, "");
        System.out.println(index2);
        final int index3 = ArrayUtils.findFirst(names1, null);
        System.out.println(index3);
        final int index4 = ArrayUtils.findFirst(names1, "Petya");
        System.out.println(index4);
        final int index5 = ArrayUtils.findFirst(names2, "Bob");
        System.out.println(index5);
    }
}
