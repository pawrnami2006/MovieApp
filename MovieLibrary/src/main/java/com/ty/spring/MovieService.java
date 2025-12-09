package com.ty.spring;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MovieService {
	@Autowired
	private MovieRepository movieRepository;
	
	public Movie saveMovie(Movie movie) {
		return movieRepository.save(movie);
		}
		
		public List<Movie> getAllMovies(){
			return movieRepository.findAll();
		}
		
		public Optional<Movie> getMovieById(Long id){
			return movieRepository.findById(id);
		}
		
		public void deleteMovie(Long id) {
			movieRepository.deleteById(id);
	}

}
