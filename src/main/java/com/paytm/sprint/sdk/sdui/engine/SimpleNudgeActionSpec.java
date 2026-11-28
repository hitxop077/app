package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeActionSpec;", "", "id", "", "title", "appearance", "Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeActionAppearanceConfig;", "deeplinkUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeActionAppearanceConfig;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getAppearance", "()Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeActionAppearanceConfig;", "getDeeplinkUrl", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SimpleNudgeActionSpec {
    public static final int $stable = 0;
    private final SimpleNudgeActionAppearanceConfig appearance;
    private final String deeplinkUrl;
    private final String id;
    private final String title;

    public SimpleNudgeActionSpec(String id2, String title, SimpleNudgeActionAppearanceConfig simpleNudgeActionAppearanceConfig, String str) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = id2;
        this.title = title;
        this.appearance = simpleNudgeActionAppearanceConfig;
        this.deeplinkUrl = str;
    }

    public static /* synthetic */ SimpleNudgeActionSpec copy$default(SimpleNudgeActionSpec simpleNudgeActionSpec, String str, String str2, SimpleNudgeActionAppearanceConfig simpleNudgeActionAppearanceConfig, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = simpleNudgeActionSpec.id;
        }
        if ((i10 & 2) != 0) {
            str2 = simpleNudgeActionSpec.title;
        }
        if ((i10 & 4) != 0) {
            simpleNudgeActionAppearanceConfig = simpleNudgeActionSpec.appearance;
        }
        if ((i10 & 8) != 0) {
            str3 = simpleNudgeActionSpec.deeplinkUrl;
        }
        return simpleNudgeActionSpec.copy(str, str2, simpleNudgeActionAppearanceConfig, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SimpleNudgeActionAppearanceConfig getAppearance() {
        return this.appearance;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    public final SimpleNudgeActionSpec copy(String id2, String title, SimpleNudgeActionAppearanceConfig appearance, String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        return new SimpleNudgeActionSpec(id2, title, appearance, deeplinkUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleNudgeActionSpec)) {
            return false;
        }
        SimpleNudgeActionSpec simpleNudgeActionSpec = (SimpleNudgeActionSpec) other;
        return Intrinsics.areEqual(this.id, simpleNudgeActionSpec.id) && Intrinsics.areEqual(this.title, simpleNudgeActionSpec.title) && Intrinsics.areEqual(this.appearance, simpleNudgeActionSpec.appearance) && Intrinsics.areEqual(this.deeplinkUrl, simpleNudgeActionSpec.deeplinkUrl);
    }

    public final SimpleNudgeActionAppearanceConfig getAppearance() {
        return this.appearance;
    }

    public final String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.title.hashCode()) * 31;
        SimpleNudgeActionAppearanceConfig simpleNudgeActionAppearanceConfig = this.appearance;
        int iHashCode2 = (iHashCode + (simpleNudgeActionAppearanceConfig == null ? 0 : simpleNudgeActionAppearanceConfig.hashCode())) * 31;
        String str = this.deeplinkUrl;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "SimpleNudgeActionSpec(id=" + this.id + ", title=" + this.title + ", appearance=" + this.appearance + ", deeplinkUrl=" + this.deeplinkUrl + ")";
    }

    public /* synthetic */ SimpleNudgeActionSpec(String str, String str2, SimpleNudgeActionAppearanceConfig simpleNudgeActionAppearanceConfig, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : simpleNudgeActionAppearanceConfig, (i10 & 8) != 0 ? null : str3);
    }
}
