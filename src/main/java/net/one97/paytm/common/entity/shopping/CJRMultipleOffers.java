package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRMultipleOffers implements IJRDataModel {

    @SerializedName(SDKConstants.AI_BO_CATEGORY)
    private CJRBankOffers bankOffers;

    @SerializedName(ScanNPayPaymentsConstants.EMI)
    private CJREmiOffers emi;

    @SerializedName("freebie")
    private ArrayList<CJRPaytmOffers> freebieOffers;

    public CJRBankOffers getBankOffers() {
        return this.bankOffers;
    }

    public CJREmiOffers getEmi() {
        return this.emi;
    }

    public ArrayList<CJRPaytmOffers> getFreebieOffers() {
        return this.freebieOffers;
    }

    public void setEmi(CJREmiOffers cJREmiOffers) {
        this.emi = cJREmiOffers;
    }
}
