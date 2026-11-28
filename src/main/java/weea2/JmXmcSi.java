package weea2;

import androidx.work.EY5bX;
import androidx.work.OverwritingInputMerger;
import androidx.work.QLaNltKD;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi {
    public static final MY3jR eImdmIyv = new MY3jR(null);
    public static final cep38wc.MY3jR eTQUrp;
    public static final String mK94T;
    public QLaNltKD.RFQ3AA8 aXYSYCVY;
    public int bsO5Vo;
    public String c1pvtY;
    public long dUI84;
    public String eLbhX59K;
    public final String eszJ2B0a;
    public androidx.work.XbU7b ivfTYNl;
    public EY5bX jAM6dcNA;
    public long mTWLV;
    public long n84TFkA9;
    public long oZ7qYn;
    public androidx.work.XbU7b osx7Pl0E;
    public final int oyaOvpOs;
    public androidx.work.MY3jR q1ORKN;
    public int qLLw0g;
    public boolean rJCQt16;
    public long rjljd6i;
    public int rtsRj;
    public final int sMxPLer;
    public long uTIfLNK0;
    public long uYRSwDm;
    public long yxejkub;
    public String zDWsfFRp;
    public androidx.work.N1vNRFSd zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public QLaNltKD.RFQ3AA8 aXYSYCVY;
        public String eszJ2B0a;

        public AAnYcst(String id2, QLaNltKD.RFQ3AA8 state) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(state, "state");
            this.eszJ2B0a = id2;
            this.aXYSYCVY = state;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "IdAndState(id=" + this.eszJ2B0a + ", state=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long eszJ2B0a(boolean z10, int i10, androidx.work.MY3jR backoffPolicy, long j10, long j11, int i11, boolean z11, long j12, long j13, long j14, long j15) {
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            if (j15 != LongCompanionObject.MAX_VALUE && z11) {
                return i11 == 0 ? j15 : RangesKt.coerceAtLeast(j15, 900000 + j11);
            }
            if (z10) {
                return RangesKt.coerceAtMost(backoffPolicy == androidx.work.MY3jR.LINEAR ? j10 * ((long) i10) : (long) Math.scalb(j10, i10 - 1), 18000000L) + j11;
            }
            if (!z11) {
                return j11 == -1 ? LongCompanionObject.MAX_VALUE : j11 + j12;
            }
            long j16 = i11 == 0 ? j11 + j12 : j11 + j14;
            return (j13 == j14 || i11 != 0) ? j16 : j16 + (j14 - j13);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final QLaNltKD.RFQ3AA8 aXYSYCVY;
        public final androidx.work.N1vNRFSd dUI84;
        public final androidx.work.XbU7b eLbhX59K;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final List mTWLV;
        public final int oZ7qYn;
        public final long osx7Pl0E;
        public int q1ORKN;
        public long qLLw0g;
        public final List rJCQt16;
        public androidx.work.MY3jR rjljd6i;
        public final int uTIfLNK0;
        public final long uYRSwDm;
        public final int yxejkub;
        public final long zDWsfFRp;
        public long zPJpxWz;

        public RFQ3AA8(String id2, QLaNltKD.RFQ3AA8 state, androidx.work.XbU7b output, long j10, long j11, long j12, androidx.work.N1vNRFSd constraints, int i10, androidx.work.MY3jR backoffPolicy, long j13, long j14, int i11, int i12, long j15, int i13, List tags, List progress) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(constraints, "constraints");
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            Intrinsics.checkNotNullParameter(tags, "tags");
            Intrinsics.checkNotNullParameter(progress, "progress");
            this.eszJ2B0a = id2;
            this.aXYSYCVY = state;
            this.eLbhX59K = output;
            this.zDWsfFRp = j10;
            this.ivfTYNl = j11;
            this.osx7Pl0E = j12;
            this.dUI84 = constraints;
            this.oZ7qYn = i10;
            this.rjljd6i = backoffPolicy;
            this.zPJpxWz = j13;
            this.qLLw0g = j14;
            this.q1ORKN = i11;
            this.uTIfLNK0 = i12;
            this.uYRSwDm = j15;
            this.yxejkub = i13;
            this.mTWLV = tags;
            this.rJCQt16 = progress;
        }

        public final QLaNltKD.AAnYcst aXYSYCVY() {
            long j10 = this.ivfTYNl;
            if (j10 != 0) {
                return new QLaNltKD.AAnYcst(j10, this.osx7Pl0E);
            }
            return null;
        }

        public final boolean eLbhX59K() {
            return this.aXYSYCVY == QLaNltKD.RFQ3AA8.ENQUEUED && this.oZ7qYn > 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && this.zDWsfFRp == rfq3aa8.zDWsfFRp && this.ivfTYNl == rfq3aa8.ivfTYNl && this.osx7Pl0E == rfq3aa8.osx7Pl0E && Intrinsics.areEqual(this.dUI84, rfq3aa8.dUI84) && this.oZ7qYn == rfq3aa8.oZ7qYn && this.rjljd6i == rfq3aa8.rjljd6i && this.zPJpxWz == rfq3aa8.zPJpxWz && this.qLLw0g == rfq3aa8.qLLw0g && this.q1ORKN == rfq3aa8.q1ORKN && this.uTIfLNK0 == rfq3aa8.uTIfLNK0 && this.uYRSwDm == rfq3aa8.uYRSwDm && this.yxejkub == rfq3aa8.yxejkub && Intrinsics.areEqual(this.mTWLV, rfq3aa8.mTWLV) && Intrinsics.areEqual(this.rJCQt16, rfq3aa8.rJCQt16);
        }

        public final long eszJ2B0a() {
            return this.aXYSYCVY == QLaNltKD.RFQ3AA8.ENQUEUED ? JmXmcSi.eImdmIyv.eszJ2B0a(eLbhX59K(), this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, zDWsfFRp(), this.zDWsfFRp, this.osx7Pl0E, this.ivfTYNl, this.uYRSwDm) : LongCompanionObject.MAX_VALUE;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + Long.hashCode(this.zDWsfFRp)) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + Long.hashCode(this.osx7Pl0E)) * 31) + this.dUI84.hashCode()) * 31) + Integer.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31) + Long.hashCode(this.zPJpxWz)) * 31) + Long.hashCode(this.qLLw0g)) * 31) + Integer.hashCode(this.q1ORKN)) * 31) + Integer.hashCode(this.uTIfLNK0)) * 31) + Long.hashCode(this.uYRSwDm)) * 31) + Integer.hashCode(this.yxejkub)) * 31) + this.mTWLV.hashCode()) * 31) + this.rJCQt16.hashCode();
        }

        public final QLaNltKD ivfTYNl() {
            androidx.work.XbU7b xbU7b = !this.rJCQt16.isEmpty() ? (androidx.work.XbU7b) this.rJCQt16.get(0) : androidx.work.XbU7b.eLbhX59K;
            UUID uuidFromString = UUID.fromString(this.eszJ2B0a);
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(id)");
            return new QLaNltKD(uuidFromString, this.aXYSYCVY, new HashSet(this.mTWLV), this.eLbhX59K, xbU7b, this.oZ7qYn, this.uTIfLNK0, this.dUI84, this.zDWsfFRp, aXYSYCVY(), eszJ2B0a(), this.yxejkub);
        }

        public String toString() {
            return "WorkInfoPojo(id=" + this.eszJ2B0a + ", state=" + this.aXYSYCVY + ", output=" + this.eLbhX59K + ", initialDelay=" + this.zDWsfFRp + ", intervalDuration=" + this.ivfTYNl + ", flexDuration=" + this.osx7Pl0E + ", constraints=" + this.dUI84 + ", runAttemptCount=" + this.oZ7qYn + ", backoffPolicy=" + this.rjljd6i + ", backoffDelayDuration=" + this.zPJpxWz + ", lastEnqueueTime=" + this.qLLw0g + ", periodCount=" + this.q1ORKN + ", generation=" + this.uTIfLNK0 + ", nextScheduleTimeOverride=" + this.uYRSwDm + ", stopReason=" + this.yxejkub + ", tags=" + this.mTWLV + ", progress=" + this.rJCQt16 + ')';
        }

        public final boolean zDWsfFRp() {
            return this.ivfTYNl != 0;
        }
    }

    static {
        String strRjljd6i = androidx.work.H8UuVVi.rjljd6i("WorkSpec");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"WorkSpec\")");
        mK94T = strRjljd6i;
        eTQUrp = new cep38wc.MY3jR() { // from class: weea2.AXWzg4r
            @Override // cep38wc.MY3jR
            public final Object apply(Object obj) {
                return JmXmcSi.aXYSYCVY((List) obj);
            }
        };
    }

    public JmXmcSi(String id2, QLaNltKD.RFQ3AA8 state, String workerClassName, String inputMergerClassName, androidx.work.XbU7b input, androidx.work.XbU7b output, long j10, long j11, long j12, androidx.work.N1vNRFSd constraints, int i10, androidx.work.MY3jR backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, EY5bX outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, String str) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(inputMergerClassName, "inputMergerClassName");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.eszJ2B0a = id2;
        this.aXYSYCVY = state;
        this.eLbhX59K = workerClassName;
        this.zDWsfFRp = inputMergerClassName;
        this.ivfTYNl = input;
        this.osx7Pl0E = output;
        this.dUI84 = j10;
        this.oZ7qYn = j11;
        this.rjljd6i = j12;
        this.zPJpxWz = constraints;
        this.qLLw0g = i10;
        this.q1ORKN = backoffPolicy;
        this.uTIfLNK0 = j13;
        this.uYRSwDm = j14;
        this.yxejkub = j15;
        this.mTWLV = j16;
        this.rJCQt16 = z10;
        this.jAM6dcNA = outOfQuotaPolicy;
        this.rtsRj = i11;
        this.oyaOvpOs = i12;
        this.n84TFkA9 = j17;
        this.bsO5Vo = i13;
        this.sMxPLer = i14;
        this.c1pvtY = str;
    }

    public static final List aXYSYCVY(List list) {
        if (list == null) {
            return null;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(((RFQ3AA8) it2.next()).ivfTYNl());
        }
        return arrayList;
    }

    public static /* synthetic */ JmXmcSi ivfTYNl(JmXmcSi jmXmcSi, String str, QLaNltKD.RFQ3AA8 rfq3aa8, String str2, String str3, androidx.work.XbU7b xbU7b, androidx.work.XbU7b xbU7b2, long j10, long j11, long j12, androidx.work.N1vNRFSd n1vNRFSd, int i10, androidx.work.MY3jR mY3jR, long j13, long j14, long j15, long j16, boolean z10, EY5bX eY5bX, int i11, int i12, long j17, int i13, int i14, String str4, int i15, Object obj) {
        String str5;
        int i16;
        String str6 = (i15 & 1) != 0 ? jmXmcSi.eszJ2B0a : str;
        QLaNltKD.RFQ3AA8 rfq3aa9 = (i15 & 2) != 0 ? jmXmcSi.aXYSYCVY : rfq3aa8;
        String str7 = (i15 & 4) != 0 ? jmXmcSi.eLbhX59K : str2;
        String str8 = (i15 & 8) != 0 ? jmXmcSi.zDWsfFRp : str3;
        androidx.work.XbU7b xbU7b3 = (i15 & 16) != 0 ? jmXmcSi.ivfTYNl : xbU7b;
        androidx.work.XbU7b xbU7b4 = (i15 & 32) != 0 ? jmXmcSi.osx7Pl0E : xbU7b2;
        long j18 = (i15 & 64) != 0 ? jmXmcSi.dUI84 : j10;
        long j19 = (i15 & 128) != 0 ? jmXmcSi.oZ7qYn : j11;
        long j20 = (i15 & 256) != 0 ? jmXmcSi.rjljd6i : j12;
        androidx.work.N1vNRFSd n1vNRFSd2 = (i15 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? jmXmcSi.zPJpxWz : n1vNRFSd;
        int i17 = (i15 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? jmXmcSi.qLLw0g : i10;
        String str9 = str6;
        androidx.work.MY3jR mY3jR2 = (i15 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? jmXmcSi.q1ORKN : mY3jR;
        QLaNltKD.RFQ3AA8 rfq3aa10 = rfq3aa9;
        long j21 = (i15 & 4096) != 0 ? jmXmcSi.uTIfLNK0 : j13;
        long j22 = (i15 & 8192) != 0 ? jmXmcSi.uYRSwDm : j14;
        long j23 = (i15 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? jmXmcSi.yxejkub : j15;
        long j24 = (i15 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? jmXmcSi.mTWLV : j16;
        boolean z11 = (i15 & 65536) != 0 ? jmXmcSi.rJCQt16 : z10;
        long j25 = j24;
        EY5bX eY5bX2 = (i15 & 131072) != 0 ? jmXmcSi.jAM6dcNA : eY5bX;
        int i18 = (i15 & 262144) != 0 ? jmXmcSi.rtsRj : i11;
        EY5bX eY5bX3 = eY5bX2;
        int i19 = (i15 & 524288) != 0 ? jmXmcSi.oyaOvpOs : i12;
        int i20 = i18;
        long j26 = (i15 & 1048576) != 0 ? jmXmcSi.n84TFkA9 : j17;
        int i21 = (i15 & 2097152) != 0 ? jmXmcSi.bsO5Vo : i13;
        int i22 = (i15 & 4194304) != 0 ? jmXmcSi.sMxPLer : i14;
        if ((i15 & 8388608) != 0) {
            i16 = i21;
            str5 = jmXmcSi.c1pvtY;
        } else {
            str5 = str4;
            i16 = i21;
        }
        return jmXmcSi.zDWsfFRp(str9, rfq3aa10, str7, str8, xbU7b3, xbU7b4, j18, j19, j20, n1vNRFSd2, i17, mY3jR2, j21, j22, j23, j25, z11, eY5bX3, i20, i19, j26, i16, i22, str5);
    }

    public final long dUI84() {
        return this.n84TFkA9;
    }

    public final long eLbhX59K() {
        return eImdmIyv.eszJ2B0a(uTIfLNK0(), this.qLLw0g, this.q1ORKN, this.uTIfLNK0, this.uYRSwDm, this.rtsRj, uYRSwDm(), this.dUI84, this.rjljd6i, this.oZ7qYn, this.n84TFkA9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JmXmcSi)) {
            return false;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, jmXmcSi.eszJ2B0a) && this.aXYSYCVY == jmXmcSi.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, jmXmcSi.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, jmXmcSi.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, jmXmcSi.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, jmXmcSi.osx7Pl0E) && this.dUI84 == jmXmcSi.dUI84 && this.oZ7qYn == jmXmcSi.oZ7qYn && this.rjljd6i == jmXmcSi.rjljd6i && Intrinsics.areEqual(this.zPJpxWz, jmXmcSi.zPJpxWz) && this.qLLw0g == jmXmcSi.qLLw0g && this.q1ORKN == jmXmcSi.q1ORKN && this.uTIfLNK0 == jmXmcSi.uTIfLNK0 && this.uYRSwDm == jmXmcSi.uYRSwDm && this.yxejkub == jmXmcSi.yxejkub && this.mTWLV == jmXmcSi.mTWLV && this.rJCQt16 == jmXmcSi.rJCQt16 && this.jAM6dcNA == jmXmcSi.jAM6dcNA && this.rtsRj == jmXmcSi.rtsRj && this.oyaOvpOs == jmXmcSi.oyaOvpOs && this.n84TFkA9 == jmXmcSi.n84TFkA9 && this.bsO5Vo == jmXmcSi.bsO5Vo && this.sMxPLer == jmXmcSi.sMxPLer && Intrinsics.areEqual(this.c1pvtY, jmXmcSi.c1pvtY);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + Long.hashCode(this.dUI84)) * 31) + Long.hashCode(this.oZ7qYn)) * 31) + Long.hashCode(this.rjljd6i)) * 31) + this.zPJpxWz.hashCode()) * 31) + Integer.hashCode(this.qLLw0g)) * 31) + this.q1ORKN.hashCode()) * 31) + Long.hashCode(this.uTIfLNK0)) * 31) + Long.hashCode(this.uYRSwDm)) * 31) + Long.hashCode(this.yxejkub)) * 31) + Long.hashCode(this.mTWLV)) * 31) + Boolean.hashCode(this.rJCQt16)) * 31) + this.jAM6dcNA.hashCode()) * 31) + Integer.hashCode(this.rtsRj)) * 31) + Integer.hashCode(this.oyaOvpOs)) * 31) + Long.hashCode(this.n84TFkA9)) * 31) + Integer.hashCode(this.bsO5Vo)) * 31) + Integer.hashCode(this.sMxPLer)) * 31;
        String str = this.c1pvtY;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void jAM6dcNA(long j10) {
        if (j10 < 900000) {
            androidx.work.H8UuVVi.ivfTYNl().qLLw0g(mK94T, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        rtsRj(RangesKt.coerceAtLeast(j10, 900000L), RangesKt.coerceAtLeast(j10, 900000L));
    }

    public final void mTWLV(long j10) {
        this.n84TFkA9 = j10;
    }

    public final int oZ7qYn() {
        return this.bsO5Vo;
    }

    public final int osx7Pl0E() {
        return this.oyaOvpOs;
    }

    public final void oyaOvpOs(String str) {
        this.c1pvtY = str;
    }

    public final boolean q1ORKN() {
        return !Intrinsics.areEqual(androidx.work.N1vNRFSd.qLLw0g, this.zPJpxWz);
    }

    public final String qLLw0g() {
        return this.c1pvtY;
    }

    public final void rJCQt16(int i10) {
        this.bsO5Vo = i10;
    }

    public final int rjljd6i() {
        return this.rtsRj;
    }

    public final void rtsRj(long j10, long j11) {
        if (j10 < 900000) {
            androidx.work.H8UuVVi.ivfTYNl().qLLw0g(mK94T, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        this.oZ7qYn = RangesKt.coerceAtLeast(j10, 900000L);
        if (j11 < 300000) {
            androidx.work.H8UuVVi.ivfTYNl().qLLw0g(mK94T, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j11 > this.oZ7qYn) {
            androidx.work.H8UuVVi.ivfTYNl().qLLw0g(mK94T, "Flex duration greater than interval duration; Changed to " + j10);
        }
        this.rjljd6i = RangesKt.coerceIn(j11, 300000L, this.oZ7qYn);
    }

    public String toString() {
        return "{WorkSpec: " + this.eszJ2B0a + '}';
    }

    public final boolean uTIfLNK0() {
        return this.aXYSYCVY == QLaNltKD.RFQ3AA8.ENQUEUED && this.qLLw0g > 0;
    }

    public final boolean uYRSwDm() {
        return this.oZ7qYn != 0;
    }

    public final void yxejkub(long j10) {
        if (j10 > 18000000) {
            androidx.work.H8UuVVi.ivfTYNl().qLLw0g(mK94T, "Backoff delay duration exceeds maximum value");
        }
        if (j10 < 10000) {
            androidx.work.H8UuVVi.ivfTYNl().qLLw0g(mK94T, "Backoff delay duration less than minimum value");
        }
        this.uTIfLNK0 = RangesKt.coerceIn(j10, 10000L, 18000000L);
    }

    public final JmXmcSi zDWsfFRp(String id2, QLaNltKD.RFQ3AA8 state, String workerClassName, String inputMergerClassName, androidx.work.XbU7b input, androidx.work.XbU7b output, long j10, long j11, long j12, androidx.work.N1vNRFSd constraints, int i10, androidx.work.MY3jR backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, EY5bX outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, String str) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(inputMergerClassName, "inputMergerClassName");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new JmXmcSi(id2, state, workerClassName, inputMergerClassName, input, output, j10, j11, j12, constraints, i10, backoffPolicy, j13, j14, j15, j16, z10, outOfQuotaPolicy, i11, i12, j17, i13, i14, str);
    }

    public final int zPJpxWz() {
        return this.sMxPLer;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ JmXmcSi(String str, QLaNltKD.RFQ3AA8 rfq3aa8, String str2, String str3, androidx.work.XbU7b xbU7b, androidx.work.XbU7b xbU7b2, long j10, long j11, long j12, androidx.work.N1vNRFSd n1vNRFSd, int i10, androidx.work.MY3jR mY3jR, long j13, long j14, long j15, long j16, boolean z10, EY5bX eY5bX, int i11, int i12, long j17, int i13, int i14, String str4, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        QLaNltKD.RFQ3AA8 rfq3aa9 = (i15 & 2) != 0 ? QLaNltKD.RFQ3AA8.ENQUEUED : rfq3aa8;
        if ((i15 & 8) != 0) {
            String name = OverwritingInputMerger.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "OverwritingInputMerger::class.java.name");
            str5 = name;
        } else {
            str5 = str3;
        }
        this(str, rfq3aa9, str2, str5, (i15 & 16) != 0 ? androidx.work.XbU7b.eLbhX59K : xbU7b, (i15 & 32) != 0 ? androidx.work.XbU7b.eLbhX59K : xbU7b2, (i15 & 64) != 0 ? 0L : j10, (i15 & 128) != 0 ? 0L : j11, (i15 & 256) != 0 ? 0L : j12, (i15 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? androidx.work.N1vNRFSd.qLLw0g : n1vNRFSd, (i15 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : i10, (i15 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? androidx.work.MY3jR.EXPONENTIAL : mY3jR, (i15 & 4096) != 0 ? 30000L : j13, (i15 & 8192) != 0 ? -1L : j14, (i15 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) == 0 ? j15 : 0L, (32768 & i15) != 0 ? -1L : j16, (65536 & i15) != 0 ? false : z10, (131072 & i15) != 0 ? EY5bX.RUN_AS_NON_EXPEDITED_WORK_REQUEST : eY5bX, (262144 & i15) != 0 ? 0 : i11, (524288 & i15) != 0 ? 0 : i12, (1048576 & i15) != 0 ? Long.MAX_VALUE : j17, (2097152 & i15) != 0 ? 0 : i13, (4194304 & i15) != 0 ? -256 : i14, (i15 & 8388608) != 0 ? null : str4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JmXmcSi(String id2, String workerClassName_) {
        this(id2, null, workerClassName_, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777210, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workerClassName_, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JmXmcSi(String newId, JmXmcSi other) {
        this(newId, other.aXYSYCVY, other.eLbhX59K, other.zDWsfFRp, new androidx.work.XbU7b(other.ivfTYNl), new androidx.work.XbU7b(other.osx7Pl0E), other.dUI84, other.oZ7qYn, other.rjljd6i, new androidx.work.N1vNRFSd(other.zPJpxWz), other.qLLw0g, other.q1ORKN, other.uTIfLNK0, other.uYRSwDm, other.yxejkub, other.mTWLV, other.rJCQt16, other.jAM6dcNA, other.rtsRj, 0, other.n84TFkA9, other.bsO5Vo, other.sMxPLer, other.c1pvtY, 524288, null);
        Intrinsics.checkNotNullParameter(newId, "newId");
        Intrinsics.checkNotNullParameter(other, "other");
    }
}
