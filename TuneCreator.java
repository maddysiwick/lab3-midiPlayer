
/**
 * Write a description of class TuneCreator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
//46
public class TuneCreator
{
    // instance variables - replace the example below with your own
    private MidiPlayer player;
    /**
     * Constructor for objects of class TuneCreator
     */
    public TuneCreator()
    {
        player = new MidiPlayer(); //47
    }
    //this method is empty for now
    //48
    public void CreateAndPlay(){
        
        SimpleTune tune = new SimpleTune();
        tune.addNote("A",4);
        tune.addNote("B",4);
        tune.addNote("C",6);
        tune.setInstrument(4); //50
        player.playTune(tune); //49
    }
    
    
}
