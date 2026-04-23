
public class MissionDisk2 {
	
	// ############################################################################################
	// 							        JavaGym: Mission Disk 2
	// ############################################################################################	
		
	public static int ggT(int a, int b) {
		// Berechnet den ggT von a und b nach dem Euklidischen Algorithmus.
		// Sie duerfen davon ausgehen, dass a >= 0 und b >= 0 ist.
		//
		// Beispiele:
		// ----------
		// a: 4, b: 6 -> Rueckgabewert: 2
		// a: 6, b: 7 -> Rueckgabewert: 1
		// a: 4, b: 8 -> Rueckgabewert: 4
		//
		// Tipp:
		// -----
		// Den Euklidischen Algorithmus googlen und als while-Schleife implementieren.
		
		return 0;
	}

	
    public static int kgV(int a, int b) {
    	// Berechnet das kgV von a und b.
    	//
    	// Beispiele:
    	// ----------
    	// a: 12, b: 18 -> Rueckgabewert: 36
    	// a: 144, b: 160 -> Rueckgabewert: 1440
    	// a: 35, b: 1 -> Rueckgabewert: 35
    	//
    	// Tipp:
    	// -----
    	// Das kgV laesst sich aus dem ggT berechnen!
    
    	return 0;
    }
    

	public static String primfaktoren(int x) {
		// Liefert die Primfaktoren, aus denen sich die Zahl x zusammensetzt.
		// Jeder Primfaktor ist - durch Leerzeichen getrennt - so oft hintereinander auszugeben,
		// wie er vorkommt.
		//
		// Beispiele:
		// ----------
		// x: 44 -> Rueckgabewert: 2 2 11
		// x: 50 -> Rueckgabewert: 2 5 5
		// x: 17 -> Rueckgabewert: 17
		//
		// Hinweis:
		// --------
		// Ein einzelnes Leerzeichen am Ende des zurueckgegebenen Strings ist ok.
		
		return "";
	}
	
	
	public static int anzahlStellen(int x) {
		// Liefert zurueck, wieviele Dezimalstellen die Zahl x hat.
		// Sie duerfen davon ausgehen, dass x >= 0 ist.
		//
		// Beispiele:
		// ----------
		// x: 1 -> Rueckgabewert: 1
		// x: 0 -> Rueckgabewert: 1
		// x: 231 -> Rueckgabewert: 3
		
		return 0;
	}
	
	
	public static int stelle(int x, int s) {
		// Liefert die Ziffer an Stelle s einer Zahl x (von "vorne" gezaehlt).
		// Wenn die Stelle s in x nicht existiert, soll 0 zurueckgegeben werden.
		//
		// Beispiele:
		// ----------
		// x: 84711, s: 1 -> Rueckgabewert: 8
		// x: 84711, s: 3 -> Rueckgabewert: 7
		// x: 84711, s: 6 -> Rueckgabewert: 0
		
		return 0;
	}
	
	
	public static boolean schnapszahl(int x) {
		// Liefert "true" zurueck genau dann, wenn x eine "Schnapszahl" ist, also mehr als
		// eine Stelle hat und aus lauter gleichen Ziffern besteht.
		// Sie duerfen davon ausgehen, dass x >= 0 ist.
		//
		// Beispiele:
		// ----------
		// x: 11 -> Rueckgabewert: true
		// x: 444 -> Rueckgabewert: true
		// x: 8 -> Rueckgabewert: false
		
		return false;
	}
	
	
	public static boolean istSymmetrisch(int x) {
		// Liefert "true" zurueck genau dann, wenn x bezogen auf seine Dezimalstellen
		// symmetrische ist. Sie duerfen davon ausgehen, dass x >= 0 ist.
		//
		// Beispiele:
		// ----------
		// x: 2552 -> Rueckgabewert: true
		// x: 7 -> Rueckgabewert: true
		// x: 98 -> Rueckgabewert: false
		
		return false;
	}
	
	
	public static int umkehren(int x) {
		// Gibt die Zahl x in umgekehrter Ziffernfolge zurueck.
		//
		// Beispiele:
		// ----------
		// x: 1234 -> Rueckgabewert: 4321
		// x: 100 -> Rueckgabewert: 1 (s. u.)
		// x: 7654 -> Rueckgabewert: 4567
		//
		// Hinweis:
		// --------
		// Wenn beim Umkehren der Reihenfolge "fuehrende Nullen" entstehen, also z. B. bei
		// 100 -> 001 , dann fallen diese in der zurueckgegebenen Zahl weg.
		
		return 0;
	}
	
	
	public static String roemisch(int x) {
		// Wandelt eine arabische Zahl x in eine roemische um. Sie duerfen davon ausgehen,
		// dass x > 0 ist. Verwenden Sie Grossbuchstaben.
		//
		// Beispiele:
		// ----------
		// x: 2020 -> Rueckgabewert: MMXX
		// x: 1986 -> MCMLXXXVI
		
		return "";
	}
	
	
	public static String zahlVorlesen(int x) {
		// Liefert die Zahl x als String. Sie duerfen davon ausgehen, dass x >= 1 und
		// x <= 99 ist. Verwenden Sie Kleinbuchstaben und keine Sonderzeichen.
		//
		// Beispiele:
		// ----------
		// x: 11 -> Rueckgabewert: elf
		// x: 91 -> Rueckgabewert: einundneunzig
		// x: 80 -> Rueckgabewert: achtzig
		//
		// Hinweis:
		// --------
		// Nicht alle 99 Rueckgabewerte von Hand hinschreiben ;-)
		
		return "";
	}
	
	
	public static void main(String[] args) {
		// Hier koennen Sie Ihre Methoden testen.
		
		System.out.println("Hi");
	}
}