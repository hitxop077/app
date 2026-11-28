package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import k09j3zn.AliKj1I;
import k09j3zn.Bv3FS;
import k09j3zn.EY5bX;
import k09j3zn.NUIvmoc;
import k09j3zn.SFMiYa;
import k09j3zn.U080F;
import k09j3zn.ZKBAd;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ChangeBounds extends Transition {
    public boolean dUMDR3;
    public static final String[] utI2b6 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final Property qIFPdAS = new MY3jR(PointF.class, "topLeft");
    public static final Property rIHX3 = new AAnYcst(PointF.class, "bottomRight");
    public static final Property rVVCuD = new RFQ3AA8(PointF.class, "bottomRight");
    public static final Property jG3Kcwxd = new LNd998w(PointF.class, "topLeft");
    public static final Property pLwVUFgf = new N1vNRFSd(PointF.class, "position");
    public static final U080F x7Pg0Y = new U080F();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Property {
        public AAnYcst(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(HicDZW hicDZW, PointF pointF) {
            hicDZW.eszJ2B0a(pointF);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PointF get(HicDZW hicDZW) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg extends androidx.transition.AAnYcst {
        public final ViewGroup aXYSYCVY;
        public boolean eszJ2B0a = false;

        public GU39Hcg(ViewGroup viewGroup) {
            this.aXYSYCVY = viewGroup;
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void aXYSYCVY(Transition transition) {
            ZKBAd.eLbhX59K(this.aXYSYCVY, true);
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void osx7Pl0E(Transition transition) {
            ZKBAd.eLbhX59K(this.aXYSYCVY, false);
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void q1ORKN(Transition transition) {
            ZKBAd.eLbhX59K(this.aXYSYCVY, false);
            this.eszJ2B0a = true;
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
            if (!this.eszJ2B0a) {
                ZKBAd.eLbhX59K(this.aXYSYCVY, false);
            }
            transition.asrpyB(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW {
        public int aXYSYCVY;
        public int dUI84;
        public int eLbhX59K;
        public int eszJ2B0a;
        public final View ivfTYNl;
        public int osx7Pl0E;
        public int zDWsfFRp;

        public HicDZW(View view) {
            this.ivfTYNl = view;
        }

        public final void aXYSYCVY() {
            EY5bX.ivfTYNl(this.ivfTYNl, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
            this.osx7Pl0E = 0;
            this.dUI84 = 0;
        }

        public void eLbhX59K(PointF pointF) {
            this.eszJ2B0a = Math.round(pointF.x);
            this.aXYSYCVY = Math.round(pointF.y);
            int i10 = this.osx7Pl0E + 1;
            this.osx7Pl0E = i10;
            if (i10 == this.dUI84) {
                aXYSYCVY();
            }
        }

        public void eszJ2B0a(PointF pointF) {
            this.eLbhX59K = Math.round(pointF.x);
            this.zDWsfFRp = Math.round(pointF.y);
            int i10 = this.dUI84 + 1;
            this.dUI84 = i10;
            if (this.osx7Pl0E == i10) {
                aXYSYCVY();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends Property {
        public LNd998w(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            EY5bX.ivfTYNl(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Property {
        public MY3jR(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(HicDZW hicDZW, PointF pointF) {
            hicDZW.eLbhX59K(pointF);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PointF get(HicDZW hicDZW) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends Property {
        public N1vNRFSd(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            EY5bX.ivfTYNl(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends Property {
        public RFQ3AA8(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            EY5bX.ivfTYNl(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 extends AnimatorListenerAdapter implements Transition.HicDZW {
        public final Rect aXYSYCVY;
        public final int dUI84;
        public final boolean eLbhX59K;
        public final View eszJ2B0a;
        public final boolean ivfTYNl;
        public final int oZ7qYn;
        public final int osx7Pl0E;
        public final int q1ORKN;
        public final int qLLw0g;
        public final int rjljd6i;
        public final int uTIfLNK0;
        public boolean uYRSwDm;
        public final Rect zDWsfFRp;
        public final int zPJpxWz;

        public W7Cnq5(View view, Rect rect, boolean z10, Rect rect2, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = rect;
            this.eLbhX59K = z10;
            this.zDWsfFRp = rect2;
            this.ivfTYNl = z11;
            this.osx7Pl0E = i10;
            this.dUI84 = i11;
            this.oZ7qYn = i12;
            this.rjljd6i = i13;
            this.zPJpxWz = i14;
            this.qLLw0g = i15;
            this.q1ORKN = i16;
            this.uTIfLNK0 = i17;
        }

        @Override // androidx.transition.Transition.HicDZW
        public void aXYSYCVY(Transition transition) {
            View view = this.eszJ2B0a;
            int i10 = SFMiYa.transition_clip;
            Rect rect = (Rect) view.getTag(i10);
            this.eszJ2B0a.setTag(i10, null);
            this.eszJ2B0a.setClipBounds(rect);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void osx7Pl0E(Transition transition) {
            this.eszJ2B0a.setTag(SFMiYa.transition_clip, this.eszJ2B0a.getClipBounds());
            this.eszJ2B0a.setClipBounds(this.ivfTYNl ? null : this.zDWsfFRp);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void q1ORKN(Transition transition) {
            this.uYRSwDm = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.uYRSwDm) {
                return;
            }
            Rect rect = null;
            if (z10) {
                if (!this.eLbhX59K) {
                    rect = this.aXYSYCVY;
                }
            } else if (!this.ivfTYNl) {
                rect = this.zDWsfFRp;
            }
            this.eszJ2B0a.setClipBounds(rect);
            if (z10) {
                EY5bX.ivfTYNl(this.eszJ2B0a, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i);
            } else {
                EY5bX.ivfTYNl(this.eszJ2B0a, this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            int iMax = Math.max(this.oZ7qYn - this.osx7Pl0E, this.q1ORKN - this.zPJpxWz);
            int iMax2 = Math.max(this.rjljd6i - this.dUI84, this.uTIfLNK0 - this.qLLw0g);
            int i10 = z10 ? this.zPJpxWz : this.osx7Pl0E;
            int i11 = z10 ? this.qLLw0g : this.dUI84;
            EY5bX.ivfTYNl(this.eszJ2B0a, i10, i11, iMax + i10, iMax2 + i11);
            this.eszJ2B0a.setClipBounds(z10 ? this.zDWsfFRp : this.aXYSYCVY);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void ivfTYNl(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends AnimatorListenerAdapter {
        public final /* synthetic */ HicDZW eszJ2B0a;
        private final HicDZW mViewBounds;

        public XbU7b(HicDZW hicDZW) {
            this.eszJ2B0a = hicDZW;
            this.mViewBounds = hicDZW;
        }
    }

    public ChangeBounds() {
        this.dUMDR3 = false;
    }

    @Override // androidx.transition.Transition
    public String[] akPTh9t() {
        return utI2b6;
    }

    public final void bJd1xA(AliKj1I aliKj1I) {
        View view = aliKj1I.aXYSYCVY;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        aliKj1I.eszJ2B0a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        aliKj1I.eszJ2B0a.put("android:changeBounds:parent", aliKj1I.aXYSYCVY.getParent());
        if (this.dUMDR3) {
            aliKj1I.eszJ2B0a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // androidx.transition.Transition
    public boolean dhljW() {
        return true;
    }

    @Override // androidx.transition.Transition
    public void mTWLV(AliKj1I aliKj1I) {
        bJd1xA(aliKj1I);
    }

    public void oZuW0(boolean z10) {
        this.dUMDR3 = z10;
    }

    @Override // androidx.transition.Transition
    public void rtsRj(AliKj1I aliKj1I) {
        Rect rect;
        bJd1xA(aliKj1I);
        if (!this.dUMDR3 || (rect = (Rect) aliKj1I.aXYSYCVY.getTag(SFMiYa.transition_clip)) == null) {
            return;
        }
        aliKj1I.eszJ2B0a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.Transition
    public Animator sMxPLer(ViewGroup viewGroup, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        int i10;
        int i11;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorELbhX59K;
        if (aliKj1I == null || aliKj1I2 == null) {
            return null;
        }
        Map map = aliKj1I.eszJ2B0a;
        Map map2 = aliKj1I2.eszJ2B0a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = aliKj1I2.aXYSYCVY;
        Rect rect2 = (Rect) aliKj1I.eszJ2B0a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) aliKj1I2.eszJ2B0a.get("android:changeBounds:bounds");
        int i12 = rect2.left;
        int i13 = rect3.left;
        int i14 = rect2.top;
        int i15 = rect3.top;
        int i16 = rect2.right;
        int i17 = rect3.right;
        int i18 = rect2.bottom;
        int i19 = rect3.bottom;
        int i20 = i16 - i12;
        int i21 = i18 - i14;
        int i22 = i17 - i13;
        int i23 = i19 - i15;
        Rect rect4 = (Rect) aliKj1I.eszJ2B0a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) aliKj1I2.eszJ2B0a.get("android:changeBounds:clip");
        if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
            i10 = 0;
        } else {
            i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
            if (i16 != i17 || i18 != i19) {
                i10++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i10++;
        }
        if (i10 <= 0) {
            return null;
        }
        if (this.dUMDR3) {
            EY5bX.ivfTYNl(view, i12, i14, Math.max(i20, i22) + i12, i14 + Math.max(i21, i23));
            ObjectAnimator objectAnimatorEszJ2B0a = (i12 == i13 && i14 == i15) ? null : Bv3FS.eszJ2B0a(view, pLwVUFgf, sVizei().eszJ2B0a(i12, i14, i13, i15));
            boolean z10 = rect4 == null;
            if (z10) {
                i11 = 0;
                rect = new Rect(0, 0, i20, i21);
            } else {
                i11 = 0;
                rect = rect4;
            }
            boolean z11 = rect5 == null ? 1 : i11;
            Rect rect6 = z11 != 0 ? new Rect(i11, i11, i22, i23) : rect5;
            if (rect.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect);
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", x7Pg0Y, rect, rect6);
                W7Cnq5 w7Cnq5 = new W7Cnq5(view, rect, z10, rect6, z11, i12, i14, i16, i18, i13, i15, i17, i19);
                objectAnimatorOfObject.addListener(w7Cnq5);
                eLbhX59K(w7Cnq5);
            }
            animatorELbhX59K = androidx.transition.LNd998w.eLbhX59K(objectAnimatorEszJ2B0a, objectAnimatorOfObject);
        } else {
            EY5bX.ivfTYNl(view, i12, i14, i16, i18);
            if (i10 != 2) {
                animatorELbhX59K = (i12 == i13 && i14 == i15) ? Bv3FS.eszJ2B0a(view, rVVCuD, sVizei().eszJ2B0a(i16, i18, i17, i19)) : Bv3FS.eszJ2B0a(view, jG3Kcwxd, sVizei().eszJ2B0a(i12, i14, i13, i15));
            } else if (i20 == i22 && i21 == i23) {
                animatorELbhX59K = Bv3FS.eszJ2B0a(view, pLwVUFgf, sVizei().eszJ2B0a(i12, i14, i13, i15));
            } else {
                HicDZW hicDZW = new HicDZW(view);
                ObjectAnimator objectAnimatorEszJ2B0a2 = Bv3FS.eszJ2B0a(hicDZW, qIFPdAS, sVizei().eszJ2B0a(i12, i14, i13, i15));
                ObjectAnimator objectAnimatorEszJ2B0a3 = Bv3FS.eszJ2B0a(hicDZW, rIHX3, sVizei().eszJ2B0a(i16, i18, i17, i19));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorEszJ2B0a2, objectAnimatorEszJ2B0a3);
                animatorSet.addListener(new XbU7b(hicDZW));
                animatorELbhX59K = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            ZKBAd.eLbhX59K(viewGroup4, true);
            rrOpSI().eLbhX59K(new GU39Hcg(viewGroup4));
        }
        return animatorELbhX59K;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dUMDR3 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NUIvmoc.zDWsfFRp);
        boolean zEszJ2B0a = Lx1jI.eszJ2B0a(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "resizeClip", 0, false);
        typedArrayObtainStyledAttributes.recycle();
        oZuW0(zEszJ2B0a);
    }
}
