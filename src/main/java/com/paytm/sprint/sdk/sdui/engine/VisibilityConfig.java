package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/VisibilityConfig;", "", "condition", "", "hideMode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCondition", "()Ljava/lang/String;", "getHideMode", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VisibilityConfig {
    public static final int $stable = 0;
    private final String condition;
    private final String hideMode;

    public VisibilityConfig(String condition, String hideMode) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(hideMode, "hideMode");
        this.condition = condition;
        this.hideMode = hideMode;
    }

    public static /* synthetic */ VisibilityConfig copy$default(VisibilityConfig visibilityConfig, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = visibilityConfig.condition;
        }
        if ((i10 & 2) != 0) {
            str2 = visibilityConfig.hideMode;
        }
        return visibilityConfig.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCondition() {
        return this.condition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHideMode() {
        return this.hideMode;
    }

    public final VisibilityConfig copy(String condition, String hideMode) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(hideMode, "hideMode");
        return new VisibilityConfig(condition, hideMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisibilityConfig)) {
            return false;
        }
        VisibilityConfig visibilityConfig = (VisibilityConfig) other;
        return Intrinsics.areEqual(this.condition, visibilityConfig.condition) && Intrinsics.areEqual(this.hideMode, visibilityConfig.hideMode);
    }

    public final String getCondition() {
        return this.condition;
    }

    public final String getHideMode() {
        return this.hideMode;
    }

    public int hashCode() {
        return (this.condition.hashCode() * 31) + this.hideMode.hashCode();
    }

    public String toString() {
        return "VisibilityConfig(condition=" + this.condition + ", hideMode=" + this.hideMode + ")";
    }

    public /* synthetic */ VisibilityConfig(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? "gone" : str2);
    }
}
