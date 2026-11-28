package Yk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Yk.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, d2 = {"LYk/N1vNRFSd;", "", "", "label", "text", "type", "deeplink", "position", "LYk/XbU7b;", "extendedInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LYk/XbU7b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "eLbhX59K", "aXYSYCVY", "ivfTYNl", "osx7Pl0E", "zDWsfFRp", "LYk/XbU7b;", "()LYk/XbU7b;", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateCtaDto {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("text")
    private final String text;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("type")
    private final String type;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("label")
    private final String label;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName("position")
    private final String position;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    @SerializedName("extendedInfo")
    private final MandateCtaExtendedInfoDto extendedInfo;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("deeplink")
    private final String deeplink;

    public MandateCtaDto() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final MandateCtaExtendedInfoDto getExtendedInfo() {
        return this.extendedInfo;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateCtaDto)) {
            return false;
        }
        MandateCtaDto mandateCtaDto = (MandateCtaDto) other;
        return Intrinsics.areEqual(this.label, mandateCtaDto.label) && Intrinsics.areEqual(this.text, mandateCtaDto.text) && Intrinsics.areEqual(this.type, mandateCtaDto.type) && Intrinsics.areEqual(this.deeplink, mandateCtaDto.deeplink) && Intrinsics.areEqual(this.position, mandateCtaDto.position) && Intrinsics.areEqual(this.extendedInfo, mandateCtaDto.extendedInfo);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deeplink;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.position;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        MandateCtaExtendedInfoDto mandateCtaExtendedInfoDto = this.extendedInfo;
        return iHashCode5 + (mandateCtaExtendedInfoDto != null ? mandateCtaExtendedInfoDto.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public String toString() {
        return "MandateCtaDto(label=" + this.label + ", text=" + this.text + ", type=" + this.type + ", deeplink=" + this.deeplink + ", position=" + this.position + ", extendedInfo=" + this.extendedInfo + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    public MandateCtaDto(String str, String str2, String str3, String str4, String str5, MandateCtaExtendedInfoDto mandateCtaExtendedInfoDto) {
        this.label = str;
        this.text = str2;
        this.type = str3;
        this.deeplink = str4;
        this.position = str5;
        this.extendedInfo = mandateCtaExtendedInfoDto;
    }

    public /* synthetic */ MandateCtaDto(String str, String str2, String str3, String str4, String str5, MandateCtaExtendedInfoDto mandateCtaExtendedInfoDto, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : mandateCtaExtendedInfoDto);
    }
}
