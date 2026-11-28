package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.Gratifications;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ItemBreakUp implements Serializable {

    @SerializedName("amountBearer")
    @Expose
    private AmountBearer amountBearer;

    @SerializedName(ScanNPayPaymentsConstants.EMI)
    @Expose
    private Double emi;

    @SerializedName("gratifications")
    @Expose
    private List<Gratifications> gratifications;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @Expose
    private String f3963id;

    @SerializedName("interest")
    @Expose
    private Double interest;

    @SerializedName(SDKConstants.OFFER_ID)
    @Expose
    private String offerId;

    @SerializedName("subventionType")
    @Expose
    private String subventionType;

    public ItemBreakUp(String str) {
        this.f3963id = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f3963id.equals(((ItemBreakUp) obj).f3963id);
    }

    public Double getEmi() {
        return this.emi;
    }

    public List<Gratifications> getGratifications() {
        return this.gratifications;
    }

    public String getId() {
        return this.f3963id;
    }

    public Double getInterest() {
        return this.interest;
    }

    public String getOfferId() {
        return this.offerId;
    }

    public String getSubventionType() {
        return this.subventionType;
    }

    public int hashCode() {
        return Objects.hash(this.f3963id);
    }

    public void setEmi(Double d10) {
        this.emi = d10;
    }

    public void setGratifications(List<Gratifications> list) {
        this.gratifications = list;
    }

    public void setId(String str) {
        this.f3963id = str;
    }

    public void setInterest(Double d10) {
        this.interest = d10;
    }

    public void setOfferId(String str) {
        this.offerId = str;
    }

    public void setSubventionType(String str) {
        this.subventionType = str;
    }
}
