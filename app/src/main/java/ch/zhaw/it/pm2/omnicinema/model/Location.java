package ch.zhaw.it.pm2.omnicinema.model;

public enum Location {
    BERN,
    BUELACH,
    WETZIKON,
    WINTERTHUR,
    ZURICH;

    @Override
    public String toString() {
        String lowercase = name().toLowerCase();
        return Character.toUpperCase(lowercase.charAt(0)) + lowercase.substring(1);
    }
}
