package net.one97.paytm.recharge.model.automatic;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003JQ\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001e\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012¨\u0006,"}, d2 = {"Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionProductModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", SFMiYa.FAV_PRODUCT_ID, "", "operator", "", SFMiYa.KEY_CIRCLE, SFMiYa.PAYTYPE_KEY_INSURANCE, "thumbnail", "service", "attributes", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()J", "getOperator", "()Ljava/lang/String;", "setOperator", "(Ljava/lang/String;)V", "getCircle", "setCircle", "getPaytype", "setPaytype", "getThumbnail", "setThumbnail", "getService", "setService", "getAttributes", "setAttributes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRAutomaticSubscriptionProductModel implements IJRDataModel {

    @SerializedName("attributes")
    private String attributes;

    @SerializedName(SFMiYa.KEY_CIRCLE)
    private String circle;

    @SerializedName("operator")
    private String operator;

    @SerializedName(SFMiYa.PAYTYPE_KEY_INSURANCE)
    private String paytype;

    @SerializedName("product_id")
    private final long productId;

    @SerializedName("service")
    private String service;

    @SerializedName("thumbnail")
    private String thumbnail;

    public CJRAutomaticSubscriptionProductModel(long j10, String operator, String circle, String paytype, String thumbnail, String service, String str) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(circle, "circle");
        Intrinsics.checkNotNullParameter(paytype, "paytype");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(service, "service");
        this.productId = j10;
        this.operator = operator;
        this.circle = circle;
        this.paytype = paytype;
        this.thumbnail = thumbnail;
        this.service = service;
        this.attributes = str;
    }

    public static /* synthetic */ CJRAutomaticSubscriptionProductModel copy$default(CJRAutomaticSubscriptionProductModel cJRAutomaticSubscriptionProductModel, long j10, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = cJRAutomaticSubscriptionProductModel.productId;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            str = cJRAutomaticSubscriptionProductModel.operator;
        }
        String str7 = str;
        if ((i10 & 4) != 0) {
            str2 = cJRAutomaticSubscriptionProductModel.circle;
        }
        String str8 = str2;
        if ((i10 & 8) != 0) {
            str3 = cJRAutomaticSubscriptionProductModel.paytype;
        }
        String str9 = str3;
        if ((i10 & 16) != 0) {
            str4 = cJRAutomaticSubscriptionProductModel.thumbnail;
        }
        return cJRAutomaticSubscriptionProductModel.copy(j11, str7, str8, str9, str4, (i10 & 32) != 0 ? cJRAutomaticSubscriptionProductModel.service : str5, (i10 & 64) != 0 ? cJRAutomaticSubscriptionProductModel.attributes : str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOperator() {
        return this.operator;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCircle() {
        return this.circle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaytype() {
        return this.paytype;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getService() {
        return this.service;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAttributes() {
        return this.attributes;
    }

    public final CJRAutomaticSubscriptionProductModel copy(long productId, String operator, String circle, String paytype, String thumbnail, String service, String attributes) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(circle, "circle");
        Intrinsics.checkNotNullParameter(paytype, "paytype");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(service, "service");
        return new CJRAutomaticSubscriptionProductModel(productId, operator, circle, paytype, thumbnail, service, attributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRAutomaticSubscriptionProductModel)) {
            return false;
        }
        CJRAutomaticSubscriptionProductModel cJRAutomaticSubscriptionProductModel = (CJRAutomaticSubscriptionProductModel) other;
        return this.productId == cJRAutomaticSubscriptionProductModel.productId && Intrinsics.areEqual(this.operator, cJRAutomaticSubscriptionProductModel.operator) && Intrinsics.areEqual(this.circle, cJRAutomaticSubscriptionProductModel.circle) && Intrinsics.areEqual(this.paytype, cJRAutomaticSubscriptionProductModel.paytype) && Intrinsics.areEqual(this.thumbnail, cJRAutomaticSubscriptionProductModel.thumbnail) && Intrinsics.areEqual(this.service, cJRAutomaticSubscriptionProductModel.service) && Intrinsics.areEqual(this.attributes, cJRAutomaticSubscriptionProductModel.attributes);
    }

    public final String getAttributes() {
        return this.attributes;
    }

    public final String getCircle() {
        return this.circle;
    }

    public final String getOperator() {
        return this.operator;
    }

    public final String getPaytype() {
        return this.paytype;
    }

    public final long getProductId() {
        return this.productId;
    }

    public final String getService() {
        return this.service;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Long.hashCode(this.productId) * 31) + this.operator.hashCode()) * 31) + this.circle.hashCode()) * 31) + this.paytype.hashCode()) * 31) + this.thumbnail.hashCode()) * 31) + this.service.hashCode()) * 31;
        String str = this.attributes;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setAttributes(String str) {
        this.attributes = str;
    }

    public final void setCircle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.circle = str;
    }

    public final void setOperator(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.operator = str;
    }

    public final void setPaytype(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paytype = str;
    }

    public final void setService(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.service = str;
    }

    public final void setThumbnail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.thumbnail = str;
    }

    public String toString() {
        return "CJRAutomaticSubscriptionProductModel(productId=" + this.productId + ", operator=" + this.operator + ", circle=" + this.circle + ", paytype=" + this.paytype + ", thumbnail=" + this.thumbnail + ", service=" + this.service + ", attributes=" + this.attributes + ")";
    }

    public /* synthetic */ CJRAutomaticSubscriptionProductModel(long j10, String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, str, str2, str3, str4, str5, (i10 & 64) != 0 ? null : str6);
    }
}
