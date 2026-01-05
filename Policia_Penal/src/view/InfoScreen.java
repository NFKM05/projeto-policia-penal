package view;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import dao.RegistroDAO;
import java.awt.*;
import model.Registro;

public class InfoScreen {
    private int id = 0;
    private boolean editable = true;
    private String responsavel = "";
    private String nome = "";
    private String nomeSocial = "";
    private String cpf = "";
    private String nacionalidade = "";
    private int idade = 0;
    private String nomeMae = "";
    private String dataNascimento = "";
    private String dataEntrada = "";
    private String data = "";
    private boolean transferencia = false;
    private String transferenciaMotivo = "";
    private String estadoCivil = "";
    private String racaCor = "";
    private String sexo = "";
    private String genero = "";
    private String orientacao = "";
    
    private RegistroDAO dao = new RegistroDAO();
    private UIComponents components;
    private JTabbedPane tabbedPane;
    private int womenHealthTabIndex = -1;
    private int menHealthTabIndex = -1;
    
    // Constantes para literais duplicados
    private static final String NAO_SABE_RESPONDER = "Não sabe responder";
    private static final String NAO_SABE = "Não sabe";
    private static final String QUAIS = "Qual(is)";
    private static final String OBSERVACAO = "Observação";
    private static final String SERVICOS_OFERTAR = "Serviços a Ofertar";
    private static final int STANDARD_TEXT_FIELD_SIZE = 25;
    private static final int SHORT_TEXT_FIELD_SIZE = 12;
    private static final int MEDIUM_TEXT_FIELD_SIZE = 18;

    public InfoScreen() {
        initialize();
    }

    public InfoScreen(int id, boolean editable) {
        this.id = id;
        this.editable = editable;
        initialize();
    }

    private void initialize() {
        JFrame frame = createMainFrame();
        tabbedPane = new JTabbedPane();
        
        // Cria todos os painéis
        JPanel painelAtendimento = criarPainelComPadding();
        JPanel painelIdentificacao = criarPainelComPadding();
        JPanel painelSocioEcono = criarPainelComPadding();
        JPanel painelCondSaude = criarPainelComPadding();
        JPanel painelSauMulher = criarPainelComPadding();
        JPanel painelSauHomem = criarPainelComPadding();
        JPanel painelSauMental = criarPainelComPadding();
        JPanel painelSituacaoVacinal = criarPainelComPadding();
        JPanel painelAtendimentoClinico = criarPainelComPadding();
        
        // Cria e configura componentes
        components = createAllComponents();
        setupEventHandlers(components);
        setupInputValidation(components);
        
        // Popula painéis
        populateAtendimentoPanel(painelAtendimento, components);
        populateIdentificacaoPanel(painelIdentificacao, components);
        populateSocioEconoPanel(painelSocioEcono, components);
        populateCondSaudePanel(painelCondSaude, components);
        populateSauMulherPanel(painelSauMulher, components);
        populateSauHomemPanel(painelSauHomem, components);
        populateSauMentalPanel(painelSauMental, components);
        populateSituacaoVacinalPanel(painelSituacaoVacinal, components);
        populateAtendimentoClinicoPanel(painelAtendimentoClinico, components);
        
        // Adiciona abas e armazena índices das abas específicas por gênero
        tabbedPane.addTab("Atendimento", new JScrollPane(painelAtendimento));
        tabbedPane.addTab("Identificação", new JScrollPane(painelIdentificacao));
        tabbedPane.addTab("Dados SocioEconômicos", new JScrollPane(painelSocioEcono));
        tabbedPane.addTab("Condições de Saúde", new JScrollPane(painelCondSaude));
        
        womenHealthTabIndex = tabbedPane.getTabCount();
        tabbedPane.addTab("Saúde da Mulher", new JScrollPane(painelSauMulher));
        
        menHealthTabIndex = tabbedPane.getTabCount();
        tabbedPane.addTab("Saúde do Homem", new JScrollPane(painelSauHomem));
        
        tabbedPane.addTab("Saúde Mental", new JScrollPane(painelSauMental));
        tabbedPane.addTab("Situação Vacinal", new JScrollPane(painelSituacaoVacinal));
        tabbedPane.addTab("Atendimento Clínico", new JScrollPane(painelAtendimentoClinico));
        
        // Inicialmente esconde abas específicas por gênero
        updateGenderTabsVisibility("");

        // Carrega dados existentes se estiver editando
        loadExistingData(components);
        
        setupFrame(frame, tabbedPane, components);
        
        // Força tamanhos dos combo boxes após layout completo
        forceComboBoxSizes(components);
    }

    // Classe auxiliar para organizar componentes da UI
    private static class UIComponents {
        // Campos de identificação
        JTextField resField = new JTextField(MEDIUM_TEXT_FIELD_SIZE);
        JTextField nomeField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField nomeSocialField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField cpfField = new JTextField(SHORT_TEXT_FIELD_SIZE);
        JTextField nacionalidadeField = new JTextField(MEDIUM_TEXT_FIELD_SIZE);
        JTextField idadeField = new JTextField(5);
        JTextField nomeMaeField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField dataNascimentoField = new JTextField(SHORT_TEXT_FIELD_SIZE);
        JTextField dataEntradaField = new JTextField(SHORT_TEXT_FIELD_SIZE);
        JTextField dataField = new JTextField(SHORT_TEXT_FIELD_SIZE);
        JCheckBox transferenciaBox = new JCheckBox("Transferência de outra Unidade Prisional");
        JTextField transferenciaMotivoField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        
        // Campos socioeconômicos
        JCheckBox checkBeneficio = new JCheckBox("A família recebe algum benefício atualmente?");
        JTextField benField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JCheckBox checkFilhos = new JCheckBox("Possui filhos?");
        JTextField filhosField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JCheckBox checkDepen = new JCheckBox("Possui outros dependentes?");
        JCheckBox checkNeeja = new JCheckBox("Oferecer encaminhamento para conhecer ou estudar no NEEJA?");
        JCheckBox checkAssis = new JCheckBox("Oferecer conversa com a Assistência Social?");
        
        // Campos de condições de saúde
        JCheckBox checkDefi = new JCheckBox("Possui alguma deficiência?");
        JCheckBox naoSabeDefi = new JCheckBox(NAO_SABE_RESPONDER);
        JTextField defiField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JCheckBox checkIntole = new JCheckBox("Possui alergias ou intolerância alimentar?");
        JCheckBox naoSabeIntole = new JCheckBox(NAO_SABE_RESPONDER);
        JTextField intoleField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JCheckBox checkCirur = new JCheckBox("Realizou cirurgias");
        JCheckBox naoSabeCirur = new JCheckBox(NAO_SABE_RESPONDER);
        JTextField cirurField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        
        // Condições crônicas
        JLabel txtCronicas = new JLabel("Condições Crônicas");
        JCheckBox checkHiper = new JCheckBox("Hipertensão");
        JCheckBox checkDiab = new JCheckBox("Diabetes");
        JCheckBox checkHiv = new JCheckBox("HIV");
        JCheckBox checkAutoIm = new JCheckBox("AutoImune");
        JCheckBox checkOutra = new JCheckBox("Outra");
        JCheckBox checkNaoSabeCron = new JCheckBox(NAO_SABE_RESPONDER);
        JTextField obsField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        
        // Doenças infecciosas
        JLabel histDoen = new JLabel("Histórico de Doenças Infecciosas");
        JCheckBox checkSif = new JCheckBox("Sífilis");
        JCheckBox checkHpv = new JCheckBox("HPV");
        JCheckBox checkTub = new JCheckBox("Tuberculose");
        JCheckBox checkHepatB = new JCheckBox("Hepatite B");
        JCheckBox checkHepatC = new JCheckBox("Hepatite C");
        JCheckBox checkOutraD = new JCheckBox("Outra");
        JCheckBox checkNsei = new JCheckBox("Não sabe Responder");
        JTextField obsDoeField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        
        // Condições de pele
        JCheckBox checkPele = new JCheckBox("Possui doenças de pele?");
        JCheckBox checkNaoSei = new JCheckBox(NAO_SABE_RESPONDER);
        JTextField peleField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField obsPeleField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        
        // Medicamentos
        JCheckBox checkMed = new JCheckBox("Usa medicamento Contínuo?");
        JTextField medField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField sangField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        
        // Saúde da mulher
        JCheckBox checkGravidez = new JCheckBox("Gestação no momento");
        JCheckBox checkGravN = new JCheckBox(NAO_SABE);
        JLabel txtContracep = new JLabel("Faz uso de método contraceptivo?");
        JCheckBox checkContracep = new JCheckBox("Não");
        JCheckBox checkPapa = new JCheckBox("Já realizou exame preventivo/PapaNicolau?");
        JCheckBox checkOfertarCont = new JCheckBox("Ofertar continuidade ou inicio da utilização de metodo contraceptivo:");
        JCheckBox checkExam = new JCheckBox("Ofertar consulta para realizar exame preventivo:");
        JCheckBox checkPreNat = new JCheckBox("Encaminha para o pré Natal");
        
        // Saúde do homem
        JCheckBox checkProst = new JCheckBox("Já realizou o exame preventivo para o câncer de próstata?");
        JCheckBox checkHistPros = new JCheckBox("Possui histórico de câncer de próstata na família?");
        JCheckBox checkVasec = new JCheckBox("Você realizou vasectomia?");
        JCheckBox checkParcGest = new JCheckBox("Sua parceira está gestante?");
        JCheckBox checkParcPre = new JCheckBox("Está participando do pre Natal?");
        JCheckBox checkOferVas = new JCheckBox("Ofertar encaminhamento para realizar vasectomia");
        JCheckBox checkOferPre = new JCheckBox("Encaminhar para realizar pre natal do parceiro");
        
        // Saúde mental e uso de substâncias
        JCheckBox checkCaps = new JCheckBox("Possui vinculo com CAPS?");
        JTextField txtNomeCaps = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JLabel lblCaps = new JLabel("Possui transtorno mental");
        JCheckBox checkAns = new JCheckBox("Ansiedade");
        JCheckBox checkDepre = new JCheckBox("Depressão");
        JCheckBox checkBip = new JCheckBox("Bipolaridade");
        JCheckBox checkEsq = new JCheckBox("Esquizofrenia");
        JCheckBox checkAuti = new JCheckBox("Autismo");
        JCheckBox checkNCaps = new JCheckBox(NAO_SABE_RESPONDER);
        JTextField capsField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JCheckBox checkMedicamento = new JCheckBox("Usa medicamento controlado?");
        JCheckBox checkNMedi = new JCheckBox(NAO_SABE_RESPONDER);
        JTextField medicaField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JCheckBox checkSauMental = new JCheckBox("Estava em acompanhamento em saude mental no momento da prisão?");
        JTextField medcontrolField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        
        // Uso de substâncias
        JLabel lblUso = new JLabel("Faz uso de:");
        JCheckBox checkAlcool = new JCheckBox("Álcool");
        JCheckBox checkCigarro = new JCheckBox("Cigarro");
        JCheckBox checkMaconha = new JCheckBox("Maconha");
        JCheckBox checkCrack = new JCheckBox("Crack");
        JCheckBox checkCocaina = new JCheckBox("Cocaína");
        JCheckBox checkAnfet = new JCheckBox("Anfetaminas");
        JCheckBox checkDrogK = new JCheckBox("Drogas K");
        JTextField drogField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JCheckBox checkGost = new JCheckBox("Gostaria de realizar algum tratamento para cessar ou reduzir o uso?");
        JTextField usoField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JCheckBox checkConsul = new JCheckBox("Ofertar consulta com a psicologa");
        JCheckBox checkConsulPsi = new JCheckBox("Ofertar consulta com psiquiatra");
        JCheckBox checkRen = new JCheckBox("Encaminhar para renovaçao de receitas");
        JCheckBox checkApoio = new JCheckBox("Ofertar encaminhamento para grupos de apoio para cessar ou reduzir o uso (se existir)");
        
        // Vacinação
        JCheckBox checkCovid = new JCheckBox("Recebeu a vacina da COVID 19 no último ano");
        JCheckBox checkNConsul = new JCheckBox(NAO_SABE_RESPONDER);
        JCheckBox checkInluenza = new JCheckBox("Recebeu a vacina da influenza no ultimo ano");
        JCheckBox checkNInflue = new JCheckBox(NAO_SABE_RESPONDER);
        JCheckBox checkTetano = new JCheckBox("Recebeu a vacina do tétano nos últimos 10 anos");
        JCheckBox checkNtetano = new JCheckBox(NAO_SABE_RESPONDER);
        JCheckBox checkHepa = new JCheckBox("Recebeu a vacina da hepatite B alguma vez na vida");
        JCheckBox checkNHepa = new JCheckBox(NAO_SABE_RESPONDER);
        JLabel lblVacina = new JLabel("Ofertar as vacinas disponíveis");
        JCheckBox checkVCovid = new JCheckBox("COVID 19");
        JCheckBox checkVInflu = new JCheckBox("Influenza");
        JCheckBox checkVFebre = new JCheckBox("Febre Amarela");
        JCheckBox checkVDup = new JCheckBox("Dupla Adulto (dt)");
        JCheckBox checkVTrip = new JCheckBox("Tríplice Viral");
        JTextField outraVacField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JCheckBox checkOfVac = new JCheckBox("Ofertar cópia da carteira de vacinação");
        
