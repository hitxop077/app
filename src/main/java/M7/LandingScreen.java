package M7;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: renamed from: M7.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ$\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0082\u0001\u0010\u0014\u001a\u00020\u00002\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÇ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0003H×\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018H×\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH×\u0003¢\u0006\u0004\b\u001e\u0010\u001fR6\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#R6\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010#R6\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010#R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010(\u001a\u0004\b,\u0010\u0012\"\u0004\b-\u0010+¨\u0006."}, d2 = {"LM7/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "normal", "mandatory", SFConstants.SF_WIDGET_OVERRULE, "", "cacheWaitTime", "networkWaitTime", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Long;Ljava/lang/Long;)V", "component1", "()Ljava/util/ArrayList;", "component2", "component3", "component4", "()Ljava/lang/Long;", "component5", "copy", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Long;Ljava/lang/Long;)LM7/MY3jR;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "getNormal", "setNormal", "(Ljava/util/ArrayList;)V", "getMandatory", "setMandatory", "getOverruled", "setOverruled", "Ljava/lang/Long;", "getCacheWaitTime", "setCacheWaitTime", "(Ljava/lang/Long;)V", "getNetworkWaitTime", "setNetworkWaitTime", "android-module-utilityCommon_paytmRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LandingScreen extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("cache_wait_time")
    private Long cacheWaitTime;

    @SerializedName("mandatory")
    private ArrayList<String> mandatory;

    @SerializedName("network_wait_time")
    private Long networkWaitTime;

    @SerializedName("normal")
    private ArrayList<String> normal;

    @SerializedName(SFConstants.SF_WIDGET_OVERRULE)
    private ArrayList<String> overruled;

    public LandingScreen() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LandingScreen copy$default(LandingScreen landingScreen, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Long l10, Long l11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = landingScreen.normal;
        }
        if ((i10 & 2) != 0) {
            arrayList2 = landingScreen.mandatory;
        }
        if ((i10 & 4) != 0) {
            arrayList3 = landingScreen.overruled;
        }
        if ((i10 & 8) != 0) {
            l10 = landingScreen.cacheWaitTime;
        }
        if ((i10 & 16) != 0) {
            l11 = landingScreen.networkWaitTime;
        }
        Long l12 = l11;
        ArrayList arrayList4 = arrayList3;
        return landingScreen.copy(arrayList, arrayList2, arrayList4, l10, l12);
    }

    public final ArrayList<String> component1() {
        return this.normal;
    }

    public final ArrayList<String> component2() {
        return this.mandatory;
    }

    public final ArrayList<String> component3() {
        return this.overruled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getCacheWaitTime() {
        return this.cacheWaitTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getNetworkWaitTime() {
        return this.networkWaitTime;
    }

    public final LandingScreen copy(ArrayList<String> normal, ArrayList<String> mandatory, ArrayList<String> overruled, Long cacheWaitTime, Long networkWaitTime) {
        return new LandingScreen(normal, mandatory, overruled, cacheWaitTime, networkWaitTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LandingScreen)) {
            return false;
        }
        LandingScreen landingScreen = (LandingScreen) other;
        return Intrinsics.areEqual(this.normal, landingScreen.normal) && Intrinsics.areEqual(this.mandatory, landingScreen.mandatory) && Intrinsics.areEqual(this.overruled, landingScreen.overruled) && Intrinsics.areEqual(this.cacheWaitTime, landingScreen.cacheWaitTime) && Intrinsics.areEqual(this.networkWaitTime, landingScreen.networkWaitTime);
    }

    public final Long getCacheWaitTime() {
        return this.cacheWaitTime;
    }

    public final ArrayList<String> getMandatory() {
        return this.mandatory;
    }

    public final Long getNetworkWaitTime() {
        return this.networkWaitTime;
    }

    public final ArrayList<String> getNormal() {
        return this.normal;
    }

    public final ArrayList<String> getOverruled() {
        return this.overruled;
    }

    public int hashCode() {
        ArrayList<String> arrayList = this.normal;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<String> arrayList2 = this.mandatory;
        int iHashCode2 = (iHashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<String> arrayList3 = this.overruled;
        int iHashCode3 = (iHashCode2 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        Long l10 = this.cacheWaitTime;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.networkWaitTime;
        return iHashCode4 + (l11 != null ? l11.hashCode() : 0);
    }

    public final void setCacheWaitTime(Long l10) {
        this.cacheWaitTime = l10;
    }

    public final void setMandatory(ArrayList<String> arrayList) {
        this.mandatory = arrayList;
    }

    public final void setNetworkWaitTime(Long l10) {
        this.networkWaitTime = l10;
    }

    public final void setNormal(ArrayList<String> arrayList) {
        this.normal = arrayList;
    }

    public final void setOverruled(ArrayList<String> arrayList) {
        this.overruled = arrayList;
    }

    public String toString() {
        return "LandingScreen(normal=" + this.normal + ", mandatory=" + this.mandatory + ", overruled=" + this.overruled + ", cacheWaitTime=" + this.cacheWaitTime + ", networkWaitTime=" + this.networkWaitTime + ")";
    }

    public /* synthetic */ LandingScreen(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Long l10, Long l11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : arrayList, (i10 & 2) != 0 ? null : arrayList2, (i10 & 4) != 0 ? null : arrayList3, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : l11);
    }

    public LandingScreen(ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, Long l10, Long l11) {
        this.normal = arrayList;
        this.mandatory = arrayList2;
        this.overruled = arrayList3;
        this.cacheWaitTime = l10;
        this.networkWaitTime = l11;
    }
}
