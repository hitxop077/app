package Lj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Lj.VI3TfJlk, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b¨\u0006 "}, d2 = {"LLj/VI3TfJlk;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "defaultCBValue", "", "shouldShowConsentAfterXDays", "shouldShowConsentAfterXDaysIfUnchecked", "shouldIgnoreConsent", "<init>", "(ZIIZ)V", "component1", "()Z", "component2", "()I", "component3", "component4", "copy", "(ZIIZ)LLj/VI3TfJlk;", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "getDefaultCBValue", "I", "getShouldShowConsentAfterXDays", "getShouldShowConsentAfterXDaysIfUnchecked", "getShouldIgnoreConsent", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserOBSilentGTMConfig implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("defaultConsentValue")
    private final boolean defaultCBValue;

    @SerializedName("shouldIgnoreConsent")
    private final boolean shouldIgnoreConsent;

    @SerializedName("xDaysConsent")
    private final int shouldShowConsentAfterXDays;

    @SerializedName("xDaysConsentIfUnchecked")
    private final int shouldShowConsentAfterXDaysIfUnchecked;

    public UserOBSilentGTMConfig() {
        this(false, 0, 0, false, 15, null);
    }

    public static /* synthetic */ UserOBSilentGTMConfig copy$default(UserOBSilentGTMConfig userOBSilentGTMConfig, boolean z10, int i10, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z10 = userOBSilentGTMConfig.defaultCBValue;
        }
        if ((i12 & 2) != 0) {
            i10 = userOBSilentGTMConfig.shouldShowConsentAfterXDays;
        }
        if ((i12 & 4) != 0) {
            i11 = userOBSilentGTMConfig.shouldShowConsentAfterXDaysIfUnchecked;
        }
        if ((i12 & 8) != 0) {
            z11 = userOBSilentGTMConfig.shouldIgnoreConsent;
        }
        return userOBSilentGTMConfig.copy(z10, i10, i11, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDefaultCBValue() {
        return this.defaultCBValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getShouldShowConsentAfterXDays() {
        return this.shouldShowConsentAfterXDays;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getShouldShowConsentAfterXDaysIfUnchecked() {
        return this.shouldShowConsentAfterXDaysIfUnchecked;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShouldIgnoreConsent() {
        return this.shouldIgnoreConsent;
    }

    public final UserOBSilentGTMConfig copy(boolean defaultCBValue, int shouldShowConsentAfterXDays, int shouldShowConsentAfterXDaysIfUnchecked, boolean shouldIgnoreConsent) {
        return new UserOBSilentGTMConfig(defaultCBValue, shouldShowConsentAfterXDays, shouldShowConsentAfterXDaysIfUnchecked, shouldIgnoreConsent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserOBSilentGTMConfig)) {
            return false;
        }
        UserOBSilentGTMConfig userOBSilentGTMConfig = (UserOBSilentGTMConfig) other;
        return this.defaultCBValue == userOBSilentGTMConfig.defaultCBValue && this.shouldShowConsentAfterXDays == userOBSilentGTMConfig.shouldShowConsentAfterXDays && this.shouldShowConsentAfterXDaysIfUnchecked == userOBSilentGTMConfig.shouldShowConsentAfterXDaysIfUnchecked && this.shouldIgnoreConsent == userOBSilentGTMConfig.shouldIgnoreConsent;
    }

    public final boolean getDefaultCBValue() {
        return this.defaultCBValue;
    }

    public final boolean getShouldIgnoreConsent() {
        return this.shouldIgnoreConsent;
    }

    public final int getShouldShowConsentAfterXDays() {
        return this.shouldShowConsentAfterXDays;
    }

    public final int getShouldShowConsentAfterXDaysIfUnchecked() {
        return this.shouldShowConsentAfterXDaysIfUnchecked;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.defaultCBValue) * 31) + Integer.hashCode(this.shouldShowConsentAfterXDays)) * 31) + Integer.hashCode(this.shouldShowConsentAfterXDaysIfUnchecked)) * 31) + Boolean.hashCode(this.shouldIgnoreConsent);
    }

    public String toString() {
        return "UserOBSilentGTMConfig(defaultCBValue=" + this.defaultCBValue + ", shouldShowConsentAfterXDays=" + this.shouldShowConsentAfterXDays + ", shouldShowConsentAfterXDaysIfUnchecked=" + this.shouldShowConsentAfterXDaysIfUnchecked + ", shouldIgnoreConsent=" + this.shouldIgnoreConsent + ")";
    }

    public UserOBSilentGTMConfig(boolean z10, int i10, int i11, boolean z11) {
        this.defaultCBValue = z10;
        this.shouldShowConsentAfterXDays = i10;
        this.shouldShowConsentAfterXDaysIfUnchecked = i11;
        this.shouldIgnoreConsent = z11;
    }

    public /* synthetic */ UserOBSilentGTMConfig(boolean z10, int i10, int i11, boolean z11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? true : z10, (i12 & 2) != 0 ? -1 : i10, (i12 & 4) != 0 ? 3 : i11, (i12 & 8) != 0 ? false : z11);
    }
}
