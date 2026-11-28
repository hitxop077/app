package net.one97.paytm.common.entity.trainticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRTrainOrderSummaryContactUs extends IJRPaytmDataModel implements IJRDataModel {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private long f3921id;

    @SerializedName("isAllItemsSelected")
    private boolean isAllItemsSelected = false;

    @SerializedName("item_price")
    private String itemPrice;

    @SerializedName("item_status")
    private int itemStatus;

    @SerializedName("name")
    private String name;

    @SerializedName("need_shipping")
    private boolean needShipping;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("status")
    private String status;

    @SerializedName("status_text")
    private String statusText;

    @SerializedName("subtotal")
    private double subtotal;

    @SerializedName("thumbnail")
    private String thumbnail;

    @SerializedName("vertical_id")
    private int verticalId;

    @SerializedName(SFMiYa.DEEPLINK_CONTACTUS_ISSUE_VERTICAL_LABEL)
    private String verticalLabel;

    public long getId() {
        return this.f3921id;
    }

    public String getItemPrice() {
        return this.itemPrice;
    }

    public int getItemStatus() {
        return this.itemStatus;
    }

    public String getName() {
        return this.name;
    }

    public boolean getNeedShipping() {
        return this.needShipping;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getStatus() {
        return this.status;
    }

    public String getStatusText() {
        return this.statusText;
    }

    public double getSubtotal() {
        return this.subtotal;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public int getVerticalId() {
        return this.verticalId;
    }

    public String getVerticalLabel() {
        return this.verticalLabel;
    }

    public boolean isAllItemsSelected() {
        return this.isAllItemsSelected;
    }

    public void setAllItemsSelected(boolean z10) {
        this.isAllItemsSelected = z10;
    }

    public void setId(long j10) {
        this.f3921id = j10;
    }

    public void setItemPrice(String str) {
        this.itemPrice = str;
    }

    public void setItemStatus(int i10) {
        this.itemStatus = i10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNeedShipping(boolean z10) {
        this.needShipping = z10;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setStatusText(String str) {
        this.statusText = str;
    }

    public void setSubtotal(double d10) {
        this.subtotal = d10;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public void setVerticalId(int i10) {
        this.verticalId = i10;
    }

    public void setVerticalLabel(String str) {
        this.verticalLabel = str;
    }
}
