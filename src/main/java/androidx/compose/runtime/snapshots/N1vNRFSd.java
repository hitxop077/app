package androidx.compose.runtime.snapshots;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends Lx1jI {
    public final Function1 dUI84;
    public final Lx1jI oZ7qYn;

    public N1vNRFSd(int i10, SFMiYa sFMiYa, Function1 function1, Lx1jI lx1jI) {
        super(i10, sFMiYa, null);
        this.dUI84 = function1;
        this.oZ7qYn = lx1jI;
        lx1jI.uTIfLNK0(this);
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
    public Function1 oZ7qYn() {
        return this.dUI84;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    /* JADX INFO: renamed from: gA0EO, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd c1pvtY(Function1 function1) {
        return new N1vNRFSd(osx7Pl0E(), dUI84(), VI3TfJlk.myMyVU(function1, oZ7qYn(), false, 4, null), this.oZ7qYn);
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    /* JADX INFO: renamed from: jdF33N, reason: merged with bridge method [inline-methods] */
    public Void mTWLV(EY5bX eY5bX) {
        VI3TfJlk.wZvYQ();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    /* JADX INFO: renamed from: nyeBEo, reason: merged with bridge method [inline-methods] */
    public Void uTIfLNK0(Lx1jI lx1jI) {
        LksRT6.aXYSYCVY();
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
    /* JADX INFO: renamed from: wtGiK9b, reason: merged with bridge method [inline-methods] */
    public Void uYRSwDm(Lx1jI lx1jI) {
        LksRT6.aXYSYCVY();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void zDWsfFRp() {
        if (ivfTYNl()) {
            return;
        }
        if (osx7Pl0E() != this.oZ7qYn.osx7Pl0E()) {
            aXYSYCVY();
        }
        this.oZ7qYn.uYRSwDm(this);
        super.zDWsfFRp();
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void yxejkub() {
    }
}
