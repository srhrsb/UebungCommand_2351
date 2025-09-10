import java.util.ArrayList;

//Todo: 1. Jedes Command in der liste speichern
public class Invoker {
    private ArrayList<Command> commandList;
    public Invoker(){
        commandList = new ArrayList<>();
    }
    public void invoke( Command cmd ){
        commandList.add(cmd);
        cmd.execute();
    }

    public void replay(){

        //ToDo: 1. Liste mit Commands durchlaufen
        //      2. jedes Conmand erneut aufrufen

        for( Command command : commandList){
            command.execute();
        }

    }

    /**
     *  n mal alle Command aus der Liste wiederholen
     * @param n anzahl der Wiederholungen
     */
    public void replayNTimes( int n ){

        if(n < 1)
            throw new IllegalArgumentException();

        for(int i = 0; i < n; i++) {

            for (Command command : commandList) {
                command.execute();
            }
        }
    }

    public void replayReverse(){
        //Todo: commandList rückwärts durchlaufen
        //und die Commands ausführen

        for(int i = commandList.size()-2; i >=0; i--){
            commandList.get(i).execute();
        }
    }
}