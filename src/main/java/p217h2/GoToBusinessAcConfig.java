package p217h2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.view.viewholder.JourneyWidgetV2;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: h2.Jg4Z0Io9, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010JX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b#\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b$\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b%\u0010\u0010¨\u0006&"}, d2 = {"Lh2/Jg4Z0Io9;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "showCta", "", "noteLocalisedKey", "ctaLocalisedKey", "noteContent", "ctaLbl", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Boolean;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lh2/Jg4Z0Io9;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getEnabled", "getShowCta", "Ljava/lang/String;", "getNoteLocalisedKey", "getCtaLocalisedKey", "getNoteContent", "getCtaLbl", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GoToBusinessAcConfig implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("cta_text")
    private final String ctaLbl;

    @SerializedName("cta_localised_key")
    private final String ctaLocalisedKey;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    @SerializedName("content_text")
    private final String noteContent;

    @SerializedName("content_localised_key")
    private final String noteLocalisedKey;

    @SerializedName(JourneyWidgetV2.KEY_SHOW_CTA)
    private final Boolean showCta;

    public GoToBusinessAcConfig(Boolean bool, Boolean bool2, String str, String str2, String str3, String str4) {
        this.enabled = bool;
        this.showCta = bool2;
        this.noteLocalisedKey = str;
        this.ctaLocalisedKey = str2;
        this.noteContent = str3;
        this.ctaLbl = str4;
    }

    public static /* synthetic */ GoToBusinessAcConfig copy$default(GoToBusinessAcConfig goToBusinessAcConfig, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = goToBusinessAcConfig.enabled;
        }
        if ((i10 & 2) != 0) {
            bool2 = goToBusinessAcConfig.showCta;
        }
        if ((i10 & 4) != 0) {
            str = goToBusinessAcConfig.noteLocalisedKey;
        }
        if ((i10 & 8) != 0) {
            str2 = goToBusinessAcConfig.ctaLocalisedKey;
        }
        if ((i10 & 16) != 0) {
            str3 = goToBusinessAcConfig.noteContent;
        }
        if ((i10 & 32) != 0) {
            str4 = goToBusinessAcConfig.ctaLbl;
        }
        String str5 = str3;
        String str6 = str4;
        return goToBusinessAcConfig.copy(bool, bool2, str, str2, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getShowCta() {
        return this.showCta;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNoteLocalisedKey() {
        return this.noteLocalisedKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCtaLocalisedKey() {
        return this.ctaLocalisedKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNoteContent() {
        return this.noteContent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCtaLbl() {
        return this.ctaLbl;
    }

    public final GoToBusinessAcConfig copy(Boolean enabled, Boolean showCta, String noteLocalisedKey, String ctaLocalisedKey, String noteContent, String ctaLbl) {
        return new GoToBusinessAcConfig(enabled, showCta, noteLocalisedKey, ctaLocalisedKey, noteContent, ctaLbl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoToBusinessAcConfig)) {
            return false;
        }
        GoToBusinessAcConfig goToBusinessAcConfig = (GoToBusinessAcConfig) other;
        return Intrinsics.areEqual(this.enabled, goToBusinessAcConfig.enabled) && Intrinsics.areEqual(this.showCta, goToBusinessAcConfig.showCta) && Intrinsics.areEqual(this.noteLocalisedKey, goToBusinessAcConfig.noteLocalisedKey) && Intrinsics.areEqual(this.ctaLocalisedKey, goToBusinessAcConfig.ctaLocalisedKey) && Intrinsics.areEqual(this.noteContent, goToBusinessAcConfig.noteContent) && Intrinsics.areEqual(this.ctaLbl, goToBusinessAcConfig.ctaLbl);
    }

    public final String getCtaLbl() {
        return this.ctaLbl;
    }

    public final String getCtaLocalisedKey() {
        return this.ctaLocalisedKey;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final String getNoteContent() {
        return this.noteContent;
    }

    public final String getNoteLocalisedKey() {
        return this.noteLocalisedKey;
    }

    public final Boolean getShowCta() {
        return this.showCta;
    }

    public int hashCode() {
        Boolean bool = this.enabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.showCta;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.noteLocalisedKey;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ctaLocalisedKey;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.noteContent;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ctaLbl;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "GoToBusinessAcConfig(enabled=" + this.enabled + ", showCta=" + this.showCta + ", noteLocalisedKey=" + this.noteLocalisedKey + ", ctaLocalisedKey=" + this.ctaLocalisedKey + ", noteContent=" + this.noteContent + ", ctaLbl=" + this.ctaLbl + ")";
    }
}
