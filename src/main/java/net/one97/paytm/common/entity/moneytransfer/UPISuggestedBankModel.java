package net.one97.paytm.common.entity.moneytransfer;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/UPISuggestedBankModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "serialNo", "", Constants.EVENTS_BANK_NAME, "", "bankIfsc", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getSerialNo", "()Ljava/lang/Integer;", "setSerialNo", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getBankName", "()Ljava/lang/String;", "setBankName", "(Ljava/lang/String;)V", "getBankIfsc", "setBankIfsc", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/common/entity/moneytransfer/UPISuggestedBankModel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UPISuggestedBankModel extends IJRPaytmDataModel {
    private String bankIfsc;
    private String bankName;
    private Integer serialNo;

    public UPISuggestedBankModel(Integer num, String str, String str2) {
        this.serialNo = num;
        this.bankName = str;
        this.bankIfsc = str2;
    }

    public static /* synthetic */ UPISuggestedBankModel copy$default(UPISuggestedBankModel uPISuggestedBankModel, Integer num, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = uPISuggestedBankModel.serialNo;
        }
        if ((i10 & 2) != 0) {
            str = uPISuggestedBankModel.bankName;
        }
        if ((i10 & 4) != 0) {
            str2 = uPISuggestedBankModel.bankIfsc;
        }
        return uPISuggestedBankModel.copy(num, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSerialNo() {
        return this.serialNo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBankIfsc() {
        return this.bankIfsc;
    }

    public final UPISuggestedBankModel copy(Integer serialNo, String bankName, String bankIfsc) {
        return new UPISuggestedBankModel(serialNo, bankName, bankIfsc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UPISuggestedBankModel)) {
            return false;
        }
        UPISuggestedBankModel uPISuggestedBankModel = (UPISuggestedBankModel) other;
        return Intrinsics.areEqual(this.serialNo, uPISuggestedBankModel.serialNo) && Intrinsics.areEqual(this.bankName, uPISuggestedBankModel.bankName) && Intrinsics.areEqual(this.bankIfsc, uPISuggestedBankModel.bankIfsc);
    }

    public final String getBankIfsc() {
        return this.bankIfsc;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final Integer getSerialNo() {
        return this.serialNo;
    }

    public int hashCode() {
        Integer num = this.serialNo;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.bankName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bankIfsc;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setBankIfsc(String str) {
        this.bankIfsc = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setSerialNo(Integer num) {
        this.serialNo = num;
    }

    public String toString() {
        return "UPISuggestedBankModel(serialNo=" + this.serialNo + ", bankName=" + this.bankName + ", bankIfsc=" + this.bankIfsc + ")";
    }
}
