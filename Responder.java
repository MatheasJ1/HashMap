import java.util.HashMap;
/**
 * The responder class represents a response generator object.
 * It is used to generate an automatic response to an input string.
 * 
 * @author  Michael Kölling and David J. Barnes
 * @version 7.0
 */
public class Responder
{
    public HashMap<String, String> fillres;
    /**
     * Construct a Responder - nothing to do
     */
    public Responder()
    {
    }

    /**
     * Generate a response.
     * @return   A string that should be displayed as the response
     */
    public String generateResponse(String word)
    {
        if( fillres.equals(word)){
            return fillres.get(word);
        } else {
            return pickDefaultResponse();
        }
    }

    public String pickDefaultResponse(){
        
        return "I don't think I understand, Can you re-explain";
    }
}

