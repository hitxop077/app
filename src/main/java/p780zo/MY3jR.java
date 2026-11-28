package p780zo;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class MY3jR extends IJRPaytmDataModel {

    @SerializedName("pendingTxnList")
    private ArrayList<QChIE25g> mPendingRequests;

    @SerializedName("respCode")
    private String respCode;

    @SerializedName("respMessage")
    private String respMessage;

    @SerializedName("status")
    private String status;

    public String getRespCode() {
        return this.respCode;
    }

    public String getRespMessage() {
        return this.respMessage;
    }

    public String getStatus() {
        return this.status;
    }

    public ArrayList<QChIE25g> getmPendingRequests() {
        return this.mPendingRequests;
    }

    public void setRespCode(String str) {
        this.respCode = str;
    }

    public void setRespMessage(String str) {
        this.respMessage = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setmPendingRequests(ArrayList<QChIE25g> arrayList) {
        this.mPendingRequests = arrayList;
    }
}
