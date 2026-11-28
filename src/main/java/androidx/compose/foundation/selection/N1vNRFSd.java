package androidx.compose.foundation.selection;

import androidx.compose.foundation.Kuh1mAB7;
import androidx.compose.foundation.U080F;
import androidx.compose.foundation.interaction.VVpVRy;
import androidx.compose.ui.node.MCUSO;
import androidx.compose.ui.semantics.AXWzg4r;
import androidx.compose.ui.semantics.W7Cnq5;
import androidx.compose.ui.semantics.XR9Xco;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends U080F {
    public boolean iAc5tE;
    public Function1 jjhZYMmG;
    public final Function0 xDFeab8G;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m97invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m97invoke() {
            N1vNRFSd.this.jjhZYMmG.invoke(Boolean.valueOf(!N1vNRFSd.this.iAc5tE));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ Function1<Boolean, Unit> $onValueChange;
        final /* synthetic */ boolean $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function1<? super Boolean, Unit> function1, boolean z10) {
            super(0);
            this.$onValueChange = function1;
            this.$value = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m98invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m98invoke() {
            this.$onValueChange.invoke(Boolean.valueOf(!this.$value));
        }
    }

    public /* synthetic */ N1vNRFSd(boolean z10, VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z11, W7Cnq5 w7Cnq5, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, vVpVRy, kuh1mAB7, z11, w7Cnq5, function1);
    }

    public final void b1ka9(boolean z10, VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z11, W7Cnq5 w7Cnq5, Function1 function1) {
        if (this.iAc5tE != z10) {
            this.iAc5tE = z10;
            MCUSO.aXYSYCVY(this);
        }
        this.jjhZYMmG = function1;
        super.c8t6q(vVpVRy, kuh1mAB7, z11, null, w7Cnq5, this.xDFeab8G);
    }

    @Override // androidx.compose.foundation.MY3jR
    public void xh7Miikf(XR9Xco xR9Xco) {
        AXWzg4r.u4hrVG5i(xR9Xco, joef5.AAnYcst.eszJ2B0a(this.iAc5tE));
    }

    public N1vNRFSd(boolean z10, VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z11, W7Cnq5 w7Cnq5, Function1 function1) {
        super(vVpVRy, kuh1mAB7, z11, null, w7Cnq5, new MY3jR(function1, z10), null);
        this.iAc5tE = z10;
        this.jjhZYMmG = function1;
        this.xDFeab8G = new AAnYcst();
    }
}
