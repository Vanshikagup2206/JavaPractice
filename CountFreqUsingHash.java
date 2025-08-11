/*
HashMap :: java.util.HashMap;
key:: are unique
value::  each key map to exaclty one value 

HashMap<keyType,valueType> map = new HashMap<>;
HashMap<String,Integer> map = new HashMap<>;
Stusent 	Marks
Vanshika 	85
Harshdeep 	85
Tanveer 	85

map.put("Vanshika",85);
map.put("Harshdeep",85);
map.put("Tanveer",85);

Methods________________________________
put(key,value)  :: Add or Update key value pairs
get(key) :: Returns the value for a key
containsKey(key) :: check if key exist
containsValue(value) :: check if value exist
remove(key) :: Remove the key value pair
keySet() :: Returns a set of all key
values() ::Returns a set of all value
entrySet():: Returns a set of all key value pair


	HashMap <String, Integer> map = new HashMap<>();
	map.put("java",90);
	map.put("python",80);
	map.put("c",85);
	SOP("value of java :: "+map.get("java"));// 90
	// value of c++ ::
	SOP("key :: "+map.keySet());
	SOP("Values :: "+map.values());
	map.remove("c");
	map.remove("c++");//??
	
	for(Map.Entry<String,Integer> entry : map.entrySet()){
		SOP(entry.getKey()+" Scored "+entry.getValue());
	}
*/

// 9. Count Frequency of Elements
// Count how many times each unique element appears in the array.

import java.util.HashMap;
class CountFreqUsingHash{
	public static void main(String args[]){
		int arr[] = {2,3,2,4,5,4};
		HashMap<Integer, Integer> freq = new HashMap<>();
		for(int num: arr){
			freq.put(num, freq.getOrDefault(num,0)+1);
		}
		for(int key: freq.keySet()){
			System.out.println(key + " appears = " + freq.get(key) + " times");
		}
	}
}