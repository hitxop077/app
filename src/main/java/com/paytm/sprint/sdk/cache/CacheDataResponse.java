package com.paytm.sprint.sdk.cache;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/paytm/sprint/sdk/cache/CacheDataResponse;", "", "jsonBody", "", "cacheType", "Lcom/paytm/sprint/sdk/cache/CacheType;", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/cache/CacheType;)V", "getJsonBody", "()Ljava/lang/String;", "getCacheType", "()Lcom/paytm/sprint/sdk/cache/CacheType;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CacheDataResponse {
    public static final int $stable = 0;
    private final CacheType cacheType;
    private final String jsonBody;

    public CacheDataResponse(String jsonBody, CacheType cacheType) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        this.jsonBody = jsonBody;
        this.cacheType = cacheType;
    }

    public static /* synthetic */ CacheDataResponse copy$default(CacheDataResponse cacheDataResponse, String str, CacheType cacheType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cacheDataResponse.jsonBody;
        }
        if ((i10 & 2) != 0) {
            cacheType = cacheDataResponse.cacheType;
        }
        return cacheDataResponse.copy(str, cacheType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getJsonBody() {
        return this.jsonBody;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CacheType getCacheType() {
        return this.cacheType;
    }

    public final CacheDataResponse copy(String jsonBody, CacheType cacheType) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        return new CacheDataResponse(jsonBody, cacheType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CacheDataResponse)) {
            return false;
        }
        CacheDataResponse cacheDataResponse = (CacheDataResponse) other;
        return Intrinsics.areEqual(this.jsonBody, cacheDataResponse.jsonBody) && this.cacheType == cacheDataResponse.cacheType;
    }

    public final CacheType getCacheType() {
        return this.cacheType;
    }

    public final String getJsonBody() {
        return this.jsonBody;
    }

    public int hashCode() {
        return (this.jsonBody.hashCode() * 31) + this.cacheType.hashCode();
    }

    public String toString() {
        return "CacheDataResponse(jsonBody=" + this.jsonBody + ", cacheType=" + this.cacheType + ")";
    }
}
