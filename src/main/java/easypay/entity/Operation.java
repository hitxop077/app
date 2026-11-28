package easypay.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Operation implements Serializable {

    @SerializedName("actionMetadata")
    private String actionMetadata;

    @SerializedName("actionType")
    private String actionType;

    @SerializedName("jsTemplate")
    private String jsTemplate;

    public String getActionMetadata() {
        return this.actionMetadata;
    }

    public String getActionType() {
        return this.actionType;
    }

    public String getJsTemplate() {
        return this.jsTemplate;
    }

    public void setActionMetadata(String str) {
        this.actionMetadata = str;
    }

    public void setActionType(String str) {
        this.actionType = str;
    }

    public void setJsTemplate(String str) {
        this.jsTemplate = str;
    }
}
