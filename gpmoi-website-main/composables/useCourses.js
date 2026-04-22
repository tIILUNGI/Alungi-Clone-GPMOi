export const useCourses = () => {
  const courses = [
    // ─── COMPLIANCE ──────────────────────────────────────────────────────────
    {
      id: 1, categoryId: 'compliance', category: 'Compliance',
      code: 'COMP-001',
      title: 'Compliance Corporativo: Fundamentos e Implementação',
      subtitle: 'Construa um programa de compliance robusto desde a base',
      description: 'Domine os princípios base do compliance corporativo, incluindo políticas internas, canal de denúncias e gestão de riscos de conformidade. Este curso prepara profissionais para estruturar e gerir programas de compliance eficazes nas organizações públicas e privadas.',
      duration: '24h', level: 'Iniciante', modules: 8, enrolled: 342,
      cargaHoraria: '24 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'Compliance & Regulação',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-violet-100 text-violet-700 dark:bg-violet-900/40 dark:text-violet-300',
      objectives: [
        'Compreender o conceito e a importância do compliance corporativo',
        'Estruturar um programa de compliance alinhado à estratégia organizacional',
        'Implementar canais de denúncia e mecanismos de controlo interno',
        'Gerir riscos de conformidade legal e regulatória'
      ],
      outcomes: [
        'Capacidade de elaborar políticas e procedimentos de compliance',
        'Conhecimento das principais legislações e normas aplicáveis',
        'Habilidade para conduzir auditorias e avaliações de conformidade',
        'Competência para reportar ao Conselho de Administração'
      ],
      curriculum: [
        { module: 1, title: 'Introdução ao Compliance', topics: ['Conceito e evolução histórica', 'Compliance vs. Auditoria interna', 'Frameworks internacionais'] },
        { module: 2, title: 'Base Legal e Regulatória', topics: ['Legislação angolana aplicável', 'Normas internacionais (ISO 37301)', 'OCDE e boas práticas globais'] },
        { module: 3, title: 'Programa de Compliance', topics: ['Estrutura de um programa eficaz', 'Políticas e procedimentos', 'Código de ética e conduta'] },
        { module: 4, title: 'Canal de Denúncias', topics: ['Conceção e implementação', 'Anonimato e proteção do denunciante', 'Gestão de ocorrências'] },
        { module: 5, title: 'Controlo Interno', topics: ['Modelo das três linhas de defesa', 'Matrizes de controlo', 'Testes e avaliações'] },
        { module: 6, title: 'Gestão de Riscos de Compliance', topics: ['Mapeamento de riscos', 'Avaliação e priorização', 'Planos de mitigação'] },
        { module: 7, title: 'Cultura de Compliance', topics: ['Tone at the top', 'Formação e sensibilização', 'Incentivos e consequências'] },
        { module: 8, title: 'Reporte e Melhoria Contínua', topics: ['KPIs de compliance', 'Relatórios para a gestão', 'Auditorias e revisões periódicas'] }
      ]
    },
    {
      id: 2, categoryId: 'compliance', category: 'Compliance',
      code: 'COMP-002',
      title: 'Compliance Anticorrupção e Antissuborno',
      subtitle: 'Baseado na norma ISO 37001 e melhores práticas internacionais',
      description: 'Aborda a prevenção e deteção de suborno em organizações, com base na norma ISO 37001 e nos requisitos da legislação anticorrupção angolana e internacional. Ideal para gestores de compliance, auditores e membros do Conselho.',
      duration: '16h', level: 'Intermédio', modules: 6, enrolled: 218,
      cargaHoraria: '16 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'Compliance & Regulação',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-violet-100 text-violet-700 dark:bg-violet-900/40 dark:text-violet-300',
      objectives: [
        'Conhecer os requisitos da ISO 37001 e da FCPA',
        'Implementar políticas e controlos antissuborno',
        'Conduzir due diligence de terceiros',
        'Investigar suspeitas de corrupção internamente'
      ],
      outcomes: [
        'Capacidade de estruturar um sistema de gestão antissuborno',
        'Habilidade para conduzir investigações internas',
        'Competência para gerir riscos de corrupção em toda a cadeia de valor',
        'Preparação para auditoria à ISO 37001'
      ],
      curriculum: [
        { module: 1, title: 'Panorama da Corrupção Global', topics: ['Impacto económico e social', 'Legislação internacional', 'Casos reais e lições'] },
        { module: 2, title: 'ISO 37001 – Requisitos', topics: ['Estrutura da norma', 'Liderança e compromisso', 'Avaliação de riscos de suborno'] },
        { module: 3, title: 'Due Diligence de Terceiros', topics: ['Identificação de partes interessadas', 'Procedimentos de KYP', 'Red flags e sinais de alerta'] },
        { module: 4, title: 'Controlos Financeiros', topics: ['Controlo de despesas de representação', 'Patrocínios e doações', 'Comissões e agentes'] },
        { module: 5, title: 'Investigações Internas', topics: ['Processo de investigação', 'Preservação de evidências', 'Gestão de conflitos'] },
        { module: 6, title: 'Certificação e Auditoria', topics: ['Preparação para certificação ISO 37001', 'Auditorias internas e externas', 'Melhoria contínua'] }
      ]
    },
    {
      id: 3, categoryId: 'compliance', category: 'Compliance',
      code: 'COMP-003',
      title: 'Compliance Regulatório: Setor Financeiro',
      subtitle: 'Regulação bancária, AML/CFT e obrigações para o setor financeiro',
      description: 'Regulação bancária, AML/CFT, GDPR aplicado às finanças e obrigações legais para profissionais do setor financeiro angolano e africano. Um percurso completo para compliance officers de bancos, seguradoras e entidades financeiras.',
      duration: '20h', level: 'Avançado', modules: 7, enrolled: 185,
      cargaHoraria: '20 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'Compliance & Regulação',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-violet-100 text-violet-700 dark:bg-violet-900/40 dark:text-violet-300',
      objectives: [
        'Conhecer o quadro regulatório do Banco Nacional de Angola',
        'Implementar programas de AML/CFT conformes',
        'Gerir riscos regulatórios no setor financeiro',
        'Responder a inspeções e auditorias regulatórias'
      ],
      outcomes: [
        'Domínio das instruções do BNA e FATF',
        'Capacidade de elaborar políticas KYC/AML',
        'Habilidade para reportar operações suspeitas',
        'Competência para gerir relações com o regulador'
      ],
      curriculum: [
        { module: 1, title: 'Quadro Regulatório Angola', topics: ['BNA e legislação bancária', 'Lei de Combate ao Branqueamento de Capitais', 'Supervisão e enforcement'] },
        { module: 2, title: 'AML/CFT Fundamentos', topics: ['Conceitos básicos', 'FATF e GAFI', 'Tipologias de branqueamento'] },
        { module: 3, title: 'KYC e Devida Diligência', topics: ['Identificação e verificação', 'PEP e clientes de alto risco', 'Monitorização contínua'] },
        { module: 4, title: 'Reporte de Suspeitos', topics: ['Quando e como reportar', 'STR e CTR', 'Proteção do compliance officer'] },
        { module: 5, title: 'Sanctions Compliance', topics: ['Listas de sanções internacionais', 'OFAC, EU e ONU', 'Screening de clientes e transações'] },
        { module: 6, title: 'Proteção de Dados no Setor Financeiro', topics: ['GDPR e legislação angolana', 'Dados de clientes', 'Segurança da informação'] },
        { module: 7, title: 'Gestão de Relação com o Regulador', topics: ['Inspeções e auditorias', 'Comunicação com o regulador', 'Planos de remediação'] }
      ]
    },
    // ─── ESG ─────────────────────────────────────────────────────────────────
    {
      id: 4, categoryId: 'esg', category: 'ESG',
      code: 'ESG-001',
      title: 'Introdução ao ESG: Ambiental, Social e Governança',
      subtitle: 'O primeiro passo para integrar sustentabilidade no seu negócio',
      description: 'Compreenda os pilares do ESG, métricas de sustentabilidade e como integrar práticas ESG na estratégia empresarial. Um ponto de partida essencial para qualquer profissional que queira alargar o seu impacto além dos resultados financeiros.',
      duration: '12h', level: 'Iniciante', modules: 5, enrolled: 489,
      cargaHoraria: '12 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'ESG & Sustentabilidade',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-emerald-100 text-emerald-700 dark:bg-emerald-900/40 dark:text-emerald-300',
      objectives: [
        'Compreender os três pilares do ESG e a sua interligação',
        'Identificar oportunidades e riscos ESG no negócio',
        'Conhecer os principais frameworks e iniciativas globais',
        'Comunicar temas ESG a stakeholders internos e externos'
      ],
      outcomes: [
        'Capacidade de avaliar a maturidade ESG de uma organização',
        'Habilidade para desenvolver uma estratégia ESG inicial',
        'Conhecimento dos principais indicadores e métricas',
        'Competência para engajar stakeholders em temas de sustentabilidade'
      ],
      curriculum: [
        { module: 1, title: 'O Que é ESG e Porque Importa', topics: ['Evolução do conceito', 'Impacto nos negócios e investimentos', 'Exemplos africanos e globais'] },
        { module: 2, title: 'Pilar Ambiental (E)', topics: ['Mudanças climáticas', 'Economia circular', 'Pegada de carbono e Net Zero'] },
        { module: 3, title: 'Pilar Social (S)', topics: ['Direitos humanos e laborais', 'Diversidade e inclusão', 'Comunidades e impacto social'] },
        { module: 4, title: 'Pilar de Governança (G)', topics: ['Estruturas de governança', 'Transparência e ética', 'Remuneração e accountability'] },
        { module: 5, title: 'Estratégia e Implementação ESG', topics: ['Diagnóstico de maturidade', 'Definição de prioridades', 'Comunicação e reporte'] }
      ]
    },
    {
      id: 5, categoryId: 'esg', category: 'ESG',
      code: 'ESG-002',
      title: 'Relatório de Sustentabilidade GRI',
      subtitle: 'Elabore relatórios GRI com rigor e relevância para o contexto africano',
      description: 'Aprenda a elaborar relatórios de sustentabilidade segundo os padrões GRI (Global Reporting Initiative), com foco na realidade africana e nos setores petrolífero, mineiro e financeiro de Angola.',
      duration: '20h', level: 'Intermédio', modules: 7, enrolled: 167,
      cargaHoraria: '20 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'ESG & Sustentabilidade',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-emerald-100 text-emerald-700 dark:bg-emerald-900/40 dark:text-emerald-300',
      objectives: [
        'Conhecer a estrutura dos GRI Standards',
        'Selecionar os tópicos materiais para o negócio',
        'Recolher e validar dados de sustentabilidade',
        'Elaborar e publicar um relatório GRI conforme'
      ],
      outcomes: [
        'Domínio prático dos GRI Standards',
        'Capacidade de conduzir análise de materialidade',
        'Habilidade para comunicar impactos ambientais e sociais',
        'Competência para responder a avaliações de investidores ESG'
      ],
      curriculum: [
        { module: 1, title: 'GRI Standards: Estrutura', topics: ['GRI Universal Standards', 'GRI Sector Standards', 'GRI Topic Standards'] },
        { module: 2, title: 'Análise de Materialidade', topics: ['Identificação de tópicos', 'Engajamento de stakeholders', 'Priorização e limites'] },
        { module: 3, title: 'Recolha e Gestão de Dados', topics: ['Sistemas de dados ESG', 'Verificação e assurance', 'Lacunas e estimativas'] },
        { module: 4, title: 'Divulgações Ambientais', topics: ['Emissões (GHG Protocol)', 'Energia e água', 'Biodiversidade e resíduos'] },
        { module: 5, title: 'Divulgações Sociais', topics: ['Práticas laborais', 'Saúde e segurança', 'Direitos humanos na cadeia de valor'] },
        { module: 6, title: 'Divulgações de Governança', topics: ['Estrutura de governança', 'Ética e anticorrupção', 'Remuneração e transparência'] },
        { module: 7, title: 'Publicação e Comunicação', topics: ['Estrutura do relatório', 'Canais de divulgação', 'Verificação externa (Assurance)'] }
      ]
    },
    {
      id: 6, categoryId: 'esg', category: 'ESG',
      code: 'ESG-003',
      title: 'Investimento Sustentável e Finanças Verdes',
      subtitle: 'Critérios ESG para investidores e gestores de ativos',
      description: 'Explore instrumentos de finanças sustentáveis, green bonds, critérios ESG para investidores e tendências de mercado no contexto africano e global. Para gestores de ativos, analistas financeiros e responsáveis de investimento.',
      duration: '16h', level: 'Avançado', modules: 6, enrolled: 134,
      cargaHoraria: '16 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'ESG & Sustentabilidade',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-emerald-100 text-emerald-700 dark:bg-emerald-900/40 dark:text-emerald-300',
      objectives: [
        'Compreender os princípios do investimento responsável',
        'Avaliar ativos com critérios ESG',
        'Integrar sustentabilidade nas decisões de investimento',
        'Estruturar instrumentos de finanças verdes'
      ],
      outcomes: [
        'Capacidade de avaliar empresas com framework ESG',
        'Habilidade para estruturar green bonds e social bonds',
        'Conhecimento dos principais ratings e índices ESG',
        'Competência para dialogar com investidores institucionais'
      ],
      curriculum: [
        { module: 1, title: 'Investimento Responsável: Panorama', topics: ['Evolução e mercado', 'PRI e princípios de investimento responsável', 'Tendências globais e africanas'] },
        { module: 2, title: 'Integração ESG na Análise', topics: ['Modelos de análise ESG', 'Ratings e provedores de dados', 'Integração nos modelos financeiros'] },
        { module: 3, title: 'Green Bonds e Instrumentos Verdes', topics: ['GBP e ICMA Principles', 'Estruturação e emissão', 'Verificação e reporte'] },
        { module: 4, title: 'Impact Investing em África', topics: ['Oportunidades no continente', 'Medição de impacto (IRIS+)', 'Casos de estudo angolanos'] },
        { module: 5, title: 'Taxonomias e Regulação', topics: ['EU Taxonomy', 'Regulação de finanças sustentáveis', 'Greenwashing e riscos'] },
        { module: 6, title: 'Transição Energética e Clima', topics: ['TCFD e divulgações climáticas', 'Riscos físicos e de transição', 'Alinhamento Net Zero'] }
      ]
    },
    // ─── GOVERNANCE ──────────────────────────────────────────────────────────
    {
      id: 7, categoryId: 'governance', category: 'Governança',
      code: 'GOV-001',
      title: 'Governança Corporativa: Estruturas e Boas Práticas',
      subtitle: 'Conselhos de Administração e frameworks de governança eficazes',
      description: 'Conselhos de Administração, comités de auditoria, direitos dos acionistas e frameworks de governança para empresas e organizações públicas. Um curso de referência para membros do Conselho, Secretários de Sociedade e gestores sénior.',
      duration: '24h', level: 'Intermédio', modules: 8, enrolled: 276,
      cargaHoraria: '24 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'Governança Corporativa',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-indigo-100 text-indigo-700 dark:bg-indigo-900/40 dark:text-indigo-300',
      objectives: [
        'Compreender os modelos e estruturas de governança corporativa',
        'Conhecer os deveres e responsabilidades do Conselho',
        'Implementar práticas de transparência e accountability',
        'Gerir conflitos de interesse e partes relacionadas'
      ],
      outcomes: [
        'Capacidade de avaliar e melhorar a governança de uma organização',
        'Habilidade para estruturar e secretariar o Conselho de Administração',
        'Competência para gerir a relação com acionistas e investidores',
        'Domínio das melhores práticas internacionais de governança'
      ],
      curriculum: [
        { module: 1, title: 'Fundamentos de Governança', topics: ['Teoria da agência', 'Modelos monista e dualista', 'Governança em Angola'] },
        { module: 2, title: 'O Conselho de Administração', topics: ['Composição e independência', 'Deveres fiduciários', 'Avaliação do desempenho do Conselho'] },
        { module: 3, title: 'Comités de Suporte', topics: ['Comité de Auditoria', 'Comité de Remunerações', 'Comité de Nomeações'] },
        { module: 4, title: 'Transparência e Disclosure', topics: ['Relatório e Contas', 'Governo da Sociedade', 'Comunicação com stakeholders'] },
        { module: 5, title: 'Direitos dos Acionistas', topics: ['AG e votação', 'Acordos parassociais', 'Proteção de minoritários'] },
        { module: 6, title: 'Gestão de Conflitos de Interesse', topics: ['Identificação e divulgação', 'Partes relacionadas', 'Procedimentos de aprovação'] },
        { module: 7, title: 'Governança nas Empresas Públicas', topics: ['Especificidades do setor público', 'Tutela acionista', 'Boas práticas da OCDE'] },
        { module: 8, title: 'Tendências e Inovação', topics: ['ESG e governança', 'Digitalização do Conselho', 'Futuro da governança corporativa'] }
      ]
    },
    {
      id: 8, categoryId: 'governance', category: 'Governança',
      code: 'GOV-002',
      title: 'Governança de TI e Cibersegurança',
      subtitle: 'COBIT, ITIL e proteção de ativos digitais organizacionais',
      description: 'Frameworks de IT Governance (COBIT, ITIL), gestão de riscos tecnológicos e políticas de segurança da informação para gestores de TI, CIO e membros do Conselho com responsabilidade digital.',
      duration: '20h', level: 'Avançado', modules: 6, enrolled: 198,
      cargaHoraria: '20 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'Governança Corporativa',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-indigo-100 text-indigo-700 dark:bg-indigo-900/40 dark:text-indigo-300',
      objectives: [
        'Implementar frameworks de IT Governance',
        'Gerir riscos tecnológicos e de cibersegurança',
        'Desenvolver políticas de segurança da informação',
        'Garantir a conformidade com regulações de dados'
      ],
      outcomes: [
        'Domínio dos frameworks COBIT e ITIL',
        'Capacidade de conduzir avaliações de maturidade de TI',
        'Habilidade para gerir incidentes de cibersegurança',
        'Competência para reportar riscos de TI ao Conselho'
      ],
      curriculum: [
        { module: 1, title: 'Governança de TI: Conceitos', topics: ['TI como ativo estratégico', 'Alinhamento negócio-TI', 'Partes interessadas em TI'] },
        { module: 2, title: 'COBIT 2019', topics: ['Princípios do COBIT', 'Objetivos de governança e gestão', 'Avaliação de maturidade'] },
        { module: 3, title: 'ITIL 4 Fundamentos', topics: ['Service Value System', 'Gestão de serviços de TI', 'Melhoria contínua'] },
        { module: 4, title: 'Cibersegurança: Framework NIST', topics: ['Identificar, Proteger, Detetar', 'Responder e Recuperar', 'Implementação prática'] },
        { module: 5, title: 'Gestão de Riscos de TI', topics: ['Metodologia de risco de TI', 'Controlos técnicos e administrativos', 'Continuidade de negócio e DR'] },
        { module: 6, title: 'Proteção de Dados e RGPD', topics: ['Requisitos legais', 'DPO e responsabilidades', 'Segurança de dados pessoais'] }
      ]
    },
    // ─── RISKS ───────────────────────────────────────────────────────────────
    {
      id: 9, categoryId: 'risks', category: 'Riscos',
      code: 'RISK-001',
      title: 'Gestão de Riscos Empresariais (ERM)',
      subtitle: 'COSO ERM e ISO 31000 para organizações de qualquer dimensão',
      description: 'Metodologias COSO e ISO 31000 para identificação, avaliação e tratamento de riscos corporativos em ambientes complexos. Prático e orientado para a realidade das organizações africanas.',
      duration: '24h', level: 'Intermédio', modules: 8, enrolled: 312,
      cargaHoraria: '24 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'Gestão de Riscos',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-orange-100 text-orange-700 dark:bg-orange-900/40 dark:text-orange-300',
      objectives: [
        'Implementar um sistema de gestão de riscos empresariais',
        'Aplicar os frameworks COSO ERM e ISO 31000',
        'Construir um mapa de calor de riscos organizacionais',
        'Integrar a gestão de riscos no processo de decisão estratégica'
      ],
      outcomes: [
        'Capacidade de liderar o processo de gestão de riscos',
        'Habilidade para elaborar e manter um registo de riscos',
        'Competência para comunicar riscos ao Conselho e Comité de Auditoria',
        'Domínio das ferramentas de avaliação qualitativa e quantitativa'
      ],
      curriculum: [
        { module: 1, title: 'Fundamentos de Risco', topics: ['Conceito e categorias de risco', 'Apetite e tolerância ao risco', 'Cultura de risco'] },
        { module: 2, title: 'Framework COSO ERM 2017', topics: ['Os cinco componentes', 'Princípios do COSO', 'Aplicação prática'] },
        { module: 3, title: 'ISO 31000:2018', topics: ['Princípios e framework', 'Processo de gestão de riscos', 'Integração organizacional'] },
        { module: 4, title: 'Identificação de Riscos', topics: ['Técnicas de identificação', 'Workshops e entrevistas', 'Registo de riscos'] },
        { module: 5, title: 'Avaliação e Análise', topics: ['Análise qualitativa', 'Análise quantitativa', 'Mapa de calor'] },
        { module: 6, title: 'Tratamento de Riscos', topics: ['Estratégias de resposta', 'Planos de ação', 'Monitorização e revisão'] },
        { module: 7, title: 'Riscos Emergentes', topics: ['Riscos climáticos', 'Riscos tecnológicos', 'Riscos geopolíticos em África'] },
        { module: 8, title: 'Reporte e Comunicação', topics: ['Dashboard de riscos', 'Relatórios para o Conselho', 'KRIs e alertas'] }
      ]
    },
    {
      id: 10, categoryId: 'risks', category: 'Riscos',
      code: 'RISK-002',
      title: 'Auditoria Interna e Controlo Interno',
      subtitle: 'Normas IIA e auditoria baseada em riscos',
      description: 'Normas IIA, metodologias de auditoria baseada em riscos e construção de programas de controlo interno eficazes. Para auditores internos, controladores e gestores de risco.',
      duration: '20h', level: 'Avançado', modules: 7, enrolled: 243,
      cargaHoraria: '20 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'Gestão de Riscos',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-orange-100 text-orange-700 dark:bg-orange-900/40 dark:text-orange-300',
      objectives: [
        'Aplicar as normas internacionais de auditoria interna (IIA)',
        'Planear e executar trabalhos de auditoria baseada em riscos',
        'Avaliar a eficácia do controlo interno',
        'Comunicar resultados de auditoria à gestão e ao Comité de Auditoria'
      ],
      outcomes: [
        'Capacidade de liderar a função de auditoria interna',
        'Habilidade para elaborar planos de auditoria baseados em riscos',
        'Competência para conduzir entrevistas e análises de controlo',
        'Preparação para a certificação CIA (Certified Internal Auditor)'
      ],
      curriculum: [
        { module: 1, title: 'Auditoria Interna: Papel e Missão', topics: ['Definição e evolução', 'Independência e objetividade', 'Estatuto da auditoria interna'] },
        { module: 2, title: 'Normas IIA (IPPF)', topics: ['Normas de atributo', 'Normas de desempenho', 'Código de ética do IIA'] },
        { module: 3, title: 'Planeamento da Auditoria', topics: ['Universe de auditoria', 'Plano de auditoria anual', 'Ordem de auditoria'] },
        { module: 4, title: 'Execução do Trabalho', topics: ['Programas de auditoria', 'Técnicas de teste', 'Documentação de trabalho'] },
        { module: 5, title: 'Controlo Interno (COSO IC)', topics: ['Cinco componentes', 'Avaliação de design e eficácia', 'Deficiências e fraquezas'] },
        { module: 6, title: 'Reporte de Auditoria', topics: ['Estrutura do relatório', 'Classificação de achados', 'Acompanhamento de recomendações'] },
        { module: 7, title: 'Auditoria de Conformidade e TI', topics: ['Auditoria de compliance', 'Auditoria de sistemas de informação', 'Data analytics em auditoria'] }
      ]
    },
    // ─── FINANCE ─────────────────────────────────────────────────────────────
    {
      id: 11, categoryId: 'finance', category: 'Finanças',
      code: 'FIN-001',
      title: 'Análise Financeira e Avaliação de Empresas',
      subtitle: 'Valuation, análise de demonstrações e tomada de decisão baseada em dados',
      description: 'Técnicas de valuation, análise de demonstrações financeiras, indicadores de performance e tomada de decisão baseada em dados. Essencial para analistas, CFO e gestores que precisam dominar os números.',
      duration: '20h', level: 'Intermédio', modules: 7, enrolled: 387,
      cargaHoraria: '20 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'Finanças Corporativas',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-blue-100 text-blue-700 dark:bg-blue-900/40 dark:text-blue-300',
      objectives: [
        'Analisar demonstrações financeiras com rigor analítico',
        'Calcular e interpretar indicadores financeiros chave',
        'Aplicar metodologias de avaliação de empresas',
        'Criar modelos financeiros em Excel para suporte à decisão'
      ],
      outcomes: [
        'Capacidade de conduzir análises financeiras completas',
        'Habilidade para construir modelos de DCF e comparáveis',
        'Competência para apresentar análises à gestão e investidores',
        'Domínio dos principais KPIs financeiros e operacionais'
      ],
      curriculum: [
        { module: 1, title: 'Demonstrações Financeiras', topics: ['Balanço, DRE e cash flow', 'Reconciliação e articulação', 'Ajustamentos analíticos'] },
        { module: 2, title: 'Análise de Rácios', topics: ['Liquidez e solvência', 'Rentabilidade e eficiência', 'Comparação setorial'] },
        { module: 3, title: 'Análise de Cash Flow', topics: ['Free cash flow', 'Working capital', 'Ciclo de caixa'] },
        { module: 4, title: 'Valuation: DCF', topics: ['Projeções financeiras', 'WACC e custo de capital', 'Terminal value'] },
        { module: 5, title: 'Valuation: Múltiplos', topics: ['EV/EBITDA, P/E, P/B', 'Comparáveis de mercado', 'Transações precedentes'] },
        { module: 6, title: 'Modelação Financeira', topics: ['Estrutura do modelo', 'Análise de sensibilidade', 'Cenários e stress testing'] },
        { module: 7, title: 'Apresentação e Decisão', topics: ['Relatórios de análise', 'Pitch financeiro', 'Due diligence financeira'] }
      ]
    },
    {
      id: 12, categoryId: 'finance', category: 'Finanças',
      code: 'FIN-002',
      title: 'Gestão Financeira para Gestores Não Financeiros',
      subtitle: 'Domine os números sem ser financeiro',
      description: 'Fundamentos de contabilidade, cash flow, orçamentação e leitura de relatórios financeiros para líderes de negócio que precisam tomar decisões informadas com base em dados financeiros.',
      duration: '16h', level: 'Iniciante', modules: 5, enrolled: 521,
      cargaHoraria: '16 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'Finanças Corporativas',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-blue-100 text-blue-700 dark:bg-blue-900/40 dark:text-blue-300',
      objectives: [
        'Compreender os fundamentos da contabilidade empresarial',
        'Ler e interpretar demonstrações financeiras',
        'Gerir orçamentos e controlar desvios',
        'Tomar melhores decisões com base em dados financeiros'
      ],
      outcomes: [
        'Capacidade de interpretar o balanço e a DRE da sua empresa',
        'Habilidade para gerir o orçamento do seu departamento',
        'Competência para dialogar com o CFO e auditores',
        'Confiança na tomada de decisões de investimento e custo'
      ],
      curriculum: [
        { module: 1, title: 'Contabilidade Sem Mistério', topics: ['Débito, crédito e lançamentos', 'O ciclo contabilístico', 'Demonstrações financeiras'] },
        { module: 2, title: 'Leitura do Balanço e DRE', topics: ['Ativos, passivos e capital próprio', 'Proveitos, custos e resultado', 'Indicadores chave'] },
        { module: 3, title: 'Cash Flow: O Oxigénio do Negócio', topics: ['Cash flow operacional', 'Working capital', 'Gestão de tesouraria'] },
        { module: 4, title: 'Orçamentação e Controlo', topics: ['Elaboração do orçamento', 'Análise de desvios', 'Forecast e revisões'] },
        { module: 5, title: 'Decisões de Investimento', topics: ['ROI e payback', 'VPL e TIR', 'Análise custo-benefício'] }
      ]
    },
    // ─── LEADERSHIP ──────────────────────────────────────────────────────────
    {
      id: 13, categoryId: 'leadership', category: 'Liderança',
      code: 'LID-001',
      title: 'Liderança Executiva e Gestão de Equipas',
      subtitle: 'Transforme o seu perfil num líder de alto impacto',
      description: 'Desenvolva competências de liderança transformacional, gestão de conflitos, motivação e cultura organizacional de alta performance. Para gestores e líderes que querem maximizar o potencial das suas equipas.',
      duration: '20h', level: 'Intermédio', modules: 7, enrolled: 634,
      cargaHoraria: '20 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'Liderança & Gestão',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-rose-100 text-rose-700 dark:bg-rose-900/40 dark:text-rose-300',
      objectives: [
        'Aplicar diferentes estilos de liderança de acordo com o contexto',
        'Construir equipas de alta performance e gerir conflitos',
        'Desenvolver e reter talento nas organizações',
        'Criar culturas organizacionais de excelência e inovação'
      ],
      outcomes: [
        'Capacidade de liderar processos de mudança organizacional',
        'Habilidade para construir e gerir equipas diversas e inclusivas',
        'Competência para desenvolver planos de desenvolvimento de talento',
        'Domínio das ferramentas de feedback e avaliação de desempenho'
      ],
      curriculum: [
        { module: 1, title: 'Fundamentos de Liderança', topics: ['Teorias e modelos de liderança', 'Liderança situacional', 'Autoconhecimento do líder'] },
        { module: 2, title: 'Liderança Transformacional', topics: ["Os quatro I's", 'Visão e inspiração', 'Estimulação intelectual'] },
        { module: 3, title: 'Gestão e Motivação de Equipas', topics: ['Modelos de motivação', 'Delegação e empowerment', 'Feedback de desenvolvimento'] },
        { module: 4, title: 'Gestão de Conflitos', topics: ['Tipos e causas de conflito', 'Estilos de gestão de conflito', 'Negociação e mediação'] },
        { module: 5, title: 'Desenvolvimento de Talento', topics: ['Planos de desenvolvimento individual', 'Mentoria e coaching', 'Avaliação de desempenho'] },
        { module: 6, title: 'Cultura e Clima Organizacional', topics: ['Elementos da cultura', 'Liderança da mudança cultural', 'Medição do clima'] },
        { module: 7, title: 'Comunicação Executiva', topics: ['Comunicação de alto impacto', 'Storytelling para líderes', 'Apresentações executivas'] }
      ]
    },
    {
      id: 14, categoryId: 'leadership', category: 'Liderança',
      code: 'LID-002',
      title: 'Pensamento Estratégico e Tomada de Decisão',
      subtitle: 'Ferramentas de análise para líderes em ambientes de incerteza',
      description: 'Ferramentas de análise estratégica, planeamento de cenários e frameworks de decisão para líderes em ambientes de incerteza e volatilidade como o contexto angolano e africano.',
      duration: '16h', level: 'Avançado', modules: 6, enrolled: 298,
      cargaHoraria: '16 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'Liderança & Gestão',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-rose-100 text-rose-700 dark:bg-rose-900/40 dark:text-rose-300',
      objectives: [
        'Aplicar ferramentas de análise estratégica nos negócios',
        'Desenvolver capacidade de planeamento em cenários complexos',
        'Tomar decisões mais robustas com informação incompleta',
        'Antecipar tendências e oportunidades de mercado'
      ],
      outcomes: [
        'Domínio das ferramentas PESTEL, SWOT, Porter e Canvas',
        'Capacidade de conduzir processos de planeamento estratégico',
        'Habilidade para construir e avaliar cenários de negócio',
        'Competência para liderar comités de estratégia'
      ],
      curriculum: [
        { module: 1, title: 'Análise do Ambiente Externo', topics: ['PESTEL e mega-tendências', 'Análise de Porter (5 Forças)', 'Inteligência competitiva'] },
        { module: 2, title: 'Análise Interna', topics: ['SWOT e VRIO', 'Cadeia de valor', 'Benchmarking estratégico'] },
        { module: 3, title: 'Formulação Estratégica', topics: ['Business Model Canvas', 'Blue Ocean Strategy', 'OKR e execução'] },
        { module: 4, title: 'Planeamento de Cenários', topics: ['Metodologia de cenários', 'Drivers de incerteza', 'Aplicação em contexto africano'] },
        { module: 5, title: 'Tomada de Decisão', topics: ['Bias cognitivos', 'Frameworks de decisão', 'Decisão sob incerteza'] },
        { module: 6, title: 'Execução e Monitorização', topics: ['BSC e KPIs estratégicos', 'Revisões estratégicas', 'Agilidade e adaptação'] }
      ]
    },
    {
      id: 15, categoryId: 'leadership', category: 'Liderança',
      code: 'LID-003',
      title: 'Ética nos Negócios e Integridade Profissional',
      subtitle: 'Liderança pelo exemplo numa cultura de integridade',
      description: 'Princípios de ética empresarial, dilemas morais, cultura de integridade e liderança pelo exemplo em organizações modernas. Para todos os profissionais que querem construir carreiras e organizações duradouras.',
      duration: '12h', level: 'Iniciante', modules: 5, enrolled: 445,
      cargaHoraria: '12 horas',
      modalidade: 'Online — Autoestudo',
      agenda: 'Acesso imediato após inscrição · Sem datas fixas · Ritmo próprio',
      area: 'Liderança & Gestão',
      gradient: 'from-gpmo-dark to-gpmo-night',
      badgeClass: 'bg-rose-100 text-rose-700 dark:bg-rose-900/40 dark:text-rose-300',
      objectives: [
        'Compreender os fundamentos da ética aplicada aos negócios',
        'Identificar e resolver dilemas éticos no ambiente profissional',
        'Construir e manter uma reputação profissional íntegra',
        'Promover culturas de integridade nas organizações'
      ],
      outcomes: [
        'Capacidade de análise e resolução de dilemas éticos',
        'Habilidade para comunicar expectativas éticas às equipas',
        'Competência para promover uma cultura de integridade',
        'Domínio dos códigos de conduta e ética profissional'
      ],
      curriculum: [
        { module: 1, title: 'Ética: Fundamentos Filosóficos', topics: ['Principais teorias éticas', 'Ética vs. Moral', 'Aplicação no contexto empresarial'] },
        { module: 2, title: 'Dilemas Éticos nos Negócios', topics: ['Tipologia de dilemas', 'Método de análise', 'Casos reais de Angola e África'] },
        { module: 3, title: 'Código de Ética e Conduta', topics: ['Elaboração e implementação', 'Canal de comunicação ética', 'Formação e sensibilização'] },
        { module: 4, title: 'Cultura de Integridade', topics: ['Tone at the top', 'Consequências e incentivos', 'Medição da cultura ética'] },
        { module: 5, title: 'Reputação e Marca Pessoal', topics: ['Construção da reputação profissional', 'Redes sociais e ética digital', 'Recuperação de reputação'] }
      ]
    }
  ]

  const categories = [
    { id: 'all', label: 'Todos os Cursos' },
    { id: 'compliance', label: 'Compliance' },
    { id: 'esg', label: 'ESG & Sustentabilidade' },
    { id: 'governance', label: 'Governança' },
    { id: 'risks', label: 'Riscos' },
    { id: 'finance', label: 'Finanças' },
    { id: 'leadership', label: 'Liderança' },
  ]

  const getCourseById = (id) => courses.find(c => c.id === Number(id))

  return { courses, categories, getCourseById }
}
