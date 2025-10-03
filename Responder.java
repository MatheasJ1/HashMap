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
    public HashMap<String, String> fillres; //declare the hash
    /**
     * Construct a Responder - nothing to do
     */
    public Responder() //constructor
    {
    }

    /**
     * Generate a response.
     * @return   A string that should be displayed as the response
     */
    public String generateResponse(String word)
    { // if the reponse = word it'll fetch the answer that matches it. if not it'll generate answer.
        if( fillres.equals(word)){
            return fillres.get(word);
        } else {
            return pickDefaultResponse();
        }
    }

    public String pickDefaultResponse(){ //generated answer when no other answer is given.
        
        return "I don't think I understand, Can you re-explain";
    }
}

