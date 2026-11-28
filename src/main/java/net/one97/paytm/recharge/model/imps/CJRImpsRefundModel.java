package net.one97.paytm.recharge.model.imps;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001d\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0002\u0010\bR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", ScanNPayPaymentsConstants.HEAD, "Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundHeadModel;", ScanNPayPaymentsConstants.BODY, "Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundBodyModel;", "(Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundHeadModel;Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundBodyModel;)V", "getHead", "()Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundHeadModel;", "setHead", "(Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundHeadModel;)V", "getBody", "()Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundBodyModel;", "setBody", "(Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundBodyModel;)V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRImpsRefundModel extends IJRPaytmDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private CJRImpsRefundBodyModel body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private CJRImpsRefundHeadModel head;

    public CJRImpsRefundModel() {
    }

    public final CJRImpsRefundBodyModel getBody() {
        return this.body;
    }

    public final CJRImpsRefundHeadModel getHead() {
        return this.head;
    }

    public final void setBody(CJRImpsRefundBodyModel cJRImpsRefundBodyModel) {
        this.body = cJRImpsRefundBodyModel;
    }

    public final void setHead(CJRImpsRefundHeadModel cJRImpsRefundHeadModel) {
        this.head = cJRImpsRefundHeadModel;
    }

    public CJRImpsRefundModel(CJRImpsRefundHeadModel cJRImpsRefundHeadModel, CJRImpsRefundBodyModel cJRImpsRefundBodyModel) {
        this();
        this.head = cJRImpsRefundHeadModel;
        this.body = cJRImpsRefundBodyModel;
    }
}
