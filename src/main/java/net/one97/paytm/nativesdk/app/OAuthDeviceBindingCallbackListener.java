package net.one97.paytm.nativesdk.app;

import android.app.Activity;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\rJ(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH'J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/app/OAuthDeviceBindingCallbackListener;", "", "isDeviceBindingExist", "", "context", "Landroid/app/Activity;", "isDeviceBindingRequired", "", "isSecuritySheildRequired", "deviceBindingListener", "Lnet/one97/paytm/nativesdk/app/OAuthDeviceBindingCallbackListener$OAuthDeviceBindingListener;", "flowName", "", "OAuthDeviceBindingListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OAuthDeviceBindingCallbackListener {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/app/OAuthDeviceBindingCallbackListener$OAuthDeviceBindingListener;", "", "deviceBindingSuccess", "", "isDeviceBindingInitiated", "", "isDeviceLockEnabled", "deviceBindingFailure", "doesUserInterrupt", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OAuthDeviceBindingListener {
        void deviceBindingFailure(boolean doesUserInterrupt);

        void deviceBindingSuccess(boolean isDeviceBindingInitiated);

        void deviceBindingSuccess(boolean isDeviceBindingInitiated, boolean isDeviceLockEnabled);
    }

    void isDeviceBindingExist(Activity context, OAuthDeviceBindingListener deviceBindingListener, String flowName);

    void isDeviceBindingExist(Activity context, boolean isDeviceBindingRequired, boolean isSecuritySheildRequired, OAuthDeviceBindingListener deviceBindingListener);
}
