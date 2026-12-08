package edu.ec.uce.pa.grupo.u2.pedidos.infraestructure.interceptor;

import edu.ec.uce.pa.grupo.u2.pedidos.domain.model.Auditoria;
import edu.ec.uce.pa.grupo.u2.pedidos.domain.repository.AuditoriaRepository;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor 
@MedirTiempo 
@Priority(Interceptor.Priority.APPLICATION)
public class MedirTiempoInterceptor {

    @Inject 
    private AuditoriaRepository auditoriaRepository;


    @AroundInvoke 
    public Object invocar(InvocationContext context) throws Exception{
    long inicio = System.currentTimeMillis();
        
    Object resultado = context.proceed();
    
        long fin = System.currentTimeMillis();

        System.out.println("tiempo de ejecucion: " + context.getMethod().getName() + ":" + (fin - inicio) + " ms");


        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(context.getMethod().getName());   
        auditoria.setTiempoEjecucion(fin - inicio);
        this.auditoriaRepository.create(auditoria);

        return resultado;
    }
}
