package net.one97.paytm.phoenix.data;

import android.os.Bundle;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/phoenix/data/NewPhoenixContainerData;", "", "aid", "", "url", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;)V", "getAid", "()Ljava/lang/String;", "getUrl", "getBundle", "()Landroid/os/Bundle;", "getSource", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NewPhoenixContainerData {
    public static final int $stable = 8;
    private final String aid;
    private final Bundle bundle;
    private final String source;
    private final String url;

    public NewPhoenixContainerData(String aid, String url, Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.aid = aid;
        this.url = url;
        this.bundle = bundle;
        this.source = str;
    }

    public static /* synthetic */ NewPhoenixContainerData copy$default(NewPhoenixContainerData newPhoenixContainerData, String str, String str2, Bundle bundle, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = newPhoenixContainerData.aid;
        }
        if ((i10 & 2) != 0) {
            str2 = newPhoenixContainerData.url;
        }
        if ((i10 & 4) != 0) {
            bundle = newPhoenixContainerData.bundle;
        }
        if ((i10 & 8) != 0) {
            str3 = newPhoenixContainerData.source;
        }
        return newPhoenixContainerData.copy(str, str2, bundle, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAid() {
        return this.aid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Bundle getBundle() {
        return this.bundle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final NewPhoenixContainerData copy(String aid, String url, Bundle bundle, String source) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return new NewPhoenixContainerData(aid, url, bundle, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewPhoenixContainerData)) {
            return false;
        }
        NewPhoenixContainerData newPhoenixContainerData = (NewPhoenixContainerData) other;
        return Intrinsics.areEqual(this.aid, newPhoenixContainerData.aid) && Intrinsics.areEqual(this.url, newPhoenixContainerData.url) && Intrinsics.areEqual(this.bundle, newPhoenixContainerData.bundle) && Intrinsics.areEqual(this.source, newPhoenixContainerData.source);
    }

    public final String getAid() {
        return this.aid;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((this.aid.hashCode() * 31) + this.url.hashCode()) * 31) + this.bundle.hashCode()) * 31;
        String str = this.source;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "NewPhoenixContainerData(aid=" + this.aid + ", url=" + this.url + ", bundle=" + this.bundle + ", source=" + this.source + ")";
    }
}
