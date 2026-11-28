package net.one97.paytm.dynamic.module.mall.communicator.entity;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRHomePageItem extends CJRItem implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("affilaiteID")
    private String affilaiteID;

    @SerializedName("cstItemId")
    private String cstItemId;

    @SerializedName("cstOrderId")
    private String cstOrderId;

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("featureType")
    private String featureType;

    @SerializedName(SFMiYa.EXTRA_LAYOUT_TYPE)
    private String layoutType;

    @SerializedName(Item.KEY_ACTUAL_PRICE)
    private float mActualPrice;

    @SerializedName("brand")
    private String mBrand;

    @SerializedName("mCategoryId")
    private String mCategoryId;

    @SerializedName("mContainerInstanceID")
    public String mContainerInstanceID;

    @SerializedName("mDeepLinking")
    private boolean mDeepLinking;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    public String mDescription;

    @SerializedName("discount")
    public String mDiscount;

    @SerializedName("mGTMListName")
    public String mGTMListName;

    @SerializedName("mGTMPosition")
    public int mGTMPosition;

    @SerializedName("image_url")
    public String mImageUrl;

    @SerializedName("img_height")
    public String mImgHeight;

    @SerializedName("img_width")
    public String mImgWidth;

    @SerializedName("mIsFromSearch")
    private boolean mIsFromSearch;

    @SerializedName("stock")
    public boolean mIsInStock;

    @SerializedName("id")
    private String mItemID;

    @SerializedName("label")
    private String mLabel;

    @SerializedName("name")
    public String mName;

    @SerializedName("offer_price")
    private float mOfferPrice;

    @SerializedName(Item.KEY_TAG)
    private String mOfferTag;

    @SerializedName("mOrigin")
    private String mOrigin;

    @SerializedName("parent_id")
    public String mParentId;

    @SerializedName("price")
    public String mPrice;

    @SerializedName("mPushCashAdd")
    private String mPushCashAdd;

    @SerializedName("mPushComment")
    private String mPushComment;

    @SerializedName("mPushProductId")
    private String mPushProductId;

    @SerializedName("mPushPromoCode")
    private String mPushPromoCode;

    @SerializedName("mPushQuantity")
    private String mPushQuantity;

    @SerializedName("mPushRecipient")
    private String mPushRecipient;

    @SerializedName("mPushShowPopup")
    private boolean mPushShowPopup;

    @SerializedName("mPushUtmSource")
    private String mPushUtmSource;

    @SerializedName("mPushWalletCode")
    private String mPushWalletCode;

    @SerializedName("mQueryString")
    private String mQueryString;

    @SerializedName("rating")
    public float mRating;

    @SerializedName("mSearcKey")
    private String mSearcKey;

    @SerializedName("mSearchABValue")
    public String mSearchABValue;

    @SerializedName("mSearchCategory")
    public String mSearchCategory;

    @SerializedName("mSearchResultType")
    public String mSearchResultType;

    @SerializedName("mSearchTerm")
    public String mSearchTerm;

    @SerializedName("mSearchType")
    public String mSearchType;

    @SerializedName("mSearchUrl")
    private String mSearchUrl;

    @SerializedName("source")
    private String mSource;

    @SerializedName("status")
    public String mStatus;

    @SerializedName("mTab")
    private String mTab;

    @SerializedName("url")
    public String mUrl;

    @SerializedName("url_type")
    public String mUrlType;

    @SerializedName("mUtmCampaign")
    private String mUtmCampaign;

    @SerializedName("mUtmContent")
    private String mUtmContent;

    @SerializedName("mUtmMedium")
    private String mUtmMedium;

    @SerializedName("mUtmTerm")
    private String mUtmTerm;

    @SerializedName("mVibeArticleId")
    private String mVibeArticleId;

    @SerializedName("mVibeCategory")
    private String mVibeCategory;

    @SerializedName("mWidgetPosition")
    private int mWidgetPosition;

    @SerializedName("seourl")
    public String mseourl;

    @SerializedName("position")
    public int position;

    @SerializedName("qRCodeId")
    private String qRCodeId;

    @SerializedName("qRCodeOrderId")
    private String qRCodeOrderId;

    @SerializedName("sourceName")
    private String sourceName;

    @SerializedName("timestamp")
    private String timestamp;

    @SerializedName("vertical_id")
    private String verticalid;

    @SerializedName("mListId")
    private String mListId = "";

    @SerializedName("sourceInfo")
    private Map<String, Object> sourceInfo = null;

    @SerializedName("deeplinkType")
    private int deeplinkType = -1;

    @SerializedName("mTitle")
    private String mTitle = "";

    @SerializedName("featuretype")
    private String mPushFeatureType = "";

    @SerializedName("isFromReqDelivery")
    private boolean isFromReqDelivery = false;

    public float getActualPrice() {
        return this.mActualPrice;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getBrand() {
        return this.mBrand;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getCategoryId() {
        return this.mCategoryId;
    }

    public String getCstItemId() {
        return this.cstItemId;
    }

    public String getCstOrderId() {
        return this.cstOrderId;
    }

    public String getDeeplink() {
        return this.deeplink;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public String getDiscountPercent() {
        return this.mDiscount;
    }

    public String getImageUrl() {
        return this.mImageUrl;
    }

    public boolean getIsInStock() {
        return this.mIsInStock;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getItemID() {
        return this.mItemID;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getLabel() {
        return this.mLabel;
    }

    public String getListId() {
        return this.mListId;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem, net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return this.mName;
    }

    public float getOfferPrice() {
        return this.mOfferPrice;
    }

    public String getOfferTag() {
        return this.mOfferTag;
    }

    public String getOrigin() {
        return this.mOrigin;
    }

    public String getPrice() {
        String str = this.mPrice;
        if (str != null && !str.contains("Rs")) {
            this.mPrice = "Rs " + this.mPrice;
        }
        return this.mPrice;
    }

    public String getProductImgHeight() {
        return this.mImgHeight;
    }

    public String getProductImgWidth() {
        return this.mImgWidth;
    }

    public String getQueryString() {
        return this.mQueryString;
    }

    public float getRating() {
        return this.mRating;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getSearchCategory() {
        return this.mSearchCategory;
    }

    public String getSearchKey() {
        return this.mSearcKey;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getSearchResultType() {
        return this.mSearchResultType;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getSearchTerm() {
        return this.mSearchTerm;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getSearchType() {
        return this.mSearchType;
    }

    public String getSearchUrl() {
        return this.mSearchUrl;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getSource() {
        return this.mSource;
    }

    public Map<String, Object> getSourceInfo() {
        return this.sourceInfo;
    }

    public String getStatus() {
        return this.mStatus;
    }

    public String getTitle() {
        return this.mTitle;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getURL() {
        String str = this.mUrl;
        return str == null ? this.mseourl : str;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getURLType() {
        return this.mUrlType;
    }

    public String getUtmSource() {
        return this.mPushUtmSource;
    }

    public String getVerticalid() {
        return this.verticalid;
    }

    public String getmVibeArticleId() {
        return this.mVibeArticleId;
    }

    public String getmVibeCategory() {
        return this.mVibeCategory;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public String getrootID() {
        return this.mParentId;
    }

    public boolean isDeepLinking() {
        return this.mDeepLinking;
    }

    public boolean isFromFromSearch() {
        return this.mIsFromSearch;
    }

    public boolean isFromReqDelivery() {
        return this.isFromReqDelivery;
    }

    public void setAffilaiteID(String str) {
        this.affilaiteID = str;
    }

    public void setCategoryId(String str) {
        this.mCategoryId = str;
    }

    public void setCstItemId(String str) {
        this.cstItemId = str;
    }

    public void setCstOrderId(String str) {
        this.cstOrderId = str;
    }

    public void setDeepLinking(boolean z10) {
        this.mDeepLinking = z10;
    }

    public void setDeeplink(String str) {
        this.deeplink = str;
    }

    public void setDeeplinkType(int i10) {
        this.deeplinkType = i10;
    }

    public void setFeatureType(String str) {
        this.featureType = str;
    }

    public void setImageUrl(String str) {
        this.mImageUrl = str;
    }

    public void setIsFromSearch(boolean z10) {
        this.mIsFromSearch = z10;
    }

    public void setItemID(String str) {
        this.mItemID = str;
    }

    public void setLabel(String str) {
        this.mLabel = str;
    }

    public void setLayoutType(String str) {
        this.layoutType = str;
    }

    public void setListId(String str) {
        this.mListId = str;
    }

    public void setListName(String str) {
        this.mGTMListName = str;
    }

    public void setListPosition(int i10) {
        this.mGTMPosition = i10;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setOrigin(String str) {
        this.mOrigin = str;
    }

    public void setParentId(String str) {
        this.mParentId = str;
    }

    public void setPushCashAdd(String str) {
        this.mPushCashAdd = str;
    }

    public void setPushComment(String str) {
        this.mPushComment = str;
    }

    public void setPushFeatureType(String str) {
        this.mPushFeatureType = str;
    }

    public void setPushProductId(String str) {
        this.mPushProductId = str;
    }

    public void setPushPromoCode(String str) {
        this.mPushPromoCode = str;
    }

    public void setPushQuantity(String str) {
        this.mPushQuantity = str;
    }

    public void setPushRecipient(String str) {
        this.mPushRecipient = str;
    }

    public void setPushShowPopup(boolean z10) {
        this.mPushShowPopup = z10;
    }

    public void setPushUtmSource(String str) {
        this.mPushUtmSource = str;
    }

    public void setPushWalletCode(String str) {
        this.mPushWalletCode = str;
    }

    public void setSearcKey(String str) {
        this.mSearcKey = str;
    }

    public void setSearchABValue(String str) {
        this.mSearchABValue = str;
    }

    public void setSearchCategory(String str) {
        this.mSearchCategory = str;
    }

    public void setSearchResultType(String str) {
        this.mSearchResultType = str;
    }

    public void setSearchTerm(String str) {
        this.mSearchTerm = str;
    }

    public void setSearchType(String str) {
        this.mSearchType = str;
    }

    public void setSearchUrl(String str) {
        this.mSearchUrl = str;
    }

    public void setSource(String str) {
        this.mSource = str;
    }

    public void setSourceInfo(Map<String, Object> map) {
        this.sourceInfo = map;
    }

    public void setSourceName(String str) {
        this.sourceName = str;
    }

    public void setTab(String str) {
        this.mTab = str;
    }

    public void setTimestamp(String str) {
        this.timestamp = str;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    @Override // net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem
    public void setUrl(String str) {
        this.mUrl = str;
    }

    public void setUrlType(String str) {
        this.mUrlType = str;
    }

    public void setUtmCampaign(String str) {
        this.mUtmCampaign = str;
    }

    public void setUtmContent(String str) {
        this.mUtmContent = str;
    }

    public void setUtmMedium(String str) {
        this.mUtmMedium = str;
    }

    public void setUtmTerm(String str) {
        this.mUtmTerm = str;
    }

    public void setVerticalid(String str) {
        this.verticalid = str;
    }

    public void setWidgetPosition(int i10) {
        this.mWidgetPosition = i10;
    }

    public void setmContainerInstanceID(String str) {
        this.mContainerInstanceID = str;
    }

    public void setmVibeArticleId(String str) {
        this.mVibeArticleId = str;
    }

    public void setmVibeCategory(String str) {
        this.mVibeCategory = str;
    }

    public void setqRCodeId(String str) {
        this.qRCodeId = str;
    }

    public void setqRCodeOrderId(String str) {
        this.qRCodeOrderId = str;
    }
}
