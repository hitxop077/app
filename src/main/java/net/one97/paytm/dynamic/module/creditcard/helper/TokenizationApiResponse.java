package net.one97.paytm.dynamic.module.creditcard.helper;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class TokenizationApiResponse extends IJRPaytmDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    @Expose
    public TokenizationBody body;

    public TokenizationBody getBody() {
        return this.body;
    }
}
