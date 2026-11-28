package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hg.ItX6BnZf, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"LHg/ItX6BnZf;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "msg", "LHg/AAnYcst;", "amountSplitDetail", "<init>", "(Ljava/lang/String;LHg/AAnYcst;)V", "component1", "()Ljava/lang/String;", "component2", "()LHg/AAnYcst;", "copy", "(Ljava/lang/String;LHg/AAnYcst;)LHg/ItX6BnZf;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMsg", "setMsg", "(Ljava/lang/String;)V", "LHg/AAnYcst;", "getAmountSplitDetail", "setAmountSplitDetail", "(LHg/AAnYcst;)V", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TxnDescInformatoryMsg extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("amountSplitDetail")
    private AmountSplitDetail amountSplitDetail;

    @SerializedName("msg")
    private String msg;

    public TxnDescInformatoryMsg() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TxnDescInformatoryMsg copy$default(TxnDescInformatoryMsg txnDescInformatoryMsg, String str, AmountSplitDetail amountSplitDetail, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = txnDescInformatoryMsg.msg;
        }
        if ((i10 & 2) != 0) {
            amountSplitDetail = txnDescInformatoryMsg.amountSplitDetail;
        }
        return txnDescInformatoryMsg.copy(str, amountSplitDetail);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AmountSplitDetail getAmountSplitDetail() {
        return this.amountSplitDetail;
    }

    public final TxnDescInformatoryMsg copy(String msg, AmountSplitDetail amountSplitDetail) {
        return new TxnDescInformatoryMsg(msg, amountSplitDetail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TxnDescInformatoryMsg)) {
            return false;
        }
        TxnDescInformatoryMsg txnDescInformatoryMsg = (TxnDescInformatoryMsg) other;
        return Intrinsics.areEqual(this.msg, txnDescInformatoryMsg.msg) && Intrinsics.areEqual(this.amountSplitDetail, txnDescInformatoryMsg.amountSplitDetail);
    }

    public final AmountSplitDetail getAmountSplitDetail() {
        return this.amountSplitDetail;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        String str = this.msg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AmountSplitDetail amountSplitDetail = this.amountSplitDetail;
        return iHashCode + (amountSplitDetail != null ? amountSplitDetail.hashCode() : 0);
    }

    public final void setAmountSplitDetail(AmountSplitDetail amountSplitDetail) {
        this.amountSplitDetail = amountSplitDetail;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public String toString() {
        return "TxnDescInformatoryMsg(msg=" + this.msg + ", amountSplitDetail=" + this.amountSplitDetail + ")";
    }

    public /* synthetic */ TxnDescInformatoryMsg(String str, AmountSplitDetail amountSplitDetail, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : amountSplitDetail);
    }

    public TxnDescInformatoryMsg(String str, AmountSplitDetail amountSplitDetail) {
        this.msg = str;
        this.amountSplitDetail = amountSplitDetail;
    }
}
