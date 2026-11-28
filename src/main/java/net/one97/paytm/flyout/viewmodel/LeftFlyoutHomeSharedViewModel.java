package net.one97.paytm.flyout.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutHomeSharedViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "value", "", "hdY4U1I", "(Z)V", "njNibPNp", "Z", "isScratchCardWidgetPresent", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeftFlyoutHomeSharedViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isScratchCardWidgetPresent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeftFlyoutHomeSharedViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public final void hdY4U1I(boolean value) {
        this.isScratchCardWidgetPresent = value;
    }
}
