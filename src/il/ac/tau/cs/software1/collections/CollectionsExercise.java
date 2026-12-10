package il.ac.tau.cs.software1.collections;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String,Integer>> proc = new HashMap<>();
		for (Map<Character,Set<String>> map : mapsList){
			for (Character key : map.keySet()){
				if (!proc.containsKey(key)){
					Map<String, Integer> init = new HashMap<>();
					proc.put(key, init);
				}	
				for (String s : map.get(key)){
					if (!proc.get(key).containsKey(s))
						proc.get(key).put(s, 1);
					else{
						int curr = proc.get(key).get(s)+1;
						proc.get(key).put(s, curr);
					}	
				}
			}
		}
		Map<Character,Integer> maxSame = new HashMap<>();
		for (Character key : proc.keySet()){
			int curr_max = 0;
			for (String s : proc.get(key).keySet()){
				if (curr_max < proc.get(key).get(s))
					curr_max = proc.get(key).get(s);
			}
			maxSame.put(key, curr_max);
		}
		return maxSame;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		class WierdComp implements Comparator<Integer>{ 	

			@Override
			public int compare(Integer a, Integer b) {
				double cosA = Math.cos(a%p);
				double cosB = Math.cos(b%p);
				return Double.compare(cosA, cosB);
			}
		}
		WierdComp wierdComp = new WierdComp();
		List<Integer> copy = new ArrayList<>(lst);
		Collections.sort(copy, wierdComp);
		return copy;
	}

	//public static void main(String[] args) {
	//	List<Integer> lst = new ArrayList<>();
	//	lst.add(1);lst.add(2);lst.add(3);lst.add(10);lst.add(14);
	//	System.out.println(lst);
	//	System.out.println(weirdSort(lst, 7));
	//}
}
