package vincenzocalvaruso.SpringWeb_and_Data.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vincenzocalvaruso.SpringWeb_and_Data.entities.Author;
import vincenzocalvaruso.SpringWeb_and_Data.entities.Blog;
import vincenzocalvaruso.SpringWeb_and_Data.exceptions.NotFoundException;
import vincenzocalvaruso.SpringWeb_and_Data.payload.NewBlogPostPayload;
import vincenzocalvaruso.SpringWeb_and_Data.repository.BlogRepository;

import java.util.List;

@Service
public class BlogService {
    @Autowired
    private BlogRepository blogRepo;
    @Autowired
    private AuthorService authorService;

    public List<Blog> findAll() {
        return blogRepo.findAll();
    }

    public Blog save(NewBlogPostPayload body) {
        Author author = authorService.findById(body.getAuthorid());
        Blog newPost = new Blog();
        newPost.setCategoria(body.getCategoria());
        newPost.setTitolo(body.getTitolo());
        newPost.setContenuto(body.getContenuto());
        newPost.setTempoDiLettura(body.getTempoDiLettura());
        newPost.setAuthor(author);
        blogRepo.save(newPost);
        return newPost;
    }

    public Blog findById(long id) {
        return blogRepo.findById(id).orElseThrow(() -> new NotFoundException(id));
    }

    public Blog findByIdAndUpdate(long id, NewBlogPostPayload payload) {
        Blog found = this.findById(id);

        if (found.getId() == id) {
            found.setCategoria(payload.getCategoria());
            found.setTitolo(payload.getTitolo());
            found.setContenuto(payload.getContenuto());
            found.setTempoDiLettura(payload.getTempoDiLettura());
        }

        Author author = authorService.findById(payload.getAuthorid());
        found.setAuthor(author);
        return blogRepo.save(found);
    }

    public void findByIdAndDelete(long id) {
        Blog blog = this.findById(id);
        blogRepo.delete(blog);
    }

    public List<Blog> findByAuthor(Author author) {
        return blogRepo.findByAuthor(author);
    }
}