package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hg.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012(\b\u0002\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J0\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0082\u0001\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022(\b\u0002\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010'R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010$\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010'R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010$\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010'RB\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010/R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010$\u001a\u0004\b0\u0010\u0010\"\u0004\b1\u0010'R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00102\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u00105R$\u0010\f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00102\u001a\u0004\b6\u0010\u0017\"\u0004\b7\u00105¨\u00068"}, d2 = {"LHg/LNd998w;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "ctaType", "label", "valueType", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "value", "logoUrl", "Ljava/lang/Integer;", "version", "order", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/HashMap;", "component5", "component6", "()Ljava/lang/Integer;", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)LHg/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCtaType", "setCtaType", "(Ljava/lang/String;)V", "getLabel", "setLabel", "getValueType", "setValueType", "Ljava/util/HashMap;", "getValue", "setValue", "(Ljava/util/HashMap;)V", "getLogoUrl", "setLogoUrl", "Ljava/lang/Integer;", "getVersion", "setVersion", "(Ljava/lang/Integer;)V", "getOrder", "setOrder", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CtaMap extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("ctaType")
    private String ctaType;

    @SerializedName("label")
    private String label;

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName("order")
    private Integer order;

    @SerializedName("value")
    private HashMap<String, String> value;

    @SerializedName("valueType")
    private String valueType;

    @SerializedName("version")
    private Integer version;

    public CtaMap() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CtaMap copy$default(CtaMap ctaMap, String str, String str2, String str3, HashMap map, String str4, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ctaMap.ctaType;
        }
        if ((i10 & 2) != 0) {
            str2 = ctaMap.label;
        }
        if ((i10 & 4) != 0) {
            str3 = ctaMap.valueType;
        }
        if ((i10 & 8) != 0) {
            map = ctaMap.value;
        }
        if ((i10 & 16) != 0) {
            str4 = ctaMap.logoUrl;
        }
        if ((i10 & 32) != 0) {
            num = ctaMap.version;
        }
        if ((i10 & 64) != 0) {
            num2 = ctaMap.order;
        }
        Integer num3 = num;
        Integer num4 = num2;
        String str5 = str4;
        String str6 = str3;
        return ctaMap.copy(str, str2, str6, map, str5, num3, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtaType() {
        return this.ctaType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValueType() {
        return this.valueType;
    }

    public final HashMap<String, String> component4() {
        return this.value;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getOrder() {
        return this.order;
    }

    public final CtaMap copy(String ctaType, String label, String valueType, HashMap<String, String> value, String logoUrl, Integer version, Integer order) {
        return new CtaMap(ctaType, label, valueType, value, logoUrl, version, order);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaMap)) {
            return false;
        }
        CtaMap ctaMap = (CtaMap) other;
        return Intrinsics.areEqual(this.ctaType, ctaMap.ctaType) && Intrinsics.areEqual(this.label, ctaMap.label) && Intrinsics.areEqual(this.valueType, ctaMap.valueType) && Intrinsics.areEqual(this.value, ctaMap.value) && Intrinsics.areEqual(this.logoUrl, ctaMap.logoUrl) && Intrinsics.areEqual(this.version, ctaMap.version) && Intrinsics.areEqual(this.order, ctaMap.order);
    }

    public final String getCtaType() {
        return this.ctaType;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final Integer getOrder() {
        return this.order;
    }

    public final HashMap<String, String> getValue() {
        return this.value;
    }

    public final String getValueType() {
        return this.valueType;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.ctaType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.label;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.valueType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        HashMap<String, String> map = this.value;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str4 = this.logoUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.version;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.order;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final void setCtaType(String str) {
        this.ctaType = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setOrder(Integer num) {
        this.order = num;
    }

    public final void setValue(HashMap<String, String> map) {
        this.value = map;
    }

    public final void setValueType(String str) {
        this.valueType = str;
    }

    public final void setVersion(Integer num) {
        this.version = num;
    }

    public String toString() {
        return "CtaMap(ctaType=" + this.ctaType + ", label=" + this.label + ", valueType=" + this.valueType + ", value=" + this.value + ", logoUrl=" + this.logoUrl + ", version=" + this.version + ", order=" + this.order + ")";
    }

    public /* synthetic */ CtaMap(String str, String str2, String str3, HashMap map, String str4, Integer num, Integer num2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : map, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : num, (i10 & 64) != 0 ? null : num2);
    }

    public CtaMap(String str, String str2, String str3, HashMap<String, String> map, String str4, Integer num, Integer num2) {
        this.ctaType = str;
        this.label = str2;
        this.valueType = str3;
        this.value = map;
        this.logoUrl = str4;
        this.version = num;
        this.order = num2;
    }
}
