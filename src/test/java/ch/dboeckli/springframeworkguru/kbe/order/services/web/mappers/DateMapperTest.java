package ch.dboeckli.springframeworkguru.kbe.order.services.web.mappers;

import org.junit.jupiter.api.Test;

import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

import static org.assertj.core.api.Assertions.assertThat;

class DateMapperTest {

    private final DateMapper dateMapper = new DateMapper();

    @Test
    void asOffsetDateTimeConvertsTimestamp() {
        Timestamp timestamp = Timestamp.valueOf("2020-01-02 03:04:05");

        OffsetDateTime result = dateMapper.asOffsetDateTime(timestamp);

        assertThat(result).isEqualTo(OffsetDateTime.of(2020, 1, 2, 3, 4, 5, 0, ZoneOffset.UTC));
    }

    @Test
    void asOffsetDateTimeReturnsNullForNull() {
        assertThat(dateMapper.asOffsetDateTime(null)).isNull();
    }

    @Test
    void asTimestampConvertsOffsetDateTime() {
        OffsetDateTime offsetDateTime = OffsetDateTime.of(2020, 1, 2, 3, 4, 5, 0, ZoneOffset.UTC);

        assertThat(dateMapper.asTimestamp(offsetDateTime)).isEqualTo(Timestamp.valueOf("2020-01-02 03:04:05"));
    }

    @Test
    void asTimestampReturnsNullForNull() {
        assertThat(dateMapper.asTimestamp(null)).isNull();
    }

}
