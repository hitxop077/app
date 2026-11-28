package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Intent;
import java.util.Observable;
import java.util.Observer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.scanner.activity.PaySendActivityFastTag;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class FtRxP0tp extends net.one97.paytm.phoenix.core.AAnYcst {
    public static boolean zYD7SXW6;
    public Fi.RFQ3AA8 njNibPNp;
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public static final int gmzPK = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public FtRxP0tp() {
        super("paytmBarcodeScanner");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    private final void mTWLV(final H5Event h5Event) throws JSONException {
        boolean z10;
        int i10;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableOZ7qYn;
        Oi.AAnYcst aAnYcstOZ7qYn2;
        Observable observableOZ7qYn2;
        Ni.MY3jR mY3jREszJ2B0a;
        Activity activity = h5Event.getActivity();
        if (activity == null || !Intrinsics.areEqual(h5Event.getBridgeName(), "paytmBarcodeScanner")) {
            return;
        }
        JSONObject params = h5Event.getParams();
        if (zYD7SXW6) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.FORBIDDEN, "BarcodeScanHandler: Bridge is busy!");
            return;
        }
        int i11 = 4;
        if (params != null) {
            try {
                if (params.has("scannerType")) {
                    z10 = false;
                    if (params.get("scannerType") instanceof Integer) {
                        i10 = params.getInt("scannerType");
                    } else if (params.get("scannerType") instanceof String) {
                        i10 = Integer.parseInt(params.getString("scannerType"));
                    } else {
                        i10 = 4;
                        z10 = true;
                    }
                } else {
                    i10 = 4;
                    z10 = true;
                }
                if (i10 >= 1 || i10 > 4) {
                    i11 = i10;
                    z10 = true;
                } else {
                    i11 = i10;
                }
            } catch (Exception unused) {
            }
        } else {
            i10 = 4;
            z10 = true;
            if (i10 >= 1) {
            }
            i11 = i10;
            z10 = true;
        }
        if (z10) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Unable to open scanner!!");
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) PaySendActivityFastTag.class);
        intent.putExtra("is_from_H5", true);
        intent.putExtra("scannerType", i11);
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl != null && (mY3jREszJ2B0a = archServiceProviderImpl.eszJ2B0a()) != null) {
            mY3jREszJ2B0a.yxejkub(intent, 1017, "paytmBarcodeScanner");
        }
        zYD7SXW6 = true;
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 != null && (aAnYcstOZ7qYn2 = archServiceProviderImpl2.oZ7qYn()) != null && (observableOZ7qYn2 = aAnYcstOZ7qYn2.oZ7qYn()) != null) {
            observableOZ7qYn2.deleteObservers();
        }
        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
        if (archServiceProviderImpl3 == null || (aAnYcstOZ7qYn = archServiceProviderImpl3.oZ7qYn()) == null || (observableOZ7qYn = aAnYcstOZ7qYn.oZ7qYn()) == null) {
            return;
        }
        observableOZ7qYn.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.KpPYc30
            @Override // java.util.Observer
            public final void update(Observable observable, Object obj) throws JSONException {
                FtRxP0tp.rJCQt16(this.eszJ2B0a, h5Event, observable, obj);
            }
        });
    }

    public static final void rJCQt16(FtRxP0tp ftRxP0tp, H5Event h5Event, Observable observable, Object obj) throws JSONException {
        FtRxP0tp ftRxP0tp2;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableOZ7qYn;
        zYD7SXW6 = false;
        if (obj instanceof String) {
            ftRxP0tp.addDataInResult("success", Boolean.TRUE);
            ftRxP0tp.addDataInResult("value", obj);
            ftRxP0tp2 = ftRxP0tp;
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ftRxP0tp2, h5Event, null, false, 6, null);
        } else {
            ftRxP0tp2 = ftRxP0tp;
            ftRxP0tp2.sendCustomErrorMessage(h5Event, Fi.AAnYcst.FORBIDDEN, "Scan unsuccessful!");
        }
        Pi.MY3jR archServiceProviderImpl = ftRxP0tp2.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableOZ7qYn = aAnYcstOZ7qYn.oZ7qYn()) == null) {
            return;
        }
        observableOZ7qYn.deleteObservers();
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
        mTWLV(event);
        return true;
    }
}
