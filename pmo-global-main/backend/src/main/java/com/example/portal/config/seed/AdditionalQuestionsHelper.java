package com.example.portal.config.seed;

import com.example.portal.certification.Certification;
import com.example.portal.question.Question;
import com.example.portal.question.QuestionDifficulty;
import com.example.portal.question.QuestionOption;
import com.example.portal.question.QuestionType;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Classe auxiliar para gerar questões genéricas adicionais para todas as certificações
 * Estas questões adicionam volume ao banco de dados para fins de teste
 */
public class AdditionalQuestionsHelper {

    /**
     * Gera questões genéricas adicionais para qualquer certificação
     * Estas questões são propositadamente genéricas para adicionar volume
     */
    public static List<Question> generateAdditionalQuestions(Certification certification, int count) {
        List<Question> questions = new ArrayList<>();
        
        for (int i = 1; i <= count; i++) {
            questions.add(generateQuestion(certification, i));
        }
        
        return questions;
    }
    
    private static Question generateQuestion(Certification certification, int index) {
        // Alterna entre tipos de questões
        QuestionType type = switch (index % 3) {
            case 0 -> QuestionType.SINGLE_CHOICE;
            case 1 -> QuestionType.MULTIPLE_CHOICE;
            default -> QuestionType.TRUE_FALSE;
        };
        
        // Alterna entre dificuldades
        QuestionDifficulty difficulty = switch (index % 3) {
            case 0 -> QuestionDifficulty.EASY;
            case 1 -> QuestionDifficulty.MEDIUM;
            default -> QuestionDifficulty.HARD;
        };
        
        Set<String> tags = Set.of("test", "generated", "practice");
        
        Question question = Question.builder()
            .certification(certification)
            .type(type)
            .difficulty(difficulty)
            .domain("")
            .active(true)
            .tags(new HashSet<>(tags))
            .options(new ArrayList<>())
            .build();
        
        // Gera conteúdo baseado no tipo
        switch (type) {
            case SINGLE_CHOICE -> {
                question.setContent(String.format("Sample single choice question %d: What is an important consideration in project management?", index));
                question.setExplanation("This tests understanding of project management principles.");
                addSingleChoiceOptions(question, index);
            }
            case MULTIPLE_CHOICE -> {
                question.setContent(String.format("Sample multiple choice question %d: Which practices improve project outcomes?", index));
                question.setExplanation("Multiple factors contribute to project success.");
                addMultipleChoiceOptions(question, index);
            }
            case TRUE_FALSE -> {
                question.setContent(String.format("Sample true/false question %d: Effective communication is essential for project success.", index));
                question.setExplanation("Communication is fundamental to project management.");
                addTrueFalseOptions(question, index);
            }
        }
        
        return question;
    }
    
    private static void addSingleChoiceOptions(Question question, int index) {
        String[] options = {
            String.format("Option A for question %d - Correct answer", index),
            String.format("Option B for question %d - Incorrect", index),
            String.format("Option C for question %d - Incorrect", index),
            String.format("Option D for question %d - Incorrect", index)
        };
        
        for (int i = 0; i < options.length; i++) {
            QuestionOption option = QuestionOption.builder()
                .question(question)
                .text(options[i])
                .correct(i == 0) // Primeira opção sempre correta
                .displayOrder(i)
                .explanation(i == 0 ? "This is the correct answer." : "This is not correct.")
                .build();
            question.getOptions().add(option);
        }
    }
    
    private static void addMultipleChoiceOptions(Question question, int index) {
        String[] options = {
            String.format("Option A for question %d - Correct", index),
            String.format("Option B for question %d - Also correct", index),
            String.format("Option C for question %d - Incorrect", index),
            String.format("Option D for question %d - Incorrect", index)
        };
        
        for (int i = 0; i < options.length; i++) {
            QuestionOption option = QuestionOption.builder()
                .question(question)
                .text(options[i])
                .correct(i < 2) // Primeiras duas corretas
                .displayOrder(i)
                .explanation(i < 2 ? "This is a correct answer." : "This is not correct.")
                .build();
            question.getOptions().add(option);
        }
    }
    
    private static void addTrueFalseOptions(Question question, int index) {
        String[] options = {"True", "False"};
        boolean correctAnswer = (index % 2) == 0; // Alterna entre True e False
        
        for (int i = 0; i < options.length; i++) {
            QuestionOption option = QuestionOption.builder()
                .question(question)
                .text(options[i])
                .correct((i == 0) == correctAnswer)
                .displayOrder(i)
                .build();
            question.getOptions().add(option);
        }
    }
}
