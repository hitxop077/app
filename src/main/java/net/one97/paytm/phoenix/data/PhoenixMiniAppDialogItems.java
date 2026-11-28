package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixMiniAppDialogItems;", "Ljava/io/Serializable;", "shortlable", "", "longLable", "deeplink", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "appName", "path", "qParam", "clientId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getShortlable", "()Ljava/lang/String;", "getLongLable", "getDeeplink", "getIcon", "getAppName", "getPath", "getQParam", "getClientId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhoenixMiniAppDialogItems implements Serializable {
    public static final int $stable = 0;
    private final String appName;
    private final String clientId;
    private final String deeplink;
    private final String icon;
    private final String longLable;
    private final String path;
    private final String qParam;
    private final String shortlable;

    public PhoenixMiniAppDialogItems(String str, String str2, String str3, String str4, String appName, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.shortlable = str;
        this.longLable = str2;
        this.deeplink = str3;
        this.icon = str4;
        this.appName = appName;
        this.path = str5;
        this.qParam = str6;
        this.clientId = str7;
    }

    public static /* synthetic */ PhoenixMiniAppDialogItems copy$default(PhoenixMiniAppDialogItems phoenixMiniAppDialogItems, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = phoenixMiniAppDialogItems.shortlable;
        }
        if ((i10 & 2) != 0) {
            str2 = phoenixMiniAppDialogItems.longLable;
        }
        if ((i10 & 4) != 0) {
            str3 = phoenixMiniAppDialogItems.deeplink;
        }
        if ((i10 & 8) != 0) {
            str4 = phoenixMiniAppDialogItems.icon;
        }
        if ((i10 & 16) != 0) {
            str5 = phoenixMiniAppDialogItems.appName;
        }
        if ((i10 & 32) != 0) {
            str6 = phoenixMiniAppDialogItems.path;
        }
        if ((i10 & 64) != 0) {
            str7 = phoenixMiniAppDialogItems.qParam;
        }
        if ((i10 & 128) != 0) {
            str8 = phoenixMiniAppDialogItems.clientId;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return phoenixMiniAppDialogItems.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getShortlable() {
        return this.shortlable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLongLable() {
        return this.longLable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getQParam() {
        return this.qParam;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    public final PhoenixMiniAppDialogItems copy(String shortlable, String longLable, String deeplink, String icon, String appName, String path, String qParam, String clientId) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        return new PhoenixMiniAppDialogItems(shortlable, longLable, deeplink, icon, appName, path, qParam, clientId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoenixMiniAppDialogItems)) {
            return false;
        }
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems = (PhoenixMiniAppDialogItems) other;
        return Intrinsics.areEqual(this.shortlable, phoenixMiniAppDialogItems.shortlable) && Intrinsics.areEqual(this.longLable, phoenixMiniAppDialogItems.longLable) && Intrinsics.areEqual(this.deeplink, phoenixMiniAppDialogItems.deeplink) && Intrinsics.areEqual(this.icon, phoenixMiniAppDialogItems.icon) && Intrinsics.areEqual(this.appName, phoenixMiniAppDialogItems.appName) && Intrinsics.areEqual(this.path, phoenixMiniAppDialogItems.path) && Intrinsics.areEqual(this.qParam, phoenixMiniAppDialogItems.qParam) && Intrinsics.areEqual(this.clientId, phoenixMiniAppDialogItems.clientId);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getLongLable() {
        return this.longLable;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getQParam() {
        return this.qParam;
    }

    public final String getShortlable() {
        return this.shortlable;
    }

    public int hashCode() {
        String str = this.shortlable;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.longLable;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deeplink;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.icon;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.appName.hashCode()) * 31;
        String str5 = this.path;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.qParam;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.clientId;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "PhoenixMiniAppDialogItems(shortlable=" + this.shortlable + ", longLable=" + this.longLable + ", deeplink=" + this.deeplink + ", icon=" + this.icon + ", appName=" + this.appName + ", path=" + this.path + ", qParam=" + this.qParam + ", clientId=" + this.clientId + ")";
    }
}
