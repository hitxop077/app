package net.one97.paytm.common.entity.events;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRPrevalidateResponseModel implements IJRDataModel {

    @SerializedName("addOnId")
    private String addOnId;

    @SerializedName("addOnItems")
    private CJREventAddOnItemsModel addOnItems;

    @SerializedName("convFeeResponse")
    private CJREventsConvenienceFee convFeeResponse;

    @SerializedName("fbProductId")
    private String fbProductId;

    @SerializedName("mSelectedFnBAddOnList")
    ArrayList<CJREventFnBAddOnModel> mSelectedFnBAddOnList;

    @SerializedName("mSelectedMerchandiseAddOnList")
    ArrayList<CJREventFnBAddOnModel> mSelectedMerchandiseAddOnList;

    @SerializedName("merchProductId")
    private String merchProductId;

    public String getAddOnId() {
        return this.addOnId;
    }

    public CJREventAddOnItemsModel getAddOnItems() {
        return this.addOnItems;
    }

    public CJREventsConvenienceFee getConvFeeResponse() {
        return this.convFeeResponse;
    }

    public String getFbProductId() {
        return this.fbProductId;
    }

    public String getMerchProductId() {
        return this.merchProductId;
    }

    public ArrayList<CJREventFnBAddOnModel> getmSelectedFnBAddOnList() {
        return this.mSelectedFnBAddOnList;
    }

    public ArrayList<CJREventFnBAddOnModel> getmSelectedMerchandiseAddOnList() {
        return this.mSelectedMerchandiseAddOnList;
    }

    public void setAddOnId(String str) {
        this.addOnId = str;
    }

    public void setAddOnItems(CJREventAddOnItemsModel cJREventAddOnItemsModel) {
        this.addOnItems = cJREventAddOnItemsModel;
    }

    public void setConvFeeResponse(CJREventsConvenienceFee cJREventsConvenienceFee) {
        this.convFeeResponse = cJREventsConvenienceFee;
    }

    public void setFbProductId(String str) {
        this.fbProductId = str;
    }

    public void setMerchProductId(String str) {
        this.merchProductId = str;
    }

    public void setmSelectedFnBAddOnList(ArrayList<CJREventFnBAddOnModel> arrayList) {
        this.mSelectedFnBAddOnList = arrayList;
    }

    public void setmSelectedMerchandiseAddOnList(ArrayList<CJREventFnBAddOnModel> arrayList) {
        this.mSelectedMerchandiseAddOnList = arrayList;
    }
}
