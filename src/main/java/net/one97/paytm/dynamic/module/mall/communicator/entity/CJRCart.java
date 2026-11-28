package net.one97.paytm.dynamic.module.mall.communicator.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.shopping.CJRAddress;
import net.one97.paytm.common.entity.shopping.CJRBillingAddress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCart extends IJRPaytmDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("billing_address")
    private CJRBillingAddress billingAddress;

    @SerializedName("gstin")
    private String gstinNumber;

    @SerializedName("has_gstin")
    private boolean hasGstin;

    @SerializedName("address")
    private CJRAddress mAddress;

    @SerializedName("cart_id")
    private String mCartId;

    @SerializedName("cart_items")
    private ArrayList<CJRCartProduct> mCartItems;

    @SerializedName("final_price")
    private String mFinalPrice;

    @SerializedName("product_promise_logo_url")
    private String mPPLogoUrl;

    @SerializedName("promocode")
    private String mPromoCode;

    @SerializedName("promofailuretext")
    private String mPromoFailureText;

    public CJRAddress getAddress() {
        return this.mAddress;
    }

    public ArrayList<CJRCartProduct> getCartItems() {
        return this.mCartItems;
    }

    public String getFinalPrice() {
        return this.mFinalPrice;
    }

    public String getPromoCode() {
        return this.mPromoCode;
    }

    public String getPromoFailureText() {
        return this.mPromoFailureText;
    }

    public String getmCartId() {
        return this.mCartId;
    }

    public void setBillingAddress(CJRBillingAddress cJRBillingAddress) {
        this.billingAddress = cJRBillingAddress;
    }

    public void setCartItems(ArrayList<CJRCartProduct> arrayList) {
        this.mCartItems = arrayList;
    }

    public void setGstinNumber(String str) {
        this.gstinNumber = str;
    }

    public void setHasGstin(boolean z10) {
        this.hasGstin = z10;
    }

    public void setPromoCode(String str) {
        this.mPromoCode = str;
    }

    public void setmAddress(CJRAddress cJRAddress) {
        this.mAddress = cJRAddress;
    }
}
