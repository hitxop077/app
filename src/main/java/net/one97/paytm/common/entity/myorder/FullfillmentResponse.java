package net.one97.paytm.common.entity.myorder;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR \u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/common/entity/myorder/FullfillmentResponse;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "all_items_info", "", "getAll_items_info", "()Ljava/lang/String;", "setAll_items_info", "(Ljava/lang/String;)V", "cancel_items_info", "getCancel_items_info", "setCancel_items_info", "merchant_logo", "getMerchant_logo", "setMerchant_logo", "merchant_displayname", "getMerchant_displayname", "setMerchant_displayname", SFMiYa.KEY_MERCHANT_ADDRESS, "getMerchant_address", "setMerchant_address", "view_type", "getView_type", "setView_type", "fulfillment_price", "", "getFulfillment_price", "()D", "setFulfillment_price", "(D)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FullfillmentResponse implements IJRDataModel {

    @SerializedName("all_items_info")
    private String all_items_info;

    @SerializedName("cancel_items_info")
    private String cancel_items_info;

    @SerializedName("fulfillment_price")
    private double fulfillment_price;

    @SerializedName(SFMiYa.KEY_MERCHANT_ADDRESS)
    private String merchant_address;

    @SerializedName("merchant_displayname")
    private String merchant_displayname;

    @SerializedName("merchant_logo")
    private String merchant_logo;

    @SerializedName("view_type")
    private String view_type;

    public final String getAll_items_info() {
        return this.all_items_info;
    }

    public final String getCancel_items_info() {
        return this.cancel_items_info;
    }

    public final double getFulfillment_price() {
        return this.fulfillment_price;
    }

    public final String getMerchant_address() {
        return this.merchant_address;
    }

    public final String getMerchant_displayname() {
        return this.merchant_displayname;
    }

    public final String getMerchant_logo() {
        return this.merchant_logo;
    }

    public final String getView_type() {
        return this.view_type;
    }

    public final void setAll_items_info(String str) {
        this.all_items_info = str;
    }

    public final void setCancel_items_info(String str) {
        this.cancel_items_info = str;
    }

    public final void setFulfillment_price(double d10) {
        this.fulfillment_price = d10;
    }

    public final void setMerchant_address(String str) {
        this.merchant_address = str;
    }

    public final void setMerchant_displayname(String str) {
        this.merchant_displayname = str;
    }

    public final void setMerchant_logo(String str) {
        this.merchant_logo = str;
    }

    public final void setView_type(String str) {
        this.view_type = str;
    }
}
