package com.paytm.sprint.sdk.cache;

import Ac.RFQ3AA8;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/cache/CacheUpdateCallback;", "", "onSuccess", "", RFQ3AA8.GTM_EVENT_UNIT_LABEL, "(Lkotlin/Unit;)V", "onError", AddMoneyConstants.THIRD_PARTY_ERROR, "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CacheUpdateCallback {
    void onError(Throwable error);

    void onSuccess(Unit unit);
}
