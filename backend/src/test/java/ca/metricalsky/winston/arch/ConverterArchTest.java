package ca.metricalsky.winston.arch;

import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import org.mapstruct.Mapper;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

@AnalyzeMainClasses
public class ConverterArchTest {

    @ArchTest
    private final ArchRule convertersAreAnnotatedWithComponent = classes()
            .that().implement(Converter.class)
            .should().beAnnotatedWith(Component.class)
            .orShould().beAnnotatedWith(Mapper.class);
}
