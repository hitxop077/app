package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.CpUzy;
import java.util.Collection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public int aXYSYCVY;
    public boolean eLbhX59K;
    public SFMiYa eszJ2B0a;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void q1ORKN(Function1 function1) {
            synchronized (VI3TfJlk.ceTXybVl()) {
                VI3TfJlk.rjljd6i = CollectionsKt.minus(VI3TfJlk.rjljd6i, function1);
                Unit unit = Unit.INSTANCE;
            }
            VI3TfJlk.nyeBEo();
        }

        public static final void zPJpxWz(Function2 function2) {
            synchronized (VI3TfJlk.ceTXybVl()) {
                VI3TfJlk.oZ7qYn = CollectionsKt.minus(VI3TfJlk.oZ7qYn, function2);
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void dUI84() {
            VI3TfJlk.egsKh().yxejkub();
        }

        public final Lx1jI eLbhX59K() {
            return VI3TfJlk.egsKh();
        }

        public final boolean ivfTYNl() {
            return VI3TfJlk.aXYSYCVY.eszJ2B0a() != null;
        }

        public final Lx1jI mTWLV(Function1 function1) {
            return VI3TfJlk.egsKh().c1pvtY(function1);
        }

        public final Object oZ7qYn(Function1 function1, Function1 function2, Function0 function0) {
            Lx1jI i1KGSb0S;
            if (function1 == null && function2 == null) {
                return function0.invoke();
            }
            Lx1jI lx1jI = (Lx1jI) VI3TfJlk.aXYSYCVY.eszJ2B0a();
            if (lx1jI instanceof I1KGSb0S) {
                I1KGSb0S i1KGSb0S2 = (I1KGSb0S) lx1jI;
                if (i1KGSb0S2.yiLiUsMh() == androidx.compose.runtime.RFQ3AA8.eszJ2B0a()) {
                    Function1 function1EgsKh = i1KGSb0S2.oZ7qYn();
                    Function1 function1QLLw0g = i1KGSb0S2.qLLw0g();
                    try {
                        ((I1KGSb0S) lx1jI).jNLC3lHE(VI3TfJlk.myMyVU(function1, function1EgsKh, false, 4, null));
                        ((I1KGSb0S) lx1jI).kOOHmYh(VI3TfJlk.sgXstV(function2, function1QLLw0g));
                        return function0.invoke();
                    } finally {
                        i1KGSb0S2.jNLC3lHE(function1EgsKh);
                        i1KGSb0S2.kOOHmYh(function1QLLw0g);
                    }
                }
            }
            if (lx1jI == null || (lx1jI instanceof RFQ3AA8)) {
                i1KGSb0S = new I1KGSb0S(lx1jI instanceof RFQ3AA8 ? (RFQ3AA8) lx1jI : null, function1, function2, true, false);
            } else {
                if (function1 == null) {
                    return function0.invoke();
                }
                i1KGSb0S = lx1jI.c1pvtY(function1);
            }
            try {
                Lx1jI lx1jIQ1ORKN = i1KGSb0S.q1ORKN();
                try {
                    Object objInvoke = function0.invoke();
                    i1KGSb0S.rtsRj(lx1jIQ1ORKN);
                    i1KGSb0S.zDWsfFRp();
                    return objInvoke;
                } catch (Throwable th2) {
                    i1KGSb0S.rtsRj(lx1jIQ1ORKN);
                    throw th2;
                }
            } catch (Throwable th3) {
                i1KGSb0S.zDWsfFRp();
                throw th3;
            }
        }

        public final Lx1jI osx7Pl0E(Lx1jI lx1jI) {
            if (lx1jI instanceof I1KGSb0S) {
                I1KGSb0S i1KGSb0S = (I1KGSb0S) lx1jI;
                if (i1KGSb0S.yiLiUsMh() == androidx.compose.runtime.RFQ3AA8.eszJ2B0a()) {
                    i1KGSb0S.jNLC3lHE(null);
                    return lx1jI;
                }
            }
            if (lx1jI instanceof UjGBKKw) {
                UjGBKKw ujGBKKw = (UjGBKKw) lx1jI;
                if (ujGBKKw.wtGiK9b() == androidx.compose.runtime.RFQ3AA8.eszJ2B0a()) {
                    ujGBKKw.fk0tr(null);
                    return lx1jI;
                }
            }
            Lx1jI lx1jIGA0EO = VI3TfJlk.gA0EO(lx1jI, null, false, 6, null);
            lx1jIGA0EO.q1ORKN();
            return lx1jIGA0EO;
        }

        public final XbU7b qLLw0g(final Function1 function1) {
            synchronized (VI3TfJlk.ceTXybVl()) {
                VI3TfJlk.rjljd6i = CollectionsKt.plus((Collection<? extends Function1>) VI3TfJlk.rjljd6i, function1);
                Unit unit = Unit.INSTANCE;
            }
            VI3TfJlk.nyeBEo();
            return new XbU7b() { // from class: androidx.compose.runtime.snapshots.JQAVH
                @Override // androidx.compose.runtime.snapshots.XbU7b
                public final void dispose() {
                    Lx1jI.MY3jR.q1ORKN(function1);
                }
            };
        }

        public final XbU7b rjljd6i(final Function2 function2) {
            VI3TfJlk.eTQUrp(VI3TfJlk.eszJ2B0a);
            synchronized (VI3TfJlk.ceTXybVl()) {
                VI3TfJlk.oZ7qYn = CollectionsKt.plus((Collection<? extends Function2>) VI3TfJlk.oZ7qYn, function2);
                Unit unit = Unit.INSTANCE;
            }
            return new XbU7b() { // from class: androidx.compose.runtime.snapshots.HicDZW
                @Override // androidx.compose.runtime.snapshots.XbU7b
                public final void dispose() {
                    Lx1jI.MY3jR.zPJpxWz(function2);
                }
            };
        }

        public final void uTIfLNK0(Lx1jI lx1jI, Lx1jI lx1jI2, Function1 function1) {
            if (lx1jI != lx1jI2) {
                lx1jI2.rtsRj(lx1jI);
                lx1jI2.zDWsfFRp();
            } else if (lx1jI instanceof I1KGSb0S) {
                ((I1KGSb0S) lx1jI).jNLC3lHE(function1);
            } else {
                if (lx1jI instanceof UjGBKKw) {
                    ((UjGBKKw) lx1jI).fk0tr(function1);
                    return;
                }
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + lx1jI).toString());
            }
        }

        public final void uYRSwDm() {
            boolean z10;
            synchronized (VI3TfJlk.ceTXybVl()) {
                androidx.collection.UjGBKKw ujGBKKwGA0EO = ((androidx.compose.runtime.snapshots.MY3jR) VI3TfJlk.zPJpxWz.get()).gA0EO();
                z10 = false;
                if (ujGBKKwGA0EO != null && ujGBKKwGA0EO.ivfTYNl()) {
                    z10 = true;
                }
            }
            if (z10) {
                VI3TfJlk.nyeBEo();
            }
        }

        public final RFQ3AA8 yxejkub(Function1 function1, Function1 function2) {
            RFQ3AA8 rfq3aa8SVizei;
            Lx1jI lx1jIEgsKh = VI3TfJlk.egsKh();
            RFQ3AA8 rfq3aa8 = lx1jIEgsKh instanceof RFQ3AA8 ? (RFQ3AA8) lx1jIEgsKh : null;
            if (rfq3aa8 == null || (rfq3aa8SVizei = rfq3aa8.sVizei(function1, function2)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            return rfq3aa8SVizei;
        }

        public final Lx1jI zDWsfFRp() {
            return (Lx1jI) VI3TfJlk.aXYSYCVY.eszJ2B0a();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Lx1jI(int i10, SFMiYa sFMiYa, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, sFMiYa);
    }

    public final void aXYSYCVY() {
        synchronized (VI3TfJlk.ceTXybVl()) {
            eLbhX59K();
            jAM6dcNA();
            Unit unit = Unit.INSTANCE;
        }
    }

    public void bsO5Vo(SFMiYa sFMiYa) {
        this.eszJ2B0a = sFMiYa;
    }

    public abstract Lx1jI c1pvtY(Function1 function1);

    public SFMiYa dUI84() {
        return this.eszJ2B0a;
    }

    public final int eImdmIyv() {
        int i10 = this.zDWsfFRp;
        this.zDWsfFRp = -1;
        return i10;
    }

    public void eLbhX59K() {
        VI3TfJlk.zDWsfFRp = VI3TfJlk.zDWsfFRp.mTWLV(osx7Pl0E());
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public void jAM6dcNA() {
        rJCQt16();
    }

    public final void mK94T() {
        if (this.eLbhX59K) {
            CpUzy.eszJ2B0a("Cannot use a disposed snapshot");
        }
    }

    public abstract void mTWLV(EY5bX eY5bX);

    public void n84TFkA9(int i10) {
        this.aXYSYCVY = i10;
    }

    public abstract Function1 oZ7qYn();

    public int osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final void oyaOvpOs(boolean z10) {
        this.eLbhX59K = z10;
    }

    public Lx1jI q1ORKN() {
        Lx1jI lx1jI = (Lx1jI) VI3TfJlk.aXYSYCVY.eszJ2B0a();
        VI3TfJlk.aXYSYCVY.aXYSYCVY(this);
        return lx1jI;
    }

    public abstract Function1 qLLw0g();

    public final void rJCQt16() {
        int i10 = this.zDWsfFRp;
        if (i10 >= 0) {
            VI3TfJlk.kOOHmYh(i10);
            this.zDWsfFRp = -1;
        }
    }

    public abstract boolean rjljd6i();

    public void rtsRj(Lx1jI lx1jI) {
        VI3TfJlk.aXYSYCVY.aXYSYCVY(lx1jI);
    }

    public void sMxPLer(int i10) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract void uTIfLNK0(Lx1jI lx1jI);

    public abstract void uYRSwDm(Lx1jI lx1jI);

    public abstract void yxejkub();

    public void zDWsfFRp() {
        this.eLbhX59K = true;
        synchronized (VI3TfJlk.ceTXybVl()) {
            rJCQt16();
            Unit unit = Unit.INSTANCE;
        }
    }

    public int zPJpxWz() {
        return 0;
    }

    public Lx1jI(int i10, SFMiYa sFMiYa) {
        this.eszJ2B0a = sFMiYa;
        this.aXYSYCVY = i10;
        this.zDWsfFRp = i10 != 0 ? VI3TfJlk.htsFy(i10, dUI84()) : -1;
    }
}
