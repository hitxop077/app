package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Observable;
import java.util.Observer;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PaytmPhoenixWhitelistAppDataProvider;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.provider.PhoenixAuthProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class I8loLBkM extends net.one97.paytm.phoenix.core.AAnYcst {
    public I8loLBkM() {
        super("paytmSessionExpired", "paytmLogin", "paytmFetchAuthToken", "paytmLogout");
    }

    public static final void rJCQt16(I8loLBkM i8loLBkM, H5Event h5Event, Observable observable, Object obj) throws JSONException {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableZDWsfFRp;
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(obj, bool)) {
            i8loLBkM.addDataInResult("success", bool);
        } else if (obj != null) {
            i8loLBkM.addDataInResult("success", obj);
        } else {
            i8loLBkM.addDataInResult("success", Boolean.TRUE);
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(i8loLBkM, h5Event, null, false, 6, null);
        Pi.MY3jR archServiceProviderImpl = i8loLBkM.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableZDWsfFRp = aAnYcstOZ7qYn.zDWsfFRp()) == null) {
            return;
        }
        observableZDWsfFRp.deleteObservers();
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return false;
        }
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAuthProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAuthProvider phoenixAuthProvider = (PhoenixAuthProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAuthProvider == null) {
            sendError(event, Fi.AAnYcst.FORBIDDEN, "No Implementation found for 'AuthProvider'");
            return false;
        }
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return false;
        }
        return mTWLV(event, phoenixAuthProvider, containerActivity);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean mTWLV(final H5Event h5Event, PhoenixAuthProvider phoenixAuthProvider, Activity activity) throws JSONException {
        boolean z10;
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableZDWsfFRp;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        String strFk0tr;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN2;
        String strFk0tr2;
        JSONObject params = h5Event.getParams();
        String action$phoenix_release = h5Event.getAction$phoenix_release();
        boolValueOf = null;
        Boolean boolValueOf = null;
        Object objOpt = params != null ? params.opt(CJRWalletConstants.REQUEST_CODE) : null;
        Integer num = objOpt instanceof Integer ? (Integer) objOpt : null;
        int iIntValue = num != null ? num.intValue() : 56;
        HashMap<String, Object> map = new HashMap<>(1);
        if (params != null) {
            Iterator<String> itKeys = params.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, params.opt(next));
            }
        }
        if (params != null) {
            try {
                z10 = params.getBoolean("logoutAllDevices");
            } catch (Exception e10) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixAuthPlugin", String.valueOf(e10.getMessage()));
                z10 = false;
            }
        } else {
            z10 = false;
        }
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PaytmPhoenixWhitelistAppDataProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PaytmPhoenixWhitelistAppDataProvider paytmPhoenixWhitelistAppDataProvider = (PaytmPhoenixWhitelistAppDataProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (action$phoenix_release != null) {
            String str = "";
            switch (action$phoenix_release.hashCode()) {
                case -567028024:
                    if (action$phoenix_release.equals("paytmLogin")) {
                        Intent intentLogin = phoenixAuthProvider != null ? phoenixAuthProvider.login(activity, map) : null;
                        if (intentLogin == null) {
                            return true;
                        }
                        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
                        if (archServiceProviderImpl != null && (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) != null && (observableZDWsfFRp = aAnYcstOZ7qYn.zDWsfFRp()) != null) {
                            observableZDWsfFRp.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.EzDLb
                                @Override // java.util.Observer
                                public final void update(Observable observable, Object obj) throws JSONException {
                                    I8loLBkM.rJCQt16(this.eszJ2B0a, h5Event, observable, obj);
                                }
                            });
                        }
                        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
                        if (archServiceProviderImpl2 == null || (mY3jREszJ2B0a = archServiceProviderImpl2.eszJ2B0a()) == null) {
                            return true;
                        }
                        mY3jREszJ2B0a.yxejkub(intentLogin, iIntValue, action$phoenix_release);
                        return true;
                    }
                    break;
                case -397993461:
                    if (action$phoenix_release.equals("paytmLogout")) {
                        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
                        if (archServiceProviderImpl3 != null && (mY3jRDUI84 = archServiceProviderImpl3.dUI84()) != null && (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) != null && (strFk0tr = mY3jRQ1ORKN.fk0tr()) != null) {
                            str = strFk0tr;
                        }
                        map.put("aId=", str);
                        if (z10) {
                            if (phoenixAuthProvider != null) {
                                boolValueOf = Boolean.valueOf(phoenixAuthProvider.logoutAllDevices(activity, map));
                            }
                        } else if (phoenixAuthProvider != null) {
                            boolValueOf = Boolean.valueOf(phoenixAuthProvider.logout(activity, map));
                        }
                        if (boolValueOf == null) {
                            return false;
                        }
                        if (boolValueOf.booleanValue()) {
                            addDataInResult("success", Boolean.TRUE);
                            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
                            return true;
                        }
                        sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "cannot logout");
                    }
                    break;
                case -293618896:
                    if (action$phoenix_release.equals("paytmSessionExpired")) {
                        Boolean boolValueOf2 = phoenixAuthProvider != null ? Boolean.valueOf(phoenixAuthProvider.sessionExpired(activity, map)) : null;
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(boolValueOf2, bool)) {
                            addDataInResult("success", bool);
                            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
                            return true;
                        }
                        sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "cannot expire session");
                    }
                    break;
                case 128267032:
                    if (action$phoenix_release.equals("paytmFetchAuthToken")) {
                        PhoenixAuthProvider.AuthData authDataProvideAuthToken = phoenixAuthProvider != null ? phoenixAuthProvider.provideAuthToken(activity) : null;
                        Pi.MY3jR archServiceProviderImpl4 = getArchServiceProviderImpl();
                        if (archServiceProviderImpl4 != null && (mY3jRDUI85 = archServiceProviderImpl4.dUI84()) != null && (mY3jRQ1ORKN2 = mY3jRDUI85.q1ORKN()) != null && (strFk0tr2 = mY3jRQ1ORKN2.fk0tr()) != null) {
                            str = strFk0tr2;
                        }
                        if (authDataProvideAuthToken == null || paytmPhoenixWhitelistAppDataProvider == null) {
                            sendError(h5Event, Fi.AAnYcst.NOT_FOUND, "Not found");
                        } else {
                            boolean zIsAppWhitelisted = paytmPhoenixWhitelistAppDataProvider.isAppWhitelisted(str);
                            PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAppUtilityProvider.class.getName());
                            byte b10 = (phoenixAppUtilityProvider == null || phoenixAppUtilityProvider.isUserSignedIn(activity)) ? false : true;
                            if (!zIsAppWhitelisted) {
                                addDataInResult("success", Boolean.FALSE);
                                addDataInResult(AddMoneyConstants.THIRD_PARTY_ERROR, Integer.valueOf(Fi.AAnYcst.INVALID_PARAM.ordinal()));
                                addDataInResult("message", "Not authorized!");
                                sendSuccessResult(h5Event, null, true);
                            } else {
                                if (b10 != true) {
                                    addDataInResult("success", Boolean.TRUE);
                                    addDataInResult("data", String.valueOf(authDataProvideAuthToken.getAuthToken()));
                                    addDataInResult("authorization", String.valueOf(authDataProvideAuthToken.getAuthorizationValue()));
                                    addDataInResult(p497q7.SFMiYa.KEY_WALLET_TOKEN, String.valueOf(authDataProvideAuthToken.getWalletToken()));
                                    sendSuccessResult(h5Event, null, true);
                                    return true;
                                }
                                addDataInResult("success", Boolean.FALSE);
                                addDataInResult(AddMoneyConstants.THIRD_PARTY_ERROR, Integer.valueOf(Fi.AAnYcst.INVALID_PARAM.ordinal()));
                                addDataInResult("message", "No sso token!");
                                sendSuccessResult(h5Event, null, true);
                            }
                        }
                    }
                    break;
            }
        }
        return false;
    }
}
