package M7;

import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public final CJRCommonNetworkCall.VerticalId aXYSYCVY;
    public final JQAVH dUI84;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final LNd998w ivfTYNl;
    public final String oZ7qYn;
    public final int osx7Pl0E;
    public final boolean zDWsfFRp;

    public AAnYcst(String screenName, CJRCommonNetworkCall.VerticalId verticalId, boolean z10, boolean z11, LNd998w popupID, int i10, JQAVH hostActivity, String str) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(popupID, "popupID");
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        this.eszJ2B0a = screenName;
        this.aXYSYCVY = verticalId;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        this.ivfTYNl = popupID;
        this.osx7Pl0E = i10;
        this.dUI84 = hostActivity;
        this.oZ7qYn = str;
    }

    public final JQAVH aXYSYCVY() {
        return this.dUI84;
    }

    public final boolean dUI84() {
        return this.eLbhX59K;
    }

    public final LNd998w eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY && this.eLbhX59K == aAnYcst.eLbhX59K && this.zDWsfFRp == aAnYcst.zDWsfFRp && this.ivfTYNl == aAnYcst.ivfTYNl && this.osx7Pl0E == aAnYcst.osx7Pl0E && this.dUI84 == aAnYcst.dUI84 && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn);
    }

    public final String eszJ2B0a() {
        return this.oZ7qYn;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode()) * 31) + Integer.hashCode(this.osx7Pl0E)) * 31) + this.dUI84.hashCode()) * 31;
        String str = this.oZ7qYn;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final boolean oZ7qYn() {
        return this.zDWsfFRp;
    }

    public final CJRCommonNetworkCall.VerticalId osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "PDSInQueueDataModel(screenName=" + this.eszJ2B0a + ", verticalId=" + this.aXYSYCVY + ", isMandatory=" + this.eLbhX59K + ", isOverruled=" + this.zDWsfFRp + ", popupID=" + this.ivfTYNl + ", popupPriority=" + this.osx7Pl0E + ", hostActivity=" + this.dUI84 + ", campaignId=" + this.oZ7qYn + ")";
    }

    public final int zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public /* synthetic */ AAnYcst(String str, CJRCommonNetworkCall.VerticalId verticalId, boolean z10, boolean z11, LNd998w lNd998w, int i10, JQAVH jqavh, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, verticalId, z10, z11, lNd998w, i10, jqavh, (i11 & 128) != 0 ? null : str2);
    }
}
