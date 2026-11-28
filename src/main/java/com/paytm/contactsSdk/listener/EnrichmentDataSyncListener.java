package com.paytm.contactsSdk.listener;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J$\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/paytm/contactsSdk/listener/EnrichmentDataSyncListener;", "", "onBatchComplete", "", "progress", "", "onComplete", "onError", "statusCode", "", "errorModel", "Lcom/paytm/network/model/IJRPaytmDataModel;", "networkCustomError", "Lcom/paytm/network/model/NetworkCustomError;", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface EnrichmentDataSyncListener {
    void onBatchComplete(double progress);

    void onComplete();

    void onError(int statusCode, IJRPaytmDataModel errorModel, NetworkCustomError networkCustomError);
}
