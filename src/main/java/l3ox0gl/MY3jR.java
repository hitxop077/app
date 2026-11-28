package l3ox0gl;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.AL02fFI;
import androidx.core.view.B7egvu;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import n61oxo9k.IMpOqqn;
import n61oxo9k.LksRT6;
import n61oxo9k.RkdvoZ;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR extends androidx.core.view.MY3jR {
    public RFQ3AA8 dUI84;
    public final AccessibilityManager ivfTYNl;
    public final View osx7Pl0E;
    public static final Rect qLLw0g = new Rect(IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final l3ox0gl.AAnYcst.MY3jR q1ORKN = new C1537MY3jR();
    public static final l3ox0gl.AAnYcst.InterfaceC1536AAnYcst uTIfLNK0 = new AAnYcst();
    public final Rect eszJ2B0a = new Rect();
    public final Rect aXYSYCVY = new Rect();
    public final Rect eLbhX59K = new Rect();
    public final int[] zDWsfFRp = new int[2];
    public int oZ7qYn = Integer.MIN_VALUE;
    public int rjljd6i = Integer.MIN_VALUE;
    public int zPJpxWz = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements l3ox0gl.AAnYcst.InterfaceC1536AAnYcst {
        @Override // l3ox0gl.AAnYcst.InterfaceC1536AAnYcst
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public LksRT6 aXYSYCVY(AL02fFI aL02fFI, int i10) {
            return (LksRT6) aL02fFI.rtsRj(i10);
        }

        @Override // l3ox0gl.AAnYcst.InterfaceC1536AAnYcst
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public int eszJ2B0a(AL02fFI aL02fFI) {
            return aL02fFI.jAM6dcNA();
        }
    }

    /* JADX INFO: renamed from: l3ox0gl.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1537MY3jR implements l3ox0gl.AAnYcst.MY3jR {
        @Override // l3ox0gl.AAnYcst.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(LksRT6 lksRT6, Rect rect) {
            lksRT6.uTIfLNK0(rect);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends RkdvoZ {
        public RFQ3AA8() {
        }

        @Override // n61oxo9k.RkdvoZ
        public LksRT6 aXYSYCVY(int i10) {
            return LksRT6.cn2fu(MY3jR.this.eImdmIyv(i10));
        }

        @Override // n61oxo9k.RkdvoZ
        public boolean osx7Pl0E(int i10, int i11, Bundle bundle) {
            return MY3jR.this.z3luKc(i10, i11, bundle);
        }

        @Override // n61oxo9k.RkdvoZ
        public LksRT6 zDWsfFRp(int i10) {
            int i11 = i10 == 2 ? MY3jR.this.oZ7qYn : MY3jR.this.rjljd6i;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return aXYSYCVY(i11);
        }
    }

    public MY3jR(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.osx7Pl0E = view;
        this.ivfTYNl = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (B7egvu.c1pvtY(view) == 0) {
            B7egvu.aB0u11(view, 1);
        }
    }

    private boolean d3penA(int i10) {
        int i11;
        if (!this.ivfTYNl.isEnabled() || !this.ivfTYNl.isTouchExplorationEnabled() || (i11 = this.oZ7qYn) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            eLbhX59K(i11);
        }
        this.oZ7qYn = i10;
        this.osx7Pl0E.invalidate();
        myMyVU(i10, SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        return true;
    }

    private boolean eLbhX59K(int i10) {
        if (this.oZ7qYn != i10) {
            return false;
        }
        this.oZ7qYn = Integer.MIN_VALUE;
        this.osx7Pl0E.invalidate();
        myMyVU(i10, 65536);
        return true;
    }

    private AccessibilityEvent osx7Pl0E(int i10, int i11) {
        return i10 != -1 ? dUI84(i10, i11) : oZ7qYn(i11);
    }

    public static Rect rtsRj(View view, int i10, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i10 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i10 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    public static int sMxPLer(int i10) {
        if (i10 == 19) {
            return 33;
        }
        if (i10 != 21) {
            return i10 != 22 ? 130 : 66;
        }
        return 17;
    }

    private void sgXstV(int i10) {
        int i11 = this.zPJpxWz;
        if (i11 == i10) {
            return;
        }
        this.zPJpxWz = i10;
        myMyVU(i10, 128);
        myMyVU(i11, 256);
    }

    public final boolean bsO5Vo(Rect rect) {
        if (rect == null || rect.isEmpty() || this.osx7Pl0E.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.osx7Pl0E.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    public final boolean c1pvtY(int i10, Rect rect) {
        LksRT6 lksRT6;
        AL02fFI aL02fFIUYRSwDm = uYRSwDm();
        int i11 = this.rjljd6i;
        LksRT6 lksRT7 = i11 == Integer.MIN_VALUE ? null : (LksRT6) aL02fFIUYRSwDm.ivfTYNl(i11);
        if (i10 == 1 || i10 == 2) {
            lksRT6 = (LksRT6) l3ox0gl.AAnYcst.zDWsfFRp(aL02fFIUYRSwDm, uTIfLNK0, q1ORKN, lksRT7, i10, B7egvu.mK94T(this.osx7Pl0E) == 1, false);
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i12 = this.rjljd6i;
            if (i12 != Integer.MIN_VALUE) {
                yxejkub(i12, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                rtsRj(this.osx7Pl0E, i10, rect2);
            }
            lksRT6 = (LksRT6) l3ox0gl.AAnYcst.eLbhX59K(aL02fFIUYRSwDm, uTIfLNK0, q1ORKN, lksRT7, rect2, i10);
        }
        return f4bPf(lksRT6 != null ? aL02fFIUYRSwDm.uTIfLNK0(aL02fFIUYRSwDm.rjljd6i(lksRT6)) : Integer.MIN_VALUE);
    }

    public final boolean ceTXybVl(int i10, Bundle bundle) {
        return B7egvu.pXVfQS(this.osx7Pl0E, i10, bundle);
    }

    public final AccessibilityEvent dUI84(int i10, int i11) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        LksRT6 lksRT6EImdmIyv = eImdmIyv(i10);
        accessibilityEventObtain.getText().add(lksRT6EImdmIyv.d3penA());
        accessibilityEventObtain.setContentDescription(lksRT6EImdmIyv.c1pvtY());
        accessibilityEventObtain.setScrollable(lksRT6EImdmIyv.dhljW());
        accessibilityEventObtain.setPassword(lksRT6EImdmIyv.htsFy());
        accessibilityEventObtain.setEnabled(lksRT6EImdmIyv.gOqrBax());
        accessibilityEventObtain.setChecked(lksRT6EImdmIyv.rrOpSI());
        wtGiK9b(i10, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(lksRT6EImdmIyv.rtsRj());
        IMpOqqn.eLbhX59K(accessibilityEventObtain, this.osx7Pl0E, i10);
        accessibilityEventObtain.setPackageName(this.osx7Pl0E.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    public LksRT6 eImdmIyv(int i10) {
        return i10 == -1 ? zPJpxWz() : rjljd6i(i10);
    }

    public abstract boolean eTQUrp(int i10, int i11, Bundle bundle);

    public final boolean egsKh(int i10, int i11, Bundle bundle) {
        if (i11 == 1) {
            return f4bPf(i10);
        }
        if (i11 == 2) {
            return zDWsfFRp(i10);
        }
        if (i11 != 64) {
            return i11 != 128 ? eTQUrp(i10, i11, bundle) : eLbhX59K(i10);
        }
        return d3penA(i10);
    }

    public final boolean f4bPf(int i10) {
        int i11;
        if ((!this.osx7Pl0E.isFocused() && !this.osx7Pl0E.requestFocus()) || (i11 = this.rjljd6i) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            zDWsfFRp(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.rjljd6i = i10;
        fk0tr(i10, true);
        myMyVU(i10, 8);
        return true;
    }

    public abstract void gA0EO(int i10, LksRT6 lksRT6);

    @Override // androidx.core.view.MY3jR
    public RkdvoZ getAccessibilityNodeProvider(View view) {
        if (this.dUI84 == null) {
            this.dUI84 = new RFQ3AA8();
        }
        return this.dUI84;
    }

    public final boolean ivfTYNl() {
        int i10 = this.rjljd6i;
        return i10 != Integer.MIN_VALUE && eTQUrp(i10, 16, null);
    }

    public abstract void jAM6dcNA(List list);

    public final void mK94T(boolean z10, int i10, Rect rect) {
        int i11 = this.rjljd6i;
        if (i11 != Integer.MIN_VALUE) {
            zDWsfFRp(i11);
        }
        if (z10) {
            c1pvtY(i10, rect);
        }
    }

    public final int mTWLV() {
        return this.rjljd6i;
    }

    public final boolean myMyVU(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.ivfTYNl.isEnabled() || (parent = this.osx7Pl0E.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.osx7Pl0E, osx7Pl0E(i10, i11));
    }

    public final void n84TFkA9(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.ivfTYNl.isEnabled() || (parent = this.osx7Pl0E.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventOsx7Pl0E = osx7Pl0E(i10, EmiUtil.EMI_PLAN_REQUEST_CODE);
        n61oxo9k.AAnYcst.aXYSYCVY(accessibilityEventOsx7Pl0E, i11);
        parent.requestSendAccessibilityEvent(this.osx7Pl0E, accessibilityEventOsx7Pl0E);
    }

    public final AccessibilityEvent oZ7qYn(int i10) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        this.osx7Pl0E.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    @Override // androidx.core.view.MY3jR
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        nyeBEo(accessibilityEvent);
    }

    @Override // androidx.core.view.MY3jR
    public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
        super.onInitializeAccessibilityNodeInfo(view, lksRT6);
        jdF33N(lksRT6);
    }

    public final void oyaOvpOs(int i10) {
        n84TFkA9(i10, 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public final boolean q1ORKN(KeyEvent keyEvent) {
        int i10 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int iSMxPLer = sMxPLer(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i10 < repeatCount && c1pvtY(iSMxPLer, null)) {
                                    i10++;
                                    z10 = true;
                                }
                                return z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                ivfTYNl();
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    ivfTYNl();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return c1pvtY(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return c1pvtY(1, null);
                }
            }
        }
        return false;
    }

    public final boolean qLLw0g(MotionEvent motionEvent) {
        if (this.ivfTYNl.isEnabled() && this.ivfTYNl.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.zPJpxWz == Integer.MIN_VALUE) {
                    return false;
                }
                sgXstV(Integer.MIN_VALUE);
                return true;
            }
            int iRJCQt16 = rJCQt16(motionEvent.getX(), motionEvent.getY());
            sgXstV(iRJCQt16);
            if (iRJCQt16 != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    public abstract int rJCQt16(float f10, float f11);

    public final LksRT6 rjljd6i(int i10) {
        LksRT6 lksRT6GbFHS2 = LksRT6.gbFHS2();
        lksRT6GbFHS2.gGesuy64(true);
        lksRT6GbFHS2.r5PETn(true);
        lksRT6GbFHS2.cNOKsX("android.view.View");
        Rect rect = qLLw0g;
        lksRT6GbFHS2.zgyCN88q(rect);
        lksRT6GbFHS2.ax4dV(rect);
        lksRT6GbFHS2.hFmLjv(this.osx7Pl0E);
        gA0EO(i10, lksRT6GbFHS2);
        if (lksRT6GbFHS2.d3penA() == null && lksRT6GbFHS2.c1pvtY() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        lksRT6GbFHS2.uTIfLNK0(this.aXYSYCVY);
        if (this.aXYSYCVY.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iQLLw0g = lksRT6GbFHS2.qLLw0g();
        if ((iQLLw0g & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iQLLw0g & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        lksRT6GbFHS2.tV9jQB5(this.osx7Pl0E.getContext().getPackageName());
        lksRT6GbFHS2.g6RGH0(this.osx7Pl0E, i10);
        if (this.oZ7qYn == i10) {
            lksRT6GbFHS2.iQPti(true);
            lksRT6GbFHS2.eszJ2B0a(128);
        } else {
            lksRT6GbFHS2.iQPti(false);
            lksRT6GbFHS2.eszJ2B0a(64);
        }
        boolean z10 = this.rjljd6i == i10;
        if (z10) {
            lksRT6GbFHS2.eszJ2B0a(2);
        } else if (lksRT6GbFHS2.jNLC3lHE()) {
            lksRT6GbFHS2.eszJ2B0a(1);
        }
        lksRT6GbFHS2.pfHToxF(z10);
        this.osx7Pl0E.getLocationOnScreen(this.zDWsfFRp);
        lksRT6GbFHS2.uYRSwDm(this.eszJ2B0a);
        if (this.eszJ2B0a.equals(rect)) {
            lksRT6GbFHS2.uTIfLNK0(this.eszJ2B0a);
            if (lksRT6GbFHS2.aXYSYCVY != -1) {
                LksRT6 lksRT6GbFHS3 = LksRT6.gbFHS2();
                for (int i11 = lksRT6GbFHS2.aXYSYCVY; i11 != -1; i11 = lksRT6GbFHS3.aXYSYCVY) {
                    lksRT6GbFHS3.elpzZmY(this.osx7Pl0E, -1);
                    lksRT6GbFHS3.zgyCN88q(qLLw0g);
                    gA0EO(i11, lksRT6GbFHS3);
                    lksRT6GbFHS3.uTIfLNK0(this.aXYSYCVY);
                    Rect rect2 = this.eszJ2B0a;
                    Rect rect3 = this.aXYSYCVY;
                    rect2.offset(rect3.left, rect3.top);
                }
                lksRT6GbFHS3.e13FQ6();
            }
            this.eszJ2B0a.offset(this.zDWsfFRp[0] - this.osx7Pl0E.getScrollX(), this.zDWsfFRp[1] - this.osx7Pl0E.getScrollY());
        }
        if (this.osx7Pl0E.getLocalVisibleRect(this.eLbhX59K)) {
            this.eLbhX59K.offset(this.zDWsfFRp[0] - this.osx7Pl0E.getScrollX(), this.zDWsfFRp[1] - this.osx7Pl0E.getScrollY());
            if (this.eszJ2B0a.intersect(this.eLbhX59K)) {
                lksRT6GbFHS2.ax4dV(this.eszJ2B0a);
                if (bsO5Vo(this.eszJ2B0a)) {
                    lksRT6GbFHS2.iQJlO(true);
                }
            }
        }
        return lksRT6GbFHS2;
    }

    public final int uTIfLNK0() {
        return this.oZ7qYn;
    }

    public final AL02fFI uYRSwDm() {
        ArrayList arrayList = new ArrayList();
        jAM6dcNA(arrayList);
        AL02fFI aL02fFI = new AL02fFI();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            aL02fFI.uYRSwDm(((Integer) arrayList.get(i10)).intValue(), rjljd6i(((Integer) arrayList.get(i10)).intValue()));
        }
        return aL02fFI;
    }

    public final void yxejkub(int i10, Rect rect) {
        eImdmIyv(i10).uTIfLNK0(rect);
    }

    public boolean z3luKc(int i10, int i11, Bundle bundle) {
        return i10 != -1 ? egsKh(i10, i11, bundle) : ceTXybVl(i11, bundle);
    }

    public final boolean zDWsfFRp(int i10) {
        if (this.rjljd6i != i10) {
            return false;
        }
        this.rjljd6i = Integer.MIN_VALUE;
        fk0tr(i10, false);
        myMyVU(i10, 8);
        return true;
    }

    public final LksRT6 zPJpxWz() {
        LksRT6 lksRT6SupclA = LksRT6.supclA(this.osx7Pl0E);
        B7egvu.htsFy(this.osx7Pl0E, lksRT6SupclA);
        ArrayList arrayList = new ArrayList();
        jAM6dcNA(arrayList);
        if (lksRT6SupclA.jAM6dcNA() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            lksRT6SupclA.zDWsfFRp(this.osx7Pl0E, ((Integer) arrayList.get(i10)).intValue());
        }
        return lksRT6SupclA;
    }

    public void jdF33N(LksRT6 lksRT6) {
    }

    public void nyeBEo(AccessibilityEvent accessibilityEvent) {
    }

    public void fk0tr(int i10, boolean z10) {
    }

    public void wtGiK9b(int i10, AccessibilityEvent accessibilityEvent) {
    }
}
