package p065c1;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AliKj1I extends Gyx10a {
    public static final Pattern zDWsfFRp = Pattern.compile(":/*([^/@]+)@[^/]+");
    public final String aXYSYCVY;
    public final String eLbhX59K;

    public AliKj1I(String str, String str2) {
        super(NUIvmoc.URI);
        this.aXYSYCVY = dUI84(str);
        this.eLbhX59K = str2;
    }

    public static String dUI84(String str) {
        String strTrim = str.trim();
        int iIndexOf = strTrim.indexOf(58);
        return (iIndexOf < 0 || osx7Pl0E(strTrim, iIndexOf)) ? "http://".concat(strTrim) : strTrim;
    }

    public static boolean osx7Pl0E(String str, int i10) {
        int i11 = i10 + 1;
        int iIndexOf = str.indexOf(47, i11);
        if (iIndexOf < 0) {
            iIndexOf = str.length();
        }
        return JmXmcSi.ivfTYNl(str, i11, iIndexOf - i11);
    }

    @Override // p065c1.Gyx10a
    public String eszJ2B0a() {
        StringBuilder sb2 = new StringBuilder(30);
        Gyx10a.eLbhX59K(this.eLbhX59K, sb2);
        Gyx10a.eLbhX59K(this.aXYSYCVY, sb2);
        return sb2.toString();
    }

    public String ivfTYNl() {
        return this.aXYSYCVY;
    }
}
