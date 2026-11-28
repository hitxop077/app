package net.one97.paytm.common.entity.cst;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.cst.cstWidget.CJRCSTWidgetResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCSTFrsResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("level")
    private String level;

    @SerializedName("response")
    private CJRCSTWidgetResponse response;

    @SerializedName("type")
    private String type;

    public String getLevel() {
        return this.level;
    }

    public CJRCSTWidgetResponse getResponse() {
        return this.response;
    }

    public String getType() {
        return this.type;
    }

    public void setLevel(String str) {
        this.level = str;
    }

    public void setResponse(CJRCSTWidgetResponse cJRCSTWidgetResponse) {
        this.response = cJRCSTWidgetResponse;
    }

    public void setType(String str) {
        this.type = str;
    }
}
