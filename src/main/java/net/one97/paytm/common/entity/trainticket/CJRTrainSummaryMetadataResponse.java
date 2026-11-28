package net.one97.paytm.common.entity.trainticket;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRTrainSummaryMetadataResponse implements IJRDataModel {

    @SerializedName("arrival_date")
    private String arrivalDate;

    @SerializedName("arrival_time")
    private String arrivalTime;

    @SerializedName("boarding_station")
    private String boardingStation;

    @SerializedName("boarding_station_name")
    private String boardingStationName;

    @SerializedName("boarding_time")
    private String boardingTime;

    @SerializedName(Item.KEY_CLASS)
    private String classVAlue;

    @SerializedName("cp_breakup")
    private CJRTrainCancellationProtectFare cpBreakUp;

    @SerializedName(SFMiYa.EXTRA_INTENT_DEPARTURE_DATE)
    private String departureDate;

    @SerializedName("source_departure_time")
    private String departureTime;

    @SerializedName("destination")
    private String destination;

    @SerializedName("destination_name")
    private String destinationStationName;

    @SerializedName(SFMiYa.KEY_BUS_SEARCH_SORT_BY_FARE)
    private CJRFareDetails fareDetails;

    @SerializedName("source_departure_date")
    private String mSourceDepartureDate;

    @SerializedName(SFMiYa.EXTRA_TRAIN_QUOTA)
    private String quota;

    @SerializedName("source")
    private String source;

    @SerializedName("source_station_name")
    private String sourceStationName;

    @SerializedName(RFQ3AA8.GTM_KEY_TRAIN_NAME)
    private String trainName;

    @SerializedName(SFMiYa.EXTRA_INTENT_TRAIN_NUMBER)
    private String trainNumber;

    @SerializedName("travellers")
    private String travellersCount;

    public String getArrivalDate() {
        return this.arrivalDate;
    }

    public String getArrivalTime() {
        return this.arrivalTime;
    }

    public String getBoardingStation() {
        return this.boardingStation;
    }

    public String getBoardingStationName() {
        return this.boardingStationName;
    }

    public String getBoardingTime() {
        return this.boardingTime;
    }

    public String getClassVAlue() {
        return this.classVAlue;
    }

    public CJRTrainCancellationProtectFare getCpBreakUp() {
        return this.cpBreakUp;
    }

    public String getDepartureDate() {
        return this.departureDate;
    }

    public String getDepartureTime() {
        return this.departureTime;
    }

    public String getDestination() {
        return this.destination;
    }

    public String getDestinationStationName() {
        return this.destinationStationName;
    }

    public CJRFareDetails getFareDetails() {
        return this.fareDetails;
    }

    public String getQuota() {
        return this.quota;
    }

    public String getSource() {
        return this.source;
    }

    public String getSourceDepartureDate() {
        return this.mSourceDepartureDate;
    }

    public String getSourceStationName() {
        return this.sourceStationName;
    }

    public String getTrainName() {
        return this.trainName;
    }

    public String getTrainNumber() {
        return this.trainNumber;
    }

    public String getTravellersCount() {
        return this.travellersCount;
    }

    public void setCpBreakUp(CJRTrainCancellationProtectFare cJRTrainCancellationProtectFare) {
        this.cpBreakUp = cJRTrainCancellationProtectFare;
    }

    public void setSourceDepartureDate(String str) {
        this.mSourceDepartureDate = str;
    }
}
