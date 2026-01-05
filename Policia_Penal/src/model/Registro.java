package model;

public class Registro {
    private int id = 0;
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
    private String escolaridade = "";
    
    // Socioeconomic fields
    private boolean beneficio = false;
    private String beneficioDescricao = "";
    private boolean possuiFilhos = false;
    private String numeroFilhos = "";
    private String filhosDescricao = "";
    private boolean possuiDependentes = false;
    private String numeroDependentes = "";
    private boolean encaminharNeeja = false;
    private boolean encaminharAssistencia = false;
    
    // Health condition fields
    private boolean possuiDeficiencia = false;
    private boolean naoSabeDeficiencia = false;
    private String deficienciaDescricao = "";
    private boolean possuiAlergia = false;
    private boolean naoSabeAlergia = false;
    private String alergiaDescricao = "";
    private boolean realizouCirurgia = false;
    private boolean naoSabeCirurgia = false;
    private String cirurgiaDescricao = "";
    
    // Chronic conditions
    private boolean hipertensao = false;
    private boolean diabetes = false;
    private boolean hiv = false;
    private boolean autoimune = false;
    private boolean outraCondicaoCronica = false;
    private boolean naoSabeCondicoesCronicas = false;
    private String condicoesCronicasObs = "";
    
    // Infectious diseases
    private boolean sifilis = false;
    private boolean hpv = false;
    private boolean tuberculose = false;
    private boolean hepatiteB = false;
    private boolean hepatiteC = false;
    private boolean outraDoencaInfecciosa = false;
    private boolean naoSabeDoencasInfecciosas = false;
    private String doencasInfecciosasObs = "";
    
    // Skin conditions
    private boolean possuiDoencaPele = false;
    private boolean naoSabeDoencaPele = false;
    private String doencaPeleDescricao = "";
    private String doencaPeleObs = "";
    
    // Medications
    private boolean usaMedicamentoContinuo = false;
    private String medicamentoContinuoDescricao = "";
    private String tipoSanguineo = "";
    private String encaminhamentos = "";
    
    // Women's health
    private boolean gestante = false;
    private boolean naoSabeGestacao = false;
    private String semanaGestacao = "";
    private boolean usaContraceptivo = false;
    private String tipoContraceptivo = "";
    private boolean realizouPapanicolau = false;
    private String anoPapanicolau = "";
    private boolean oferecerContraceptivo = false;
    private boolean oferecerExamePreventivo = false;
    private boolean encaminharPreNatal = false;
    
    // Men's health
    private boolean realizouExameProstata = false;
    private String anoExameProstata = "";
    private boolean historicoFamiliaProstata = false;
    private String familiarComProstata = "";
    private boolean realizouVasectomia = false;
    private boolean parceiraGestante = false;
    private boolean participaPreNatal = false;
    private boolean oferecerVasectomia = false;
    private boolean encaminharPreNatalParceiro = false;
    
    // Mental health
    private boolean vinculoCaps = false;
    private String nomeCapsMunicipio = "";
    private boolean ansiedade = false;
    private boolean depressao = false;
    private boolean bipolaridade = false;
    private boolean esquizofrenia = false;
    private boolean autismo = false;
    private boolean naoSabeTranstornoMental = false;
    private String outroTranstornoMental = "";
    private boolean usaMedicamentoControlado = false;
    private boolean naoSabeMedicamentoControlado = false;
    private String medicamentoControladoDescricao = "";
    private boolean acompanhamentoSaudeMental = false;
    private String motivoAcompanhamentoSaudeMental = "";
    
    // Substance use
    private boolean usaAlcool = false;
    private boolean usaCigarro = false;
    private boolean usaMaconha = false;
    private boolean usaCrack = false;
    private boolean usaCocaina = false;
    private boolean usaAnfetaminas = false;
    private boolean usaDrogasK = false;
    private String outrasSubstancias = "";
    private boolean interesseTratamento = false;
    private String substanciaParaTratamento = "";
    private boolean oferecerPsicologo = false;
    private boolean oferecerPsiquiatra = false;
    private boolean encaminharRenovacaoReceitas = false;
    private boolean oferecerGruposApoio = false;
    
    // Vaccination
    private boolean vacinaCovid = false;
    private boolean naoSabeVacinaCovid = false;
    private boolean vacinaInfluenza = false;
    private boolean naoSabeVacinaInfluenza = false;
    private boolean vacinaTetano = false;
    private boolean naoSabeVacinaTetano = false;
    private boolean vacinaHepatiteB = false;
    private boolean naoSabeVacinaHepatiteB = false;
    private boolean oferecerVacinaCovid = false;
    private boolean oferecerVacinaInfluenza = false;
    private boolean oferecerVacinaFebreAmarela = false;
    private boolean oferecerVacinaDuplaAdulto = false;
    private boolean oferecerVacinaTripliceViral = false;
    private String outrasVacinas = "";
    private boolean oferecerCarteirinha = false;
    
