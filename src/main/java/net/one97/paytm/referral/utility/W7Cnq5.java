package net.one97.paytm.referral.utility;

import androidx.navigation.internal.BX.meAnPBps;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final boolean q1ORKN;
    public final String qLLw0g;
    public final String rjljd6i;
    public final String uTIfLNK0;
    public final String zDWsfFRp;
    public final boolean zPJpxWz;

    public W7Cnq5(String str, String str2, String str3, String str4, String contactNo, String verticleName, String group, String referralStoreFrontUrl, String storeFrontAction, boolean z10, String tncWebUrl, boolean z11, String source) {
        Intrinsics.checkNotNullParameter(contactNo, "contactNo");
        Intrinsics.checkNotNullParameter(verticleName, "verticleName");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(referralStoreFrontUrl, "referralStoreFrontUrl");
        Intrinsics.checkNotNullParameter(storeFrontAction, "storeFrontAction");
        Intrinsics.checkNotNullParameter(tncWebUrl, "tncWebUrl");
        Intrinsics.checkNotNullParameter(source, "source");
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = contactNo;
        this.osx7Pl0E = verticleName;
        this.dUI84 = group;
        this.oZ7qYn = referralStoreFrontUrl;
        this.rjljd6i = storeFrontAction;
        this.zPJpxWz = z10;
        this.qLLw0g = tncWebUrl;
        this.q1ORKN = z11;
        this.uTIfLNK0 = source;
    }

    public final String aXYSYCVY() {
        return this.dUI84;
    }

    public final String dUI84() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, w7Cnq5.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, w7Cnq5.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, w7Cnq5.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, w7Cnq5.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, w7Cnq5.dUI84) && Intrinsics.areEqual(this.oZ7qYn, w7Cnq5.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, w7Cnq5.rjljd6i) && this.zPJpxWz == w7Cnq5.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, w7Cnq5.qLLw0g) && this.q1ORKN == w7Cnq5.q1ORKN && Intrinsics.areEqual(this.uTIfLNK0, w7Cnq5.uTIfLNK0);
    }

    public final String eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zDWsfFRp;
        return ((((((((((((((((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31) + this.rjljd6i.hashCode()) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + this.qLLw0g.hashCode()) * 31) + Boolean.hashCode(this.q1ORKN)) * 31) + this.uTIfLNK0.hashCode();
    }

    public final boolean ivfTYNl() {
        return this.zPJpxWz;
    }

    public final String oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final String osx7Pl0E() {
        return this.uTIfLNK0;
    }

    public final String rjljd6i() {
        return this.osx7Pl0E;
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final boolean zPJpxWz() {
        return this.q1ORKN;
    }

    public String toString() {
        return "ReferralLinkParams(tag=" + this.eszJ2B0a + ", utmSource=" + this.aXYSYCVY + ", campaignId=" + this.eLbhX59K + ", screenTag=" + this.zDWsfFRp + ", contactNo=" + this.ivfTYNl + ", verticleName=" + this.osx7Pl0E + ", group=" + this.dUI84 + ", referralStoreFrontUrl=" + this.oZ7qYn + ", storeFrontAction=" + this.rjljd6i + meAnPBps.kPSUccO + this.zPJpxWz + ", tncWebUrl=" + this.qLLw0g + ", isMC=" + this.q1ORKN + ", source=" + this.uTIfLNK0 + ")";
    }
}
