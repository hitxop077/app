package p692wn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: wn.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001BÃ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0006\u0012`\b\u0002\u0010\b\u001aZ\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0006\u0018\u00010\u0005j,\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0006\u0018\u0001`\u0006\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ0\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012Jh\u0010\u0013\u001aZ\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0006\u0018\u00010\u0005j,\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0006\u0018\u0001`\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u001e\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JÌ\u0001\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00062`\b\u0002\u0010\b\u001aZ\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0006\u0018\u00010\u0005j,\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0006\u0018\u0001`\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010$R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010!\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010$RB\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010*Rz\u0010\b\u001aZ\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0006\u0018\u00010\u0005j,\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0006\u0018\u0001`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010'\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010*R0\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u00100¨\u00061"}, d2 = {"Lwn/LNd998w;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "senderRegex", "bodyNegativeRegex", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "defaultBodyPositiveRegex", "senderWiseBodyPositiveRegex", "", "Lwn/N1vNRFSd;", "templates", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/Map;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/LinkedHashMap;", "component4", "component5", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/Map;)Lwn/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSenderRegex", "setSenderRegex", "(Ljava/lang/String;)V", "getBodyNegativeRegex", "setBodyNegativeRegex", "Ljava/util/LinkedHashMap;", "getDefaultBodyPositiveRegex", "setDefaultBodyPositiveRegex", "(Ljava/util/LinkedHashMap;)V", "getSenderWiseBodyPositiveRegex", "setSenderWiseBodyPositiveRegex", "Ljava/util/Map;", "getTemplates", "setTemplates", "(Ljava/util/Map;)V", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RechargeSmsRegex extends IJRPaytmDataModel {

    @SerializedName("bodyNegativeRegex")
    private String bodyNegativeRegex;

    @SerializedName("defaultBodyPositiveRegex")
    private LinkedHashMap<String, String> defaultBodyPositiveRegex;

    @SerializedName("senderRegex")
    private String senderRegex;

    @SerializedName("senderWiseBodyPositiveRegex")
    private LinkedHashMap<String, LinkedHashMap<String, String>> senderWiseBodyPositiveRegex;

    @SerializedName("templates")
    private Map<String, Template> templates;

    public RechargeSmsRegex() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RechargeSmsRegex copy$default(RechargeSmsRegex rechargeSmsRegex, String str, String str2, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rechargeSmsRegex.senderRegex;
        }
        if ((i10 & 2) != 0) {
            str2 = rechargeSmsRegex.bodyNegativeRegex;
        }
        if ((i10 & 4) != 0) {
            linkedHashMap = rechargeSmsRegex.defaultBodyPositiveRegex;
        }
        if ((i10 & 8) != 0) {
            linkedHashMap2 = rechargeSmsRegex.senderWiseBodyPositiveRegex;
        }
        if ((i10 & 16) != 0) {
            map = rechargeSmsRegex.templates;
        }
        Map map2 = map;
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        return rechargeSmsRegex.copy(str, str2, linkedHashMap3, linkedHashMap2, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSenderRegex() {
        return this.senderRegex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBodyNegativeRegex() {
        return this.bodyNegativeRegex;
    }

    public final LinkedHashMap<String, String> component3() {
        return this.defaultBodyPositiveRegex;
    }

    public final LinkedHashMap<String, LinkedHashMap<String, String>> component4() {
        return this.senderWiseBodyPositiveRegex;
    }

    public final Map<String, Template> component5() {
        return this.templates;
    }

    public final RechargeSmsRegex copy(String senderRegex, String bodyNegativeRegex, LinkedHashMap<String, String> defaultBodyPositiveRegex, LinkedHashMap<String, LinkedHashMap<String, String>> senderWiseBodyPositiveRegex, Map<String, Template> templates) {
        return new RechargeSmsRegex(senderRegex, bodyNegativeRegex, defaultBodyPositiveRegex, senderWiseBodyPositiveRegex, templates);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RechargeSmsRegex)) {
            return false;
        }
        RechargeSmsRegex rechargeSmsRegex = (RechargeSmsRegex) other;
        return Intrinsics.areEqual(this.senderRegex, rechargeSmsRegex.senderRegex) && Intrinsics.areEqual(this.bodyNegativeRegex, rechargeSmsRegex.bodyNegativeRegex) && Intrinsics.areEqual(this.defaultBodyPositiveRegex, rechargeSmsRegex.defaultBodyPositiveRegex) && Intrinsics.areEqual(this.senderWiseBodyPositiveRegex, rechargeSmsRegex.senderWiseBodyPositiveRegex) && Intrinsics.areEqual(this.templates, rechargeSmsRegex.templates);
    }

    public final String getBodyNegativeRegex() {
        return this.bodyNegativeRegex;
    }

    public final LinkedHashMap<String, String> getDefaultBodyPositiveRegex() {
        return this.defaultBodyPositiveRegex;
    }

    public final String getSenderRegex() {
        return this.senderRegex;
    }

    public final LinkedHashMap<String, LinkedHashMap<String, String>> getSenderWiseBodyPositiveRegex() {
        return this.senderWiseBodyPositiveRegex;
    }

    public final Map<String, Template> getTemplates() {
        return this.templates;
    }

    public int hashCode() {
        String str = this.senderRegex;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bodyNegativeRegex;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LinkedHashMap<String, String> linkedHashMap = this.defaultBodyPositiveRegex;
        int iHashCode3 = (iHashCode2 + (linkedHashMap == null ? 0 : linkedHashMap.hashCode())) * 31;
        LinkedHashMap<String, LinkedHashMap<String, String>> linkedHashMap2 = this.senderWiseBodyPositiveRegex;
        int iHashCode4 = (iHashCode3 + (linkedHashMap2 == null ? 0 : linkedHashMap2.hashCode())) * 31;
        Map<String, Template> map = this.templates;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final void setBodyNegativeRegex(String str) {
        this.bodyNegativeRegex = str;
    }

    public final void setDefaultBodyPositiveRegex(LinkedHashMap<String, String> linkedHashMap) {
        this.defaultBodyPositiveRegex = linkedHashMap;
    }

    public final void setSenderRegex(String str) {
        this.senderRegex = str;
    }

    public final void setSenderWiseBodyPositiveRegex(LinkedHashMap<String, LinkedHashMap<String, String>> linkedHashMap) {
        this.senderWiseBodyPositiveRegex = linkedHashMap;
    }

    public final void setTemplates(Map<String, Template> map) {
        this.templates = map;
    }

    public String toString() {
        return "RechargeSmsRegex(senderRegex=" + this.senderRegex + ", bodyNegativeRegex=" + this.bodyNegativeRegex + ", defaultBodyPositiveRegex=" + this.defaultBodyPositiveRegex + ", senderWiseBodyPositiveRegex=" + this.senderWiseBodyPositiveRegex + ", templates=" + this.templates + ")";
    }

    public /* synthetic */ RechargeSmsRegex(String str, String str2, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : linkedHashMap, (i10 & 8) != 0 ? null : linkedHashMap2, (i10 & 16) != 0 ? null : map);
    }

    public RechargeSmsRegex(String str, String str2, LinkedHashMap<String, String> linkedHashMap, LinkedHashMap<String, LinkedHashMap<String, String>> linkedHashMap2, Map<String, Template> map) {
        this.senderRegex = str;
        this.bodyNegativeRegex = str2;
        this.defaultBodyPositiveRegex = linkedHashMap;
        this.senderWiseBodyPositiveRegex = linkedHashMap2;
        this.templates = map;
    }
}
