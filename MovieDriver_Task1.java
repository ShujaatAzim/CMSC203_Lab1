import java.util.Scanner;

public class MovieDriver_Task1 {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        Movie movie = new Movie();

        System.out.print("Enter the title of a movie: ");
        String title = keyboard.nextLine();
        movie.setTitle(title);

        System.out.print("Enter the movie's rating: ");
        String rating = keyboard.nextLine();
        movie.setRating(rating);

        System.out.print("Enter the number of tickets sold: ");
        int tickets = keyboard.nextInt();
        movie.setSoldTickets(tickets);

        System.out.println();
        System.out.println(movie.toString());

        System.out.println("\nGoodbye!");
        keyboard.close();
    }
}