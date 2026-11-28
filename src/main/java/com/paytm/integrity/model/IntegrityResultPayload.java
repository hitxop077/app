package com.paytm.integrity.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003Jc\u00101\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u00102\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\tHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010%\"\u0004\b&\u0010'R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010%\"\u0004\b(\u0010'¨\u00068"}, d2 = {"Lcom/paytm/integrity/model/IntegrityResultPayload;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "integrityInfo", "Lcom/paytm/integrity/model/IntegrityInfo;", "integrityPayloadOnline", "Lcom/paytm/integrity/model/IntegrityPayload;", "integrityInfoOffline", "integrityPayloadOffline", "integrityToken", "", "staleTime", "", "isStaleResponse", "", "isIntegrityResponse", "<init>", "(Lcom/paytm/integrity/model/IntegrityInfo;Lcom/paytm/integrity/model/IntegrityPayload;Lcom/paytm/integrity/model/IntegrityInfo;Lcom/paytm/integrity/model/IntegrityPayload;Ljava/lang/String;JZZ)V", "getIntegrityInfo", "()Lcom/paytm/integrity/model/IntegrityInfo;", "setIntegrityInfo", "(Lcom/paytm/integrity/model/IntegrityInfo;)V", "getIntegrityPayloadOnline", "()Lcom/paytm/integrity/model/IntegrityPayload;", "setIntegrityPayloadOnline", "(Lcom/paytm/integrity/model/IntegrityPayload;)V", "getIntegrityInfoOffline", "setIntegrityInfoOffline", "getIntegrityPayloadOffline", "setIntegrityPayloadOffline", "getIntegrityToken", "()Ljava/lang/String;", "setIntegrityToken", "(Ljava/lang/String;)V", "getStaleTime", "()J", "setStaleTime", "(J)V", "()Z", "setStaleResponse", "(Z)V", "setIntegrityResponse", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IntegrityResultPayload extends IJRPaytmDataModel {

    @SerializedName("integrityInfo")
    private IntegrityInfo integrityInfo;
    private IntegrityInfo integrityInfoOffline;
    private IntegrityPayload integrityPayloadOffline;

    @SerializedName("integrityPayload")
    private IntegrityPayload integrityPayloadOnline;
    private String integrityToken;
    private boolean isIntegrityResponse;
    private boolean isStaleResponse;
    private long staleTime;

    public IntegrityResultPayload() {
        this(null, null, null, null, null, 0L, false, false, 255, null);
    }

    public static /* synthetic */ IntegrityResultPayload copy$default(IntegrityResultPayload integrityResultPayload, IntegrityInfo integrityInfo, IntegrityPayload integrityPayload, IntegrityInfo integrityInfo2, IntegrityPayload integrityPayload2, String str, long j10, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            integrityInfo = integrityResultPayload.integrityInfo;
        }
        if ((i10 & 2) != 0) {
            integrityPayload = integrityResultPayload.integrityPayloadOnline;
        }
        if ((i10 & 4) != 0) {
            integrityInfo2 = integrityResultPayload.integrityInfoOffline;
        }
        if ((i10 & 8) != 0) {
            integrityPayload2 = integrityResultPayload.integrityPayloadOffline;
        }
        if ((i10 & 16) != 0) {
            str = integrityResultPayload.integrityToken;
        }
        if ((i10 & 32) != 0) {
            j10 = integrityResultPayload.staleTime;
        }
        if ((i10 & 64) != 0) {
            z10 = integrityResultPayload.isStaleResponse;
        }
        if ((i10 & 128) != 0) {
            z11 = integrityResultPayload.isIntegrityResponse;
        }
        long j11 = j10;
        IntegrityPayload integrityPayload3 = integrityPayload2;
        String str2 = str;
        IntegrityInfo integrityInfo3 = integrityInfo2;
        return integrityResultPayload.copy(integrityInfo, integrityPayload, integrityInfo3, integrityPayload3, str2, j11, z10, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IntegrityInfo getIntegrityInfo() {
        return this.integrityInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IntegrityPayload getIntegrityPayloadOnline() {
        return this.integrityPayloadOnline;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IntegrityInfo getIntegrityInfoOffline() {
        return this.integrityInfoOffline;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final IntegrityPayload getIntegrityPayloadOffline() {
        return this.integrityPayloadOffline;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIntegrityToken() {
        return this.integrityToken;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getStaleTime() {
        return this.staleTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsStaleResponse() {
        return this.isStaleResponse;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsIntegrityResponse() {
        return this.isIntegrityResponse;
    }

    public final IntegrityResultPayload copy(IntegrityInfo integrityInfo, IntegrityPayload integrityPayloadOnline, IntegrityInfo integrityInfoOffline, IntegrityPayload integrityPayloadOffline, String integrityToken, long staleTime, boolean isStaleResponse, boolean isIntegrityResponse) {
        return new IntegrityResultPayload(integrityInfo, integrityPayloadOnline, integrityInfoOffline, integrityPayloadOffline, integrityToken, staleTime, isStaleResponse, isIntegrityResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IntegrityResultPayload)) {
            return false;
        }
        IntegrityResultPayload integrityResultPayload = (IntegrityResultPayload) other;
        return Intrinsics.areEqual(this.integrityInfo, integrityResultPayload.integrityInfo) && Intrinsics.areEqual(this.integrityPayloadOnline, integrityResultPayload.integrityPayloadOnline) && Intrinsics.areEqual(this.integrityInfoOffline, integrityResultPayload.integrityInfoOffline) && Intrinsics.areEqual(this.integrityPayloadOffline, integrityResultPayload.integrityPayloadOffline) && Intrinsics.areEqual(this.integrityToken, integrityResultPayload.integrityToken) && this.staleTime == integrityResultPayload.staleTime && this.isStaleResponse == integrityResultPayload.isStaleResponse && this.isIntegrityResponse == integrityResultPayload.isIntegrityResponse;
    }

    public final IntegrityInfo getIntegrityInfo() {
        return this.integrityInfo;
    }

    public final IntegrityInfo getIntegrityInfoOffline() {
        return this.integrityInfoOffline;
    }

    public final IntegrityPayload getIntegrityPayloadOffline() {
        return this.integrityPayloadOffline;
    }

    public final IntegrityPayload getIntegrityPayloadOnline() {
        return this.integrityPayloadOnline;
    }

    public final String getIntegrityToken() {
        return this.integrityToken;
    }

    public final long getStaleTime() {
        return this.staleTime;
    }

    public int hashCode() {
        IntegrityInfo integrityInfo = this.integrityInfo;
        int iHashCode = (integrityInfo == null ? 0 : integrityInfo.hashCode()) * 31;
        IntegrityPayload integrityPayload = this.integrityPayloadOnline;
        int iHashCode2 = (iHashCode + (integrityPayload == null ? 0 : integrityPayload.hashCode())) * 31;
        IntegrityInfo integrityInfo2 = this.integrityInfoOffline;
        int iHashCode3 = (iHashCode2 + (integrityInfo2 == null ? 0 : integrityInfo2.hashCode())) * 31;
        IntegrityPayload integrityPayload2 = this.integrityPayloadOffline;
        int iHashCode4 = (iHashCode3 + (integrityPayload2 == null ? 0 : integrityPayload2.hashCode())) * 31;
        String str = this.integrityToken;
        return Boolean.hashCode(this.isIntegrityResponse) + ((Boolean.hashCode(this.isStaleResponse) + ((Long.hashCode(this.staleTime) + ((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final boolean isIntegrityResponse() {
        return this.isIntegrityResponse;
    }

    public final boolean isStaleResponse() {
        return this.isStaleResponse;
    }

    public final void setIntegrityInfo(IntegrityInfo integrityInfo) {
        this.integrityInfo = integrityInfo;
    }

    public final void setIntegrityInfoOffline(IntegrityInfo integrityInfo) {
        this.integrityInfoOffline = integrityInfo;
    }

    public final void setIntegrityPayloadOffline(IntegrityPayload integrityPayload) {
        this.integrityPayloadOffline = integrityPayload;
    }

    public final void setIntegrityPayloadOnline(IntegrityPayload integrityPayload) {
        this.integrityPayloadOnline = integrityPayload;
    }

    public final void setIntegrityResponse(boolean z10) {
        this.isIntegrityResponse = z10;
    }

    public final void setIntegrityToken(String str) {
        this.integrityToken = str;
    }

    public final void setStaleResponse(boolean z10) {
        this.isStaleResponse = z10;
    }

    public final void setStaleTime(long j10) {
        this.staleTime = j10;
    }

    public String toString() {
        return "IntegrityResultPayload(integrityInfo=" + this.integrityInfo + ", integrityPayloadOnline=" + this.integrityPayloadOnline + ", integrityInfoOffline=" + this.integrityInfoOffline + ", integrityPayloadOffline=" + this.integrityPayloadOffline + ", integrityToken=" + this.integrityToken + ", staleTime=" + this.staleTime + ", isStaleResponse=" + this.isStaleResponse + ", isIntegrityResponse=" + this.isIntegrityResponse + ")";
    }

    public /* synthetic */ IntegrityResultPayload(IntegrityInfo integrityInfo, IntegrityPayload integrityPayload, IntegrityInfo integrityInfo2, IntegrityPayload integrityPayload2, String str, long j10, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : integrityInfo, (i10 & 2) != 0 ? null : integrityPayload, (i10 & 4) != 0 ? null : integrityInfo2, (i10 & 8) != 0 ? null : integrityPayload2, (i10 & 16) != 0 ? null : str, (i10 & 32) != 0 ? 0L : j10, (i10 & 64) != 0 ? true : z10, (i10 & 128) != 0 ? true : z11);
    }

    public IntegrityResultPayload(IntegrityInfo integrityInfo, IntegrityPayload integrityPayload, IntegrityInfo integrityInfo2, IntegrityPayload integrityPayload2, String str, long j10, boolean z10, boolean z11) {
        this.integrityInfo = integrityInfo;
        this.integrityPayloadOnline = integrityPayload;
        this.integrityInfoOffline = integrityInfo2;
        this.integrityPayloadOffline = integrityPayload2;
        this.integrityToken = str;
        this.staleTime = j10;
        this.isStaleResponse = z10;
        this.isIntegrityResponse = z11;
    }
}
