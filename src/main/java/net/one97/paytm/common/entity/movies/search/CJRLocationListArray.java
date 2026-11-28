package net.one97.paytm.common.entity.movies.search;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRLocationListArray extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("mLocationList")
    ArrayList<CJRLocation> mLocationList;

    public ArrayList<CJRLocation> getLocationList() {
        return this.mLocationList;
    }

    public void setLocationList(ArrayList<CJRLocation> arrayList) {
        this.mLocationList = arrayList;
    }
}
