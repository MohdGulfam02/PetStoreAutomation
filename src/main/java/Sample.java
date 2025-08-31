import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Sample {
	
	public static void main(String[] args) {
	// TODO Auto-generated method stub

//	int[] arr = {10,17,19,3,6,21};
//	int temp ;
//	for(int i=0;i<arr.length;i++) {
//		for(int j=i+1;j<arr.length;j++) {
//			if(arr[j]<arr[i]) {
//				temp = arr[i];
//				arr[i] = arr[j];
//				arr[j] = temp;
//			}
//		}
//	}guygyy
//	System.out.println("sorted arr"+Arrays.toString(arr));
//	System.out.println(arr[arr.length-2]);
	
	Integer[] arr = {10,17,19,3,6,21};
	List<Integer> list = new ArrayList<>(Arrays.asList(arr));
	
	Collections.sort(list);
	System.out.println(list);
	System.out.println(list.get(list.size()-2));
	
	arr = list.toArray(new Integer[0]);
	System.out.println(Arrays.toString(arr));
	   
	
}


}
