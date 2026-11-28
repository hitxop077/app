package net.one97.paytm.common.entity.shopping;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryProductDetail implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("discountedPrice")
    public double discountedPrice;

    @SerializedName("attributes")
    private CJRAttributes mAttributes;

    @SerializedName("brand")
    private String mBrandName;

    @SerializedName("category_id")
    private long mCategoryId;

    @SerializedName("categoryMap")
    private ArrayList<CJRCategoryMap> mCategoryMap;

    @SerializedName("category_path")
    private String mCategoryPath;

    @SerializedName(RFQ3AA8.GTM_KEY_GA_KEY)
    private String mGAkey;

    @SerializedName("id")
    private long mId;

    @SerializedName("image")
    private String mImageUrl;

    @SerializedName("merchant")
    private CJROrderSummaryMerchant mMercahnt;

    @SerializedName("merchant_name")
    private String mMerchantName;

    @SerializedName("name")
    private String mName;

    @SerializedName("need_shipping")
    private String mNeedShipping;

    @SerializedName("parent_id")
    public String mParentId;

    @SerializedName("price")
    private double mPrice;

    @SerializedName("product_type")
    private String mProductType;

    @SerializedName("promo_text")
    private String mPromoText;

    @SerializedName("mRedeemText")
    private String mRedeemText;

    @SerializedName("thumbnail")
    private String mThumnail;

    @SerializedName("thumbnail_base64")
    private String mThumnailBase64;

    @SerializedName("url")
    private String mURL;

    @SerializedName(SFMiYa.DEEPLINK_CONTACTUS_ISSUE_VERTICAL_LABEL)
    private String mVertical;

    @SerializedName("vertical_id")
    private long mVerticalId;

    @SerializedName("purity")
    private String purity;

    @SerializedName("return_policy_text")
    private String returnPolicyText;

    public CJRAttributes getAttributes() {
        return this.mAttributes;
    }

    public String getBrandName() {
        return this.mBrandName;
    }

    public long getCategoryId() {
        return this.mCategoryId;
    }

    public String getCategoryIdMapPath() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<CJRCategoryMap> arrayList = this.mCategoryMap;
        if (arrayList != null && arrayList.size() > 0) {
            int size = this.mCategoryMap.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append(this.mCategoryMap.get(i10).getCategoryId());
                if (size > 1 && i10 < size - 1) {
                    sb2.append("/");
                }
            }
        }
        return sb2.toString();
    }

    public ArrayList<CJRCategoryMap> getCategoryMap() {
        return this.mCategoryMap;
    }

    public String getCategoryMapPath() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<CJRCategoryMap> arrayList = this.mCategoryMap;
        if (arrayList != null && arrayList.size() > 0) {
            int size = this.mCategoryMap.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append(this.mCategoryMap.get(i10).getName());
                if (size > 1 && i10 < size - 1) {
                    sb2.append("/");
                }
            }
        }
        return sb2.toString();
    }

    public String getCategoryPath() {
        return this.mCategoryPath;
    }

    public double getDiscountedPrice() {
        return this.discountedPrice;
    }

    public String getGAkey() {
        return this.mGAkey;
    }

    public long getId() {
        return this.mId;
    }

    public String getImageUrl() {
        return this.mImageUrl;
    }

    public CJRCategoryMap getImmidiateCategory() {
        ArrayList<CJRCategoryMap> arrayList = this.mCategoryMap;
        if (arrayList == null || arrayList.size() - 2 < 0) {
            return null;
        }
        ArrayList<CJRCategoryMap> arrayList2 = this.mCategoryMap;
        CJRCategoryMap cJRCategoryMap = arrayList2.get(arrayList2.size() - 2);
        if (cJRCategoryMap != null) {
            return cJRCategoryMap;
        }
        return null;
    }

    public CJROrderSummaryMerchant getMercahnt() {
        return this.mMercahnt;
    }

    public String getMerchantName() {
        return this.mMerchantName;
    }

    public String getName() {
        return this.mName;
    }

    public String getNeedShipping() {
        return this.mNeedShipping;
    }

    public String getParentId() {
        return this.mParentId;
    }

    public double getPrice() {
        return this.mPrice;
    }

    public String getProductType() {
        return this.mProductType;
    }

    public String getPromoText() {
        return this.mPromoText;
    }

    public String getPurity() {
        return this.purity;
    }

    public String getRedeemText() {
        return this.mRedeemText;
    }

    public String getReturnPolicyText() {
        return this.returnPolicyText;
    }

    public String getThumbnail() {
        return this.mThumnail;
    }

    public String getThumnailBase64() {
        return this.mThumnailBase64;
    }

    public String getURL() {
        return this.mURL;
    }

    public String getVertical() {
        return this.mVertical;
    }

    public long getVerticalId() {
        return this.mVerticalId;
    }

    public void setAttributes(CJRAttributes cJRAttributes) {
        this.mAttributes = cJRAttributes;
    }

    public void setDiscountedPrice(double d10) {
        this.discountedPrice = d10;
    }

    public void setPurity(String str) {
        this.purity = str;
    }

    public void setRedeemText(String str) {
        this.mRedeemText = str;
    }

    public void setThumbnail(String str) {
        this.mThumnail = str;
    }
}
