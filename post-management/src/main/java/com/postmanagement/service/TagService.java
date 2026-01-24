package com.postmanagement.service;

import com.postmanagement.model.Tag;
import com.postmanagement.repository.TagRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class TagService {
    private final TagRepository tagRepository;

    public Tag findTagById(long id){
        Optional<Tag> tag = this.tagRepository.findById(id);
        return tag.get();
    }

    public Tag findOrCreate(String name){

        Optional<Tag> tagInDB = this.tagRepository.findByName(name);

        if (tagInDB.isPresent()) {
            return tagInDB.get();
        }
        Tag tag = new Tag();
        tag.setName(name);
        return this.tagRepository.save(tag);

    }

    public List<Tag> getAllTag(){
        List<Tag> tags = this.tagRepository.findAll();
        return tags;
    }

    public void createTag(Tag tag){
         this.tagRepository.save(tag);
    }

    public void updateTag(Tag tagInput){
         Tag tagInDB = findTagById(tagInput.getId());

        if (tagInDB !=null){
            tagInDB.setName(tagInput.getName());
            this.tagRepository.save(tagInDB);
        }
    }

    public void  deleteTagByID(long id){
        this.tagRepository.deleteById(id);
    }

}
