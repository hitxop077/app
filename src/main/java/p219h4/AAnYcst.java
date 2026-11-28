package p219h4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\rR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lh4/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "status", "requestId", "respMessage", "respCode", "", "Lh4/RFQ3AA8;", "receiverMobileMapperResponse", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getPersonalDetails", "()Lh4/RFQ3AA8;", "getMerchantDetails", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "getRequestId", "setRequestId", "getRespMessage", "setRespMessage", "getRespCode", "setRespCode", "Ljava/util/List;", "getReceiverMobileMapperResponse", "()Ljava/util/List;", "setReceiverMobileMapperResponse", "(Ljava/util/List;)V", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("response")
    private List<RFQ3AA8> receiverMobileMapperResponse;

    @SerializedName("requestId")
    private String requestId;

    @SerializedName("respCode")
    private String respCode;

    @SerializedName("respMessage")
    private String respMessage;

    @SerializedName("status")
    private String status;

    public AAnYcst() {
        this(null, null, null, null, null, 31, null);
    }

    public final RFQ3AA8 getMerchantDetails() {
        List<RFQ3AA8> list = this.receiverMobileMapperResponse;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (StringsKt.equals("MERCHANT", ((RFQ3AA8) obj2).getReceiverType(), true)) {
                obj = obj2;
                break;
            }
        }
        return (RFQ3AA8) obj;
    }

    public final RFQ3AA8 getPersonalDetails() {
        List<RFQ3AA8> list = this.receiverMobileMapperResponse;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (StringsKt.equals(RFQ3AA8.TYPE_PERSON, ((RFQ3AA8) obj2).getReceiverType(), true)) {
                obj = obj2;
                break;
            }
        }
        return (RFQ3AA8) obj;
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

    public /* synthetic */ AAnYcst(String str, String str2, String str3, String str4, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : list);
    }

    public AAnYcst(String str, String str2, String str3, String str4, List<RFQ3AA8> list) {
        this.status = str;
        this.requestId = str2;
        this.respMessage = str3;
        this.respCode = str4;
        this.receiverMobileMapperResponse = list;
    }
}
