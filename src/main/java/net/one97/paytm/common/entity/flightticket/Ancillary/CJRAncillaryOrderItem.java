package net.one97.paytm.common.entity.flightticket.Ancillary;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAncillaryOrderItem implements IJRDataModel {

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private String description;

    @SerializedName("name")
    private String name;

    @SerializedName("price")
    private Double price;

    @SerializedName("quantity")
    private Double quantity;

    @SerializedName("total_price")
    private Double total_price;

    @SerializedName("total_weight")
    private Double total_weight;

    @SerializedName("type")
    private String type;

    @SerializedName(RFQ3AA8.GTM_EVENT_UNIT_LABEL)
    private String unit;

    public String getDescription() {
        return this.description;
    }

    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price.doubleValue();
    }

    public Double getQuantity() {
        return this.quantity;
    }

    public double getTotal_price() {
        return this.total_price.doubleValue();
    }

    public double getTotal_weight() {
        return this.total_weight.doubleValue();
    }

    public String getType() {
        return this.type;
    }

    public String getUnit() {
        return this.unit;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPrice(double d10) {
        this.price = Double.valueOf(d10);
    }

    public void setQuantity(Double d10) {
        this.quantity = d10;
    }

    public void setTotal_price(double d10) {
        this.total_price = Double.valueOf(d10);
    }

    public void setTotal_weight(double d10) {
        this.total_weight = Double.valueOf(d10);
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUnit(String str) {
        this.unit = str;
    }

    public void setPrice(Double d10) {
        this.price = d10;
    }

    public void setTotal_price(Double d10) {
        this.total_price = d10;
    }

    public void setTotal_weight(Double d10) {
        this.total_weight = d10;
    }
}
