import java.util.ArrayList;

public class Controller {
    public static Type parseType(String str){

    }
    public static Belt parseBelt(String str){
        switch (str.toLowerCase()){
            case "white": return Belt.WHITE;
            case "yellow" : return Belt.YELLOW;
            case "orange" : return Belt.ORANGE;
            case "green" : return Belt.GREEN;
            case "blue" : return Belt.BLUE;
            case "purple" : return Belt.PURPLE;
            case "brown" : return Belt.BROWN;
            case "red" : return Belt.RED;
            case "black" : return Belt.BLACK;
            case "gbs" : return Belt.GBS;
            default : throw new IllegalArgumentException("Unknown belt: " + str);
        }
    }
    public static boolean twoPlayerStringReader(String str){
        String strCmp = str.toLowerCase();
        if(strCmp.equals("true")){
            return true;
        }
        else if(strCmp.equals("false")){
            return false;
        }
        else{
            throw new IllegalArgumentException("String " + str + "Is neither true nor false");
        }
    }

    public static ArrayList<Tag> createTags(String str){


    }
}
