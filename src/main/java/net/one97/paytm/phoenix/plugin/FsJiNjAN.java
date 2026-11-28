package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.RiskAnalysis.DeviceAccount;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixPermissionCallback;
import net.one97.paytm.phoenix.provider.PhoenixPermissionProviderImpl;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class FsJiNjAN extends net.one97.paytm.phoenix.core.AAnYcst {
    public final String gmzPK;
    public Fi.RFQ3AA8 njNibPNp;
    public H5Event vo5p9AUA;
    public String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PhoenixPermissionCallback {
        public final /* synthetic */ String[] aXYSYCVY;
        public final /* synthetic */ FsJiNjAN eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;

        public MY3jR(Activity activity, String[] strArr, FsJiNjAN fsJiNjAN) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = strArr;
            this.eLbhX59K = fsJiNjAN;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixPermissionCallback
        public void onPermissionResultReceived(String[] permissionsAsked) throws JSONException {
            Intrinsics.checkNotNullParameter(permissionsAsked, "permissionsAsked");
            if (Si.W7Cnq5.dUI84(this.eszJ2B0a, new Si.Bv3FS(this.aXYSYCVY, Si.XbU7b.ALL_MANDATORY)) == 1) {
                this.eLbhX59K.jAM6dcNA(this.eszJ2B0a);
            } else {
                PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.eLbhX59K.vo5p9AUA, Integer.valueOf(Fi.AAnYcst.UNKNOWN_ERROR.ordinal()), "Unable to process your request", this.eLbhX59K.njNibPNp, null, null, 48, null);
            }
        }
    }

    public FsJiNjAN() {
        super("paytmFetchDeviceAccounts");
        this.gmzPK = "mandatory_permission";
        this.zYD7SXW6 = "accounts";
    }

    private final boolean bsO5Vo(H5Event h5Event) {
        JSONObject params = h5Event.getParams();
        return params != null && params.optBoolean(this.gmzPK, false);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return true;
        }
        this.njNibPNp = bridgeContext;
        this.vo5p9AUA = event;
        Activity activity = event.getActivity();
        if (activity == null || !Intrinsics.areEqual(event.getBridgeName(), "paytmFetchDeviceAccounts")) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.READ_CONTACTS");
        if (PaytmPhoenixCommonUtil.eszJ2B0a.eLbhX59K(arrayList, activity)) {
            jAM6dcNA(activity);
            return true;
        }
        oyaOvpOs(activity, event, (String[]) arrayList.toArray(new String[0]));
        return true;
    }

    public final void jAM6dcNA(Activity activity) throws JSONException {
        if (PaytmPhoenixCommonUtil.eszJ2B0a.ivfTYNl(this.vo5p9AUA, getArchServiceProviderImpl(), activity, "whitelisted_aids_deviceAccount", true)) {
            return;
        }
        n84TFkA9(activity);
    }

    public final void n84TFkA9(Activity activity) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", true);
        jSONObject.put(this.zYD7SXW6, activity != null ? rtsRj(activity) : null);
        H5Event h5Event = this.vo5p9AUA;
        if (h5Event != null) {
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, jSONObject, false, 4, null);
        }
    }

    public final void oyaOvpOs(Activity activity, H5Event h5Event, String[] strArr) {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        PhoenixPermissionProviderImpl phoenixPermissionProviderImpl = new PhoenixPermissionProviderImpl();
        MY3jR mY3jR = new MY3jR(activity, strArr, this);
        boolean zBsO5Vo = bsO5Vo(h5Event);
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        phoenixPermissionProviderImpl.requestPermission(activity, strArr, zBsO5Vo, phoenixCommonUtils.gOqrBax(h5Event, (archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null) ? null : mY3jRDUI84.q1ORKN()), "Bridge Analytics", mY3jR);
    }

    public final JSONArray rtsRj(Context context) {
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayListUYRSwDm = net.one97.paytm.utils.PGzD6265.uYRSwDm(context);
        Intrinsics.checkNotNullExpressionValue(arrayListUYRSwDm, "getDeviceAccounts(...)");
        Iterator it2 = arrayListUYRSwDm.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            jSONArray.put(((DeviceAccount) next).getValue());
        }
        return jSONArray;
    }
}
