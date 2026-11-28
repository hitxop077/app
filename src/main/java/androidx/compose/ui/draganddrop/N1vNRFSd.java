package androidx.compose.ui.draganddrop;

import androidx.compose.ui.JQAVH;
import androidx.compose.ui.node.ANa7XE;
import androidx.compose.ui.node.CpUzy;
import androidx.compose.ui.node.IvVqPzQ;
import androidx.compose.ui.node.Lx1jI;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends JQAVH.RFQ3AA8 implements CpUzy, androidx.compose.ui.draganddrop.LNd998w {
    public static final MY3jR lw3QOa = new MY3jR(null);
    public static final int qLTwSRg = 8;
    public final Object cOkM2 = MY3jR.C0505MY3jR.eszJ2B0a;
    public androidx.compose.ui.draganddrop.LNd998w sRtu3PUY;
    public final Function1 xnFvJEz;
    public W7Cnq5 ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Ref.BooleanRef $handled;
        final /* synthetic */ androidx.compose.ui.draganddrop.AAnYcst $startEvent;
        final /* synthetic */ N1vNRFSd this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.ui.draganddrop.AAnYcst aAnYcst, N1vNRFSd n1vNRFSd, Ref.BooleanRef booleanRef) {
            super(1);
            this.$startEvent = aAnYcst;
            this.this$0 = n1vNRFSd;
            this.$handled = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public final ANa7XE invoke(N1vNRFSd n1vNRFSd) {
            if (!n1vNRFSd.aaT6EaG()) {
                return ANa7XE.SkipSubtreeAndContinueTraversal;
            }
            if (!(n1vNRFSd.ytgMq == null)) {
                hery3p.MY3jR.aXYSYCVY("DragAndDropTarget self reference must be null at the start of a drag and drop session");
            }
            n1vNRFSd.ytgMq = (W7Cnq5) n1vNRFSd.xnFvJEz.invoke(this.$startEvent);
            boolean z10 = n1vNRFSd.ytgMq != null;
            if (z10) {
                Lx1jI.uYRSwDm(this.this$0).getDragAndDropManager().aXYSYCVY(n1vNRFSd);
            }
            Ref.BooleanRef booleanRef = this.$handled;
            booleanRef.element = booleanRef.element || z10;
            return ANa7XE.ContinueTraversal;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.draganddrop.AAnYcst $event$inlined;
        final /* synthetic */ Ref.ObjectRef $match;
        final /* synthetic */ N1vNRFSd this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Ref.ObjectRef objectRef, N1vNRFSd n1vNRFSd, androidx.compose.ui.draganddrop.AAnYcst aAnYcst) {
            super(1);
            this.$match = objectRef;
            this.this$0 = n1vNRFSd;
            this.$event$inlined = aAnYcst;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final ANa7XE invoke(N1vNRFSd n1vNRFSd) {
            N1vNRFSd n1vNRFSd2 = n1vNRFSd;
            if (!Lx1jI.uYRSwDm(this.this$0).getDragAndDropManager().eszJ2B0a(n1vNRFSd2) || !XbU7b.zDWsfFRp(n1vNRFSd2, HicDZW.eszJ2B0a(this.$event$inlined))) {
                return ANa7XE.ContinueTraversal;
            }
            this.$match.element = n1vNRFSd;
            return ANa7XE.CancelTraversal;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: androidx.compose.ui.draganddrop.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0505MY3jR {
            public static final C0505MY3jR eszJ2B0a = new C0505MY3jR();
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.draganddrop.AAnYcst $event;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.ui.draganddrop.AAnYcst aAnYcst) {
            super(1);
            this.$event = aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function1
        public final ANa7XE invoke(N1vNRFSd n1vNRFSd) {
            if (!n1vNRFSd.wtGiK9b().aaT6EaG()) {
                return ANa7XE.SkipSubtreeAndContinueTraversal;
            }
            W7Cnq5 w7Cnq5 = n1vNRFSd.ytgMq;
            if (w7Cnq5 != null) {
                w7Cnq5.pwNLHN6(this.$event);
            }
            n1vNRFSd.ytgMq = null;
            n1vNRFSd.sRtu3PUY = null;
            return ANa7XE.ContinueTraversal;
        }
    }

    public N1vNRFSd(Function1 function1) {
        this.xnFvJEz = function1;
    }

    @Override // androidx.compose.ui.draganddrop.W7Cnq5
    public void bYzRfh(androidx.compose.ui.draganddrop.AAnYcst aAnYcst) {
        W7Cnq5 w7Cnq5 = this.ytgMq;
        if (w7Cnq5 != null) {
            w7Cnq5.bYzRfh(aAnYcst);
            return;
        }
        androidx.compose.ui.draganddrop.LNd998w lNd998w = this.sRtu3PUY;
        if (lNd998w != null) {
            lNd998w.bYzRfh(aAnYcst);
        }
    }

    @Override // androidx.compose.ui.draganddrop.W7Cnq5
    public void f4bPf(androidx.compose.ui.draganddrop.AAnYcst aAnYcst) {
        W7Cnq5 w7Cnq5 = this.ytgMq;
        if (w7Cnq5 != null) {
            w7Cnq5.f4bPf(aAnYcst);
            return;
        }
        androidx.compose.ui.draganddrop.LNd998w lNd998w = this.sRtu3PUY;
        if (lNd998w != null) {
            lNd998w.f4bPf(aAnYcst);
        }
    }

    @Override // androidx.compose.ui.draganddrop.W7Cnq5
    public void h50zL1N(androidx.compose.ui.draganddrop.AAnYcst aAnYcst) {
        CpUzy cpUzy;
        androidx.compose.ui.draganddrop.LNd998w lNd998w;
        androidx.compose.ui.draganddrop.LNd998w lNd998w2 = this.sRtu3PUY;
        if (lNd998w2 == null || !XbU7b.zDWsfFRp(lNd998w2, HicDZW.eszJ2B0a(aAnYcst))) {
            if (wtGiK9b().aaT6EaG()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                IvVqPzQ.osx7Pl0E(this, new LNd998w(objectRef, this, aAnYcst));
                cpUzy = (CpUzy) objectRef.element;
            } else {
                cpUzy = null;
            }
            lNd998w = (androidx.compose.ui.draganddrop.LNd998w) cpUzy;
        } else {
            lNd998w = lNd998w2;
        }
        if (lNd998w != null && lNd998w2 == null) {
            XbU7b.ivfTYNl(lNd998w, aAnYcst);
            W7Cnq5 w7Cnq5 = this.ytgMq;
            if (w7Cnq5 != null) {
                w7Cnq5.sVizei(aAnYcst);
            }
        } else if (lNd998w == null && lNd998w2 != null) {
            W7Cnq5 w7Cnq6 = this.ytgMq;
            if (w7Cnq6 != null) {
                XbU7b.ivfTYNl(w7Cnq6, aAnYcst);
            }
            lNd998w2.sVizei(aAnYcst);
        } else if (!Intrinsics.areEqual(lNd998w, lNd998w2)) {
            if (lNd998w != null) {
                XbU7b.ivfTYNl(lNd998w, aAnYcst);
            }
            if (lNd998w2 != null) {
                lNd998w2.sVizei(aAnYcst);
            }
        } else if (lNd998w != null) {
            lNd998w.h50zL1N(aAnYcst);
        } else {
            W7Cnq5 w7Cnq7 = this.ytgMq;
            if (w7Cnq7 != null) {
                w7Cnq7.h50zL1N(aAnYcst);
            }
        }
        this.sRtu3PUY = lNd998w;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        this.ytgMq = null;
        this.sRtu3PUY = null;
    }

    public boolean mbqfW(androidx.compose.ui.draganddrop.AAnYcst aAnYcst) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        XbU7b.osx7Pl0E(this, new AAnYcst(aAnYcst, this, booleanRef));
        return booleanRef.element;
    }

    @Override // androidx.compose.ui.draganddrop.W7Cnq5
    public void pwNLHN6(androidx.compose.ui.draganddrop.AAnYcst aAnYcst) {
        XbU7b.osx7Pl0E(this, new RFQ3AA8(aAnYcst));
    }

    @Override // androidx.compose.ui.draganddrop.W7Cnq5
    public void sVizei(androidx.compose.ui.draganddrop.AAnYcst aAnYcst) {
        W7Cnq5 w7Cnq5 = this.ytgMq;
        if (w7Cnq5 != null) {
            w7Cnq5.sVizei(aAnYcst);
        }
        androidx.compose.ui.draganddrop.LNd998w lNd998w = this.sRtu3PUY;
        if (lNd998w != null) {
            lNd998w.sVizei(aAnYcst);
        }
        this.sRtu3PUY = null;
    }

    @Override // androidx.compose.ui.node.CpUzy
    public Object xAepMXB() {
        return this.cOkM2;
    }

    @Override // androidx.compose.ui.draganddrop.W7Cnq5
    public boolean zlPyDfl(androidx.compose.ui.draganddrop.AAnYcst aAnYcst) {
        androidx.compose.ui.draganddrop.LNd998w lNd998w = this.sRtu3PUY;
        if (lNd998w != null) {
            return lNd998w.zlPyDfl(aAnYcst);
        }
        W7Cnq5 w7Cnq5 = this.ytgMq;
        if (w7Cnq5 != null) {
            return w7Cnq5.zlPyDfl(aAnYcst);
        }
        return false;
    }
}
