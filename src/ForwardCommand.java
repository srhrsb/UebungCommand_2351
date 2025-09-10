public class ForwardCommand implements Command{

    private Car car;

    public ForwardCommand(Car car ){
        this.car = car;
    }

    public void execute(){
        car.forward();
    }
}
