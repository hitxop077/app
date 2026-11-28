package An;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: An.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ:\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010!¨\u0006$"}, d2 = {"LAn/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "LAn/MY3jR;", "actionList", "", "version", "source", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)LAn/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getActionList", "setActionList", "(Ljava/util/List;)V", "Ljava/lang/String;", "getVersion", "setVersion", "(Ljava/lang/String;)V", "getSource", "setSource", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiSmsConfig extends IJRPaytmDataModel {

    @SerializedName("actionList")
    private List<UpiSmsActionItem> actionList;

    @SerializedName("source")
    private String source;

    @SerializedName("version")
    private String version;

    public UpiSmsConfig() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiSmsConfig copy$default(UpiSmsConfig upiSmsConfig, List list, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = upiSmsConfig.actionList;
        }
        if ((i10 & 2) != 0) {
            str = upiSmsConfig.version;
        }
        if ((i10 & 4) != 0) {
            str2 = upiSmsConfig.source;
        }
        return upiSmsConfig.copy(list, str, str2);
    }

    public final List<UpiSmsActionItem> component1() {
        return this.actionList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final UpiSmsConfig copy(List<UpiSmsActionItem> actionList, String version, String source) {
        return new UpiSmsConfig(actionList, version, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiSmsConfig)) {
            return false;
        }
        UpiSmsConfig upiSmsConfig = (UpiSmsConfig) other;
        return Intrinsics.areEqual(this.actionList, upiSmsConfig.actionList) && Intrinsics.areEqual(this.version, upiSmsConfig.version) && Intrinsics.areEqual(this.source, upiSmsConfig.source);
    }

    public final List<UpiSmsActionItem> getActionList() {
        return this.actionList;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        List<UpiSmsActionItem> list = this.actionList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.version;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.source;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setActionList(List<UpiSmsActionItem> list) {
        this.actionList = list;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return "UpiSmsConfig(actionList=" + this.actionList + ", version=" + this.version + ", source=" + this.source + ")";
    }

    public /* synthetic */ UpiSmsConfig(List list, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
    }

    public UpiSmsConfig(List<UpiSmsActionItem> list, String str, String str2) {
        this.actionList = list;
        this.version = str;
        this.source = str2;
    }
}
