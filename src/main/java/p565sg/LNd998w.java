package p565sg;

import android.content.Context;
import com.paytm.sprint.sdk.SprintModel;
import com.paytm.sprint.sdk.SprintModelParcelable;
import com.paytm.sprint.sdk.SprintScreenHostApi;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final void aXYSYCVY(SprintScreenHostApi api, SprintModelParcelable parcel, Context appContext, int i10) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SprintModel sprintModel = parcel.toSprintModel();
        Map<String, ? extends Object> mapMapOf = MapsKt.mapOf(TuplesKt.to(Item.KEY_TAG, eszJ2B0a(appContext)), TuplesKt.to("epoch", Integer.valueOf(i10)), TuplesKt.to("revision", Long.valueOf(System.nanoTime())));
        api.tryReloadDataOnly(sprintModel);
        api.mergeHostNamespaceData("oauthLocaleRebind", mapMapOf);
    }

    public final String eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strELbhX59K = BgOcqi.eLbhX59K(context.getApplicationContext());
        return strELbhX59K == null ? "" : strELbhX59K;
    }
}
