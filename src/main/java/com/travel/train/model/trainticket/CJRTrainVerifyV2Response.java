package com.travel.train.model.trainticket;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/travel/train/model/trainticket/CJRTrainVerifyV2Response;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "status", "Lcom/google/gson/JsonObject;", ScanNPayPaymentsConstants.BODY, "Lcom/travel/train/model/trainticket/Body;", "meta", "Lcom/travel/train/model/trainticket/Meta;", "<init>", "(Lcom/google/gson/JsonObject;Lcom/travel/train/model/trainticket/Body;Lcom/travel/train/model/trainticket/Meta;)V", "getStatus", "()Lcom/google/gson/JsonObject;", "setStatus", "(Lcom/google/gson/JsonObject;)V", "getBody", "()Lcom/travel/train/model/trainticket/Body;", "setBody", "(Lcom/travel/train/model/trainticket/Body;)V", "getMeta", "()Lcom/travel/train/model/trainticket/Meta;", "setMeta", "(Lcom/travel/train/model/trainticket/Meta;)V", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRTrainVerifyV2Response extends IJRPaytmDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private Body body;

    @SerializedName("meta")
    private Meta meta;

    @SerializedName("status")
    private JsonObject status;

    public CJRTrainVerifyV2Response() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CJRTrainVerifyV2Response copy$default(CJRTrainVerifyV2Response cJRTrainVerifyV2Response, JsonObject jsonObject, Body body, Meta meta, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jsonObject = cJRTrainVerifyV2Response.status;
        }
        if ((i10 & 2) != 0) {
            body = cJRTrainVerifyV2Response.body;
        }
        if ((i10 & 4) != 0) {
            meta = cJRTrainVerifyV2Response.meta;
        }
        return cJRTrainVerifyV2Response.copy(jsonObject, body, meta);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JsonObject getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Body getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Meta getMeta() {
        return this.meta;
    }

    public final CJRTrainVerifyV2Response copy(JsonObject status, Body body, Meta meta) {
        return new CJRTrainVerifyV2Response(status, body, meta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRTrainVerifyV2Response)) {
            return false;
        }
        CJRTrainVerifyV2Response cJRTrainVerifyV2Response = (CJRTrainVerifyV2Response) other;
        return Intrinsics.areEqual(this.status, cJRTrainVerifyV2Response.status) && Intrinsics.areEqual(this.body, cJRTrainVerifyV2Response.body) && Intrinsics.areEqual(this.meta, cJRTrainVerifyV2Response.meta);
    }

    public final Body getBody() {
        return this.body;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final JsonObject getStatus() {
        return this.status;
    }

    public int hashCode() {
        JsonObject jsonObject = this.status;
        int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
        Body body = this.body;
        int iHashCode2 = (iHashCode + (body == null ? 0 : body.hashCode())) * 31;
        Meta meta = this.meta;
        return iHashCode2 + (meta != null ? meta.hashCode() : 0);
    }

    public final void setBody(Body body) {
        this.body = body;
    }

    public final void setMeta(Meta meta) {
        this.meta = meta;
    }

    public final void setStatus(JsonObject jsonObject) {
        this.status = jsonObject;
    }

    public String toString() {
        return "CJRTrainVerifyV2Response(status=" + this.status + ", body=" + this.body + ", meta=" + this.meta + ")";
    }

    public /* synthetic */ CJRTrainVerifyV2Response(JsonObject jsonObject, Body body, Meta meta, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : jsonObject, (i10 & 2) != 0 ? null : body, (i10 & 4) != 0 ? null : meta);
    }

    public CJRTrainVerifyV2Response(JsonObject jsonObject, Body body, Meta meta) {
        this.status = jsonObject;
        this.body = body;
        this.meta = meta;
    }
}
