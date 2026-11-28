package easypay.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AssistUrlResponse implements Serializable {

    @SerializedName("operations")
    private ArrayList<Operation> operations = null;

    @SerializedName("url")
    private String url;

    public ArrayList<Operation> getOperations() {
        return this.operations;
    }

    public String getUrl() {
        return this.url;
    }

    public void setOperations(ArrayList<Operation> arrayList) {
        this.operations = arrayList;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
