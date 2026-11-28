package net.one97.paytm.common.entity.passbook.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import p289jd.UTHInstrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJt\u0010\u001d\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0016J\u0010\u0010 \u001a\u00020\rHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b-\u0010\u0016R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b.\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b/\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b0\u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u0010\u001c¨\u00063"}, d2 = {"Lnet/one97/paytm/common/entity/passbook/model/PTLUthTransactionItem;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "Ljd/U080F;", "uthInstrumentList", "", "txnDate", "", "amount", "txnIndicator", "sourceTxnId", "statusKey", TxnTagBottomSheetV3.STREAM_SOURCE, "", "txnType", "<init>", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/Long;", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Integer;", "copy", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lnet/one97/paytm/common/entity/passbook/model/PTLUthTransactionItem;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getUthInstrumentList", "Ljava/lang/Long;", "getTxnDate", "Ljava/lang/String;", "getAmount", "getTxnIndicator", "getSourceTxnId", "getStatusKey", "getStreamSource", "Ljava/lang/Integer;", "getTxnType", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PTLUthTransactionItem implements IJRDataModel {

    @SerializedName("amount")
    private final String amount;

    @SerializedName("sourceTxnId")
    private final String sourceTxnId;

    @SerializedName("statusKey")
    private final String statusKey;

    @SerializedName(TxnTagBottomSheetV3.STREAM_SOURCE)
    private final String streamSource;

    @SerializedName("txnDate")
    private final Long txnDate;

    @SerializedName("txnIndicator")
    private final String txnIndicator;

    @SerializedName("txnType")
    private final Integer txnType;

    @SerializedName("uthInstrument")
    private final List<UTHInstrument> uthInstrumentList;

    public PTLUthTransactionItem(List<UTHInstrument> list, Long l10, String str, String str2, String sourceTxnId, String str3, String str4, Integer num) {
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        this.uthInstrumentList = list;
        this.txnDate = l10;
        this.amount = str;
        this.txnIndicator = str2;
        this.sourceTxnId = sourceTxnId;
        this.statusKey = str3;
        this.streamSource = str4;
        this.txnType = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PTLUthTransactionItem copy$default(PTLUthTransactionItem pTLUthTransactionItem, List list, Long l10, String str, String str2, String str3, String str4, String str5, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = pTLUthTransactionItem.uthInstrumentList;
        }
        if ((i10 & 2) != 0) {
            l10 = pTLUthTransactionItem.txnDate;
        }
        if ((i10 & 4) != 0) {
            str = pTLUthTransactionItem.amount;
        }
        if ((i10 & 8) != 0) {
            str2 = pTLUthTransactionItem.txnIndicator;
        }
        if ((i10 & 16) != 0) {
            str3 = pTLUthTransactionItem.sourceTxnId;
        }
        if ((i10 & 32) != 0) {
            str4 = pTLUthTransactionItem.statusKey;
        }
        if ((i10 & 64) != 0) {
            str5 = pTLUthTransactionItem.streamSource;
        }
        if ((i10 & 128) != 0) {
            num = pTLUthTransactionItem.txnType;
        }
        String str6 = str5;
        Integer num2 = num;
        String str7 = str3;
        String str8 = str4;
        return pTLUthTransactionItem.copy(list, l10, str, str2, str7, str8, str6, num2);
    }

    public final List<UTHInstrument> component1() {
        return this.uthInstrumentList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getTxnDate() {
        return this.txnDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTxnIndicator() {
        return this.txnIndicator;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSourceTxnId() {
        return this.sourceTxnId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatusKey() {
        return this.statusKey;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStreamSource() {
        return this.streamSource;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getTxnType() {
        return this.txnType;
    }

    public final PTLUthTransactionItem copy(List<UTHInstrument> uthInstrumentList, Long txnDate, String amount, String txnIndicator, String sourceTxnId, String statusKey, String streamSource, Integer txnType) {
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        return new PTLUthTransactionItem(uthInstrumentList, txnDate, amount, txnIndicator, sourceTxnId, statusKey, streamSource, txnType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PTLUthTransactionItem)) {
            return false;
        }
        PTLUthTransactionItem pTLUthTransactionItem = (PTLUthTransactionItem) other;
        return Intrinsics.areEqual(this.uthInstrumentList, pTLUthTransactionItem.uthInstrumentList) && Intrinsics.areEqual(this.txnDate, pTLUthTransactionItem.txnDate) && Intrinsics.areEqual(this.amount, pTLUthTransactionItem.amount) && Intrinsics.areEqual(this.txnIndicator, pTLUthTransactionItem.txnIndicator) && Intrinsics.areEqual(this.sourceTxnId, pTLUthTransactionItem.sourceTxnId) && Intrinsics.areEqual(this.statusKey, pTLUthTransactionItem.statusKey) && Intrinsics.areEqual(this.streamSource, pTLUthTransactionItem.streamSource) && Intrinsics.areEqual(this.txnType, pTLUthTransactionItem.txnType);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getSourceTxnId() {
        return this.sourceTxnId;
    }

    public final String getStatusKey() {
        return this.statusKey;
    }

    public final String getStreamSource() {
        return this.streamSource;
    }

    public final Long getTxnDate() {
        return this.txnDate;
    }

    public final String getTxnIndicator() {
        return this.txnIndicator;
    }

    public final Integer getTxnType() {
        return this.txnType;
    }

    public final List<UTHInstrument> getUthInstrumentList() {
        return this.uthInstrumentList;
    }

    public int hashCode() {
        List<UTHInstrument> list = this.uthInstrumentList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l10 = this.txnDate;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.amount;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.txnIndicator;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.sourceTxnId.hashCode()) * 31;
        String str3 = this.statusKey;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.streamSource;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.txnType;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "PTLUthTransactionItem(uthInstrumentList=" + this.uthInstrumentList + ", txnDate=" + this.txnDate + ", amount=" + this.amount + ", txnIndicator=" + this.txnIndicator + ", sourceTxnId=" + this.sourceTxnId + ", statusKey=" + this.statusKey + ", streamSource=" + this.streamSource + ", txnType=" + this.txnType + ")";
    }

    public /* synthetic */ PTLUthTransactionItem(List list, Long l10, String str, String str2, String str3, String str4, String str5, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : num);
    }
}
