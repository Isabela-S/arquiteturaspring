package Isabela_S.arquiteturaspring;

import Isabela_S.arquiteturaspring.todos.TodoEntity;
import Isabela_S.arquiteturaspring.todos.TodoValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

//@Lazy - Só será instanciado o Bean quando precisar, definido no Application
@Component
@Scope("singleton")
//@Scope(BeanDefinition.SCOPE_SINGLETON)
//Singleton - Escopo padrão
//Request - Escopo para aplicações web, finaliza quando termina a requisição
//Session - Escopo que registra ações do usuário/ GUARDA ESTADO
//Application - Escopo mais abrangente para aplicações web/ GUARDA ESTADO
public class BeanGerenciado {
    //Beans são instancias de componentes
    //Beans gerenciados pelo Spring

    @Autowired
    private TodoValidator validator;

    public BeanGerenciado(TodoValidator validator){
        this.validator = validator;
    }

    //Spring recomenda que se use o construtor
    public void utilizar(){
        var todo = new TodoEntity();
        validator.validar(todo);
    }

    @Autowired
    public void setValidator(TodoValidator validator){
        this.validator = validator;
    }

}
