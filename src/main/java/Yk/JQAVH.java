package Yk;

import Z1.RXa.UMYqOM;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0019"}, d2 = {"LYk/JQAVH;", "", "", "title", "value", "subTitle", "logo", "defaultLogo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "zDWsfFRp", "aXYSYCVY", "ivfTYNl", "eLbhX59K", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class JQAVH {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName("value")
    private final String value;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    @SerializedName("subTitle")
    private final String subTitle;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    @SerializedName("title")
    private final String title;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    @SerializedName("defaultLogo")
    private final String defaultLogo;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    @SerializedName("logo")
    private final String logo;

    public JQAVH() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) other;
        return Intrinsics.areEqual(this.title, jqavh.title) && Intrinsics.areEqual(this.value, jqavh.value) && Intrinsics.areEqual(this.subTitle, jqavh.subTitle) && Intrinsics.areEqual(this.logo, jqavh.logo) && Intrinsics.areEqual(this.defaultLogo, jqavh.defaultLogo);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getDefaultLogo() {
        return this.defaultLogo;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.logo;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.defaultLogo;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public JQAVH(String str, String str2, String str3, String str4, String str5) {
        this.title = str;
        this.value = str2;
        this.subTitle = str3;
        this.logo = str4;
        this.defaultLogo = str5;
    }

    public String toString() {
        return "MandateInfoItemDto(title=" + this.title + ", value=" + this.value + ", subTitle=" + this.subTitle + ", logo=" + this.logo + UMYqOM.uzIIyELMi + this.defaultLogo + ")";
    }

    public /* synthetic */ JQAVH(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }
}
