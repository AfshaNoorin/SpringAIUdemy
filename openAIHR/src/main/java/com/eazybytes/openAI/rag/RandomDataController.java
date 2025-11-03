package com.eazybytes.openAI.rag;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.lang.annotation.Documented;
import java.util.List;
import java.util.stream.Collectors;

//@Component
public class RandomDataController {

    private final VectorStore  vectorStore;
    public RandomDataController(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void loadSentencesIntoVectorStore() {
        List<String> sentences = List.of(
                "The sunflower turned slowly to follow the morning sun.",
                "A cat knocked over the glass of orange juice on the table.",
                "Space travel may become routine in the next fifty years.",
                "She hummed a tune while painting the living room walls.",
                "Thunder rumbled in the distance as the rain began.",
                "The ancient library smelled of dust and old parchment.",
                "He bought a ticket to the jazz concert next Friday.",
                "A robot vacuum circled the floor in perfect patterns.",
                "Pineapples grow best in tropical climates.",
                "The lost wallet was finally returned by a kind stranger.",
                "A paper airplane landed on the mayor’s desk.",
                "Clouds formed strange shapes resembling mythical creatures.",
                "The street performer juggled flaming torches with ease.",
                "Her scarf was bright red, even in the dim light.",
                "A train whistle echoed across the valley at dusk.",
                "He accidentally wore two different shoes to work.",
                "The cactus in the corner bloomed unexpectedly.",
                "An old photo fell from the attic and startled him.",
                "The bakery smelled of fresh bread and cinnamon.",
                "A goldfish swam lazily in its tiny bowl.",
                "The thunderstorm knocked out the power for an hour.",
                "He wrote a poem on a napkin while waiting for the bus.",
                "The dog barked at its own reflection in the mirror.",
                "A shooting star streaked across the midnight sky.",
                "The elevator stopped between floors for no apparent reason.",
                "She found a tiny key hidden in the garden soil.",
                "A rainbow appeared after the morning drizzle.",
                "The bicycle bell rang as he sped down the hill.",
                "His coffee spilled on the newspaper headline.",
                "The old clock ticked loudly in the silent room.",
                "A squirrel stole a piece of toast from the balcony.",
                "The lighthouse beacon swept across the dark waves.",
                "He discovered a secret passage behind the bookshelf.",
                "The aroma of freshly baked cookies filled the house.",
                "A kite flew high above the green meadow.",
                "She tied her shoelaces together by accident.",
                "The city skyline shimmered in the evening fog.",
                "A small frog jumped into the pond with a splash.",
                "He hummed an old melody he barely remembered.",
                "The wind scattered leaves across the cobblestone street.",
                "A rainbow-colored umbrella floated down the street.",
                "The old typewriter keys stuck with every letter.",
                "She wore mismatched socks just to make him smile.",
                "A candle flickered in the drafty room.",
                "The paper boat floated down the tiny stream.",
                "He found a handwritten note inside a library book.",
                "A flock of birds took off suddenly from the trees.",
                "The cat slept on the warm laptop keyboard.",
                "Snowflakes melted as soon as they touched her glove.",
                "The ice cream truck played a tune that echoed through the park.",
                "He accidentally dialed the wrong country code.",
                "A lone balloon drifted up into the sky.",
                "The painting on the wall seemed to move in the dim light.",
                "She planted tulips in the empty corner of her balcony.",
                "A paperclip rolled under the office desk."
        );
       List<Document> documents= sentences.stream().map(Document::new).collect(Collectors.toList());
       vectorStore.add(documents);

    }
}