        // Exame clínico
        JLabel lblBio = new JLabel("Dados Biológicos");
        JTextField antropoField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField pesoField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField alturaField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField imcField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JLabel lblVitais = new JLabel("Sinais Vitais");
        JTextField paField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField fcField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField satField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField tempField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JLabel lblResp = new JLabel("Apresenta sintomas respiratórios");
        JCheckBox checkTosse = new JCheckBox("Tosse");
        JCheckBox checkCori = new JCheckBox("Coriza");
        JCheckBox checkEspir = new JCheckBox("Espirros");
        JCheckBox checkFebre = new JCheckBox("Febre");
        JCheckBox checkCalaf = new JCheckBox("Calafrios");
        JTextField outrosSintField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField dtIniField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JCheckBox checkFer = new JCheckBox("Apresenta lesões/ferimentos no corpo");
        JTextField localField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JTextField condField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JLabel lblTeste = new JLabel("Teste de gravidez");
        JCheckBox checkPosit = new JCheckBox("Positivo");
        JCheckBox checkNeg = new JCheckBox("Negativo");
        JCheckBox checkNReal = new JCheckBox("Não Realizado");
        JCheckBox checkColet = new JCheckBox("Coleta de escarro");
        JCheckBox checkQuei = new JCheckBox("Apresenta alguma outra queixa");
        JTextField queiField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JCheckBox checkOdon = new JCheckBox("Apresenta alguma queixa odontológica");
        JTextField odonField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        JCheckBox checkImedOdon = new JCheckBox("Necessita avaliaçao imediata de dentista");
        JTextField encaminhamentoField = new JTextField(STANDARD_TEXT_FIELD_SIZE);
        
        // ComboBoxes
        JComboBox<String> estadoCivilCombo;
        JComboBox<String> racaCorCombo;
        JComboBox<String> sexoCombo;
        JComboBox<String> generoCombo;
        JComboBox<String> orientacaoCombo;
        JComboBox<String> escolaridadeCombo;
        JComboBox<String> filhosCombo;
        JComboBox<String> depenCombo;
        JComboBox<String> sangueCombo;
        JComboBox<String> comboGest;
        JComboBox<String> comboContra;
        JComboBox<String> comboPapa;
        JComboBox<String> comboPros;
        JComboBox<String> comboFam;
    }

    private void createComboBoxes(UIComponents components) {
        // Inicializa combo boxes com suas opções
        components.estadoCivilCombo = new JComboBox<>(new String[]{"", "Solteiro(a)", "Casado(a)", "União Estável", "Divorciado(a)", "Viúvo(a)"});
        components.racaCorCombo = new JComboBox<>(new String[]{"", "Branca", "Preta", "Parda", "Amarela", "Indígena"});
        components.sexoCombo = new JComboBox<>(new String[]{"", "Masculino", "Feminino"});
        components.generoCombo = new JComboBox<>(new String[]{"", "Homem Cis", "Mulher Cis", "Homem Trans", "Mulher Trans", "Não binário"});
        components.orientacaoCombo = new JComboBox<>(new String[]{"", "Heterossexual", "Homossexual", "Bissexual", "Outro"});
        components.escolaridadeCombo = new JComboBox<>(new String[]{"", "Analfabeto", "Fundamental Incompleto", "Fundamental Completo", "Médio Incompleto", "Médio Completo", "Superior Incompleto", "Superior Completo", "Pós-graduação"});
        components.filhosCombo = new JComboBox<>(new String[]{"", "1", "2", "3", "4", "5", "6+"});
        components.depenCombo = new JComboBox<>(new String[]{"", "1", "2", "3", "4", "5+"});
        components.sangueCombo = new JComboBox<>(new String[]{"", "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-", NAO_SABE});
        components.comboGest = new JComboBox<>(createWeeksArray());
        components.comboContra = new JComboBox<>(new String[]{"", "Pílula", "Anticoncepcional Injetável", "DIU", "Implante", "Preservativo", "Outro"});
        components.comboPapa = new JComboBox<>(createYearsArray());
        components.comboPros = new JComboBox<>(createYearsArray());
        components.comboFam = new JComboBox<>(new String[]{"", "Pai", "Irmão", "Tio", "Avô", "Primo de primeiro grau", "Outro familiar"});
    }
    
    private String[] createWeeksArray() {
        String[] weeks = new String[42];
        weeks[0] = "";
        for (int i = 1; i <= 40; i++) {
            weeks[i] = String.valueOf(i);
        }
        weeks[41] = NAO_SABE;
        return weeks;
    }
    
    private String[] createYearsArray() {
        String[] years = new String[27];
        years[0] = "";
        int currentYear = 2025;
        for (int i = 1; i <= 25; i++) {
            years[i] = String.valueOf(currentYear - i + 1);
        }
        years[26] = "Nunca fez";
        return years;
    }
    
    private void setComboBoxPreferredSize(JComboBox<String> comboBox, int width) {
        Dimension preferredSize = new Dimension(width, 25);
        comboBox.setPreferredSize(preferredSize);
        comboBox.setMinimumSize(preferredSize);
        comboBox.setMaximumSize(new Dimension(width, 25));
    }


    private JFrame createMainFrame() {
        JFrame frame = new JFrame("Informações do Registro");
        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        frame.setSize(650, 750);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(Color.BLACK);
        ImageIcon icone = new ImageIcon(getClass().getResource("/img/icone.png"));
        frame.setIconImage(icone.getImage());
        
        if (editable) {
            frame.setTitle("Editar Registro");
        } else {
            frame.setTitle("Visualizar Registro");
        }
        
        return frame;
    }

    private UIComponents createAllComponents() {
        UIComponents uiComponents = new UIComponents();
        createComboBoxes(uiComponents);
        
        // Aplica cor branca aos labels para visibilidade em fundo preto
        applyLabelColors(uiComponents);
        
        return uiComponents;
    }
    
    private void applyLabelColors(UIComponents components) {
        // Define cor branca para todos os JLabels
        components.txtCronicas.setForeground(Color.WHITE);
        components.histDoen.setForeground(Color.WHITE);
        components.txtContracep.setForeground(Color.WHITE);
        components.lblCaps.setForeground(Color.WHITE);
        components.lblUso.setForeground(Color.WHITE);
        components.lblVacina.setForeground(Color.WHITE);
        components.lblBio.setForeground(Color.WHITE);
        components.lblVitais.setForeground(Color.WHITE);
        components.lblResp.setForeground(Color.WHITE);
        components.lblTeste.setForeground(Color.WHITE);
        
        // Define cor branca e fundo preto para todos os JCheckBoxes
        setCheckboxColors(components.transferenciaBox);
        setCheckboxColors(components.checkBeneficio);
        setCheckboxColors(components.checkFilhos);
        setCheckboxColors(components.checkDepen);
        setCheckboxColors(components.checkNeeja);
        setCheckboxColors(components.checkAssis);
        setCheckboxColors(components.checkDefi);
        setCheckboxColors(components.naoSabeDefi);
        setCheckboxColors(components.checkIntole);
        setCheckboxColors(components.naoSabeIntole);
        setCheckboxColors(components.checkCirur);
        setCheckboxColors(components.naoSabeCirur);
        setCheckboxColors(components.checkHiper);
        setCheckboxColors(components.checkDiab);
        setCheckboxColors(components.checkHiv);
        setCheckboxColors(components.checkAutoIm);
        setCheckboxColors(components.checkOutra);
        setCheckboxColors(components.checkNaoSabeCron);
        setCheckboxColors(components.checkSif);
        setCheckboxColors(components.checkHpv);
        setCheckboxColors(components.checkTub);
        setCheckboxColors(components.checkHepatB);
        setCheckboxColors(components.checkHepatC);
        setCheckboxColors(components.checkOutraD);
        setCheckboxColors(components.checkNsei);
        setCheckboxColors(components.checkPele);
        setCheckboxColors(components.checkNaoSei);
        setCheckboxColors(components.checkMed);
        setCheckboxColors(components.checkGravidez);
        setCheckboxColors(components.checkGravN);
        setCheckboxColors(components.checkContracep);
        setCheckboxColors(components.checkPapa);
        setCheckboxColors(components.checkOfertarCont);
        setCheckboxColors(components.checkExam);
        setCheckboxColors(components.checkPreNat);
        setCheckboxColors(components.checkProst);
        setCheckboxColors(components.checkHistPros);
        setCheckboxColors(components.checkVasec);
        setCheckboxColors(components.checkParcGest);
        setCheckboxColors(components.checkParcPre);
        setCheckboxColors(components.checkOferVas);
        setCheckboxColors(components.checkOferPre);
        setCheckboxColors(components.checkCaps);
        setCheckboxColors(components.checkAns);
        setCheckboxColors(components.checkDepre);
        setCheckboxColors(components.checkBip);
        setCheckboxColors(components.checkEsq);
        setCheckboxColors(components.checkAuti);
        setCheckboxColors(components.checkNCaps);
        setCheckboxColors(components.checkMedicamento);
        setCheckboxColors(components.checkNMedi);
        setCheckboxColors(components.checkSauMental);
        setCheckboxColors(components.checkAlcool);
        setCheckboxColors(components.checkCigarro);
        setCheckboxColors(components.checkMaconha);
        setCheckboxColors(components.checkCrack);
        setCheckboxColors(components.checkCocaina);
        setCheckboxColors(components.checkAnfet);
        setCheckboxColors(components.checkDrogK);
        setCheckboxColors(components.checkGost);
        setCheckboxColors(components.checkConsul);
        setCheckboxColors(components.checkConsulPsi);
        setCheckboxColors(components.checkRen);
        setCheckboxColors(components.checkApoio);
        setCheckboxColors(components.checkCovid);
        setCheckboxColors(components.checkNConsul);
        setCheckboxColors(components.checkInluenza);
        setCheckboxColors(components.checkNInflue);
        setCheckboxColors(components.checkTetano);
        setCheckboxColors(components.checkNtetano);
        setCheckboxColors(components.checkHepa);
        setCheckboxColors(components.checkNHepa);
        setCheckboxColors(components.checkVCovid);
        setCheckboxColors(components.checkVInflu);
        setCheckboxColors(components.checkVFebre);
        setCheckboxColors(components.checkVDup);
        setCheckboxColors(components.checkVTrip);
        setCheckboxColors(components.checkOfVac);
        setCheckboxColors(components.checkTosse);
        setCheckboxColors(components.checkCori);
        setCheckboxColors(components.checkEspir);
        setCheckboxColors(components.checkFebre);
        setCheckboxColors(components.checkCalaf);
        setCheckboxColors(components.checkFer);
    }

    private void setCheckboxColors(JCheckBox checkbox) {
        checkbox.setForeground(Color.WHITE);
        checkbox.setBackground(Color.BLACK);
        checkbox.setOpaque(true);
    }

    private void setupEventHandlers(UIComponents components) {
        setupSexChangeHandler(components);
        setupSocioeconomicHandlers(components);
        setupHealthConditionHandlers(components);
        setupWomensHealthHandlers(components);
        setupMensHealthHandlers(components);
        setupMentalHealthHandlers(components);
        setupMutualExclusionHandlers(components);
    }
    
    private void setupSexChangeHandler(UIComponents components) {
        components.sexoCombo.addActionListener(_ -> {
            String selectedSex = getComboBoxValue(components.sexoCombo);
            updateGenderTabsVisibility(selectedSex);
        });
    }

    private void setupSocioeconomicHandlers(UIComponents components) {
        components.benField.setEnabled(false);
        components.checkBeneficio.addActionListener(_ -> {
            boolean selected = components.checkBeneficio.isSelected();
            components.benField.setEnabled(selected);
            if (!selected) {
                components.benField.setText("");
            }
        });

        components.filhosCombo.setEnabled(false);
        components.filhosField.setEnabled(false);
        components.checkFilhos.addActionListener(_ -> {
            boolean selected = components.checkFilhos.isSelected();
            components.filhosCombo.setEnabled(selected);
            components.filhosField.setEnabled(selected);
            if (!selected) {
                components.filhosCombo.setSelectedIndex(0);
                components.filhosField.setText("");
            }
        });

        components.depenCombo.setEnabled(false);
        components.checkDepen.addActionListener(_ -> {
            boolean selected = components.checkDepen.isSelected();
            components.depenCombo.setEnabled(selected);
            if (!selected) {
                components.depenCombo.setSelectedIndex(0);
            }
        });
    }

