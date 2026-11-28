package com.levelup.backend.repository.blogs;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.levelup.backend.model.Blog;
public interface BlogRepository extends MongoRepository<Blog,String> {
    List<Blog> findByPublicadoTrueOrderByPublicadoEnDesc();
}
