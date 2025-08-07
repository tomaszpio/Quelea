package org.quelea.data;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Collections;
import java.util.Map;

@DisplayName("ScheduleParserTest")
public class ScheduleParserTest {

    @Test
    @DisplayName("Parser should not resolve external entities")
    public void testParserIgnoresExternalEntities() throws Exception {
        File temp = File.createTempFile("xxe", ".txt");
        Files.write(temp.toPath(), "XXE".getBytes(StandardCharsets.UTF_8));

        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
                "<!DOCTYPE schedule [<!ENTITY xxe SYSTEM \"file:" + temp.getAbsolutePath() + "\">]>" +
                "<schedule>&xxe;</schedule>";
        InputStream inputStream = new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8));

        Method method = Schedule.class.getDeclaredMethod("parseXML", InputStream.class, Map.class);
        method.setAccessible(true);
        Object result = method.invoke(null, inputStream, Collections.emptyMap());

        Assertions.assertNull(result);
    }
}

