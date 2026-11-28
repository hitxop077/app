package net.one97.paytm.dynamic.module.mall.communicator.h5;

import Fi.RFQ3AA8;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5MyStorePlugin extends AAnYcst {
    public H5MyStorePlugin(String... strArr) {
        super(CJRConstants.KEY_ACTION_MYSTORE, CJRConstants.KEY_ACTION_H5_MYSTORE_SHARE, CJRConstants.KEY_ACTION_IS_APP_PRESENT);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        String strOptString;
        if (h5Event != null) {
            try {
                if (h5Event.getParams() == null || !h5Event.getParams().has("action")) {
                    strOptString = "";
                } else {
                    strOptString = h5Event.getParams().optString("action");
                }
                MallSendGTMTag.sendPluginCustomPulse("H5MyStorePlugin", strOptString);
            } catch (Exception e10) {
                e10.getMessage();
            }
        } else {
            strOptString = "";
            MallSendGTMTag.sendPluginCustomPulse("H5MyStorePlugin", strOptString);
        }
        return super.handleEvent(h5Event, rfq3aa8);
    }
}
