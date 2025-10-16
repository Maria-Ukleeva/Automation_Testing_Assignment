package utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static utils.Constants.AMOUNT_OF_ITEMS;

public class TestUtils {
    public static List<String> getRandomItems(List<String> availableItems){
        Random random = new Random();
        int[] number = random.ints( 0, availableItems.size()-1).distinct().limit(AMOUNT_OF_ITEMS).toArray();
        List<String> listOfRandomItems = new ArrayList<>();
        for (int j : number) {
            listOfRandomItems.add(availableItems.get(j));
        }
        return listOfRandomItems;
    }
}
