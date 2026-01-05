package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import dao.UserDAO;
import model.User;
import java.security.MessageDigest;
import java.util.Base64;


public class LoginScreen extends JFrame {

    private static final String ERRO_VALIDACAO = "Erro de Validação";
    
    private JPanel panelCamp, panelImag, panelImag2, panelBtt, panelMain;
    private JButton loginBtt, cadasBtt;
    private JTextField txtUser, txtLog, txtCpf, txtEmail;
    private JPasswordField txtPass;

    public LoginScreen(){
        initComp();
        funcTela();
        setVisible(true);
    }


    private void initComp(){
        setTitle("Ficha de Identificação");
        setSize(550, 450);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        try {
            ImageIcon icone = new ImageIcon(getClass().getResource("/img/icone.png"));
            setIconImage(icone.getImage());
        } catch (Exception e) {
            // Ícone não encontrado, continua sem ele
        }
    }


    private void funcTela(){
    
    panelMain = new JPanel();
    panelMain.setLayout(new BoxLayout(panelMain, BoxLayout.Y_AXIS));
    panelMain.setBackground(Color.BLACK);
    panelMain.setBorder(new EmptyBorder(20, 20, 20, 20));

   
    panelImag = new PanelCImagem("/img/iconePanel.png");
    panelImag.setPreferredSize(new Dimension(150, 100));
    panelImag.setAlignmentX(Component.CENTER_ALIGNMENT); // centraliza dentro do BoxLayout

    
    panelCamp = new JPanel(new GridBagLayout());
    panelCamp.setBackground(Color.BLACK);
    panelCamp.setBorder(new EmptyBorder(20, 10, 20, 10));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.insets = new Insets(10, 10, 10, 10); // espaçamento entre componentes

    JLabel lblUser = new JLabel("Usuário: ", SwingConstants.RIGHT);
    lblUser.setForeground(Color.WHITE); 
    txtUser = new JTextField(25);

    JLabel lblPass = new JLabel("Senha: ", SwingConstants.RIGHT);
    lblPass.setForeground(Color.WHITE);
    txtPass = new JPasswordField(20);

    gbc.gridx = 0;
    gbc.gridy = 0;
    panelCamp.add(lblUser, gbc);

    gbc.gridx = 1;
    gbc.gridy = 0;
    panelCamp.add(txtUser, gbc);

    gbc.gridx = 0;
    gbc.gridy = 1;
    panelCamp.add(lblPass, gbc);

    gbc.gridx = 1;
    gbc.gridy = 1;
    panelCamp.add(txtPass, gbc);

    
    panelBtt = new JPanel();
    panelBtt.setLayout(new BoxLayout(panelBtt, BoxLayout.Y_AXIS)); 
    panelBtt.setBackground(Color.BLACK);
    panelBtt.setBorder(new EmptyBorder(20, 20, 20, 20));

    loginBtt = new JButton("Acessar");
    loginBtt.setBackground(Color.YELLOW);
    loginBtt.setOpaque(true);
    loginBtt.setBorderPainted(false);
    loginBtt.setAlignmentX(Component.CENTER_ALIGNMENT); 


    cadasBtt = new JButton("Cadastrar User");
    cadasBtt.setBackground(Color.YELLOW);
    cadasBtt.setOpaque(true);
    cadasBtt.setBorderPainted(false);
    cadasBtt.setAlignmentX(Component.CENTER_ALIGNMENT); 
  

    panelBtt.add(loginBtt);
    panelBtt.add(Box.createRigidArea(new Dimension(0, 25))); 
    panelBtt.add(cadasBtt);  
    panelBtt.setAlignmentX(Component.CENTER_ALIGNMENT); 
        

    loginBtt.addActionListener(e -> {
        logarTela();
    });

    cadasBtt.addActionListener(e -> {
        novoCadastro();
    });

        
    panelMain.add(panelImag);
    panelMain.add(panelCamp);
    panelMain.add(panelBtt);

        
    add(panelMain, BorderLayout.CENTER);

    }


