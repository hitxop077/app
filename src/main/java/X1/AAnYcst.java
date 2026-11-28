package X1;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements PaytmCommonApiListener {
    public final String gmzPK;
    public final CJRCommonNetworkCallBuilder njNibPNp;
    public final String vo5p9AUA;
    public final Map xINpNt2d;
    public final CJRCommonNetworkCall zYD7SXW6;

    public AAnYcst(CJRCommonNetworkCallBuilder networkCallBuilder, String adId, String url, Map map) {
        Intrinsics.checkNotNullParameter(networkCallBuilder, "networkCallBuilder");
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(map, "map");
        this.njNibPNp = networkCallBuilder;
        this.vo5p9AUA = adId;
        this.gmzPK = url;
        this.xINpNt2d = map;
        networkCallBuilder.setPaytmCommonApiListener(this);
        this.zYD7SXW6 = networkCallBuilder.build();
    }

    public final void eszJ2B0a() {
        this.zYD7SXW6.performNetworkRequestWithId();
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        Objects.toString(networkCustomError);
        if (this.xINpNt2d.isEmpty()) {
            return;
        }
        this.xINpNt2d.put("event_label_2", Integer.valueOf(i10));
        Z1.MY3jR.eszJ2B0a.eszJ2B0a(this.xINpNt2d);
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        NetworkResponse networkResponse;
        if (this.xINpNt2d.isEmpty()) {
            return;
        }
        this.xINpNt2d.put("event_label_2", Integer.valueOf((iJRPaytmDataModel == null || (networkResponse = iJRPaytmDataModel.getNetworkResponse()) == null) ? -1 : networkResponse.statusCode));
        Z1.MY3jR.eszJ2B0a.eszJ2B0a(this.xINpNt2d);
    }
}
