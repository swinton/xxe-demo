package com.example.xxedemo;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ParseController {

    private final XmlParserService xmlParserService;

    public ParseController(XmlParserService xmlParserService) {
        this.xmlParserService = xmlParserService;
    }

    /**
     * Accepts XML from the request body and returns the root element's text.
     *
     * IMPORTANT: This endpoint is intentionally vulnerable for research purposes
     * (CWE-611 / XXE) because the parser is not securely configured.
     */
    @PostMapping(
            path = "/parse",
            consumes = MediaType.APPLICATION_XML_VALUE,
            produces = MediaType.TEXT_PLAIN_VALUE
    )
    public ResponseEntity<String> parse(@RequestBody String xml) throws Exception {
        String rootText = xmlParserService.parseAndGetRootText(xml);
        return ResponseEntity.ok(rootText);
    }

    // // Convenience: allow posting as text/plain too, so curl is easy.
    // @PostMapping(
    //         path = "/parse",
    //         consumes = MediaType.TEXT_PLAIN_VALUE,
    //         produces = MediaType.TEXT_PLAIN_VALUE
    // )
    // public ResponseEntity<String> parsePlain(@RequestBody String xml) throws Exception {
    //     String rootText = xmlParserService.parseAndGetRootText(xml);
    //     return ResponseEntity.ok(rootText);
    // }
}