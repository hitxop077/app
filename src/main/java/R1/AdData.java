package R1;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: R1.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u0004R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u001f\u0010\u0004R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b!\u0010\u0019R\u001c\u0010$\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b\u001b\u0010\u0019R\u001c\u0010&\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b\u001e\u0010\u0004R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b\u000f\u0010\u0004¨\u0006)"}, d2 = {"LR1/MY3jR;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "adRequestId", "aXYSYCVY", "getName", "name", "LR1/RFQ3AA8;", "eLbhX59K", "LR1/RFQ3AA8;", "()LR1/RFQ3AA8;", "displayMetadata", "zDWsfFRp", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "id", "ivfTYNl", "getImageUrl", SFMiYa.KEY_CONTACT_IMAGEURL, "osx7Pl0E", "getUrl", "url", "dUI84", "viewId", "oZ7qYn", "listPosition", "rjljd6i", "screenName", "zPJpxWz", "adsSelectionId", "paytm_ad_sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AdData {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("name")
    private final String name;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    @SerializedName("mParentLongId")
    private final Integer viewId;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("display_metadata")
    private final DisplayMetadata displayMetadata;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("adRequestId")
    private final String adRequestId;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName("image_url")
    private final String imageUrl;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    @SerializedName("listPosition")
    private final Integer listPosition;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    @SerializedName("url")
    private final String url;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata and from toString */
    @SerializedName("screenName")
    private final String screenName;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("id")
    private final Integer id;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata and from toString */
    @SerializedName("ads_selection_id")
    private final String adsSelectionId;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getAdsSelectionId() {
        return this.adsSelectionId;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final Integer getViewId() {
        return this.viewId;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final DisplayMetadata getDisplayMetadata() {
        return this.displayMetadata;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdData)) {
            return false;
        }
        AdData adData = (AdData) other;
        return Intrinsics.areEqual(this.adRequestId, adData.adRequestId) && Intrinsics.areEqual(this.name, adData.name) && Intrinsics.areEqual(this.displayMetadata, adData.displayMetadata) && Intrinsics.areEqual(this.id, adData.id) && Intrinsics.areEqual(this.imageUrl, adData.imageUrl) && Intrinsics.areEqual(this.url, adData.url) && Intrinsics.areEqual(this.viewId, adData.viewId) && Intrinsics.areEqual(this.listPosition, adData.listPosition) && Intrinsics.areEqual(this.screenName, adData.screenName) && Intrinsics.areEqual(this.adsSelectionId, adData.adsSelectionId);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAdRequestId() {
        return this.adRequestId;
    }

    public int hashCode() {
        String str = this.adRequestId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.name.hashCode()) * 31;
        DisplayMetadata displayMetadata = this.displayMetadata;
        int iHashCode2 = (iHashCode + (displayMetadata == null ? 0 : displayMetadata.hashCode())) * 31;
        Integer num = this.id;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.imageUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.viewId;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.listPosition;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.screenName;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.adsSelectionId;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final Integer getListPosition() {
        return this.listPosition;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    public String toString() {
        return "AdData(adRequestId=" + this.adRequestId + ", name=" + this.name + ", displayMetadata=" + this.displayMetadata + ", id=" + this.id + ", imageUrl=" + this.imageUrl + ", url=" + this.url + ", viewId=" + this.viewId + ", listPosition=" + this.listPosition + ", screenName=" + this.screenName + ", adsSelectionId=" + this.adsSelectionId + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final Integer getId() {
        return this.id;
    }
}
