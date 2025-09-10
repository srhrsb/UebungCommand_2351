public class BackCommand implements Command{

    private Car car;

    public BackCommand( Car car ){
        this.car = car;
    }

   public void execute(){
        car.back();
   }
}
