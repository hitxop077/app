package androidx.compose.ui.node;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public boolean aXYSYCVY;
    public boolean dUI84;
    public boolean eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public boolean ivfTYNl;
    public AAnYcst oZ7qYn;
    public boolean osx7Pl0E;
    public final Map rjljd6i;
    public boolean zDWsfFRp;

    /* JADX INFO: renamed from: androidx.compose.ui.node.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0520MY3jR extends Lambda implements Function1 {
        public C0520MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(AAnYcst aAnYcst) {
            if (aAnYcst.bsO5Vo()) {
                if (aAnYcst.jAM6dcNA().dUI84()) {
                    aAnYcst.zlPyDfl();
                }
                Map map = aAnYcst.jAM6dcNA().rjljd6i;
                MY3jR mY3jR = MY3jR.this;
                for (Map.Entry entry : map.entrySet()) {
                    mY3jR.eLbhX59K((androidx.compose.ui.layout.MY3jR) entry.getKey(), ((Number) entry.getValue()).intValue(), aAnYcst.yRhi0ouT());
                }
                DrXCNOo9 drXCNOo9E6rmnLZn = aAnYcst.yRhi0ouT().e6rmnLZn();
                Intrinsics.checkNotNull(drXCNOo9E6rmnLZn);
                while (!Intrinsics.areEqual(drXCNOo9E6rmnLZn, MY3jR.this.osx7Pl0E().yRhi0ouT())) {
                    Set<androidx.compose.ui.layout.MY3jR> setKeySet = MY3jR.this.ivfTYNl(drXCNOo9E6rmnLZn).keySet();
                    MY3jR mY3jR2 = MY3jR.this;
                    for (androidx.compose.ui.layout.MY3jR mY3jR3 : setKeySet) {
                        mY3jR2.eLbhX59K(mY3jR3, mY3jR2.rjljd6i(drXCNOo9E6rmnLZn, mY3jR3), drXCNOo9E6rmnLZn);
                    }
                    drXCNOo9E6rmnLZn = drXCNOo9E6rmnLZn.e6rmnLZn();
                    Intrinsics.checkNotNull(drXCNOo9E6rmnLZn);
                }
            }
        }
    }

    public /* synthetic */ MY3jR(AAnYcst aAnYcst, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst);
    }

    public final boolean dUI84() {
        return this.aXYSYCVY;
    }

    public final void eLbhX59K(androidx.compose.ui.layout.MY3jR mY3jR, int i10, DrXCNOo9 drXCNOo9) {
        float f10 = i10;
        long jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(f10, f10);
        while (true) {
            jEszJ2B0a = zDWsfFRp(drXCNOo9, jEszJ2B0a);
            drXCNOo9 = drXCNOo9.e6rmnLZn();
            Intrinsics.checkNotNull(drXCNOo9);
            if (Intrinsics.areEqual(drXCNOo9, this.eszJ2B0a.yRhi0ouT())) {
                break;
            } else if (ivfTYNl(drXCNOo9).containsKey(mY3jR)) {
                float fRjljd6i = rjljd6i(drXCNOo9, mY3jR);
                jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(fRjljd6i, fRjljd6i);
            }
        }
        int iRound = Math.round(mY3jR instanceof androidx.compose.ui.layout.VI3TfJlk ? fu36n3.W7Cnq5.uYRSwDm(jEszJ2B0a) : fu36n3.W7Cnq5.uTIfLNK0(jEszJ2B0a));
        Map map = this.rjljd6i;
        if (map.containsKey(mY3jR)) {
            iRound = androidx.compose.ui.layout.AAnYcst.eLbhX59K(mY3jR, ((Number) MapsKt.getValue(this.rjljd6i, mY3jR)).intValue(), iRound);
        }
        map.put(mY3jR, Integer.valueOf(iRound));
    }

    public abstract Map ivfTYNl(DrXCNOo9 drXCNOo9);

    public final void jAM6dcNA(boolean z10) {
        this.dUI84 = z10;
    }

    public final void mTWLV() {
        this.aXYSYCVY = true;
        this.eLbhX59K = false;
        this.ivfTYNl = false;
        this.zDWsfFRp = false;
        this.osx7Pl0E = false;
        this.dUI84 = false;
        this.oZ7qYn = null;
    }

    public final void n84TFkA9(boolean z10) {
        this.eLbhX59K = z10;
    }

    public final Map oZ7qYn() {
        return this.rjljd6i;
    }

    public final AAnYcst osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final void oyaOvpOs(boolean z10) {
        this.zDWsfFRp = z10;
    }

    public final boolean q1ORKN() {
        return this.zDWsfFRp;
    }

    public final boolean qLLw0g() {
        yxejkub();
        return this.oZ7qYn != null;
    }

    public final void rJCQt16(boolean z10) {
        this.ivfTYNl = z10;
    }

    public abstract int rjljd6i(DrXCNOo9 drXCNOo9, androidx.compose.ui.layout.MY3jR mY3jR);

    public final void rtsRj(boolean z10) {
        this.osx7Pl0E = z10;
    }

    public final void uTIfLNK0() {
        this.aXYSYCVY = true;
        AAnYcst aAnYcstWZvYQ = this.eszJ2B0a.wZvYQ();
        if (aAnYcstWZvYQ == null) {
            return;
        }
        if (this.eLbhX59K) {
            aAnYcstWZvYQ.hOK23P5();
        } else if (this.ivfTYNl || this.zDWsfFRp) {
            aAnYcstWZvYQ.requestLayout();
        }
        if (this.osx7Pl0E) {
            this.eszJ2B0a.hOK23P5();
        }
        if (this.dUI84) {
            this.eszJ2B0a.requestLayout();
        }
        aAnYcstWZvYQ.jAM6dcNA().uTIfLNK0();
    }

    public final void uYRSwDm() {
        this.rjljd6i.clear();
        this.eszJ2B0a.o2Yc6s8(new C0520MY3jR());
        this.rjljd6i.putAll(ivfTYNl(this.eszJ2B0a.yRhi0ouT()));
        this.aXYSYCVY = false;
    }

    public final void yxejkub() {
        AAnYcst aAnYcst;
        MY3jR mY3jRJAM6dcNA;
        MY3jR mY3jRJAM6dcNA2;
        if (zPJpxWz()) {
            aAnYcst = this.eszJ2B0a;
        } else {
            AAnYcst aAnYcstWZvYQ = this.eszJ2B0a.wZvYQ();
            if (aAnYcstWZvYQ == null) {
                return;
            }
            aAnYcst = aAnYcstWZvYQ.jAM6dcNA().oZ7qYn;
            if (aAnYcst == null || !aAnYcst.jAM6dcNA().zPJpxWz()) {
                AAnYcst aAnYcst2 = this.oZ7qYn;
                if (aAnYcst2 == null || aAnYcst2.jAM6dcNA().zPJpxWz()) {
                    return;
                }
                AAnYcst aAnYcstWZvYQ2 = aAnYcst2.wZvYQ();
                if (aAnYcstWZvYQ2 != null && (mY3jRJAM6dcNA2 = aAnYcstWZvYQ2.jAM6dcNA()) != null) {
                    mY3jRJAM6dcNA2.yxejkub();
                }
                AAnYcst aAnYcstWZvYQ3 = aAnYcst2.wZvYQ();
                aAnYcst = (aAnYcstWZvYQ3 == null || (mY3jRJAM6dcNA = aAnYcstWZvYQ3.jAM6dcNA()) == null) ? null : mY3jRJAM6dcNA.oZ7qYn;
            }
        }
        this.oZ7qYn = aAnYcst;
    }

    public abstract long zDWsfFRp(DrXCNOo9 drXCNOo9, long j10);

    public final boolean zPJpxWz() {
        return this.eLbhX59K || this.ivfTYNl || this.osx7Pl0E || this.dUI84;
    }

    public MY3jR(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = true;
        this.rjljd6i = new HashMap();
    }
}