    private void logarTela(){
        String usuario = txtUser.getText();
        String senha = new String(txtPass.getPassword());

        if(usuario.isEmpty() || senha.isEmpty()){
            JOptionPane.showMessageDialog(this, "Preencha os Campos Obrigatórios");
            return;
        }

        // Criptografa senha para comparação
        String senhaEncriptada = encriptarSenha(senha);
        
        UserDAO dao = new UserDAO();
        boolean login = dao.validarLogin(usuario, senhaEncriptada);

        if(login){
            this.dispose();
            new SearchScreen();
        } else {
            JOptionPane.showMessageDialog(this, "Usuário ou senha incorretos", "Tente novamente", JOptionPane.ERROR_MESSAGE);
        }

    }

    private void novoCadastro(){
        JFrame frame = new JFrame();
        frame.setTitle("Cadastro de Usuario");
        frame.setSize(400, 500);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        try {
            ImageIcon icone = new ImageIcon(getClass().getResource("/img/icone.png"));
            frame.setIconImage(icone.getImage());
        } catch (Exception e) {
            // Ícone não encontrado, continua sem ele
        }


        JPanel panelSecond = new JPanel();
        panelSecond.setLayout(new BoxLayout(panelSecond, BoxLayout.Y_AXIS));
        panelSecond.setBackground(Color.BLACK);
        panelSecond.setBorder(new EmptyBorder(10, 10, 10, 10));


        panelImag2 = new PanelCImagem("/img/logocadas.png");
        panelImag2.setPreferredSize(new Dimension(400, 150));
        panelImag2.setBorder(new EmptyBorder(10, 10, 10, 10));


        JPanel panelCad = new JPanel(new GridBagLayout());
        panelCad.setBorder(new EmptyBorder(20, 20 ,20 ,20));
        panelCad.setBackground(Color.BLACK);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel lblLog = new JLabel("Usuario: ", SwingConstants.RIGHT);
        lblLog.setForeground(Color.WHITE);
        txtLog = new JTextField(25);

        JLabel lblSen = new JLabel("Senha: ", SwingConstants.RIGHT);
        lblSen.setForeground(Color.WHITE);
        JPasswordField txtSenha = new JPasswordField(20);

        JLabel lblCpf = new JLabel("CPF: ", SwingConstants.RIGHT);
        lblCpf.setForeground(Color.WHITE);
        txtCpf = new JTextField(14);
        
        // Formatação automática do CPF
        adicionarFormatacaoCPF(txtCpf);

        JLabel lblEmail = new JLabel("Email: ", SwingConstants.RIGHT);
        lblEmail.setForeground(Color.WHITE);
        txtEmail = new JTextField(25);



        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panelCad.add(lblLog, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelCad.add(txtLog, gbc);


        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panelCad.add(lblSen, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelCad.add(txtSenha, gbc);


        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panelCad.add(lblCpf, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelCad.add(txtCpf, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panelCad.add(lblEmail, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelCad.add(txtEmail, gbc);




        JPanel panelButtons = new JPanel();
        panelButtons.setBackground(Color.BLACK);
        panelButtons.setBorder(new EmptyBorder(10, 10, 10, 10));
        JButton salvar = new JButton("Salvar");
        salvar.setBackground(Color.YELLOW);
        salvar.setOpaque(true);
        salvar.setBorderPainted(false);
        salvar.setAlignmentX(Component.CENTER_ALIGNMENT);
        salvar.addActionListener(_ -> {
            adicionarReg(txtSenha, frame);
        });
        panelButtons.add(salvar);


        panelSecond.add(panelCad);
        panelSecond.add(panelButtons);


        frame.add(panelSecond, BorderLayout.CENTER);
        frame.add(panelImag2, BorderLayout.NORTH);
        frame.setVisible(true);

    }

    private void adicionarReg(JPasswordField senhaField, JFrame cadastroFrame){
        String usuario = txtLog.getText().trim();
        String senha = new String(senhaField.getPassword()).trim();
        String cpf = txtCpf.getText().trim();
        String email = txtEmail.getText().trim();

        // Validações de campos obrigatórios
        if(usuario.isEmpty() || senha.isEmpty() || cpf.isEmpty() || email.isEmpty()){
            JOptionPane.showMessageDialog(this, "Todos os campos são obrigatórios!", ERRO_VALIDACAO, JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validações específicas
        if(!validarUsuario(usuario)){
            JOptionPane.showMessageDialog(this, "Usuário deve ter entre 3 e 20 caracteres e conter apenas letras, números e underscore!", ERRO_VALIDACAO, JOptionPane.ERROR_MESSAGE);
            return;
        }

        if(!validarSenha(senha)){
            JOptionPane.showMessageDialog(this, "Senha deve ter pelo menos 6 caracteres!", ERRO_VALIDACAO, JOptionPane.ERROR_MESSAGE);
            return;
        }

        if(!validarCPF(cpf)){
            JOptionPane.showMessageDialog(this, "CPF inválido! Use o formato: 000.000.000-00 ou apenas números.", ERRO_VALIDACAO, JOptionPane.ERROR_MESSAGE);
            return;
        }

        if(!validarEmail(email)){
            JOptionPane.showMessageDialog(this, "Email inválido! Use um formato válido como: exemplo@dominio.com", ERRO_VALIDACAO, JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Verificação de duplicatas
        UserDAO dao = new UserDAO();
        
        if(dao.usuarioExiste(usuario)){
            JOptionPane.showMessageDialog(this, "Este nome de usuário já está em uso! Escolha outro nome de usuário.", ERRO_VALIDACAO, JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if(dao.cpfExiste(cpf)){
            JOptionPane.showMessageDialog(this, "Este CPF já está cadastrado! Cada CPF pode ter apenas um cadastro.", ERRO_VALIDACAO, JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if(dao.emailExiste(email)){
            JOptionPane.showMessageDialog(this, "Este email já está cadastrado! Use outro endereço de email.", ERRO_VALIDACAO, JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Criptografa senha antes de salvar
        String senhaEncriptada = encriptarSenha(senha);
        
        User cadas = new User(usuario, senhaEncriptada, cpf, email);

        if(dao.adicionarCad(cadas)){
            JOptionPane.showMessageDialog(this, "Cadastro Adicionado com Sucesso!");
            cadastroFrame.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao Cadastrar Usuário", "Tente Novamente", JOptionPane.ERROR_MESSAGE);
        }

    }

    // Validação de nome de usuário
    private boolean validarUsuario(String usuario) {
        return usuario.length() >= 3 && usuario.length() <= 20 && 
               usuario.matches("^\\w+$");
    }

    // Validação de senha
    private boolean validarSenha(String senha) {
        return senha.length() >= 6;
    }

    // Validação de CPF
    private boolean validarCPF(String cpf) {
        String cpfLimpo = cpf.replaceAll("\\D", "");
        
        if (cpfLimpo.length() != 11) {
            return false;
        }
        
        if (cpfLimpo.matches("(\\d)\\1{10}")) {
            return false;
        }
        
        // Cálculo dos dígitos verificadores
        try {
            int[] digitos = new int[11];
            for (int i = 0; i < 11; i++) {
                digitos[i] = Character.getNumericValue(cpfLimpo.charAt(i));
            }
            
            // Primeiro dígito verificador
            int soma = 0;
            for (int i = 0; i < 9; i++) {
                soma += digitos[i] * (10 - i);
            }
            int primeiroDigito = 11 - (soma % 11);
            if (primeiroDigito >= 10) primeiroDigito = 0;
            
            // Segundo dígito verificador
            soma = 0;
            for (int i = 0; i < 10; i++) {
                soma += digitos[i] * (11 - i);
            }
            int segundoDigito = 11 - (soma % 11);
            if (segundoDigito >= 10) segundoDigito = 0;
            
            return digitos[9] == primeiroDigito && digitos[10] == segundoDigito;
            
        } catch (Exception _) {
            return false;
        }
    }

    // Validação de email
    private boolean validarEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        return email.matches(emailRegex);
    }

    // Formatação automática do CPF
    private void adicionarFormatacaoCPF(JTextField campoCpf) {
        campoCpf.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                String texto = campoCpf.getText().replaceAll("\\D", "");
                StringBuilder cpfFormatado = new StringBuilder();
                
                for (int i = 0; i < texto.length() && i < 11; i++) {
                    if (i == 3 || i == 6) {
                        cpfFormatado.append(".");
                    } else if (i == 9) {
                        cpfFormatado.append("-");
                    }
                    cpfFormatado.append(texto.charAt(i));
                }
                
                campoCpf.setText(cpfFormatado.toString());
            }
        });
    }

    // Criptografia de senha usando SHA-256
    private String encriptarSenha(String senha) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(senha.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            e.printStackTrace();
            return senha;
        }
    }
}
