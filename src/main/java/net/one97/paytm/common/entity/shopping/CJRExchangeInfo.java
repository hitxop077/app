package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRExchangeInfo implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("brnd")
    private String brand;

    @SerializedName("e_dt")
    private String e_dt;

    @SerializedName("e_amt")
    private String exchangeAmount;

    @SerializedName("e_id")
    private String exchangeId;

    @SerializedName("imei")
    private String imei;

    @SerializedName("m_amt")
    private String markupAmount;

    @SerializedName("mdl")
    private String model;

    @SerializedName("q_id")
    private String q_id;

    @SerializedName("t_amt")
    private String totalAmount;

    public String getBrand() {
        return this.brand;
    }

    public String getE_dt() {
        return this.e_dt;
    }

    public String getExchangeAmount() {
        return this.exchangeAmount;
    }

    public String getExchangeId() {
        return this.exchangeId;
    }

    public String getImei() {
        return this.imei;
    }

    public String getMarkupAmount() {
        return this.markupAmount;
    }

    public String getModel() {
        return this.model;
    }

    public String getQ_id() {
        return this.q_id;
    }

    public String getTotalAmount() {
        return this.totalAmount;
    }

    public void setBrand(String str) {
        this.brand = str;
    }

    public void setE_dt(String str) {
        this.e_dt = str;
    }

    public void setExchangeAmount(String str) {
        this.exchangeAmount = str;
    }

    public void setExchangeId(String str) {
        this.exchangeId = str;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public void setMarkupAmount(String str) {
        this.markupAmount = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setQ_id(String str) {
        this.q_id = str;
    }

    public void setTotalAmount(String str) {
        this.totalAmount = str;
    }
}
