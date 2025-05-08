package ch.zhaw.it.pm2.omnicinema.model;

public enum Location {
    BERN,
    BUELACH,
    WETZIKON,
    WINTERTHUR,
    ZURICH;

    @Override
    public String toString() {
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}
