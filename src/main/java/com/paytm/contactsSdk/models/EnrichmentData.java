package com.paytm.contactsSdk.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006'"}, d2 = {"Lcom/paytm/contactsSdk/models/EnrichmentData;", "", "phoneNumber", "", "enrichmentBitCodeCol_0", "", "enrichmentBitCodeCol_1", "enrichmentBitCodeCol_2", "enrichmentBitCodeCol_3", "featureJson", "(Ljava/lang/String;JJJJLjava/lang/String;)V", "getEnrichmentBitCodeCol_0", "()J", "setEnrichmentBitCodeCol_0", "(J)V", "getEnrichmentBitCodeCol_1", "setEnrichmentBitCodeCol_1", "getEnrichmentBitCodeCol_2", "setEnrichmentBitCodeCol_2", "getEnrichmentBitCodeCol_3", "setEnrichmentBitCodeCol_3", "getFeatureJson", "()Ljava/lang/String;", "setFeatureJson", "(Ljava/lang/String;)V", "getPhoneNumber", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class EnrichmentData {
    private long enrichmentBitCodeCol_0;
    private long enrichmentBitCodeCol_1;
    private long enrichmentBitCodeCol_2;
    private long enrichmentBitCodeCol_3;
    private String featureJson;
    private final String phoneNumber;

    public EnrichmentData(String phoneNumber, long j10, long j11, long j12, long j13, String str) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        this.phoneNumber = phoneNumber;
        this.enrichmentBitCodeCol_0 = j10;
        this.enrichmentBitCodeCol_1 = j11;
        this.enrichmentBitCodeCol_2 = j12;
        this.enrichmentBitCodeCol_3 = j13;
        this.featureJson = str;
    }

    public static /* synthetic */ EnrichmentData copy$default(EnrichmentData enrichmentData, String str, long j10, long j11, long j12, long j13, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = enrichmentData.phoneNumber;
        }
        if ((i10 & 2) != 0) {
            j10 = enrichmentData.enrichmentBitCodeCol_0;
        }
        if ((i10 & 4) != 0) {
            j11 = enrichmentData.enrichmentBitCodeCol_1;
        }
        if ((i10 & 8) != 0) {
            j12 = enrichmentData.enrichmentBitCodeCol_2;
        }
        if ((i10 & 16) != 0) {
            j13 = enrichmentData.enrichmentBitCodeCol_3;
        }
        if ((i10 & 32) != 0) {
            str2 = enrichmentData.featureJson;
        }
        String str3 = str2;
        long j14 = j13;
        long j15 = j12;
        return enrichmentData.copy(str, j10, j11, j15, j14, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEnrichmentBitCodeCol_0() {
        return this.enrichmentBitCodeCol_0;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getEnrichmentBitCodeCol_1() {
        return this.enrichmentBitCodeCol_1;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getEnrichmentBitCodeCol_2() {
        return this.enrichmentBitCodeCol_2;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getEnrichmentBitCodeCol_3() {
        return this.enrichmentBitCodeCol_3;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFeatureJson() {
        return this.featureJson;
    }

    public final EnrichmentData copy(String phoneNumber, long enrichmentBitCodeCol_0, long enrichmentBitCodeCol_1, long enrichmentBitCodeCol_2, long enrichmentBitCodeCol_3, String featureJson) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        return new EnrichmentData(phoneNumber, enrichmentBitCodeCol_0, enrichmentBitCodeCol_1, enrichmentBitCodeCol_2, enrichmentBitCodeCol_3, featureJson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrichmentData)) {
            return false;
        }
        EnrichmentData enrichmentData = (EnrichmentData) other;
        return Intrinsics.areEqual(this.phoneNumber, enrichmentData.phoneNumber) && this.enrichmentBitCodeCol_0 == enrichmentData.enrichmentBitCodeCol_0 && this.enrichmentBitCodeCol_1 == enrichmentData.enrichmentBitCodeCol_1 && this.enrichmentBitCodeCol_2 == enrichmentData.enrichmentBitCodeCol_2 && this.enrichmentBitCodeCol_3 == enrichmentData.enrichmentBitCodeCol_3 && Intrinsics.areEqual(this.featureJson, enrichmentData.featureJson);
    }

    public final long getEnrichmentBitCodeCol_0() {
        return this.enrichmentBitCodeCol_0;
    }

    public final long getEnrichmentBitCodeCol_1() {
        return this.enrichmentBitCodeCol_1;
    }

    public final long getEnrichmentBitCodeCol_2() {
        return this.enrichmentBitCodeCol_2;
    }

    public final long getEnrichmentBitCodeCol_3() {
        return this.enrichmentBitCodeCol_3;
    }

    public final String getFeatureJson() {
        return this.featureJson;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int hashCode() {
        int iHashCode = (Long.hashCode(this.enrichmentBitCodeCol_3) + ((Long.hashCode(this.enrichmentBitCodeCol_2) + ((Long.hashCode(this.enrichmentBitCodeCol_1) + ((Long.hashCode(this.enrichmentBitCodeCol_0) + (this.phoneNumber.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.featureJson;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setEnrichmentBitCodeCol_0(long j10) {
        this.enrichmentBitCodeCol_0 = j10;
    }

    public final void setEnrichmentBitCodeCol_1(long j10) {
        this.enrichmentBitCodeCol_1 = j10;
    }

    public final void setEnrichmentBitCodeCol_2(long j10) {
        this.enrichmentBitCodeCol_2 = j10;
    }

    public final void setEnrichmentBitCodeCol_3(long j10) {
        this.enrichmentBitCodeCol_3 = j10;
    }

    public final void setFeatureJson(String str) {
        this.featureJson = str;
    }

    public String toString() {
        return "EnrichmentData(phoneNumber=" + this.phoneNumber + ", enrichmentBitCodeCol_0=" + this.enrichmentBitCodeCol_0 + ", enrichmentBitCodeCol_1=" + this.enrichmentBitCodeCol_1 + ", enrichmentBitCodeCol_2=" + this.enrichmentBitCodeCol_2 + ", enrichmentBitCodeCol_3=" + this.enrichmentBitCodeCol_3 + ", featureJson=" + this.featureJson + ")";
    }

    public /* synthetic */ EnrichmentData(String str, long j10, long j11, long j12, long j13, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? 0L : j10, (i10 & 4) != 0 ? 0L : j11, (i10 & 8) != 0 ? 0L : j12, (i10 & 16) != 0 ? 0L : j13, (i10 & 32) != 0 ? null : str2);
    }
}
