package com.example.quiz.model;

public interface Visitor {
    void visit(Item item);
    void visit(ItemList itemList);
    void visit(Question question);
    void visit(Answer answer);
}
