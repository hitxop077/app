package net.one97.paytm.common.entity.amPark;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAmParkCitiesModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("mCityList")
    private ArrayList<CJRAmParkCityModel> mCityList = new ArrayList<>();

    public ArrayList<CJRAmParkCityModel> getCities() {
        return this.mCityList;
    }

    public void setCities(ArrayList<CJRAmParkCityModel> arrayList) {
        this.mCityList = arrayList;
    }
}
