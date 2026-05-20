public class StationWagon_44 extends Car_44{
    private double loadingCapacity;

    public StationWagon_44(int plateNumber, int numberOfTires, boolean remotable, double loadingCapacity) {
        super(plateNumber, numberOfTires, remotable);
        this.loadingCapacity = loadingCapacity;
    }

  
    public double getloadingCapacity() {
        return loadingCapacity;
    }
}
