package com.paytmbank.paymentsBank;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.paytmbank.paymentsBank.listeners.IPaymentsBankListener;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class n extends net.one97.paytm.phoenix.core.AAnYcst {
    public Fi.RFQ3AA8 gmzPK;
    public H5Event njNibPNp;
    public Activity vo5p9AUA;
    public BroadcastReceiver xINpNt2d;
    public Context zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws JSONException {
            Activity activity = n.this.vo5p9AUA;
            if (activity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                activity = null;
            }
            String strRjljd6i = p497q7.LNd998w.rjljd6i(activity);
            n nVar = n.this;
            Intrinsics.checkNotNull(strRjljd6i);
            nVar.jAM6dcNA(strRjljd6i);
            n.this.rtsRj();
        }
    }

    public n() {
        super("bankChangeLanguage");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return false;
        }
        this.gmzPK = bridgeContext;
        this.njNibPNp = event;
        if (event.getActivity() == null) {
            return false;
        }
        Activity activity = event.getActivity();
        Intrinsics.checkNotNull(activity);
        this.vo5p9AUA = activity;
        Activity activity2 = null;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        this.zYD7SXW6 = activity.getBaseContext();
        mTWLV();
        IPaymentsBankListener implListener = PaymentsBankHelper.getImplListener();
        Activity activity3 = this.vo5p9AUA;
        if (activity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
        } else {
            activity2 = activity3;
        }
        implListener.openLanguageChangeActivity(activity2);
        return true;
    }

    public final void jAM6dcNA(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("languageCode", str);
        Fi.RFQ3AA8 rfq3aa8 = this.gmzPK;
        H5Event h5Event = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBridgeContext");
            rfq3aa8 = null;
        }
        H5Event h5Event2 = this.njNibPNp;
        if (h5Event2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ev");
        } else {
            h5Event = h5Event2;
        }
        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
    }

    public final void mTWLV() {
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new a();
        }
        Activity activity = this.vo5p9AUA;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(activity);
        BroadcastReceiver broadcastReceiver = this.xINpNt2d;
        Intrinsics.checkNotNull(broadcastReceiver);
        mY3jRAXYSYCVY.eLbhX59K(broadcastReceiver, new IntentFilter(p497q7.SFMiYa.ACTION_SET_LANGUAGE));
    }

    public final void rtsRj() {
        BroadcastReceiver broadcastReceiver = this.xINpNt2d;
        if (broadcastReceiver != null) {
            Activity activity = this.vo5p9AUA;
            if (activity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                activity = null;
            }
            aedbszp.MY3jR.aXYSYCVY(activity).osx7Pl0E(broadcastReceiver);
        }
    }
}
