package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mj.JmXmcSi, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\nj\b\u0012\u0004\u0012\u00020\u0002`\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J \u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00020\nj\b\u0012\u0004\u0012\u00020\u0002`\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u008a\u0001\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\nj\b\u0012\u0004\u0012\u00020\u0002`\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0012J\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010*R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010'\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010*R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010-\u001a\u0004\b\u0006\u0010\u0015\"\u0004\b.\u0010/R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010-\u001a\u0004\b\u0007\u0010\u0015\"\u0004\b0\u0010/R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010'\u001a\u0004\b1\u0010\u0012\"\u0004\b2\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010'\u001a\u0004\b3\u0010\u0012\"\u0004\b4\u0010*R2\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\nj\b\u0012\u0004\u0012\u00020\u0002`\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\u001a\"\u0004\b7\u00108R$\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010-\u001a\u0004\b\r\u0010\u0015\"\u0004\b9\u0010/R$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010-\u001a\u0004\b\u000e\u0010\u0015\"\u0004\b:\u0010/¨\u0006;"}, d2 = {"LMj/JmXmcSi;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "name", "defaultAccRefId", "", "isPrimary", "isDefault", "pspName", "qrData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "linkedAccRefIds", "isCircleEligible", "isTransit", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "component6", "component7", "()Ljava/util/ArrayList;", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/Boolean;)LMj/JmXmcSi;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getDefaultAccRefId", "setDefaultAccRefId", "Ljava/lang/Boolean;", "setPrimary", "(Ljava/lang/Boolean;)V", "setDefault", "getPspName", "setPspName", "getQrData", "setQrData", "Ljava/util/ArrayList;", "getLinkedAccRefIds", "setLinkedAccRefIds", "(Ljava/util/ArrayList;)V", "setCircleEligible", "setTransit", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiVpaDetails extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("defaultAccRefId")
    private String defaultAccRefId;

    @SerializedName("isCircleEligible")
    private Boolean isCircleEligible;

    @SerializedName("isDefault")
    private Boolean isDefault;

    @SerializedName("isPrimary")
    private Boolean isPrimary;

    @SerializedName("isTransit")
    private Boolean isTransit;

    @SerializedName("linkedAccRefIds")
    private ArrayList<String> linkedAccRefIds;

    @SerializedName("name")
    private String name;

    @SerializedName("pspName")
    private String pspName;

    @SerializedName("qrData")
    private String qrData;

    public UpiVpaDetails() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiVpaDetails copy$default(UpiVpaDetails upiVpaDetails, String str, String str2, Boolean bool, Boolean bool2, String str3, String str4, ArrayList arrayList, Boolean bool3, Boolean bool4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiVpaDetails.name;
        }
        if ((i10 & 2) != 0) {
            str2 = upiVpaDetails.defaultAccRefId;
        }
        if ((i10 & 4) != 0) {
            bool = upiVpaDetails.isPrimary;
        }
        if ((i10 & 8) != 0) {
            bool2 = upiVpaDetails.isDefault;
        }
        if ((i10 & 16) != 0) {
            str3 = upiVpaDetails.pspName;
        }
        if ((i10 & 32) != 0) {
            str4 = upiVpaDetails.qrData;
        }
        if ((i10 & 64) != 0) {
            arrayList = upiVpaDetails.linkedAccRefIds;
        }
        if ((i10 & 128) != 0) {
            bool3 = upiVpaDetails.isCircleEligible;
        }
        if ((i10 & 256) != 0) {
            bool4 = upiVpaDetails.isTransit;
        }
        Boolean bool5 = bool3;
        Boolean bool6 = bool4;
        String str5 = str4;
        ArrayList arrayList2 = arrayList;
        String str6 = str3;
        Boolean bool7 = bool;
        return upiVpaDetails.copy(str, str2, bool7, bool2, str6, str5, arrayList2, bool5, bool6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDefaultAccRefId() {
        return this.defaultAccRefId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsDefault() {
        return this.isDefault;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQrData() {
        return this.qrData;
    }

    public final ArrayList<String> component7() {
        return this.linkedAccRefIds;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsCircleEligible() {
        return this.isCircleEligible;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsTransit() {
        return this.isTransit;
    }

    public final UpiVpaDetails copy(String name, String defaultAccRefId, Boolean isPrimary, Boolean isDefault, String pspName, String qrData, ArrayList<String> linkedAccRefIds, Boolean isCircleEligible, Boolean isTransit) {
        Intrinsics.checkNotNullParameter(linkedAccRefIds, "linkedAccRefIds");
        return new UpiVpaDetails(name, defaultAccRefId, isPrimary, isDefault, pspName, qrData, linkedAccRefIds, isCircleEligible, isTransit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiVpaDetails)) {
            return false;
        }
        UpiVpaDetails upiVpaDetails = (UpiVpaDetails) other;
        return Intrinsics.areEqual(this.name, upiVpaDetails.name) && Intrinsics.areEqual(this.defaultAccRefId, upiVpaDetails.defaultAccRefId) && Intrinsics.areEqual(this.isPrimary, upiVpaDetails.isPrimary) && Intrinsics.areEqual(this.isDefault, upiVpaDetails.isDefault) && Intrinsics.areEqual(this.pspName, upiVpaDetails.pspName) && Intrinsics.areEqual(this.qrData, upiVpaDetails.qrData) && Intrinsics.areEqual(this.linkedAccRefIds, upiVpaDetails.linkedAccRefIds) && Intrinsics.areEqual(this.isCircleEligible, upiVpaDetails.isCircleEligible) && Intrinsics.areEqual(this.isTransit, upiVpaDetails.isTransit);
    }

    public final String getDefaultAccRefId() {
        return this.defaultAccRefId;
    }

    public final ArrayList<String> getLinkedAccRefIds() {
        return this.linkedAccRefIds;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final String getQrData() {
        return this.qrData;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.defaultAccRefId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isPrimary;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isDefault;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.pspName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.qrData;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.linkedAccRefIds.hashCode()) * 31;
        Boolean bool3 = this.isCircleEligible;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isTransit;
        return iHashCode7 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final Boolean isCircleEligible() {
        return this.isCircleEligible;
    }

    public final Boolean isDefault() {
        return this.isDefault;
    }

    public final Boolean isPrimary() {
        return this.isPrimary;
    }

    public final Boolean isTransit() {
        return this.isTransit;
    }

    public final void setCircleEligible(Boolean bool) {
        this.isCircleEligible = bool;
    }

    public final void setDefault(Boolean bool) {
        this.isDefault = bool;
    }

    public final void setDefaultAccRefId(String str) {
        this.defaultAccRefId = str;
    }

    public final void setLinkedAccRefIds(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.linkedAccRefIds = arrayList;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPrimary(Boolean bool) {
        this.isPrimary = bool;
    }

    public final void setPspName(String str) {
        this.pspName = str;
    }

    public final void setQrData(String str) {
        this.qrData = str;
    }

    public final void setTransit(Boolean bool) {
        this.isTransit = bool;
    }

    public String toString() {
        return "UpiVpaDetails(name=" + this.name + ", defaultAccRefId=" + this.defaultAccRefId + ", isPrimary=" + this.isPrimary + ", isDefault=" + this.isDefault + ", pspName=" + this.pspName + ", qrData=" + this.qrData + ", linkedAccRefIds=" + this.linkedAccRefIds + ", isCircleEligible=" + this.isCircleEligible + ", isTransit=" + this.isTransit + ")";
    }

    public /* synthetic */ UpiVpaDetails(String str, String str2, Boolean bool, Boolean bool2, String str3, String str4, ArrayList arrayList, Boolean bool3, Boolean bool4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : bool, (i10 & 8) != 0 ? null : bool2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? new ArrayList() : arrayList, (i10 & 128) != 0 ? null : bool3, (i10 & 256) != 0 ? null : bool4);
    }

    public UpiVpaDetails(String str, String str2, Boolean bool, Boolean bool2, String str3, String str4, ArrayList<String> linkedAccRefIds, Boolean bool3, Boolean bool4) {
        Intrinsics.checkNotNullParameter(linkedAccRefIds, "linkedAccRefIds");
        this.name = str;
        this.defaultAccRefId = str2;
        this.isPrimary = bool;
        this.isDefault = bool2;
        this.pspName = str3;
        this.qrData = str4;
        this.linkedAccRefIds = linkedAccRefIds;
        this.isCircleEligible = bool3;
        this.isTransit = bool4;
    }
}
