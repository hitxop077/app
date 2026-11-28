package net.one97.paytm.phoenix.domainLayer;

import Yi.O5Z56VT6;
import android.os.Bundle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.data.PhoenixLoaderUIConfig;
import net.one97.paytm.phoenix.data.PhoenixTitleBarPluginEvent;
import net.one97.paytm.phoenix.plugin.W7Cnq5;
import net.one97.paytm.phoenix.provider.EventPubSubProvider;
import net.one97.paytm.phoenix.provider.FetchValuesForKeysProvider;
import net.one97.paytm.phoenix.util.YcaGN;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 extends AAnYcst implements net.one97.paytm.phoenix.domainLayer.MY3jR {
    public static final MY3jR gbFHS2 = new MY3jR(null);
    public static final int supclA = 8;
    public final Xi.LNd998w baBvqf;
    public final XbU7b oFBLnx7;
    public final O5Z56VT6 pXVfQS;
    public final N1vNRFSd zlPyDfl;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RFQ3AA8(O5Z56VT6 o5z56vt6, Xi.LNd998w lNd998w, QLaNltKD qLaNltKD, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(o5z56vt6, (i10 & 2) != 0 ? Xi.LNd998w.eszJ2B0a : lNd998w, qLaNltKD);
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public void aXYSYCVY(PhoenixTitleBarPluginEvent titleBarEvent) {
        Intrinsics.checkNotNullParameter(titleBarEvent, "titleBarEvent");
        this.oFBLnx7.eLbhX59K(titleBarEvent);
    }

    public final void bJd1xA(String str) {
        this.pXVfQS.gGesuy64().ixFdeR(str);
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public FetchValuesForKeysProvider bsO5Vo() {
        Xi.LNd998w lNd998w = Xi.LNd998w.eszJ2B0a;
        String name = FetchValuesForKeysProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return (FetchValuesForKeysProvider) lNd998w.eszJ2B0a(name, this.pXVfQS.gGesuy64().ydGaB1bU());
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public void c1pvtY(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            EventPubSubProvider eventPubSubProvider = (EventPubSubProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(EventPubSubProvider.class.getName());
            if (eventPubSubProvider == null) {
                return;
            }
            O5Z56VT6.MY3jR mY3jRQ1ORKN = q1ORKN();
            eventPubSubProvider.publishLandingPageLoadedEvent(mY3jRQ1ORKN.fk0tr(), mY3jRQ1ORKN.sgXstV(), str);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            String message = thM432exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "publishLandingPageLoadedEvent failed";
            }
            ycaGN.aXYSYCVY("PhxMediator", message);
        }
    }

    public final void cSo0B(boolean z10) {
        this.pXVfQS.gGesuy64().wzitIAJ8(z10);
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public void dUI84(W7Cnq5 w7Cnq5) {
        this.pXVfQS.eS7gMnr(w7Cnq5);
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public void eLbhX59K(PhoenixLoaderUIConfig loaderUIConfig) {
        Intrinsics.checkNotNullParameter(loaderUIConfig, "loaderUIConfig");
        oZ7qYn().oyaOvpOs(loaderUIConfig);
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public void egsKh() {
        oZ7qYn().bsO5Vo();
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public void eszJ2B0a(boolean z10) {
        this.pXVfQS.dSqtT(z10);
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public void f4bPf() {
        this.pXVfQS.r5PETn().mK94T();
    }

    public final String gGesuy64() {
        return this.pXVfQS.gGesuy64().ydGaB1bU();
    }

    public final PhoenixLaunchAnalytics jwHWK() {
        return this.pXVfQS.r5PETn();
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public void n84TFkA9(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.pXVfQS.gGesuy64().pjLCAo(url);
    }

    public void nZaGFW(boolean z10) {
        this.pXVfQS.akPTh9t(z10);
    }

    public final void o2Yc6s8(boolean z10) {
        this.pXVfQS.pCNha(z10);
    }

    public final Bundle oG3PNj() {
        return this.pXVfQS.cn2fu();
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public N1vNRFSd oZ7qYn() {
        return this.zlPyDfl;
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public void osx7Pl0E(boolean z10) {
        q1ORKN().bYzRfh(z10);
        super.sgCXktTD(z10);
    }

    public void pfHToxF(Integer num) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            EventPubSubProvider eventPubSubProvider = (EventPubSubProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(EventPubSubProvider.class.getName());
            if (eventPubSubProvider == null) {
                return;
            }
            O5Z56VT6.MY3jR mY3jRQ1ORKN = q1ORKN();
            eventPubSubProvider.publishErrorScreenShownEvent(mY3jRQ1ORKN.fk0tr(), mY3jRQ1ORKN.sgXstV(), mY3jRQ1ORKN.myMyVU(), num);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            String message = thM432exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "publishErrorScreenShownEvent failed";
            }
            ycaGN.aXYSYCVY("PhxMediator", message);
        }
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public O5Z56VT6.MY3jR q1ORKN() {
        return this.pXVfQS.gGesuy64();
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public Bundle qLLw0g() {
        return this.pXVfQS.qCP0O();
    }

    public XbU7b r5PETn() {
        return this.oFBLnx7;
    }

    public final void rE2D9ww() {
        this.pXVfQS.gGesuy64().g6RGH0(true);
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public JSONObject uTIfLNK0() {
        return this.pXVfQS.iQPti();
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public void wtGiK9b() {
        oZ7qYn().n84TFkA9();
    }

    @Override // net.one97.paytm.phoenix.domainLayer.MY3jR
    public Bundle yxejkub() {
        return this.pXVfQS.hFmLjv();
    }

    public RFQ3AA8(O5Z56VT6 phoenixContainerRepository, Xi.LNd998w providerRepository, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(phoenixContainerRepository, "phoenixContainerRepository");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.pXVfQS = phoenixContainerRepository;
        this.baBvqf = providerRepository;
        this.zlPyDfl = new N1vNRFSd(q1ORKN(), scope);
        this.oFBLnx7 = new XbU7b(q1ORKN(), scope);
    }
}
