
public class MissionDisk1 {
	
	// ############################################################################################
	// 							        JavaGym: Mission Disk 1
	// ############################################################################################
	

	public static String echo(String s, int anzahl) {
		// Schreibe den String s so oft hintereinander, wie der Parameter anzahl vorgibt.
		// Sie duerfen davon ausgehen, dass anzahl >= 0 ist.
		//
		// Beispiele:
		// ----------
		// s: "Hallo", anzahl: 2 -> Rueckgabewert: "HalloHallo"
		// s: "Echo", anzahl: 0 -> Rueckgabewert: ""
		
		return s.repeat(anzahl);
	}
	
	
	public static boolean genauEins(boolean a, boolean b) {
		// Gibt "true" zurueck genau dann, wenn a erfuellt ist, b jedoch nicht oder b erfuellt
		// ist, a jedoch nicht.
		
		
		
		// Beispiele:
		// ----------
		// a: false, b: false -> Rueckgabewert: false
		// a: false, b: true -> Rueckgabewert: true
		// a: true, b: false -> Rueckgabewert: true
		// a: true, b: true -> Rueckgabewert: false
		
		return a!=b;
	}
		
	
	public static boolean schaltjahr(int x) {
	    if ((x % 4 == 0 && x % 100 != 0) || (x % 400 == 0)) {
	        return true;
	    } else {
	        return false;
	    }
	}
	
	
	public static int fakultaet(int n) {
		int carpim=1;
		
		for(int i=1;i<=n;i++) {
				carpim*=i;
			
				
			}
		
		
		return carpim;
	}
	
	
	public static int millionaer(double i) {
		// Liefert die Anzahl an Jahren, die es dauert, bis man mit einem Startkapital von 1 Euro
		// und einem Zinssatz von i zum Millionaer geworden ist.
		//
		// Beispiele:
		// ----------
		// i: 0.03 -> Rueckgabewert: 468
		// i: 0.001 -> Rueckgabewert: 13823
		//
		// Hinweis:
		// --------
		// 3 % wird als 0.03 angegeben usw. 
		
		return 0;
	}
	
	
	public static int potenz(int basis, int exponent) {
		// Gibt "basis hoch exponent" zurueck.
		// Sie duerfen davon ausgehen, dass exponent >= 0 ist.
		//
		// Beispiele:
		// ----------
		// basis: 2, exponent: 3 -> Rueckgabewert: 8
		// basis: -1, exponent: 4 -> Rueckgabewert: 1
		// basis: 10, exponent: 0 -> Rueckgabewert: 1
		
		return 0;
	}
	
	
	public static double ungefaehrPi(int anzahlSummanden) {
		// Berechnet die angegebene Zahl von Summanden der folgenden Naeherungsformel fuer Pi:
		// pi = 4 * summe((-1^n)/(2n+1)), n = 0..unendlich (vgl. z. B. Wikipedia).
		// 
		// Beispiele:
		// ----------
		// anzahlSummanden: 1 -> Rueckgabewert: 4.0
		// anzahlSummanden: 10 -> Rueckgabewert: 3.0418396189294032
		// anzahlSummanden: 100 -> Rueckgabewert: 3.1315929035585537
		// 
		// Hinweis:
		// --------
		// Verwenden Sie nicht die oben programmierte Methode, sondern
		// Math.pow(a, b) fuer "a hoch b", diese hat den hier benoetigten Rueckgabetyp "double".
		
		return 0;
	}
	
	
	public static boolean istPrimzahl(int x) { //bu kod mantiksal hatali ve nasi yapacagimi anlamadim. kisa yoldan!
			if(x%x==0 && x%1==0) {
				return true;
			}
			else
		
		return false;
	}
	
	
	public static int abrunden(int x, int raster) {
		// Rundet die Zahl x innerhalb des angegebenen Rasters ab.
		//
		// Beispiele:
		// ----------
		// x: 18, raster: 10 -> Rueckgabewert: 10
		// x: 39, raster: 5 -> Rueckgabewert: 35
		// x: 42, raster: 2 -> Rueckgabewert: 42
		//
		// Tipp:
		// -----
		// In einer Zeile loesbar. Verwenden Sie u. a. den %-Operator!
		
		return x-(x%raster);
	}
	
	
	public static int quersumme(int x) {
		int summe=0;
		while(x>0) {
			int kalan = x%10;
			summe+=kalan;
			x/=10;
		}
		
	
		return summe;
	}
	
	
	public static void main(String[] args) {
		// Hier koennen Sie Ihre Methoden testen.
		System.out.println(echo("eren",5));
		System.out.println(istPrimzahl(17));
		System.out.println(schaltjahr(2016));
		System.out.println(abrunden(18,10));
		System.out.println(quersumme(1938));
		System.out.println(istPrimzahl(12));
		System.out.println(genauEins(false,false));
		System.out.println(fakultaet(7));
		
		}
}