package com.example.portal.config.seed;

import com.example.portal.certification.Certification;
import com.example.portal.certification.CertificationDomain;
import com.example.portal.certification.CertificationLevel;
import com.example.portal.certification.repository.CertificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Seeder para popular o banco de dados com certificações de exemplo
 */
@Configuration
@RequiredArgsConstructor
@Slf4j
public class CertificationSeeder {

    private final CertificationRepository certificationRepository;

    @Bean
    @Order(1)
    @Profile({"dev"})
    public CommandLineRunner seedCertifications() {
        return args -> {
            log.info("Iniciando seed de certificações...");

            if (certificationRepository.count() == 0) {
                List<Certification> certifications = createCertifications();
                certificationRepository.saveAll(certifications);
                log.info("Seed de certificações concluído. {} certificações criadas.", certifications.size());
            } else {
                log.info("Seed de certificações ignorado. Banco já possui certificações.");
            }
        };
    }

    private List<Certification> createCertifications() {
        return Arrays.asList(
            // CI-PMO: Certified Integration PMO
            Certification.builder()
                .code("CI-PMO")
                .title("Certified Integration PMO")
                .shortDescription("Certificação em integração de PMO com outras áreas organizacionais")
                .description("A certificação CI-PMO valida a capacidade do profissional em integrar o PMO (Project Management Office) com outras áreas organizacionais, otimizando fluxos de trabalho e garantindo alinhamento estratégico. Ideal para profissionais que desejam atuar na interface entre o PMO e demais setores da organização.")
                .prerequisites("Conhecimento básico em gestão de projetos e estruturas organizacionais. Experiência recomendada de pelo menos 2 anos em ambientes de PMO.")
                .level(CertificationLevel.INTERMEDIATE)
                .validityYears(3)
                .passingScore(new BigDecimal("75.0"))
                .domains(createCIPMODomains())
                .examOnlyPrice(new BigDecimal("450.00"))
                .examWithTrainingPrice(new BigDecimal("1200.00"))
                .launchDate(LocalDate.now().minusMonths(6))
                .active(true)
                .featured(true)
                .publiclyVisible(true)
                .build(),
                
            // QP-PMO: Quality Process PMO
            Certification.builder()
                .code("QP-PMO")
                .title("Quality Process PMO")
                .shortDescription("Certificação em processos de qualidade para PMOs")
                .description("A certificação QP-PMO valida o conhecimento do profissional em implementar, gerenciar e melhorar processos de qualidade dentro do PMO. Aborda metodologias de qualidade, métricas, auditoria de processos e melhoria contínua aplicadas ao contexto de gestão de projetos e PMOs.")
                .prerequisites("Conhecimento em gestão de projetos e qualidade. Experiência recomendada de pelo menos 3 anos em PMO ou funções relacionadas à qualidade.")
                .level(CertificationLevel.ADVANCED)
                .validityYears(3)
                .passingScore(new BigDecimal("70.0"))
                .domains(createQPPMODomains())
                .examOnlyPrice(new BigDecimal("580.00"))
                .examWithTrainingPrice(new BigDecimal("1450.00"))
                .launchDate(LocalDate.now().minusMonths(8))
                .active(true)
                .featured(false)
                .publiclyVisible(true)
                .build(),
                
            // EP-PMO: Enterprise PMO
            Certification.builder()
                .code("EP-PMO")
                .title("Enterprise PMO Professional")
                .shortDescription("Certificação para profissionais de PMO empresarial de alto nível")
                .description("A certificação EP-PMO atesta a capacidade do profissional em gerenciar PMOs corporativos em nível estratégico. Abrange governança de portfólio, alinhamento estratégico, gestão de valor e implementação de PMOs em nível executivo.")
                .prerequisites("Sólida experiência em gestão de projetos e PMO. Experiência mínima recomendada de 5 anos em funções de liderança de PMO.")
                .level(CertificationLevel.EXPERT)
                .validityYears(4)
                .passingScore(new BigDecimal("75.0"))
                .domains(createEPPMODomains())
                .examOnlyPrice(new BigDecimal("780.00"))
                .examWithTrainingPrice(new BigDecimal("2100.00"))
                .launchDate(LocalDate.now().minusMonths(12))
                .active(true)
                .featured(true)
                .publiclyVisible(true)
                .build(),
                
            // CPMO-A: Certified PMO Analyst
            Certification.builder()
                .code("CPMO-A")
                .title("Certified PMO Analyst")
                .shortDescription("Certificação para analistas de PMO")
                .description("A certificação CPMO-A valida as competências necessárias para atuar como analista em um PMO. Aborda coleta e análise de dados, geração de relatórios, suporte à gestão de projetos e implementação de processos e ferramentas de PMO em nível operacional.")
                .prerequisites("Conhecimento básico em gestão de projetos. Não é necessária experiência prévia em PMO.")
                .level(CertificationLevel.BASIC)
                .validityYears(3)
                .passingScore(new BigDecimal("65.0"))
                .domains(createCPMOADomains())
                .examOnlyPrice(new BigDecimal("300.00"))
                .examWithTrainingPrice(new BigDecimal("850.00"))
                .launchDate(LocalDate.now().minusMonths(10))
                .active(true)
                .featured(false)
                .publiclyVisible(true)
                .build(),
                
            // CR-PMO: Change and Risk PMO
            Certification.builder()
                .code("CR-PMO")
                .title("Change and Risk Management PMO")
                .shortDescription("Especialização em gestão de mudanças e riscos para PMOs")
                .description("A certificação CR-PMO atesta o conhecimento especializado em gerenciamento de riscos e condução de processos de mudança em contexto de PMO. Aborda identificação e mitigação de riscos, gestão de stakeholders, estratégias de comunicação e implementação de mudanças organizacionais.")
                .prerequisites("Experiência em PMO ou gestão de projetos. Recomendado pelo menos 2 anos de experiência prática.")
                .level(CertificationLevel.INTERMEDIATE)
                .validityYears(3)
                .passingScore(new BigDecimal("70.0"))
                .domains(createCRPMODomains())
                .examOnlyPrice(new BigDecimal("480.00"))
                .examWithTrainingPrice(new BigDecimal("1250.00"))
                .launchDate(LocalDate.now().minusMonths(5))
                .active(true)
                .featured(false)
                .publiclyVisible(true)
                .build(),
                
            // PS-PMO: Portfolio and Strategy PMO
            Certification.builder()
                .code("PS-PMO")
                .title("Portfolio and Strategic PMO")
                .shortDescription("Certificação em gestão de portfólio e alinhamento estratégico")
                .description("A certificação PS-PMO valida a capacidade do profissional em implementar e gerenciar processos de gestão de portfólio e alinhar o PMO à estratégia organizacional. Aborda priorização de projetos, balanceamento de portfólio, gestão de benefícios e métricas estratégicas.")
                .prerequisites("Experiência sólida em gestão de projetos e conhecimento em gestão estratégica. Recomendado 4 anos de experiência em ambientes de projeto.")
                .level(CertificationLevel.ADVANCED)
                .validityYears(3)
                .passingScore(new BigDecimal("75.0"))
                .domains(createPSPMODomains())
                .examOnlyPrice(new BigDecimal("600.00"))
                .examWithTrainingPrice(new BigDecimal("1580.00"))
                .launchDate(LocalDate.now().minusMonths(9))
                .active(true)
                .featured(true)
                .publiclyVisible(true)
                .build(),
                
            // AI-PMO: AI-Powered PMO
            Certification.builder()
                .code("AI-PMO")
                .title("AI-Powered PMO Specialist")
                .shortDescription("Especialização em implementação de IA em PMOs")
                .description("A certificação AI-PMO atesta a competência em implementar, gerenciar e otimizar soluções de Inteligência Artificial em PMOs. Aborda análise preditiva, automação de processos, IA na análise de dados de projeto e transformação digital do PMO.")
                .prerequisites("Conhecimento em gestão de projetos e fundamentos de tecnologia. Experiência com ferramentas digitais de PMO é recomendada.")
                .level(CertificationLevel.ADVANCED)
                .validityYears(2) // Validade menor devido à rápida evolução da tecnologia
                .passingScore(new BigDecimal("70.0"))
                .domains(createAIPMODomains())
                .examOnlyPrice(new BigDecimal("650.00"))
                .examWithTrainingPrice(new BigDecimal("1700.00"))
                .launchDate(LocalDate.now().minusMonths(3))
                .active(true)
                .featured(true)
                .publiclyVisible(true)
                .build()
        );
    }

