public class TransportTruck_44 extends Truck_44 {
    private boolean goesAbroad;

    public TransportTruck_44(int plateNumber, int numberOfTires, boolean remotable, double loadingCapacity, boolean goesAbroad) {
        super(plateNumber, numberOfTires, remotable, loadingCapacity);
        this.goesAbroad = goesAbroad;
    }

    public boolean isGoesAbroad() {
        return goesAbroad;
    }

    public void setGoesAbroad(boolean goesAbroad) {
        this.goesAbroad = goesAbroad;
    }


    @Override
    public String toString() {
        return "TransportTruck - ID: " + getId() + ", Plate: " + getPlateNumber() +
               ", Capacity: " + getLoadingCapacity() + " kg, Goes Abroad: " + goesAbroad;
    }
}
