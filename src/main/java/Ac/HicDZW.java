package Ac;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class HicDZW {
    public static boolean eszJ2B0a = false;

    public static void aXYSYCVY(int i10, String str, String str2) {
        String str3;
        if (i10 == 6) {
            str3 = "E/TAG";
        } else if (i10 == 3) {
            str3 = "D/TAG";
        } else if (i10 == 4) {
            str3 = "I/TAG";
        } else if (i10 == 5) {
            str3 = "W/TAG";
        } else {
            str3 = i10 == 2 ? "V/TAG" : "";
        }
        String str4 = str3 + str + str2;
        if (eszJ2B0a) {
            p549s.GU39Hcg.aXYSYCVY().zDWsfFRp(str4);
        }
    }

    public static void eLbhX59K(String str) {
        if (eszJ2B0a) {
            p549s.GU39Hcg.aXYSYCVY().zDWsfFRp(str);
        }
    }

    public static void eszJ2B0a() {
        eszJ2B0a = true;
    }

    public static void ivfTYNl(String str, String str2) {
        if (eszJ2B0a) {
            p549s.GU39Hcg.aXYSYCVY().osx7Pl0E(str, str2);
        }
    }

    public static void osx7Pl0E(String str) {
        if (eszJ2B0a) {
            p549s.GU39Hcg.aXYSYCVY().dUI84(str);
        }
    }

    public static void zDWsfFRp(Throwable th2) {
        if (eszJ2B0a) {
            p549s.GU39Hcg.aXYSYCVY().ivfTYNl(th2);
        }
    }
}
