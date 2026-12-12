**Sistema de Escala de Acólitos**  
Programa desktop em Java para organizar a escala de acólitos de uma paróquia: quem serve em cada missa ou celebração, em qual comunidade e com qual função.  
Projeto final da disciplina Programação Orientada a Objetos I.  
**Funcionalidades**  
- Cadastro de **comunidades**, **acólitos**, **eventos** (missas e celebrações) e **escalas mensais**, com inclusão, alteração e exclusão  
- **Escala de acólitos**: cada registro diz qual acólito serve em qual evento, com qual função e em qual escala mensal  
- Os dados ficam gravados em arquivos de texto e continuam lá quando o programa é fechado  
- Regras de negócio:  
  - o mesmo acólito não pode ser escalado em dois eventos na mesma data e hora  
  - não é possível excluir um registro que ainda é usado por outro, como uma comunidade que tem eventos  
- Datas e horas são conferidas ao salvar; datas inexistentes, como 31/02, são recusadas  
**Como executar**  
É preciso ter o **JDK 25** instalado.  
**Pelo NetBeans:** abra a pasta do projeto em *File > Open Project* e clique em *Run*.  
**Pelo terminal**, a partir da pasta raiz do projeto:  
```  
mvn compile  
 java -cp target/classes escalaacolitos.Main  
   
```  
O programa deve ser executado a partir da **pasta raiz** do projeto, porque lê os arquivos em `dados/` por caminho relativo.  
O repositório já traz dados de exemplo, todos fictícios, para o programa abrir com registros.  
**Como usar**  
A janela principal mostra a escala. Por ela é possível:  
- incluir, alterar ou excluir uma escalação com **Novo**, **Alterar** e **Excluir**  
- abrir os outros cadastros pelos botões **Cad. eventos**, **Cad. acólitos**, **Cad. comunidades** e **Cad. escalas**  
Para escalar alguém, é preciso ter antes ao menos uma escala mensal, um evento e um acólito cadastrados. Para cadastrar um evento, é preciso ter uma comunidade.  
**Organização**  
```  
src/main/java/escalaacolitos/  
 ├── Main.java          abre a janela principal  
 ├── model/             entidades: Comunidade, Acolito, Escala, Evento, ItemEscala  
 ├── dao/               interfaces DAO e DaoFactory  
 │   └── txtfile/       implementações que leem e gravam os arquivos .txt  
 ├── service/           regras de negócio (RegrasEscala)  
 ├── view/              telas: FrameTabela*, FrameRegistro* e *TableModel  
 └── util/              constantes e interfaces auxiliares  
 dados/                 arquivos .txt com os registros  
 docs/                  diagramas do banco de dados  
   
```  
As telas nunca acessam os arquivos diretamente: pedem os dados a `DaoFactory.getDefaultDaoFactory()`, seguindo o padrão Data Access Object do projeto de exemplo da disciplina.  
**Modelo de dados**  
O sistema implementa 5 entidades e 4 relacionamentos:  
```  
erDiagram  
     COMUNIDADE ||--o{ EVENTO : "tem"  
     EVENTO ||--o{ ITEM_ESCALA : "recebe"  
     ACOLITO ||--o{ ITEM_ESCALA : "serve em"  
     ESCALA ||--o{ ITEM_ESCALA : "agrupa"  
   
     COMUNIDADE {  
         int id  
         string nome  
         string rua  
         string bairro  
     }  
     ACOLITO {  
         int id  
         string nome  
         date data_nasc  
     }  
     EVENTO {  
         int id  
         int id_comunidade  
         string descricao  
         date data  
         time hora  
         string celebrante  
     }  
     ESCALA {  
         int id  
         int mes  
         int ano  
     }  
     ITEM_ESCALA {  
         int id  
         int id_escala  
         int id_evento  
         int id_acolito  
         string funcao  
     }  
   
```  
Cada entidade é gravada em um arquivo de `dados/`, com um campo por linha:  
```  
[Número de registros]  
 2  
 [Registros]  
 0                       ← id do primeiro registro  
 Comunidade São José     ← demais campos, um por linha  
 ...  
   
```  
Os relacionamentos são gravados pelo id do registro relacionado.  
O modelo completo, planejado antes da implementação, está em [`docs/modelo-conceitual-bd.png` e](docs/modelo-conceitual-bd.png "docs/modelo-conceitual-bd.png") [`docs/modelo-logico-bd.png`.](docs/modelo-logico-bd.png "docs/modelo-logico-bd.png")  
**Limitações e próximos passos**  
- Ainda não implementados, embora estejam no modelo completo: Paróquia, Pastoral, Coordenador, Cidade e UF  
- O tipo do acólito (comum ou cerimoniário) e o tipo do evento (missa ou celebração) ainda não são gravados  
- No modelo completo, um item de escala pode ter vários acólitos; aqui, cada item tem um acólito, e uma missa com três acólitos tem três itens  
- As telas foram escritas em código e não têm arquivos `.form`, então não abrem no editor visual do NetBeans  
- Não há testes automáticos  
**Créditos**  
- Autoria: Alícia Maria Zanette Moreira  
- Professor: Alexandre Romanelli  
- A estrutura de DAOs e de telas segue o projeto de exemplo [PetShop, da disciplina](https://github.com/alexandre-romanelli/poo "https://github.com/alexandre-romanelli/poo")  
- Partes do código foram escritas com auxílio de IA (Claude, da Anthropic) e revisadas pela autora.  
