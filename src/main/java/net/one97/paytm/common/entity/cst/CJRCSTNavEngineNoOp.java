package net.one97.paytm.common.entity.cst;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCSTNavEngineNoOp extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("node_id")
    private String node_id;

    @SerializedName("type")
    private String type;

    public String getNodeId() {
        return this.node_id;
    }

    public String getType() {
        return this.type;
    }

    public void setNodeId(String str) {
        this.node_id = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
