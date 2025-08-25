package com.bakhman.tokencounter;

import com.knuddels.jtokkit.Encodings;
import com.knuddels.jtokkit.api.Encoding;
import com.knuddels.jtokkit.api.EncodingRegistry;
import com.knuddels.jtokkit.api.EncodingType;

import java.util.List;

public class TokenCounter {

    // Замените эти строки своими текстами
    private static final String QUESTION = """
            Спасибо, на сегодня пока все. Продолжу другой чат. Этот чат мне лучше удалить или оставить?
            """;

    private static final String ANSWER = """
            Разницы нет. Удаление чата влияет только на то, что он не будет отображаться у вас в списке. Для работы со мной это не имеет значения — контекст всё равно обнуляется при начале нового диалога.
            Если хотите порядок в списке — удалите. Если хотите сохранить историю для себя — оставьте.
            """;

    public static void main(String[] args) {
        // Токенизатор cl100k_base (модели GPT-4/3.5/5)
        EncodingRegistry registry = Encodings.newDefaultEncodingRegistry();
        Encoding enc = registry.getEncoding(EncodingType.CL100K_BASE);

        printCount("Вопрос", QUESTION, enc);
        printCount("Ответ", ANSWER, enc);

        int total = enc.encode(QUESTION).size() + enc.encode(ANSWER).size();
        System.out.println("Итого (вопрос + ответ): " + total + " токенов");
    }

    private static void printCount(String label, String text, Encoding enc) {
        List<Integer> tokens = enc.encode(text);
        System.out.println(label + ": " + tokens.size() + " токенов");
    }
}
