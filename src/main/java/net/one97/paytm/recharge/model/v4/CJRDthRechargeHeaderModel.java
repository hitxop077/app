package net.one97.paytm.recharge.model.v4;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRDthRechargeHeaderModel;", "", "operatorId", "", "operator", "operatorImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOperatorId", "()Ljava/lang/String;", "getOperator", "getOperatorImageUrl", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRDthRechargeHeaderModel {
    private final String operator;
    private final String operatorId;
    private final String operatorImageUrl;

    public CJRDthRechargeHeaderModel(String str, String str2, String str3) {
        this.operatorId = str;
        this.operator = str2;
        this.operatorImageUrl = str3;
    }

    public static /* synthetic */ CJRDthRechargeHeaderModel copy$default(CJRDthRechargeHeaderModel cJRDthRechargeHeaderModel, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRDthRechargeHeaderModel.operatorId;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRDthRechargeHeaderModel.operator;
        }
        if ((i10 & 4) != 0) {
            str3 = cJRDthRechargeHeaderModel.operatorImageUrl;
        }
        return cJRDthRechargeHeaderModel.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOperatorId() {
        return this.operatorId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOperator() {
        return this.operator;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOperatorImageUrl() {
        return this.operatorImageUrl;
    }

    public final CJRDthRechargeHeaderModel copy(String operatorId, String operator, String operatorImageUrl) {
        return new CJRDthRechargeHeaderModel(operatorId, operator, operatorImageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRDthRechargeHeaderModel)) {
            return false;
        }
        CJRDthRechargeHeaderModel cJRDthRechargeHeaderModel = (CJRDthRechargeHeaderModel) other;
        return Intrinsics.areEqual(this.operatorId, cJRDthRechargeHeaderModel.operatorId) && Intrinsics.areEqual(this.operator, cJRDthRechargeHeaderModel.operator) && Intrinsics.areEqual(this.operatorImageUrl, cJRDthRechargeHeaderModel.operatorImageUrl);
    }

    public final String getOperator() {
        return this.operator;
    }

    public final String getOperatorId() {
        return this.operatorId;
    }

    public final String getOperatorImageUrl() {
        return this.operatorImageUrl;
    }

    public int hashCode() {
        String str = this.operatorId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.operator;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.operatorImageUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "CJRDthRechargeHeaderModel(operatorId=" + this.operatorId + ", operator=" + this.operator + ", operatorImageUrl=" + this.operatorImageUrl + ")";
    }
}
