package com.epam.danylokubota.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import com.epam.danylokubota.models.Resource;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

@DataJpaTest
class ResourceRepositoryIntegrationTest {

    @Autowired
    private ResourceRepository repository;

    @Test
    void saveAndFindEntity() {
        var r = new Resource();
        r.setResourceName("abc");
        var saved = repository.save(r);

        var found = repository.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getResourceName()).isEqualTo("abc");
    }
}
