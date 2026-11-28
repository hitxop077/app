package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mj.VVpVRy, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJF\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u001eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\u001eR*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"LMj/VVpVRy;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "npciHealthCategory", "npciHealthMsg", "txnAction", "", "upiBanksDown", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)LMj/VVpVRy;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getNpciHealthCategory", "setNpciHealthCategory", "(Ljava/lang/String;)V", "getNpciHealthMsg", "setNpciHealthMsg", "getTxnAction", "setTxnAction", "Ljava/util/List;", "getUpiBanksDown", "setUpiBanksDown", "(Ljava/util/List;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiMetaDetails extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("npciHealthCategory")
    private String npciHealthCategory;

    @SerializedName("npciHealthMsg")
    private String npciHealthMsg;

    @SerializedName("txnAction")
    private String txnAction;

    @SerializedName("banksDown")
    private List<String> upiBanksDown;

    public UpiMetaDetails() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiMetaDetails copy$default(UpiMetaDetails upiMetaDetails, String str, String str2, String str3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiMetaDetails.npciHealthCategory;
        }
        if ((i10 & 2) != 0) {
            str2 = upiMetaDetails.npciHealthMsg;
        }
        if ((i10 & 4) != 0) {
            str3 = upiMetaDetails.txnAction;
        }
        if ((i10 & 8) != 0) {
            list = upiMetaDetails.upiBanksDown;
        }
        return upiMetaDetails.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNpciHealthCategory() {
        return this.npciHealthCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNpciHealthMsg() {
        return this.npciHealthMsg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTxnAction() {
        return this.txnAction;
    }

    public final List<String> component4() {
        return this.upiBanksDown;
    }

    public final UpiMetaDetails copy(String npciHealthCategory, String npciHealthMsg, String txnAction, List<String> upiBanksDown) {
        return new UpiMetaDetails(npciHealthCategory, npciHealthMsg, txnAction, upiBanksDown);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiMetaDetails)) {
            return false;
        }
        UpiMetaDetails upiMetaDetails = (UpiMetaDetails) other;
        return Intrinsics.areEqual(this.npciHealthCategory, upiMetaDetails.npciHealthCategory) && Intrinsics.areEqual(this.npciHealthMsg, upiMetaDetails.npciHealthMsg) && Intrinsics.areEqual(this.txnAction, upiMetaDetails.txnAction) && Intrinsics.areEqual(this.upiBanksDown, upiMetaDetails.upiBanksDown);
    }

    public final String getNpciHealthCategory() {
        return this.npciHealthCategory;
    }

    public final String getNpciHealthMsg() {
        return this.npciHealthMsg;
    }

    public final String getTxnAction() {
        return this.txnAction;
    }

    public final List<String> getUpiBanksDown() {
        return this.upiBanksDown;
    }

    public int hashCode() {
        String str = this.npciHealthCategory;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.npciHealthMsg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.txnAction;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.upiBanksDown;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final void setNpciHealthCategory(String str) {
        this.npciHealthCategory = str;
    }

    public final void setNpciHealthMsg(String str) {
        this.npciHealthMsg = str;
    }

    public final void setTxnAction(String str) {
        this.txnAction = str;
    }

    public final void setUpiBanksDown(List<String> list) {
        this.upiBanksDown = list;
    }

    public String toString() {
        return "UpiMetaDetails(npciHealthCategory=" + this.npciHealthCategory + ", npciHealthMsg=" + this.npciHealthMsg + ", txnAction=" + this.txnAction + ", upiBanksDown=" + this.upiBanksDown + ")";
    }

    public /* synthetic */ UpiMetaDetails(String str, String str2, String str3, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : list);
    }

    public UpiMetaDetails(String str, String str2, String str3, List<String> list) {
        this.npciHealthCategory = str;
        this.npciHealthMsg = str2;
        this.txnAction = str3;
        this.upiBanksDown = list;
    }
}
