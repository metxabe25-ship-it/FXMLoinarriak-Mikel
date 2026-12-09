package eus.liburutegia;

public enum Pantaila {
    // Pantaila artean aldatzeko aldagaiak
    BILAKETA("bilaketa.fxml"),
    FORMULARIOA("liburu-form.fxml");

    private final String fxml;

    Pantaila(String fxml) {
        this.fxml = fxml;
    }

    public String getFxml() {
        return fxml;
    }

}
