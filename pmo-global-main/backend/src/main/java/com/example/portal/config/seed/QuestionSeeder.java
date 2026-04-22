package com.example.portal.config.seed;

import com.example.portal.certification.Certification;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.question.Question;
import com.example.portal.question.QuestionDifficulty;
import com.example.portal.question.QuestionOption;
import com.example.portal.question.QuestionType;
import com.example.portal.question.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Seeder para popular o banco com questões de exemplo ligadas às certificações existentes
 */
@Configuration
@RequiredArgsConstructor
@Slf4j
public class QuestionSeeder {

    private final QuestionRepository questionRepository;
    private final CertificationRepository certificationRepository;

    @Bean
    @Order(2)
    @Profile({"dev"})
    public CommandLineRunner seedQuestions() {
        return args -> {
            log.info("Iniciando seed de questões...");

            if (questionRepository.count() > 0) {
                log.info("Seed de questões ignorado. Banco já possui questões.");
                return;
            }

            Map<String, Certification> certifications = loadCertifications();
            List<Question> questions = new ArrayList<>();

            questions.addAll(createCiPmoQuestions(certifications.get("3cfc1291-1705-48bb-ac01-89d03b3ce57c")));
            questions.addAll(createQpPmoQuestions(certifications.get("f0ea46fd-29cd-400d-bf1f-5636ae97c227")));
            questions.addAll(createEpPmoQuestions(certifications.get("c148353b-145a-4d1b-a48a-608e5501a699")));
            questions.addAll(createCpmoAQuestions(certifications.get("21ee3e9b-1eb4-4047-a36f-ebe82139d35e")));
            questions.addAll(createCrPmoQuestions(certifications.get("36ba4c95-9fb5-4e0d-8494-48c85973da8f")));
            questions.addAll(createPsPmoQuestions(certifications.get("ebaa346f-9a56-4bf4-9665-1542696a1cf8")));
            questions.addAll(createAiPmoQuestions(certifications.get("4b5649ab-8d8a-4c66-b940-ef4be6baf3b3")));

            // Adiciona questões genéricas extras para aumentar o banco de dados para testes
            // Estas questões são propositadamente genéricas mas seguem o formato correto
            for (String certId : certifications.keySet()) {
                Certification cert = certifications.get(certId);
                if (cert != null) {
                    // Adiciona 15 questões extras por certificação
                    questions.addAll(AdditionalQuestionsHelper.generateAdditionalQuestions(cert, 15));
                }
            }

            questions.removeAll(Collections.singleton(null));

            if (questions.isEmpty()) {
                log.warn("Nenhuma questão criada porque as certificações necessárias não foram encontradas.");
                return;
            }

            questionRepository.saveAll(questions);
            log.info("Seed de questões concluído. {} questões criadas.", questions.size());
        };
    }

    /**
     * Carrega as certificações necessárias a partir dos identificadores conhecidos.
     */
    private Map<String, Certification> loadCertifications() {
        Map<String, Certification> map = new HashMap<>();
        List<String> certificationIds = List.of(
            "3cfc1291-1705-48bb-ac01-89d03b3ce57c",
            "f0ea46fd-29cd-400d-bf1f-5636ae97c227",
            "c148353b-145a-4d1b-a48a-608e5501a699",
            "21ee3e9b-1eb4-4047-a36f-ebe82139d35e",
            "36ba4c95-9fb5-4e0d-8494-48c85973da8f",
            "ebaa346f-9a56-4bf4-9665-1542696a1cf8",
            "4b5649ab-8d8a-4c66-b940-ef4be6baf3b3"
        );

        for (String id : certificationIds) {
            Optional<Certification> certificationOpt = certificationRepository.findById(id);
            certificationOpt.ifPresentOrElse(
                certification -> map.put(id, certification),
                () -> log.warn("Certificação com ID {} não encontrada para o seed de questões", id)
            );
        }
        return map;
    }

