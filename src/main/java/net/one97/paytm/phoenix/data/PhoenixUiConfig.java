package net.one97.paytm.phoenix.data;

import android.content.Context;
import android.view.View;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.VI3TfJlk;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixUiConfig;", "", "statusBarConfig", "Lnet/one97/paytm/phoenix/data/StatusBarConfig;", "titleBarConfig", "Lnet/one97/paytm/phoenix/data/TitleBarConfig;", "<init>", "(Lnet/one97/paytm/phoenix/data/StatusBarConfig;Lnet/one97/paytm/phoenix/data/TitleBarConfig;)V", "getStatusBarConfig", "()Lnet/one97/paytm/phoenix/data/StatusBarConfig;", "getTitleBarConfig", "()Lnet/one97/paytm/phoenix/data/TitleBarConfig;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "Companion", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhoenixUiConfig {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final StatusBarConfig statusBarConfig;
    private final TitleBarConfig titleBarConfig;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixUiConfig$Companion;", "", "<init>", "()V", "addPhoenixUiConfig", "Lnet/one97/paytm/phoenix/data/PhoenixUiConfig;", SFConstants.VIEW, "Landroid/view/View;", "context", "Landroid/content/Context;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PhoenixUiConfig addPhoenixUiConfig(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            int iZ3luKc = phoenixCommonUtils.z3luKc(view, VI3TfJlk.statusBarStyle, 0);
            int i10 = VI3TfJlk.surface1;
            StatusBarConfig statusBarConfig = new StatusBarConfig(iZ3luKc, phoenixCommonUtils.n84TFkA9(view, i10, "#FFFFFF"));
            int i11 = VI3TfJlk.textNeutralStrong;
            return new PhoenixUiConfig(statusBarConfig, new TitleBarConfig(phoenixCommonUtils.n84TFkA9(view, i11, "#000000"), phoenixCommonUtils.n84TFkA9(view, i10, "#FFFFFF"), phoenixCommonUtils.n84TFkA9(view, VI3TfJlk.iconNeutralStrong, "#FFFFFF"), phoenixCommonUtils.n84TFkA9(view, i11, "#000000")));
        }

        private Companion() {
        }

        public final PhoenixUiConfig addPhoenixUiConfig(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            int iFk0tr = phoenixCommonUtils.fk0tr(context, VI3TfJlk.statusBarStyle, 0);
            int i10 = VI3TfJlk.surface1;
            StatusBarConfig statusBarConfig = new StatusBarConfig(iFk0tr, phoenixCommonUtils.oyaOvpOs(context, i10, "#FFFFFF"));
            int i11 = VI3TfJlk.textNeutralStrong;
            return new PhoenixUiConfig(statusBarConfig, new TitleBarConfig(phoenixCommonUtils.oyaOvpOs(context, i11, "#000000"), phoenixCommonUtils.oyaOvpOs(context, i10, "#FFFFFF"), phoenixCommonUtils.oyaOvpOs(context, VI3TfJlk.iconNeutralStrong, "#FFFFFF"), phoenixCommonUtils.oyaOvpOs(context, i11, "#000000")));
        }
    }

    public PhoenixUiConfig(StatusBarConfig statusBarConfig, TitleBarConfig titleBarConfig) {
        Intrinsics.checkNotNullParameter(statusBarConfig, "statusBarConfig");
        Intrinsics.checkNotNullParameter(titleBarConfig, "titleBarConfig");
        this.statusBarConfig = statusBarConfig;
        this.titleBarConfig = titleBarConfig;
    }

    public static /* synthetic */ PhoenixUiConfig copy$default(PhoenixUiConfig phoenixUiConfig, StatusBarConfig statusBarConfig, TitleBarConfig titleBarConfig, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            statusBarConfig = phoenixUiConfig.statusBarConfig;
        }
        if ((i10 & 2) != 0) {
            titleBarConfig = phoenixUiConfig.titleBarConfig;
        }
        return phoenixUiConfig.copy(statusBarConfig, titleBarConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StatusBarConfig getStatusBarConfig() {
        return this.statusBarConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TitleBarConfig getTitleBarConfig() {
        return this.titleBarConfig;
    }

    public final PhoenixUiConfig copy(StatusBarConfig statusBarConfig, TitleBarConfig titleBarConfig) {
        Intrinsics.checkNotNullParameter(statusBarConfig, "statusBarConfig");
        Intrinsics.checkNotNullParameter(titleBarConfig, "titleBarConfig");
        return new PhoenixUiConfig(statusBarConfig, titleBarConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoenixUiConfig)) {
            return false;
        }
        PhoenixUiConfig phoenixUiConfig = (PhoenixUiConfig) other;
        return Intrinsics.areEqual(this.statusBarConfig, phoenixUiConfig.statusBarConfig) && Intrinsics.areEqual(this.titleBarConfig, phoenixUiConfig.titleBarConfig);
    }

    public final StatusBarConfig getStatusBarConfig() {
        return this.statusBarConfig;
    }

    public final TitleBarConfig getTitleBarConfig() {
        return this.titleBarConfig;
    }

    public int hashCode() {
        return (this.statusBarConfig.hashCode() * 31) + this.titleBarConfig.hashCode();
    }

    public String toString() {
        return "PhoenixUiConfig(statusBarConfig=" + this.statusBarConfig + ", titleBarConfig=" + this.titleBarConfig + ")";
    }
}
