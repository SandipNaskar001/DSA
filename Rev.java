public class Rev {
    public static void main(String[] args) {
        
    
    String original = "Java";
char[] chars = original.toCharArray();
int left = 0;
int right = chars.length - 1;

while (left < right) {
    char temp = chars[left];
    chars[left] = chars[right];
    chars[right] = temp;
    left++;
    right--;
}

String reversed = new String(chars);
// Output: "avaJ"

System.out.println(reversed);
    }

}
