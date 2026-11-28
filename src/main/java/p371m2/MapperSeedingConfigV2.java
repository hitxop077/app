package p371m2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: m2.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u001b"}, d2 = {"Lm2/AAnYcst;", "", "", "", "customType", "ipms", "", "sessionLimit", "opms", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/util/List;", "()Ljava/util/List;", "aXYSYCVY", "eLbhX59K", "Ljava/lang/Integer;", "zDWsfFRp", "()Ljava/lang/Integer;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MapperSeedingConfigV2 {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("ipms")
    private final List<String> ipms;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("sessionLimit")
    private final Integer sessionLimit;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("customType")
    private final List<String> customType;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("opms")
    private final List<String> opms;

    public MapperSeedingConfigV2() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final List getIpms() {
        return this.ipms;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final List getOpms() {
        return this.opms;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapperSeedingConfigV2)) {
            return false;
        }
        MapperSeedingConfigV2 mapperSeedingConfigV2 = (MapperSeedingConfigV2) other;
        return Intrinsics.areEqual(this.customType, mapperSeedingConfigV2.customType) && Intrinsics.areEqual(this.ipms, mapperSeedingConfigV2.ipms) && Intrinsics.areEqual(this.sessionLimit, mapperSeedingConfigV2.sessionLimit) && Intrinsics.areEqual(this.opms, mapperSeedingConfigV2.opms);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final List getCustomType() {
        return this.customType;
    }

    public int hashCode() {
        List<String> list = this.customType;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.ipms;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.sessionLimit;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list3 = this.opms;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "MapperSeedingConfigV2(customType=" + this.customType + ", ipms=" + this.ipms + ", sessionLimit=" + this.sessionLimit + ", opms=" + this.opms + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final Integer getSessionLimit() {
        return this.sessionLimit;
    }

    public MapperSeedingConfigV2(List list, List list2, Integer num, List list3) {
        this.customType = list;
        this.ipms = list2;
        this.sessionLimit = num;
        this.opms = list3;
    }

    public /* synthetic */ MapperSeedingConfigV2(List list, List list2, Integer num, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : list3);
    }
}
