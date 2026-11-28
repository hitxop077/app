package com.paytmbank.oauth.interfaces;

import android.os.Bundle;
import com.paytmbank.oauth.models.DeviceBindingError;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, d2 = {"Lcom/paytmbank/oauth/interfaces/DeviceBindingCallback;", "", "onSuccess", "", "metaInfo", "Landroid/os/Bundle;", "onFailure", "isUserCancelled", "", "previousScreen", "", "errorType", "Lcom/paytmbank/oauth/models/DeviceBindingError;", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeviceBindingCallback {
    void onFailure(boolean isUserCancelled, String previousScreen, DeviceBindingError errorType);

    void onSuccess(Bundle metaInfo);
}
