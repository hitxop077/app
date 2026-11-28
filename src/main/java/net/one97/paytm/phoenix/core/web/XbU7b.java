package net.one97.paytm.phoenix.core.web;

import android.webkit.WebView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.fragmented.Db8eU7XV;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b extends N1vNRFSd {
    public Boolean zigsCJW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(PhoenixLaunchAnalytics phoenixLaunchAnalytics, WebView webView, net.one97.paytm.phoenix.domainLayer.RFQ3AA8 phoenixContainerMediator, Ji.MY3jR phoenixWebViewLifecycle, Pi.MY3jR phoenixArchServiceProviderImpl) {
        super(phoenixLaunchAnalytics, webView, phoenixContainerMediator, phoenixWebViewLifecycle, phoenixArchServiceProviderImpl, null, 32, null);
        Intrinsics.checkNotNullParameter(phoenixLaunchAnalytics, "phoenixLaunchAnalytics");
        Intrinsics.checkNotNullParameter(phoenixContainerMediator, "phoenixContainerMediator");
        Intrinsics.checkNotNullParameter(phoenixWebViewLifecycle, "phoenixWebViewLifecycle");
        Intrinsics.checkNotNullParameter(phoenixArchServiceProviderImpl, "phoenixArchServiceProviderImpl");
        this.zigsCJW = uTIfLNK0().dhljW() ? Boolean.FALSE : null;
    }

    @Override // net.one97.paytm.phoenix.core.web.N1vNRFSd
    public void bsO5Vo(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (uTIfLNK0().dhljW()) {
            return;
        }
        super.bsO5Vo(url);
    }

    public final boolean f4bPf() {
        return super.rtsRj() && uTIfLNK0().dhljW() && Intrinsics.areEqual(this.zigsCJW, Boolean.FALSE);
    }

    public final void myMyVU() {
        String strSgXstV;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        Db8eU7XV.Companion companion = Db8eU7XV.INSTANCE;
        String strEszJ2B0a = companion.eszJ2B0a();
        boolean zRtsRj = super.rtsRj();
        WebView webViewRJCQt16 = rJCQt16();
        ycaGN.eszJ2B0a(strEszJ2B0a, "reloadLandingURL -  " + zRtsRj + " " + (webViewRJCQt16 != null ? Integer.valueOf(webViewRJCQt16.getProgress()) : null));
        if (!super.rtsRj() || rJCQt16() == null || (strSgXstV = uTIfLNK0().sgXstV()) == null || StringsKt.isBlank(strSgXstV)) {
            return;
        }
        ycaGN.eszJ2B0a(companion.eszJ2B0a(), "current page aborted");
        rJCQt16().stopLoading();
        rJCQt16().clearHistory();
        ycaGN.eszJ2B0a(companion.eszJ2B0a(), "actual reload starts now!");
        super.bsO5Vo(strSgXstV);
        d3penA(false);
        mTWLV().jAM6dcNA();
    }

    public final void sgXstV() {
        String strSgXstV = uTIfLNK0().sgXstV();
        if (strSgXstV == null || StringsKt.isBlank(strSgXstV)) {
            return;
        }
        super.bsO5Vo(strSgXstV);
        d3penA(true);
    }

    public final boolean ydGaB1bU(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!f4bPf()) {
            return false;
        }
        super.bsO5Vo(url);
        this.zigsCJW = Boolean.TRUE;
        return true;
    }
}
