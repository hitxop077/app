package net.one97.paytm.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/viewmodel/RemoteAppSettingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/ZKBAd;", "", "hdY4U1I", "()Landroidx/lifecycle/ZKBAd;", "flag", "", "q621agW", "(Z)V", "Landroidx/lifecycle/AfGFIA;", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "mRemoteAppsSettingsLiveData", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteAppSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AfGFIA mRemoteAppsSettingsLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteAppSettingViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.mRemoteAppsSettingsLiveData = new AfGFIA();
    }

    public final ZKBAd hdY4U1I() {
        return this.mRemoteAppsSettingsLiveData;
    }

    public final void q621agW(boolean flag) {
        AfGFIA afGFIA = this.mRemoteAppsSettingsLiveData;
        if (afGFIA != null) {
            afGFIA.setValue(Boolean.valueOf(flag));
        }
    }
}