    private void setupHealthConditionHandlers(UIComponents components) {
        components.defiField.setEnabled(false);
        components.checkDefi.addActionListener(_ -> {
            boolean selected = components.checkDefi.isSelected();
            components.defiField.setEnabled(selected);
            if (!selected) {
                components.defiField.setText("");
            }
        });

        components.intoleField.setEnabled(false);
        components.checkIntole.addActionListener(_ -> {
            boolean selected = components.checkIntole.isSelected();
            components.intoleField.setEnabled(selected);
            if (!selected) {
                components.intoleField.setText("");
            }
        });

        components.cirurField.setEnabled(false);
        components.checkCirur.addActionListener(_ -> {
            boolean selected = components.checkCirur.isSelected();
            components.cirurField.setEnabled(selected);
            if (!selected) {
                components.cirurField.setText("");
            }
        });

        components.peleField.setEnabled(false);
        components.checkPele.addActionListener(_ -> {
            boolean selected = components.checkPele.isSelected();
            components.peleField.setEnabled(selected);
            if (!selected) {
                components.peleField.setText("");
            }
        });

        components.medField.setEnabled(false);
        components.checkMed.addActionListener(_ -> {
            boolean selected = components.checkMed.isSelected();
            components.medField.setEnabled(selected);
            if (!selected) {
                components.medField.setText("");
            }
        });
    }

    private void setupWomensHealthHandlers(UIComponents components) {
        components.comboGest.setEnabled(false);
        components.checkGravidez.addActionListener(_ -> {
            boolean selected = components.checkGravidez.isSelected();
            components.comboGest.setEnabled(selected);
            if (!selected) {
                components.comboGest.setSelectedIndex(0);
            }
        });

        components.comboContra.setEnabled(false);
        components.checkContracep.addActionListener(_ -> {
            boolean selected = components.checkContracep.isSelected();
            components.comboContra.setEnabled(selected);
            if (!selected) {
                components.comboContra.setSelectedIndex(0);
            }
        });

        components.comboPapa.setEnabled(false);
        components.checkPapa.addActionListener(_ -> {
            boolean selected = components.checkPapa.isSelected();
            components.comboPapa.setEnabled(selected);
            if (!selected) {
                components.comboPapa.setSelectedIndex(0);
            }
        });
    }

    private void setupMensHealthHandlers(UIComponents components) {
        components.comboPros.setEnabled(false);
        components.checkProst.addActionListener(_ -> {
            boolean selected = components.checkProst.isSelected();
            components.comboPros.setEnabled(selected);
            if (!selected) {
                components.comboPros.setSelectedIndex(0);
            }
        });

        components.comboFam.setEnabled(false);
        components.checkHistPros.addActionListener(_ -> {
            boolean selected = components.checkHistPros.isSelected();
            components.comboFam.setEnabled(selected);
            if (!selected) {
                components.comboFam.setSelectedIndex(0);
            }
        });
    }

    private void setupMentalHealthHandlers(UIComponents components) {
        components.txtNomeCaps.setEnabled(false);
        components.checkCaps.addActionListener(_ -> {
            boolean selected = components.checkCaps.isSelected();
            components.txtNomeCaps.setEnabled(selected);
            if (!selected) {
                components.txtNomeCaps.setText("");
            }
        });
    }

    private void setupMutualExclusionHandlers(UIComponents components) {
        setupBasicMutualExclusions(components);
        setupChronicConditionExclusions(components);
        setupInfectiousDiseaseExclusions(components);
        setupMentalHealthExclusions(components);
    }
    
    private void setupBasicMutualExclusions(UIComponents components) {
        // Exclusions básicas - "Não sabe responder" deve desmarcar condição específica
        setupMutualExclusion(components.checkDefi, components.naoSabeDefi);
        setupMutualExclusion(components.checkIntole, components.naoSabeIntole);
        setupMutualExclusion(components.checkCirur, components.naoSabeCirur);
        setupMutualExclusion(components.checkPele, components.checkNaoSei);
        setupMutualExclusion(components.checkMedicamento, components.checkNMedi);
        
        // Vacinação - "Não sabe responder" deve desmarcar vacina específica
        setupMutualExclusion(components.checkCovid, components.checkNConsul);
        setupMutualExclusion(components.checkInluenza, components.checkNInflue);
        setupMutualExclusion(components.checkTetano, components.checkNtetano);
        setupMutualExclusion(components.checkHepa, components.checkNHepa);
        
        // Gravidez - "Não sabe" deve desmarcar gravidez e vice-versa
        setupMutualExclusion(components.checkGravidez, components.checkGravN);
        
        // Resultados de teste de gravidez devem ser mutuamente exclusivos
        setupMutualExclusionGroup(components.checkPosit, components.checkNeg, components.checkNReal);
    }
    
    private void setupChronicConditionExclusions(UIComponents components) {
        // Condições crônicas - "Não sabe responder" deve excluir todas as condições específicas
        components.checkNaoSabeCron.addActionListener(_ -> {
            if (components.checkNaoSabeCron.isSelected()) {
                components.checkHiper.setSelected(false);
                components.checkDiab.setSelected(false);
                components.checkHiv.setSelected(false);
                components.checkAutoIm.setSelected(false);
                components.checkOutra.setSelected(false);
            }
        });
        
        // Se alguma condição crônica específica estiver selecionada, desmarcar "Não sabe responder"
        JCheckBox[] chronicConditions = {components.checkHiper, components.checkDiab, components.checkHiv, 
                                       components.checkAutoIm, components.checkOutra};
        for (JCheckBox condition : chronicConditions) {
            condition.addActionListener(_ -> {
                if (condition.isSelected()) {
                    components.checkNaoSabeCron.setSelected(false);
                }
            });
        }
    }
    
    private void setupInfectiousDiseaseExclusions(UIComponents components) {
        // Doenças infecciosas - "Não sabe responder" deve excluir todas as doenças específicas
        components.checkNsei.addActionListener(_ -> {
            if (components.checkNsei.isSelected()) {
                components.checkSif.setSelected(false);
                components.checkHpv.setSelected(false);
                components.checkTub.setSelected(false);
                components.checkHepatB.setSelected(false);
                components.checkHepatC.setSelected(false);
                components.checkOutraD.setSelected(false);
            }
        });
        
        // Se alguma doença infecciosa específica estiver selecionada, desmarcar "Não sabe responder"
        JCheckBox[] infectiousDiseases = {components.checkSif, components.checkHpv, components.checkTub,
                                        components.checkHepatB, components.checkHepatC, components.checkOutraD};
        for (JCheckBox disease : infectiousDiseases) {
            disease.addActionListener(_ -> {
                if (disease.isSelected()) {
                    components.checkNsei.setSelected(false);
                }
            });
        }
    }
    
    private void setupMentalHealthExclusions(UIComponents components) {
        // Condições de saúde mental - "Não sabe responder" deve excluir todas as condições específicas
        components.checkNCaps.addActionListener(_ -> {
            if (components.checkNCaps.isSelected()) {
                components.checkAns.setSelected(false);
                components.checkDepre.setSelected(false);
                components.checkBip.setSelected(false);
                components.checkEsq.setSelected(false);
                components.checkAuti.setSelected(false);
            }
        });
        
        // Se alguma condição de saúde mental específica estiver selecionada, desmarcar "Não sabe responder"
        JCheckBox[] mentalConditions = {components.checkAns, components.checkDepre, components.checkBip,
                                      components.checkEsq, components.checkAuti};
        for (JCheckBox condition : mentalConditions) {
            condition.addActionListener(_ -> {
                if (condition.isSelected()) {
                    components.checkNCaps.setSelected(false);
                }
            });
        }
    }
    
    private void setupMutualExclusion(JCheckBox checkbox1, JCheckBox checkbox2) {
        checkbox1.addActionListener(_ -> {
            if (checkbox1.isSelected()) {
                checkbox2.setSelected(false);
            }
        });
        
        checkbox2.addActionListener(_ -> {
            if (checkbox2.isSelected()) {
                checkbox1.setSelected(false);
            }
        });
    }
    
    private void setupMutualExclusionGroup(JCheckBox... checkboxes) {
        for (int i = 0; i < checkboxes.length; i++) {
            final int currentIndex = i;
            checkboxes[i].addActionListener(_ -> {
                if (checkboxes[currentIndex].isSelected()) {
                    for (int j = 0; j < checkboxes.length; j++) {
                        if (j != currentIndex) {
                            checkboxes[j].setSelected(false);
                        }
                    }
                }
            });
        }
    }

    private void loadExistingData(UIComponents components) {
        if (id != 0) {
            Registro registro = dao.buscarPorId(id);
            if (registro != null) {
                populateFieldsFromRecord(components, registro);
            }
        }
    }

