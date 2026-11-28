package com.paytmbank.bankmt.mtwallet.models;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00060\u0001j\u0002`\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u0007\u001a\u00020\u0004H&J$\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rH&¨\u0006\u000e"}, d2 = {"Lcom/paytmbank/bankmt/mtwallet/models/PBServiceListener;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "onPasscodeSuccess", "", "token", "", "onDeviceBindingSuccess", "onFailure", "isUserCancelled", "", "deviceBindingError", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PBServiceListener extends IJRDataModel {
    void onDeviceBindingSuccess();

    void onFailure(boolean isUserCancelled, String deviceBindingError, PBNetworkCustomError error);

    void onPasscodeSuccess(String token);
}
