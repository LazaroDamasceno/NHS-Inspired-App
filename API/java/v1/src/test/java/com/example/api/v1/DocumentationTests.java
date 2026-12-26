package com.example.api.v1;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;
import org.springframework.modulith.docs.Documenter.DiagramOptions;
import org.springframework.modulith.docs.Documenter.DiagramOptions.DiagramStyle;

class DocumentationTests {

    ApplicationModules modules = ApplicationModules.of(V1Application.class);

    @Test
    void verifyAndGenerateDiagrams() {
        modules.verify();

        var options = DiagramOptions.defaults()
                .withStyle(DiagramStyle.C4);

        new Documenter(modules)
                .writeModulesAsPlantUml(options)
                .writeIndividualModulesAsPlantUml(options)
                .writeModuleCanvases()
                .writeDocumentation();
    }
}
