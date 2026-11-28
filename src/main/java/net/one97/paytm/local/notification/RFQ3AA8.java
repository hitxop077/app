package net.one97.paytm.local.notification;

import Ac.HicDZW;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR0\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/local/notification/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "", "p0", "Lcom/google/gson/Gson;", "p1", "parseResponse", "(Ljava/lang/String;Lcom/google/gson/Gson;)Lcom/paytm/network/model/IJRPaytmDataModel;", "", "Lnet/one97/paytm/local/notification/LNd998w;", Item.CTA_URL_TYPE_MAP, "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "", "lastDownloadedTs", "J", "getLastDownloadedTs", "()J", "setLastDownloadedTs", "(J)V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("lastDownloadedTs")
    private long lastDownloadedTs;

    @SerializedName(Item.CTA_URL_TYPE_MAP)
    private Map<String, LNd998w> map = new HashMap();

    public final long getLastDownloadedTs() {
        return this.lastDownloadedTs;
    }

    public final Map<String, LNd998w> getMap() {
        return this.map;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String p10, Gson p11) throws Exception {
        try {
            TypeToken<?> parameterized = TypeToken.getParameterized(Map.class, String.class, LNd998w.class);
            if (p11 == null) {
                return this;
            }
            Object objFromJson = p11.fromJson(p10, parameterized);
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, net.one97.paytm.local.notification.InAppNotificationPayload?>");
            this.map = (Map) objFromJson;
            return this;
        } catch (Exception e10) {
            e10.getMessage();
            e10.getMessage();
            e10.getMessage();
            HicDZW.zDWsfFRp(e10);
            throw e10;
        }
    }

    public final void setLastDownloadedTs(long j10) {
        this.lastDownloadedTs = j10;
    }

    public final void setMap(Map<String, LNd998w> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.map = map;
    }
}
