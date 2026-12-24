package com.techframer.oldstyle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void tasksAreWrittenAsJson() {
        assertEquals("[\"Buy bread\",\"Learn Maven\"]", App.tasksAsJson());
    }
}
