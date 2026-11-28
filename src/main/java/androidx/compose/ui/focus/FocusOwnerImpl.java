package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.Kuh1mAB7;
import androidx.compose.ui.node.VX4rr;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FocusOwnerImpl implements VI3TfJlk {
    public final Function1 aXYSYCVY;
    public final Bv3FS dUI84;
    public final Function0 eLbhX59K;
    public final Function2 eszJ2B0a;
    public final Function0 ivfTYNl;
    public final Function0 zDWsfFRp;
    public androidx.collection.ZKBAd zPJpxWz;
    public FocusTargetNode osx7Pl0E = new FocusTargetNode();
    public final AfGFIA oZ7qYn = new AfGFIA();
    public final androidx.compose.ui.JQAVH rjljd6i = AXWzg4r.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, N1vNRFSd.INSTANCE).ivfTYNl(new Kuh1mAB7() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        public boolean equals(Object other) {
            return other == this;
        }

        public int hashCode() {
            return this.zDWsfFRp.oyaOvpOs().hashCode();
        }

        @Override // androidx.compose.ui.node.Kuh1mAB7
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public FocusTargetNode getNode() {
            return this.zDWsfFRp.oyaOvpOs();
        }

        @Override // androidx.compose.ui.node.Kuh1mAB7
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public void qLLw0g(FocusTargetNode node) {
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m191invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m191invoke() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ Function1<FocusTargetNode, Boolean> $onFound;
        final /* synthetic */ FocusTargetNode $source;
        final /* synthetic */ FocusOwnerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(FocusTargetNode focusTargetNode, FocusOwnerImpl focusOwnerImpl, Function1<? super FocusTargetNode, Boolean> function1) {
            super(1);
            this.$source = focusTargetNode;
            this.this$0 = focusOwnerImpl;
            this.$onFound = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            boolean zBooleanValue;
            if (Intrinsics.areEqual(focusTargetNode, this.$source)) {
                zBooleanValue = false;
            } else {
                if (Intrinsics.areEqual(focusTargetNode, this.this$0.oyaOvpOs())) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                zBooleanValue = this.$onFound.invoke(focusTargetNode).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[androidx.compose.ui.focus.AAnYcst.values().length];
            try {
                iArr[androidx.compose.ui.focus.AAnYcst.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.focus.AAnYcst.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.ui.focus.AAnYcst.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[androidx.compose.ui.focus.AAnYcst.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((NUIvmoc) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(NUIvmoc nUIvmoc) {
            nUIvmoc.rtsRj(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function0 {
        public RFQ3AA8(Object obj) {
            super(0, obj, FocusOwnerImpl.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m192invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m192invoke() {
            ((FocusOwnerImpl) this.receiver).n84TFkA9();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        final /* synthetic */ int $focusDirection;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(int i10) {
            super(1);
            this.$focusDirection = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            Boolean boolQ1ORKN = RNKsLmd.q1ORKN(focusTargetNode, this.$focusDirection);
            return Boolean.valueOf(boolQ1ORKN != null ? boolQ1ORKN.booleanValue() : false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        final /* synthetic */ int $focusDirection;
        final /* synthetic */ Ref.ObjectRef<Boolean> $requestFocusSuccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Ref.ObjectRef<Boolean> objectRef, int i10) {
            super(1);
            this.$requestFocusSuccess = objectRef;
            this.$focusDirection = i10;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            this.$requestFocusSuccess.element = RNKsLmd.q1ORKN(focusTargetNode, this.$focusDirection);
            Boolean bool = this.$requestFocusSuccess.element;
            return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
        }
    }

    public FocusOwnerImpl(Function1 function1, Function2 function2, Function1 function3, Function0 function0, Function0 function4, Function0 function5) {
        this.eszJ2B0a = function2;
        this.aXYSYCVY = function3;
        this.eLbhX59K = function0;
        this.zDWsfFRp = function4;
        this.ivfTYNl = function5;
        this.dUI84 = new Bv3FS(function1, new RFQ3AA8(this));
    }

    @Override // androidx.compose.ui.focus.VI3TfJlk
    public AfGFIA aXYSYCVY() {
        return this.oZ7qYn;
    }

    public final androidx.compose.ui.JQAVH.RFQ3AA8 bsO5Vo(androidx.compose.ui.node.JQAVH jqavh) {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN) | Db8eU7XV.eszJ2B0a(8192);
        if (!jqavh.wtGiK9b().aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("visitLocalDescendants called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = jqavh.wtGiK9b();
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8 = null;
        if ((rfq3aa8WtGiK9b.zY0gbzI() & iEszJ2B0a) != 0) {
            for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = rfq3aa8WtGiK9b.fxjjp3L(); rfq3aa8Fxjjp3L != null; rfq3aa8Fxjjp3L = rfq3aa8Fxjjp3L.fxjjp3L()) {
                if ((rfq3aa8Fxjjp3L.lRish() & iEszJ2B0a) != 0) {
                    if ((Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN) & rfq3aa8Fxjjp3L.lRish()) != 0) {
                        return rfq3aa8;
                    }
                    rfq3aa8 = rfq3aa8Fxjjp3L;
                }
            }
        }
        return rfq3aa8;
    }

    public final boolean c1pvtY(KeyEvent keyEvent) {
        long jEszJ2B0a = ye1h9u.LNd998w.eszJ2B0a(keyEvent);
        int iAXYSYCVY = ye1h9u.LNd998w.aXYSYCVY(keyEvent);
        ye1h9u.RFQ3AA8.MY3jR mY3jR = ye1h9u.RFQ3AA8.eszJ2B0a;
        if (ye1h9u.RFQ3AA8.ivfTYNl(iAXYSYCVY, mY3jR.eszJ2B0a())) {
            androidx.collection.ZKBAd zKBAd = this.zPJpxWz;
            if (zKBAd == null) {
                zKBAd = new androidx.collection.ZKBAd(3);
                this.zPJpxWz = zKBAd;
            }
            zKBAd.q1ORKN(jEszJ2B0a);
        } else if (ye1h9u.RFQ3AA8.ivfTYNl(iAXYSYCVY, mY3jR.aXYSYCVY())) {
            androidx.collection.ZKBAd zKBAd2 = this.zPJpxWz;
            if (zKBAd2 == null || !zKBAd2.eszJ2B0a(jEszJ2B0a)) {
                return false;
            }
            androidx.collection.ZKBAd zKBAd3 = this.zPJpxWz;
            if (zKBAd3 != null) {
                zKBAd3.uTIfLNK0(jEszJ2B0a);
            }
        }
        return true;
    }

    @Override // androidx.compose.ui.focus.VI3TfJlk
    public boolean dUI84(boolean z10, boolean z11, boolean z12, int i10) {
        boolean zELbhX59K;
        AfGFIA afGFIAAXYSYCVY = aXYSYCVY();
        AAnYcst aAnYcst = AAnYcst.INSTANCE;
        try {
            if (afGFIAAXYSYCVY.eLbhX59K) {
                afGFIAAXYSYCVY.dUI84();
            }
            afGFIAAXYSYCVY.osx7Pl0E();
            if (aAnYcst != null) {
                afGFIAAXYSYCVY.aXYSYCVY.eLbhX59K(aAnYcst);
            }
            if (!z10) {
                int i11 = MY3jR.eszJ2B0a[RNKsLmd.osx7Pl0E(this.osx7Pl0E, i10).ordinal()];
                zELbhX59K = (i11 == 1 || i11 == 2 || i11 == 3) ? false : RNKsLmd.eLbhX59K(this.osx7Pl0E, z10, z11);
            }
            afGFIAAXYSYCVY.oZ7qYn();
            if (zELbhX59K && z12) {
                this.eLbhX59K.invoke();
            }
            return zELbhX59K;
        } catch (Throwable th2) {
            afGFIAAXYSYCVY.oZ7qYn();
            throw th2;
        }
    }

    @Override // androidx.compose.ui.focus.VI3TfJlk
    public Boolean eszJ2B0a(int i10, fu36n3.HicDZW hicDZW, Function1 function1) {
        FocusTargetNode focusTargetNodeAXYSYCVY = I1KGSb0S.aXYSYCVY(this.osx7Pl0E);
        if (focusTargetNodeAXYSYCVY != null) {
            LksRT6 lksRT6EszJ2B0a = I1KGSb0S.eszJ2B0a(focusTargetNodeAXYSYCVY, i10, (fxz8mb.AXWzg4r) this.ivfTYNl.invoke());
            LksRT6.MY3jR mY3jR = LksRT6.aXYSYCVY;
            if (Intrinsics.areEqual(lksRT6EszJ2B0a, mY3jR.eszJ2B0a())) {
                return null;
            }
            if (!Intrinsics.areEqual(lksRT6EszJ2B0a, mY3jR.aXYSYCVY())) {
                return Boolean.valueOf(lksRT6EszJ2B0a.eLbhX59K(function1));
            }
        } else {
            focusTargetNodeAXYSYCVY = null;
        }
        return I1KGSb0S.ivfTYNl(this.osx7Pl0E, i10, (fxz8mb.AXWzg4r) this.ivfTYNl.invoke(), hicDZW, new LNd998w(focusTargetNodeAXYSYCVY, this, function1));
    }

    @Override // androidx.compose.ui.focus.VI3TfJlk
    public androidx.compose.ui.JQAVH ivfTYNl() {
        return this.rjljd6i;
    }

    @Override // androidx.compose.ui.focus.VVpVRy
    public void jAM6dcNA(boolean z10) {
        dUI84(z10, true, true, androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.eLbhX59K());
    }

    @Override // androidx.compose.ui.focus.VI3TfJlk
    public void mTWLV() {
        AfGFIA afGFIAAXYSYCVY = aXYSYCVY();
        if (afGFIAAXYSYCVY.eLbhX59K) {
            RNKsLmd.eLbhX59K(this.osx7Pl0E, true, true);
            return;
        }
        try {
            afGFIAAXYSYCVY.osx7Pl0E();
            RNKsLmd.eLbhX59K(this.osx7Pl0E, true, true);
        } finally {
            afGFIAAXYSYCVY.oZ7qYn();
        }
    }

    public final void n84TFkA9() {
        if (this.osx7Pl0E.j7Fl83() == GMtmhHQ.Inactive) {
            this.eLbhX59K.invoke();
        }
    }

    @Override // androidx.compose.ui.focus.VI3TfJlk
    public void oZ7qYn(androidx.compose.ui.focus.W7Cnq5 w7Cnq5) {
        this.dUI84.ivfTYNl(w7Cnq5);
    }

    public final FocusTargetNode oyaOvpOs() {
        return this.osx7Pl0E;
    }

    @Override // androidx.compose.ui.focus.VI3TfJlk
    public ItX6BnZf q1ORKN() {
        return this.osx7Pl0E.j7Fl83();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x016a  */
    /* JADX WARN: Code duplicated, block: B:104:0x016f  */
    /* JADX WARN: Code duplicated, block: B:228:0x030d  */
    /* JADX WARN: Code duplicated, block: B:304:0x0166 A[EDGE_INSN: B:304:0x0166->B:101:0x0166 BREAK  A[LOOP:14: B:62:0x00ea->B:309:0x00ea, LOOP_LABEL: LOOP:14: B:62:0x00ea->B:309:0x00ea], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:61:0x00de  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fb A[ADDED_TO_REGION, LOOP:15: B:65:0x00fb->B:93:0x014d, LOOP_START, PHI: r10
  0x00fb: PHI (r10v9 androidx.compose.ui.JQAVH$RFQ3AA8) = (r10v4 androidx.compose.ui.JQAVH$RFQ3AA8), (r10v10 androidx.compose.ui.JQAVH$RFQ3AA8) binds: [B:64:0x00f9, B:93:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:68:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Code duplicated, block: B:73:0x010d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r11v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v64 */
    /* JADX WARN: Type inference failed for: r11v65 */
    /* JADX WARN: Type inference failed for: r11v66 */
    /* JADX WARN: Type inference failed for: r11v67 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r5v10, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r9v10 */
    @Override // androidx.compose.ui.focus.VI3TfJlk
    public boolean qLLw0g(KeyEvent keyEvent, Function0 function0) {
        FocusTargetNode focusTargetNode;
        int iEszJ2B0a;
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx;
        androidx.compose.ui.node.EY5bX eY5bXUTIfLNK0;
        ?? DUI84;
        ye1h9u.N1vNRFSd n1vNRFSd;
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b;
        VX4rr vX4rrE13FQ6;
        ?? aAnYcst;
        ?? DUI85;
        VX4rr vX4rrE13FQ7;
        VX4rr vX4rrE13FQ8;
        if (this.dUI84.aXYSYCVY()) {
            throw new IllegalStateException("Dispatching key event while focus system is invalidated.");
        }
        if (!c1pvtY(keyEvent)) {
            return false;
        }
        FocusTargetNode focusTargetNodeAXYSYCVY = I1KGSb0S.aXYSYCVY(this.osx7Pl0E);
        if (focusTargetNodeAXYSYCVY == null || (rfq3aa8WtGiK9b = bsO5Vo(focusTargetNodeAXYSYCVY)) == null) {
            if (focusTargetNodeAXYSYCVY != null) {
                int iEszJ2B0a2 = Db8eU7XV.eszJ2B0a(8192);
                if (!focusTargetNodeAXYSYCVY.wtGiK9b().aaT6EaG()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b2 = focusTargetNodeAXYSYCVY.wtGiK9b();
                androidx.compose.ui.node.EY5bX eY5bXUTIfLNK1 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNodeAXYSYCVY);
                loop10: while (true) {
                    if (eY5bXUTIfLNK1 == null) {
                        DUI85 = 0;
                        break;
                    }
                    if ((eY5bXUTIfLNK1.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a2) != 0) {
                        while (rfq3aa8WtGiK9b2 != null) {
                            if ((rfq3aa8WtGiK9b2.lRish() & iEszJ2B0a2) != 0) {
                                ?? aAnYcst2 = 0;
                                DUI85 = rfq3aa8WtGiK9b2;
                                while (DUI85 != 0) {
                                    if (DUI85 instanceof ye1h9u.N1vNRFSd) {
                                        break loop10;
                                    }
                                    if ((DUI85.lRish() & iEszJ2B0a2) != 0 && (DUI85 instanceof androidx.compose.ui.node.VVpVRy)) {
                                        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) DUI85).aJzbOa5L();
                                        int i10 = 0;
                                        DUI85 = DUI85;
                                        aAnYcst2 = aAnYcst2;
                                        while (rfq3aa8AJzbOa5L != null) {
                                            if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a2) != 0) {
                                                i10++;
                                                aAnYcst2 = aAnYcst2;
                                                if (i10 == 1) {
                                                    DUI85 = rfq3aa8AJzbOa5L;
                                                } else {
                                                    if (aAnYcst2 == 0) {
                                                        aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                    }
                                                    if (DUI85 != 0) {
                                                        aAnYcst2.eLbhX59K(DUI85);
                                                        DUI85 = 0;
                                                    }
                                                    aAnYcst2.eLbhX59K(rfq3aa8AJzbOa5L);
                                                }
                                            }
                                            rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                            DUI85 = DUI85;
                                            aAnYcst2 = aAnYcst2;
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    DUI85 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst2);
                                }
                            }
                            rfq3aa8WtGiK9b2 = rfq3aa8WtGiK9b2.rOicYIrx();
                        }
                    }
                    eY5bXUTIfLNK1 = eY5bXUTIfLNK1.rCZ0V();
                    rfq3aa8WtGiK9b2 = (eY5bXUTIfLNK1 == null || (vX4rrE13FQ7 = eY5bXUTIfLNK1.e13FQ6()) == null) ? null : vX4rrE13FQ7.mTWLV();
                }
                ye1h9u.N1vNRFSd n1vNRFSd2 = (ye1h9u.N1vNRFSd) DUI85;
                if (n1vNRFSd2 != null) {
                    rfq3aa8WtGiK9b = n1vNRFSd2.wtGiK9b();
                } else {
                    focusTargetNode = this.osx7Pl0E;
                    iEszJ2B0a = Db8eU7XV.eszJ2B0a(8192);
                    if (focusTargetNode.wtGiK9b().aaT6EaG()) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    rfq3aa8ROicYIrx = focusTargetNode.wtGiK9b().rOicYIrx();
                    eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNode);
                    loop14: while (true) {
                        if (eY5bXUTIfLNK0 != null) {
                            DUI84 = 0;
                            break;
                        }
                        if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                            while (rfq3aa8ROicYIrx != null) {
                                if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a) != 0) {
                                    aAnYcst = 0;
                                    DUI84 = rfq3aa8ROicYIrx;
                                    while (DUI84 != 0) {
                                        if (DUI84 instanceof ye1h9u.N1vNRFSd) {
                                            break loop14;
                                        }
                                        if ((DUI84.lRish() & iEszJ2B0a) == 0 && (DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L2 = ((androidx.compose.ui.node.VVpVRy) DUI84).aJzbOa5L();
                                            int i11 = 0;
                                            DUI84 = DUI84;
                                            aAnYcst = aAnYcst;
                                            while (rfq3aa8AJzbOa5L2 != null) {
                                                if ((rfq3aa8AJzbOa5L2.lRish() & iEszJ2B0a) != 0) {
                                                    i11++;
                                                    aAnYcst = aAnYcst;
                                                    if (i11 == 1) {
                                                        DUI84 = rfq3aa8AJzbOa5L2;
                                                    } else {
                                                        if (aAnYcst == 0) {
                                                            aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                        }
                                                        if (DUI84 != 0) {
                                                            aAnYcst.eLbhX59K(DUI84);
                                                            DUI84 = 0;
                                                        }
                                                        aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L2);
                                                    }
                                                }
                                                rfq3aa8AJzbOa5L2 = rfq3aa8AJzbOa5L2.fxjjp3L();
                                                DUI84 = DUI84;
                                                aAnYcst = aAnYcst;
                                            }
                                            if (i11 == 1) {
                                            }
                                        }
                                        DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                                    }
                                }
                                rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx();
                            }
                        }
                        eY5bXUTIfLNK0 = eY5bXUTIfLNK0.rCZ0V();
                        rfq3aa8ROicYIrx = (eY5bXUTIfLNK0 != null || (vX4rrE13FQ6 = eY5bXUTIfLNK0.e13FQ6()) == null) ? null : vX4rrE13FQ6.mTWLV();
                    }
                    n1vNRFSd = (ye1h9u.N1vNRFSd) DUI84;
                    if (n1vNRFSd != null) {
                        rfq3aa8WtGiK9b = n1vNRFSd.wtGiK9b();
                    } else {
                        rfq3aa8WtGiK9b = null;
                    }
                }
            } else {
                focusTargetNode = this.osx7Pl0E;
                iEszJ2B0a = Db8eU7XV.eszJ2B0a(8192);
                if (focusTargetNode.wtGiK9b().aaT6EaG()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                rfq3aa8ROicYIrx = focusTargetNode.wtGiK9b().rOicYIrx();
                eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNode);
                loop14: while (true) {
                    if (eY5bXUTIfLNK0 != null) {
                        DUI84 = 0;
                        break;
                    }
                    if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                        while (rfq3aa8ROicYIrx != null) {
                            if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a) != 0) {
                                aAnYcst = 0;
                                DUI84 = rfq3aa8ROicYIrx;
                                while (DUI84 != 0) {
                                    if (DUI84 instanceof ye1h9u.N1vNRFSd) {
                                        break loop14;
                                        break loop14;
                                    }
                                    if ((DUI84.lRish() & iEszJ2B0a) == 0) {
                                    }
                                    DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                                }
                            }
                            rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx();
                        }
                    }
                    eY5bXUTIfLNK0 = eY5bXUTIfLNK0.rCZ0V();
                    if (eY5bXUTIfLNK0 != null) {
                    }
                }
                n1vNRFSd = (ye1h9u.N1vNRFSd) DUI84;
                if (n1vNRFSd != null) {
                    rfq3aa8WtGiK9b = n1vNRFSd.wtGiK9b();
                } else {
                    rfq3aa8WtGiK9b = null;
                }
            }
        }
        if (rfq3aa8WtGiK9b != null) {
            int iEszJ2B0a3 = Db8eU7XV.eszJ2B0a(8192);
            if (!rfq3aa8WtGiK9b.wtGiK9b().aaT6EaG()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx2 = rfq3aa8WtGiK9b.wtGiK9b().rOicYIrx();
            androidx.compose.ui.node.EY5bX eY5bXUTIfLNK2 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(rfq3aa8WtGiK9b);
            ArrayList arrayList = null;
            while (eY5bXUTIfLNK2 != null) {
                if ((eY5bXUTIfLNK2.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a3) != 0) {
                    while (rfq3aa8ROicYIrx2 != null) {
                        if ((rfq3aa8ROicYIrx2.lRish() & iEszJ2B0a3) != 0) {
                            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = rfq3aa8ROicYIrx2;
                            androidx.compose.runtime.collection.AAnYcst aAnYcst3 = null;
                            while (rfq3aa8DUI84 != null) {
                                if (rfq3aa8DUI84 instanceof ye1h9u.N1vNRFSd) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(rfq3aa8DUI84);
                                } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a3) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                    int i12 = 0;
                                    for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L3 = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L3 != null; rfq3aa8AJzbOa5L3 = rfq3aa8AJzbOa5L3.fxjjp3L()) {
                                        if ((rfq3aa8AJzbOa5L3.lRish() & iEszJ2B0a3) != 0) {
                                            i12++;
                                            if (i12 == 1) {
                                                rfq3aa8DUI84 = rfq3aa8AJzbOa5L3;
                                            } else {
                                                if (aAnYcst3 == null) {
                                                    aAnYcst3 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                }
                                                if (rfq3aa8DUI84 != null) {
                                                    aAnYcst3.eLbhX59K(rfq3aa8DUI84);
                                                    rfq3aa8DUI84 = null;
                                                }
                                                aAnYcst3.eLbhX59K(rfq3aa8AJzbOa5L3);
                                            }
                                        }
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                rfq3aa8DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst3);
                            }
                        }
                        rfq3aa8ROicYIrx2 = rfq3aa8ROicYIrx2.rOicYIrx();
                    }
                }
                eY5bXUTIfLNK2 = eY5bXUTIfLNK2.rCZ0V();
                rfq3aa8ROicYIrx2 = (eY5bXUTIfLNK2 == null || (vX4rrE13FQ8 = eY5bXUTIfLNK2.e13FQ6()) == null) ? null : vX4rrE13FQ8.mTWLV();
            }
            if (arrayList != null) {
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i13 = size - 1;
                        if (((ye1h9u.N1vNRFSd) arrayList.get(size)).oFBLnx7(keyEvent)) {
                            return true;
                        }
                        if (i13 < 0) {
                            break;
                        }
                        size = i13;
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
            ?? WtGiK9b = rfq3aa8WtGiK9b.wtGiK9b();
            ?? aAnYcst4 = 0;
            while (WtGiK9b != 0) {
                if (WtGiK9b instanceof ye1h9u.N1vNRFSd) {
                    if (((ye1h9u.N1vNRFSd) WtGiK9b).oFBLnx7(keyEvent)) {
                        return true;
                    }
                } else if ((WtGiK9b.lRish() & iEszJ2B0a3) != 0 && (WtGiK9b instanceof androidx.compose.ui.node.VVpVRy)) {
                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L4 = ((androidx.compose.ui.node.VVpVRy) WtGiK9b).aJzbOa5L();
                    int i14 = 0;
                    WtGiK9b = WtGiK9b;
                    aAnYcst4 = aAnYcst4;
                    while (rfq3aa8AJzbOa5L4 != null) {
                        if ((rfq3aa8AJzbOa5L4.lRish() & iEszJ2B0a3) != 0) {
                            i14++;
                            aAnYcst4 = aAnYcst4;
                            if (i14 == 1) {
                                WtGiK9b = rfq3aa8AJzbOa5L4;
                            } else {
                                if (aAnYcst4 == 0) {
                                    aAnYcst4 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                }
                                if (WtGiK9b != 0) {
                                    aAnYcst4.eLbhX59K(WtGiK9b);
                                    WtGiK9b = 0;
                                }
                                aAnYcst4.eLbhX59K(rfq3aa8AJzbOa5L4);
                            }
                        }
                        rfq3aa8AJzbOa5L4 = rfq3aa8AJzbOa5L4.fxjjp3L();
                        WtGiK9b = WtGiK9b;
                        aAnYcst4 = aAnYcst4;
                    }
                    if (i14 == 1) {
                    }
                }
                WtGiK9b = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst4);
            }
            if (((Boolean) function0.invoke()).booleanValue()) {
                return true;
            }
            ?? WtGiK9b2 = rfq3aa8WtGiK9b.wtGiK9b();
            ?? aAnYcst5 = 0;
            while (WtGiK9b2 != 0) {
                if (WtGiK9b2 instanceof ye1h9u.N1vNRFSd) {
                    if (((ye1h9u.N1vNRFSd) WtGiK9b2).owktvLvb(keyEvent)) {
                        return true;
                    }
                } else if ((WtGiK9b2.lRish() & iEszJ2B0a3) != 0 && (WtGiK9b2 instanceof androidx.compose.ui.node.VVpVRy)) {
                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L5 = ((androidx.compose.ui.node.VVpVRy) WtGiK9b2).aJzbOa5L();
                    int i15 = 0;
                    WtGiK9b2 = WtGiK9b2;
                    aAnYcst5 = aAnYcst5;
                    while (rfq3aa8AJzbOa5L5 != null) {
                        if ((rfq3aa8AJzbOa5L5.lRish() & iEszJ2B0a3) != 0) {
                            i15++;
                            aAnYcst5 = aAnYcst5;
                            if (i15 == 1) {
                                WtGiK9b2 = rfq3aa8AJzbOa5L5;
                            } else {
                                if (aAnYcst5 == 0) {
                                    aAnYcst5 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                }
                                if (WtGiK9b2 != 0) {
                                    aAnYcst5.eLbhX59K(WtGiK9b2);
                                    WtGiK9b2 = 0;
                                }
                                aAnYcst5.eLbhX59K(rfq3aa8AJzbOa5L5);
                            }
                        }
                        rfq3aa8AJzbOa5L5 = rfq3aa8AJzbOa5L5.fxjjp3L();
                        WtGiK9b2 = WtGiK9b2;
                        aAnYcst5 = aAnYcst5;
                    }
                    if (i15 == 1) {
                    }
                }
                WtGiK9b2 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst5);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i16 = 0; i16 < size2; i16++) {
                    if (((ye1h9u.N1vNRFSd) arrayList.get(i16)).owktvLvb(keyEvent)) {
                        return true;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
            }
            Unit unit3 = Unit.INSTANCE;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // androidx.compose.ui.focus.VI3TfJlk
    public boolean rJCQt16(cx9d3.RFQ3AA8 rfq3aa8) {
        cx9d3.MY3jR mY3jR;
        int size;
        VX4rr vX4rrE13FQ6;
        ?? DUI84;
        VX4rr vX4rrE13FQ7;
        if (this.dUI84.aXYSYCVY()) {
            throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.");
        }
        FocusTargetNode focusTargetNodeAXYSYCVY = I1KGSb0S.aXYSYCVY(this.osx7Pl0E);
        if (focusTargetNodeAXYSYCVY != null) {
            int iEszJ2B0a = Db8eU7XV.eszJ2B0a(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
            if (!focusTargetNodeAXYSYCVY.wtGiK9b().aaT6EaG()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = focusTargetNodeAXYSYCVY.wtGiK9b();
            androidx.compose.ui.node.EY5bX eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNodeAXYSYCVY);
            loop0: while (true) {
                if (eY5bXUTIfLNK0 == null) {
                    DUI84 = 0;
                    break;
                }
                if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                    while (rfq3aa8WtGiK9b != null) {
                        if ((rfq3aa8WtGiK9b.lRish() & iEszJ2B0a) != 0) {
                            ?? aAnYcst = 0;
                            DUI84 = rfq3aa8WtGiK9b;
                            while (DUI84 != 0) {
                                if (DUI84 instanceof cx9d3.MY3jR) {
                                    break loop0;
                                }
                                if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) DUI84).aJzbOa5L();
                                    int i10 = 0;
                                    DUI84 = DUI84;
                                    aAnYcst = aAnYcst;
                                    while (rfq3aa8AJzbOa5L != null) {
                                        if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                            i10++;
                                            aAnYcst = aAnYcst;
                                            if (i10 == 1) {
                                                DUI84 = rfq3aa8AJzbOa5L;
                                            } else {
                                                if (aAnYcst == 0) {
                                                    aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                }
                                                if (DUI84 != 0) {
                                                    aAnYcst.eLbhX59K(DUI84);
                                                    DUI84 = 0;
                                                }
                                                aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                            }
                                        }
                                        rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                        DUI84 = DUI84;
                                        aAnYcst = aAnYcst;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                            }
                        }
                        rfq3aa8WtGiK9b = rfq3aa8WtGiK9b.rOicYIrx();
                    }
                }
                eY5bXUTIfLNK0 = eY5bXUTIfLNK0.rCZ0V();
                rfq3aa8WtGiK9b = (eY5bXUTIfLNK0 == null || (vX4rrE13FQ7 = eY5bXUTIfLNK0.e13FQ6()) == null) ? null : vX4rrE13FQ7.mTWLV();
            }
            mY3jR = (cx9d3.MY3jR) DUI84;
        } else {
            mY3jR = null;
        }
        if (mY3jR != null) {
            int iEszJ2B0a2 = Db8eU7XV.eszJ2B0a(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
            if (!mY3jR.wtGiK9b().aaT6EaG()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = mY3jR.wtGiK9b().rOicYIrx();
            androidx.compose.ui.node.EY5bX eY5bXUTIfLNK1 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(mY3jR);
            ArrayList arrayList = null;
            while (eY5bXUTIfLNK1 != null) {
                if ((eY5bXUTIfLNK1.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a2) != 0) {
                    while (rfq3aa8ROicYIrx != null) {
                        if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a2) != 0) {
                            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = rfq3aa8ROicYIrx;
                            androidx.compose.runtime.collection.AAnYcst aAnYcst2 = null;
                            while (rfq3aa8DUI84 != null) {
                                if (rfq3aa8DUI84 instanceof cx9d3.MY3jR) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(rfq3aa8DUI84);
                                } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a2) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                    int i11 = 0;
                                    for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L2 = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L2 != null; rfq3aa8AJzbOa5L2 = rfq3aa8AJzbOa5L2.fxjjp3L()) {
                                        if ((rfq3aa8AJzbOa5L2.lRish() & iEszJ2B0a2) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                rfq3aa8DUI84 = rfq3aa8AJzbOa5L2;
                                            } else {
                                                if (aAnYcst2 == null) {
                                                    aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                }
                                                if (rfq3aa8DUI84 != null) {
                                                    aAnYcst2.eLbhX59K(rfq3aa8DUI84);
                                                    rfq3aa8DUI84 = null;
                                                }
                                                aAnYcst2.eLbhX59K(rfq3aa8AJzbOa5L2);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                rfq3aa8DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst2);
                            }
                        }
                        rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx();
                    }
                }
                eY5bXUTIfLNK1 = eY5bXUTIfLNK1.rCZ0V();
                rfq3aa8ROicYIrx = (eY5bXUTIfLNK1 == null || (vX4rrE13FQ6 = eY5bXUTIfLNK1.e13FQ6()) == null) ? null : vX4rrE13FQ6.mTWLV();
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i12 = size - 1;
                    if (((cx9d3.MY3jR) arrayList.get(size)).gOqrBax(rfq3aa8)) {
                        return true;
                    }
                    if (i12 < 0) {
                        break;
                    }
                    size = i12;
                }
            }
            ?? WtGiK9b = mY3jR.wtGiK9b();
            ?? aAnYcst3 = 0;
            while (WtGiK9b != 0) {
                if (WtGiK9b instanceof cx9d3.MY3jR) {
                    if (((cx9d3.MY3jR) WtGiK9b).gOqrBax(rfq3aa8)) {
                        return true;
                    }
                } else if ((WtGiK9b.lRish() & iEszJ2B0a2) != 0 && (WtGiK9b instanceof androidx.compose.ui.node.VVpVRy)) {
                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L3 = ((androidx.compose.ui.node.VVpVRy) WtGiK9b).aJzbOa5L();
                    int i13 = 0;
                    WtGiK9b = WtGiK9b;
                    aAnYcst3 = aAnYcst3;
                    while (rfq3aa8AJzbOa5L3 != null) {
                        if ((rfq3aa8AJzbOa5L3.lRish() & iEszJ2B0a2) != 0) {
                            i13++;
                            aAnYcst3 = aAnYcst3;
                            if (i13 == 1) {
                                WtGiK9b = rfq3aa8AJzbOa5L3;
                            } else {
                                if (aAnYcst3 == 0) {
                                    aAnYcst3 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                }
                                if (WtGiK9b != 0) {
                                    aAnYcst3.eLbhX59K(WtGiK9b);
                                    WtGiK9b = 0;
                                }
                                aAnYcst3.eLbhX59K(rfq3aa8AJzbOa5L3);
                            }
                        }
                        rfq3aa8AJzbOa5L3 = rfq3aa8AJzbOa5L3.fxjjp3L();
                        WtGiK9b = WtGiK9b;
                        aAnYcst3 = aAnYcst3;
                    }
                    if (i13 == 1) {
                    }
                }
                WtGiK9b = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst3);
            }
            ?? WtGiK9b2 = mY3jR.wtGiK9b();
            ?? aAnYcst4 = 0;
            while (WtGiK9b2 != 0) {
                if (WtGiK9b2 instanceof cx9d3.MY3jR) {
                    if (((cx9d3.MY3jR) WtGiK9b2).wZvYQ(rfq3aa8)) {
                        return true;
                    }
                } else if ((WtGiK9b2.lRish() & iEszJ2B0a2) != 0 && (WtGiK9b2 instanceof androidx.compose.ui.node.VVpVRy)) {
                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L4 = ((androidx.compose.ui.node.VVpVRy) WtGiK9b2).aJzbOa5L();
                    int i14 = 0;
                    WtGiK9b2 = WtGiK9b2;
                    aAnYcst4 = aAnYcst4;
                    while (rfq3aa8AJzbOa5L4 != null) {
                        if ((rfq3aa8AJzbOa5L4.lRish() & iEszJ2B0a2) != 0) {
                            i14++;
                            aAnYcst4 = aAnYcst4;
                            if (i14 == 1) {
                                WtGiK9b2 = rfq3aa8AJzbOa5L4;
                            } else {
                                if (aAnYcst4 == 0) {
                                    aAnYcst4 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                }
                                if (WtGiK9b2 != 0) {
                                    aAnYcst4.eLbhX59K(WtGiK9b2);
                                    WtGiK9b2 = 0;
                                }
                                aAnYcst4.eLbhX59K(rfq3aa8AJzbOa5L4);
                            }
                        }
                        rfq3aa8AJzbOa5L4 = rfq3aa8AJzbOa5L4.fxjjp3L();
                        WtGiK9b2 = WtGiK9b2;
                        aAnYcst4 = aAnYcst4;
                    }
                    if (i14 == 1) {
                    }
                }
                WtGiK9b2 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    if (((cx9d3.MY3jR) arrayList.get(i15)).wZvYQ(rfq3aa8)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Boolean] */
    @Override // androidx.compose.ui.focus.VVpVRy
    public boolean rjljd6i(int i10) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = Boolean.FALSE;
        Boolean boolEszJ2B0a = eszJ2B0a(i10, (fu36n3.HicDZW) this.zDWsfFRp.invoke(), new XbU7b(objectRef, i10));
        if (boolEszJ2B0a == null || objectRef.element == 0) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolEszJ2B0a, bool) && Intrinsics.areEqual(objectRef.element, bool)) {
            return true;
        }
        if (Gyx10a.eszJ2B0a(i10)) {
            return dUI84(false, true, false, i10) && sMxPLer(i10, null);
        }
        return ((Boolean) this.aXYSYCVY.invoke(androidx.compose.ui.focus.N1vNRFSd.rjljd6i(i10))).booleanValue();
    }

    public boolean sMxPLer(int i10, fu36n3.HicDZW hicDZW) {
        Boolean boolEszJ2B0a = eszJ2B0a(i10, hicDZW, new W7Cnq5(i10));
        if (boolEszJ2B0a != null) {
            return boolEszJ2B0a.booleanValue();
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.VI3TfJlk
    public void uTIfLNK0(JmXmcSi jmXmcSi) {
        this.dUI84.osx7Pl0E(jmXmcSi);
    }

    @Override // androidx.compose.ui.focus.VI3TfJlk
    public fu36n3.HicDZW uYRSwDm() {
        FocusTargetNode focusTargetNodeAXYSYCVY = I1KGSb0S.aXYSYCVY(this.osx7Pl0E);
        if (focusTargetNodeAXYSYCVY != null) {
            return I1KGSb0S.zDWsfFRp(focusTargetNodeAXYSYCVY);
        }
        return null;
    }

    @Override // androidx.compose.ui.focus.VI3TfJlk
    public boolean yxejkub(androidx.compose.ui.focus.N1vNRFSd n1vNRFSd, fu36n3.HicDZW hicDZW) {
        return ((Boolean) this.eszJ2B0a.invoke(n1vNRFSd, hicDZW)).booleanValue();
    }

    @Override // androidx.compose.ui.focus.VI3TfJlk
    public boolean zDWsfFRp(KeyEvent keyEvent) {
        VX4rr vX4rrE13FQ6;
        if (this.dUI84.aXYSYCVY()) {
            throw new IllegalStateException("Dispatching intercepted soft keyboard event while focus system is invalidated.");
        }
        FocusTargetNode focusTargetNodeAXYSYCVY = I1KGSb0S.aXYSYCVY(this.osx7Pl0E);
        if (focusTargetNodeAXYSYCVY != null) {
            int iEszJ2B0a = Db8eU7XV.eszJ2B0a(131072);
            if (!focusTargetNodeAXYSYCVY.wtGiK9b().aaT6EaG()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = focusTargetNodeAXYSYCVY.wtGiK9b();
            androidx.compose.ui.node.EY5bX eY5bXUTIfLNK0 = androidx.compose.ui.node.Lx1jI.uTIfLNK0(focusTargetNodeAXYSYCVY);
            while (eY5bXUTIfLNK0 != null) {
                if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                    while (rfq3aa8WtGiK9b != null) {
                        if ((rfq3aa8WtGiK9b.lRish() & iEszJ2B0a) != 0) {
                            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = rfq3aa8WtGiK9b;
                            androidx.compose.runtime.collection.AAnYcst aAnYcst = null;
                            while (rfq3aa8DUI84 != null) {
                                if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                    int i10 = 0;
                                    for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                        if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                rfq3aa8DUI84 = rfq3aa8AJzbOa5L;
                                            } else {
                                                if (aAnYcst == null) {
                                                    aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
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
                                rfq3aa8DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                            }
                        }
                        rfq3aa8WtGiK9b = rfq3aa8WtGiK9b.rOicYIrx();
                    }
                }
                eY5bXUTIfLNK0 = eY5bXUTIfLNK0.rCZ0V();
                rfq3aa8WtGiK9b = (eY5bXUTIfLNK0 == null || (vX4rrE13FQ6 = eY5bXUTIfLNK0.e13FQ6()) == null) ? null : vX4rrE13FQ6.mTWLV();
            }
            android.support.v4.media.MY3jR.eszJ2B0a(null);
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.VI3TfJlk
    public void zPJpxWz(FocusTargetNode focusTargetNode) {
        this.dUI84.dUI84(focusTargetNode);
    }
}
