package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.collection.Jg4Z0Io9;
import androidx.core.view.B7egvu;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import k09j3zn.AliKj1I;
import k09j3zn.GMtmhHQ;
import k09j3zn.IMpOqqn;
import k09j3zn.ItX6BnZf;
import k09j3zn.NUIvmoc;
import k09j3zn.PGzD6265;
import kotlin.jvm.internal.LongCompanionObject;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Transition implements Cloneable {
    public androidx.collection.MY3jR gWHlGdCk;
    public HicDZW[] gzG2nSGx;
    public long iAc5tE;
    public GU39Hcg jjhZYMmG;
    public ArrayList kEFka3;
    public ArrayList nhkrxQ;
    public XbU7b rNBr2J6;
    public IMpOqqn tsE7SX;
    public long xDFeab8G;
    public static final Animator[] kTQyJgB = new Animator[0];
    public static final int[] qfNLGfG = {2, 1, 3, 4};
    public static final PathMotion iKLSkMU1 = new MY3jR();
    public static ThreadLocal pl7gz = new ThreadLocal();
    public String njNibPNp = getClass().getName();
    public long vo5p9AUA = -1;
    public long gmzPK = -1;
    public TimeInterpolator zYD7SXW6 = null;
    public ArrayList xINpNt2d = new ArrayList();
    public ArrayList fdmP9GD = new ArrayList();
    public ArrayList vskcqLTQ = null;
    public ArrayList pz7TsV = null;
    public ArrayList dNE3s = null;
    public ArrayList i2VlO = null;
    public ArrayList zigsCJW = null;
    public ArrayList ca3iT = null;
    public ArrayList bBHqyf = null;
    public ArrayList xnFvJEz = null;
    public ArrayList cOkM2 = null;
    public ItX6BnZf sRtu3PUY = new ItX6BnZf();
    public ItX6BnZf ytgMq = new ItX6BnZf();
    public TransitionSet lw3QOa = null;
    public int[] qLTwSRg = qfNLGfG;
    public boolean aunfN = false;
    public ArrayList lxTJQA = new ArrayList();
    public Animator[] c7YX1WU9 = kTQyJgB;
    public int unpHX = 0;
    public boolean jac3rpKK = false;
    public boolean egwiL = false;
    public Transition hPPIn = null;
    public ArrayList tEbMphw = null;
    public ArrayList vzUOf = new ArrayList();
    public PathMotion mmRtg = iKLSkMU1;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AnimatorListenerAdapter {
        public final /* synthetic */ androidx.collection.MY3jR eszJ2B0a;

        public AAnYcst(androidx.collection.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.eszJ2B0a.remove(animator);
            Transition.this.lxTJQA.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Transition.this.lxTJQA.add(animator);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends androidx.transition.AAnYcst implements PGzD6265, l6kxhbx.AAnYcst.NUIvmoc {
        public boolean ivfTYNl;
        public l6kxhbx.N1vNRFSd osx7Pl0E;
        public Runnable rjljd6i;
        public boolean zDWsfFRp;
        public long eszJ2B0a = -1;
        public ArrayList aXYSYCVY = null;
        public ArrayList eLbhX59K = null;
        public wodoxfe.MY3jR[] dUI84 = null;
        public final GMtmhHQ oZ7qYn = new GMtmhHQ();

        public GU39Hcg() {
        }

        public static /* synthetic */ void uYRSwDm(GU39Hcg gU39Hcg, l6kxhbx.AAnYcst aAnYcst, boolean z10, float f10, float f11) {
            if (z10) {
                gU39Hcg.getClass();
                return;
            }
            if (f10 >= 1.0f) {
                Transition.this.iQPti(JQAVH.aXYSYCVY, false);
                return;
            }
            long jELbhX59K = gU39Hcg.eLbhX59K();
            Transition transitionSxIF4R1 = ((TransitionSet) Transition.this).sxIF4R1(0);
            Transition transition = transitionSxIF4R1.hPPIn;
            transitionSxIF4R1.hPPIn = null;
            Transition.this.pv6OM(-1L, gU39Hcg.eszJ2B0a);
            Transition.this.pv6OM(jELbhX59K, -1L);
            gU39Hcg.eszJ2B0a = jELbhX59K;
            Runnable runnable = gU39Hcg.rjljd6i;
            if (runnable != null) {
                runnable.run();
            }
            Transition.this.vzUOf.clear();
            if (transition != null) {
                transition.iQPti(JQAVH.aXYSYCVY, true);
            }
        }

        @Override // k09j3zn.PGzD6265
        public void dUI84(long j10) {
            if (this.osx7Pl0E != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            if (j10 == this.eszJ2B0a || !eszJ2B0a()) {
                return;
            }
            if (!this.ivfTYNl) {
                if (j10 != 0 || this.eszJ2B0a <= 0) {
                    long jELbhX59K = eLbhX59K();
                    if (j10 == jELbhX59K && this.eszJ2B0a < jELbhX59K) {
                        j10 = 1 + jELbhX59K;
                    }
                } else {
                    j10 = -1;
                }
                long j11 = this.eszJ2B0a;
                if (j10 != j11) {
                    Transition.this.pv6OM(j10, j11);
                    this.eszJ2B0a = j10;
                }
            }
            yxejkub();
            this.oZ7qYn.eszJ2B0a(AnimationUtils.currentAnimationTimeMillis(), j10);
        }

        @Override // k09j3zn.PGzD6265
        public long eLbhX59K() {
            return Transition.this.wZvYQ();
        }

        @Override // k09j3zn.PGzD6265
        public boolean eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public void jAM6dcNA() {
            this.zDWsfFRp = true;
            ArrayList arrayList = this.aXYSYCVY;
            if (arrayList != null) {
                this.aXYSYCVY = null;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    ((wodoxfe.MY3jR) arrayList.get(i10)).accept(this);
                }
            }
            yxejkub();
        }

        public final void mTWLV() {
            if (this.osx7Pl0E != null) {
                return;
            }
            this.oZ7qYn.eszJ2B0a(AnimationUtils.currentAnimationTimeMillis(), this.eszJ2B0a);
            this.osx7Pl0E = new l6kxhbx.N1vNRFSd(new l6kxhbx.LNd998w());
            l6kxhbx.XbU7b xbU7b = new l6kxhbx.XbU7b();
            xbU7b.zDWsfFRp(1.0f);
            xbU7b.osx7Pl0E(200.0f);
            this.osx7Pl0E.sMxPLer(xbU7b);
            this.osx7Pl0E.uTIfLNK0(this.eszJ2B0a);
            this.osx7Pl0E.eLbhX59K(this);
            this.osx7Pl0E.uYRSwDm(this.oZ7qYn.aXYSYCVY());
            this.osx7Pl0E.rjljd6i(eLbhX59K() + 1);
            this.osx7Pl0E.zPJpxWz(-1.0f);
            this.osx7Pl0E.qLLw0g(4.0f);
            this.osx7Pl0E.aXYSYCVY(new l6kxhbx.AAnYcst.Gyx10a() { // from class: k09j3zn.AXWzg4r
                @Override // l6kxhbx.AAnYcst.Gyx10a
                public final void eszJ2B0a(l6kxhbx.AAnYcst aAnYcst, boolean z10, float f10, float f11) {
                    Transition.GU39Hcg.uYRSwDm(this.eszJ2B0a, aAnYcst, z10, f10, f11);
                }
            });
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void q1ORKN(Transition transition) {
            this.ivfTYNl = true;
        }

        @Override // k09j3zn.PGzD6265
        public void qLLw0g(Runnable runnable) {
            this.rjljd6i = runnable;
            mTWLV();
            this.osx7Pl0E.rtsRj(0.0f);
        }

        public void rJCQt16() {
            long j10 = eLbhX59K() == 0 ? 1L : 0L;
            Transition.this.pv6OM(j10, this.eszJ2B0a);
            this.eszJ2B0a = j10;
        }

        public final void yxejkub() {
            ArrayList arrayList = this.eLbhX59K;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            int size = this.eLbhX59K.size();
            if (this.dUI84 == null) {
                this.dUI84 = new wodoxfe.MY3jR[size];
            }
            wodoxfe.MY3jR[] mY3jRArr = (wodoxfe.MY3jR[]) this.eLbhX59K.toArray(this.dUI84);
            this.dUI84 = null;
            for (int i10 = 0; i10 < size; i10++) {
                mY3jRArr[i10].accept(this);
                mY3jRArr[i10] = null;
            }
            this.dUI84 = mY3jRArr;
        }

        @Override // k09j3zn.PGzD6265
        public void zDWsfFRp() {
            mTWLV();
            this.osx7Pl0E.rtsRj(eLbhX59K() + 1);
        }

        @Override // l6kxhbx.AAnYcst.NUIvmoc
        public void zPJpxWz(l6kxhbx.AAnYcst aAnYcst, float f10, float f11) {
            long jMax = Math.max(-1L, Math.min(eLbhX59K() + 1, Math.round(f10)));
            Transition.this.pv6OM(jMax, this.eszJ2B0a);
            this.eszJ2B0a = jMax;
            yxejkub();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface HicDZW {
        void aXYSYCVY(Transition transition);

        void ivfTYNl(Transition transition);

        default void oZ7qYn(Transition transition, boolean z10) {
            rjljd6i(transition);
        }

        void osx7Pl0E(Transition transition);

        void q1ORKN(Transition transition);

        void rjljd6i(Transition transition);

        default void uTIfLNK0(Transition transition, boolean z10) {
            ivfTYNl(transition);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface JQAVH {
        public static final JQAVH eszJ2B0a = new JQAVH() { // from class: k09j3zn.JmXmcSi
            @Override // androidx.transition.Transition.JQAVH
            public final void zDWsfFRp(Transition.HicDZW hicDZW, Transition transition, boolean z10) {
                hicDZW.uTIfLNK0(transition, z10);
            }
        };
        public static final JQAVH aXYSYCVY = new JQAVH() { // from class: k09j3zn.Jg4Z0Io9
            @Override // androidx.transition.Transition.JQAVH
            public final void zDWsfFRp(Transition.HicDZW hicDZW, Transition transition, boolean z10) {
                hicDZW.oZ7qYn(transition, z10);
            }
        };
        public static final JQAVH eLbhX59K = new JQAVH() { // from class: k09j3zn.XR9Xco
            @Override // androidx.transition.Transition.JQAVH
            public final void zDWsfFRp(Transition.HicDZW hicDZW, Transition transition, boolean z10) {
                hicDZW.q1ORKN(transition);
            }
        };
        public static final JQAVH zDWsfFRp = new JQAVH() { // from class: k09j3zn.H8UuVVi
            @Override // androidx.transition.Transition.JQAVH
            public final void zDWsfFRp(Transition.HicDZW hicDZW, Transition transition, boolean z10) {
                hicDZW.osx7Pl0E(transition);
            }
        };
        public static final JQAVH ivfTYNl = new JQAVH() { // from class: k09j3zn.LksRT6
            @Override // androidx.transition.Transition.JQAVH
            public final void zDWsfFRp(Transition.HicDZW hicDZW, Transition transition, boolean z10) {
                hicDZW.aXYSYCVY(transition);
            }
        };

        void zDWsfFRp(HicDZW hicDZW, Transition transition, boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public String aXYSYCVY;
        public AliKj1I eLbhX59K;
        public View eszJ2B0a;
        public Transition ivfTYNl;
        public Animator osx7Pl0E;
        public WindowId zDWsfFRp;

        public LNd998w(View view, String str, Transition transition, WindowId windowId, AliKj1I aliKj1I, Animator animator) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = str;
            this.eLbhX59K = aliKj1I;
            this.zDWsfFRp = windowId;
            this.ivfTYNl = transition;
            this.osx7Pl0E = animator;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends PathMotion {
        @Override // androidx.transition.PathMotion
        public Path eszJ2B0a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public static ArrayList aXYSYCVY(ArrayList arrayList, Object obj) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(obj);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }

        public static ArrayList eszJ2B0a(ArrayList arrayList, Object obj) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (!arrayList.contains(obj)) {
                arrayList.add(obj);
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends AnimatorListenerAdapter {
        public RFQ3AA8() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.mK94T();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 {
        public static void aXYSYCVY(Animator animator, long j10) {
            ((AnimatorSet) animator).setCurrentPlayTime(j10);
        }

        public static long eszJ2B0a(Animator animator) {
            return animator.getTotalDuration();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b {
        public abstract Rect eszJ2B0a(Transition transition);
    }

    public Transition() {
    }

    public static boolean baBvqf(int i10) {
        return i10 >= 1 && i10 <= 4;
    }

    public static boolean gbFHS2(AliKj1I aliKj1I, AliKj1I aliKj1I2, String str) {
        Object obj = aliKj1I.eszJ2B0a.get(str);
        Object obj2 = aliKj1I2.eszJ2B0a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public static androidx.collection.MY3jR hOK23P5() {
        androidx.collection.MY3jR mY3jR = (androidx.collection.MY3jR) pl7gz.get();
        if (mY3jR != null) {
            return mY3jR;
        }
        androidx.collection.MY3jR mY3jR2 = new androidx.collection.MY3jR();
        pl7gz.set(mY3jR2);
        return mY3jR2;
    }

    public static ArrayList nyeBEo(ArrayList arrayList, Object obj, boolean z10) {
        if (obj != null) {
            return z10 ? N1vNRFSd.eszJ2B0a(arrayList, obj) : N1vNRFSd.aXYSYCVY(arrayList, obj);
        }
        return arrayList;
    }

    public static int[] rCZ0V(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i10 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strTrim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(strTrim)) {
                iArr[i10] = 3;
            } else if ("instance".equalsIgnoreCase(strTrim)) {
                iArr[i10] = 1;
            } else if ("name".equalsIgnoreCase(strTrim)) {
                iArr[i10] = 2;
            } else if ("itemId".equalsIgnoreCase(strTrim)) {
                iArr[i10] = 4;
            } else {
                if (!strTrim.isEmpty()) {
                    throw new InflateException("Unknown match type in matchOrder: '" + strTrim + "'");
                }
                int[] iArr2 = new int[iArr.length - 1];
                System.arraycopy(iArr, 0, iArr2, 0, i10);
                i10--;
                iArr = iArr2;
            }
            i10++;
        }
        return iArr;
    }

    public static boolean uTIfLNK0(int[] iArr, int i10) {
        int i11 = iArr[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            if (iArr[i12] == i11) {
                return true;
            }
        }
        return false;
    }

    public static void zPJpxWz(ItX6BnZf itX6BnZf, View view, AliKj1I aliKj1I) {
        itX6BnZf.eszJ2B0a.put(view, aliKj1I);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (itX6BnZf.aXYSYCVY.indexOfKey(id2) >= 0) {
                itX6BnZf.aXYSYCVY.put(id2, null);
            } else {
                itX6BnZf.aXYSYCVY.put(id2, view);
            }
        }
        String strCeTXybVl = B7egvu.ceTXybVl(view);
        if (strCeTXybVl != null) {
            if (itX6BnZf.zDWsfFRp.containsKey(strCeTXybVl)) {
                itX6BnZf.zDWsfFRp.put(strCeTXybVl, null);
            } else {
                itX6BnZf.zDWsfFRp.put(strCeTXybVl, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (itX6BnZf.eLbhX59K.ivfTYNl(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    itX6BnZf.eLbhX59K.rjljd6i(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) itX6BnZf.eLbhX59K.zDWsfFRp(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    itX6BnZf.eLbhX59K.rjljd6i(itemIdAtPosition, null);
                }
            }
        }
    }

    public String aNB31q() {
        return this.njNibPNp;
    }

    public final void ajI4U(ItX6BnZf itX6BnZf, ItX6BnZf itX6BnZf2) {
        androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR(itX6BnZf.eszJ2B0a);
        androidx.collection.MY3jR mY3jR2 = new androidx.collection.MY3jR(itX6BnZf2.eszJ2B0a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.qLTwSRg;
            if (i10 >= iArr.length) {
                rjljd6i(mY3jR, mY3jR2);
                return;
            }
            int i11 = iArr[i10];
            if (i11 == 1) {
                cn2fu(mY3jR, mY3jR2);
            } else if (i11 == 2) {
                e13FQ6(mY3jR, mY3jR2, itX6BnZf.zDWsfFRp, itX6BnZf2.zDWsfFRp);
            } else if (i11 == 3) {
                supclA(mY3jR, mY3jR2, itX6BnZf.aXYSYCVY, itX6BnZf2.aXYSYCVY);
            } else if (i11 == 4) {
                qCP0O(mY3jR, mY3jR2, itX6BnZf.eLbhX59K, itX6BnZf2.eLbhX59K);
            }
            i10++;
        }
    }

    public String[] akPTh9t() {
        return null;
    }

    public Transition asrpyB(HicDZW hicDZW) {
        Transition transition;
        ArrayList arrayList = this.tEbMphw;
        if (arrayList != null) {
            if (!arrayList.remove(hicDZW) && (transition = this.hPPIn) != null) {
                transition.asrpyB(hicDZW);
            }
            if (this.tEbMphw.size() == 0) {
                this.tEbMphw = null;
            }
        }
        return this;
    }

    public void ax4dV() {
        androidx.collection.MY3jR mY3jRHOK23P5 = hOK23P5();
        this.iAc5tE = 0L;
        for (int i10 = 0; i10 < this.vzUOf.size(); i10++) {
            Animator animator = (Animator) this.vzUOf.get(i10);
            LNd998w lNd998w = (LNd998w) mY3jRHOK23P5.get(animator);
            if (animator != null && lNd998w != null) {
                if (d3penA() >= 0) {
                    lNd998w.osx7Pl0E.setDuration(d3penA());
                }
                if (yiLiUsMh() >= 0) {
                    lNd998w.osx7Pl0E.setStartDelay(yiLiUsMh() + lNd998w.osx7Pl0E.getStartDelay());
                }
                if (sgXstV() != null) {
                    lNd998w.osx7Pl0E.setInterpolator(sgXstV());
                }
                this.lxTJQA.add(animator);
                this.iAc5tE = Math.max(this.iAc5tE, W7Cnq5.eszJ2B0a(animator));
            }
        }
        this.vzUOf.clear();
    }

    @Override // 
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.vzUOf = new ArrayList();
            transition.sRtu3PUY = new ItX6BnZf();
            transition.ytgMq = new ItX6BnZf();
            transition.kEFka3 = null;
            transition.nhkrxQ = null;
            transition.jjhZYMmG = null;
            transition.hPPIn = this;
            transition.tEbMphw = null;
            return transition;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public List bzHsCEa() {
        return this.vskcqLTQ;
    }

    public void c1pvtY(ViewGroup viewGroup, ItX6BnZf itX6BnZf, ItX6BnZf itX6BnZf2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorSMxPLer;
        int i10;
        boolean z10;
        int i11;
        View view;
        AliKj1I aliKj1I;
        Animator animator;
        Animator animator2;
        AliKj1I aliKj1I2;
        androidx.collection.MY3jR mY3jRHOK23P5 = hOK23P5();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z11 = rrOpSI().jjhZYMmG != null;
        long jMin = LongCompanionObject.MAX_VALUE;
        int i12 = 0;
        while (i12 < size) {
            AliKj1I aliKj1I3 = (AliKj1I) arrayList.get(i12);
            AliKj1I aliKj1I4 = (AliKj1I) arrayList2.get(i12);
            if (aliKj1I3 != null && !aliKj1I3.eLbhX59K.contains(this)) {
                aliKj1I3 = null;
            }
            if (aliKj1I4 != null && !aliKj1I4.eLbhX59K.contains(this)) {
                aliKj1I4 = null;
            }
            if (!(aliKj1I3 == null && aliKj1I4 == null) && ((aliKj1I3 == null || aliKj1I4 == null || pXVfQS(aliKj1I3, aliKj1I4)) && (animatorSMxPLer = sMxPLer(viewGroup, aliKj1I3, aliKj1I4)) != null)) {
                if (aliKj1I4 != null) {
                    View view2 = aliKj1I4.aXYSYCVY;
                    String[] strArrAkPTh9t = akPTh9t();
                    if (strArrAkPTh9t != null && strArrAkPTh9t.length > 0) {
                        aliKj1I2 = new AliKj1I(view2);
                        i10 = size;
                        z10 = z11;
                        AliKj1I aliKj1I5 = (AliKj1I) itX6BnZf2.eszJ2B0a.get(view2);
                        i11 = i12;
                        if (aliKj1I5 != null) {
                            int i13 = 0;
                            while (i13 < strArrAkPTh9t.length) {
                                Map map = aliKj1I2.eszJ2B0a;
                                int i14 = i13;
                                String str = strArrAkPTh9t[i14];
                                map.put(str, aliKj1I5.eszJ2B0a.get(str));
                                i13 = i14 + 1;
                                strArrAkPTh9t = strArrAkPTh9t;
                            }
                        }
                        int size2 = mY3jRHOK23P5.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size2) {
                                view = view2;
                                animator2 = animatorSMxPLer;
                                break;
                            }
                            LNd998w lNd998w = (LNd998w) mY3jRHOK23P5.get((Animator) mY3jRHOK23P5.zPJpxWz(i15));
                            if (lNd998w.eLbhX59K != null && lNd998w.eszJ2B0a == view2) {
                                view = view2;
                                if (lNd998w.aXYSYCVY.equals(aNB31q()) && lNd998w.eLbhX59K.equals(aliKj1I2)) {
                                    animator2 = null;
                                    break;
                                }
                            } else {
                                view = view2;
                            }
                            i15++;
                            view2 = view;
                        }
                    } else {
                        view = view2;
                        i10 = size;
                        z10 = z11;
                        i11 = i12;
                        animator2 = animatorSMxPLer;
                        aliKj1I2 = null;
                    }
                    AliKj1I aliKj1I6 = aliKj1I2;
                    animator = animator2;
                    aliKj1I = aliKj1I6;
                } else {
                    i10 = size;
                    z10 = z11;
                    i11 = i12;
                    view = aliKj1I3.aXYSYCVY;
                    aliKj1I = null;
                    animator = animatorSMxPLer;
                }
                if (animator != null) {
                    IMpOqqn iMpOqqn = this.tsE7SX;
                    if (iMpOqqn != null) {
                        long jELbhX59K = iMpOqqn.eLbhX59K(viewGroup, this, aliKj1I3, aliKj1I4);
                        sparseIntArray.put(this.vzUOf.size(), (int) jELbhX59K);
                        jMin = Math.min(jELbhX59K, jMin);
                    }
                    long j10 = jMin;
                    LNd998w lNd998w2 = new LNd998w(view, aNB31q(), this, viewGroup.getWindowId(), aliKj1I, animator);
                    Object obj = animator;
                    if (z10) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(animator);
                        obj = animatorSet;
                    }
                    mY3jRHOK23P5.put(obj, lNd998w2);
                    this.vzUOf.add(obj);
                    jMin = j10;
                }
            } else {
                i10 = size;
                z10 = z11;
                i11 = i12;
            }
            i12 = i11 + 1;
            size = i10;
            z11 = z10;
        }
        if (sparseIntArray.size() != 0) {
            for (int i16 = 0; i16 < sparseIntArray.size(); i16++) {
                LNd998w lNd998w3 = (LNd998w) mY3jRHOK23P5.get((Animator) this.vzUOf.get(sparseIntArray.keyAt(i16)));
                lNd998w3.osx7Pl0E.setStartDelay((((long) sparseIntArray.valueAt(i16)) - jMin) + lNd998w3.osx7Pl0E.getStartDelay());
            }
        }
    }

    public final void cNOKsX(Animator animator, androidx.collection.MY3jR mY3jR) {
        if (animator != null) {
            animator.addListener(new AAnYcst(mY3jR));
            uYRSwDm(animator);
        }
    }

    public String cSo0B(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.gmzPK != -1) {
            sb2.append("dur(");
            sb2.append(this.gmzPK);
            sb2.append(") ");
        }
        if (this.vo5p9AUA != -1) {
            sb2.append("dly(");
            sb2.append(this.vo5p9AUA);
            sb2.append(") ");
        }
        if (this.zYD7SXW6 != null) {
            sb2.append("interp(");
            sb2.append(this.zYD7SXW6);
            sb2.append(") ");
        }
        if (this.xINpNt2d.size() > 0 || this.fdmP9GD.size() > 0) {
            sb2.append("tgts(");
            if (this.xINpNt2d.size() > 0) {
                for (int i10 = 0; i10 < this.xINpNt2d.size(); i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.xINpNt2d.get(i10));
                }
            }
            if (this.fdmP9GD.size() > 0) {
                for (int i11 = 0; i11 < this.fdmP9GD.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.fdmP9GD.get(i11));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    public void cancel() {
        int size = this.lxTJQA.size();
        Animator[] animatorArr = (Animator[]) this.lxTJQA.toArray(this.c7YX1WU9);
        this.c7YX1WU9 = kTQyJgB;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.cancel();
        }
        this.c7YX1WU9 = animatorArr;
        iQPti(JQAVH.eLbhX59K, false);
    }

    public final ArrayList ceTXybVl(ArrayList arrayList, View view, boolean z10) {
        if (view != null) {
            return z10 ? N1vNRFSd.eszJ2B0a(arrayList, view) : N1vNRFSd.aXYSYCVY(arrayList, view);
        }
        return arrayList;
    }

    public final void cn2fu(androidx.collection.MY3jR mY3jR, androidx.collection.MY3jR mY3jR2) {
        AliKj1I aliKj1I;
        for (int size = mY3jR.size() - 1; size >= 0; size--) {
            View view = (View) mY3jR.zPJpxWz(size);
            if (view != null && oFBLnx7(view) && (aliKj1I = (AliKj1I) mY3jR2.remove(view)) != null && oFBLnx7(aliKj1I.aXYSYCVY)) {
                this.kEFka3.add((AliKj1I) mY3jR.q1ORKN(size));
                this.nhkrxQ.add(aliKj1I);
            }
        }
    }

    public long d3penA() {
        return this.gmzPK;
    }

    public boolean dhljW() {
        return false;
    }

    public final void e13FQ6(androidx.collection.MY3jR mY3jR, androidx.collection.MY3jR mY3jR2, androidx.collection.MY3jR mY3jR3, androidx.collection.MY3jR mY3jR4) {
        View view;
        int size = mY3jR3.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) mY3jR3.uYRSwDm(i10);
            if (view2 != null && oFBLnx7(view2) && (view = (View) mY3jR4.get(mY3jR3.zPJpxWz(i10))) != null && oFBLnx7(view)) {
                AliKj1I aliKj1I = (AliKj1I) mY3jR.get(view2);
                AliKj1I aliKj1I2 = (AliKj1I) mY3jR2.get(view);
                if (aliKj1I != null && aliKj1I2 != null) {
                    this.kEFka3.add(aliKj1I);
                    this.nhkrxQ.add(aliKj1I2);
                    mY3jR.remove(view2);
                    mY3jR2.remove(view);
                }
            }
        }
    }

    public PGzD6265 eImdmIyv() {
        GU39Hcg gU39Hcg = new GU39Hcg();
        this.jjhZYMmG = gU39Hcg;
        eLbhX59K(gU39Hcg);
        return this.jjhZYMmG;
    }

    public Transition eLbhX59K(HicDZW hicDZW) {
        if (this.tEbMphw == null) {
            this.tEbMphw = new ArrayList();
        }
        this.tEbMphw.add(hicDZW);
        return this;
    }

    public final ArrayList eTQUrp(ArrayList arrayList, int i10, boolean z10) {
        if (i10 > 0) {
            return z10 ? N1vNRFSd.eszJ2B0a(arrayList, Integer.valueOf(i10)) : N1vNRFSd.aXYSYCVY(arrayList, Integer.valueOf(i10));
        }
        return arrayList;
    }

    public Rect f4bPf() {
        XbU7b xbU7b = this.rNBr2J6;
        if (xbU7b == null) {
            return null;
        }
        return xbU7b.eszJ2B0a(this);
    }

    public Transition fk0tr(String str, boolean z10) {
        this.ca3iT = nyeBEo(this.ca3iT, str, z10);
        return this;
    }

    public Transition gA0EO(Class cls, boolean z10) {
        this.zigsCJW = z3luKc(this.zigsCJW, cls, z10);
        return this;
    }

    public void gGesuy64(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.qLTwSRg = qfNLGfG;
            return;
        }
        for (int i10 = 0; i10 < iArr.length; i10++) {
            if (!baBvqf(iArr[i10])) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            if (uTIfLNK0(iArr, i10)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.qLTwSRg = (int[]) iArr.clone();
    }

    public List gOqrBax() {
        return this.xINpNt2d;
    }

    public boolean htsFy() {
        return !this.lxTJQA.isEmpty();
    }

    public void iQPti(JQAVH jqavh, boolean z10) {
        yRhi0ouT(this, jqavh, z10);
    }

    public Transition ivfTYNl(View view) {
        this.fdmP9GD.add(view);
        return this;
    }

    public void jAM6dcNA(AliKj1I aliKj1I) {
        String[] strArrAXYSYCVY;
        if (this.tsE7SX == null || aliKj1I.eszJ2B0a.isEmpty() || (strArrAXYSYCVY = this.tsE7SX.aXYSYCVY()) == null) {
            return;
        }
        for (String str : strArrAXYSYCVY) {
            if (!aliKj1I.eszJ2B0a.containsKey(str)) {
                this.tsE7SX.eszJ2B0a(aliKj1I);
                return;
            }
        }
    }

    public List jNLC3lHE() {
        return this.pz7TsV;
    }

    public Transition jdF33N(View view, boolean z10) {
        this.i2VlO = ceTXybVl(this.i2VlO, view, z10);
        return this;
    }

    public void jwHWK(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.mmRtg = iKLSkMU1;
        } else {
            this.mmRtg = pathMotion;
        }
    }

    public Transition k1RnCK1W(View view) {
        this.fdmP9GD.remove(view);
        return this;
    }

    public List kOOHmYh() {
        return this.fdmP9GD;
    }

    public IMpOqqn m7KrVcu() {
        return this.tsE7SX;
    }

    public void mK94T() {
        int i10 = this.unpHX - 1;
        this.unpHX = i10;
        if (i10 == 0) {
            iQPti(JQAVH.aXYSYCVY, false);
            for (int i11 = 0; i11 < this.sRtu3PUY.eLbhX59K.mTWLV(); i11++) {
                View view = (View) this.sRtu3PUY.eLbhX59K.rJCQt16(i11);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < this.ytgMq.eLbhX59K.mTWLV(); i12++) {
                View view2 = (View) this.ytgMq.eLbhX59K.rJCQt16(i12);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.egwiL = true;
        }
    }

    public abstract void mTWLV(AliKj1I aliKj1I);

    public XbU7b myMyVU() {
        return this.rNBr2J6;
    }

    public void n84TFkA9(boolean z10) {
        if (z10) {
            this.sRtu3PUY.eszJ2B0a.clear();
            this.sRtu3PUY.aXYSYCVY.clear();
            this.sRtu3PUY.eLbhX59K.eszJ2B0a();
        } else {
            this.ytgMq.eszJ2B0a.clear();
            this.ytgMq.aXYSYCVY.clear();
            this.ytgMq.eLbhX59K.eszJ2B0a();
        }
    }

    public Transition nZaGFW(long j10) {
        this.gmzPK = j10;
        return this;
    }

    public void o2Yc6s8() {
        if (this.unpHX == 0) {
            iQPti(JQAVH.eszJ2B0a, false);
            this.egwiL = false;
        }
        this.unpHX++;
    }

    public boolean oFBLnx7(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id2 = view.getId();
        ArrayList arrayList3 = this.dNE3s;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id2))) {
            return false;
        }
        ArrayList arrayList4 = this.i2VlO;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.zigsCJW;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((Class) this.zigsCJW.get(i10)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.ca3iT != null && B7egvu.ceTXybVl(view) != null && this.ca3iT.contains(B7egvu.ceTXybVl(view))) {
            return false;
        }
        if ((this.xINpNt2d.size() == 0 && this.fdmP9GD.size() == 0 && (((arrayList = this.pz7TsV) == null || arrayList.isEmpty()) && ((arrayList2 = this.vskcqLTQ) == null || arrayList2.isEmpty()))) || this.xINpNt2d.contains(Integer.valueOf(id2)) || this.fdmP9GD.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.vskcqLTQ;
        if (arrayList6 != null && arrayList6.contains(B7egvu.ceTXybVl(view))) {
            return true;
        }
        if (this.pz7TsV != null) {
            for (int i11 = 0; i11 < this.pz7TsV.size(); i11++) {
                if (((Class) this.pz7TsV.get(i11)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Transition oG3PNj(TimeInterpolator timeInterpolator) {
        this.zYD7SXW6 = timeInterpolator;
        return this;
    }

    public Transition oZ7qYn(String str) {
        if (this.vskcqLTQ == null) {
            this.vskcqLTQ = new ArrayList();
        }
        this.vskcqLTQ.add(str);
        return this;
    }

    public AliKj1I oqgjooY(View view, boolean z10) {
        TransitionSet transitionSet = this.lw3QOa;
        if (transitionSet != null) {
            return transitionSet.oqgjooY(view, z10);
        }
        return (AliKj1I) (z10 ? this.sRtu3PUY : this.ytgMq).eszJ2B0a.get(view);
    }

    public Transition osx7Pl0E(Class cls) {
        if (this.pz7TsV == null) {
            this.pz7TsV = new ArrayList();
        }
        this.pz7TsV.add(cls);
        return this;
    }

    public void oyaOvpOs(ViewGroup viewGroup, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        androidx.collection.MY3jR mY3jR;
        n84TFkA9(z10);
        if ((this.xINpNt2d.size() > 0 || this.fdmP9GD.size() > 0) && (((arrayList = this.vskcqLTQ) == null || arrayList.isEmpty()) && ((arrayList2 = this.pz7TsV) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.xINpNt2d.size(); i10++) {
                View viewFindViewById = viewGroup.findViewById(((Integer) this.xINpNt2d.get(i10)).intValue());
                if (viewFindViewById != null) {
                    AliKj1I aliKj1I = new AliKj1I(viewFindViewById);
                    if (z10) {
                        rtsRj(aliKj1I);
                    } else {
                        mTWLV(aliKj1I);
                    }
                    aliKj1I.eLbhX59K.add(this);
                    jAM6dcNA(aliKj1I);
                    if (z10) {
                        zPJpxWz(this.sRtu3PUY, viewFindViewById, aliKj1I);
                    } else {
                        zPJpxWz(this.ytgMq, viewFindViewById, aliKj1I);
                    }
                }
            }
            for (int i11 = 0; i11 < this.fdmP9GD.size(); i11++) {
                View view = (View) this.fdmP9GD.get(i11);
                AliKj1I aliKj1I2 = new AliKj1I(view);
                if (z10) {
                    rtsRj(aliKj1I2);
                } else {
                    mTWLV(aliKj1I2);
                }
                aliKj1I2.eLbhX59K.add(this);
                jAM6dcNA(aliKj1I2);
                if (z10) {
                    zPJpxWz(this.sRtu3PUY, view, aliKj1I2);
                } else {
                    zPJpxWz(this.ytgMq, view, aliKj1I2);
                }
            }
        } else {
            rJCQt16(viewGroup, z10);
        }
        if (z10 || (mY3jR = this.gWHlGdCk) == null) {
            return;
        }
        int size = mY3jR.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList3.add((View) this.sRtu3PUY.zDWsfFRp.remove((String) this.gWHlGdCk.zPJpxWz(i12)));
        }
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.sRtu3PUY.zDWsfFRp.put((String) this.gWHlGdCk.uYRSwDm(i13), view2);
            }
        }
    }

    public void pGHyP(View view) {
        if (this.egwiL) {
            return;
        }
        int size = this.lxTJQA.size();
        Animator[] animatorArr = (Animator[]) this.lxTJQA.toArray(this.c7YX1WU9);
        this.c7YX1WU9 = kTQyJgB;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.pause();
        }
        this.c7YX1WU9 = animatorArr;
        iQPti(JQAVH.zDWsfFRp, false);
        this.jac3rpKK = true;
    }

    public void pIeOLUO0(View view) {
        if (this.jac3rpKK) {
            if (!this.egwiL) {
                int size = this.lxTJQA.size();
                Animator[] animatorArr = (Animator[]) this.lxTJQA.toArray(this.c7YX1WU9);
                this.c7YX1WU9 = kTQyJgB;
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    Animator animator = animatorArr[i10];
                    animatorArr[i10] = null;
                    animator.resume();
                }
                this.c7YX1WU9 = animatorArr;
                iQPti(JQAVH.ivfTYNl, false);
            }
            this.jac3rpKK = false;
        }
    }

    public boolean pXVfQS(AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        if (aliKj1I != null && aliKj1I2 != null) {
            String[] strArrAkPTh9t = akPTh9t();
            if (strArrAkPTh9t != null) {
                for (String str : strArrAkPTh9t) {
                    if (gbFHS2(aliKj1I, aliKj1I2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it2 = aliKj1I.eszJ2B0a.keySet().iterator();
                while (it2.hasNext()) {
                    if (gbFHS2(aliKj1I, aliKj1I2, (String) it2.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public Transition pfHToxF(long j10) {
        this.vo5p9AUA = j10;
        return this;
    }

    public void pv6OM(long j10, long j11) {
        long jWZvYQ = wZvYQ();
        int i10 = 0;
        boolean z10 = j10 < j11;
        if ((j11 < 0 && j10 >= 0) || (j11 > jWZvYQ && j10 <= jWZvYQ)) {
            this.egwiL = false;
            iQPti(JQAVH.eszJ2B0a, z10);
        }
        int size = this.lxTJQA.size();
        Animator[] animatorArr = (Animator[]) this.lxTJQA.toArray(this.c7YX1WU9);
        this.c7YX1WU9 = kTQyJgB;
        while (i10 < size) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            W7Cnq5.aXYSYCVY(animator, Math.min(Math.max(0L, j10), W7Cnq5.eszJ2B0a(animator)));
            i10++;
            jWZvYQ = jWZvYQ;
        }
        long j12 = jWZvYQ;
        this.c7YX1WU9 = animatorArr;
        if ((j10 <= j12 || j11 > j12) && (j10 >= 0 || j11 < 0)) {
            return;
        }
        if (j10 > j12) {
            this.egwiL = true;
        }
        iQPti(JQAVH.aXYSYCVY, z10);
    }

    public final void qCP0O(androidx.collection.MY3jR mY3jR, androidx.collection.MY3jR mY3jR2, Jg4Z0Io9 jg4Z0Io9, Jg4Z0Io9 jg4Z0Io10) {
        View view;
        int iMTWLV = jg4Z0Io9.mTWLV();
        for (int i10 = 0; i10 < iMTWLV; i10++) {
            View view2 = (View) jg4Z0Io9.rJCQt16(i10);
            if (view2 != null && oFBLnx7(view2) && (view = (View) jg4Z0Io10.zDWsfFRp(jg4Z0Io9.oZ7qYn(i10))) != null && oFBLnx7(view)) {
                AliKj1I aliKj1I = (AliKj1I) mY3jR.get(view2);
                AliKj1I aliKj1I2 = (AliKj1I) mY3jR2.get(view);
                if (aliKj1I != null && aliKj1I2 != null) {
                    this.kEFka3.add(aliKj1I);
                    this.nhkrxQ.add(aliKj1I2);
                    mY3jR.remove(view2);
                    mY3jR2.remove(view);
                }
            }
        }
    }

    public void r5PETn(IMpOqqn iMpOqqn) {
        this.tsE7SX = iMpOqqn;
    }

    public void rE2D9ww(XbU7b xbU7b) {
        this.rNBr2J6 = xbU7b;
    }

    public final void rJCQt16(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id2 = view.getId();
        ArrayList arrayList = this.dNE3s;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id2))) {
            ArrayList arrayList2 = this.i2VlO;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.zigsCJW;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (((Class) this.zigsCJW.get(i10)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    AliKj1I aliKj1I = new AliKj1I(view);
                    if (z10) {
                        rtsRj(aliKj1I);
                    } else {
                        mTWLV(aliKj1I);
                    }
                    aliKj1I.eLbhX59K.add(this);
                    jAM6dcNA(aliKj1I);
                    if (z10) {
                        zPJpxWz(this.sRtu3PUY, view, aliKj1I);
                    } else {
                        zPJpxWz(this.ytgMq, view, aliKj1I);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.bBHqyf;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id2))) {
                        ArrayList arrayList5 = this.xnFvJEz;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.cOkM2;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    if (((Class) this.cOkM2.get(i11)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                rJCQt16(viewGroup.getChildAt(i12), z10);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void rjljd6i(androidx.collection.MY3jR mY3jR, androidx.collection.MY3jR mY3jR2) {
        for (int i10 = 0; i10 < mY3jR.size(); i10++) {
            AliKj1I aliKj1I = (AliKj1I) mY3jR.uYRSwDm(i10);
            if (oFBLnx7(aliKj1I.aXYSYCVY)) {
                this.kEFka3.add(aliKj1I);
                this.nhkrxQ.add(null);
            }
        }
        for (int i11 = 0; i11 < mY3jR2.size(); i11++) {
            AliKj1I aliKj1I2 = (AliKj1I) mY3jR2.uYRSwDm(i11);
            if (oFBLnx7(aliKj1I2.aXYSYCVY)) {
                this.nhkrxQ.add(aliKj1I2);
                this.kEFka3.add(null);
            }
        }
    }

    public final Transition rrOpSI() {
        TransitionSet transitionSet = this.lw3QOa;
        return transitionSet != null ? transitionSet.rrOpSI() : this;
    }

    public abstract void rtsRj(AliKj1I aliKj1I);

    public Animator sMxPLer(ViewGroup viewGroup, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        return null;
    }

    public PathMotion sVizei() {
        return this.mmRtg;
    }

    public void sgCXktTD(boolean z10) {
        this.aunfN = z10;
    }

    public TimeInterpolator sgXstV() {
        return this.zYD7SXW6;
    }

    public final void supclA(androidx.collection.MY3jR mY3jR, androidx.collection.MY3jR mY3jR2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) sparseArray.valueAt(i10);
            if (view2 != null && oFBLnx7(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i10))) != null && oFBLnx7(view)) {
                AliKj1I aliKj1I = (AliKj1I) mY3jR.get(view2);
                AliKj1I aliKj1I2 = (AliKj1I) mY3jR2.get(view);
                if (aliKj1I != null && aliKj1I2 != null) {
                    this.kEFka3.add(aliKj1I);
                    this.nhkrxQ.add(aliKj1I2);
                    mY3jR.remove(view2);
                    mY3jR2.remove(view);
                }
            }
        }
    }

    public String toString() {
        return cSo0B("");
    }

    public void u4hrVG5i() {
        o2Yc6s8();
        androidx.collection.MY3jR mY3jRHOK23P5 = hOK23P5();
        for (Animator animator : this.vzUOf) {
            if (mY3jRHOK23P5.containsKey(animator)) {
                o2Yc6s8();
                cNOKsX(animator, mY3jRHOK23P5);
            }
        }
        this.vzUOf.clear();
        mK94T();
    }

    public void uYRSwDm(Animator animator) {
        if (animator == null) {
            mK94T();
            return;
        }
        if (d3penA() >= 0) {
            animator.setDuration(d3penA());
        }
        if (yiLiUsMh() >= 0) {
            animator.setStartDelay(yiLiUsMh() + animator.getStartDelay());
        }
        if (sgXstV() != null) {
            animator.setInterpolator(sgXstV());
        }
        animator.addListener(new RFQ3AA8());
        animator.start();
    }

    public final long wZvYQ() {
        return this.iAc5tE;
    }

    public Transition wtGiK9b(int i10, boolean z10) {
        this.dNE3s = eTQUrp(this.dNE3s, i10, z10);
        return this;
    }

    public final void yRhi0ouT(Transition transition, JQAVH jqavh, boolean z10) {
        Transition transition2 = this.hPPIn;
        if (transition2 != null) {
            transition2.yRhi0ouT(transition, jqavh, z10);
        }
        ArrayList arrayList = this.tEbMphw;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.tEbMphw.size();
        HicDZW[] hicDZWArr = this.gzG2nSGx;
        if (hicDZWArr == null) {
            hicDZWArr = new HicDZW[size];
        }
        this.gzG2nSGx = null;
        HicDZW[] hicDZWArr2 = (HicDZW[]) this.tEbMphw.toArray(hicDZWArr);
        for (int i10 = 0; i10 < size; i10++) {
            jqavh.zDWsfFRp(hicDZWArr2[i10], transition, z10);
            hicDZWArr2[i10] = null;
        }
        this.gzG2nSGx = hicDZWArr2;
    }

    public AliKj1I ydGaB1bU(View view, boolean z10) {
        TransitionSet transitionSet = this.lw3QOa;
        if (transitionSet != null) {
            return transitionSet.ydGaB1bU(view, z10);
        }
        ArrayList arrayList = z10 ? this.kEFka3 : this.nhkrxQ;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            AliKj1I aliKj1I = (AliKj1I) arrayList.get(i10);
            if (aliKj1I == null) {
                return null;
            }
            if (aliKj1I.aXYSYCVY == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (AliKj1I) (z10 ? this.nhkrxQ : this.kEFka3).get(i10);
        }
        return null;
    }

    public long yiLiUsMh() {
        return this.vo5p9AUA;
    }

    public final ArrayList z3luKc(ArrayList arrayList, Class cls, boolean z10) {
        if (cls != null) {
            return z10 ? N1vNRFSd.eszJ2B0a(arrayList, cls) : N1vNRFSd.aXYSYCVY(arrayList, cls);
        }
        return arrayList;
    }

    public Transition zDWsfFRp(int i10) {
        if (i10 != 0) {
            this.xINpNt2d.add(Integer.valueOf(i10));
        }
        return this;
    }

    public void zgyCN88q(ViewGroup viewGroup) {
        LNd998w lNd998w;
        this.kEFka3 = new ArrayList();
        this.nhkrxQ = new ArrayList();
        ajI4U(this.sRtu3PUY, this.ytgMq);
        androidx.collection.MY3jR mY3jRHOK23P5 = hOK23P5();
        int size = mY3jRHOK23P5.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = (Animator) mY3jRHOK23P5.zPJpxWz(i10);
            if (animator != null && (lNd998w = (LNd998w) mY3jRHOK23P5.get(animator)) != null && lNd998w.eszJ2B0a != null && windowId.equals(lNd998w.zDWsfFRp)) {
                AliKj1I aliKj1I = lNd998w.eLbhX59K;
                View view = lNd998w.eszJ2B0a;
                AliKj1I aliKj1IOqgjooY = oqgjooY(view, true);
                AliKj1I aliKj1IYdGaB1bU = ydGaB1bU(view, true);
                if (aliKj1IOqgjooY == null && aliKj1IYdGaB1bU == null) {
                    aliKj1IYdGaB1bU = (AliKj1I) this.ytgMq.eszJ2B0a.get(view);
                }
                if ((aliKj1IOqgjooY != null || aliKj1IYdGaB1bU != null) && lNd998w.ivfTYNl.pXVfQS(aliKj1I, aliKj1IYdGaB1bU)) {
                    Transition transition = lNd998w.ivfTYNl;
                    if (transition.rrOpSI().jjhZYMmG != null) {
                        animator.cancel();
                        transition.lxTJQA.remove(animator);
                        mY3jRHOK23P5.remove(animator);
                        if (transition.lxTJQA.size() == 0) {
                            transition.iQPti(JQAVH.eLbhX59K, false);
                            if (!transition.egwiL) {
                                transition.egwiL = true;
                                transition.iQPti(JQAVH.aXYSYCVY, false);
                            }
                        }
                    } else if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        mY3jRHOK23P5.remove(animator);
                    }
                }
            }
        }
        c1pvtY(viewGroup, this.sRtu3PUY, this.ytgMq, this.kEFka3, this.nhkrxQ);
        if (this.jjhZYMmG == null) {
            u4hrVG5i();
        } else if (Build.VERSION.SDK_INT >= 34) {
            ax4dV();
            this.jjhZYMmG.rJCQt16();
            this.jjhZYMmG.jAM6dcNA();
        }
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NUIvmoc.eLbhX59K);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long jDUI84 = Lx1jI.dUI84(typedArrayObtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (jDUI84 >= 0) {
            nZaGFW(jDUI84);
        }
        long jDUI85 = Lx1jI.dUI84(typedArrayObtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (jDUI85 > 0) {
            pfHToxF(jDUI85);
        }
        int iOZ7qYn = Lx1jI.oZ7qYn(typedArrayObtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (iOZ7qYn > 0) {
            oG3PNj(AnimationUtils.loadInterpolator(context, iOZ7qYn));
        }
        String strRjljd6i = Lx1jI.rjljd6i(typedArrayObtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (strRjljd6i != null) {
            gGesuy64(rCZ0V(strRjljd6i));
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
