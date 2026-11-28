package com.paytm.network.cronet;

import com.paytm.network.utils.PaytmNetworkConstants;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\t\u00104\u001a\u00020\rHÆ\u0003J[\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u00106\u001a\u00020\u00032\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u0006HÖ\u0001J\t\u00109\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006:"}, d2 = {"Lcom/paytm/network/cronet/CronetMatrices;", "", PaytmNetworkConstants.IS_REQUEST_SENT, "", PaytmNetworkConstants.WAS_REQUEST_SENT_EVER_TRUE, "retryNumber", "", "url", "", "customDnsUsed", PaytmNetworkConstants.CUSTOM_DNS_RESOLVER, PaytmNetworkConstants.CUSTOM_DNS_ATTEMPT_INDEX, "customDnsLatencyMs", "", "<init>", "(ZZILjava/lang/String;ZLjava/lang/String;IJ)V", "()Z", "setRequestSent", "(Z)V", "getWasRequestSentEverTrue", "setWasRequestSentEverTrue", "getRetryNumber", "()I", "setRetryNumber", "(I)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getCustomDnsUsed", "setCustomDnsUsed", "getCustomDnsResolver", "setCustomDnsResolver", "getCustomDnsAttemptIndex", "setCustomDnsAttemptIndex", "getCustomDnsLatencyMs", "()J", "setCustomDnsLatencyMs", "(J)V", "redirectTrail", "Lcom/paytm/network/utils/RedirectTrail;", "getRedirectTrail", "()Lcom/paytm/network/utils/RedirectTrail;", "setRedirectTrail", "(Lcom/paytm/network/utils/RedirectTrail;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CronetMatrices {
    private int customDnsAttemptIndex;
    private long customDnsLatencyMs;
    private String customDnsResolver;
    private boolean customDnsUsed;
    private boolean isRequestSent;
    private RedirectTrail redirectTrail;
    private int retryNumber;
    private String url;
    private boolean wasRequestSentEverTrue;

    public CronetMatrices() {
        this(false, false, 0, null, false, null, 0, 0L, 255, null);
    }

    public static /* synthetic */ CronetMatrices copy$default(CronetMatrices cronetMatrices, boolean z10, boolean z11, int i10, String str, boolean z12, String str2, int i11, long j10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z10 = cronetMatrices.isRequestSent;
        }
        if ((i12 & 2) != 0) {
            z11 = cronetMatrices.wasRequestSentEverTrue;
        }
        if ((i12 & 4) != 0) {
            i10 = cronetMatrices.retryNumber;
        }
        if ((i12 & 8) != 0) {
            str = cronetMatrices.url;
        }
        if ((i12 & 16) != 0) {
            z12 = cronetMatrices.customDnsUsed;
        }
        if ((i12 & 32) != 0) {
            str2 = cronetMatrices.customDnsResolver;
        }
        if ((i12 & 64) != 0) {
            i11 = cronetMatrices.customDnsAttemptIndex;
        }
        if ((i12 & 128) != 0) {
            j10 = cronetMatrices.customDnsLatencyMs;
        }
        long j11 = j10;
        String str3 = str2;
        int i13 = i11;
        boolean z13 = z12;
        int i14 = i10;
        return cronetMatrices.copy(z10, z11, i14, str, z13, str3, i13, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsRequestSent() {
        return this.isRequestSent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getWasRequestSentEverTrue() {
        return this.wasRequestSentEverTrue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRetryNumber() {
        return this.retryNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCustomDnsUsed() {
        return this.customDnsUsed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCustomDnsResolver() {
        return this.customDnsResolver;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCustomDnsAttemptIndex() {
        return this.customDnsAttemptIndex;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getCustomDnsLatencyMs() {
        return this.customDnsLatencyMs;
    }

    public final CronetMatrices copy(boolean isRequestSent, boolean wasRequestSentEverTrue, int retryNumber, String url, boolean customDnsUsed, String customDnsResolver, int customDnsAttemptIndex, long customDnsLatencyMs) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new CronetMatrices(isRequestSent, wasRequestSentEverTrue, retryNumber, url, customDnsUsed, customDnsResolver, customDnsAttemptIndex, customDnsLatencyMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CronetMatrices)) {
            return false;
        }
        CronetMatrices cronetMatrices = (CronetMatrices) other;
        return this.isRequestSent == cronetMatrices.isRequestSent && this.wasRequestSentEverTrue == cronetMatrices.wasRequestSentEverTrue && this.retryNumber == cronetMatrices.retryNumber && Intrinsics.areEqual(this.url, cronetMatrices.url) && this.customDnsUsed == cronetMatrices.customDnsUsed && Intrinsics.areEqual(this.customDnsResolver, cronetMatrices.customDnsResolver) && this.customDnsAttemptIndex == cronetMatrices.customDnsAttemptIndex && this.customDnsLatencyMs == cronetMatrices.customDnsLatencyMs;
    }

    public final int getCustomDnsAttemptIndex() {
        return this.customDnsAttemptIndex;
    }

    public final long getCustomDnsLatencyMs() {
        return this.customDnsLatencyMs;
    }

    public final String getCustomDnsResolver() {
        return this.customDnsResolver;
    }

    public final boolean getCustomDnsUsed() {
        return this.customDnsUsed;
    }

    public final RedirectTrail getRedirectTrail() {
        return this.redirectTrail;
    }

    public final int getRetryNumber() {
        return this.retryNumber;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getWasRequestSentEverTrue() {
        return this.wasRequestSentEverTrue;
    }

    public int hashCode() {
        int iHashCode = (Boolean.hashCode(this.customDnsUsed) + ((this.url.hashCode() + ((Integer.hashCode(this.retryNumber) + ((Boolean.hashCode(this.wasRequestSentEverTrue) + (Boolean.hashCode(this.isRequestSent) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.customDnsResolver;
        return Long.hashCode(this.customDnsLatencyMs) + ((Integer.hashCode(this.customDnsAttemptIndex) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final boolean isRequestSent() {
        return this.isRequestSent;
    }

    public final void setCustomDnsAttemptIndex(int i10) {
        this.customDnsAttemptIndex = i10;
    }

    public final void setCustomDnsLatencyMs(long j10) {
        this.customDnsLatencyMs = j10;
    }

    public final void setCustomDnsResolver(String str) {
        this.customDnsResolver = str;
    }

    public final void setCustomDnsUsed(boolean z10) {
        this.customDnsUsed = z10;
    }

    public final void setRedirectTrail(RedirectTrail redirectTrail) {
        Intrinsics.checkNotNullParameter(redirectTrail, "<set-?>");
        this.redirectTrail = redirectTrail;
    }

    public final void setRequestSent(boolean z10) {
        this.isRequestSent = z10;
    }

    public final void setRetryNumber(int i10) {
        this.retryNumber = i10;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final void setWasRequestSentEverTrue(boolean z10) {
        this.wasRequestSentEverTrue = z10;
    }

    public String toString() {
        return "CronetMatrices(isRequestSent=" + this.isRequestSent + ", wasRequestSentEverTrue=" + this.wasRequestSentEverTrue + ", retryNumber=" + this.retryNumber + ", url=" + this.url + ", customDnsUsed=" + this.customDnsUsed + ", customDnsResolver=" + this.customDnsResolver + ", customDnsAttemptIndex=" + this.customDnsAttemptIndex + ", customDnsLatencyMs=" + this.customDnsLatencyMs + ")";
    }

    public CronetMatrices(boolean z10, boolean z11, int i10, String url, boolean z12, String str, int i11, long j10) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.isRequestSent = z10;
        this.wasRequestSentEverTrue = z11;
        this.retryNumber = i10;
        this.url = url;
        this.customDnsUsed = z12;
        this.customDnsResolver = str;
        this.customDnsAttemptIndex = i11;
        this.customDnsLatencyMs = j10;
        this.redirectTrail = new RedirectTrail();
    }

    public /* synthetic */ CronetMatrices(boolean z10, boolean z11, int i10, String str, boolean z12, String str2, int i11, long j10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? false : z10, (i12 & 2) != 0 ? false : z11, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? "" : str, (i12 & 16) != 0 ? false : z12, (i12 & 32) != 0 ? null : str2, (i12 & 64) != 0 ? -1 : i11, (i12 & 128) != 0 ? 0L : j10);
    }
}
