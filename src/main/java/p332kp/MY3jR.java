package p332kp;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR implements IJRDataModel {
    private final boolean addMultiLingualSupport;
    private final String pollingConfig;
    private final String requestTag;
    private final String screenName;
    private final String txnId;
    private final String url;

    public MY3jR(String pollingConfig, String url, String txnId, boolean z10, String screenName, String requestTag) {
        Intrinsics.checkNotNullParameter(pollingConfig, "pollingConfig");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        this.pollingConfig = pollingConfig;
        this.url = url;
        this.txnId = txnId;
        this.addMultiLingualSupport = z10;
        this.screenName = screenName;
        this.requestTag = requestTag;
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, String str3, boolean z10, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mY3jR.pollingConfig;
        }
        if ((i10 & 2) != 0) {
            str2 = mY3jR.url;
        }
        if ((i10 & 4) != 0) {
            str3 = mY3jR.txnId;
        }
        if ((i10 & 8) != 0) {
            z10 = mY3jR.addMultiLingualSupport;
        }
        if ((i10 & 16) != 0) {
            str4 = mY3jR.screenName;
        }
        if ((i10 & 32) != 0) {
            str5 = mY3jR.requestTag;
        }
        String str6 = str4;
        String str7 = str5;
        return mY3jR.copy(str, str2, str3, z10, str6, str7);
    }

    public final String component1() {
        return this.pollingConfig;
    }

    public final String component2() {
        return this.url;
    }

    public final String component3() {
        return this.txnId;
    }

    public final boolean component4() {
        return this.addMultiLingualSupport;
    }

    public final String component5() {
        return this.screenName;
    }

    public final String component6() {
        return this.requestTag;
    }

    public final MY3jR copy(String pollingConfig, String url, String txnId, boolean z10, String screenName, String requestTag) {
        Intrinsics.checkNotNullParameter(pollingConfig, "pollingConfig");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        return new MY3jR(pollingConfig, url, txnId, z10, screenName, requestTag);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.pollingConfig, mY3jR.pollingConfig) && Intrinsics.areEqual(this.url, mY3jR.url) && Intrinsics.areEqual(this.txnId, mY3jR.txnId) && this.addMultiLingualSupport == mY3jR.addMultiLingualSupport && Intrinsics.areEqual(this.screenName, mY3jR.screenName) && Intrinsics.areEqual(this.requestTag, mY3jR.requestTag);
    }

    public final boolean getAddMultiLingualSupport() {
        return this.addMultiLingualSupport;
    }

    public final String getPollingConfig() {
        return this.pollingConfig;
    }

    public final String getRequestTag() {
        return this.requestTag;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((((this.pollingConfig.hashCode() * 31) + this.url.hashCode()) * 31) + this.txnId.hashCode()) * 31) + Boolean.hashCode(this.addMultiLingualSupport)) * 31) + this.screenName.hashCode()) * 31) + this.requestTag.hashCode();
    }

    public String toString() {
        return "TxnCheckStatusApiData(pollingConfig=" + this.pollingConfig + ", url=" + this.url + ", txnId=" + this.txnId + ", addMultiLingualSupport=" + this.addMultiLingualSupport + ", screenName=" + this.screenName + ", requestTag=" + this.requestTag + ")";
    }

    public /* synthetic */ MY3jR(String str, String str2, String str3, boolean z10, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? false : z10, str4, str5);
    }
}
