package net.one97.paytm.pluginupi.common.model;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class Gyx10a extends SFMiYa {

    @SerializedName("data")
    private Lj.W7Cnq5 data;

    @SerializedName("subtype")
    private String subtype;

    @SerializedName("type")
    private String type;

    public Lj.W7Cnq5 getData() {
        return this.data;
    }

    public String getDataString() {
        return new Gson().toJson(this.data);
    }

    public String getSubtype() {
        return this.subtype;
    }

    public String getType() {
        return this.type;
    }

    public void setData(Lj.W7Cnq5 w7Cnq5) {
        this.data = w7Cnq5;
    }

    public void setSubtype(String str) {
        this.subtype = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
