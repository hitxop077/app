package net.one97.paytm.nativesdk.common.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003JW\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010\u0013R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0011\"\u0004\b#\u0010\u0013¨\u00061"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/PaytmFeatured;", "", "displayName", "", "isDisabled", "Lnet/one97/paytm/nativesdk/common/model/IsDisabled;", "payChannelOptions", "", "Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;", "priority", "onboarding", "", "paymentMode", "isHybridDisabled", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/IsDisabled;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "setDisplayName", "(Ljava/lang/String;)V", "()Lnet/one97/paytm/nativesdk/common/model/IsDisabled;", "setDisabled", "(Lnet/one97/paytm/nativesdk/common/model/IsDisabled;)V", "getPayChannelOptions", "()Ljava/util/List;", "setPayChannelOptions", "(Ljava/util/List;)V", "getPriority", "setPriority", "getOnboarding", "()Z", "setOnboarding", "(Z)V", "getPaymentMode", "setPaymentMode", "setHybridDisabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaytmFeatured {
    public static final int $stable = 8;
    private String displayName;
    private IsDisabled isDisabled;
    private String isHybridDisabled;
    private boolean onboarding;
    private List<? extends PayChannelOptions> payChannelOptions;
    private String paymentMode;
    private String priority;

    public PaytmFeatured(String displayName, IsDisabled isDisabled, List<? extends PayChannelOptions> list, String priority, boolean z10, String paymentMode, String isHybridDisabled) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(isDisabled, "isDisabled");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(isHybridDisabled, "isHybridDisabled");
        this.displayName = displayName;
        this.isDisabled = isDisabled;
        this.payChannelOptions = list;
        this.priority = priority;
        this.onboarding = z10;
        this.paymentMode = paymentMode;
        this.isHybridDisabled = isHybridDisabled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaytmFeatured copy$default(PaytmFeatured paytmFeatured, String str, IsDisabled isDisabled, List list, String str2, boolean z10, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = paytmFeatured.displayName;
        }
        if ((i10 & 2) != 0) {
            isDisabled = paytmFeatured.isDisabled;
        }
        if ((i10 & 4) != 0) {
            list = paytmFeatured.payChannelOptions;
        }
        if ((i10 & 8) != 0) {
            str2 = paytmFeatured.priority;
        }
        if ((i10 & 16) != 0) {
            z10 = paytmFeatured.onboarding;
        }
        if ((i10 & 32) != 0) {
            str3 = paytmFeatured.paymentMode;
        }
        if ((i10 & 64) != 0) {
            str4 = paytmFeatured.isHybridDisabled;
        }
        String str5 = str3;
        String str6 = str4;
        boolean z11 = z10;
        List list2 = list;
        return paytmFeatured.copy(str, isDisabled, list2, str2, z11, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IsDisabled getIsDisabled() {
        return this.isDisabled;
    }

    public final List<PayChannelOptions> component3() {
        return this.payChannelOptions;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getOnboarding() {
        return this.onboarding;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIsHybridDisabled() {
        return this.isHybridDisabled;
    }

    public final PaytmFeatured copy(String displayName, IsDisabled isDisabled, List<? extends PayChannelOptions> payChannelOptions, String priority, boolean onboarding, String paymentMode, String isHybridDisabled) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(isDisabled, "isDisabled");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(isHybridDisabled, "isHybridDisabled");
        return new PaytmFeatured(displayName, isDisabled, payChannelOptions, priority, onboarding, paymentMode, isHybridDisabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaytmFeatured)) {
            return false;
        }
        PaytmFeatured paytmFeatured = (PaytmFeatured) other;
        return Intrinsics.areEqual(this.displayName, paytmFeatured.displayName) && Intrinsics.areEqual(this.isDisabled, paytmFeatured.isDisabled) && Intrinsics.areEqual(this.payChannelOptions, paytmFeatured.payChannelOptions) && Intrinsics.areEqual(this.priority, paytmFeatured.priority) && this.onboarding == paytmFeatured.onboarding && Intrinsics.areEqual(this.paymentMode, paytmFeatured.paymentMode) && Intrinsics.areEqual(this.isHybridDisabled, paytmFeatured.isHybridDisabled);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final boolean getOnboarding() {
        return this.onboarding;
    }

    public final List<PayChannelOptions> getPayChannelOptions() {
        return this.payChannelOptions;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getPriority() {
        return this.priority;
    }

    public int hashCode() {
        int iHashCode = ((this.displayName.hashCode() * 31) + this.isDisabled.hashCode()) * 31;
        List<? extends PayChannelOptions> list = this.payChannelOptions;
        return ((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.priority.hashCode()) * 31) + Boolean.hashCode(this.onboarding)) * 31) + this.paymentMode.hashCode()) * 31) + this.isHybridDisabled.hashCode();
    }

    public final IsDisabled isDisabled() {
        return this.isDisabled;
    }

    public final String isHybridDisabled() {
        return this.isHybridDisabled;
    }

    public final void setDisabled(IsDisabled isDisabled) {
        Intrinsics.checkNotNullParameter(isDisabled, "<set-?>");
        this.isDisabled = isDisabled;
    }

    public final void setDisplayName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayName = str;
    }

    public final void setHybridDisabled(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isHybridDisabled = str;
    }

    public final void setOnboarding(boolean z10) {
        this.onboarding = z10;
    }

    public final void setPayChannelOptions(List<? extends PayChannelOptions> list) {
        this.payChannelOptions = list;
    }

    public final void setPaymentMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paymentMode = str;
    }

    public final void setPriority(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.priority = str;
    }

    public String toString() {
        return "PaytmFeatured(displayName=" + this.displayName + ", isDisabled=" + this.isDisabled + ", payChannelOptions=" + this.payChannelOptions + ", priority=" + this.priority + ", onboarding=" + this.onboarding + ", paymentMode=" + this.paymentMode + ", isHybridDisabled=" + this.isHybridDisabled + ")";
    }

    public /* synthetic */ PaytmFeatured(String str, IsDisabled isDisabled, List list, String str2, boolean z10, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, isDisabled, (i10 & 4) != 0 ? null : list, str2, z10, str3, str4);
    }
}
