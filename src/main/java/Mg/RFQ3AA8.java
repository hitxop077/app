package Mg;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 extends JmXmcSi {
    public static final int $stable = 0;
    private final String deepLink;
    private final String imageUrl;
    private final String subTitle;
    private final String title;

    public /* synthetic */ RFQ3AA8(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4);
    }

    public static /* synthetic */ RFQ3AA8 copy$default(RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rfq3aa8.title;
        }
        if ((i10 & 2) != 0) {
            str2 = rfq3aa8.subTitle;
        }
        if ((i10 & 4) != 0) {
            str3 = rfq3aa8.imageUrl;
        }
        if ((i10 & 8) != 0) {
            str4 = rfq3aa8.deepLink;
        }
        return rfq3aa8.copy(str, str2, str3, str4);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.subTitle;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final String component4() {
        return this.deepLink;
    }

    public final RFQ3AA8 copy(String title, String subTitle, String imageUrl, String deepLink) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        return new RFQ3AA8(title, subTitle, imageUrl, deepLink);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.title, rfq3aa8.title) && Intrinsics.areEqual(this.subTitle, rfq3aa8.subTitle) && Intrinsics.areEqual(this.imageUrl, rfq3aa8.imageUrl) && Intrinsics.areEqual(this.deepLink, rfq3aa8.deepLink);
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.deepLink.hashCode();
    }

    public String toString() {
        return "MapperSeedingItemData(title=" + this.title + ", subTitle=" + this.subTitle + ", imageUrl=" + this.imageUrl + ", deepLink=" + this.deepLink + ")";
    }

    public RFQ3AA8(String title, String subTitle, String imageUrl, String deepLink) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        this.title = title;
        this.subTitle = subTitle;
        this.imageUrl = imageUrl;
        this.deepLink = deepLink;
    }
}
