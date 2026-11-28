package net.one97.paytm.recharge.model.utility;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRUtilityGroupFieldV2 implements IJRDataModel {

    @SerializedName("brandImage")
    private Boolean brandImage;

    @SerializedName("cart_verify_type")
    private String cartVerifyType;

    @SerializedName("child")
    private String child;

    @SerializedName("Error")
    private String error;

    @SerializedName("key")
    private String key;

    @SerializedName("label")
    private String label;

    @SerializedName("multiple_selection")
    private Boolean multipleSelection;

    @SerializedName("skip_click_to_view")
    private boolean performViewClick;

    @SerializedName("placeholder")
    private String placeHolder;

    @SerializedName("showfield")
    private Boolean showfield = Boolean.TRUE;

    @SerializedName("type")
    private String type;

    public String getCartVerifyType() {
        return this.cartVerifyType;
    }

    public String getChild() {
        return this.child;
    }

    public String getError() {
        return this.error;
    }

    public String getKey() {
        return this.key;
    }

    public String getLabel() {
        return this.label;
    }

    public Boolean getMultipleSelection() {
        return this.multipleSelection;
    }

    public String getPlaceHolder() {
        return this.placeHolder;
    }

    public Boolean getShowfield() {
        return this.showfield;
    }

    public String getType() {
        return this.type;
    }

    public boolean isPerformViewClick() {
        return this.performViewClick;
    }

    public void setCartVerifyType(String str) {
        this.cartVerifyType = str;
    }

    public void setChild(String str) {
        this.child = str;
    }

    public void setError(String str) {
        this.error = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setMultipleSelection(Boolean bool) {
        this.multipleSelection = bool;
    }

    public void setPlaceHolder(String str) {
        this.placeHolder = str;
    }

    public void setShowfield(Boolean bool) {
        this.showfield = bool;
    }

    public void setType(String str) {
        this.type = str;
    }
}
