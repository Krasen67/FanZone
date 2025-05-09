package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.StadiumEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import javax.persistence.Entity;
import javax.persistence.EntityManager;

@ExtendWith(SpringExtension.class)
@DataJpaTest
public class StadiumRepositoryIT {

    @Autowired
    private StadiumRepository stadiumRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    public void findById(){
        StadiumEntity stadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        entityManager.persist(stadium);

        StadiumEntity found = stadiumRepository.findById(stadium.getId()).get();

        Assertions.assertNotNull(found);
        Assertions.assertEquals(stadium.getId(), found.getId());
        Assertions.assertEquals(stadium.getName(), found.getName());
        Assertions.assertEquals(stadium.getLocation(), found.getLocation());
        Assertions.assertEquals(stadium.getCapacity(), found.getCapacity());

    }

}
