import java.util.Arrays;

public class A2practical {
    
    
    public static int[] slowshuffle(int N) {
        int[] shuffled = new int[N + 1];  
        boolean[] isNotPresent = new boolean[N + 1];  
        
        
        for (int idx = 1; idx <= N; idx++) {
            isNotPresent[idx] = true;
        }
        
        int i = 0;
        while (i < N - 1) {  
            int r = 1 + (int)(Math.random() * N);  
            
            if (isNotPresent[r]) {
                i++;
                shuffled[i] = r;
                isNotPresent[r] = false;
            }
            
        }
        
       
        for (int idx = 1; idx <= N; idx++) {
            if (isNotPresent[idx]) {
                shuffled[N] = idx;
                break;
            }
        }
        
        return Arrays.copyOfRange(shuffled, 1, N + 1);
    }
    
  
    public static int[] biasedshuffle(int N) {
        int[] shuffled = new int[N + 1];  
        
       
        for (int i = 1; i <= N; i++) {
            shuffled[i] = i;
        }
        
        
        for (int i = 1; i <= N; i++) {
            int ri = 1 + (int)(Math.random() * N);  
            int temp = shuffled[ri];
            shuffled[ri] = shuffled[i];
            shuffled[i] = temp;
        }
        
        return Arrays.copyOfRange(shuffled, 1, N + 1);
    }
    
   
    public static int[] shuffle(int N) {
        int[] B = new int[N + 1];  
        
        // Initialize: B[i] = i
        for (int i = 1; i <= N; i++) {
            B[i] = i;
        }
        
        for (int b = 1; b <= N; b++) {
            int r = b + (int)(Math.random() * (N - b + 1));
            int temp = B[b];
            B[b] = B[r];
            B[r] = temp;
        }
        
        return Arrays.copyOfRange(B, 1, N + 1);
    }
    
    public static void main(String[] args) {
        int N = 5;
        
        System.out.println("Testing shuffling methods with N = " + N);
        System.out.println();
        
        System.out.println("slowshuffle result: " + Arrays.toString(slowshuffle(N)));
        System.out.println("biasedshuffle result: " + Arrays.toString(biasedshuffle(N)));
        System.out.println("shuffle result: " + Arrays.toString(shuffle(N)));
    }
}
