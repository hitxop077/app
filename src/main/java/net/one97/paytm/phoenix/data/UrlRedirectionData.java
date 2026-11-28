package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJV\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\t\u0010\r\"\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lnet/one97/paytm/phoenix/data/UrlRedirectionData;", "", "enable", "", "allowRedirection", "baseDomain", "", "targetDomain", "currentUrl", "isContainerOpen", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAllowRedirection", "getBaseDomain", "()Ljava/lang/String;", "setBaseDomain", "(Ljava/lang/String;)V", "getTargetDomain", "setTargetDomain", "getCurrentUrl", "setCurrentUrl", "setContainerOpen", "(Ljava/lang/Boolean;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/phoenix/data/UrlRedirectionData;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UrlRedirectionData {
    public static final int $stable = 8;
    private final Boolean allowRedirection;
    private String baseDomain;
    private String currentUrl;
    private final Boolean enable;
    private Boolean isContainerOpen;
    private String targetDomain;

    public UrlRedirectionData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ UrlRedirectionData copy$default(UrlRedirectionData urlRedirectionData, Boolean bool, Boolean bool2, String str, String str2, String str3, Boolean bool3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = urlRedirectionData.enable;
        }
        if ((i10 & 2) != 0) {
            bool2 = urlRedirectionData.allowRedirection;
        }
        if ((i10 & 4) != 0) {
            str = urlRedirectionData.baseDomain;
        }
        if ((i10 & 8) != 0) {
            str2 = urlRedirectionData.targetDomain;
        }
        if ((i10 & 16) != 0) {
            str3 = urlRedirectionData.currentUrl;
        }
        if ((i10 & 32) != 0) {
            bool3 = urlRedirectionData.isContainerOpen;
        }
        String str4 = str3;
        Boolean bool4 = bool3;
        return urlRedirectionData.copy(bool, bool2, str, str2, str4, bool4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getAllowRedirection() {
        return this.allowRedirection;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBaseDomain() {
        return this.baseDomain;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTargetDomain() {
        return this.targetDomain;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCurrentUrl() {
        return this.currentUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsContainerOpen() {
        return this.isContainerOpen;
    }

    public final UrlRedirectionData copy(Boolean enable, Boolean allowRedirection, String baseDomain, String targetDomain, String currentUrl, Boolean isContainerOpen) {
        return new UrlRedirectionData(enable, allowRedirection, baseDomain, targetDomain, currentUrl, isContainerOpen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UrlRedirectionData)) {
            return false;
        }
        UrlRedirectionData urlRedirectionData = (UrlRedirectionData) other;
        return Intrinsics.areEqual(this.enable, urlRedirectionData.enable) && Intrinsics.areEqual(this.allowRedirection, urlRedirectionData.allowRedirection) && Intrinsics.areEqual(this.baseDomain, urlRedirectionData.baseDomain) && Intrinsics.areEqual(this.targetDomain, urlRedirectionData.targetDomain) && Intrinsics.areEqual(this.currentUrl, urlRedirectionData.currentUrl) && Intrinsics.areEqual(this.isContainerOpen, urlRedirectionData.isContainerOpen);
    }

    public final Boolean getAllowRedirection() {
        return this.allowRedirection;
    }

    public final String getBaseDomain() {
        return this.baseDomain;
    }

    public final String getCurrentUrl() {
        return this.currentUrl;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final String getTargetDomain() {
        return this.targetDomain;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.allowRedirection;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.baseDomain;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.targetDomain;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.currentUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool3 = this.isContainerOpen;
        return iHashCode5 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final Boolean isContainerOpen() {
        return this.isContainerOpen;
    }

    public final void setBaseDomain(String str) {
        this.baseDomain = str;
    }

    public final void setContainerOpen(Boolean bool) {
        this.isContainerOpen = bool;
    }

    public final void setCurrentUrl(String str) {
        this.currentUrl = str;
    }

    public final void setTargetDomain(String str) {
        this.targetDomain = str;
    }

    public String toString() {
        return "UrlRedirectionData(enable=" + this.enable + ", allowRedirection=" + this.allowRedirection + ", baseDomain=" + this.baseDomain + ", targetDomain=" + this.targetDomain + ", currentUrl=" + this.currentUrl + ", isContainerOpen=" + this.isContainerOpen + ")";
    }

    public UrlRedirectionData(Boolean bool, Boolean bool2, String str, String str2, String str3, Boolean bool3) {
        this.enable = bool;
        this.allowRedirection = bool2;
        this.baseDomain = str;
        this.targetDomain = str2;
        this.currentUrl = str3;
        this.isContainerOpen = bool3;
    }

    public /* synthetic */ UrlRedirectionData(Boolean bool, Boolean bool2, String str, String str2, String str3, Boolean bool3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? Boolean.FALSE : bool2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? Boolean.FALSE : bool3);
    }
}
