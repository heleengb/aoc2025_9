package software.ulpgc.aoc.command;

import software.ulpgc.aoc.model.PointSpace;

public interface AreaCommand {
    long execute(PointSpace space);
}