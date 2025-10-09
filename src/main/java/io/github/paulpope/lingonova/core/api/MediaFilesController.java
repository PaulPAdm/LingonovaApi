package io.github.paulpope.lingonova.core.api;

import io.github.paulpope.lingonova.core.usecases.commands.GetImageQuery;
import io.github.paulpope.lingonova.core.usecases.handlers.GetImageHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/files")
@RestController
@RequiredArgsConstructor
public class MediaFilesController {
    private final GetImageHandler getImageHandler;

    @RequestMapping("/images/{id}")
    public ResponseEntity<byte[]> getMediaFile(@PathVariable int id){
        var command = new GetImageQuery(id);
        byte[] image = getImageHandler.handle(command);

        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(image);
    }
}