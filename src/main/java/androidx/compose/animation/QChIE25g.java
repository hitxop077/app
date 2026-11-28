package androidx.compose.animation;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QChIE25g {
    public final QLaNltKD aXYSYCVY;
    public final Object eszJ2B0a;
    public UvR31Td osx7Pl0E;
    public final FjjWA4N eLbhX59K = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public final FjjWA4N zDWsfFRp = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
    public final FjjWA4N ivfTYNl = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public final androidx.compose.runtime.snapshots.Jg4Z0Io9 dUI84 = SvaBAkIt.osx7Pl0E();
    public final Function1 oZ7qYn = new AAnYcst();
    public final Function0 rjljd6i = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((QChIE25g) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(QChIE25g qChIE25g) {
            QChIE25g.this.rtsRj();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m30invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m30invoke() {
            QChIE25g.this.qLLw0g();
        }
    }

    public QChIE25g(Object obj, QLaNltKD qLaNltKD) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = qLaNltKD;
    }

    public final void aXYSYCVY(UvR31Td uvR31Td) {
        this.dUI84.add(uvR31Td);
        CWlPQz9u.dUI84().yxejkub(this, this.oZ7qYn, this.rjljd6i);
    }

    public final androidx.compose.runtime.snapshots.Jg4Z0Io9 dUI84() {
        return this.dUI84;
    }

    public final fu36n3.HicDZW eLbhX59K() {
        return (fu36n3.HicDZW) this.ivfTYNl.getValue();
    }

    public final Object ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final void jAM6dcNA(fu36n3.HicDZW hicDZW) {
        this.eLbhX59K.setValue(hicDZW);
    }

    public final void mTWLV(fu36n3.HicDZW hicDZW) {
        this.ivfTYNl.setValue(hicDZW);
    }

    public final fu36n3.HicDZW oZ7qYn() {
        UvR31Td uvR31Td = this.osx7Pl0E;
        jAM6dcNA(uvR31Td != null ? fu36n3.JQAVH.aXYSYCVY(uvR31Td.eLbhX59K(), uvR31Td.dUI84()) : null);
        return zPJpxWz();
    }

    public final QLaNltKD osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final void oyaOvpOs() {
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.dUI84;
        int size = jg4Z0Io9.size() - 1;
        UvR31Td uvR31Td = null;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                UvR31Td uvR31Td2 = (UvR31Td) jg4Z0Io9.get(size);
                if (uvR31Td2.zDWsfFRp().osx7Pl0E()) {
                    uvR31Td = uvR31Td2;
                }
                if (i10 < 0) {
                    break;
                } else {
                    size = i10;
                }
            }
        }
        if (Intrinsics.areEqual(uvR31Td, this.osx7Pl0E)) {
            return;
        }
        this.osx7Pl0E = uvR31Td;
        jAM6dcNA(null);
    }

    public final boolean q1ORKN() {
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.dUI84;
        int size = jg4Z0Io9.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((UvR31Td) jg4Z0Io9.get(i10)).zDWsfFRp().rjljd6i()) {
                if (zDWsfFRp()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean qLLw0g() {
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.dUI84;
        int size = jg4Z0Io9.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((UvR31Td) jg4Z0Io9.get(i10)).zDWsfFRp().osx7Pl0E()) {
                return true;
            }
        }
        return false;
    }

    public final void rJCQt16(boolean z10) {
        this.zDWsfFRp.setValue(Boolean.valueOf(z10));
    }

    public final UvR31Td rjljd6i() {
        return this.osx7Pl0E;
    }

    public final void rtsRj() {
        boolean zQLLw0g = qLLw0g();
        if (this.dUI84.size() > 1 && zQLLw0g) {
            rJCQt16(true);
        } else if (!this.aXYSYCVY.osx7Pl0E() || !zQLLw0g) {
            rJCQt16(false);
        }
        if (this.dUI84.isEmpty()) {
            return;
        }
        CWlPQz9u.dUI84().yxejkub(this, this.oZ7qYn, this.rjljd6i);
    }

    public final void uTIfLNK0(UvR31Td uvR31Td, long j10, long j11) {
        if (uvR31Td.zDWsfFRp().osx7Pl0E()) {
            this.osx7Pl0E = uvR31Td;
            fu36n3.HicDZW hicDZWZPJpxWz = zPJpxWz();
            fu36n3.W7Cnq5 w7Cnq5ZDWsfFRp = hicDZWZPJpxWz != null ? fu36n3.W7Cnq5.zDWsfFRp(hicDZWZPJpxWz.uTIfLNK0()) : null;
            if (w7Cnq5ZDWsfFRp == null ? false : fu36n3.W7Cnq5.zPJpxWz(w7Cnq5ZDWsfFRp.bsO5Vo(), j11)) {
                fu36n3.HicDZW hicDZWZPJpxWz2 = zPJpxWz();
                fu36n3.VVpVRy vVpVRyELbhX59K = hicDZWZPJpxWz2 != null ? fu36n3.VVpVRy.eLbhX59K(hicDZWZPJpxWz2.qLLw0g()) : null;
                if (vVpVRyELbhX59K == null ? false : fu36n3.VVpVRy.osx7Pl0E(vVpVRyELbhX59K.uTIfLNK0(), j10)) {
                    return;
                }
            }
            fu36n3.HicDZW hicDZWAXYSYCVY = fu36n3.JQAVH.aXYSYCVY(j11, j10);
            jAM6dcNA(hicDZWAXYSYCVY);
            androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.dUI84;
            int size = jg4Z0Io9.size();
            for (int i10 = 0; i10 < size; i10++) {
                VVpVRy vVpVRyZDWsfFRp = ((UvR31Td) jg4Z0Io9.get(i10)).zDWsfFRp();
                fu36n3.HicDZW hicDZWELbhX59K = eLbhX59K();
                Intrinsics.checkNotNull(hicDZWELbhX59K);
                vVpVRyZDWsfFRp.eszJ2B0a(hicDZWELbhX59K, hicDZWAXYSYCVY);
            }
        }
    }

    public final void uYRSwDm() {
        rJCQt16(this.dUI84.size() > 1 && qLLw0g());
        jAM6dcNA(null);
    }

    public final void yxejkub(UvR31Td uvR31Td) {
        this.dUI84.remove(uvR31Td);
        if (!this.dUI84.isEmpty()) {
            CWlPQz9u.dUI84().yxejkub(this, this.oZ7qYn, this.rjljd6i);
        } else {
            rtsRj();
            CWlPQz9u.dUI84().qLLw0g(this);
        }
    }

    public final boolean zDWsfFRp() {
        return ((Boolean) this.zDWsfFRp.getValue()).booleanValue();
    }

    public final fu36n3.HicDZW zPJpxWz() {
        return (fu36n3.HicDZW) this.eLbhX59K.getValue();
    }
}
