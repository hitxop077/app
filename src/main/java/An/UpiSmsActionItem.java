package An;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: An.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012(\b\u0002\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ0\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012Jj\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022(\b\u0002\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b#\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b$\u0010\rRB\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0012\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"LAn/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "actionType", "actionLabel", "bodyPosRegex", "bodyNegRegex", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "ifscMap", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/HashMap;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)LAn/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getActionType", "getActionLabel", "setActionLabel", "(Ljava/lang/String;)V", "getBodyPosRegex", "getBodyNegRegex", "Ljava/util/HashMap;", "getIfscMap", "setIfscMap", "(Ljava/util/HashMap;)V", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiSmsActionItem extends IJRPaytmDataModel {

    @SerializedName("actionLabel")
    private String actionLabel;

    @SerializedName("actionType")
    private final String actionType;

    @SerializedName("bodyNegRegex")
    private final String bodyNegRegex;

    @SerializedName("bodyPosRegex")
    private final String bodyPosRegex;

    @SerializedName("ifscMap")
    private HashMap<String, String> ifscMap;

    public UpiSmsActionItem() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiSmsActionItem copy$default(UpiSmsActionItem upiSmsActionItem, String str, String str2, String str3, String str4, HashMap map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiSmsActionItem.actionType;
        }
        if ((i10 & 2) != 0) {
            str2 = upiSmsActionItem.actionLabel;
        }
        if ((i10 & 4) != 0) {
            str3 = upiSmsActionItem.bodyPosRegex;
        }
        if ((i10 & 8) != 0) {
            str4 = upiSmsActionItem.bodyNegRegex;
        }
        if ((i10 & 16) != 0) {
            map = upiSmsActionItem.ifscMap;
        }
        HashMap map2 = map;
        String str5 = str3;
        return upiSmsActionItem.copy(str, str2, str5, str4, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActionType() {
        return this.actionType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionLabel() {
        return this.actionLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBodyPosRegex() {
        return this.bodyPosRegex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBodyNegRegex() {
        return this.bodyNegRegex;
    }

    public final HashMap<String, String> component5() {
        return this.ifscMap;
    }

    public final UpiSmsActionItem copy(String actionType, String actionLabel, String bodyPosRegex, String bodyNegRegex, HashMap<String, String> ifscMap) {
        return new UpiSmsActionItem(actionType, actionLabel, bodyPosRegex, bodyNegRegex, ifscMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiSmsActionItem)) {
            return false;
        }
        UpiSmsActionItem upiSmsActionItem = (UpiSmsActionItem) other;
        return Intrinsics.areEqual(this.actionType, upiSmsActionItem.actionType) && Intrinsics.areEqual(this.actionLabel, upiSmsActionItem.actionLabel) && Intrinsics.areEqual(this.bodyPosRegex, upiSmsActionItem.bodyPosRegex) && Intrinsics.areEqual(this.bodyNegRegex, upiSmsActionItem.bodyNegRegex) && Intrinsics.areEqual(this.ifscMap, upiSmsActionItem.ifscMap);
    }

    public final String getActionLabel() {
        return this.actionLabel;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getBodyNegRegex() {
        return this.bodyNegRegex;
    }

    public final String getBodyPosRegex() {
        return this.bodyPosRegex;
    }

    public final HashMap<String, String> getIfscMap() {
        return this.ifscMap;
    }

    public int hashCode() {
        String str = this.actionType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.actionLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bodyPosRegex;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bodyNegRegex;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        HashMap<String, String> map = this.ifscMap;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final void setActionLabel(String str) {
        this.actionLabel = str;
    }

    public final void setIfscMap(HashMap<String, String> map) {
        this.ifscMap = map;
    }

    public String toString() {
        return "UpiSmsActionItem(actionType=" + this.actionType + ", actionLabel=" + this.actionLabel + ", bodyPosRegex=" + this.bodyPosRegex + ", bodyNegRegex=" + this.bodyNegRegex + ", ifscMap=" + this.ifscMap + ")";
    }

    public /* synthetic */ UpiSmsActionItem(String str, String str2, String str3, String str4, HashMap map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : map);
    }

    public UpiSmsActionItem(String str, String str2, String str3, String str4, HashMap<String, String> map) {
        this.actionType = str;
        this.actionLabel = str2;
        this.bodyPosRegex = str3;
        this.bodyNegRegex = str4;
        this.ifscMap = map;
    }
}
