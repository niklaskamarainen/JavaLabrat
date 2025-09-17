package viikko1;

public class LabraV1 {

    //tehtävä 1
    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    //tehtävä 2
    static String sign(int n) {
        if (n > 0) {
            return "positiivinen";
        } else if (n < 0) {
            return "negatiivinen";
        } else {
            return "nolla";
        }
    }

    //tehtävä 3
    static String describe(int n){
        if(n == 0){
            return "nolla";
        } else if (isEven(n)){
            return sign(n) + " parillinen";
        } else {
            return sign(n) + " pariton";
        }
    }

    //tehtävä 4
    static String order2(int a, int b){
        return Math.min(a,b) + " " + Math.max(a,b);
    }

    //tehtävä 5
    static String order3(int a, int b, int c){
        int min = Math.min(a, Math.min(b,c));
        int max = Math.max(a, Math.max(b,c));
        int mid = a + b + c - min - max;
        
        return min + " " + mid + " " + max;
    }

    //tehtävä 6
    static String line(int n, int i){
        return n + " x " + i + " = " + (n*i) + "\n";
    }

    //tehtävä 7
    static String table10(int n){
        String result = "";
        for(int i = 1; i <= 10; i++){
            result += line(n, i);
        }
        return result;
    }

    //tehtävä 8
    static boolean check(String s){
        return "java123".equals(s);
    }

    //tehtävä 9
    static String login(String[] tries){
        String correctPassword = "java123";
        int maxAttempts = Math.min(3, tries.length);
        for(int i = 0; i < maxAttempts; i++){
            if(correctPassword.equals(tries[i])){
                return "Tervetuloa!";
            }
        }
        return "Liian monta virheellistä yritystä.";
    }

    //tehtävä 10
    static double average(int[] a){
        if(a.length == 0){
            return 0.0;
        }
        int sum = 0;
        for(int n : a){
            sum += n;
        }
        return (double)sum / a.length;
    }

    static int max(int[] a){
        if(a.length == 0){
            return Integer.MIN_VALUE;
        }
        int max = a[0];
        for(int n : a){
            if(n > max){
                max = n;
            }
        }
        return max;
    }
}
