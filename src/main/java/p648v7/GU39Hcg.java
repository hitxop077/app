package p648v7;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class GU39Hcg {
    public final int aXYSYCVY;
    public final String dUI84;
    public final long eLbhX59K;
    public final int eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final String q1ORKN;
    public final String qLLw0g;
    public final boolean rjljd6i;
    public final String uTIfLNK0;
    public final String zDWsfFRp;
    public final boolean zPJpxWz;

    public GU39Hcg(int i10, int i11, long j10, String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, String str6, String str7, String str8) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = j10;
        this.zDWsfFRp = str;
        this.ivfTYNl = str2;
        this.osx7Pl0E = str3;
        this.dUI84 = str4;
        this.oZ7qYn = str5;
        this.rjljd6i = z10;
        this.zPJpxWz = z11;
        this.qLLw0g = str6;
        this.q1ORKN = str7;
        this.uTIfLNK0 = str8;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final long dUI84() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.qLLw0g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return this.eszJ2B0a == gU39Hcg.eszJ2B0a && this.aXYSYCVY == gU39Hcg.aXYSYCVY && this.eLbhX59K == gU39Hcg.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, gU39Hcg.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, gU39Hcg.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, gU39Hcg.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, gU39Hcg.dUI84) && Intrinsics.areEqual(this.oZ7qYn, gU39Hcg.oZ7qYn) && this.rjljd6i == gU39Hcg.rjljd6i && this.zPJpxWz == gU39Hcg.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, gU39Hcg.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, gU39Hcg.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, gU39Hcg.uTIfLNK0);
    }

    public final String eszJ2B0a() {
        return this.oZ7qYn;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K)) * 31;
        String str = this.zDWsfFRp;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.osx7Pl0E;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dUI84;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.oZ7qYn;
        int iHashCode6 = (((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.rjljd6i)) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31;
        String str6 = this.qLLw0g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.q1ORKN;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.uTIfLNK0;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.q1ORKN;
    }

    public final String oZ7qYn() {
        return this.dUI84;
    }

    public final int osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final boolean q1ORKN() {
        return this.zPJpxWz;
    }

    public final String qLLw0g() {
        return this.osx7Pl0E;
    }

    public final String rjljd6i() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "ImgLibHawkeyeEvents(responseCode=" + this.eszJ2B0a + ", responseSize=" + this.aXYSYCVY + ", responseTime=" + this.eLbhX59K + ", exception=" + this.zDWsfFRp + ", uri=" + this.ivfTYNl + ", verticalName=" + this.osx7Pl0E + ", screenName=" + this.dUI84 + ", customModel=" + this.oZ7qYn + ", isOldGlideImpl=" + this.rjljd6i + ", isCacheHit=" + this.zPJpxWz + ", requestMimeType=" + this.qLLw0g + ", responseMimeType=" + this.q1ORKN + ", verticalIdentifier=" + this.uTIfLNK0 + ")";
    }

    public final boolean uTIfLNK0() {
        return this.rjljd6i;
    }

    public final int zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public final String zPJpxWz() {
        return this.uTIfLNK0;
    }

    public /* synthetic */ GU39Hcg(int i10, int i11, long j10, String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, String str6, String str7, String str8, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? 0L : j10, (i12 & 8) != 0 ? null : str, (i12 & 16) != 0 ? null : str2, (i12 & 32) != 0 ? null : str3, (i12 & 64) != 0 ? null : str4, (i12 & 128) != 0 ? "" : str5, (i12 & 256) != 0 ? false : z10, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? z11 : false, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "NF" : str6, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0 ? str7 : "NF", (i12 & 4096) != 0 ? null : str8);
    }
}
