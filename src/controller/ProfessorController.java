package controller;

import model.Professor;
import service.ProfessorService;



public class ProfessorController {
    private ProfessorService professorService = new ProfessorService();

    public void cadastrarProfessor(Professor professor) {
        professorService.cadastrarProfessor(professor);
    }

    public void atualizarProfessor(String nome, String novoNome) {
        professorService.atualizarProfessor(nome, novoNome);
    }
    public void deletarProfessor(String nome) {
        professorService.deletarProfessor(nome);
    }
}