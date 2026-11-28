package R1;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: renamed from: R1.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u000f\u0010\u0004R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0011\u0010\u0004R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0013\u0010\u0004R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u0004R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u0004R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u001e\u0010\u0004R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b \u0010\u0004R\u001c\u0010#\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\"\u0010\u0004R\u001c\u0010$\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u001c\u0010&\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b%\u0010\u0004R\u001c\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b(\u0010\u0004R\u001c\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\r\u001a\u0004\b\u001b\u0010\u0004R\"\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010,\u001a\u0004\b'\u0010-R\u001c\u00102\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u00100\u001a\u0004\b\u0015\u00101¨\u00063"}, d2 = {"LR1/LNd998w;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "clickPixel1", "aXYSYCVY", "clickPixel2", "eLbhX59K", "clickPixel3", "zDWsfFRp", "clickPixel4", "ivfTYNl", "oZ7qYn", "impressionPixel1", "osx7Pl0E", "rjljd6i", "impressionPixel2", "dUI84", "zPJpxWz", "impressionPixel3", "qLLw0g", "javascriptResourceUrl", "yxejkub", "vendorKey", "mTWLV", "verificationParameters", "firstQuartilePixelUrl", "q1ORKN", "secondQuartilePixelUrl", "uTIfLNK0", "uYRSwDm", "thirdQuartilePixelUrl", "fourthQuartilePixelUrl", "", "Ljava/util/List;", "()Ljava/util/List;", "signalEvents", "LR1/AAnYcst;", "LR1/AAnYcst;", "()LR1/AAnYcst;", "config", "paytm_ad_sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Metadata {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("click_pixel2")
    private final String clickPixel2;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    @SerializedName("impression_pixel3")
    private final String impressionPixel3;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("click_pixel3")
    private final String clickPixel3;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("click_pixel1")
    private final String clickPixel1;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName("impression_pixel1")
    private final String impressionPixel1;

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata and from toString */
    @SerializedName("config")
    private final Config config;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    @SerializedName(SFConstants.JAVASCRIPT_RESOURCE_URL)
    private final String javascriptResourceUrl;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    @SerializedName("impression_pixel2")
    private final String impressionPixel2;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata and from toString */
    @SerializedName(SFConstants.QUARTILE_50)
    private final String secondQuartilePixelUrl;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata and from toString */
    @SerializedName(SFConstants.QUARTILE_25)
    private final String firstQuartilePixelUrl;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata and from toString */
    @SerializedName(SFConstants.VENDOR_KEY)
    private final String vendorKey;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata and from toString */
    @SerializedName(SFConstants.QUARTILE_75)
    private final String thirdQuartilePixelUrl;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata and from toString */
    @SerializedName(SFConstants.QUARTILE_100)
    private final String fourthQuartilePixelUrl;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata and from toString */
    @SerializedName("signal_events")
    private final List<String> signalEvents;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("click_pixel4")
    private final String clickPixel4;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata and from toString */
    @SerializedName(SFConstants.VERIFICATION_PARAMETERS)
    private final String verificationParameters;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getClickPixel2() {
        return this.clickPixel2;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getFourthQuartilePixelUrl() {
        return this.fourthQuartilePixelUrl;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getClickPixel3() {
        return this.clickPixel3;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Metadata)) {
            return false;
        }
        Metadata metadata = (Metadata) other;
        return Intrinsics.areEqual(this.clickPixel1, metadata.clickPixel1) && Intrinsics.areEqual(this.clickPixel2, metadata.clickPixel2) && Intrinsics.areEqual(this.clickPixel3, metadata.clickPixel3) && Intrinsics.areEqual(this.clickPixel4, metadata.clickPixel4) && Intrinsics.areEqual(this.impressionPixel1, metadata.impressionPixel1) && Intrinsics.areEqual(this.impressionPixel2, metadata.impressionPixel2) && Intrinsics.areEqual(this.impressionPixel3, metadata.impressionPixel3) && Intrinsics.areEqual(this.javascriptResourceUrl, metadata.javascriptResourceUrl) && Intrinsics.areEqual(this.vendorKey, metadata.vendorKey) && Intrinsics.areEqual(this.verificationParameters, metadata.verificationParameters) && Intrinsics.areEqual(this.firstQuartilePixelUrl, metadata.firstQuartilePixelUrl) && Intrinsics.areEqual(this.secondQuartilePixelUrl, metadata.secondQuartilePixelUrl) && Intrinsics.areEqual(this.thirdQuartilePixelUrl, metadata.thirdQuartilePixelUrl) && Intrinsics.areEqual(this.fourthQuartilePixelUrl, metadata.fourthQuartilePixelUrl) && Intrinsics.areEqual(this.signalEvents, metadata.signalEvents) && Intrinsics.areEqual(this.config, metadata.config);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getClickPixel1() {
        return this.clickPixel1;
    }

    public int hashCode() {
        String str = this.clickPixel1;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clickPixel2;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clickPixel3;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.clickPixel4;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.impressionPixel1;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.impressionPixel2;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.impressionPixel3;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.javascriptResourceUrl;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.vendorKey;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.verificationParameters;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.firstQuartilePixelUrl;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.secondQuartilePixelUrl;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.thirdQuartilePixelUrl;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.fourthQuartilePixelUrl;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        List<String> list = this.signalEvents;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        Config config = this.config;
        return iHashCode15 + (config != null ? config.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final Config getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final String getVerificationParameters() {
        return this.verificationParameters;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getImpressionPixel1() {
        return this.impressionPixel1;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getFirstQuartilePixelUrl() {
        return this.firstQuartilePixelUrl;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getSecondQuartilePixelUrl() {
        return this.secondQuartilePixelUrl;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getJavascriptResourceUrl() {
        return this.javascriptResourceUrl;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getImpressionPixel2() {
        return this.impressionPixel2;
    }

    public String toString() {
        return "Metadata(clickPixel1=" + this.clickPixel1 + ", clickPixel2=" + this.clickPixel2 + ", clickPixel3=" + this.clickPixel3 + ", clickPixel4=" + this.clickPixel4 + ", impressionPixel1=" + this.impressionPixel1 + ", impressionPixel2=" + this.impressionPixel2 + ", impressionPixel3=" + this.impressionPixel3 + ", javascriptResourceUrl=" + this.javascriptResourceUrl + ", vendorKey=" + this.vendorKey + ", verificationParameters=" + this.verificationParameters + ", firstQuartilePixelUrl=" + this.firstQuartilePixelUrl + ", secondQuartilePixelUrl=" + this.secondQuartilePixelUrl + ", thirdQuartilePixelUrl=" + this.thirdQuartilePixelUrl + ", fourthQuartilePixelUrl=" + this.fourthQuartilePixelUrl + ", signalEvents=" + this.signalEvents + ", config=" + this.config + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final List getSignalEvents() {
        return this.signalEvents;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getThirdQuartilePixelUrl() {
        return this.thirdQuartilePixelUrl;
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final String getVendorKey() {
        return this.vendorKey;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getClickPixel4() {
        return this.clickPixel4;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getImpressionPixel3() {
        return this.impressionPixel3;
    }
}
