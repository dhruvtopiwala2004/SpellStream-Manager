import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        ArrayList<Spell> spells = new ArrayList<>();

        spells.add(new Spell("Fireball", 85, "Evocation"));
        spells.add(new Spell("Shadow Curse", 92, "Necromancy"));
        spells.add(new Spell("Invisibility", 70, "Illusion"));
        spells.add(new Spell("Lightning Bolt", 88, "Evocation"));
        spells.add(new Spell("Raise Dead", 95, "Necromancy"));
        spells.add(new Spell("Mirror Image", 65, "Illusion"));
        spells.add(new Spell("Ice Storm", 80, "Evocation"));
        spells.add(new Spell("Soul Drain", 90, "Necromancy"));
        spells.add(new Spell("Phantom Walk", 75, "Illusion"));
        spells.add(new Spell("Meteor Strike", 99, "Evocation"));

        System.out.println("All Spells:");

        for (Spell spell : spells) {
            System.out.println(spell);
        }

        String selectedSchool = "Necromancy";

        List<Spell> filteredSpells = spells.stream()
                .filter(spell -> spell.getSchool()
                        .equalsIgnoreCase(selectedSchool))
                .collect(Collectors.toList());

        System.out.println("\nFiltered Spells:");

        for (Spell spell : filteredSpells) {
            System.out.println(spell);
        }


        List<Spell> sortedSpells = spells.stream()
                .filter(spell -> spell.getSchool()
                        .equalsIgnoreCase(selectedSchool))
                .sorted((a, b) -> Integer.compare(
                        b.getPowerLevel(),
                        a.getPowerLevel()))
                .collect(Collectors.toList());

        System.out.println("\nSorted Spells:");

        for (Spell spell : sortedSpells) {
            System.out.println(spell);
        }



        List<String> topSpells = spells.stream()
                .filter(spell -> spell.getSchool()
                        .equalsIgnoreCase(selectedSchool))
                .sorted((a, b) -> Integer.compare(
                        b.getPowerLevel(),
                        a.getPowerLevel()))
                .map(spell -> spell.getName())
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("\nTop 3 Spell Names:");

        for (String name : topSpells) {
            System.out.println(name);
        }



        System.out.println("\nValidation and Testing:");



        String testSchool = "Alchemy";

        List<Spell> testResults = spells.stream()
                .filter(spell -> spell.getSchool()
                        .equalsIgnoreCase(testSchool))
                .collect(Collectors.toList());

        if (testResults.isEmpty()) {
            System.out.println("No spells found for " + testSchool);
        } else {
            for (Spell spell : testResults) {
                System.out.println(spell);
            }
        }



        spells.add(new Spell("Dark Mist", 90, "Necromancy"));

        List<Spell> samePowerSpells = spells.stream()
                .filter(spell -> spell.getSchool()
                        .equalsIgnoreCase("Necromancy"))
                .sorted((a, b) -> Integer.compare(
                        b.getPowerLevel(),
                        a.getPowerLevel()))
                .collect(Collectors.toList());

        System.out.println("\nTesting Equal Power Levels:");

        for (Spell spell : samePowerSpells) {
            System.out.println(spell);
        }

        List<String> illusionSpells = spells.stream()
                .filter(spell -> spell.getSchool()
                        .equalsIgnoreCase("Illusion"))
                .sorted((a, b) -> Integer.compare(
                        b.getPowerLevel(),
                        a.getPowerLevel()))
                .map(spell -> spell.getName())
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("\nTop Illusion Spells:");

        for (String name : illusionSpells) {
            System.out.println(name);
        }

        System.out.println("\nTotal spells: " + spells.size());
        System.out.println("Validation completed!");
    }
}
