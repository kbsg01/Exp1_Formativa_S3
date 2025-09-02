
package command;

import java.util.ArrayDeque;
import java.util.Queue;


/**
 * Clase Invoker que gestiona la cola de comandos a ejecutar.
 * Forma parte del patrón Command, permitiendo encolar y ejecutar comandos de manera ordenada.
 */
public class Invoker {

    /**
     * Cola de comandos pendientes por ejecutar.
     */
    private final Queue<ICommand> cola = new ArrayDeque<>();

    /**
     * Encola un comando para su posterior ejecución.
     * @param command Comando a encolar.
     */
    public void encolar(ICommand command){
        cola.add(command);
    }

    /**
     * Ejecuta todos los comandos encolados en orden de llegada.
     */
    public void ejecutarComandos(){
        while(!cola.isEmpty()){
            cola.poll().ejecutar();
        }
    }
}
