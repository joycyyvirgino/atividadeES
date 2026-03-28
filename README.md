Smell 1: Encapsulamento inadequado

Os atributos ambiente, timeoutMs e urlApi estavam públicos, ou seja, qualquer parte do sistema podia alterar esses valores diretamente. Isso é um problema porque a classe perde o controle sobre suas próprias configurações e pode acabar ficando inconsistente.

Refatoração aplicada: Encapsulate Field
O que foi feito: os atributos foram tornados private e agora só podem ser acessados por métodos get, garantindo mais controle e segurança sobre os dados.

Smell 2: Primitive Obsession

O ambiente de execução era representado como uma String, com comparações tipo "prod".equals(ambiente). Isso é arriscado porque qualquer erro de digitação pode causar problemas e o código fica menos claro.

Refatoração aplicada: Replace Type Code with Enum
O que foi feito: foi criado um enum Ambiente com os valores DEV e PROD. Assim, o código fica mais seguro, evita erros e fica mais fácil de entender.

Smell 3: Valores mágicos e falta de clareza

Os valores de produção, como 10000 e "https://api.minhaempresa.com", estavam direto dentro do método. Isso deixa o código menos organizado e mais difícil de manter, principalmente se esses valores precisarem mudar depois.

Refatoração aplicada: Extract Method
O que foi feito: a configuração do modo produção foi separada em um método específico (configurarProducao()), deixando o código mais limpo e mais fácil de entender.




Uma alternativa seria criar uma classe separada (como AmbienteConfig) para cada ambiente. 
Porém, como o sistema é simples e só trabalha com dois ambientes (DEV e PROD), usar enum foi uma solução mais prática e direta. 
Criar várias classes acabaria deixando o código mais complexo sem trazer um benefício real nesse caso.