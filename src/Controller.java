import java.time.LocalDate;
import java.util.ArrayList;

public class Controller {
    public static Type parseType(String str){
        switch (str.toLowerCase()){
            case "adventure" : return Type.ADVENTURE;
            case "sandbox" : return Type.SANDBOX;
            case "gbs" : return Type.GBS;
            case "sensei" : return Type.SENSEI;
            default : throw new IllegalArgumentException("Unknown type: " + str);
        }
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
    public static void quickDate(int low, int high, ArrayList<Game> arr){
        if(low < high){
            int pivotLocation = partition(low, high, arr);
            quickDate(low, pivotLocation + 1, arr);
            quickDate(pivotLocation - 1, high, arr);
        }
    }
    public static int partition(int low, int high, ArrayList<Game> arr){
        int middleIndex = (high + low) /  2;
        Game pivot = arr.get(middleIndex);
        LocalDate pivotDate = pivot.getReleaseDate();
        Game hold = pivot;


        int left = low + 1;
        int right = high;

        arr.set(middleIndex, arr.get(low));
        arr.set(low, pivot);

        while(left < right){
            LocalDate leftDate = arr.get(left).getReleaseDate();
            LocalDate rightDate = arr.get(right).getReleaseDate();
            if(leftDate.isAfter(pivotDate) || leftDate.isEqual(pivotDate)){
                left++;
            }
            if(rightDate.isBefore(pivotDate) || rightDate.isEqual(pivotDate)){
                right--;
            }
            if(leftDate.isBefore(pivotDate) && rightDate.isAfter(pivotDate)){
                hold = arr.get(left);
                arr.set(left, arr.get(right));
                arr.set(right, hold);
                left++;
                right--;
            }
        }
        hold = arr.get(right);
        arr.set(right, pivot);
        arr.set(low, hold);
        return right;

    }
    public static void insertionSortBelt(ArrayList<Game> arr){
        int i = 0;
        Game hold;
        for(i = 0; i < arr.size(); i++){
            int j = i + 1;
            while(arr.get(j).getBeltColor().getBeltNum() > arr.get(j - 1).getBeltColor().getBeltNum() && j >= 1){
                hold = arr.get(j);
                arr.set(j, arr.get(j - 1));
                arr.set(j - 1, hold);
                j--;
            }
        }
    }
}
