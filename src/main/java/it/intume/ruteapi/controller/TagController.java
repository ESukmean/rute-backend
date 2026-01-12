package it.intume.ruteapi.controller;

import it.intume.ruteapi.dto.tag.CreateTagRequest;
import it.intume.ruteapi.dto.tag.CreateTagResponse;
import it.intume.ruteapi.dto.GlobalResponse;
import it.intume.ruteapi.dto.tag.TagResponse;
import it.intume.ruteapi.service.TagService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tags")
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping
    public GlobalResponse<TagResponse> getTags() {
        return GlobalResponse.success(tagService.getTags());
    }

    @PostMapping
    public GlobalResponse<CreateTagResponse> createTag(@RequestBody CreateTagRequest request) {
        return GlobalResponse.success(tagService.createTag(request));
    }
}
