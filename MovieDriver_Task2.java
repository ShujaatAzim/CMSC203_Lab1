import java.util.Scanner;

public class MovieDriver_Task2 {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);
        String anotherMovie = "y";

        while (anotherMovie.equalsIgnoreCase("y")) {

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

            // Consume the leftover newline after nextInt()
            keyboard.nextLine();

            System.out.print("\nDo you want to enter another movie? (y or n): ");
            anotherMovie = keyboard.nextLine();
            System.out.println();
        }

        System.out.println("\nGoodbye!");

        keyboard.close();
    }
}