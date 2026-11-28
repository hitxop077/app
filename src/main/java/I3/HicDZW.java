package I3;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\r\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"LI3/HicDZW;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "tutorialBannerGridCount", "tutorialBannerlistCount", "", "bannerEnabled", "featureEnabled", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;ZZ)V", "Ljava/lang/Integer;", "getTutorialBannerGridCount", "()Ljava/lang/Integer;", "getTutorialBannerlistCount", "Z", "getBannerEnabled", "()Z", "getFeatureEnabled", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HicDZW implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("bannerEnabled")
    private final boolean bannerEnabled;

    @SerializedName("featureEnabled")
    private final boolean featureEnabled;

    @SerializedName("tutorialBannerGridCount")
    private final Integer tutorialBannerGridCount;

    @SerializedName("tutorialBannerlistCount")
    private final Integer tutorialBannerlistCount;

    public HicDZW(Integer num, Integer num2, boolean z10, boolean z11) {
        this.tutorialBannerGridCount = num;
        this.tutorialBannerlistCount = num2;
        this.bannerEnabled = z10;
        this.featureEnabled = z11;
    }

    public final boolean getBannerEnabled() {
        return this.bannerEnabled;
    }

    public final boolean getFeatureEnabled() {
        return this.featureEnabled;
    }

    public final Integer getTutorialBannerGridCount() {
        return this.tutorialBannerGridCount;
    }

    public final Integer getTutorialBannerlistCount() {
        return this.tutorialBannerlistCount;
    }
}
