package net.one97.paytm.common.entity.cst;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCSTCTAClick extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("node_id")
    private String node;

    @SerializedName("type")
    private String type;

    public String getNode() {
        return this.node;
    }

    public String getType() {
        return this.type;
    }

    public void setNode(String str) {
        this.node = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
