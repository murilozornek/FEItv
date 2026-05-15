# FEItv
## 1.Introdução:

O projeto FEItv  foi desenvolvido como atividade da disciplina Arquitetura de Software e Programação Orientada a Objetos, com o objetivo de  construir uma plataforma de informações sobre vídeos, como filmes  e séries. A proposta do sistema é se inspirar em plataformas de streaming , como Netflix e Youtube, mas sem a necessidade de reproduzir os vídeos. O foco principal está no cadastro, busca, organização e interação do usuário com os conteúdos disponíveis.

O sistema foi desenvolvido utilizando a linguagem Java, com interface gráfica construída em Swing, conexão com banco de dados por meio de JDBC e persistência dos dados em PostgreSQL. Além disso, o projeto tem a separação em camadas baseada no padrão MVC, organizando os papéis de cada camada: Model, View e Controller.

A aplicação permite que o usuário realize cadastro, faça login, busque vídeos pelo nome, visualize informações dos vídeos buscados, curta e descurta vídeos, gerencie playlists e visualize os vídeos curtidos.

## 2.Estrutura do Projeto:

O projeto foi organizado em pacotes para facilitar a manutenção e a compreensão do código.

### Model:

A camada Model contém as classes que representam os principais objetos do sistema. As principais classes são:
 - Usuario : representa o usuário cadastrado no sistema
 - Video : classe abstrata que representa um vídeo de forma geral.
 - Filme : classe que herda de Video e representa vídeos do tipo filme.
 - Serie : classe que herda de Video e representa vídeos do tipo série.
 - Situacao : interface utilizada para representar o status da série
 - PlayList : representa uma lista de reprodução criada pelo usuário.

A classe Video foi definida como abstrata, pois não faz sentido criar diretamente um vídeo genérico. No sistema, o vídeo sempre será um Filme ou uma Serie. Dessa forma foi aplicado o conceito de herança.

A classe Serie também implementa a interface Situacao, permitindo que uma série tenha um status, como Não iniciada ou Em andamento.

### View:

A camada View contém as telas desenvolvidas  em Java Swing, utilizando os formulários JFrame do NetBeans.
As principais telas são:
 - JanelaInicial: primeira tela do sistema, na qual o usuário pode escolher entre fazer login ou realizar um novo cadastro
 - JanelaCadastro: tela  utilizada para cadastrar um novo usuário.
 - JanelaLogin: tela utilizada para o usuário realizar o login com os seus dados cadastrados.
 - JanelaLogado: tela principal após o login, na qual o usuário pode acessar as principais funcionalidades do projeto.
 - JanelaBuscar: tela utilizada para pesquisar vídeos pelo nome.
 - JanelaInformacao: tela que mostra as informações do vídeo selecionado.
 - JanelaPlaylist: tela utilizada para visualizar e gerenciar as playlists criadas pelo usuário. 
 - JanelaPlaylistInfo: tela que exibe os vídeos adicionados em uma playlist específica.
 - JanelaVideosCurtidos: tela que exibe os vídeos curtidos pelo usuário.

 Cada tela possui botões, labels, painéis responsáveis pela interação com o usuário. Por exemplo, ao clicar em um vídeo encontrado na busca, a tela de informações é aberta com os dados daquele vídeo.

### Controller:

 A camada Controller é responsável por controlar as ações realizadas pelo usuário nas telas e fazer a comunicação entre a interface gráfica, as regras do sistema e o banco de dados.
Os principais controllers utilizados foram:
 - ControleCadastro
 - ControleLogin
 - ControleLogado
 - ControleBuscar
 - ControleBuscarInfo
 - ControlePlaylist
 - ControlePlaylistInfo
 - ControleVideosCurtidos

Esses controllers auxiliam na organização do sistema, separando a parte visual da lógica de funcionamento.

### DAO:

A camada DAO foi utilizada para fazer a comunicação direta com o banco de dados. Nela ficam os métodos responsáveis por salvar, buscar e remover informações no PostgreSQL.
As principais classes DAO são:
 - UsuarioDAO
 - VideoDAO
 - PlaylistDAO

Essas classes organizam o acesso aos dados dos usuários, vídeos, curtidas e playlists, mantendo a comunicação com o banco separada das telas e dos controllers.

### Imagens

O projeto também possui uma pasta destinada ao armazenamento das imagens utilizadas nos cards dos vídeos.

Essas imagens representam visualmente os filmes e séries cadastrados no sistema, sendo exibidas nas telas de busca, vídeos curtidos e informações das playlists. O caminho de cada imagem fica salvo no banco de dados, permitindo que o sistema carregue a imagem correta de acordo com o vídeo selecionado.

