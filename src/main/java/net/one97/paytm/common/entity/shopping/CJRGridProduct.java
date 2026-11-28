package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Map;
import net.one97.paytm.common.entity.CJRItem;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRGridProduct extends CJRItem {
    private static final long serialVersionUID = 1;

    @SerializedName(Item.KEY_ACTUAL_PRICE)
    private String actualPrice;

    @SerializedName("add_to_cart")
    private int addToCart;

    @SerializedName(SFMiYa.AFFILIATE_ID)
    private String affiliateID;

    @SerializedName("brand")
    private String brand;

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("discount")
    private String discountPercent;

    @SerializedName("offer_price")
    private String discountedPrice;

    @SerializedName("image_data")
    private String imageData;

    @SerializedName("img_height")
    private String imageHeight;

    @SerializedName("image_url")
    private String imageUrl;

    @SerializedName("img_width")
    private String imageWidth;

    @SerializedName("stock")
    private boolean inStock;

    @SerializedName(SFMiYa.KEY_IS_DELETED)
    private boolean isDeleted;

    @SerializedName("isPromoRemoved")
    private boolean isPromoRemoved;

    @SerializedName("itemViewed")
    private boolean itemViewed;

    @SerializedName("jsonValue")
    private String jsonValue;

    @SerializedName("updated_at")
    private String lastUpdatedAt;

    @SerializedName("location_score")
    private double locationScore;

    @SerializedName("mAncestorID")
    private String mAncestorID;

    @SerializedName("mContainerInstanceID")
    private String mContainerInstanceID;

    @SerializedName("mHasVisibleDetails")
    private boolean mHasVisibleDetails;

    @SerializedName("mIsAdded")
    private boolean mIsAdded;

    @SerializedName("mIsExpanded")
    private boolean mIsExpanded;

    @SerializedName("mIsSelect")
    private boolean mIsSelect;

    @SerializedName("mListName")
    private String mListName;

    @SerializedName("mListPosition")
    private int mListPosition;

    @SerializedName(SFMiYa.OFFER_URL)
    private String mOfferURL;

    @SerializedName("mSearchABValue")
    private String mSearchABValue;

    @SerializedName("mSearchCategory")
    private String mSearchCategory;

    @SerializedName("mSearchResultType")
    private String mSearchResultType;

    @SerializedName("mSearchTerm")
    private String mSearchTerm;

    @SerializedName("mSearchType")
    private String mSearchType;

    @SerializedName("mSelectedPromo")
    private String mSelectedPromo;

    @SerializedName("mSelectedPromoCashBack")
    private String mSelectedPromoCashBack;

    @SerializedName("mSelectedPromoMSg")
    private String mSelectedPromoMSg;

    @SerializedName("vertical_id")
    private String mVerticalId;

    @SerializedName("merchant_name")
    private String merchantName;

    @SerializedName("message")
    private CJRTermsAndConditions message;

    @SerializedName("min_quantity")
    private int minPurchaseQuantity;

    @SerializedName("offers_more")
    private int moreOfferCount;

    @SerializedName("name")
    private String name;

    @SerializedName(Item.KEY_TAG)
    private String offerTag;

    @SerializedName("parent_id")
    private String parentId;

    @SerializedName("product_id")
    private String productID;

    @SerializedName("product_type")
    private String productType;

    @SerializedName("promo_text")
    private String promoText;

    @SerializedName("qrCodeID")
    private String qrCodeID;

    @SerializedName("qrCodeOrderID")
    private String qrCodeOrderID;

    @SerializedName("short_desc")
    private String shortDesc;

    @SerializedName("source")
    private String source;

    @SerializedName("timeStamp")
    private String timeStamp;

    @SerializedName("url")
    private String url;

    @SerializedName("url_type")
    private String urlType;

    @SerializedName("long_rich_desc")
    private ArrayList<CJRLongRichDesc> longRichDesc = new ArrayList<>();

    @SerializedName("mItemBgColor")
    private String mItemBgColor = "#FFFFFFFF";

    @SerializedName("max_quantity")
    private int maxQuantity = 10;

    @SerializedName(SFMiYa.INTENT_OFFER_LIST)
    private ArrayList<PromoData> mPromoData = new ArrayList<>();

    @SerializedName("addedQuantity")
    private int addedQuantity = 1;

    @SerializedName("isAddToCartShow")
    private boolean isAddToCartShow = true;

    @SerializedName("mDealError")
    private String mDealError = "";

    @SerializedName("isSelected")
    private boolean isSelected = false;

    @SerializedName("hasBorder")
    private boolean hasBorder = false;

    @SerializedName("sourceInfo")
    private Map<String, Object> sourceInfo = null;

    @SerializedName("mListId")
    private String mListId = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static class PromoData implements IJRDataModel {

        @SerializedName("cashback")
        private String mCashBack;

        @SerializedName("offerText")
        private String mOfferText;

        @SerializedName("code")
        private String mPromoCode;

        public String getCashBack() {
            return this.mCashBack;
        }

        public String getOfferText() {
            return this.mOfferText;
        }

        public String getPromoCode() {
            return this.mPromoCode;
        }
    }

    public String getActualPrice() {
        return this.actualPrice;
    }

    public int getAddToCart() {
        return this.addToCart;
    }

    public int getAddedQuantity() {
        return this.addedQuantity;
    }

    public String getAffiliateID() {
        return this.affiliateID;
    }

    public String getAncestorID() {
        return this.mAncestorID;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getBrand() {
        return this.brand;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getCategoryId() {
        return null;
    }

    public String getDealError() {
        return this.mDealError;
    }

    public String getDeeplink() {
        return this.deeplink;
    }

    public String getDiscountPercent() {
        return this.discountPercent;
    }

    public String getDiscountedPrice() {
        return this.discountedPrice;
    }

    public boolean getHasVisibleDetails() {
        return this.mHasVisibleDetails;
    }

    public String getImageData() {
        return this.imageData;
    }

    public String getImageHeight() {
        return this.imageHeight;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getImageWidth() {
        return this.imageWidth;
    }

    public boolean getIsAdded() {
        return this.mIsAdded;
    }

    public boolean getIsExpanded() {
        return this.mIsExpanded;
    }

    public String getItemBgColor() {
        return this.mItemBgColor;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getItemID() {
        return null;
    }

    public String getJsonValue() {
        return this.jsonValue;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getLabel() {
        return null;
    }

    public String getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getListId() {
        return this.mListId;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getListName() {
        return this.mListName;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public int getListPosition() {
        return this.mListPosition;
    }

    public double getLocationScore() {
        return this.locationScore;
    }

    public ArrayList<CJRLongRichDesc> getLongRichDesc() {
        return this.longRichDesc;
    }

    public int getMaxQuantity() {
        return this.maxQuantity;
    }

    public String getMerchantName() {
        return this.merchantName;
    }

    public CJRTermsAndConditions getMessage() {
        return this.message;
    }

    public int getMinPurchaseQuantity() {
        return this.minPurchaseQuantity;
    }

    public int getMoreOfferCount() {
        return this.moreOfferCount;
    }

    @Override // net.one97.paytm.common.entity.CJRItem, net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return this.name;
    }

    public String getOfferTag() {
        return this.offerTag;
    }

    public String getOfferURL() {
        return this.mOfferURL;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getParentID() {
        return this.parentId;
    }

    public String getParentId() {
        return this.parentId;
    }

    public String getProductID() {
        return this.productID;
    }

    public ArrayList<PromoData> getPromoData() {
        return this.mPromoData;
    }

    public String getPromoText() {
        return this.promoText;
    }

    public String getQrCodeID() {
        return this.qrCodeID;
    }

    public String getQrCodeOrderID() {
        return this.qrCodeOrderID;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public ArrayList<CJRRelatedCategory> getRelatedCategories() {
        return null;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getSearchABValue() {
        return this.mSearchABValue;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getSearchCategory() {
        return this.mSearchCategory;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getSearchResultType() {
        return this.mSearchResultType;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getSearchTerm() {
        return this.mSearchTerm;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getSearchType() {
        return this.mSearchType;
    }

    public String getSelectedPromo() {
        return this.mSelectedPromo;
    }

    public String getSelectedPromoCashBack() {
        return this.mSelectedPromoCashBack;
    }

    public String getSelectedPromoMSg() {
        return this.mSelectedPromoMSg;
    }

    public String getShortDesc() {
        return this.shortDesc;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getSource() {
        return this.source;
    }

    public Map<String, Object> getSourceInfo() {
        return this.sourceInfo;
    }

    public String getTimeStamp() {
        return this.timeStamp;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getURL() {
        return this.url;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getURLType() {
        return this.urlType;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUrlType() {
        return this.urlType;
    }

    public String getVerticalId() {
        return this.mVerticalId;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public String getmContainerInstanceID() {
        return this.mContainerInstanceID;
    }

    public boolean isAddToCartShow() {
        return this.isAddToCartShow;
    }

    public boolean isDeleted() {
        return this.isDeleted;
    }

    public boolean isHasBorder() {
        return this.hasBorder;
    }

    public boolean isInStock() {
        return this.inStock;
    }

    public boolean isItemViewed() {
        return this.itemViewed;
    }

    public boolean isPromoRemoved() {
        return this.isPromoRemoved;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public boolean ismIsSelect() {
        return this.mIsSelect;
    }

    public void setActualPrice(String str) {
        this.actualPrice = str;
    }

    public void setAddToCartShow(boolean z10) {
        this.isAddToCartShow = z10;
    }

    public void setAddedQuantity(int i10) {
        this.addedQuantity = i10;
    }

    public void setAffiliateID(String str) {
        this.affiliateID = str;
    }

    public void setAncestorID(String str) {
        this.mAncestorID = str;
    }

    public void setBrand(String str) {
        this.brand = str;
    }

    public void setDealError(String str) {
        this.mDealError = str;
    }

    public void setDeeplink(String str) {
        this.deeplink = str;
    }

    public void setDeleted(boolean z10) {
        this.isDeleted = z10;
    }

    public void setDiscountPercent(String str) {
        this.discountPercent = str;
    }

    public void setDiscountedPrice(String str) {
        this.discountedPrice = str;
    }

    public void setHasBorder(boolean z10) {
        this.hasBorder = z10;
    }

    public void setHasVisibleDetails(boolean z10) {
        this.mHasVisibleDetails = z10;
    }

    public void setImageData(String str) {
        this.imageData = str;
    }

    public void setImageHeight(String str) {
        this.imageHeight = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setImageWidth(String str) {
        this.imageWidth = str;
    }

    public void setInStock(boolean z10) {
        this.inStock = z10;
    }

    public void setIsAdded(boolean z10) {
        this.mIsAdded = z10;
    }

    public void setIsExpanded(boolean z10) {
        this.mIsExpanded = z10;
    }

    public void setItemViewed() {
        this.itemViewed = true;
    }

    public void setJsonValue(String str) {
        this.jsonValue = str;
    }

    public void setLastUpdatedAt(String str) {
        this.lastUpdatedAt = str;
    }

    public void setListId(String str) {
        this.mListId = str;
    }

    public void setListName(String str) {
        this.mListName = str;
    }

    public void setListPosition(int i10) {
        this.mListPosition = i10;
    }

    public void setLongRichDesc(ArrayList<CJRLongRichDesc> arrayList) {
        this.longRichDesc = arrayList;
    }

    public void setMerchantName(String str) {
        this.merchantName = str;
    }

    public void setMessage(CJRTermsAndConditions cJRTermsAndConditions) {
        this.message = cJRTermsAndConditions;
    }

    public void setMoreOfferCount(int i10) {
        this.moreOfferCount = i10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOfferTag(String str) {
        this.offerTag = str;
    }

    public void setParentId(String str) {
        this.parentId = str;
    }

    public void setProductID(String str) {
        this.productID = str;
    }

    public void setPromoRemoved(boolean z10) {
        this.isPromoRemoved = z10;
    }

    public void setPromoText(String str) {
        this.promoText = str;
    }

    public void setQrCodeID(String str) {
        this.qrCodeID = str;
    }

    public void setQrCodeOrderID(String str) {
        this.qrCodeOrderID = str;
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

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public void setSelectedPromo(String str) {
        this.mSelectedPromo = str;
    }

    public void setSelectedPromoCashBack(String str) {
        this.mSelectedPromoCashBack = str;
    }

    public void setSelectedPromoMSg(String str) {
        this.mSelectedPromoMSg = str;
    }

    public void setShortDesc(String str) {
        this.shortDesc = str;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setSourceInfo(Map<String, Object> map) {
        this.sourceInfo = map;
    }

    public void setTimeStamp(String str) {
        this.timeStamp = str;
    }

    @Override // net.one97.paytm.common.entity.CJRItem
    public void setUrl(String str) {
        this.url = str;
    }

    public void setUrlType(String str) {
        this.urlType = str;
    }

    public void setVerticalId(String str) {
        this.mVerticalId = str;
    }

    public void setmContainerInstanceID(String str) {
        this.mContainerInstanceID = str;
    }

    public void setmIsSelect(boolean z10) {
        this.mIsSelect = z10;
    }
}
