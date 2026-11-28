package com.travel.train.model;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRBookings extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("boarding_date")
    private String mBoardingDate;

    @SerializedName("boarding")
    private String mBoardingStationCode;

    @SerializedName("boarding_name")
    private String mBoardingStationName;

    @SerializedName("booking_date")
    private String mBookingDate;

    @SerializedName("journey_quota")
    private String mJourneyQuota;

    @SerializedName("order_id")
    private String mOrderID;

    @SerializedName("pnr_number")
    private String mPNRNumber;

    @SerializedName("reservation_upto")
    private String mReservationUpToStationCode;

    @SerializedName("reservation_upto_name")
    private String mReservationUpToStationName;

    @SerializedName("source_departure_date")
    private String mSourceDepartureDate;

    @SerializedName("source_station_name")
    private String mSourceStationName;

    @SerializedName(RFQ3AA8.GTM_KEY_TRAIN_NAME)
    private String mTrainName;

    @SerializedName(SFMiYa.EXTRA_INTENT_TRAIN_NUMBER)
    private String mTrainNumber;

    public String getTrainName() {
        return this.mTrainName;
    }

    public String getTrainNumber() {
        return this.mTrainNumber;
    }

    public String getmBoardingDate() {
        return this.mBoardingDate;
    }

    public String getmBoardingStationCode() {
        return this.mBoardingStationCode;
    }

    public String getmBoardingStationName() {
        return this.mBoardingStationName;
    }

    public String getmBookingDate() {
        return this.mBookingDate;
    }

    public String getmJourneyQuota() {
        return this.mJourneyQuota;
    }

    public String getmOrderID() {
        return this.mOrderID;
    }

    public String getmPNRNumber() {
        return this.mPNRNumber;
    }

    public String getmReservationUpToStationCode() {
        return this.mReservationUpToStationCode;
    }

    public String getmReservationUpToStationName() {
        return this.mReservationUpToStationName;
    }

    public String getmSourceDepartureDate() {
        return this.mSourceDepartureDate;
    }

    public String getmSourceStationName() {
        return this.mSourceStationName;
    }
}
