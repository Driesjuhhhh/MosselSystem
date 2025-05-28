package be.pxl.research.domain;

public enum Status {
    WAITING("Wachtend"),
    PREPARING("Verstuurd naar keuken"),
    DONE("Klaar");

    private final String beschrijving;

    Status(String beschrijving) {
        this.beschrijving = beschrijving;
    }

    public String getBeschrijving() {
        return beschrijving;
    }

    public static Status fromBeschrijving(String beschrijving) {
        for (Status status : Status.values()) {
            if (status.getBeschrijving().equalsIgnoreCase(beschrijving)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Ongeldige statusbeschrijving: " + beschrijving);
    }
}

