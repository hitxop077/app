package p482pn;

import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy extends IJRPaytmDataModel {
    private JSONObject senderIfscMapList = new JSONObject();

    public final JSONObject getSenderIfscMapList() {
        return this.senderIfscMapList;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) {
        this.senderIfscMapList = new JSONObject(str);
        return this;
    }

    public final void setSenderIfscMapList(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.senderIfscMapList = jSONObject;
    }
}
