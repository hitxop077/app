package com.paytm.integrity.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.E2EEnvelopeEncryptor;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/paytm/integrity/model/NonceResponseData;", "Lcom/paytm/network/model/IJRPaytmDataModel;", E2EEnvelopeEncryptor.INNER_NONCE_KEY, "", "isNonceGenerated", "", "<init>", "(Ljava/lang/String;Z)V", "getNonce", "()Ljava/lang/String;", "setNonce", "(Ljava/lang/String;)V", "()Z", "setNonceGenerated", "(Z)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NonceResponseData extends IJRPaytmDataModel {

    @SerializedName("isNonceGenerated")
    private boolean isNonceGenerated;

    @SerializedName(E2EEnvelopeEncryptor.INNER_NONCE_KEY)
    private String nonce;

    public NonceResponseData() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ NonceResponseData copy$default(NonceResponseData nonceResponseData, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = nonceResponseData.nonce;
        }
        if ((i10 & 2) != 0) {
            z10 = nonceResponseData.isNonceGenerated;
        }
        return nonceResponseData.copy(str, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsNonceGenerated() {
        return this.isNonceGenerated;
    }

    public final NonceResponseData copy(String nonce, boolean isNonceGenerated) {
        return new NonceResponseData(nonce, isNonceGenerated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NonceResponseData)) {
            return false;
        }
        NonceResponseData nonceResponseData = (NonceResponseData) other;
        return Intrinsics.areEqual(this.nonce, nonceResponseData.nonce) && this.isNonceGenerated == nonceResponseData.isNonceGenerated;
    }

    public final String getNonce() {
        return this.nonce;
    }

    public int hashCode() {
        String str = this.nonce;
        return Boolean.hashCode(this.isNonceGenerated) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final boolean isNonceGenerated() {
        return this.isNonceGenerated;
    }

    public final void setNonce(String str) {
        this.nonce = str;
    }

    public final void setNonceGenerated(boolean z10) {
        this.isNonceGenerated = z10;
    }

    public String toString() {
        return "NonceResponseData(nonce=" + this.nonce + ", isNonceGenerated=" + this.isNonceGenerated + ")";
    }

    public /* synthetic */ NonceResponseData(String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? false : z10);
    }

    public NonceResponseData(String str, boolean z10) {
        this.nonce = str;
        this.isNonceGenerated = z10;
    }
}
