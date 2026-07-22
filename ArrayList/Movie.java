public class Movie {
    
    private String title;
    private int releaseYear;
    private double rating;

    Movie(String title, int releaseYear, double rating){
        this.title = title;
        this.releaseYear = releaseYear;
        this.rating = rating;
    }

    @Override

    public String toString(){
        return "Title: " + title + " || " + 
        "Year: " + releaseYear + " || " + 
        "Rating: " + rating;
        
    }

    public double getRating(){
        return this.rating;
    }

    public String getTitle(){
        return this.title;
    }



    public static void main(String[] args) {

        MyArrayList<Movie> movies = new MyArrayList<>();

        Movie movie1 = new Movie("Dune", 2020, 7.8);
        Movie movie2 = new Movie("Project Hail Mary", 2026, 8);
        Movie movie3 = new Movie("SpiderMan", 1990, 5.6);
        Movie movie4 = new Movie("Pillow", 200, 9.4);


        //add new movies

        movies.add(movie1);
        movies.add(movie2);
        movies.add(movie3);
        movies.add(movie4);

        //display all movies

        int i = 0;

        while(i < movies.size()){
            System.out.println(movies.get(i));
            i++;
        }

        //average Rating

        // double averageRating = 0;
        double totalRating = 0;

        int j = 0;

        while(j < movies.size()){
            totalRating += movies.get(j).getRating();
            j++;
        }

        double averageRating = totalRating / j;
        
        System.out.println("Total rating is " + totalRating);
        System.out.println("Average rating is " + averageRating);


        //remove a movie

        String titleRemove = "Dune";

        int k = 0;

        while(k < movies.size()){
            if (movies.get(k).getTitle().equals(titleRemove)){
                movies.remove(k);
                break;
            }
            
            k++;
        }

        
        
    }

}




