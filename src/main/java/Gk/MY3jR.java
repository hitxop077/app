package Gk;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public final boolean aXYSYCVY;
    public final Function0 eLbhX59K;
    public final String eszJ2B0a;

    public MY3jR(String textContent, boolean z10, Function0 onClick) {
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.eszJ2B0a = textContent;
        this.aXYSYCVY = z10;
        this.eLbhX59K = onClick;
    }

    public final Function0 aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
    }

    public final boolean eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "IfscCta(textContent=" + this.eszJ2B0a + ", dividerVisibility=" + this.aXYSYCVY + ", onClick=" + this.eLbhX59K + ")";
    }
}
