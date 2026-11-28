package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.ANa7XE;
import androidx.compose.ui.node.CpUzy;
import androidx.compose.ui.node.IvVqPzQ;
import androidx.compose.ui.node.Wg91SLQ;
import androidx.compose.ui.platform.CuakH3s9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi extends androidx.compose.ui.JQAVH.RFQ3AA8 implements CpUzy, Wg91SLQ, androidx.compose.ui.node.GU39Hcg {
    public Jg4Z0Io9 cOkM2;
    public boolean sRtu3PUY;
    public final String xnFvJEz = "androidx.compose.ui.input.pointer.PointerHoverIcon";
    public boolean ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Ref.BooleanRef $hasIconRightsOverDescendants;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Ref.BooleanRef booleanRef) {
            super(1);
            this.$hasIconRightsOverDescendants = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public final ANa7XE invoke(JmXmcSi jmXmcSi) {
            if (!jmXmcSi.ytgMq) {
                return ANa7XE.ContinueTraversal;
            }
            this.$hasIconRightsOverDescendants.element = false;
            return ANa7XE.CancelTraversal;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ Ref.ObjectRef<JmXmcSi> $pointerHoverIconModifierNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Ref.ObjectRef<JmXmcSi> objectRef) {
            super(1);
            this.$pointerHoverIconModifierNode = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(JmXmcSi jmXmcSi) {
            if (jmXmcSi.ywA25jds() && jmXmcSi.ytgMq) {
                this.$pointerHoverIconModifierNode.element = jmXmcSi;
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Ref.ObjectRef<JmXmcSi> $pointerHoverIconModifierNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Ref.ObjectRef<JmXmcSi> objectRef) {
            super(1);
            this.$pointerHoverIconModifierNode = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(JmXmcSi jmXmcSi) {
            if (this.$pointerHoverIconModifierNode.element == null && jmXmcSi.ytgMq) {
                this.$pointerHoverIconModifierNode.element = jmXmcSi;
            } else if (this.$pointerHoverIconModifierNode.element != null && jmXmcSi.ywA25jds() && jmXmcSi.ytgMq) {
                this.$pointerHoverIconModifierNode.element = jmXmcSi;
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ Ref.ObjectRef<JmXmcSi> $descendantNodeWithCursorInBounds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Ref.ObjectRef<JmXmcSi> objectRef) {
            super(1);
            this.$descendantNodeWithCursorInBounds = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final ANa7XE invoke(JmXmcSi jmXmcSi) {
            ANa7XE aNa7XE = ANa7XE.ContinueTraversal;
            if (jmXmcSi.ytgMq) {
                this.$descendantNodeWithCursorInBounds.element = jmXmcSi;
                if (jmXmcSi.ywA25jds()) {
                    return ANa7XE.SkipSubtreeAndContinueTraversal;
                }
            }
            return aNa7XE;
        }
    }

    public JmXmcSi(Jg4Z0Io9 jg4Z0Io9, boolean z10) {
        this.cOkM2 = jg4Z0Io9;
        this.sRtu3PUY = z10;
    }

    private final H8UuVVi rFPiQv6() {
        return (H8UuVVi) androidx.compose.ui.node.HicDZW.eszJ2B0a(this, CuakH3s9.uTIfLNK0());
    }

    public final void aJzbOa5L() {
        H8UuVVi h8UuVViRFPiQv6 = rFPiQv6();
        if (h8UuVViRFPiQv6 != null) {
            h8UuVViRFPiQv6.eszJ2B0a(null);
        }
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void ax4dV() {
        xh7Miikf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JmXmcSi j7Fl83() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IvVqPzQ.zDWsfFRp(this, new LNd998w(objectRef));
        return (JmXmcSi) objectRef.element;
    }

    public final void jG8vLKI(Jg4Z0Io9 jg4Z0Io9) {
        if (Intrinsics.areEqual(this.cOkM2, jg4Z0Io9)) {
            return;
        }
        this.cOkM2 = jg4Z0Io9;
        if (this.ytgMq) {
            mtvoSHYx();
        }
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void k85yoboL(U080F u080f, Gyx10a gyx10a, long j10) {
        if (gyx10a == Gyx10a.Main) {
            int iOsx7Pl0E = u080f.osx7Pl0E();
            O5Z56VT6.MY3jR mY3jR = O5Z56VT6.eszJ2B0a;
            if (O5Z56VT6.rjljd6i(iOsx7Pl0E, mY3jR.eszJ2B0a())) {
                nuVNgEgU();
            } else if (O5Z56VT6.rjljd6i(u080f.osx7Pl0E(), mY3jR.aXYSYCVY())) {
                xh7Miikf();
            }
        }
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        xh7Miikf();
        super.lJEvO();
    }

    @Override // androidx.compose.ui.node.CpUzy
    /* JADX INFO: renamed from: lfkSI, reason: merged with bridge method [inline-methods] */
    public String xAepMXB() {
        return this.xnFvJEz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void mpAwBV() {
        Unit unit;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IvVqPzQ.zDWsfFRp(this, new MY3jR(objectRef));
        JmXmcSi jmXmcSi = (JmXmcSi) objectRef.element;
        if (jmXmcSi != null) {
            jmXmcSi.ygu2r();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            aJzbOa5L();
        }
    }

    public final void mtvoSHYx() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (!this.sRtu3PUY) {
            IvVqPzQ.osx7Pl0E(this, new AAnYcst(booleanRef));
        }
        if (booleanRef.element) {
            ygu2r();
        }
    }

    public final void nuVNgEgU() {
        this.ytgMq = true;
        mtvoSHYx();
    }

    public final void xh7Miikf() {
        if (this.ytgMq) {
            this.ytgMq = false;
            if (aaT6EaG()) {
                mpAwBV();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JmXmcSi xtQACAHT() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IvVqPzQ.osx7Pl0E(this, new RFQ3AA8(objectRef));
        return (JmXmcSi) objectRef.element;
    }

    public final void yFlnvGrD(boolean z10) {
        if (this.sRtu3PUY != z10) {
            this.sRtu3PUY = z10;
            if (z10) {
                if (this.ytgMq) {
                    ygu2r();
                }
            } else if (this.ytgMq) {
                ytuWpJ();
            }
        }
    }

    public final void ygu2r() {
        Jg4Z0Io9 jg4Z0Io9;
        JmXmcSi jmXmcSiJ7Fl83 = j7Fl83();
        if (jmXmcSiJ7Fl83 == null || (jg4Z0Io9 = jmXmcSiJ7Fl83.cOkM2) == null) {
            jg4Z0Io9 = this.cOkM2;
        }
        H8UuVVi h8UuVViRFPiQv6 = rFPiQv6();
        if (h8UuVViRFPiQv6 != null) {
            h8UuVViRFPiQv6.eszJ2B0a(jg4Z0Io9);
        }
    }

    public final void ytuWpJ() {
        JmXmcSi jmXmcSiXtQACAHT;
        if (this.ytgMq) {
            if (this.sRtu3PUY || (jmXmcSiXtQACAHT = xtQACAHT()) == null) {
                jmXmcSiXtQACAHT = this;
            }
            jmXmcSiXtQACAHT.ygu2r();
        }
    }

    public final boolean ywA25jds() {
        return this.sRtu3PUY;
    }
}
