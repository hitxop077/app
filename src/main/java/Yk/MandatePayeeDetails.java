package Yk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Yk.Bv3FS, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJL\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u001b\u0010\r¨\u0006\u001c"}, d2 = {"LYk/Bv3FS;", "", "", "title", "name", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "logo", "vpa", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "eszJ2B0a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LYk/Bv3FS;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "osx7Pl0E", "aXYSYCVY", "ivfTYNl", "eLbhX59K", "zDWsfFRp", "dUI84", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandatePayeeDetails {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("name")
    private final String name;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName(p497q7.SFMiYa.KEY_CONTACT_IMAGEURL)
    private final String imageUrl;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("title")
    private final String title;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName("vpa")
    private final String vpa;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("logo")
    private final String logo;

    public MandatePayeeDetails() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ MandatePayeeDetails aXYSYCVY(MandatePayeeDetails mandatePayeeDetails, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mandatePayeeDetails.title;
        }
        if ((i10 & 2) != 0) {
            str2 = mandatePayeeDetails.name;
        }
        if ((i10 & 4) != 0) {
            str3 = mandatePayeeDetails.imageUrl;
        }
        if ((i10 & 8) != 0) {
            str4 = mandatePayeeDetails.logo;
        }
        if ((i10 & 16) != 0) {
            str5 = mandatePayeeDetails.vpa;
        }
        String str6 = str5;
        String str7 = str3;
        return mandatePayeeDetails.eszJ2B0a(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandatePayeeDetails)) {
            return false;
        }
        MandatePayeeDetails mandatePayeeDetails = (MandatePayeeDetails) other;
        return Intrinsics.areEqual(this.title, mandatePayeeDetails.title) && Intrinsics.areEqual(this.name, mandatePayeeDetails.name) && Intrinsics.areEqual(this.imageUrl, mandatePayeeDetails.imageUrl) && Intrinsics.areEqual(this.logo, mandatePayeeDetails.logo) && Intrinsics.areEqual(this.vpa, mandatePayeeDetails.vpa);
    }

    public final MandatePayeeDetails eszJ2B0a(String title, String name, String imageUrl, String logo, String vpa) {
        return new MandatePayeeDetails(title, name, imageUrl, logo, vpa);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.logo;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.vpa;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public String toString() {
        return "MandatePayeeDetails(title=" + this.title + ", name=" + this.name + ", imageUrl=" + this.imageUrl + ", logo=" + this.logo + ", vpa=" + this.vpa + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    public MandatePayeeDetails(String str, String str2, String str3, String str4, String str5) {
        this.title = str;
        this.name = str2;
        this.imageUrl = str3;
        this.logo = str4;
        this.vpa = str5;
    }

    public /* synthetic */ MandatePayeeDetails(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }
}
