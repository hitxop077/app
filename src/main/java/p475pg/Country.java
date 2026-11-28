package p475pg;

import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: renamed from: pg.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0016\u0010\f¨\u0006\u001b"}, d2 = {"Lpg/GU39Hcg;", "", "", "countryName", "isdCode", "isoCode", "pattern", "regex", "delimiters", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "aXYSYCVY", "eLbhX59K", "zDWsfFRp", "ivfTYNl", "osx7Pl0E", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Country {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("isd_code")
    private final String isdCode;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("iso_code")
    private final String isoCode;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName(AdRevenueScheme.COUNTRY)
    private final String countryName;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName("regex")
    private final String regex;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    @SerializedName("delimiters")
    private final String delimiters;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("pattern")
    private final String pattern;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getDelimiters() {
        return this.delimiters;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getIsdCode() {
        return this.isdCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Country)) {
            return false;
        }
        Country country = (Country) other;
        return Intrinsics.areEqual(this.countryName, country.countryName) && Intrinsics.areEqual(this.isdCode, country.isdCode) && Intrinsics.areEqual(this.isoCode, country.isoCode) && Intrinsics.areEqual(this.pattern, country.pattern) && Intrinsics.areEqual(this.regex, country.regex) && Intrinsics.areEqual(this.delimiters, country.delimiters);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getCountryName() {
        return this.countryName;
    }

    public int hashCode() {
        return (((((((((this.countryName.hashCode() * 31) + this.isdCode.hashCode()) * 31) + this.isoCode.hashCode()) * 31) + this.pattern.hashCode()) * 31) + this.regex.hashCode()) * 31) + this.delimiters.hashCode();
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getPattern() {
        return this.pattern;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getRegex() {
        return this.regex;
    }

    public String toString() {
        return "Country(countryName=" + this.countryName + ", isdCode=" + this.isdCode + ", isoCode=" + this.isoCode + ", pattern=" + this.pattern + ", regex=" + this.regex + ", delimiters=" + this.delimiters + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getIsoCode() {
        return this.isoCode;
    }

    public Country(String countryName, String isdCode, String isoCode, String str, String regex, String delimiters) {
        Intrinsics.checkNotNullParameter(countryName, "countryName");
        Intrinsics.checkNotNullParameter(isdCode, "isdCode");
        Intrinsics.checkNotNullParameter(isoCode, "isoCode");
        Intrinsics.checkNotNullParameter(str, LwAUqfUpxBRxY.trFaiKvwBeZ);
        Intrinsics.checkNotNullParameter(regex, "regex");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        this.countryName = countryName;
        this.isdCode = isdCode;
        this.isoCode = isoCode;
        this.pattern = str;
        this.regex = regex;
        this.delimiters = delimiters;
    }
}
