package com.ty.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize; // NEW: Import for security
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/movies")
public class MovieWebController {
	
	@Autowired
	private MovieService movieService;
	
	@GetMapping
	public String listMovies(Model model) {
		// Publicly accessible: User and Admin can see the list
		model.addAttribute("movies", movieService.getAllMovies());
		return "movies/list";
	}
	
    // RESTRICTED: Only ADMIN can access the form to add a new movie
    @PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/new")
	public String showAddForm(Model model) {
		model.addAttribute("movie",new Movie());
		return "movies/add_edit";
	}

    // RESTRICTED: Only ADMIN can perform the save/update operation
    @PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public String saveMovie(@ModelAttribute("movie") Movie movie) {
		movieService.saveMovie(movie);
		return"redirect:/movies";
	}
	
    // RESTRICTED: Only ADMIN can access the form to edit an existing movie
    @PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/edit/{id}")
	public String showEditForm(@PathVariable Long id,Model model) {
		Movie movie=movieService.getMovieById(id).orElseThrow(
				() -> new IllegalArgumentException("Invalid movie Id:"+id));
		
		model.addAttribute("movie",movie);
		return "movies/add_edit";
	}
	
    // RESTRICTED: Only ADMIN can delete a movie
    @PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/delete/{id}")
	public String deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id); // NOTE: Added the missing delete call here
		return "redirect:/movies";
	}
}
