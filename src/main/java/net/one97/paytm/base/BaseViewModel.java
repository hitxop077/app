package net.one97.paytm.base;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/base/BaseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Lnet/one97/paytm/base/W7Cnq5;", "njNibPNp", "Lnet/one97/paytm/base/W7Cnq5;", "hdY4U1I", "()Lnet/one97/paytm/base/W7Cnq5;", "setCompositeDisposable", "(Lnet/one97/paytm/base/W7Cnq5;)V", "compositeDisposable", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public W7Cnq5 compositeDisposable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.compositeDisposable = new W7Cnq5();
    }

    /* JADX INFO: renamed from: hdY4U1I, reason: from getter */
    public final W7Cnq5 getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        this.compositeDisposable.aXYSYCVY();
        super.onCleared();
    }
}
