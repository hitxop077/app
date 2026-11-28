package net.one97.paytm.scanner.fastscan.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.scanner.fastscan.UjGBKKw;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LksRT6 {
    public final UjGBKKw aXYSYCVY;
    public AfGFIA bsO5Vo;
    public final Lazy c1pvtY;
    public String dUI84;
    public final Lazy eImdmIyv;
    public final Qq2TyU2J eLbhX59K;
    public final AfGFIA eszJ2B0a;
    public boolean ivfTYNl;
    public final AfGFIA jAM6dcNA;
    public final Lazy mK94T;
    public boolean mTWLV;
    public final AfGFIA n84TFkA9;
    public boolean oZ7qYn;
    public String osx7Pl0E;
    public final AfGFIA oyaOvpOs;
    public String q1ORKN;
    public String qLLw0g;
    public boolean rJCQt16;
    public String rjljd6i;
    public final AfGFIA rtsRj;
    public final Lazy sMxPLer;
    public String uTIfLNK0;
    public boolean uYRSwDm;
    public String yxejkub;
    public final Qq2TyU2J zDWsfFRp;
    public String zPJpxWz;

    public LksRT6(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        AfGFIA afGFIA = new AfGFIA();
        this.eszJ2B0a = afGFIA;
        UjGBKKw ujGBKKw = new UjGBKKw(afGFIA);
        this.aXYSYCVY = ujGBKKw;
        this.eLbhX59K = ujGBKKw.rJCQt16();
        this.zDWsfFRp = ujGBKKw.jAM6dcNA();
        this.mTWLV = true;
        this.jAM6dcNA = new AfGFIA();
        this.rtsRj = new AfGFIA();
        this.oyaOvpOs = new AfGFIA();
        this.n84TFkA9 = new AfGFIA();
        this.bsO5Vo = new AfGFIA();
        this.sMxPLer = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(LksRT6.ivfTYNl());
            }
        });
        this.c1pvtY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(LksRT6.jdF33N());
            }
        });
        this.eImdmIyv = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LksRT6.z3luKc();
            }
        });
        this.mK94T = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LksRT6.dUI84();
            }
        });
    }

    public static final String dUI84() {
        return p454op.AAnYcst.zDWsfFRp().getStringFromGTM("scan_pay_recents_bottom_logo_dark", "https://pwebassets.paytm.com/ocl-upi/upi/images/PoweredByBHIMUPI_Ultra.png");
    }

    public static final boolean ivfTYNl() {
        return p454op.AAnYcst.zDWsfFRp().getBooleanFromGTM("byPassDeeplinkCheck", false);
    }

    public static final boolean jdF33N() {
        return net.one97.paytm.scanner.utils.HicDZW.eszJ2B0a.eszJ2B0a(p454op.AAnYcst.eLbhX59K(), Ec.MY3jR.eszJ2B0a().getIntegerFromGTM(ScanPayGtmKeys.KEY_NEW_PAYTM_QR_ROLLOUT_ENABLED, -1));
    }

    public static final String z3luKc() {
        return p454op.AAnYcst.zDWsfFRp().getStringFromGTM("scan_pay_recents_bottom_logo", "https://pwebassets.paytm.com/ocl-upi/upi/images/PoweredByBHIMUPI.png");
    }

    public final void aNB31q(boolean z10) {
        this.mTWLV = z10;
    }

    public final String bsO5Vo() {
        return this.yxejkub;
    }

    public final UjGBKKw c1pvtY() {
        return this.aXYSYCVY;
    }

    public final void ceTXybVl(String str) {
        this.q1ORKN = str;
    }

    public final void d3penA(boolean z10) {
        this.uYRSwDm = z10;
    }

    public final AfGFIA eImdmIyv() {
        return this.n84TFkA9;
    }

    public final boolean eTQUrp() {
        return this.uYRSwDm;
    }

    public final void egsKh(String str) {
        this.qLLw0g = str;
    }

    public final void f4bPf(boolean z10) {
        this.ivfTYNl = z10;
    }

    public final void fIz14cTt(String str) {
        this.osx7Pl0E = str;
    }

    public final boolean fk0tr() {
        return this.rJCQt16;
    }

    public final boolean gA0EO() {
        return this.oZ7qYn;
    }

    public final void hOK23P5(String str) {
        this.yxejkub = str;
    }

    public final Qq2TyU2J jAM6dcNA() {
        return this.zDWsfFRp;
    }

    public final void m7KrVcu(boolean z10) {
        this.rJCQt16 = z10;
    }

    public final AfGFIA mK94T() {
        return this.bsO5Vo;
    }

    public final boolean mTWLV() {
        return this.mTWLV;
    }

    public final void myMyVU(String str) {
        this.rjljd6i = str;
    }

    public final String n84TFkA9() {
        return this.uTIfLNK0;
    }

    public final boolean nyeBEo() {
        return this.ivfTYNl;
    }

    public final String oZ7qYn() {
        return this.qLLw0g;
    }

    public final void osx7Pl0E() {
        this.qLLw0g = null;
        this.osx7Pl0E = null;
        this.q1ORKN = null;
        this.yxejkub = null;
        this.oZ7qYn = false;
        this.zPJpxWz = null;
        this.dUI84 = null;
        this.rjljd6i = null;
        this.uYRSwDm = false;
    }

    public final String oyaOvpOs() {
        if (Q7.N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0()) {
            String strRjljd6i = rjljd6i();
            Intrinsics.checkNotNullExpressionValue(strRjljd6i, "<get-darkThemePoweredByLogo>(...)");
            return strRjljd6i;
        }
        String strQ1ORKN = q1ORKN();
        Intrinsics.checkNotNullExpressionValue(strQ1ORKN, "<get-lightThemePoweredByLogo>(...)");
        return strQ1ORKN;
    }

    public final String q1ORKN() {
        return (String) this.eImdmIyv.getValue();
    }

    public final AfGFIA qLLw0g() {
        return this.rtsRj;
    }

    public final Qq2TyU2J rJCQt16() {
        return this.eLbhX59K;
    }

    public final String rjljd6i() {
        return (String) this.mK94T.getValue();
    }

    public final void rrOpSI(String str) {
        this.uTIfLNK0 = str;
    }

    public final String rtsRj() {
        return this.osx7Pl0E;
    }

    public final AfGFIA sMxPLer() {
        return this.eszJ2B0a;
    }

    public final void sVizei(boolean z10) {
        this.oZ7qYn = z10;
    }

    public final void sgXstV(String str) {
        this.dUI84 = str;
    }

    public final String uTIfLNK0() {
        return this.rjljd6i;
    }

    public final String uYRSwDm() {
        return this.dUI84;
    }

    public final boolean wtGiK9b() {
        return ((Boolean) this.c1pvtY.getValue()).booleanValue();
    }

    public final void ydGaB1bU(String str) {
        this.zPJpxWz = str;
    }

    public final String yxejkub() {
        return this.zPJpxWz;
    }

    public final AfGFIA zPJpxWz() {
        return this.jAM6dcNA;
    }
}
