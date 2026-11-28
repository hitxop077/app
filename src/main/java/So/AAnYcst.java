package So;

import android.text.Spannable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst {
    public final Spannable aXYSYCVY;
    public boolean eLbhX59K;
    public final String eszJ2B0a;

    public AAnYcst(String ipoHeader, Spannable ipoSubHeader, boolean z10) {
        Intrinsics.checkNotNullParameter(ipoHeader, "ipoHeader");
        Intrinsics.checkNotNullParameter(ipoSubHeader, "ipoSubHeader");
        this.eszJ2B0a = ipoHeader;
        this.aXYSYCVY = ipoSubHeader;
        this.eLbhX59K = z10;
    }

    public final Spannable aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && this.eLbhX59K == aAnYcst.eLbhX59K;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K);
    }

    public String toString() {
        String str = this.eszJ2B0a;
        Spannable spannable = this.aXYSYCVY;
        return "IPOHeaderModel(ipoHeader=" + str + ", ipoSubHeader=" + ((Object) spannable) + ", showSetUp=" + this.eLbhX59K + ")";
    }
}
