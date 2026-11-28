package com.paytmbank.walletnew.walletaddmoney;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/paytmbank/walletnew/walletaddmoney/WalletMTCallBack;", "", "onSuccess", "", "response", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "onError", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WalletMTCallBack {
    void onError(PBNetworkCustomError error);

    void onSuccess(PBNetworkDataModel response);
}
