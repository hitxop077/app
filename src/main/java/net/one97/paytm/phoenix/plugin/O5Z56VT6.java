package net.one97.paytm.phoenix.plugin;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.H5PartnerAppsDataProvider;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class O5Z56VT6 extends net.one97.paytm.phoenix.core.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements H5PartnerAppsDataProvider.H5PartnerAppsDataProviderCallback {
        public final /* synthetic */ H5Event aXYSYCVY;

        public MY3jR(H5Event h5Event) {
            this.aXYSYCVY = h5Event;
        }

        public static final void eLbhX59K(String str, O5Z56VT6 o5z56vt6, H5Event h5Event) throws JSONException {
            if (str == null) {
                o5z56vt6.sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "");
            } else {
                try {
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(o5z56vt6, h5Event, str, false, 4, null);
                } catch (Exception unused) {
                }
            }
        }

        public static final void zDWsfFRp(O5Z56VT6 o5z56vt6, H5Event h5Event) throws JSONException {
            o5z56vt6.sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "");
        }

        @Override // net.one97.paytm.phoenix.provider.H5PartnerAppsDataProvider.H5PartnerAppsDataProviderCallback
        public void onAppUrlFetched(final String str) {
            Handler handler = new Handler(Looper.getMainLooper());
            final O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
            final H5Event h5Event = this.aXYSYCVY;
            handler.post(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.Gyx10a
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    O5Z56VT6.MY3jR.eLbhX59K(str, o5z56vt6, h5Event);
                }
            });
        }

        @Override // net.one97.paytm.phoenix.provider.H5PartnerAppsDataProvider.H5PartnerAppsDataProviderCallback
        public void onError(String str) {
            Handler handler = new Handler(Looper.getMainLooper());
            final O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
            final H5Event h5Event = this.aXYSYCVY;
            handler.post(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.NUIvmoc
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    O5Z56VT6.MY3jR.zDWsfFRp(o5z56vt6, h5Event);
                }
            });
        }
    }

    public O5Z56VT6() {
        super("paytmFetchPartnersAppData");
    }

    public static final Unit mTWLV(FragmentActivity fragmentActivity, O5Z56VT6 o5z56vt6, H5Event h5Event) {
        H5PartnerAppsDataProvider.getPartnerData(fragmentActivity, o5z56vt6.new MY3jR(h5Event));
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(final H5Event event, Fi.RFQ3AA8 bridgeContext) {
        final FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext) || (containerActivity = getContainerActivity()) == null) {
            return true;
        }
        ThreadsKt.thread$default(true, false, null, null, 0, new Function0() { // from class: net.one97.paytm.phoenix.plugin.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.mTWLV(containerActivity, this, event);
            }
        }, 30, null);
        return true;
    }
}
