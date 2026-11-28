package net.one97.paytm.dynamic.module.mall.communicator.h5;

import Fi.RFQ3AA8;
import android.os.Bundle;
import android.text.TextUtils;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5ScanActivityPlugin extends AAnYcst {
    private static final String SCAN_ACTION = "scanAction";
    private static final String SCAN_DATA = "scanData";
    public static RFQ3AA8 mBridgeContext;
    private static H5Event mH5Event;

    public H5ScanActivityPlugin(String... strArr) {
        super(SCAN_ACTION);
    }

    public static void sendScanResult(int i10, int i11, Bundle bundle) {
        if (bundle != null && i10 == 201 && i11 == -1) {
            String string = bundle.getString("BarCodeResult");
            if (mBridgeContext == null || TextUtils.isEmpty(string)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(SCAN_DATA, string);
            } catch (JSONException e10) {
                e10.getMessage();
            }
            mBridgeContext.zDWsfFRp(mH5Event, jSONObject);
            mBridgeContext = null;
        }
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        try {
            mBridgeContext = rfq3aa8;
            mH5Event = h5Event;
            if (h5Event == null || h5Event.getActivity() == null) {
                return false;
            }
            WXOAuthModule.handleScanClick(h5Event.getActivity(), true, 201);
            MallSendGTMTag.sendPluginCustomPulse("H5ScanActivityPlugin", (h5Event.getParams() == null || !h5Event.getParams().has("action")) ? "" : h5Event.getParams().optString("action"));
        } catch (Exception e10) {
            e10.getMessage();
        }
        return super.handleEvent(h5Event, rfq3aa8);
    }
}