    private void populateFieldsFromRecord(UIComponents components, Registro registro) {
        // Campos básicos de identificação
        setTextFieldSafely(components.resField, registro.getResponsavel());
        setTextFieldSafely(components.nomeField, registro.getNome());
        setTextFieldSafely(components.nomeSocialField, registro.getNomeSocial());
        setTextFieldSafely(components.cpfField, registro.getCpf());
        setTextFieldSafely(components.nacionalidadeField, registro.getNacionalidade());
        components.idadeField.setText(String.valueOf(registro.getIdade()));
        setTextFieldSafely(components.nomeMaeField, registro.getNomeMae());
        setTextFieldSafely(components.dataNascimentoField, registro.getDataNascimento());
        setTextFieldSafely(components.dataEntradaField, registro.getDataEntrada());
        setTextFieldSafely(components.dataField, registro.getData());
        components.transferenciaBox.setSelected(registro.isTransferencia());
        setTextFieldSafely(components.transferenciaMotivoField, registro.getTransferenciaMotivo());

        setComboBoxSafely(components.estadoCivilCombo, registro.getEstadoCivil());
        setComboBoxSafely(components.racaCorCombo, registro.getRacaCor());
        setComboBoxSafely(components.sexoCombo, registro.getSexo());
        setComboBoxSafely(components.generoCombo, registro.getGenero());
        setComboBoxSafely(components.orientacaoCombo, registro.getOrientacao());
        setComboBoxSafely(components.escolaridadeCombo, registro.getEscolaridade());
        
        // Atualiza visibilidade das abas específicas por gênero com base nos dados de sexo carregados
        updateGenderTabsVisibility(registro.getSexo());
        
        // Campos socioeconômicos
        components.checkBeneficio.setSelected(registro.isBeneficio());
        setTextFieldSafely(components.benField, registro.getBeneficioDescricao());
        components.checkFilhos.setSelected(registro.isPossuiFilhos());
        setComboBoxSafely(components.filhosCombo, registro.getNumeroFilhos());
        setTextFieldSafely(components.filhosField, registro.getFilhosDescricao());
        components.checkDepen.setSelected(registro.isPossuiDependentes());
        setComboBoxSafely(components.depenCombo, registro.getNumeroDependentes());
        components.checkNeeja.setSelected(registro.isEncaminharNeeja());
        components.checkAssis.setSelected(registro.isEncaminharAssistencia());
        
        // Campos de condições de saúde
        components.checkDefi.setSelected(registro.isPossuiDeficiencia());
        components.naoSabeDefi.setSelected(registro.isNaoSabeDeficiencia());
        setTextFieldSafely(components.defiField, registro.getDeficienciaDescricao());
        components.checkIntole.setSelected(registro.isPossuiAlergia());
        components.naoSabeIntole.setSelected(registro.isNaoSabeAlergia());
        setTextFieldSafely(components.intoleField, registro.getAlergiaDescricao());
        components.checkCirur.setSelected(registro.isRealizouCirurgia());
        components.naoSabeCirur.setSelected(registro.isNaoSabeCirurgia());
        setTextFieldSafely(components.cirurField, registro.getCirurgiaDescricao());
        
        // Condições crônicas
        components.checkHiper.setSelected(registro.isHipertensao());
        components.checkDiab.setSelected(registro.isDiabetes());
        components.checkHiv.setSelected(registro.isHiv());
        components.checkAutoIm.setSelected(registro.isAutoimune());
        components.checkOutra.setSelected(registro.isOutraCondicaoCronica());
        components.checkNaoSabeCron.setSelected(registro.isNaoSabeCondicoesCronicas());
        setTextFieldSafely(components.obsField, registro.getCondicoesCronicasObs());
        
        // Doenças infecciosas
        components.checkSif.setSelected(registro.isSifilis());
        components.checkHpv.setSelected(registro.isHpv());
        components.checkTub.setSelected(registro.isTuberculose());
        components.checkHepatB.setSelected(registro.isHepatiteB());
        components.checkHepatC.setSelected(registro.isHepatiteC());
        components.checkOutraD.setSelected(registro.isOutraDoencaInfecciosa());
        components.checkNsei.setSelected(registro.isNaoSabeDoencasInfecciosas());
        setTextFieldSafely(components.obsDoeField, registro.getDoencasInfecciosasObs());
        
        // Condições de pele e medicamentos
        components.checkPele.setSelected(registro.isPossuiDoencaPele());
        components.checkNaoSei.setSelected(registro.isNaoSabeDoencaPele());
        setTextFieldSafely(components.peleField, registro.getDoencaPeleDescricao());
        setTextFieldSafely(components.obsPeleField, registro.getDoencaPeleObs());
        components.checkMed.setSelected(registro.isUsaMedicamentoContinuo());
        setTextFieldSafely(components.medField, registro.getMedicamentoContinuoDescricao());
        setComboBoxSafely(components.sangueCombo, registro.getTipoSanguineo());
        setTextFieldSafely(components.sangField, registro.getEncaminhamentos());
        
        // Saúde da mulher
        components.checkGravidez.setSelected(registro.isGestante());
        components.checkGravN.setSelected(registro.isNaoSabeGestacao());
        setComboBoxSafely(components.comboGest, registro.getSemanaGestacao());
        components.checkContracep.setSelected(registro.isUsaContraceptivo());
        setComboBoxSafely(components.comboContra, registro.getTipoContraceptivo());
        components.checkPapa.setSelected(registro.isRealizouPapanicolau());
        setComboBoxSafely(components.comboPapa, registro.getAnoPapanicolau());
        components.checkOfertarCont.setSelected(registro.isOferecerContraceptivo());
        components.checkExam.setSelected(registro.isOferecerExamePreventivo());
        components.checkPreNat.setSelected(registro.isEncaminharPreNatal());
        
        // Saúde do homem
        components.checkProst.setSelected(registro.isRealizouExameProstata());
        setComboBoxSafely(components.comboPros, registro.getAnoExameProstata());
        components.checkHistPros.setSelected(registro.isHistoricoFamiliaProstata());
        setComboBoxSafely(components.comboFam, registro.getFamiliarComProstata());
        components.checkVasec.setSelected(registro.isRealizouVasectomia());
        components.checkParcGest.setSelected(registro.isParceiraGestante());
        components.checkParcPre.setSelected(registro.isParticipaPreNatal());
        components.checkOferVas.setSelected(registro.isOferecerVasectomia());
        components.checkOferPre.setSelected(registro.isEncaminharPreNatalParceiro());
        
        // Saúde mental
        components.checkCaps.setSelected(registro.isVinculoCaps());
        setTextFieldSafely(components.txtNomeCaps, registro.getNomeCapsMunicipio());
        components.checkAns.setSelected(registro.isAnsiedade());
        components.checkDepre.setSelected(registro.isDepressao());
        components.checkBip.setSelected(registro.isBipolaridade());
        components.checkEsq.setSelected(registro.isEsquizofrenia());
        components.checkAuti.setSelected(registro.isAutismo());
        components.checkNCaps.setSelected(registro.isNaoSabeTranstornoMental());
        setTextFieldSafely(components.capsField, registro.getOutroTranstornoMental());
        components.checkMedicamento.setSelected(registro.isUsaMedicamentoControlado());
        components.checkNMedi.setSelected(registro.isNaoSabeMedicamentoControlado());
        setTextFieldSafely(components.medicaField, registro.getMedicamentoControladoDescricao());
        components.checkSauMental.setSelected(registro.isAcompanhamentoSaudeMental());
        setTextFieldSafely(components.medcontrolField, registro.getMotivoAcompanhamentoSaudeMental());
        
        // Uso de substâncias
        components.checkAlcool.setSelected(registro.isUsaAlcool());
        components.checkCigarro.setSelected(registro.isUsaCigarro());
        components.checkMaconha.setSelected(registro.isUsaMaconha());
        components.checkCrack.setSelected(registro.isUsaCrack());
        components.checkCocaina.setSelected(registro.isUsaCocaina());
        components.checkAnfet.setSelected(registro.isUsaAnfetaminas());
        components.checkDrogK.setSelected(registro.isUsaDrogasK());
        setTextFieldSafely(components.drogField, registro.getOutrasSubstancias());
        components.checkGost.setSelected(registro.isInteresseTratamento());
        setTextFieldSafely(components.usoField, registro.getSubstanciaParaTratamento());
        components.checkConsul.setSelected(registro.isOferecerPsicologo());
        components.checkConsulPsi.setSelected(registro.isOferecerPsiquiatra());
        components.checkRen.setSelected(registro.isEncaminharRenovacaoReceitas());
        components.checkApoio.setSelected(registro.isOferecerGruposApoio());
        
        // Vacinação
        components.checkCovid.setSelected(registro.isVacinaCovid());
        components.checkNConsul.setSelected(registro.isNaoSabeVacinaCovid());
        components.checkInluenza.setSelected(registro.isVacinaInfluenza());
        components.checkNInflue.setSelected(registro.isNaoSabeVacinaInfluenza());
        components.checkTetano.setSelected(registro.isVacinaTetano());
        components.checkNtetano.setSelected(registro.isNaoSabeVacinaTetano());
        components.checkHepa.setSelected(registro.isVacinaHepatiteB());
        components.checkNHepa.setSelected(registro.isNaoSabeVacinaHepatiteB());
        components.checkVCovid.setSelected(registro.isOferecerVacinaCovid());
        components.checkVInflu.setSelected(registro.isOferecerVacinaInfluenza());
        components.checkVFebre.setSelected(registro.isOferecerVacinaFebreAmarela());
        components.checkVDup.setSelected(registro.isOferecerVacinaDuplaAdulto());
        components.checkVTrip.setSelected(registro.isOferecerVacinaTripliceViral());
        setTextFieldSafely(components.outraVacField, registro.getOutrasVacinas());
        components.checkOfVac.setSelected(registro.isOferecerCarteirinha());
        
        // Exame clínico
        setTextFieldSafely(components.pesoField, registro.getPeso());
        setTextFieldSafely(components.alturaField, registro.getAltura());
        setTextFieldSafely(components.imcField, registro.getImc());
        setTextFieldSafely(components.paField, registro.getPressaoArterial());
        setTextFieldSafely(components.fcField, registro.getFrequenciaCardiaca());
        setTextFieldSafely(components.satField, registro.getSaturacaoOxigenio());
        setTextFieldSafely(components.tempField, registro.getTemperatura());
        components.checkTosse.setSelected(registro.isTosse());
        components.checkCori.setSelected(registro.isCoriza());
        components.checkEspir.setSelected(registro.isEspirros());
        components.checkFebre.setSelected(registro.isFebre());
        components.checkCalaf.setSelected(registro.isCalafrios());
        setTextFieldSafely(components.outrosSintField, registro.getOutrosSintomas());
        setTextFieldSafely(components.dtIniField, registro.getDataInicioSintomas());
        components.checkFer.setSelected(registro.isLesoesFerimentos());
        setTextFieldSafely(components.localField, registro.getLocalLesoes());
        setTextFieldSafely(components.condField, registro.getCondicaoGeral());
        components.checkPosit.setSelected(registro.isTesteGravidezPositivo());
        components.checkNeg.setSelected(registro.isTesteGravidezNegativo());
        components.checkNReal.setSelected(registro.isTesteGravidezNaoRealizado());
        components.checkColet.setSelected(registro.isColetaEscarro());
        components.checkQuei.setSelected(registro.isOutrasQueixas());
        setTextFieldSafely(components.queiField, registro.getOutrasQueixasDescricao());
        components.checkOdon.setSelected(registro.isQueixaOdontologica());
        setTextFieldSafely(components.odonField, registro.getQueixaOdontologicaDescricao());
        components.checkImedOdon.setSelected(registro.isNecessitaDentista());
        setTextFieldSafely(components.encaminhamentoField, registro.getEncaminhamentoFinal());
        
        // Aciona manipuladores de eventos para habilitar/desabilitar corretamente campos dependentes
        triggerEventHandlers(components);
    }
    
    private void setTextFieldSafely(JTextField field, String value) {
        field.setText(value != null ? value : "");
    }
    
    private void setComboBoxSafely(JComboBox<String> comboBox, String value) {
        comboBox.setSelectedItem(value != null ? value : "");
    }

    private void populateAtendimentoPanel(JPanel panel, UIComponents components) {
        // Attendance Information section
        JPanel attendancePanel = createSectionPanel("Informações do Atendimento");
        attendancePanel.add(createFieldPanel(linha("Responsável:", components.resField)));
        attendancePanel.add(Box.createVerticalStrut(8));
        attendancePanel.add(createFieldPanel(linha("Data do atendimento:", components.dataField)));
        attendancePanel.add(Box.createVerticalStrut(8));
        attendancePanel.add(createFieldPanel(linha("Data de entrada na Unidade:", components.dataEntradaField)));
        panel.add(attendancePanel);
        
        panel.add(Box.createVerticalStrut(15));
        
        // Transfer Information section
        JPanel transferPanel = createSectionPanel("Informações de Transferência");
        transferPanel.add(createCheckboxGroup(components.transferenciaBox));
        transferPanel.add(Box.createVerticalStrut(8));
        transferPanel.add(createFieldPanel(linha("Procedência (se sim):", components.transferenciaMotivoField)));
        panel.add(transferPanel);
    }

    private void populateIdentificacaoPanel(JPanel panel, UIComponents components) {
        // Personal Information
        JPanel personalPanel = createSectionPanel("Informações Pessoais");
        personalPanel.add(createFieldPanel(linha("Nome completo:", components.nomeField)));
        personalPanel.add(Box.createVerticalStrut(8));
        personalPanel.add(createFieldPanel(linha("Nome social:", components.nomeSocialField)));
        personalPanel.add(Box.createVerticalStrut(8));
        personalPanel.add(createFieldPanel(linha("CPF:", components.cpfField)));
        personalPanel.add(Box.createVerticalStrut(8));
        personalPanel.add(createFieldPanel(linha("Nome da mãe:", components.nomeMaeField)));
        personalPanel.add(Box.createVerticalStrut(8));
        personalPanel.add(createFieldPanel(linha("Nacionalidade:", components.nacionalidadeField)));
        panel.add(personalPanel);
        
        panel.add(Box.createVerticalStrut(15));
        
        // Birth Information
        JPanel birthPanel = createSectionPanel("Dados de Nascimento");
        birthPanel.add(createFieldPanel(linha("Data de nascimento:", components.dataNascimentoField)));
        birthPanel.add(Box.createVerticalStrut(8));
        birthPanel.add(createFieldPanel(linha("Idade:", components.idadeField)));
        panel.add(birthPanel);
        
        panel.add(Box.createVerticalStrut(15));
        
        // Identity Information
        JPanel identityPanel = createSectionPanel("Identidade");
        identityPanel.add(createFieldPanel(linhaCombo("Estado Civil:", components.estadoCivilCombo)));
        identityPanel.add(Box.createVerticalStrut(8));
        identityPanel.add(createFieldPanel(linhaCombo("Raça/Cor:", components.racaCorCombo)));
        identityPanel.add(Box.createVerticalStrut(8));
        identityPanel.add(createFieldPanel(linhaCombo("Sexo Biológico:", components.sexoCombo)));
        identityPanel.add(Box.createVerticalStrut(8));
        identityPanel.add(createFieldPanel(linhaCombo("Identidade de Gênero:", components.generoCombo)));
        identityPanel.add(Box.createVerticalStrut(8));
        identityPanel.add(createFieldPanel(linhaCombo("Orientação Sexual:", components.orientacaoCombo)));
        panel.add(identityPanel);
    }

