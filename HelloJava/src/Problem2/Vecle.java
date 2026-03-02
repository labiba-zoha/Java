package Problem2;

public abstract class Vecle {
    private  int VehicleId;

    public int getVehicleId() {
        return VehicleId;
    }

    public void setVehicleId(int vehicleId) {
        VehicleId = vehicleId;
    }
    public abstract  int FindToTalPass();

    public Vecle(int vehicleId) {
        VehicleId = vehicleId;
    }
}
