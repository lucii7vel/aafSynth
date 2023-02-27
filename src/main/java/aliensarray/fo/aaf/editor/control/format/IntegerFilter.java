package aliensarray.fo.aaf.editor.control.format;

import javafx.scene.control.TextFormatter;

import java.util.function.UnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class IntegerFilter implements UnaryOperator<TextFormatter.Change>{

    private static final Pattern pattern = Pattern.compile("-?[0-9]*");

    @Override
    public TextFormatter.Change apply(TextFormatter.Change change){

        final Matcher matcher = pattern.matcher(change.getControlNewText());
        if(!matcher.matches()) change.setText("");
        return change;

    }

}
