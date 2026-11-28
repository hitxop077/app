package com.paytmbank.walletnew.utilitycommon.common.paymethodresponse;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.GJpNs6;
import com.paytmbank.walletnew.MYv3LMK;
import com.paytmbank.walletnew.ND6vh;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJPayMethodResponse extends MYv3LMK implements WalletIJRDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private ND6vh cjrPayMethods;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private GJpNs6 head;

    public ND6vh getCjrPayMethods() {
        return null;
    }

    public GJpNs6 getHead() {
        return null;
    }

    public String toString() {
        return super.toString();
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public MYv3LMK parseResponse(String str, Gson gson) {
        return (CJPayMethodResponse) AddMoneyListenerProvider.getAddMoneyListener().jsonToModel(str);
    }
}
