package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.CJRPGToken;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ZTkvew3 extends net.one97.paytm.phoenix.core.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ H5Event vo5p9AUA;

        public MY3jR(H5Event h5Event) {
            this.vo5p9AUA = h5Event;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError error) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(error, "error");
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ZTkvew3.this, this.vo5p9AUA, "", false, 4, null);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (!(response instanceof CJRPGTokenList)) {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ZTkvew3.this, this.vo5p9AUA, "", false, 4, null);
                return;
            }
            Iterator<CJRPGToken> it2 = ((CJRPGTokenList) response).getPGTokenList().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                CJRPGToken next = it2.next();
                if (Intrinsics.areEqual(next.getScope(), "wallet")) {
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ZTkvew3.this, this.vo5p9AUA, next.getAccess_token(), false, 4, null);
                }
            }
        }
    }

    public ZTkvew3() {
        super("paytmFetchSignature", "paytmFetchWalletToken");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Activity activity;
        Object obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidEvent(event, bridgeContext) && (activity = event.getActivity()) != null) {
            String bridgeName = event.getBridgeName();
            if (!Intrinsics.areEqual(bridgeName, "paytmFetchSignature")) {
                if (!Intrinsics.areEqual(bridgeName, "paytmFetchWalletToken")) {
                    return true;
                }
                net.one97.paytm.utils.O0DWnU.zPJpxWz(activity, new MY3jR(event), CJRCommonNetworkCall.VerticalId.GOLD);
                return true;
            }
            JSONObject params = event.getParams();
            Object obj2 = null;
            if (params != null && (obj = params.get("url")) != null && (obj instanceof String)) {
                obj2 = obj;
            }
            Object obj3 = obj2;
            if (!PaytmPhoenixCommonUtil.Companion.osx7Pl0E(PaytmPhoenixCommonUtil.eszJ2B0a, event, getArchServiceProviderImpl(), activity, null, false, 24, null)) {
                String str = (String) obj3;
                if (yxejkub(event, str, bridgeContext)) {
                    String strJAMNa31d = p497q7.Lx1jI.jAMNa31d(str, "POST");
                    if (strJAMNa31d == null) {
                        strJAMNa31d = "";
                    }
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, strJAMNa31d, false, 4, null);
                    return true;
                }
            }
        }
        return true;
    }

    public final boolean yxejkub(H5Event h5Event, String str, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        if (str != null && str.length() != 0) {
            return true;
        }
        PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, h5Event, Fi.AAnYcst.NOT_FOUND, "Key not found", rfq3aa8, null, null, 48, null);
        return false;
    }
}
