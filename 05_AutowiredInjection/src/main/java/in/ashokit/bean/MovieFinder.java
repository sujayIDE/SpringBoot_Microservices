package in.ashokit.bean;

import java.awt.List;

import in.ashokit.model.Movie;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MovieFinder {
	
	private List<Movie> movieList;

}
