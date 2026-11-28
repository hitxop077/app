package com.aa.beans;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/aa/beans/FIFetchBean;", "", "txnid", "", "ver", "Stimestamp", "FI", "", "Lcom/aa/beans/FinancialInformation;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getFI", "()Ljava/util/List;", "getStimestamp", "()Ljava/lang/String;", "getTxnid", "getVer", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FIFetchBean {
    private final List<FinancialInformation> FI;
    private final String Stimestamp;
    private final String txnid;
    private final String ver;

    public FIFetchBean(String txnid, String ver, String Stimestamp, List<FinancialInformation> FI) {
        Intrinsics.checkNotNullParameter(txnid, "txnid");
        Intrinsics.checkNotNullParameter(ver, "ver");
        Intrinsics.checkNotNullParameter(Stimestamp, "Stimestamp");
        Intrinsics.checkNotNullParameter(FI, "FI");
        this.txnid = txnid;
        this.ver = ver;
        this.Stimestamp = Stimestamp;
        this.FI = FI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FIFetchBean copy$default(FIFetchBean fIFetchBean, String str, String str2, String str3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fIFetchBean.txnid;
        }
        if ((i10 & 2) != 0) {
            str2 = fIFetchBean.ver;
        }
        if ((i10 & 4) != 0) {
            str3 = fIFetchBean.Stimestamp;
        }
        if ((i10 & 8) != 0) {
            list = fIFetchBean.FI;
        }
        return fIFetchBean.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTxnid() {
        return this.txnid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVer() {
        return this.ver;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStimestamp() {
        return this.Stimestamp;
    }

    public final List<FinancialInformation> component4() {
        return this.FI;
    }

    public final FIFetchBean copy(String txnid, String ver, String Stimestamp, List<FinancialInformation> FI) {
        Intrinsics.checkNotNullParameter(txnid, "txnid");
        Intrinsics.checkNotNullParameter(ver, "ver");
        Intrinsics.checkNotNullParameter(Stimestamp, "Stimestamp");
        Intrinsics.checkNotNullParameter(FI, "FI");
        return new FIFetchBean(txnid, ver, Stimestamp, FI);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FIFetchBean)) {
            return false;
        }
        FIFetchBean fIFetchBean = (FIFetchBean) other;
        return Intrinsics.areEqual(this.txnid, fIFetchBean.txnid) && Intrinsics.areEqual(this.ver, fIFetchBean.ver) && Intrinsics.areEqual(this.Stimestamp, fIFetchBean.Stimestamp) && Intrinsics.areEqual(this.FI, fIFetchBean.FI);
    }

    public final List<FinancialInformation> getFI() {
        return this.FI;
    }

    public final String getStimestamp() {
        return this.Stimestamp;
    }

    public final String getTxnid() {
        return this.txnid;
    }

    public final String getVer() {
        return this.ver;
    }

    public int hashCode() {
        return (((((this.txnid.hashCode() * 31) + this.ver.hashCode()) * 31) + this.Stimestamp.hashCode()) * 31) + this.FI.hashCode();
    }

    public String toString() {
        return "FIFetchBean(txnid=" + this.txnid + ", ver=" + this.ver + ", Stimestamp=" + this.Stimestamp + ", FI=" + this.FI + ')';
    }
}
