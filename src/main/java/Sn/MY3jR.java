package Sn;

import Io.MandateDetails;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.pluginupi.common.model.transaction.PassbookTimeline;
import net.one97.paytm.pluginupi.common.model.transaction.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class MY3jR implements IJRDataModel {

    @SerializedName("businessType")
    private String businessType;

    @SerializedName("detailNarration")
    private String detailNarration;

    @SerializedName("importantNote")
    private String importantNote;

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName("mAmount")
    private String mAmount;

    @SerializedName("mBankCustCare")
    private String mBankCustCare;

    @SerializedName("mCartUrl")
    private String mCartUrl;

    @SerializedName("mCategory")
    private String mCategory;

    @SerializedName("mDate")
    private String mDate;

    @SerializedName("mErrCode")
    private String mErrCode;

    @SerializedName("mErrMessage")
    private String mErrMessage;

    @SerializedName("mInitiationType")
    private String mInitiationType;

    @SerializedName("mMerchantId")
    private String mMerchantId;

    @SerializedName("mNarration")
    private String mNarration;

    @SerializedName("mNarrationDirection")
    private String mNarrationDirection;

    @SerializedName("mNote")
    private String mNote;

    @SerializedName("mOrderId")
    private String mOrderId;

    @SerializedName("mOrgTxnId")
    private String mOrgTxnId;

    @SerializedName("mPayee")
    private QLaNltKD mPayee;

    @SerializedName("mPayer")
    private QLaNltKD mPayer;

    @SerializedName("mRefCategory")
    private String mRefCategory;

    @SerializedName("mRefUrl")
    private String mRefUrl;

    @SerializedName("mRrn")
    private String mRrn;

    @SerializedName("mStatus")
    private String mStatus;

    @SerializedName("mTxnId")
    private String mTxnId;

    @SerializedName("mTxnType")
    private String mTxnType;

    @SerializedName("mUpdateDate")
    private String mUpdateDate;

    @SerializedName("mandateDetails")
    private MandateDetails mandateDetails;

    @SerializedName("merchantOrderId")
    private String merchantOrderId;

    @SerializedName("onUsMerchant")
    private boolean onUsMerchant;

    @SerializedName("themeId")
    private String themeId;

    @SerializedName("timeline")
    private ArrayList<PassbookTimeline> timeline;

    public static MY3jR map(AAnYcst aAnYcst) {
        MY3jR mY3jR = new MY3jR();
        mY3jR.mTxnId = aAnYcst.getTxnId();
        mY3jR.mOrgTxnId = aAnYcst.getOrgTxnId();
        mY3jR.mStatus = aAnYcst.getStatus();
        mY3jR.mAmount = aAnYcst.getAmount();
        mY3jR.mDate = aAnYcst.getDate();
        mY3jR.mUpdateDate = aAnYcst.getUpdateDate();
        mY3jR.mNote = aAnYcst.getNote();
        mY3jR.mTxnType = aAnYcst.getTxnType();
        mY3jR.mInitiationType = aAnYcst.getInitiationType();
        mY3jR.mRrn = aAnYcst.getRrn();
        mY3jR.mErrCode = aAnYcst.getErrCode();
        mY3jR.mErrMessage = aAnYcst.getErrMessage();
        mY3jR.mPayer = aAnYcst.getPayer();
        mY3jR.mPayee = aAnYcst.getPayee();
        mY3jR.mNarration = aAnYcst.getNarration();
        mY3jR.mNarrationDirection = aAnYcst.getNarrationDirection();
        mY3jR.detailNarration = aAnYcst.getDetailNarration();
        mY3jR.logoUrl = aAnYcst.getLogoUrl();
        mY3jR.importantNote = aAnYcst.getImportantNote();
        mY3jR.timeline = aAnYcst.getTimeline();
        mY3jR.mCategory = aAnYcst.getCategory();
        mY3jR.mMerchantId = aAnYcst.getMerchantId();
        mY3jR.mOrderId = aAnYcst.getOrderId();
        mY3jR.mCartUrl = aAnYcst.getCartUrl();
        mY3jR.mBankCustCare = aAnYcst.getBankCustCare();
        mY3jR.mRefUrl = aAnYcst.getmRefUrl();
        mY3jR.mRefCategory = aAnYcst.getmRefCategory();
        mY3jR.themeId = aAnYcst.getThemeId();
        mY3jR.onUsMerchant = aAnYcst.isOnUsMerchant();
        mY3jR.merchantOrderId = aAnYcst.getMerchantOrderId();
        mY3jR.businessType = aAnYcst.getBusinessType();
        mY3jR.mandateDetails = aAnYcst.getMandateDetails();
        return mY3jR;
    }
}
