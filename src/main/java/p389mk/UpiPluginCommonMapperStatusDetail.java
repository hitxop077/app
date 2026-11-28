package p389mk;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: mk.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t¨\u0006\u001b"}, d2 = {"Lmk/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "pspHandle", "pspName", "pspVpa", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmk/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPspHandle", "getPspName", "getPspVpa", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginCommonMapperStatusDetail extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("pspHandle")
    private final String pspHandle;

    @SerializedName("pspName")
    private final String pspName;

    @SerializedName("pspVpa")
    private final String pspVpa;

    public UpiPluginCommonMapperStatusDetail(String pspHandle, String pspName, String pspVpa) {
        Intrinsics.checkNotNullParameter(pspHandle, "pspHandle");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(pspVpa, "pspVpa");
        this.pspHandle = pspHandle;
        this.pspName = pspName;
        this.pspVpa = pspVpa;
    }

    public static /* synthetic */ UpiPluginCommonMapperStatusDetail copy$default(UpiPluginCommonMapperStatusDetail upiPluginCommonMapperStatusDetail, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginCommonMapperStatusDetail.pspHandle;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginCommonMapperStatusDetail.pspName;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPluginCommonMapperStatusDetail.pspVpa;
        }
        return upiPluginCommonMapperStatusDetail.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPspHandle() {
        return this.pspHandle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPspVpa() {
        return this.pspVpa;
    }

    public final UpiPluginCommonMapperStatusDetail copy(String pspHandle, String pspName, String pspVpa) {
        Intrinsics.checkNotNullParameter(pspHandle, "pspHandle");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(pspVpa, "pspVpa");
        return new UpiPluginCommonMapperStatusDetail(pspHandle, pspName, pspVpa);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginCommonMapperStatusDetail)) {
            return false;
        }
        UpiPluginCommonMapperStatusDetail upiPluginCommonMapperStatusDetail = (UpiPluginCommonMapperStatusDetail) other;
        return Intrinsics.areEqual(this.pspHandle, upiPluginCommonMapperStatusDetail.pspHandle) && Intrinsics.areEqual(this.pspName, upiPluginCommonMapperStatusDetail.pspName) && Intrinsics.areEqual(this.pspVpa, upiPluginCommonMapperStatusDetail.pspVpa);
    }

    public final String getPspHandle() {
        return this.pspHandle;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final String getPspVpa() {
        return this.pspVpa;
    }

    public int hashCode() {
        return (((this.pspHandle.hashCode() * 31) + this.pspName.hashCode()) * 31) + this.pspVpa.hashCode();
    }

    public String toString() {
        return "UpiPluginCommonMapperStatusDetail(pspHandle=" + this.pspHandle + ", pspName=" + this.pspName + ", pspVpa=" + this.pspVpa + ")";
    }
}
