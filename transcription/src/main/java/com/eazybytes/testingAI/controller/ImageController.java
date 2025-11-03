package com.eazybytes.testingAI.controller;

import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.ai.openai.audio.speech.SpeechModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ImageController {

    private final ImageModel imageModel;

    public ImageController(ImageModel imageModel) {
        this.imageModel=imageModel;
    }
    @GetMapping("/image")
    public String image(@RequestParam("message") String message) {
        var imageResponse = imageModel.call(new ImagePrompt(message));
        return imageResponse.getResult().getOutput().getUrl();

    }

    @GetMapping("/image-options")
    public String imageWithOptions(@RequestParam("message") String message) {
        var imageResponse=imageModel.call(new ImagePrompt(message,OpenAiImageOptions.builder().N(1)
                .quality("hd").style("natural").height(1024).width(1024).responseFormat("url").build()));
        return imageResponse.getResult().getOutput().getUrl();
    }
}