    private void populateSocioEconoPanel(JPanel panel, UIComponents components) {
        panel.add(linhaCombo("Escolaridade:", components.escolaridadeCombo));
        panel.add(Box.createVerticalStrut(15));
        
        // Benefits section
        panel.add(createGroupPanel("Benefícios Familiares", 
            components.checkBeneficio,
            linha("Se sim, " + QUAIS + " benefícios?", components.benField)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Children section
        panel.add(createGroupPanel("Filhos", 
            components.checkFilhos,
            linhaCombo("Quantos Filho(a)s:", components.filhosCombo),
            linha(QUAIS + " Idade(s):", components.filhosField)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Dependents section
        panel.add(createGroupPanel("Outros Dependentes", 
            components.checkDepen,
            linhaCombo("Quanto(a)s?", components.depenCombo)));
        
        panel.add(Box.createVerticalStrut(20));
        
        // Services section
        JPanel servicesPanel = createSectionPanel(SERVICOS_OFERTAR);
        servicesPanel.add(createCheckboxGroup(components.checkNeeja, components.checkAssis));
        panel.add(servicesPanel);
    }

    private void populateCondSaudePanel(JPanel panel, UIComponents components) {
        // Deficiência section
        panel.add(createGroupPanel("Deficiência", 
            components.checkDefi, 
            components.naoSabeDefi, 
            linha(QUAIS + "?", components.defiField)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Alergias section
        panel.add(createGroupPanel("Alergias/Intolerância", 
            components.checkIntole, 
            components.naoSabeIntole, 
            linha(QUAIS, components.intoleField)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Cirurgias section
        panel.add(createGroupPanel("Cirurgias", 
            components.checkCirur, 
            components.naoSabeCirur, 
            linha(QUAIS + "?", components.cirurField)));
        
        panel.add(Box.createVerticalStrut(20));
        
        // Condições Crônicas section
        JPanel chronicPanel = createSectionPanel("Condições Crônicas");
        chronicPanel.add(createCheckboxGroup(
            components.checkHiper, components.checkDiab, components.checkHiv, 
            components.checkAutoIm, components.checkOutra, components.checkNaoSabeCron));
        chronicPanel.add(Box.createVerticalStrut(8));
        chronicPanel.add(linha(OBSERVACAO, components.obsField));
        panel.add(chronicPanel);
        
        panel.add(Box.createVerticalStrut(20));
        
        // Doenças Infecciosas section
        JPanel infectiousPanel = createSectionPanel("Histórico de Doenças Infecciosas");
        infectiousPanel.add(createCheckboxGroup(
            components.checkSif, components.checkHpv, components.checkTub,
            components.checkHepatB, components.checkHepatC, components.checkOutraD, components.checkNsei));
        infectiousPanel.add(Box.createVerticalStrut(8));
        infectiousPanel.add(linha(OBSERVACAO, components.obsDoeField));
        panel.add(infectiousPanel);
        
        panel.add(Box.createVerticalStrut(15));
        
        // Doenças de pele section
        panel.add(createGroupPanel("Doenças de Pele", 
            components.checkPele, 
            components.checkNaoSei, 
            linha(QUAIS, components.peleField),
            linha(OBSERVACAO, components.obsPeleField)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Medicamentos section
        panel.add(createGroupPanel("Medicamentos Contínuos", 
            components.checkMed, 
            linha(QUAIS, components.medField)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Outros dados
        panel.add(linhaCombo("Tipo sanguíneo:", components.sangueCombo));
        panel.add(Box.createVerticalStrut(10));
        panel.add(linha("Encaminhamentos:", components.sangField));
    }

    private void populateSauMulherPanel(JPanel panel, UIComponents components) {
        // Pregnancy section
        panel.add(createGroupPanel("Gestação", 
            components.checkGravidez, 
            components.checkGravN,
            linhaCombo("Quantas semanas:", components.comboGest)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Contraception section
        JPanel contraceptionPanel = createSectionPanel("Método Contraceptivo");
        contraceptionPanel.add(createFieldPanel(components.txtContracep));
        contraceptionPanel.add(Box.createVerticalStrut(5));
        contraceptionPanel.add(createFieldPanel(components.checkContracep));
        contraceptionPanel.add(Box.createVerticalStrut(5));
        contraceptionPanel.add(createFieldPanel(linhaCombo("Qual método?", components.comboContra)));
        panel.add(contraceptionPanel);
        
        panel.add(Box.createVerticalStrut(15));
        
        // Preventive exam section
        panel.add(createGroupPanel("Exame Preventivo (Papanicolau)", 
            components.checkPapa,
            linhaCombo("Qual o ano?", components.comboPapa)));
        
        panel.add(Box.createVerticalStrut(20));
        
        // Services to offer section
        JPanel servicesPanel = createSectionPanel(SERVICOS_OFERTAR);
        servicesPanel.add(createCheckboxGroup(
            components.checkOfertarCont, components.checkExam, components.checkPreNat));
        panel.add(servicesPanel);
    }

    private void populateSauHomemPanel(JPanel panel, UIComponents components) {
        // Prostate exam section
        panel.add(createGroupPanel("Exame Preventivo de Próstata", 
            components.checkProst,
            linhaCombo("Qual o ano?", components.comboPros)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Family history section
        panel.add(createGroupPanel("Histórico Familiar", 
            components.checkHistPros,
            linhaCombo("Qual familiar?", components.comboFam)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Reproductive health section
        JPanel reproductivePanel = createSectionPanel("Saúde Reprodutiva");
        reproductivePanel.add(createCheckboxGroup(
            components.checkVasec, components.checkParcGest, components.checkParcPre));
        panel.add(reproductivePanel);
        
        panel.add(Box.createVerticalStrut(20));
        
        // Services to offer section
        JPanel servicesPanel = createSectionPanel(SERVICOS_OFERTAR);
        servicesPanel.add(createCheckboxGroup(
            components.checkOferVas, components.checkOferPre));
        panel.add(servicesPanel);
    }

    private void populateSauMentalPanel(JPanel panel, UIComponents components) {
        // CAPS section
        panel.add(createGroupPanel("Vinculação com CAPS", 
            components.checkCaps,
            linha("Qual nome e municípico desse CAPS?", components.txtNomeCaps)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Mental disorders section
        JPanel disordersPanel = createSectionPanel("Transtornos Mentais");
        disordersPanel.add(createCheckboxGroup(
            components.checkAns, components.checkDepre, components.checkBip,
            components.checkEsq, components.checkAuti, components.checkNCaps));
        disordersPanel.add(Box.createVerticalStrut(8));
        disordersPanel.add(createFieldPanel(linha("Outro(a):", components.capsField)));
        panel.add(disordersPanel);
        
        panel.add(Box.createVerticalStrut(15));
        
        // Controlled medication section
        panel.add(createGroupPanel("Medicamentos Controlados", 
            components.checkMedicamento,
            components.checkNMedi,
            linha(QUAIS + ":", components.medicaField)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Mental health follow-up section
        panel.add(createGroupPanel("Acompanhamento em Saúde Mental", 
            components.checkSauMental,
            linha("Qual motivo?", components.medcontrolField)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Substance use section
        JPanel substancePanel = createSectionPanel("Uso de Substâncias");
        substancePanel.add(createCheckboxGroup(
            components.checkAlcool, components.checkCigarro, components.checkMaconha,
            components.checkCrack, components.checkCocaina, components.checkAnfet, components.checkDrogK));
        substancePanel.add(Box.createVerticalStrut(8));
        substancePanel.add(createFieldPanel(linha("Outra(s):", components.drogField)));
        panel.add(substancePanel);
        
        panel.add(Box.createVerticalStrut(15));
        
        // Treatment desire section
        panel.add(createGroupPanel("Interesse em Tratamento", 
            components.checkGost,
            linha("De qual substância?", components.usoField)));
        
        panel.add(Box.createVerticalStrut(20));
        
        // Services to offer section
        JPanel servicesPanel = createSectionPanel(SERVICOS_OFERTAR);
        servicesPanel.add(createCheckboxGroup(
            components.checkConsul, components.checkConsulPsi, components.checkRen, components.checkApoio));
        panel.add(servicesPanel);
    }

    private void populateSituacaoVacinalPanel(JPanel panel, UIComponents components) {
        // COVID-19 vaccination section
        panel.add(createGroupPanel("Vacina COVID-19", 
            components.checkCovid, 
            components.checkNConsul));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Influenza vaccination section
        panel.add(createGroupPanel("Vacina Influenza", 
            components.checkInluenza, 
            components.checkNInflue));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Tetanus vaccination section
        panel.add(createGroupPanel("Vacina Tétano", 
            components.checkTetano, 
            components.checkNtetano));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Hepatitis B vaccination section
        panel.add(createGroupPanel("Vacina Hepatite B", 
            components.checkHepa, 
            components.checkNHepa));
        
        panel.add(Box.createVerticalStrut(20));
        
        // Vaccines to offer section
        JPanel vaccineOfferPanel = createSectionPanel("Ofertar as vacinas disponíveis");
        vaccineOfferPanel.add(createCheckboxGroup(
            components.checkVCovid, components.checkVInflu, components.checkVFebre,
            components.checkVDup, components.checkVTrip));
        vaccineOfferPanel.add(Box.createVerticalStrut(8));
        vaccineOfferPanel.add(createFieldPanel(linha("Outra:", components.outraVacField)));
        vaccineOfferPanel.add(Box.createVerticalStrut(8));
        vaccineOfferPanel.add(createFieldPanel(components.checkOfVac));
        panel.add(vaccineOfferPanel);
    }

    private void populateAtendimentoClinicoPanel(JPanel panel, UIComponents components) {
        // Biological data section
        JPanel biologicalPanel = createSectionPanel("Dados Biológicos");
        biologicalPanel.add(createFieldPanel(linha("Antropometria:", components.antropoField)));
        biologicalPanel.add(Box.createVerticalStrut(8));
        biologicalPanel.add(createFieldPanel(linha("Peso (kg):", components.pesoField)));
        biologicalPanel.add(Box.createVerticalStrut(8));
        biologicalPanel.add(createFieldPanel(linha("Altura (m):", components.alturaField)));
        biologicalPanel.add(Box.createVerticalStrut(8));
        biologicalPanel.add(createFieldPanel(linha("IMC:", components.imcField)));
        panel.add(biologicalPanel);
        
        panel.add(Box.createVerticalStrut(15));
        
        // Vital signs section
        JPanel vitalSignsPanel = createSectionPanel("Sinais Vitais");
        vitalSignsPanel.add(createFieldPanel(linha("Pressão Arterial:", components.paField)));
        vitalSignsPanel.add(Box.createVerticalStrut(8));
        vitalSignsPanel.add(createFieldPanel(linha("Frequência Cardíaca:", components.fcField)));
        vitalSignsPanel.add(createVerticalStrut(8));
        vitalSignsPanel.add(createFieldPanel(linha("Saturação de O2:", components.satField)));
        vitalSignsPanel.add(createVerticalStrut(8));
        vitalSignsPanel.add(createFieldPanel(linha("Temperatura:", components.tempField)));
        panel.add(vitalSignsPanel);
        
        panel.add(Box.createVerticalStrut(15));
        
        // Respiratory symptoms section
        JPanel respiratoryPanel = createSectionPanel("Sintomas Respiratórios");
        respiratoryPanel.add(createCheckboxGroup(
            components.checkTosse, components.checkCori, components.checkEspir,
            components.checkFebre, components.checkCalaf));
        respiratoryPanel.add(Box.createVerticalStrut(8));
        respiratoryPanel.add(createFieldPanel(linha("Outros sintomas:", components.outrosSintField)));
        respiratoryPanel.add(Box.createVerticalStrut(8));
        respiratoryPanel.add(createFieldPanel(linha("Data de início dos sintomas:", components.dtIniField)));
        panel.add(respiratoryPanel);
        
        panel.add(Box.createVerticalStrut(15));
        
        // Injuries section
        panel.add(createGroupPanel("Lesões/Ferimentos", 
            components.checkFer,
            linha("Local do ferimento:", components.localField),
            linha("Condição do ferimento:", components.condField)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Pregnancy test section
        JPanel pregnancyTestPanel = createSectionPanel("Teste de Gravidez");
        pregnancyTestPanel.add(createCheckboxGroup(
            components.checkPosit, components.checkNeg, components.checkNReal));
        panel.add(pregnancyTestPanel);
        
        panel.add(Box.createVerticalStrut(15));
        
        // Additional procedures
        JPanel proceduresPanel = createSectionPanel("Procedimentos Adicionais");
        proceduresPanel.add(createCheckboxGroup(components.checkColet));
        panel.add(proceduresPanel);
        
        panel.add(Box.createVerticalStrut(15));
        
        // General complaints section
        panel.add(createGroupPanel("Outras Queixas", 
            components.checkQuei,
            linha("Descreva a queixa:", components.queiField)));
        
        panel.add(Box.createVerticalStrut(15));
        
        // Dental complaints section
        panel.add(createGroupPanel("Queixas Odontológicas", 
            components.checkOdon,
            linha("Descreva a queixa odontológica:", components.odonField),
            components.checkImedOdon));
        
        panel.add(Box.createVerticalStrut(20));
        
        // Final section
        JPanel finalPanel = createSectionPanel("Encaminhamentos");
        finalPanel.add(createFieldPanel(linha("Encaminhamentos Finais:", components.encaminhamentoField)));
        panel.add(finalPanel);
    }

    private void setupFrame(JFrame frame, JTabbedPane tabbedPane, UIComponents components) {
        JButton salvarButton;
        
        if (!editable) {
            disableAllFields(components);
            salvarButton = new JButton("Fechar");
            salvarButton.addActionListener(_ -> frame.dispose());
        } else {
            salvarButton = new JButton("Salvar");
            salvarButton.addActionListener(_ -> saveRecord(frame, components));
        }

        // Apply LoginScreen button styling
        salvarButton.setBackground(Color.YELLOW);
        salvarButton.setOpaque(true);
        salvarButton.setBorderPainted(false);

        // Apply black background theme
        tabbedPane.setBackground(Color.BLACK);
        tabbedPane.setForeground(Color.WHITE);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(Color.BLACK);
        painelPrincipal.add(tabbedPane, BorderLayout.CENTER);

        JPanel painelBotao = new JPanel();
        painelBotao.setBackground(Color.BLACK);
        painelBotao.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        painelBotao.add(salvarButton);

        painelPrincipal.add(painelBotao, BorderLayout.SOUTH);

        frame.setContentPane(painelPrincipal);
        frame.setVisible(true);
    }

    private void disableAllFields(UIComponents components) {
        components.resField.setEditable(false);
        components.nomeField.setEditable(false);
        components.nomeSocialField.setEditable(false);
        components.cpfField.setEditable(false);
        components.nacionalidadeField.setEditable(false);
        components.idadeField.setEditable(false);
        components.nomeMaeField.setEditable(false);
        components.dataNascimentoField.setEditable(false);
        components.dataEntradaField.setEditable(false);
        components.dataField.setEditable(false);
        components.transferenciaBox.setEnabled(false);
        components.transferenciaMotivoField.setEditable(false);
        components.estadoCivilCombo.setEnabled(false);
        components.racaCorCombo.setEnabled(false);
        components.sexoCombo.setEnabled(false);
        components.generoCombo.setEnabled(false);
        components.orientacaoCombo.setEnabled(false);
    }

    private void saveRecord(JFrame frame, UIComponents components) {
        try {
            collectDataFromFields(components);

            // Validate required fields first
            if (!validateAndShowRequiredFieldErrors(frame)) {
                return;
            }

            // Validate health fields and consistency, show warnings if any
            if (!validateAndShowHealthWarnings(frame, components)) {
                return;
            }

            // Proceed with saving
            performSaveOperation(frame);
            
        } catch (NumberFormatException _) {
            JOptionPane.showMessageDialog(frame, "Idade deve ser um número válido!", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private boolean validateAndShowRequiredFieldErrors(JFrame frame) {
        String requiredErrors = validateRequiredFields();
        if (!requiredErrors.isEmpty()) {
            showValidationError(frame, "Campos Obrigatórios", requiredErrors);
            return false;
        }
        return true;
    }
    
    private boolean validateAndShowHealthWarnings(JFrame frame, UIComponents components) {
        String healthWarnings = validateHealthFields(components);
        String consistencyIssues = validateLogicalConsistency(components);
        
        if (!healthWarnings.isEmpty() || !consistencyIssues.isEmpty()) {
            StringBuilder allWarnings = new StringBuilder();
            if (!healthWarnings.isEmpty()) {
                allWarnings.append("Problemas nos dados de saúde:\n").append(healthWarnings).append("\n");
            }
            if (!consistencyIssues.isEmpty()) {
                allWarnings.append("Inconsistências encontradas:\n").append(consistencyIssues);
            }
            
            int choice = JOptionPane.showConfirmDialog(frame, 
                allWarnings.toString() + "\nDeseja continuar mesmo assim?", 
                "Avisos de Validação", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.WARNING_MESSAGE);
            
            return choice == JOptionPane.YES_OPTION;
        }
        return true;
    }
    
    private void performSaveOperation(JFrame frame) {
        Registro registro = createRegistroFromFields(components);
        boolean sucesso = saveOrUpdateRecord(registro);
        
        if (sucesso) {
            String mensagem = (id == 0) ? "Registro salvo com sucesso!" : "Registro atualizado com sucesso!";
            JOptionPane.showMessageDialog(frame, mensagem, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            frame.dispose();
        } else {
            String mensagem = (id == 0) ? "Erro ao salvar registro." : "Erro ao atualizar registro.";
            JOptionPane.showMessageDialog(frame, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private String validateRequiredFields() {
        StringBuilder errors = new StringBuilder();
        
        // Validação de identificação básica
        if (nome.isEmpty()) {
            errors.append("• Nome completo é obrigatório\n");
        }
        if (cpf.isEmpty()) {
            errors.append("• CPF é obrigatório\n");
        } else if (!isValidCPF(cpf)) {
            errors.append("• CPF deve conter 11 dígitos válidos\n");
        }
        if (idade <= 0 || idade > 120) {
            errors.append("• Idade deve ser um valor válido (1-120)\n");
        }
        if (nomeMae.isEmpty()) {
            errors.append("• Nome da mãe é obrigatório\n");
        }
        if (responsavel.isEmpty()) {
            errors.append("• Responsável pelo atendimento é obrigatório\n");
        }
        
        // Validação de datas
        if (!dataNascimento.isEmpty() && !isValidDate(dataNascimento)) {
            errors.append("• Data de nascimento deve estar no formato DD/MM/AAAA\n");
        }
        if (!dataEntrada.isEmpty() && !isValidDate(dataEntrada)) {
            errors.append("• Data de entrada deve estar no formato DD/MM/AAAA\n");
        }
        if (!data.isEmpty() && !isValidDate(data)) {
            errors.append("• Data do atendimento deve estar no formato DD/MM/AAAA\n");
        }
        
        return errors.toString();
    }
    
    private boolean isValidCPF(String cpf) {
        // Remove caracteres não numéricos e verifica se tem 11 dígitos
        String numericCPF = cpf.replaceAll("\\D", "");
        return numericCPF.length() == 11 && !numericCPF.matches("(\\d)\\1{10}");
    }
    
    private boolean isValidDate(String date) {
        // Validação básica de formato de data (DD/MM/YYYY ou DD-MM-YYYY)
        if (date == null || date.trim().isEmpty()) {
            return false;
        }
        
        String datePattern = "^(0\\d|[12]\\d|3[01])[/\\-](0\\d|1[0-2])[/\\-](19|20)\\d{2}$";
        return date.matches(datePattern);
    }
    
    private boolean isValidBloodPressure(String bp) {
        // Valida formato de pressão arterial (XXX/XX)
        String bpPattern = "^\\d{2,3}/\\d{2,3}$";
        return bp.matches(bpPattern);
    }
    
    
    private String validateHealthFields(UIComponents components) {
        StringBuilder warnings = new StringBuilder();
        
        validateWeightAndHeight(components, warnings);
        validateVitalSigns(components, warnings);
        
        return warnings.toString();
    }
    
    private void validateWeightAndHeight(UIComponents components, StringBuilder warnings) {
        String peso = components.pesoField.getText().trim();
        String altura = components.alturaField.getText().trim();
        
        if (!peso.isEmpty()) {
            try {
                double pesoValue = Double.parseDouble(peso.replace(",", "."));
                if (pesoValue <= 0 || pesoValue > 300) {
                    warnings.append("• Peso deve ser um valor válido (1-300 kg)\n");
                }
            } catch (NumberFormatException _) {
                warnings.append("• Peso deve ser um número válido\n");
            }
        }
        
        if (!altura.isEmpty()) {
            try {
                double alturaValue = Double.parseDouble(altura.replace(",", "."));
                if (alturaValue <= 0 || alturaValue > 3.0) {
                    warnings.append("• Altura deve ser um valor válido (0.1-3.0 metros)\n");
                }
            } catch (NumberFormatException _) {
                warnings.append("• Altura deve ser um número válido\n");
            }
        }
    }
    
    private void validateVitalSigns(UIComponents components, StringBuilder warnings) {
        String pa = components.paField.getText().trim();
        if (!pa.isEmpty() && !isValidBloodPressure(pa)) {
            warnings.append("• Pressão arterial deve estar no formato XXX/XX (ex: 120/80)\n");
        }
        
        String temperatura = components.tempField.getText().trim();
        if (!temperatura.isEmpty()) {
            try {
                double tempValue = Double.parseDouble(temperatura.replace(",", "."));
                if (tempValue < 30 || tempValue > 45) {
                    warnings.append("• Temperatura deve estar entre 30°C e 45°C\n");
                }
            } catch (NumberFormatException _) {
                warnings.append("• Temperatura deve ser um número válido\n");
            }
        }
    }
    
    private String validateLogicalConsistency(UIComponents components) {
        StringBuilder inconsistencies = new StringBuilder();
        
        validatePregnancyConsistency(components, inconsistencies);
        validateMedicationConsistency(components, inconsistencies);
        validateFamilyConsistency(components, inconsistencies);
        
        return inconsistencies.toString();
    }
    
    private void validatePregnancyConsistency(UIComponents components, StringBuilder inconsistencies) {
        // Check pregnancy-related consistency
        if (components.checkGravidez.isSelected() && components.checkGravN.isSelected()) {
            inconsistencies.append("• Não é possível estar grávida e não saber ao mesmo tempo\n");
        }
        
        // Check if pregnancy test is positive but pregnancy checkbox is not selected
        if (components.checkPosit.isSelected() && !components.checkGravidez.isSelected()) {
            inconsistencies.append("• Teste de gravidez positivo deve corresponder à gestação selecionada\n");
        }
        
        // Check contraceptive method consistency
        if (components.checkContracep.isSelected() && components.comboContra.getSelectedIndex() == 0) {
            inconsistencies.append("• Se usa contraceptivo, deve especificar qual método\n");
        }
    }
    
    private void validateMedicationConsistency(UIComponents components, StringBuilder inconsistencies) {
        // Check CAPS consistency
        if (components.checkCaps.isSelected() && components.txtNomeCaps.getText().trim().isEmpty()) {
            inconsistencies.append("• Se possui vínculo com CAPS, deve informar o nome/município\n");
        }
        
        // Check medication consistency
        if (components.checkMed.isSelected() && components.medField.getText().trim().isEmpty()) {
            inconsistencies.append("• Se usa medicamento contínuo, deve especificar quais\n");
        }
        
        if (components.checkMedicamento.isSelected() && components.medicaField.getText().trim().isEmpty()) {
            inconsistencies.append("• Se usa medicamento controlado, deve especificar quais\n");
        }
    }
    
    private void validateFamilyConsistency(UIComponents components, StringBuilder inconsistencies) {
        // Check children consistency
        if (components.checkFilhos.isSelected() && components.filhosCombo.getSelectedIndex() == 0) {
            inconsistencies.append("• Se possui filhos, deve informar quantos\n");
        }
        
        // Check dependents consistency
        if (components.checkDepen.isSelected() && components.depenCombo.getSelectedIndex() == 0) {
            inconsistencies.append("• Se possui dependentes, deve informar quantos\n");
        }
    }
    
    private void showValidationError(JFrame frame, String title, String errors) {
        JOptionPane.showMessageDialog(frame, 
            "Os seguintes campos devem ser corrigidos:\n\n" + errors, 
            title, 
            JOptionPane.WARNING_MESSAGE);
    }
    
    private Registro createRegistroFromFields(UIComponents components) {
        // First collect all data from UI components
        collectDataFromFields(components);
        
        // Create a basic Registro object with core fields
        Registro registro = new Registro(
            id, responsavel, nome, nomeSocial, cpf, nacionalidade, idade,
            nomeMae, dataNascimento, dataEntrada, data, transferencia,
            transferenciaMotivo, estadoCivil, racaCor, sexo, genero, orientacao
        );
        
        // Set additional fields from UI components
        // Education
        registro.setEscolaridade(getComboBoxValue(components.escolaridadeCombo));
            
            // Socioeconomic fields
            registro.setBeneficio(components.checkBeneficio.isSelected());
            registro.setBeneficioDescricao(components.benField.getText().trim());
            registro.setPossuiFilhos(components.checkFilhos.isSelected());
            registro.setNumeroFilhos(getComboBoxValue(components.filhosCombo));
            registro.setFilhosDescricao(components.filhosField.getText().trim());
            registro.setPossuiDependentes(components.checkDepen.isSelected());
            registro.setNumeroDependentes(getComboBoxValue(components.depenCombo));
            registro.setEncaminharNeeja(components.checkNeeja.isSelected());
            registro.setEncaminharAssistencia(components.checkAssis.isSelected());
            
            // Health conditions
            registro.setPossuiDeficiencia(components.checkDefi.isSelected());
            registro.setNaoSabeDeficiencia(components.naoSabeDefi.isSelected());
            registro.setDeficienciaDescricao(components.defiField.getText().trim());
            registro.setPossuiAlergia(components.checkIntole.isSelected());
            registro.setNaoSabeAlergia(components.naoSabeIntole.isSelected());
            registro.setAlergiaDescricao(components.intoleField.getText().trim());
            registro.setRealizouCirurgia(components.checkCirur.isSelected());
            registro.setNaoSabeCirurgia(components.naoSabeCirur.isSelected());
            registro.setCirurgiaDescricao(components.cirurField.getText().trim());
            
            // Chronic conditions
            registro.setHipertensao(components.checkHiper.isSelected());
            registro.setDiabetes(components.checkDiab.isSelected());
            registro.setHiv(components.checkHiv.isSelected());
            registro.setAutoimune(components.checkAutoIm.isSelected());
            registro.setOutraCondicaoCronica(components.checkOutra.isSelected());
            registro.setNaoSabeCondicoesCronicas(components.checkNaoSabeCron.isSelected());
            registro.setCondicoesCronicasObs(components.obsField.getText().trim());
            
            // Infectious diseases
            registro.setSifilis(components.checkSif.isSelected());
            registro.setHpv(components.checkHpv.isSelected());
            registro.setTuberculose(components.checkTub.isSelected());
            registro.setHepatiteB(components.checkHepatB.isSelected());
            registro.setHepatiteC(components.checkHepatC.isSelected());
            registro.setOutraDoencaInfecciosa(components.checkOutraD.isSelected());
            registro.setNaoSabeDoencasInfecciosas(components.checkNsei.isSelected());
            registro.setDoencasInfecciosasObs(components.obsDoeField.getText().trim());
            
            // Skin conditions
            registro.setPossuiDoencaPele(components.checkPele.isSelected());
            registro.setNaoSabeDoencaPele(components.checkNaoSei.isSelected());
            registro.setDoencaPeleDescricao(components.peleField.getText().trim());
            registro.setDoencaPeleObs(components.obsPeleField.getText().trim());
            
            // Medications
            registro.setUsaMedicamentoContinuo(components.checkMed.isSelected());
            registro.setMedicamentoContinuoDescricao(components.medField.getText().trim());
            registro.setTipoSanguineo(getComboBoxValue(components.sangueCombo));
            registro.setEncaminhamentos(components.sangField.getText().trim());
            
            // Women's health
            registro.setGestante(components.checkGravidez.isSelected());
            registro.setNaoSabeGestacao(components.checkGravN.isSelected());
            registro.setSemanaGestacao(getComboBoxValue(components.comboGest));
            registro.setUsaContraceptivo(components.checkContracep.isSelected());
            registro.setTipoContraceptivo(getComboBoxValue(components.comboContra));
            registro.setRealizouPapanicolau(components.checkPapa.isSelected());
            registro.setAnoPapanicolau(getComboBoxValue(components.comboPapa));
            registro.setOferecerContraceptivo(components.checkOfertarCont.isSelected());
            registro.setOferecerExamePreventivo(components.checkExam.isSelected());
            registro.setEncaminharPreNatal(components.checkPreNat.isSelected());
            
            // Men's health
            registro.setRealizouExameProstata(components.checkProst.isSelected());
            registro.setAnoExameProstata(getComboBoxValue(components.comboPros));
            registro.setHistoricoFamiliaProstata(components.checkHistPros.isSelected());
            registro.setFamiliarComProstata(getComboBoxValue(components.comboFam));
            registro.setRealizouVasectomia(components.checkVasec.isSelected());
            registro.setParceiraGestante(components.checkParcGest.isSelected());
            registro.setParticipaPreNatal(components.checkParcPre.isSelected());
            registro.setOferecerVasectomia(components.checkOferVas.isSelected());
            registro.setEncaminharPreNatalParceiro(components.checkOferPre.isSelected());
            
            // Mental health
            registro.setVinculoCaps(components.checkCaps.isSelected());
            registro.setNomeCapsMunicipio(components.txtNomeCaps.getText().trim());
            registro.setAnsiedade(components.checkAns.isSelected());
            registro.setDepressao(components.checkDepre.isSelected());
            registro.setBipolaridade(components.checkBip.isSelected());
            registro.setEsquizofrenia(components.checkEsq.isSelected());
            registro.setAutismo(components.checkAuti.isSelected());
            registro.setNaoSabeTranstornoMental(components.checkNCaps.isSelected());
            registro.setOutroTranstornoMental(components.capsField.getText().trim());
            registro.setUsaMedicamentoControlado(components.checkMedicamento.isSelected());
            registro.setNaoSabeMedicamentoControlado(components.checkNMedi.isSelected());
            registro.setMedicamentoControladoDescricao(components.medicaField.getText().trim());
            registro.setAcompanhamentoSaudeMental(components.checkSauMental.isSelected());
            registro.setMotivoAcompanhamentoSaudeMental(components.medcontrolField.getText().trim());
            
            // Substance use
            registro.setUsaAlcool(components.checkAlcool.isSelected());
            registro.setUsaCigarro(components.checkCigarro.isSelected());
            registro.setUsaMaconha(components.checkMaconha.isSelected());
            registro.setUsaCrack(components.checkCrack.isSelected());
            registro.setUsaCocaina(components.checkCocaina.isSelected());
            registro.setUsaAnfetaminas(components.checkAnfet.isSelected());
            registro.setUsaDrogasK(components.checkDrogK.isSelected());
            registro.setOutrasSubstancias(components.drogField.getText().trim());
            registro.setInteresseTratamento(components.checkGost.isSelected());
            registro.setSubstanciaParaTratamento(components.usoField.getText().trim());
            registro.setOferecerPsicologo(components.checkConsul.isSelected());
            registro.setOferecerPsiquiatra(components.checkConsulPsi.isSelected());
            registro.setEncaminharRenovacaoReceitas(components.checkRen.isSelected());
            registro.setOferecerGruposApoio(components.checkApoio.isSelected());
            
            // Vaccination
            registro.setVacinaCovid(components.checkCovid.isSelected());
            registro.setNaoSabeVacinaCovid(components.checkNConsul.isSelected());
            registro.setVacinaInfluenza(components.checkInluenza.isSelected());
            registro.setNaoSabeVacinaInfluenza(components.checkNInflue.isSelected());
            registro.setVacinaTetano(components.checkTetano.isSelected());
            registro.setNaoSabeVacinaTetano(components.checkNtetano.isSelected());
            registro.setVacinaHepatiteB(components.checkHepa.isSelected());
            registro.setNaoSabeVacinaHepatiteB(components.checkNHepa.isSelected());
            registro.setOferecerVacinaCovid(components.checkVCovid.isSelected());
            registro.setOferecerVacinaInfluenza(components.checkVInflu.isSelected());
            registro.setOferecerVacinaFebreAmarela(components.checkVFebre.isSelected());
            registro.setOferecerVacinaDuplaAdulto(components.checkVDup.isSelected());
            registro.setOferecerVacinaTripliceViral(components.checkVTrip.isSelected());
            registro.setOutrasVacinas(components.outraVacField.getText().trim());
            registro.setOferecerCarteirinha(components.checkOfVac.isSelected());
            
            // Clinical examination
            registro.setPeso(components.pesoField.getText().trim());
            registro.setAltura(components.alturaField.getText().trim());
            registro.setImc(components.imcField.getText().trim());
            registro.setPressaoArterial(components.paField.getText().trim());
            registro.setFrequenciaCardiaca(components.fcField.getText().trim());
            registro.setSaturacaoOxigenio(components.satField.getText().trim());
            registro.setTemperatura(components.tempField.getText().trim());
            registro.setTosse(components.checkTosse.isSelected());
            registro.setCoriza(components.checkCori.isSelected());
            registro.setEspirros(components.checkEspir.isSelected());
            registro.setFebre(components.checkFebre.isSelected());
            registro.setCalafrios(components.checkCalaf.isSelected());
            registro.setOutrosSintomas(components.outrosSintField.getText().trim());
            registro.setDataInicioSintomas(components.dtIniField.getText().trim());
            registro.setLesoesFerimentos(components.checkFer.isSelected());
            registro.setLocalLesoes(components.localField.getText().trim());
            registro.setCondicaoGeral(components.condField.getText().trim());
            registro.setTesteGravidezPositivo(components.checkPosit.isSelected());
            registro.setTesteGravidezNegativo(components.checkNeg.isSelected());
            registro.setTesteGravidezNaoRealizado(components.checkNReal.isSelected());
            registro.setColetaEscarro(components.checkColet.isSelected());
            registro.setOutrasQueixas(components.checkQuei.isSelected());
            registro.setOutrasQueixasDescricao(components.queiField.getText().trim());
            registro.setQueixaOdontologica(components.checkOdon.isSelected());
            registro.setQueixaOdontologicaDescricao(components.odonField.getText().trim());
            registro.setNecessitaDentista(components.checkImedOdon.isSelected());
            registro.setEncaminhamentoFinal(components.encaminhamentoField.getText().trim());
        
        return registro;
    }
    
    private boolean saveOrUpdateRecord(Registro registro) {
        return (id == 0) ? dao.adicionarRegistroCompleto(registro) : dao.atualizarRegistroCompleto(id, registro);
    }

    private void collectDataFromFields(UIComponents components) {
        responsavel = components.resField.getText().trim();
        nome = components.nomeField.getText().trim();
        nomeSocial = components.nomeSocialField.getText().trim();
        cpf = components.cpfField.getText().trim();
        nacionalidade = components.nacionalidadeField.getText().trim();
        
        // Validate and parse age
        String idadeText = components.idadeField.getText().trim();
        idade = idadeText.isEmpty() ? 0 : Integer.parseInt(idadeText);
        
        nomeMae = components.nomeMaeField.getText().trim();
        dataNascimento = components.dataNascimentoField.getText().trim();
        dataEntrada = components.dataEntradaField.getText().trim();
        data = components.dataField.getText().trim();
        transferencia = components.transferenciaBox.isSelected();
        transferenciaMotivo = components.transferenciaMotivoField.getText().trim();
        
        // Handle combo box selections with null safety
        estadoCivil = getComboBoxValue(components.estadoCivilCombo);
        racaCor = getComboBoxValue(components.racaCorCombo);
        sexo = getComboBoxValue(components.sexoCombo);
        genero = getComboBoxValue(components.generoCombo);
        orientacao = getComboBoxValue(components.orientacaoCombo);
    }
    
    private String getComboBoxValue(JComboBox<String> comboBox) {
        Object selected = comboBox.getSelectedItem();
        return (selected != null && !selected.toString().trim().isEmpty()) ? selected.toString().trim() : "";
    }

    private JPanel linha(String labelText, JComponent campo) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.BLACK);
        JLabel label = new JLabel(labelText);
        label.setForeground(Color.WHITE);
        label.setPreferredSize(new Dimension(180, 25));
        panel.add(label, BorderLayout.WEST);
        panel.add(campo, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel criarPainelComPadding() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        panel.setBackground(Color.BLACK);
        return panel;
    }

    // Helper methods for better UI layout and grouping
    private JPanel createGroupPanel(String title, JComponent... components) {
        JPanel groupPanel = new JPanel();
        groupPanel.setLayout(new BoxLayout(groupPanel, BoxLayout.Y_AXIS));
        TitledBorder border = BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(Color.YELLOW, Color.YELLOW.darker()), title, 
            TitledBorder.LEFT, TitledBorder.TOP, 
            new Font(Font.SANS_SERIF, Font.BOLD, 12));
        border.setTitleColor(Color.YELLOW);
        groupPanel.setBorder(border);
        groupPanel.setBackground(Color.BLACK);
        
        for (int i = 0; i < components.length; i++) {
            JComponent component = components[i];
            
            // Add consistent left alignment for all components
            if (component instanceof JCheckBox) {
                JPanel checkboxPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
                checkboxPanel.setBackground(Color.BLACK);
                checkboxPanel.add(component);
                groupPanel.add(checkboxPanel);
            } else {
                // For text fields and combo boxes, add some left margin
                JPanel fieldPanel = new JPanel(new BorderLayout());
                fieldPanel.setBackground(Color.BLACK);
                fieldPanel.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 5));
                fieldPanel.add(component, BorderLayout.CENTER);
                groupPanel.add(fieldPanel);
            }
            
            // Add spacing between components (except after the last one)
            if (i < components.length - 1) {
                groupPanel.add(Box.createVerticalStrut(5));
            }
        }
        
        return groupPanel;
    }
    
    private JPanel createSectionPanel(String title) {
        JPanel sectionPanel = new JPanel();
        sectionPanel.setLayout(new BoxLayout(sectionPanel, BoxLayout.Y_AXIS));
        TitledBorder border = BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(Color.YELLOW, Color.YELLOW.darker()), title, 
            TitledBorder.LEFT, TitledBorder.TOP, 
            new Font(Font.SANS_SERIF, Font.BOLD, 12));
        border.setTitleColor(Color.YELLOW);
        sectionPanel.setBorder(border);
        sectionPanel.setBackground(Color.BLACK);
        return sectionPanel;
    }
    
    private JPanel createCheckboxGroup(JCheckBox... checkboxes) {
        JPanel checkboxPanel = new JPanel();
        checkboxPanel.setLayout(new BoxLayout(checkboxPanel, BoxLayout.Y_AXIS));
        checkboxPanel.setBackground(Color.BLACK);
        
        for (int i = 0; i < checkboxes.length; i++) {
            // Align checkboxes to the left with consistent padding
            JPanel cbPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
            cbPanel.setBackground(Color.BLACK);
            cbPanel.add(checkboxes[i]);
            checkboxPanel.add(cbPanel);
            
            if (i < checkboxes.length - 1) {
                checkboxPanel.add(Box.createVerticalStrut(3));
            }
        }
        
        return checkboxPanel;
    }
    
    private JPanel createFieldPanel(JComponent component) {
        JPanel fieldPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
        fieldPanel.setBackground(Color.BLACK);
        fieldPanel.add(component);
        return fieldPanel;
    }
    
    // Special linha method for combo boxes that prevents expansion
    private JPanel linhaCombo(String labelText, JComboBox<String> comboBox) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.BLACK);
        panel.setPreferredSize(new Dimension(600, 30)); // Set consistent height
        
        // Create label with exact alignment properties
        JLabel label = new JLabel(labelText);
        label.setForeground(Color.WHITE);
        label.setPreferredSize(new Dimension(180, 30));
        label.setVerticalAlignment(SwingConstants.CENTER);
        label.setHorizontalAlignment(SwingConstants.LEFT);
        
        panel.add(label, BorderLayout.WEST);
        
        // Create combo box container with perfect vertical centering and left alignment
        JPanel comboWrapper = new JPanel();
        comboWrapper.setLayout(new GridBagLayout());
        comboWrapper.setBackground(Color.BLACK);
        
        // GridBagConstraints for left alignment and vertical centering
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 1.0; // Allow horizontal expansion
        gbc.fill = GridBagConstraints.NONE; // Don't fill the component
        gbc.insets = new Insets(0, 0, 0, 0);
        
        comboWrapper.add(comboBox, gbc);
        
        panel.add(comboWrapper, BorderLayout.CENTER);
        
        return panel;
    }

    // Force combo box sizes after layout is complete
    private void forceComboBoxSizes(UIComponents components) {
        // Identity combos - optimized for longest options
        setComboBoxPreferredSize(components.estadoCivilCombo, 110);    // "União Estável"
        setComboBoxPreferredSize(components.racaCorCombo, 90);        // "Indígena"
        setComboBoxPreferredSize(components.sexoCombo, 90);           // "Masculino", "Feminino"
        setComboBoxPreferredSize(components.generoCombo, 130);        // "Mulher Trans", "Não binário"
        setComboBoxPreferredSize(components.orientacaoCombo, 110);    // "Heterossexual", "Homossexual"
        
        // Education - optimized for education levels
        setComboBoxPreferredSize(components.escolaridadeCombo, 160);  // "Superior Incompleto"
        
        // Numeric combos - very small for numbers
        setComboBoxPreferredSize(components.filhosCombo, 50);         // "1", "2", "3+"
        setComboBoxPreferredSize(components.depenCombo, 50);          // "1", "2", "3+"
        
        // Health combos
        setComboBoxPreferredSize(components.sangueCombo, 80);         // "AB+", "AB-", "Não sabe"
        
        // Women's health combos
        setComboBoxPreferredSize(components.comboGest, 60);           // Pregnancy weeks "40"
        setComboBoxPreferredSize(components.comboContra, 180);        // "Anticoncepcional Injetável"
        setComboBoxPreferredSize(components.comboPapa, 70);           // Year "2025"
        
        // Men's health combos
        setComboBoxPreferredSize(components.comboPros, 70);           // Year "2025"
        setComboBoxPreferredSize(components.comboFam, 140);           // "Primo de primeiro grau"
    }

    private void setupInputValidation(UIComponents components) {
        // Formatação e validação de CPF
        addCPFFormatting(components.cpfField);
        
        // Formatação de data para campos de data
        addDateFormatting(components.dataNascimentoField);
        addDateFormatting(components.dataEntradaField);
        addDateFormatting(components.dataField);
        
        // Validação numérica para idade
        addNumericValidation(components.idadeField);
        
        // Validação numérica para peso e altura
        addDecimalValidation(components.pesoField);
        addDecimalValidation(components.alturaField);
        addDecimalValidation(components.tempField);
    }
    
    private void addCPFFormatting(JTextField field) {
        field.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                String text = field.getText().replaceAll("\\D", "");
                if (text.length() <= 11) {
                    StringBuilder formatted = new StringBuilder();
                    for (int i = 0; i < text.length(); i++) {
                        if (i == 3 || i == 6) {
                            formatted.append(".");
                        } else if (i == 9) {
                            formatted.append("-");
                        }
                        formatted.append(text.charAt(i));
                    }
                    field.setText(formatted.toString());
                }
            }
        });
    }
    
    private void addDateFormatting(JTextField field) {
        field.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                String text = field.getText().replaceAll("\\D", "");
                if (text.length() <= 8) {
                    StringBuilder formatted = new StringBuilder();
                    for (int i = 0; i < text.length(); i++) {
                        if (i == 2 || i == 4) {
                            formatted.append("/");
                        }
                        formatted.append(text.charAt(i));
                    }
                    field.setText(formatted.toString());
                }
            }
        });
    }
    
    private void addNumericValidation(JTextField field) {
        field.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
                    evt.consume();
                }
            }
        });
    }
    
    private void addDecimalValidation(JTextField field) {
        field.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                String text = field.getText();
                
                // Permite apenas dígitos, separadores decimais e backspace
                boolean isValidChar = Character.isDigit(c) || c == '.' || c == ',' || c == java.awt.event.KeyEvent.VK_BACK_SPACE;
                
                // Verifica se está tentando adicionar segundo separador decimal
                boolean isSecondDecimalSeparator = (c == '.' || c == ',') && (text.contains(".") || text.contains(","));
                
                if (!isValidChar || isSecondDecimalSeparator) {
                    evt.consume();
                }
            }
        });
    }
    
    private void triggerEventHandlers(UIComponents components) {
        // Aciona manipuladores de eventos para campos socioeconômicos
        if (components.checkBeneficio.isSelected()) {
            components.benField.setEnabled(true);
        }
        if (components.checkFilhos.isSelected()) {
            components.filhosCombo.setEnabled(true);
            components.filhosField.setEnabled(true);
        }
        if (components.checkDepen.isSelected()) {
            components.depenCombo.setEnabled(true);
        }
        
        // Aciona manipuladores de eventos para condições de saúde
        if (components.checkDefi.isSelected()) {
            components.defiField.setEnabled(true);
        }
        if (components.checkIntole.isSelected()) {
            components.intoleField.setEnabled(true);
        }
        if (components.checkCirur.isSelected()) {
            components.cirurField.setEnabled(true);
        }
        if (components.checkOutra.isSelected()) {
            components.obsField.setEnabled(true);
        }
        if (components.checkOutraD.isSelected()) {
            components.obsDoeField.setEnabled(true);
        }
        if (components.checkPele.isSelected()) {
            components.peleField.setEnabled(true);
            components.obsPeleField.setEnabled(true);
        }
        if (components.checkMed.isSelected()) {
            components.medField.setEnabled(true);
        }
        
        // Aciona manipuladores de eventos para saúde da mulher
        if (components.checkGravidez.isSelected()) {
            components.comboGest.setEnabled(true);
        }
        if (components.checkContracep.isSelected()) {
            components.comboContra.setEnabled(true);
        }
        if (components.checkPapa.isSelected()) {
            components.comboPapa.setEnabled(true);
        }
        
        // Aciona manipuladores de eventos para saúde do homem
        if (components.checkProst.isSelected()) {
            components.comboPros.setEnabled(true);
        }
        if (components.checkHistPros.isSelected()) {
            components.comboFam.setEnabled(true);
        }
        
        // Aciona manipuladores de eventos para saúde mental
        if (components.checkCaps.isSelected()) {
            components.txtNomeCaps.setEnabled(true);
        }
        if (components.checkNCaps.isSelected()) {
            components.capsField.setEnabled(true);
        }
        if (components.checkMedicamento.isSelected()) {
            components.medicaField.setEnabled(true);
        }
        if (components.checkSauMental.isSelected()) {
            components.medcontrolField.setEnabled(true);
        }
        if (components.checkGost.isSelected()) {
            components.usoField.setEnabled(true);
        }
        
        // Aciona manipuladores de eventos para uso de substâncias
        if (components.checkAlcool.isSelected() || components.checkCigarro.isSelected() || 
            components.checkMaconha.isSelected() || components.checkCrack.isSelected() || 
            components.checkCocaina.isSelected() || components.checkAnfet.isSelected() || 
            components.checkDrogK.isSelected()) {
            components.drogField.setEnabled(true);
        }
        
        // Aciona manipuladores de eventos para vacinação
        if (components.checkVCovid.isSelected() || components.checkVInflu.isSelected() || 
            components.checkVFebre.isSelected() || components.checkVDup.isSelected() || 
            components.checkVTrip.isSelected()) {
            components.outraVacField.setEnabled(true);
        }
        
        // Aciona manipuladores de eventos para exame clínico
        if (components.checkFer.isSelected()) {
            components.localField.setEnabled(true);
        }
        if (components.checkQuei.isSelected()) {
            components.queiField.setEnabled(true);
        }
        if (components.checkOdon.isSelected()) {
            components.odonField.setEnabled(true);
        }
    }
    
    // Helper method for creating vertical spacing
    private Component createVerticalStrut(int height) {
        return Box.createVerticalStrut(height);
    }

    private void updateGenderTabsVisibility(String biologicalSex) {
        if (tabbedPane == null || components == null) return;
        
        // Obtém aba selecionada antes de fazer mudanças
        int currentTab = tabbedPane.getSelectedIndex();
        
        if ("Feminino".equals(biologicalSex)) {
            // Limpa campos de saúde do homem antes de trocar
            clearMensHealthFields();
            
            // Mostra aba saúde da mulher, esconde aba saúde do homem
            setTabEnabled(womenHealthTabIndex, true);
            setTabEnabled(menHealthTabIndex, false);
            
            // Se estava na aba saúde do homem, muda para saúde da mulher
            if (currentTab == menHealthTabIndex) {
                tabbedPane.setSelectedIndex(womenHealthTabIndex);
            }
        } else if ("Masculino".equals(biologicalSex)) {
            // Limpa campos de saúde da mulher antes de trocar
            clearWomensHealthFields();
            
            // Mostra aba saúde do homem, esconde aba saúde da mulher
            setTabEnabled(menHealthTabIndex, true);
            setTabEnabled(womenHealthTabIndex, false);
            
            // Se estava na aba saúde da mulher, muda para saúde do homem
            if (currentTab == womenHealthTabIndex) {
                tabbedPane.setSelectedIndex(menHealthTabIndex);
            }
        } else {
            // Limpa ambos os campos específicos por gênero quando nenhum sexo selecionado
            clearWomensHealthFields();
            clearMensHealthFields();
            
            // Nenhum sexo biológico selecionado, esconde ambas as abas específicas
            setTabEnabled(womenHealthTabIndex, false);
            setTabEnabled(menHealthTabIndex, false);
            
            // Se estava em qualquer aba de gênero, muda para aba de identificação
            if (currentTab == womenHealthTabIndex || currentTab == menHealthTabIndex) {
                tabbedPane.setSelectedIndex(1);
            }
        }
    }
    
    private void setTabEnabled(int tabIndex, boolean enabled) {
        if (tabIndex >= 0 && tabIndex < tabbedPane.getTabCount()) {
            tabbedPane.setEnabledAt(tabIndex, enabled);
            // Opcionalmente muda cor da aba para indicar estado desabilitado
            if (!enabled) {
                tabbedPane.setForegroundAt(tabIndex, java.awt.Color.GRAY);
            } else {
                tabbedPane.setForegroundAt(tabIndex, null);
            }
        }
    }
    
    private void clearWomensHealthFields() {
        if (components == null) return;
        
        // Limpa seção de gravidez
        components.checkGravidez.setSelected(false);
        components.checkGravN.setSelected(false);
        components.comboGest.setSelectedIndex(0);
        components.comboGest.setEnabled(false);
        
        // Limpa seção de contracepção
        if (components.txtContracep != null) {
            components.txtContracep.setText("");
        }
        components.checkContracep.setSelected(false);
        components.comboContra.setSelectedIndex(0);
        components.comboContra.setEnabled(false);
        
        // Limpa seção de exame preventivo
        components.checkPapa.setSelected(false);
        components.comboPapa.setSelectedIndex(0);
        components.comboPapa.setEnabled(false);
        
        // Limpa seção de serviços a ofertar
        components.checkOfertarCont.setSelected(false);
        components.checkExam.setSelected(false);
        components.checkPreNat.setSelected(false);
    }
    
    private void clearMensHealthFields() {
        if (components == null) return;
        
        // Limpa seção de exame de próstata
        components.checkProst.setSelected(false);
        components.comboPros.setSelectedIndex(0);
        components.comboPros.setEnabled(false);
        
        // Limpa seção de histórico familiar
        components.checkHistPros.setSelected(false);
        components.comboFam.setSelectedIndex(0);
        components.comboFam.setEnabled(false);
        
        // Limpa seção de saúde reprodutiva
        components.checkVasec.setSelected(false);
        components.checkParcGest.setSelected(false);
        components.checkParcPre.setSelected(false);
        
        // Limpa seção de serviços a ofertar
        components.checkOferVas.setSelected(false);
        components.checkOferPre.setSelected(false);
    }
}
