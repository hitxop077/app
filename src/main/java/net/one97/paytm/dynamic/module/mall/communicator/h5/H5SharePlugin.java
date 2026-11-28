package net.one97.paytm.dynamic.module.mall.communicator.h5;

import Fi.RFQ3AA8;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.Toast;
import java.util.HashMap;
import java.util.Iterator;
import net.one97.paytm.R;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5SharePlugin extends AAnYcst {
    private static final String ACTION_PRODUCT_SHARE_EVENTS = "mpProductShareEvents";
    private static final String SHARE_THROUGH_WHATSAPP = "mpShareThroughWhatsApp";

    public H5SharePlugin(String... strArr) {
        super(ACTION_PRODUCT_SHARE_EVENTS, SHARE_THROUGH_WHATSAPP);
    }

    public static HashMap<String, Object> getData(JSONObject jSONObject) {
        HashMap<String, Object> map = new HashMap<>();
        if (jSONObject != null && jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
        }
        return map;
    }

    private void shareOnWhatsApp(H5Event h5Event) {
        Activity activity;
        if (h5Event == null || h5Event.getParams() == null || (activity = h5Event.getActivity()) == null) {
            return;
        }
        JSONObject params = h5Event.getParams();
        String.valueOf(params.opt("title"));
        String strValueOf = String.valueOf(params.opt("text"));
        String strValueOf2 = String.valueOf(params.opt("url"));
        if (!TextUtils.isEmpty(strValueOf2) && !strValueOf2.equalsIgnoreCase(SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
            WXOAuthModule.handleNativeShare(h5Event.getActivity(), getData(h5Event.getParams()), "com.whatsapp");
        } else {
            if (TextUtils.isEmpty(strValueOf)) {
                return;
            }
            shareProductItemOnWhatsApp(activity, strValueOf);
        }
    }

    private void shareProduct(H5Event h5Event) {
        Activity activity;
        if (h5Event == null || h5Event.getParams() == null || (activity = h5Event.getActivity()) == null) {
            return;
        }
        JSONObject params = h5Event.getParams();
        String strValueOf = String.valueOf(params.opt("title"));
        String strValueOf2 = String.valueOf(params.opt("text"));
        if (TextUtils.isEmpty(strValueOf) || TextUtils.isEmpty(strValueOf2)) {
            return;
        }
        shareProductItem(activity, strValueOf, strValueOf2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        byte b10;
        try {
            String strValueOf = String.valueOf(h5Event.getParams().opt("action"));
            int iHashCode = strValueOf.hashCode();
            if (iHashCode != -1450693701) {
                if (iHashCode == 513605740 && strValueOf.equals(ACTION_PRODUCT_SHARE_EVENTS)) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (strValueOf.equals(SHARE_THROUGH_WHATSAPP)) {
                b10 = 1;
            } else {
                b10 = -1;
            }
            if (b10 == 0 || b10 != 1) {
                shareProduct(h5Event);
            } else if (h5Event.getParams() != null) {
                shareOnWhatsApp(h5Event);
            }
            MallSendGTMTag.sendPluginCustomPulse("H5MyStorePlugin", strValueOf);
        } catch (Exception e10) {
            e10.getMessage();
        }
        return super.handleEvent(h5Event, rfq3aa8);
    }

    public void shareProductItem(Activity activity, String str, String str2) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str2);
        intent.putExtra("android.intent.extra.SUBJECT", str);
        intent.setType("text/plain");
        activity.startActivity(Intent.createChooser(intent, activity.getString(R.string.share_using)));
    }

    public void shareProductItemOnWhatsApp(Activity activity, String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.setPackage("com.whatsapp");
        intent.putExtra("android.intent.extra.TEXT", str);
        try {
            activity.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(activity, "Whatsapp have not been installed.", 0).show();
        }
    }
}
