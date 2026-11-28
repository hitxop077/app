package net.one97.paytm.common.entity.events;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRInsiderHoldCallResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("add_on_id")
    String addOnId;

    @SerializedName("addOnsAvailable")
    boolean addOnsAvailable;

    @SerializedName("cgstDelivery")
    double cgstDelivery;

    @SerializedName("eventsCommission")
    double eventsCommission;

    @SerializedName("price")
    double price;

    @SerializedName("sgstDelivery")
    double sgstDelivery;

    @SerializedName("status")
    String status;

    public String getAddOnId() {
        return this.addOnId;
    }

    public double getCgstDelivery() {
        return this.cgstDelivery;
    }

    public double getEventsCommission() {
        return this.eventsCommission;
    }

    public double getPrice() {
        return this.price;
    }

    public double getSgstDelivery() {
        return this.sgstDelivery;
    }

    public String getStatus() {
        return this.status;
    }

    public boolean isAddOnsAvailable() {
        return this.addOnsAvailable;
    }

    public void setAddOnId(String str) {
        this.addOnId = str;
    }

    public void setAddOnsAvailable(boolean z10) {
        this.addOnsAvailable = z10;
    }

    public void setCgstDelivery(double d10) {
        this.cgstDelivery = d10;
    }

    public void setEventsCommission(double d10) {
        this.eventsCommission = d10;
    }

    public void setPrice(double d10) {
        this.price = d10;
    }

    public void setSgstDelivery(double d10) {
        this.sgstDelivery = d10;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
