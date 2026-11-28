package Yk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Yk.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0017"}, d2 = {"LYk/W7Cnq5;", "", "", "title", "duration", "animation", "amount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "zDWsfFRp", "aXYSYCVY", "eLbhX59K", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateCtaTitleDetailDto {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("duration")
    private final String duration;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("animation")
    private final String animation;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("title")
    private final String title;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("amount")
    private final String amount;

    public MandateCtaTitleDetailDto() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getAnimation() {
        return this.animation;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateCtaTitleDetailDto)) {
            return false;
        }
        MandateCtaTitleDetailDto mandateCtaTitleDetailDto = (MandateCtaTitleDetailDto) other;
        return Intrinsics.areEqual(this.title, mandateCtaTitleDetailDto.title) && Intrinsics.areEqual(this.duration, mandateCtaTitleDetailDto.duration) && Intrinsics.areEqual(this.animation, mandateCtaTitleDetailDto.animation) && Intrinsics.areEqual(this.amount, mandateCtaTitleDetailDto.amount);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.duration;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.animation;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.amount;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "MandateCtaTitleDetailDto(title=" + this.title + ", duration=" + this.duration + ", animation=" + this.animation + ", amount=" + this.amount + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public MandateCtaTitleDetailDto(String str, String str2, String str3, String str4) {
        this.title = str;
        this.duration = str2;
        this.animation = str3;
        this.amount = str4;
    }

    public /* synthetic */ MandateCtaTitleDetailDto(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
