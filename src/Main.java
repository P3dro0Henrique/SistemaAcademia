import java.util.ArrayList;
import java.util.List;

class Aluno {
    String nome;
    String matricula;

    public Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public void exibirInfo() {
        System.out.println("Aluno: " + nome + " | Matrícula: " + matricula);
    }
}

class Professor {
    String nome;
    String especialidade;

    public Professor(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public void exibirInfo() {
        System.out.println("Professor: " + nome + " | Especialidade: " + especialidade);
    }
}

class Agendamento {
    Aluno aluno;
    Professor professor;
    String horario;

    public Agendamento(Aluno aluno, Professor professor, String horario) {
        this.aluno = aluno;
        this.professor = professor;
        this.horario = horario;
    }

    public void exibirAgendamento() {
        System.out.println("Agendamento -> Aluno: " + aluno.nome + " | Professor: " + professor.nome + " | Horário: " + horario);
    }
}

public class Main {
    public static void main(String[] args) {
        List<Aluno> alunos = new ArrayList<>();
        List<Professor> professores = new ArrayList<>();
        List<Agendamento> agendamentos = new ArrayList<>();

        Aluno a1 = new Aluno("Pedro Henrique", "A001");
        Professor p1 = new Professor("Carlos Silva", "Musculação");

        alunos.add(a1);
        professores.add(p1);

        Agendamento ag1 = new Agendamento(a1, p1, "10:00 - Segunda-feira");
        agendamentos.add(ag1);

        System.out.println("=== Lista de Alunos ===");
        for (Aluno a : alunos) {
            a.exibirInfo();
        }

        System.out.println("\n=== Lista de Professores ===");
        for (Professor p : professores) {
            p.exibirInfo();
        }

        System.out.println("\n=== Agendamentos ===");
        for (Agendamento ag : agendamentos) {
            ag.exibirAgendamento();
        }
    }
}