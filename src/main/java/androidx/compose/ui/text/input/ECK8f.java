package androidx.compose.ui.text.input;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ECK8f implements QChIE25g {
    public final JmXmcSi aXYSYCVY;
    public CWlPQz9u dUI84;
    public final Executor eLbhX59K;
    public final View eszJ2B0a;
    public Function1 ivfTYNl;
    public O5Z56VT6 oZ7qYn;
    public Function1 osx7Pl0E;
    public final androidx.compose.ui.text.input.N1vNRFSd q1ORKN;
    public Rect qLLw0g;
    public List rjljd6i;
    public final androidx.compose.runtime.collection.AAnYcst uTIfLNK0;
    public Runnable uYRSwDm;
    public boolean zDWsfFRp;
    public final Lazy zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.values().length];
            try {
                iArr[MY3jR.StartInput.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MY3jR.StopInput.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MY3jR.ShowKeyboard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MY3jR.HideKeyboard.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements AXWzg4r {
        public LNd998w() {
        }

        @Override // androidx.compose.ui.text.input.AXWzg4r
        public void aXYSYCVY(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
            ECK8f.this.q1ORKN.aXYSYCVY(z10, z11, z12, z13, z14, z15);
        }

        @Override // androidx.compose.ui.text.input.AXWzg4r
        public void eLbhX59K(int i10) {
            ECK8f.this.osx7Pl0E.invoke(NUIvmoc.zPJpxWz(i10));
        }

        @Override // androidx.compose.ui.text.input.AXWzg4r
        public void eszJ2B0a(KeyEvent keyEvent) {
            ECK8f.this.mTWLV().sendKeyEvent(keyEvent);
        }

        @Override // androidx.compose.ui.text.input.AXWzg4r
        public void ivfTYNl(UvR31Td uvR31Td) {
            int size = ECK8f.this.rjljd6i.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (Intrinsics.areEqual(((WeakReference) ECK8f.this.rjljd6i.get(i10)).get(), uvR31Td)) {
                    ECK8f.this.rjljd6i.remove(i10);
                    return;
                }
            }
        }

        @Override // androidx.compose.ui.text.input.AXWzg4r
        public void zDWsfFRp(List list) {
            ECK8f.this.ivfTYNl.invoke(list);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        StartInput,
        StopInput,
        ShowKeyboard,
        HideKeyboard
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List<? extends HicDZW>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends HicDZW> list) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final BaseInputConnection invoke() {
            return new BaseInputConnection(ECK8f.this.rJCQt16(), false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        public static final W7Cnq5 INSTANCE = new W7Cnq5();

        public W7Cnq5() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List<? extends HicDZW>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends HicDZW> list) {
        }
    }

    public ECK8f(View view, androidx.compose.ui.input.pointer.QLaNltKD qLaNltKD, JmXmcSi jmXmcSi, Executor executor) {
        this.eszJ2B0a = view;
        this.aXYSYCVY = jmXmcSi;
        this.eLbhX59K = executor;
        this.ivfTYNl = N1vNRFSd.INSTANCE;
        this.osx7Pl0E = XbU7b.INSTANCE;
        this.dUI84 = new CWlPQz9u("", androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a(), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null);
        this.oZ7qYn = O5Z56VT6.dUI84.eszJ2B0a();
        this.rjljd6i = new ArrayList();
        this.zPJpxWz = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new RFQ3AA8());
        this.q1ORKN = new androidx.compose.ui.text.input.N1vNRFSd(qLaNltKD, jmXmcSi);
        this.uTIfLNK0 = new androidx.compose.runtime.collection.AAnYcst(new MY3jR[16], 0);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Boolean] */
    public static final void oyaOvpOs(MY3jR mY3jR, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
        int i10 = AAnYcst.eszJ2B0a[mY3jR.ordinal()];
        if (i10 == 1) {
            ?? r10 = Boolean.TRUE;
            objectRef.element = r10;
            objectRef2.element = r10;
        } else if (i10 == 2) {
            ?? r11 = Boolean.FALSE;
            objectRef.element = r11;
            objectRef2.element = r11;
        } else if ((i10 == 3 || i10 == 4) && !Intrinsics.areEqual(objectRef.element, Boolean.FALSE)) {
            objectRef2.element = Boolean.valueOf(mY3jR == MY3jR.ShowKeyboard);
        }
    }

    public static final void sMxPLer(ECK8f eCK8f) {
        eCK8f.uYRSwDm = null;
        eCK8f.rtsRj();
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void aXYSYCVY(CWlPQz9u cWlPQz9u, CWlPQz9u cWlPQz9u2) {
        boolean z10 = (androidx.compose.ui.text.Kuh1mAB7.dUI84(this.dUI84.dUI84(), cWlPQz9u2.dUI84()) && Intrinsics.areEqual(this.dUI84.osx7Pl0E(), cWlPQz9u2.osx7Pl0E())) ? false : true;
        this.dUI84 = cWlPQz9u2;
        int size = this.rjljd6i.size();
        for (int i10 = 0; i10 < size; i10++) {
            UvR31Td uvR31Td = (UvR31Td) ((WeakReference) this.rjljd6i.get(i10)).get();
            if (uvR31Td != null) {
                uvR31Td.osx7Pl0E(cWlPQz9u2);
            }
        }
        this.q1ORKN.eszJ2B0a();
        if (Intrinsics.areEqual(cWlPQz9u, cWlPQz9u2)) {
            if (z10) {
                JmXmcSi jmXmcSi = this.aXYSYCVY;
                int iQ1ORKN = androidx.compose.ui.text.Kuh1mAB7.q1ORKN(cWlPQz9u2.dUI84());
                int iQLLw0g = androidx.compose.ui.text.Kuh1mAB7.qLLw0g(cWlPQz9u2.dUI84());
                androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7Osx7Pl0E = this.dUI84.osx7Pl0E();
                int iQ1ORKN2 = kuh1mAB7Osx7Pl0E != null ? androidx.compose.ui.text.Kuh1mAB7.q1ORKN(kuh1mAB7Osx7Pl0E.jAM6dcNA()) : -1;
                androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7Osx7Pl0E2 = this.dUI84.osx7Pl0E();
                jmXmcSi.eszJ2B0a(iQ1ORKN, iQLLw0g, iQ1ORKN2, kuh1mAB7Osx7Pl0E2 != null ? androidx.compose.ui.text.Kuh1mAB7.qLLw0g(kuh1mAB7Osx7Pl0E2.jAM6dcNA()) : -1);
                return;
            }
            return;
        }
        if (cWlPQz9u != null && (!Intrinsics.areEqual(cWlPQz9u.oZ7qYn(), cWlPQz9u2.oZ7qYn()) || (androidx.compose.ui.text.Kuh1mAB7.dUI84(cWlPQz9u.dUI84(), cWlPQz9u2.dUI84()) && !Intrinsics.areEqual(cWlPQz9u.osx7Pl0E(), cWlPQz9u2.osx7Pl0E())))) {
            n84TFkA9();
            return;
        }
        int size2 = this.rjljd6i.size();
        for (int i11 = 0; i11 < size2; i11++) {
            UvR31Td uvR31Td2 = (UvR31Td) ((WeakReference) this.rjljd6i.get(i11)).get();
            if (uvR31Td2 != null) {
                uvR31Td2.dUI84(this.dUI84, this.aXYSYCVY);
            }
        }
    }

    public final void bsO5Vo(MY3jR mY3jR) {
        this.uTIfLNK0.eLbhX59K(mY3jR);
        if (this.uYRSwDm == null) {
            Runnable runnable = new Runnable() { // from class: androidx.compose.ui.text.input.Kuh1mAB7
                @Override // java.lang.Runnable
                public final void run() {
                    ECK8f.sMxPLer(this.njNibPNp);
                }
            };
            this.eLbhX59K.execute(runnable);
            this.uYRSwDm = runnable;
        }
    }

    public final void c1pvtY(boolean z10) {
        if (z10) {
            this.aXYSYCVY.osx7Pl0E();
        } else {
            this.aXYSYCVY.ivfTYNl();
        }
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void dUI84(fu36n3.HicDZW hicDZW) {
        Rect rect;
        this.qLLw0g = new Rect(MathKt.roundToInt(hicDZW.rjljd6i()), MathKt.roundToInt(hicDZW.q1ORKN()), MathKt.roundToInt(hicDZW.zPJpxWz()), MathKt.roundToInt(hicDZW.ivfTYNl()));
        if (!this.rjljd6i.isEmpty() || (rect = this.qLLw0g) == null) {
            return;
        }
        this.eszJ2B0a.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void eLbhX59K() {
        bsO5Vo(MY3jR.StartInput);
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void eszJ2B0a() {
        this.zDWsfFRp = false;
        this.ivfTYNl = W7Cnq5.INSTANCE;
        this.osx7Pl0E = GU39Hcg.INSTANCE;
        this.qLLw0g = null;
        bsO5Vo(MY3jR.StopInput);
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void ivfTYNl(CWlPQz9u cWlPQz9u, AfGFIA afGFIA, androidx.compose.ui.text.QLaNltKD qLaNltKD, Function1 function1, fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2) {
        this.q1ORKN.zDWsfFRp(cWlPQz9u, afGFIA, qLaNltKD, function1, hicDZW, hicDZW2);
    }

    public final boolean jAM6dcNA() {
        return this.zDWsfFRp;
    }

    public final BaseInputConnection mTWLV() {
        return (BaseInputConnection) this.zPJpxWz.getValue();
    }

    public final void n84TFkA9() {
        this.aXYSYCVY.aXYSYCVY();
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void oZ7qYn(CWlPQz9u cWlPQz9u, O5Z56VT6 o5z56vt6, Function1 function1, Function1 function2) {
        this.zDWsfFRp = true;
        this.dUI84 = cWlPQz9u;
        this.oZ7qYn = o5z56vt6;
        this.ivfTYNl = function1;
        this.osx7Pl0E = function2;
        bsO5Vo(MY3jR.StartInput);
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void osx7Pl0E() {
        bsO5Vo(MY3jR.ShowKeyboard);
    }

    public final View rJCQt16() {
        return this.eszJ2B0a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void rtsRj() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.uTIfLNK0;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            int i10 = 0;
            do {
                oyaOvpOs((MY3jR) objArrOyaOvpOs[i10], objectRef, objectRef2);
                i10++;
            } while (i10 < iBsO5Vo);
        }
        this.uTIfLNK0.q1ORKN();
        if (Intrinsics.areEqual(objectRef.element, Boolean.TRUE)) {
            n84TFkA9();
        }
        Boolean bool = (Boolean) objectRef2.element;
        if (bool != null) {
            c1pvtY(bool.booleanValue());
        }
        if (Intrinsics.areEqual(objectRef.element, Boolean.FALSE)) {
            n84TFkA9();
        }
    }

    public final InputConnection yxejkub(EditorInfo editorInfo) {
        if (!this.zDWsfFRp) {
            return null;
        }
        AL02fFI.oZ7qYn(editorInfo, this.oZ7qYn, this.dUI84);
        AL02fFI.rjljd6i(editorInfo);
        UvR31Td uvR31Td = new UvR31Td(this.dUI84, new LNd998w(), this.oZ7qYn.aXYSYCVY());
        this.rjljd6i.add(new WeakReference(uvR31Td));
        return uvR31Td;
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public void zDWsfFRp() {
        bsO5Vo(MY3jR.HideKeyboard);
    }

    public /* synthetic */ ECK8f(View view, androidx.compose.ui.input.pointer.QLaNltKD qLaNltKD, JmXmcSi jmXmcSi, Executor executor, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, qLaNltKD, jmXmcSi, (i10 & 8) != 0 ? AL02fFI.zDWsfFRp(Choreographer.getInstance()) : executor);
    }

    public ECK8f(View view, androidx.compose.ui.input.pointer.QLaNltKD qLaNltKD) {
        this(view, qLaNltKD, new Jg4Z0Io9(view), null, 8, null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function1 {
        public static final GU39Hcg INSTANCE = new GU39Hcg();

        public GU39Hcg() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m254invokeKlQnJC8(((NUIvmoc) obj).mTWLV());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
        public final void m254invokeKlQnJC8(int i10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        public static final XbU7b INSTANCE = new XbU7b();

        public XbU7b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m255invokeKlQnJC8(((NUIvmoc) obj).mTWLV());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
        public final void m255invokeKlQnJC8(int i10) {
        }
    }
}
