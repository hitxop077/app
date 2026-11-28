package net.one97.paytm.phoenix.provider;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixPermissionCallback;", "", "onPermissionResultReceived", "", "permissionsAsked", "", "", "([Ljava/lang/String;)V", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixPermissionCallback {
    void onPermissionResultReceived(String[] permissionsAsked);
}
