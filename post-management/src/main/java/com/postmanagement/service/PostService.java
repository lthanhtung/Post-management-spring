package com.postmanagement.service;

import com.postmanagement.model.Post;
import com.postmanagement.model.Tag;
import com.postmanagement.repository.PostRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final TagService tagService;

        public List<Post> getAllPost(){
            return this.postRepository.findAll();
        }

        public Post getPostById(long id){
            Optional<Post> post = this.postRepository.findById(id);
            return post.get();
        }

        public void CreatePost(String tagInput, Post post){
            List<String> tagNames = Arrays.stream(tagInput.split(","))
                    .map(String::trim)
                    .filter(string -> !string.isBlank())
                    .distinct().toList();

            List<Tag> tagList = tagNames.stream().map(name -> this.tagService.findOrCreate(name)).toList();
            post.setTags(tagList);

            this.postRepository.save(post);
        }

        public void updatePost(String tagLists, Post post){

            Post postInDB = getPostById(post.getId());
            if (postInDB != null) {
                List<String> tagNames = Arrays.stream(tagLists.split(","))
                        .map(String::trim)
                        .filter(string -> !string.isBlank())
                        .distinct()
                        .toList();
                List<Tag> tagList = tagNames.stream().map(name -> this.tagService.findOrCreate(name)).collect(Collectors.toList());


                postInDB.setTitle(post.getTitle());
                postInDB.setContent(post.getContent());
                postInDB.setTags(tagList);

                this.postRepository.save(postInDB);
            }
        }

        public void deletePost(long id){
            this.postRepository.deleteById(id);
        }





}