## 3.Funcionalidades do sistema

### Cadastro de Usuário:

O sistema permite o cadastro de novos usuários. As informações são enviadas para o banco de dados e ficam salvas, garantindo que os dados não sejam perdidos ao fechar o programa.

### Login do Usuário:

Após o cadastro, o usuário pode realizar o login. O sistema verifica se os dados informados existem no banco de dados. Caso estejam corretos, o usuário é direcionado para a tela principal(JanelaLogado). Caso estejam incorretos, aparecerá uma mensagem informando que o login não foi efetuado.

### Buscar Vídeo pelo Nome:

Na tela principal, o usuário pode escolher a opção de buscar vídeo pelo nome. A busca utiliza o banco de dados para localizar filmes e séries cujo título seja semelhante ao texto digitado.

Os resultados são exibidos em formato de cards, mostrando a imagem do vídeo. Ao clicar em um vídeo, o usuário pode abrir a tela de informações.

### Listar Informações dos Vídeos:

Ao selecionar um vídeo, o sistema abre a tela JanelaInformação, exibindo dados como:
 - Título
 - Gênero
 - Ano
 - Duração
 - Temporadas, no caso de séries;
 - Episódios, no caso de séries
 - Status da série
   
Além das informações do vídeo, essa tela também possui os botões de curtir e descurtir, permitindo que o usuário interaja com conteúdo visualizado.  

Quando o vídeo é um filme, os campos de temporadas, episódios e status ficam ocultos. Quando o vídeo é uma série, essas informações aparecem normalmente.

### Curtir e Descurtir Vídeos:

O sistema permite que o usuário curta e descurta vídeos pela tela 'JanelaInformacao'. Quando o usuário clica em curtir, o sistema salva essa curtida na tabela 'curtida', associando o nome do usuário ao ID do vídeo.

Também foi implementada a opção de descurtir, que remove a curtida do banco de dados. Essa funcionalidade serve como base para a tela de vídeos curtidos e para o status das séries.

### Vídeos Curtidos:

Foi criada uma tela específica para exibir todos os vídeos curtidos pelo usuário logado.
Nessa tela, aparecem apenas as imagens dos vídeos curtidos. O sistema busca no banco todos os vídeos associados ao usuário na tabela 'curtida'.

### Gerenciamento de Playlists:

O usuário pode gerenciar listas de reprodução de vídeos favoritos. No sistema, essas listas são chamadas de playlists.
Foram implementadas as seguintes operações:
 - Criar playlist
 - Visualizar playlists criadas
 - Abrir informações de uma playlist
 - Excluir playlist
 - Adicionar vídeo à playlist
 - Remover vídeo da playlist

As playlists são salvas no banco de dados e ficam associadas ao usuário logado, garantindo que as informações não sejam perdidas ao fechar o sistema.

### Adicionar Vídeo à Playlist:

Dentro da tela de informações da playlist, o usuário pode clicar no botão "+" para adicionar um vídeo. O sistema abre a tela de busca, permitindo que o usuário encontre o vídeo desejado e o adicione à playlist.

### Remover Vídeo da Playlist:

Para remover um vídeo, o usuário seleciona o vídeo dentro da playlist e clica no botão  "-". O sistema remove o vídeo da lista no banco de dados e atualiza a tela automaticamente.

### Status da Série:

Foi implementado um status para séries usando a interface Situacao.
A regra usada foi:
 - Se a série ainda não foi curtida pelo usuário, o status aparece como Não iniciada.
 - Se a série foi curtida, o status aparece como Em andamento
Essa funcionalidade foi aplicada apenas para séries. Filmes não exibem status.

## 4. Banco de Dados:

O banco de dados PostgreSQL foi utilizado para armazenar todas as informações do sistema.
Foram utilizadas as tabelas para armazenar:
 - usuario
 - videos
 - serie
 - curtida
 - playlist
 - lista_video

A tabela 'videos' armazena dados gerais, como título, gênero, tipo, duração, ano e imagem, enquanto a tabela 'serie' guarda informações específicas, como temporadas e episódios.

A tabela 'usuario' armazena os dados dos usuários cadastrados no sistema. A tabela 'curtida' registra quais vídeos foram curtidos por cada usuário, relacionando o nome do usuário ao vídeo escolhido.

As tabelas 'playlist' e 'lista_video' são utilizadas para o gerenciamento das listas de reprodução. A tabela 'playlist' armazena as listas criadas pelos usuários, enquanto a tabela 'lista_video' relaciona os vídeos adicionados em cada lista.

   

   





