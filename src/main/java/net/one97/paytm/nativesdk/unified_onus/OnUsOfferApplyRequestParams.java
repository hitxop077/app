package net.one97.paytm.nativesdk.unified_onus;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u0019\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003J[\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010.\u001a\u00020\u00032\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u000203HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00064"}, d2 = {"Lnet/one97/paytm/nativesdk/unified_onus/OnUsOfferApplyRequestParams;", "", "applyAmountBasedOffers", "", "applyOffers", EMIConstants.PAYMENT_INTENT, "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", SDKConstants.KEY_OFFER_DETAILS, "Lorg/json/JSONObject;", "items", "Lorg/json/JSONArray;", "cfCallbackData", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$CallbackData;", "<init>", "(ZZLjava/util/ArrayList;Lorg/json/JSONObject;Lorg/json/JSONArray;Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$CallbackData;)V", "getApplyAmountBasedOffers", "()Z", "setApplyAmountBasedOffers", "(Z)V", "getApplyOffers", "setApplyOffers", "getPaymentIntent", "()Ljava/util/ArrayList;", "setPaymentIntent", "(Ljava/util/ArrayList;)V", "getOfferDetails", "()Lorg/json/JSONObject;", "setOfferDetails", "(Lorg/json/JSONObject;)V", "getItems", "()Lorg/json/JSONArray;", "setItems", "(Lorg/json/JSONArray;)V", "getCfCallbackData", "()Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$CallbackData;", "setCfCallbackData", "(Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$CallbackData;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnUsOfferApplyRequestParams {
    public static final int $stable = 8;
    private boolean applyAmountBasedOffers;
    private boolean applyOffers;
    private PaytmSDKRequestClient.CallbackData cfCallbackData;
    private JSONArray items;
    private JSONObject offerDetails;
    private ArrayList<PaymentIntent> paymentIntent;

    public OnUsOfferApplyRequestParams(boolean z10, boolean z11, ArrayList<PaymentIntent> paymentIntent, JSONObject jSONObject, JSONArray jSONArray, PaytmSDKRequestClient.CallbackData callbackData) {
        Intrinsics.checkNotNullParameter(paymentIntent, "paymentIntent");
        this.applyAmountBasedOffers = z10;
        this.applyOffers = z11;
        this.paymentIntent = paymentIntent;
        this.offerDetails = jSONObject;
        this.items = jSONArray;
        this.cfCallbackData = callbackData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnUsOfferApplyRequestParams copy$default(OnUsOfferApplyRequestParams onUsOfferApplyRequestParams, boolean z10, boolean z11, ArrayList arrayList, JSONObject jSONObject, JSONArray jSONArray, PaytmSDKRequestClient.CallbackData callbackData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = onUsOfferApplyRequestParams.applyAmountBasedOffers;
        }
        if ((i10 & 2) != 0) {
            z11 = onUsOfferApplyRequestParams.applyOffers;
        }
        if ((i10 & 4) != 0) {
            arrayList = onUsOfferApplyRequestParams.paymentIntent;
        }
        if ((i10 & 8) != 0) {
            jSONObject = onUsOfferApplyRequestParams.offerDetails;
        }
        if ((i10 & 16) != 0) {
            jSONArray = onUsOfferApplyRequestParams.items;
        }
        if ((i10 & 32) != 0) {
            callbackData = onUsOfferApplyRequestParams.cfCallbackData;
        }
        JSONArray jSONArray2 = jSONArray;
        PaytmSDKRequestClient.CallbackData callbackData2 = callbackData;
        return onUsOfferApplyRequestParams.copy(z10, z11, arrayList, jSONObject, jSONArray2, callbackData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getApplyAmountBasedOffers() {
        return this.applyAmountBasedOffers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getApplyOffers() {
        return this.applyOffers;
    }

    public final ArrayList<PaymentIntent> component3() {
        return this.paymentIntent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JSONObject getOfferDetails() {
        return this.offerDetails;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final JSONArray getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PaytmSDKRequestClient.CallbackData getCfCallbackData() {
        return this.cfCallbackData;
    }

    public final OnUsOfferApplyRequestParams copy(boolean applyAmountBasedOffers, boolean applyOffers, ArrayList<PaymentIntent> paymentIntent, JSONObject offerDetails, JSONArray items, PaytmSDKRequestClient.CallbackData cfCallbackData) {
        Intrinsics.checkNotNullParameter(paymentIntent, "paymentIntent");
        return new OnUsOfferApplyRequestParams(applyAmountBasedOffers, applyOffers, paymentIntent, offerDetails, items, cfCallbackData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnUsOfferApplyRequestParams)) {
            return false;
        }
        OnUsOfferApplyRequestParams onUsOfferApplyRequestParams = (OnUsOfferApplyRequestParams) other;
        return this.applyAmountBasedOffers == onUsOfferApplyRequestParams.applyAmountBasedOffers && this.applyOffers == onUsOfferApplyRequestParams.applyOffers && Intrinsics.areEqual(this.paymentIntent, onUsOfferApplyRequestParams.paymentIntent) && Intrinsics.areEqual(this.offerDetails, onUsOfferApplyRequestParams.offerDetails) && Intrinsics.areEqual(this.items, onUsOfferApplyRequestParams.items) && Intrinsics.areEqual(this.cfCallbackData, onUsOfferApplyRequestParams.cfCallbackData);
    }

    public final boolean getApplyAmountBasedOffers() {
        return this.applyAmountBasedOffers;
    }

    public final boolean getApplyOffers() {
        return this.applyOffers;
    }

    public final PaytmSDKRequestClient.CallbackData getCfCallbackData() {
        return this.cfCallbackData;
    }

    public final JSONArray getItems() {
        return this.items;
    }

    public final JSONObject getOfferDetails() {
        return this.offerDetails;
    }

    public final ArrayList<PaymentIntent> getPaymentIntent() {
        return this.paymentIntent;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.applyAmountBasedOffers) * 31) + Boolean.hashCode(this.applyOffers)) * 31) + this.paymentIntent.hashCode()) * 31;
        JSONObject jSONObject = this.offerDetails;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONArray jSONArray = this.items;
        int iHashCode3 = (iHashCode2 + (jSONArray == null ? 0 : jSONArray.hashCode())) * 31;
        PaytmSDKRequestClient.CallbackData callbackData = this.cfCallbackData;
        return iHashCode3 + (callbackData != null ? callbackData.hashCode() : 0);
    }

    public final void setApplyAmountBasedOffers(boolean z10) {
        this.applyAmountBasedOffers = z10;
    }

    public final void setApplyOffers(boolean z10) {
        this.applyOffers = z10;
    }

    public final void setCfCallbackData(PaytmSDKRequestClient.CallbackData callbackData) {
        this.cfCallbackData = callbackData;
    }

    public final void setItems(JSONArray jSONArray) {
        this.items = jSONArray;
    }

    public final void setOfferDetails(JSONObject jSONObject) {
        this.offerDetails = jSONObject;
    }

    public final void setPaymentIntent(ArrayList<PaymentIntent> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.paymentIntent = arrayList;
    }

    public String toString() {
        return "OnUsOfferApplyRequestParams(applyAmountBasedOffers=" + this.applyAmountBasedOffers + ", applyOffers=" + this.applyOffers + ", paymentIntent=" + this.paymentIntent + ", offerDetails=" + this.offerDetails + ", items=" + this.items + ", cfCallbackData=" + this.cfCallbackData + ")";
    }

    public /* synthetic */ OnUsOfferApplyRequestParams(boolean z10, boolean z11, ArrayList arrayList, JSONObject jSONObject, JSONArray jSONArray, PaytmSDKRequestClient.CallbackData callbackData, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, z11, arrayList, (i10 & 8) != 0 ? null : jSONObject, (i10 & 16) != 0 ? null : jSONArray, callbackData);
    }
}
