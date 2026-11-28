package p780zo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class AAnYcst extends SFMiYa {

    @SerializedName("pendingList")
    private ArrayList<QChIE25g> mPendingRequests;

    @SerializedName("respCode")
    private String respCode;

    @SerializedName("respMessage")
    private String respMessage;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private String seqNo;

    @SerializedName("status")
    private String status;

    public ArrayList<QChIE25g> getPendingRequests() {
        return this.mPendingRequests;
    }

    public String getRespCode() {
        return this.respCode;
    }

    public String getRespMessage() {
        return this.respMessage;
    }

    public String getStatus() {
        return this.status;
    }
}
