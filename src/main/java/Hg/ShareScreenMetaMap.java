package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: renamed from: Hg.PGzD6265, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\t\u001a\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R0\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0006¨\u0006\u0018"}, d2 = {"LHg/PGzD6265;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "<init>", "(Ljava/util/Map;)V", "component1", "()Ljava/util/Map;", "copy", "(Ljava/util/Map;)LHg/PGzD6265;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getIcon", "setIcon", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShareScreenMetaMap extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private Map<String, String> icon;

    public ShareScreenMetaMap() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShareScreenMetaMap copy$default(ShareScreenMetaMap shareScreenMetaMap, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = shareScreenMetaMap.icon;
        }
        return shareScreenMetaMap.copy(map);
    }

    public final Map<String, String> component1() {
        return this.icon;
    }

    public final ShareScreenMetaMap copy(Map<String, String> icon) {
        return new ShareScreenMetaMap(icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ShareScreenMetaMap) && Intrinsics.areEqual(this.icon, ((ShareScreenMetaMap) other).icon);
    }

    public final Map<String, String> getIcon() {
        return this.icon;
    }

    public int hashCode() {
        Map<String, String> map = this.icon;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final void setIcon(Map<String, String> map) {
        this.icon = map;
    }

    public String toString() {
        return "ShareScreenMetaMap(icon=" + this.icon + ")";
    }

    public /* synthetic */ ShareScreenMetaMap(Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : map);
    }

    public ShareScreenMetaMap(Map<String, String> map) {
        this.icon = map;
    }
}
