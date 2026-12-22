package Lecture_2;

public class Hotel_Room_Tariff {

	public static void main(String[] args) {
		
		char room = 'D';
        int nights = 3;
        boolean peakSeason = true;
        boolean weekend = true;
        boolean breakfast = true;

        
        double rate = 0;

        switch (room) {
            case 'S':
                rate = 2500;
                break;
            case 'D':
                rate = 4000;
                break;
            case 'U':
                rate = 7000;
                break;
        }

        if (peakSeason) {
            rate = rate + rate * 0.25;
        }

        if (weekend) {
            rate += 500;
        }

        if (breakfast) {
            rate += 350;
        }

        double total = rate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("3-Night Total: Rs %.2f%n", total);

	}

}
