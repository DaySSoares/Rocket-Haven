/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.rockhaven.controller;

import com.rockhaven.DAO.EventoDAO;
import com.rockhaven.model.Evento;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.stream.Collectors;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author souza
 */
public class Gerenciar_eventosController extends BaseController implements Initializable {

    @FXML
    private ImageView img_sair;
    @FXML
    private VBox container_eventos;
    @FXML
    private HBox hbox_graficos;
    @FXML
    private ScrollPane pane_eventos;
    @FXML
    private TextField txt_search;
    @FXML
    private TextField txt_data;
    @FXML
    private TextField txt_atracao;
    @FXML
    private TextField txt_qtdPessoas;
    @FXML
    private TextField txt_valorIngresso;
    @FXML
    private TextField txt_hora;
    @FXML
    private TextField txt_tempoShow;
    @FXML
    private Pane pane_eventos_infos;
    @FXML
    private Pane pane_graficos;
    
    //FXML dos dados do Evento
    @FXML private Label lbl_titulo;
    @FXML private Label lbl_nome;
    @FXML private Label lbl_data;
    @FXML private Label lbl_hora;
    @FXML private Label lbl_artista;
    
    private Evento evento;
    private EventoDAO eventoDAO;
    private boolean incluindo = true;
    private Evento eventoSelecionado;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        carregarEventosCard();
        aplicarScrollRapido(pane_eventos);
        search();
        aplicarMascaras();
        carregarGraficoEventos();
    }    
   
   // Carrega Atracao e Data do evento no card 
    private void carregarEventoSelecionado(){
        if (eventoSelecionado != null) {

        // Mostra os dados do evento
        lbl_nome.setText("Nome: " + eventoSelecionado.getAtracao());
        lbl_data.setText("Data: " + eventoSelecionado.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        }
    }
    
    private void carregarEventosCard(){
        
        EventoDAO eventoDAO = new EventoDAO();
        List<Evento> eventos = eventoDAO.listarTodos();
        
        Map<LocalDate, List<Evento>> eventosFeed = eventos.stream().collect(Collectors.groupingBy(Evento::getData, LinkedHashMap::new, Collectors.toList()));
        
        container_eventos.getChildren().clear(); // Evitar duplicacoes
        
        for(Map.Entry<LocalDate, List<Evento>> entry : eventosFeed.entrySet()){
            Label dataLabel = new Label(
                    entry.getKey().equals(LocalDate.now())
                        ? "HOJE" : entry.getKey().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            );
            
            dataLabel.getStyleClass().add("data-label");
            container_eventos.getChildren().add(dataLabel);
            
            for(Evento e : entry.getValue()){
                try{
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/rockhaven/view/Card.fxml"));
                    AnchorPane card = loader.load();
                    CardController controller = loader.getController();

                    controller.setEventData(e.getAtracao(), e.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

                    card.setOnMouseClicked(event -> exibirEventoSelecionado(e));

                    card.getStyleClass().add("card-gerenciar");
                    container_eventos.getChildren().add(card);
                } catch(IOException ex){
                    ex.printStackTrace();
                }
            }
        }
    }
    
    private void exibirEventoSelecionado(Evento evento) {
        this.eventoSelecionado = evento;

        txt_data.setText(evento.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        txt_atracao.setText(evento.getAtracao());
        txt_qtdPessoas.setText(String.valueOf(evento.getQtdPessoasEsperadas()));
        txt_valorIngresso.setText(String.format("%.2f", evento.getValorEntrada()));
        txt_hora.setText(evento.getHora().toString()); 
        txt_tempoShow.setText(evento.getTempoShow().toString());

        pane_eventos_infos.setVisible(true); // Mostra o painel com os campos

        carregarEventoSelecionado();
    }
    
    @FXML
    private void sair(){
        Stage stage = (Stage) img_sair.getScene().getWindow();
        stage.close();
    }
    
    @FXML
    public void voltar_home(MouseEvent event) {
        super.voltar_home(event);
    }
    
    // Testar se todos os campos estão preenchidos
    private boolean validarDados() {
        if(txt_atracao.getText().isEmpty() ||
                txt_qtdPessoas.getText().isEmpty() ||
                txt_valorIngresso.getText().isEmpty() ||
                txt_hora.getText().isEmpty() || 
                txt_tempoShow.getText().isEmpty() || 
                txt_data.getText().isEmpty()) {
            msg("Por favor, preencher todos os dados");
            return false;
        }
        else {
            return true;
        }
    }
    
    private Evento carregar_Model() {

        if (!validarDados()) return null;

        try {
            String atracao = txt_atracao.getText();
            int qtdPessoas = Integer.parseInt(txt_qtdPessoas.getText());
            //double valorIngresso = Double.parseDouble(txt_valorIngresso.getText());
            double valorIngresso = desformatarValor(txt_valorIngresso.getText());
            LocalDate data = LocalDate.parse(txt_data.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));

            Evento evento = new Evento(); // Cria o objeto corretamente no início

            evento.setAtracao(atracao);
            evento.setQtdPessoasEsperadas(qtdPessoas);
            evento.setValorEntrada(valorIngresso);
            evento.setData(data);

            try {
                LocalTime hora = LocalTime.parse(txt_hora.getText(), DateTimeFormatter.ofPattern("HH:mm"));
                LocalTime tempoShow = LocalTime.parse(txt_tempoShow.getText(), DateTimeFormatter.ofPattern("HH:mm"));
                evento.setHora(hora);
                evento.setTempoShow(tempoShow);
            } catch (Exception ex) {
                msg("Erro ao converter hora ou tempo de show: " + ex.getMessage());
                return null;
            }

            if (!incluindo && eventoSelecionado != null) {
                evento.setIdEvento(eventoSelecionado.getIdEvento()); // mantém o ID original em edição
            }

            return evento;

        } catch (Exception e) {
            msg("Erro ao carregar os dados: " + e.getMessage());
            return null;
        }
    }
    
    @FXML
    private void salvarEvento() throws SQLException{
        Evento evento = carregar_Model();
        
        if (evento == null) return;
        
        EventoDAO dao = new EventoDAO();
        
        if (incluindo) {
        dao.inserir(evento);
        msg("Evento salvo com sucesso!");
        limparDados();
        } else {
            dao.alterar(evento);
            msg("Evento atualizado com sucesso!");
            limparDados();
        }
    }
    
    // Botão para add um novo evento
    @FXML
    private void add_evento(){
        limparDados();
        pane_eventos_infos.setVisible(true);
    }
    
    private void limparDados() {
        txt_atracao.clear();
        txt_data.clear();
        txt_hora.clear();
        txt_tempoShow.clear();
        txt_valorIngresso.clear();
        txt_qtdPessoas.clear();
        incluindo = true;
    }
    
    @FXML
    private void removerEvento() throws SQLException{
        if (evento == null || evento.getIdEvento() == 0) {
            msg("Selecione um Evento para remover.");
            return;
        }
        try {
            if (eventoDAO.remover(evento)) {
                msg("Evento removido com sucesso!!!");
                limparDados();
            } else {
                msg("Erro ao remover evento.");
            }
        } catch (SQLException ex) {
            msg("Erro na remoção\n" + ex.getMessage());
        }
    }
    
    // PARTE DE PESQUISA --------------------------------------------------------------
    private void search() {
        txt_search.setOnAction(e -> {
        String filtro = txt_search.getText().trim();
            if (filtro.isEmpty()) {
                carregarEventosCard(); // Mostra tudo se campo estiver vazio
            } else {
                carregarEventosFiltrados(filtro); // Filtra pela atração
            }
        });
    }
    
    private void carregarEventosFiltrados(String filtro) {
        
        EventoDAO eventoDAO = new EventoDAO();
        List<Evento> eventosFiltrados = eventoDAO.listarTodos().stream().filter(e -> e.getAtracao().toLowerCase().contains(filtro.toLowerCase()))
            .collect(Collectors.toList());

        container_eventos.getChildren().clear();

        if (eventosFiltrados.isEmpty()) {
            Label vazio = new Label("Nenhum evento encontrado para: " + filtro);
            vazio.getStyleClass().add("data-label");
            container_eventos.getChildren().add(vazio);
            return;
        }

        Map<LocalDate, List<Evento>> agrupados = eventosFiltrados.stream()
            .collect(Collectors.groupingBy(Evento::getData, LinkedHashMap::new, Collectors.toList()));

        for (Map.Entry<LocalDate, List<Evento>> entry : agrupados.entrySet()) {
            Label dataLabel = new Label(
                entry.getKey().equals(LocalDate.now())
                    ? "HOJE"
                    : entry.getKey().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            );
            dataLabel.getStyleClass().add("data-label");
            container_eventos.getChildren().add(dataLabel);

            for (Evento e : entry.getValue()) {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/rockhaven/view/Card.fxml"));
                    AnchorPane card = loader.load();
                    CardController controller = loader.getController();

                    controller.setEventData(e.getAtracao(), e.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                    card.setOnMouseClicked(evt -> exibirEventoSelecionado(e));
                    txt_search.clear();

                    card.getStyleClass().add("card-gerenciar");
                    container_eventos.getChildren().add(card);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }
    
    private void aplicarMascaras() {
        mascaraData(txt_data);
        mascaraHora(txt_hora);
        mascaraHora(txt_tempoShow);
        mascaraMonetaria(txt_valorIngresso);
    }
    
    private void carregarGraficoEventos() {
        EventoDAO eventoDAO = new EventoDAO();
        List<Evento> eventos = eventoDAO.listarEventosParaGrafico();

        hbox_graficos.getChildren().clear();

        for (Evento evento : eventos) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/rockhaven/view/CardGrafico.fxml"));
                AnchorPane cardGrafico = loader.load();
                CardGraficoController controller = loader.getController();

                // Verificação da data
                String dataFormatada;
                if (evento.getData() != null) {
                    dataFormatada = evento.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                } else {
                    dataFormatada = "Sem data";
                }

                controller.setCardData(
                    evento.getAtracao(),
                    dataFormatada,
                    evento.getIngressosVendidos(),
                    evento.getQtdPessoasEsperadas()
                );
                
                hbox_graficos.getStyleClass().add("card-grafico");
                hbox_graficos.getChildren().add(cardGrafico);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
}

