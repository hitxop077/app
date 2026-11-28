package net.one97.paytm.phoenix.domainLayer;

import Si.O5Z56VT6;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.AlertDialogDetails;
import net.one97.paytm.phoenix.data.AlwaysActiveBridgeResponse;
import net.one97.paytm.phoenix.data.BottomNavigationBarConfig;
import net.one97.paytm.phoenix.data.DomainControlErrorData;
import net.one97.paytm.phoenix.data.NetworkBindingFunc;
import net.one97.paytm.phoenix.data.NewPhoenixContainerData;
import net.one97.paytm.phoenix.data.PhoenixRetryModel;
import net.one97.paytm.phoenix.data.SwitchMobileNetworkRequest;
import net.one97.paytm.phoenix.data.ToastDetails;
import net.one97.paytm.phoenix.data.UrlRedirectionData;
import net.one97.paytm.phoenix.data.WebPdfModel;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.phoenix.viewmodel.Event;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AAnYcst {
    public final AfGFIA aNB31q;
    public final ZKBAd aXYSYCVY;
    public final AfGFIA akPTh9t;
    public final ZKBAd bsO5Vo;
    public final AfGFIA bzHsCEa;
    public final ZKBAd c1pvtY;
    public final AfGFIA ceTXybVl;
    public final ZKBAd d3penA;
    public final AfGFIA dUI84;
    public final AfGFIA dhljW;
    public final AfGFIA eImdmIyv;
    public final AfGFIA eLbhX59K;
    public final AfGFIA eTQUrp;
    public final ZKBAd egsKh;
    public final AfGFIA eszJ2B0a;
    public final AfGFIA f4bPf;
    public final AfGFIA fIz14cTt;
    public final ZKBAd fk0tr;
    public final AfGFIA gA0EO;
    public final AfGFIA gOqrBax;
    public final AfGFIA hOK23P5;
    public final ZKBAd htsFy;
    public final AfGFIA ivfTYNl;
    public final ZKBAd jAM6dcNA;
    public final ItX6BnZf jNLC3lHE;
    public final ZKBAd jdF33N;
    public final CWlPQz9u kOOHmYh;
    public final AfGFIA m7KrVcu;
    public final ZKBAd mK94T;
    public final ZKBAd mTWLV;
    public final ZKBAd myMyVU;
    public final AfGFIA n84TFkA9;
    public final ZKBAd nyeBEo;
    public final ZKBAd oZ7qYn;
    public final AfGFIA oqgjooY;
    public final ZKBAd osx7Pl0E;
    public final ZKBAd oyaOvpOs;
    public final ZKBAd q1ORKN;
    public final AfGFIA qLLw0g;
    public final AfGFIA rJCQt16;
    public final AfGFIA rjljd6i;
    public final AfGFIA rrOpSI;
    public final AfGFIA rtsRj;
    public final AfGFIA sMxPLer;
    public final ZKBAd sVizei;
    public final AfGFIA sgXstV;
    public final AfGFIA uTIfLNK0;
    public final ZKBAd uYRSwDm;
    public final AfGFIA wZvYQ;
    public final AfGFIA wtGiK9b;
    public final ZKBAd ydGaB1bU;
    public final AfGFIA yiLiUsMh;
    public final AfGFIA yxejkub;
    public final AfGFIA z3luKc;
    public final ZKBAd zDWsfFRp;
    public final ZKBAd zPJpxWz;

    public AAnYcst() {
        AfGFIA afGFIA = new AfGFIA();
        this.eszJ2B0a = afGFIA;
        this.aXYSYCVY = afGFIA;
        AfGFIA afGFIA2 = new AfGFIA();
        this.eLbhX59K = afGFIA2;
        this.zDWsfFRp = afGFIA2;
        AfGFIA afGFIA3 = new AfGFIA();
        this.ivfTYNl = afGFIA3;
        this.osx7Pl0E = afGFIA3;
        AfGFIA afGFIA4 = new AfGFIA();
        this.dUI84 = afGFIA4;
        this.oZ7qYn = afGFIA4;
        AfGFIA afGFIA5 = new AfGFIA();
        this.rjljd6i = afGFIA5;
        this.zPJpxWz = afGFIA5;
        AfGFIA afGFIA6 = new AfGFIA();
        this.qLLw0g = afGFIA6;
        this.q1ORKN = afGFIA6;
        AfGFIA afGFIA7 = new AfGFIA();
        this.uTIfLNK0 = afGFIA7;
        this.uYRSwDm = afGFIA7;
        AfGFIA afGFIA8 = new AfGFIA();
        this.yxejkub = afGFIA8;
        this.mTWLV = afGFIA8;
        AfGFIA afGFIA9 = new AfGFIA();
        this.rJCQt16 = afGFIA9;
        this.jAM6dcNA = afGFIA9;
        AfGFIA afGFIA10 = new AfGFIA();
        this.rtsRj = afGFIA10;
        this.oyaOvpOs = afGFIA10;
        AfGFIA afGFIA11 = new AfGFIA();
        this.n84TFkA9 = afGFIA11;
        this.bsO5Vo = afGFIA11;
        AfGFIA afGFIA12 = new AfGFIA();
        this.sMxPLer = afGFIA12;
        this.c1pvtY = afGFIA12;
        AfGFIA afGFIA13 = new AfGFIA();
        this.eImdmIyv = afGFIA13;
        this.mK94T = afGFIA13;
        AfGFIA afGFIA14 = new AfGFIA();
        this.eTQUrp = afGFIA14;
        this.nyeBEo = afGFIA14;
        AfGFIA afGFIA15 = new AfGFIA();
        this.wtGiK9b = afGFIA15;
        this.jdF33N = afGFIA15;
        AfGFIA afGFIA16 = new AfGFIA();
        this.gA0EO = afGFIA16;
        this.fk0tr = afGFIA16;
        AfGFIA afGFIA17 = new AfGFIA();
        this.z3luKc = afGFIA17;
        this.egsKh = afGFIA17;
        AfGFIA afGFIA18 = new AfGFIA();
        this.ceTXybVl = afGFIA18;
        this.d3penA = afGFIA18;
        AfGFIA afGFIA19 = new AfGFIA();
        this.f4bPf = afGFIA19;
        this.myMyVU = afGFIA19;
        AfGFIA afGFIA20 = new AfGFIA();
        this.sgXstV = afGFIA20;
        this.ydGaB1bU = afGFIA20;
        this.aNB31q = new AfGFIA();
        AfGFIA afGFIA21 = new AfGFIA();
        this.fIz14cTt = afGFIA21;
        this.sVizei = afGFIA21;
        this.m7KrVcu = new AfGFIA();
        this.rrOpSI = new AfGFIA();
        this.hOK23P5 = new AfGFIA();
        this.yiLiUsMh = new AfGFIA();
        this.gOqrBax = new AfGFIA();
        this.bzHsCEa = new AfGFIA();
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(null);
        this.jNLC3lHE = itX6BnZfEszJ2B0a;
        this.kOOHmYh = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        this.wZvYQ = new AfGFIA();
        this.akPTh9t = new AfGFIA();
        AfGFIA afGFIA22 = new AfGFIA();
        this.oqgjooY = afGFIA22;
        this.htsFy = afGFIA22;
        this.dhljW = new AfGFIA();
    }

    public final void aB0u11(PhoenixRetryModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Si.MY3jR.eImdmIyv(model, this.fIz14cTt);
    }

    public final void aNB31q(PhoenixRetryModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Si.MY3jR.eImdmIyv(model, this.rtsRj);
    }

    public final ZKBAd ajI4U() {
        return this.ydGaB1bU;
    }

    public final AfGFIA akPTh9t() {
        return this.dhljW;
    }

    public final ZKBAd asrpyB() {
        return this.myMyVU;
    }

    public final ZKBAd ax4dV() {
        return this.htsFy;
    }

    public final ZKBAd baBvqf() {
        return this.gOqrBax;
    }

    public final AfGFIA bzHsCEa() {
        return this.wZvYQ;
    }

    public final void cNOKsX(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Si.MY3jR.eImdmIyv(event, this.m7KrVcu);
    }

    public final void ceTXybVl(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Si.MY3jR.eImdmIyv(name, this.eszJ2B0a);
    }

    public final ZKBAd cn2fu() {
        return this.bsO5Vo;
    }

    public final void d3penA(BottomNavigationBarConfig bottomNavigationBarConfig) {
        Intrinsics.checkNotNullParameter(bottomNavigationBarConfig, "bottomNavigationBarConfig");
        Si.MY3jR.eImdmIyv(bottomNavigationBarConfig, this.hOK23P5);
    }

    public final ZKBAd dhljW() {
        return this.c1pvtY;
    }

    public final ZKBAd e13FQ6() {
        return this.nyeBEo;
    }

    public final void eImdmIyv(ToastDetails toastDetails) {
        Intrinsics.checkNotNullParameter(toastDetails, "toastDetails");
        Si.MY3jR.eImdmIyv(new Event(toastDetails), this.qLLw0g);
    }

    public final void eTQUrp(boolean z10) {
        Si.MY3jR.eImdmIyv(Boolean.valueOf(z10), this.z3luKc);
    }

    public final void fIz14cTt(boolean z10) {
        Object value;
        ItX6BnZf itX6BnZf = this.jNLC3lHE;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, Boolean.valueOf(z10)));
    }

    public final void fk0tr(WebPdfModel webPdfModel) {
        Intrinsics.checkNotNullParameter(webPdfModel, "webPdfModel");
        Si.MY3jR.eImdmIyv(webPdfModel, this.rrOpSI);
    }

    public final void gA0EO(DomainControlErrorData domainControlErrorData) {
        Intrinsics.checkNotNullParameter(domainControlErrorData, "domainControlErrorData");
        Si.MY3jR.eImdmIyv(domainControlErrorData, this.ceTXybVl);
    }

    public final ZKBAd gOqrBax() {
        return this.fk0tr;
    }

    public final ZKBAd gbFHS2() {
        return this.egsKh;
    }

    public final ZKBAd hOK23P5() {
        return this.oyaOvpOs;
    }

    public final ZKBAd htsFy() {
        return this.m7KrVcu;
    }

    public final ZKBAd iQPti() {
        return this.sVizei;
    }

    public final void ivfTYNl(O5Z56VT6 revokeConsentClientIdAndCallback) {
        Intrinsics.checkNotNullParameter(revokeConsentClientIdAndCallback, "revokeConsentClientIdAndCallback");
        Si.MY3jR.eImdmIyv(revokeConsentClientIdAndCallback, this.dhljW);
    }

    public final void jAM6dcNA(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Si.MY3jR.eImdmIyv(url, this.sgXstV);
    }

    public final ZKBAd jNLC3lHE() {
        return this.zPJpxWz;
    }

    public final CWlPQz9u jdF33N() {
        return this.kOOHmYh;
    }

    public final ZKBAd k1RnCK1W() {
        return this.q1ORKN;
    }

    public final ZKBAd kOOHmYh() {
        return this.oZ7qYn;
    }

    public final ZKBAd m7KrVcu() {
        return this.uYRSwDm;
    }

    public final void mK94T(NewPhoenixContainerData newPhoenixContainerData) {
        Intrinsics.checkNotNullParameter(newPhoenixContainerData, "newPhoenixContainerData");
        Si.MY3jR.eImdmIyv(newPhoenixContainerData, this.eTQUrp);
    }

    public final void mTWLV(String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        Si.MY3jR.eImdmIyv(new Event(script), this.sMxPLer);
    }

    public final void myMyVU(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Si.MY3jR.eImdmIyv(source, this.yiLiUsMh);
    }

    public final void nyeBEo(H5Event h5Event) {
        Intrinsics.checkNotNullParameter(h5Event, "h5Event");
        Si.MY3jR.eImdmIyv(h5Event, this.gA0EO);
    }

    public final ZKBAd oFBLnx7() {
        return this.jdF33N;
    }

    public final ZKBAd oqgjooY() {
        return this.mK94T;
    }

    public final void oyaOvpOs(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Si.MY3jR.eImdmIyv(source, this.gOqrBax);
    }

    public final AfGFIA pGHyP() {
        return this.akPTh9t;
    }

    public final ZKBAd pIeOLUO0() {
        return this.rrOpSI;
    }

    public final ZKBAd pXVfQS() {
        return this.aXYSYCVY;
    }

    public final void pv6OM() {
        Si.MY3jR.eImdmIyv(Boolean.TRUE, this.ivfTYNl);
    }

    public final ZKBAd qCP0O() {
        return this.bzHsCEa;
    }

    public final ZKBAd rCZ0V() {
        return this.d3penA;
    }

    public final void rJCQt16(boolean z10) {
        Si.MY3jR.eImdmIyv(Boolean.valueOf(z10), this.eImdmIyv);
    }

    public final void rjljd6i(NetworkBindingFunc func, Function1 onResult) {
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        YcaGN.eszJ2B0a.eszJ2B0a("NwCellSw", "[legacyBind] LiveData requestSwitchMobileNetwork func=" + func + " (Activity/Fragment will bind process)");
        Si.MY3jR.eImdmIyv(new Event(new SwitchMobileNetworkRequest(func, onResult)), this.oqgjooY);
    }

    public final ZKBAd rrOpSI() {
        return this.aNB31q;
    }

    public final void rtsRj(boolean z10) {
        Si.MY3jR.eImdmIyv(Boolean.valueOf(z10), this.yxejkub);
    }

    public final void sMxPLer() {
        Si.MY3jR.eImdmIyv(Boolean.TRUE, this.n84TFkA9);
    }

    public final void sVizei() {
        Si.MY3jR.eImdmIyv(Boolean.TRUE, this.rjljd6i);
    }

    public void sgCXktTD(boolean z10) {
        Si.MY3jR.eImdmIyv(Boolean.valueOf(z10), this.f4bPf);
    }

    public final void sgXstV(String urlData) {
        Intrinsics.checkNotNullParameter(urlData, "urlData");
        Si.MY3jR.eImdmIyv(urlData, this.wtGiK9b);
    }

    public final ZKBAd supclA() {
        return this.jAM6dcNA;
    }

    public final void u4hrVG5i(String str) {
        Si.MY3jR.eImdmIyv(str, this.rJCQt16);
    }

    public final void uYRSwDm(UrlRedirectionData urlRedirectionData) {
        Intrinsics.checkNotNullParameter(urlRedirectionData, "urlRedirectionData");
        Si.MY3jR.eImdmIyv(urlRedirectionData, this.dUI84);
    }

    public final ZKBAd wZvYQ() {
        return this.mTWLV;
    }

    public final ZKBAd yRhi0ouT() {
        return this.osx7Pl0E;
    }

    public final void ydGaB1bU(AlwaysActiveBridgeResponse bridgeResponse) {
        Intrinsics.checkNotNullParameter(bridgeResponse, "bridgeResponse");
        Si.MY3jR.eImdmIyv(bridgeResponse, this.aNB31q);
    }

    public final ZKBAd yiLiUsMh() {
        return this.hOK23P5;
    }

    public final void z3luKc(AlertDialogDetails alertDialogDetails) {
        Intrinsics.checkNotNullParameter(alertDialogDetails, "alertDialogDetails");
        Si.MY3jR.eImdmIyv(new Event(alertDialogDetails), this.uTIfLNK0);
    }

    public final void zDWsfFRp(net.one97.paytm.phoenix.error.MY3jR error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Si.MY3jR.eImdmIyv(error, this.eLbhX59K);
    }

    public final ZKBAd zgyCN88q() {
        return this.zDWsfFRp;
    }

    public final ZKBAd zlPyDfl() {
        return this.yiLiUsMh;
    }

    public final void zPJpxWz(net.one97.paytm.phoenix.error.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, pdEt.VSilqNyecGB);
        Si.MY3jR.eImdmIyv(mY3jR, this.bzHsCEa);
    }
}
