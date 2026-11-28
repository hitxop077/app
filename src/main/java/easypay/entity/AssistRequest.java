package easypay.entity;

import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AssistRequest implements Serializable {

    @SerializedName(Constants.EXTRA_BANK_CODE)
    private String bank;

    @SerializedName(Constants.EXTRA_BANK_SCHEME)
    private String cardScheme;

    @SerializedName(Constants.EXTRA_BANK_PAYTYPE)
    private String payType;

    public String getBank() {
        return this.bank;
    }

    public String getCardScheme() {
        return this.cardScheme;
    }

    public String getPayType() {
        return this.payType;
    }

    public void setBank(String str) {
        this.bank = str;
    }

    public void setCardScheme(String str) {
        this.cardScheme = str;
    }

    public void setPayType(String str) {
        this.payType = str;
    }
}
