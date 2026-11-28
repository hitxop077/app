package net.one97.paytm.pluginupi.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.Qq2TyU2J, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/Qq2TyU2J;", "LLj/N1vNRFSd;", "", SDKConstants.SEQUENCE_NUMBER, "Lnet/one97/paytm/pluginupi/common/model/EY5bX;", "upiTokenV2", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/EY5bX;)V", "component1", "()Ljava/lang/String;", "component2", "()Lnet/one97/paytm/pluginupi/common/model/EY5bX;", "copy", "(Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/EY5bX;)Lnet/one97/paytm/pluginupi/common/model/Qq2TyU2J;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSeqNo", "Lnet/one97/paytm/pluginupi/common/model/EY5bX;", "getUpiTokenV2", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiTokenV2Model extends Lj.N1vNRFSd {
    public static final int $stable = 8;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private final String seqNo;

    @SerializedName("respDetails")
    private final UpiTokenV2 upiTokenV2;

    public UpiTokenV2Model() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ UpiTokenV2Model copy$default(UpiTokenV2Model upiTokenV2Model, String str, UpiTokenV2 upiTokenV2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiTokenV2Model.seqNo;
        }
        if ((i10 & 2) != 0) {
            upiTokenV2 = upiTokenV2Model.upiTokenV2;
        }
        return upiTokenV2Model.copy(str, upiTokenV2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UpiTokenV2 getUpiTokenV2() {
        return this.upiTokenV2;
    }

    public final UpiTokenV2Model copy(String seqNo, UpiTokenV2 upiTokenV2) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        return new UpiTokenV2Model(seqNo, upiTokenV2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiTokenV2Model)) {
            return false;
        }
        UpiTokenV2Model upiTokenV2Model = (UpiTokenV2Model) other;
        return Intrinsics.areEqual(this.seqNo, upiTokenV2Model.seqNo) && Intrinsics.areEqual(this.upiTokenV2, upiTokenV2Model.upiTokenV2);
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final UpiTokenV2 getUpiTokenV2() {
        return this.upiTokenV2;
    }

    public int hashCode() {
        int iHashCode = this.seqNo.hashCode() * 31;
        UpiTokenV2 upiTokenV2 = this.upiTokenV2;
        return iHashCode + (upiTokenV2 == null ? 0 : upiTokenV2.hashCode());
    }

    public String toString() {
        return "UpiTokenV2Model(seqNo=" + this.seqNo + ", upiTokenV2=" + this.upiTokenV2 + ")";
    }

    public /* synthetic */ UpiTokenV2Model(String str, UpiTokenV2 upiTokenV2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : upiTokenV2);
    }

    public UpiTokenV2Model(String seqNo, UpiTokenV2 upiTokenV2) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        this.seqNo = seqNo;
        this.upiTokenV2 = upiTokenV2;
    }
}
