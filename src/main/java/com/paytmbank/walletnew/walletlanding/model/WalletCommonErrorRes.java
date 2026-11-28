package com.paytmbank.walletnew.walletlanding.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J2\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\r¨\u0006 "}, d2 = {"Lcom/paytmbank/walletnew/walletlanding/model/WalletCommonErrorRes;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "message", "", "networkStatusCode", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getNetworkStatusCode", "()Ljava/lang/Integer;", "setNetworkStatusCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getUrl", "setUrl", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/paytmbank/walletnew/walletlanding/model/WalletCommonErrorRes;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WalletCommonErrorRes extends PBNetworkDataModel {

    @SerializedName("message")
    private String message;

    @SerializedName("networkStatusCode")
    private Integer networkStatusCode;

    @SerializedName("url")
    private String url;

    public WalletCommonErrorRes() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ WalletCommonErrorRes copy$default(WalletCommonErrorRes walletCommonErrorRes, String str, Integer num, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = walletCommonErrorRes.message;
        }
        if ((i10 & 2) != 0) {
            num = walletCommonErrorRes.networkStatusCode;
        }
        if ((i10 & 4) != 0) {
            str2 = walletCommonErrorRes.url;
        }
        return walletCommonErrorRes.copy(str, num, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getNetworkStatusCode() {
        return this.networkStatusCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final WalletCommonErrorRes copy(String message, Integer networkStatusCode, String url) {
        return new WalletCommonErrorRes(message, networkStatusCode, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletCommonErrorRes)) {
            return false;
        }
        WalletCommonErrorRes walletCommonErrorRes = (WalletCommonErrorRes) other;
        return Intrinsics.areEqual(this.message, walletCommonErrorRes.message) && Intrinsics.areEqual(this.networkStatusCode, walletCommonErrorRes.networkStatusCode) && Intrinsics.areEqual(this.url, walletCommonErrorRes.url);
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getNetworkStatusCode() {
        return this.networkStatusCode;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.networkStatusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.url;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setNetworkStatusCode(Integer num) {
        this.networkStatusCode = num;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "WalletCommonErrorRes(message=" + this.message + ", networkStatusCode=" + this.networkStatusCode + ", url=" + this.url + ")";
    }

    public /* synthetic */ WalletCommonErrorRes(String str, Integer num, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : str2);
    }

    public WalletCommonErrorRes(String str, Integer num, String str2) {
        this.message = str;
        this.networkStatusCode = num;
        this.url = str2;
    }
}
