package com.mtspadda.transit.gtfs.row;


import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.StringReader;
import java.io.UncheckedIOException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CsvFieldsTest {

    @Test
    void returnValueWhenColumnIsFilled() {
        CSVRecord record = firstRecord("""
                stop_id,stop_code
                S1,123
                """);

        assertThat(CsvFields.optional(record, "stop_code")).isEqualTo("123");
    }




    /** Reads a shot CSV **/
    private static CSVRecord firstRecord(String csv) {
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        try (CSVParser parser = format.parse(new StringReader(csv))) {
            return parser.getRecords().getFirst();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

}
