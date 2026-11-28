package net.one97.paytm.nativesdk.common.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/RiskConvFeeModel;", "", "cardHash", "", "convFee", "cardType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCardHash", "()Ljava/lang/String;", "setCardHash", "(Ljava/lang/String;)V", "getConvFee", "setConvFee", "getCardType", "setCardType", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RiskConvFeeModel {
    public static final int $stable = 8;
    private String cardHash;
    private String cardType;
    private String convFee;

    public RiskConvFeeModel(String str, String str2, String str3) {
        this.cardHash = str;
        this.convFee = str2;
        this.cardType = str3;
    }

    public static /* synthetic */ RiskConvFeeModel copy$default(RiskConvFeeModel riskConvFeeModel, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = riskConvFeeModel.cardHash;
        }
        if ((i10 & 2) != 0) {
            str2 = riskConvFeeModel.convFee;
        }
        if ((i10 & 4) != 0) {
            str3 = riskConvFeeModel.cardType;
        }
        return riskConvFeeModel.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardHash() {
        return this.cardHash;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConvFee() {
        return this.convFee;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    public final RiskConvFeeModel copy(String cardHash, String convFee, String cardType) {
        return new RiskConvFeeModel(cardHash, convFee, cardType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RiskConvFeeModel)) {
            return false;
        }
        RiskConvFeeModel riskConvFeeModel = (RiskConvFeeModel) other;
        return Intrinsics.areEqual(this.cardHash, riskConvFeeModel.cardHash) && Intrinsics.areEqual(this.convFee, riskConvFeeModel.convFee) && Intrinsics.areEqual(this.cardType, riskConvFeeModel.cardType);
    }

    public final String getCardHash() {
        return this.cardHash;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getConvFee() {
        return this.convFee;
    }

    public int hashCode() {
        String str = this.cardHash;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.convFee;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cardType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setCardHash(String str) {
        this.cardHash = str;
    }

    public final void setCardType(String str) {
        this.cardType = str;
    }

    public final void setConvFee(String str) {
        this.convFee = str;
    }

    public String toString() {
        return "RiskConvFeeModel(cardHash=" + this.cardHash + ", convFee=" + this.convFee + ", cardType=" + this.cardType + ")";
    }
}
