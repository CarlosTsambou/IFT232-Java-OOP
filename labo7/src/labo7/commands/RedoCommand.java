package labo7.commands;

public class RedoCommand extends Command {
    private CommandLog log;

    public RedoCommand(CommandLog log) {
        this.log = log;
    }

    @Override
    public void execute() {
        if (log.canRedo()) {
            log.redo();
        }
    }
}