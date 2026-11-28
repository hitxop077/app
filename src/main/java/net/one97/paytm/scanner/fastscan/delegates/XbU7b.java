package net.one97.paytm.scanner.fastscan.delegates;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.fastscan.BaseScanViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b {
    public final net.one97.paytm.scanner.fastscan.AXWzg4r eszJ2B0a;

    public XbU7b(net.one97.paytm.scanner.fastscan.AXWzg4r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.eszJ2B0a = fragment;
    }

    public static final Unit eLbhX59K(XbU7b xbU7b) {
        xbU7b.eszJ2B0a.eQ6LSz5a();
        return Unit.INSTANCE;
    }

    public final void aXYSYCVY(boolean z10) {
        BaseScanViewModel baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St != null) {
            baseScanViewModelYx4qN1St.cS1hSU(z10);
        }
        BaseScanViewModel baseScanViewModelYx4qN1St2 = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St2 != null) {
            baseScanViewModelYx4qN1St2.lLajV96G();
        }
        this.eszJ2B0a.hTBFqFPh().oyaOvpOs(new Function0() { // from class: net.one97.paytm.scanner.fastscan.delegates.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.eLbhX59K(this.njNibPNp);
            }
        });
    }

    public final boolean ivfTYNl(String permission, Runnable runnable) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (!StringsKt.equals(permission, "android.permission.CAMERA", true)) {
            return false;
        }
        BaseScanViewModel baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St != null) {
            baseScanViewModelYx4qN1St.cS1hSU(true);
        }
        this.eszJ2B0a.rqdlQdup(0);
        return true;
    }

    public final void zDWsfFRp(String permission, Runnable runnable) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        BaseScanViewModel baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St != null) {
            baseScanViewModelYx4qN1St.cS1hSU(true);
        }
    }
}
