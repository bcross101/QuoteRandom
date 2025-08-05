package com.projects.Quote1.service;

import com.projects.Quote1.model.Tag;
import com.projects.Quote1.repository.TagRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagService {

    private TagRepository tagRepo;

    public TagService(TagRepository tagRepo) {
        this.tagRepo = tagRepo;
    }


    public List<Tag> getAllTags() {
        return tagRepo.findAll();
    }

    public Tag findTagById(Long id){
        return tagRepo.findById(id).orElseThrow();
    }

    public Tag addTag(Tag tag) {
        return tagRepo.save(tag);
    }

    public Tag updateTag(Long id, Tag updatedTag) {
        Tag tag = tagRepo.findById(id).orElseThrow();
        tag.setName(updatedTag.getName());
        return tagRepo.save(tag);
    }

    public void deleteTag(Long id) {
        tagRepo.deleteById(id);
    }

}
