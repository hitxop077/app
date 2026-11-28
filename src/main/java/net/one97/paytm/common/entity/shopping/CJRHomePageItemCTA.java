package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/common/entity/shopping/CJRHomePageItemCTA;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "label", "", "url", "aligned", "url_type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getUrl", "getAligned", "getUrl_type", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRHomePageItemCTA implements IJRDataModel {

    @SerializedName("aligned")
    private final String aligned;

    @SerializedName("label")
    private final String label;

    @SerializedName("url")
    private final String url;

    @SerializedName("url_type")
    private final String url_type;

    public CJRHomePageItemCTA(String label, String url, String aligned, String url_type) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(aligned, "aligned");
        Intrinsics.checkNotNullParameter(url_type, "url_type");
        this.label = label;
        this.url = url;
        this.aligned = aligned;
        this.url_type = url_type;
    }

    public static /* synthetic */ CJRHomePageItemCTA copy$default(CJRHomePageItemCTA cJRHomePageItemCTA, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRHomePageItemCTA.label;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRHomePageItemCTA.url;
        }
        if ((i10 & 4) != 0) {
            str3 = cJRHomePageItemCTA.aligned;
        }
        if ((i10 & 8) != 0) {
            str4 = cJRHomePageItemCTA.url_type;
        }
        return cJRHomePageItemCTA.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAligned() {
        return this.aligned;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl_type() {
        return this.url_type;
    }

    public final CJRHomePageItemCTA copy(String label, String url, String aligned, String url_type) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(aligned, "aligned");
        Intrinsics.checkNotNullParameter(url_type, "url_type");
        return new CJRHomePageItemCTA(label, url, aligned, url_type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRHomePageItemCTA)) {
            return false;
        }
        CJRHomePageItemCTA cJRHomePageItemCTA = (CJRHomePageItemCTA) other;
        return Intrinsics.areEqual(this.label, cJRHomePageItemCTA.label) && Intrinsics.areEqual(this.url, cJRHomePageItemCTA.url) && Intrinsics.areEqual(this.aligned, cJRHomePageItemCTA.aligned) && Intrinsics.areEqual(this.url_type, cJRHomePageItemCTA.url_type);
    }

    public final String getAligned() {
        return this.aligned;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrl_type() {
        return this.url_type;
    }

    public int hashCode() {
        return (((((this.label.hashCode() * 31) + this.url.hashCode()) * 31) + this.aligned.hashCode()) * 31) + this.url_type.hashCode();
    }

    public String toString() {
        return "CJRHomePageItemCTA(label=" + this.label + ", url=" + this.url + ", aligned=" + this.aligned + ", url_type=" + this.url_type + ")";
    }
}
