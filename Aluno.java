import java.util.UUID;

public class Aluno {
    
    //propriedades

    private String endereco;        
    private int idade;
    private String nome;
    private UUID uuid;

    //Construtores

    public Aluno(){

        this.endereco = "";
        this.idade = 0;
        this.nome = "";
        this.uuid = UUID.randomUUID();
        
    }

    public Aluno(String nome, int idade, String endereco){

        setNome(nome);
        setIdade(idade);
        setEndereco(endereco);
        this.uuid = UUID.randomUUID();
       
        
    }

    //Getters e Setters

    public String getEndereco(){

        return this.endereco;

    }

    public int getIdade(){

        return this.idade;

    }

    public String getNome(){

        return this.nome;

    }

    public UUID getUuid(){

        return this.uuid;

    }

    public void setEndereco(String endereco){

        this.endereco = endereco;

    }

    public void setIdade(int idade){

        this.idade = idade;

    }

    public void setNome(String nome){

        this.nome = nome;

    }

    public void setUuid(UUID uuid){

        this.uuid = uuid;

    }

}
