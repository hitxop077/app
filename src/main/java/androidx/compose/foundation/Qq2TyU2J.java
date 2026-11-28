package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Qq2TyU2J extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.GU39Hcg, androidx.compose.ui.node.CuakH3s9 {
    public boolean cOkM2;
    public final boolean sRtu3PUY;
    public androidx.compose.ui.layout.TPlO3.MY3jR xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ Ref.ObjectRef<androidx.compose.ui.layout.TPlO3> $container;
        final /* synthetic */ Qq2TyU2J this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Ref.ObjectRef<androidx.compose.ui.layout.TPlO3> objectRef, Qq2TyU2J qq2TyU2J) {
            super(0);
            this.$container = objectRef;
            this.this$0 = qq2TyU2J;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m59invoke();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m59invoke() {
            this.$container.element = androidx.compose.ui.node.HicDZW.eszJ2B0a(this.this$0, androidx.compose.ui.layout.Q5YIo.eszJ2B0a());
        }
    }

    public final void aJzbOa5L(boolean z10) {
        if (z10) {
            androidx.compose.ui.layout.TPlO3 tPlO3MbqfW = mbqfW();
            this.xnFvJEz = tPlO3MbqfW != null ? tPlO3MbqfW.eszJ2B0a() : null;
        } else {
            androidx.compose.ui.layout.TPlO3.MY3jR mY3jR = this.xnFvJEz;
            if (mY3jR != null) {
                mY3jR.release();
            }
            this.xnFvJEz = null;
        }
        this.cOkM2 = z10;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return this.sRtu3PUY;
    }

    @Override // androidx.compose.ui.node.CuakH3s9
    public void g6RGH0() {
        androidx.compose.ui.layout.TPlO3 tPlO3MbqfW = mbqfW();
        if (this.cOkM2) {
            androidx.compose.ui.layout.TPlO3.MY3jR mY3jR = this.xnFvJEz;
            if (mY3jR != null) {
                mY3jR.release();
            }
            this.xnFvJEz = tPlO3MbqfW != null ? tPlO3MbqfW.eszJ2B0a() : null;
        }
    }

    public final androidx.compose.ui.layout.TPlO3 mbqfW() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        androidx.compose.ui.node.IJQvNt.eszJ2B0a(this, new MY3jR(objectRef, this));
        return (androidx.compose.ui.layout.TPlO3) objectRef.element;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void nTsRtF9() {
        androidx.compose.ui.layout.TPlO3.MY3jR mY3jR = this.xnFvJEz;
        if (mY3jR != null) {
            mY3jR.release();
        }
        this.xnFvJEz = null;
    }
}
