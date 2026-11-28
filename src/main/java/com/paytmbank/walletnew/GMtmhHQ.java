package com.paytmbank.walletnew;

import android.content.Context;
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
public abstract class GMtmhHQ {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ HQRREN njNibPNp;
        public final /* synthetic */ SKLHgO6 vo5p9AUA;

        public MY3jR(HQRREN hqrren, SKLHgO6 sKLHgO6) {
            this.njNibPNp = hqrren;
            this.vo5p9AUA = sKLHgO6;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.vo5p9AUA.onErrorResponse(i10, pBNetworkDataModel, pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            HQRREN hqrren = this.njNibPNp;
            if (hqrren != null) {
                hqrren.onResponse(pBNetworkDataModel);
            }
        }
    }

    public final GNtmR eszJ2B0a(Context context, String str, HQRREN hqrren, SKLHgO6 errorListener, PBNetworkDataModel pBNetworkDataModel, Map map, List list) {
        Intrinsics.checkNotNullParameter(errorListener, "errorListener");
        PBCommonNetworkCallBuilder verticalId = new GNtmR().eszJ2B0a(new MY3jR(hqrren, errorListener)).setContext(context).setUrl(str).setRequestHeaders(map).setModel(pBNetworkDataModel).setUserFacing(PBCommonNetworkCall.UserFacing.USER_FACING).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET);
        Intrinsics.checkNotNull(verticalId, "null cannot be cast to non-null type com.paytmbank.walletnew.walletwrapper.BaseCJRCommonNetworkCallBuilder");
        return (GNtmR) verticalId;
    }
}
