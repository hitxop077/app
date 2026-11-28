package p219h4;

import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends IJRPaytmDataModel {
    public static final int $stable = 8;
    private List<RFQ3AA8> receiverMobileMapperResponse;
    private String requestId;
    private String respCode;
    private String respMessage;
    private String status;

    public MY3jR(String str, String str2, String str3, String str4, List<RFQ3AA8> list) {
        this.status = str;
        this.requestId = str2;
        this.respMessage = str3;
        this.respCode = str4;
        this.receiverMobileMapperResponse = list;
    }

    public final List<RFQ3AA8> getReceiverMobileMapperResponse() {
        return this.receiverMobileMapperResponse;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setReceiverMobileMapperResponse(List<RFQ3AA8> list) {
        this.receiverMobileMapperResponse = list;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setRespCode(String str) {
        this.respCode = str;
    }

    public final void setRespMessage(String str) {
        this.respMessage = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }
}
