package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class Item implements Serializable {

    @SerializedName("brandId")
    private String brandId;

    @SerializedName("categoryList")
    private List<String> categoryList;

    @SerializedName("discoverability")
    private String discoverability;

    @SerializedName(SFMiYa.CODE_TYPE_EAN)
    private Object ean;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3962id;

    @SerializedName("isEmiEnabled")
    private Boolean isEmiEnabled;

    @SerializedName("isPhysical")
    private Boolean isPhysical;

    @SerializedName("isStandardEmi")
    private Object isStandardEmi;

    @SerializedName("listingPrice")
    private Object listingPrice;

    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private String merchantId;

    @SerializedName("model")
    private String model;

    @SerializedName(SDKConstants.KEY_OFFER_DETAILS)
    private OfferDetailsOuter offerDetails;

    @SerializedName(SDKConstants.KEY_ORIGINAL_PRICE)
    private Double originalPrice;

    @SerializedName("price")
    private String price;

    @SerializedName(SFMiYa.FAV_PRODUCT_ID)
    private String productId;

    @SerializedName("quantity")
    private String quantity;

    @SerializedName(SFMiYa.CST_NEW_FLOW_VERTICAL_ID)
    private String verticalId;

    public String getBrandId() {
        return this.brandId;
    }

    public List<String> getCategoryList() {
        return this.categoryList;
    }

    public String getDiscoverability() {
        return this.discoverability;
    }

    public Object getEan() {
        return this.ean;
    }

    public String getId() {
        return this.f3962id;
    }

    public Boolean getIsEmiEnabled() {
        return this.isEmiEnabled;
    }

    public Object getIsStandardEmi() {
        return this.isStandardEmi;
    }

    public Object getListingPrice() {
        return this.listingPrice;
    }

    public String getMerchantId() {
        return this.merchantId;
    }

    public String getModel() {
        return this.model;
    }

    public OfferDetailsOuter getOfferDetails() {
        return this.offerDetails;
    }

    public Double getOriginalPrice() {
        return this.originalPrice;
    }

    public Boolean getPhysical() {
        return this.isPhysical;
    }

    public String getPrice() {
        return this.price;
    }

    public String getProductId() {
        return this.productId;
    }

    public String getQuantity() {
        return this.quantity;
    }

    public String getVerticalId() {
        return this.verticalId;
    }

    public void setBrandId(String str) {
        this.brandId = str;
    }

    public void setCategoryList(List<String> list) {
        this.categoryList = list;
    }

    public void setDiscoverability(String str) {
        this.discoverability = str;
    }

    public void setEan(Object obj) {
        this.ean = obj;
    }

    public void setId(String str) {
        this.f3962id = str;
    }

    public void setIsEmiEnabled(Boolean bool) {
        this.isEmiEnabled = bool;
    }

    public void setIsStandardEmi(Object obj) {
        this.isStandardEmi = obj;
    }

    public void setListingPrice(Object obj) {
        this.listingPrice = obj;
    }

    public void setMerchantId(String str) {
        this.merchantId = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setOfferDetails(OfferDetailsOuter offerDetailsOuter) {
        this.offerDetails = offerDetailsOuter;
    }

    public void setOriginalPrice(Double d10) {
        this.originalPrice = d10;
    }

    public void setPhysical(Boolean bool) {
        this.isPhysical = bool;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public void setProductId(String str) {
        this.productId = str;
    }

    public void setQuantity(String str) {
        this.quantity = str;
    }

    public void setVerticalId(String str) {
        this.verticalId = str;
    }
}
