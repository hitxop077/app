package p774zi;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR implements IJRDataModel {

    @SerializedName("brand")
    private String mBrandName;

    @SerializedName("errorCode")
    private String mErrorCode;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mErrorMsg;

    @SerializedName("exchange_amount")
    private int mExchangeAmount;

    @SerializedName("expiry_date")
    private String mExpiryDate;

    @SerializedName("instruction_text")
    private String mInstructionText;

    @SerializedName("markup_amount")
    private int mMarkupAmount;

    @SerializedName("model")
    private String mModelName;

    @SerializedName("quote_id")
    private String mQuoteid;

    @SerializedName("sub_title")
    private String mSubTitle;

    @SerializedName("title")
    private String mTitle;

    @SerializedName("total_amount")
    private int mTotalAmount;

    public String getBrand() {
        return this.mBrandName;
    }

    public int getExchangeAmount() {
        return this.mExchangeAmount;
    }

    public String getExpiryDate() {
        return this.mExpiryDate;
    }

    public int getMarkupAmount() {
        return this.mMarkupAmount;
    }

    public String getModel() {
        return this.mModelName;
    }

    public String getQuoteId() {
        return this.mQuoteid;
    }

    public String getSubTitle() {
        return this.mSubTitle;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public int getTotalAmount() {
        return this.mTotalAmount;
    }

    public String getmErrorCode() {
        return this.mErrorCode;
    }

    public String getmErrorMsg() {
        return this.mErrorMsg;
    }

    public String getmInstructionText() {
        return this.mInstructionText;
    }

    public void setBrand(String str) {
        this.mBrandName = str;
    }

    public void setExchangeAmount(int i10) {
        this.mExchangeAmount = i10;
    }

    public void setExpiryDate(String str) {
        this.mExpiryDate = str;
    }

    public void setMarkupAmount(int i10) {
        this.mMarkupAmount = i10;
    }

    public void setQuoteId(String str) {
        this.mQuoteid = str;
    }

    public void setTotalAmount(int i10) {
        this.mTotalAmount = i10;
    }

    public void setmModelName(String str) {
        this.mModelName = str;
    }
}
