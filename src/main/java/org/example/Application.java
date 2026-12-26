package org.example;


import org.example.model.Task;
import org.example.service.impl.TaskListImpl;
import java.util.Scanner;

public class Application {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        TaskListImpl task = new TaskListImpl();
        String name;
        String description;
        long id;
        int i;

        do{
            System.out.printf("1 - Criar tarefas\n" +
                    "2 - Listar Todas as tarefas\n" +
                    "3 - Buscar tarefas por Id\n" +
                    "4 - completar tarefa\n" +
                    "5 - Deletar tarefa\n" +
                    "0 - Sair\n" +
                    ">>>");
            i = sc.nextInt();
            sc.nextLine();
            switch (i){
                case 1:
                    System.out.print("Nome da tarefa: ");
                    name = sc.nextLine();
                    System.out.print("Descrição da tarefa: ");
                    description = sc.nextLine();
                    task.createTask(name, description);
                    break;
                case 2:
                    Iterable<Task> taskList = task.findAll();
                    taskList.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Digite o Id da tarefa que deseja buscar: ");
                    id = sc.nextLong();
                    sc.nextLine();
                    task.findById(id);
                    break;
                case 4:
                    System.out.println("Digite o Id da tarefa que deseja completar: ");
                    id = sc.nextLong();
                    sc.nextLine();
                    task.completeTask(id);
                    break;
                case 5:
                    System.out.println("Digite o Id da tarefa que deseja remover: ");
                    id = sc.nextLong();
                    sc.nextLine();
                    task.deleteTask(id);
                    break;
                case 0:
                    System.out.println("Saindo!");
                    break;
            }
        }while(i !=0);

    }
}