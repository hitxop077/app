package com.paytm.sprint.sdk.network;

import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/network/NetworkCallback;", "", "onSuccess", "", "response", "Lcom/paytm/sprint/sdk/network/NetworkResponse;", "onError", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytm/sprint/sdk/network/NetworkError;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface NetworkCallback {
    void onError(NetworkError error);

    void onSuccess(NetworkResponse response);
}
