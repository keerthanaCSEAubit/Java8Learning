package practisePrograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Programs {
    //1.Filter even numbers from a list
    public void filteringEvenNumbers(){
        List<Integer> numbers= Arrays.asList(1,2,3,4,5,6,7,8,9);
        List<Integer> filteredEvenNumbers=numbers.stream().filter(n->n%2==0).collect(Collectors.toList());
        System.out.println(filteredEvenNumbers);

    }
    //2.Find the length of each string in a list
    public void lengthOfString(){
        List<String> words = Arrays.asList("apple", "banana", "cat");
        List<Integer> wordSize=words.stream().map(word->word.length()).collect(Collectors.toList());
        for(int i=0; i< words.size(); i++) {
            System.out.println(words.get(i) + "->" + wordSize.get(i));
        }
    }
    // 3. Convert a List of Strings to Uppercase
    public void stringToUpperCase(){
        List<String> names = Arrays.asList("keerthana", "gpt", "java");
        List<String>upperCase=names.stream().map(name->name.toUpperCase()).collect(Collectors.toList());
        System.out.println(upperCase);
    }
    //4. Sum of Squares
    public void sumOfSquares(){
        List<Integer> nums = Arrays.asList(1, 2, 3);
//        nums.stream().map(n->n*
    }
}
