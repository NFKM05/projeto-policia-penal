package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import java.io.FileWriter;
import java.io.IOException;

import dao.RegistroDAO;
import model.Registro;

public class SearchScreen extends JFrame{
    private JTextField search;
    private JComboBox<String> searchType;
    private JTable table;
    private DefaultTableModel model;

    public SearchScreen() {
        super("Consulta de pessoas");
        setSize(650, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));
        getContentPane().setBackground(Color.BLACK);
        try {
            ImageIcon icone = new ImageIcon(getClass().getResource("/img/icone.png"));
            setIconImage(icone.getImage());
        } catch (Exception e) {
            // Ícone não encontrado, continua sem ele
        }

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Color.BLACK);
        
        // Painel para controles de busca
        JPanel searchPanel = new JPanel(new GridLayout(2, 2, 10, 5));
        searchPanel.setBackground(Color.BLACK);
        
        // Tipo de busca
        JLabel lblSearchType = new JLabel("Buscar por:");
        lblSearchType.setForeground(Color.WHITE);
        searchType = new JComboBox<>(new String[]{
            "Nome", "CPF", "Nome da Mãe", "ID", "Nome Social", "Todos os Campos"
        });
        searchType.setBackground(Color.WHITE);
        
        // Campo de busca
        JLabel lblSearch = new JLabel("Termo de busca:");
        lblSearch.setForeground(Color.WHITE);
        search = new JTextField();
        search.setToolTipText("Digite o termo de busca");
        
        searchPanel.add(lblSearchType);
        searchPanel.add(searchType);
        searchPanel.add(lblSearch);
        searchPanel.add(search);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(Color.BLACK);
        JButton btnLocate = new JButton("Localizar");
        btnLocate.setBackground(Color.YELLOW);
        btnLocate.setOpaque(true);
        btnLocate.setBorderPainted(false);
        buttonPanel.add(btnLocate);
        
        top.add(searchPanel, BorderLayout.CENTER);
        top.add(buttonPanel, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[] {"ID", "Nome", "CPF", "Idade", "Nome mãe"}, 0);
        table = new JTable(model);
        table.setDefaultEditor(Object.class, null);
        table.setBackground(Color.WHITE);
        table.setForeground(Color.BLACK);
        table.setSelectionBackground(Color.YELLOW);
        table.setSelectionForeground(Color.BLACK);
        table.getTableHeader().setBackground(Color.BLACK);
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.BLACK);
        add(scrollPane, BorderLayout.CENTER);

        // Abrir informações no duplo clique
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int i = table.getSelectedRow();
                    if (i >= 0) {
                        int id = Integer.parseInt(model.getValueAt(i, 0).toString());
                        new InfoScreen(id, false);
                    }
                }
            }
        });

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Color.BLACK);

        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelButtons.setBackground(Color.BLACK);
        JButton btnNew = new JButton("Novo registro");
        JButton btnEdit = new JButton("Editar");
        JButton btnRemove = new JButton("Excluir");
        JButton btnRelatorio = new JButton("Relatório");
        JButton btnLogout = new JButton("Sair");

        // Aplica estilo de botão da LoginScreen a todos os botões
        JButton[] buttons = {btnNew, btnEdit, btnRemove, btnRelatorio, btnLogout};
        for (JButton button : buttons) {
            button.setBackground(Color.YELLOW);
            button.setOpaque(true);
            button.setBorderPainted(false);
        }

        panelButtons.add(btnNew);
        panelButtons.add(btnEdit);
        panelButtons.add(btnRemove);
        panelButtons.add(btnRelatorio);
        panelButtons.add(btnLogout);
        
        footer.add(panelButtons, BorderLayout.SOUTH);
        add(footer, BorderLayout.SOUTH);

        // Funcionalidade de busca
        btnLocate.addActionListener(e -> locate());
        search.addActionListener(e -> locate()); // Busca ao pressionar Enter
        
        btnNew.addActionListener(e -> new InfoScreen());
        btnEdit.addActionListener(e -> {
            int i = table.getSelectedRow();
            if (i >= 0) {
                int id = Integer.parseInt(model.getValueAt(i, 0).toString());
                new InfoScreen(id, true);
            } else {
                JOptionPane.showMessageDialog(this, "Selecione um registro para editar.");
            }
        });
        btnRemove.addActionListener(e -> {
            int i = table.getSelectedRow();
            if (i >= 0) {
                int confirm = JOptionPane.showConfirmDialog(this, "Deseja realmente excluir este registro?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = Integer.parseInt(model.getValueAt(i, 0).toString());
                    try {
                        RegistroDAO dao = new RegistroDAO();
                        dao.excluirRegistro(id);
                        model.removeRow(i);
                        JOptionPane.showMessageDialog(this, "Registro excluído com sucesso.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecione um registro para excluir.");
            }
        });
        
        btnRelatorio.addActionListener(e -> exportarRelatorio());
        
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Deseja realmente sair do sistema?", 
                "Confirmar Logout", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                this.dispose();
                new LoginScreen();
            }
        });
        
        // Carrega todos os registros inicialmente
        locate();
        
        setVisible(true);
    }

    private void locate() {
        try {
            String searchTerm = search.getText().trim();
            String selectedSearchType = (String) searchType.getSelectedItem();
            
            System.out.println("Buscando por: '" + searchTerm + "' usando tipo: " + selectedSearchType);
            
            RegistroDAO dao = new RegistroDAO();
            List<Registro> registros;
            
            if (searchTerm.isEmpty()) {
                // If search term is empty, show all records
                registros = dao.buscarTodos();
            } else {
                // Search based on selected type
                switch (selectedSearchType) {
                    case "Nome":
                        registros = dao.buscarPorNome(searchTerm);
                        break;
                    case "CPF":
                        System.out.println("Calling buscarPorCPF with: " + searchTerm);
                        registros = dao.buscarPorCPF(searchTerm);
                        System.out.println("Found " + registros.size() + " records");
                        break;
                    case "Nome da Mãe":
                        registros = dao.buscarPorNomeMae(searchTerm);
                        break;
                    case "ID":
                        registros = dao.buscarPorID(searchTerm);
                        break;
                    case "Nome Social":
                        registros = dao.buscarPorNomeSocial(searchTerm);
                        break;
                    case "Todos os Campos":
                        registros = dao.buscarEmTodosCampos(searchTerm);
                        break;
                    default:
                        registros = dao.buscarPorNome(searchTerm);
                        break;
                }
            }
            
            model.setRowCount(0);
            for (Registro r : registros) {
                model.addRow(new Object[]{r.getId(), r.getNome(), r.getCpf(), r.getIdade(), r.getNomeMae()});
            }
            
            if (model.getRowCount() == 0 && !searchTerm.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhum registro encontrado para o termo: " + searchTerm);
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    public void updateTable() {
        locate();
    }
    
    private void exportarRelatorio() {
        int[] selectedRows = table.getSelectedRows();
        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(this, "Selecione um ou mais registros para exportar.", "Nenhum Registro Selecionado", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Obtém IDs dos registros selecionados
            int[] selectedIds = new int[selectedRows.length];
            for (int i = 0; i < selectedRows.length; i++) {
                selectedIds[i] = Integer.parseInt(model.getValueAt(selectedRows[i], 0).toString());
            }
            
            // Busca dados completos dos registros
            RegistroDAO dao = new RegistroDAO();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao exportar relatório: " + ex.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    private void exportarDadosCompletos(List<Registro> registros, String filePath) throws IOException {
        // Codificação UTF-8 para acentos no Excel
        try (FileWriter writer = new FileWriter(filePath, java.nio.charset.StandardCharsets.UTF_8)) {
            // Write BOM for UTF-8 to ensure Excel recognizes encoding
            writer.write('\ufeff');
            
            // Write header row
            writeCSVHeaders(writer);
            writer.write("\r\n"); // Use Windows line endings for better Excel compatibility
            
            // Write data rows
            for (Registro registro : registros) {
                writeCSVDataRow(writer, registro);
                writer.write("\r\n"); // Use Windows line endings for better Excel compatibility
            }
        }
    }

    private void writeCSVHeaders(FileWriter writer) throws IOException {
        String[] headers = {
            // Basic Information
            "ID", "Responsável", "Nome", "Nome Social", "CPF", "Nacionalidade", "Idade", 
            "Nome da Mãe", "Data de Nascimento", "Data de Entrada", "Data do Atendimento", 
            "Transferência", "Motivo da Transferência", "Estado Civil", "Raça/Cor", 
            "Sexo", "Gênero", "Orientação Sexual", "Escolaridade",
            
            // Socioeconomic Information
            "Recebe Benefício", "Descrição do Benefício", "Possui Filhos", "Número de Filhos", 
            "Descrição dos Filhos", "Possui Dependentes", "Número de Dependentes", 
            "Encaminhar para NEEJA", "Encaminhar para Assistência",
            
            // Health Conditions
            "Possui Deficiência", "Não Sabe sobre Deficiência", "Descrição da Deficiência", 
            "Possui Alergia", "Não Sabe sobre Alergia", "Descrição da Alergia", 
            "Realizou Cirurgia", "Não Sabe sobre Cirurgia", "Descrição da Cirurgia",
            
            // Chronic Conditions
            "Hipertensão", "Diabetes", "HIV", "Autoimune", "Outra Condição Crônica", 
            "Não Sabe Condições Crônicas", "Observações Condições Crônicas",
            
            // Infectious Diseases
            "Sífilis", "HPV", "Tuberculose", "Hepatite B", "Hepatite C", 
            "Outra Doença Infecciosa", "Não Sabe Doenças Infecciosas", "Observações Doenças Infecciosas",
            
            // Skin Conditions
            "Possui Doença de Pele", "Não Sabe Doença de Pele", "Descrição Doença de Pele", 
            "Observações Doença de Pele",
            
            // Medications
            "Usa Medicamento Contínuo", "Descrição Medicamento Contínuo", "Tipo Sanguíneo", "Encaminhamentos",
            
            // Women's Health
            "Gestante", "Não Sabe Gestação", "Semana de Gestação", "Usa Contraceptivo", 
            "Tipo de Contraceptivo", "Realizou Papanicolau", "Ano Papanicolau", 
            "Oferecer Contraceptivo", "Oferecer Exame Preventivo", "Encaminhar Pré-Natal",
            
            // Men's Health
            "Realizou Exame Próstata", "Ano Exame Próstata", "Histórico Família Próstata", 
            "Familiar com Próstata", "Realizou Vasectomia", "Parceira Gestante", 
            "Participa Pré-Natal", "Oferecer Vasectomia", "Encaminhar Pré-Natal Parceiro",
            
            // Mental Health
            "Vínculo CAPS", "Nome CAPS Município", "Ansiedade", "Depressão", "Bipolaridade", 
            "Esquizofrenia", "Autismo", "Não Sabe Transtorno Mental", "Outro Transtorno Mental", 
            "Usa Medicamento Controlado", "Não Sabe Medicamento Controlado", 
            "Descrição Medicamento Controlado", "Acompanhamento Saúde Mental", 
            "Motivo Acompanhamento Saúde Mental",
            
            // Substance Use
            "Usa Álcool", "Usa Cigarro", "Usa Maconha", "Usa Crack", "Usa Cocaína", 
            "Usa Anfetaminas", "Usa Drogas K", "Outras Substâncias", "Interesse Tratamento", 
            "Substância para Tratamento", "Oferecer Psicólogo", "Oferecer Psiquiatra", 
            "Encaminhar Renovação Receitas", "Oferecer Grupos Apoio",
            
            // Vaccination
            "Vacina COVID", "Não Sabe Vacina COVID", "Vacina Influenza", "Não Sabe Vacina Influenza", 
            "Vacina Tétano", "Não Sabe Vacina Tétano", "Vacina Hepatite B", "Não Sabe Vacina Hepatite B", 
            "Oferecer Vacina COVID", "Oferecer Vacina Influenza", "Oferecer Vacina Febre Amarela", 
            "Oferecer Vacina Dupla Adulto", "Oferecer Vacina Tríplice Viral", "Outras Vacinas", 
            "Oferecer Carteirinha",
            
            // Clinical Examination
            "Antropometria", "Peso", "Altura", "IMC", "Pressão Arterial", "Frequência Cardíaca", 
            "Saturação Oxigênio", "Temperatura", "Tosse", "Coriza", "Espirros", "Febre", 
            "Calafrios", "Outros Sintomas", "Data Início Sintomas", "Lesões/Ferimentos", 
            "Local Lesões", "Condição Geral", "Teste Gravidez Positivo", "Teste Gravidez Negativo", 
            "Teste Gravidez Não Realizado", "Coleta Escarro", "Outras Queixas", 
            "Descrição Outras Queixas", "Queixa Odontológica", "Descrição Queixa Odontológica", 
            "Necessita Dentista", "Encaminhamento Final"
        };
        
        for (int i = 0; i < headers.length; i++) {
            if (i > 0) writer.write(";");
            writer.write(escapeCSV(headers[i]));
        }
    }

    private void writeCSVDataRow(FileWriter writer, Registro registro) throws IOException {
        String[] values = {
            // Basic Information
            String.valueOf(registro.getId()),
            registro.getResponsavel(),
            registro.getNome(),
            registro.getNomeSocial(),
            registro.getCpf(),
            registro.getNacionalidade(),
            String.valueOf(registro.getIdade()),
            registro.getNomeMae(),
            registro.getDataNascimento(),
            registro.getDataEntrada(),
            registro.getData(),
            registro.isTransferencia() ? "Sim" : "Não",
            registro.getTransferenciaMotivo(),
            registro.getEstadoCivil(),
            registro.getRacaCor(),
            registro.getSexo(),
            registro.getGenero(),
            registro.getOrientacao(),
            registro.getEscolaridade(),
            
            // Socioeconomic Information
            registro.isBeneficio() ? "Sim" : "Não",
            registro.getBeneficioDescricao(),
            registro.isPossuiFilhos() ? "Sim" : "Não",
            registro.getNumeroFilhos(),
            registro.getFilhosDescricao(),
            registro.isPossuiDependentes() ? "Sim" : "Não",
            registro.getNumeroDependentes(),
            registro.isEncaminharNeeja() ? "Sim" : "Não",
            registro.isEncaminharAssistencia() ? "Sim" : "Não",
            
            // Health Conditions
            registro.isPossuiDeficiencia() ? "Sim" : "Não",
            registro.isNaoSabeDeficiencia() ? "Sim" : "Não",
            registro.getDeficienciaDescricao(),
            registro.isPossuiAlergia() ? "Sim" : "Não",
            registro.isNaoSabeAlergia() ? "Sim" : "Não",
            registro.getAlergiaDescricao(),
            registro.isRealizouCirurgia() ? "Sim" : "Não",
            registro.isNaoSabeCirurgia() ? "Sim" : "Não",
            registro.getCirurgiaDescricao(),
            
            // Chronic Conditions
            registro.isHipertensao() ? "Sim" : "Não",
            registro.isDiabetes() ? "Sim" : "Não",
            registro.isHiv() ? "Sim" : "Não",
            registro.isAutoimune() ? "Sim" : "Não",
            registro.isOutraCondicaoCronica() ? "Sim" : "Não",
            registro.isNaoSabeCondicoesCronicas() ? "Sim" : "Não",
            registro.getCondicoesCronicasObs(),
            
            // Infectious Diseases
            registro.isSifilis() ? "Sim" : "Não",
            registro.isHpv() ? "Sim" : "Não",
            registro.isTuberculose() ? "Sim" : "Não",
            registro.isHepatiteB() ? "Sim" : "Não",
            registro.isHepatiteC() ? "Sim" : "Não",
            registro.isOutraDoencaInfecciosa() ? "Sim" : "Não",
            registro.isNaoSabeDoencasInfecciosas() ? "Sim" : "Não",
            registro.getDoencasInfecciosasObs(),
            
            // Skin Conditions
            registro.isPossuiDoencaPele() ? "Sim" : "Não",
            registro.isNaoSabeDoencaPele() ? "Sim" : "Não",
            registro.getDoencaPeleDescricao(),
            registro.getDoencaPeleObs(),
            
            // Medications
            registro.isUsaMedicamentoContinuo() ? "Sim" : "Não",
            registro.getMedicamentoContinuoDescricao(),
            registro.getTipoSanguineo(),
            registro.getEncaminhamentos(),
            
            // Women's Health
            registro.isGestante() ? "Sim" : "Não",
            registro.isNaoSabeGestacao() ? "Sim" : "Não",
            registro.getSemanaGestacao(),
            registro.isUsaContraceptivo() ? "Sim" : "Não",
            registro.getTipoContraceptivo(),
            registro.isRealizouPapanicolau() ? "Sim" : "Não",
            registro.getAnoPapanicolau(),
            registro.isOferecerContraceptivo() ? "Sim" : "Não",
            registro.isOferecerExamePreventivo() ? "Sim" : "Não",
            registro.isEncaminharPreNatal() ? "Sim" : "Não",
            
            // Men's Health
            registro.isRealizouExameProstata() ? "Sim" : "Não",
            registro.getAnoExameProstata(),
            registro.isHistoricoFamiliaProstata() ? "Sim" : "Não",
            registro.getFamiliarComProstata(),
            registro.isRealizouVasectomia() ? "Sim" : "Não",
            registro.isParceiraGestante() ? "Sim" : "Não",
            registro.isParticipaPreNatal() ? "Sim" : "Não",
            registro.isOferecerVasectomia() ? "Sim" : "Não",
            registro.isEncaminharPreNatalParceiro() ? "Sim" : "Não",
            
            // Mental Health
            registro.isVinculoCaps() ? "Sim" : "Não",
            registro.getNomeCapsMunicipio(),
            registro.isAnsiedade() ? "Sim" : "Não",
            registro.isDepressao() ? "Sim" : "Não",
            registro.isBipolaridade() ? "Sim" : "Não",
            registro.isEsquizofrenia() ? "Sim" : "Não",
            registro.isAutismo() ? "Sim" : "Não",
            registro.isNaoSabeTranstornoMental() ? "Sim" : "Não",
            registro.getOutroTranstornoMental(),
            registro.isUsaMedicamentoControlado() ? "Sim" : "Não",
            registro.isNaoSabeMedicamentoControlado() ? "Sim" : "Não",
            registro.getMedicamentoControladoDescricao(),
            registro.isAcompanhamentoSaudeMental() ? "Sim" : "Não",
            registro.getMotivoAcompanhamentoSaudeMental(),
            
            // Substance Use
            registro.isUsaAlcool() ? "Sim" : "Não",
            registro.isUsaCigarro() ? "Sim" : "Não",
            registro.isUsaMaconha() ? "Sim" : "Não",
            registro.isUsaCrack() ? "Sim" : "Não",
            registro.isUsaCocaina() ? "Sim" : "Não",
            registro.isUsaAnfetaminas() ? "Sim" : "Não",
            registro.isUsaDrogasK() ? "Sim" : "Não",
            registro.getOutrasSubstancias(),
            registro.isInteresseTratamento() ? "Sim" : "Não",
            registro.getSubstanciaParaTratamento(),
            registro.isOferecerPsicologo() ? "Sim" : "Não",
            registro.isOferecerPsiquiatra() ? "Sim" : "Não",
            registro.isEncaminharRenovacaoReceitas() ? "Sim" : "Não",
            registro.isOferecerGruposApoio() ? "Sim" : "Não",
            
            // Vaccination
            registro.isVacinaCovid() ? "Sim" : "Não",
            registro.isNaoSabeVacinaCovid() ? "Sim" : "Não",
            registro.isVacinaInfluenza() ? "Sim" : "Não",
            registro.isNaoSabeVacinaInfluenza() ? "Sim" : "Não",
            registro.isVacinaTetano() ? "Sim" : "Não",
            registro.isNaoSabeVacinaTetano() ? "Sim" : "Não",
            registro.isVacinaHepatiteB() ? "Sim" : "Não",
            registro.isNaoSabeVacinaHepatiteB() ? "Sim" : "Não",
            registro.isOferecerVacinaCovid() ? "Sim" : "Não",
            registro.isOferecerVacinaInfluenza() ? "Sim" : "Não",
            registro.isOferecerVacinaFebreAmarela() ? "Sim" : "Não",
            registro.isOferecerVacinaDuplaAdulto() ? "Sim" : "Não",
            registro.isOferecerVacinaTripliceViral() ? "Sim" : "Não",
            registro.getOutrasVacinas(),
            registro.isOferecerCarteirinha() ? "Sim" : "Não",
            
            // Clinical Examination
            registro.getAntropometria(),
            registro.getPeso(),
            registro.getAltura(),
            registro.getImc(),
            registro.getPressaoArterial(),
            registro.getFrequenciaCardiaca(),
            registro.getSaturacaoOxigenio(),
            registro.getTemperatura(),
            registro.isTosse() ? "Sim" : "Não",
            registro.isCoriza() ? "Sim" : "Não",
            registro.isEspirros() ? "Sim" : "Não",
            registro.isFebre() ? "Sim" : "Não",
            registro.isCalafrios() ? "Sim" : "Não",
            registro.getOutrosSintomas(),
            registro.getDataInicioSintomas(),
            registro.isLesoesFerimentos() ? "Sim" : "Não",
            registro.getLocalLesoes(),
            registro.getCondicaoGeral(),
            registro.isTesteGravidezPositivo() ? "Sim" : "Não",
            registro.isTesteGravidezNegativo() ? "Sim" : "Não",
            registro.isTesteGravidezNaoRealizado() ? "Sim" : "Não",
            registro.isColetaEscarro() ? "Sim" : "Não",
            registro.isOutrasQueixas() ? "Sim" : "Não",
            registro.getOutrasQueixasDescricao(),
            registro.isQueixaOdontologica() ? "Sim" : "Não",
            registro.getQueixaOdontologicaDescricao(),
            registro.isNecessitaDentista() ? "Sim" : "Não",
            registro.getEncaminhamentoFinal()
        };
        
        for (int i = 0; i < values.length; i++) {
            if (i > 0) writer.write(";");
            writer.write(escapeCSV(values[i] != null ? values[i] : ""));
        }
    }

    private String escapeCSV(String value) {
        if (value == null)
            return "";
        
        // Aspas para separação correta de colunas
        String escaped = value.replace("\"", "\"\"");
        return "\"" + escaped + "\"";
    }
}