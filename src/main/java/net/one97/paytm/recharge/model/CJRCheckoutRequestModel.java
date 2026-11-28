package net.one97.paytm.recharge.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/recharge/model/CJRCheckoutRequestModel;", "", "metaData", "Lorg/json/JSONObject;", SFMiYa.FAV_RECHARGE_NUMBER, "", "rechargeUserName", "<init>", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)V", "getMetaData", "()Lorg/json/JSONObject;", "getRechargeNumber", "()Ljava/lang/String;", "getRechargeUserName", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRCheckoutRequestModel {
    private final JSONObject metaData;
    private final String rechargeNumber;
    private final String rechargeUserName;

    public CJRCheckoutRequestModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CJRCheckoutRequestModel copy$default(CJRCheckoutRequestModel cJRCheckoutRequestModel, JSONObject jSONObject, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jSONObject = cJRCheckoutRequestModel.metaData;
        }
        if ((i10 & 2) != 0) {
            str = cJRCheckoutRequestModel.rechargeNumber;
        }
        if ((i10 & 4) != 0) {
            str2 = cJRCheckoutRequestModel.rechargeUserName;
        }
        return cJRCheckoutRequestModel.copy(jSONObject, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JSONObject getMetaData() {
        return this.metaData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRechargeNumber() {
        return this.rechargeNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRechargeUserName() {
        return this.rechargeUserName;
    }

    public final CJRCheckoutRequestModel copy(JSONObject metaData, String rechargeNumber, String rechargeUserName) {
        return new CJRCheckoutRequestModel(metaData, rechargeNumber, rechargeUserName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRCheckoutRequestModel)) {
            return false;
        }
        CJRCheckoutRequestModel cJRCheckoutRequestModel = (CJRCheckoutRequestModel) other;
        return Intrinsics.areEqual(this.metaData, cJRCheckoutRequestModel.metaData) && Intrinsics.areEqual(this.rechargeNumber, cJRCheckoutRequestModel.rechargeNumber) && Intrinsics.areEqual(this.rechargeUserName, cJRCheckoutRequestModel.rechargeUserName);
    }

    public final JSONObject getMetaData() {
        return this.metaData;
    }

    public final String getRechargeNumber() {
        return this.rechargeNumber;
    }

    public final String getRechargeUserName() {
        return this.rechargeUserName;
    }

    public int hashCode() {
        JSONObject jSONObject = this.metaData;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        String str = this.rechargeNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.rechargeUserName;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CJRCheckoutRequestModel(metaData=" + this.metaData + ", rechargeNumber=" + this.rechargeNumber + ", rechargeUserName=" + this.rechargeUserName + ")";
    }

    public CJRCheckoutRequestModel(JSONObject jSONObject, String str, String str2) {
        this.metaData = jSONObject;
        this.rechargeNumber = str;
        this.rechargeUserName = str2;
    }

    public /* synthetic */ CJRCheckoutRequestModel(JSONObject jSONObject, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : jSONObject, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
    }
}
