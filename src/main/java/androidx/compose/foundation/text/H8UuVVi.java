package androidx.compose.foundation.text;

import androidx.compose.ui.platform.KPH7ZX6;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi implements LksRT6 {
    public RkdvoZ aXYSYCVY;
    public androidx.compose.ui.focus.VVpVRy eLbhX59K;
    public final KPH7ZX6 eszJ2B0a;

    public H8UuVVi(KPH7ZX6 kph7zx6) {
        this.eszJ2B0a = kph7zx6;
    }

    public final androidx.compose.ui.focus.VVpVRy aXYSYCVY() {
        androidx.compose.ui.focus.VVpVRy vVpVRy = this.eLbhX59K;
        if (vVpVRy != null) {
            return vVpVRy;
        }
        Intrinsics.throwUninitializedPropertyAccessException("focusManager");
        return null;
    }

    public final RkdvoZ eLbhX59K() {
        RkdvoZ rkdvoZ = this.aXYSYCVY;
        if (rkdvoZ != null) {
            return rkdvoZ;
        }
        Intrinsics.throwUninitializedPropertyAccessException("keyboardActions");
        return null;
    }

    public void eszJ2B0a(int i10) {
        androidx.compose.ui.text.input.NUIvmoc.MY3jR mY3jR = androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY;
        if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.zDWsfFRp())) {
            aXYSYCVY().rjljd6i(androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.ivfTYNl());
            return;
        }
        if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.osx7Pl0E())) {
            aXYSYCVY().rjljd6i(androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.osx7Pl0E());
            return;
        }
        if (!androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.aXYSYCVY())) {
            if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.eLbhX59K()) ? true : androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.dUI84()) ? true : androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.oZ7qYn()) ? true : androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.eszJ2B0a())) {
                return;
            }
            androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.ivfTYNl());
        } else {
            KPH7ZX6 kph7zx6 = this.eszJ2B0a;
            if (kph7zx6 != null) {
                kph7zx6.hide();
            }
        }
    }

    public final void ivfTYNl(androidx.compose.ui.focus.VVpVRy vVpVRy) {
        this.eLbhX59K = vVpVRy;
    }

    public final void osx7Pl0E(RkdvoZ rkdvoZ) {
        this.aXYSYCVY = rkdvoZ;
    }

    public final void zDWsfFRp(int i10) {
        Function1 function1DUI84;
        androidx.compose.ui.text.input.NUIvmoc.MY3jR mY3jR = androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY;
        Unit unit = null;
        if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.aXYSYCVY())) {
            function1DUI84 = eLbhX59K().aXYSYCVY();
        } else if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.eLbhX59K())) {
            function1DUI84 = eLbhX59K().eLbhX59K();
        } else if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.zDWsfFRp())) {
            function1DUI84 = eLbhX59K().zDWsfFRp();
        } else if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.osx7Pl0E())) {
            function1DUI84 = eLbhX59K().ivfTYNl();
        } else if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.dUI84())) {
            function1DUI84 = eLbhX59K().osx7Pl0E();
        } else if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.oZ7qYn())) {
            function1DUI84 = eLbhX59K().dUI84();
        } else {
            if (!(androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.eszJ2B0a()) ? true : androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(i10, mY3jR.ivfTYNl()))) {
                throw new IllegalStateException("invalid ImeAction");
            }
            function1DUI84 = null;
        }
        if (function1DUI84 != null) {
            function1DUI84.invoke(this);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            eszJ2B0a(i10);
        }
    }
}
