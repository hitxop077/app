package p582t2;

import com.paytm.android.chat.bean.ChannelMetaData;
import com.paytm.android.chat.data.db.room.entry.MarkAsReadUpdateState;
import com.paytm.android.chat.data.models.channels.membership.CPCMembership;
import com.paytm.android.chat.data.models.messages.MPCMessagePreview;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytm.network.utils.RedirectTrail;
import java.util.Arrays;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public Long aNB31q;
    public final String aXYSYCVY;
    public final String bsO5Vo;
    public final String c1pvtY;
    public final boolean ceTXybVl;
    public final boolean d3penA;
    public final String dUI84;
    public final long eImdmIyv;
    public final CPCSyncState eLbhX59K;
    public final boolean eTQUrp;
    public final boolean egsKh;
    public final String eszJ2B0a;
    public final boolean f4bPf;
    public Integer fIz14cTt;
    public final int fk0tr;
    public final boolean gA0EO;
    public Boolean hOK23P5;
    public final CPCMembership ivfTYNl;
    public final long jAM6dcNA;
    public final boolean jdF33N;
    public Long m7KrVcu;
    public final String mK94T;
    public final MPCMessagePreview mTWLV;
    public final Long myMyVU;
    public final String n84TFkA9;
    public final boolean nyeBEo;
    public final boolean oZ7qYn;
    public final String osx7Pl0E;
    public final int oyaOvpOs;
    public final boolean q1ORKN;
    public final Long qLLw0g;
    public final int rJCQt16;
    public final String rjljd6i;
    public String rrOpSI;
    public final int rtsRj;
    public final boolean sMxPLer;
    public MarkAsReadUpdateState sVizei;
    public final Long sgXstV;
    public final String uTIfLNK0;
    public final byte[] uYRSwDm;
    public final boolean wtGiK9b;
    public Long ydGaB1bU;
    public final MPCMessagePreview yxejkub;
    public final ChannelMetaData z3luKc;
    public final int zDWsfFRp;
    public final String zPJpxWz;

    public MY3jR(String uniqueIdentifier, String channelUrl, CPCSyncState syncState, int i10, CPCMembership cPCMembership, String str, String str2, boolean z10, String str3, String str4, Long l10, boolean z11, String str5, byte[] bArr, MPCMessagePreview mPCMessagePreview, MPCMessagePreview mPCMessagePreview2, int i11, long j10, int i12, int i13, String str6, String str7, boolean z12, String str8, long j11, String str9, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i14, ChannelMetaData channelMetaData, boolean z18, boolean z19, boolean z20, boolean z21, Long l11, Long l12, Long l13, Long l14, Integer num, MarkAsReadUpdateState markAsReadUpdateState, Long l15, String str10, Boolean bool) {
        Intrinsics.checkNotNullParameter(uniqueIdentifier, "uniqueIdentifier");
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(syncState, "syncState");
        this.eszJ2B0a = uniqueIdentifier;
        this.aXYSYCVY = channelUrl;
        this.eLbhX59K = syncState;
        this.zDWsfFRp = i10;
        this.ivfTYNl = cPCMembership;
        this.osx7Pl0E = str;
        this.dUI84 = str2;
        this.oZ7qYn = z10;
        this.rjljd6i = str3;
        this.zPJpxWz = str4;
        this.qLLw0g = l10;
        this.q1ORKN = z11;
        this.uTIfLNK0 = str5;
        this.uYRSwDm = bArr;
        this.yxejkub = mPCMessagePreview;
        this.mTWLV = mPCMessagePreview2;
        this.rJCQt16 = i11;
        this.jAM6dcNA = j10;
        this.rtsRj = i12;
        this.oyaOvpOs = i13;
        this.n84TFkA9 = str6;
        this.bsO5Vo = str7;
        this.sMxPLer = z12;
        this.c1pvtY = str8;
        this.eImdmIyv = j11;
        this.mK94T = str9;
        this.eTQUrp = z13;
        this.nyeBEo = z14;
        this.wtGiK9b = z15;
        this.jdF33N = z16;
        this.gA0EO = z17;
        this.fk0tr = i14;
        this.z3luKc = channelMetaData;
        this.egsKh = z18;
        this.ceTXybVl = z19;
        this.d3penA = z20;
        this.f4bPf = z21;
        this.myMyVU = l11;
        this.sgXstV = l12;
        this.ydGaB1bU = l13;
        this.aNB31q = l14;
        this.fIz14cTt = num;
        this.sVizei = markAsReadUpdateState;
        this.m7KrVcu = l15;
        this.rrOpSI = str10;
        this.hOK23P5 = bool;
    }

    public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, String str, String str2, CPCSyncState cPCSyncState, int i10, CPCMembership cPCMembership, String str3, String str4, boolean z10, String str5, String str6, Long l10, boolean z11, String str7, byte[] bArr, MPCMessagePreview mPCMessagePreview, MPCMessagePreview mPCMessagePreview2, int i11, long j10, int i12, int i13, String str8, String str9, boolean z12, String str10, long j11, String str11, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i14, ChannelMetaData channelMetaData, boolean z18, boolean z19, boolean z20, boolean z21, Long l11, Long l12, Long l13, Long l14, Integer num, MarkAsReadUpdateState markAsReadUpdateState, Long l15, String str12, Boolean bool, int i15, int i16, Object obj) {
        String str13 = (i15 & 1) != 0 ? mY3jR.eszJ2B0a : str;
        String str14 = (i15 & 2) != 0 ? mY3jR.aXYSYCVY : str2;
        CPCSyncState cPCSyncState2 = (i15 & 4) != 0 ? mY3jR.eLbhX59K : cPCSyncState;
        int i17 = (i15 & 8) != 0 ? mY3jR.zDWsfFRp : i10;
        CPCMembership cPCMembership2 = (i15 & 16) != 0 ? mY3jR.ivfTYNl : cPCMembership;
        String str15 = (i15 & 32) != 0 ? mY3jR.osx7Pl0E : str3;
        String str16 = (i15 & 64) != 0 ? mY3jR.dUI84 : str4;
        boolean z22 = (i15 & 128) != 0 ? mY3jR.oZ7qYn : z10;
        String str17 = (i15 & 256) != 0 ? mY3jR.rjljd6i : str5;
        String str18 = (i15 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? mY3jR.zPJpxWz : str6;
        Long l16 = (i15 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? mY3jR.qLLw0g : l10;
        boolean z23 = (i15 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? mY3jR.q1ORKN : z11;
        String str19 = (i15 & 4096) != 0 ? mY3jR.uTIfLNK0 : str7;
        String str20 = str13;
        byte[] bArr2 = (i15 & 8192) != 0 ? mY3jR.uYRSwDm : bArr;
        MPCMessagePreview mPCMessagePreview3 = (i15 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? mY3jR.yxejkub : mPCMessagePreview;
        MPCMessagePreview mPCMessagePreview4 = (i15 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? mY3jR.mTWLV : mPCMessagePreview2;
        int i18 = (i15 & 65536) != 0 ? mY3jR.rJCQt16 : i11;
        return mY3jR.eszJ2B0a(str20, str14, cPCSyncState2, i17, cPCMembership2, str15, str16, z22, str17, str18, l16, z23, str19, bArr2, mPCMessagePreview3, mPCMessagePreview4, i18, (i15 & 131072) != 0 ? mY3jR.jAM6dcNA : j10, (i15 & 262144) != 0 ? mY3jR.rtsRj : i12, (i15 & 524288) != 0 ? mY3jR.oyaOvpOs : i13, (i15 & 1048576) != 0 ? mY3jR.n84TFkA9 : str8, (i15 & 2097152) != 0 ? mY3jR.bsO5Vo : str9, (i15 & 4194304) != 0 ? mY3jR.sMxPLer : z12, (i15 & 8388608) != 0 ? mY3jR.c1pvtY : str10, (i15 & 16777216) != 0 ? mY3jR.eImdmIyv : j11, (i15 & 33554432) != 0 ? mY3jR.mK94T : str11, (i15 & 67108864) != 0 ? mY3jR.eTQUrp : z13, (i15 & 134217728) != 0 ? mY3jR.nyeBEo : z14, (i15 & 268435456) != 0 ? mY3jR.wtGiK9b : z15, (i15 & 536870912) != 0 ? mY3jR.jdF33N : z16, (i15 & 1073741824) != 0 ? mY3jR.gA0EO : z17, (i15 & Integer.MIN_VALUE) != 0 ? mY3jR.fk0tr : i14, (i16 & 1) != 0 ? mY3jR.z3luKc : channelMetaData, (i16 & 2) != 0 ? mY3jR.egsKh : z18, (i16 & 4) != 0 ? mY3jR.ceTXybVl : z19, (i16 & 8) != 0 ? mY3jR.d3penA : z20, (i16 & 16) != 0 ? mY3jR.f4bPf : z21, (i16 & 32) != 0 ? mY3jR.myMyVU : l11, (i16 & 64) != 0 ? mY3jR.sgXstV : l12, (i16 & 128) != 0 ? mY3jR.ydGaB1bU : l13, (i16 & 256) != 0 ? mY3jR.aNB31q : l14, (i16 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? mY3jR.fIz14cTt : num, (i16 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? mY3jR.sVizei : markAsReadUpdateState, (i16 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? mY3jR.m7KrVcu : l15, (i16 & 4096) != 0 ? mY3jR.rrOpSI : str12, (i16 & 8192) != 0 ? mY3jR.hOK23P5 : bool);
    }

    public final boolean aNB31q() {
        return this.nyeBEo;
    }

    public final int bsO5Vo() {
        return this.rJCQt16;
    }

    public final String c1pvtY() {
        return this.rrOpSI;
    }

    public final int ceTXybVl() {
        return this.oyaOvpOs;
    }

    public final int d3penA() {
        return this.rtsRj;
    }

    public final Long dUI84() {
        return this.qLLw0g;
    }

    public final MPCMessagePreview eImdmIyv() {
        return this.yxejkub;
    }

    public final Integer eLbhX59K() {
        return this.fIz14cTt;
    }

    public final long eTQUrp() {
        return this.jAM6dcNA;
    }

    public final String egsKh() {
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
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp && this.ivfTYNl == mY3jR.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && this.oZ7qYn == mY3jR.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, mY3jR.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, mY3jR.qLLw0g) && this.q1ORKN == mY3jR.q1ORKN && Intrinsics.areEqual(this.uTIfLNK0, mY3jR.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, mY3jR.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, mY3jR.yxejkub) && Intrinsics.areEqual(this.mTWLV, mY3jR.mTWLV) && this.rJCQt16 == mY3jR.rJCQt16 && this.jAM6dcNA == mY3jR.jAM6dcNA && this.rtsRj == mY3jR.rtsRj && this.oyaOvpOs == mY3jR.oyaOvpOs && Intrinsics.areEqual(this.n84TFkA9, mY3jR.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, mY3jR.bsO5Vo) && this.sMxPLer == mY3jR.sMxPLer && Intrinsics.areEqual(this.c1pvtY, mY3jR.c1pvtY) && this.eImdmIyv == mY3jR.eImdmIyv && Intrinsics.areEqual(this.mK94T, mY3jR.mK94T) && this.eTQUrp == mY3jR.eTQUrp && this.nyeBEo == mY3jR.nyeBEo && this.wtGiK9b == mY3jR.wtGiK9b && this.jdF33N == mY3jR.jdF33N && this.gA0EO == mY3jR.gA0EO && this.fk0tr == mY3jR.fk0tr && Intrinsics.areEqual(this.z3luKc, mY3jR.z3luKc) && this.egsKh == mY3jR.egsKh && this.ceTXybVl == mY3jR.ceTXybVl && this.d3penA == mY3jR.d3penA && this.f4bPf == mY3jR.f4bPf && Intrinsics.areEqual(this.myMyVU, mY3jR.myMyVU) && Intrinsics.areEqual(this.sgXstV, mY3jR.sgXstV) && Intrinsics.areEqual(this.ydGaB1bU, mY3jR.ydGaB1bU) && Intrinsics.areEqual(this.aNB31q, mY3jR.aNB31q) && Intrinsics.areEqual(this.fIz14cTt, mY3jR.fIz14cTt) && this.sVizei == mY3jR.sVizei && Intrinsics.areEqual(this.m7KrVcu, mY3jR.m7KrVcu) && Intrinsics.areEqual(this.rrOpSI, mY3jR.rrOpSI) && Intrinsics.areEqual(this.hOK23P5, mY3jR.hOK23P5);
    }

    public final MY3jR eszJ2B0a(String uniqueIdentifier, String channelUrl, CPCSyncState syncState, int i10, CPCMembership cPCMembership, String str, String str2, boolean z10, String str3, String str4, Long l10, boolean z11, String str5, byte[] bArr, MPCMessagePreview mPCMessagePreview, MPCMessagePreview mPCMessagePreview2, int i11, long j10, int i12, int i13, String str6, String str7, boolean z12, String str8, long j11, String str9, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i14, ChannelMetaData channelMetaData, boolean z18, boolean z19, boolean z20, boolean z21, Long l11, Long l12, Long l13, Long l14, Integer num, MarkAsReadUpdateState markAsReadUpdateState, Long l15, String str10, Boolean bool) {
        Intrinsics.checkNotNullParameter(uniqueIdentifier, "uniqueIdentifier");
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(syncState, "syncState");
        return new MY3jR(uniqueIdentifier, channelUrl, syncState, i10, cPCMembership, str, str2, z10, str3, str4, l10, z11, str5, bArr, mPCMessagePreview, mPCMessagePreview2, i11, j10, i12, i13, str6, str7, z12, str8, j11, str9, z13, z14, z15, z16, z17, i14, channelMetaData, z18, z19, z20, z21, l11, l12, l13, l14, num, markAsReadUpdateState, l15, str10, bool);
    }

    public final String f4bPf() {
        return this.dUI84;
    }

    public final boolean fIz14cTt() {
        return this.oZ7qYn;
    }

    public final boolean fk0tr() {
        return this.ceTXybVl;
    }

    public final boolean gA0EO() {
        return this.d3penA;
    }

    public final Boolean gOqrBax() {
        return this.hOK23P5;
    }

    public final boolean hOK23P5() {
        return this.gA0EO;
    }

    public int hashCode() {
        int iHashCode = ((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + Integer.hashCode(this.zDWsfFRp)) * 31;
        CPCMembership cPCMembership = this.ivfTYNl;
        int iHashCode2 = (iHashCode + (cPCMembership == null ? 0 : cPCMembership.hashCode())) * 31;
        String str = this.osx7Pl0E;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.dUI84;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31;
        String str3 = this.rjljd6i;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zPJpxWz;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l10 = this.qLLw0g;
        int iHashCode7 = (((iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31) + Boolean.hashCode(this.q1ORKN)) * 31;
        String str5 = this.uTIfLNK0;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        byte[] bArr = this.uYRSwDm;
        int iHashCode9 = (iHashCode8 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        MPCMessagePreview mPCMessagePreview = this.yxejkub;
        int iHashCode10 = (iHashCode9 + (mPCMessagePreview == null ? 0 : mPCMessagePreview.hashCode())) * 31;
        MPCMessagePreview mPCMessagePreview2 = this.mTWLV;
        int iHashCode11 = (((((((((iHashCode10 + (mPCMessagePreview2 == null ? 0 : mPCMessagePreview2.hashCode())) * 31) + Integer.hashCode(this.rJCQt16)) * 31) + Long.hashCode(this.jAM6dcNA)) * 31) + Integer.hashCode(this.rtsRj)) * 31) + Integer.hashCode(this.oyaOvpOs)) * 31;
        String str6 = this.n84TFkA9;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bsO5Vo;
        int iHashCode13 = (((iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.sMxPLer)) * 31;
        String str8 = this.c1pvtY;
        int iHashCode14 = (((iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31) + Long.hashCode(this.eImdmIyv)) * 31;
        String str9 = this.mK94T;
        int iHashCode15 = (((((((((((((iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31) + Boolean.hashCode(this.eTQUrp)) * 31) + Boolean.hashCode(this.nyeBEo)) * 31) + Boolean.hashCode(this.wtGiK9b)) * 31) + Boolean.hashCode(this.jdF33N)) * 31) + Boolean.hashCode(this.gA0EO)) * 31) + Integer.hashCode(this.fk0tr)) * 31;
        ChannelMetaData channelMetaData = this.z3luKc;
        int iHashCode16 = (((((((((iHashCode15 + (channelMetaData == null ? 0 : channelMetaData.hashCode())) * 31) + Boolean.hashCode(this.egsKh)) * 31) + Boolean.hashCode(this.ceTXybVl)) * 31) + Boolean.hashCode(this.d3penA)) * 31) + Boolean.hashCode(this.f4bPf)) * 31;
        Long l11 = this.myMyVU;
        int iHashCode17 = (iHashCode16 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.sgXstV;
        int iHashCode18 = (iHashCode17 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.ydGaB1bU;
        int iHashCode19 = (iHashCode18 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Long l14 = this.aNB31q;
        int iHashCode20 = (iHashCode19 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Integer num = this.fIz14cTt;
        int iHashCode21 = (iHashCode20 + (num == null ? 0 : num.hashCode())) * 31;
        MarkAsReadUpdateState markAsReadUpdateState = this.sVizei;
        int iHashCode22 = (iHashCode21 + (markAsReadUpdateState == null ? 0 : markAsReadUpdateState.hashCode())) * 31;
        Long l15 = this.m7KrVcu;
        int iHashCode23 = (iHashCode22 + (l15 == null ? 0 : l15.hashCode())) * 31;
        String str10 = this.rrOpSI;
        int iHashCode24 = (iHashCode23 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Boolean bool = this.hOK23P5;
        return iHashCode24 + (bool != null ? bool.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final Long jAM6dcNA() {
        return this.myMyVU;
    }

    public final byte[] jdF33N() {
        return this.uYRSwDm;
    }

    public final boolean m7KrVcu() {
        return this.q1ORKN;
    }

    public final ChannelMetaData mK94T() {
        return this.z3luKc;
    }

    public final int mTWLV() {
        return this.fk0tr;
    }

    public final int myMyVU() {
        return this.zDWsfFRp;
    }

    public final MarkAsReadUpdateState n84TFkA9() {
        return this.sVizei;
    }

    public final String nyeBEo() {
        return this.rjljd6i;
    }

    public final String oZ7qYn() {
        return this.bsO5Vo;
    }

    public final String osx7Pl0E() {
        return this.zPJpxWz;
    }

    public final Long oyaOvpOs() {
        return this.ydGaB1bU;
    }

    public final String q1ORKN() {
        return this.uTIfLNK0;
    }

    public final String qLLw0g() {
        return this.osx7Pl0E;
    }

    public final Long rJCQt16() {
        return this.aNB31q;
    }

    public final String rjljd6i() {
        return this.c1pvtY;
    }

    public final boolean rrOpSI() {
        return this.jdF33N;
    }

    public final MPCMessagePreview rtsRj() {
        return this.mTWLV;
    }

    public final CPCMembership sMxPLer() {
        return this.ivfTYNl;
    }

    public final boolean sVizei() {
        return this.wtGiK9b;
    }

    public final boolean sgXstV() {
        return this.sMxPLer;
    }

    public String toString() {
        return "DBChannelEntry(uniqueIdentifier=" + this.eszJ2B0a + ", channelUrl=" + this.aXYSYCVY + ", syncState=" + this.eLbhX59K + ", version=" + this.zDWsfFRp + ", membership=" + this.ivfTYNl + ", dhash=" + this.osx7Pl0E + ", uuid=" + this.dUI84 + ", isFake=" + this.oZ7qYn + ", name=" + this.rjljd6i + ", coverUrl=" + this.zPJpxWz + ", createdAt=" + this.qLLw0g + ", isPinned=" + this.q1ORKN + ", draftMessage=" + this.uTIfLNK0 + ", rawChannel=" + Arrays.toString(this.uYRSwDm) + ", messagePreview=" + this.yxejkub + ", lastPinnedMessage=" + this.mTWLV + ", memberCount=" + this.rJCQt16 + ", myLastRead=" + this.jAM6dcNA + ", unreadMessageCount=" + this.rtsRj + ", unreadMentionCount=" + this.oyaOvpOs + ", data=" + this.n84TFkA9 + ", createdBy=" + this.bsO5Vo + ", isBroadcast=" + this.sMxPLer + ", customType=" + this.c1pvtY + ", invitedAt=" + this.eImdmIyv + ", inviter=" + this.mK94T + ", isDiscoverable=" + this.eTQUrp + ", isDistinct=" + this.nyeBEo + ", isHidden=" + this.wtGiK9b + ", isPublic=" + this.jdF33N + ", isPushEnabled=" + this.gA0EO + ", joinedMemberCount=" + this.fk0tr + ", metaData=" + this.z3luKc + ", payAllowed=" + this.egsKh + ", requestAllowed=" + this.ceTXybVl + ", replyAllowed=" + this.d3penA + ", isValidChannel=" + this.f4bPf + ", lastFileMessagesUpdatedAt=" + this.myMyVU + ", channelPinnedAt=" + this.sgXstV + ", lastReadAt=" + this.ydGaB1bU + ", lastDeliveredAt=" + this.aNB31q + ", accRefIDType=" + this.fIz14cTt + ", markAsReadUpdateState=" + this.sVizei + ", fishnetTs=" + this.m7KrVcu + ", messageChangeLogToken=" + this.rrOpSI + ", isVirtualChannel=" + this.hOK23P5 + ")";
    }

    public final Long uTIfLNK0() {
        return this.m7KrVcu;
    }

    public final long uYRSwDm() {
        return this.eImdmIyv;
    }

    public final boolean wtGiK9b() {
        return this.egsKh;
    }

    public final boolean ydGaB1bU() {
        return this.eTQUrp;
    }

    public final boolean yiLiUsMh() {
        return this.f4bPf;
    }

    public final String yxejkub() {
        return this.mK94T;
    }

    public final CPCSyncState z3luKc() {
        return this.eLbhX59K;
    }

    public final Long zDWsfFRp() {
        return this.sgXstV;
    }

    public final String zPJpxWz() {
        return this.n84TFkA9;
    }

    public /* synthetic */ MY3jR(String str, String str2, CPCSyncState cPCSyncState, int i10, CPCMembership cPCMembership, String str3, String str4, boolean z10, String str5, String str6, Long l10, boolean z11, String str7, byte[] bArr, MPCMessagePreview mPCMessagePreview, MPCMessagePreview mPCMessagePreview2, int i11, long j10, int i12, int i13, String str8, String str9, boolean z12, String str10, long j11, String str11, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i14, ChannelMetaData channelMetaData, boolean z18, boolean z19, boolean z20, boolean z21, Long l11, Long l12, Long l13, Long l14, Integer num, MarkAsReadUpdateState markAsReadUpdateState, Long l15, String str12, Boolean bool, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i15 & 4) != 0 ? CPCSyncState.UNSYNCED : cPCSyncState, (i15 & 8) != 0 ? 1 : i10, (i15 & 16) != 0 ? null : cPCMembership, (i15 & 32) != 0 ? null : str3, (i15 & 64) != 0 ? null : str4, (i15 & 128) != 0 ? false : z10, (i15 & 256) != 0 ? null : str5, (i15 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str6, (i15 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : l10, (i15 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z11, (i15 & 4096) != 0 ? null : str7, (i15 & 8192) != 0 ? null : bArr, (i15 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : mPCMessagePreview, (i15 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : mPCMessagePreview2, (i15 & 65536) != 0 ? 0 : i11, (i15 & 131072) != 0 ? 0L : j10, (i15 & 262144) != 0 ? 0 : i12, (i15 & 524288) != 0 ? 0 : i13, (i15 & 1048576) != 0 ? null : str8, (i15 & 2097152) != 0 ? null : str9, (i15 & 4194304) != 0 ? false : z12, (i15 & 8388608) != 0 ? null : str10, (i15 & 16777216) == 0 ? j11 : 0L, (i15 & 33554432) != 0 ? null : str11, (i15 & 67108864) != 0 ? false : z13, (i15 & 134217728) != 0 ? false : z14, (i15 & 268435456) != 0 ? false : z15, (i15 & 536870912) != 0 ? false : z16, (i15 & 1073741824) != 0 ? false : z17, (i15 & Integer.MIN_VALUE) != 0 ? 0 : i14, (i16 & 1) != 0 ? null : channelMetaData, (i16 & 2) != 0 ? false : z18, (i16 & 4) != 0 ? false : z19, (i16 & 8) != 0 ? true : z20, (i16 & 16) == 0 ? z21 : false, (i16 & 32) != 0 ? null : l11, (i16 & 64) != 0 ? null : l12, (i16 & 128) != 0 ? null : l13, (i16 & 256) != 0 ? null : l14, (i16 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : num, (i16 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : markAsReadUpdateState, (i16 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : l15, (i16 & 4096) != 0 ? null : str12, (i16 & 8192) != 0 ? null : bool);
    }
}
