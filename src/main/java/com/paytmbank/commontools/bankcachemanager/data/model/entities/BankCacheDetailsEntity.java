package com.paytmbank.commontools.bankcachemanager.data.model.entities;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JZ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006'"}, d2 = {"Lcom/paytmbank/commontools/bankcachemanager/data/model/entities/BankCacheDetailsEntity;", "", "uniqueCacheKey", "", "url", "response", "cacheExpiry", "", "lastUpdatedAt", "vertical", "userMobile", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;JLjava/lang/String;Ljava/lang/String;)V", "getUniqueCacheKey", "()Ljava/lang/String;", "getUrl", "getResponse", "getCacheExpiry", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastUpdatedAt", "()J", "getVertical", "getUserMobile", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;JLjava/lang/String;Ljava/lang/String;)Lcom/paytmbank/commontools/bankcachemanager/data/model/entities/BankCacheDetailsEntity;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankCacheDetailsEntity {

    @SerializedName("cacheExpiry")
    private final Long cacheExpiry;

    @SerializedName("lastUpdatedAt")
    private final long lastUpdatedAt;

    @SerializedName("response")
    private final String response;

    @SerializedName("uniqueCacheKey")
    private final String uniqueCacheKey;

    @SerializedName("url")
    private final String url;

    @SerializedName("userMobile")
    private final String userMobile;

    @SerializedName("vertical")
    private final String vertical;

    public BankCacheDetailsEntity(String uniqueCacheKey, String url, String str, Long l10, long j10, String vertical, String str2) {
        Intrinsics.checkNotNullParameter(uniqueCacheKey, "uniqueCacheKey");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        this.uniqueCacheKey = uniqueCacheKey;
        this.url = url;
        this.response = str;
        this.cacheExpiry = l10;
        this.lastUpdatedAt = j10;
        this.vertical = vertical;
        this.userMobile = str2;
    }

    public static /* synthetic */ BankCacheDetailsEntity copy$default(BankCacheDetailsEntity bankCacheDetailsEntity, String str, String str2, String str3, Long l10, long j10, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankCacheDetailsEntity.uniqueCacheKey;
        }
        if ((i10 & 2) != 0) {
            str2 = bankCacheDetailsEntity.url;
        }
        if ((i10 & 4) != 0) {
            str3 = bankCacheDetailsEntity.response;
        }
        if ((i10 & 8) != 0) {
            l10 = bankCacheDetailsEntity.cacheExpiry;
        }
        if ((i10 & 16) != 0) {
            j10 = bankCacheDetailsEntity.lastUpdatedAt;
        }
        if ((i10 & 32) != 0) {
            str4 = bankCacheDetailsEntity.vertical;
        }
        if ((i10 & 64) != 0) {
            str5 = bankCacheDetailsEntity.userMobile;
        }
        long j11 = j10;
        String str6 = str3;
        Long l11 = l10;
        return bankCacheDetailsEntity.copy(str, str2, str6, l11, j11, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUniqueCacheKey() {
        return this.uniqueCacheKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getCacheExpiry() {
        return this.cacheExpiry;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVertical() {
        return this.vertical;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUserMobile() {
        return this.userMobile;
    }

    public final BankCacheDetailsEntity copy(String uniqueCacheKey, String url, String response, Long cacheExpiry, long lastUpdatedAt, String vertical, String userMobile) {
        Intrinsics.checkNotNullParameter(uniqueCacheKey, "uniqueCacheKey");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        return new BankCacheDetailsEntity(uniqueCacheKey, url, response, cacheExpiry, lastUpdatedAt, vertical, userMobile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankCacheDetailsEntity)) {
            return false;
        }
        BankCacheDetailsEntity bankCacheDetailsEntity = (BankCacheDetailsEntity) other;
        return Intrinsics.areEqual(this.uniqueCacheKey, bankCacheDetailsEntity.uniqueCacheKey) && Intrinsics.areEqual(this.url, bankCacheDetailsEntity.url) && Intrinsics.areEqual(this.response, bankCacheDetailsEntity.response) && Intrinsics.areEqual(this.cacheExpiry, bankCacheDetailsEntity.cacheExpiry) && this.lastUpdatedAt == bankCacheDetailsEntity.lastUpdatedAt && Intrinsics.areEqual(this.vertical, bankCacheDetailsEntity.vertical) && Intrinsics.areEqual(this.userMobile, bankCacheDetailsEntity.userMobile);
    }

    public final Long getCacheExpiry() {
        return this.cacheExpiry;
    }

    public final long getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public final String getResponse() {
        return this.response;
    }

    public final String getUniqueCacheKey() {
        return this.uniqueCacheKey;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUserMobile() {
        return this.userMobile;
    }

    public final String getVertical() {
        return this.vertical;
    }

    public int hashCode() {
        int iHashCode = (this.url.hashCode() + (this.uniqueCacheKey.hashCode() * 31)) * 31;
        String str = this.response;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.cacheExpiry;
        int iHashCode3 = (this.vertical.hashCode() + ((Long.hashCode(this.lastUpdatedAt) + ((iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31)) * 31)) * 31;
        String str2 = this.userMobile;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "BankCacheDetailsEntity(uniqueCacheKey=" + this.uniqueCacheKey + ", url=" + this.url + ", response=" + this.response + ", cacheExpiry=" + this.cacheExpiry + ", lastUpdatedAt=" + this.lastUpdatedAt + ", vertical=" + this.vertical + ", userMobile=" + this.userMobile + ")";
    }

    public /* synthetic */ BankCacheDetailsEntity(String str, String str2, String str3, Long l10, long j10, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? -1L : l10, j10, str4, (i10 & 64) != 0 ? null : str5);
    }
}
