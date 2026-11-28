package net.one97.paytm.dynamic.module.mall.communicator.helper;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J$\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/dynamic/module/mall/communicator/helper/NetworkCallback;", "", "onApiSuccess", "", "model", "Lcom/paytm/network/model/IJRPaytmDataModel;", "handleErrorCode", "statusCode", "", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytm/network/model/NetworkCustomError;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface NetworkCallback {
    void handleErrorCode(int statusCode, IJRPaytmDataModel model, NetworkCustomError error);

    void onApiSuccess(IJRPaytmDataModel model);
}
