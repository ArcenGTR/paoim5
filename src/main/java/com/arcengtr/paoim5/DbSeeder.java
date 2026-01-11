package com.arcengtr.paoim5;

import com.arcengtr.paoim5.enums.HorseCondition;
import com.arcengtr.paoim5.enums.HorseType;
import com.arcengtr.paoim5.models.Horse;
import com.arcengtr.paoim5.models.Rating;
import com.arcengtr.paoim5.models.Stable;
import com.arcengtr.paoim5.repositories.StableRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

//@Configuration
public class DbSeeder {

    @Bean
    public CommandLineRunner initDB(StableRepository stableRepository) throws Exception {
        return arg -> {
            Map<String, Stable> stablesMap = new HashMap<>();

            stablesMap.put("Elite Stallions", Stable.builder()
                    .stableName("Elite Stallions")
                    .maxCapacity(10)
                    .build());

            stablesMap.put("Morning Dew", Stable.builder()
                    .stableName("Morning Dew")
                    .maxCapacity(5)
                    .build());

            stablesMap.put("Golden Horseshoe", Stable.builder()
                    .stableName("Golden Horseshoe")
                    .maxCapacity(8)
                    .build());

            stablesMap.forEach((name, stable) -> {
                int horseCount = 3 + (int) (Math.random() * 3);

                for (int i = 1; i <= horseCount; i++) {
                    Horse horse = Horse.builder()
                            .name(name + " - " + i)
                            .breed("Thoroughbred")
                            .type(i % 2 == 0 ? HorseType.GORACOKRWISTY : HorseType.ZIMNOKRWISTY)
                            .status(HorseCondition.ZDROWY)
                            .age(2 + i)
                            .price(5000.0 + (i * 500))
                            .weight(450.0 + (i * 20))
                            .lastCheckupDate(LocalDate.now().minusDays(i * 10L))
                            .build();

                    for (int r = 1; r <= 2; r++) {
                        Rating rating = Rating.builder()
                                .value(4 + (r % 2))
                                .description("Great performance #" + r)
                                .date(LocalDate.now().minusDays(r))
                                .horse(horse)
                                .build();
                        horse.getRatings().add(rating);
                    }

                    stable.addHorse(horse);
                }
            });

            stableRepository.saveAll(stablesMap.values());

            System.out.println("DB is initialized");
        };
    }
}
