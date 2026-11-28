package net.one97.paytm.common.entity.trainticket;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRStoreFrontItem implements IJRDataModel {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3920id;

    @SerializedName(SFAsyncDataSourceManager.DESTINATION_VIEWS)
    private ArrayList<CJRTrainBannerDetails> mBannerDetails;

    public String getId() {
        return this.f3920id;
    }

    public ArrayList<CJRTrainBannerDetails> getmBannerDetails() {
        return this.mBannerDetails;
    }

    public void setId(String str) {
        this.f3920id = str;
    }

    public void setmBannerDetails(ArrayList<CJRTrainBannerDetails> arrayList) {
        this.mBannerDetails = arrayList;
    }
}
