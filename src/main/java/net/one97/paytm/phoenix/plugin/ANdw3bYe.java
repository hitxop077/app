package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.AlertDialogDetails;
import net.one97.paytm.phoenix.provider.PaytmPhoenixWhitelistAppDataProvider;
import net.one97.paytm.phoenix.provider.PhoenixAuthTokenProvider;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ANdw3bYe extends net.one97.paytm.phoenix.core.AAnYcst {
    public ANdw3bYe() {
        super("paytmAuthHandler");
    }

    public static final void bsO5Vo(final ANdw3bYe aNdw3bYe, PhoenixAuthTokenProvider phoenixAuthTokenProvider, Activity activity, final H5Event h5Event, Observable observable, Object obj) throws JSONException {
        ANdw3bYe aNdw3bYe2;
        Pi.MY3jR archServiceProviderImpl;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableZDWsfFRp;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        if (!Intrinsics.areEqual(obj, Boolean.FALSE)) {
            if (net.one97.paytm.phoenix.util.XbU7b.eszJ2B0a.aXYSYCVY() && (obj instanceof Intent) && aNdw3bYe.eTQUrp((Intent) obj)) {
                FragmentActivity containerActivity = aNdw3bYe.getContainerActivity();
                if (containerActivity != null) {
                    containerActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.MHwrO
                        @Override // java.lang.Runnable
                        public final void run() {
                            ANdw3bYe.sMxPLer(this.njNibPNp, h5Event);
                        }
                    });
                }
            } else {
                String authToken = phoenixAuthTokenProvider.getAuthToken(activity);
                if (authToken != null) {
                    aNdw3bYe.addDataInResult(SDKConstants.POSTPAID_AUTH_TOKEN, authToken);
                }
                String walletSSOToken = phoenixAuthTokenProvider.getWalletSSOToken(activity);
                if (walletSSOToken != null) {
                    aNdw3bYe.addDataInResult(p497q7.SFMiYa.KEY_WALLET_TOKEN, walletSSOToken);
                }
                String authorizationValue = phoenixAuthTokenProvider.getAuthorizationValue(activity);
                if (authorizationValue != null) {
                    aNdw3bYe.addDataInResult("authorization", authorizationValue);
                }
                aNdw3bYe.addDataInResult("success", Boolean.TRUE);
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("authHandlerLogs", "AUTH success result: " + aNdw3bYe.getResultData());
                aNdw3bYe2 = aNdw3bYe;
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(aNdw3bYe2, h5Event, null, false, 6, null);
            }
            archServiceProviderImpl = aNdw3bYe2.getArchServiceProviderImpl();
            if (archServiceProviderImpl != null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableZDWsfFRp = aAnYcstOZ7qYn.zDWsfFRp()) == null) {
                return;
            }
            observableZDWsfFRp.deleteObservers();
            return;
        }
        String authToken2 = phoenixAuthTokenProvider.getAuthToken(activity);
        if (authToken2 == null || StringsKt.isBlank(authToken2)) {
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            Yi.O5Z56VT6.MY3jR containerData = aNdw3bYe.getContainerData();
            String strNyeBEo = containerData != null ? containerData.nyeBEo() : null;
            Yi.O5Z56VT6.MY3jR containerData2 = aNdw3bYe.getContainerData();
            String strFk0tr = containerData2 != null ? containerData2.fk0tr() : null;
            Yi.O5Z56VT6.MY3jR containerData3 = aNdw3bYe.getContainerData();
            String strJNLC3lHE = containerData3 != null ? containerData3.jNLC3lHE() : null;
            Yi.O5Z56VT6.MY3jR containerData4 = aNdw3bYe.getContainerData();
            HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(phoenixCommonUtils, "paytmAuthHandler_activity_result_canceled", "result_canceled_login_skipped", strNyeBEo, strFk0tr, strJNLC3lHE, null, containerData4 != null ? containerData4.aNB31q() : null, 32, null);
            mapUTIfLNK0.put("customMessage", "Login Skipped");
            aNdw3bYe.sendCustomErrorMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Login Skipped");
            net.one97.paytm.phoenix.util.O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
        } else {
            PhoenixCommonUtils phoenixCommonUtils2 = PhoenixCommonUtils.eszJ2B0a;
            Yi.O5Z56VT6.MY3jR containerData5 = aNdw3bYe.getContainerData();
            String strNyeBEo2 = containerData5 != null ? containerData5.nyeBEo() : null;
            Pi.MY3jR archServiceProviderImpl2 = aNdw3bYe.getArchServiceProviderImpl();
            String strFk0tr2 = (archServiceProviderImpl2 == null || (mY3jRDUI84 = archServiceProviderImpl2.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null) ? null : mY3jRQ1ORKN.fk0tr();
            Yi.O5Z56VT6.MY3jR containerData6 = aNdw3bYe.getContainerData();
            String strJNLC3lHE2 = containerData6 != null ? containerData6.jNLC3lHE() : null;
            Yi.O5Z56VT6.MY3jR containerData7 = aNdw3bYe.getContainerData();
            HashMap mapUTIfLNK1 = PhoenixCommonUtils.uTIfLNK0(phoenixCommonUtils2, "paytmAuthHandler_activity_result_canceled", "result_canceled_something_went_wrong", strNyeBEo2, strFk0tr2, strJNLC3lHE2, null, containerData7 != null ? containerData7.aNB31q() : null, 32, null);
            mapUTIfLNK1.put("customMessage", "Something went wrong, Please try after sometime");
            aNdw3bYe.sendCustomErrorMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Something went wrong, Please try after sometime");
            net.one97.paytm.phoenix.util.O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK1);
        }
        aNdw3bYe2 = aNdw3bYe;
        archServiceProviderImpl = aNdw3bYe2.getArchServiceProviderImpl();
        if (archServiceProviderImpl != null) {
        }
    }

    public static final Unit nyeBEo(ANdw3bYe aNdw3bYe, H5Event h5Event, String str) throws JSONException {
        aNdw3bYe.c1pvtY(h5Event, str, true);
        return Unit.INSTANCE;
    }

    public static final void sMxPLer(ANdw3bYe aNdw3bYe, H5Event h5Event) {
        aNdw3bYe.jdF33N(h5Event);
    }

    public static final Unit wtGiK9b(ANdw3bYe aNdw3bYe, H5Event h5Event, String str) throws JSONException {
        aNdw3bYe.c1pvtY(h5Event, str, false);
        return Unit.INSTANCE;
    }

    public final void c1pvtY(H5Event event, String wikiLink, boolean z10) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(wikiLink, "wikiLink");
        sendCustomErrorMessage(event, Fi.AAnYcst.ERROR_CODE_5, "Forbidden Error due to SSO Refresh Token Block. " + wikiLink);
        Yi.O5Z56VT6.MY3jR containerData = getContainerData();
        eImdmIyv(event, z10, containerData != null ? containerData.aNB31q() : null);
        if (z10) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(wikiLink));
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity != null) {
            containerActivity.startActivity(intent);
        }
    }

    public final void eImdmIyv(H5Event event, boolean z10, ContainerType containerType) {
        net.one97.paytm.phoenix.N1vNRFSd n1vNRFSdELbhX59K;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        String strSgXstV;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN2;
        String strJNLC3lHE;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI86;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN3;
        String strFk0tr;
        Intrinsics.checkNotNullParameter(event, "event");
        net.one97.paytm.phoenix.analytics.W7Cnq5 w7Cnq5 = new net.one97.paytm.phoenix.analytics.W7Cnq5("SSO Refresh Token Block", net.one97.paytm.phoenix.analytics.MY3jR.eszJ2B0a.eszJ2B0a(), containerType);
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl != null && (mY3jRDUI86 = archServiceProviderImpl.dUI84()) != null && (mY3jRQ1ORKN3 = mY3jRDUI86.q1ORKN()) != null && (strFk0tr = mY3jRQ1ORKN3.fk0tr()) != null) {
            w7Cnq5.eLbhX59K(strFk0tr);
        }
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 != null && (mY3jRDUI85 = archServiceProviderImpl2.dUI84()) != null && (mY3jRQ1ORKN2 = mY3jRDUI85.q1ORKN()) != null && (strJNLC3lHE = mY3jRQ1ORKN2.jNLC3lHE()) != null) {
            w7Cnq5.q1ORKN(strJNLC3lHE);
        }
        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
        if (archServiceProviderImpl3 != null && (mY3jRDUI84 = archServiceProviderImpl3.dUI84()) != null && (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) != null && (strSgXstV = mY3jRQ1ORKN.sgXstV()) != null) {
            w7Cnq5.uTIfLNK0(strSgXstV);
        }
        w7Cnq5.aXYSYCVY(z10 ? SFConstants.DISMISS_CLICKED : "More Info Clicked");
        Pi.MY3jR archServiceProviderImpl4 = getArchServiceProviderImpl();
        if (archServiceProviderImpl4 == null || (n1vNRFSdELbhX59K = archServiceProviderImpl4.eLbhX59K()) == null) {
            return;
        }
        n1vNRFSdELbhX59K.dUI84(w7Cnq5);
    }

    public final boolean eTQUrp(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return intent.hasExtra("isTokenRefreshed") && !intent.getBooleanExtra("isTokenRefreshed", true);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity != null) {
            if (!PhoenixCommonUtils.eszJ2B0a.gbFHS2(containerActivity)) {
                sendCustomErrorMessage(event, Fi.AAnYcst.FORBIDDEN, "Network Not available");
                return false;
            }
            net.one97.paytm.phoenix.core.RFQ3AA8 rfq3aa8 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a;
            Fi.JQAVH jqavhAXYSYCVY = rfq3aa8.aXYSYCVY();
            String name = PhoenixAuthTokenProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixAuthTokenProvider phoenixAuthTokenProvider = (PhoenixAuthTokenProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixAuthTokenProvider == null) {
                sendCustomErrorMessage(event, Fi.AAnYcst.FORBIDDEN, "No Implementation found for 'PhoenixAuthTokenProvider'");
                return false;
            }
            Fi.JQAVH jqavhAXYSYCVY2 = rfq3aa8.aXYSYCVY();
            String name2 = PaytmPhoenixWhitelistAppDataProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            PaytmPhoenixWhitelistAppDataProvider paytmPhoenixWhitelistAppDataProvider = (PaytmPhoenixWhitelistAppDataProvider) jqavhAXYSYCVY2.eszJ2B0a(name2);
            if (paytmPhoenixWhitelistAppDataProvider == null) {
                sendCustomErrorMessage(event, Fi.AAnYcst.FORBIDDEN, "No Implementation found for whitelistAppDataProvider");
                return false;
            }
            if (oyaOvpOs(paytmPhoenixWhitelistAppDataProvider, event)) {
                String authToken = phoenixAuthTokenProvider.getAuthToken(getContainerActivity());
                phoenixAuthTokenProvider.getWalletSSOToken(getContainerActivity());
                if (authToken == null || StringsKt.isBlank(authToken)) {
                    rtsRj(event, containerActivity, phoenixAuthTokenProvider);
                    return true;
                }
                mK94T(event, containerActivity, phoenixAuthTokenProvider);
                return true;
            }
        }
        return false;
    }

    public final void jdF33N(final H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator = getPhoenixContainerMediator();
        if (phoenixContainerMediator != null) {
            final String str = "https://mypaytm.atlassian.net/wiki/spaces/h5/pages/133825613/The+right+way+to+handle+SSO+token+from+H5+pages+Android+iOS";
            phoenixContainerMediator.z3luKc(new AlertDialogDetails("PaytmAuthHandler Blocked!", "This app is unnecessarily refreshing the auth token while a valid token is already present. Switch to using the paytmFetchAuthToken bridge to proceed.", "OKAY", "More Info", false, false, new Function0() { // from class: net.one97.paytm.phoenix.plugin.DuA2vx
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ANdw3bYe.nyeBEo(this.njNibPNp, event, str);
                }
            }, false, new Function0() { // from class: net.one97.paytm.phoenix.plugin.ArqY6z
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ANdw3bYe.wtGiK9b(this.njNibPNp, event, str);
                }
            }, null, 672, null));
        }
    }

    public final void mK94T(H5Event h5Event, Activity activity, PhoenixAuthTokenProvider phoenixAuthTokenProvider) {
        Oi.MY3jR mY3jRQ1ORKN;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Ni.MY3jR mY3jREszJ2B0a;
        JSONObject params = h5Event.getParams();
        Object objOpt = params != null ? params.opt(CJRWalletConstants.REQUEST_CODE) : null;
        Integer num = objOpt instanceof Integer ? (Integer) objOpt : null;
        int iIntValue = num != null ? num.intValue() : 56;
        n84TFkA9(activity, h5Event, phoenixAuthTokenProvider);
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl != null && (mY3jREszJ2B0a = archServiceProviderImpl.eszJ2B0a()) != null) {
            mY3jREszJ2B0a.eszJ2B0a(iIntValue, "paytmAuthHandler");
        }
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 == null || (mY3jRQ1ORKN = archServiceProviderImpl2.q1ORKN()) == null) {
            return;
        }
        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
        phoenixAuthTokenProvider.refreshToken(mY3jRQ1ORKN, iIntValue, Si.Gyx10a.aXYSYCVY(h5Event, null, (archServiceProviderImpl3 == null || (mY3jRDUI84 = archServiceProviderImpl3.dUI84()) == null) ? null : mY3jRDUI84.q1ORKN(), 2, null));
    }

    public final void n84TFkA9(final Activity activity, final H5Event h5Event, final PhoenixAuthTokenProvider phoenixAuthTokenProvider) {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableZDWsfFRp;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableZDWsfFRp = aAnYcstOZ7qYn.zDWsfFRp()) == null) {
            return;
        }
        observableZDWsfFRp.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.Xad7syi
            @Override // java.util.Observer
            public final void update(Observable observable, Object obj) throws JSONException {
                ANdw3bYe.bsO5Vo(this.eszJ2B0a, phoenixAuthTokenProvider, activity, h5Event, observable, obj);
            }
        });
    }

    public final boolean oyaOvpOs(PaytmPhoenixWhitelistAppDataProvider paytmPhoenixWhitelistAppDataProvider, H5Event h5Event) throws JSONException {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        String strFk0tr;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        Boolean boolValueOf = (archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null || (strFk0tr = mY3jRQ1ORKN.fk0tr()) == null) ? null : Boolean.valueOf(paytmPhoenixWhitelistAppDataProvider.isAppWhitelisted(strFk0tr));
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolValueOf, bool)) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "Not authorized!");
        }
        return Intrinsics.areEqual(boolValueOf, bool);
    }

    public final void rtsRj(H5Event h5Event, Activity activity, PhoenixAuthTokenProvider phoenixAuthTokenProvider) {
        Ni.MY3jR mY3jREszJ2B0a;
        JSONObject params = h5Event.getParams();
        Object objOpt = params != null ? params.opt(CJRWalletConstants.REQUEST_CODE) : null;
        Integer num = objOpt instanceof Integer ? (Integer) objOpt : null;
        int iIntValue = num != null ? num.intValue() : 56;
        Intent intentLogin = phoenixAuthTokenProvider.login(activity);
        if (intentLogin != null) {
            n84TFkA9(activity, h5Event, phoenixAuthTokenProvider);
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl == null || (mY3jREszJ2B0a = archServiceProviderImpl.eszJ2B0a()) == null) {
                return;
            }
            mY3jREszJ2B0a.yxejkub(intentLogin, iIntValue, "paytmAuthHandler");
        }
    }
}
