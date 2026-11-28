package com.paytm.sprint.sdk.sdui.theme;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0095\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00067"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/theme/SDUIColorStrings;", "", "primary", "", Ac.RFQ3AA8.GTM_EVENT_LABEL_ACCOUNT_TYPE_SECONDARY, "background", "surface", AddMoneyConstants.THIRD_PARTY_ERROR, "success", "warning", "onPrimary", "onSecondary", "onBackground", "onSurface", "onError", "border", "disabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPrimary", "()Ljava/lang/String;", "getSecondary", "getBackground", "getSurface", "getError", "getSuccess", "getWarning", "getOnPrimary", "getOnSecondary", "getOnBackground", "getOnSurface", "getOnError", "getBorder", "getDisabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SDUIColorStrings {
    public static final int $stable = 0;
    private final String background;
    private final String border;
    private final String disabled;
    private final String error;
    private final String onBackground;
    private final String onError;
    private final String onPrimary;
    private final String onSecondary;
    private final String onSurface;
    private final String primary;
    private final String secondary;
    private final String success;
    private final String surface;
    private final String warning;

    public SDUIColorStrings() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getOnBackground() {
        return this.onBackground;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOnSurface() {
        return this.onSurface;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOnError() {
        return this.onError;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getBorder() {
        return this.border;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDisabled() {
        return this.disabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSecondary() {
        return this.secondary;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSurface() {
        return this.surface;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getWarning() {
        return this.warning;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOnPrimary() {
        return this.onPrimary;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOnSecondary() {
        return this.onSecondary;
    }

    public final SDUIColorStrings copy(String primary, String secondary, String background, String surface, String error, String success, String warning, String onPrimary, String onSecondary, String onBackground, String onSurface, String onError, String border, String disabled) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondary, "secondary");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(warning, "warning");
        Intrinsics.checkNotNullParameter(onPrimary, "onPrimary");
        Intrinsics.checkNotNullParameter(onSecondary, "onSecondary");
        Intrinsics.checkNotNullParameter(onBackground, "onBackground");
        Intrinsics.checkNotNullParameter(onSurface, "onSurface");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(disabled, "disabled");
        return new SDUIColorStrings(primary, secondary, background, surface, error, success, warning, onPrimary, onSecondary, onBackground, onSurface, onError, border, disabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIColorStrings)) {
            return false;
        }
        SDUIColorStrings sDUIColorStrings = (SDUIColorStrings) other;
        return Intrinsics.areEqual(this.primary, sDUIColorStrings.primary) && Intrinsics.areEqual(this.secondary, sDUIColorStrings.secondary) && Intrinsics.areEqual(this.background, sDUIColorStrings.background) && Intrinsics.areEqual(this.surface, sDUIColorStrings.surface) && Intrinsics.areEqual(this.error, sDUIColorStrings.error) && Intrinsics.areEqual(this.success, sDUIColorStrings.success) && Intrinsics.areEqual(this.warning, sDUIColorStrings.warning) && Intrinsics.areEqual(this.onPrimary, sDUIColorStrings.onPrimary) && Intrinsics.areEqual(this.onSecondary, sDUIColorStrings.onSecondary) && Intrinsics.areEqual(this.onBackground, sDUIColorStrings.onBackground) && Intrinsics.areEqual(this.onSurface, sDUIColorStrings.onSurface) && Intrinsics.areEqual(this.onError, sDUIColorStrings.onError) && Intrinsics.areEqual(this.border, sDUIColorStrings.border) && Intrinsics.areEqual(this.disabled, sDUIColorStrings.disabled);
    }

    public final String getBackground() {
        return this.background;
    }

    public final String getBorder() {
        return this.border;
    }

    public final String getDisabled() {
        return this.disabled;
    }

    public final String getError() {
        return this.error;
    }

    public final String getOnBackground() {
        return this.onBackground;
    }

    public final String getOnError() {
        return this.onError;
    }

    public final String getOnPrimary() {
        return this.onPrimary;
    }

    public final String getOnSecondary() {
        return this.onSecondary;
    }

    public final String getOnSurface() {
        return this.onSurface;
    }

    public final String getPrimary() {
        return this.primary;
    }

    public final String getSecondary() {
        return this.secondary;
    }

    public final String getSuccess() {
        return this.success;
    }

    public final String getSurface() {
        return this.surface;
    }

    public final String getWarning() {
        return this.warning;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.primary.hashCode() * 31) + this.secondary.hashCode()) * 31) + this.background.hashCode()) * 31) + this.surface.hashCode()) * 31) + this.error.hashCode()) * 31) + this.success.hashCode()) * 31) + this.warning.hashCode()) * 31) + this.onPrimary.hashCode()) * 31) + this.onSecondary.hashCode()) * 31) + this.onBackground.hashCode()) * 31) + this.onSurface.hashCode()) * 31) + this.onError.hashCode()) * 31) + this.border.hashCode()) * 31) + this.disabled.hashCode();
    }

    public String toString() {
        return "SDUIColorStrings(primary=" + this.primary + ", secondary=" + this.secondary + ", background=" + this.background + ", surface=" + this.surface + ", error=" + this.error + ", success=" + this.success + ", warning=" + this.warning + ", onPrimary=" + this.onPrimary + ", onSecondary=" + this.onSecondary + ", onBackground=" + this.onBackground + ", onSurface=" + this.onSurface + ", onError=" + this.onError + ", border=" + this.border + ", disabled=" + this.disabled + ")";
    }

    public SDUIColorStrings(String primary, String secondary, String background, String surface, String error, String success, String warning, String onPrimary, String onSecondary, String onBackground, String onSurface, String onError, String border, String disabled) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondary, "secondary");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(warning, "warning");
        Intrinsics.checkNotNullParameter(onPrimary, "onPrimary");
        Intrinsics.checkNotNullParameter(onSecondary, "onSecondary");
        Intrinsics.checkNotNullParameter(onBackground, "onBackground");
        Intrinsics.checkNotNullParameter(onSurface, "onSurface");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(disabled, "disabled");
        this.primary = primary;
        this.secondary = secondary;
        this.background = background;
        this.surface = surface;
        this.error = error;
        this.success = success;
        this.warning = warning;
        this.onPrimary = onPrimary;
        this.onSecondary = onSecondary;
        this.onBackground = onBackground;
        this.onSurface = onSurface;
        this.onError = onError;
        this.border = border;
        this.disabled = disabled;
    }

    public /* synthetic */ SDUIColorStrings(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "#00B8F5" : str, (i10 & 2) != 0 ? "#6B7280" : str2, (i10 & 4) != 0 ? "#FFFFFF" : str3, (i10 & 8) != 0 ? "#F9FAFB" : str4, (i10 & 16) != 0 ? "#EF4444" : str5, (i10 & 32) != 0 ? "#10B981" : str6, (i10 & 64) != 0 ? "#F59E0B" : str7, (i10 & 128) != 0 ? "#FFFFFF" : str8, (i10 & 256) != 0 ? "#FFFFFF" : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "#1F2937" : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "#374151" : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0 ? str12 : "#FFFFFF", (i10 & 4096) != 0 ? "#E5E7EB" : str13, (i10 & 8192) != 0 ? "#9CA3AF" : str14);
    }
}
