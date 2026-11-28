package net.one97.paytm.dynamic.module.mall.communicator.h5;

import Fi.RFQ3AA8;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.dynamic.module.mall.communicator.util.H5SDKUtil;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5FireGAEventPlugin extends AAnYcst {
    private static final String KEY_DATA = "data";
    public static final String KEY_GA_DATA = "gaData";

    public H5FireGAEventPlugin() {
        super(CJRConstants.KEY_ACTION_FIRE_GA_EVENTS);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        Map<String, Object> h5Object;
        byte b10;
        if (h5Event != null) {
            try {
                JSONObject params = h5Event.getParams();
                if (params != null && (h5Object = H5SDKUtil.getH5Object(params, "data")) != null) {
                    String strValueOf = String.valueOf(params.opt("action"));
                    int iHashCode = strValueOf.hashCode();
                    if (iHashCode != -385519706) {
                        if (iHashCode == 368948223 && strValueOf.equals("SEND_EVENT_WITH_MAP")) {
                            b10 = 1;
                        } else {
                            b10 = -1;
                        }
                    } else if (strValueOf.equals("SEND_MAP_ONLY")) {
                        b10 = 0;
                    } else {
                        b10 = -1;
                    }
                    if (b10 == 0) {
                        try {
                            WXOAuthModule.sendCustomEventMap((HashMap) h5Object);
                        } catch (Exception e10) {
                            e10.getMessage();
                        }
                    } else if (b10 == 1) {
                        try {
                            WXOAuthModule.sendCustomEventWithMap(String.valueOf(h5Object.get(SFMiYa.KEY_EVENT_NAME)), h5Object);
                        } catch (Exception e11) {
                            e11.getMessage();
                        }
                    }
                }
            } catch (Exception e12) {
                e12.getMessage();
            }
        }
        MallSendGTMTag.sendPluginCustomPulse("H5FireGAEventPlugin", (h5Event == null || h5Event.getParams() == null || !h5Event.getParams().has("action")) ? "" : h5Event.getParams().optString("action"));
        return super.handleEvent(h5Event, rfq3aa8);
    }
}
