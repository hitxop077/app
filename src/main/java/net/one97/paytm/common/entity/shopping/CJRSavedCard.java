package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRSavedCard extends IJRPaytmDataModel {
    public static final String CARD_XXX = "XX XXXX ";
    public static final String CREDIT_CARD = "Credit Card";
    public static final String DEBIT_CARD = "Debit Card";
    private static final long serialVersionUID = 1;
    private boolean Card2FAStatus;
    private boolean isChecked = false;

    @SerializedName(AddMoneyConstants.PAYER_BANK_NAME)
    private String mBankname;

    @SerializedName("SAVE_CARD_ID")
    private String mCardID;

    @SerializedName("CARDBIN")
    private String mCardbin;

    @SerializedName("CARDLASTDIGIT")
    private String mCardlastdigit;

    @SerializedName(CJRPGTransactionRequestUtils.CARD_TYPE)
    private String mCardtype;

    @SerializedName("PAYMENTMODE")
    private String mPaymentmode;

    public String getBankname() {
        return this.mBankname;
    }

    public String getCardBIN() {
        return this.mCardbin;
    }

    public String getCardID() {
        return this.mCardID;
    }

    public String getCardLastDigit() {
        return this.mCardlastdigit;
    }

    public String getCardType() {
        return this.mCardtype;
    }

    public String getPaymentmode() {
        return this.mPaymentmode;
    }

    public boolean isCard2FAStatus() {
        return this.Card2FAStatus;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setCard2FAStatus(boolean z10) {
        this.Card2FAStatus = z10;
    }

    public void setChecked(boolean z10) {
        this.isChecked = z10;
    }
}