    // Clinical examination
    private String antropometria = "";
    private String peso = "";
    private String altura = "";
    private String imc = "";
    private String pressaoArterial = "";
    private String frequenciaCardiaca = "";
    private String saturacaoOxigenio = "";
    private String temperatura = "";
    private boolean tosse = false;
    private boolean coriza = false;
    private boolean espirros = false;
    private boolean febre = false;
    private boolean calafrios = false;
    private String outrosSintomas = "";
    private String dataInicioSintomas = "";
    private boolean lesoesFerimentos = false;
    private String localLesoes = "";
    private String condicaoGeral = "";
    private boolean testeGravidezPositivo = false;
    private boolean testeGravidezNegativo = false;
    private boolean testeGravidezNaoRealizado = false;
    private boolean coletaEscarro = false;
    private boolean outrasQueixas = false;
    private String outrasQueixasDescricao = "";
    private boolean queixaOdontologica = false;
    private String queixaOdontologicaDescricao = "";
    private boolean necessitaDentista = false;
    private String encaminhamentoFinal = "";

    public Registro(int id, String responsavel, String nome, String cpf, int idade, String nomeMae) {
        this.id = id;
        this.responsavel = responsavel;
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.nomeMae = nomeMae;
    }

    public Registro(int id, String responsavel, String nome, String nomeSocial, String cpf, String nacionalidade, int idade, String nomeMae, String dataNascimento, String dataEntrada, String data, boolean transferencia, String transferenciaMotivo, String estadoCivil, String racaCor, String sexo, String genero, String orientacao) {
        this.id = id;
        this.responsavel = responsavel;
        this.nome = nome;
        this.nomeSocial = nomeSocial;
        this.cpf = cpf;
        this.nacionalidade = nacionalidade;
        this.idade = idade;
        this.nomeMae = nomeMae;
        this.dataNascimento = dataNascimento;
        this.dataEntrada = dataEntrada;
        this.data = data;
        this.transferencia = transferencia;
        this.transferenciaMotivo = transferenciaMotivo;
        this.estadoCivil = estadoCivil;
        this.racaCor = racaCor;
        this.sexo = sexo;
        this.genero = genero;
        this.orientacao = orientacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNomeSocial() {
        return nomeSocial;
    }

    public void setNomeSocial(String nomeSocial) {
        this.nomeSocial = nomeSocial;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNomeMae() {
        return nomeMae;
    }

    public void setNomeMae(String nomeMae) {
        this.nomeMae = nomeMae;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(String dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public boolean isTransferencia() {
        return transferencia;
    }

    public void setTransferencia(boolean transferencia) {
        this.transferencia = transferencia;
    }

    public String getTransferenciaMotivo() {
        return transferenciaMotivo;
    }

    public void setTransferenciaMotivo(String transferenciaMotivo) {
        this.transferenciaMotivo = transferenciaMotivo;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getRacaCor() {
        return racaCor;
    }

    public void setRacaCor(String racaCor) {
        this.racaCor = racaCor;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getOrientacao() {
        return orientacao;
    }

    public void setOrientacao(String orientacao) {
        this.orientacao = orientacao;
    }

    public String getEscolaridade() {
        return escolaridade;
    }

    public void setEscolaridade(String escolaridade) {
        this.escolaridade = escolaridade;
    }

    // Socioeconomic getters and setters
    public boolean isBeneficio() {
        return beneficio;
    }

    public void setBeneficio(boolean beneficio) {
        this.beneficio = beneficio;
    }

    public String getBeneficioDescricao() {
        return beneficioDescricao;
    }

    public void setBeneficioDescricao(String beneficioDescricao) {
        this.beneficioDescricao = beneficioDescricao;
    }

    public boolean isPossuiFilhos() {
        return possuiFilhos;
    }

    public void setPossuiFilhos(boolean possuiFilhos) {
        this.possuiFilhos = possuiFilhos;
    }

    public String getNumeroFilhos() {
        return numeroFilhos;
    }

    public void setNumeroFilhos(String numeroFilhos) {
        this.numeroFilhos = numeroFilhos;
    }

    public String getFilhosDescricao() {
        return filhosDescricao;
    }

    public void setFilhosDescricao(String filhosDescricao) {
        this.filhosDescricao = filhosDescricao;
    }

    public boolean isPossuiDependentes() {
        return possuiDependentes;
    }

    public void setPossuiDependentes(boolean possuiDependentes) {
        this.possuiDependentes = possuiDependentes;
    }

    public String getNumeroDependentes() {
        return numeroDependentes;
    }

    public void setNumeroDependentes(String numeroDependentes) {
        this.numeroDependentes = numeroDependentes;
    }

    public boolean isEncaminharNeeja() {
        return encaminharNeeja;
    }

    public void setEncaminharNeeja(boolean encaminharNeeja) {
        this.encaminharNeeja = encaminharNeeja;
    }

    public boolean isEncaminharAssistencia() {
        return encaminharAssistencia;
    }

    public void setEncaminharAssistencia(boolean encaminharAssistencia) {
        this.encaminharAssistencia = encaminharAssistencia;
    }

    // Health condition getters and setters
    public boolean isPossuiDeficiencia() {
        return possuiDeficiencia;
    }

    public void setPossuiDeficiencia(boolean possuiDeficiencia) {
        this.possuiDeficiencia = possuiDeficiencia;
    }

    public boolean isNaoSabeDeficiencia() {
        return naoSabeDeficiencia;
    }

    public void setNaoSabeDeficiencia(boolean naoSabeDeficiencia) {
        this.naoSabeDeficiencia = naoSabeDeficiencia;
    }

    public String getDeficienciaDescricao() {
        return deficienciaDescricao;
    }

    public void setDeficienciaDescricao(String deficienciaDescricao) {
        this.deficienciaDescricao = deficienciaDescricao;
    }

    public boolean isPossuiAlergia() {
        return possuiAlergia;
    }

    public void setPossuiAlergia(boolean possuiAlergia) {
        this.possuiAlergia = possuiAlergia;
    }

    public boolean isNaoSabeAlergia() {
        return naoSabeAlergia;
    }

    public void setNaoSabeAlergia(boolean naoSabeAlergia) {
        this.naoSabeAlergia = naoSabeAlergia;
    }

    public String getAlergiaDescricao() {
        return alergiaDescricao;
    }

    public void setAlergiaDescricao(String alergiaDescricao) {
        this.alergiaDescricao = alergiaDescricao;
    }

    public boolean isRealizouCirurgia() {
        return realizouCirurgia;
    }

    public void setRealizouCirurgia(boolean realizouCirurgia) {
        this.realizouCirurgia = realizouCirurgia;
    }

    public boolean isNaoSabeCirurgia() {
        return naoSabeCirurgia;
    }

    public void setNaoSabeCirurgia(boolean naoSabeCirurgia) {
        this.naoSabeCirurgia = naoSabeCirurgia;
    }

    public String getCirurgiaDescricao() {
        return cirurgiaDescricao;
    }

    public void setCirurgiaDescricao(String cirurgiaDescricao) {
        this.cirurgiaDescricao = cirurgiaDescricao;
    }

    // Chronic conditions getters and setters
    public boolean isHipertensao() {
        return hipertensao;
    }

    public void setHipertensao(boolean hipertensao) {
        this.hipertensao = hipertensao;
    }

    public boolean isDiabetes() {
        return diabetes;
    }

    public void setDiabetes(boolean diabetes) {
        this.diabetes = diabetes;
    }

    public boolean isHiv() {
        return hiv;
    }

    public void setHiv(boolean hiv) {
        this.hiv = hiv;
    }

    public boolean isAutoimune() {
        return autoimune;
    }

    public void setAutoimune(boolean autoimune) {
        this.autoimune = autoimune;
    }

    public boolean isOutraCondicaoCronica() {
        return outraCondicaoCronica;
    }

    public void setOutraCondicaoCronica(boolean outraCondicaoCronica) {
        this.outraCondicaoCronica = outraCondicaoCronica;
    }

    public boolean isNaoSabeCondicoesCronicas() {
        return naoSabeCondicoesCronicas;
    }

    public void setNaoSabeCondicoesCronicas(boolean naoSabeCondicoesCronicas) {
        this.naoSabeCondicoesCronicas = naoSabeCondicoesCronicas;
    }

    public String getCondicoesCronicasObs() {
        return condicoesCronicasObs;
    }

    public void setCondicoesCronicasObs(String condicoesCronicasObs) {
        this.condicoesCronicasObs = condicoesCronicasObs;
    }

    // Infectious diseases getters and setters
    public boolean isSifilis() {
        return sifilis;
    }

    public void setSifilis(boolean sifilis) {
        this.sifilis = sifilis;
    }

    public boolean isHpv() {
        return hpv;
    }

    public void setHpv(boolean hpv) {
        this.hpv = hpv;
    }

    public boolean isTuberculose() {
        return tuberculose;
    }

    public void setTuberculose(boolean tuberculose) {
        this.tuberculose = tuberculose;
    }

    public boolean isHepatiteB() {
        return hepatiteB;
    }

    public void setHepatiteB(boolean hepatiteB) {
        this.hepatiteB = hepatiteB;
    }

    public boolean isHepatiteC() {
        return hepatiteC;
    }

    public void setHepatiteC(boolean hepatiteC) {
        this.hepatiteC = hepatiteC;
    }

    public boolean isOutraDoencaInfecciosa() {
        return outraDoencaInfecciosa;
    }

    public void setOutraDoencaInfecciosa(boolean outraDoencaInfecciosa) {
        this.outraDoencaInfecciosa = outraDoencaInfecciosa;
    }

    public boolean isNaoSabeDoencasInfecciosas() {
        return naoSabeDoencasInfecciosas;
    }

    public void setNaoSabeDoencasInfecciosas(boolean naoSabeDoencasInfecciosas) {
        this.naoSabeDoencasInfecciosas = naoSabeDoencasInfecciosas;
    }

    public String getDoencasInfecciosasObs() {
        return doencasInfecciosasObs;
    }

    public void setDoencasInfecciosasObs(String doencasInfecciosasObs) {
        this.doencasInfecciosasObs = doencasInfecciosasObs;
    }

    // Skin conditions getters and setters
    public boolean isPossuiDoencaPele() {
        return possuiDoencaPele;
    }

    public void setPossuiDoencaPele(boolean possuiDoencaPele) {
        this.possuiDoencaPele = possuiDoencaPele;
    }

    public boolean isNaoSabeDoencaPele() {
        return naoSabeDoencaPele;
    }

    public void setNaoSabeDoencaPele(boolean naoSabeDoencaPele) {
        this.naoSabeDoencaPele = naoSabeDoencaPele;
    }

    public String getDoencaPeleDescricao() {
        return doencaPeleDescricao;
    }

    public void setDoencaPeleDescricao(String doencaPeleDescricao) {
        this.doencaPeleDescricao = doencaPeleDescricao;
    }

    public String getDoencaPeleObs() {
        return doencaPeleObs;
    }

    public void setDoencaPeleObs(String doencaPeleObs) {
        this.doencaPeleObs = doencaPeleObs;
    }

    // Medications getters and setters
    public boolean isUsaMedicamentoContinuo() {
        return usaMedicamentoContinuo;
    }

    public void setUsaMedicamentoContinuo(boolean usaMedicamentoContinuo) {
        this.usaMedicamentoContinuo = usaMedicamentoContinuo;
    }

    public String getMedicamentoContinuoDescricao() {
        return medicamentoContinuoDescricao;
    }

    public void setMedicamentoContinuoDescricao(String medicamentoContinuoDescricao) {
        this.medicamentoContinuoDescricao = medicamentoContinuoDescricao;
    }

    public String getTipoSanguineo() {
        return tipoSanguineo;
    }

    public void setTipoSanguineo(String tipoSanguineo) {
        this.tipoSanguineo = tipoSanguineo;
    }

    public String getEncaminhamentos() {
        return encaminhamentos;
    }

    public void setEncaminhamentos(String encaminhamentos) {
        this.encaminhamentos = encaminhamentos;
    }

    // Women's health getters and setters
    public boolean isGestante() {
        return gestante;
    }

    public void setGestante(boolean gestante) {
        this.gestante = gestante;
    }

    public boolean isNaoSabeGestacao() {
        return naoSabeGestacao;
    }

    public void setNaoSabeGestacao(boolean naoSabeGestacao) {
        this.naoSabeGestacao = naoSabeGestacao;
    }

    public String getSemanaGestacao() {
        return semanaGestacao;
    }

    public void setSemanaGestacao(String semanaGestacao) {
        this.semanaGestacao = semanaGestacao;
    }

    public boolean isUsaContraceptivo() {
        return usaContraceptivo;
    }

    public void setUsaContraceptivo(boolean usaContraceptivo) {
        this.usaContraceptivo = usaContraceptivo;
    }

    public String getTipoContraceptivo() {
        return tipoContraceptivo;
    }

    public void setTipoContraceptivo(String tipoContraceptivo) {
        this.tipoContraceptivo = tipoContraceptivo;
    }

    public boolean isRealizouPapanicolau() {
        return realizouPapanicolau;
    }

    public void setRealizouPapanicolau(boolean realizouPapanicolau) {
        this.realizouPapanicolau = realizouPapanicolau;
    }

    public String getAnoPapanicolau() {
        return anoPapanicolau;
    }

    public void setAnoPapanicolau(String anoPapanicolau) {
        this.anoPapanicolau = anoPapanicolau;
    }

    public boolean isOferecerContraceptivo() {
        return oferecerContraceptivo;
    }

    public void setOferecerContraceptivo(boolean oferecerContraceptivo) {
        this.oferecerContraceptivo = oferecerContraceptivo;
    }

    public boolean isOferecerExamePreventivo() {
        return oferecerExamePreventivo;
    }

    public void setOferecerExamePreventivo(boolean oferecerExamePreventivo) {
        this.oferecerExamePreventivo = oferecerExamePreventivo;
    }

    public boolean isEncaminharPreNatal() {
        return encaminharPreNatal;
    }

    public void setEncaminharPreNatal(boolean encaminharPreNatal) {
        this.encaminharPreNatal = encaminharPreNatal;
    }

    // Men's health getters and setters
    public boolean isRealizouExameProstata() {
        return realizouExameProstata;
    }

    public void setRealizouExameProstata(boolean realizouExameProstata) {
        this.realizouExameProstata = realizouExameProstata;
    }

    public String getAnoExameProstata() {
        return anoExameProstata;
    }

    public void setAnoExameProstata(String anoExameProstata) {
        this.anoExameProstata = anoExameProstata;
    }

    public boolean isHistoricoFamiliaProstata() {
        return historicoFamiliaProstata;
    }

    public void setHistoricoFamiliaProstata(boolean historicoFamiliaProstata) {
        this.historicoFamiliaProstata = historicoFamiliaProstata;
    }

    public String getFamiliarComProstata() {
        return familiarComProstata;
    }

    public void setFamiliarComProstata(String familiarComProstata) {
        this.familiarComProstata = familiarComProstata;
    }

    public boolean isRealizouVasectomia() {
        return realizouVasectomia;
    }

    public void setRealizouVasectomia(boolean realizouVasectomia) {
        this.realizouVasectomia = realizouVasectomia;
    }

    public boolean isParceiraGestante() {
        return parceiraGestante;
    }

    public void setParceiraGestante(boolean parceiraGestante) {
        this.parceiraGestante = parceiraGestante;
    }

    public boolean isParticipaPreNatal() {
        return participaPreNatal;
    }

    public void setParticipaPreNatal(boolean participaPreNatal) {
        this.participaPreNatal = participaPreNatal;
    }

    public boolean isOferecerVasectomia() {
        return oferecerVasectomia;
    }

    public void setOferecerVasectomia(boolean oferecerVasectomia) {
        this.oferecerVasectomia = oferecerVasectomia;
    }

    public boolean isEncaminharPreNatalParceiro() {
        return encaminharPreNatalParceiro;
    }

    public void setEncaminharPreNatalParceiro(boolean encaminharPreNatalParceiro) {
        this.encaminharPreNatalParceiro = encaminharPreNatalParceiro;
    }

    // Mental health getters and setters
    public boolean isVinculoCaps() {
        return vinculoCaps;
    }

    public void setVinculoCaps(boolean vinculoCaps) {
        this.vinculoCaps = vinculoCaps;
    }

    public String getNomeCapsMunicipio() {
        return nomeCapsMunicipio;
    }

    public void setNomeCapsMunicipio(String nomeCapsMunicipio) {
        this.nomeCapsMunicipio = nomeCapsMunicipio;
    }

    public boolean isAnsiedade() {
        return ansiedade;
    }

    public void setAnsiedade(boolean ansiedade) {
        this.ansiedade = ansiedade;
    }

    public boolean isDepressao() {
        return depressao;
    }

    public void setDepressao(boolean depressao) {
        this.depressao = depressao;
    }

    public boolean isBipolaridade() {
        return bipolaridade;
    }

    public void setBipolaridade(boolean bipolaridade) {
        this.bipolaridade = bipolaridade;
    }

    public boolean isEsquizofrenia() {
        return esquizofrenia;
    }

    public void setEsquizofrenia(boolean esquizofrenia) {
        this.esquizofrenia = esquizofrenia;
    }

    public boolean isAutismo() {
        return autismo;
    }

    public void setAutismo(boolean autismo) {
        this.autismo = autismo;
    }

    public boolean isNaoSabeTranstornoMental() {
        return naoSabeTranstornoMental;
    }

    public void setNaoSabeTranstornoMental(boolean naoSabeTranstornoMental) {
        this.naoSabeTranstornoMental = naoSabeTranstornoMental;
    }

    public String getOutroTranstornoMental() {
        return outroTranstornoMental;
    }

    public void setOutroTranstornoMental(String outroTranstornoMental) {
        this.outroTranstornoMental = outroTranstornoMental;
    }

    public boolean isUsaMedicamentoControlado() {
        return usaMedicamentoControlado;
    }

    public void setUsaMedicamentoControlado(boolean usaMedicamentoControlado) {
        this.usaMedicamentoControlado = usaMedicamentoControlado;
    }

    public boolean isNaoSabeMedicamentoControlado() {
        return naoSabeMedicamentoControlado;
    }

    public void setNaoSabeMedicamentoControlado(boolean naoSabeMedicamentoControlado) {
        this.naoSabeMedicamentoControlado = naoSabeMedicamentoControlado;
    }

    public String getMedicamentoControladoDescricao() {
        return medicamentoControladoDescricao;
    }

    public void setMedicamentoControladoDescricao(String medicamentoControladoDescricao) {
        this.medicamentoControladoDescricao = medicamentoControladoDescricao;
    }

    public boolean isAcompanhamentoSaudeMental() {
        return acompanhamentoSaudeMental;
    }

    public void setAcompanhamentoSaudeMental(boolean acompanhamentoSaudeMental) {
        this.acompanhamentoSaudeMental = acompanhamentoSaudeMental;
    }

    public String getMotivoAcompanhamentoSaudeMental() {
        return motivoAcompanhamentoSaudeMental;
    }

    public void setMotivoAcompanhamentoSaudeMental(String motivoAcompanhamentoSaudeMental) {
        this.motivoAcompanhamentoSaudeMental = motivoAcompanhamentoSaudeMental;
    }

    // Substance use getters and setters
    public boolean isUsaAlcool() {
        return usaAlcool;
    }

    public void setUsaAlcool(boolean usaAlcool) {
        this.usaAlcool = usaAlcool;
    }

    public boolean isUsaCigarro() {
        return usaCigarro;
    }

    public void setUsaCigarro(boolean usaCigarro) {
        this.usaCigarro = usaCigarro;
    }

    public boolean isUsaMaconha() {
        return usaMaconha;
    }

    public void setUsaMaconha(boolean usaMaconha) {
        this.usaMaconha = usaMaconha;
    }

    public boolean isUsaCrack() {
        return usaCrack;
    }

    public void setUsaCrack(boolean usaCrack) {
        this.usaCrack = usaCrack;
    }

    public boolean isUsaCocaina() {
        return usaCocaina;
    }

    public void setUsaCocaina(boolean usaCocaina) {
        this.usaCocaina = usaCocaina;
    }

    public boolean isUsaAnfetaminas() {
        return usaAnfetaminas;
    }

    public void setUsaAnfetaminas(boolean usaAnfetaminas) {
        this.usaAnfetaminas = usaAnfetaminas;
    }

    public boolean isUsaDrogasK() {
        return usaDrogasK;
    }

    public void setUsaDrogasK(boolean usaDrogasK) {
        this.usaDrogasK = usaDrogasK;
    }

    public String getOutrasSubstancias() {
        return outrasSubstancias;
    }

    public void setOutrasSubstancias(String outrasSubstancias) {
        this.outrasSubstancias = outrasSubstancias;
    }

    public boolean isInteresseTratamento() {
        return interesseTratamento;
    }

    public void setInteresseTratamento(boolean interesseTratamento) {
        this.interesseTratamento = interesseTratamento;
    }

    public String getSubstanciaParaTratamento() {
        return substanciaParaTratamento;
    }

    public void setSubstanciaParaTratamento(String substanciaParaTratamento) {
        this.substanciaParaTratamento = substanciaParaTratamento;
    }

    public boolean isOferecerPsicologo() {
        return oferecerPsicologo;
    }

    public void setOferecerPsicologo(boolean oferecerPsicologo) {
        this.oferecerPsicologo = oferecerPsicologo;
    }

    public boolean isOferecerPsiquiatra() {
        return oferecerPsiquiatra;
    }

    public void setOferecerPsiquiatra(boolean oferecerPsiquiatra) {
        this.oferecerPsiquiatra = oferecerPsiquiatra;
    }

    public boolean isEncaminharRenovacaoReceitas() {
        return encaminharRenovacaoReceitas;
    }

    public void setEncaminharRenovacaoReceitas(boolean encaminharRenovacaoReceitas) {
        this.encaminharRenovacaoReceitas = encaminharRenovacaoReceitas;
    }

    public boolean isOferecerGruposApoio() {
        return oferecerGruposApoio;
    }

    public void setOferecerGruposApoio(boolean oferecerGruposApoio) {
        this.oferecerGruposApoio = oferecerGruposApoio;
    }

    // Vaccination getters and setters
    public boolean isVacinaCovid() {
        return vacinaCovid;
    }

    public void setVacinaCovid(boolean vacinaCovid) {
        this.vacinaCovid = vacinaCovid;
    }

    public boolean isNaoSabeVacinaCovid() {
        return naoSabeVacinaCovid;
    }

    public void setNaoSabeVacinaCovid(boolean naoSabeVacinaCovid) {
        this.naoSabeVacinaCovid = naoSabeVacinaCovid;
    }

    public boolean isVacinaInfluenza() {
        return vacinaInfluenza;
    }

    public void setVacinaInfluenza(boolean vacinaInfluenza) {
        this.vacinaInfluenza = vacinaInfluenza;
    }

    public boolean isNaoSabeVacinaInfluenza() {
        return naoSabeVacinaInfluenza;
    }

    public void setNaoSabeVacinaInfluenza(boolean naoSabeVacinaInfluenza) {
        this.naoSabeVacinaInfluenza = naoSabeVacinaInfluenza;
    }

    public boolean isVacinaTetano() {
        return vacinaTetano;
    }

    public void setVacinaTetano(boolean vacinaTetano) {
        this.vacinaTetano = vacinaTetano;
    }

    public boolean isNaoSabeVacinaTetano() {
        return naoSabeVacinaTetano;
    }

    public void setNaoSabeVacinaTetano(boolean naoSabeVacinaTetano) {
        this.naoSabeVacinaTetano = naoSabeVacinaTetano;
    }

    public boolean isVacinaHepatiteB() {
        return vacinaHepatiteB;
    }

    public void setVacinaHepatiteB(boolean vacinaHepatiteB) {
        this.vacinaHepatiteB = vacinaHepatiteB;
    }

    public boolean isNaoSabeVacinaHepatiteB() {
        return naoSabeVacinaHepatiteB;
    }

    public void setNaoSabeVacinaHepatiteB(boolean naoSabeVacinaHepatiteB) {
        this.naoSabeVacinaHepatiteB = naoSabeVacinaHepatiteB;
    }

    public boolean isOferecerVacinaCovid() {
        return oferecerVacinaCovid;
    }

    public void setOferecerVacinaCovid(boolean oferecerVacinaCovid) {
        this.oferecerVacinaCovid = oferecerVacinaCovid;
    }

    public boolean isOferecerVacinaInfluenza() {
        return oferecerVacinaInfluenza;
    }

    public void setOferecerVacinaInfluenza(boolean oferecerVacinaInfluenza) {
        this.oferecerVacinaInfluenza = oferecerVacinaInfluenza;
    }

    public boolean isOferecerVacinaFebreAmarela() {
        return oferecerVacinaFebreAmarela;
    }

    public void setOferecerVacinaFebreAmarela(boolean oferecerVacinaFebreAmarela) {
        this.oferecerVacinaFebreAmarela = oferecerVacinaFebreAmarela;
    }

    public boolean isOferecerVacinaDuplaAdulto() {
        return oferecerVacinaDuplaAdulto;
    }

    public void setOferecerVacinaDuplaAdulto(boolean oferecerVacinaDuplaAdulto) {
        this.oferecerVacinaDuplaAdulto = oferecerVacinaDuplaAdulto;
    }

    public boolean isOferecerVacinaTripliceViral() {
        return oferecerVacinaTripliceViral;
    }

    public void setOferecerVacinaTripliceViral(boolean oferecerVacinaTripliceViral) {
        this.oferecerVacinaTripliceViral = oferecerVacinaTripliceViral;
    }

    public String getOutrasVacinas() {
        return outrasVacinas;
    }

    public void setOutrasVacinas(String outrasVacinas) {
        this.outrasVacinas = outrasVacinas;
    }

    public boolean isOferecerCarteirinha() {
        return oferecerCarteirinha;
    }

    public void setOferecerCarteirinha(boolean oferecerCarteirinha) {
        this.oferecerCarteirinha = oferecerCarteirinha;
    }

    // Clinical examination getters and setters
    public String getAntropometria() {
        return antropometria;
    }

    public void setAntropometria(String antropometria) {
        this.antropometria = antropometria;
    }

    public String getPeso() {
        return peso;
    }

    public void setPeso(String peso) {
        this.peso = peso;
    }

    public String getAltura() {
        return altura;
    }

    public void setAltura(String altura) {
        this.altura = altura;
    }

    public String getImc() {
        return imc;
    }

    public void setImc(String imc) {
        this.imc = imc;
    }

    public String getPressaoArterial() {
        return pressaoArterial;
    }

    public void setPressaoArterial(String pressaoArterial) {
        this.pressaoArterial = pressaoArterial;
    }

    public String getFrequenciaCardiaca() {
        return frequenciaCardiaca;
    }

    public void setFrequenciaCardiaca(String frequenciaCardiaca) {
        this.frequenciaCardiaca = frequenciaCardiaca;
    }

    public String getSaturacaoOxigenio() {
        return saturacaoOxigenio;
    }

    public void setSaturacaoOxigenio(String saturacaoOxigenio) {
        this.saturacaoOxigenio = saturacaoOxigenio;
    }

    public String getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(String temperatura) {
        this.temperatura = temperatura;
    }

    public boolean isTosse() {
        return tosse;
    }

    public void setTosse(boolean tosse) {
        this.tosse = tosse;
    }

    public boolean isCoriza() {
        return coriza;
    }

    public void setCoriza(boolean coriza) {
        this.coriza = coriza;
    }

    public boolean isEspirros() {
        return espirros;
    }

    public void setEspirros(boolean espirros) {
        this.espirros = espirros;
    }

    public boolean isFebre() {
        return febre;
    }

    public void setFebre(boolean febre) {
        this.febre = febre;
    }

    public boolean isCalafrios() {
        return calafrios;
    }

    public void setCalafrios(boolean calafrios) {
        this.calafrios = calafrios;
    }

    public String getOutrosSintomas() {
        return outrosSintomas;
    }

    public void setOutrosSintomas(String outrosSintomas) {
        this.outrosSintomas = outrosSintomas;
    }

    public String getDataInicioSintomas() {
        return dataInicioSintomas;
    }

    public void setDataInicioSintomas(String dataInicioSintomas) {
        this.dataInicioSintomas = dataInicioSintomas;
    }

    public boolean isLesoesFerimentos() {
        return lesoesFerimentos;
    }

    public void setLesoesFerimentos(boolean lesoesFerimentos) {
        this.lesoesFerimentos = lesoesFerimentos;
    }

    public String getLocalLesoes() {
        return localLesoes;
    }

    public void setLocalLesoes(String localLesoes) {
        this.localLesoes = localLesoes;
    }

    public String getCondicaoGeral() {
        return condicaoGeral;
    }

    public void setCondicaoGeral(String condicaoGeral) {
        this.condicaoGeral = condicaoGeral;
    }

    public boolean isTesteGravidezPositivo() {
        return testeGravidezPositivo;
    }

    public void setTesteGravidezPositivo(boolean testeGravidezPositivo) {
        this.testeGravidezPositivo = testeGravidezPositivo;
    }

    public boolean isTesteGravidezNegativo() {
        return testeGravidezNegativo;
    }

    public void setTesteGravidezNegativo(boolean testeGravidezNegativo) {
        this.testeGravidezNegativo = testeGravidezNegativo;
    }

    public boolean isTesteGravidezNaoRealizado() {
        return testeGravidezNaoRealizado;
    }

    public void setTesteGravidezNaoRealizado(boolean testeGravidezNaoRealizado) {
        this.testeGravidezNaoRealizado = testeGravidezNaoRealizado;
    }

    public boolean isColetaEscarro() {
        return coletaEscarro;
    }

    public void setColetaEscarro(boolean coletaEscarro) {
        this.coletaEscarro = coletaEscarro;
    }

    public boolean isOutrasQueixas() {
        return outrasQueixas;
    }

    public void setOutrasQueixas(boolean outrasQueixas) {
        this.outrasQueixas = outrasQueixas;
    }

    public String getOutrasQueixasDescricao() {
        return outrasQueixasDescricao;
    }

    public void setOutrasQueixasDescricao(String outrasQueixasDescricao) {
        this.outrasQueixasDescricao = outrasQueixasDescricao;
    }

    public boolean isQueixaOdontologica() {
        return queixaOdontologica;
    }

    public void setQueixaOdontologica(boolean queixaOdontologica) {
        this.queixaOdontologica = queixaOdontologica;
    }

    public String getQueixaOdontologicaDescricao() {
        return queixaOdontologicaDescricao;
    }

    public void setQueixaOdontologicaDescricao(String queixaOdontologicaDescricao) {
        this.queixaOdontologicaDescricao = queixaOdontologicaDescricao;
    }

    public boolean isNecessitaDentista() {
        return necessitaDentista;
    }

    public void setNecessitaDentista(boolean necessitaDentista) {
        this.necessitaDentista = necessitaDentista;
    }

    public String getEncaminhamentoFinal() {
        return encaminhamentoFinal;
    }

    public void setEncaminhamentoFinal(String encaminhamentoFinal) {
        this.encaminhamentoFinal = encaminhamentoFinal;
    }
}
