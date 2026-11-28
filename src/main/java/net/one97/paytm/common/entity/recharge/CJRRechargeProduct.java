package net.one97.paytm.common.entity.recharge;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.CJRError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import net.one97.paytm.common.entity.CJRProduct;
import net.one97.paytm.nativesdk.common.view.ChargesInfoDetailBottomSheet;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRRechargeProduct extends CJRProduct {
    private static final long serialVersionUID = 1;

    @SerializedName(SFMiYa.KEY_CIRCLE)
    protected String mCircle;

    @SerializedName("mCircles")
    private ArrayList<CJRCircle> mCircles;

    @SerializedName("configurations")
    private CJRRechargeConfiguration mConfiguration;

    @SerializedName(ChargesInfoDetailBottomSheet.CONVENIENCE_FEE)
    private String mConvenientFee;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private CJRError mError;

    @SerializedName("fetch_amt")
    protected boolean mFetchAmt;

    @SerializedName("form_fields")
    private ArrayList<CJRInputFields> mFormFields;

    @SerializedName(SFMiYa.UTILITY_KEY_INPUT_FIELDS)
    private ArrayList<CJRInputFields> mInputFields;

    @SerializedName("max_amount")
    private int mMaxAmount;

    @SerializedName("message")
    private String mMessage;

    @SerializedName(SFMiYa.MIN_AMOUNT)
    private int mMinAmount;

    @SerializedName("image")
    private String mOperatorImageUrl;

    @SerializedName("operator_label")
    private String mOperatorLabel;

    @SerializedName("prefetch")
    private int mPrefetch;

    @SerializedName("product_id")
    protected String mProductId;

    @SerializedName("regEx")
    private String mRegExp;

    @SerializedName("short_desc")
    private String mShortDesc;

    @SerializedName("softblock")
    private boolean mSoftblock;

    @SerializedName("status")
    private String mStatus;

    @SerializedName("type")
    protected String mType;

    @Override // net.one97.paytm.common.entity.CJRProduct
    public String getBrand() {
        return this.mBrand;
    }

    public String getCircle() {
        return this.mCircle;
    }

    public ArrayList<CJRCircle> getCircles() {
        return this.mCircles;
    }

    public CJRRechargeConfiguration getConfiguration() {
        return this.mConfiguration;
    }

    public String getConvenientFee() {
        return this.mConvenientFee;
    }

    public CJRError getError() {
        return this.mError;
    }

    public ArrayList<CJRInputFields> getFormFields() {
        return this.mFormFields;
    }

    public ArrayList<CJRInputFields> getInputFields() {
        return this.mInputFields;
    }

    public int getMaxAmount() {
        return this.mMaxAmount;
    }

    public int getMinAmount() {
        return this.mMinAmount;
    }

    @Override // net.one97.paytm.common.entity.CJRProduct, net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return this.mName;
    }

    public String getOperatorLabel() {
        return this.mOperatorLabel;
    }

    @Override // net.one97.paytm.common.entity.CJRProduct
    public String getProductType() {
        return this.mProductType;
    }

    public String getRegExp() {
        return this.mRegExp;
    }

    public String getShortDesc() {
        return this.mShortDesc;
    }

    public boolean getSoftblock() {
        return this.mSoftblock;
    }

    public String getStatus() {
        return this.mStatus;
    }

    public String getType() {
        return this.mType;
    }

    public String getmMessage() {
        return this.mMessage;
    }

    public String getmOperatorImageUrl() {
        return this.mOperatorImageUrl;
    }

    public int getmPrefetch() {
        return this.mPrefetch;
    }

    public String getmProductId() {
        return this.mProductId;
    }

    public boolean isFetchable() {
        return this.mFetchAmt;
    }

    public void setCircle(String str) {
        this.mCircle = str;
    }

    public void setCircles(ArrayList<CJRCircle> arrayList) {
        this.mCircles = arrayList;
    }

    public void setConfiguration(CJRRechargeConfiguration cJRRechargeConfiguration) {
        this.mConfiguration = cJRRechargeConfiguration;
    }

    public void setRegExp(String str) {
        this.mRegExp = str;
    }

    public void setType(String str) {
        this.mType = str;
    }

    public void setmMessage(String str) {
        this.mMessage = str;
    }

    public void setmOperatorImageUrl(String str) {
        this.mOperatorImageUrl = str;
    }
}
