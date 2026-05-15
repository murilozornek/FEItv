# FEItv
1.Introdução:
O projeto FEItv  foi desenvolvido como atividade da disciplina Arquitetura de Software e Programação Oreientada a Obejtos, com o objetivo de  construir uma plataforma de informações sobre vídeos, como filmes  e séries. A proposta do sistema é se inspirar em plataformas de streaming , como Netflix e Youtube, mas sem a necessidade de reproduzir os vídeos. O foco principal está no cadastro, busca , organização e interação do usuario com os conteúdos disponívies.

O sistema foi desenvolvido utilizando a linguagem Java, com interface gráfica construída em Swing, conexão com banco de dados por meio de JDBC e persistência dos dados em PostgreSQL. Além disso, o projeto tem a separação em camadas baseada no padrão MVC, organizando os papéis de cada camada: Model, View e Controller.

A aplicação permite que o usuário realiza cadastro, faça login, busque vídeos pelo nome, visualize informações dos vídeos buscados, curta e descurta vídeos, gerencie playlists e visualize os vídeos curtidos.

2.Estrutura do Projeto:
o projeto foi organizado em pacotes para facilitar a manutenção e a compreensão do código.

Model:
A camada Model contém as classes que representam os principais objetos do sistema. As principais classes são:
 - Usuario : representa o usuário cadastrado no sistema
 - Video : classe abstrata que representa um vídeo de forma geral.
 - Filme : classe que herda de Video e representa vídeos do tipo filme.
 - Serie : classe que herda de Video e representa vídeos do tipo série.
 - Situacao : interface utilizada para representar o status da série
 - PlayList : representa uma lista de reprodução criada pelo usuário.

A classe Video foi definida como abstrat, pois não faz sentido criar diretamente um vídeo genérico. No sistema, o vídeo sempre será um Filme ou uma Serie. Dessa forma foi aplicado o conceito de herança.

A classe Serie também implementa a interface Situacao, permitindo que uma série tenha um status, como Não iniciada ou Em andamento.
