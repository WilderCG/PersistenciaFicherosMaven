package ficheros1;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class E3JustificadorTextos {
    public static void main(String[] args) throws Exception {
        String content = Files.readString(Path.of("archivos", "nio1", "raw_text.txt")).replace("\n", " ");
        String[] words = content.split("\\s+");
        List<String> justifiedText = new ArrayList<>();

        int i = 0, maxWidth = 80;
        while (i < words.length) {
            int j = i + 1, lineLength = words[i].length();
            while (j < words.length && lineLength + words[j].length() + (j - i) <= maxWidth) {
                lineLength += words[j].length();
                j++;
            }

            int diff = maxWidth - lineLength;
            int numberOfWords = j - i;
            StringBuilder builder = new StringBuilder(words[i]);

            if (numberOfWords == 1 || j >= words.length) { // Última línea o una sola palabra
                for (int k = i + 1; k < j; k++) builder.append(" ").append(words[k]);
                while (builder.length() < maxWidth) builder.append(" ");
            } else { // Justificar espacios
                int spaces = diff / (numberOfWords - 1);
                int extraSpaces = diff % (numberOfWords - 1);
                for (int k = i + 1; k < j; k++) {
                    builder.append(" ".repeat(spaces + (extraSpaces-- > 0 ? 1 : 0)));
                    builder.append(words[k]);
                }
            }
            justifiedText.add(builder.toString());
            i = j;
        }
        Files.write(Path.of("archivos", "nio1", "justified.txt"), justifiedText);
    }
}

// Vale, este es chunguillo... aquí os lo dejo, para que lo penséis... algo parecido saldrá en el examen...
// ¡¡Quién avisa no es traidor!! O sí ;)