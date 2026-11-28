package net.one97.storefront.view.customviews.bonusextension;

import androidx.compose.ui.graphics.ANa7XE;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b \u0010!J\u0094\u0001\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010\u0016J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0014J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b0\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b1\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b2\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b3\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b4\u0010\u0016R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\u001dR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b7\u0010\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b8\u0010\u0016R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010!¨\u0006;"}, d2 = {"Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionConfig;", "", "", "bonusDays", "", "newDayDigits", "pillText", "haloColorHex", "textColorHex", "textShadowColorHex", "pillImageUrl", "", "pillBackgroundGradientHex", "daysFormat", "daysBgColorHex", "Landroidx/compose/ui/graphics/ANa7XE;", "pillTextColor", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/ANa7XE;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/List;", "component9", "component10", "component11-QN2ZGVo", "()Landroidx/compose/ui/graphics/ANa7XE;", "component11", "copy-qoVKn5M", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/ANa7XE;)Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionConfig;", "copy", "toString", "hashCode", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getBonusDays", "Ljava/lang/String;", "getNewDayDigits", "getPillText", "getHaloColorHex", "getTextColorHex", "getTextShadowColorHex", "getPillImageUrl", "Ljava/util/List;", "getPillBackgroundGradientHex", "getDaysFormat", "getDaysBgColorHex", "Landroidx/compose/ui/graphics/ANa7XE;", "getPillTextColor-QN2ZGVo", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BonusExtensionConfig {
    public static final int $stable = 8;
    private final int bonusDays;
    private final String daysBgColorHex;
    private final String daysFormat;
    private final String haloColorHex;
    private final String newDayDigits;
    private final List<String> pillBackgroundGradientHex;
    private final String pillImageUrl;
    private final String pillText;
    private final ANa7XE pillTextColor;
    private final String textColorHex;
    private final String textShadowColorHex;

    public /* synthetic */ BonusExtensionConfig(int i10, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, String str8, ANa7XE aNa7XE, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, str3, str4, str5, str6, list, str7, str8, aNa7XE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-qoVKn5M$default, reason: not valid java name */
    public static /* synthetic */ BonusExtensionConfig m2071copyqoVKn5M$default(BonusExtensionConfig bonusExtensionConfig, int i10, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, String str8, ANa7XE aNa7XE, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = bonusExtensionConfig.bonusDays;
        }
        if ((i11 & 2) != 0) {
            str = bonusExtensionConfig.newDayDigits;
        }
        if ((i11 & 4) != 0) {
            str2 = bonusExtensionConfig.pillText;
        }
        if ((i11 & 8) != 0) {
            str3 = bonusExtensionConfig.haloColorHex;
        }
        if ((i11 & 16) != 0) {
            str4 = bonusExtensionConfig.textColorHex;
        }
        if ((i11 & 32) != 0) {
            str5 = bonusExtensionConfig.textShadowColorHex;
        }
        if ((i11 & 64) != 0) {
            str6 = bonusExtensionConfig.pillImageUrl;
        }
        if ((i11 & 128) != 0) {
            list = bonusExtensionConfig.pillBackgroundGradientHex;
        }
        if ((i11 & 256) != 0) {
            str7 = bonusExtensionConfig.daysFormat;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str8 = bonusExtensionConfig.daysBgColorHex;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            aNa7XE = bonusExtensionConfig.pillTextColor;
        }
        String str9 = str8;
        ANa7XE aNa7XE2 = aNa7XE;
        List list2 = list;
        String str10 = str7;
        String str11 = str5;
        String str12 = str6;
        String str13 = str4;
        String str14 = str2;
        return bonusExtensionConfig.m2073copyqoVKn5M(i10, str, str14, str3, str13, str11, str12, list2, str10, str9, aNa7XE2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBonusDays() {
        return this.bonusDays;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDaysBgColorHex() {
        return this.daysBgColorHex;
    }

    /* JADX INFO: renamed from: component11-QN2ZGVo, reason: not valid java name and from getter */
    public final ANa7XE getPillTextColor() {
        return this.pillTextColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNewDayDigits() {
        return this.newDayDigits;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPillText() {
        return this.pillText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHaloColorHex() {
        return this.haloColorHex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTextColorHex() {
        return this.textColorHex;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTextShadowColorHex() {
        return this.textShadowColorHex;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPillImageUrl() {
        return this.pillImageUrl;
    }

    public final List<String> component8() {
        return this.pillBackgroundGradientHex;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDaysFormat() {
        return this.daysFormat;
    }

    /* JADX INFO: renamed from: copy-qoVKn5M, reason: not valid java name */
    public final BonusExtensionConfig m2073copyqoVKn5M(int bonusDays, String newDayDigits, String pillText, String haloColorHex, String textColorHex, String textShadowColorHex, String pillImageUrl, List<String> pillBackgroundGradientHex, String daysFormat, String daysBgColorHex, ANa7XE pillTextColor) {
        Intrinsics.checkNotNullParameter(newDayDigits, "newDayDigits");
        Intrinsics.checkNotNullParameter(pillText, "pillText");
        return new BonusExtensionConfig(bonusDays, newDayDigits, pillText, haloColorHex, textColorHex, textShadowColorHex, pillImageUrl, pillBackgroundGradientHex, daysFormat, daysBgColorHex, pillTextColor, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BonusExtensionConfig)) {
            return false;
        }
        BonusExtensionConfig bonusExtensionConfig = (BonusExtensionConfig) other;
        return this.bonusDays == bonusExtensionConfig.bonusDays && Intrinsics.areEqual(this.newDayDigits, bonusExtensionConfig.newDayDigits) && Intrinsics.areEqual(this.pillText, bonusExtensionConfig.pillText) && Intrinsics.areEqual(this.haloColorHex, bonusExtensionConfig.haloColorHex) && Intrinsics.areEqual(this.textColorHex, bonusExtensionConfig.textColorHex) && Intrinsics.areEqual(this.textShadowColorHex, bonusExtensionConfig.textShadowColorHex) && Intrinsics.areEqual(this.pillImageUrl, bonusExtensionConfig.pillImageUrl) && Intrinsics.areEqual(this.pillBackgroundGradientHex, bonusExtensionConfig.pillBackgroundGradientHex) && Intrinsics.areEqual(this.daysFormat, bonusExtensionConfig.daysFormat) && Intrinsics.areEqual(this.daysBgColorHex, bonusExtensionConfig.daysBgColorHex) && Intrinsics.areEqual(this.pillTextColor, bonusExtensionConfig.pillTextColor);
    }

    public final int getBonusDays() {
        return this.bonusDays;
    }

    public final String getDaysBgColorHex() {
        return this.daysBgColorHex;
    }

    public final String getDaysFormat() {
        return this.daysFormat;
    }

    public final String getHaloColorHex() {
        return this.haloColorHex;
    }

    public final String getNewDayDigits() {
        return this.newDayDigits;
    }

    public final List<String> getPillBackgroundGradientHex() {
        return this.pillBackgroundGradientHex;
    }

    public final String getPillImageUrl() {
        return this.pillImageUrl;
    }

    public final String getPillText() {
        return this.pillText;
    }

    /* JADX INFO: renamed from: getPillTextColor-QN2ZGVo, reason: not valid java name */
    public final ANa7XE m2074getPillTextColorQN2ZGVo() {
        return this.pillTextColor;
    }

    public final String getTextColorHex() {
        return this.textColorHex;
    }

    public final String getTextShadowColorHex() {
        return this.textShadowColorHex;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.bonusDays) * 31) + this.newDayDigits.hashCode()) * 31) + this.pillText.hashCode()) * 31;
        String str = this.haloColorHex;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textColorHex;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textShadowColorHex;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pillImageUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.pillBackgroundGradientHex;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.daysFormat;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.daysBgColorHex;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ANa7XE aNa7XE = this.pillTextColor;
        return iHashCode8 + (aNa7XE != null ? ANa7XE.n84TFkA9(aNa7XE.sMxPLer()) : 0);
    }

    public String toString() {
        return "BonusExtensionConfig(bonusDays=" + this.bonusDays + ", newDayDigits=" + this.newDayDigits + ", pillText=" + this.pillText + ", haloColorHex=" + this.haloColorHex + ", textColorHex=" + this.textColorHex + ", textShadowColorHex=" + this.textShadowColorHex + ", pillImageUrl=" + this.pillImageUrl + ", pillBackgroundGradientHex=" + this.pillBackgroundGradientHex + ", daysFormat=" + this.daysFormat + ", daysBgColorHex=" + this.daysBgColorHex + ", pillTextColor=" + this.pillTextColor + ")";
    }

    private BonusExtensionConfig(int i10, String newDayDigits, String pillText, String str, String str2, String str3, String str4, List<String> list, String str5, String str6, ANa7XE aNa7XE) {
        Intrinsics.checkNotNullParameter(newDayDigits, "newDayDigits");
        Intrinsics.checkNotNullParameter(pillText, "pillText");
        this.bonusDays = i10;
        this.newDayDigits = newDayDigits;
        this.pillText = pillText;
        this.haloColorHex = str;
        this.textColorHex = str2;
        this.textShadowColorHex = str3;
        this.pillImageUrl = str4;
        this.pillBackgroundGradientHex = list;
        this.daysFormat = str5;
        this.daysBgColorHex = str6;
        this.pillTextColor = aNa7XE;
    }

    public /* synthetic */ BonusExtensionConfig(int i10, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, String str8, ANa7XE aNa7XE, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? null : str6, (i11 & 128) != 0 ? null : list, (i11 & 256) != 0 ? null : str7, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : aNa7XE, null);
    }
}
