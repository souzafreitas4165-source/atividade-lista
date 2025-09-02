///1) Suponha que você esteja criando um app para anotar os pedidos 
//dos clientes em um restaurante. Seu app precisa de uma lista de 
//pedidos. Os garçons adicionam os pedidos a essa lista e os chefes os 
//retiram da lista. Os garçons colocam os pedidos no final da lista e os 
//chefes retiram os pedidos do começo dela para cozinhá-los. 
//Você usaria um array ou uma lista encadeada para implementar o app? 
//Justifique// 
//Resposta:
Usaria lista encadeada, porque inserir no final e remover do início é rápido, sem precisar deslocar elementos como num array

// 2) Imagine que o Instagram guarda uma lista de usuários. Quando 
//alguém tenta acessá-lo, uma busca é feita pelo nome de usuário. Se o 
//nome da pessoas está na lista, ela pode continuar o acesso. As 
//pessoas usam o Instagram com muita frequência, então existem muitas 
//buscas nessa lista.  
//Presuma que o Instagram use um algoritmo de busca que requer 
//acesso aleatório, sendo que é necessário ser capaz de acessar o meio 
//da lista de nomes instantaneamente. Sabendo disso, você 
//implementaria essa lista usando um array ou uma lista encadeada?
//Resposta:
Usaria array, porque permite acesso direto ao meio da lista, enquanto na lista encadeada teria que percorrer um por um.

//3) As pessoas se inscrevem no Instagram com muita frequência. 
//Suponha que você decida usar um array para armazenar a lista de 
//usuários. Quais as desvantagens de um array em relação às 
//inserções? O que acontece quando você adiciona novos usuários em 
//um array?
//Resposta:
A desvantagem do array é que ele tem tamanho fixo e, ao inserir novos usuários, pode ser necessário criar um array maior e copiar todos os elementos. 
Além disso, inserir no meio exige deslocar os outros elementos, o que é lento.

