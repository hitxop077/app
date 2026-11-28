package net.one97.storefront.common;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RedirectorModel implements Serializable {

    @SerializedName("data_map")
    private Map<String, Object> dataMap;
    private int request;

    public RedirectorModel() {
        this.request = -1;
        this.dataMap = new HashMap();
    }

    public Map<String, Object> getDataMap() {
        return this.dataMap;
    }

    public int getRequest() {
        return this.request;
    }

    public void setDataMap(Map<String, Object> map) {
        this.dataMap = map;
    }

    public void setRequest(int i10) {
        this.request = i10;
    }

    public RedirectorModel(int i10, Map<String, Object> map) {
        this.request = i10;
        this.dataMap = map;
    }

    public RedirectorModel(int i10) {
        this.request = i10;
        this.dataMap = new HashMap();
    }
}
