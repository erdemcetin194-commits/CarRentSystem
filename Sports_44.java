public class Sports_44 extends Car_44{
    private int HP;

    public Sports_44(int plateNumber, int numberOfTires, boolean remotable, int HP) {
        super(plateNumber, numberOfTires, remotable);
        this.HP = HP;
    }

    public int getHP() {
        return HP;
    }
}
