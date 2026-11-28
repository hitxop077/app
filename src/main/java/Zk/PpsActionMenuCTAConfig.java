package Zk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: renamed from: Zk.Lx1jI, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ<\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\n¨\u0006\u001e"}, d2 = {"LZk/Lx1jI;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "type", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "stringKey", "deeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LZk/Lx1jI;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "getIcon", "getStringKey", "getDeeplink", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PpsActionMenuCTAConfig implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("deeplink")
    private final String deeplink;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private final String icon;

    @SerializedName("stringKey")
    private final String stringKey;

    @SerializedName("type")
    private final String type;

    public PpsActionMenuCTAConfig(String type, String str, String stringKey, String str2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stringKey, "stringKey");
        this.type = type;
        this.icon = str;
        this.stringKey = stringKey;
        this.deeplink = str2;
    }

    public static /* synthetic */ PpsActionMenuCTAConfig copy$default(PpsActionMenuCTAConfig ppsActionMenuCTAConfig, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ppsActionMenuCTAConfig.type;
        }
        if ((i10 & 2) != 0) {
            str2 = ppsActionMenuCTAConfig.icon;
        }
        if ((i10 & 4) != 0) {
            str3 = ppsActionMenuCTAConfig.stringKey;
        }
        if ((i10 & 8) != 0) {
            str4 = ppsActionMenuCTAConfig.deeplink;
        }
        return ppsActionMenuCTAConfig.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStringKey() {
        return this.stringKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    public final PpsActionMenuCTAConfig copy(String type, String icon, String stringKey, String deeplink) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stringKey, "stringKey");
        return new PpsActionMenuCTAConfig(type, icon, stringKey, deeplink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PpsActionMenuCTAConfig)) {
            return false;
        }
        PpsActionMenuCTAConfig ppsActionMenuCTAConfig = (PpsActionMenuCTAConfig) other;
        return Intrinsics.areEqual(this.type, ppsActionMenuCTAConfig.type) && Intrinsics.areEqual(this.icon, ppsActionMenuCTAConfig.icon) && Intrinsics.areEqual(this.stringKey, ppsActionMenuCTAConfig.stringKey) && Intrinsics.areEqual(this.deeplink, ppsActionMenuCTAConfig.deeplink);
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getStringKey() {
        return this.stringKey;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.icon;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.stringKey.hashCode()) * 31;
        String str2 = this.deeplink;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PpsActionMenuCTAConfig(type=" + this.type + ", icon=" + this.icon + ", stringKey=" + this.stringKey + ", deeplink=" + this.deeplink + ")";
    }
}
