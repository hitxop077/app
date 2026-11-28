package Yk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Yk.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"LYk/XbU7b;", "", "", "logoUrl", "LYk/GU39Hcg;", "extendedInfo", "<init>", "(Ljava/lang/String;LYk/GU39Hcg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "aXYSYCVY", "LYk/GU39Hcg;", "()LYk/GU39Hcg;", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateCtaExtendedInfoDto {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("extendedInfo")
    private final MandateCtaTitleExtendedInfoDto extendedInfo;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName(CJRQRScanResultModel.KEY_LOGO_URL)
    private final String logoUrl;

    public MandateCtaExtendedInfoDto() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateCtaExtendedInfoDto)) {
            return false;
        }
        MandateCtaExtendedInfoDto mandateCtaExtendedInfoDto = (MandateCtaExtendedInfoDto) other;
        return Intrinsics.areEqual(this.logoUrl, mandateCtaExtendedInfoDto.logoUrl) && Intrinsics.areEqual(this.extendedInfo, mandateCtaExtendedInfoDto.extendedInfo);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final MandateCtaTitleExtendedInfoDto getExtendedInfo() {
        return this.extendedInfo;
    }

    public int hashCode() {
        String str = this.logoUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MandateCtaTitleExtendedInfoDto mandateCtaTitleExtendedInfoDto = this.extendedInfo;
        return iHashCode + (mandateCtaTitleExtendedInfoDto != null ? mandateCtaTitleExtendedInfoDto.hashCode() : 0);
    }

    public String toString() {
        return "MandateCtaExtendedInfoDto(logoUrl=" + this.logoUrl + ", extendedInfo=" + this.extendedInfo + ")";
    }

    public MandateCtaExtendedInfoDto(String str, MandateCtaTitleExtendedInfoDto mandateCtaTitleExtendedInfoDto) {
        this.logoUrl = str;
        this.extendedInfo = mandateCtaTitleExtendedInfoDto;
    }

    public /* synthetic */ MandateCtaExtendedInfoDto(String str, MandateCtaTitleExtendedInfoDto mandateCtaTitleExtendedInfoDto, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : mandateCtaTitleExtendedInfoDto);
    }
}
