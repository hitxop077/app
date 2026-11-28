package p475pg;

import com.paytm.network.utils.ErrorUtility;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Gyx10a {
    public final String aXYSYCVY;
    public String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public String oZ7qYn;
    public final int osx7Pl0E;
    public String rjljd6i;
    public final String zDWsfFRp;

    public Gyx10a(String flowName, String screenName, String customMessage, String errorMsg, String uri, int i10, String verticalName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        this.eszJ2B0a = flowName;
        this.aXYSYCVY = screenName;
        this.eLbhX59K = customMessage;
        this.zDWsfFRp = errorMsg;
        this.ivfTYNl = uri;
        this.osx7Pl0E = i10;
        this.dUI84 = verticalName;
    }

    public final String aXYSYCVY() {
        return this.rjljd6i;
    }

    public final String dUI84() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Gyx10a)) {
            return false;
        }
        Gyx10a gyx10a = (Gyx10a) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gyx10a.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gyx10a.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gyx10a.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, gyx10a.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, gyx10a.ivfTYNl) && this.osx7Pl0E == gyx10a.osx7Pl0E && Intrinsics.areEqual(this.dUI84, gyx10a.dUI84);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + Integer.hashCode(this.osx7Pl0E)) * 31) + this.dUI84.hashCode();
    }

    public final String ivfTYNl() {
        return this.oZ7qYn;
    }

    public final String oZ7qYn() {
        return this.ivfTYNl;
    }

    public final int osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final String rjljd6i() {
        return this.dUI84;
    }

    public String toString() {
        return "HawkEyeModel(flowName=" + this.eszJ2B0a + ", screenName=" + this.aXYSYCVY + ", customMessage=" + this.eLbhX59K + ", errorMsg=" + this.zDWsfFRp + ", uri=" + this.ivfTYNl + ", responseCode=" + this.osx7Pl0E + ", verticalName=" + this.dUI84 + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ Gyx10a(String str, String str2, String str3, String str4, String str5, int i10, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? "" : str5, (i11 & 32) != 0 ? 200 : i10, (i11 & 64) != 0 ? ErrorUtility.AUTH : str6);
    }

    public /* synthetic */ Gyx10a(String str, String str2, String str3, String str4, String str5, int i10, String str6, String str7, String str8, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? "" : str5, (i11 & 32) != 0 ? 200 : i10, (i11 & 64) != 0 ? ErrorUtility.AUTH : str6, (i11 & 128) != 0 ? null : str7, (i11 & 256) != 0 ? null : str8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Gyx10a(String flowName, String screenName, String customMessage, String errorMsg, String uri, int i10, String verticalName, String str, String str2) {
        this(flowName, screenName, customMessage, errorMsg, uri, i10, verticalName);
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        this.oZ7qYn = str;
        this.rjljd6i = str2;
    }
}
