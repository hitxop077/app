package net.one97.storefront.modal.cart;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRCartItem implements Serializable {
    public static final String URL_TYPE = "product";
    private static final long serialVersionUID = 1;

    @SerializedName("delivery_type")
    private int deliveryType;

    @SerializedName("exchange")
    private CartItemExchange exchange;

    @SerializedName(SFMiYa.PARAM_TYPE_VALIDATION)
    private IMEIValidation imeiValidation;

    @SerializedName("installation_eligible")
    private boolean isInstallationEligible;

    @SerializedName("is_pfa")
    private int isPFA;

    @SerializedName("item_id")
    private String itemID;

    @SerializedName("available_quantity")
    private String mAvlbleQuantity;

    @SerializedName("categoryMap")
    private ArrayList<CJRCategoryMap> mCategoryMap;

    @SerializedName("discounted_price")
    private double mDiscountedPrice;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mError;

    @SerializedName("error_code")
    private String mErrorCode;

    @SerializedName("error_title")
    private String mErrorTitle;

    @SerializedName("image_url")
    private String mImageUrl;

    @SerializedName("instock")
    private boolean mIsInstock;

    @SerializedName("more_sellers")
    private Boolean mIsMoreSellers;

    @SerializedName("aggregate_item_price")
    private double mItemAggregateItemPrice;

    @SerializedName("merchant_id")
    private long mMerchantId;

    @SerializedName("merchant_name")
    private String mMerchantName;

    @SerializedName("mrp")
    private double mMrp;

    @SerializedName(Item.KEY_NEWURL)
    private String mNewUrl;

    @SerializedName("offer_text")
    private String mOfferText;

    @SerializedName("pp_logo_url")
    private String mPPLogoUrl;
    private Long mParentID;

    @SerializedName("price")
    private double mPrice;

    @SerializedName("product_config_name")
    private String mProductConfigName;

    @SerializedName("product_id")
    private long mProductId;

    @SerializedName("promocode")
    private String mPromoCode;

    @SerializedName("promostatus")
    private String mPromoStatus;

    @SerializedName(SFMiYa.PROMOTEXT)
    private String mPromoText;

    @SerializedName("quantity")
    private int mQuantity;

    @SerializedName("return_policy")
    private ReturnPolicy mReturnPolicy;

    @SerializedName("selling_price")
    private double mSellingPrice;

    @SerializedName("shipping_charges")
    private double mShippingCharges = -1.0d;

    @SerializedName("shipping_cost")
    private double mShippingCost;

    @SerializedName("title")
    private String mTitle;

    @SerializedName("total_price")
    private double mTotalPrice;

    @SerializedName("tracking_info")
    private CJRTrackingInfo mTrackingInfo;

    @SerializedName("url")
    private String mUrl;

    @SerializedName(SFMiYa.DEEPLINK_CONTACTUS_ISSUE_VERTICAL_LABEL)
    private String mVerticalLabel;

    @SerializedName("max_purchasable_qty")
    private long maximumPurchasableQty;

    @SerializedName("warehouse_address")
    private CJRCartItemMerchantAddress merchantAddress;

    @SerializedName("need_shipping")
    private boolean needShipping;

    @SerializedName("return_policy_label")
    private String returnPolicyLabel;

    @SerializedName("return_policy_summary")
    private String returnPolicySummary;

    @SerializedName("return_policy_text")
    private String returnPolicyText;

    @SerializedName("seourl")
    private String seourl;

    @SerializedName("vertical_id")
    private long verticalId;

    /* JADX INFO: compiled from: Obfuscated */
    public class IMEIInfo implements Serializable {

        @SerializedName("is_verified")
        private String isVerified;

        @SerializedName("number")
        private String mImeinumber;

        public IMEIInfo() {
        }

        public String getIMEINumber() {
            return this.mImeinumber;
        }

        public String getIsIMEIverified() {
            return this.isVerified;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class IMEIValidation implements Serializable {

        @SerializedName("imei")
        private IMEIInfo imeiInfo;
        private boolean isImeiVerified;

        public IMEIValidation() {
        }

        public IMEIInfo getImeiInfo() {
            return this.imeiInfo;
        }

        public boolean isImeiVerified() {
            return this.isImeiVerified;
        }

        public void setImeiVerified(boolean z10) {
            this.isImeiVerified = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ReturnPolicy implements Serializable {

        @SerializedName("cancellation_policy_icon")
        private String mCancellationPolicyIcon;

        @SerializedName("cancellation_policy_text")
        private String mCancellationPolicyText;

        @SerializedName("cancellation_policy_title")
        private String mCancellationPolicyTitle;

        @SerializedName("return_policy_icon")
        private String mReturnPolicyIcon;

        @SerializedName("return_policy_text")
        private String mReturnPolicyText;

        @SerializedName("return_policy_title")
        private String mReturnPolicyTitle;

        public ReturnPolicy() {
        }

        public String getCancellationPolicyIcon() {
            return this.mCancellationPolicyIcon;
        }

        public String getCancellationPolicyText() {
            return this.mCancellationPolicyText;
        }

        public String getCancellationPolicyTitle() {
            return this.mCancellationPolicyTitle;
        }

        public String getReturnPolicyIcon() {
            return this.mReturnPolicyIcon;
        }

        public String getReturnPolicyText() {
            return this.mReturnPolicyText;
        }

        public String getReturnPolicyTitle() {
            return this.mReturnPolicyTitle;
        }

        public void setmCancellationPolicyIcon(String str) {
            this.mCancellationPolicyIcon = str;
        }

        public void setmCancellationPolicyText(String str) {
            this.mCancellationPolicyText = str;
        }

        public void setmCancellationPolicyTitle(String str) {
            this.mCancellationPolicyTitle = str;
        }

        public void setmReturnPolicyIcon(String str) {
            this.mReturnPolicyIcon = str;
        }

        public void setmReturnPolicyText(String str) {
            this.mReturnPolicyText = str;
        }

        public void setmReturnPolicyTitle(String str) {
            this.mReturnPolicyTitle = str;
        }
    }

    private String getProductUrl() {
        if (TextUtils.isEmpty(this.mNewUrl)) {
            return !TextUtils.isEmpty(this.seourl) ? this.seourl : this.mUrl;
        }
        return this.mNewUrl;
    }

    public CartItemExchange getExchange() {
        return this.exchange;
    }

    public String getImageUrl() {
        return this.mImageUrl;
    }

    public double getItemAggregateItemPrice() {
        return this.mItemAggregateItemPrice;
    }

    public String getItemId() {
        return this.itemID;
    }

    public long getMaximumPurchasableQty() {
        return this.maximumPurchasableQty;
    }

    public Long getParentID() {
        return this.mParentID;
    }

    public long getProductId() {
        return this.mProductId;
    }

    public int getQuantity() {
        return this.mQuantity;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getUrl() {
        return getProductUrl();
    }

    public long getVerticalId() {
        return this.verticalId;
    }

    public boolean isNeedShipping() {
        return this.needShipping;
    }

    public void setExchange(CartItemExchange cartItemExchange) {
        this.exchange = cartItemExchange;
    }

    public void setImageUrl(String str) {
        this.mImageUrl = str;
    }

    public void setItemId(String str) {
        this.itemID = str;
    }

    public void setMaximumPurchasableQty(long j10) {
        this.maximumPurchasableQty = j10;
    }

    public void setNeedShipping(boolean z10) {
        this.needShipping = z10;
    }

    public void setParentID(long j10) {
        this.mParentID = Long.valueOf(j10);
    }

    public void setProductId(long j10) {
        this.mProductId = j10;
    }

    public void setQuantity(int i10) {
        this.mQuantity = i10;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public void setVerticalId(long j10) {
        this.verticalId = j10;
    }
}
