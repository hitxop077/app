package androidx.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import k09j3zn.AliKj1I;
import k09j3zn.IMpOqqn;
import k09j3zn.ItX6BnZf;
import k09j3zn.NUIvmoc;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class TransitionSet extends Transition {
    public ArrayList dUMDR3;
    public int qIFPdAS;
    public boolean rIHX3;
    public int rVVCuD;
    public boolean utI2b6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends androidx.transition.AAnYcst {
        public AAnYcst() {
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void q1ORKN(Transition transition) {
            TransitionSet.this.dUMDR3.remove(transition);
            if (TransitionSet.this.htsFy()) {
                return;
            }
            TransitionSet.this.iQPti(Transition.JQAVH.eLbhX59K, false);
            TransitionSet transitionSet = TransitionSet.this;
            transitionSet.egwiL = true;
            transitionSet.iQPti(Transition.JQAVH.aXYSYCVY, false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.transition.AAnYcst {
        public final /* synthetic */ Transition eszJ2B0a;

        public MY3jR(Transition transition) {
            this.eszJ2B0a = transition;
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
            this.eszJ2B0a.u4hrVG5i();
            transition.asrpyB(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends androidx.transition.AAnYcst {
        public TransitionSet eszJ2B0a;

        public RFQ3AA8(TransitionSet transitionSet) {
            this.eszJ2B0a = transitionSet;
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void ivfTYNl(Transition transition) {
            TransitionSet transitionSet = this.eszJ2B0a;
            if (transitionSet.rIHX3) {
                return;
            }
            transitionSet.o2Yc6s8();
            this.eszJ2B0a.rIHX3 = true;
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
            TransitionSet transitionSet = this.eszJ2B0a;
            int i10 = transitionSet.qIFPdAS - 1;
            transitionSet.qIFPdAS = i10;
            if (i10 == 0) {
                transitionSet.rIHX3 = false;
                transitionSet.mK94T();
            }
            transition.asrpyB(this);
        }
    }

    public TransitionSet() {
        this.dUMDR3 = new ArrayList();
        this.utI2b6 = true;
        this.rIHX3 = false;
        this.rVVCuD = 0;
    }

    @Override // androidx.transition.Transition
    public void ax4dV() {
        this.iAc5tE = 0L;
        AAnYcst aAnYcst = new AAnYcst();
        for (int i10 = 0; i10 < this.dUMDR3.size(); i10++) {
            Transition transition = (Transition) this.dUMDR3.get(i10);
            transition.eLbhX59K(aAnYcst);
            transition.ax4dV();
            long jWZvYQ = transition.wZvYQ();
            if (this.utI2b6) {
                this.iAc5tE = Math.max(this.iAc5tE, jWZvYQ);
            } else {
                long j10 = this.iAc5tE;
                transition.xDFeab8G = j10;
                this.iAc5tE = j10 + jWZvYQ;
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: bJd1xA, reason: merged with bridge method [inline-methods] */
    public TransitionSet eLbhX59K(Transition.HicDZW hicDZW) {
        return (TransitionSet) super.eLbhX59K(hicDZW);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: bsO5Vo */
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.dUMDR3 = new ArrayList();
        int size = this.dUMDR3.size();
        for (int i10 = 0; i10 < size; i10++) {
            transitionSet.tV9jQB5(((Transition) this.dUMDR3.get(i10)).clone());
        }
        return transitionSet;
    }

    @Override // androidx.transition.Transition
    public void c1pvtY(ViewGroup viewGroup, ItX6BnZf itX6BnZf, ItX6BnZf itX6BnZf2, ArrayList arrayList, ArrayList arrayList2) {
        long jYiLiUsMh = yiLiUsMh();
        int size = this.dUMDR3.size();
        for (int i10 = 0; i10 < size; i10++) {
            Transition transition = (Transition) this.dUMDR3.get(i10);
            if (jYiLiUsMh > 0 && (this.utI2b6 || i10 == 0)) {
                long jYiLiUsMh2 = transition.yiLiUsMh();
                if (jYiLiUsMh2 > 0) {
                    transition.pfHToxF(jYiLiUsMh2 + jYiLiUsMh);
                } else {
                    transition.pfHToxF(jYiLiUsMh);
                }
            }
            transition.c1pvtY(viewGroup, itX6BnZf, itX6BnZf2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.Transition
    public String cSo0B(String str) {
        String strCSo0B = super.cSo0B(str);
        for (int i10 = 0; i10 < this.dUMDR3.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strCSo0B);
            sb2.append("\n");
            sb2.append(((Transition) this.dUMDR3.get(i10)).cSo0B(str + "  "));
            strCSo0B = sb2.toString();
        }
        return strCSo0B;
    }

    @Override // androidx.transition.Transition
    public void cancel() {
        super.cancel();
        int size = this.dUMDR3.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Transition) this.dUMDR3.get(i10)).cancel();
        }
    }

    @Override // androidx.transition.Transition
    public boolean dhljW() {
        int size = this.dUMDR3.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!((Transition) this.dUMDR3.get(i10)).dhljW()) {
                return false;
            }
        }
        return true;
    }

    public final int elpzZmY(long j10) {
        for (int i10 = 1; i10 < this.dUMDR3.size(); i10++) {
            if (((Transition) this.dUMDR3.get(i10)).xDFeab8G > j10) {
                return i10 - 1;
            }
        }
        return this.dUMDR3.size() - 1;
    }

    @Override // androidx.transition.Transition
    public Transition fk0tr(String str, boolean z10) {
        for (int i10 = 0; i10 < this.dUMDR3.size(); i10++) {
            ((Transition) this.dUMDR3.get(i10)).fk0tr(str, z10);
        }
        return super.fk0tr(str, z10);
    }

    @Override // androidx.transition.Transition
    public Transition gA0EO(Class cls, boolean z10) {
        for (int i10 = 0; i10 < this.dUMDR3.size(); i10++) {
            ((Transition) this.dUMDR3.get(i10)).gA0EO(cls, z10);
        }
        return super.gA0EO(cls, z10);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: h50zL1N, reason: merged with bridge method [inline-methods] */
    public TransitionSet oZ7qYn(String str) {
        for (int i10 = 0; i10 < this.dUMDR3.size(); i10++) {
            ((Transition) this.dUMDR3.get(i10)).oZ7qYn(str);
        }
        return (TransitionSet) super.oZ7qYn(str);
    }

    public int hFmLjv() {
        return this.dUMDR3.size();
    }

    @Override // androidx.transition.Transition
    public boolean htsFy() {
        for (int i10 = 0; i10 < this.dUMDR3.size(); i10++) {
            if (((Transition) this.dUMDR3.get(i10)).htsFy()) {
                return true;
            }
        }
        return false;
    }

    public TransitionSet ixFdeR(int i10) {
        if (i10 == 0) {
            this.utI2b6 = true;
            return this;
        }
        if (i10 == 1) {
            this.utI2b6 = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
    }

    @Override // androidx.transition.Transition
    public void jAM6dcNA(AliKj1I aliKj1I) {
        super.jAM6dcNA(aliKj1I);
        int size = this.dUMDR3.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Transition) this.dUMDR3.get(i10)).jAM6dcNA(aliKj1I);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: jQ1un5PA, reason: merged with bridge method [inline-methods] */
    public TransitionSet k1RnCK1W(View view) {
        for (int i10 = 0; i10 < this.dUMDR3.size(); i10++) {
            ((Transition) this.dUMDR3.get(i10)).k1RnCK1W(view);
        }
        return (TransitionSet) super.k1RnCK1W(view);
    }

    @Override // androidx.transition.Transition
    public Transition jdF33N(View view, boolean z10) {
        for (int i10 = 0; i10 < this.dUMDR3.size(); i10++) {
            ((Transition) this.dUMDR3.get(i10)).jdF33N(view, z10);
        }
        return super.jdF33N(view, z10);
    }

    @Override // androidx.transition.Transition
    public void jwHWK(PathMotion pathMotion) {
        super.jwHWK(pathMotion);
        this.rVVCuD |= 4;
        if (this.dUMDR3 != null) {
            for (int i10 = 0; i10 < this.dUMDR3.size(); i10++) {
                ((Transition) this.dUMDR3.get(i10)).jwHWK(pathMotion);
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: k85yoboL, reason: merged with bridge method [inline-methods] */
    public TransitionSet nZaGFW(long j10) {
        ArrayList arrayList;
        super.nZaGFW(j10);
        if (this.gmzPK >= 0 && (arrayList = this.dUMDR3) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((Transition) this.dUMDR3.get(i10)).nZaGFW(j10);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    public void mTWLV(AliKj1I aliKj1I) {
        if (oFBLnx7(aliKj1I.aXYSYCVY)) {
            for (Transition transition : this.dUMDR3) {
                if (transition.oFBLnx7(aliKj1I.aXYSYCVY)) {
                    transition.mTWLV(aliKj1I);
                    aliKj1I.eLbhX59K.add(transition);
                }
            }
        }
    }

    public final void nCkWf() {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this);
        Iterator it2 = this.dUMDR3.iterator();
        while (it2.hasNext()) {
            ((Transition) it2.next()).eLbhX59K(rfq3aa8);
        }
        this.qIFPdAS = this.dUMDR3.size();
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: oZuW0, reason: merged with bridge method [inline-methods] */
    public TransitionSet zDWsfFRp(int i10) {
        for (int i11 = 0; i11 < this.dUMDR3.size(); i11++) {
            ((Transition) this.dUMDR3.get(i11)).zDWsfFRp(i10);
        }
        return (TransitionSet) super.zDWsfFRp(i10);
    }

    @Override // androidx.transition.Transition
    public void pGHyP(View view) {
        super.pGHyP(view);
        int size = this.dUMDR3.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Transition) this.dUMDR3.get(i10)).pGHyP(view);
        }
    }

    @Override // androidx.transition.Transition
    public void pIeOLUO0(View view) {
        super.pIeOLUO0(view);
        int size = this.dUMDR3.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Transition) this.dUMDR3.get(i10)).pIeOLUO0(view);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: pjLCAo, reason: merged with bridge method [inline-methods] */
    public TransitionSet oG3PNj(TimeInterpolator timeInterpolator) {
        this.rVVCuD |= 1;
        ArrayList arrayList = this.dUMDR3;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((Transition) this.dUMDR3.get(i10)).oG3PNj(timeInterpolator);
            }
        }
        return (TransitionSet) super.oG3PNj(timeInterpolator);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // androidx.transition.Transition
    public void pv6OM(long j10, long j11) {
        long j12;
        long jWZvYQ = wZvYQ();
        long j13 = 0;
        if (this.lw3QOa != null) {
            if (j10 < 0 && j11 < 0) {
                return;
            }
            if (j10 > jWZvYQ && j11 > jWZvYQ) {
                return;
            }
        }
        boolean z10 = j10 < j11;
        if ((j10 >= 0 && j11 < 0) || (j10 <= jWZvYQ && j11 > jWZvYQ)) {
            this.egwiL = false;
            iQPti(Transition.JQAVH.eszJ2B0a, z10);
        }
        if (!this.utI2b6) {
            int iElpzZmY = elpzZmY(j11);
            if (j10 >= j11) {
                while (true) {
                    if (iElpzZmY < this.dUMDR3.size()) {
                        Transition transition = (Transition) this.dUMDR3.get(iElpzZmY);
                        long j14 = transition.xDFeab8G;
                        j12 = j13;
                        long j15 = j10 - j14;
                        if (j15 < j12) {
                            break;
                        }
                        transition.pv6OM(j15, j11 - j14);
                        iElpzZmY++;
                        j13 = j12;
                    }
                }
            } else {
                j12 = 0;
                while (iElpzZmY >= 0) {
                    Transition transition2 = (Transition) this.dUMDR3.get(iElpzZmY);
                    long j16 = transition2.xDFeab8G;
                    long j17 = j10 - j16;
                    transition2.pv6OM(j17, j11 - j16);
                    if (j17 >= 0) {
                        break;
                    } else {
                        iElpzZmY--;
                    }
                }
            }
            if (this.lw3QOa != null) {
                if ((j10 > jWZvYQ || j11 > jWZvYQ) && (j10 >= 0 || j11 < j12)) {
                    return;
                }
                if (j10 > jWZvYQ) {
                    this.egwiL = true;
                }
                iQPti(Transition.JQAVH.aXYSYCVY, z10);
            }
        }
        for (int i10 = 0; i10 < this.dUMDR3.size(); i10++) {
            ((Transition) this.dUMDR3.get(i10)).pv6OM(j10, j11);
        }
        j12 = j13;
        if (this.lw3QOa != null) {
            if (j10 > jWZvYQ) {
                return;
            } else {
                return;
            }
            if (j10 > jWZvYQ) {
                this.egwiL = true;
            }
            iQPti(Transition.JQAVH.aXYSYCVY, z10);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: pwNLHN6, reason: merged with bridge method [inline-methods] */
    public TransitionSet osx7Pl0E(Class cls) {
        for (int i10 = 0; i10 < this.dUMDR3.size(); i10++) {
            ((Transition) this.dUMDR3.get(i10)).osx7Pl0E(cls);
        }
        return (TransitionSet) super.osx7Pl0E(cls);
    }

    @Override // androidx.transition.Transition
    public void r5PETn(IMpOqqn iMpOqqn) {
        super.r5PETn(iMpOqqn);
        this.rVVCuD |= 2;
        int size = this.dUMDR3.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Transition) this.dUMDR3.get(i10)).r5PETn(iMpOqqn);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: rD35B, reason: merged with bridge method [inline-methods] */
    public TransitionSet ivfTYNl(View view) {
        for (int i10 = 0; i10 < this.dUMDR3.size(); i10++) {
            ((Transition) this.dUMDR3.get(i10)).ivfTYNl(view);
        }
        return (TransitionSet) super.ivfTYNl(view);
    }

    @Override // androidx.transition.Transition
    public void rE2D9ww(Transition.XbU7b xbU7b) {
        super.rE2D9ww(xbU7b);
        this.rVVCuD |= 8;
        int size = this.dUMDR3.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Transition) this.dUMDR3.get(i10)).rE2D9ww(xbU7b);
        }
    }

    @Override // androidx.transition.Transition
    public void rtsRj(AliKj1I aliKj1I) {
        if (oFBLnx7(aliKj1I.aXYSYCVY)) {
            for (Transition transition : this.dUMDR3) {
                if (transition.oFBLnx7(aliKj1I.aXYSYCVY)) {
                    transition.rtsRj(aliKj1I);
                    aliKj1I.eLbhX59K.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: rxiMtKDl, reason: merged with bridge method [inline-methods] */
    public TransitionSet asrpyB(Transition.HicDZW hicDZW) {
        return (TransitionSet) super.asrpyB(hicDZW);
    }

    @Override // androidx.transition.Transition
    public void sgCXktTD(boolean z10) {
        super.sgCXktTD(z10);
        int size = this.dUMDR3.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Transition) this.dUMDR3.get(i10)).sgCXktTD(z10);
        }
    }

    public Transition sxIF4R1(int i10) {
        if (i10 < 0 || i10 >= this.dUMDR3.size()) {
            return null;
        }
        return (Transition) this.dUMDR3.get(i10);
    }

    public final void tV9jQB5(Transition transition) {
        this.dUMDR3.add(transition);
        transition.lw3QOa = this;
    }

    @Override // androidx.transition.Transition
    public void u4hrVG5i() {
        if (this.dUMDR3.isEmpty()) {
            o2Yc6s8();
            mK94T();
            return;
        }
        nCkWf();
        if (this.utI2b6) {
            Iterator it2 = this.dUMDR3.iterator();
            while (it2.hasNext()) {
                ((Transition) it2.next()).u4hrVG5i();
            }
            return;
        }
        for (int i10 = 1; i10 < this.dUMDR3.size(); i10++) {
            ((Transition) this.dUMDR3.get(i10 - 1)).eLbhX59K(new MY3jR((Transition) this.dUMDR3.get(i10)));
        }
        Transition transition = (Transition) this.dUMDR3.get(0);
        if (transition != null) {
            transition.u4hrVG5i();
        }
    }

    @Override // androidx.transition.Transition
    public Transition wtGiK9b(int i10, boolean z10) {
        for (int i11 = 0; i11 < this.dUMDR3.size(); i11++) {
            ((Transition) this.dUMDR3.get(i11)).wtGiK9b(i10, z10);
        }
        return super.wtGiK9b(i10, z10);
    }

    public TransitionSet xAepMXB(Transition transition) {
        tV9jQB5(transition);
        long j10 = this.gmzPK;
        if (j10 >= 0) {
            transition.nZaGFW(j10);
        }
        if ((this.rVVCuD & 1) != 0) {
            transition.oG3PNj(sgXstV());
        }
        if ((this.rVVCuD & 2) != 0) {
            transition.r5PETn(m7KrVcu());
        }
        if ((this.rVVCuD & 4) != 0) {
            transition.jwHWK(sVizei());
        }
        if ((this.rVVCuD & 8) != 0) {
            transition.rE2D9ww(myMyVU());
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: yeAakhkZ, reason: merged with bridge method [inline-methods] */
    public TransitionSet pfHToxF(long j10) {
        return (TransitionSet) super.pfHToxF(j10);
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dUMDR3 = new ArrayList();
        this.utI2b6 = true;
        this.rIHX3 = false;
        this.rVVCuD = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NUIvmoc.rjljd6i);
        ixFdeR(Lx1jI.dUI84(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }
}
