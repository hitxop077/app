package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import k09j3zn.AliKj1I;
import k09j3zn.EY5bX;
import k09j3zn.NUIvmoc;
import k09j3zn.SFMiYa;
import k09j3zn.ZKBAd;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Visibility extends Transition {
    public static final String[] utI2b6 = {"android:visibility:visibility", "android:visibility:parent"};
    public int dUMDR3;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AnimatorListenerAdapter implements Transition.HicDZW {
        public final View aXYSYCVY;
        public final View eLbhX59K;
        public final ViewGroup eszJ2B0a;
        public boolean zDWsfFRp = true;

        public AAnYcst(ViewGroup viewGroup, View view, View view2) {
            this.eszJ2B0a = viewGroup;
            this.aXYSYCVY = view;
            this.eLbhX59K = view2;
        }

        public final void eszJ2B0a() {
            this.eLbhX59K.setTag(SFMiYa.save_overlay_view, null);
            this.eszJ2B0a.getOverlay().remove(this.aXYSYCVY);
            this.zDWsfFRp = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            eszJ2B0a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.eszJ2B0a.getOverlay().remove(this.aXYSYCVY);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.aXYSYCVY.getParent() == null) {
                this.eszJ2B0a.getOverlay().add(this.aXYSYCVY);
            } else {
                Visibility.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                this.eLbhX59K.setTag(SFMiYa.save_overlay_view, this.aXYSYCVY);
                this.eszJ2B0a.getOverlay().add(this.aXYSYCVY);
                this.zDWsfFRp = true;
            }
        }

        @Override // androidx.transition.Transition.HicDZW
        public void q1ORKN(Transition transition) {
            if (this.zDWsfFRp) {
                eszJ2B0a();
            }
        }

        @Override // androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
            transition.asrpyB(this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            eszJ2B0a();
        }

        @Override // androidx.transition.Transition.HicDZW
        public void aXYSYCVY(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void ivfTYNl(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void osx7Pl0E(Transition transition) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends AnimatorListenerAdapter implements Transition.HicDZW {
        public final int aXYSYCVY;
        public final ViewGroup eLbhX59K;
        public final View eszJ2B0a;
        public boolean ivfTYNl;
        public boolean osx7Pl0E = false;
        public final boolean zDWsfFRp;

        public MY3jR(View view, int i10, boolean z10) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = i10;
            this.eLbhX59K = (ViewGroup) view.getParent();
            this.zDWsfFRp = z10;
            eLbhX59K(true);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void aXYSYCVY(Transition transition) {
            eLbhX59K(true);
            if (this.osx7Pl0E) {
                return;
            }
            EY5bX.dUI84(this.eszJ2B0a, 0);
        }

        public final void eLbhX59K(boolean z10) {
            ViewGroup viewGroup;
            if (!this.zDWsfFRp || this.ivfTYNl == z10 || (viewGroup = this.eLbhX59K) == null) {
                return;
            }
            this.ivfTYNl = z10;
            ZKBAd.eLbhX59K(viewGroup, z10);
        }

        public final void eszJ2B0a() {
            if (!this.osx7Pl0E) {
                EY5bX.dUI84(this.eszJ2B0a, this.aXYSYCVY);
                ViewGroup viewGroup = this.eLbhX59K;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            eLbhX59K(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.osx7Pl0E = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            eszJ2B0a();
        }

        @Override // androidx.transition.Transition.HicDZW
        public void osx7Pl0E(Transition transition) {
            eLbhX59K(false);
            if (this.osx7Pl0E) {
                return;
            }
            EY5bX.dUI84(this.eszJ2B0a, this.aXYSYCVY);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
            transition.asrpyB(this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            eszJ2B0a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                EY5bX.dUI84(this.eszJ2B0a, 0);
                ViewGroup viewGroup = this.eLbhX59K;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }

        @Override // androidx.transition.Transition.HicDZW
        public void ivfTYNl(Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void q1ORKN(Transition transition) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public boolean aXYSYCVY;
        public int eLbhX59K;
        public boolean eszJ2B0a;
        public ViewGroup ivfTYNl;
        public ViewGroup osx7Pl0E;
        public int zDWsfFRp;
    }

    public Visibility() {
        this.dUMDR3 = 3;
    }

    private void bJd1xA(AliKj1I aliKj1I) {
        aliKj1I.eszJ2B0a.put("android:visibility:visibility", Integer.valueOf(aliKj1I.aXYSYCVY.getVisibility()));
        aliKj1I.eszJ2B0a.put("android:visibility:parent", aliKj1I.aXYSYCVY.getParent());
        int[] iArr = new int[2];
        aliKj1I.aXYSYCVY.getLocationOnScreen(iArr);
        aliKj1I.eszJ2B0a.put("android:visibility:screenLocation", iArr);
    }

    @Override // androidx.transition.Transition
    public String[] akPTh9t() {
        return utI2b6;
    }

    public Animator h50zL1N(ViewGroup viewGroup, AliKj1I aliKj1I, int i10, AliKj1I aliKj1I2, int i11) {
        if ((this.dUMDR3 & 1) != 1 || aliKj1I2 == null) {
            return null;
        }
        if (aliKj1I == null) {
            View view = (View) aliKj1I2.aXYSYCVY.getParent();
            if (rD35B(ydGaB1bU(view, false), oqgjooY(view, false)).eszJ2B0a) {
                return null;
            }
        }
        return pwNLHN6(viewGroup, aliKj1I2.aXYSYCVY, aliKj1I, aliKj1I2);
    }

    @Override // androidx.transition.Transition
    public void mTWLV(AliKj1I aliKj1I) {
        bJd1xA(aliKj1I);
    }

    public int oZuW0() {
        return this.dUMDR3;
    }

    @Override // androidx.transition.Transition
    public boolean pXVfQS(AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        if (aliKj1I == null && aliKj1I2 == null) {
            return false;
        }
        if (aliKj1I != null && aliKj1I2 != null && aliKj1I2.eszJ2B0a.containsKey("android:visibility:visibility") != aliKj1I.eszJ2B0a.containsKey("android:visibility:visibility")) {
            return false;
        }
        RFQ3AA8 rfq3aa8RD35B = rD35B(aliKj1I, aliKj1I2);
        return rfq3aa8RD35B.eszJ2B0a && (rfq3aa8RD35B.eLbhX59K == 0 || rfq3aa8RD35B.zDWsfFRp == 0);
    }

    public Animator pwNLHN6(ViewGroup viewGroup, View view, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        return null;
    }

    public final RFQ3AA8 rD35B(AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        rfq3aa8.eszJ2B0a = false;
        rfq3aa8.aXYSYCVY = false;
        if (aliKj1I == null || !aliKj1I.eszJ2B0a.containsKey("android:visibility:visibility")) {
            rfq3aa8.eLbhX59K = -1;
            rfq3aa8.ivfTYNl = null;
        } else {
            rfq3aa8.eLbhX59K = ((Integer) aliKj1I.eszJ2B0a.get("android:visibility:visibility")).intValue();
            rfq3aa8.ivfTYNl = (ViewGroup) aliKj1I.eszJ2B0a.get("android:visibility:parent");
        }
        if (aliKj1I2 == null || !aliKj1I2.eszJ2B0a.containsKey("android:visibility:visibility")) {
            rfq3aa8.zDWsfFRp = -1;
            rfq3aa8.osx7Pl0E = null;
        } else {
            rfq3aa8.zDWsfFRp = ((Integer) aliKj1I2.eszJ2B0a.get("android:visibility:visibility")).intValue();
            rfq3aa8.osx7Pl0E = (ViewGroup) aliKj1I2.eszJ2B0a.get("android:visibility:parent");
        }
        if (aliKj1I != null && aliKj1I2 != null) {
            int i10 = rfq3aa8.eLbhX59K;
            int i11 = rfq3aa8.zDWsfFRp;
            if (i10 != i11 || rfq3aa8.ivfTYNl != rfq3aa8.osx7Pl0E) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        rfq3aa8.aXYSYCVY = false;
                        rfq3aa8.eszJ2B0a = true;
                        return rfq3aa8;
                    }
                    if (i11 == 0) {
                        rfq3aa8.aXYSYCVY = true;
                        rfq3aa8.eszJ2B0a = true;
                        return rfq3aa8;
                    }
                } else {
                    if (rfq3aa8.osx7Pl0E == null) {
                        rfq3aa8.aXYSYCVY = false;
                        rfq3aa8.eszJ2B0a = true;
                        return rfq3aa8;
                    }
                    if (rfq3aa8.ivfTYNl == null) {
                        rfq3aa8.aXYSYCVY = true;
                        rfq3aa8.eszJ2B0a = true;
                        return rfq3aa8;
                    }
                }
            }
        } else {
            if (aliKj1I == null && rfq3aa8.zDWsfFRp == 0) {
                rfq3aa8.aXYSYCVY = true;
                rfq3aa8.eszJ2B0a = true;
                return rfq3aa8;
            }
            if (aliKj1I2 == null && rfq3aa8.eLbhX59K == 0) {
                rfq3aa8.aXYSYCVY = false;
                rfq3aa8.eszJ2B0a = true;
            }
        }
        return rfq3aa8;
    }

    @Override // androidx.transition.Transition
    public void rtsRj(AliKj1I aliKj1I) {
        bJd1xA(aliKj1I);
    }

    @Override // androidx.transition.Transition
    public Animator sMxPLer(ViewGroup viewGroup, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        RFQ3AA8 rfq3aa8RD35B = rD35B(aliKj1I, aliKj1I2);
        if (!rfq3aa8RD35B.eszJ2B0a) {
            return null;
        }
        if (rfq3aa8RD35B.ivfTYNl == null && rfq3aa8RD35B.osx7Pl0E == null) {
            return null;
        }
        return rfq3aa8RD35B.aXYSYCVY ? h50zL1N(viewGroup, aliKj1I, rfq3aa8RD35B.eLbhX59K, aliKj1I2, rfq3aa8RD35B.zDWsfFRp) : tV9jQB5(viewGroup, aliKj1I, rfq3aa8RD35B.eLbhX59K, aliKj1I2, rfq3aa8RD35B.zDWsfFRp);
    }

    public void sxIF4R1(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.dUMDR3 = i10;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    public Animator tV9jQB5(ViewGroup viewGroup, AliKj1I aliKj1I, int i10, AliKj1I aliKj1I2, int i11) {
        View view;
        boolean z10;
        View view2;
        boolean z11;
        if ((this.dUMDR3 & 2) != 2 || aliKj1I == null) {
            return null;
        }
        View view3 = aliKj1I.aXYSYCVY;
        View viewEszJ2B0a = aliKj1I2 != null ? aliKj1I2.aXYSYCVY : null;
        int i12 = SFMiYa.save_overlay_view;
        View view4 = (View) view3.getTag(i12);
        if (view4 != null) {
            view2 = null;
            z11 = true;
        } else {
            if (viewEszJ2B0a == null || viewEszJ2B0a.getParent() == null) {
                if (viewEszJ2B0a != null) {
                    view = null;
                    z10 = false;
                } else {
                    viewEszJ2B0a = null;
                    view = null;
                    z10 = true;
                }
            } else if (i11 == 4 || view3 == viewEszJ2B0a) {
                view = viewEszJ2B0a;
                z10 = false;
                viewEszJ2B0a = null;
            } else {
                viewEszJ2B0a = null;
                view = null;
                z10 = true;
            }
            if (z10) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (rD35B(oqgjooY(view5, true), ydGaB1bU(view5, true)).eszJ2B0a) {
                            int id2 = view5.getId();
                            if (view5.getParent() != null || id2 == -1 || viewGroup.findViewById(id2) == null || !this.aunfN) {
                            }
                        } else {
                            viewEszJ2B0a = LNd998w.eszJ2B0a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewEszJ2B0a;
                    view2 = view6;
                    z11 = false;
                }
                view2 = view;
                z11 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewEszJ2B0a;
                view2 = view7;
                z11 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            EY5bX.dUI84(view2, 0);
            Animator animatorXAepMXB = xAepMXB(viewGroup, view2, aliKj1I, aliKj1I2);
            if (animatorXAepMXB == null) {
                EY5bX.dUI84(view2, visibility);
                return animatorXAepMXB;
            }
            MY3jR mY3jR = new MY3jR(view2, i11, true);
            animatorXAepMXB.addListener(mY3jR);
            rrOpSI().eLbhX59K(mY3jR);
            return animatorXAepMXB;
        }
        if (!z11) {
            int[] iArr = (int[]) aliKj1I.eszJ2B0a.get("android:visibility:screenLocation");
            int i13 = iArr[0];
            int i14 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i13 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i14 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorXAepMXB2 = xAepMXB(viewGroup, view4, aliKj1I, aliKj1I2);
        if (!z11) {
            if (animatorXAepMXB2 == null) {
                viewGroup.getOverlay().remove(view4);
                return animatorXAepMXB2;
            }
            view3.setTag(i12, view4);
            AAnYcst aAnYcst = new AAnYcst(viewGroup, view4, view3);
            animatorXAepMXB2.addListener(aAnYcst);
            animatorXAepMXB2.addPauseListener(aAnYcst);
            rrOpSI().eLbhX59K(aAnYcst);
        }
        return animatorXAepMXB2;
    }

    public Animator xAepMXB(ViewGroup viewGroup, View view, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        return null;
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dUMDR3 = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NUIvmoc.ivfTYNl);
        int iDUI84 = Lx1jI.dUI84(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (iDUI84 != 0) {
            sxIF4R1(iDUI84);
        }
    }
}
