package androidx.compose.ui.semantics;

import kotlin.Function;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public final Function aXYSYCVY;
    public final String eszJ2B0a;

    public MY3jR(String str, Function function) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = function;
    }

    public final String aXYSYCVY() {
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
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
    }

    public final Function eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Function function = this.aXYSYCVY;
        return iHashCode + (function != null ? function.hashCode() : 0);
    }

    public String toString() {
        return "AccessibilityAction(label=" + this.eszJ2B0a + ", action=" + this.aXYSYCVY + ')';
    }
}
