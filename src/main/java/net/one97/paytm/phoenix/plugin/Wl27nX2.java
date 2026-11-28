package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.AlertDialogDetails;
import net.one97.paytm.phoenix.data.ToastDetails;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class Wl27nX2 extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final Unit n84TFkA9(Wl27nX2 wl27nX2, H5Event h5Event) throws JSONException {
        wl27nX2.addDataInResult("ok", Boolean.FALSE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(wl27nX2, h5Event, null, true, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(Wl27nX2 wl27nX2, H5Event h5Event) throws JSONException {
        wl27nX2.addDataInResult("ok", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(wl27nX2, h5Event, null, true, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(Wl27nX2 wl27nX2, H5Event h5Event) throws JSONException {
        wl27nX2.addDataInResult("index", 0);
        wl27nX2.addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(wl27nX2, h5Event, null, true, 2, null);
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event) || (containerActivity = getContainerActivity()) == null) {
            return false;
        }
        return jAM6dcNA(event, containerActivity);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean jAM6dcNA(final H5Event h5Event, Activity activity) throws JSONException {
        String action$phoenix_release = h5Event.getAction$phoenix_release();
        if (action$phoenix_release != null) {
            Unit unit = null;
            unit = null;
            switch (action$phoenix_release.hashCode()) {
                case -559645306:
                    if (action$phoenix_release.equals("paytmToast")) {
                        JSONObject params = h5Event.getParams();
                        String strOptString = params != null ? params.optString("message") : null;
                        String strOptString2 = params != null ? params.optString("isShort") : null;
                        if (strOptString == null || StringsKt.isBlank(strOptString)) {
                            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
                            return false;
                        }
                        if (strOptString2 == null || StringsKt.isBlank(strOptString2)) {
                            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.NOT_FOUND, null, 4, null);
                            return false;
                        }
                        if (strOptString2 != null) {
                            if (StringsKt.equals(strOptString2, "true", true)) {
                                net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator = getPhoenixContainerMediator();
                                if (phoenixContainerMediator != null) {
                                    phoenixContainerMediator.eImdmIyv(new ToastDetails(strOptString != null ? strOptString : "", 0));
                                    unit = Unit.INSTANCE;
                                }
                            } else {
                                if (!StringsKt.equals(strOptString2, SDKConstants.FALSE, true)) {
                                    net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.NOT_FOUND, null, 4, null);
                                    return false;
                                }
                                net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator2 = getPhoenixContainerMediator();
                                if (phoenixContainerMediator2 != null) {
                                    phoenixContainerMediator2.eImdmIyv(new ToastDetails(strOptString != null ? strOptString : "", 1));
                                    unit = Unit.INSTANCE;
                                }
                            }
                            if (unit != null) {
                                addDataInResult("success", Boolean.TRUE);
                                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
                            }
                            break;
                        }
                        net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.NOT_FOUND, null, 4, null);
                        return false;
                    }
                    break;
                case 92899676:
                    if (action$phoenix_release.equals("alert")) {
                        JSONObject params2 = h5Event.getParams();
                        String strOptString3 = params2 != null ? params2.optString("title") : null;
                        String strOptString4 = params2 != null ? params2.optString("message") : null;
                        String strOptString5 = params2 != null ? params2.optString("button") : null;
                        if ((strOptString3 == null || StringsKt.isBlank(strOptString3)) && ((strOptString4 == null || StringsKt.isBlank(strOptString4)) && (strOptString5 == null || StringsKt.isBlank(strOptString5)))) {
                            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
                            return false;
                        }
                        if (strOptString5 == null || StringsKt.isBlank(strOptString5)) {
                            strOptString5 = "YES";
                        }
                        net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator3 = getPhoenixContainerMediator();
                        if (phoenixContainerMediator3 != null) {
                            phoenixContainerMediator3.z3luKc(new AlertDialogDetails(strOptString3 == null ? "" : strOptString3, strOptString4 == null ? "" : strOptString4, strOptString5 == null ? "YES" : strOptString5, null, false, false, new Function0() { // from class: net.one97.paytm.phoenix.plugin.MkXy0K3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Wl27nX2.rtsRj(this.njNibPNp, h5Event);
                                }
                            }, false, null, null, 936, null));
                        }
                    }
                    break;
                case 110532135:
                    if (action$phoenix_release.equals("toast")) {
                        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.ivfTYNl("PhoenixShowToastPlugin", "handleEvent");
                        addDataInResult("key1", "value1");
                        addDataInResult("key2", Long.valueOf(System.currentTimeMillis()));
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
                    }
                    break;
                case 951117504:
                    if (action$phoenix_release.equals("confirm")) {
                        JSONObject params3 = h5Event.getParams();
                        String strOptString6 = params3 != null ? params3.optString("title") : null;
                        String strOptString7 = params3 != null ? params3.optString("message") : null;
                        String strOptString8 = params3 != null ? params3.optString("okButton") : null;
                        String strOptString9 = params3 != null ? params3.optString("cancelButton") : null;
                        if ((strOptString6 == null || StringsKt.isBlank(strOptString6)) && ((strOptString7 == null || StringsKt.isBlank(strOptString7)) && ((strOptString8 == null || StringsKt.isBlank(strOptString8)) && (strOptString9 == null || StringsKt.isBlank(strOptString9))))) {
                            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
                            return false;
                        }
                        if (strOptString8 == null || StringsKt.isBlank(strOptString8)) {
                            strOptString8 = "YES";
                        }
                        if (strOptString9 == null || StringsKt.isBlank(strOptString9)) {
                            strOptString9 = "Cancel";
                        }
                        net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator4 = getPhoenixContainerMediator();
                        if (phoenixContainerMediator4 != null) {
                            phoenixContainerMediator4.z3luKc(new AlertDialogDetails(strOptString6 == null ? "" : strOptString6, strOptString7 == null ? "" : strOptString7, strOptString8 == null ? "YES" : strOptString8, strOptString9 == null ? "Cancel" : strOptString9, false, false, new Function0() { // from class: net.one97.paytm.phoenix.plugin.B7jyquGm
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Wl27nX2.oyaOvpOs(this.njNibPNp, h5Event);
                                }
                            }, true, new Function0() { // from class: net.one97.paytm.phoenix.plugin.IGWlX
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Wl27nX2.n84TFkA9(this.njNibPNp, h5Event);
                                }
                            }, null, 544, null));
                        }
                    }
                    break;
            }
        }
        return true;
    }

    public Wl27nX2() {
        super("alert", jGfEYZZVjlBl.QwII, "toast", "paytmToast");
    }
}