    private List<Question> createCiPmoQuestions(Certification certification) {
        if (certification == null) {
            return Collections.emptyList();
        }

        List<Question> items = new ArrayList<>();

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which action most effectively aligns the PMO with human resources when launching an enterprise resource planning rollout?",
            "Scheduling recurring alignment forums keeps shared objectives visible and allows both teams to course-correct quickly.",
            Set.of("alignment", "integration", "hr"),
            new OptionSeed("Create separate steering committees for PMO and HR", false, "Parallel steering committees reinforce silos."),
            new OptionSeed("Schedule bi-weekly joint alignment forums led by HR and PMO leads", true, "Regular forums sustain shared accountability."),
            new OptionSeed("Delegate integration checkpoints only to HR business partners", false, "Delegation without co-ownership stalls integration."),
            new OptionSeed("Rely on email reports to surface alignment gaps", false, "Asynchronous updates are insufficient for complex integration."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.HARD,
            "Select the practices that strengthen bidirectional information flow between PMO analysts and finance controllers inside an integration program.",
            "Co-designing dashboards and defining response SLAs remove the frictions that usually block PMO-finance loops.",
            Set.of("information-flow", "finance", "dashboards"),
            new OptionSeed("Co-design a single portfolio health dashboard with shared metrics", true, "Shared dashboards eliminate metric disputes."),
            new OptionSeed("Route PMO change requests through procurement for additional validation", false, "Extra routing slows down information flow."),
            new OptionSeed("Define service-level agreements for turnaround of financial variance clarifications", true, "SLAs guarantee response timeliness."),
            new OptionSeed("Restrict access to variance data to finance-only channels", false, "Restricting access causes blind spots."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.EASY,
            "A unified governance board that includes PMO, legal, finance, and operations leaders reduces integration escalations caused by conflicting policies.",
            "Integrated governance compresses decision time by resolving policy conflicts in one forum.",
            Set.of("governance", "board", "integration"),
            new OptionSeed("True", true, null),
            new OptionSeed("False", false, null))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which stakeholder tactic best prevents integration fatigue among business unit sponsors during a multi-year transformation?",
            "Rotating showcases maintain sponsor attention without overwhelming any single group.",
            Set.of("stakeholders", "engagement", "integration"),
            new OptionSeed("Push monthly 40-page status decks to every sponsor", false, "Heavy decks increase fatigue."),
            new OptionSeed("Rotate focused showcases highlighting cross-unit wins", true, "Rotations keep energy and relevance high."),
            new OptionSeed("Limit sponsor touchpoints to quarterly finance reviews", false, "Quarterly touchpoints are too sparse for integration risk."),
            new OptionSeed("Delegate stakeholder engagement to the communications team only", false, "Delegation removes PMO credibility."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which metrics combination gives the clearest view of integration readiness for go-live decisions?",
            "Coupling cross-domain risk readiness with business adoption removes blind spots before go-live.",
            Set.of("metrics", "readiness", "integration"),
            new OptionSeed("Percentage of integration test cases executed", true, "Execution percentage shows technical readiness."),
            new OptionSeed("Number of unresolved cross-domain risks above threshold", true, "Risk counts highlight residual exposure."),
            new OptionSeed("Count of HR training sessions scheduled", false, "Scheduling alone does not indicate adoption."),
            new OptionSeed("Volume of PMO budget consumed", false, "Budget burn does not imply readiness."))
        );

        // Questões adicionais para aumentar o banco
        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "What characterizes a mature PMO?",
            "Mature PMOs demonstrate standardized processes, metrics-driven decisions, and continuous improvement.",
            Set.of("maturity", "pmo", "evolution"),
            new OptionSeed("Ad-hoc processes with minimal documentation", false, "Ad-hoc indicates low maturity."),
            new OptionSeed("Standardized processes with established metrics and continuous improvement", true, "Defines PMO maturity."),
            new OptionSeed("Focus only on project execution without governance", false, "Lacks governance dimension."),
            new OptionSeed("Complete automation with no human oversight", false, "Unrealistic and undesirable."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.EASY,
            "Portfolio management involves selecting and prioritizing projects that align with organizational strategy.",
            "Portfolio management ensures strategic alignment through project selection.",
            Set.of("portfolio", "strategy", "prioritization"),
            new OptionSeed("True", true, "Correct definition of portfolio management."),
            new OptionSeed("False", false, "Statement is accurate."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which activities support effective benefits realization?",
            "Benefits tracking, stakeholder engagement, and regular reviews ensure benefits are achieved.",
            Set.of("benefits", "realization", "value"),
            new OptionSeed("Defining clear benefit metrics at project initiation", true, "Metrics enable measurement."),
            new OptionSeed("Regular benefits tracking and reporting", true, "Tracking ensures visibility."),
            new OptionSeed("Engaging benefit owners throughout the project", true, "Owner engagement drives accountability."),
            new OptionSeed("Assuming benefits will automatically materialize", false, "Benefits require active management."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "How should a PMO demonstrate its value to the organization?",
            "Quantifiable metrics showing improved outcomes demonstrate PMO value.",
            Set.of("value", "metrics", "demonstration"),
            new OptionSeed("Through activity reports showing hours worked", false, "Activity doesn't demonstrate value."),
            new OptionSeed("By quantifying improvements in project success rates and strategic alignment", true, "Measurable outcomes show value."),
            new OptionSeed("By increasing the number of meetings held", false, "Meetings aren't a value indicator."),
            new OptionSeed("Through office size and team headcount", false, "Size doesn't equal value."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.EASY,
            "A PMO knowledge repository should capture lessons learned from both successful and failed projects.",
            "Learning from both successes and failures improves future project outcomes.",
            Set.of("knowledge", "lessons", "repository"),
            new OptionSeed("True", true, "Both successes and failures provide valuable lessons."),
            new OptionSeed("False", false, "Statement is correct."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "What is a critical success factor when implementing a new PMO?",
            "Executive sponsorship provides authority and resources needed for PMO success.",
            Set.of("change", "implementation", "sponsorship"),
            new OptionSeed("Hiring the largest possible team immediately", false, "Team size alone doesn't ensure success."),
            new OptionSeed("Securing strong executive sponsorship and support", true, "Sponsorship is critical for success."),
            new OptionSeed("Implementing all processes at once", false, "Phased implementation is more effective."),
            new OptionSeed("Avoiding stakeholder engagement", false, "Engagement is essential."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.EASY,
            "What types of tools commonly support PMO operations?",
            "PMOs use diverse tools for project management, reporting, collaboration, and analysis.",
            Set.of("tools", "technology", "pmo"),
            new OptionSeed("Project management software", true, "Core PMO tool category."),
            new OptionSeed("Reporting and dashboard tools", true, "Essential for visibility."),
            new OptionSeed("Collaboration platforms", true, "Enable team communication."),
            new OptionSeed("Gaming consoles", false, "Not relevant to PMO operations."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which KPI best measures PMO effectiveness in improving project outcomes?",
            "Project success rate directly measures PMO impact on outcomes.",
            Set.of("kpi", "performance", "measurement"),
            new OptionSeed("Number of status reports generated", false, "Reports are outputs, not outcomes."),
            new OptionSeed("Percentage of projects completed on time, budget, and scope", true, "Direct measure of project success."),
            new OptionSeed("Size of PMO budget", false, "Budget size doesn't indicate effectiveness."),
            new OptionSeed("Number of project managers trained", false, "Training is an activity, not an outcome."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.MEDIUM,
            "A PMO cannot effectively support agile methodologies due to their inherent differences.",
            "Modern PMOs successfully support both traditional and agile approaches through adaptive frameworks.",
            Set.of("agile", "methodology", "adaptation"),
            new OptionSeed("True", false, "PMOs can and should support agile."),
            new OptionSeed("False", true, "PMOs can effectively support agile methodologies."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "What makes stakeholder communication effective?",
            "Tailored, timely, and two-way communication engages stakeholders effectively.",
            Set.of("communication", "stakeholders", "engagement"),
            new OptionSeed("Tailoring messages to stakeholder interests and needs", true, "Tailoring increases relevance."),
            new OptionSeed("Providing timely and regular updates", true, "Timeliness maintains engagement."),
            new OptionSeed("Creating opportunities for stakeholder feedback", true, "Two-way communication builds trust."),
            new OptionSeed("Using technical jargon to demonstrate expertise", false, "Jargon creates barriers."))
        );

        return items;
    }

    private List<Question> createQpPmoQuestions(Certification certification) {
        if (certification == null) {
            return Collections.emptyList();
        }

        List<Question> items = new ArrayList<>();

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "What is the most effective first step to embed a quality management system inside a PMO that has never tracked process capability?",
            "Mapping core PMO processes with stakeholders reveals where capability baselines must start.",
            Set.of("quality", "process", "baseline"),
            new OptionSeed("Deploy a full ISO 9001 toolkit immediately", false, "Deploying the full toolkit without context causes resistance."),
            new OptionSeed("Run a stakeholder workshop to map and baseline critical PMO processes", true, "Workshops expose current capability gaps."),
            new OptionSeed("Implement automated workflow tools before process definition", false, "Automation without definition hardens bad processes."),
            new OptionSeed("Outsource the quality system to an external auditor", false, "Outsourcing removes internal ownership."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.HARD,
            "Which elements must be present in a PMO internal audit plan to satisfy quality governance?",
            "Sampling criteria plus corrective follow-up ensures audits drive improvement, not compliance theater.",
            Set.of("audit", "governance", "quality"),
            new OptionSeed("Defined sampling criteria per process family", true, "Sampling criteria make audits repeatable."),
            new OptionSeed("Linkage of findings to corrective action owners", true, "Owners ensure findings become change."),
            new OptionSeed("Exclusive focus on schedule adherence metrics", false, "Schedule metrics alone ignore root causes."),
            new OptionSeed("Public posting of individual staff performance", false, "Shaming erodes quality culture."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.EASY,
            "Kaizen events inside a PMO should always end with standard work updates to lock in the gains discovered.",
            "Without refreshing standard work, teams revert to the old baseline and gains vanish.",
            Set.of("continuous-improvement", "kaizen", "standard-work"),
            new OptionSeed("True", true, null),
            new OptionSeed("False", false, null))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which composite indicator best signals whether PMO quality initiatives are delivering sustainable results?",
            "Combining defect escape rate with rework effort highlights both prevention and correction dimensions.",
            Set.of("metrics", "quality", "rework"),
            new OptionSeed("Count of projects closed per quarter", false, "Closure count ignores quality outcomes."),
            new OptionSeed("Defect escape rate multiplied by rework effort hours", true, "Composite view reveals quality trend strength."),
            new OptionSeed("Hours spent in governance meetings", false, "Meeting time is not quality impact."),
            new OptionSeed("Net promoter score from project sponsors", false, "Sponsor NPS lacks process precision."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which tactics reduce compliance gaps when a PMO spans multiple regulatory jurisdictions?",
            "Regional liaisons and rule libraries keep teams aligned without overwhelming them.",
            Set.of("compliance", "regulation", "quality"),
            new OptionSeed("Appoint regional compliance liaisons who brief the PMO monthly", true, "Liaisons contextualize requirements."),
            new OptionSeed("Maintain a dynamic regulation library tagged by project type", true, "Tagged libraries speed lookup."),
            new OptionSeed("Freeze process changes until regulators finish annual audits", false, "Freezes slow necessary adaptation."),
            new OptionSeed("Make legal counsel approve every change request", false, "Over-approval creates bottlenecks."))
        );

        // Questões adicionais QP-PMO
        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.EASY,
            "What is the purpose of ISO 9001 in project management?",
            "ISO 9001 provides a framework for quality management systems.",
            Set.of("iso", "standards", "quality"),
            new OptionSeed("To certify individual project managers", false, "ISO 9001 certifies organizations, not individuals."),
            new OptionSeed("To provide a framework for quality management systems", true, "This is the purpose of ISO 9001."),
            new OptionSeed("To replace project management methodologies", false, "ISO 9001 complements, doesn't replace methodologies."),
            new OptionSeed("To eliminate all project risks", false, "No standard can eliminate all risks."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.EASY,
            "Six Sigma focuses on reducing process variation and defects.",
            "Six Sigma aims to improve quality by reducing variation.",
            Set.of("sixsigma", "improvement", "quality"),
            new OptionSeed("True", true, "Accurate description of Six Sigma."),
            new OptionSeed("False", false, "Statement is correct."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which tools support quality management in a PMO?",
            "Various tools help identify, analyze, and resolve quality issues.",
            Set.of("tools", "quality", "analysis"),
            new OptionSeed("Fishbone diagrams for root cause analysis", true, "Identifies causes of problems."),
            new OptionSeed("Control charts for monitoring process stability", true, "Tracks process performance over time."),
            new OptionSeed("Pareto charts for prioritizing issues", true, "Applies 80/20 rule to problems."),
            new OptionSeed("Magic 8-ball for decision making", false, "Not a legitimate quality tool."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "What distinguishes quality assurance from quality control?",
            "QA is process-oriented and preventive, QC is product-oriented and detective.",
            Set.of("qa", "qc", "difference"),
            new OptionSeed("QA focuses on processes, QC focuses on products", true, "Key distinction between QA and QC."),
            new OptionSeed("QA and QC are identical activities", false, "They are distinct activities."),
            new OptionSeed("QA is cheaper than QC", false, "Cost is not the defining difference."),
            new OptionSeed("QA is optional, QC is mandatory", false, "Both are important."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.MEDIUM,
            "Prevention costs are typically lower than the cost of fixing defects after delivery.",
            "Preventing defects is more cost-effective than fixing them later.",
            Set.of("cost", "prevention", "defects"),
            new OptionSeed("True", true, "Prevention is cheaper than cure."),
            new OptionSeed("False", false, "Statement is accurate."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which metric best indicates process efficiency?",
            "Cycle time measures how long it takes to complete a process.",
            Set.of("metrics", "efficiency", "performance"),
            new OptionSeed("Number of meetings held", false, "Meetings don't indicate efficiency."),
            new OptionSeed("Average cycle time for process completion", true, "Cycle time directly measures efficiency."),
            new OptionSeed("Size of the team", false, "Team size doesn't indicate efficiency."),
            new OptionSeed("Color of status reports", false, "Irrelevant to efficiency."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "How can a PMO foster a quality culture?",
            "Quality culture requires leadership, training, recognition, and continuous improvement.",
            Set.of("culture", "quality", "organizational"),
            new OptionSeed("Leading by example with quality-focused behaviors", true, "Leadership sets the tone."),
            new OptionSeed("Providing quality training and tools", true, "Enables quality practices."),
            new OptionSeed("Recognizing and rewarding quality achievements", true, "Reinforces desired behaviors."),
            new OptionSeed("Punishing all mistakes harshly", false, "Punishment creates fear, not quality."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.EASY,
            "The Five Whys technique helps identify the root cause of problems.",
            "Five Whys drills down to underlying causes through repeated questioning.",
            Set.of("rca", "fivewhys", "analysis"),
            new OptionSeed("True", true, "Describes the Five Whys technique."),
            new OptionSeed("False", false, "Statement is correct."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "When should quality planning occur?",
            "Quality should be planned from the beginning, not added later.",
            Set.of("planning", "quality", "timing"),
            new OptionSeed("After project completion", false, "Too late for quality planning."),
            new OptionSeed("During project planning phase", true, "Quality must be planned upfront."),
            new OptionSeed("Only when problems occur", false, "Reactive approach is ineffective."),
            new OptionSeed("Quality planning is unnecessary", false, "Quality requires planning."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "How do stakeholders influence quality expectations?",
            "Stakeholders define requirements, provide feedback, and accept deliverables.",
            Set.of("stakeholders", "quality", "expectations"),
            new OptionSeed("Defining quality requirements and acceptance criteria", true, "Stakeholders set quality standards."),
            new OptionSeed("Providing feedback during quality reviews", true, "Feedback improves quality."),
            new OptionSeed("Accepting or rejecting deliverables", true, "Final quality judgment."),
            new OptionSeed("Performing all quality testing personally", false, "Not all stakeholders test directly."))
        );

        return items;
    }

    private List<Question> createEpPmoQuestions(Certification certification) {
        if (certification == null) {
            return Collections.emptyList();
        }

        List<Question> items = new ArrayList<>();

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.HARD,
            "Which scenario indicates that an enterprise PMO is successfully translating strategy into execution?",
            "When investment trade-offs shift using PMO insights, strategic alignment is taking place.",
            Set.of("strategy", "alignment", "portfolio"),
            new OptionSeed("Business units set project priorities without PMO input", false, "Lack of PMO input signals weak alignment."),
            new OptionSeed("Executives adjust funding after reviewing PMO portfolio value reports", true, "Funding shifts show strategic integration."),
            new OptionSeed("PMO focuses exclusively on project schedule variance", false, "Schedule focus ignores strategy."),
            new OptionSeed("Roadmaps are updated only during annual planning", false, "Annual-only updates lag strategic shifts."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.HARD,
            "Which governance mechanisms ensure enterprise PMO decisions remain auditable and strategic?",
            "Decision logs plus outcome retrospectives protect traceability and learning.",
            Set.of("governance", "audit", "strategy"),
            new OptionSeed("Enterprise decision log capturing context, sponsors, and approved trade-offs", true, "Logs secure institutional memory."),
            new OptionSeed("Quarterly retrospective on portfolio outcomes against strategic OKRs", true, "Retrospectives align lessons with strategy."),
            new OptionSeed("Single-person approval from the PMO director", false, "Single approvals hurt transparency."),
            new OptionSeed("Restrict governance participation to finance only", false, "Narrow participation reduces strategic scope."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.MEDIUM,
            "Value realization offices embedded inside the PMO accelerate benefits tracking for enterprise portfolios.",
            "Dedicated value offices reinforce accountability for benefits across business units.",
            Set.of("value", "benefits", "portfolio"),
            new OptionSeed("True", true, null),
            new OptionSeed("False", false, null))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which leadership behavior from an enterprise PMO head most reliably builds executive confidence?",
            "Owning the messaging of trade-offs shows mature leadership and secures confidence.",
            Set.of("leadership", "executive", "communication"),
            new OptionSeed("Escalate every conflict to the CEO", false, "Over-escalation erodes trust."),
            new OptionSeed("Publicly own trade-off recommendations with clear rationale", true, "Owning recommendations builds credibility."),
            new OptionSeed("Avoid discussing portfolio risks until mitigation is complete", false, "Risk silence damages confidence."),
            new OptionSeed("Delegate all sponsor conversations to project managers", false, "Delegation can fragment messaging."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.HARD,
            "Which accelerators help an enterprise PMO sustain large-scale transformation momentum?",
            "Transformation cells and adaptive funding keep momentum without bureaucratic drag.",
            Set.of("transformation", "momentum", "enterprise"),
            new OptionSeed("Stand up cross-functional transformation cells with decision rights", true, "Cells unblock execution quickly."),
            new OptionSeed("Adopt adaptive funding that revisits allocations quarterly", true, "Adaptive funding keeps investments aligned."),
            new OptionSeed("Lock transformation scope at the charter stage", false, "Locked scope ignores emergent strategy."),
            new OptionSeed("Centralize all change communications in a weekly email", false, "Single-channel communication misses stakeholders."))
        );

        return items;
    }

    private List<Question> createCpmoAQuestions(Certification certification) {
        if (certification == null) {
            return Collections.emptyList();
        }

        List<Question> items = new ArrayList<>();

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.EASY,
            "Which dataset is the best starting point when an analyst needs to improve schedule variance reporting accuracy?",
            "Baseline vs. actual milestone dates reveal variance drivers with minimal effort.",
            Set.of("data", "schedule", "variance"),
            new OptionSeed("Stakeholder satisfaction survey comments", false, "Comments are qualitative and lagging."),
            new OptionSeed("Baseline and actual milestone dates exported from the PPM tool", true, "Milestone data ties directly to schedule variance."),
            new OptionSeed("Risk register probability fields", false, "Risk probabilities don't show realized variance."),
            new OptionSeed("Project charter narratives", false, "Narratives are too coarse for variance analysis."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which automations deliver the quickest productivity boost for PMO analysts?",
            "Automating intake triage and status roll-ups frees analysts for insights.",
            Set.of("automation", "tools", "analyst"),
            new OptionSeed("Auto-assign incoming project intake forms based on category", true, "Auto-assignment stops manual routing."),
            new OptionSeed("Generate weekly status roll-ups from tagged project updates", true, "Roll-up automation saves hours."),
            new OptionSeed("Manually re-key data from spreadsheets", false, "Manual entry adds errors."),
            new OptionSeed("Disable notifications to avoid inbox clutter", false, "Disabling alerts hides important signals."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.EASY,
            "Dashboards that mix leading and lagging indicators help PMO analysts explain project health more clearly.",
            "Combining leading and lagging indicators delivers a balanced view for stakeholders.",
            Set.of("dashboards", "indicators", "reporting"),
            new OptionSeed("True", true, null),
            new OptionSeed("False", false, null))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "A project manager requests support to recover a slipping critical path. Which PMO action has the highest leverage?",
            "Re-baselining with dependency owners reclaims predictability faster than generic advice.",
            Set.of("support", "critical-path", "analyst"),
            new OptionSeed("Provide motivational quotes to the project team", false, "Motivation alone does not recover schedule."),
            new OptionSeed("Facilitate a re-baselining session with dependency owners", true, "Re-baselining reframes commitments."),
            new OptionSeed("Ask the project manager to work longer hours", false, "Overtime is not sustainable."),
            new OptionSeed("Copy the issue log to executive sponsors", false, "Escalation without plan can backfire."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Select the practices that keep PMO process documentation usable."
            ,
            "Embedding ownership and refresh cadences prevents documentation from becoming shelfware.",
            Set.of("process", "documentation", "governance"),
            new OptionSeed("Assign process owners who accept change requests", true, "Ownership keeps processes current."),
            new OptionSeed("Publish short video walkthroughs alongside text", true, "Video aids adoption."),
            new OptionSeed("Store documents on personal drives for flexibility", false, "Personal drives block discoverability."),
            new OptionSeed("Only update documentation after annual audits", false, "Annual cadence is too slow."))
        );

        return items;
    }

    private List<Question> createCrPmoQuestions(Certification certification) {
        if (certification == null) {
            return Collections.emptyList();
        }

        List<Question> items = new ArrayList<>();

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which technique best surfaces systemic risks across a transformation portfolio?",
            "Thematic heat maps reveal systemic risks faster than project-level spreadsheets.",
            Set.of("risk", "portfolio", "heatmap"),
            new OptionSeed("Hold risk reviews project by project", false, "Project reviews miss systemic patterns."),
            new OptionSeed("Aggregate risk drivers into thematic heat maps updated monthly", true, "Heat maps expose cross-portfolio patterns."),
            new OptionSeed("Only monitor top-five risks per project", false, "Limiting to five hides systemic risk."),
            new OptionSeed("Delegate systemic risk tracking to finance controllers", false, "Finance lacks full risk context."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.HARD,
            "Which levers reduce resistance during a high-impact PMO-led change initiative?",
            "Sponsor allies plus behavior experiments convert resistance into feedback loops.",
            Set.of("change", "resistance", "stakeholders"),
            new OptionSeed("Develop sponsor ally networks that champion the change", true, "Allies normalize the change."),
            new OptionSeed("Run behavior experiments to showcase quick wins", true, "Experiments make benefits tangible."),
            new OptionSeed("Communicate only when milestones slip", false, "Sparse communication fuels rumor mills."),
            new OptionSeed("Ignore informal feedback channels", false, "Informal channels reveal emerging resistance."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.EASY,
            "Segmented messaging increases the relevance of risk communications for stakeholder groups.",
            "Segmentation lets the PMO tailor tone and detail for each audience.",
            Set.of("communication", "risk", "change"),
            new OptionSeed("True", true, null),
            new OptionSeed("False", false, null))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "During change impact assessments, which signal means resistance is turning into sustained engagement?",
            "Voluntary creation of localized playbooks indicates ownership has shifted.",
            Set.of("engagement", "change", "ownership"),
            new OptionSeed("Stakeholders attend meetings but stay silent", false, "Silence indicates passive resistance."),
            new OptionSeed("Teams create localized playbooks without being prompted", true, "Self-driven playbooks show buy-in."),
            new OptionSeed("Project managers request fewer updates", false, "Fewer updates can mean disengagement."),
            new OptionSeed("Leaders request the PMO to pause communications", false, "Pauses usually signal overload or resistance."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which ingredients make contingency plans executable during crisis response?",
            "Trigger thresholds and owner playbooks enable swift deployment when risks materialize.",
            Set.of("contingency", "planning", "risk"),
            new OptionSeed("Clear trigger thresholds linked to risk indicators", true, "Triggers define when plans activate."),
            new OptionSeed("Named response owners with rehearsal experience", true, "Named owners act without delay."),
            new OptionSeed("Generic statements like 'monitor closely'", false, "Generic statements lack action."),
            new OptionSeed("Storing plans in personal email folders", false, "Plans must be accessible to all."))
        );

        return items;
    }

    private List<Question> createPsPmoQuestions(Certification certification) {
        if (certification == null) {
            return Collections.emptyList();
        }

        List<Question> items = new ArrayList<>();

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which portfolio review focus keeps strategy execution on track when capacity is constrained?",
            "Shifting attention to value delivery lets leaders de-prioritize low impact work.",
            Set.of("portfolio", "capacity", "value"),
            new OptionSeed("Time spent debating project status colors", false, "Status colors rarely change impact."),
            new OptionSeed("Prioritizing initiatives based on incremental value delivered", true, "Value-centric prioritization maintains strategy."),
            new OptionSeed("Discussing individual task assignments", false, "Task detail distracts from strategy."),
            new OptionSeed("Counting number of active projects only", false, "Counting without value context is weak."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.HARD,
            "Which practices sustain strategic alignment across a dynamic portfolio?",
            "OKR refreshes and roadmapping combat drift when strategy evolves.",
            Set.of("alignment", "strategy", "portfolio"),
            new OptionSeed("Quarterly OKR refresh that integrates PMO signals", true, "OKR refresh keeps execution aligned."),
            new OptionSeed("Rolling roadmaps co-created with product and strategy teams", true, "Rolling roadmaps synchronize horizons."),
            new OptionSeed("Freezing portfolio mix for the fiscal year", false, "Freezing mix ignores strategic shifts."),
            new OptionSeed("Assigning all strategic projects to a single sponsor", false, "Single sponsor overloads accountability."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.MEDIUM,
            "Weighted scoring models become more effective when the PMO refreshes criteria with finance and product leaders each cycle.",
            "Criteria refresh ensures the scoring reflects current strategic realities.",
            Set.of("prioritization", "scoring", "selection"),
            new OptionSeed("True", true, null),
            new OptionSeed("False", false, null))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "A benefit owner misses two consecutive tracking cycles. What should the PMO do first?",
            "Re-engaging the owner ensures accountability before escalating.",
            Set.of("benefits", "tracking", "ownership"),
            new OptionSeed("Escalate immediately to the board", false, "Escalation without conversation is premature."),
            new OptionSeed("Run a coaching session with the benefit owner to uncover blockers", true, "Coaching clarifies blockers and commitments."),
            new OptionSeed("Reassign the benefit owner without notice", false, "Reassignment without context breeds confusion."),
            new OptionSeed("Remove the benefit from the portfolio", false, "Removal requires governance review."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "What keeps portfolio governance meetings effective as complexity grows?",
            "Time-boxing decisions and curated pre-reads prevent governance fatigue.",
            Set.of("governance", "portfolio", "meetings"),
            new OptionSeed("Provide curated pre-read packets focused on decision points", true, "Curated pre-reads keep participants prepared."),
            new OptionSeed("Time-box decision slots with clear facilitation rules", true, "Time-boxing stops agenda drift."),
            new OptionSeed("Invite every project manager to each meeting", false, "Too many attendees slow decisions."),
            new OptionSeed("Extend meetings until all updates are covered", false, "Overlong meetings reduce engagement."))
        );

        return items;
    }

    private List<Question> createAiPmoQuestions(Certification certification) {
        if (certification == null) {
            return Collections.emptyList();
        }

        List<Question> items = new ArrayList<>();

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "Which prerequisite ensures PMO datasets are ready for predictive AI models?",
            "Clean, labeled historical data is the minimum requirement for predictive accuracy.",
            Set.of("ai", "data", "readiness"),
            new OptionSeed("Narrative project lessons learned documents", false, "Narratives need structure before modeling."),
            new OptionSeed("Consistent, labeled historical delivery data", true, "Labeled history feeds predictive models."),
            new OptionSeed("Executive anecdotes about risks", false, "Anecdotes lack structure for models."),
            new OptionSeed("A large set of raw emails", false, "Raw emails require intense preprocessing."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.HARD,
            "Which signals help an AI model forecast project delivery slippage early?",
            "Backlog churn and team focus drift correlate with impending slippage.",
            Set.of("predictive", "forecast", "ai"),
            new OptionSeed("Rate of backlog churn over the last three sprints", true, "Churn indicates instability."),
            new OptionSeed("Ratio of focus time to meeting hours for key roles", true, "Focus imbalance precedes slippage."),
            new OptionSeed("Volume of project emails per day", false, "Email volume is noisy and indirect."),
            new OptionSeed("Color of the project status icon", false, "Status colors often lag reality."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.TRUE_FALSE,
            QuestionDifficulty.EASY,
            "Workflow bots that update risk registers based on trigger rules reduce manual effort and increase auditability.",
            "Bots document every change, making risk updates traceable.",
            Set.of("automation", "bots", "risk"),
            new OptionSeed("True", true, null),
            new OptionSeed("False", false, null))
        );

        items.add(createQuestion(
            certification,
            QuestionType.SINGLE_CHOICE,
            QuestionDifficulty.MEDIUM,
            "When designing AI-assisted dashboards, which design choice accelerates adoption among PMO leaders?",
            "Explainability builds trust in AI-assisted recommendations.",
            Set.of("dashboards", "explainability", "ai"),
            new OptionSeed("Hide algorithm reasoning to simplify the UI", false, "Hidden reasoning erodes trust."),
            new OptionSeed("Surface explainability panels that show key drivers behind metrics", true, "Explainability boosts adoption."),
            new OptionSeed("Only display raw probability scores", false, "Probabilities without context confuse users."),
            new OptionSeed("Require data scientists to present every dashboard refresh", false, "Manual presentation does not scale."))
        );

        items.add(createQuestion(
            certification,
            QuestionType.MULTIPLE_CHOICE,
            QuestionDifficulty.HARD,
            "Which enablers keep an AI-powered PMO transformation resilient over time?",
            "Capability academies and governance guardrails ensure sustainable adoption.",
            Set.of("digital", "transformation", "ai"),
            new OptionSeed("Launch a PMO capability academy for data literacy", true, "Academies grow internal skills."),
            new OptionSeed("Define ethical guardrails for AI-assisted decisions", true, "Guardrails prevent misuse."),
            new OptionSeed("Limit AI tools to the data science team", false, "Limiting access stalls scaling."),
            new OptionSeed("Freeze processes until AI models are perfect", false, "Waiting for perfection delays value."))
        );

        return items;
    }

    private Question createQuestion(
        Certification certification,
        QuestionType type,
        QuestionDifficulty difficulty,
        String content,
        String explanation,
        Set<String> tags,
        OptionSeed... optionSeeds
    ) {
        Question question = Question.builder()
            .certification(certification)
            .content(content)
            .explanation(explanation)
            .type(type)
            .domain("") // Domain será definido posteriormente no sistema
            .difficulty(difficulty)
            .active(true)
            .tags(tags != null ? new HashSet<>(tags) : new HashSet<>())
            .options(new ArrayList<>())
            .build();

        for (int index = 0; index < optionSeeds.length; index++) {
            OptionSeed seed = optionSeeds[index];
            QuestionOption option = QuestionOption.builder()
                .question(question)
                .text(seed.text())
                .correct(seed.correct())
                .displayOrder(index)
                .explanation(seed.explanation())
                .build();
            question.getOptions().add(option);
        }
        return question;
    }

    private record OptionSeed(String text, boolean correct, String explanation) {
    }
}
