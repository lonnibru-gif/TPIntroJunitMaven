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
	// S3 : on n'imprime pas le ticket si le montant inséré est insuffisant
	void dontPrintTicketIfBalanceIsInsuffisent(){
		// GIVEN : Une machine avec un ticket qui coûte 50 centimes
		// WHEN : On insère 49 centimes pour tester
		machine.insertMoney(PRICE-1);
		//THEN : On ne peut pas imprimer de ticket
		assertFalse(machine.printTicket(), "La machine a imprimé le ticket alors que le montant est insuffisant");
	}

	@Test
	// S4 : on imprime le ticket si le montant inséré est suffisant
	void printTicketIfBalanceIsSuffisant(){
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(),"Le ticket est imprimé car le montant est suffisant");
	}

	@Test
	// S5 : quand on imprime un ticket la balance est décrémentée du prix du ticket
	void decreaseBalanceWhenTicketIsPrinted(){
		machine.insertMoney(51);
		machine.printTicket();
		assertEquals(51-PRICE, machine.getBalance(),"La balance n'est pas decrementée quand on imprime le ticket");

	}

	@Test
	// S6 : le montant collecté est mis à jour quand on imprime un ticket (pas avant)
	void totalIsUpdatedWhenTicketIsPrinted(){
		int total = machine.getTotal();
		machine.insertMoney(PRICE+1);
		assertEquals(machine.getTotal(),total);
		machine.printTicket();
		assertEquals(machine.getTotal(),machine.getPrice(), "Le montant collecté n'a pas été mis à jour");
	}

	@Test
	// S7 : refund() rend correctement la monnaie
	void refundIsWorking(){
		machine.insertMoney(55);
		assertEquals(machine.refund(),55,"La machine n'a pas rendu la monnaie");
	}

	@Test
	// S8 : refund() remet la balance à zéro
	void refundPutBalanceToZero(){
		machine.insertMoney(55);
		machine.refund();
		assertEquals(machine.getBalance(),0,"La balance n'est pas remise à 0");
	}

	@Test
	// S9 : on ne peut pas insérer un montant négatif
	void cantInsertNegativeAmount(){
		try{
			machine.insertMoney(-1);
			fail();
		}catch (IllegalArgumentException e){}
	}

	@Test
	// S10 :  on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
	void cantCreateMachineWhenTicketHasNegativeAmount(){
		try{
			new TicketMachine(-1);
			fail();
		}catch (IllegalArgumentException e){}
	}

}
