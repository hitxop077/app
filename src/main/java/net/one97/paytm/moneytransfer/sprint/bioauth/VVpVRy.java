package net.one97.paytm.moneytransfer.sprint.bioauth;

import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class VVpVRy {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final String q1ORKN;
    public final ArrayList qLLw0g;
    public final String rjljd6i;
    public final String uTIfLNK0;
    public final String uYRSwDm;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    public VVpVRy(String bankName, String bankLogoUrl, String badgeText, String str, String accountRefId, String virtualAddress, String pspName, String screenName, String bioAuthRef, String str2, ArrayList credsAllowed, String clAmount, String str3, String str4) {
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(bankLogoUrl, "bankLogoUrl");
        Intrinsics.checkNotNullParameter(badgeText, "badgeText");
        Intrinsics.checkNotNullParameter(accountRefId, "accountRefId");
        Intrinsics.checkNotNullParameter(virtualAddress, "virtualAddress");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(bioAuthRef, "bioAuthRef");
        Intrinsics.checkNotNullParameter(credsAllowed, "credsAllowed");
        Intrinsics.checkNotNullParameter(clAmount, "clAmount");
        this.eszJ2B0a = bankName;
        this.aXYSYCVY = bankLogoUrl;
        this.eLbhX59K = badgeText;
        this.zDWsfFRp = str;
        this.ivfTYNl = accountRefId;
        this.osx7Pl0E = virtualAddress;
        this.dUI84 = pspName;
        this.oZ7qYn = screenName;
        this.rjljd6i = bioAuthRef;
        this.zPJpxWz = str2;
        this.qLLw0g = credsAllowed;
        this.q1ORKN = clAmount;
        this.uTIfLNK0 = str3;
        this.uYRSwDm = str4;
    }

    public final String aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final String dUI84() {
        return this.zPJpxWz;
    }

    public final String eLbhX59K() {
        return this.uYRSwDm;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, vVpVRy.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, vVpVRy.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, vVpVRy.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, vVpVRy.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, vVpVRy.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, vVpVRy.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, vVpVRy.dUI84) && Intrinsics.areEqual(this.oZ7qYn, vVpVRy.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, vVpVRy.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, vVpVRy.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, vVpVRy.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, vVpVRy.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, vVpVRy.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, vVpVRy.uYRSwDm);
    }

    public final String eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
        String str = this.zDWsfFRp;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31) + this.rjljd6i.hashCode()) * 31;
        String str2 = this.zPJpxWz;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.qLLw0g.hashCode()) * 31) + this.q1ORKN.hashCode()) * 31;
        String str3 = this.uTIfLNK0;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.uYRSwDm;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final String oZ7qYn() {
        return this.rjljd6i;
    }

    public final String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final String q1ORKN() {
        return this.dUI84;
    }

    public final String qLLw0g() {
        return this.uTIfLNK0;
    }

    public final String rjljd6i() {
        return this.q1ORKN;
    }

    public String toString() {
        return "BioActivationSheetClientParams(bankName=" + this.eszJ2B0a + ", bankLogoUrl=" + this.aXYSYCVY + ", badgeText=" + this.eLbhX59K + ", accountDisplay=" + this.zDWsfFRp + ", accountRefId=" + this.ivfTYNl + ", virtualAddress=" + this.osx7Pl0E + ", pspName=" + this.dUI84 + ", screenName=" + this.oZ7qYn + ", bioAuthRef=" + this.rjljd6i + ", bankTcUrl=" + this.zPJpxWz + ", credsAllowed=" + this.qLLw0g + ", clAmount=" + this.q1ORKN + ", flowType=" + this.uTIfLNK0 + ", amount=" + this.uYRSwDm + ")";
    }

    public final String uTIfLNK0() {
        return this.oZ7qYn;
    }

    public final String uYRSwDm() {
        return this.osx7Pl0E;
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final ArrayList zPJpxWz() {
        return this.qLLw0g;
    }

    public /* synthetic */ VVpVRy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, ArrayList arrayList, String str11, String str12, String str13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i10 & 64) != 0 ? "" : str7, str8, (i10 & 256) != 0 ? "" : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? new ArrayList() : arrayList, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? "0" : str11, (i10 & 4096) != 0 ? null : str12, (i10 & 8192) != 0 ? null : str13);
    }
}