    // Domínios para cada certificação
    private Set<CertificationDomain> createCIPMODomains() {
        return new HashSet<>(Arrays.asList(
            new CertificationDomain("Alinhamento Organizacional", 25.0, "Integração do PMO com áreas funcionais e operacionais"),
            new CertificationDomain("Fluxos de Informação", 20.0, "Otimização de fluxos de informação entre PMO e stakeholders"),
            new CertificationDomain("Governance Integrada", 25.0, "Estruturas de governança que integram PMO a outros processos organizacionais"),
            new CertificationDomain("Gestão de Stakeholders", 15.0, "Gestão de relacionamentos com stakeholders internos e externos"),
            new CertificationDomain("Métricas Integradas", 15.0, "Desenvolvimento de métricas que integram objetivos do PMO e organizacionais")
        ));
    }

    private Set<CertificationDomain> createQPPMODomains() {
        return new HashSet<>(Arrays.asList(
            new CertificationDomain("Sistemas de Qualidade", 20.0, "Implementação de sistemas de gestão da qualidade no PMO"),
            new CertificationDomain("Auditoria de Processos", 20.0, "Métodos e técnicas para auditoria de processos do PMO"),
            new CertificationDomain("Melhoria Contínua", 25.0, "Abordagens para melhoria contínua de processos em PMOs"),
            new CertificationDomain("Métricas de Qualidade", 20.0, "Desenvolvimento e análise de métricas de qualidade"),
            new CertificationDomain("Compliance", 15.0, "Garantia de conformidade com padrões e regulamentações")
        ));
    }

