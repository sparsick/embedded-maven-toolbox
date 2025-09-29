package dev.parsick.poc.embedded.maven.toolbox;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MyCommandLineRunner implements CommandLineRunner {


    private final ProjectGenerator projectGenerator;

    public MyCommandLineRunner(ProjectGenerator projectGenerator) {
        this.projectGenerator = projectGenerator;
    }

    @Override
    public void run(String... args) throws Exception {
        int exitResult = projectGenerator.generate();

        if(exitResult == 0){
            System.out.println("Successfully generated project");
        }

    }
}
