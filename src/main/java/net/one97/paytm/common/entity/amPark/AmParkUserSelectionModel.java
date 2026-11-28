package net.one97.paytm.common.entity.amPark;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class AmParkUserSelectionModel {
    private CJRAddressDetailModel mAddressDetailModel;
    private String mDate;
    private CJRAmParkDateTimeModel.Time mTime;
    private AmParkTravellerResponseModel mTravellerResponseModel;
    private List<CJRSeatDetailsModel> mUserSelectedSeatList;

    public CJRAddressDetailModel getAddressDetailModel() {
        return this.mAddressDetailModel;
    }

    public String getSelectedDate() {
        return this.mDate;
    }

    public List<CJRSeatDetailsModel> getSelectedSeatsList() {
        return this.mUserSelectedSeatList;
    }

    public CJRAmParkDateTimeModel.Time getSelectedTime() {
        return this.mTime;
    }

    public AmParkTravellerResponseModel getTravellerResponseModel() {
        return this.mTravellerResponseModel;
    }

    public void setAddressDetailModel(CJRAddressDetailModel cJRAddressDetailModel) {
        this.mAddressDetailModel = cJRAddressDetailModel;
    }

    public void setSelectedDate(String str) {
        this.mDate = str;
    }

    public void setSelectedSeatList(List<CJRSeatDetailsModel> list) {
        this.mUserSelectedSeatList = list;
    }

    public void setSelectedTime(CJRAmParkDateTimeModel.Time time) {
        this.mTime = time;
    }

    public void setTravellerResponseModel(AmParkTravellerResponseModel amParkTravellerResponseModel) {
        this.mTravellerResponseModel = amParkTravellerResponseModel;
    }
}
