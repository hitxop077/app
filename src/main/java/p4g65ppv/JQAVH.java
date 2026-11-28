package p4g65ppv;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH {
    public static final JQAVH aXYSYCVY = eszJ2B0a(new Locale[0]);
    public final Lx1jI eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static LocaleList eszJ2B0a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static final Locale[] eszJ2B0a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        public static Locale eszJ2B0a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    public JQAVH(Lx1jI lx1jI) {
        this.eszJ2B0a = lx1jI;
    }

    public static JQAVH aXYSYCVY(String str) {
        if (str == null || str.isEmpty()) {
            return zDWsfFRp();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            localeArr[i10] = MY3jR.eszJ2B0a(strArrSplit[i10]);
        }
        return eszJ2B0a(localeArr);
    }

    public static JQAVH eszJ2B0a(Locale... localeArr) {
        return rjljd6i(AAnYcst.eszJ2B0a(localeArr));
    }

    public static JQAVH rjljd6i(LocaleList localeList) {
        return new JQAVH(new Bv3FS(localeList));
    }

    public static JQAVH zDWsfFRp() {
        return aXYSYCVY;
    }

    public String dUI84() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public Locale eLbhX59K(int i10) {
        return this.eszJ2B0a.get(i10);
    }

    public boolean equals(Object obj) {
        return (obj instanceof JQAVH) && this.eszJ2B0a.equals(((JQAVH) obj).eszJ2B0a);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public boolean ivfTYNl() {
        return this.eszJ2B0a.isEmpty();
    }

    public Object oZ7qYn() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public int osx7Pl0E() {
        return this.eszJ2B0a.size();
    }

    public String toString() {
        return this.eszJ2B0a.toString();
    }
}
