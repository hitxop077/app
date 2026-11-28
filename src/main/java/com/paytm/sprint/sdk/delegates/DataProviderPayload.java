package com.paytm.sprint.sdk.delegates;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/delegates/DataProviderPayload;", "", "mergeJson", "Lkotlinx/serialization/json/JsonElement;", "reactive", "Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "<init>", "(Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;)V", "getMergeJson", "()Lkotlinx/serialization/json/JsonElement;", "getReactive", "()Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DataProviderPayload {
    public static final int $stable = 8;
    private final JsonElement mergeJson;
    private final PlatformReactiveJsonStream reactive;

    public DataProviderPayload(JsonElement mergeJson, PlatformReactiveJsonStream platformReactiveJsonStream) {
        Intrinsics.checkNotNullParameter(mergeJson, "mergeJson");
        this.mergeJson = mergeJson;
        this.reactive = platformReactiveJsonStream;
    }

    public static /* synthetic */ DataProviderPayload copy$default(DataProviderPayload dataProviderPayload, JsonElement jsonElement, PlatformReactiveJsonStream platformReactiveJsonStream, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jsonElement = dataProviderPayload.mergeJson;
        }
        if ((i10 & 2) != 0) {
            platformReactiveJsonStream = dataProviderPayload.reactive;
        }
        return dataProviderPayload.copy(jsonElement, platformReactiveJsonStream);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JsonElement getMergeJson() {
        return this.mergeJson;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformReactiveJsonStream getReactive() {
        return this.reactive;
    }

    public final DataProviderPayload copy(JsonElement mergeJson, PlatformReactiveJsonStream reactive) {
        Intrinsics.checkNotNullParameter(mergeJson, "mergeJson");
        return new DataProviderPayload(mergeJson, reactive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataProviderPayload)) {
            return false;
        }
        DataProviderPayload dataProviderPayload = (DataProviderPayload) other;
        return Intrinsics.areEqual(this.mergeJson, dataProviderPayload.mergeJson) && Intrinsics.areEqual(this.reactive, dataProviderPayload.reactive);
    }

    public final JsonElement getMergeJson() {
        return this.mergeJson;
    }

    public final PlatformReactiveJsonStream getReactive() {
        return this.reactive;
    }

    public int hashCode() {
        int iHashCode = this.mergeJson.hashCode() * 31;
        PlatformReactiveJsonStream platformReactiveJsonStream = this.reactive;
        return iHashCode + (platformReactiveJsonStream == null ? 0 : platformReactiveJsonStream.hashCode());
    }

    public String toString() {
        return "DataProviderPayload(mergeJson=" + this.mergeJson + ", reactive=" + this.reactive + ")";
    }

    public /* synthetic */ DataProviderPayload(JsonElement jsonElement, PlatformReactiveJsonStream platformReactiveJsonStream, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(jsonElement, (i10 & 2) != 0 ? null : platformReactiveJsonStream);
    }
}
