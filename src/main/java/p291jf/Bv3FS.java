package p291jf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.transaction.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Bv3FS {
    public final Gyx10a aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final String zDWsfFRp;

    public Bv3FS(String promoMessage, Gyx10a offerStatus, boolean z10, String campaignId, boolean z11) {
        Intrinsics.checkNotNullParameter(promoMessage, "promoMessage");
        Intrinsics.checkNotNullParameter(offerStatus, "offerStatus");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        this.eszJ2B0a = promoMessage;
        this.aXYSYCVY = offerStatus;
        this.eLbhX59K = z10;
        this.zDWsfFRp = campaignId;
        this.ivfTYNl = z11;
    }

    public final Gyx10a aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, bv3FS.eszJ2B0a) && this.aXYSYCVY == bv3FS.aXYSYCVY && this.eLbhX59K == bv3FS.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, bv3FS.zDWsfFRp) && this.ivfTYNl == bv3FS.ivfTYNl;
    }

    public final String eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Boolean.hashCode(this.ivfTYNl);
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "InstrumentPromo(promoMessage=" + this.eszJ2B0a + ", offerStatus=" + this.aXYSYCVY + ", showIneligibleOffer=" + this.eLbhX59K + ", campaignId=" + this.zDWsfFRp + ", renderAppliedAsEligible=" + this.ivfTYNl + ")";
    }

    public final boolean zDWsfFRp() {
        return this.ivfTYNl;
    }

    public /* synthetic */ Bv3FS(String str, Gyx10a gyx10a, boolean z10, String str2, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, gyx10a, z10, str2, (i10 & 16) != 0 ? false : z11);
    }
}
