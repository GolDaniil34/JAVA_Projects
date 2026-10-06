public enum BankType {
    NEO("НеоКредит Банк (величина комиссии банка: 0.01 от суммы)"),
    AUM("Арум Финтех (величина комиссии банка: 0.02 от суммы)"),
    VTA("Вектор Альянс Банк (величина комиссии банка: 0.00 — без комиссии)");

    private final String description;

    BankType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
