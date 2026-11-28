package D4;

import Tm.Ulw.WLAGPlVMjw;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w implements IJRDataModel {
    public static final int $stable = 0;
    private final String backgroundColor;
    private final String campaignId;
    private final String ctaBackgroundColor;
    private final String ctaDeepLink;
    private final String ctaText;
    private final String ctaTextColor;
    private final String iconUrl;
    private final String subtitle;
    private final String tag;
    private final String textColor;
    private final String title;

    public LNd998w() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ LNd998w copy$default(LNd998w lNd998w, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lNd998w.title;
        }
        if ((i10 & 2) != 0) {
            str2 = lNd998w.subtitle;
        }
        if ((i10 & 4) != 0) {
            str3 = lNd998w.ctaText;
        }
        if ((i10 & 8) != 0) {
            str4 = lNd998w.ctaDeepLink;
        }
        if ((i10 & 16) != 0) {
            str5 = lNd998w.textColor;
        }
        if ((i10 & 32) != 0) {
            str6 = lNd998w.backgroundColor;
        }
        if ((i10 & 64) != 0) {
            str7 = lNd998w.ctaBackgroundColor;
        }
        if ((i10 & 128) != 0) {
            str8 = lNd998w.ctaTextColor;
        }
        if ((i10 & 256) != 0) {
            str9 = lNd998w.iconUrl;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str10 = lNd998w.tag;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str11 = lNd998w.campaignId;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return lNd998w.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
    }

    public final String component1() {
        return this.title;
    }

    public final String component10() {
        return this.tag;
    }

    public final String component11() {
        return this.campaignId;
    }

    public final String component2() {
        return this.subtitle;
    }

    public final String component3() {
        return this.ctaText;
    }

    public final String component4() {
        return this.ctaDeepLink;
    }

    public final String component5() {
        return this.textColor;
    }

    public final String component6() {
        return this.backgroundColor;
    }

    public final String component7() {
        return this.ctaBackgroundColor;
    }

    public final String component8() {
        return this.ctaTextColor;
    }

    public final String component9() {
        return this.iconUrl;
    }

    public final LNd998w copy(String title, String subtitle, String ctaText, String ctaDeepLink, String str, String str2, String str3, String str4, String str5, String tag, String campaignId) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(ctaDeepLink, "ctaDeepLink");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        return new LNd998w(title, subtitle, ctaText, ctaDeepLink, str, str2, str3, str4, str5, tag, campaignId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.title, lNd998w.title) && Intrinsics.areEqual(this.subtitle, lNd998w.subtitle) && Intrinsics.areEqual(this.ctaText, lNd998w.ctaText) && Intrinsics.areEqual(this.ctaDeepLink, lNd998w.ctaDeepLink) && Intrinsics.areEqual(this.textColor, lNd998w.textColor) && Intrinsics.areEqual(this.backgroundColor, lNd998w.backgroundColor) && Intrinsics.areEqual(this.ctaBackgroundColor, lNd998w.ctaBackgroundColor) && Intrinsics.areEqual(this.ctaTextColor, lNd998w.ctaTextColor) && Intrinsics.areEqual(this.iconUrl, lNd998w.iconUrl) && Intrinsics.areEqual(this.tag, lNd998w.tag) && Intrinsics.areEqual(this.campaignId, lNd998w.campaignId);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getCampaignId() {
        return this.campaignId;
    }

    public final String getCtaBackgroundColor() {
        return this.ctaBackgroundColor;
    }

    public final String getCtaDeepLink() {
        return this.ctaDeepLink;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final String getCtaTextColor() {
        return this.ctaTextColor;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.ctaText.hashCode()) * 31) + this.ctaDeepLink.hashCode()) * 31;
        String str = this.textColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctaBackgroundColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ctaTextColor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.iconUrl;
        return ((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.tag.hashCode()) * 31) + this.campaignId.hashCode();
    }

    public LNd998w(String title, String subtitle, String ctaText, String ctaDeepLink, String str, String str2, String str3, String str4, String str5, String tag, String campaignId) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(ctaDeepLink, "ctaDeepLink");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        this.title = title;
        this.subtitle = subtitle;
        this.ctaText = ctaText;
        this.ctaDeepLink = ctaDeepLink;
        this.textColor = str;
        this.backgroundColor = str2;
        this.ctaBackgroundColor = str3;
        this.ctaTextColor = str4;
        this.iconUrl = str5;
        this.tag = tag;
        this.campaignId = campaignId;
    }

    public String toString() {
        return "ProfileCTAData(title=" + this.title + ", subtitle=" + this.subtitle + ", ctaText=" + this.ctaText + WLAGPlVMjw.rPtLdqMz + this.ctaDeepLink + ", textColor=" + this.textColor + ", backgroundColor=" + this.backgroundColor + ", ctaBackgroundColor=" + this.ctaBackgroundColor + ", ctaTextColor=" + this.ctaTextColor + ", iconUrl=" + this.iconUrl + ", tag=" + this.tag + ", campaignId=" + this.campaignId + ")";
    }

    public /* synthetic */ LNd998w(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str11);
    }
}
