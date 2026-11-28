package com.paytmbank.bankmt;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001a\u0010\u001cR(\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\t¨\u0006#"}, d2 = {"Lcom/paytmbank/bankmt/TEyEX;", "Lcom/paytmbank/bankmt/Mxizm49z;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "s", "Lcom/google/gson/Gson;", "gson", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "parseResponse", "(Ljava/lang/String;Lcom/google/gson/Gson;)Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/bankmt/RkdvoZ;", "b", "Lcom/paytmbank/bankmt/RkdvoZ;", "()Lcom/paytmbank/bankmt/RkdvoZ;", "setHead", "(Lcom/paytmbank/bankmt/RkdvoZ;)V", ScanNPayPaymentsConstants.HEAD, "Lcom/paytmbank/bankmt/AWBQ0Hz;", "c", "Lcom/paytmbank/bankmt/AWBQ0Hz;", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "()Lcom/paytmbank/bankmt/AWBQ0Hz;", "(Lcom/paytmbank/bankmt/AWBQ0Hz;)V", ScanNPayPaymentsConstants.BODY, "value", "d", "Ljava/lang/String;", "getResult", "result", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TEyEX extends Mxizm49z implements IJRDataModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private RkdvoZ head;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private AWBQ0Hz body;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("result")
    private String result;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AWBQ0Hz getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final RkdvoZ getHead() {
        return this.head;
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String s10, Gson gson) throws Exception {
        Intrinsics.checkNotNullParameter(s10, "s");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.result = s10;
        PBNetworkDataModel response = super.parseResponse(s10, gson);
        Intrinsics.checkNotNullExpressionValue(response, "parseResponse(...)");
        return response;
    }

    public String toString() {
        return "ClassPojo [head = " + this.head + ", body = " + this.body + "]";
    }

    public final void a(AWBQ0Hz aWBQ0Hz) {
        this.body = aWBQ0Hz;
    }
}
