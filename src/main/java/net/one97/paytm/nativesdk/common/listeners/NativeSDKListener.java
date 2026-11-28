package net.one97.paytm.nativesdk.common.listeners;

import android.content.Context;
import android.os.Bundle;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\u0011\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/common/listeners/NativeSDKListener;", "", "onTransactionResponse", "", "p0", "Landroid/os/Bundle;", "orderId", "", "networkError", "onTransactionCancel", "onSessionExpire", "Lnet/one97/paytm/nativesdk/common/model/CustomVolleyError;", "onBackPressedCancelTransaction", "openScreenViaDeeplink", "context", "Landroid/content/Context;", "s", "onBackPressedFinish", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface NativeSDKListener {
    void networkError(String orderId);

    void onBackPressedCancelTransaction(String orderId);

    void onBackPressedFinish();

    void onSessionExpire(CustomVolleyError p10);

    void onTransactionCancel(String p10, String orderId);

    void onTransactionResponse(Bundle p10, String orderId);

    void openScreenViaDeeplink(Context context, String s10);
}
