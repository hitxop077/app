package net.one97.paytm.recharge.model.metro;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRMetroStationModel implements IJRDataModel {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("station_id")
    private String f4024id;

    @SerializedName("display_name")
    private String name;

    public CJRMetroStationModel(String str, String str2) {
        this.f4024id = str;
        this.name = str2;
    }

    public String getId() {
        return this.f4024id;
    }

    public String getName() {
        return this.name;
    }
}
