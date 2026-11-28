package net.one97.paytm.eventflux.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JL\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011¨\u0006#"}, d2 = {"Lnet/one97/paytm/eventflux/model/PhoenixContainerEventModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "", "aid", "landingUrl", "loadedUrl", "failingUrl", "", "errorCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lnet/one97/paytm/eventflux/model/PhoenixContainerEventModel;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAid", "getLandingUrl", "getLoadedUrl", "getFailingUrl", "Ljava/lang/Integer;", "getErrorCode", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PhoenixContainerEventModel extends GU39Hcg {

    @SerializedName("aid")
    private final String aid;

    @SerializedName("errorCode")
    private final Integer errorCode;

    @SerializedName("failingUrl")
    private final String failingUrl;

    @SerializedName("landingUrl")
    private final String landingUrl;

    @SerializedName("loadedUrl")
    private final String loadedUrl;

    public PhoenixContainerEventModel() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ PhoenixContainerEventModel copy$default(PhoenixContainerEventModel phoenixContainerEventModel, String str, String str2, String str3, String str4, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = phoenixContainerEventModel.aid;
        }
        if ((i10 & 2) != 0) {
            str2 = phoenixContainerEventModel.landingUrl;
        }
        if ((i10 & 4) != 0) {
            str3 = phoenixContainerEventModel.loadedUrl;
        }
        if ((i10 & 8) != 0) {
            str4 = phoenixContainerEventModel.failingUrl;
        }
        if ((i10 & 16) != 0) {
            num = phoenixContainerEventModel.errorCode;
        }
        Integer num2 = num;
        String str5 = str3;
        return phoenixContainerEventModel.copy(str, str2, str5, str4, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAid() {
        return this.aid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLandingUrl() {
        return this.landingUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoadedUrl() {
        return this.loadedUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFailingUrl() {
        return this.failingUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final PhoenixContainerEventModel copy(String aid, String landingUrl, String loadedUrl, String failingUrl, Integer errorCode) {
        return new PhoenixContainerEventModel(aid, landingUrl, loadedUrl, failingUrl, errorCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoenixContainerEventModel)) {
            return false;
        }
        PhoenixContainerEventModel phoenixContainerEventModel = (PhoenixContainerEventModel) other;
        return Intrinsics.areEqual(this.aid, phoenixContainerEventModel.aid) && Intrinsics.areEqual(this.landingUrl, phoenixContainerEventModel.landingUrl) && Intrinsics.areEqual(this.loadedUrl, phoenixContainerEventModel.loadedUrl) && Intrinsics.areEqual(this.failingUrl, phoenixContainerEventModel.failingUrl) && Intrinsics.areEqual(this.errorCode, phoenixContainerEventModel.errorCode);
    }

    public final String getAid() {
        return this.aid;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getFailingUrl() {
        return this.failingUrl;
    }

    public final String getLandingUrl() {
        return this.landingUrl;
    }

    public final String getLoadedUrl() {
        return this.loadedUrl;
    }

    public int hashCode() {
        String str = this.aid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.landingUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.loadedUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.failingUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.errorCode;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "PhoenixContainerEventModel(aid=" + this.aid + ", landingUrl=" + this.landingUrl + ", loadedUrl=" + this.loadedUrl + ", failingUrl=" + this.failingUrl + ", errorCode=" + this.errorCode + ")";
    }

    public /* synthetic */ PhoenixContainerEventModel(String str, String str2, String str3, String str4, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : num);
    }

    public PhoenixContainerEventModel(String str, String str2, String str3, String str4, Integer num) {
        this.aid = str;
        this.landingUrl = str2;
        this.loadedUrl = str3;
        this.failingUrl = str4;
        this.errorCode = num;
    }
}
