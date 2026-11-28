package net.one97.paytm.common.entity.amPark;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAmParkAutosuggestAmParkModel extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("parks")
    private CJRAmParkAutosuggestModel parks;

    public CJRAmParkAutosuggestModel getEvents() {
        return this.parks;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) {
        CJRAmParkAutosuggestModel[] cJRAmParkAutosuggestModelArr = (CJRAmParkAutosuggestModel[]) gson.fromJson(str, CJRAmParkAutosuggestModel[].class);
        return (cJRAmParkAutosuggestModelArr == null || cJRAmParkAutosuggestModelArr.length <= 0) ? new CJRAmParkAutosuggestModel() : cJRAmParkAutosuggestModelArr[0];
    }

    public void setEvents(CJRAmParkAutosuggestModel cJRAmParkAutosuggestModel) {
        this.parks = cJRAmParkAutosuggestModel;
    }
}
