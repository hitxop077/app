package net.one97.paytm.nativesdk.paymethods.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/P3PostPaymentCheckStatusResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", SFMiYa.ORDER_SUMMARY_IS_FROM_API, "Lnet/one97/paytm/nativesdk/paymethods/model/P3PostPaymentApiResponse;", "appCheckStatusResponse", "Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "<init>", "(Lnet/one97/paytm/nativesdk/paymethods/model/P3PostPaymentApiResponse;Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;)V", "getApiResponse", "()Lnet/one97/paytm/nativesdk/paymethods/model/P3PostPaymentApiResponse;", "setApiResponse", "(Lnet/one97/paytm/nativesdk/paymethods/model/P3PostPaymentApiResponse;)V", "getAppCheckStatusResponse", "()Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "setAppCheckStatusResponse", "(Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class P3PostPaymentCheckStatusResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName(SFMiYa.ORDER_SUMMARY_IS_FROM_API)
    private P3PostPaymentApiResponse apiResponse;

    @SerializedName("appCheckStatusResponse")
    private UpiCheckStatusResponse appCheckStatusResponse;

    public P3PostPaymentCheckStatusResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final P3PostPaymentApiResponse getApiResponse() {
        return this.apiResponse;
    }

    public final UpiCheckStatusResponse getAppCheckStatusResponse() {
        return this.appCheckStatusResponse;
    }

    public final void setApiResponse(P3PostPaymentApiResponse p3PostPaymentApiResponse) {
        this.apiResponse = p3PostPaymentApiResponse;
    }

    public final void setAppCheckStatusResponse(UpiCheckStatusResponse upiCheckStatusResponse) {
        this.appCheckStatusResponse = upiCheckStatusResponse;
    }

    public /* synthetic */ P3PostPaymentCheckStatusResponse(P3PostPaymentApiResponse p3PostPaymentApiResponse, UpiCheckStatusResponse upiCheckStatusResponse, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : p3PostPaymentApiResponse, (i10 & 2) != 0 ? null : upiCheckStatusResponse);
    }

    public P3PostPaymentCheckStatusResponse(P3PostPaymentApiResponse p3PostPaymentApiResponse, UpiCheckStatusResponse upiCheckStatusResponse) {
        this.apiResponse = p3PostPaymentApiResponse;
        this.appCheckStatusResponse = upiCheckStatusResponse;
    }
}
