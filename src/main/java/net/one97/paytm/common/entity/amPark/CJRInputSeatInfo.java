package net.one97.paytm.common.entity.amPark;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRInputSeatInfo implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("packageType")
    private String packageType;

    @SerializedName("seatId")
    private String seatId = "25929";

    @SerializedName("seatType")
    private String seatType = SFMiYa.URL_TYPE_FEES;

    @SerializedName("count")
    private int count = 1;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private String description = "";

    @SerializedName("pricePerSeat")
    private String pricePerSeat = "600";

    @SerializedName("providerSeatId")
    private String providerSeatId = "97700";

    public int getCount() {
        return this.count;
    }

    public String getDescription() {
        return this.description;
    }

    public String getPackageType() {
        return this.packageType;
    }

    public String getPricePerSeat() {
        return this.pricePerSeat;
    }

    public String getProviderSeatId() {
        return this.providerSeatId;
    }

    public String getSeatId() {
        return this.seatId;
    }

    public String getSeatType() {
        return this.seatType;
    }

    public void setCount(int i10) {
        this.count = i10;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setPackageType(String str) {
        this.packageType = str;
    }

    public void setPricePerSeat(String str) {
        this.pricePerSeat = str;
    }

    public void setProviderSeatId(String str) {
        this.providerSeatId = str;
    }

    public void setSeatId(String str) {
        this.seatId = str;
    }

    public void setSeatType(String str) {
        this.seatType = str;
    }
}
