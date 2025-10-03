public class Main {
    public static void main(String[] args) {
        ListaTarefas listaTarefas = new ListaTarefas();

        System.out.println("Número de tarefas: "+listaTarefas.obterNumeroToralTarefas());

        listaTarefas.adicionarTarefa("Tarefa 1");
        listaTarefas.adicionarTarefa("Tarefa 1");
        listaTarefas.adicionarTarefa("Tarefa 2");
        listaTarefas.adicionarTarefa("Tarefa 3");

        System.out.println("Número de tarefas: "+listaTarefas.obterNumeroToralTarefas());

        listaTarefas.removerTarefa("Tarefa 1");

        System.out.println("Número de tarefas: "+listaTarefas.obterNumeroToralTarefas());

        listaTarefas.obterDescricoesTarefas();
    }
}
