package androidx.compose.ui.viewinterop;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.focus.AfGFIA;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.JmXmcSi;
import androidx.compose.ui.focus.LksRT6;
import androidx.compose.ui.focus.NUIvmoc;
import androidx.compose.ui.focus.RNKsLmd;
import androidx.compose.ui.focus.VI3TfJlk;
import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.Lx1jI;
import androidx.compose.ui.node.PNhZ1c;
import androidx.compose.ui.node.VVpVRy;
import com.paytm.network.utils.RedirectTrail;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends JQAVH.RFQ3AA8 implements JmXmcSi, ViewTreeObserver.OnGlobalFocusChangeListener, View.OnAttachStateChangeListener {
    public View xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
        public AAnYcst(Object obj) {
            super(1, obj, XbU7b.class, "onExit", "onExit-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m281invoke3ESFkO8(((androidx.compose.ui.focus.N1vNRFSd) obj).yxejkub());
        }

        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final LksRT6 m281invoke3ESFkO8(int i10) {
            return ((XbU7b) this.receiver).ygu2r(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public MY3jR(Object obj) {
            super(1, obj, XbU7b.class, "onEnter", "onEnter-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m282invoke3ESFkO8(((androidx.compose.ui.focus.N1vNRFSd) obj).yxejkub());
        }

        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final LksRT6 m282invoke3ESFkO8(int i10) {
            return ((XbU7b) this.receiver).aJzbOa5L(i10);
        }
    }

    public final LksRT6 aJzbOa5L(int i10) {
        View viewDUI84 = N1vNRFSd.dUI84(this);
        if (viewDUI84.isFocused() || viewDUI84.hasFocus()) {
            return LksRT6.aXYSYCVY.aXYSYCVY();
        }
        VI3TfJlk focusOwner = Lx1jI.uYRSwDm(this).getFocusOwner();
        Object objUYRSwDm = Lx1jI.uYRSwDm(this);
        Intrinsics.checkNotNull(objUYRSwDm, "null cannot be cast to non-null type android.view.View");
        return androidx.compose.ui.focus.Lx1jI.aXYSYCVY(viewDUI84, androidx.compose.ui.focus.Lx1jI.eLbhX59K(i10), N1vNRFSd.osx7Pl0E(focusOwner, (View) objUYRSwDm, viewDUI84)) ? LksRT6.aXYSYCVY.aXYSYCVY() : LksRT6.aXYSYCVY.eszJ2B0a();
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        N1vNRFSd.dUI84(this).removeOnAttachStateChangeListener(this);
        this.xnFvJEz = null;
        super.lJEvO();
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        super.m8rcW6();
        N1vNRFSd.dUI84(this).addOnAttachStateChangeListener(this);
    }

    public final FocusTargetNode mbqfW() {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        if (!wtGiK9b().aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("visitLocalDescendants called on an unattached node");
        }
        JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = wtGiK9b();
        if ((rfq3aa8WtGiK9b.zY0gbzI() & iEszJ2B0a) != 0) {
            boolean z10 = false;
            for (JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = rfq3aa8WtGiK9b.fxjjp3L(); rfq3aa8Fxjjp3L != null; rfq3aa8Fxjjp3L = rfq3aa8Fxjjp3L.fxjjp3L()) {
                if ((rfq3aa8Fxjjp3L.lRish() & iEszJ2B0a) != 0) {
                    JQAVH.RFQ3AA8 rfq3aa8DUI84 = rfq3aa8Fxjjp3L;
                    androidx.compose.runtime.collection.AAnYcst aAnYcst = null;
                    while (rfq3aa8DUI84 != null) {
                        if (rfq3aa8DUI84 instanceof FocusTargetNode) {
                            FocusTargetNode focusTargetNode = (FocusTargetNode) rfq3aa8DUI84;
                            if (z10) {
                                return focusTargetNode;
                            }
                            z10 = true;
                        } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof VVpVRy)) {
                            int i10 = 0;
                            for (JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        rfq3aa8DUI84 = rfq3aa8AJzbOa5L;
                                    } else {
                                        if (aAnYcst == null) {
                                            aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new JQAVH.RFQ3AA8[16], 0);
                                        }
                                        if (rfq3aa8DUI84 != null) {
                                            aAnYcst.eLbhX59K(rfq3aa8DUI84);
                                            rfq3aa8DUI84 = null;
                                        }
                                        aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        rfq3aa8DUI84 = Lx1jI.dUI84(aAnYcst);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        if (Lx1jI.uTIfLNK0(this).iQPti() == null) {
            return;
        }
        View viewDUI84 = N1vNRFSd.dUI84(this);
        VI3TfJlk focusOwner = Lx1jI.uYRSwDm(this).getFocusOwner();
        PNhZ1c pNhZ1cUYRSwDm = Lx1jI.uYRSwDm(this);
        boolean z10 = (view == null || Intrinsics.areEqual(view, pNhZ1cUYRSwDm) || !N1vNRFSd.zDWsfFRp(viewDUI84, view)) ? false : true;
        boolean z11 = (view2 == null || Intrinsics.areEqual(view2, pNhZ1cUYRSwDm) || !N1vNRFSd.zDWsfFRp(viewDUI84, view2)) ? false : true;
        if (z10 && z11) {
            this.xnFvJEz = view2;
            return;
        }
        if (!z11) {
            if (!z10) {
                this.xnFvJEz = null;
                return;
            }
            this.xnFvJEz = null;
            if (mbqfW().j7Fl83().isFocused()) {
                focusOwner.dUI84(false, true, false, androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.eLbhX59K());
                return;
            }
            return;
        }
        this.xnFvJEz = view2;
        FocusTargetNode focusTargetNodeMbqfW = mbqfW();
        if (focusTargetNodeMbqfW.j7Fl83().getHasFocus()) {
            return;
        }
        AfGFIA afGFIAAXYSYCVY = focusOwner.aXYSYCVY();
        try {
            if (afGFIAAXYSYCVY.eLbhX59K) {
                afGFIAAXYSYCVY.dUI84();
            }
            afGFIAAXYSYCVY.osx7Pl0E();
            RNKsLmd.zPJpxWz(focusTargetNodeMbqfW);
        } finally {
            afGFIAAXYSYCVY.oZ7qYn();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    @Override // androidx.compose.ui.focus.JmXmcSi
    public void tLvuDX9(NUIvmoc nUIvmoc) {
        nUIvmoc.rtsRj(false);
        nUIvmoc.eImdmIyv(new MY3jR(this));
        nUIvmoc.n84TFkA9(new AAnYcst(this));
    }

    public final LksRT6 ygu2r(int i10) {
        View viewDUI84 = N1vNRFSd.dUI84(this);
        if (!viewDUI84.hasFocus()) {
            return LksRT6.aXYSYCVY.aXYSYCVY();
        }
        VI3TfJlk focusOwner = Lx1jI.uYRSwDm(this).getFocusOwner();
        Object objUYRSwDm = Lx1jI.uYRSwDm(this);
        Intrinsics.checkNotNull(objUYRSwDm, "null cannot be cast to non-null type android.view.View");
        View view = (View) objUYRSwDm;
        if (!(viewDUI84 instanceof ViewGroup)) {
            if (view.requestFocus()) {
                return LksRT6.aXYSYCVY.aXYSYCVY();
            }
            throw new IllegalStateException("host view did not take focus");
        }
        Rect rectOsx7Pl0E = N1vNRFSd.osx7Pl0E(focusOwner, view, viewDUI84);
        Integer numELbhX59K = androidx.compose.ui.focus.Lx1jI.eLbhX59K(i10);
        int iIntValue = numELbhX59K != null ? numELbhX59K.intValue() : 130;
        FocusFinder focusFinder = FocusFinder.getInstance();
        View view2 = this.xnFvJEz;
        View viewFindNextFocus = view2 != null ? focusFinder.findNextFocus((ViewGroup) view, view2, iIntValue) : focusFinder.findNextFocusFromRect((ViewGroup) view, rectOsx7Pl0E, iIntValue);
        if (viewFindNextFocus != null && N1vNRFSd.zDWsfFRp(viewDUI84, viewFindNextFocus)) {
            viewFindNextFocus.requestFocus(iIntValue, rectOsx7Pl0E);
            return LksRT6.aXYSYCVY.eszJ2B0a();
        }
        if (view.requestFocus()) {
            return LksRT6.aXYSYCVY.aXYSYCVY();
        }
        throw new IllegalStateException("host view did not take focus");
    }
}
