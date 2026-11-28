package net.one97.paytm.common.entity.myorder;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0013\u0010\u0007\"\u0004\b\u0014\u0010\tR \u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lnet/one97/paytm/common/entity/myorder/CJRFullfillments;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "id", "", "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "status", "", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "fulfillmentServiceId", "getFulfillmentServiceId", "setFulfillmentServiceId", "fullfillmentResponse", "Lnet/one97/paytm/common/entity/myorder/FullfillmentResponse;", "getFullfillmentResponse", "()Lnet/one97/paytm/common/entity/myorder/FullfillmentResponse;", "setFullfillmentResponse", "(Lnet/one97/paytm/common/entity/myorder/FullfillmentResponse;)V", "statusText", "", "getStatusText", "()Ljava/lang/String;", "setStatusText", "(Ljava/lang/String;)V", "fulfillment_price", "", "getFulfillment_price", "()D", "setFulfillment_price", "(D)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRFullfillments implements IJRDataModel {

    @SerializedName("fulfillment_service_id")
    private Long fulfillmentServiceId = 0L;

    @SerializedName("fulfillment_price")
    private double fulfillment_price;

    @SerializedName(SFMiYa.ORDER_FF_RESPONSE)
    private FullfillmentResponse fullfillmentResponse;

    @SerializedName("id")
    private Long id;

    @SerializedName("status")
    private Integer status;

    @SerializedName("status_text")
    private String statusText;

    public final Long getFulfillmentServiceId() {
        return this.fulfillmentServiceId;
    }

    public final double getFulfillment_price() {
        return this.fulfillment_price;
    }

    public final FullfillmentResponse getFullfillmentResponse() {
        return this.fullfillmentResponse;
    }

    public final Long getId() {
        return this.id;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getStatusText() {
        return this.statusText;
    }

    public final void setFulfillmentServiceId(Long l10) {
        this.fulfillmentServiceId = l10;
    }

    public final void setFulfillment_price(double d10) {
        this.fulfillment_price = d10;
    }

    public final void setFullfillmentResponse(FullfillmentResponse fullfillmentResponse) {
        this.fullfillmentResponse = fullfillmentResponse;
    }

    public final void setId(Long l10) {
        this.id = l10;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setStatusText(String str) {
        this.statusText = str;
    }
}
