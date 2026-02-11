package vincenzocalvaruso.SpringWeb_and_Data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vincenzocalvaruso.SpringWeb_and_Data.entities.Author;
import vincenzocalvaruso.SpringWeb_and_Data.entities.Blog;

import java.util.List;

public interface BlogRepository extends JpaRepository<Blog, Long> {
    List<Blog> findByAuthor(Author author);
}