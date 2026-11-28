package p409na;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS {
    public final String aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;

    public Bv3FS(String name, String value, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.eszJ2B0a = name;
        this.aXYSYCVY = value;
        this.eLbhX59K = z10;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return StringsKt.equals(bv3FS.eszJ2B0a, this.eszJ2B0a, true) && StringsKt.equals(bv3FS.aXYSYCVY, this.aXYSYCVY, true);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.aXYSYCVY.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return iHashCode + (iHashCode * 31) + lowerCase2.hashCode();
    }

    public String toString() {
        return "HeaderValueParam(name=" + this.eszJ2B0a + ", value=" + this.aXYSYCVY + ", escapeValue=" + this.eLbhX59K + ')';
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Bv3FS(String name, String value) {
        this(name, value, false);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
