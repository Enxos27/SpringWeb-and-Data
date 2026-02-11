package vincenzocalvaruso.SpringWeb_and_Data.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vincenzocalvaruso.SpringWeb_and_Data.entities.Author;
import vincenzocalvaruso.SpringWeb_and_Data.entities.Blog;
import vincenzocalvaruso.SpringWeb_and_Data.exceptions.BadRequestException;
import vincenzocalvaruso.SpringWeb_and_Data.exceptions.NotFoundException;
import vincenzocalvaruso.SpringWeb_and_Data.payload.NewAuthorPayload;
import vincenzocalvaruso.SpringWeb_and_Data.repository.AuthorRepository;
import vincenzocalvaruso.SpringWeb_and_Data.repository.BlogRepository;

import java.util.List;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepository authorRepo;
    @Autowired
    private BlogRepository blogService;

    // Ritorna tutti gli autori
    public List<Author> findAll() {
        return authorRepo.findAll();
    }

    public Author saveAuthor(NewAuthorPayload body) {
        if (authorRepo.existsByEmail(body.getEmail())) {
            throw new BadRequestException("L'email " + body.getEmail() + " è già in uso!");
        }
        Author newAuthor = new Author(body.getName(), body.getSurname(), body.getEmail(), body.getBirthDate());
        return authorRepo.save(newAuthor);
    }


    public Author findById(long id) {
        return authorRepo.findById(id).orElseThrow(() -> new NotFoundException(id));
    }

    public Author findByIdAndUpdate(long id, NewAuthorPayload payload) {
        Author found = this.findById(id);

        if (!found.getEmail().equals(payload.getEmail())) {
            if (this.authorRepo.existsByEmail(payload.getEmail())) {
                throw new BadRequestException("L'email " + payload.getEmail() + " è già in uso!");
            }
        }
        found.setEmail(payload.getEmail());
        found.setBirthDate(payload.getBirthDate());
        found.setName(payload.getName());
        found.setSurname(payload.getSurname());
        found.setAvatar("https://ui-avatars.com/api/?name= " + payload.getName() + "+" + payload.getSurname());


        return authorRepo.save(found);
    }

    public void findByIdAndDelete(long id) {
        Author found = this.findById(id);

        // Cerchiamo se ci sono blog associati a questo autore
        List<Blog> blogsByAuthor = blogService.findByAuthor(found);

        if (!blogsByAuthor.isEmpty()) {
            throw new BadRequestException("Non puoi cancellare l'autore perché ha dei blog post attivi! Cancellali prima.");
        }

        authorRepo.delete(found);
    }
}

