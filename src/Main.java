public class Main {

    public static void main(String[] args) {

        Car carController = new Car();
        Command left = new LeftCommand( carController );
        Command right = new RightCommand( carController );
        Command forward = new ForwardCommand(carController );
        Command back = new BackCommand( carController );

        //Aufgabe: 1. Invoker erzeugen
        //2. Invoker nutzen und die verschiedenen
        //   Commands aufrufen

         Invoker invoker = new Invoker();

         invoker.invoke( left );
         invoker.invoke( right );
         invoker.invoke( right );
         invoker.invoke( forward );
         invoker.invoke( back );

         invoker.replayReverse();

         //invoker.replayNTimes( 10 );

    }
}