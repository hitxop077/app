package com.paytm.android.chat.data.models.sync.base;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J<\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/paytm/android/chat/data/models/sync/base/MPCSyncInfo;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "source", "", "timeStamp", "", "cacheExpiryTs", "jsonString", "<init>", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;)V", "getSource", "()Ljava/lang/String;", "getTimeStamp", "()J", "getCacheExpiryTs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getJsonString", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;)Lcom/paytm/android/chat/data/models/sync/base/MPCSyncInfo;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MPCSyncInfo implements IJRDataModel {
    public static final int $stable = 0;
    private final Long cacheExpiryTs;
    private final String jsonString;
    private final String source;
    private final long timeStamp;

    public MPCSyncInfo(String str, long j10, Long l10, String str2) {
        this.source = str;
        this.timeStamp = j10;
        this.cacheExpiryTs = l10;
        this.jsonString = str2;
    }

    public static /* synthetic */ MPCSyncInfo copy$default(MPCSyncInfo mPCSyncInfo, String str, long j10, Long l10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mPCSyncInfo.source;
        }
        if ((i10 & 2) != 0) {
            j10 = mPCSyncInfo.timeStamp;
        }
        if ((i10 & 4) != 0) {
            l10 = mPCSyncInfo.cacheExpiryTs;
        }
        if ((i10 & 8) != 0) {
            str2 = mPCSyncInfo.jsonString;
        }
        return mPCSyncInfo.copy(str, j10, l10, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getCacheExpiryTs() {
        return this.cacheExpiryTs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getJsonString() {
        return this.jsonString;
    }

    public final MPCSyncInfo copy(String source, long timeStamp, Long cacheExpiryTs, String jsonString) {
        return new MPCSyncInfo(source, timeStamp, cacheExpiryTs, jsonString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MPCSyncInfo)) {
            return false;
        }
        MPCSyncInfo mPCSyncInfo = (MPCSyncInfo) other;
        return Intrinsics.areEqual(this.source, mPCSyncInfo.source) && this.timeStamp == mPCSyncInfo.timeStamp && Intrinsics.areEqual(this.cacheExpiryTs, mPCSyncInfo.cacheExpiryTs) && Intrinsics.areEqual(this.jsonString, mPCSyncInfo.jsonString);
    }

    public final Long getCacheExpiryTs() {
        return this.cacheExpiryTs;
    }

    public final String getJsonString() {
        return this.jsonString;
    }

    public final String getSource() {
        return this.source;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        String str = this.source;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.timeStamp)) * 31;
        Long l10 = this.cacheExpiryTs;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str2 = this.jsonString;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "MPCSyncInfo(source=" + this.source + ", timeStamp=" + this.timeStamp + ", cacheExpiryTs=" + this.cacheExpiryTs + ", jsonString=" + this.jsonString + ")";
    }

    public /* synthetic */ MPCSyncInfo(String str, long j10, Long l10, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? 0L : j10, (i10 & 4) != 0 ? null : l10, (i10 & 8) != 0 ? null : str2);
    }
}
