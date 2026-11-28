package p499qa;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI {
    public final int aXYSYCVY;
    public final String eszJ2B0a;

    public Lx1jI(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.eszJ2B0a = content;
        int length = content.length();
        int lowerCase = 0;
        for (int i10 = 0; i10 < length; i10++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(content.charAt(i10));
        }
        this.aXYSYCVY = lowerCase;
    }

    public boolean equals(Object obj) {
        String str;
        Lx1jI lx1jI = obj instanceof Lx1jI ? (Lx1jI) obj : null;
        return (lx1jI == null || (str = lx1jI.eszJ2B0a) == null || !StringsKt.equals(str, this.eszJ2B0a, true)) ? false : true;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return this.eszJ2B0a;
    }
}