    private Set<CertificationDomain> createEPPMODomains() {
        return new HashSet<>(Arrays.asList(
            new CertificationDomain("Estratégia Organizacional", 25.0, "Alinhamento do PMO com estratégias corporativas"),
            new CertificationDomain("Governança Corporativa", 20.0, "Implementação de estruturas de governança em nível executivo"),
            new CertificationDomain("Gestão de Valor", 20.0, "Criação e mensuração de valor pelo PMO"),
            new CertificationDomain("Liderança Executiva", 15.0, "Habilidades de liderança em nível executivo"),
            new CertificationDomain("Transformação Organizacional", 20.0, "Condução de mudanças organizacionais através do PMO")
        ));
    }

    private Set<CertificationDomain> createCPMOADomains() {
        return new HashSet<>(Arrays.asList(
            new CertificationDomain("Coleta e Análise de Dados", 25.0, "Técnicas de coleta e análise de dados de projetos"),
            new CertificationDomain("Ferramentas de PMO", 20.0, "Utilização de ferramentas e software para PMOs"),
            new CertificationDomain("Relatórios e Documentação", 20.0, "Elaboração de relatórios e documentação de projetos"),
            new CertificationDomain("Suporte a Projetos", 20.0, "Métodos de suporte às equipes de projetos"),
            new CertificationDomain("Processos de PMO", 15.0, "Implementação e manutenção de processos básicos de PMO")
        ));
    }

    private Set<CertificationDomain> createCRPMODomains() {
        return new HashSet<>(Arrays.asList(
            new CertificationDomain("Gestão de Riscos", 30.0, "Identificação, análise e resposta a riscos em projetos e portfólios"),
            new CertificationDomain("Gestão de Mudanças", 30.0, "Processos e técnicas para gerenciar mudanças organizacionais"),
            new CertificationDomain("Comunicação", 15.0, "Estratégias de comunicação em cenários de mudança e risco"),
            new CertificationDomain("Resistência e Engajamento", 15.0, "Lidar com resistência e promover engajamento nas mudanças"),
            new CertificationDomain("Planejamento de Contingência", 10.0, "Desenvolvimento de planos de contingência e resposta")
        ));
    }

    private Set<CertificationDomain> createPSPMODomains() {
        return new HashSet<>(Arrays.asList(
            new CertificationDomain("Gestão de Portfólio", 25.0, "Técnicas e metodologias de gestão de portfólio de projetos"),
            new CertificationDomain("Alinhamento Estratégico", 25.0, "Alinhamento de projetos e portfólios à estratégia organizacional"),
            new CertificationDomain("Priorização e Seleção", 20.0, "Métodos de priorização e seleção de projetos"),
            new CertificationDomain("Gestão de Benefícios", 15.0, "Identificação, planejamento e realização de benefícios"),
            new CertificationDomain("Governança de Portfólio", 15.0, "Estruturas de governança para gestão de portfólios")
        ));
    }

    private Set<CertificationDomain> createAIPMODomains() {
        return new HashSet<>(Arrays.asList(
            new CertificationDomain("Fundamentos de IA", 20.0, "Conceitos básicos de IA aplicáveis ao contexto de PMO"),
            new CertificationDomain("Análise Preditiva", 25.0, "Uso de modelos preditivos na gestão de projetos"),
            new CertificationDomain("Automação de Processos", 20.0, "Automação de processos de PMO usando IA"),
            new CertificationDomain("Dashboards Inteligentes", 15.0, "Desenvolvimento de dashboards e visualizações avançadas"),
            new CertificationDomain("Transformação Digital do PMO", 20.0, "Estratégias para transformação digital completa do PMO")
        ));
    }
}