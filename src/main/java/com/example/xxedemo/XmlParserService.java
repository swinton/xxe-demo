package com.example.xxedemo;

import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import org.springframework.stereotype.Service;

@Service
public class XmlParserService {

    /**
     * INTENTIONALLY VULNERABLE: Untrusted XML is parsed with insecure defaults.
     * - DOCTYPE is allowed
     * - External entities may be resolved (file://, and potentially http(s):// depending on runtime)
     *
     * This is the only intentional security flaw in this demo project.
     */
    public String parseAndGetRootText(String xmlFromUser) throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

        // ❌ No hardening features enabled (this is the CWE-611 / XXE issue)
        DocumentBuilder builder = dbf.newDocumentBuilder();

        Document doc = builder.parse(new ByteArrayInputStream(
                xmlFromUser.getBytes(StandardCharsets.UTF_8)
        ));

        return doc.getDocumentElement().getTextContent();
    }
}