package Y2;

import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.network.utils.RedirectTrail;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 implements com.paytm.android.chat.base.JQAVH {
    public static final MY3jR hOK23P5 = new MY3jR(null);
    public final PayButtonView.Type aNB31q;
    public final GMtmhHQ aXYSYCVY;
    public final boolean bsO5Vo;
    public final String c1pvtY;
    public final boolean ceTXybVl;
    public final ComposeList d3penA;
    public final String dUI84;
    public final com.paytm.android.chat.usecase.onboarding.RFQ3AA8 eImdmIyv;
    public final boolean eLbhX59K;
    public final IMpOqqn eTQUrp;
    public final boolean egsKh;
    public final boolean eszJ2B0a;
    public final boolean f4bPf;
    public final int fIz14cTt;
    public final String fk0tr;
    public final boolean gA0EO;
    public final String ivfTYNl;
    public final boolean jAM6dcNA;
    public final boolean jdF33N;
    public final GU39Hcg m7KrVcu;
    public final boolean mK94T;
    public final com.paytm.android.chat.viewmodels.N1vNRFSd mTWLV;
    public final boolean myMyVU;
    public final boolean n84TFkA9;
    public final RkdvoZ nyeBEo;
    public final String oZ7qYn;
    public final int osx7Pl0E;
    public final boolean oyaOvpOs;
    public final boolean q1ORKN;
    public final String qLLw0g;
    public final U080F rJCQt16;
    public final String rjljd6i;
    public final boolean rrOpSI;
    public final boolean rtsRj;
    public final boolean sMxPLer;
    public final String sVizei;
    public final androidx.compose.ui.text.LNd998w sgXstV;
    public final boolean uTIfLNK0;
    public final com.paytm.android.chat.viewmodels.N1vNRFSd uYRSwDm;
    public final PGzD6265 wtGiK9b;
    public final boolean ydGaB1bU;
    public final com.paytm.android.chat.viewmodels.N1vNRFSd yxejkub;
    public final boolean z3luKc;
    public final boolean zDWsfFRp;
    public final int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 eszJ2B0a() {
            return new W7Cnq5(false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -1, 16383, null);
        }

        public MY3jR() {
        }
    }

    public W7Cnq5(boolean z10, GMtmhHQ uiPagingData, boolean z11, boolean z12, String str, int i10, String str2, String str3, String str4, int i11, String hintText, boolean z13, boolean z14, LksRT6 lksRT6, com.paytm.android.chat.viewmodels.N1vNRFSd onBoardingPayState, com.paytm.android.chat.viewmodels.N1vNRFSd onBoardingSecondaryPayState, com.paytm.android.chat.viewmodels.N1vNRFSd bottomBarPayState, U080F u080f, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, String str5, com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8, boolean z21, IMpOqqn iMpOqqn, RkdvoZ rkdvoZ, PGzD6265 pGzD6265, boolean z22, boolean z23, String toolBarSubTitle, boolean z24, boolean z25, boolean z26, ComposeList bottomBarMenuItems, boolean z27, boolean z28, androidx.compose.ui.text.LNd998w unblockHint, boolean z29, PayButtonView.Type ctaType, int i12, String messageIdToScroll, GU39Hcg collectIntentNoteData, boolean z30) {
        Intrinsics.checkNotNullParameter(uiPagingData, "uiPagingData");
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        Intrinsics.checkNotNullParameter(onBoardingPayState, "onBoardingPayState");
        Intrinsics.checkNotNullParameter(onBoardingSecondaryPayState, "onBoardingSecondaryPayState");
        Intrinsics.checkNotNullParameter(bottomBarPayState, "bottomBarPayState");
        Intrinsics.checkNotNullParameter(toolBarSubTitle, "toolBarSubTitle");
        Intrinsics.checkNotNullParameter(bottomBarMenuItems, "bottomBarMenuItems");
        Intrinsics.checkNotNullParameter(unblockHint, "unblockHint");
        Intrinsics.checkNotNullParameter(ctaType, "ctaType");
        Intrinsics.checkNotNullParameter(messageIdToScroll, "messageIdToScroll");
        Intrinsics.checkNotNullParameter(collectIntentNoteData, "collectIntentNoteData");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = uiPagingData;
        this.eLbhX59K = z11;
        this.zDWsfFRp = z12;
        this.ivfTYNl = str;
        this.osx7Pl0E = i10;
        this.dUI84 = str2;
        this.oZ7qYn = str3;
        this.rjljd6i = str4;
        this.zPJpxWz = i11;
        this.qLLw0g = hintText;
        this.q1ORKN = z13;
        this.uTIfLNK0 = z14;
        this.uYRSwDm = onBoardingPayState;
        this.yxejkub = onBoardingSecondaryPayState;
        this.mTWLV = bottomBarPayState;
        this.rJCQt16 = u080f;
        this.jAM6dcNA = z15;
        this.rtsRj = z16;
        this.oyaOvpOs = z17;
        this.n84TFkA9 = z18;
        this.bsO5Vo = z19;
        this.sMxPLer = z20;
        this.c1pvtY = str5;
        this.eImdmIyv = rfq3aa8;
        this.mK94T = z21;
        this.eTQUrp = iMpOqqn;
        this.nyeBEo = rkdvoZ;
        this.wtGiK9b = pGzD6265;
        this.jdF33N = z22;
        this.gA0EO = z23;
        this.fk0tr = toolBarSubTitle;
        this.z3luKc = z24;
        this.egsKh = z25;
        this.ceTXybVl = z26;
        this.d3penA = bottomBarMenuItems;
        this.f4bPf = z27;
        this.myMyVU = z28;
        this.sgXstV = unblockHint;
        this.ydGaB1bU = z29;
        this.aNB31q = ctaType;
        this.fIz14cTt = i12;
        this.sVizei = messageIdToScroll;
        this.m7KrVcu = collectIntentNoteData;
        this.rrOpSI = z30;
    }

    public static /* synthetic */ W7Cnq5 aXYSYCVY(W7Cnq5 w7Cnq5, boolean z10, GMtmhHQ gMtmhHQ, boolean z11, boolean z12, String str, int i10, String str2, String str3, String str4, int i11, String str5, boolean z13, boolean z14, LksRT6 lksRT6, com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd, com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd2, com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd3, U080F u080f, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, String str6, com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8, boolean z21, IMpOqqn iMpOqqn, RkdvoZ rkdvoZ, PGzD6265 pGzD6265, boolean z22, boolean z23, String str7, boolean z24, boolean z25, boolean z26, ComposeList composeList, boolean z27, boolean z28, androidx.compose.ui.text.LNd998w lNd998w, boolean z29, PayButtonView.Type type, int i12, String str8, GU39Hcg gU39Hcg, boolean z30, int i13, int i14, Object obj) {
        LksRT6 lksRT7;
        boolean z31 = (i13 & 1) != 0 ? w7Cnq5.eszJ2B0a : z10;
        GMtmhHQ gMtmhHQ2 = (i13 & 2) != 0 ? w7Cnq5.aXYSYCVY : gMtmhHQ;
        boolean z32 = (i13 & 4) != 0 ? w7Cnq5.eLbhX59K : z11;
        boolean z33 = (i13 & 8) != 0 ? w7Cnq5.zDWsfFRp : z12;
        String str9 = (i13 & 16) != 0 ? w7Cnq5.ivfTYNl : str;
        int i15 = (i13 & 32) != 0 ? w7Cnq5.osx7Pl0E : i10;
        String str10 = (i13 & 64) != 0 ? w7Cnq5.dUI84 : str2;
        String str11 = (i13 & 128) != 0 ? w7Cnq5.oZ7qYn : str3;
        String str12 = (i13 & 256) != 0 ? w7Cnq5.rjljd6i : str4;
        int i16 = (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? w7Cnq5.zPJpxWz : i11;
        String str13 = (i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? w7Cnq5.qLLw0g : str5;
        boolean z34 = (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? w7Cnq5.q1ORKN : z13;
        boolean z35 = (i13 & 4096) != 0 ? w7Cnq5.uTIfLNK0 : z14;
        boolean z36 = z31;
        if ((i13 & 8192) != 0) {
            w7Cnq5.getClass();
            lksRT7 = null;
        } else {
            lksRT7 = lksRT6;
        }
        return w7Cnq5.eszJ2B0a(z36, gMtmhHQ2, z32, z33, str9, i15, str10, str11, str12, i16, str13, z34, z35, lksRT7, (i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? w7Cnq5.uYRSwDm : n1vNRFSd, (i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? w7Cnq5.yxejkub : n1vNRFSd2, (i13 & 65536) != 0 ? w7Cnq5.mTWLV : n1vNRFSd3, (i13 & 131072) != 0 ? w7Cnq5.rJCQt16 : u080f, (i13 & 262144) != 0 ? w7Cnq5.jAM6dcNA : z15, (i13 & 524288) != 0 ? w7Cnq5.rtsRj : z16, (i13 & 1048576) != 0 ? w7Cnq5.oyaOvpOs : z17, (i13 & 2097152) != 0 ? w7Cnq5.n84TFkA9 : z18, (i13 & 4194304) != 0 ? w7Cnq5.bsO5Vo : z19, (i13 & 8388608) != 0 ? w7Cnq5.sMxPLer : z20, (i13 & 16777216) != 0 ? w7Cnq5.c1pvtY : str6, (i13 & 33554432) != 0 ? w7Cnq5.eImdmIyv : rfq3aa8, (i13 & 67108864) != 0 ? w7Cnq5.mK94T : z21, (i13 & 134217728) != 0 ? w7Cnq5.eTQUrp : iMpOqqn, (i13 & 268435456) != 0 ? w7Cnq5.nyeBEo : rkdvoZ, (i13 & 536870912) != 0 ? w7Cnq5.wtGiK9b : pGzD6265, (i13 & 1073741824) != 0 ? w7Cnq5.jdF33N : z22, (i13 & Integer.MIN_VALUE) != 0 ? w7Cnq5.gA0EO : z23, (i14 & 1) != 0 ? w7Cnq5.fk0tr : str7, (i14 & 2) != 0 ? w7Cnq5.z3luKc : z24, (i14 & 4) != 0 ? w7Cnq5.egsKh : z25, (i14 & 8) != 0 ? w7Cnq5.ceTXybVl : z26, (i14 & 16) != 0 ? w7Cnq5.d3penA : composeList, (i14 & 32) != 0 ? w7Cnq5.f4bPf : z27, (i14 & 64) != 0 ? w7Cnq5.myMyVU : z28, (i14 & 128) != 0 ? w7Cnq5.sgXstV : lNd998w, (i14 & 256) != 0 ? w7Cnq5.ydGaB1bU : z29, (i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? w7Cnq5.aNB31q : type, (i14 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? w7Cnq5.fIz14cTt : i12, (i14 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? w7Cnq5.sVizei : str8, (i14 & 4096) != 0 ? w7Cnq5.m7KrVcu : gU39Hcg, (i14 & 8192) != 0 ? w7Cnq5.rrOpSI : z30);
    }

    public final boolean bsO5Vo() {
        return this.mK94T;
    }

    public final boolean c1pvtY() {
        return this.ceTXybVl;
    }

    public final boolean ceTXybVl() {
        return this.ydGaB1bU;
    }

    public final boolean d3penA() {
        return this.q1ORKN;
    }

    public final GU39Hcg dUI84() {
        return this.m7KrVcu;
    }

    public final boolean eImdmIyv() {
        return this.sMxPLer;
    }

    public final String eLbhX59K() {
        return this.c1pvtY;
    }

    public final String eTQUrp() {
        return this.ivfTYNl;
    }

    public final boolean egsKh() {
        return this.f4bPf;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return this.eszJ2B0a == w7Cnq5.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && this.eLbhX59K == w7Cnq5.eLbhX59K && this.zDWsfFRp == w7Cnq5.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, w7Cnq5.ivfTYNl) && this.osx7Pl0E == w7Cnq5.osx7Pl0E && Intrinsics.areEqual(this.dUI84, w7Cnq5.dUI84) && Intrinsics.areEqual(this.oZ7qYn, w7Cnq5.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, w7Cnq5.rjljd6i) && this.zPJpxWz == w7Cnq5.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, w7Cnq5.qLLw0g) && this.q1ORKN == w7Cnq5.q1ORKN && this.uTIfLNK0 == w7Cnq5.uTIfLNK0 && Intrinsics.areEqual((Object) null, (Object) null) && this.uYRSwDm == w7Cnq5.uYRSwDm && this.yxejkub == w7Cnq5.yxejkub && this.mTWLV == w7Cnq5.mTWLV && Intrinsics.areEqual(this.rJCQt16, w7Cnq5.rJCQt16) && this.jAM6dcNA == w7Cnq5.jAM6dcNA && this.rtsRj == w7Cnq5.rtsRj && this.oyaOvpOs == w7Cnq5.oyaOvpOs && this.n84TFkA9 == w7Cnq5.n84TFkA9 && this.bsO5Vo == w7Cnq5.bsO5Vo && this.sMxPLer == w7Cnq5.sMxPLer && Intrinsics.areEqual(this.c1pvtY, w7Cnq5.c1pvtY) && Intrinsics.areEqual(this.eImdmIyv, w7Cnq5.eImdmIyv) && this.mK94T == w7Cnq5.mK94T && Intrinsics.areEqual(this.eTQUrp, w7Cnq5.eTQUrp) && Intrinsics.areEqual(this.nyeBEo, w7Cnq5.nyeBEo) && Intrinsics.areEqual(this.wtGiK9b, w7Cnq5.wtGiK9b) && this.jdF33N == w7Cnq5.jdF33N && this.gA0EO == w7Cnq5.gA0EO && Intrinsics.areEqual(this.fk0tr, w7Cnq5.fk0tr) && this.z3luKc == w7Cnq5.z3luKc && this.egsKh == w7Cnq5.egsKh && this.ceTXybVl == w7Cnq5.ceTXybVl && Intrinsics.areEqual(this.d3penA, w7Cnq5.d3penA) && this.f4bPf == w7Cnq5.f4bPf && this.myMyVU == w7Cnq5.myMyVU && Intrinsics.areEqual(this.sgXstV, w7Cnq5.sgXstV) && this.ydGaB1bU == w7Cnq5.ydGaB1bU && this.aNB31q == w7Cnq5.aNB31q && this.fIz14cTt == w7Cnq5.fIz14cTt && Intrinsics.areEqual(this.sVizei, w7Cnq5.sVizei) && Intrinsics.areEqual(this.m7KrVcu, w7Cnq5.m7KrVcu) && this.rrOpSI == w7Cnq5.rrOpSI;
    }

    public final W7Cnq5 eszJ2B0a(boolean z10, GMtmhHQ uiPagingData, boolean z11, boolean z12, String str, int i10, String str2, String str3, String str4, int i11, String hintText, boolean z13, boolean z14, LksRT6 lksRT6, com.paytm.android.chat.viewmodels.N1vNRFSd onBoardingPayState, com.paytm.android.chat.viewmodels.N1vNRFSd onBoardingSecondaryPayState, com.paytm.android.chat.viewmodels.N1vNRFSd bottomBarPayState, U080F u080f, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, String str5, com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8, boolean z21, IMpOqqn iMpOqqn, RkdvoZ rkdvoZ, PGzD6265 pGzD6265, boolean z22, boolean z23, String toolBarSubTitle, boolean z24, boolean z25, boolean z26, ComposeList bottomBarMenuItems, boolean z27, boolean z28, androidx.compose.ui.text.LNd998w unblockHint, boolean z29, PayButtonView.Type ctaType, int i12, String messageIdToScroll, GU39Hcg collectIntentNoteData, boolean z30) {
        Intrinsics.checkNotNullParameter(uiPagingData, "uiPagingData");
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        Intrinsics.checkNotNullParameter(onBoardingPayState, "onBoardingPayState");
        Intrinsics.checkNotNullParameter(onBoardingSecondaryPayState, "onBoardingSecondaryPayState");
        Intrinsics.checkNotNullParameter(bottomBarPayState, "bottomBarPayState");
        Intrinsics.checkNotNullParameter(toolBarSubTitle, "toolBarSubTitle");
        Intrinsics.checkNotNullParameter(bottomBarMenuItems, "bottomBarMenuItems");
        Intrinsics.checkNotNullParameter(unblockHint, "unblockHint");
        Intrinsics.checkNotNullParameter(ctaType, "ctaType");
        Intrinsics.checkNotNullParameter(messageIdToScroll, "messageIdToScroll");
        Intrinsics.checkNotNullParameter(collectIntentNoteData, "collectIntentNoteData");
        return new W7Cnq5(z10, uiPagingData, z11, z12, str, i10, str2, str3, str4, i11, hintText, z13, z14, lksRT6, onBoardingPayState, onBoardingSecondaryPayState, bottomBarPayState, u080f, z15, z16, z17, z18, z19, z20, str5, rfq3aa8, z21, iMpOqqn, rkdvoZ, pGzD6265, z22, z23, toolBarSubTitle, z24, z25, z26, bottomBarMenuItems, z27, z28, unblockHint, z29, ctaType, i12, messageIdToScroll, collectIntentNoteData, z30);
    }

    public final boolean f4bPf() {
        return this.eszJ2B0a;
    }

    public final androidx.compose.ui.text.LNd998w fk0tr() {
        return this.sgXstV;
    }

    public final GMtmhHQ gA0EO() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31;
        String str = this.ivfTYNl;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.osx7Pl0E)) * 31;
        String str2 = this.dUI84;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.oZ7qYn;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rjljd6i;
        int iHashCode5 = (((((((((((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.zPJpxWz)) * 31) + this.qLLw0g.hashCode()) * 31) + Boolean.hashCode(this.q1ORKN)) * 31) + Boolean.hashCode(this.uTIfLNK0)) * 961) + this.uYRSwDm.hashCode()) * 31) + this.yxejkub.hashCode()) * 31) + this.mTWLV.hashCode()) * 31;
        U080F u080f = this.rJCQt16;
        int iHashCode6 = (((((((((((((iHashCode5 + (u080f == null ? 0 : u080f.hashCode())) * 31) + Boolean.hashCode(this.jAM6dcNA)) * 31) + Boolean.hashCode(this.rtsRj)) * 31) + Boolean.hashCode(this.oyaOvpOs)) * 31) + Boolean.hashCode(this.n84TFkA9)) * 31) + Boolean.hashCode(this.bsO5Vo)) * 31) + Boolean.hashCode(this.sMxPLer)) * 31;
        String str5 = this.c1pvtY;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8 = this.eImdmIyv;
        int iHashCode8 = (((iHashCode7 + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 31) + Boolean.hashCode(this.mK94T)) * 31;
        IMpOqqn iMpOqqn = this.eTQUrp;
        int iHashCode9 = (iHashCode8 + (iMpOqqn == null ? 0 : iMpOqqn.hashCode())) * 31;
        RkdvoZ rkdvoZ = this.nyeBEo;
        int iHashCode10 = (iHashCode9 + (rkdvoZ == null ? 0 : rkdvoZ.hashCode())) * 31;
        PGzD6265 pGzD6265 = this.wtGiK9b;
        return ((((((((((((((((((((((((((((((((iHashCode10 + (pGzD6265 != null ? pGzD6265.hashCode() : 0)) * 31) + Boolean.hashCode(this.jdF33N)) * 31) + Boolean.hashCode(this.gA0EO)) * 31) + this.fk0tr.hashCode()) * 31) + Boolean.hashCode(this.z3luKc)) * 31) + Boolean.hashCode(this.egsKh)) * 31) + Boolean.hashCode(this.ceTXybVl)) * 31) + this.d3penA.hashCode()) * 31) + Boolean.hashCode(this.f4bPf)) * 31) + Boolean.hashCode(this.myMyVU)) * 31) + this.sgXstV.hashCode()) * 31) + Boolean.hashCode(this.ydGaB1bU)) * 31) + this.aNB31q.hashCode()) * 31) + Integer.hashCode(this.fIz14cTt)) * 31) + this.sVizei.hashCode()) * 31) + this.m7KrVcu.hashCode()) * 31) + Boolean.hashCode(this.rrOpSI);
    }

    public final com.paytm.android.chat.viewmodels.N1vNRFSd ivfTYNl() {
        return this.mTWLV;
    }

    public final boolean jAM6dcNA() {
        return this.myMyVU;
    }

    public final boolean jdF33N() {
        return this.gA0EO;
    }

    public final boolean mK94T() {
        return this.egsKh;
    }

    public final com.paytm.android.chat.viewmodels.N1vNRFSd mTWLV() {
        return this.yxejkub;
    }

    public final boolean n84TFkA9() {
        return this.bsO5Vo;
    }

    public final int nyeBEo() {
        return this.osx7Pl0E;
    }

    public final PayButtonView.Type oZ7qYn() {
        return this.aNB31q;
    }

    public final int osx7Pl0E() {
        return this.fIz14cTt;
    }

    public final boolean oyaOvpOs() {
        return this.z3luKc;
    }

    public final U080F q1ORKN() {
        return this.rJCQt16;
    }

    public final PGzD6265 qLLw0g() {
        return this.wtGiK9b;
    }

    public final String rJCQt16() {
        return this.dUI84;
    }

    public final RkdvoZ rjljd6i() {
        return this.nyeBEo;
    }

    public final boolean rtsRj() {
        return this.rrOpSI;
    }

    public final boolean sMxPLer() {
        return this.jdF33N;
    }

    public String toString() {
        boolean z10 = this.eszJ2B0a;
        GMtmhHQ gMtmhHQ = this.aXYSYCVY;
        boolean z11 = this.eLbhX59K;
        boolean z12 = this.zDWsfFRp;
        String str = this.ivfTYNl;
        int i10 = this.osx7Pl0E;
        String str2 = this.dUI84;
        String str3 = this.oZ7qYn;
        String str4 = this.rjljd6i;
        int i11 = this.zPJpxWz;
        String str5 = this.qLLw0g;
        boolean z13 = this.q1ORKN;
        boolean z14 = this.uTIfLNK0;
        com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd = this.uYRSwDm;
        com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd2 = this.yxejkub;
        com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd3 = this.mTWLV;
        U080F u080f = this.rJCQt16;
        boolean z15 = this.jAM6dcNA;
        boolean z16 = this.rtsRj;
        boolean z17 = this.oyaOvpOs;
        boolean z18 = this.n84TFkA9;
        boolean z19 = this.bsO5Vo;
        boolean z20 = this.sMxPLer;
        String str6 = this.c1pvtY;
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8 = this.eImdmIyv;
        boolean z21 = this.mK94T;
        IMpOqqn iMpOqqn = this.eTQUrp;
        RkdvoZ rkdvoZ = this.nyeBEo;
        PGzD6265 pGzD6265 = this.wtGiK9b;
        boolean z22 = this.jdF33N;
        boolean z23 = this.gA0EO;
        String str7 = this.fk0tr;
        boolean z24 = this.z3luKc;
        boolean z25 = this.egsKh;
        boolean z26 = this.ceTXybVl;
        ComposeList composeList = this.d3penA;
        boolean z27 = this.f4bPf;
        boolean z28 = this.myMyVU;
        androidx.compose.ui.text.LNd998w lNd998w = this.sgXstV;
        return "ChatScreenState(isUthEnabled=" + z10 + ", uiPagingData=" + gMtmhHQ + ", isLoading=" + z11 + ", isUserVerified=" + z12 + ", title=" + str + ", titleMaxLines=" + i10 + ", profilePic=" + str2 + ", subtitle=" + str3 + ", channelUrl=" + str4 + ", messageCharLimit=" + i11 + ", hintText=" + str5 + ", isFromShellUI=" + z13 + ", isAllowedToClick=" + z14 + ", shellUiData=" + ((Object) null) + ", onBoardingPayState=" + n1vNRFSd + ", onBoardingSecondaryPayState=" + n1vNRFSd2 + ", bottomBarPayState=" + n1vNRFSd3 + ", maxHistoryNoteCardData=" + u080f + ", finishActivityState=" + z15 + ", isSessionTimedOut=" + z16 + ", refreshingState=" + z17 + ", toggleLoadingState=" + z18 + ", showOnBoarding=" + z19 + ", showSendMoneyButton=" + z20 + ", amountOnSendMoneyBtn=" + str6 + ", onBoardingItem=" + rfq3aa8 + ", showOnBoardingShimmer=" + z21 + ", goToBusinessAcNote=" + iMpOqqn + ", dormantUserNote=" + rkdvoZ + ", mapperInviteUserNote=" + pGzD6265 + ", showOnlyBackButton=" + z22 + ", toolbarShowBusinessTag=" + z23 + ", toolBarSubTitle=" + str7 + ", showMoreOptionsMenu=" + z24 + ", showVerifiedTick=" + z25 + ", showReminderButton=" + z26 + ", bottomBarMenuItems=" + composeList + ", isBlocked=" + z27 + ", showInputBox=" + z28 + ", unblockHint=" + ((Object) lNd998w) + ", isDeactivated=" + this.ydGaB1bU + ", ctaType=" + this.aNB31q + ", chatLoaderWaitTimeInMillis=" + this.fIz14cTt + ", messageIdToScroll=" + this.sVizei + ", collectIntentNoteData=" + this.m7KrVcu + ", showJumpToBottom=" + this.rrOpSI + ")";
    }

    public final String uTIfLNK0() {
        return this.sVizei;
    }

    public final com.paytm.android.chat.usecase.onboarding.RFQ3AA8 uYRSwDm() {
        return this.eImdmIyv;
    }

    public final String wtGiK9b() {
        return this.fk0tr;
    }

    public final com.paytm.android.chat.viewmodels.N1vNRFSd yxejkub() {
        return this.uYRSwDm;
    }

    public final boolean z3luKc() {
        return this.uTIfLNK0;
    }

    public final ComposeList zDWsfFRp() {
        return this.d3penA;
    }

    public final IMpOqqn zPJpxWz() {
        return this.eTQUrp;
    }

    public /* synthetic */ W7Cnq5(boolean z10, GMtmhHQ gMtmhHQ, boolean z11, boolean z12, String str, int i10, String str2, String str3, String str4, int i11, String str5, boolean z13, boolean z14, LksRT6 lksRT6, com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd, com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd2, com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd3, U080F u080f, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, String str6, com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8, boolean z21, IMpOqqn iMpOqqn, RkdvoZ rkdvoZ, PGzD6265 pGzD6265, boolean z22, boolean z23, String str7, boolean z24, boolean z25, boolean z26, ComposeList composeList, boolean z27, boolean z28, androidx.compose.ui.text.LNd998w lNd998w, boolean z29, PayButtonView.Type type, int i12, String str8, GU39Hcg gU39Hcg, boolean z30, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z31;
        GU39Hcg gU39Hcg2;
        boolean z32 = (i13 & 1) != 0 ? false : z10;
        GMtmhHQ gMtmhHQ2 = (i13 & 2) != 0 ? new GMtmhHQ(null, 1, null) : gMtmhHQ;
        boolean z33 = (i13 & 4) != 0 ? false : z11;
        boolean z34 = (i13 & 8) != 0 ? false : z12;
        String str9 = (i13 & 16) != 0 ? null : str;
        int i15 = (i13 & 32) != 0 ? 1 : i10;
        String str10 = (i13 & 64) != 0 ? null : str2;
        String str11 = (i13 & 128) != 0 ? null : str3;
        String str12 = (i13 & 256) != 0 ? null : str4;
        int i16 = (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 5000 : i11;
        String str13 = (i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "Enter amount or message" : str5;
        boolean z35 = (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z13;
        boolean z36 = (i13 & 4096) != 0 ? true : z14;
        LksRT6 lksRT7 = (i13 & 8192) != 0 ? null : lksRT6;
        boolean z37 = z32;
        com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd4 = (i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? com.paytm.android.chat.viewmodels.N1vNRFSd.HIDE : n1vNRFSd;
        com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd5 = (i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? com.paytm.android.chat.viewmodels.N1vNRFSd.HIDE : n1vNRFSd2;
        com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd6 = (i13 & 65536) != 0 ? com.paytm.android.chat.viewmodels.N1vNRFSd.HIDE : n1vNRFSd3;
        U080F u080f2 = (i13 & 131072) != 0 ? null : u080f;
        boolean z38 = (i13 & 262144) != 0 ? false : z15;
        boolean z39 = (i13 & 524288) != 0 ? false : z16;
        boolean z40 = (i13 & 1048576) != 0 ? false : z17;
        boolean z41 = (i13 & 2097152) != 0 ? false : z18;
        boolean z42 = (i13 & 4194304) != 0 ? false : z19;
        boolean z43 = (i13 & 8388608) != 0 ? false : z20;
        String str14 = (i13 & 16777216) != 0 ? null : str6;
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa9 = (i13 & 33554432) != 0 ? null : rfq3aa8;
        boolean z44 = (i13 & 67108864) != 0 ? true : z21;
        IMpOqqn iMpOqqn2 = (i13 & 134217728) != 0 ? null : iMpOqqn;
        RkdvoZ rkdvoZ2 = (i13 & 268435456) != 0 ? null : rkdvoZ;
        PGzD6265 pGzD6266 = (i13 & 536870912) != 0 ? null : pGzD6265;
        boolean z45 = (i13 & 1073741824) != 0 ? false : z22;
        boolean z46 = (i13 & Integer.MIN_VALUE) != 0 ? false : z23;
        String str15 = (i14 & 1) != 0 ? "" : str7;
        boolean z47 = (i14 & 2) != 0 ? false : z24;
        boolean z48 = (i14 & 4) != 0 ? false : z25;
        boolean z49 = (i14 & 8) != 0 ? false : z26;
        boolean z50 = z46;
        ComposeList composeListEszJ2B0a = (i14 & 16) != 0 ? ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()) : composeList;
        boolean z51 = (i14 & 32) != 0 ? false : z27;
        boolean z52 = (i14 & 64) != 0 ? true : z28;
        ComposeList composeList2 = composeListEszJ2B0a;
        androidx.compose.ui.text.LNd998w lNd998w2 = (i14 & 128) != 0 ? new androidx.compose.ui.text.LNd998w("", null, null, 6, null) : lNd998w;
        boolean z53 = (i14 & 256) != 0 ? false : z29;
        PayButtonView.Type type2 = (i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? PayButtonView.Type.PAY_BUTTON : type;
        int i17 = (i14 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 900 : i12;
        String str16 = (i14 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? "-1" : str8;
        if ((i14 & 4096) != 0) {
            z31 = false;
            gU39Hcg2 = new GU39Hcg(false, null, 3, null);
        } else {
            z31 = false;
            gU39Hcg2 = gU39Hcg;
        }
        this(z37, gMtmhHQ2, z33, z34, str9, i15, str10, str11, str12, i16, str13, z35, z36, lksRT7, n1vNRFSd4, n1vNRFSd5, n1vNRFSd6, u080f2, z38, z39, z40, z41, z42, z43, str14, rfq3aa9, z44, iMpOqqn2, rkdvoZ2, pGzD6266, z45, z50, str15, z47, z48, z49, composeList2, z51, z52, lNd998w2, z53, type2, i17, str16, gU39Hcg2, (i14 & 8192) != 0 ? z31 : z30);
    }
}
