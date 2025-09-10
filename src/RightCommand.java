public class RightCommand implements Command{

    private Car car;

    public RightCommand(Car car ){
        this.car = car;
    }

    public void execute(){
        car.right();
    }
}
