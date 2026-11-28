package net.one97.paytm.nativesdk.common.model.fetchMerchantConfigInfo;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J\u0019\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J\u0019\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J\u0019\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J}\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R.\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R.\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R.\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R.\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014¨\u0006'"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/MerchantStaticConfig;", "", "mid", "", "preference", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/Config;", "Lkotlin/collections/ArrayList;", "ff4jProperty", "ff4jFlag", "staticConfig", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getMid", "()Ljava/lang/String;", "setMid", "(Ljava/lang/String;)V", "getPreference", "()Ljava/util/ArrayList;", "setPreference", "(Ljava/util/ArrayList;)V", "getFf4jProperty", "setFf4jProperty", "getFf4jFlag", "setFf4jFlag", "getStaticConfig", "setStaticConfig", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MerchantStaticConfig {
    public static final int $stable = 8;

    @SerializedName("ff4jFlag")
    private ArrayList<Config> ff4jFlag;

    @SerializedName("ff4jProperty")
    private ArrayList<Config> ff4jProperty;

    @SerializedName("mid")
    private String mid;

    @SerializedName("preference")
    private ArrayList<Config> preference;

    @SerializedName("staticConfig")
    private ArrayList<Config> staticConfig;

    public MerchantStaticConfig() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MerchantStaticConfig copy$default(MerchantStaticConfig merchantStaticConfig, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = merchantStaticConfig.mid;
        }
        if ((i10 & 2) != 0) {
            arrayList = merchantStaticConfig.preference;
        }
        if ((i10 & 4) != 0) {
            arrayList2 = merchantStaticConfig.ff4jProperty;
        }
        if ((i10 & 8) != 0) {
            arrayList3 = merchantStaticConfig.ff4jFlag;
        }
        if ((i10 & 16) != 0) {
            arrayList4 = merchantStaticConfig.staticConfig;
        }
        ArrayList arrayList5 = arrayList4;
        ArrayList arrayList6 = arrayList2;
        return merchantStaticConfig.copy(str, arrayList, arrayList6, arrayList3, arrayList5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    public final ArrayList<Config> component2() {
        return this.preference;
    }

    public final ArrayList<Config> component3() {
        return this.ff4jProperty;
    }

    public final ArrayList<Config> component4() {
        return this.ff4jFlag;
    }

    public final ArrayList<Config> component5() {
        return this.staticConfig;
    }

    public final MerchantStaticConfig copy(String mid, ArrayList<Config> preference, ArrayList<Config> ff4jProperty, ArrayList<Config> ff4jFlag, ArrayList<Config> staticConfig) {
        Intrinsics.checkNotNullParameter(preference, "preference");
        Intrinsics.checkNotNullParameter(ff4jProperty, "ff4jProperty");
        Intrinsics.checkNotNullParameter(ff4jFlag, "ff4jFlag");
        Intrinsics.checkNotNullParameter(staticConfig, "staticConfig");
        return new MerchantStaticConfig(mid, preference, ff4jProperty, ff4jFlag, staticConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchantStaticConfig)) {
            return false;
        }
        MerchantStaticConfig merchantStaticConfig = (MerchantStaticConfig) other;
        return Intrinsics.areEqual(this.mid, merchantStaticConfig.mid) && Intrinsics.areEqual(this.preference, merchantStaticConfig.preference) && Intrinsics.areEqual(this.ff4jProperty, merchantStaticConfig.ff4jProperty) && Intrinsics.areEqual(this.ff4jFlag, merchantStaticConfig.ff4jFlag) && Intrinsics.areEqual(this.staticConfig, merchantStaticConfig.staticConfig);
    }

    public final ArrayList<Config> getFf4jFlag() {
        return this.ff4jFlag;
    }

    public final ArrayList<Config> getFf4jProperty() {
        return this.ff4jProperty;
    }

    public final String getMid() {
        return this.mid;
    }

    public final ArrayList<Config> getPreference() {
        return this.preference;
    }

    public final ArrayList<Config> getStaticConfig() {
        return this.staticConfig;
    }

    public int hashCode() {
        String str = this.mid;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.preference.hashCode()) * 31) + this.ff4jProperty.hashCode()) * 31) + this.ff4jFlag.hashCode()) * 31) + this.staticConfig.hashCode();
    }

    public final void setFf4jFlag(ArrayList<Config> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.ff4jFlag = arrayList;
    }

    public final void setFf4jProperty(ArrayList<Config> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.ff4jProperty = arrayList;
    }

    public final void setMid(String str) {
        this.mid = str;
    }

    public final void setPreference(ArrayList<Config> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.preference = arrayList;
    }

    public final void setStaticConfig(ArrayList<Config> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.staticConfig = arrayList;
    }

    public String toString() {
        return "MerchantStaticConfig(mid=" + this.mid + ", preference=" + this.preference + ", ff4jProperty=" + this.ff4jProperty + ", ff4jFlag=" + this.ff4jFlag + ", staticConfig=" + this.staticConfig + ")";
    }

    public MerchantStaticConfig(String str, ArrayList<Config> preference, ArrayList<Config> ff4jProperty, ArrayList<Config> ff4jFlag, ArrayList<Config> staticConfig) {
        Intrinsics.checkNotNullParameter(preference, "preference");
        Intrinsics.checkNotNullParameter(ff4jProperty, "ff4jProperty");
        Intrinsics.checkNotNullParameter(ff4jFlag, "ff4jFlag");
        Intrinsics.checkNotNullParameter(staticConfig, "staticConfig");
        this.mid = str;
        this.preference = preference;
        this.ff4jProperty = ff4jProperty;
        this.ff4jFlag = ff4jFlag;
        this.staticConfig = staticConfig;
    }

    public /* synthetic */ MerchantStaticConfig(String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? new ArrayList() : arrayList, (i10 & 4) != 0 ? new ArrayList() : arrayList2, (i10 & 8) != 0 ? new ArrayList() : arrayList3, (i10 & 16) != 0 ? new ArrayList() : arrayList4);
    }
}
