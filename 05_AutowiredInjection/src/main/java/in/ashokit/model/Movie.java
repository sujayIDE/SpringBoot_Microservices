package in.ashokit.model;

public class Movie {
	private final String movieName;
	private final int movieYear;
	
	public Movie(String movieName, int movieYear) {
		this.movieName = movieName;
		this.movieYear = movieYear;
	}
	
	public String getMovieName()
	{
		return movieName;
	}
	
	
	public int getMovieYear()
	{
		return movieYear;
	}
	
	
}
