import java.util.Scanner;
class string{
  /**
   * @param text
   * @param ch
   * @return
   */
  public static int [] findAllIndexes(String text,char ch){
    int count = 0;
    for (int i = 0;i<text.length();i++){
      if(text.charAt(i)==ch){
        count ++;
        
      }
      
    }
    int[] indexes = new int[count];
    int j = 0;
    for (int i = 0 ; i < text.length();i++){
      if (text.charAt(i) == ch){
        indexes[j] = i;
        j++;
      }
    }
    System.out.println("No of times: "+count);
    return indexes;
  }
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter text: ");
    String text = input.nextLine();
    System.out.println("Enter a character to find the occurence: ");
    char ch = input.next().charAt(0);
    int[] indexes = findAllIndexes(text,ch);
    for (int i = 0 ; i < indexes.length;i++){
      System.out.println(indexes[i] + " ");
    }
  }
}

