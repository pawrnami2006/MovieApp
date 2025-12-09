package com.ty.spring;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/movies")
public class MovieController {
	
	@Autowired
	private MovieService movieService;
	
	@PostMapping
	public ResponseEntity<Movie> addMovie(@RequestBody Movie movie){
		
		Movie savedMovie = movieService.saveMovie(movie);
		
		return new ResponseEntity<>(savedMovie, HttpStatus.CREATED);
	}
	
	@GetMapping
	public List<Movie> getAllMovies(){
		return movieService.getAllMovies();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Movie> getMovieById(@PathVariable Long id){
		return movieService.getMovieById(id)
				.map(movie ->new ResponseEntity<>(movie, HttpStatus.OK))
				.orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Movie> updateMovie(@PathVariable Long id,@RequestBody Movie movieDetails){
		return movieService.getMovieById(id)
				.map(existingMovie ->{
					existingMovie.setTitle(movieDetails.getTitle());
					existingMovie.setGenre(movieDetails.getGenre());
					existingMovie.setReleaseYear(movieDetails.getReleaseYear());
					Movie updateMovie = movieService.saveMovie(existingMovie);
					return new ResponseEntity<>(updateMovie, HttpStatus.OK);
				})
				.orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletedMovie(@PathVariable Long id){
		if (movieService.getMovieById(id).isPresent()) {
			movieService.deleteMovie(id);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
					
		}else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}

}
