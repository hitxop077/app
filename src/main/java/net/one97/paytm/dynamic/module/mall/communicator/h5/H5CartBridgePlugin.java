package net.one97.paytm.dynamic.module.mall.communicator.h5;

import Fi.RFQ3AA8;
import android.app.Activity;
import com.google.gson.Gson;
import java.util.HashMap;
import net.one97.paytm.R;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAppUtility;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.dynamic.module.mall.communicator.util.CheckoutHelper;
import net.one97.paytm.dynamic.module.mall.communicator.util.H5SDKUtil;
import net.one97.paytm.dynamic.module.mall.communicator.util.NativeCallback;
import net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5CartBridgePlugin extends AAnYcst {
    private final String EVENT_PROGRESS_DIALOG;

    public H5CartBridgePlugin() {
        super(CJRConstants.KEY_ACTION_CART_ACTION, "OPEN_PAYMENT", CJRConstants.KEY_ACTION_OPEN_PROMO_SELECT, CJRConstants.KEY_ACTION_MANUAL_PROMO_APPLY, CJRConstants.KEY_ACTION_IS_NATIVE_INTENT_PRESENT, CJRConstants.KEY_ACTION_FLUSH_NATIVE_INTENT);
        this.EVENT_PROGRESS_DIALOG = "PROGRESS_DIALOG";
    }

    private void convertToStringSendBridge(RFQ3AA8 rfq3aa8, Object obj, H5Event h5Event) {
        try {
            rfq3aa8.aXYSYCVY(h5Event, new JSONObject(obj.toString()));
        } catch (Exception unused) {
            rfq3aa8.aXYSYCVY(h5Event, new JSONObject());
        }
    }

    private NativeCallback getWeexToH5Callback(final H5Event h5Event, final RFQ3AA8 rfq3aa8) {
        return new NativeCallback() { // from class: net.one97.paytm.dynamic.module.mall.communicator.h5.H5CartBridgePlugin.1
            @Override // net.one97.paytm.dynamic.module.mall.communicator.util.NativeCallback
            public void invoke(Object obj) {
                H5CartBridgePlugin.this.sendDataToBridge(h5Event, obj, rfq3aa8, false);
            }

            @Override // net.one97.paytm.dynamic.module.mall.communicator.util.NativeCallback
            public void invokeAndKeepAlive(Object obj) {
                H5CartBridgePlugin.this.sendDataToBridge(h5Event, obj, rfq3aa8, true);
            }
        };
    }

    private void handlePaymentIntentExistence(NativeCallback nativeCallback) {
        if (nativeCallback != null) {
            HashMap map = new HashMap();
            map.put(CJRConstants.PAYMENT_INTENT, Boolean.valueOf(MallPGHelper.isPaymentIntentPresent()));
            nativeCallback.invoke(map);
        }
    }

    private void handleProgressBarEvent(HashMap map, Activity activity) {
        toggleProgressDialog(activity, Boolean.parseBoolean(String.valueOf(map.get("PROGRESS_DIALOG"))));
    }

    private boolean isProgressBarEvent(HashMap map, Activity activity) {
        return (!map.containsKey("PROGRESS_DIALOG") || activity == null || activity.isFinishing()) ? false : true;
    }

    private void parseAndSendData(H5Event h5Event, Object obj, RFQ3AA8 rfq3aa8) {
        if (obj instanceof HashMap) {
            HashMap map = (HashMap) obj;
            Activity activity = h5Event.getActivity();
            if (isProgressBarEvent(map, activity)) {
                handleProgressBarEvent(map, activity);
            }
            sendJSONDataToBridge(h5Event, obj, rfq3aa8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendDataToBridge(H5Event h5Event, Object obj, RFQ3AA8 rfq3aa8, boolean z10) {
        if (z10) {
            parseAndSendData(h5Event, obj, rfq3aa8);
        } else {
            sendJSONDataToBridge(h5Event, obj, rfq3aa8);
        }
    }

    private void sendJSONDataToBridge(H5Event h5Event, Object obj, RFQ3AA8 rfq3aa8) {
        try {
            rfq3aa8.aXYSYCVY(h5Event, new JSONObject(new Gson().toJson(obj)));
        } catch (Exception unused) {
            convertToStringSendBridge(rfq3aa8, obj, h5Event);
        }
    }

    private void toggleProgressDialog(Activity activity, boolean z10) {
        if (z10) {
            CJRAppUtility.showProgressDialog(activity, activity.getString(R.string.please_wait_progress_msg));
        } else {
            CJRAppUtility.removeProgressDialog();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        byte b10;
        if (h5Event != null) {
            try {
                if (h5Event.getParams() != null && h5Event.getParams().optString("action") != null && rfq3aa8 != null) {
                    String strValueOf = String.valueOf(h5Event.getParams().optString("action"));
                    Activity activity = h5Event.getActivity();
                    NativeCallback weexToH5Callback = getWeexToH5Callback(h5Event, rfq3aa8);
                    HashMap<String, Object> h5Data = H5SDKUtil.getH5Data(h5Event);
                    switch (strValueOf.hashCode()) {
                        case -1363107415:
                            if (!strValueOf.equals(CJRConstants.KEY_ACTION_FLUSH_NATIVE_INTENT)) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case -1183268405:
                            if (!strValueOf.equals(CJRConstants.KEY_ACTION_IS_NATIVE_INTENT_PRESENT)) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        case -299249403:
                            if (!strValueOf.equals(CJRConstants.KEY_ACTION_MANUAL_PROMO_APPLY)) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case 124574930:
                            if (!strValueOf.equals(CJRConstants.KEY_ACTION_ITEM_PROMO_APPLY_INTENT)) {
                                b10 = -1;
                            } else {
                                b10 = 5;
                            }
                            break;
                        case 1138396705:
                            if (!strValueOf.equals(CJRConstants.KEY_ACTION_OPEN_PROMO_SELECT)) {
                                b10 = -1;
                            } else {
                                b10 = 1;
                            }
                            break;
                        case 1952880881:
                            if (!strValueOf.equals("OPEN_PAYMENT")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 == 0) {
                        CheckoutHelper.sendToPGPage(activity, h5Data, weexToH5Callback);
                    } else if (b10 == 1) {
                        JarvisHelper.openPromoListActivity(activity, h5Data, weexToH5Callback);
                    } else if (b10 == 2) {
                        JarvisHelper.applyManualPromo(activity, h5Data, weexToH5Callback);
                    } else if (b10 == 3) {
                        handlePaymentIntentExistence(weexToH5Callback);
                    } else if (b10 == 4) {
                        MallPGHelper.resetPaymentIntent();
                    } else if (b10 == 5) {
                        new MallPGHelper().applyItemPromoApi(activity, weexToH5Callback, h5Data);
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        MallSendGTMTag.sendPluginCustomPulse("H5CartBridgePlugin", (h5Event == null || h5Event.getParams() == null || !h5Event.getParams().has("action")) ? "" : h5Event.getParams().optString("action"));
        return super.handleEvent(h5Event, rfq3aa8);
    }
}
