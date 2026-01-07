package application;

import model.entities.Aluno;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Program {
    public static void main(String[] args) {

        List<Aluno> list = new ArrayList<>();
        String path = "c:\\temp\\alunos.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String alunosCsv = br.readLine();
            while (alunosCsv != null) {
                String[] fields = alunosCsv.split(",");
                list.add(new Aluno(fields[0], Double.parseDouble(fields[1])));
                alunosCsv = br.readLine();
            }
            Collections.sort(list);
            for (Aluno aluno : list) {
                System.out.println(aluno);
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
