public class TrappingRainwater {

    public static void leftmax(int arr[],int leftmax[]){
      
      int max = 0;
      
      for(int i=0;i<arr.length;i++){
          if(max < arr[i]){
            max = arr[i];
          }
          leftmax[i] = max;
      }
    }
    public static void rightmax(int arr[],int leftmax[]){
      
      int max = 0;
      for(int i=arr.length-1;i>=0;i--){
        if(max < arr[i]){
            max = arr[i];
          }
          leftmax[i] = max;
      }
    }
    
    public static void main(String[] args) {
        int height[] = {4,2,0,6,3,2,5};
        int leftmax[] = new int[height.length];
        int rightmax[] = new int[height.length];
        leftmax(height,leftmax);
        rightmax(height,rightmax);
        int sum = 0 ;
        for(int i=0;i<height.length;i++){
            int x = Math.min(leftmax[i],rightmax[i]);
            int water = 1;
            int waterlevel = (x  - height[i])*water;
            sum = sum + waterlevel;
        }

        System.out.println("The water stored is : "+ sum);
    }
}
