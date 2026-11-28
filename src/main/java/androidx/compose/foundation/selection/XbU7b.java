package androidx.compose.foundation.selection;

import androidx.compose.foundation.Kuh1mAB7;
import androidx.compose.foundation.U080F;
import androidx.compose.foundation.interaction.VVpVRy;
import androidx.compose.ui.node.MCUSO;
import androidx.compose.ui.semantics.AXWzg4r;
import androidx.compose.ui.semantics.W7Cnq5;
import androidx.compose.ui.semantics.XR9Xco;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends U080F {
    public joef5.MY3jR iAc5tE;

    public /* synthetic */ XbU7b(joef5.MY3jR mY3jR, VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, W7Cnq5 w7Cnq5, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, vVpVRy, kuh1mAB7, z10, w7Cnq5, function0);
    }

    public final void mam7B(joef5.MY3jR mY3jR, VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, W7Cnq5 w7Cnq5, Function0 function0) {
        if (this.iAc5tE != mY3jR) {
            this.iAc5tE = mY3jR;
            MCUSO.aXYSYCVY(this);
        }
        super.c8t6q(vVpVRy, kuh1mAB7, z10, null, w7Cnq5, function0);
    }

    @Override // androidx.compose.foundation.MY3jR
    public void xh7Miikf(XR9Xco xR9Xco) {
        AXWzg4r.u4hrVG5i(xR9Xco, this.iAc5tE);
    }

    public XbU7b(joef5.MY3jR mY3jR, VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, W7Cnq5 w7Cnq5, Function0 function0) {
        super(vVpVRy, kuh1mAB7, z10, null, w7Cnq5, function0, null);
        this.iAc5tE = mY3jR;
    }
}
