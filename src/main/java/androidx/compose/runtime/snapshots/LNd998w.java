package androidx.compose.runtime.snapshots;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends RFQ3AA8 {
    public boolean oyaOvpOs;
    public final RFQ3AA8 rtsRj;

    public LNd998w(int i10, SFMiYa sFMiYa, Function1 function1, Function1 function2, RFQ3AA8 rfq3aa8) {
        super(i10, sFMiYa, function1, function2);
        this.rtsRj = rfq3aa8;
        rfq3aa8.uTIfLNK0(this);
    }

    public final void hOK23P5() {
        if (this.oyaOvpOs) {
            return;
        }
        this.oyaOvpOs = true;
        this.rtsRj.uYRSwDm(this);
    }

    @Override // androidx.compose.runtime.snapshots.RFQ3AA8
    public Bv3FS wtGiK9b() {
        Map mapM7KrVcu;
        if (this.rtsRj.jdF33N() || this.rtsRj.ivfTYNl()) {
            return new Bv3FS.MY3jR(this);
        }
        androidx.collection.UjGBKKw ujGBKKwGA0EO = gA0EO();
        int iOsx7Pl0E = osx7Pl0E();
        if (ujGBKKwGA0EO != null) {
            RFQ3AA8 rfq3aa8 = this.rtsRj;
            mapM7KrVcu = VI3TfJlk.m7KrVcu(rfq3aa8, this, rfq3aa8.dUI84());
        } else {
            mapM7KrVcu = null;
        }
        synchronized (VI3TfJlk.ceTXybVl()) {
            try {
                VI3TfJlk.zlPyDfl(this);
                if (ujGBKKwGA0EO == null || ujGBKKwGA0EO.eLbhX59K() == 0) {
                    aXYSYCVY();
                } else {
                    Bv3FS bv3FSCeTXybVl = ceTXybVl(this.rtsRj.osx7Pl0E(), mapM7KrVcu, this.rtsRj.dUI84());
                    if (!Intrinsics.areEqual(bv3FSCeTXybVl, Bv3FS.AAnYcst.eszJ2B0a)) {
                        return bv3FSCeTXybVl;
                    }
                    androidx.collection.UjGBKKw ujGBKKwGA0EO2 = this.rtsRj.gA0EO();
                    if (ujGBKKwGA0EO2 != null) {
                        ujGBKKwGA0EO2.rjljd6i(ujGBKKwGA0EO);
                    } else {
                        this.rtsRj.fIz14cTt(ujGBKKwGA0EO);
                        fIz14cTt(null);
                    }
                }
                if (this.rtsRj.osx7Pl0E() < iOsx7Pl0E) {
                    this.rtsRj.nyeBEo();
                }
                RFQ3AA8 rfq3aa9 = this.rtsRj;
                rfq3aa9.bsO5Vo(rfq3aa9.dUI84().mTWLV(iOsx7Pl0E).yxejkub(fk0tr()));
                this.rtsRj.d3penA(iOsx7Pl0E);
                this.rtsRj.myMyVU(eImdmIyv());
                this.rtsRj.f4bPf(fk0tr());
                this.rtsRj.sgXstV(z3luKc());
                Unit unit = Unit.INSTANCE;
                aNB31q(true);
                hOK23P5();
                return Bv3FS.AAnYcst.eszJ2B0a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.RFQ3AA8, androidx.compose.runtime.snapshots.Lx1jI
    public void zDWsfFRp() {
        if (ivfTYNl()) {
            return;
        }
        super.zDWsfFRp();
        hOK23P5();
    }
}
