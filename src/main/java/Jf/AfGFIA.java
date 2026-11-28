package Jf;

import Vn.PYiNAdIe;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AfGFIA {
    public final boolean aXYSYCVY;
    public String bsO5Vo;
    public Long c1pvtY;
    public String dUI84;
    public String eImdmIyv;
    public final Object eLbhX59K;
    public boolean eTQUrp;
    public final String eszJ2B0a;
    public Long ivfTYNl;
    public boolean jAM6dcNA;
    public boolean mK94T;
    public int mTWLV;
    public String n84TFkA9;
    public boolean nyeBEo;
    public Long oZ7qYn;
    public long osx7Pl0E;
    public boolean oyaOvpOs;
    public Long q1ORKN;
    public Long qLLw0g;
    public boolean rJCQt16;
    public Long rjljd6i;
    public boolean rtsRj;
    public Integer sMxPLer;
    public Long uTIfLNK0;
    public Long uYRSwDm;
    public boolean wtGiK9b;
    public Long yxejkub;
    public String zDWsfFRp;
    public Long zPJpxWz;
    public static final MY3jR jdF33N = new MY3jR(null);
    public static final int gA0EO = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final boolean aXYSYCVY;
        public final Integer bsO5Vo;
        public final boolean c1pvtY;
        public final Long dUI84;
        public final boolean eImdmIyv;
        public final String eLbhX59K;
        public final String eTQUrp;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final boolean jAM6dcNA;
        public final boolean mK94T;
        public final boolean mTWLV;
        public final String n84TFkA9;
        public final boolean nyeBEo;
        public final Long oZ7qYn;
        public final Long osx7Pl0E;
        public final String oyaOvpOs;
        public final Long q1ORKN;
        public final Long qLLw0g;
        public final boolean rJCQt16;
        public final Long rjljd6i;
        public final String rtsRj;
        public final Long sMxPLer;
        public final boolean uTIfLNK0;
        public final Long uYRSwDm;
        public final boolean wtGiK9b;
        public final int yxejkub;
        public final Long zDWsfFRp;
        public final Long zPJpxWz;

        public AAnYcst(String txnId, boolean z10, String eventCategory, Long l10, long j10, Long l11, Long l12, Long l13, Long l14, Long l15, Long l16, Long l17, boolean z11, Long l18, int i10, boolean z12, boolean z13, boolean z14, String str, String str2, String str3, Integer num, Long l19, boolean z15, boolean z16, boolean z17, String str4, boolean z18, boolean z19) {
            Intrinsics.checkNotNullParameter(txnId, "txnId");
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            this.eszJ2B0a = txnId;
            this.aXYSYCVY = z10;
            this.eLbhX59K = eventCategory;
            this.zDWsfFRp = l10;
            this.ivfTYNl = j10;
            this.osx7Pl0E = l11;
            this.dUI84 = l12;
            this.oZ7qYn = l13;
            this.rjljd6i = l14;
            this.zPJpxWz = l15;
            this.qLLw0g = l16;
            this.q1ORKN = l17;
            this.uTIfLNK0 = z11;
            this.uYRSwDm = l18;
            this.yxejkub = i10;
            this.mTWLV = z12;
            this.rJCQt16 = z13;
            this.jAM6dcNA = z14;
            this.rtsRj = str;
            this.oyaOvpOs = str2;
            this.n84TFkA9 = str3;
            this.bsO5Vo = num;
            this.sMxPLer = l19;
            this.c1pvtY = z15;
            this.eImdmIyv = z16;
            this.mK94T = z17;
            this.eTQUrp = str4;
            this.nyeBEo = z18;
            this.wtGiK9b = z19;
        }

        public final Long aXYSYCVY() {
            return this.rjljd6i;
        }

        public final String bsO5Vo() {
            return this.rtsRj;
        }

        public final Long dUI84() {
            return this.q1ORKN;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && this.ivfTYNl == aAnYcst.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, aAnYcst.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, aAnYcst.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, aAnYcst.q1ORKN) && this.uTIfLNK0 == aAnYcst.uTIfLNK0 && Intrinsics.areEqual(this.uYRSwDm, aAnYcst.uYRSwDm) && this.yxejkub == aAnYcst.yxejkub && this.mTWLV == aAnYcst.mTWLV && this.rJCQt16 == aAnYcst.rJCQt16 && this.jAM6dcNA == aAnYcst.jAM6dcNA && Intrinsics.areEqual(this.rtsRj, aAnYcst.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, aAnYcst.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, aAnYcst.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, aAnYcst.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, aAnYcst.sMxPLer) && this.c1pvtY == aAnYcst.c1pvtY && this.eImdmIyv == aAnYcst.eImdmIyv && this.mK94T == aAnYcst.mK94T && Intrinsics.areEqual(this.eTQUrp, aAnYcst.eTQUrp) && this.nyeBEo == aAnYcst.nyeBEo && this.wtGiK9b == aAnYcst.wtGiK9b;
        }

        public final boolean eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31;
            Long l10 = this.zDWsfFRp;
            int iHashCode2 = (((iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31) + Long.hashCode(this.ivfTYNl)) * 31;
            Long l11 = this.osx7Pl0E;
            int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
            Long l12 = this.dUI84;
            int iHashCode4 = (iHashCode3 + (l12 == null ? 0 : l12.hashCode())) * 31;
            Long l13 = this.oZ7qYn;
            int iHashCode5 = (iHashCode4 + (l13 == null ? 0 : l13.hashCode())) * 31;
            Long l14 = this.rjljd6i;
            int iHashCode6 = (iHashCode5 + (l14 == null ? 0 : l14.hashCode())) * 31;
            Long l15 = this.zPJpxWz;
            int iHashCode7 = (iHashCode6 + (l15 == null ? 0 : l15.hashCode())) * 31;
            Long l16 = this.qLLw0g;
            int iHashCode8 = (iHashCode7 + (l16 == null ? 0 : l16.hashCode())) * 31;
            Long l17 = this.q1ORKN;
            int iHashCode9 = (((iHashCode8 + (l17 == null ? 0 : l17.hashCode())) * 31) + Boolean.hashCode(this.uTIfLNK0)) * 31;
            Long l18 = this.uYRSwDm;
            int iHashCode10 = (((((((((iHashCode9 + (l18 == null ? 0 : l18.hashCode())) * 31) + Integer.hashCode(this.yxejkub)) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + Boolean.hashCode(this.rJCQt16)) * 31) + Boolean.hashCode(this.jAM6dcNA)) * 31;
            String str = this.rtsRj;
            int iHashCode11 = (iHashCode10 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.oyaOvpOs;
            int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.n84TFkA9;
            int iHashCode13 = (iHashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.bsO5Vo;
            int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
            Long l19 = this.sMxPLer;
            int iHashCode15 = (((((((iHashCode14 + (l19 == null ? 0 : l19.hashCode())) * 31) + Boolean.hashCode(this.c1pvtY)) * 31) + Boolean.hashCode(this.eImdmIyv)) * 31) + Boolean.hashCode(this.mK94T)) * 31;
            String str4 = this.eTQUrp;
            return ((((iHashCode15 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.nyeBEo)) * 31) + Boolean.hashCode(this.wtGiK9b);
        }

        public final long ivfTYNl() {
            return this.ivfTYNl;
        }

        public final boolean jAM6dcNA() {
            return this.mK94T;
        }

        public final Long mTWLV() {
            return this.zDWsfFRp;
        }

        public final String n84TFkA9() {
            return this.oyaOvpOs;
        }

        public final boolean oZ7qYn() {
            return this.jAM6dcNA;
        }

        public final int osx7Pl0E() {
            return this.yxejkub;
        }

        public final String oyaOvpOs() {
            return this.eszJ2B0a;
        }

        public final boolean q1ORKN() {
            return this.wtGiK9b;
        }

        public final boolean qLLw0g() {
            return this.rJCQt16;
        }

        public final Long rJCQt16() {
            return this.uYRSwDm;
        }

        public final boolean rjljd6i() {
            return this.c1pvtY;
        }

        public final String rtsRj() {
            return this.eTQUrp;
        }

        public final Integer sMxPLer() {
            return this.bsO5Vo;
        }

        public String toString() {
            return "Snapshot(txnId=" + this.eszJ2B0a + ", abCohortSse=" + this.aXYSYCVY + ", eventCategory=" + this.eLbhX59K + ", tInitiatedEpochMs=" + this.zDWsfFRp + ", payClickEpochMs=" + this.ivfTYNl + ", sseOpenEpochMs=" + this.osx7Pl0E + ", sseSummaryEpochMs=" + this.dUI84 + ", sseFullEpochMs=" + this.oZ7qYn + ", debitApiStartEpochMs=" + this.rjljd6i + ", firstPpsRenderEpochMs=" + this.zPJpxWz + ", pollStartEpochMs=" + this.qLLw0g + ", pollTerminalEpochMs=" + this.q1ORKN + ", sseStreamFailed=" + this.uTIfLNK0 + ", terminalEpochMs=" + this.uYRSwDm + ", pollCount=" + this.yxejkub + ", sseSummaryReceived=" + this.mTWLV + ", sseFullReceived=" + this.rJCQt16 + ", pollTerminalReceived=" + this.jAM6dcNA + ", winnerSource=" + this.rtsRj + ", txnStatus=" + this.oyaOvpOs + ", networkType=" + this.n84TFkA9 + ", withinAnimationWindow=" + this.bsO5Vo + ", sseEnrichEpochMs=" + this.sMxPLer + ", sseFullEnrichRecorded=" + this.c1pvtY + ", enrichOutcomeEmitted=" + this.eImdmIyv + ", terminalReached=" + this.mK94T + ", terminalScreenTier=" + this.eTQUrp + ", statusDeliveryOutcomeEmitted=" + this.nyeBEo + ", ssePerfEmitted=" + this.wtGiK9b + ")";
        }

        public final boolean uTIfLNK0() {
            return this.uTIfLNK0;
        }

        public final Long uYRSwDm() {
            return this.dUI84;
        }

        public final boolean yxejkub() {
            return this.mTWLV;
        }

        public final String zDWsfFRp() {
            return this.n84TFkA9;
        }

        public final Long zPJpxWz() {
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean eszJ2B0a(String str) {
            String upperCase;
            String string;
            if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
                upperCase = null;
            } else {
                upperCase = string.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            }
            if (upperCase == null) {
                return false;
            }
            int iHashCode = upperCase.hashCode();
            if (iHashCode == -1149187101) {
                return upperCase.equals("SUCCESS");
            }
            if (iHashCode != -368591510) {
                return iHashCode == 2012637000 && upperCase.equals("DEEMED");
            }
            return upperCase.equals("FAILURE");
        }

        public MY3jR() {
        }
    }

    public AfGFIA(String txnId, boolean z10, long j10) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        this.eszJ2B0a = txnId;
        this.aXYSYCVY = z10;
        this.eLbhX59K = new Object();
        this.zDWsfFRp = PYiNAdIe.eszJ2B0a.ooeq5BJc();
        this.osx7Pl0E = j10;
    }

    public static /* synthetic */ void c1pvtY(AfGFIA afGFIA, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = System.currentTimeMillis();
        }
        afGFIA.sMxPLer(j10);
    }

    public static final boolean jAM6dcNA(AfGFIA afGFIA) {
        return afGFIA.nyeBEo;
    }

    public static final Unit mTWLV(AfGFIA afGFIA) {
        afGFIA.wtGiK9b = true;
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(AfGFIA afGFIA) {
        afGFIA.mK94T = true;
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(AfGFIA afGFIA) {
        afGFIA.nyeBEo = true;
        return Unit.INSTANCE;
    }

    public static final boolean yxejkub(AfGFIA afGFIA) {
        return afGFIA.wtGiK9b;
    }

    public static final boolean zPJpxWz(AfGFIA afGFIA) {
        return afGFIA.mK94T;
    }

    public final void bsO5Vo(long j10) {
        synchronized (this.eLbhX59K) {
            try {
                if (this.qLLw0g == null) {
                    this.qLLw0g = Long.valueOf(j10);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final AAnYcst ceTXybVl() {
        AAnYcst aAnYcst;
        boolean z10;
        boolean z11;
        synchronized (this.eLbhX59K) {
            try {
                String str = this.eszJ2B0a;
                boolean z12 = this.aXYSYCVY;
                String str2 = this.zDWsfFRp;
                Long l10 = this.ivfTYNl;
                long j10 = this.osx7Pl0E;
                Long l11 = this.oZ7qYn;
                Long l12 = this.rjljd6i;
                Long l13 = this.zPJpxWz;
                Long l14 = this.qLLw0g;
                Long l15 = this.q1ORKN;
                Long l16 = this.uTIfLNK0;
                Long l17 = this.uYRSwDm;
                boolean z13 = this.rJCQt16;
                Long l18 = this.yxejkub;
                int i10 = this.mTWLV;
                boolean z14 = this.jAM6dcNA;
                boolean z15 = this.rtsRj;
                boolean z16 = this.oyaOvpOs;
                String str3 = this.n84TFkA9;
                String str4 = this.bsO5Vo;
                String str5 = this.dUI84;
                Integer num = this.sMxPLer;
                Long l19 = this.c1pvtY;
                boolean z17 = this.nyeBEo;
                boolean z18 = this.wtGiK9b;
                if (l18 == null) {
                    z10 = z18;
                    if (!jdF33N.eszJ2B0a(str4)) {
                        z11 = false;
                    }
                    aAnYcst = new AAnYcst(str, z12, str2, l10, j10, l11, l12, l13, l14, l15, l16, l17, z13, l18, i10, z14, z15, z16, str3, str4, str5, num, l19, z17, z10, z11, this.eImdmIyv, this.mK94T, this.eTQUrp);
                } else {
                    z10 = z18;
                }
                z11 = true;
                aAnYcst = new AAnYcst(str, z12, str2, l10, j10, l11, l12, l13, l14, l15, l16, l17, z13, l18, i10, z14, z15, z16, str3, str4, str5, num, l19, z17, z10, z11, this.eImdmIyv, this.mK94T, this.eTQUrp);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aAnYcst;
    }

    public final String d3penA() {
        String strZ7dOGDJj;
        synchronized (this.eLbhX59K) {
            try {
                if (!this.aXYSYCVY) {
                    strZ7dOGDJj = PYiNAdIe.eszJ2B0a.rh9WiwZN();
                } else if (q1ORKN() && !this.oyaOvpOs) {
                    strZ7dOGDJj = PYiNAdIe.eszJ2B0a.xCDhZop();
                } else if (this.oyaOvpOs && q1ORKN()) {
                    String str = this.n84TFkA9;
                    PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
                    strZ7dOGDJj = Intrinsics.areEqual(str, pYiNAdIe.nIFKgj6()) ? pYiNAdIe.xCDhZop() : pYiNAdIe.z7dOGDJj();
                } else {
                    strZ7dOGDJj = this.oyaOvpOs ? PYiNAdIe.eszJ2B0a.z7dOGDJj() : PYiNAdIe.eszJ2B0a.z7dOGDJj();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strZ7dOGDJj;
    }

    public final void dUI84(int i10) {
        synchronized (this.eLbhX59K) {
            try {
                this.sMxPLer = Integer.valueOf(i10);
                if (this.c1pvtY == null) {
                    this.c1pvtY = Long.valueOf(System.currentTimeMillis());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void eImdmIyv() {
        synchronized (this.eLbhX59K) {
            try {
                if (this.uTIfLNK0 == null) {
                    this.uTIfLNK0 = Long.valueOf(System.currentTimeMillis());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void eTQUrp() {
        synchronized (this.eLbhX59K) {
            try {
                this.rtsRj = true;
                if (this.zPJpxWz == null) {
                    this.zPJpxWz = Long.valueOf(System.currentTimeMillis());
                }
                fk0tr();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void egsKh(int i10) {
        synchronized (this.eLbhX59K) {
            this.mTWLV = RangesKt.coerceAtLeast(i10, 0);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final int f4bPf(String str) {
        switch (str.hashCode()) {
            case -1555245113:
                return !str.equals("FULL_PENDING") ? 0 : 2;
            case -61917879:
                return !str.equals("POLL_UPDATE") ? 0 : 2;
            case 269598762:
                return !str.equals("SUMMARY_SUCCESS") ? 0 : 1;
            case 909238739:
                return !str.equals("TERMINAL_FINAL") ? 0 : 3;
            default:
                return 0;
        }
    }

    public final void fk0tr() {
        String strNIFKgj6;
        if (!this.aXYSYCVY) {
            strNIFKgj6 = PYiNAdIe.eszJ2B0a.qUyc9v();
        } else if (!q1ORKN() || this.oyaOvpOs) {
            strNIFKgj6 = ((!this.oyaOvpOs || q1ORKN()) && q1ORKN()) ? PYiNAdIe.eszJ2B0a.nIFKgj6() : PYiNAdIe.eszJ2B0a.qUyc9v();
        } else {
            strNIFKgj6 = PYiNAdIe.eszJ2B0a.nIFKgj6();
        }
        String str = this.n84TFkA9;
        if (str == null) {
            this.n84TFkA9 = strNIFKgj6;
            return;
        }
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        if (Intrinsics.areEqual(str, pYiNAdIe.qUyc9v()) && Intrinsics.areEqual(strNIFKgj6, pYiNAdIe.nIFKgj6()) && !this.oyaOvpOs) {
            this.n84TFkA9 = strNIFKgj6;
        }
    }

    public final void gA0EO(String tier) {
        Intrinsics.checkNotNullParameter(tier, "tier");
        if (StringsKt.isBlank(tier)) {
            return;
        }
        synchronized (this.eLbhX59K) {
            try {
                int iF4bPf = f4bPf(tier);
                String str = this.eImdmIyv;
                if (iF4bPf >= (str != null ? f4bPf(str) : 0)) {
                    this.eImdmIyv = tier;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void jdF33N(String str) {
        synchronized (this.eLbhX59K) {
            if (str == null) {
                try {
                    str = this.bsO5Vo;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.bsO5Vo = str;
            if (this.yxejkub == null) {
                this.yxejkub = Long.valueOf(System.currentTimeMillis());
            }
            fk0tr();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void mK94T(String str) {
        synchronized (this.eLbhX59K) {
            try {
                this.oyaOvpOs = true;
                if (str == null) {
                    str = this.bsO5Vo;
                }
                this.bsO5Vo = str;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.uYRSwDm == null) {
                    this.uYRSwDm = Long.valueOf(jCurrentTimeMillis);
                }
                if (this.yxejkub == null) {
                    this.yxejkub = Long.valueOf(jCurrentTimeMillis);
                }
                fk0tr();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void myMyVU(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        synchronized (this.eLbhX59K) {
            try {
                if (!StringsKt.isBlank(category)) {
                    this.zDWsfFRp = category;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void n84TFkA9() {
        synchronized (this.eLbhX59K) {
            this.rJCQt16 = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void nyeBEo() {
        synchronized (this.eLbhX59K) {
            try {
                if (this.oZ7qYn == null) {
                    this.oZ7qYn = Long.valueOf(System.currentTimeMillis());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean oZ7qYn(Function0 function0, Function0 function1) {
        boolean z10;
        synchronized (this.eLbhX59K) {
            if (((Boolean) function0.invoke()).booleanValue()) {
                z10 = false;
            } else {
                function1.invoke();
                z10 = true;
            }
        }
        return z10;
    }

    public final void oyaOvpOs() {
        synchronized (this.eLbhX59K) {
            this.eTQUrp = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean q1ORKN() {
        return this.jAM6dcNA || this.rtsRj;
    }

    public final boolean rJCQt16() {
        return oZ7qYn(new Function0() { // from class: Jf.EY5bX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AfGFIA.jAM6dcNA(this.njNibPNp));
            }
        }, new Function0() { // from class: Jf.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AfGFIA.rtsRj(this.njNibPNp);
            }
        });
    }

    public final boolean rjljd6i() {
        return oZ7qYn(new Function0() { // from class: Jf.GMtmhHQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AfGFIA.zPJpxWz(this.njNibPNp));
            }
        }, new Function0() { // from class: Jf.ZKBAd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AfGFIA.qLLw0g(this.njNibPNp);
            }
        });
    }

    public final void sMxPLer(long j10) {
        synchronized (this.eLbhX59K) {
            try {
                if (this.q1ORKN == null) {
                    this.q1ORKN = Long.valueOf(j10);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void sgXstV(long j10) {
        synchronized (this.eLbhX59K) {
            this.ivfTYNl = Long.valueOf(j10);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void uTIfLNK0() {
        synchronized (this.eLbhX59K) {
            this.mTWLV++;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean uYRSwDm() {
        return oZ7qYn(new Function0() { // from class: Jf.AliKj1I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AfGFIA.yxejkub(this.njNibPNp));
            }
        }, new Function0() { // from class: Jf.ItX6BnZf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AfGFIA.mTWLV(this.njNibPNp);
            }
        });
    }

    public final void wtGiK9b() {
        synchronized (this.eLbhX59K) {
            try {
                this.jAM6dcNA = true;
                if (this.rjljd6i == null) {
                    this.rjljd6i = Long.valueOf(System.currentTimeMillis());
                }
                if (this.q1ORKN == null) {
                    this.q1ORKN = this.rjljd6i;
                }
                fk0tr();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void z3luKc(String str) {
        synchronized (this.eLbhX59K) {
            this.dUI84 = str;
            Unit unit = Unit.INSTANCE;
        }
    }
}
