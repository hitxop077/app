package Si;

import android.app.Activity;
import java.util.Observable;
import java.util.Observer;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAuthTokenProvider;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VI3TfJlk {
    public static NUIvmoc aXYSYCVY;
    public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();
    public static final int eLbhX59K = 8;

    public static final void zDWsfFRp(Pi.MY3jR mY3jR, H5Event h5Event, Activity activity, Observable observable, Object obj) {
        mY3jR.oZ7qYn().zDWsfFRp().deleteObservers();
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            NUIvmoc nUIvmoc = aXYSYCVY;
            if (nUIvmoc != null) {
                nUIvmoc.um2Aw(h5Event);
                return;
            }
            return;
        }
        NUIvmoc nUIvmoc2 = aXYSYCVY;
        if (nUIvmoc2 != null) {
            nUIvmoc2.lJEvO(h5Event, activity, mY3jR);
        }
    }

    public final NUIvmoc aXYSYCVY() {
        return aXYSYCVY;
    }

    public final void eLbhX59K(final H5Event event, final Activity activity, final Pi.MY3jR mY3jR) {
        Oi.MY3jR mY3jRQ1ORKN;
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableZDWsfFRp;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(activity, "activity");
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String bridgeName = event.getBridgeName();
        if (bridgeName == null) {
            bridgeName = "";
        }
        ycaGN.eszJ2B0a(bridgeName, " retry called");
        if (mY3jR != null && (aAnYcstOZ7qYn = mY3jR.oZ7qYn()) != null && (observableZDWsfFRp = aAnYcstOZ7qYn.zDWsfFRp()) != null) {
            observableZDWsfFRp.addObserver(new Observer() { // from class: Si.U080F
                @Override // java.util.Observer
                public final void update(Observable observable, Object obj) {
                    VI3TfJlk.zDWsfFRp(mY3jR, event, activity, observable, obj);
                }
            });
        }
        if (mY3jR != null && (mY3jREszJ2B0a = mY3jR.eszJ2B0a()) != null) {
            mY3jREszJ2B0a.eszJ2B0a(56, "paytmAuthHandler");
        }
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAuthTokenProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAuthTokenProvider phoenixAuthTokenProvider = (PhoenixAuthTokenProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (mY3jR == null || (mY3jRQ1ORKN = mY3jR.q1ORKN()) == null || phoenixAuthTokenProvider == null) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84 = mY3jR.dUI84();
        phoenixAuthTokenProvider.refreshToken(mY3jRQ1ORKN, 56, Gyx10a.eszJ2B0a(event, bool, mY3jRDUI84 != null ? mY3jRDUI84.q1ORKN() : null));
    }

    public final void ivfTYNl(NUIvmoc nUIvmoc) {
        aXYSYCVY = nUIvmoc;
    }
}
