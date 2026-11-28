package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class P2BCommissionMetaObject extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("commissionAmount")
    @Expose
    private Double commissionAmount;

    @SerializedName("commissionMode")
    @Expose
    private String commissionMode;

    @SerializedName("feeDetailsBreakupList")
    @Expose
    private List<FeeDetailsBreakupList> feeDetailsBreakupList = null;

    @SerializedName("totalPayableAmount")
    @Expose
    private Double totalPayableAmount;

    public Double getCommissionAmount() {
        return this.commissionAmount;
    }

    public String getCommissionMode() {
        return this.commissionMode;
    }

    public List<FeeDetailsBreakupList> getFeeDetailsBreakupList() {
        return this.feeDetailsBreakupList;
    }

    public Double getTotalPayableAmount() {
        return this.totalPayableAmount;
    }

    public void setCommissionAmount(Double d10) {
        this.commissionAmount = d10;
    }

    public void setCommissionMode(String str) {
        this.commissionMode = str;
    }

    public void setFeeDetailsBreakupList(List<FeeDetailsBreakupList> list) {
        this.feeDetailsBreakupList = list;
    }

    public void setTotalPayableAmount(Double d10) {
        this.totalPayableAmount = d10;
    }
}
