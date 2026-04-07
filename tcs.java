public class tcs {
public static String check(int[] arr){
	
	if(arr.length < 3) return "No Issue";
	
	for(int i = 0; i < arr.length - 2; i++){
		if(arr[i] < arr[i+1] && arr[i+1] < arr[i+2]){
			return "Issue";
		}
		
	}
	return "No Issue";
}
public static void main(String[]args){
	int arr1[] = {10, 12, 14, 16};
	int arr2[] = {8, 6, 5};
	int arr3[] = {18, 19, 22, 23};
	int arr4[] = {10, 12, 14, 15};
	
	System.out.println(check(arr1));
	System.out.println(check(arr2));
	System.out.println(check(arr3));
	System.out.println(check(arr4));
	}
}