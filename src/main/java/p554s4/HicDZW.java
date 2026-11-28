package p554s4;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW implements IJRDataModel {
    public static final int $stable = 0;
    private final String payDeeplink;
    private final String payText;
    private final String viewHistoryDeepLink;
    private final String viewHistoryText;

    public HicDZW(String viewHistoryDeepLink, String payDeeplink, String viewHistoryText, String payText) {
        Intrinsics.checkNotNullParameter(viewHistoryDeepLink, "viewHistoryDeepLink");
        Intrinsics.checkNotNullParameter(payDeeplink, "payDeeplink");
        Intrinsics.checkNotNullParameter(viewHistoryText, "viewHistoryText");
        Intrinsics.checkNotNullParameter(payText, "payText");
        this.viewHistoryDeepLink = viewHistoryDeepLink;
        this.payDeeplink = payDeeplink;
        this.viewHistoryText = viewHistoryText;
        this.payText = payText;
    }

    public static /* synthetic */ HicDZW copy$default(HicDZW hicDZW, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hicDZW.viewHistoryDeepLink;
        }
        if ((i10 & 2) != 0) {
            str2 = hicDZW.payDeeplink;
        }
        if ((i10 & 4) != 0) {
            str3 = hicDZW.viewHistoryText;
        }
        if ((i10 & 8) != 0) {
            str4 = hicDZW.payText;
        }
        return hicDZW.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.viewHistoryDeepLink;
    }

    public final String component2() {
        return this.payDeeplink;
    }

    public final String component3() {
        return this.viewHistoryText;
    }

    public final String component4() {
        return this.payText;
    }

    public final HicDZW copy(String viewHistoryDeepLink, String payDeeplink, String viewHistoryText, String payText) {
        Intrinsics.checkNotNullParameter(viewHistoryDeepLink, "viewHistoryDeepLink");
        Intrinsics.checkNotNullParameter(payDeeplink, "payDeeplink");
        Intrinsics.checkNotNullParameter(viewHistoryText, "viewHistoryText");
        Intrinsics.checkNotNullParameter(payText, "payText");
        return new HicDZW(viewHistoryDeepLink, payDeeplink, viewHistoryText, payText);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(this.viewHistoryDeepLink, hicDZW.viewHistoryDeepLink) && Intrinsics.areEqual(this.payDeeplink, hicDZW.payDeeplink) && Intrinsics.areEqual(this.viewHistoryText, hicDZW.viewHistoryText) && Intrinsics.areEqual(this.payText, hicDZW.payText);
    }

    public final String getPayDeeplink() {
        return this.payDeeplink;
    }

    public final String getPayText() {
        return this.payText;
    }

    public final String getViewHistoryDeepLink() {
        return this.viewHistoryDeepLink;
    }

    public final String getViewHistoryText() {
        return this.viewHistoryText;
    }

    public int hashCode() {
        return (((((this.viewHistoryDeepLink.hashCode() * 31) + this.payDeeplink.hashCode()) * 31) + this.viewHistoryText.hashCode()) * 31) + this.payText.hashCode();
    }

    public String toString() {
        return "ReminderCtaData(viewHistoryDeepLink=" + this.viewHistoryDeepLink + ", payDeeplink=" + this.payDeeplink + ", viewHistoryText=" + this.viewHistoryText + ", payText=" + this.payText + ")";
    }
}
