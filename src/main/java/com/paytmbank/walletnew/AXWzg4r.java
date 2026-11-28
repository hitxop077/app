package com.paytmbank.walletnew;

import android.content.Context;
import com.android.volley.RetryPolicy;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AXWzg4r {
    public PBCommonNetworkCall eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ Htm2j0A njNibPNp;
        public final /* synthetic */ MVzvE vo5p9AUA;

        public MY3jR(Htm2j0A htm2j0A, MVzvE mVzvE) {
            this.njNibPNp = htm2j0A;
            this.vo5p9AUA = mVzvE;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.vo5p9AUA.onErrorResponse(i10, pBNetworkDataModel, pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            Htm2j0A htm2j0A = this.njNibPNp;
            if (htm2j0A != null) {
                htm2j0A.onResponse(pBNetworkDataModel);
            }
        }
    }

    public final GNtmR aXYSYCVY(Context context, String str, Htm2j0A htm2j0A, MVzvE errorListener, PBNetworkDataModel pBNetworkDataModel, Map map, List list) {
        Intrinsics.checkNotNullParameter(errorListener, "errorListener");
        RetryPolicy retryPolicyEszJ2B0a = new WywG0aI(str).eszJ2B0a();
        PBCommonNetworkCallBuilder verticalId = new GNtmR().eszJ2B0a(new MY3jR(htm2j0A, errorListener)).setContext(context).setUrl(str).setRequestHeaders(map).setModel(pBNetworkDataModel).setUserFacing(PBCommonNetworkCall.UserFacing.USER_FACING).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET);
        if (retryPolicyEszJ2B0a != null) {
            verticalId.setRetryPolicy(retryPolicyEszJ2B0a);
        } else {
            verticalId.setRetryCount(0);
        }
        Intrinsics.checkNotNull(verticalId, "null cannot be cast to non-null type com.paytmbank.walletnew.walletwrapper.BaseCJRCommonNetworkCallBuilder");
        return (GNtmR) verticalId;
    }

    public final void eLbhX59K(PBCommonNetworkCall pBCommonNetworkCall) {
        this.eszJ2B0a = pBCommonNetworkCall;
    }

    public final PBCommonNetworkCall eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
