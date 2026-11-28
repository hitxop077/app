package net.one97.paytm.dynamic.module.mall.communicator.h5;

import Fi.RFQ3AA8;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.util.ActivityNavigator;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5DeeplinkPlugin extends AAnYcst {
    private static final String KEY_DEEPLINK = "deeplink";
    private static String TAG = "H5DeeplinkPlugin";

    public H5DeeplinkPlugin() {
        super(CJRConstants.KEY_ACTION_OPEN_DEEPLINK, "DEBUG_MODE_CLICKED");
    }

    private void handleDeeplink(H5Event h5Event) {
        try {
            ActivityNavigator.getInstance().checkDeepLinking(h5Event.getActivity(), h5Event.getParams().getString("deeplink"));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:14:0x002d A[Catch: Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:4:0x0004, B:6:0x000a, B:8:0x0014, B:16:0x0032, B:18:0x0038, B:20:0x0042, B:22:0x004d, B:14:0x002d), top: B:27:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        String strOptString;
        if (h5Event != null) {
            try {
                if (h5Event.getParams() == null || h5Event.getParams().opt("action") == null || !h5Event.getParams().opt("action").toString().equalsIgnoreCase("DEBUG_MODE_CLICKED")) {
                    if (h5Event != null) {
                        handleDeeplink(h5Event);
                    }
                }
                if (h5Event == null && h5Event.getParams() != null && h5Event.getParams().has("action")) {
                    strOptString = h5Event.getParams().optString("action");
                } else {
                    strOptString = "";
                }
                MallSendGTMTag.sendPluginCustomPulse(TAG, strOptString);
            } catch (Exception e10) {
                e10.getMessage();
            }
        } else {
            if (h5Event != null) {
                handleDeeplink(h5Event);
            }
            if (h5Event == null) {
                strOptString = "";
            } else {
                strOptString = "";
            }
            MallSendGTMTag.sendPluginCustomPulse(TAG, strOptString);
        }
        return super.handleEvent(h5Event, rfq3aa8);
    }
}
