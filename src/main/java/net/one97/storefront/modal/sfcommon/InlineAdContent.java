package net.one97.storefront.modal.sfcommon;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/modal/sfcommon/InlineAdContent;", "Ljava/io/Serializable;", "adData", "", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, PMConstants.REDIRECTION_URL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdData", "()Ljava/lang/String;", "getImageUrl", "getRedirectionUrl", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InlineAdContent implements Serializable {
    public static final int $stable = 0;

    @SerializedName("ad_data")
    private final String adData;

    @SerializedName("image_url")
    private final String imageUrl;

    @SerializedName("redirection_url")
    private final String redirectionUrl;

    public InlineAdContent() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ InlineAdContent copy$default(InlineAdContent inlineAdContent, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = inlineAdContent.adData;
        }
        if ((i10 & 2) != 0) {
            str2 = inlineAdContent.imageUrl;
        }
        if ((i10 & 4) != 0) {
            str3 = inlineAdContent.redirectionUrl;
        }
        return inlineAdContent.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdData() {
        return this.adData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRedirectionUrl() {
        return this.redirectionUrl;
    }

    public final InlineAdContent copy(String adData, String imageUrl, String redirectionUrl) {
        return new InlineAdContent(adData, imageUrl, redirectionUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InlineAdContent)) {
            return false;
        }
        InlineAdContent inlineAdContent = (InlineAdContent) other;
        return Intrinsics.areEqual(this.adData, inlineAdContent.adData) && Intrinsics.areEqual(this.imageUrl, inlineAdContent.imageUrl) && Intrinsics.areEqual(this.redirectionUrl, inlineAdContent.redirectionUrl);
    }

    public final String getAdData() {
        return this.adData;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getRedirectionUrl() {
        return this.redirectionUrl;
    }

    public int hashCode() {
        String str = this.adData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.redirectionUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "InlineAdContent(adData=" + this.adData + ", imageUrl=" + this.imageUrl + ", redirectionUrl=" + this.redirectionUrl + ")";
    }

    public InlineAdContent(String str, String str2, String str3) {
        this.adData = str;
        this.imageUrl = str2;
        this.redirectionUrl = str3;
    }

    public /* synthetic */ InlineAdContent(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
