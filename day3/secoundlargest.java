package day3;

public class secoundlargest {

	public static void main(String[] args) {
		
		int arr[]= {10,50,20,80,30};
		int max=0;
		int second=0;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]>max) {
				second=max;
				max=arr[i];
			}else if(arr[i]>second) {
				second=arr[i];
			}
		}
		System.out.println(second);

	}

}
