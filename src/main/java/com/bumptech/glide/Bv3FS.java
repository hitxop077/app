package com.bumptech.glide;

import android.content.Context;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Bv3FS extends m4vzy.MY3jR implements Cloneable {
    public static final m4vzy.GU39Hcg iKLSkMU1 = (m4vzy.GU39Hcg) ((m4vzy.GU39Hcg) ((m4vzy.GU39Hcg) new m4vzy.GU39Hcg().rjljd6i(d14g6x.JQAVH.eLbhX59K)).e13FQ6(GU39Hcg.LOW)).asrpyB(true);
    public final VVpVRy egwiL;
    public List gWHlGdCk;
    public final Class hPPIn;
    public Bv3FS iAc5tE;
    public final Context jac3rpKK;
    public Float jjhZYMmG;
    public boolean kTQyJgB;
    public Bv3FS mmRtg;
    public boolean qfNLGfG;
    public Object rNBr2J6;
    public final RFQ3AA8 tEbMphw;
    public SFMiYa tsE7SX;
    public final N1vNRFSd vzUOf;
    public boolean xDFeab8G = true;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[GU39Hcg.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[GU39Hcg.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[GU39Hcg.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[GU39Hcg.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                aXYSYCVY[GU39Hcg.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                eszJ2B0a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                eszJ2B0a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public Bv3FS(RFQ3AA8 rfq3aa8, VVpVRy vVpVRy, Class cls, Context context) {
        this.tEbMphw = rfq3aa8;
        this.egwiL = vVpVRy;
        this.hPPIn = cls;
        this.jac3rpKK = context;
        this.tsE7SX = vVpVRy.zPJpxWz(cls);
        this.vzUOf = rfq3aa8.rjljd6i();
        pfHToxF(vVpVRy.oZ7qYn());
        eszJ2B0a(vVpVRy.rjljd6i());
    }

    public final as0iydu.JQAVH bJd1xA(as0iydu.JQAVH jqavh, m4vzy.W7Cnq5 w7Cnq5, m4vzy.MY3jR mY3jR, Executor executor) {
        wjvz9nzo.Lx1jI.zDWsfFRp(jqavh);
        if (!this.kTQyJgB) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        m4vzy.LNd998w lNd998wRE2D9ww = rE2D9ww(jqavh, w7Cnq5, mY3jR, executor);
        m4vzy.LNd998w request = jqavh.getRequest();
        if (lNd998wRE2D9ww.ivfTYNl(request) && !rD35B(mY3jR, request)) {
            if (!((m4vzy.LNd998w) wjvz9nzo.Lx1jI.zDWsfFRp(request)).isRunning()) {
                request.qLLw0g();
            }
            return jqavh;
        }
        this.egwiL.osx7Pl0E(jqavh);
        jqavh.setRequest(lNd998wRE2D9ww);
        this.egwiL.rJCQt16(jqavh, lNd998wRE2D9ww);
        return jqavh;
    }

    public as0iydu.JQAVH cSo0B(as0iydu.JQAVH jqavh, m4vzy.W7Cnq5 w7Cnq5, Executor executor) {
        return bJd1xA(jqavh, w7Cnq5, this, executor);
    }

    public as0iydu.JQAVH elpzZmY(int i10, int i11) {
        return o2Yc6s8(as0iydu.GU39Hcg.aXYSYCVY(this.egwiL, i10, i11));
    }

    @Override // m4vzy.MY3jR
    public boolean equals(Object obj) {
        if (obj instanceof Bv3FS) {
            Bv3FS bv3FS = (Bv3FS) obj;
            if (super.equals(bv3FS) && Objects.equals(this.hPPIn, bv3FS.hPPIn) && this.tsE7SX.equals(bv3FS.tsE7SX) && Objects.equals(this.rNBr2J6, bv3FS.rNBr2J6) && Objects.equals(this.gWHlGdCk, bv3FS.gWHlGdCk) && Objects.equals(this.mmRtg, bv3FS.mmRtg) && Objects.equals(this.iAc5tE, bv3FS.iAc5tE) && Objects.equals(this.jjhZYMmG, bv3FS.jjhZYMmG) && this.xDFeab8G == bv3FS.xDFeab8G && this.kTQyJgB == bv3FS.kTQyJgB) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final m4vzy.LNd998w gGesuy64(Object obj, as0iydu.JQAVH jqavh, m4vzy.W7Cnq5 w7Cnq5, m4vzy.N1vNRFSd n1vNRFSd, SFMiYa sFMiYa, GU39Hcg gU39Hcg, int i10, int i11, m4vzy.MY3jR mY3jR, Executor executor) {
        Bv3FS bv3FS = this.mmRtg;
        if (bv3FS == null) {
            if (this.jjhZYMmG == null) {
                return sxIF4R1(obj, jqavh, w7Cnq5, mY3jR, n1vNRFSd, sFMiYa, gU39Hcg, i10, i11, executor);
            }
            m4vzy.Lx1jI lx1jI = new m4vzy.Lx1jI(obj, n1vNRFSd);
            lx1jI.yxejkub(sxIF4R1(obj, jqavh, w7Cnq5, mY3jR, lx1jI, sFMiYa, gU39Hcg, i10, i11, executor), sxIF4R1(obj, jqavh, w7Cnq5, mY3jR.clone().ax4dV(this.jjhZYMmG.floatValue()), lx1jI, sFMiYa, r5PETn(gU39Hcg), i10, i11, executor));
            return lx1jI;
        }
        if (this.qfNLGfG) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        SFMiYa sFMiYa2 = bv3FS.xDFeab8G ? sFMiYa : bv3FS.tsE7SX;
        GU39Hcg gU39HcgZ3luKc = bv3FS.hOK23P5() ? this.mmRtg.z3luKc() : r5PETn(gU39Hcg);
        int iJdF33N = this.mmRtg.jdF33N();
        int iWtGiK9b = this.mmRtg.wtGiK9b();
        if (wjvz9nzo.Bv3FS.bsO5Vo(i10, i11) && !this.mmRtg.akPTh9t()) {
            iJdF33N = mY3jR.jdF33N();
            iWtGiK9b = mY3jR.wtGiK9b();
        }
        m4vzy.Lx1jI lx1jI2 = new m4vzy.Lx1jI(obj, n1vNRFSd);
        m4vzy.LNd998w lNd998wSxIF4R1 = sxIF4R1(obj, jqavh, w7Cnq5, mY3jR, lx1jI2, sFMiYa, gU39Hcg, i10, i11, executor);
        this.qfNLGfG = true;
        Bv3FS bv3FS2 = this.mmRtg;
        m4vzy.LNd998w lNd998wOG3PNj = bv3FS2.oG3PNj(obj, jqavh, w7Cnq5, lx1jI2, sFMiYa2, gU39HcgZ3luKc, iJdF33N, iWtGiK9b, bv3FS2, executor);
        this.qfNLGfG = false;
        lx1jI2.yxejkub(lNd998wSxIF4R1, lNd998wOG3PNj);
        return lx1jI2;
    }

    public Bv3FS h50zL1N(Object obj) {
        return tV9jQB5(obj);
    }

    public as0iydu.JQAVH hFmLjv() {
        return elpzZmY(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // m4vzy.MY3jR
    public int hashCode() {
        return wjvz9nzo.Bv3FS.jAM6dcNA(this.kTQyJgB, wjvz9nzo.Bv3FS.jAM6dcNA(this.xDFeab8G, wjvz9nzo.Bv3FS.rJCQt16(this.jjhZYMmG, wjvz9nzo.Bv3FS.rJCQt16(this.iAc5tE, wjvz9nzo.Bv3FS.rJCQt16(this.mmRtg, wjvz9nzo.Bv3FS.rJCQt16(this.gWHlGdCk, wjvz9nzo.Bv3FS.rJCQt16(this.rNBr2J6, wjvz9nzo.Bv3FS.rJCQt16(this.tsE7SX, wjvz9nzo.Bv3FS.rJCQt16(this.hPPIn, super.hashCode())))))))));
    }

    public m4vzy.RFQ3AA8 jQ1un5PA(int i10, int i11) {
        m4vzy.XbU7b xbU7b = new m4vzy.XbU7b(i10, i11);
        return (m4vzy.RFQ3AA8) cSo0B(xbU7b, xbU7b, wjvz9nzo.N1vNRFSd.eszJ2B0a());
    }

    @Override // m4vzy.MY3jR
    /* JADX INFO: renamed from: jwHWK, reason: merged with bridge method [inline-methods] */
    public Bv3FS clone() {
        Bv3FS bv3FS = (Bv3FS) super.clone();
        bv3FS.tsE7SX = bv3FS.tsE7SX.clone();
        if (bv3FS.gWHlGdCk != null) {
            bv3FS.gWHlGdCk = new ArrayList(bv3FS.gWHlGdCk);
        }
        Bv3FS bv3FS2 = bv3FS.mmRtg;
        if (bv3FS2 != null) {
            bv3FS.mmRtg = bv3FS2.clone();
        }
        Bv3FS bv3FS3 = bv3FS.iAc5tE;
        if (bv3FS3 != null) {
            bv3FS.iAc5tE = bv3FS3.clone();
        }
        return bv3FS;
    }

    public Bv3FS k85yoboL(float f10) {
        if (sVizei()) {
            return clone().k85yoboL(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.jjhZYMmG = Float.valueOf(f10);
        return (Bv3FS) rCZ0V();
    }

    @Override // m4vzy.MY3jR
    /* JADX INFO: renamed from: nZaGFW, reason: merged with bridge method [inline-methods] */
    public Bv3FS eszJ2B0a(m4vzy.MY3jR mY3jR) {
        wjvz9nzo.Lx1jI.zDWsfFRp(mY3jR);
        return (Bv3FS) super.eszJ2B0a(mY3jR);
    }

    public as0iydu.JQAVH o2Yc6s8(as0iydu.JQAVH jqavh) {
        return cSo0B(jqavh, null, wjvz9nzo.N1vNRFSd.aXYSYCVY());
    }

    public final m4vzy.LNd998w oG3PNj(Object obj, as0iydu.JQAVH jqavh, m4vzy.W7Cnq5 w7Cnq5, m4vzy.N1vNRFSd n1vNRFSd, SFMiYa sFMiYa, GU39Hcg gU39Hcg, int i10, int i11, m4vzy.MY3jR mY3jR, Executor executor) {
        m4vzy.AAnYcst aAnYcst;
        m4vzy.N1vNRFSd n1vNRFSd2;
        if (this.iAc5tE != null) {
            aAnYcst = new m4vzy.AAnYcst(obj, n1vNRFSd);
            n1vNRFSd2 = aAnYcst;
        } else {
            aAnYcst = null;
            n1vNRFSd2 = n1vNRFSd;
        }
        m4vzy.LNd998w lNd998wGGesuy64 = gGesuy64(obj, jqavh, w7Cnq5, n1vNRFSd2, sFMiYa, gU39Hcg, i10, i11, mY3jR, executor);
        if (aAnYcst == null) {
            return lNd998wGGesuy64;
        }
        int iJdF33N = this.iAc5tE.jdF33N();
        int iWtGiK9b = this.iAc5tE.wtGiK9b();
        if (wjvz9nzo.Bv3FS.bsO5Vo(i10, i11) && !this.iAc5tE.akPTh9t()) {
            iJdF33N = mY3jR.jdF33N();
            iWtGiK9b = mY3jR.wtGiK9b();
        }
        Bv3FS bv3FS = this.iAc5tE;
        m4vzy.AAnYcst aAnYcst2 = aAnYcst;
        aAnYcst2.mTWLV(lNd998wGGesuy64, bv3FS.oG3PNj(obj, jqavh, w7Cnq5, aAnYcst2, bv3FS.tsE7SX, bv3FS.z3luKc(), iJdF33N, iWtGiK9b, this.iAc5tE, executor));
        return aAnYcst2;
    }

    public as0iydu.Lx1jI oZuW0(ImageView imageView) {
        m4vzy.MY3jR mY3jRHtsFy;
        wjvz9nzo.Bv3FS.aXYSYCVY();
        wjvz9nzo.Lx1jI.zDWsfFRp(imageView);
        if (!wZvYQ() && jNLC3lHE() && imageView.getScaleType() != null) {
            switch (MY3jR.eszJ2B0a[imageView.getScaleType().ordinal()]) {
                case 1:
                    mY3jRHtsFy = clone().htsFy();
                    break;
                case 2:
                    mY3jRHtsFy = clone().dhljW();
                    break;
                case 3:
                case 4:
                case 5:
                    mY3jRHtsFy = clone().pXVfQS();
                    break;
                case 6:
                    mY3jRHtsFy = clone().dhljW();
                    break;
                default:
                    mY3jRHtsFy = this;
                    break;
            }
        } else {
            mY3jRHtsFy = this;
        }
        return (as0iydu.Lx1jI) bJd1xA(this.vzUOf.eszJ2B0a(imageView, this.hPPIn), null, mY3jRHtsFy, wjvz9nzo.N1vNRFSd.aXYSYCVY());
    }

    public final void pfHToxF(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            pv6OM((m4vzy.W7Cnq5) it2.next());
        }
    }

    public Bv3FS pjLCAo(SFMiYa sFMiYa) {
        if (sVizei()) {
            return clone().pjLCAo(sFMiYa);
        }
        this.tsE7SX = (SFMiYa) wjvz9nzo.Lx1jI.zDWsfFRp(sFMiYa);
        this.xDFeab8G = false;
        return (Bv3FS) rCZ0V();
    }

    public Bv3FS pv6OM(m4vzy.W7Cnq5 w7Cnq5) {
        if (sVizei()) {
            return clone().pv6OM(w7Cnq5);
        }
        if (w7Cnq5 != null) {
            if (this.gWHlGdCk == null) {
                this.gWHlGdCk = new ArrayList();
            }
            this.gWHlGdCk.add(w7Cnq5);
        }
        return (Bv3FS) rCZ0V();
    }

    public Bv3FS pwNLHN6(m4vzy.W7Cnq5 w7Cnq5) {
        if (sVizei()) {
            return clone().pwNLHN6(w7Cnq5);
        }
        this.gWHlGdCk = null;
        return pv6OM(w7Cnq5);
    }

    public final GU39Hcg r5PETn(GU39Hcg gU39Hcg) {
        int i10 = MY3jR.aXYSYCVY[gU39Hcg.ordinal()];
        if (i10 == 1) {
            return GU39Hcg.NORMAL;
        }
        if (i10 == 2) {
            return GU39Hcg.HIGH;
        }
        if (i10 == 3 || i10 == 4) {
            return GU39Hcg.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + z3luKc());
    }

    public final boolean rD35B(m4vzy.MY3jR mY3jR, m4vzy.LNd998w lNd998w) {
        return !mY3jR.rrOpSI() && lNd998w.oZ7qYn();
    }

    public final m4vzy.LNd998w rE2D9ww(as0iydu.JQAVH jqavh, m4vzy.W7Cnq5 w7Cnq5, m4vzy.MY3jR mY3jR, Executor executor) {
        return oG3PNj(new Object(), jqavh, w7Cnq5, null, this.tsE7SX, mY3jR.z3luKc(), mY3jR.jdF33N(), mY3jR.wtGiK9b(), mY3jR, executor);
    }

    public m4vzy.RFQ3AA8 rxiMtKDl() {
        return jQ1un5PA(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final m4vzy.LNd998w sxIF4R1(Object obj, as0iydu.JQAVH jqavh, m4vzy.W7Cnq5 w7Cnq5, m4vzy.MY3jR mY3jR, m4vzy.N1vNRFSd n1vNRFSd, SFMiYa sFMiYa, GU39Hcg gU39Hcg, int i10, int i11, Executor executor) {
        Context context = this.jac3rpKK;
        N1vNRFSd n1vNRFSd2 = this.vzUOf;
        return m4vzy.JQAVH.mK94T(context, n1vNRFSd2, obj, this.rNBr2J6, this.hPPIn, mY3jR, i10, i11, gU39Hcg, jqavh, w7Cnq5, this.gWHlGdCk, n1vNRFSd, n1vNRFSd2.osx7Pl0E(), sFMiYa.aXYSYCVY(), executor);
    }

    public final Bv3FS tV9jQB5(Object obj) {
        if (sVizei()) {
            return clone().tV9jQB5(obj);
        }
        this.rNBr2J6 = obj;
        this.kTQyJgB = true;
        return (Bv3FS) rCZ0V();
    }

    public Bv3FS xAepMXB(String str) {
        return tV9jQB5(str);
    }
}
