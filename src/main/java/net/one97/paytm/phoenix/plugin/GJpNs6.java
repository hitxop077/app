package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import java.util.Observable;
import java.util.Observer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.deeplink.RechargeAndUtilityDeepLinkHandler;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixPermissionCallback;
import net.one97.paytm.phoenix.provider.PhoenixPermissionProviderImpl;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GJpNs6 extends net.one97.paytm.phoenix.core.AAnYcst implements com.google.android.gms.common.api.N1vNRFSd.AAnYcst, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8, com.google.android.gms.common.api.VVpVRy {
    public LocationSettingsRequest fdmP9GD;
    public H5Event gmzPK;
    public Fi.RFQ3AA8 njNibPNp;
    public final String pz7TsV;
    public H5Event vo5p9AUA;
    public boolean vskcqLTQ;
    public LocationRequest xINpNt2d;
    public com.google.android.gms.common.api.N1vNRFSd zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PhoenixPermissionCallback {
        public final /* synthetic */ String[] aXYSYCVY;
        public final /* synthetic */ Ref.BooleanRef eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;
        public final /* synthetic */ GJpNs6 zDWsfFRp;

        public MY3jR(Activity activity, String[] strArr, Ref.BooleanRef booleanRef, GJpNs6 gJpNs6) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = strArr;
            this.eLbhX59K = booleanRef;
            this.zDWsfFRp = gJpNs6;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixPermissionCallback
        public void onPermissionResultReceived(String[] permissionsAsked) throws JSONException {
            Intrinsics.checkNotNullParameter(permissionsAsked, "permissionsAsked");
            if (Si.W7Cnq5.dUI84(this.eszJ2B0a, new Si.Bv3FS(this.aXYSYCVY, Si.XbU7b.ALL_MANDATORY)) == 1) {
                this.eLbhX59K.element = true;
                this.zDWsfFRp.jAM6dcNA();
                return;
            }
            this.eLbhX59K.element = false;
            H5Event h5Event = this.zDWsfFRp.vo5p9AUA;
            if (h5Event != null) {
                net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this.zDWsfFRp, h5Event, Fi.AAnYcst.UNKNOWN_ERROR, null, 4, null);
            }
        }
    }

    public GJpNs6() {
        super("paytmFetchCatalogResponse", "getSelectedLocation", "saveSelectedLocation", "getCurrentLocation", "viewSampleBill");
        this.pz7TsV = "mandatory_permission";
    }

    private final boolean bsO5Vo(H5Event h5Event) {
        JSONObject params = h5Event.getParams();
        return params != null && params.optBoolean(this.pz7TsV, false);
    }

    public static final void c1pvtY(GJpNs6 gJpNs6, Observable observable, Object obj) throws JSONException {
        if (obj == null) {
            gJpNs6.n84TFkA9();
        } else {
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, gJpNs6.gmzPK, 2, "Error providing getCurrentLocation", gJpNs6.njNibPNp, null, null, 48, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        String strOptString;
        String bridgeName;
        H5Event h5Event;
        String strOptString2;
        JSONObject params;
        JSONObject params2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            this.njNibPNp = bridgeContext;
            this.vo5p9AUA = event;
            JSONObject params3 = event.getParams();
            if (params3 == null || !params3.has("categoryId")) {
                strOptString = "";
            } else {
                JSONObject params4 = event.getParams();
                strOptString = params4 != null ? params4.optString("categoryId") : null;
            }
            JSONObject params5 = event.getParams();
            if (params5 != null && params5.has("verticalName") && (params2 = event.getParams()) != null) {
                params2.optString("verticalName");
            }
            JSONObject params6 = event.getParams();
            if (params6 != null && params6.has(p497q7.SFMiYa.PAYTYPE_KEY_INSURANCE) && (params = event.getParams()) != null) {
                params.optString(p497q7.SFMiYa.PAYTYPE_KEY_INSURANCE);
            }
            Activity activity = event.getActivity();
            if (activity != null && (bridgeName = event.getBridgeName()) != null) {
                switch (bridgeName.hashCode()) {
                    case -2130942943:
                        if (bridgeName.equals("paytmFetchCatalogResponse") && activity.getApplicationContext() != null && (h5Event = this.vo5p9AUA) != null) {
                            RechargeAndUtilityDeepLinkHandler rechargeAndUtilityDeepLinkHandler = RechargeAndUtilityDeepLinkHandler.eszJ2B0a;
                            Context applicationContext = activity.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, rechargeAndUtilityDeepLinkHandler.aXYSYCVY(applicationContext, strOptString != null ? strOptString : ""), false, 4, null);
                        }
                        break;
                    case -1797875955:
                        if (bridgeName.equals("saveSelectedLocation")) {
                            JSONObject params7 = event.getParams();
                            String strOptString3 = params7 != null ? params7.optString("category_id") : null;
                            JSONObject params8 = event.getParams();
                            strOptString2 = params8 != null ? params8.optString(p497q7.SFMiYa.INTENT_EXTRA_USER_SELECTED_LOCATION_DATA) : null;
                            RechargeAndUtilityDeepLinkHandler rechargeAndUtilityDeepLinkHandler2 = RechargeAndUtilityDeepLinkHandler.eszJ2B0a;
                            if (strOptString3 == null) {
                                strOptString3 = "";
                            }
                            rechargeAndUtilityDeepLinkHandler2.mK94T(strOptString3, strOptString2 != null ? strOptString2 : "", activity);
                        }
                        break;
                    case -1364200106:
                        if (bridgeName.equals("viewSampleBill")) {
                            JSONObject params9 = event.getParams();
                            String strOptString4 = params9 != null ? params9.optString("url") : null;
                            JSONObject params10 = event.getParams();
                            RechargeAndUtilityDeepLinkHandler.eszJ2B0a.eTQUrp(activity, params10 != null ? params10.optString("title") : null, strOptString4);
                        }
                        break;
                    case -603780584:
                        if (bridgeName.equals("getCurrentLocation")) {
                            this.gmzPK = event;
                            rJCQt16();
                        }
                        break;
                    case 90542822:
                        if (bridgeName.equals("getSelectedLocation")) {
                            JSONObject params11 = event.getParams();
                            strOptString2 = params11 != null ? params11.optString("category_id") : null;
                            H5Event h5Event2 = this.vo5p9AUA;
                            if (h5Event2 != null) {
                                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event2, RechargeAndUtilityDeepLinkHandler.eszJ2B0a.dUI84(strOptString2 != null ? strOptString2 : "", activity), false, 4, null);
                            }
                        }
                        break;
                }
            }
        }
        return true;
    }

    public final void jAM6dcNA() throws JSONException {
        Activity activity;
        H5Event h5Event = this.gmzPK;
        if (h5Event != null && (activity = h5Event.getActivity()) != null) {
            com.google.android.gms.common.api.N1vNRFSd n1vNRFSd = this.zYD7SXW6;
            LocationSettingsRequest locationSettingsRequest = this.fdmP9GD;
            if (rtsRj(activity) && n1vNRFSd != null && locationSettingsRequest != null) {
                com.google.android.gms.common.api.W7Cnq5 w7Cnq5EszJ2B0a = g2e9ul.XbU7b.zDWsfFRp.eszJ2B0a(n1vNRFSd, locationSettingsRequest);
                Intrinsics.checkNotNullExpressionValue(w7Cnq5EszJ2B0a, "checkLocationSettings(...)");
                w7Cnq5EszJ2B0a.ivfTYNl(this);
                return;
            }
        }
        PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.gmzPK, 2, "Error providing getCurrentLocation", this.njNibPNp, null, null, 48, null);
    }

    public final void n84TFkA9() throws JSONException {
        H5Event h5Event;
        Activity activity;
        com.google.android.gms.common.api.N1vNRFSd n1vNRFSd = this.zYD7SXW6;
        if (n1vNRFSd == null || (h5Event = this.gmzPK) == null || h5Event == null || (activity = h5Event.getActivity()) == null) {
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.gmzPK, 2, "Error providing getCurrentLocation", this.njNibPNp, null, null, 48, null);
        } else {
            RechargeAndUtilityDeepLinkHandler.eszJ2B0a.eLbhX59K(activity, n1vNRFSd, h5Event, this);
        }
    }

    @Override // jcwfs78.N1vNRFSd
    public void onConnected(Bundle bundle) throws JSONException {
        H5Event h5Event = this.gmzPK;
        if (h5Event == null || h5Event.getActivity() == null) {
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.gmzPK, 2, "Error providing getCurrentLocation", this.njNibPNp, null, null, 48, null);
        } else {
            oyaOvpOs();
            jAM6dcNA();
        }
    }

    @Override // jcwfs78.SFMiYa
    public void onConnectionFailed(ConnectionResult p10) throws JSONException {
        Intrinsics.checkNotNullParameter(p10, "p0");
        PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.gmzPK, 2, "Error providing getCurrentLocation", this.njNibPNp, null, null, 48, null);
    }

    @Override // jcwfs78.N1vNRFSd
    public void onConnectionSuspended(int i10) throws JSONException {
        try {
            com.google.android.gms.common.api.N1vNRFSd n1vNRFSd = this.zYD7SXW6;
            if (n1vNRFSd != null) {
                n1vNRFSd.zDWsfFRp();
            }
        } catch (Exception e10) {
            e10.getMessage();
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.gmzPK, 2, "Error providing getCurrentLocation", this.njNibPNp, null, null, 48, null);
        }
    }

    public final void oyaOvpOs() {
        LocationRequest locationRequestC8t6q = LocationRequest.qLLw0g().rJf1uA1G(100).mam7B(10000L).c8t6q(1000L);
        this.xINpNt2d = locationRequestC8t6q;
        if (locationRequestC8t6q != null) {
            LocationSettingsRequest.MY3jR mY3jR = new LocationSettingsRequest.MY3jR();
            mY3jR.eszJ2B0a(locationRequestC8t6q);
            this.fdmP9GD = mY3jR.aXYSYCVY();
        }
    }

    public final void rJCQt16() throws JSONException {
        Activity activity;
        H5Event h5Event = this.gmzPK;
        if (h5Event != null && (activity = h5Event.getActivity()) != null && p497q7.Lx1jI.hOufK(activity) && p497q7.Lx1jI.t6NhO2(activity)) {
            try {
                com.google.android.gms.common.api.N1vNRFSd n1vNRFSdZDWsfFRp = new com.google.android.gms.common.api.N1vNRFSd.MY3jR(activity).aXYSYCVY(this).eLbhX59K(this).eszJ2B0a(g2e9ul.XbU7b.eszJ2B0a).zDWsfFRp();
                this.zYD7SXW6 = n1vNRFSdZDWsfFRp;
                if (n1vNRFSdZDWsfFRp != null) {
                    n1vNRFSdZDWsfFRp.zDWsfFRp();
                    return;
                }
                return;
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.gmzPK, 2, "Error providing getCurrentLocation", this.njNibPNp, null, null, 48, null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean rtsRj(Activity activity) {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (p497q7.VX4rr.dUI84() && fc6oya3h.RFQ3AA8.eszJ2B0a(activity, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            return true;
        }
        String[] strArr = {"android.permission.ACCESS_FINE_LOCATION"};
        PhoenixPermissionProviderImpl phoenixPermissionProviderImpl = new PhoenixPermissionProviderImpl();
        MY3jR mY3jR = new MY3jR(activity, strArr, booleanRef, this);
        H5Event h5Event = this.vo5p9AUA;
        boolean zBsO5Vo = h5Event != null ? bsO5Vo(h5Event) : false;
        H5Event h5Event2 = this.vo5p9AUA;
        String strGOqrBax = null;
        mY3jRQ1ORKN = null;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN = null;
        if (h5Event2 != null) {
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null) {
                mY3jRQ1ORKN = mY3jRDUI84.q1ORKN();
            }
            strGOqrBax = phoenixCommonUtils.gOqrBax(h5Event2, mY3jRQ1ORKN);
        }
        phoenixPermissionProviderImpl.requestPermission(activity, strArr, zBsO5Vo, strGOqrBax, "Bridge Analytics", mY3jR);
        return false;
    }

    @Override // com.google.android.gms.common.api.VVpVRy
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public void osx7Pl0E(LocationSettingsResult locationSettingsResult) throws JSONException {
        Activity activity;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableOZ7qYn;
        Oi.AAnYcst aAnYcstOZ7qYn2;
        Observable observableOZ7qYn2;
        Intrinsics.checkNotNullParameter(locationSettingsResult, "locationSettingsResult");
        Status statusIvfTYNl = locationSettingsResult.ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(statusIvfTYNl, "getStatus(...)");
        int iYxejkub = statusIvfTYNl.yxejkub();
        if (iYxejkub == 0) {
            n84TFkA9();
            return;
        }
        if (iYxejkub != 6) {
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.gmzPK, 2, "Error providing getCurrentLocation", this.njNibPNp, null, null, 48, null);
            return;
        }
        try {
            H5Event h5Event = this.gmzPK;
            if (h5Event == null || (activity = h5Event.getActivity()) == null) {
                PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.gmzPK, 2, "Error providing getCurrentLocation", this.njNibPNp, null, null, 48, null);
                return;
            }
            this.vskcqLTQ = true;
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (aAnYcstOZ7qYn2 = archServiceProviderImpl.oZ7qYn()) != null && (observableOZ7qYn2 = aAnYcstOZ7qYn2.oZ7qYn()) != null) {
                observableOZ7qYn2.deleteObservers();
            }
            Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
            if (archServiceProviderImpl2 != null && (aAnYcstOZ7qYn = archServiceProviderImpl2.oZ7qYn()) != null && (observableOZ7qYn = aAnYcstOZ7qYn.oZ7qYn()) != null) {
                observableOZ7qYn.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.HTDmd
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) throws JSONException {
                        GJpNs6.c1pvtY(this.eszJ2B0a, observable, obj);
                    }
                });
            }
            statusIvfTYNl.aB0u11(activity, 115);
        } catch (IntentSender.SendIntentException unused) {
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.gmzPK, 2, "Error providing getCurrentLocation", this.njNibPNp, null, null, 48, null);
        }
    }
}
