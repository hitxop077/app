package net.one97.paytm.phoenix.plugin;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.fragment.app.FragmentActivity;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.NetworkBindingFunc;
import net.one97.paytm.phoenix.provider.PaytmPhoenixWhitelistAppDataProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class WNxFDvX extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public WNxFDvX() {
        super("paytmSwitchMobileNetwork");
    }

    public static final Unit mTWLV(String str, WNxFDvX wNxFDvX, H5Event h5Event, boolean z10) throws JSONException {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("NwCellSw", "[legacyBridge] container bind result success=" + z10 + " func=" + str);
        wNxFDvX.addDataInResult("success", Boolean.valueOf(z10));
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(wNxFDvX, h5Event, null, false, 6, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:53:0x0115  */
    /* JADX WARN: Code duplicated, block: B:55:0x0122  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(final H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        String strFk0tr;
        final String lowerCase;
        NetworkBindingFunc networkBindingFunc;
        net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator;
        String strOptString;
        String string;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event) || !isValidUIContext(event)) {
            return false;
        }
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null || (strFk0tr = mY3jRQ1ORKN.fk0tr()) == null) {
            strFk0tr = "";
        }
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("NwCellSw", "[legacyBridge] paytmSwitchMobileNetwork appUniqueId=" + strFk0tr);
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PaytmPhoenixWhitelistAppDataProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PaytmPhoenixWhitelistAppDataProvider paytmPhoenixWhitelistAppDataProvider = (PaytmPhoenixWhitelistAppDataProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (paytmPhoenixWhitelistAppDataProvider == null) {
            ycaGN.dUI84("NwCellSw", "[legacyBridge] forbidden: PaytmPhoenixWhitelistAppDataProvider missing");
            sendCustomErrorMessage(event, Fi.AAnYcst.FORBIDDEN, "No Implementation found for PaytmPhoenixWhitelistAppDataProvider");
            return false;
        }
        if (!paytmPhoenixWhitelistAppDataProvider.isAppWhitelistedForSwitchMobileNetwork(strFk0tr)) {
            ycaGN.dUI84("NwCellSw", "[legacyBridge] forbidden: app not whitelisted appUniqueId=" + strFk0tr);
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, event, Fi.AAnYcst.FORBIDDEN, null, 4, null);
            return false;
        }
        JSONObject params = event.getParams();
        if (params == null || (strOptString = params.optString("func")) == null || (string = StringsKt.trim((CharSequence) strOptString).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -892481550) {
                if (iHashCode != -889473228) {
                    if (Intrinsics.areEqual(lowerCase, "switch")) {
                        networkBindingFunc = NetworkBindingFunc.SWITCH;
                    } else {
                        networkBindingFunc = NetworkBindingFunc.CLEAR;
                    }
                    ycaGN.eszJ2B0a("NwCellSw", "[legacyBridge] func=" + lowerCase + " -> process bind path (bindProcessToNetwork); posting to Activity/Fragment");
                    phoenixContainerMediator = getPhoenixContainerMediator();
                    if (phoenixContainerMediator == null) {
                        phoenixContainerMediator.rjljd6i(networkBindingFunc, new Function1() { // from class: net.one97.paytm.phoenix.plugin.PmBelf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WNxFDvX.mTWLV(lowerCase, this, event, ((Boolean) obj).booleanValue());
                            }
                        });
                        return true;
                    }
                    ycaGN.dUI84("NwCellSw", "[legacyBridge] mediator null; cannot bind");
                    sendCustomErrorMessage(event, Fi.AAnYcst.NOT_FOUND, "Container mediator not available");
                    return false;
                }
                if (Intrinsics.areEqual(lowerCase, "switch")) {
                    networkBindingFunc = NetworkBindingFunc.SWITCH;
                } else {
                    networkBindingFunc = NetworkBindingFunc.CLEAR;
                }
                ycaGN.eszJ2B0a("NwCellSw", "[legacyBridge] func=" + lowerCase + " -> process bind path (bindProcessToNetwork); posting to Activity/Fragment");
                phoenixContainerMediator = getPhoenixContainerMediator();
                if (phoenixContainerMediator == null) {
                    phoenixContainerMediator.rjljd6i(networkBindingFunc, new Function1() { // from class: net.one97.paytm.phoenix.plugin.PmBelf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WNxFDvX.mTWLV(lowerCase, this, event, ((Boolean) obj).booleanValue());
                        }
                    });
                    return true;
                }
                ycaGN.dUI84("NwCellSw", "[legacyBridge] mediator null; cannot bind");
                sendCustomErrorMessage(event, Fi.AAnYcst.NOT_FOUND, "Container mediator not available");
                return false;
            }
            if (lowerCase.equals("status")) {
                ycaGN.eszJ2B0a("NwCellSw", "[legacyBridge] func=status query process binding");
                rJCQt16(event);
                return true;
            }
        }
        ycaGN.dUI84("NwCellSw", "[legacyBridge] invalid func=" + lowerCase);
        ycaGN.eszJ2B0a("PhoenixSwitchMobileNetwork", "handleEvent: invalid func=" + lowerCase);
        sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, "func key is not passed or invalid");
        return false;
    }

    public final void rJCQt16(H5Event h5Event) throws JSONException {
        Context applicationContext;
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null || (applicationContext = containerActivity.getApplicationContext()) == null) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.NOT_FOUND, "Context not available");
            return;
        }
        if (!net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.zDWsfFRp()) {
            addDataInResult("bound", Boolean.FALSE);
            addDataInResult("transport", "default");
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
            return;
        }
        Object systemService = applicationContext.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null) {
            addDataInResult("bound", Boolean.FALSE);
            addDataInResult("transport", "default");
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
            return;
        }
        Network boundNetworkForProcess = connectivityManager.getBoundNetworkForProcess();
        if (boundNetworkForProcess == null) {
            addDataInResult("bound", Boolean.FALSE);
            addDataInResult("transport", "default");
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
            return;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(boundNetworkForProcess);
        String str = StateTabSnapshotBuilder.GROUP_OTHER;
        if (networkCapabilities == null) {
            addDataInResult("bound", Boolean.TRUE);
            addDataInResult("transport", StateTabSnapshotBuilder.GROUP_OTHER);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
            return;
        }
        if (networkCapabilities.hasTransport(0)) {
            str = "cellular";
        } else if (networkCapabilities.hasTransport(1)) {
            str = "wifi";
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("NwCellSw", "[legacyBridge] status bound=true transport=" + str + " network=" + boundNetworkForProcess);
        addDataInResult("bound", Boolean.TRUE);
        addDataInResult("transport", str);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
    }
}
