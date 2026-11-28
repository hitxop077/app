package androidx.compose.runtime.snapshots;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw extends Lx1jI {
    public final Lx1jI dUI84;
    public final boolean oZ7qYn;
    public final long q1ORKN;
    public final Function1 qLLw0g;
    public final boolean rjljd6i;
    public final Lx1jI uTIfLNK0;
    public Function1 zPJpxWz;

    public UjGBKKw(Lx1jI lx1jI, Function1 function1, boolean z10, boolean z11) {
        Function1 function1OZ7qYn;
        super(0, SFMiYa.xINpNt2d.eszJ2B0a(), null);
        this.dUI84 = lx1jI;
        this.oZ7qYn = z10;
        this.rjljd6i = z11;
        this.zPJpxWz = VI3TfJlk.f4bPf(function1, (lx1jI == null || (function1OZ7qYn = lx1jI.oZ7qYn()) == null) ? ((MY3jR) VI3TfJlk.zPJpxWz.get()).oZ7qYn() : function1OZ7qYn, z10);
        this.q1ORKN = androidx.compose.runtime.RFQ3AA8.eszJ2B0a();
        this.uTIfLNK0 = this;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public Lx1jI c1pvtY(Function1 function1) {
        Function1 function1MyMyVU = VI3TfJlk.myMyVU(function1, oZ7qYn(), false, 4, null);
        return !this.oZ7qYn ? VI3TfJlk.jdF33N(eTQUrp().c1pvtY(null), function1MyMyVU, true) : eTQUrp().c1pvtY(function1MyMyVU);
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public SFMiYa dUI84() {
        return eTQUrp().dUI84();
    }

    public final Lx1jI eTQUrp() {
        Lx1jI lx1jI = this.dUI84;
        return lx1jI == null ? (Lx1jI) VI3TfJlk.zPJpxWz.get() : lx1jI;
    }

    public void fk0tr(Function1 function1) {
        this.zPJpxWz = function1;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    /* JADX INFO: renamed from: gA0EO, reason: merged with bridge method [inline-methods] */
    public Void uYRSwDm(Lx1jI lx1jI) {
        LksRT6.aXYSYCVY();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    /* JADX INFO: renamed from: jdF33N, reason: merged with bridge method [inline-methods] */
    public Void uTIfLNK0(Lx1jI lx1jI) {
        LksRT6.aXYSYCVY();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void mTWLV(EY5bX eY5bX) {
        eTQUrp().mTWLV(eY5bX);
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    /* JADX INFO: renamed from: nyeBEo, reason: merged with bridge method [inline-methods] */
    public Function1 oZ7qYn() {
        return this.zPJpxWz;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public int osx7Pl0E() {
        return eTQUrp().osx7Pl0E();
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public Function1 qLLw0g() {
        return this.qLLw0g;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public boolean rjljd6i() {
        return eTQUrp().rjljd6i();
    }

    public final long wtGiK9b() {
        return this.q1ORKN;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void yxejkub() {
        eTQUrp().yxejkub();
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void zDWsfFRp() {
        Lx1jI lx1jI;
        oyaOvpOs(true);
        if (!this.rjljd6i || (lx1jI = this.dUI84) == null) {
            return;
        }
        lx1jI.zDWsfFRp();
    }
}
