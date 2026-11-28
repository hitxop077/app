package net.one97.paytm.dynamic.module.mall.communicator.h5;

import Fi.RFQ3AA8;
import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.shopping.CJROrderItems;
import net.one97.paytm.common.entity.shopping.CJROrderList;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAppUtility;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.dynamic.module.mall.communicator.util.MallKeyValueManager;
import net.one97.paytm.dynamic.module.mall.communicator.util.WeexPostOrderUtils;
import net.one97.paytm.dynamic.module.mall.communicator.util.WeexSerializer;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import net.one97.storefront.utils.LogUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5PostOrderPlugin extends AAnYcst {
    private static final String ITEM_POSITION = "position";
    private static final String KEY_ISMARKETPLACE_ORDER = "isMarketplaceOrder";
    private static final String KEY_ITEM = "item";
    private static final String KEY_ORDER = "order";
    private static final String ORDER_SUMMARY = "orderSummary";
    public static RFQ3AA8 mBridgeContext;

    public H5PostOrderPlugin(String... strArr) {
        super(CJRConstants.KEY_ACTION_POST_ORDER, CJRConstants.KEY_ACTION_CONTACT_US, "TRACK_ORDER_CLICKED", CJRConstants.KEY_ACTION_UPI_JOURNEY_STARTS, CJRConstants.KEY_ACTION_IS_MGV_ORDER);
    }

    private HashMap<String, Object> getData(H5Event h5Event) {
        JSONObject params;
        HashMap<String, Object> map = new HashMap<>();
        if (h5Event != null && (params = h5Event.getParams()) != null && params.length() > 0) {
            Iterator<String> itKeys = params.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    map.put(next, params.getString(next));
                } catch (JSONException e10) {
                    e10.getMessage();
                }
            }
        }
        return map;
    }

    private int getDelayForMgv(String str) {
        return MallKeyValueManager.getInstance().getInteger(str, 5000);
    }

    public static void handleTrackOrder(Activity activity, HashMap<String, Object> map) {
        if (map == null || map.get("item") == null || map.get("order") == null) {
            CJRAppUtility.showAlert(activity, activity.getString(R.string.try_again), activity.getString(R.string.some_went_wrong));
            return;
        }
        CJROrderItems cJROrderItems = (CJROrderItems) WeexSerializer.getModel(map, "item", CJROrderItems.class);
        CJROrderList cJROrderList = (CJROrderList) WeexSerializer.getModel(map, "order", CJROrderList.class);
        if (cJROrderList == null || cJROrderItems == null) {
            return;
        }
        H5SDKLaucher.openOrderDetail(String.valueOf(cJROrderList.getOrderID()), String.valueOf(cJROrderItems.getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEvent$0(H5Event h5Event, CJROrderSummary cJROrderSummary) {
        launchMGVPayment(h5Event.getActivity(), cJROrderSummary);
    }

    private void launchMGVPayment(Activity activity, CJROrderSummary cJROrderSummary) {
        Intent intent = new Intent();
        intent.putExtra("orderResponse", new Gson().toJson(cJROrderSummary));
        JarvisHelper.resolveIntentByMainApp(activity, intent, CJRConstants.QR_ACTIVITY, Integer.MIN_VALUE);
    }

    private boolean openContactUs(H5Event h5Event) {
        if (h5Event == null || h5Event.getActivity() == null) {
            return false;
        }
        JSONObject params = h5Event.getParams();
        Objects.requireNonNull(params);
        int iOptInt = params.optInt("position", -1);
        if (h5Event.getParams().isNull("orderSummary")) {
            return false;
        }
        WeexPostOrderUtils.openContactUs(getOrderSummary(h5Event), iOptInt, h5Event.getActivity(), null);
        return false;
    }

    private void trackOrder(H5Event h5Event) {
        boolean zOptBoolean = h5Event.getParams().optBoolean(KEY_ISMARKETPLACE_ORDER);
        HashMap<String, Object> data = getData(h5Event);
        if (zOptBoolean) {
            handleTrackOrder(h5Event.getActivity(), getData(h5Event));
        } else if (data != null) {
            WXOAuthModule.launchDeeplinkForOrderDetails(h5Event.getActivity(), WXOAuthModule.getVerticalId((CJROrderList) WeexSerializer.getModel(data, "order", CJROrderList.class)));
        }
    }

    public CJROrderSummary getOrderSummary(H5Event h5Event) {
        return (CJROrderSummary) new Gson().fromJson(h5Event.getParams().opt("orderSummary").toString(), CJROrderSummary.class);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(final H5Event h5Event, RFQ3AA8 rfq3aa8) {
        byte b10;
        final CJROrderSummary cJROrderSummary;
        String bridgeName = h5Event.getBridgeName();
        try {
            mBridgeContext = rfq3aa8;
            switch (bridgeName.hashCode()) {
                case -411130146:
                    if (!bridgeName.equals(CJRConstants.KEY_ACTION_CONTACT_US)) {
                        b10 = -1;
                    } else {
                        b10 = 0;
                    }
                    break;
                case -217332138:
                    if (!bridgeName.equals(CJRConstants.KEY_ACTION_IS_MGV_ORDER)) {
                        b10 = -1;
                    } else {
                        b10 = 3;
                    }
                    break;
                case -101111838:
                    if (!bridgeName.equals("TRACK_ORDER_CLICKED")) {
                        b10 = -1;
                    } else {
                        b10 = 1;
                    }
                    break;
                case -29470431:
                    if (!bridgeName.equals(CJRConstants.KEY_ACTION_UPI_JOURNEY_STARTS)) {
                        b10 = -1;
                    } else {
                        b10 = 2;
                    }
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                openContactUs(h5Event);
            } else if (b10 == 1) {
                trackOrder(h5Event);
            } else if (b10 == 2) {
                h5Event.getActivity().startActivityForResult(new Intent("net.one97.paytm.action.upi.onboarding.CHECK"), 101);
            } else if (b10 != 3) {
                LogUtils.d(bridgeName, "No handler");
            } else {
                HashMap<String, Object> data = getData(h5Event);
                if (data.containsKey("orderSummary") && (cJROrderSummary = (CJROrderSummary) WeexSerializer.getModel(data, "orderSummary", CJROrderSummary.class)) != null) {
                    new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.dynamic.module.mall.communicator.h5.MY3jR
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.lambda$handleEvent$0(h5Event, cJROrderSummary);
                        }
                    }, getDelayForMgv(CJRConstants.MGV_LAUNCH_DELAY_KEY));
                }
            }
            MallSendGTMTag.sendPluginCustomPulse("H5PostOrderPlugin", bridgeName);
        } catch (Exception e10) {
            e10.getMessage();
        }
        return super.handleEvent(h5Event, rfq3aa8);
    }
}
