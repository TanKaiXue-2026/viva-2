package viva.pkg2;
import java.util.Scanner;


public class q1 {
    public static final int[][] LOCKERS = {
        {10, 20, 30},
        {20, 30, 40},
        {30, 40, 50}
    };


    public static void sortDimensions(int[] dimensions){
        for (int i = 1; i < dimensions.length; i++) {
            int temp = dimensions[i];
            int j = i - 1;
            while (j >= 0 && dimensions[j] > temp) {
                dimensions[j + 1] = dimensions[j];
                j--;
            }
            dimensions[j + 1] = temp;
        }
        //imagine {25,8,12}: 拿8出来，25比8大，25往右移，8放到前面 -> {8,25,12}
        //再拿12出来，25比12大，25往右移，8比12小停下 -> {8,12,25}
    }

    public static boolean canFit(int[] parcel, int[] locker){
        int[] after_sort_parcel=new int[parcel.length];
        int[] after_sort_locker=new int[locker.length];
        //copy出来再sort，原本的array不会被改
        for (int i = 0; i < parcel.length; i++) {
            after_sort_parcel[i] = parcel[i];
        }

        for (int i = 0; i < locker.length; i++) {
            after_sort_locker[i] = locker[i];
        }

        sortDimensions(after_sort_parcel);
        sortDimensions(after_sort_locker);

        for (int i = 0; i < after_sort_parcel.length; i++) {
            if (after_sort_parcel[i] > after_sort_locker[i]) {
                return false;
            }
        }
        return true;
    }

    //看哪个最小的locker可以给他，失败return -1
    public static int assignLocker(int[] parcel, int[] available){
        for (int i = 0; i < LOCKERS.length; i++) {
            if (available[i] > 0 && canFit(parcel, LOCKERS[i])) {
                available[i]--;
                return i;
            }
        }
        return -1;
    }


    public static void main(String[] args) {
        final String[] locker_size = {"Small", "Medium", "Large"};
        Scanner in=new Scanner(System.in);
        int[] available = new int[3];

        System.out.print("Enter available lockers (Small Medium Large): ");
        for (int i = 0; i < 3; i++) {
            available[i]=in.nextInt();
            if(available[i]<0||available[i]>20){
                System.out.println("invalid input");
                i--;
            }
        }

        System.out.print("Enter numbers of parcels: ");
        int num_parcel=in.nextInt();
        while(num_parcel<1||num_parcel>20){
            System.out.println("invalid input");
            num_parcel=in.nextInt();
        }

        //这里用2d array去给每个parcel记录
        int[][] parcels = new int[num_parcel][3];
        for (int p = 0; p < num_parcel; p++) {
            boolean valid;
            do {
                System.out.print("Parcel " + (p + 1) + " dimensions: ");
                valid = true;
                for (int d = 0; d < 3; d++) {
                    parcels[p][d] = in.nextInt();
                    if (parcels[p][d] < 1 || parcels[p][d] > 100) {
                        valid = false;
                    }
                }
                if (!valid) {
                    System.out.println("invalid input, each dimension must be 1-100");
                }
            } while (!valid);
        }
        
        System.out.println();
        for (int p = 1; p <= num_parcel; p++) {
            int[] parcel = parcels[p - 1];

            boolean fit_any_locker = false;
            //这里看能不能塞进任何一种locker（不管有没有空位）
            for (int i = 0; i < LOCKERS.length; i++) {
                if (canFit(parcel, LOCKERS[i])) {
                    fit_any_locker = true;
                    break;
                }
            }
            if (!fit_any_locker) {
                System.out.println("Parcel " + p + ": Parcel exceeds all locker sizes.");
                continue;
            }

            //这个塞进的话就num-1
            int result = assignLocker(parcel, available);
            if (result == -1) {
                System.out.println("Parcel " + p + ": No suitable locker available.");
            } else {
                System.out.println("Parcel " + p + ": " + locker_size[result] + " locker assigned.");
            }
        }

        System.out.println();
        System.out.println("Remaining lockers:");
        for (int i = 0; i < locker_size.length; i++) {
            System.out.println(locker_size[i] + ": " + available[i]);
        }
    }
}