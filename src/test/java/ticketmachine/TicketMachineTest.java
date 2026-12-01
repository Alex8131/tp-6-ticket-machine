package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}
	@Test
	void montantInsuffisant(){
		TicketMachine machine = new TicketMachine(500);
		machine.insertMoney(300);


		boolean imprime = machine.printTicket();


		assertFalse(imprime);
	}
	@Test
	void montantSuffisant(){
		TicketMachine machine = new TicketMachine(300);
		machine.insertMoney(500);


		boolean imprime = machine.printTicket();


		assertTrue(imprime);
	}
	@Test
	void balanceChangeAfterPaying(){
		TicketMachine machine = new TicketMachine(300);
		machine.insertMoney(500);
		machine.printTicket();
		assertEquals(500-300,machine.getBalance());
	}
	@Test
	void montantCollecte_pasMisAJourAvantImpression() {
		TicketMachine machine = new TicketMachine(500);

		machine.insertMoney(300);
		assertEquals(0, machine.getTotal());

		assertFalse(machine.printTicket());
		assertEquals(0, machine.getTotal());
	}

	@Test
	void montantCollecte_misAJourLorsDeLImpression() {
		TicketMachine machine = new TicketMachine(500);
		machine.insertMoney(500);

		assertTrue(machine.printTicket());
		assertEquals(500, machine.getTotal());
	}
	@Test
	void rendCorrectementLaMonnaie(){
		TicketMachine machine = new TicketMachine(500);
		machine.insertMoney(300);

		int rendu = machine.refund();

		assertEquals(300, rendu);
	}
	@Test
	void remetBienBalanceAzero(){
		TicketMachine machine = new TicketMachine(500);
		machine.insertMoney(300);
		machine.refund();
		assertEquals(0,machine.getBalance());
	}

}
