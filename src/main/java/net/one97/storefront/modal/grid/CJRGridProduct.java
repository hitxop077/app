package net.one97.storefront.modal.grid;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRGridProduct implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName(Item.KEY_ACTUAL_PRICE)
    private String actualPrice;

    @SerializedName("add_to_cart")
    private int addToCart;
    private String affiliateID;

    @SerializedName("ancestors")
    private List<CJRAncestor> ancestors;

    @SerializedName("attributes")
    private Attribute attribute;

    @SerializedName("brand")
    private String brand;
    private String deeplink;

    @SerializedName("discount")
    private String discountPercent;

    @SerializedName("offer_price")
    private String discountedPrice;

    @SerializedName("ga_data")
    private Map<String, Object> gaData;

    @SerializedName("image_data")
    private String imageData;

    @SerializedName("img_height")
    private String imageHeight;

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("img_width")
    private String imageWidth;

    @SerializedName("stock")
    private boolean inStock;
    private boolean isPromoRemoved;
    private boolean itemViewed;

    @SerializedName("location_score")
    private double locationScore;
    private String mAncestorID;

    @SerializedName("avg_rating")
    public String mAvgRating;

    @SerializedName("grid_badges")
    private List<GridBadges> mBadges;
    private String mContainerInstanceID;
    private boolean mHasVisibleDetails;
    private boolean mIsAdded;
    private boolean mIsExpanded;
    private boolean mIsSelect;
    private String mListName;
    private int mListPosition;

    @SerializedName(SFMiYa.OFFER_URL)
    private String mOfferURL;

    @SerializedName(SFMiYa.INTENT_OFFER_LIST)
    private List<PromoData> mPromoData;
    private String mSearchABValue;
    private String mSearchCategory;
    private String mSearchResultType;
    private String mSearchTerm;
    private String mSearchType;
    private String mSelectedPromo;
    private String mSelectedPromoCashBack;
    private String mSelectedPromoMSg;

    @SerializedName("seourl")
    private String mSeoUrl;

    @SerializedName("total_ratings")
    public String mTotalrating;

    @SerializedName("vertical_id")
    private String mVerticalId;

    @SerializedName("merchant_id")
    private int merchantId;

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

    @SerializedName("pla_tracking_id")
    private String plaTrackingId;

    @SerializedName("points_price")
    private String pointsPrice;

    @SerializedName("product_id")
    private String productID;

    @SerializedName("product_type")
    private String productType;

    @SerializedName("promo_text")
    private String promoText;
    private String qrCodeID;
    private String qrCodeOrderID;

    @SerializedName(SFConstants.RENDER_URL)
    private String renderUrl;

    @SerializedName("short_desc")
    private String shortDesc;

    @SerializedName("show_brand")
    public boolean showBrand;

    @SerializedName("source")
    private String source;

    @SerializedName("sponsored")
    private boolean sponsored;
    private String timeStamp;

    @SerializedName("url")
    private String url;

    @SerializedName("url_type")
    private String urlType;

    @SerializedName(SFMiYa.UTILITY_KEY_VARIANTS)
    private Variant variant;
    private String variantValue;

    @SerializedName("long_rich_desc")
    private List<CJRLongRichDesc> longRichDesc = new ArrayList();
    private String mItemBgColor = "#FFFFFFFF";

    @SerializedName("max_quantity")
    private int maxQuantity = 10;
    private int addedQuantity = 1;
    private boolean isAddToCartShow = true;

    @SerializedName("source_info")
    private Map<String, Object> sourceInfo = null;
    private String mListId = "";
    private Boolean isAddedtoGA = Boolean.FALSE;
    private boolean isLocked = false;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Attribute implements Serializable {

        @SerializedName("capacity")
        private String capacity;

        @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
        private String description;

        @SerializedName("h5_url")
        private String h5DeeplinkUrl;

        @SerializedName("locked_image")
        private String lockedImage;

        @SerializedName("points_price")
        private String pointsPrice;

        @SerializedName(SFMiYa.PRODUCT_IMAGE_URL)
        private String productImageUrl;

        @SerializedName("product_tier")
        private String productTier;

        @SerializedName("product_grid_subtitle")
        private String product_grid_subtitle;

        @SerializedName("product_grid_title")
        private String product_grid_title;

        @SerializedName("product_grid_title_strikethrough")
        private String product_grid_title_strikethrough;

        @SerializedName("set_contents")
        private String setContents;

        @SerializedName("type")
        private String type;

        @SerializedName("veg_or_non_Veg")
        private String vegNonveg;

        public String getCapacity() {
            return this.capacity;
        }

        public String getDescription() {
            return this.description;
        }

        public String getH5DeeplinkUrl() {
            return this.h5DeeplinkUrl;
        }

        public String getLockedImage() {
            return this.lockedImage;
        }

        public String getPointsPrice() {
            return this.pointsPrice;
        }

        public String getProductImageUrl() {
            return this.productImageUrl;
        }

        public String getProductTier() {
            return this.productTier;
        }

        public String getProduct_grid_subtitle() {
            return this.product_grid_subtitle;
        }

        public String getProduct_grid_title() {
            return this.product_grid_title;
        }

        public String getProduct_grid_title_strikethrough() {
            return this.product_grid_title_strikethrough;
        }

        public String getSetContents() {
            return this.setContents;
        }

        public String getType() {
            return this.type;
        }

        public String getVegNonveg() {
            return this.vegNonveg;
        }

        public void setCapacity(String str) {
            this.capacity = str;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setH5DeeplinkUrl(String str) {
            this.h5DeeplinkUrl = str;
        }

        public void setLockedImage(String str) {
            this.lockedImage = str;
        }

        public void setPointsPrice(String str) {
            this.pointsPrice = str;
        }

        public void setProductImageUrl(String str) {
            this.productImageUrl = str;
        }

        public void setProductTier(String str) {
            this.productTier = str;
        }

        public void setProduct_grid_subtitle(String str) {
            this.product_grid_subtitle = str;
        }

        public void setProduct_grid_title(String str) {
            this.product_grid_title = str;
        }

        public void setProduct_grid_title_strikethrough(String str) {
            this.product_grid_title_strikethrough = str;
        }

        public void setSetContents(String str) {
            this.setContents = str;
        }

        public void setType(String str) {
            this.type = str;
        }

        public void setVegNonveg(String str) {
            this.vegNonveg = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static class CJROffer implements Serializable {

        @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
        private String icon;

        @SerializedName("singleRedemptionValue")
        private int singleRedemptionValue;

        @SerializedName("text")
        private String text;

        @SerializedName("title")
        private String title;

        @SerializedName("type")
        private String type;

        public String getIcon() {
            return this.icon;
        }

        public int getSingleRedemptionValue() {
            return this.singleRedemptionValue;
        }

        public String getText() {
            return this.text;
        }

        public String getTitle() {
            return this.title;
        }

        public String getType() {
            return this.type;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setSingleRedemptionValue(int i10) {
            this.singleRedemptionValue = i10;
        }

        public void setText(String str) {
            this.text = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setType(String str) {
            this.type = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Dimension implements Serializable {

        @SerializedName("count")
        private int count;

        @SerializedName("label")
        private String label;

        public int getCount() {
            return this.count;
        }

        public String getLabel() {
            return this.label;
        }

        public void setCount(int i10) {
            this.count = i10;
        }

        public void setLabel(String str) {
            this.label = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static class GridBadges implements Serializable {

        @SerializedName(SFConstants.ISV_IMG_URL)
        private String mImageUrl;

        @SerializedName("text")
        private String mText;

        @SerializedName("type")
        private String mType;

        public String getmImageUrl() {
            return this.mImageUrl;
        }

        public String getmText() {
            return this.mText;
        }

        public String getmType() {
            return this.mType;
        }

        public void setmImageUrl(String str) {
            this.mImageUrl = str;
        }

        public void setmText(String str) {
            this.mText = str;
        }

        public void setmType(String str) {
            this.mType = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static class PromoData implements Serializable {

        @SerializedName("isFlashCode")
        private boolean isFlashSale;

        @SerializedName("cashback")
        private String mCashBack;

        @SerializedName("offerText")
        private String mOfferText;

        @SerializedName("code")
        private String mPromoCode;

        @SerializedName("offer")
        private CJROffer offer;

        @SerializedName("offer_v1")
        private CJROfferV1 offerV1;

        public String getCashBack() {
            return this.mCashBack;
        }

        public CJROffer getOffer() {
            return this.offer;
        }

        public String getOfferText() {
            return this.mOfferText;
        }

        public CJROfferV1 getOfferV1() {
            return this.offerV1;
        }

        public String getPromoCode() {
            return this.mPromoCode;
        }

        public boolean isFlashSale() {
            return this.isFlashSale;
        }

        public void setFlashSale(boolean z10) {
            this.isFlashSale = z10;
        }

        public void setOffer(CJROffer cJROffer) {
            this.offer = cJROffer;
        }

        public void setOfferV1(CJROfferV1 cJROfferV1) {
            this.offerV1 = cJROfferV1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Variant implements Serializable {

        @SerializedName("dimensions")
        private List<Dimension> dimensions;

        @SerializedName("items")
        private List<CJRGridProduct> items;

        public List<Dimension> getDimensions() {
            return this.dimensions;
        }

        public List<CJRGridProduct> getItems() {
            return this.items;
        }

        public void setDimensions(List<Dimension> list) {
            this.dimensions = list;
        }

        public void setItems(List<CJRGridProduct> list) {
            this.items = list;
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

    public Boolean getAddedtoGA() {
        return this.isAddedtoGA;
    }

    public String getAffiliateID() {
        return this.affiliateID;
    }

    public String getAncestorID() {
        return this.mAncestorID;
    }

    public List<CJRAncestor> getAncestors() {
        return this.ancestors;
    }

    public Attribute getAttribute() {
        return this.attribute;
    }

    public String getBrand() {
        return this.brand;
    }

    public String getCategoryId() {
        return null;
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

    public Map<String, Object> getGaData() {
        return this.gaData;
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

    public boolean getIsLocked() {
        return this.isLocked;
    }

    public String getItemBgColor() {
        return this.mItemBgColor;
    }

    public String getItemID() {
        return null;
    }

    public String getLabel() {
        return null;
    }

    public String getListId() {
        return this.mListId;
    }

    public String getListName() {
        return this.mListName;
    }

    public int getListPosition() {
        return this.mListPosition;
    }

    public double getLocationScore() {
        return this.locationScore;
    }

    public List<CJRLongRichDesc> getLongRichDesc() {
        return this.longRichDesc;
    }

    public int getMaxQuantity() {
        return this.maxQuantity;
    }

    public int getMerchantId() {
        return this.merchantId;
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

    public String getName() {
        return this.name;
    }

    public String getOfferTag() {
        return this.offerTag;
    }

    public String getOfferURL() {
        return this.mOfferURL;
    }

    public String getParentId() {
        return this.parentId;
    }

    public String getPlaTrackingId() {
        return this.plaTrackingId;
    }

    public String getPointsPrice() {
        return this.pointsPrice;
    }

    public String getProductID() {
        return this.productID;
    }

    public List<PromoData> getPromoData() {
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

    public List<CJRRelatedCategory> getRelatedCategories() {
        return Collections.EMPTY_LIST;
    }

    public String getRenderUrl() {
        return this.renderUrl;
    }

    public String getSearchABValue() {
        return this.mSearchABValue;
    }

    public String getSearchCategory() {
        return this.mSearchCategory;
    }

    public String getSearchResultType() {
        return this.mSearchResultType;
    }

    public String getSearchTerm() {
        return this.mSearchTerm;
    }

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

    public String getSeoUrl() {
        return this.mSeoUrl;
    }

    public String getShortDesc() {
        return this.shortDesc;
    }

    public String getSource() {
        return this.source;
    }

    public Map<String, Object> getSourceInfo() {
        return this.sourceInfo;
    }

    public String getTimeStamp() {
        return this.timeStamp;
    }

    public String getUrl() {
        String str = this.url;
        return str == null ? this.mSeoUrl : str;
    }

    public String getUrlType() {
        return this.urlType;
    }

    public Variant getVariant() {
        return this.variant;
    }

    public String getVariantValue() {
        return this.variantValue;
    }

    public String getVerticalId() {
        return this.mVerticalId;
    }

    public String getmAvgRating() {
        return this.mAvgRating;
    }

    public List<GridBadges> getmBadges() {
        return this.mBadges;
    }

    public String getmContainerInstanceID() {
        return this.mContainerInstanceID;
    }

    public String getmTotalrating() {
        return this.mTotalrating;
    }

    public boolean isAddToCartShow() {
        return this.isAddToCartShow;
    }

    public boolean isDiscounted() {
        try {
            return Double.parseDouble(this.discountPercent) > 0.0d;
        } catch (NumberFormatException unused) {
            return false;
        }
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

    public boolean isShowBrand() {
        return this.showBrand;
    }

    public boolean isSponsored() {
        return this.sponsored;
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

    public void setAddedtoGA(Boolean bool) {
        this.isAddedtoGA = bool;
    }

    public void setAffiliateID(String str) {
        this.affiliateID = str;
    }

    public void setAncestorID(String str) {
        this.mAncestorID = str;
    }

    public void setAncestors(List<CJRAncestor> list) {
        this.ancestors = list;
    }

    public void setAttribute(Attribute attribute) {
        this.attribute = attribute;
    }

    public void setBrand(String str) {
        this.brand = str;
    }

    public void setDeeplink(String str) {
        this.deeplink = str;
    }

    public void setDiscountPercent(String str) {
        this.discountPercent = str;
    }

    public void setDiscountedPrice(String str) {
        this.discountedPrice = str;
    }

    public void setGaData(Map<String, Object> map) {
        this.gaData = map;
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

    public void setIsLocked(boolean z10) {
        this.isLocked = z10;
    }

    public void setItemViewed() {
        this.itemViewed = true;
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

    public void setLongRichDesc(List<CJRLongRichDesc> list) {
        this.longRichDesc = list;
    }

    public void setMerchantId(int i10) {
        this.merchantId = i10;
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

    public void setPlaTrackingId(String str) {
        this.plaTrackingId = str;
    }

    public void setPointsPrice(String str) {
        this.pointsPrice = str;
    }

    public void setProductID(String str) {
        this.productID = str;
    }

    public void setPromoData(List<PromoData> list) {
        this.mPromoData = list;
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

    public void setRenderUrl(String str) {
        this.renderUrl = str;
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

    public void setSelectedPromo(String str) {
        this.mSelectedPromo = str;
    }

    public void setSelectedPromoCashBack(String str) {
        this.mSelectedPromoCashBack = str;
    }

    public void setSelectedPromoMSg(String str) {
        this.mSelectedPromoMSg = str;
    }

    public void setSeoUrl(String str) {
        this.mSeoUrl = str;
    }

    public void setShortDesc(String str) {
        this.shortDesc = str;
    }

    public void setShowBrand(boolean z10) {
        this.showBrand = z10;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setSourceInfo(Map<String, Object> map) {
        this.sourceInfo = map;
    }

    public void setSponsored(boolean z10) {
        this.sponsored = z10;
    }

    public void setTimeStamp(String str) {
        this.timeStamp = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUrlType(String str) {
        this.urlType = str;
    }

    public void setVariant(Variant variant) {
        this.variant = variant;
    }

    public void setVariantValue(String str) {
        this.variantValue = str;
    }

    public void setVerticalId(String str) {
        this.mVerticalId = str;
    }

    public void setmAvgRating(String str) {
        this.mAvgRating = str;
    }

    public void setmBadges(List<GridBadges> list) {
        this.mBadges = list;
    }

    public void setmContainerInstanceID(String str) {
        this.mContainerInstanceID = str;
    }

    public void setmIsSelect(boolean z10) {
        this.mIsSelect = z10;
    }

    public void setmTotalrating(String str) {
        this.mTotalrating = str;
    }
}
