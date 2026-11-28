package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class FeeDetailsBreakupList extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("commissionMode")
    @Expose
    private String commissionMode;

    @SerializedName("slabEndIndex")
    @Expose
    private Double slabEndIndex;

    @SerializedName("slabFeeAmount")
    @Expose
    private Double slabFeeAmount;

    @SerializedName("slabFeePercentage")
    @Expose
    private Double slabFeePercentage;

    @SerializedName("slabPayableAmount")
    @Expose
    private Double slabPayableAmount;

    @SerializedName("slabStartIndex")
    @Expose
    private Double slabStartIndex;

    @SerializedName("slabTxnAmount")
    @Expose
    private Double slabTxnAmount;

    public String getCommissionMode() {
        return this.commissionMode;
    }

    public Double getSlabEndIndex() {
        return this.slabEndIndex;
    }

    public Double getSlabFeeAmount() {
        return this.slabFeeAmount;
    }

    public Double getSlabFeePercentage() {
        return this.slabFeePercentage;
    }

    public Double getSlabPayableAmount() {
        return this.slabPayableAmount;
    }

    public Double getSlabStartIndex() {
        return this.slabStartIndex;
    }

    public Double getSlabTxnAmount() {
        return this.slabTxnAmount;
    }

    public void setCommissionMode(String str) {
        this.commissionMode = str;
    }

    public void setSlabEndIndex(Double d10) {
        this.slabEndIndex = d10;
    }

    public void setSlabFeeAmount(Double d10) {
        this.slabFeeAmount = d10;
    }

    public void setSlabFeePercentage(Double d10) {
        this.slabFeePercentage = d10;
    }

    public void setSlabPayableAmount(Double d10) {
        this.slabPayableAmount = d10;
    }

    public void setSlabStartIndex(Double d10) {
        this.slabStartIndex = d10;
    }

    public void setSlabTxnAmount(Double d10) {
        this.slabTxnAmount = d10;
    }
}
