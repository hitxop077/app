package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LksRT6 extends RecyclerView.VVpVRy {
    public boolean dUI84 = true;

    @Override // androidx.recyclerview.widget.RecyclerView.VVpVRy
    public boolean aXYSYCVY(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.GMtmhHQ gMtmhHQ2, RecyclerView.VVpVRy.AAnYcst aAnYcst, RecyclerView.VVpVRy.AAnYcst aAnYcst2) {
        int i10;
        int i11;
        int i12 = aAnYcst.eszJ2B0a;
        int i13 = aAnYcst.aXYSYCVY;
        if (gMtmhHQ2.shouldIgnore()) {
            int i14 = aAnYcst.eszJ2B0a;
            i11 = aAnYcst.aXYSYCVY;
            i10 = i14;
        } else {
            i10 = aAnYcst2.eszJ2B0a;
            i11 = aAnYcst2.aXYSYCVY;
        }
        return nyeBEo(gMtmhHQ, gMtmhHQ2, i12, i13, i10, i11);
    }

    public final void ceTXybVl(RecyclerView.GMtmhHQ gMtmhHQ) {
        sVizei(gMtmhHQ);
        oZ7qYn(gMtmhHQ);
    }

    public final void d3penA(RecyclerView.GMtmhHQ gMtmhHQ) {
        m7KrVcu(gMtmhHQ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VVpVRy
    public boolean eLbhX59K(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.VVpVRy.AAnYcst aAnYcst, RecyclerView.VVpVRy.AAnYcst aAnYcst2) {
        int i10 = aAnYcst.eszJ2B0a;
        int i11 = aAnYcst.aXYSYCVY;
        View view = gMtmhHQ.itemView;
        int left = aAnYcst2 == null ? view.getLeft() : aAnYcst2.eszJ2B0a;
        int top = aAnYcst2 == null ? view.getTop() : aAnYcst2.aXYSYCVY;
        if (gMtmhHQ.isRemoved() || (i10 == left && i11 == top)) {
            return jdF33N(gMtmhHQ);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return wtGiK9b(gMtmhHQ, i10, i11, left, top);
    }

    public abstract boolean eTQUrp(RecyclerView.GMtmhHQ gMtmhHQ);

    public final void egsKh(RecyclerView.GMtmhHQ gMtmhHQ, boolean z10) {
        fIz14cTt(gMtmhHQ, z10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VVpVRy
    public boolean eszJ2B0a(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.VVpVRy.AAnYcst aAnYcst, RecyclerView.VVpVRy.AAnYcst aAnYcst2) {
        int i10;
        int i11;
        return (aAnYcst == null || ((i10 = aAnYcst.eszJ2B0a) == (i11 = aAnYcst2.eszJ2B0a) && aAnYcst.aXYSYCVY == aAnYcst2.aXYSYCVY)) ? eTQUrp(gMtmhHQ) : wtGiK9b(gMtmhHQ, i10, aAnYcst.aXYSYCVY, i11, aAnYcst2.aXYSYCVY);
    }

    public final void f4bPf(RecyclerView.GMtmhHQ gMtmhHQ) {
        rrOpSI(gMtmhHQ);
        oZ7qYn(gMtmhHQ);
    }

    public final void fk0tr(RecyclerView.GMtmhHQ gMtmhHQ) {
        ydGaB1bU(gMtmhHQ);
    }

    public final void gA0EO(RecyclerView.GMtmhHQ gMtmhHQ) {
        sgXstV(gMtmhHQ);
        oZ7qYn(gMtmhHQ);
    }

    public abstract boolean jdF33N(RecyclerView.GMtmhHQ gMtmhHQ);

    public final void myMyVU(RecyclerView.GMtmhHQ gMtmhHQ) {
        hOK23P5(gMtmhHQ);
    }

    public abstract boolean nyeBEo(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.GMtmhHQ gMtmhHQ2, int i10, int i11, int i12, int i13);

    @Override // androidx.recyclerview.widget.RecyclerView.VVpVRy
    public boolean osx7Pl0E(RecyclerView.GMtmhHQ gMtmhHQ) {
        return !this.dUI84 || gMtmhHQ.isInvalid();
    }

    public abstract boolean wtGiK9b(RecyclerView.GMtmhHQ gMtmhHQ, int i10, int i11, int i12, int i13);

    public void yiLiUsMh(boolean z10) {
        this.dUI84 = z10;
    }

    public final void z3luKc(RecyclerView.GMtmhHQ gMtmhHQ, boolean z10) {
        aNB31q(gMtmhHQ, z10);
        oZ7qYn(gMtmhHQ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VVpVRy
    public boolean zDWsfFRp(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.VVpVRy.AAnYcst aAnYcst, RecyclerView.VVpVRy.AAnYcst aAnYcst2) {
        int i10 = aAnYcst.eszJ2B0a;
        int i11 = aAnYcst2.eszJ2B0a;
        if (i10 != i11 || aAnYcst.aXYSYCVY != aAnYcst2.aXYSYCVY) {
            return wtGiK9b(gMtmhHQ, i10, aAnYcst.aXYSYCVY, i11, aAnYcst2.aXYSYCVY);
        }
        ceTXybVl(gMtmhHQ);
        return false;
    }

    public void hOK23P5(RecyclerView.GMtmhHQ gMtmhHQ) {
    }

    public void m7KrVcu(RecyclerView.GMtmhHQ gMtmhHQ) {
    }

    public void rrOpSI(RecyclerView.GMtmhHQ gMtmhHQ) {
    }

    public void sVizei(RecyclerView.GMtmhHQ gMtmhHQ) {
    }

    public void sgXstV(RecyclerView.GMtmhHQ gMtmhHQ) {
    }

    public void ydGaB1bU(RecyclerView.GMtmhHQ gMtmhHQ) {
    }

    public void aNB31q(RecyclerView.GMtmhHQ gMtmhHQ, boolean z10) {
    }

    public void fIz14cTt(RecyclerView.GMtmhHQ gMtmhHQ, boolean z10) {
    }
}
