package net.one97.paytm.dynamic.module.mall.communicator.h5;

import Fi.RFQ3AA8;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.dynamic.module.mall.communicator.util.H5SDKUtil;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5KibanaEventPlugin extends AAnYcst {
    private static final String KEY_API_SUCCESS = "isAPISuccess";
    private static final String KEY_DATA = "extraData";

    public H5KibanaEventPlugin() {
        super(CJRConstants.KEY_ACTION_FIRE_KIBANA_EVENTS);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        if (h5Event != null) {
            try {
                JSONObject params = h5Event.getParams();
                if (params != null) {
                    JSONObject jsonObject = H5SDKUtil.getJsonObject(params, "extraData");
                    boolean z10 = Boolean.parseBoolean(H5SDKUtil.getString(params, KEY_API_SUCCESS));
                    if (jsonObject != null) {
                        JarvisHelper.sendErrorAnalyticsLogs(jsonObject.toString(), z10);
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        MallSendGTMTag.sendPluginCustomPulse("H5KibanaEventPlugin", (h5Event == null || h5Event.getParams() == null || !h5Event.getParams().has("action")) ? "" : h5Event.getParams().optString("action"));
        return super.handleEvent(h5Event, rfq3aa8);
    }
}
