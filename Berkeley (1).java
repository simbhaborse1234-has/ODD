import java.util.*; 
class Berkeley { 
    public static void synchronize(List<Integer> clocks) { 
        int n = clocks.size(); 
        int sum = 0; 
        for (int time : clocks) { 
            sum += time; 
        } 
        int avg = sum / n; 
        System.out.println("\nAverage Time: " + avg); 
        // Step 3: Calculate adjustments and apply 
        System.out.println("\nAdjustments:"); 
        for (int i = 0; i < n; i++) { 
            int current = clocks.get(i); 
            int adjustment = avg - current; 
            System.out.println("Process " + i + " adjustment = " + adjustment); 
            clocks.set(i, current + adjustment); 
        } 
    } 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter number of clocks: "); 
        int n = sc.nextInt(); 
        List<Integer> clocks = new ArrayList<>(); 
        System.out.println("Enter clock times:"); 
        for (int i = 0; i < n; i++) { 
            clocks.add(sc.nextInt()); 
        } 
        System.out.println("\nInitial Clock Times:"); 
        for (int t : clocks) { 
            System.out.println(t); 
        } 
        // Apply Berkeley Algorithm 
        synchronize(clocks); 
        System.out.println("\nSynchronized Clock Times:"); 
        for (int t : clocks) { 
            System.out.println(t); 
        } 
    }
}