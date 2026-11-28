package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import java.util.Observable;
import java.util.Observer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAuthProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AfGFIA extends net.one97.paytm.phoenix.core.AAnYcst implements Si.NUIvmoc {
    public final String bBHqyf;
    public final String ca3iT;
    public final String dNE3s;
    public final String fdmP9GD;
    public int gmzPK;
    public final String i2VlO;
    public final String njNibPNp;
    public final String pz7TsV;
    public int vo5p9AUA;
    public final String vskcqLTQ;
    public final String xINpNt2d;
    public final String xnFvJEz;
    public final String zYD7SXW6;
    public final String zigsCJW;

    public AfGFIA() {
        super("paytmAddMoney");
        this.njNibPNp = "PaytmH5AddMoneyPlugin";
        this.zYD7SXW6 = "paytmLogin";
        this.xINpNt2d = "amount";
        this.fdmP9GD = "status";
        this.vskcqLTQ = "cancelled";
        this.pz7TsV = "Amount string not passed!";
        this.dNE3s = "Amount cannot be <= " + this.gmzPK + "!";
        this.i2VlO = "Amount is not numeric";
        this.zigsCJW = "Invalid Token";
        this.ca3iT = "No implementation found for 'PaytmH5AuthProvider'";
        this.bBHqyf = "Login Skipped";
        this.xnFvJEz = "user login failed";
    }

    public static final void bsO5Vo(AfGFIA afGFIA, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, Activity activity, double d10, Observable observable, Object obj) throws JSONException {
        AfGFIA afGFIA2;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableZDWsfFRp;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            if (rfq3aa8 != null) {
                rfq3aa8.dUI84(h5Event, -2, afGFIA.xnFvJEz);
            }
            afGFIA2 = afGFIA;
        } else {
            afGFIA2 = afGFIA;
            afGFIA2.rtsRj(activity, d10, h5Event, rfq3aa8);
        }
        Pi.MY3jR archServiceProviderImpl = afGFIA2.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableZDWsfFRp = aAnYcstOZ7qYn.zDWsfFRp()) == null) {
            return;
        }
        observableZDWsfFRp.deleteObservers();
    }

    public static final void c1pvtY(p497q7.JmXmcSi jmXmcSi, Activity activity, View view) {
        jmXmcSi.cancel();
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, activity, "paytmmp://login?screen=signOutLogin", null, null, 8, null);
    }

    public static final void oyaOvpOs(AfGFIA afGFIA, Activity activity, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, Observable observable, Object obj) throws JSONException {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableOZ7qYn;
        if (!(obj instanceof String)) {
            afGFIA.addDataInResult(afGFIA.fdmP9GD, afGFIA.vskcqLTQ);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(afGFIA, h5Event, null, false, 6, null);
        } else if (StringsKt.contains$default((CharSequence) obj, (CharSequence) "session_timeout", false, 2, (Object) null)) {
            int i10 = afGFIA.vo5p9AUA;
            if (i10 <= 0) {
                afGFIA.vo5p9AUA = i10 + 1;
                Si.VI3TfJlk vI3TfJlk = Si.VI3TfJlk.eszJ2B0a;
                vI3TfJlk.ivfTYNl(afGFIA);
                if (afGFIA.getH5BridgeContext() != null) {
                    vI3TfJlk.eLbhX59K(h5Event, activity, afGFIA.getArchServiceProviderImpl());
                    return;
                }
                return;
            }
            afGFIA.sMxPLer(activity);
            if (rfq3aa8 != null) {
                rfq3aa8.dUI84(h5Event, -13, afGFIA.zigsCJW);
            }
        } else {
            afGFIA.addDataInResult(afGFIA.fdmP9GD, obj);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(afGFIA, h5Event, null, false, 6, null);
        }
        Pi.MY3jR archServiceProviderImpl = afGFIA.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableOZ7qYn = aAnYcstOZ7qYn.oZ7qYn()) == null) {
            return;
        }
        observableOZ7qYn.deleteObservers();
    }

    private final void sMxPLer(final Activity activity) {
        p227hc.LNd998w.rtsRj(activity, false);
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(activity);
        jmXmcSi.setTitle("Session Time Out");
        jmXmcSi.zDWsfFRp("You've been logged out of Paytm. Don't worry, just login again to continue");
        jmXmcSi.setCancelable(false);
        jmXmcSi.eLbhX59K(-3, "OK", new View.OnClickListener() { // from class: net.one97.paytm.phoenix.plugin.Qq2TyU2J
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AfGFIA.c1pvtY(jmXmcSi, activity, view);
            }
        });
        jmXmcSi.show();
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        this.vo5p9AUA = 0;
        return jAM6dcNA(event, bridgeContext);
    }

    public final boolean jAM6dcNA(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        Activity activity = h5Event.getActivity();
        if (activity == null) {
            return false;
        }
        JSONObject params = h5Event.getParams();
        String strOptString = params != null ? params.optString(this.xINpNt2d, null) : null;
        Double doubleOrNull = strOptString != null ? StringsKt.toDoubleOrNull(strOptString) : null;
        if (doubleOrNull == null) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.pz7TsV);
            return false;
        }
        if (doubleOrNull.doubleValue() <= this.gmzPK) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, this.dNE3s);
            return false;
        }
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(activity);
        if (strZDWsfFRp == null || strZDWsfFRp.length() == 0) {
            n84TFkA9(h5Event, rfq3aa8, doubleOrNull.doubleValue());
            return true;
        }
        rtsRj(activity, doubleOrNull.doubleValue(), h5Event, rfq3aa8);
        return true;
    }

    @Override // Si.NUIvmoc
    public void lJEvO(H5Event event, Activity activity, Pi.MY3jR mY3jR) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (mY3jR != null) {
            jAM6dcNA(event, mY3jR.aXYSYCVY());
        }
    }

    public final void n84TFkA9(final H5Event h5Event, final Fi.RFQ3AA8 rfq3aa8, final double d10) throws JSONException {
        final AfGFIA afGFIA;
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableZDWsfFRp;
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAuthProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAuthProvider phoenixAuthProvider = (PhoenixAuthProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAuthProvider == null) {
            sendError(h5Event, Fi.AAnYcst.FORBIDDEN, this.ca3iT);
            return;
        }
        final Activity activity = h5Event.getActivity();
        Intent intentLogin = phoenixAuthProvider.login(activity, null);
        if (intentLogin == null || activity == null) {
            return;
        }
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableZDWsfFRp = aAnYcstOZ7qYn.zDWsfFRp()) == null) {
            afGFIA = this;
        } else {
            afGFIA = this;
            observableZDWsfFRp.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.ZKBAd
                @Override // java.util.Observer
                public final void update(Observable observable, Object obj) throws JSONException {
                    AfGFIA.bsO5Vo(this.eszJ2B0a, rfq3aa8, h5Event, activity, d10, observable, obj);
                }
            });
        }
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 == null || (mY3jREszJ2B0a = archServiceProviderImpl2.eszJ2B0a()) == null) {
            return;
        }
        mY3jREszJ2B0a.yxejkub(intentLogin, 567, afGFIA.zYD7SXW6);
    }

    public final void rtsRj(final Activity activity, double d10, final H5Event h5Event, final Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableOZ7qYn;
        try {
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            net.one97.paytm.deeplink.UjGBKKw.eszJ2B0a(activity, d10, archServiceProviderImpl != null ? archServiceProviderImpl.eszJ2B0a() : null);
        } catch (Exception e10) {
            e10.getMessage();
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.i2VlO);
        }
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 == null || (aAnYcstOZ7qYn = archServiceProviderImpl2.oZ7qYn()) == null || (observableOZ7qYn = aAnYcstOZ7qYn.oZ7qYn()) == null) {
            return;
        }
        observableOZ7qYn.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.EY5bX
            @Override // java.util.Observer
            public final void update(Observable observable, Object obj) throws JSONException {
                AfGFIA.oyaOvpOs(this.eszJ2B0a, activity, rfq3aa8, h5Event, observable, obj);
            }
        });
    }

    @Override // Si.NUIvmoc
    public void um2Aw(H5Event event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        sendCustomErrorMessage(event, Fi.AAnYcst.UNKNOWN_ERROR, this.bBHqyf);
    }
}
