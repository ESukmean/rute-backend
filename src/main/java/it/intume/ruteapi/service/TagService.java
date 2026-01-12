package it.intume.ruteapi.service;

import it.intume.ruteapi.db.repository.TagRepository;
import it.intume.ruteapi.dto.tag.CreateTagRequest;
import it.intume.ruteapi.dto.tag.CreateTagResponse;
import it.intume.ruteapi.dto.tag.TagResponse;
import org.springframework.stereotype.Service;

@Service
public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public TagResponse getTags() {
        return null;
    }

    public CreateTagResponse createTag(CreateTagRequest request) {
        return null;
    }
}
