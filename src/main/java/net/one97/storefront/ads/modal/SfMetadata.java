package net.one97.storefront.ads.modal;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\t\u0012\u001a\u0010\n\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\t\u0012&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\fj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b`\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001d\u0010$\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\tHÆ\u0003J\u001d\u0010%\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\tHÆ\u0003J)\u0010&\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\fj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b`\rHÆ\u0003J\u0087\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\t2\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\t2(\b\u0002\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\fj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b`\rHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\bHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010\n\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR:\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\fj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b`\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006."}, d2 = {"Lnet/one97/storefront/ads/modal/SfMetadata;", "", "verificationResources", "Lnet/one97/storefront/ads/modal/SfVerificationResources;", "config", "Lnet/one97/storefront/ads/modal/SfConfig;", "impressionPixel", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "clickPixel", "quartilePixelUrls", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "<init>", "(Lnet/one97/storefront/ads/modal/SfVerificationResources;Lnet/one97/storefront/ads/modal/SfConfig;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/HashMap;)V", "getVerificationResources", "()Lnet/one97/storefront/ads/modal/SfVerificationResources;", "setVerificationResources", "(Lnet/one97/storefront/ads/modal/SfVerificationResources;)V", "getConfig", "()Lnet/one97/storefront/ads/modal/SfConfig;", "setConfig", "(Lnet/one97/storefront/ads/modal/SfConfig;)V", "getImpressionPixel", "()Ljava/util/ArrayList;", "setImpressionPixel", "(Ljava/util/ArrayList;)V", "getClickPixel", "setClickPixel", "getQuartilePixelUrls", "()Ljava/util/HashMap;", "setQuartilePixelUrls", "(Ljava/util/HashMap;)V", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SfMetadata {
    public static final int $stable = 8;
    private ArrayList<String> clickPixel;
    private SfConfig config;
    private ArrayList<String> impressionPixel;
    private HashMap<String, String> quartilePixelUrls;
    private SfVerificationResources verificationResources;

    public SfMetadata(SfVerificationResources sfVerificationResources, SfConfig sfConfig, ArrayList<String> impressionPixel, ArrayList<String> clickPixel, HashMap<String, String> quartilePixelUrls) {
        Intrinsics.checkNotNullParameter(impressionPixel, "impressionPixel");
        Intrinsics.checkNotNullParameter(clickPixel, "clickPixel");
        Intrinsics.checkNotNullParameter(quartilePixelUrls, "quartilePixelUrls");
        this.verificationResources = sfVerificationResources;
        this.config = sfConfig;
        this.impressionPixel = impressionPixel;
        this.clickPixel = clickPixel;
        this.quartilePixelUrls = quartilePixelUrls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SfMetadata copy$default(SfMetadata sfMetadata, SfVerificationResources sfVerificationResources, SfConfig sfConfig, ArrayList arrayList, ArrayList arrayList2, HashMap map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sfVerificationResources = sfMetadata.verificationResources;
        }
        if ((i10 & 2) != 0) {
            sfConfig = sfMetadata.config;
        }
        if ((i10 & 4) != 0) {
            arrayList = sfMetadata.impressionPixel;
        }
        if ((i10 & 8) != 0) {
            arrayList2 = sfMetadata.clickPixel;
        }
        if ((i10 & 16) != 0) {
            map = sfMetadata.quartilePixelUrls;
        }
        HashMap map2 = map;
        ArrayList arrayList3 = arrayList;
        return sfMetadata.copy(sfVerificationResources, sfConfig, arrayList3, arrayList2, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SfVerificationResources getVerificationResources() {
        return this.verificationResources;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SfConfig getConfig() {
        return this.config;
    }

    public final ArrayList<String> component3() {
        return this.impressionPixel;
    }

    public final ArrayList<String> component4() {
        return this.clickPixel;
    }

    public final HashMap<String, String> component5() {
        return this.quartilePixelUrls;
    }

    public final SfMetadata copy(SfVerificationResources verificationResources, SfConfig config, ArrayList<String> impressionPixel, ArrayList<String> clickPixel, HashMap<String, String> quartilePixelUrls) {
        Intrinsics.checkNotNullParameter(impressionPixel, "impressionPixel");
        Intrinsics.checkNotNullParameter(clickPixel, "clickPixel");
        Intrinsics.checkNotNullParameter(quartilePixelUrls, "quartilePixelUrls");
        return new SfMetadata(verificationResources, config, impressionPixel, clickPixel, quartilePixelUrls);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SfMetadata)) {
            return false;
        }
        SfMetadata sfMetadata = (SfMetadata) other;
        return Intrinsics.areEqual(this.verificationResources, sfMetadata.verificationResources) && Intrinsics.areEqual(this.config, sfMetadata.config) && Intrinsics.areEqual(this.impressionPixel, sfMetadata.impressionPixel) && Intrinsics.areEqual(this.clickPixel, sfMetadata.clickPixel) && Intrinsics.areEqual(this.quartilePixelUrls, sfMetadata.quartilePixelUrls);
    }

    public final ArrayList<String> getClickPixel() {
        return this.clickPixel;
    }

    public final SfConfig getConfig() {
        return this.config;
    }

    public final ArrayList<String> getImpressionPixel() {
        return this.impressionPixel;
    }

    public final HashMap<String, String> getQuartilePixelUrls() {
        return this.quartilePixelUrls;
    }

    public final SfVerificationResources getVerificationResources() {
        return this.verificationResources;
    }

    public int hashCode() {
        SfVerificationResources sfVerificationResources = this.verificationResources;
        int iHashCode = (sfVerificationResources == null ? 0 : sfVerificationResources.hashCode()) * 31;
        SfConfig sfConfig = this.config;
        return ((((((iHashCode + (sfConfig != null ? sfConfig.hashCode() : 0)) * 31) + this.impressionPixel.hashCode()) * 31) + this.clickPixel.hashCode()) * 31) + this.quartilePixelUrls.hashCode();
    }

    public final void setClickPixel(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.clickPixel = arrayList;
    }

    public final void setConfig(SfConfig sfConfig) {
        this.config = sfConfig;
    }

    public final void setImpressionPixel(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.impressionPixel = arrayList;
    }

    public final void setQuartilePixelUrls(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.quartilePixelUrls = map;
    }

    public final void setVerificationResources(SfVerificationResources sfVerificationResources) {
        this.verificationResources = sfVerificationResources;
    }

    public String toString() {
        return "SfMetadata(verificationResources=" + this.verificationResources + ", config=" + this.config + ", impressionPixel=" + this.impressionPixel + ", clickPixel=" + this.clickPixel + ", quartilePixelUrls=" + this.quartilePixelUrls + ")";
    }
}
