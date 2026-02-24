package com.epam.danylokubota.services.impl;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.UUID;

import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.mp3.Mp3Parser;
import org.apache.tika.sax.BodyContentHandler;
import org.springframework.stereotype.Service;
import org.xml.sax.SAXException;

import com.epam.danylokubota.dtos.ResourceDto;
import com.epam.danylokubota.dtos.SongMetadataDto;
import com.epam.danylokubota.exceptions.Mp3ParseException;
import com.epam.danylokubota.services.ResourceParsingService;

@Service
public class ResourceParsingServiceImpl implements ResourceParsingService {

    private final Tika tika = new Tika();
    private final Mp3Parser parser = new Mp3Parser();

    @Override
    public SongMetadataDto parseResourceMetadata(Long id, byte[] songData) {

        try {
            if(!isMp3(songData)) {
                throw new Mp3ParseException(String.format("Resource with id %s is not an mp3", id));
            }
            Metadata metadata = new Metadata();
            BodyContentHandler handler = new BodyContentHandler();
            ParseContext pcontext = new ParseContext();
            ByteArrayInputStream stream = new ByteArrayInputStream(songData);
            parser.parse(stream, handler, metadata, pcontext);
            return builMetadataDto(id, metadata);
        } catch (IOException | SAXException | TikaException e) {
            throw new Mp3ParseException(e);
        }
    }

    private boolean isMp3(byte[] data) {
        try {
            String mediaType = tika.detect(data);
            return mediaType != null && mediaType.equals("audio/mpeg");
        } catch (Exception e) {
            return false;
        }
    }

    private SongMetadataDto builMetadataDto(Long id, Metadata metadata) {
        var duration = Duration.ofSeconds((long) Double.parseDouble(metadata.get("xmpDM:duration")));
        var formattedDuration = String.format("%02d:%02d",
                duration.toMinutes(),
                duration.getSeconds() % 60);
        return new SongMetadataDto(
                id,
                metadata.get("dc:title"),
                metadata.get("xmpDM:album"),
                formattedDuration,
                metadata.get("xmpDM:artist"),
                metadata.get("xmpDM:releaseDate")

        );
    }

}
