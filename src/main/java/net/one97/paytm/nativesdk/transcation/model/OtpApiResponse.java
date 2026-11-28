package net.one97.paytm.nativesdk.transcation.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.Head;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/model/OtpApiResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", ScanNPayPaymentsConstants.HEAD, "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Head;", ScanNPayPaymentsConstants.BODY, "Lnet/one97/paytm/nativesdk/transcation/model/Body;", "<init>", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Head;Lnet/one97/paytm/nativesdk/transcation/model/Body;)V", "getHead", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Head;", "setHead", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Head;)V", "getBody", "()Lnet/one97/paytm/nativesdk/transcation/model/Body;", "setBody", "(Lnet/one97/paytm/nativesdk/transcation/model/Body;)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OtpApiResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private Head head;

    public OtpApiResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ OtpApiResponse copy$default(OtpApiResponse otpApiResponse, Head head, Body body, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            head = otpApiResponse.head;
        }
        if ((i10 & 2) != 0) {
            body = otpApiResponse.body;
        }
        return otpApiResponse.copy(head, body);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Head getHead() {
        return this.head;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Body getBody() {
        return this.body;
    }

    public final OtpApiResponse copy(Head head, Body body) {
        return new OtpApiResponse(head, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OtpApiResponse)) {
            return false;
        }
        OtpApiResponse otpApiResponse = (OtpApiResponse) other;
        return Intrinsics.areEqual(this.head, otpApiResponse.head) && Intrinsics.areEqual(this.body, otpApiResponse.body);
    }

    public final Body getBody() {
        return this.body;
    }

    public final Head getHead() {
        return this.head;
    }

    public int hashCode() {
        Head head = this.head;
        int iHashCode = (head == null ? 0 : head.hashCode()) * 31;
        Body body = this.body;
        return iHashCode + (body != null ? body.hashCode() : 0);
    }

    public final void setBody(Body body) {
        this.body = body;
    }

    public final void setHead(Head head) {
        this.head = head;
    }

    public String toString() {
        return "OtpApiResponse(head=" + this.head + ", body=" + this.body + ")";
    }

    public /* synthetic */ OtpApiResponse(Head head, Body body, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : head, (i10 & 2) != 0 ? null : body);
    }

    public OtpApiResponse(Head head, Body body) {
        this.head = head;
        this.body = body;
    }
}
