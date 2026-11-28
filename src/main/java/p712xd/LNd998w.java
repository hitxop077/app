package p712xd;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LNd998w implements IJRDataModel {

    @SerializedName("params")
    private String params;

    @SerializedName("path")
    private String path;

    @SerializedName("sparams")
    private HashMap<String, Object> sparams;

    public String getParams() {
        return this.params;
    }

    public String getPath() {
        return this.path;
    }

    public HashMap<String, Object> getSparams() {
        return this.sparams;
    }

    public void setParams(String str) {
        this.params = str;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setSparams(HashMap<String, Object> map) {
        this.sparams = map;
    }

    public String toString() {
        return "H5AppStartupParamsModel{path='" + this.path + "', params='" + this.params + "', sparams=" + this.sparams + '}';
    }
}
