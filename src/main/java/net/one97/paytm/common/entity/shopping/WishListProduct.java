package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class WishListProduct implements IJRDataModel {

    @SerializedName("attributes_dim")
    private HashMap<String, String> attributeNames = new HashMap<>(0);

    @SerializedName("attributes_dim_values")
    private HashMap<String, String> attributeSeletedValues = new HashMap<>(0);

    @SerializedName("brand")
    private String brand;

    @SerializedName("discount")
    private String discount;

    @SerializedName("image_url")
    private String imageUrl;

    @SerializedName("is_in_stock")
    public boolean isInStock;

    @SerializedName("item_id")
    private String mItemId;

    @SerializedName("name")
    private String mName;

    @SerializedName("parent_id")
    private String mParentID;

    @SerializedName("mrp")
    private String mrp;

    @SerializedName("offer_url")
    private String offerUrl;

    @SerializedName("price")
    private String price;

    @SerializedName("product_id")
    private String productId;

    @SerializedName("product_type")
    private int productType;

    @SerializedName("shareurl")
    private String shareUrl;

    @SerializedName("url")
    private String url;

    public HashMap<String, String> getAttributeNames() {
        return this.attributeNames;
    }

    public HashMap<String, String> getAttributeSeletedValues() {
        return this.attributeSeletedValues;
    }

    public String getBrand() {
        return this.brand;
    }

    public String getDiscount() {
        return this.discount;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getMrp() {
        return this.mrp;
    }

    public String getName() {
        return this.mName;
    }

    public String getOfferUrl() {
        return this.offerUrl;
    }

    public String getParentID() {
        return this.mParentID;
    }

    public String getPrice() {
        return this.price;
    }

    public String getProductId() {
        return this.productId;
    }

    public int getProductType() {
        return this.productType;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getUrl() {
        return this.url;
    }

    public String getmItemId() {
        return this.mItemId;
    }

    public boolean isInStock() {
        return this.isInStock;
    }
}
