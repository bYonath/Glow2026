package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.indexing.Indexing;

public class IndexingCommands {

  public static Command runIndexer(Indexing indexing, double value) {
    return Commands.run(
        () -> {
          indexing.run(value);
          //   indexing.runAgi();
        },
        indexing);
  }
}
