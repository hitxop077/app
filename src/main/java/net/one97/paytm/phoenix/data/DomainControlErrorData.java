package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000b¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/phoenix/data/DomainControlErrorData;", "", "url", "", "isPushWindow", "", "isUrlScheme", "<init>", "(Ljava/lang/String;ZZ)V", "getUrl", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DomainControlErrorData {
    public static final int $stable = 0;
    private final boolean isPushWindow;
    private final boolean isUrlScheme;
    private final String url;

    public DomainControlErrorData(String str, boolean z10, boolean z11) {
        this.url = str;
        this.isPushWindow = z10;
        this.isUrlScheme = z11;
    }

    public static /* synthetic */ DomainControlErrorData copy$default(DomainControlErrorData domainControlErrorData, String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = domainControlErrorData.url;
        }
        if ((i10 & 2) != 0) {
            z10 = domainControlErrorData.isPushWindow;
        }
        if ((i10 & 4) != 0) {
            z11 = domainControlErrorData.isUrlScheme;
        }
        return domainControlErrorData.copy(str, z10, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPushWindow() {
        return this.isPushWindow;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsUrlScheme() {
        return this.isUrlScheme;
    }

    public final DomainControlErrorData copy(String url, boolean isPushWindow, boolean isUrlScheme) {
        return new DomainControlErrorData(url, isPushWindow, isUrlScheme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainControlErrorData)) {
            return false;
        }
        DomainControlErrorData domainControlErrorData = (DomainControlErrorData) other;
        return Intrinsics.areEqual(this.url, domainControlErrorData.url) && this.isPushWindow == domainControlErrorData.isPushWindow && this.isUrlScheme == domainControlErrorData.isUrlScheme;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        return ((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isPushWindow)) * 31) + Boolean.hashCode(this.isUrlScheme);
    }

    public final boolean isPushWindow() {
        return this.isPushWindow;
    }

    public final boolean isUrlScheme() {
        return this.isUrlScheme;
    }

    public String toString() {
        return "DomainControlErrorData(url=" + this.url + ", isPushWindow=" + this.isPushWindow + ", isUrlScheme=" + this.isUrlScheme + ")";
    }

    public /* synthetic */ DomainControlErrorData(String str, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11);
    }
}
