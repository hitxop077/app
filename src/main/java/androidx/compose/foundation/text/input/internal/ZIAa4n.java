package androidx.compose.foundation.text.input.internal;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.platform.GJpNs6;
import androidx.compose.ui.platform.TEyEX;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZIAa4n implements GJpNs6 {
    public final FtRxP0tp aXYSYCVY;
    public TEyEX dUI84;
    public final View eszJ2B0a;
    public androidx.compose.foundation.text.PGzD6265 ivfTYNl;
    public androidx.compose.foundation.text.selection.ZKBAd osx7Pl0E;
    public Rect q1ORKN;
    public final BcXKTU uTIfLNK0;
    public Function1 eLbhX59K = RFQ3AA8.INSTANCE;
    public Function1 zDWsfFRp = LNd998w.INSTANCE;
    public androidx.compose.ui.text.input.CWlPQz9u oZ7qYn = new androidx.compose.ui.text.input.CWlPQz9u("", androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a(), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null);
    public androidx.compose.ui.text.input.O5Z56VT6 rjljd6i = androidx.compose.ui.text.input.O5Z56VT6.dUI84.eszJ2B0a();
    public List zPJpxWz = new ArrayList();
    public final Lazy qLLw0g = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new MY3jR());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements KpPYc30 {
        public AAnYcst() {
        }

        @Override // androidx.compose.foundation.text.input.internal.KpPYc30
        public void aXYSYCVY(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
            ZIAa4n.this.uTIfLNK0.aXYSYCVY(z10, z11, z12, z13, z14, z15);
        }

        @Override // androidx.compose.foundation.text.input.internal.KpPYc30
        public void eLbhX59K(int i10) {
            ZIAa4n.this.zDWsfFRp.invoke(androidx.compose.ui.text.input.NUIvmoc.zPJpxWz(i10));
        }

        @Override // androidx.compose.foundation.text.input.internal.KpPYc30
        public void eszJ2B0a(KeyEvent keyEvent) {
            ZIAa4n.this.oZ7qYn().sendKeyEvent(keyEvent);
        }

        @Override // androidx.compose.foundation.text.input.internal.KpPYc30
        public void ivfTYNl(Ctz0A ctz0A) {
            int size = ZIAa4n.this.zPJpxWz.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (Intrinsics.areEqual(((WeakReference) ZIAa4n.this.zPJpxWz.get(i10)).get(), ctz0A)) {
                    ZIAa4n.this.zPJpxWz.remove(i10);
                    return;
                }
            }
        }

        @Override // androidx.compose.foundation.text.input.internal.KpPYc30
        public void zDWsfFRp(List list) {
            ZIAa4n.this.eLbhX59K.invoke(list);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final BaseInputConnection invoke() {
            return new BaseInputConnection(ZIAa4n.this.rjljd6i(), false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List<? extends androidx.compose.ui.text.input.HicDZW>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends androidx.compose.ui.text.input.HicDZW> list) {
        }
    }

    public ZIAa4n(View view, Function1 function1, FtRxP0tp ftRxP0tp) {
        this.eszJ2B0a = view;
        this.aXYSYCVY = ftRxP0tp;
        this.uTIfLNK0 = new BcXKTU(function1, ftRxP0tp);
    }

    @Override // androidx.compose.ui.platform.GJpNs6
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public Ctz0A eszJ2B0a(EditorInfo editorInfo) {
        RkdvoZ.eLbhX59K(editorInfo, this.oZ7qYn.oZ7qYn(), this.oZ7qYn.dUI84(), this.rjljd6i, null, 8, null);
        Wg91SLQ.zDWsfFRp(editorInfo);
        Ctz0A ctz0A = new Ctz0A(this.oZ7qYn, new AAnYcst(), this.rjljd6i.aXYSYCVY(), this.ivfTYNl, this.osx7Pl0E, this.dUI84);
        this.zPJpxWz.add(new WeakReference(ctz0A));
        return ctz0A;
    }

    public final BaseInputConnection oZ7qYn() {
        return (BaseInputConnection) this.qLLw0g.getValue();
    }

    public final void q1ORKN(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, AjKBk.MY3jR mY3jR, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, Function1 function1, Function1 function2) {
        this.oZ7qYn = cWlPQz9u;
        this.rjljd6i = o5z56vt6;
        this.eLbhX59K = function1;
        this.zDWsfFRp = function2;
        this.ivfTYNl = mY3jR != null ? mY3jR.cSo0B() : null;
        this.osx7Pl0E = mY3jR != null ? mY3jR.zgyCN88q() : null;
        this.dUI84 = mY3jR != null ? mY3jR.getViewConfiguration() : null;
    }

    public final void qLLw0g() {
        this.aXYSYCVY.aXYSYCVY();
    }

    public final View rjljd6i() {
        return this.eszJ2B0a;
    }

    public final void uTIfLNK0(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u2) {
        boolean z10 = (androidx.compose.ui.text.Kuh1mAB7.dUI84(this.oZ7qYn.dUI84(), cWlPQz9u2.dUI84()) && Intrinsics.areEqual(this.oZ7qYn.osx7Pl0E(), cWlPQz9u2.osx7Pl0E())) ? false : true;
        this.oZ7qYn = cWlPQz9u2;
        int size = this.zPJpxWz.size();
        for (int i10 = 0; i10 < size; i10++) {
            Ctz0A ctz0A = (Ctz0A) ((WeakReference) this.zPJpxWz.get(i10)).get();
            if (ctz0A != null) {
                ctz0A.dUI84(cWlPQz9u2);
            }
        }
        this.uTIfLNK0.eszJ2B0a();
        if (Intrinsics.areEqual(cWlPQz9u, cWlPQz9u2)) {
            if (z10) {
                FtRxP0tp ftRxP0tp = this.aXYSYCVY;
                int iQ1ORKN = androidx.compose.ui.text.Kuh1mAB7.q1ORKN(cWlPQz9u2.dUI84());
                int iQLLw0g = androidx.compose.ui.text.Kuh1mAB7.qLLw0g(cWlPQz9u2.dUI84());
                androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7Osx7Pl0E = this.oZ7qYn.osx7Pl0E();
                int iQ1ORKN2 = kuh1mAB7Osx7Pl0E != null ? androidx.compose.ui.text.Kuh1mAB7.q1ORKN(kuh1mAB7Osx7Pl0E.jAM6dcNA()) : -1;
                androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7Osx7Pl0E2 = this.oZ7qYn.osx7Pl0E();
                ftRxP0tp.eszJ2B0a(iQ1ORKN, iQLLw0g, iQ1ORKN2, kuh1mAB7Osx7Pl0E2 != null ? androidx.compose.ui.text.Kuh1mAB7.qLLw0g(kuh1mAB7Osx7Pl0E2.jAM6dcNA()) : -1);
                return;
            }
            return;
        }
        if (cWlPQz9u != null && (!Intrinsics.areEqual(cWlPQz9u.oZ7qYn(), cWlPQz9u2.oZ7qYn()) || (androidx.compose.ui.text.Kuh1mAB7.dUI84(cWlPQz9u.dUI84(), cWlPQz9u2.dUI84()) && !Intrinsics.areEqual(cWlPQz9u.osx7Pl0E(), cWlPQz9u2.osx7Pl0E())))) {
            qLLw0g();
            return;
        }
        int size2 = this.zPJpxWz.size();
        for (int i11 = 0; i11 < size2; i11++) {
            Ctz0A ctz0A2 = (Ctz0A) ((WeakReference) this.zPJpxWz.get(i11)).get();
            if (ctz0A2 != null) {
                ctz0A2.oZ7qYn(this.oZ7qYn, this.aXYSYCVY);
            }
        }
    }

    public final void uYRSwDm(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA, androidx.compose.ui.text.QLaNltKD qLaNltKD, fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2) {
        this.uTIfLNK0.zDWsfFRp(cWlPQz9u, afGFIA, qLaNltKD, hicDZW, hicDZW2);
    }

    public final void zPJpxWz(fu36n3.HicDZW hicDZW) {
        Rect rect;
        this.q1ORKN = new Rect(MathKt.roundToInt(hicDZW.rjljd6i()), MathKt.roundToInt(hicDZW.q1ORKN()), MathKt.roundToInt(hicDZW.zPJpxWz()), MathKt.roundToInt(hicDZW.ivfTYNl()));
        if (!this.zPJpxWz.isEmpty() || (rect = this.q1ORKN) == null) {
            return;
        }
        this.eszJ2B0a.requestRectangleOnScreen(new Rect(rect));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m120invokeKlQnJC8(((androidx.compose.ui.text.input.NUIvmoc) obj).mTWLV());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
        public final void m120invokeKlQnJC8(int i10) {
        }
    }
}
