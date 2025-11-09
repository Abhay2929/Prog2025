package Array;

public class WithoutUsingSortMethod {

	public static void main(String[] args) {
	
		
		 int arr[]= {1,11,1,2,2,3,10,9,8,7,7,5,6};
			
		 for (int i = 0; i < arr.length - 1; i++) {
	            for (int j = 0; j < arr.length - i - 1; j++) {
	                if (arr[j] > arr[j + 1]) {
	                    // swap
	                    int temp = arr[j];
	                    arr[j] = arr[j + 1];
	                    arr[j + 1] = temp;
	                }
	            }
	        }

	        // Print sorted array
	        for (int num : arr) 
	        {
	            System.out.print(num + " ");
		
		
	        }

	}

}
