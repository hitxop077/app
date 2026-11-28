package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\"\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0004HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R&\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR&\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006)"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/TenuresForOrOffers;", "", "banks", "", "", "channels", "emiType", "mode", "subType", "tenures", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getBanks", "()Ljava/util/List;", "setBanks", "(Ljava/util/List;)V", "getChannels", "setChannels", "getEmiType", "()Ljava/lang/String;", "setEmiType", "(Ljava/lang/String;)V", "getMode", "setMode", "getSubType", "setSubType", "getTenures", "setTenures", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TenuresForOrOffers {
    public static final int $stable = 8;

    @SerializedName("banks")
    private List<String> banks;

    @SerializedName("channels")
    private List<String> channels;

    @SerializedName("emiType")
    private String emiType;

    @SerializedName("mode")
    private String mode;

    @SerializedName("subType")
    private List<String> subType;

    @SerializedName("tenures")
    private List<String> tenures;

    public TenuresForOrOffers(List<String> list, List<String> list2, String str, String str2, List<String> list3, List<String> list4) {
        this.banks = list;
        this.channels = list2;
        this.emiType = str;
        this.mode = str2;
        this.subType = list3;
        this.tenures = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TenuresForOrOffers copy$default(TenuresForOrOffers tenuresForOrOffers, List list, List list2, String str, String str2, List list3, List list4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = tenuresForOrOffers.banks;
        }
        if ((i10 & 2) != 0) {
            list2 = tenuresForOrOffers.channels;
        }
        if ((i10 & 4) != 0) {
            str = tenuresForOrOffers.emiType;
        }
        if ((i10 & 8) != 0) {
            str2 = tenuresForOrOffers.mode;
        }
        if ((i10 & 16) != 0) {
            list3 = tenuresForOrOffers.subType;
        }
        if ((i10 & 32) != 0) {
            list4 = tenuresForOrOffers.tenures;
        }
        List list5 = list3;
        List list6 = list4;
        return tenuresForOrOffers.copy(list, list2, str, str2, list5, list6);
    }

    public final List<String> component1() {
        return this.banks;
    }

    public final List<String> component2() {
        return this.channels;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmiType() {
        return this.emiType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    public final List<String> component5() {
        return this.subType;
    }

    public final List<String> component6() {
        return this.tenures;
    }

    public final TenuresForOrOffers copy(List<String> banks, List<String> channels, String emiType, String mode, List<String> subType, List<String> tenures) {
        return new TenuresForOrOffers(banks, channels, emiType, mode, subType, tenures);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenuresForOrOffers)) {
            return false;
        }
        TenuresForOrOffers tenuresForOrOffers = (TenuresForOrOffers) other;
        return Intrinsics.areEqual(this.banks, tenuresForOrOffers.banks) && Intrinsics.areEqual(this.channels, tenuresForOrOffers.channels) && Intrinsics.areEqual(this.emiType, tenuresForOrOffers.emiType) && Intrinsics.areEqual(this.mode, tenuresForOrOffers.mode) && Intrinsics.areEqual(this.subType, tenuresForOrOffers.subType) && Intrinsics.areEqual(this.tenures, tenuresForOrOffers.tenures);
    }

    public final List<String> getBanks() {
        return this.banks;
    }

    public final List<String> getChannels() {
        return this.channels;
    }

    public final String getEmiType() {
        return this.emiType;
    }

    public final String getMode() {
        return this.mode;
    }

    public final List<String> getSubType() {
        return this.subType;
    }

    public final List<String> getTenures() {
        return this.tenures;
    }

    public int hashCode() {
        List<String> list = this.banks;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.channels;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.emiType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mode;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list3 = this.subType;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.tenures;
        return iHashCode5 + (list4 != null ? list4.hashCode() : 0);
    }

    public final void setBanks(List<String> list) {
        this.banks = list;
    }

    public final void setChannels(List<String> list) {
        this.channels = list;
    }

    public final void setEmiType(String str) {
        this.emiType = str;
    }

    public final void setMode(String str) {
        this.mode = str;
    }

    public final void setSubType(List<String> list) {
        this.subType = list;
    }

    public final void setTenures(List<String> list) {
        this.tenures = list;
    }

    public String toString() {
        return "TenuresForOrOffers(banks=" + this.banks + ", channels=" + this.channels + ", emiType=" + this.emiType + ", mode=" + this.mode + ", subType=" + this.subType + ", tenures=" + this.tenures + ")";
    }
}
