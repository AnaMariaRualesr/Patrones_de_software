// Workshop 2: Pattern Prototype and pattern Builder

import java.util.ArrayList;
import java.util.List;

public class Main {

    // =========================
    // PROTOTYPE
    // =========================
    static class SafetyPlan implements Cloneable {

        private String industryType;
        private List<String> risks = new ArrayList<>();
        private List<String> equipment = new ArrayList<>();
        private List<String> trainings = new ArrayList<>();

        public void setIndustryType(String industryType) {
            this.industryType = industryType;
        }

        public void addRisk(String risk) {
            risks.add(risk);
        }

        public void addEquipment(String equip) {
            equipment.add(equip);
        }

        public void addTraining(String training) {
            trainings.add(training);
        }

        public void showPlan() {
            System.out.println("Industry: " + industryType);
            System.out.println("Risks: " + risks);
            System.out.println("Equipment: " + equipment);
            System.out.println("Trainings: " + trainings);
        }

        @Override
        public SafetyPlan clone() {
            try {
                SafetyPlan copy = (SafetyPlan) super.clone();
                copy.risks = new ArrayList<>(this.risks);
                copy.equipment = new ArrayList<>(this.equipment);
                copy.trainings = new ArrayList<>(this.trainings);
                return copy;
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException("Could not clone the safety plan");
            }
        }
    }

    // =========================
    // BUILDER
    // =========================
    static class SafetyPlanBuilder {

        private final SafetyPlan plan;

        public SafetyPlanBuilder() {
            plan = new SafetyPlan();
        }

        public SafetyPlanBuilder industryType(String type) {
            plan.setIndustryType(type);
            return this;
        }

        public SafetyPlanBuilder addRisk(String risk) {
            plan.addRisk(risk);
            return this;
        }

        public SafetyPlanBuilder addEquipment(String equip) {
            plan.addEquipment(equip);
            return this;
        }

        public SafetyPlanBuilder addTraining(String training) {
            plan.addTraining(training);
            return this;
        }

        public SafetyPlan build() {
            return plan;
        }
    }

    // =========================
    // MAIN
    // =========================
    public static void main(String[] args) {

        SafetyPlan basePlan = new SafetyPlanBuilder()
                .industryType("Construction")
                .addRisk("Fall hazards")
                .addRisk("Electrical hazards")
                .addEquipment("Helmet")
                .addEquipment("Safety harness")
                .addTraining("Working at heights")
                .build();

        System.out.println("=== BASE PLAN ===");
        basePlan.showPlan();

        SafetyPlan clonedPlan = basePlan.clone();
        clonedPlan.addTraining("First aid");

        System.out.println("\n=== CLONED PLAN ===");
        clonedPlan.showPlan();
    }
}