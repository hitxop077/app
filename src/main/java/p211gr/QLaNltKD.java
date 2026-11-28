package p211gr;

/* JADX INFO: loaded from: classes5.dex */
public abstract class QLaNltKD {
    public static AfGFIA aXYSYCVY(AfGFIA afGFIA, int i10) {
        if (afGFIA.oqgjooY(i10)) {
            return afGFIA;
        }
        throw new IllegalStateException("Expected " + ivfTYNl(i10) + " tag but found " + osx7Pl0E(afGFIA));
    }

    public static String dUI84(int i10, int i11) {
        StringBuilder sb2;
        String str;
        if (i10 == 64) {
            sb2 = new StringBuilder();
            str = "[APPLICATION ";
        } else if (i10 == 128) {
            sb2 = new StringBuilder();
            str = "[CONTEXT ";
        } else if (i10 != 192) {
            sb2 = new StringBuilder();
            str = "[UNIVERSAL ";
        } else {
            sb2 = new StringBuilder();
            str = "[PRIVATE ";
        }
        sb2.append(str);
        sb2.append(i11);
        sb2.append("]");
        return sb2.toString();
    }

    public static AfGFIA eLbhX59K(AfGFIA afGFIA, int i10) {
        return aXYSYCVY(afGFIA, i10).fIz14cTt();
    }

    public static AfGFIA eszJ2B0a(AfGFIA afGFIA) {
        return aXYSYCVY(afGFIA, 128);
    }

    public static String ivfTYNl(int i10) {
        if (i10 == 64) {
            return "APPLICATION";
        }
        if (i10 != 128) {
            return i10 != 192 ? "UNIVERSAL" : "PRIVATE";
        }
        return "CONTEXT";
    }

    public static String oZ7qYn(AfGFIA afGFIA) {
        return dUI84(afGFIA.bzHsCEa(), afGFIA.kOOHmYh());
    }

    public static String osx7Pl0E(AfGFIA afGFIA) {
        return ivfTYNl(afGFIA.bzHsCEa());
    }

    public static AfGFIA zDWsfFRp(AfGFIA afGFIA) {
        return eLbhX59K(afGFIA, 128);
    }
}
