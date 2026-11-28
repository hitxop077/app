package net.one97.paytm.nativesdk.paymethods.model.processtransaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ProcessTransactionInfo;", "Lcom/paytm/network/model/IJRPaytmDataModel;", ScanNPayPaymentsConstants.HEAD, "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Head;", ScanNPayPaymentsConstants.BODY, "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Body;", "<init>", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Head;Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Body;)V", "getHead", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Head;", "setHead", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Head;)V", "getBody", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Body;", "setBody", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Body;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProcessTransactionInfo extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private Head head;

    public ProcessTransactionInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final Body getBody() {
        return this.body;
    }

    public final Head getHead() {
        return this.head;
    }

    public final void setBody(Body body) {
        this.body = body;
    }

    public final void setHead(Head head) {
        this.head = head;
    }

    public /* synthetic */ ProcessTransactionInfo(Head head, Body body, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : head, (i10 & 2) != 0 ? null : body);
    }

    public ProcessTransactionInfo(Head head, Body body) {
        this.head = head;
        this.body = body;
    }
}
