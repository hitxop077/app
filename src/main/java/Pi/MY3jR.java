package Pi;

import Fi.RFQ3AA8;
import Oi.AAnYcst;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.phoenix.N1vNRFSd;
import net.one97.paytm.phoenix.manager.EventPubSubManager;
import net.one97.paytm.phoenix.util.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final int zPJpxWz = 8;
    public final EventPubSubManager aXYSYCVY;
    public ysf3a8.MY3jR dUI84;
    public final AAnYcst eLbhX59K;
    public final net.one97.paytm.phoenix.domainLayer.MY3jR eszJ2B0a;
    public final Ni.MY3jR ivfTYNl;
    public final RFQ3AA8 oZ7qYn;
    public final N1vNRFSd osx7Pl0E;
    public net.one97.paytm.phoenix.core.RFQ3AA8 rjljd6i;
    public final Oi.MY3jR zDWsfFRp;

    public MY3jR(net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator, EventPubSubManager eventPubSubManager, AAnYcst phoenixObservableHandler, Oi.MY3jR uiProvider, Ni.MY3jR activityRequestResult, N1vNRFSd containerAnalytics) {
        Intrinsics.checkNotNullParameter(phoenixContainerMediator, "phoenixContainerMediator");
        Intrinsics.checkNotNullParameter(phoenixObservableHandler, "phoenixObservableHandler");
        Intrinsics.checkNotNullParameter(uiProvider, "uiProvider");
        Intrinsics.checkNotNullParameter(activityRequestResult, "activityRequestResult");
        Intrinsics.checkNotNullParameter(containerAnalytics, "containerAnalytics");
        this.eszJ2B0a = phoenixContainerMediator;
        this.aXYSYCVY = eventPubSubManager;
        this.eLbhX59K = phoenixObservableHandler;
        this.zDWsfFRp = uiProvider;
        this.ivfTYNl = activityRequestResult;
        this.osx7Pl0E = containerAnalytics;
        this.oZ7qYn = new net.one97.paytm.phoenix.manager.RFQ3AA8(phoenixContainerMediator);
        this.rjljd6i = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a;
    }

    public RFQ3AA8 aXYSYCVY() {
        return this.oZ7qYn;
    }

    public final net.one97.paytm.phoenix.domainLayer.MY3jR dUI84() {
        return this.eszJ2B0a;
    }

    public N1vNRFSd eLbhX59K() {
        return this.osx7Pl0E;
    }

    public final Ni.MY3jR eszJ2B0a() {
        return this.ivfTYNl;
    }

    public Locale ivfTYNl() {
        Resources resources;
        Configuration configuration;
        Resources resources2;
        Configuration configuration2;
        if (W7Cnq5.eszJ2B0a.ivfTYNl()) {
            Context contextCa3iT = this.zDWsfFRp.ca3iT();
            if (contextCa3iT == null || (resources2 = contextCa3iT.getResources()) == null || (configuration2 = resources2.getConfiguration()) == null) {
                return null;
            }
            return configuration2.getLocales().get(0);
        }
        Context contextCa3iT2 = this.zDWsfFRp.ca3iT();
        if (contextCa3iT2 == null || (resources = contextCa3iT2.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return null;
        }
        return configuration.locale;
    }

    public final AAnYcst oZ7qYn() {
        return this.eLbhX59K;
    }

    public UjGBKKw osx7Pl0E() {
        return Q5YIo.aXYSYCVY();
    }

    public final Oi.MY3jR q1ORKN() {
        return this.zDWsfFRp;
    }

    public net.one97.paytm.phoenix.core.RFQ3AA8 qLLw0g() {
        return this.rjljd6i;
    }

    public EventPubSubManager rjljd6i() {
        return this.aXYSYCVY;
    }

    public final void uTIfLNK0(ysf3a8.MY3jR mY3jR) {
        this.dUI84 = mY3jR;
    }

    public UjGBKKw zDWsfFRp() {
        return Q5YIo.eszJ2B0a();
    }

    public final ysf3a8.MY3jR zPJpxWz() {
        return this.dUI84;
    }
}
