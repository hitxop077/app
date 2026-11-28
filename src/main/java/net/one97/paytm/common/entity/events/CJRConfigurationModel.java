package net.one97.paytm.common.entity.events;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRConfigurationModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("addOnId")
    private String addOnId;

    @SerializedName("conv_fee")
    protected String conv_fee;

    @SerializedName("insurance_id")
    private int insurance_id;

    @SerializedName("is_F_B")
    private boolean is_F_B;

    @SerializedName("is_merchandise")
    private boolean is_merchandise;

    @SerializedName("is_ticket")
    private boolean is_ticket;

    @SerializedName("price")
    protected String price;

    @SerializedName("type")
    private String type;

    public String getAddOnId() {
        return this.addOnId;
    }

    public int getInsurance_id() {
        return this.insurance_id;
    }

    public String getPrice() {
        return this.price;
    }

    public String getType() {
        return this.type;
    }

    public String getconv_fee() {
        return this.conv_fee;
    }

    public boolean isIs_F_B() {
        return this.is_F_B;
    }

    public boolean is_merchandise() {
        return this.is_merchandise;
    }

    public void setAddOnId(String str) {
        this.addOnId = str;
    }

    public void setInsurance_id(int i10) {
        this.insurance_id = i10;
    }

    public void setIs_F_B(boolean z10) {
        this.is_F_B = z10;
    }

    public void setIs_ticket(boolean z10) {
        this.is_ticket = z10;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setconv_fee(String str) {
        this.conv_fee = str;
    }

    public void is_merchandise(boolean z10) {
        this.is_merchandise = z10;
    }
}
