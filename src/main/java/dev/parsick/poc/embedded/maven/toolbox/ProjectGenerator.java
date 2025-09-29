package dev.parsick.poc.embedded.maven.toolbox;

import eu.maveniverse.maven.toolbox.plugin.hello.AddManagedDependency;
import eu.maveniverse.maven.toolbox.plugin.hello.NewProject;
import eu.maveniverse.maven.toolbox.shared.ToolboxCommando;
import eu.maveniverse.maven.toolbox.shared.output.LoggerOutput;
import eu.maveniverse.maven.toolbox.shared.output.Output;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import picocli.CommandLine;

import java.nio.file.Paths;

@Component
public class ProjectGenerator {
    public int generate() {

        NewProject newProjectCommand = new NewProject();
        newProjectCommand.setCwd(Paths.get("./target"));
        CommandLine commandLine = new CommandLine(newProjectCommand);
        int result = commandLine.execute("com.example:new-project");
        if (result != 0) {
            return result;
        }

        AddManagedDependency addManagedDependencyCommand = new AddManagedDependency();
        addManagedDependencyCommand.setCwd(Paths.get("./target"));
        commandLine = new CommandLine(addManagedDependencyCommand);
        result = commandLine.execute("common-io:common-io:2.1");
        return result;
    }
}
