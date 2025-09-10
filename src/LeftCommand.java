public class LeftCommand implements Command{

    private Car car;

    public LeftCommand( Car car ){
        this.car = car;
    }

    public void execute(){
        car.left();
    }
}
