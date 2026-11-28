package net.one97.paytm.scannerV2.fastscan.scannerx;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scannerV2.fastscan.BaseCoreScanViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/scannerV2/fastscan/scannerx/ScannerXCoreScanViewModel;", "Lnet/one97/paytm/scannerV2/fastscan/BaseCoreScanViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "xaBTL6e", "()V", "onCleared", "Landroidx/lifecycle/AfGFIA;", "", "bBHqyf", "Landroidx/lifecycle/AfGFIA;", "fxjjp3L", "()Landroidx/lifecycle/AfGFIA;", "torchTurnedOnAutomaticallyDueToLowLight", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScannerXCoreScanViewModel extends BaseCoreScanViewModel {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final AfGFIA torchTurnedOnAutomaticallyDueToLowLight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScannerXCoreScanViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.torchTurnedOnAutomaticallyDueToLowLight = vZ7b2().c1pvtY();
    }

    /* JADX INFO: renamed from: fxjjp3L, reason: from getter */
    public final AfGFIA getTorchTurnedOnAutomaticallyDueToLowLight() {
        return this.torchTurnedOnAutomaticallyDueToLowLight;
    }

    @Override // net.one97.paytm.scannerV2.fastscan.BaseCoreScanViewModel, androidx.lifecycle.Q5YIo
    public void onCleared() {
        vZ7b2().yxejkub();
        D6.MY3jR.C0028MY3jR c0028MY3jR = D6.MY3jR.eszJ2B0a;
        if (c0028MY3jR.eszJ2B0a().zDWsfFRp() == vZ7b2()) {
            c0028MY3jR.eszJ2B0a().ivfTYNl(null);
        }
        super.onCleared();
    }

    public final void xaBTL6e() {
        D6.MY3jR.eszJ2B0a.eszJ2B0a().ivfTYNl(vZ7b2());
    }
}
