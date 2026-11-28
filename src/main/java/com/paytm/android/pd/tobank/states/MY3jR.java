package com.paytm.android.pd.tobank.states;

import com.paytm.network.utils.RedirectTrail;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements B3.MY3jR {
    public static final C1100MY3jR oyaOvpOs = new C1100MY3jR(null);
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean jAM6dcNA;
    public final boolean mTWLV;
    public final String oZ7qYn;
    public final ComposeList osx7Pl0E;
    public final p158f4.MY3jR q1ORKN;
    public final String qLLw0g;
    public final int rJCQt16;
    public final HicDZW rjljd6i;
    public final boolean rtsRj;
    public final ComposeList uTIfLNK0;
    public final ComposeList uYRSwDm;
    public final boolean yxejkub;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    /* JADX INFO: renamed from: com.paytm.android.pd.tobank.states.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1100MY3jR {
        public /* synthetic */ C1100MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a() {
            ComposeList.Companion companion = ComposeList.INSTANCE;
            return new MY3jR(null, null, null, null, true, companion.eszJ2B0a(CollectionsKt.emptyList()), "", "", Lx1jI.sMxPLer(), "", "", null, companion.eszJ2B0a(CollectionsKt.emptyList()), companion.eszJ2B0a(CollectionsKt.emptyList()), false, false, 0, true, false, null);
        }

        public C1100MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(String str, String str2, String str3, String str4, boolean z10, ComposeList composeList, String str5, String str6, HicDZW hicDZW, String str7, String str8, p158f4.MY3jR mY3jR, ComposeList composeList2, ComposeList composeList3, boolean z11, boolean z12, int i10, boolean z13, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, z10, composeList, str5, str6, hicDZW, str7, str8, mY3jR, composeList2, composeList3, z11, z12, i10, z13, z14);
    }

    public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, String str, String str2, String str3, String str4, boolean z10, ComposeList composeList, String str5, String str6, HicDZW hicDZW, String str7, String str8, p158f4.MY3jR mY3jR2, ComposeList composeList2, ComposeList composeList3, boolean z11, boolean z12, int i10, boolean z13, boolean z14, int i11, Object obj) {
        boolean z15;
        boolean z16;
        String str9 = (i11 & 1) != 0 ? mY3jR.eszJ2B0a : str;
        String str10 = (i11 & 2) != 0 ? mY3jR.aXYSYCVY : str2;
        String str11 = (i11 & 4) != 0 ? mY3jR.eLbhX59K : str3;
        String str12 = (i11 & 8) != 0 ? mY3jR.zDWsfFRp : str4;
        boolean z17 = (i11 & 16) != 0 ? mY3jR.ivfTYNl : z10;
        ComposeList composeList4 = (i11 & 32) != 0 ? mY3jR.osx7Pl0E : composeList;
        String str13 = (i11 & 64) != 0 ? mY3jR.dUI84 : str5;
        String str14 = (i11 & 128) != 0 ? mY3jR.oZ7qYn : str6;
        HicDZW hicDZW2 = (i11 & 256) != 0 ? mY3jR.rjljd6i : hicDZW;
        String str15 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? mY3jR.zPJpxWz : str7;
        String str16 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? mY3jR.qLLw0g : str8;
        p158f4.MY3jR mY3jR3 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? mY3jR.q1ORKN : mY3jR2;
        ComposeList composeList5 = (i11 & 4096) != 0 ? mY3jR.uTIfLNK0 : composeList2;
        ComposeList composeList6 = (i11 & 8192) != 0 ? mY3jR.uYRSwDm : composeList3;
        String str17 = str9;
        boolean z18 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? mY3jR.yxejkub : z11;
        boolean z19 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? mY3jR.mTWLV : z12;
        int i12 = (i11 & 65536) != 0 ? mY3jR.rJCQt16 : i10;
        boolean z20 = (i11 & 131072) != 0 ? mY3jR.jAM6dcNA : z13;
        if ((i11 & 262144) != 0) {
            z16 = z20;
            z15 = mY3jR.rtsRj;
        } else {
            z15 = z14;
            z16 = z20;
        }
        return mY3jR.eszJ2B0a(str17, str10, str11, str12, z17, composeList4, str13, str14, hicDZW2, str15, str16, mY3jR3, composeList5, composeList6, z18, z19, i12, z16, z15);
    }

    public final int dUI84() {
        return this.rJCQt16;
    }

    public final boolean eLbhX59K() {
        return this.yxejkub;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && this.ivfTYNl == mY3jR.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, mY3jR.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, mY3jR.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, mY3jR.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, mY3jR.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, mY3jR.uYRSwDm) && this.yxejkub == mY3jR.yxejkub && this.mTWLV == mY3jR.mTWLV && this.rJCQt16 == mY3jR.rJCQt16 && this.jAM6dcNA == mY3jR.jAM6dcNA && this.rtsRj == mY3jR.rtsRj;
    }

    public final MY3jR eszJ2B0a(String str, String str2, String str3, String str4, boolean z10, ComposeList ctaList, String recentText, String searchHintText, HicDZW recentChannelsList, String helpText, String settingText, p158f4.MY3jR mY3jR, ComposeList filters, ComposeList selfAccounts, boolean z11, boolean z12, int i10, boolean z13, boolean z14) {
        Intrinsics.checkNotNullParameter(ctaList, "ctaList");
        Intrinsics.checkNotNullParameter(recentText, "recentText");
        Intrinsics.checkNotNullParameter(searchHintText, "searchHintText");
        Intrinsics.checkNotNullParameter(recentChannelsList, "recentChannelsList");
        Intrinsics.checkNotNullParameter(helpText, "helpText");
        Intrinsics.checkNotNullParameter(settingText, "settingText");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(selfAccounts, "selfAccounts");
        return new MY3jR(str, str2, str3, str4, z10, ctaList, recentText, searchHintText, recentChannelsList, helpText, settingText, mY3jR, filters, selfAccounts, z11, z12, i10, z13, z14);
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zDWsfFRp;
        int iHashCode4 = (((((((((((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31) + this.rjljd6i.hashCode()) * 31) + this.zPJpxWz.hashCode()) * 31) + this.qLLw0g.hashCode()) * 31;
        p158f4.MY3jR mY3jR = this.q1ORKN;
        return ((((((((((((((iHashCode4 + (mY3jR != null ? mY3jR.hashCode() : 0)) * 31) + this.uTIfLNK0.hashCode()) * 31) + this.uYRSwDm.hashCode()) * 31) + Boolean.hashCode(this.yxejkub)) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + Integer.hashCode(this.rJCQt16)) * 31) + Boolean.hashCode(this.jAM6dcNA)) * 31) + Boolean.hashCode(this.rtsRj);
    }

    public final ComposeList ivfTYNl() {
        return this.uTIfLNK0;
    }

    public final boolean jAM6dcNA() {
        return this.rtsRj;
    }

    public final String mTWLV() {
        return this.eszJ2B0a;
    }

    public final HicDZW oZ7qYn() {
        return this.rjljd6i;
    }

    public final p158f4.MY3jR osx7Pl0E() {
        return this.q1ORKN;
    }

    public final String q1ORKN() {
        return this.oZ7qYn;
    }

    public final String qLLw0g() {
        return this.eLbhX59K;
    }

    public final boolean rJCQt16() {
        return this.ivfTYNl;
    }

    public final String rjljd6i() {
        return this.dUI84;
    }

    public final boolean rtsRj() {
        return this.mTWLV;
    }

    public String toString() {
        return "SPDToBankLanding(staticHeaderTitle=" + this.eszJ2B0a + ", staticHeaderLogo=" + this.aXYSYCVY + ", scrollingHeaderTitle=" + this.eLbhX59K + ", scrollingHeaderLogo=" + this.zDWsfFRp + ", isLoading=" + this.ivfTYNl + ", ctaList=" + this.osx7Pl0E + ", recentText=" + this.dUI84 + ", searchHintText=" + this.oZ7qYn + ", recentChannelsList=" + this.rjljd6i + ", helpText=" + this.zPJpxWz + ", settingText=" + this.qLLw0g + ", kebabMenuState=" + this.q1ORKN + ", filters=" + this.uTIfLNK0 + ", selfAccounts=" + this.uYRSwDm + ", allBanksFetched=" + this.yxejkub + ", isNewUi=" + this.mTWLV + ", maxCollapseItemCount=" + this.rJCQt16 + ", showPayCta=" + this.jAM6dcNA + ", isLongPressEnabled=" + this.rtsRj + ")";
    }

    public final ComposeList uTIfLNK0() {
        return this.uYRSwDm;
    }

    public final boolean uYRSwDm() {
        return this.jAM6dcNA;
    }

    public final String yxejkub() {
        return this.aXYSYCVY;
    }

    public final ComposeList zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public final String zPJpxWz() {
        return this.zDWsfFRp;
    }

    public MY3jR(String str, String str2, String str3, String str4, boolean z10, ComposeList composeList, String str5, String str6, HicDZW hicDZW, String str7, String str8, p158f4.MY3jR mY3jR, ComposeList composeList2, ComposeList composeList3, boolean z11, boolean z12, int i10, boolean z13, boolean z14) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = z10;
        this.osx7Pl0E = composeList;
        this.dUI84 = str5;
        this.oZ7qYn = str6;
        this.rjljd6i = hicDZW;
        this.zPJpxWz = str7;
        this.qLLw0g = str8;
        this.q1ORKN = mY3jR;
        this.uTIfLNK0 = composeList2;
        this.uYRSwDm = composeList3;
        this.yxejkub = z11;
        this.mTWLV = z12;
        this.rJCQt16 = i10;
        this.jAM6dcNA = z13;
        this.rtsRj = z14;
    }
}
