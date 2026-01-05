package dao;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;

import model.Registro;

public class RegistroDAO extends DAO {

    public List<Registro> buscarPorNome(String nome) {
        String sql = "SELECT id, responsavel, nome, cpf, idade, nomeMae FROM registro WHERE nome LIKE ? ORDER BY nome";

        List<Registro> lista = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nome + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Registro(
                    rs.getInt("id"),
                    rs.getString("responsavel"),
                    rs.getString("nome"),
                    rs.getString("cpf"),
                    rs.getInt("idade"),
                    rs.getString("nomeMae")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public Registro buscarPorId(int id) {
        String sql = "SELECT * FROM registro WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Criar Registro com campos básicos usando construtor
                Registro registro = new Registro(
                    rs.getInt("id"),
                    rs.getString("responsavel"),
                    rs.getString("nome"),
                    rs.getString("nomeSocial"),
                    rs.getString("cpf"),
                    rs.getString("nacionalidade"),
                    rs.getInt("idade"),
                    rs.getString("nomeMae"),
                    rs.getString("dataNasc"),
                    rs.getString("dataEntrada"),
                    rs.getString("data"),
                    rs.getBoolean("transferencia"),
                    rs.getString("transferenciaMotivo"),
                    rs.getString("estadoCivil"),
                    rs.getString("raca"),
                    rs.getString("sexoBio"),
                    rs.getString("genero"),
                    rs.getString("orientSex")
                );
                
                // Definir campos adicionais usando setters
                registro.setEscolaridade(rs.getString("escolaridade"));
                
                // Campos socioeconômicos
                registro.setBeneficio(rs.getBoolean("beneficio"));
                registro.setBeneficioDescricao(rs.getString("beneficioDescricao"));
                registro.setPossuiFilhos(rs.getBoolean("possuiFilhos"));
                registro.setNumeroFilhos(rs.getString("numeroFilhos"));
                registro.setFilhosDescricao(rs.getString("filhosDescricao"));
                registro.setPossuiDependentes(rs.getBoolean("possuiDependentes"));
                registro.setNumeroDependentes(rs.getString("numeroDependentes"));
                registro.setEncaminharNeeja(rs.getBoolean("encaminharNeeja"));
                registro.setEncaminharAssistencia(rs.getBoolean("encaminharAssistencia"));
                
                // Condições de saúde
                registro.setPossuiDeficiencia(rs.getBoolean("possuiDeficiencia"));
                registro.setNaoSabeDeficiencia(rs.getBoolean("naoSabeDeficiencia"));
                registro.setDeficienciaDescricao(rs.getString("deficienciaDescricao"));
                registro.setPossuiAlergia(rs.getBoolean("possuiAlergia"));
                registro.setNaoSabeAlergia(rs.getBoolean("naoSabeAlergia"));
                registro.setAlergiaDescricao(rs.getString("alergiaDescricao"));
                registro.setRealizouCirurgia(rs.getBoolean("realizouCirurgia"));
                registro.setNaoSabeCirurgia(rs.getBoolean("naoSabeCirurgia"));
                registro.setCirurgiaDescricao(rs.getString("cirurgiaDescricao"));
                
                // Condições crônicas
                registro.setHipertensao(rs.getBoolean("hipertensao"));
                registro.setDiabetes(rs.getBoolean("diabetes"));
                registro.setHiv(rs.getBoolean("hiv"));
                registro.setAutoimune(rs.getBoolean("autoimune"));
                registro.setOutraCondicaoCronica(rs.getBoolean("outraCondicaoCronica"));
                registro.setNaoSabeCondicoesCronicas(rs.getBoolean("naoSabeCondicoesCronicas"));
                registro.setCondicoesCronicasObs(rs.getString("condicoesCronicasObs"));
                
                // Doenças infecciosas
                registro.setSifilis(rs.getBoolean("sifilis"));
                registro.setHpv(rs.getBoolean("hpv"));
                registro.setTuberculose(rs.getBoolean("tuberculose"));
                registro.setHepatiteB(rs.getBoolean("hepatiteB"));
                registro.setHepatiteC(rs.getBoolean("hepatiteC"));
                registro.setOutraDoencaInfecciosa(rs.getBoolean("outraDoencaInfecciosa"));
                registro.setNaoSabeDoencasInfecciosas(rs.getBoolean("naoSabeDoencasInfecciosas"));
                registro.setDoencasInfecciosasObs(rs.getString("doencasInfecciosasObs"));
                
                // Condições de pele e medicamentos
                registro.setPossuiDoencaPele(rs.getBoolean("possuiDoencaPele"));
                registro.setNaoSabeDoencaPele(rs.getBoolean("naoSabeDoencaPele"));
                registro.setDoencaPeleDescricao(rs.getString("doencaPeleDescricao"));
                registro.setDoencaPeleObs(rs.getString("doencaPeleObs"));
                registro.setUsaMedicamentoContinuo(rs.getBoolean("usaMedicamentoContinuo"));
                registro.setMedicamentoContinuoDescricao(rs.getString("medicamentoContinuoDescricao"));
                registro.setTipoSanguineo(rs.getString("tipoSanguineo"));
                // registro.setEncaminamentos(rs.getString("encaminhos")); // TODO: Corrigir problema de compilação
                
                // Saúde da mulher
                registro.setGestante(rs.getBoolean("gestante"));
                registro.setNaoSabeGestacao(rs.getBoolean("naoSabeGestacao"));
                registro.setSemanaGestacao(rs.getString("semanaGestacao"));
                registro.setUsaContraceptivo(rs.getBoolean("usaContraceptivo"));
                registro.setTipoContraceptivo(rs.getString("tipoContraceptivo"));
                registro.setRealizouPapanicolau(rs.getBoolean("realizouPapanicolau"));
                registro.setAnoPapanicolau(rs.getString("anoPapanicolau"));
                registro.setOferecerContraceptivo(rs.getBoolean("oferecerContraceptivo"));
                registro.setOferecerExamePreventivo(rs.getBoolean("oferecerExamePreventivo"));
                registro.setEncaminharPreNatal(rs.getBoolean("encaminharPreNatal"));
                
                // Saúde do homem
                registro.setRealizouExameProstata(rs.getBoolean("realizouExameProstata"));
                registro.setAnoExameProstata(rs.getString("anoExameProstata"));
                registro.setHistoricoFamiliaProstata(rs.getBoolean("historicoFamiliaProstata"));
                registro.setFamiliarComProstata(rs.getString("familiarComProstata"));
                registro.setRealizouVasectomia(rs.getBoolean("realizouVasectomia"));
                registro.setParceiraGestante(rs.getBoolean("parceiraGestante"));
                registro.setParticipaPreNatal(rs.getBoolean("participaPreNatal"));
                registro.setOferecerVasectomia(rs.getBoolean("oferecerVasectomia"));
                registro.setEncaminharPreNatalParceiro(rs.getBoolean("encaminharPreNatalParceiro"));
                
                // Saúde mental
                registro.setVinculoCaps(rs.getBoolean("vinculoCaps"));
                registro.setNomeCapsMunicipio(rs.getString("nomeCapsMunicipio"));
                registro.setAnsiedade(rs.getBoolean("ansiedade"));
                registro.setDepressao(rs.getBoolean("depressao"));
                registro.setBipolaridade(rs.getBoolean("bipolaridade"));
                registro.setEsquizofrenia(rs.getBoolean("esquizofrenia"));
                registro.setAutismo(rs.getBoolean("autismo"));
                registro.setNaoSabeTranstornoMental(rs.getBoolean("naoSabeTranstornoMental"));
                registro.setOutroTranstornoMental(rs.getString("outroTranstornoMental"));
                registro.setUsaMedicamentoControlado(rs.getBoolean("usaMedicamentoControlado"));
                registro.setNaoSabeMedicamentoControlado(rs.getBoolean("naoSabeMedicamentoControlado"));
                registro.setMedicamentoControladoDescricao(rs.getString("medicamentoControladoDescricao"));
                registro.setAcompanhamentoSaudeMental(rs.getBoolean("acompanhamentoSaudeMental"));
                registro.setMotivoAcompanhamentoSaudeMental(rs.getString("motivoAcompanhamentoSaudeMental"));
                
                // Uso de substâncias
                registro.setUsaAlcool(rs.getBoolean("usaAlcool"));
                registro.setUsaCigarro(rs.getBoolean("usaCigarro"));
                registro.setUsaMaconha(rs.getBoolean("usaMaconha"));
                registro.setUsaCrack(rs.getBoolean("usaCrack"));
                registro.setUsaCocaina(rs.getBoolean("usaCocaina"));
                registro.setUsaAnfetaminas(rs.getBoolean("usaAnfetaminas"));
                registro.setUsaDrogasK(rs.getBoolean("usaDrogasK"));
                registro.setOutrasSubstancias(rs.getString("outrasSubstancias"));
                registro.setInteresseTratamento(rs.getBoolean("interesseTratamento"));
                registro.setSubstanciaParaTratamento(rs.getString("substanciaParaTratamento"));
                registro.setOferecerPsicologo(rs.getBoolean("oferecerPsicologo"));
                registro.setOferecerPsiquiatra(rs.getBoolean("oferecerPsiquiatra"));
                registro.setEncaminharRenovacaoReceitas(rs.getBoolean("encaminharRenovacaoReceitas"));
                registro.setOferecerGruposApoio(rs.getBoolean("oferecerGruposApoio"));
                
                // Vacinação
                registro.setVacinaCovid(rs.getBoolean("vacinaCovid"));
                registro.setNaoSabeVacinaCovid(rs.getBoolean("naoSabeVacinaCovid"));
                registro.setVacinaInfluenza(rs.getBoolean("vacinaInfluenza"));
                registro.setNaoSabeVacinaInfluenza(rs.getBoolean("naoSabeVacinaInfluenza"));
                registro.setVacinaTetano(rs.getBoolean("vacinaTetano"));
                registro.setNaoSabeVacinaTetano(rs.getBoolean("naoSabeVacinaTetano"));
                registro.setVacinaHepatiteB(rs.getBoolean("vacinaHepatiteB"));
                registro.setNaoSabeVacinaHepatiteB(rs.getBoolean("naoSabeVacinaHepatiteB"));
                registro.setOferecerVacinaCovid(rs.getBoolean("oferecerVacinaCovid"));
                registro.setOferecerVacinaInfluenza(rs.getBoolean("oferecerVacinaInfluenza"));
                registro.setOferecerVacinaFebreAmarela(rs.getBoolean("oferecerVacinaFebreAmarela"));
                registro.setOferecerVacinaDuplaAdulto(rs.getBoolean("oferecerVacinaDuplaAdulto"));
                registro.setOferecerVacinaTripliceViral(rs.getBoolean("oferecerVacinaTripliceViral"));
                registro.setOutrasVacinas(rs.getString("outrasVacinas"));
                registro.setOferecerCarteirinha(rs.getBoolean("oferecerCarteirinha"));
                
                // Exame clínico
                registro.setPeso(rs.getString("peso"));
                registro.setAltura(rs.getString("altura"));
                registro.setImc(rs.getString("imc"));
                registro.setPressaoArterial(rs.getString("pressaoArterial"));
                registro.setFrequenciaCardiaca(rs.getString("frequenciaCardiaca"));
                registro.setSaturacaoOxigenio(rs.getString("saturacaoOxigenio"));
                registro.setTemperatura(rs.getString("temperatura"));
                registro.setTosse(rs.getBoolean("tosse"));
                registro.setCoriza(rs.getBoolean("coriza"));
                registro.setEspirros(rs.getBoolean("espirros"));
                registro.setFebre(rs.getBoolean("febre"));
                registro.setCalafrios(rs.getBoolean("calafrios"));
                registro.setOutrosSintomas(rs.getString("outrosSintomas"));
                registro.setDataInicioSintomas(rs.getString("dataInicioSintomas"));
                registro.setLesoesFerimentos(rs.getBoolean("lesoesFerimentos"));
                registro.setLocalLesoes(rs.getString("localLesoes"));
                registro.setCondicaoGeral(rs.getString("condicaoGeral"));
                registro.setTesteGravidezPositivo(rs.getBoolean("testeGravidezPositivo"));
                registro.setTesteGravidezNegativo(rs.getBoolean("testeGravidezNegativo"));
                registro.setTesteGravidezNaoRealizado(rs.getBoolean("testeGravidezNaoRealizado"));
                registro.setColetaEscarro(rs.getBoolean("coletaEscarro"));
                registro.setOutrasQueixas(rs.getBoolean("outrasQueixas"));
                registro.setOutrasQueixasDescricao(rs.getString("outrasQueixasDescricao"));
                registro.setQueixaOdontologica(rs.getBoolean("queixaOdontologica"));
                registro.setQueixaOdontologicaDescricao(rs.getString("queixaOdontologicaDescricao"));
                registro.setNecessitaDentista(rs.getBoolean("necessitaDentista"));
                registro.setEncaminhamentoFinal(rs.getString("encaminhamentoFinal"));
                
                return registro;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean adicionarRegistro(Registro registro) {
        // Por enquanto, vamos implementar uma versão simplificada com campos principais
        String sql = "INSERT INTO registro (responsavel, nome, nomeSocial, cpf, nacionalidade, idade, nomeMae, " +
                    "dataNasc, dataEntrada, data, transferencia, transferenciaMotivo, estadoCivil, raca, " +
                    "sexoBio, genero, orientSex, escolaridade) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, registro.getResponsavel());
            stmt.setString(2, registro.getNome());
            stmt.setString(3, registro.getNomeSocial());
            stmt.setString(4, registro.getCpf());
            stmt.setString(5, registro.getNacionalidade());
            stmt.setInt(6, registro.getIdade());
            stmt.setString(7, registro.getNomeMae());
            stmt.setString(8, registro.getDataNascimento());
            stmt.setString(9, registro.getDataEntrada());
            stmt.setString(10, registro.getData());
            stmt.setBoolean(11, registro.isTransferencia());
            stmt.setString(12, registro.getTransferenciaMotivo());
            stmt.setString(13, registro.getEstadoCivil());
            stmt.setString(14, registro.getRacaCor());
            stmt.setString(15, registro.getSexo());
            stmt.setString(16, registro.getGenero());
            stmt.setString(17, registro.getOrientacao());
            stmt.setString(18, registro.getEscolaridade());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluirRegistro(int id) {
        String sql = "DELETE FROM registro WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Registro> buscarTodos() {
        String sql = "SELECT id, responsavel, nome, cpf, idade, nomeMae FROM registro ORDER BY nome";
        List<Registro> lista = new ArrayList<>();
        
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Registro(
                    rs.getInt("id"),
                    rs.getString("responsavel"),
                    rs.getString("nome"),
                    rs.getString("cpf"),
                    rs.getInt("idade"),
                    rs.getString("nomeMae")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return lista;
    }

    public boolean adicionarRegistroCompleto(Registro registro) {
        // Primeiro, inserir campos básicos
        if (!adicionarRegistro(registro)) {
            return false;
        }
        
        // Obter o ID gerado
        int id = registro.getId();
        if (id <= 0) {
            // Se o ID não foi definido, tentar encontrá-lo pelo CPF
            Registro found = buscarPorCpf(registro.getCpf());
            if (found != null) {
                id = found.getId();
            } else {
                return false;
            }
        }
        
        // Atualizar todos os campos adicionais usando o método abrangente único
        return atualizarRegistroCompleto(id, registro);
    }
    
    public List<Registro> buscarPorCPF(String cpf) {
        List<Registro> lista = new ArrayList<>();
        
        if (cpf == null || cpf.trim().isEmpty()) {
            return lista;
        }
        
        // Remover formatação do CPF para melhor correspondência
        String cleanCpf = cpf.replaceAll("[^0-9]", "");
        String formattedCpf = cpf.trim();
        
        // Tentar diferentes padrões de busca
        String[] searchPatterns = {
            formattedCpf,                    // Correspondência exata com formato original
            "%" + formattedCpf + "%",        // Correspondência parcial com formato original
            cleanCpf,                        // Correspondência exata com números limpos
            "%" + cleanCpf + "%"             // Correspondência parcial com números limpos
        };
        
        String sql = "SELECT id, responsavel, nome, cpf, idade, nomeMae FROM registro WHERE cpf LIKE ? ORDER BY nome";
        
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS)) {
            
            for (String pattern : searchPatterns) {
                if (pattern.isEmpty()) continue;
                
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, pattern);
                    
                    try (ResultSet rs = stmt.executeQuery()) {
                        while (rs.next()) {
                            // Verificar se este registro já está na lista para evitar duplicatas
                            int id = rs.getInt("id");
                            boolean alreadyExists = lista.stream().anyMatch(r -> r.getId() == id);
                            
                            if (!alreadyExists) {
                                lista.add(new Registro(
                                    id,
                                    rs.getString("responsavel"),
                                    rs.getString("nome"),
                                    rs.getString("cpf"),
                                    rs.getInt("idade"),
                                    rs.getString("nomeMae")
                                ));
                            }
                        }
                    }
                }
                
                // Se encontramos resultados, não é necessário tentar outros padrões
                if (!lista.isEmpty()) {
                    break;
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erro ao buscar por CPF '" + cpf + "': " + e.getMessage());
        }

        return lista;
    }

    public List<Registro> buscarPorNomeMae(String nomeMae) {
        String sql = "SELECT id, responsavel, nome, cpf, idade, nomeMae FROM registro WHERE nomeMae LIKE ? ORDER BY nome";
        List<Registro> lista = new ArrayList<>();
        
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nomeMae + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Registro(
                    rs.getInt("id"),
                    rs.getString("responsavel"),
                    rs.getString("nome"),
                    rs.getString("cpf"),
                    rs.getInt("idade"),
                    rs.getString("nomeMae")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public List<Registro> buscarPorID(String id) {
        String sql = "SELECT id, responsavel, nome, cpf, idade, nomeMae FROM registro WHERE id = ? ORDER BY nome";
        List<Registro> lista = new ArrayList<>();
        
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Tentar analisar como inteiro
            try {
                int idValue = Integer.parseInt(id);
                stmt.setInt(1, idValue);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    lista.add(new Registro(
                        rs.getInt("id"),
                        rs.getString("responsavel"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getInt("idade"),
                        rs.getString("nomeMae")
                    ));
                }
            } catch (NumberFormatException e) {
                // Formato de ID inválido, retornar lista vazia
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public List<Registro> buscarPorNomeSocial(String nomeSocial) {
        String sql = "SELECT id, responsavel, nome, cpf, idade, nomeMae FROM registro WHERE nomeSocial LIKE ? ORDER BY nome";
        List<Registro> lista = new ArrayList<>();
        
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nomeSocial + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Registro(
                    rs.getInt("id"),
                    rs.getString("responsavel"),
                    rs.getString("nome"),
                    rs.getString("cpf"),
                    rs.getInt("idade"),
                    rs.getString("nomeMae")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public List<Registro> buscarEmTodosCampos(String termo) {
        String sql = "SELECT id, responsavel, nome, cpf, idade, nomeMae FROM registro WHERE " +
                    "nome LIKE ? OR cpf LIKE ? OR nomeMae LIKE ? OR nomeSocial LIKE ? OR " +
                    "responsavel LIKE ? OR nacionalidade LIKE ? OR CAST(id AS CHAR) LIKE ? " +
                    "ORDER BY nome";
        List<Registro> lista = new ArrayList<>();
        
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            String searchPattern = "%" + termo + "%";
            String cleanTermo = termo.replaceAll("[^0-9]", ""); // Para buscas de CPF e numéricas
            
            stmt.setString(1, searchPattern); // nome
            stmt.setString(2, "%" + cleanTermo + "%"); // cpf (limpo)
            stmt.setString(3, searchPattern); // nomeMae
            stmt.setString(4, searchPattern); // nomeSocial
            stmt.setString(5, searchPattern); // responsavel
            stmt.setString(6, searchPattern); // nacionalidade
            stmt.setString(7, searchPattern); // id (como string)
            
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Registro(
                    rs.getInt("id"),
                    rs.getString("responsavel"),
                    rs.getString("nome"),
                    rs.getString("cpf"),
                    rs.getInt("idade"),
                    rs.getString("nomeMae")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Atualizar o método buscarPorCpf existente para ser consistente
    public Registro buscarPorCpf(String cpf) {
        String sql = "SELECT id, responsavel, nome, cpf, idade, nomeMae FROM registro WHERE cpf = ?";
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Registro(
                    rs.getInt("id"),
                    rs.getString("responsavel"),
                    rs.getString("nome"),
                    rs.getString("cpf"),
                    rs.getInt("idade"),
                    rs.getString("nomeMae")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean atualizarCamposSocioeconomicos(int id, Registro registro) {
        String sql = "UPDATE registro SET " +
                    "beneficio = ?, beneficioDescricao = ?, possuiFilhos = ?, numeroFilhos = ?, " +
                    "filhosDescricao = ?, possuiDependentes = ?, numeroDependentes = ?, " +
                    "encaminharNeeja = ?, encaminharAssistencia = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, registro.isBeneficio());
            stmt.setString(2, registro.getBeneficioDescricao());
            stmt.setBoolean(3, registro.isPossuiFilhos());
            stmt.setString(4, registro.getNumeroFilhos());
            stmt.setString(5, registro.getFilhosDescricao());
            stmt.setBoolean(6, registro.isPossuiDependentes());
            stmt.setString(7, registro.getNumeroDependentes());
            stmt.setBoolean(8, registro.isEncaminharNeeja());
            stmt.setBoolean(9, registro.isEncaminharAssistencia());
            stmt.setInt(10, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizarCondicoesSaude(int id, Registro registro) {
        String sql = "UPDATE registro SET " +
                    "possuiDeficiencia = ?, naoSabeDeficiencia = ?, deficienciaDescricao = ?, " +
                    "possuiAlergia = ?, naoSabeAlergia = ?, alergiaDescricao = ?, " +
                    "realizouCirurgia = ?, naoSabeCirurgia = ?, cirurgiaDescricao = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, registro.isPossuiDeficiencia());
            stmt.setBoolean(2, registro.isNaoSabeDeficiencia());
            stmt.setString(3, registro.getDeficienciaDescricao());
            stmt.setBoolean(4, registro.isPossuiAlergia());
            stmt.setBoolean(5, registro.isNaoSabeAlergia());
            stmt.setString(6, registro.getAlergiaDescricao());
            stmt.setBoolean(7, registro.isRealizouCirurgia());
            stmt.setBoolean(8, registro.isNaoSabeCirurgia());
            stmt.setString(9, registro.getCirurgiaDescricao());
            stmt.setInt(10, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizarCondicoesCronicas(int id, Registro registro) {
        String sql = "UPDATE registro SET " +
                    "hipertensao = ?, diabetes = ?, hiv = ?, autoimune = ?, " +
                    "outraCondicaoCronica = ?, naoSabeCondicoesCronicas = ?, condicoesCronicasObs = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, registro.isHipertensao());
            stmt.setBoolean(2, registro.isDiabetes());
            stmt.setBoolean(3, registro.isHiv());
            stmt.setBoolean(4, registro.isAutoimune());
            stmt.setBoolean(5, registro.isOutraCondicaoCronica());
            stmt.setBoolean(6, registro.isNaoSabeCondicoesCronicas());
            stmt.setString(7, registro.getCondicoesCronicasObs());
            stmt.setInt(8, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizarDoencasInfecciosas(int id, Registro registro) {
        String sql = "UPDATE registro SET " +
                    "sifilis = ?, hpv = ?, tuberculose = ?, hepatiteB = ?, hepatiteC = ?, " +
                    "outraDoencaInfecciosa = ?, naoSabeDoencasInfecciosas = ?, doencasInfecciosasObs = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, registro.isSifilis());
            stmt.setBoolean(2, registro.isHpv());
            stmt.setBoolean(3, registro.isTuberculose());
            stmt.setBoolean(4, registro.isHepatiteB());
            stmt.setBoolean(5, registro.isHepatiteC());
            stmt.setBoolean(6, registro.isOutraDoencaInfecciosa());
            stmt.setBoolean(7, registro.isNaoSabeDoencasInfecciosas());
            stmt.setString(8, registro.getDoencasInfecciosasObs());
            stmt.setInt(9, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizarSaudeMulher(int id, Registro registro) {
        String sql = "UPDATE registro SET " +
                    "gestante = ?, naoSabeGestacao = ?, semanaGestacao = ?, usaContraceptivo = ?, " +
                    "tipoContraceptivo = ?, realizouPapanicolau = ?, anoPapanicolau = ?, " +
                    "oferecerContraceptivo = ?, oferecerExamePreventivo = ?, encaminharPreNatal = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, registro.isGestante());
            stmt.setBoolean(2, registro.isNaoSabeGestacao());
            stmt.setString(3, registro.getSemanaGestacao());
            stmt.setBoolean(4, registro.isUsaContraceptivo());
            stmt.setString(5, registro.getTipoContraceptivo());
            stmt.setBoolean(6, registro.isRealizouPapanicolau());
            stmt.setString(7, registro.getAnoPapanicolau());
            stmt.setBoolean(8, registro.isOferecerContraceptivo());
            stmt.setBoolean(9, registro.isOferecerExamePreventivo());
            stmt.setBoolean(10, registro.isEncaminharPreNatal());
            stmt.setInt(11, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizarSaudeHomem(int id, Registro registro) {
        String sql = "UPDATE registro SET " +
                    "realizouExameProstata = ?, anoExameProstata = ?, historicoFamiliaProstata = ?, " +
                    "familiarComProstata = ?, realizouVasectomia = ?, parceiraGestante = ?, " +
                    "participaPreNatal = ?, oferecerVasectomia = ?, encaminharPreNatalParceiro = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, registro.isRealizouExameProstata());
            stmt.setString(2, registro.getAnoExameProstata());
            stmt.setBoolean(3, registro.isHistoricoFamiliaProstata());
            stmt.setString(4, registro.getFamiliarComProstata());
            stmt.setBoolean(5, registro.isRealizouVasectomia());
            stmt.setBoolean(6, registro.isParceiraGestante());
            stmt.setBoolean(7, registro.isParticipaPreNatal());
            stmt.setBoolean(8, registro.isOferecerVasectomia());
            stmt.setBoolean(9, registro.isEncaminharPreNatalParceiro());
            stmt.setInt(10, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizarSaudeMental(int id, Registro registro) {
        String sql = "UPDATE registro SET " +
                    "vinculoCaps = ?, nomeCapsMunicipio = ?, ansiedade = ?, depressao = ?, " +
                    "bipolaridade = ?, esquizofrenia = ?, autismo = ?, naoSabeTranstornoMental = ?, " +
                    "outroTranstornoMental = ?, usaMedicamentoControlado = ?, naoSabeMedicamentoControlado = ?, " +
                    "medicamentoControladoDescricao = ?, acompanhamentoSaudeMental = ?, motivoAcompanhamentoSaudeMental = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, registro.isVinculoCaps());
            stmt.setString(2, registro.getNomeCapsMunicipio());
            stmt.setBoolean(3, registro.isAnsiedade());
            stmt.setBoolean(4, registro.isDepressao());
            stmt.setBoolean(5, registro.isBipolaridade());
            stmt.setBoolean(6, registro.isEsquizofrenia());
            stmt.setBoolean(7, registro.isAutismo());
            stmt.setBoolean(8, registro.isNaoSabeTranstornoMental());
            stmt.setString(9, registro.getOutroTranstornoMental());
            stmt.setBoolean(10, registro.isUsaMedicamentoControlado());
            stmt.setBoolean(11, registro.isNaoSabeMedicamentoControlado());
            stmt.setString(12, registro.getMedicamentoControladoDescricao());
            stmt.setBoolean(13, registro.isAcompanhamentoSaudeMental());
            stmt.setString(14, registro.getMotivoAcompanhamentoSaudeMental());
            stmt.setInt(15, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizarUsoSubstancias(int id, Registro registro) {
        String sql = "UPDATE registro SET " +
                    "usaAlcool = ?, usaCigarro = ?, usaMaconha = ?, usaCrack = ?, usaCocaina = ?, " +
                    "usaAnfetaminas = ?, usaDrogasK = ?, outrasSubstancias = ?, interesseTratamento = ?, " +
                    "substanciaParaTratamento = ?, oferecerPsicologo = ?, oferecerPsiquiatra = ?, " +
                    "encaminharRenovacaoReceitas = ?, oferecerGruposApoio = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, registro.isUsaAlcool());
            stmt.setBoolean(2, registro.isUsaCigarro());
            stmt.setBoolean(3, registro.isUsaMaconha());
            stmt.setBoolean(4, registro.isUsaCrack());
            stmt.setBoolean(5, registro.isUsaCocaina());
            stmt.setBoolean(6, registro.isUsaAnfetaminas());
            stmt.setBoolean(7, registro.isUsaDrogasK());
            stmt.setString(8, registro.getOutrasSubstancias());
            stmt.setBoolean(9, registro.isInteresseTratamento());
            stmt.setString(10, registro.getSubstanciaParaTratamento());
            stmt.setBoolean(11, registro.isOferecerPsicologo());
            stmt.setBoolean(12, registro.isOferecerPsiquiatra());
            stmt.setBoolean(13, registro.isEncaminharRenovacaoReceitas());
            stmt.setBoolean(14, registro.isOferecerGruposApoio());
            stmt.setInt(15, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizarVacinacao(int id, Registro registro) {
        String sql = "UPDATE registro SET " +
                    "vacinaCovid = ?, naoSabeVacinaCovid = ?, vacinaInfluenza = ?, naoSabeVacinaInfluenza = ?, " +
                    "vacinaTetano = ?, naoSabeVacinaTetano = ?, vacinaHepatiteB = ?, naoSabeVacinaHepatiteB = ?, " +
                    "oferecerVacinaCovid = ?, oferecerVacinaInfluenza = ?, oferecerVacinaFebreAmarela = ?, " +
                    "oferecerVacinaDuplaAdulto = ?, oferecerVacinaTripliceViral = ?, outrasVacinas = ?, oferecerCarteirinha = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, registro.isVacinaCovid());
            stmt.setBoolean(2, registro.isNaoSabeVacinaCovid());
            stmt.setBoolean(3, registro.isVacinaInfluenza());
            stmt.setBoolean(4, registro.isNaoSabeVacinaInfluenza());
            stmt.setBoolean(5, registro.isVacinaTetano());
            stmt.setBoolean(6, registro.isNaoSabeVacinaTetano());
            stmt.setBoolean(7, registro.isVacinaHepatiteB());
            stmt.setBoolean(8, registro.isNaoSabeVacinaHepatiteB());
            stmt.setBoolean(9, registro.isOferecerVacinaCovid());
            stmt.setBoolean(10, registro.isOferecerVacinaInfluenza());
            stmt.setBoolean(11, registro.isOferecerVacinaFebreAmarela());
            stmt.setBoolean(12, registro.isOferecerVacinaDuplaAdulto());
            stmt.setBoolean(13, registro.isOferecerVacinaTripliceViral());
            stmt.setString(14, registro.getOutrasVacinas());
            stmt.setBoolean(15, registro.isOferecerCarteirinha());
            stmt.setInt(16, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizarExameClinico(int id, Registro registro) {
        String sql = "UPDATE registro SET " +
                    "peso = ?, altura = ?, imc = ?, pressaoArterial = ?, frequenciaCardiaca = ?, " +
                    "saturacaoOxigenio = ?, temperatura = ?, tosse = ?, coriza = ?, espirros = ?, " +
                    "febre = ?, calafrios = ?, outrosSintomas = ?, dataInicioSintomas = ?, " +
                    "lesoesFerimentos = ?, localLesoes = ?, condicaoGeral = ?, testeGravidezPositivo = ?, " +
                    "testeGravidezNegativo = ?, testeGravidezNaoRealizado = ?, coletaEscarro = ?, " +
                    "outrasQueixas = ?, outrasQueixasDescricao = ?, queixaOdontologica = ?, " +
                    "queixaOdontologicaDescricao = ?, necessitaDentista = ?, encaminhamentoFinal = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, registro.getPeso());
            stmt.setString(2, registro.getAltura());
            stmt.setString(3, registro.getImc());
            stmt.setString(4, registro.getPressaoArterial());
            stmt.setString(5, registro.getFrequenciaCardiaca());
            stmt.setString(6, registro.getSaturacaoOxigenio());
            stmt.setString(7, registro.getTemperatura());
            stmt.setBoolean(8, registro.isTosse());
            stmt.setBoolean(9, registro.isCoriza());
            stmt.setBoolean(10, registro.isEspirros());
            stmt.setBoolean(11, registro.isFebre());
            stmt.setBoolean(12, registro.isCalafrios());
            stmt.setString(13, registro.getOutrosSintomas());
            stmt.setString(14, registro.getDataInicioSintomas());
            stmt.setBoolean(15, registro.isLesoesFerimentos());
            stmt.setString(16, registro.getLocalLesoes());
            stmt.setString(17, registro.getCondicaoGeral());
            stmt.setBoolean(18, registro.isTesteGravidezPositivo());
            stmt.setBoolean(19, registro.isTesteGravidezNegativo());
            stmt.setBoolean(20, registro.isTesteGravidezNaoRealizado());
            stmt.setBoolean(21, registro.isColetaEscarro());
            stmt.setBoolean(22, registro.isOutrasQueixas());
            stmt.setString(23, registro.getOutrasQueixasDescricao());
            stmt.setBoolean(24, registro.isQueixaOdontologica());
            stmt.setString(25, registro.getQueixaOdontologicaDescricao());
            stmt.setBoolean(26, registro.isNecessitaDentista());
            stmt.setString(27, registro.getEncaminhamentoFinal());
            stmt.setInt(28, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizarRegistroCompleto(int id, Registro registro) {
        String sql = "UPDATE registro SET " +
                    // Campos básicos
                    "responsavel = ?, nome = ?, nomeSocial = ?, cpf = ?, nacionalidade = ?, idade = ?, nomeMae = ?, " +
                    "dataNasc = ?, dataEntrada = ?, data = ?, transferencia = ?, transferenciaMotivo = ?, " +
                    "estadoCivil = ?, raca = ?, sexoBio = ?, genero = ?, orientSex = ?, escolaridade = ?, " +
                    // Campos socioeconômicos
                    "beneficio = ?, beneficioDescricao = ?, possuiFilhos = ?, numeroFilhos = ?, filhosDescricao = ?, " +
                    "possuiDependentes = ?, numeroDependentes = ?, encaminharNeeja = ?, encaminharAssistencia = ?, " +
                    // Condições de saúde
                    "possuiDeficiencia = ?, naoSabeDeficiencia = ?, deficienciaDescricao = ?, possuiAlergia = ?, " +
                    "naoSabeAlergia = ?, alergiaDescricao = ?, realizouCirurgia = ?, naoSabeCirurgia = ?, cirurgiaDescricao = ?, " +
                    // Condições crônicas
                    "hipertensao = ?, diabetes = ?, hiv = ?, autoimune = ?, outraCondicaoCronica = ?, " +
                    "naoSabeCondicoesCronicas = ?, condicoesCronicasObs = ?, " +
                    // Doenças infecciosas
                    "sifilis = ?, hpv = ?, tuberculose = ?, hepatiteB = ?, hepatiteC = ?, outraDoencaInfecciosa = ?, " +
                    "naoSabeDoencasInfecciosas = ?, doencasInfecciosasObs = ?, " +
                    // Saúde da mulher
                    "gestante = ?, naoSabeGestacao = ?, semanaGestacao = ?, usaContraceptivo = ?, tipoContraceptivo = ?, " +
                    "realizouPapanicolau = ?, anoPapanicolau = ?, oferecerContraceptivo = ?, oferecerExamePreventivo = ?, " +
                    "encaminharPreNatal = ?, " +
                    // Saúde do homem
                    "realizouExameProstata = ?, anoExameProstata = ?, historicoFamiliaProstata = ?, familiarComProstata = ?, " +
                    "realizouVasectomia = ?, parceiraGestante = ?, participaPreNatal = ?, oferecerVasectomia = ?, " +
                    "encaminharPreNatalParceiro = ?, " +
                    // Saúde mental
                    "vinculoCaps = ?, nomeCapsMunicipio = ?, ansiedade = ?, depressao = ?, bipolaridade = ?, " +
                    "esquizofrenia = ?, autismo = ?, naoSabeTranstornoMental = ?, outroTranstornoMental = ?, " +
                    "usaMedicamentoControlado = ?, naoSabeMedicamentoControlado = ?, medicamentoControladoDescricao = ?, " +
                    "acompanhamentoSaudeMental = ?, motivoAcompanhamentoSaudeMental = ?, " +
                    // Uso de substâncias
                    "usaAlcool = ?, usaCigarro = ?, usaMaconha = ?, usaCrack = ?, usaCocaina = ?, usaAnfetaminas = ?, " +
                    "usaDrogasK = ?, outrasSubstancias = ?, interesseTratamento = ?, substanciaParaTratamento = ?, " +
                    "oferecerPsicologo = ?, oferecerPsiquiatra = ?, encaminharRenovacaoReceitas = ?, oferecerGruposApoio = ?, " +
                    // Vacinação
                    "vacinaCovid = ?, naoSabeVacinaCovid = ?, vacinaInfluenza = ?, naoSabeVacinaInfluenza = ?, " +
                    "vacinaTetano = ?, naoSabeVacinaTetano = ?, vacinaHepatiteB = ?, naoSabeVacinaHepatiteB = ?, " +
                    "oferecerVacinaCovid = ?, oferecerVacinaInfluenza = ?, oferecerVacinaFebreAmarela = ?, " +
                    "oferecerVacinaDuplaAdulto = ?, oferecerVacinaTripliceViral = ?, outrasVacinas = ?, oferecerCarteirinha = ?, " +
                    // Exame clínico
                    "peso = ?, altura = ?, imc = ?, pressaoArterial = ?, frequenciaCardiaca = ?, saturacaoOxigenio = ?, " +
                    "temperatura = ?, tosse = ?, coriza = ?, espirros = ?, febre = ?, calafrios = ?, outrosSintomas = ?, " +
                    "dataInicioSintomas = ?, lesoesFerimentos = ?, localLesoes = ?, condicaoGeral = ?, " +
                    "testeGravidezPositivo = ?, testeGravidezNegativo = ?, testeGravidezNaoRealizado = ?, coletaEscarro = ?, " +
                    "outrasQueixas = ?, outrasQueixasDescricao = ?, queixaOdontologica = ?, queixaOdontologicaDescricao = ?, " +
                    "necessitaDentista = ?, encaminhamentoFinal = ? " +
                    "WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            int paramIndex = 1;
            
            // Campos básicos (18 parâmetros)
            stmt.setString(paramIndex++, registro.getResponsavel());
            stmt.setString(paramIndex++, registro.getNome());
            stmt.setString(paramIndex++, registro.getNomeSocial());
            stmt.setString(paramIndex++, registro.getCpf());
            stmt.setString(paramIndex++, registro.getNacionalidade());
            stmt.setInt(paramIndex++, registro.getIdade());
            stmt.setString(paramIndex++, registro.getNomeMae());
            stmt.setString(paramIndex++, registro.getDataNascimento());
            stmt.setString(paramIndex++, registro.getDataEntrada());
            stmt.setString(paramIndex++, registro.getData());
            stmt.setBoolean(paramIndex++, registro.isTransferencia());
            stmt.setString(paramIndex++, registro.getTransferenciaMotivo());
            stmt.setString(paramIndex++, registro.getEstadoCivil());
            stmt.setString(paramIndex++, registro.getRacaCor());
            stmt.setString(paramIndex++, registro.getSexo());
            stmt.setString(paramIndex++, registro.getGenero());
            stmt.setString(paramIndex++, registro.getOrientacao());
            stmt.setString(paramIndex++, registro.getEscolaridade());
            
            // Campos socioeconômicos (9 parâmetros)
            stmt.setBoolean(paramIndex++, registro.isBeneficio());
            stmt.setString(paramIndex++, registro.getBeneficioDescricao());
            stmt.setBoolean(paramIndex++, registro.isPossuiFilhos());
            stmt.setString(paramIndex++, registro.getNumeroFilhos());
            stmt.setString(paramIndex++, registro.getFilhosDescricao());
            stmt.setBoolean(paramIndex++, registro.isPossuiDependentes());
            stmt.setString(paramIndex++, registro.getNumeroDependentes());
            stmt.setBoolean(paramIndex++, registro.isEncaminharNeeja());
            stmt.setBoolean(paramIndex++, registro.isEncaminharAssistencia());
            
            // Condições de saúde (9 parâmetros)
            stmt.setBoolean(paramIndex++, registro.isPossuiDeficiencia());
            stmt.setBoolean(paramIndex++, registro.isNaoSabeDeficiencia());
            stmt.setString(paramIndex++, registro.getDeficienciaDescricao());
            stmt.setBoolean(paramIndex++, registro.isPossuiAlergia());
            stmt.setBoolean(paramIndex++, registro.isNaoSabeAlergia());
            stmt.setString(paramIndex++, registro.getAlergiaDescricao());
            stmt.setBoolean(paramIndex++, registro.isRealizouCirurgia());
            stmt.setBoolean(paramIndex++, registro.isNaoSabeCirurgia());
            stmt.setString(paramIndex++, registro.getCirurgiaDescricao());
            
            // Condições crônicas (7 parâmetros)
            stmt.setBoolean(paramIndex++, registro.isHipertensao());
            stmt.setBoolean(paramIndex++, registro.isDiabetes());
            stmt.setBoolean(paramIndex++, registro.isHiv());
            stmt.setBoolean(paramIndex++, registro.isAutoimune());
            stmt.setBoolean(paramIndex++, registro.isOutraCondicaoCronica());
            stmt.setBoolean(paramIndex++, registro.isNaoSabeCondicoesCronicas());
            stmt.setString(paramIndex++, registro.getCondicoesCronicasObs());
            
            // Doenças infecciosas (8 parâmetros)
            stmt.setBoolean(paramIndex++, registro.isSifilis());
            stmt.setBoolean(paramIndex++, registro.isHpv());
            stmt.setBoolean(paramIndex++, registro.isTuberculose());
            stmt.setBoolean(paramIndex++, registro.isHepatiteB());
            stmt.setBoolean(paramIndex++, registro.isHepatiteC());
            stmt.setBoolean(paramIndex++, registro.isOutraDoencaInfecciosa());
            stmt.setBoolean(paramIndex++, registro.isNaoSabeDoencasInfecciosas());
            stmt.setString(paramIndex++, registro.getDoencasInfecciosasObs());
            
            // Saúde da mulher (10 parâmetros)
            stmt.setBoolean(paramIndex++, registro.isGestante());
            stmt.setBoolean(paramIndex++, registro.isNaoSabeGestacao());
            stmt.setString(paramIndex++, registro.getSemanaGestacao());
            stmt.setBoolean(paramIndex++, registro.isUsaContraceptivo());
            stmt.setString(paramIndex++, registro.getTipoContraceptivo());
            stmt.setBoolean(paramIndex++, registro.isRealizouPapanicolau());
            stmt.setString(paramIndex++, registro.getAnoPapanicolau());
            stmt.setBoolean(paramIndex++, registro.isOferecerContraceptivo());
            stmt.setBoolean(paramIndex++, registro.isOferecerExamePreventivo());
            stmt.setBoolean(paramIndex++, registro.isEncaminharPreNatal());
            
            // Saúde do homem (9 parâmetros)
            stmt.setBoolean(paramIndex++, registro.isRealizouExameProstata());
            stmt.setString(paramIndex++, registro.getAnoExameProstata());
            stmt.setBoolean(paramIndex++, registro.isHistoricoFamiliaProstata());
            stmt.setString(paramIndex++, registro.getFamiliarComProstata());
            stmt.setBoolean(paramIndex++, registro.isRealizouVasectomia());
            stmt.setBoolean(paramIndex++, registro.isParceiraGestante());
            stmt.setBoolean(paramIndex++, registro.isParticipaPreNatal());
            stmt.setBoolean(paramIndex++, registro.isOferecerVasectomia());
            stmt.setBoolean(paramIndex++, registro.isEncaminharPreNatalParceiro());
            
            // Saúde mental (14 parâmetros)
            stmt.setBoolean(paramIndex++, registro.isVinculoCaps());
            stmt.setString(paramIndex++, registro.getNomeCapsMunicipio());
            stmt.setBoolean(paramIndex++, registro.isAnsiedade());
            stmt.setBoolean(paramIndex++, registro.isDepressao());
            stmt.setBoolean(paramIndex++, registro.isBipolaridade());
            stmt.setBoolean(paramIndex++, registro.isEsquizofrenia());
            stmt.setBoolean(paramIndex++, registro.isAutismo());
            stmt.setBoolean(paramIndex++, registro.isNaoSabeTranstornoMental());
            stmt.setString(paramIndex++, registro.getOutroTranstornoMental());
            stmt.setBoolean(paramIndex++, registro.isUsaMedicamentoControlado());
            stmt.setBoolean(paramIndex++, registro.isNaoSabeMedicamentoControlado());
            stmt.setString(paramIndex++, registro.getMedicamentoControladoDescricao());
            stmt.setBoolean(paramIndex++, registro.isAcompanhamentoSaudeMental());
            stmt.setString(paramIndex++, registro.getMotivoAcompanhamentoSaudeMental());
            
            // Uso de substâncias (14 parâmetros)
            stmt.setBoolean(paramIndex++, registro.isUsaAlcool());
            stmt.setBoolean(paramIndex++, registro.isUsaCigarro());
            stmt.setBoolean(paramIndex++, registro.isUsaMaconha());
            stmt.setBoolean(paramIndex++, registro.isUsaCrack());
            stmt.setBoolean(paramIndex++, registro.isUsaCocaina());
            stmt.setBoolean(paramIndex++, registro.isUsaAnfetaminas());
            stmt.setBoolean(paramIndex++, registro.isUsaDrogasK());
            stmt.setString(paramIndex++, registro.getOutrasSubstancias());
            stmt.setBoolean(paramIndex++, registro.isInteresseTratamento());
            stmt.setString(paramIndex++, registro.getSubstanciaParaTratamento());
            stmt.setBoolean(paramIndex++, registro.isOferecerPsicologo());
            stmt.setBoolean(paramIndex++, registro.isOferecerPsiquiatra());
            stmt.setBoolean(paramIndex++, registro.isEncaminharRenovacaoReceitas());
            stmt.setBoolean(paramIndex++, registro.isOferecerGruposApoio());
            
            // Vacinação (15 parâmetros)
            stmt.setBoolean(paramIndex++, registro.isVacinaCovid());
            stmt.setBoolean(paramIndex++, registro.isNaoSabeVacinaCovid());
            stmt.setBoolean(paramIndex++, registro.isVacinaInfluenza());
            stmt.setBoolean(paramIndex++, registro.isNaoSabeVacinaInfluenza());
            stmt.setBoolean(paramIndex++, registro.isVacinaTetano());
            stmt.setBoolean(paramIndex++, registro.isNaoSabeVacinaTetano());
            stmt.setBoolean(paramIndex++, registro.isVacinaHepatiteB());
            stmt.setBoolean(paramIndex++, registro.isNaoSabeVacinaHepatiteB());
            stmt.setBoolean(paramIndex++, registro.isOferecerVacinaCovid());
            stmt.setBoolean(paramIndex++, registro.isOferecerVacinaInfluenza());
            stmt.setBoolean(paramIndex++, registro.isOferecerVacinaFebreAmarela());
            stmt.setBoolean(paramIndex++, registro.isOferecerVacinaDuplaAdulto());
            stmt.setBoolean(paramIndex++, registro.isOferecerVacinaTripliceViral());
            stmt.setString(paramIndex++, registro.getOutrasVacinas());
            stmt.setBoolean(paramIndex++, registro.isOferecerCarteirinha());
            
            // Exame clínico (27 parâmetros)
            stmt.setString(paramIndex++, registro.getPeso());
            stmt.setString(paramIndex++, registro.getAltura());
            stmt.setString(paramIndex++, registro.getImc());
            stmt.setString(paramIndex++, registro.getPressaoArterial());
            stmt.setString(paramIndex++, registro.getFrequenciaCardiaca());
            stmt.setString(paramIndex++, registro.getSaturacaoOxigenio());
            stmt.setString(paramIndex++, registro.getTemperatura());
            stmt.setBoolean(paramIndex++, registro.isTosse());
            stmt.setBoolean(paramIndex++, registro.isCoriza());
            stmt.setBoolean(paramIndex++, registro.isEspirros());
            stmt.setBoolean(paramIndex++, registro.isFebre());
            stmt.setBoolean(paramIndex++, registro.isCalafrios());
            stmt.setString(paramIndex++, registro.getOutrosSintomas());
            stmt.setString(paramIndex++, registro.getDataInicioSintomas());
            stmt.setBoolean(paramIndex++, registro.isLesoesFerimentos());
            stmt.setString(paramIndex++, registro.getLocalLesoes());
            stmt.setString(paramIndex++, registro.getCondicaoGeral());
            stmt.setBoolean(paramIndex++, registro.isTesteGravidezPositivo());
            stmt.setBoolean(paramIndex++, registro.isTesteGravidezNegativo());
            stmt.setBoolean(paramIndex++, registro.isTesteGravidezNaoRealizado());
            stmt.setBoolean(paramIndex++, registro.isColetaEscarro());
            stmt.setBoolean(paramIndex++, registro.isOutrasQueixas());
            stmt.setString(paramIndex++, registro.getOutrasQueixasDescricao());
            stmt.setBoolean(paramIndex++, registro.isQueixaOdontologica());
            stmt.setString(paramIndex++, registro.getQueixaOdontologicaDescricao());
            stmt.setBoolean(paramIndex++, registro.isNecessitaDentista());
            stmt.setString(paramIndex++, registro.getEncaminhamentoFinal());
            
            // Cláusula WHERE
            stmt.setInt(paramIndex++, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
