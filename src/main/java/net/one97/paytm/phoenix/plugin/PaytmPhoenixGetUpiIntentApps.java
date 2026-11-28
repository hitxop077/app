package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.flux.PGUpiEventFluxSubscriberImpl;
import net.one97.paytm.nativesdk.paymethods.listeners.PGUpiEventListener;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PaytmPhoenixGetUpiIntentApps extends net.one97.paytm.phoenix.core.AAnYcst {
    public static H5Event vo5p9AUA;
    public static PGUpiEventFluxSubscriberImpl zYD7SXW6;
    public static final PaytmPhoenixGetUpiIntentApps njNibPNp = new PaytmPhoenixGetUpiIntentApps();
    public static String gmzPK = "";
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PGUpiEventListener {
        @Override // net.one97.paytm.nativesdk.paymethods.listeners.PGUpiEventListener
        public void onStatusReceived(com.paytm.eventflux.sdk.GU39Hcg gU39Hcg) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(PMConstants.IS_TRANSACTION_DONE, Boolean.TRUE);
            PaytmPhoenixGetUpiIntentApps.njNibPNp.jAM6dcNA(jsonObject);
        }
    }

    public PaytmPhoenixGetUpiIntentApps() {
        super("paytmFetchUpiApps", "launchUpiApp");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return true;
        }
        njNibPNp.yxejkub(event, bridgeContext);
        return true;
    }

    public final void jAM6dcNA(JsonObject jsonObject) {
        H5Event h5Event = vo5p9AUA;
        if (h5Event != null) {
            if (jsonObject != null) {
                jsonObject.addProperty("txnId", gmzPK);
            }
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(njNibPNp, h5Event, new Gson().toJson((JsonElement) jsonObject), false, 4, null);
        }
    }

    public final void mTWLV(H5Event h5Event, Activity activity, Fi.RFQ3AA8 rfq3aa8) {
        List<ResolveInfo> listQueryIntentActivities;
        String str;
        ArrayList arrayList = new ArrayList();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(SDKConstants.DEEP_LINK_UPI_QUERY));
        PackageManager packageManager = activity != null ? activity.getPackageManager() : null;
        if (packageManager != null && (listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0)) != null) {
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                SubsUpiItemModel subsUpiItemModel = new SubsUpiItemModel(null, null, null, null, null, 31, null);
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                CharSequence charSequence = activityInfo.nonLocalizedLabel;
                if (charSequence != null) {
                    subsUpiItemModel.eszJ2B0a(charSequence.toString());
                } else {
                    if (activityInfo == null || (str = activityInfo.packageName) == null) {
                        str = "";
                    }
                    subsUpiItemModel.eszJ2B0a(packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 128)).toString());
                }
                ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                subsUpiItemModel.eLbhX59K(activityInfo2 != null ? activityInfo2.processName : null);
                ActivityInfo activityInfo3 = resolveInfo.activityInfo;
                subsUpiItemModel.aXYSYCVY(activityInfo3 != null ? activityInfo3.packageName : null);
                arrayList.add(subsUpiItemModel);
            }
        }
        String json = new Gson().toJson(arrayList, new TypeToken<List<? extends SubsUpiItemModel>>() { // from class: net.one97.paytm.phoenix.plugin.PaytmPhoenixGetUpiIntentApps$fetchAllUpiAppsAvailable$myType$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, json, false, 4, null);
    }

    public final void rJCQt16(H5Event h5Event, Activity activity, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "Invalid param. Please pass valid input parameters.");
            return;
        }
        String strOptString = jSONObject.optString("deeplink");
        String strOptString2 = jSONObject.optString("processName");
        gmzPK = jSONObject.optString("txnId");
        boolean z10 = strOptString != null && StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "mandate", false, 2, (Object) null);
        Intrinsics.checkNotNull(strOptString);
        if (StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "paytmmp", false, 2, (Object) null)) {
            if (z10) {
                PGUpiEventFluxSubscriberImpl pGUpiEventFluxSubscriberImpl = new PGUpiEventFluxSubscriberImpl(new MY3jR());
                zYD7SXW6 = pGUpiEventFluxSubscriberImpl;
                pGUpiEventFluxSubscriberImpl.subscribe();
            }
            net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, activity, strOptString, null, null, 8, null);
            return;
        }
        if (!StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "upi://", false, 2, (Object) null) || strOptString2 == null) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "Invalid param. Please pass valid input parameters.");
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage(strOptString2);
        intent.setData(Uri.parse(strOptString));
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivityForResult(intent, 90011);
        } else {
            sendError(h5Event, Fi.AAnYcst.NOT_FOUND, "No UPI app available right now.");
        }
    }

    public final void yxejkub(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        Activity activity = h5Event.getActivity();
        if (activity != null) {
            String bridgeName = h5Event.getBridgeName();
            if (Intrinsics.areEqual(bridgeName, "paytmFetchUpiApps")) {
                njNibPNp.mTWLV(h5Event, activity, rfq3aa8);
            } else if (Intrinsics.areEqual(bridgeName, "launchUpiApp")) {
                vo5p9AUA = h5Event;
                JSONObject params = h5Event.getParams();
                njNibPNp.rJCQt16(h5Event, activity, params != null ? params.optJSONObject("data") : null);
            }
        }
    }
}
