package Jf;

import Vn.PYiNAdIe;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class UjGBKKw {
    public static final UjGBKKw eszJ2B0a = new UjGBKKw();
    public static final ConcurrentHashMap aXYSYCVY = new ConcurrentHashMap();
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;

        public MY3jR(String screenType, String deliveryPath, String abCohort) {
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            Intrinsics.checkNotNullParameter(deliveryPath, "deliveryPath");
            Intrinsics.checkNotNullParameter(abCohort, "abCohort");
            this.eszJ2B0a = screenType;
            this.aXYSYCVY = deliveryPath;
            this.eLbhX59K = abCohort;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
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
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "ScreenOpenEnrichment(screenType=" + this.eszJ2B0a + ", deliveryPath=" + this.aXYSYCVY + ", abCohort=" + this.eLbhX59K + ")";
        }
    }

    public static /* synthetic */ void aXYSYCVY(String str, boolean z10, long j10, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = System.currentTimeMillis();
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        eszJ2B0a(str, z10, j10, str2);
    }

    public static /* synthetic */ void bsO5Vo(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        n84TFkA9(str, str2, str3);
    }

    public static final void c1pvtY(String str, String str2) {
        UjGBKKw ujGBKKw = eszJ2B0a;
        AfGFIA afGFIAWtGiK9b = ujGBKKw.wtGiK9b(str);
        if (afGFIAWtGiK9b != null) {
            afGFIAWtGiK9b.wtGiK9b();
            if (str2 != null && !StringsKt.isBlank(str2)) {
                afGFIAWtGiK9b.jdF33N(str2);
            }
            RkdvoZ.eszJ2B0a.dUI84(afGFIAWtGiK9b.ceTXybVl());
            ujGBKKw.q1ORKN(afGFIAWtGiK9b);
        }
    }

    public static final void eImdmIyv(String str, String str2) {
        String string;
        AfGFIA afGFIAWtGiK9b;
        if (str2 == null || (string = StringsKt.trim((CharSequence) str2).toString()) == null) {
            return;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null || (afGFIAWtGiK9b = eszJ2B0a.wtGiK9b(str)) == null) {
            return;
        }
        afGFIAWtGiK9b.gA0EO(string);
    }

    public static final void eLbhX59K(String str, boolean z10, long j10, String str2) {
        String string;
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
            return;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null || aXYSYCVY.containsKey(string)) {
            return;
        }
        eszJ2B0a(string, z10, j10, str2);
    }

    public static final void eszJ2B0a(String str, boolean z10, long j10, String str2) {
        String string;
        Object objM429constructorimpl;
        String string2;
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
            return;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return;
        }
        aXYSYCVY.put(string, new AfGFIA(string, z10, j10));
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(p497q7.Lx1jI.nCkWf(SvaBAkIt.aXYSYCVY.eLbhX59K().getApplicationContext()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        String str3 = (String) objM429constructorimpl;
        AfGFIA afGFIA = (AfGFIA) aXYSYCVY.get(string);
        if (afGFIA != null) {
            afGFIA.sgXstV(j10);
            afGFIA.z3luKc(str3);
            if (str2 != null && (string2 = StringsKt.trim((CharSequence) str2).toString()) != null) {
                String str4 = string2.length() > 0 ? string2 : null;
                if (str4 != null) {
                    afGFIA.myMyVU(str4);
                }
            }
            RkdvoZ.eszJ2B0a.q1ORKN(afGFIA.ceTXybVl());
        }
    }

    public static final void gA0EO(String str, String str2) {
        String string;
        String string2;
        AfGFIA afGFIA;
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
            return;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null || str2 == null || (string2 = StringsKt.trim((CharSequence) str2).toString()) == null) {
            return;
        }
        String str3 = string2.length() > 0 ? string2 : null;
        if (str3 == null || (afGFIA = (AfGFIA) aXYSYCVY.get(string)) == null) {
            return;
        }
        afGFIA.myMyVU(str3);
    }

    public static final void ivfTYNl(String str) {
        String string;
        AfGFIA afGFIA;
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
            return;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null || (afGFIA = (AfGFIA) aXYSYCVY.remove(string)) == null) {
            return;
        }
        eszJ2B0a.rjljd6i(afGFIA);
    }

    public static final void jAM6dcNA(String str) {
        AfGFIA afGFIAWtGiK9b = eszJ2B0a.wtGiK9b(str);
        if (afGFIAWtGiK9b != null) {
            afGFIAWtGiK9b.eTQUrp();
        }
    }

    public static final void mK94T(String str, String str2) {
        UjGBKKw ujGBKKw = eszJ2B0a;
        AfGFIA afGFIAWtGiK9b = ujGBKKw.wtGiK9b(str);
        if (afGFIAWtGiK9b != null) {
            if (str2 != null && !StringsKt.isBlank(str2)) {
                afGFIAWtGiK9b.jdF33N(str2);
            }
            AfGFIA.c1pvtY(afGFIAWtGiK9b, 0L, 1, null);
            AfGFIA.AAnYcst aAnYcstCeTXybVl = afGFIAWtGiK9b.ceTXybVl();
            ujGBKKw.qLLw0g(afGFIAWtGiK9b, ujGBKKw.eTQUrp(aAnYcstCeTXybVl), ujGBKKw.osx7Pl0E(aAnYcstCeTXybVl));
            ujGBKKw.zPJpxWz(afGFIAWtGiK9b);
            ujGBKKw.q1ORKN(afGFIAWtGiK9b);
        }
    }

    public static /* synthetic */ void mTWLV(String str, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = System.currentTimeMillis();
        }
        yxejkub(str, j10);
    }

    public static final void n84TFkA9(String str, String str2, String str3) {
        AfGFIA afGFIAWtGiK9b = eszJ2B0a.wtGiK9b(str);
        if (afGFIAWtGiK9b != null) {
            afGFIAWtGiK9b.n84TFkA9();
            RkdvoZ.eszJ2B0a.rjljd6i(afGFIAWtGiK9b.ceTXybVl(), str2, str3);
        }
    }

    public static final MY3jR nyeBEo(String str) {
        AfGFIA.AAnYcst aAnYcstCeTXybVl;
        AfGFIA afGFIAWtGiK9b = eszJ2B0a.wtGiK9b(str);
        if (afGFIAWtGiK9b == null || (aAnYcstCeTXybVl = afGFIAWtGiK9b.ceTXybVl()) == null) {
            return null;
        }
        IMpOqqn iMpOqqn = IMpOqqn.eszJ2B0a;
        return new MY3jR(iMpOqqn.eLbhX59K(aAnYcstCeTXybVl.rtsRj(), aAnYcstCeTXybVl.qLLw0g()), iMpOqqn.eszJ2B0a(aAnYcstCeTXybVl.bsO5Vo()), aAnYcstCeTXybVl.eszJ2B0a() ? PYiNAdIe.eszJ2B0a.fXes1Jl() : PYiNAdIe.eszJ2B0a.x9HKE());
    }

    public static final void oyaOvpOs(String str) {
        AfGFIA afGFIAWtGiK9b = eszJ2B0a.wtGiK9b(str);
        if (afGFIAWtGiK9b != null) {
            afGFIAWtGiK9b.eTQUrp();
        }
    }

    public static final void rJCQt16(String str) {
        UjGBKKw ujGBKKw = eszJ2B0a;
        AfGFIA afGFIAWtGiK9b = ujGBKKw.wtGiK9b(str);
        if (afGFIAWtGiK9b != null) {
            afGFIAWtGiK9b.eImdmIyv();
            afGFIAWtGiK9b.uTIfLNK0();
            AfGFIA.AAnYcst aAnYcstCeTXybVl = afGFIAWtGiK9b.ceTXybVl();
            RkdvoZ.eszJ2B0a.eLbhX59K(aAnYcstCeTXybVl, ujGBKKw.dUI84(aAnYcstCeTXybVl.aXYSYCVY(), Long.valueOf(System.currentTimeMillis())));
        }
    }

    public static final void rtsRj(String str, int i10, String str2) {
        UjGBKKw ujGBKKw = eszJ2B0a;
        AfGFIA afGFIAWtGiK9b = ujGBKKw.wtGiK9b(str);
        if (afGFIAWtGiK9b != null) {
            afGFIAWtGiK9b.eTQUrp();
            afGFIAWtGiK9b.dUI84(i10);
            if (str2 != null) {
                if (StringsKt.isBlank(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    afGFIAWtGiK9b.gA0EO(str2);
                }
            }
            AfGFIA.c1pvtY(afGFIAWtGiK9b, 0L, 1, null);
            if (afGFIAWtGiK9b.rJCQt16()) {
                AfGFIA.AAnYcst aAnYcstCeTXybVl = afGFIAWtGiK9b.ceTXybVl();
                if (aAnYcstCeTXybVl.sMxPLer() == null) {
                    throw new IllegalStateException("sse_event_enrich emit requires within_animation_window");
                }
                RkdvoZ.eszJ2B0a.osx7Pl0E(aAnYcstCeTXybVl);
            }
            ujGBKKw.zPJpxWz(afGFIAWtGiK9b);
        }
    }

    public static final void sMxPLer(String str) {
        AfGFIA afGFIAWtGiK9b = eszJ2B0a.wtGiK9b(str);
        if (afGFIAWtGiK9b != null) {
            afGFIAWtGiK9b.nyeBEo();
            RkdvoZ.eszJ2B0a.zPJpxWz(afGFIAWtGiK9b.ceTXybVl());
        }
    }

    public static final void uTIfLNK0(String str, String str2, Integer num) {
        UjGBKKw ujGBKKw;
        AfGFIA afGFIAWtGiK9b;
        if (AfGFIA.jdF33N.eszJ2B0a(str2) && (afGFIAWtGiK9b = (ujGBKKw = eszJ2B0a).wtGiK9b(str)) != null) {
            if (num != null) {
                afGFIAWtGiK9b.egsKh(num.intValue());
            }
            boolean zOZ7qYn = afGFIAWtGiK9b.ceTXybVl().oZ7qYn();
            afGFIAWtGiK9b.mK94T(str2);
            AfGFIA.c1pvtY(afGFIAWtGiK9b, 0L, 1, null);
            AfGFIA.AAnYcst aAnYcstCeTXybVl = afGFIAWtGiK9b.ceTXybVl();
            Long lETQUrp = ujGBKKw.eTQUrp(aAnYcstCeTXybVl);
            Long lOsx7Pl0E = ujGBKKw.osx7Pl0E(aAnYcstCeTXybVl);
            if (!zOZ7qYn) {
                RkdvoZ.eszJ2B0a.zDWsfFRp(aAnYcstCeTXybVl, lETQUrp, lOsx7Pl0E, afGFIAWtGiK9b.d3penA());
            }
            ujGBKKw.qLLw0g(afGFIAWtGiK9b, lETQUrp, lOsx7Pl0E);
            ujGBKKw.q1ORKN(afGFIAWtGiK9b);
        }
    }

    public static final void uYRSwDm(String str) {
        mTWLV(str, 0L, 2, null);
    }

    public static final void yxejkub(String str, long j10) {
        String string;
        AfGFIA afGFIA;
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
            return;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null || (afGFIA = (AfGFIA) aXYSYCVY.get(string)) == null) {
            return;
        }
        afGFIA.bsO5Vo(j10);
    }

    public static /* synthetic */ void zDWsfFRp(String str, boolean z10, long j10, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = System.currentTimeMillis();
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        eLbhX59K(str, z10, j10, str2);
    }

    public final Long dUI84(Long l10, Long l11) {
        if (l10 == null || l11 == null) {
            return null;
        }
        return Long.valueOf(RangesKt.coerceAtLeast(l11.longValue() - l10.longValue(), 0L));
    }

    public final Long eTQUrp(AfGFIA.AAnYcst aAnYcst) {
        return dUI84(Long.valueOf(aAnYcst.ivfTYNl()), aAnYcst.rJCQt16());
    }

    public final boolean jdF33N(AfGFIA.AAnYcst aAnYcst) {
        if (aAnYcst.oZ7qYn()) {
            return aAnYcst.yxejkub() || aAnYcst.uTIfLNK0();
        }
        return false;
    }

    public final void oZ7qYn(AfGFIA afGFIA) {
        if (afGFIA.ceTXybVl().eszJ2B0a() && afGFIA.rjljd6i()) {
            RkdvoZ.eszJ2B0a.qLLw0g(afGFIA.ceTXybVl());
        }
    }

    public final Long osx7Pl0E(AfGFIA.AAnYcst aAnYcst) {
        return dUI84(aAnYcst.aXYSYCVY(), aAnYcst.rJCQt16());
    }

    public final void q1ORKN(AfGFIA afGFIA) {
        if (jdF33N(afGFIA.ceTXybVl())) {
            oZ7qYn(afGFIA);
        }
    }

    public final void qLLw0g(AfGFIA afGFIA, Long l10, Long l11) {
        AfGFIA.AAnYcst aAnYcstCeTXybVl = afGFIA.ceTXybVl();
        if (!aAnYcstCeTXybVl.eszJ2B0a() || aAnYcstCeTXybVl.q1ORKN() || l10 == null) {
            return;
        }
        RkdvoZ.eszJ2B0a.oZ7qYn(aAnYcstCeTXybVl, l10, l11);
        afGFIA.oyaOvpOs();
    }

    public final void rjljd6i(AfGFIA afGFIA) {
        AfGFIA.AAnYcst aAnYcstCeTXybVl = afGFIA.ceTXybVl();
        if (aAnYcstCeTXybVl.yxejkub() || aAnYcstCeTXybVl.oZ7qYn()) {
            oZ7qYn(afGFIA);
        }
    }

    public final AfGFIA wtGiK9b(String str) {
        String string;
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return (AfGFIA) aXYSYCVY.get(string);
            }
        }
        return null;
    }

    public final void zPJpxWz(AfGFIA afGFIA) {
        AfGFIA.AAnYcst aAnYcstCeTXybVl = afGFIA.ceTXybVl();
        if (aAnYcstCeTXybVl.rjljd6i() && aAnYcstCeTXybVl.jAM6dcNA() && afGFIA.uYRSwDm()) {
            RkdvoZ.eszJ2B0a.ivfTYNl(afGFIA.ceTXybVl());
        }
    }
}
