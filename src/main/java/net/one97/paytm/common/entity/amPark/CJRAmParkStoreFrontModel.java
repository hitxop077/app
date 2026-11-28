package net.one97.paytm.common.entity.amPark;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAmParkStoreFrontModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName(SFMiYa.FILE_HOME_DATA)
    private ArrayList<CJRAmParkStoreFrontDetailModel> mStoreFrontItems = new ArrayList<>();

    public ArrayList<CJRAmParkStoreFrontDetailModel> getmStoreFrontItems() {
        return this.mStoreFrontItems;
    }

    public void setmStoreFrontItems(ArrayList<CJRAmParkStoreFrontDetailModel> arrayList) {
        this.mStoreFrontItems = arrayList;
    }
}
