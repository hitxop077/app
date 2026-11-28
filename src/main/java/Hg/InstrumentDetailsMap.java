package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hg.Bv3FS, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ$\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bHÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JR\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010 R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010 R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010 R6\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"LHg/Bv3FS;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "label", "value", "logoUrl", "Ljava/util/ArrayList;", "LHg/VI3TfJlk;", "Lkotlin/collections/ArrayList;", "logoOrder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/ArrayList;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)LHg/Bv3FS;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLabel", "setLabel", "(Ljava/lang/String;)V", "getValue", "setValue", "getLogoUrl", "setLogoUrl", "Ljava/util/ArrayList;", "getLogoOrder", "setLogoOrder", "(Ljava/util/ArrayList;)V", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InstrumentDetailsMap extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("label")
    private String label;

    @SerializedName("logoOrder")
    private ArrayList<LogoOrder> logoOrder;

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName("value")
    private String value;

    public InstrumentDetailsMap() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InstrumentDetailsMap copy$default(InstrumentDetailsMap instrumentDetailsMap, String str, String str2, String str3, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = instrumentDetailsMap.label;
        }
        if ((i10 & 2) != 0) {
            str2 = instrumentDetailsMap.value;
        }
        if ((i10 & 4) != 0) {
            str3 = instrumentDetailsMap.logoUrl;
        }
        if ((i10 & 8) != 0) {
            arrayList = instrumentDetailsMap.logoOrder;
        }
        return instrumentDetailsMap.copy(str, str2, str3, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final ArrayList<LogoOrder> component4() {
        return this.logoOrder;
    }

    public final InstrumentDetailsMap copy(String label, String value, String logoUrl, ArrayList<LogoOrder> logoOrder) {
        return new InstrumentDetailsMap(label, value, logoUrl, logoOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentDetailsMap)) {
            return false;
        }
        InstrumentDetailsMap instrumentDetailsMap = (InstrumentDetailsMap) other;
        return Intrinsics.areEqual(this.label, instrumentDetailsMap.label) && Intrinsics.areEqual(this.value, instrumentDetailsMap.value) && Intrinsics.areEqual(this.logoUrl, instrumentDetailsMap.logoUrl) && Intrinsics.areEqual(this.logoOrder, instrumentDetailsMap.logoOrder);
    }

    public final String getLabel() {
        return this.label;
    }

    public final ArrayList<LogoOrder> getLogoOrder() {
        return this.logoOrder;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logoUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ArrayList<LogoOrder> arrayList = this.logoOrder;
        return iHashCode3 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setLogoOrder(ArrayList<LogoOrder> arrayList) {
        this.logoOrder = arrayList;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "InstrumentDetailsMap(label=" + this.label + ", value=" + this.value + ", logoUrl=" + this.logoUrl + ", logoOrder=" + this.logoOrder + ")";
    }

    public /* synthetic */ InstrumentDetailsMap(String str, String str2, String str3, ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : arrayList);
    }

    public InstrumentDetailsMap(String str, String str2, String str3, ArrayList<LogoOrder> arrayList) {
        this.label = str;
        this.value = str2;
        this.logoUrl = str3;
        this.logoOrder = arrayList;
    }
}
