package net.one97.paytm.common.entity.flightticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import net.one97.paytm.common.entity.CJRStatus;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRFlightOffer extends IJRPaytmDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mError;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private CJROffers mOffers;

    @SerializedName("status")
    private CJRStatus mStatus;

    public String getmError() {
        return this.mError;
    }

    public CJROffers getmOffers() {
        return this.mOffers;
    }

    public CJRStatus getmStatus() {
        return this.mStatus;
    }

    public void setmError(String str) {
        this.mError = str;
    }

    public void setmOffers(CJROffers cJROffers) {
        this.mOffers = cJROffers;
    }

    public void setmStatus(CJRStatus cJRStatus) {
        this.mStatus = cJRStatus;
    }
}
