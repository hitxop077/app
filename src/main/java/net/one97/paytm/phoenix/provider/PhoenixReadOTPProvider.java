package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J@\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052&\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH&J\b\u0010\u000f\u001a\u00020\u0003H&¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixReadOTPProvider;", "", "handleOTPRead", "", "activity", "Landroid/app/Activity;", "dataMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "phoenixPhoenixReadOTPCallback", "Lnet/one97/paytm/phoenix/provider/PhoenixPhoenixReadOTPCallback;", "isWhiteListedForAccess", "", "appUniqueId", "unRegisterAssist", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixReadOTPProvider {
    void handleOTPRead(Activity activity, HashMap<String, Object> dataMap, PhoenixPhoenixReadOTPCallback phoenixPhoenixReadOTPCallback);

    boolean isWhiteListedForAccess(String appUniqueId);

    void unRegisterAssist();
}
