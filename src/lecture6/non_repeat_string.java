package lecture6;

public class non_repeat_string {

    public static void main(String[] args) {

            String str = "aabbcd";
            int freq[] = new int[256];
            for (char c : str.toCharArray()) {
                freq[c]++;
            }
            for (int i = 0; i < 256; i++) {
                if (freq[i] > 0) {
                    if (freq[i] == 1) {
                        System.out.println((char) i);
                        break;
//
                    }

//
                }
            }

        }
    }



