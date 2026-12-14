package coffee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CoffeeMachineTest {

    private CoffeeMachine machine;

    @BeforeEach
    void setUp() {
        machine = new CoffeeMachine();
    }

    // Exercice 1 : lecture de l'eau

    @Test
    void niveau1_lire_eau_ne_doit_pas_la_consommer() {
        int premiereLecture = machine.getWaterMl();
        int deuxiemeLecture = machine.getWaterMl();
        int troisiemeLecture = machine.getWaterMl();

        assertThat(premiereLecture).isEqualTo(500);
        assertThat(deuxiemeLecture).isEqualTo(500);
        assertThat(troisiemeLecture).isEqualTo(500);
    }

    // Exercice 2 : isReady ne doit pas modifier la machine

    @Test
    void niveau2_isReady_ne_doit_pas_modifier_la_machine() {
        assertThat(machine.isReady()).isTrue();
        assertThat(machine.isReady()).isTrue();
        assertThat(machine.getCoffeesMade()).isEqualTo(0);
    }

    @Test
    void niveau2_refill_et_ajout_grains_mettent_a_jour_le_stock() {
        machine.refillWater(150);
        machine.addBeans(30);

        assertThat(machine.getWaterMl()).isEqualTo(650);
        assertThat(machine.getBeansGrams()).isEqualTo(80);
    }

    // Exercice 3 : pas de consommation partielle si grains insuffisants

    @Test
    void niveau3_pas_de_consommation_partielle_si_grains_insuffisants() {
        // On vide les grains en faisant 7 espressos (7 * 7g = 49g -> il reste 1g)
        // et il reste 500 - 350 = 150ml d'eau.
        for (int i = 0; i < 7; i++) {
            machine.brewEspresso();
        }

        assertThatThrownBy(() -> machine.brewDoubleEspresso())
                .isInstanceOf(IllegalStateException.class);

        // L'eau ne doit PAS avoir été consommée !
        assertThat(machine.getWaterMl()).isEqualTo(150);
        assertThat(machine.getBeansGrams()).isEqualTo(1);
        assertThat(machine.getCoffeesMade()).isEqualTo(7);
    }

    @Test
    void niveau3_sequence_deterministe() {
        CoffeeMachine m1 = new CoffeeMachine();
        CoffeeMachine m2 = new CoffeeMachine();

        String r1 = m1.executeSequence("EEDRE");
        String r2 = m2.executeSequence("EEDRE");

        assertThat(r1).isEqualTo(r2);
        assertThat(r1).isEqualTo("Eau: 350ml, Grains: 35g, Cafés: 4");
    }
}
