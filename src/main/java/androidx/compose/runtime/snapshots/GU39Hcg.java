package androidx.compose.runtime.snapshots;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg extends Lx1jI {
    public final Function1 dUI84;
    public int oZ7qYn;

    public GU39Hcg(int i10, SFMiYa sFMiYa, Function1 function1) {
        super(i10, sFMiYa, null);
        this.dUI84 = function1;
        this.oZ7qYn = 1;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public Lx1jI c1pvtY(Function1 function1) {
        VI3TfJlk.zlPyDfl(this);
        return new N1vNRFSd(osx7Pl0E(), dUI84(), VI3TfJlk.myMyVU(function1, oZ7qYn(), false, 4, null), this);
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
    public Function1 oZ7qYn() {
        return this.dUI84;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void mTWLV(EY5bX eY5bX) {
        VI3TfJlk.wZvYQ();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public Function1 qLLw0g() {
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public boolean rjljd6i() {
        return true;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void uTIfLNK0(Lx1jI lx1jI) {
        this.oZ7qYn++;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void uYRSwDm(Lx1jI lx1jI) {
        int i10 = this.oZ7qYn - 1;
        this.oZ7qYn = i10;
        if (i10 == 0) {
            aXYSYCVY();
        }
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void zDWsfFRp() {
        if (ivfTYNl()) {
            return;
        }
        uYRSwDm(this);
        super.zDWsfFRp();
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void yxejkub() {
    }
}
