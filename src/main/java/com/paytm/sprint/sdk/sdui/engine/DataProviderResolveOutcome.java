package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.delegates.PlatformReactiveJsonStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DataProviderResolveOutcome;", "", "merged", "Lkotlinx/serialization/json/JsonElement;", "reactive", "Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "config", "Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;", "<init>", "(Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;)V", "getMerged", "()Lkotlinx/serialization/json/JsonElement;", "getReactive", "()Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "getConfig", "()Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DataProviderResolveOutcome {
    public static final int $stable = 8;
    private final ResolvedDataProviderConfig config;
    private final JsonElement merged;
    private final PlatformReactiveJsonStream reactive;

    public DataProviderResolveOutcome(JsonElement jsonElement, PlatformReactiveJsonStream platformReactiveJsonStream, ResolvedDataProviderConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.merged = jsonElement;
        this.reactive = platformReactiveJsonStream;
        this.config = config;
    }

    public static /* synthetic */ DataProviderResolveOutcome copy$default(DataProviderResolveOutcome dataProviderResolveOutcome, JsonElement jsonElement, PlatformReactiveJsonStream platformReactiveJsonStream, ResolvedDataProviderConfig resolvedDataProviderConfig, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jsonElement = dataProviderResolveOutcome.merged;
        }
        if ((i10 & 2) != 0) {
            platformReactiveJsonStream = dataProviderResolveOutcome.reactive;
        }
        if ((i10 & 4) != 0) {
            resolvedDataProviderConfig = dataProviderResolveOutcome.config;
        }
        return dataProviderResolveOutcome.copy(jsonElement, platformReactiveJsonStream, resolvedDataProviderConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JsonElement getMerged() {
        return this.merged;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformReactiveJsonStream getReactive() {
        return this.reactive;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResolvedDataProviderConfig getConfig() {
        return this.config;
    }

    public final DataProviderResolveOutcome copy(JsonElement merged, PlatformReactiveJsonStream reactive, ResolvedDataProviderConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new DataProviderResolveOutcome(merged, reactive, config);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataProviderResolveOutcome)) {
            return false;
        }
        DataProviderResolveOutcome dataProviderResolveOutcome = (DataProviderResolveOutcome) other;
        return Intrinsics.areEqual(this.merged, dataProviderResolveOutcome.merged) && Intrinsics.areEqual(this.reactive, dataProviderResolveOutcome.reactive) && Intrinsics.areEqual(this.config, dataProviderResolveOutcome.config);
    }

    public final ResolvedDataProviderConfig getConfig() {
        return this.config;
    }

    public final JsonElement getMerged() {
        return this.merged;
    }

    public final PlatformReactiveJsonStream getReactive() {
        return this.reactive;
    }

    public int hashCode() {
        JsonElement jsonElement = this.merged;
        int iHashCode = (jsonElement == null ? 0 : jsonElement.hashCode()) * 31;
        PlatformReactiveJsonStream platformReactiveJsonStream = this.reactive;
        return ((iHashCode + (platformReactiveJsonStream != null ? platformReactiveJsonStream.hashCode() : 0)) * 31) + this.config.hashCode();
    }

    public String toString() {
        return "DataProviderResolveOutcome(merged=" + this.merged + ", reactive=" + this.reactive + ", config=" + this.config + ")";
    }
}
