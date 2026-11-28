package net.one97.paytm.common.entity.amPark;

import Ac.RFQ3AA8;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRValidatePackageRequest {

    @SerializedName("channel")
    @Expose
    private String channel;

    @SerializedName("entId")
    @Expose
    private Integer entId;

    @SerializedName(RFQ3AA8.GTM_KEY_PAGE)
    @Expose
    private Integer page;

    @SerializedName("passenger")
    @Expose
    List<AmParkInputForm> passenger;

    @SerializedName(SFMiYa.KEY_PREPROCESS_PROVIDER_ID)
    @Expose
    private Integer providerId;

    @SerializedName("seatInfo")
    @Expose
    List<CJRInputSeatInfo> seatInfo;

    @SerializedName("startTime")
    @Expose
    private String startTime;

    @SerializedName("ticketCount")
    @Expose
    private Integer ticketCount;

    @SerializedName("version")
    @Expose
    private Integer version;

    public String getChannel() {
        return this.channel;
    }

    public Integer getEntId() {
        return this.entId;
    }

    public Integer getPage() {
        return this.page;
    }

    public List<AmParkInputForm> getPassenger() {
        return this.passenger;
    }

    public Integer getProviderId() {
        return this.providerId;
    }

    public List<CJRInputSeatInfo> getSeatInfo() {
        return this.seatInfo;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public Integer getTicketCount() {
        return this.ticketCount;
    }

    public Integer getVersion() {
        return this.version;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public void setEntId(Integer num) {
        this.entId = num;
    }

    public void setPage(Integer num) {
        this.page = num;
    }

    public void setPassenger(List<AmParkInputForm> list) {
        this.passenger = list;
    }

    public void setProviderId(Integer num) {
        this.providerId = num;
    }

    public void setSeatInfo(List<CJRInputSeatInfo> list) {
        this.seatInfo = list;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public void setTicketCount(Integer num) {
        this.ticketCount = num;
    }

    public void setVersion(Integer num) {
        this.version = num;
    }
}
