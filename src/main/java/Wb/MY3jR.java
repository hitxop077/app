package Wb;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final CJRCommonNetworkCallBuilder eszJ2B0a(Context context, String url, PaytmCommonApiListener listener, IJRPaytmDataModel model, Map headers) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(headers, "headers");
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
        cJRCommonNetworkCallBuilder.setContext(context);
        cJRCommonNetworkCallBuilder.setUrl(url);
        cJRCommonNetworkCallBuilder.setRequestHeaders(headers);
        cJRCommonNetworkCallBuilder.setModel(model);
        cJRCommonNetworkCallBuilder.setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING);
        cJRCommonNetworkCallBuilder.setPaytmCommonApiListener(listener);
        cJRCommonNetworkCallBuilder.setScreenName("AppManager");
        CJRCommonNetworkCallBuilder verticalId = cJRCommonNetworkCallBuilder.setVerticalId(CJRCommonNetworkCall.VerticalId.APP_MANAGER);
        Intrinsics.checkNotNullExpressionValue(verticalId, "with(...)");
        return verticalId;
    }
}
