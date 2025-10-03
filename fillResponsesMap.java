import java.util.HashMap;
/**
 * Write a description of class fillResponsesMap here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class fillResponsesMap
{
    // instance variables - replace the example below with your own
    public HashMap<String,String> fillres;

    /**
     * Constructor for objects of class fillResponsesMap
     */
    public fillResponsesMap()
    {
        fillres = new HashMap<>();
        fillres.put("crash", "1");
        fillres.put("bug","2");
        fillres.put("slow","3");
        fillres.put("broken","4");
        fillres.put("glitch","5");
    }

    
}
