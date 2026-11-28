package Yi;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import easypay.manager.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.data.PhoenixMiniAppDialogItems;
import net.one97.paytm.phoenix.data.PhoenixUiConfig;
import net.one97.paytm.phoenix.data.UrlRedirectionData;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.PhoenixConfigUtils;
import net.one97.paytm.phoenix.util.UvR31Td;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.storefront.utils.ItemViewHolderFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class O5Z56VT6 {
    public final ContainerType aXYSYCVY;
    public final Lazy dUI84;
    public final Bundle eLbhX59K;
    public final Bundle eszJ2B0a;
    public final Lazy ivfTYNl;
    public final Lazy oZ7qYn;
    public final Lazy osx7Pl0E;
    public Boolean rjljd6i;
    public final Lazy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public final class MY3jR {
        public String aXYSYCVY;
        public boolean bsO5Vo;
        public boolean c1pvtY;
        public final Lazy dUI84;
        public boolean eImdmIyv;
        public String eLbhX59K;
        public String eszJ2B0a;
        public final Lazy ivfTYNl;
        public final Lazy jAM6dcNA;
        public final Lazy mK94T;
        public final Lazy mTWLV;
        public PhoenixUiConfig n84TFkA9;
        public final Lazy oZ7qYn;
        public final Lazy osx7Pl0E;
        public boolean oyaOvpOs;
        public boolean q1ORKN;
        public boolean qLLw0g;
        public final Lazy rJCQt16;
        public boolean rjljd6i;
        public final Lazy rtsRj;
        public boolean sMxPLer;
        public final Lazy uTIfLNK0;
        public final Lazy uYRSwDm;
        public final Lazy yxejkub;
        public final Lazy zDWsfFRp;
        public net.one97.paytm.phoenix.plugin.W7Cnq5 zPJpxWz;

        public MY3jR() {
            String strO2Yc6s8 = o2Yc6s8();
            this.eszJ2B0a = strO2Yc6s8;
            this.aXYSYCVY = strO2Yc6s8;
            this.zDWsfFRp = LazyKt.lazy(new Function0() { // from class: Yi.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O5Z56VT6.MY3jR.c1pvtY(o5z56vt6);
                }
            });
            this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: Yi.VVpVRy
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O5Z56VT6.MY3jR.fJF5ikJ(o5z56vt6);
                }
            });
            this.osx7Pl0E = LazyKt.lazy(new Function0() { // from class: Yi.SFMiYa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O5Z56VT6.MY3jR.elpzZmY(o5z56vt6);
                }
            });
            this.dUI84 = LazyKt.lazy(new Function0() { // from class: Yi.U080F
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O5Z56VT6.MY3jR.mTWLV(o5z56vt6);
                }
            });
            this.oZ7qYn = LazyKt.lazy(new Function0() { // from class: Yi.VI3TfJlk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O5Z56VT6.MY3jR.xtDvlagA();
                }
            });
            this.rjljd6i = cSo0B();
            this.uTIfLNK0 = LazyKt.lazy(new Function0() { // from class: Yi.Gyx10a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O5Z56VT6.MY3jR.rJCQt16(o5z56vt6);
                }
            });
            this.uYRSwDm = LazyKt.lazy(new Function0() { // from class: Yi.NUIvmoc
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O5Z56VT6.MY3jR.bsO5Vo(this.njNibPNp);
                }
            });
            this.yxejkub = LazyKt.lazy(new Function0() { // from class: Yi.W7Cnq5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O5Z56VT6.MY3jR.sMxPLer(this.njNibPNp);
                }
            });
            this.mTWLV = LazyKt.lazy(new Function0() { // from class: Yi.GU39Hcg
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O5Z56VT6.MY3jR.n84TFkA9(this.njNibPNp);
                }
            });
            this.rJCQt16 = LazyKt.lazy(new Function0() { // from class: Yi.HicDZW
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Float.valueOf(O5Z56VT6.MY3jR.jAM6dcNA(this.njNibPNp));
                }
            });
            this.jAM6dcNA = LazyKt.lazy(new Function0() { // from class: Yi.JQAVH
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O5Z56VT6.MY3jR.rtsRj(this.njNibPNp);
                }
            });
            this.rtsRj = LazyKt.lazy(new Function0() { // from class: Yi.Lx1jI
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Float.valueOf(O5Z56VT6.MY3jR.oyaOvpOs(this.njNibPNp));
                }
            });
            this.mK94T = LazyKt.lazy(new Function0() { // from class: Yi.Bv3FS
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O5Z56VT6.MY3jR.yxejkub();
                }
            });
        }

        public static final String bsO5Vo(MY3jR mY3jR) {
            Bundle bundleFIz14cTt = mY3jR.fIz14cTt();
            if (bundleFIz14cTt != null) {
                return bundleFIz14cTt.getString("path");
            }
            return null;
        }

        public static final String c1pvtY(O5Z56VT6 o5z56vt6) {
            return o5z56vt6.zgyCN88q();
        }

        public static final String elpzZmY(O5Z56VT6 o5z56vt6) {
            return o5z56vt6.cSo0B();
        }

        public static final String fJF5ikJ(O5Z56VT6 o5z56vt6) {
            return o5z56vt6.sxIF4R1();
        }

        public static final float jAM6dcNA(MY3jR mY3jR) {
            Bundle bundleFIz14cTt = mY3jR.fIz14cTt();
            if (bundleFIz14cTt != null) {
                Integer numValueOf = Integer.valueOf(bundleFIz14cTt.getInt("height"));
                if (numValueOf.intValue() <= 30.0f) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
            }
            return 30.0f;
        }

        public static final ContainerType mTWLV(O5Z56VT6 o5z56vt6) {
            return o5z56vt6.aXYSYCVY;
        }

        public static final String n84TFkA9(MY3jR mY3jR) {
            Bundle bundleFIz14cTt = mY3jR.fIz14cTt();
            if (bundleFIz14cTt != null) {
                return bundleFIz14cTt.getString("asset");
            }
            return null;
        }

        public static final float oyaOvpOs(MY3jR mY3jR) {
            Bundle bundleFIz14cTt = mY3jR.fIz14cTt();
            Float fValueOf = null;
            if (bundleFIz14cTt != null) {
                Integer numValueOf = Integer.valueOf(bundleFIz14cTt.getInt(p497q7.SFMiYa.AUTOMATIC_INTERVAL));
                int iIntValue = numValueOf.intValue();
                if (1 > iIntValue || iIntValue >= 101) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    fValueOf = Float.valueOf(numValueOf.intValue() / 100);
                }
            }
            if (fValueOf != null) {
                return fValueOf.floatValue();
            }
            return 1.0f;
        }

        public static final Bundle rJCQt16(O5Z56VT6 o5z56vt6) {
            return o5z56vt6.yRhi0ouT();
        }

        public static final String rtsRj(MY3jR mY3jR) {
            String string;
            Bundle bundleFIz14cTt = mY3jR.fIz14cTt();
            return (bundleFIz14cTt == null || (string = bundleFIz14cTt.getString("mode")) == null) ? "default" : string;
        }

        public static final String sMxPLer(MY3jR mY3jR) {
            Bundle bundleFIz14cTt = mY3jR.fIz14cTt();
            if (bundleFIz14cTt != null) {
                return bundleFIz14cTt.getString("url");
            }
            return null;
        }

        public static final HashMap xtDvlagA() {
            return MapsKt.hashMapOf(TuplesKt.to(0, "SSL_NOTYETVALID"), TuplesKt.to(1, "SSL_EXPIRED"), TuplesKt.to(2, "SSL_IDMISMATCH"), TuplesKt.to(3, "SSL_UNTRUSTED"), TuplesKt.to(4, "SSL_DATE_INVALID"), TuplesKt.to(5, "SSL_INVALID"), TuplesKt.to(6, "SSL_MAX_ERROR"));
        }

        public static final Map yxejkub() {
            return PhoenixCommonUtils.eszJ2B0a.yxejkub();
        }

        public final boolean aB0u11() {
            return O5Z56VT6.this.pwNLHN6();
        }

        public final ContainerType aNB31q() {
            return (ContainerType) this.dUI84.getValue();
        }

        public final PhoenixMiniAppDialogItems ajI4U() {
            return O5Z56VT6.this.pv6OM();
        }

        public final boolean akPTh9t() {
            return O5Z56VT6.this.jAMNa31d();
        }

        public final boolean asrpyB() {
            return this.qLLw0g;
        }

        public final boolean ax4dV() {
            return O5Z56VT6.this.hykDcAq();
        }

        public final boolean bJd1xA() {
            return O5Z56VT6.this.kuaYnerb();
        }

        public final void bYzRfh(boolean z10) {
            this.sMxPLer = z10;
        }

        public final boolean baBvqf() {
            if (O5Z56VT6.rxiMtKDl(O5Z56VT6.this, "hideNativeLoader", false, 2, null)) {
                return true;
            }
            String strRCZ0V = O5Z56VT6.this.rCZ0V();
            if (strRCZ0V != null) {
                JSONObject jSONObjectC1pvtY = new Zi.SFMiYa(strRCZ0V).c1pvtY();
                Boolean boolValueOf = jSONObjectC1pvtY != null ? Boolean.valueOf(jSONObjectC1pvtY.optBoolean("hideNativeLoader", false)) : null;
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
            }
            return false;
        }

        public final JSONObject bzHsCEa() throws JSONException {
            JSONObject jSONObjectUTIfLNK0 = O5Z56VT6.this.oG3PNj().uTIfLNK0();
            Si.MY3jR.jAM6dcNA(jSONObjectUTIfLNK0, O5Z56VT6.this.nCkWf());
            jSONObjectUTIfLNK0.put("appTypeMerchant", O5Z56VT6.this.gGesuy64().gA0EO());
            jSONObjectUTIfLNK0.put("overrideCrossToBack", O5Z56VT6.this.gGesuy64().e13FQ6());
            PhoenixUiConfig phoenixUiConfig = this.n84TFkA9;
            if (phoenixUiConfig != null) {
                Si.MY3jR.rtsRj(jSONObjectUTIfLNK0, "titleColor", phoenixUiConfig.getTitleBarConfig().getTitleTextColor());
                Si.MY3jR.rtsRj(jSONObjectUTIfLNK0, "titleBarColor", phoenixUiConfig.getTitleBarConfig().getTitleBarColor());
                Si.MY3jR.rtsRj(jSONObjectUTIfLNK0, "paytmChangeStatusBarColor", phoenixUiConfig.getStatusBarConfig().getStatusBarColor());
                Si.MY3jR.rtsRj(jSONObjectUTIfLNK0, "paytmChangeBackButtonColor", phoenixUiConfig.getTitleBarConfig().getBackButtonColor());
                Si.MY3jR.rtsRj(jSONObjectUTIfLNK0, "backBtnTextColor", phoenixUiConfig.getTitleBarConfig().getBackButtonTextColor());
                Si.MY3jR.rtsRj(jSONObjectUTIfLNK0, "statusBarStyle", Integer.valueOf(phoenixUiConfig.getStatusBarConfig().getStatusBarStyle()));
            }
            return jSONObjectUTIfLNK0;
        }

        public final boolean cNOKsX() {
            return O5Z56VT6.this.oZuW0();
        }

        public final boolean cSo0B() {
            return O5Z56VT6.this.k3b39g5();
        }

        public final Pair ceTXybVl() {
            Map mapF4bPf = f4bPf();
            Object obj = mapF4bPf.get("titleColor");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = mapF4bPf.get("statusBarStyle");
            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
            Zi.VI3TfJlk vI3TfJlkO2Yc6s8 = O5Z56VT6.this.o2Yc6s8();
            if (vI3TfJlkO2Yc6s8 == null) {
                return new Pair(str, num);
            }
            String strOZ7qYn = vI3TfJlkO2Yc6s8.oZ7qYn("titleColor");
            Integer numDUI84 = vI3TfJlkO2Yc6s8.dUI84("statusBarStyle");
            if (vI3TfJlkO2Yc6s8.eszJ2B0a("titleColor") && vI3TfJlkO2Yc6s8.eszJ2B0a("statusBarStyle")) {
                return new Pair(strOZ7qYn, numDUI84);
            }
            if (vI3TfJlkO2Yc6s8.eszJ2B0a("titleColor") && !vI3TfJlkO2Yc6s8.eszJ2B0a("statusBarStyle")) {
                return new Pair(strOZ7qYn, num);
            }
            if (vI3TfJlkO2Yc6s8.eszJ2B0a("titleColor") || !vI3TfJlkO2Yc6s8.eszJ2B0a("statusBarStyle")) {
                return new Pair(str, num);
            }
            return (numDUI84 != null && numDUI84.intValue() == 1) ? new Pair("#FFFFFE", numDUI84) : new Pair("#000000", numDUI84);
        }

        public final String cn2fu() {
            return O5Z56VT6.this.sgCXktTD();
        }

        public final String d3penA() {
            return this.aXYSYCVY;
        }

        public final boolean dhljW() {
            return O5Z56VT6.this.k1RnCK1W();
        }

        public final void e0iijGfH(boolean z10) {
            this.c1pvtY = z10;
        }

        public final Boolean e13FQ6() {
            return Boolean.valueOf(O5Z56VT6.this.rE2D9ww());
        }

        public final String eImdmIyv() {
            return O5Z56VT6.this.dhljW();
        }

        public final String eTQUrp() {
            return O5Z56VT6.this.pXVfQS();
        }

        public final Pair egsKh() {
            Map mapF4bPf = f4bPf();
            Object obj = mapF4bPf.get("titleBarColor");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = mapF4bPf.get("paytmChangeStatusBarColor");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            Zi.VI3TfJlk vI3TfJlkO2Yc6s8 = O5Z56VT6.this.o2Yc6s8();
            if (vI3TfJlkO2Yc6s8 == null) {
                return new Pair(str, str2);
            }
            String strOZ7qYn = vI3TfJlkO2Yc6s8.oZ7qYn("titleBarColor");
            String strOZ7qYn2 = vI3TfJlkO2Yc6s8.oZ7qYn("paytmChangeStatusBarColor");
            if (vI3TfJlkO2Yc6s8.eszJ2B0a("titleBarColor") && vI3TfJlkO2Yc6s8.eszJ2B0a("paytmChangeStatusBarColor")) {
                return new Pair(strOZ7qYn, strOZ7qYn2);
            }
            if (!vI3TfJlkO2Yc6s8.eszJ2B0a("titleBarColor") || vI3TfJlkO2Yc6s8.eszJ2B0a("paytmChangeStatusBarColor")) {
                return (vI3TfJlkO2Yc6s8.eszJ2B0a("titleBarColor") || !vI3TfJlkO2Yc6s8.eszJ2B0a("paytmChangeStatusBarColor")) ? new Pair(str, str2) : new Pair(str, strOZ7qYn2);
            }
            return new Pair(strOZ7qYn, strOZ7qYn);
        }

        public final Map f4bPf() {
            return (Map) this.mK94T.getValue();
        }

        public final void fDw2PHn(PhoenixUiConfig uiConfig) {
            Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
            this.n84TFkA9 = uiConfig;
        }

        public final Bundle fIz14cTt() {
            return (Bundle) this.uTIfLNK0.getValue();
        }

        public final String fk0tr() {
            return O5Z56VT6.this.htsFy();
        }

        public final void g6RGH0(boolean z10) {
            this.bsO5Vo = z10;
        }

        public final boolean gA0EO() {
            return O5Z56VT6.this.xtDvlagA();
        }

        public final UrlRedirectionData gGesuy64() {
            return O5Z56VT6.this.wzitIAJ8();
        }

        public final String gOqrBax() {
            return (String) this.yxejkub.getValue();
        }

        public final int gbFHS2() {
            return O5Z56VT6.this.u4hrVG5i();
        }

        public final boolean h50zL1N() {
            return this.bsO5Vo;
        }

        public final boolean hFmLjv() {
            return this.sMxPLer;
        }

        public final String hOK23P5() {
            return (String) this.mTWLV.getValue();
        }

        public final boolean htsFy() {
            return this.eImdmIyv;
        }

        public final String iQPti() {
            return (String) this.osx7Pl0E.getValue();
        }

        public final void ixFdeR(String str) {
            this.eszJ2B0a = str;
        }

        public final String jNLC3lHE() {
            return O5Z56VT6.this.rCZ0V();
        }

        public final void jQ1un5PA(boolean z10) {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivity", "setBackButtonEnabled " + z10);
            this.q1ORKN = z10;
        }

        public final String jdF33N() {
            return O5Z56VT6.this.gbFHS2();
        }

        public final Map jwHWK() {
            return new LinkedHashMap();
        }

        public final boolean k1RnCK1W() {
            return O5Z56VT6.this.iH2Sq1o7();
        }

        public final void k85yoboL(String str) {
            this.aXYSYCVY = str;
        }

        public final String kOOHmYh() {
            return (String) this.zDWsfFRp.getValue();
        }

        public final String m7KrVcu() {
            return (String) this.jAM6dcNA.getValue();
        }

        public final boolean mK94T() {
            return O5Z56VT6.this.e0iijGfH();
        }

        public final String myMyVU() {
            return this.eLbhX59K;
        }

        public final void nCkWf(boolean z10) {
            this.eImdmIyv = z10;
        }

        public final String nZaGFW() {
            return (String) this.ivfTYNl.getValue();
        }

        public final String nyeBEo() {
            return O5Z56VT6.this.baBvqf();
        }

        public final String o2Yc6s8() {
            String strE13FQ6 = O5Z56VT6.this.e13FQ6();
            this.aXYSYCVY = strE13FQ6;
            return strE13FQ6;
        }

        public final int oFBLnx7() {
            return O5Z56VT6.this.cNOKsX();
        }

        public final boolean oG3PNj() {
            return O5Z56VT6.this.yeAakhkZ();
        }

        public final boolean oZuW0() {
            return this.q1ORKN;
        }

        public final boolean oqgjooY() {
            return O5Z56VT6.this.fDw2PHn();
        }

        public final boolean pGHyP() {
            return O5Z56VT6.this.xAepMXB();
        }

        public final Boolean pIeOLUO0() {
            return Boolean.valueOf(O5Z56VT6.this.pGHyP("showErrorPopup", true));
        }

        public final net.one97.paytm.phoenix.plugin.W7Cnq5 pXVfQS() {
            return this.zPJpxWz;
        }

        public final boolean pfHToxF() {
            return O5Z56VT6.this.bYzRfh();
        }

        public final void pjLCAo(String str) {
            this.eLbhX59K = str;
        }

        public final boolean pv6OM() {
            return O5Z56VT6.this.tV9jQB5();
        }

        public final boolean pwNLHN6() {
            return this.oyaOvpOs;
        }

        public final String qCP0O() {
            return O5Z56VT6.this.nZaGFW();
        }

        public final String r5PETn() {
            return O5Z56VT6.this.g6RGH0();
        }

        public final boolean rCZ0V() {
            return O5Z56VT6.this.bJd1xA();
        }

        public final boolean rD35B() {
            return this.rjljd6i;
        }

        public final HashMap rE2D9ww() {
            return (HashMap) this.oZ7qYn.getValue();
        }

        public final float rrOpSI() {
            return ((Number) this.rtsRj.getValue()).floatValue();
        }

        public final void rxiMtKDl(net.one97.paytm.phoenix.plugin.W7Cnq5 w7Cnq5) {
            this.zPJpxWz = w7Cnq5;
        }

        public final float sVizei() {
            return ((Number) this.rJCQt16.getValue()).floatValue();
        }

        public final boolean sgCXktTD() {
            return O5Z56VT6.this.h50zL1N();
        }

        public final String sgXstV() {
            return this.eszJ2B0a;
        }

        public final Long supclA() {
            return O5Z56VT6.this.aB0u11();
        }

        public final boolean sxIF4R1() {
            return this.c1pvtY;
        }

        public final boolean tV9jQB5() {
            return O5Z56VT6.this.iQJlO();
        }

        public final boolean u4hrVG5i() {
            return O5Z56VT6.this.rD35B();
        }

        public final void uYRSwDm(boolean z10) {
            this.qLLw0g = z10;
        }

        public final String wZvYQ() {
            return O5Z56VT6.this.asrpyB();
        }

        public final String wtGiK9b() {
            return O5Z56VT6.this.oFBLnx7();
        }

        public final void wzitIAJ8(boolean z10) {
            this.oyaOvpOs = z10;
        }

        public final boolean xAepMXB() {
            return O5Z56VT6.this.r1Qlf();
        }

        public final PhoenixUiConfig yRhi0ouT() {
            return this.n84TFkA9;
        }

        public final String ydGaB1bU() {
            return O5Z56VT6.this.ajI4U();
        }

        public final void yeAakhkZ(boolean z10) {
            this.rjljd6i = z10;
        }

        public final String yiLiUsMh() {
            return (String) this.uYRSwDm.getValue();
        }

        public final String z3luKc() {
            return O5Z56VT6.this.supclA();
        }

        public final boolean zgyCN88q() {
            return O5Z56VT6.this.pe41HzYS();
        }

        public final String zlPyDfl() {
            return O5Z56VT6.this.pIeOLUO0();
        }
    }

    public O5Z56VT6(Bundle containerBundle, ContainerType containerType) {
        Intrinsics.checkNotNullParameter(containerBundle, "containerBundle");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        this.eszJ2B0a = containerBundle;
        this.aXYSYCVY = containerType;
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerRepository", "Init : Bundle Value as " + containerBundle);
        Object objClone = containerBundle.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type android.os.Bundle");
        this.eLbhX59K = (Bundle) objClone;
        this.zDWsfFRp = LazyKt.lazy(new Function0() { // from class: Yi.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.yRR2N(this.njNibPNp);
            }
        });
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: Yi.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.iqeJCB(this.njNibPNp);
            }
        });
        this.osx7Pl0E = LazyKt.lazy(new Function0() { // from class: Yi.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.leZeY(this.njNibPNp);
            }
        });
        this.dUI84 = LazyKt.lazy(new Function0() { // from class: Yi.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.tF6en9aP(this.njNibPNp);
            }
        });
        this.oZ7qYn = LazyKt.lazy(new Function0() { // from class: Yi.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.qTUhfZ(this.njNibPNp);
            }
        });
    }

    public static final Zi.RFQ3AA8 iqeJCB(O5Z56VT6 o5z56vt6) {
        return new Zi.RFQ3AA8(o5z56vt6.eszJ2B0a);
    }

    public static /* synthetic */ String ixFdeR(O5Z56VT6 o5z56vt6, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return o5z56vt6.pjLCAo(str, str2);
    }

    public static /* synthetic */ Integer k85yoboL(O5Z56VT6 o5z56vt6, String str, Integer num, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        return o5z56vt6.jQ1un5PA(str, num);
    }

    public static final Zi.U080F leZeY(O5Z56VT6 o5z56vt6) {
        Bundle bundle = o5z56vt6.eszJ2B0a.getBundle("Phoenix SDK Params");
        return bundle != null ? new Zi.U080F(bundle) : new Zi.U080F(new Bundle());
    }

    public static final Zi.VI3TfJlk qTUhfZ(O5Z56VT6 o5z56vt6) {
        Bundle bundle = o5z56vt6.eszJ2B0a.getBundle("sParams");
        return bundle != null ? new Zi.VI3TfJlk(bundle) : new Zi.VI3TfJlk(new Bundle());
    }

    public static /* synthetic */ boolean rxiMtKDl(O5Z56VT6 o5z56vt6, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return o5z56vt6.elpzZmY(str, z10);
    }

    public static final Zi.SFMiYa tF6en9aP(O5Z56VT6 o5z56vt6) {
        String strRCZ0V = o5z56vt6.rCZ0V();
        if (strRCZ0V != null) {
            return new Zi.SFMiYa(strRCZ0V);
        }
        return null;
    }

    public static final MY3jR yRR2N(O5Z56VT6 o5z56vt6) {
        return o5z56vt6.new MY3jR();
    }

    public final Long aB0u11() {
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8;
        Integer numDUI84;
        if (oG3PNj().eszJ2B0a("loaderTimeout")) {
            Integer numDUI85 = oG3PNj().dUI84("loaderTimeout");
            if (numDUI85 != null) {
                return Long.valueOf(numDUI85.intValue());
            }
            return null;
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s9 = o2Yc6s8();
        if (vI3TfJlkO2Yc6s9 == null || !vI3TfJlkO2Yc6s9.eszJ2B0a("loaderTimeout") || (vI3TfJlkO2Yc6s8 = o2Yc6s8()) == null || (numDUI84 = vI3TfJlkO2Yc6s8.dUI84("loaderTimeout")) == null) {
            return null;
        }
        return Long.valueOf(numDUI84.intValue());
    }

    public final String ajI4U() {
        return oG3PNj().oZ7qYn("ContainerTempPluginProviderKey");
    }

    public final void akPTh9t(boolean z10) {
        gGesuy64().uYRSwDm(z10);
    }

    public final String asrpyB() {
        return oG3PNj().oZ7qYn("defaultTitle");
    }

    public final PhoenixLaunchAnalytics ax4dV() {
        String strFk0tr = gGesuy64().fk0tr();
        boolean zXAepMXB = gGesuy64().xAepMXB();
        String strJNLC3lHE = gGesuy64().jNLC3lHE();
        if (strJNLC3lHE == null) {
            strJNLC3lHE = gGesuy64().sgXstV();
        }
        return new PhoenixLaunchAnalytics(strFk0tr, zXAepMXB, strJNLC3lHE, gGesuy64().sgXstV(), gGesuy64().aNB31q(), false, false, 96, null);
    }

    public final boolean bJd1xA() {
        return oG3PNj().eLbhX59K("renderScreenFromBottom", false);
    }

    public final boolean bYzRfh() {
        Zi.U080F u080fPfHToxF = pfHToxF();
        if (u080fPfHToxF != null) {
            return u080fPfHToxF.aXYSYCVY("paytmChangeWebSetting");
        }
        return false;
    }

    public final String baBvqf() {
        return gGesuy64().eTQUrp().length() == 0 ? "Custom DeepLink" : gGesuy64().eTQUrp();
    }

    public final int cNOKsX() {
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8;
        if (oG3PNj().eszJ2B0a("loader_height_popup")) {
            return oG3PNj().osx7Pl0E("loader_height_popup", Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN);
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s9 = o2Yc6s8();
        return (vI3TfJlkO2Yc6s9 == null || !vI3TfJlkO2Yc6s9.eszJ2B0a("loader_height_popup") || (vI3TfJlkO2Yc6s8 = o2Yc6s8()) == null) ? Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN : vI3TfJlkO2Yc6s8.osx7Pl0E("loader_height_popup", Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN);
    }

    public final String cSo0B() {
        return oG3PNj().oZ7qYn("referrer");
    }

    public final Bundle cn2fu() {
        this.eszJ2B0a.putBundle("internalErrorBundle", zlPyDfl());
        this.eszJ2B0a.putBoolean("isFromDeeplink", gGesuy64().xAepMXB());
        return this.eszJ2B0a;
    }

    public final void dSqtT(boolean z10) {
        gGesuy64().yeAakhkZ(z10);
    }

    public final boolean e0iijGfH() {
        Zi.U080F u080fPfHToxF = pfHToxF();
        if (u080fPfHToxF != null) {
            return u080fPfHToxF.aXYSYCVY("allow3PCookie");
        }
        return false;
    }

    public final String e13FQ6() {
        String strOZ7qYn = oG3PNj().oZ7qYn("url_asset_path");
        if (strOZ7qYn != null) {
            return strOZ7qYn;
        }
        return null;
    }

    public final void eS7gMnr(net.one97.paytm.phoenix.plugin.W7Cnq5 w7Cnq5) {
        gGesuy64().rxiMtKDl(w7Cnq5);
    }

    public final boolean elpzZmY(String str, boolean z10) {
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8;
        if (oG3PNj().eszJ2B0a(str)) {
            return oG3PNj().aXYSYCVY(str);
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s9 = o2Yc6s8();
        return (vI3TfJlkO2Yc6s9 == null || !vI3TfJlkO2Yc6s9.eszJ2B0a(str) || (vI3TfJlkO2Yc6s8 = o2Yc6s8()) == null) ? z10 : vI3TfJlkO2Yc6s8.aXYSYCVY(str);
    }

    public final boolean fDw2PHn() {
        return !elpzZmY("webViewLongPress", false);
    }

    public final boolean fJF5ikJ() {
        return PhoenixConfigUtils.eszJ2B0a.yxejkub("merchant_analytics_enable");
    }

    public final String g6RGH0() {
        String strOZ7qYn;
        Zi.U080F u080fPfHToxF = pfHToxF();
        if (u080fPfHToxF != null && (strOZ7qYn = u080fPfHToxF.oZ7qYn("vertical_name")) != null) {
            return strOZ7qYn;
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8 = o2Yc6s8();
        String strOZ7qYn2 = vI3TfJlkO2Yc6s8 != null ? vI3TfJlkO2Yc6s8.oZ7qYn("vertical_name") : null;
        if (strOZ7qYn2 != null) {
            return strOZ7qYn2;
        }
        String strOZ7qYn3 = oG3PNj().oZ7qYn("vertical_name");
        return strOZ7qYn3 == null ? "H5" : strOZ7qYn3;
    }

    public final MY3jR gGesuy64() {
        return (MY3jR) this.zDWsfFRp.getValue();
    }

    public final String gbFHS2() {
        String strOZ7qYn;
        Zi.U080F u080fPfHToxF = pfHToxF();
        return (u080fPfHToxF == null || (strOZ7qYn = u080fPfHToxF.oZ7qYn("appType")) == null) ? "" : strOZ7qYn;
    }

    public final boolean h50zL1N() {
        if (gGesuy64().gA0EO()) {
            return oG3PNj().eLbhX59K("showProgress", true);
        }
        return false;
    }

    public final Bundle hFmLjv() {
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8 = o2Yc6s8();
        if (vI3TfJlkO2Yc6s8 != null) {
            return vI3TfJlkO2Yc6s8.ivfTYNl();
        }
        return null;
    }

    public final String htsFy() {
        String strOZ7qYn;
        String strOZ7qYn2 = oG3PNj().oZ7qYn("appUniqueId");
        if (strOZ7qYn2 != null) {
            return strOZ7qYn2;
        }
        Zi.U080F u080fPfHToxF = pfHToxF();
        return (u080fPfHToxF == null || (strOZ7qYn = u080fPfHToxF.oZ7qYn("appUniqueId")) == null) ? "" : strOZ7qYn;
    }

    public final boolean hykDcAq() {
        Zi.U080F u080fPfHToxF = pfHToxF();
        boolean zELbhX59K = u080fPfHToxF != null ? u080fPfHToxF.eLbhX59K("setSupportMultipleWindows", true) : true;
        return zELbhX59K ? oG3PNj().eLbhX59K("setSupportMultipleWindows", true) : zELbhX59K;
    }

    public final boolean iH2Sq1o7() {
        if (xtDvlagA()) {
            return xtDvlagA() && fJF5ikJ();
        }
        return true;
    }

    public final boolean iQJlO() {
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8;
        if (oG3PNj().eszJ2B0a("phoenixPopup")) {
            return oG3PNj().eLbhX59K("phoenixPopup", false);
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s9 = o2Yc6s8();
        if (vI3TfJlkO2Yc6s9 == null || !vI3TfJlkO2Yc6s9.eszJ2B0a("phoenixPopup") || (vI3TfJlkO2Yc6s8 = o2Yc6s8()) == null) {
            return false;
        }
        return vI3TfJlkO2Yc6s8.eLbhX59K("phoenixPopup", false);
    }

    public final JSONObject iQPti() {
        return gGesuy64().bzHsCEa();
    }

    public final boolean jAMNa31d() {
        Zi.U080F u080fPfHToxF = pfHToxF();
        if (u080fPfHToxF != null) {
            return u080fPfHToxF.aXYSYCVY("disablePhoenixBridges");
        }
        return false;
    }

    public final Integer jQ1un5PA(String str, Integer num) {
        if (oG3PNj().eszJ2B0a(str)) {
            return oG3PNj().dUI84(str);
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8 = o2Yc6s8();
        if (vI3TfJlkO2Yc6s8 == null || !vI3TfJlkO2Yc6s8.eszJ2B0a(str)) {
            return num;
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s9 = o2Yc6s8();
        if (vI3TfJlkO2Yc6s9 != null) {
            return vI3TfJlkO2Yc6s9.dUI84(str);
        }
        return null;
    }

    public final Zi.SFMiYa jwHWK() {
        return (Zi.SFMiYa) this.dUI84.getValue();
    }

    public final boolean k1RnCK1W() {
        return oG3PNj().aXYSYCVY("ENABLE_ON_DEMAND_WEB_LOAD_START");
    }

    public final boolean k3b39g5() {
        return oG3PNj().aXYSYCVY("enableCropper");
    }

    public final void ksKCnVS(String currentUrl) {
        Intrinsics.checkNotNullParameter(currentUrl, "currentUrl");
        gGesuy64().k85yoboL(currentUrl);
    }

    public final boolean kuaYnerb() {
        boolean zAXYSYCVY = oG3PNj().aXYSYCVY("auto_focus_required");
        if (zAXYSYCVY) {
            return zAXYSYCVY;
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8 = o2Yc6s8();
        if (vI3TfJlkO2Yc6s8 != null) {
            return vI3TfJlkO2Yc6s8.aXYSYCVY("auto_focus_required");
        }
        return false;
    }

    public final JSONObject nCkWf() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Si.MY3jR.oyaOvpOs(jSONObject, "titleColor", ixFdeR(this, "titleColor", null, 2, null));
        Si.MY3jR.oyaOvpOs(jSONObject, "titleBarColor", ixFdeR(this, "titleBarColor", null, 2, null));
        Si.MY3jR.oyaOvpOs(jSONObject, "paytmChangeStatusBarColor", ixFdeR(this, "paytmChangeStatusBarColor", null, 2, null));
        Si.MY3jR.oyaOvpOs(jSONObject, "paytmChangeBackButtonColor", ixFdeR(this, "paytmChangeBackButtonColor", null, 2, null));
        Si.MY3jR.oyaOvpOs(jSONObject, "backBtnTextColor", ixFdeR(this, "backBtnTextColor", null, 2, null));
        Si.MY3jR.oyaOvpOs(jSONObject, "statusBarStyle", k85yoboL(this, "statusBarStyle", null, 2, null));
        return jSONObject;
    }

    public final String nZaGFW() {
        return oG3PNj().oZ7qYn("navColor");
    }

    public final Zi.VI3TfJlk o2Yc6s8() {
        return (Zi.VI3TfJlk) this.oZ7qYn.getValue();
    }

    public final String oFBLnx7() {
        String strOZ7qYn;
        Zi.U080F u080fPfHToxF = pfHToxF();
        return (u080fPfHToxF == null || (strOZ7qYn = u080fPfHToxF.oZ7qYn("app_name")) == null) ? "" : strOZ7qYn;
    }

    public final Zi.RFQ3AA8 oG3PNj() {
        return (Zi.RFQ3AA8) this.ivfTYNl.getValue();
    }

    public final boolean oZuW0() {
        return oG3PNj().aXYSYCVY("showCrossButton");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    public final void oqgjooY(Bundle bundleData) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(bundleData, "bundleData");
        if (bundleData.containsKey(OAuthDataProviderImpl.IS_DARK_MODE)) {
            boolValueOf = Boolean.valueOf(bundleData.getBoolean(OAuthDataProviderImpl.IS_DARK_MODE));
        } else {
            Bundle bundle = bundleData.getBundle("Phoenix SDK Params");
            if (bundle == null || !bundle.containsKey(OAuthDataProviderImpl.IS_DARK_MODE)) {
                Bundle bundle2 = bundleData.getBundle("sParams");
                if (bundle2 == null || !bundle2.containsKey(OAuthDataProviderImpl.IS_DARK_MODE)) {
                    boolValueOf = Boolean.valueOf(Xi.AAnYcst.eszJ2B0a.eLbhX59K());
                } else {
                    Bundle bundle3 = bundleData.getBundle("sParams");
                    if (bundle3 != null) {
                        boolValueOf = Boolean.valueOf(bundle3.getBoolean(OAuthDataProviderImpl.IS_DARK_MODE));
                    } else {
                        boolValueOf = null;
                    }
                }
            } else {
                Bundle bundle4 = bundleData.getBundle("Phoenix SDK Params");
                if (bundle4 != null) {
                    boolValueOf = Boolean.valueOf(bundle4.getBoolean(OAuthDataProviderImpl.IS_DARK_MODE));
                } else {
                    boolValueOf = null;
                }
            }
        }
        this.rjljd6i = boolValueOf;
    }

    public final void owktvLvb(PhoenixUiConfig uiConfig) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        gGesuy64().fDw2PHn(uiConfig);
        wZvYQ();
    }

    public final void pCNha(boolean z10) {
        gGesuy64().jQ1un5PA(z10);
    }

    public final boolean pGHyP(String sParamKey, boolean z10) {
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8;
        Intrinsics.checkNotNullParameter(sParamKey, "sParamKey");
        if (oG3PNj().eszJ2B0a(sParamKey)) {
            return oG3PNj().aXYSYCVY(sParamKey);
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s9 = o2Yc6s8();
        return (vI3TfJlkO2Yc6s9 == null || !vI3TfJlkO2Yc6s9.eszJ2B0a(sParamKey) || (vI3TfJlkO2Yc6s8 = o2Yc6s8()) == null) ? z10 : vI3TfJlkO2Yc6s8.aXYSYCVY(sParamKey);
    }

    public final String pIeOLUO0() {
        return oG3PNj().rjljd6i("landscape", "");
    }

    public final String pXVfQS() {
        String strOZ7qYn;
        Zi.U080F u080fPfHToxF = pfHToxF();
        return (u080fPfHToxF == null || (strOZ7qYn = u080fPfHToxF.oZ7qYn("category")) == null) ? "" : strOZ7qYn;
    }

    public final boolean pe41HzYS() {
        Zi.U080F u080fPfHToxF = pfHToxF();
        if (u080fPfHToxF != null) {
            return u080fPfHToxF.aXYSYCVY("setScreenModeSecure");
        }
        return false;
    }

    public final Zi.U080F pfHToxF() {
        return (Zi.U080F) this.osx7Pl0E.getValue();
    }

    public final String pjLCAo(String str, String str2) {
        if (oG3PNj().eszJ2B0a(str)) {
            return oG3PNj().oZ7qYn(str);
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8 = o2Yc6s8();
        if (vI3TfJlkO2Yc6s8 == null || !vI3TfJlkO2Yc6s8.eszJ2B0a(str)) {
            return str2;
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s9 = o2Yc6s8();
        if (vI3TfJlkO2Yc6s9 != null) {
            return vI3TfJlkO2Yc6s9.oZ7qYn(str);
        }
        return null;
    }

    public final PhoenixMiniAppDialogItems pv6OM() {
        Zi.U080F u080fPfHToxF = pfHToxF();
        String strOZ7qYn = u080fPfHToxF != null ? u080fPfHToxF.oZ7qYn("title") : null;
        Zi.U080F u080fPfHToxF2 = pfHToxF();
        String strOZ7qYn2 = u080fPfHToxF2 != null ? u080fPfHToxF2.oZ7qYn("subtitle") : null;
        Zi.U080F u080fPfHToxF3 = pfHToxF();
        String strOZ7qYn3 = u080fPfHToxF3 != null ? u080fPfHToxF3.oZ7qYn(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON) : null;
        Zi.U080F u080fPfHToxF4 = pfHToxF();
        String strOZ7qYn4 = u080fPfHToxF4 != null ? u080fPfHToxF4.oZ7qYn("path") : null;
        Zi.U080F u080fPfHToxF5 = pfHToxF();
        String strOZ7qYn5 = u080fPfHToxF5 != null ? u080fPfHToxF5.oZ7qYn("qParam") : null;
        Zi.U080F u080fPfHToxF6 = pfHToxF();
        return new PhoenixMiniAppDialogItems(strOZ7qYn2, strOZ7qYn, gGesuy64().jNLC3lHE(), strOZ7qYn3, gGesuy64().wtGiK9b(), strOZ7qYn4, strOZ7qYn5, u080fPfHToxF6 != null ? u080fPfHToxF6.oZ7qYn("clientId") : null);
    }

    public final boolean pwNLHN6() {
        return oG3PNj().eLbhX59K("paytmShowTitleBar", true);
    }

    public final Bundle qCP0O() {
        Object objClone = this.eLbhX59K.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type android.os.Bundle");
        return (Bundle) objClone;
    }

    public final boolean r1Qlf() {
        Zi.U080F u080fPfHToxF = pfHToxF();
        if (u080fPfHToxF != null) {
            return u080fPfHToxF.aXYSYCVY("isFromDeeplink");
        }
        return false;
    }

    public final PhoenixLaunchAnalytics r5PETn() {
        if (!oG3PNj().eszJ2B0a("phoenixLaunchAnalytics")) {
            return ax4dV();
        }
        try {
            Bundle bundleIvfTYNl = oG3PNj().ivfTYNl();
            Parcelable parcelable = null;
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    if (bundleIvfTYNl != null) {
                        parcelable = (Parcelable) bundleIvfTYNl.getParcelable("phoenixLaunchAnalytics", PhoenixLaunchAnalytics.class);
                    }
                } else if (bundleIvfTYNl != null) {
                    parcelable = bundleIvfTYNl.getParcelable("phoenixLaunchAnalytics");
                }
            } catch (Throwable th2) {
                YcaGN.eszJ2B0a.aXYSYCVY("PARCELABLE_ERROR", String.valueOf(th2.getMessage()));
            }
            PhoenixLaunchAnalytics phoenixLaunchAnalytics = (PhoenixLaunchAnalytics) parcelable;
            return phoenixLaunchAnalytics == null ? ax4dV() : phoenixLaunchAnalytics;
        } catch (Throwable unused) {
            return ax4dV();
        }
    }

    public final String rCZ0V() {
        String strOZ7qYn;
        Zi.U080F u080fPfHToxF = pfHToxF();
        if (u080fPfHToxF != null && (strOZ7qYn = u080fPfHToxF.oZ7qYn("deeplink")) != null) {
            return strOZ7qYn;
        }
        String strOZ7qYn2 = oG3PNj().oZ7qYn(KYCConstants.EXTRA_DEEPLINK_DATA);
        if (strOZ7qYn2 != null) {
            return strOZ7qYn2;
        }
        String strOZ7qYn3 = oG3PNj().oZ7qYn("deeplink");
        if (strOZ7qYn3 != null) {
            return strOZ7qYn3;
        }
        return null;
    }

    public final boolean rD35B() {
        if (gGesuy64().gA0EO()) {
            return oG3PNj().eLbhX59K("showLoading", false);
        }
        return false;
    }

    public final boolean rE2D9ww() {
        return oG3PNj().aXYSYCVY("overrideCrossToBack");
    }

    public final String sgCXktTD() {
        Zi.U080F u080fPfHToxF = pfHToxF();
        if (u080fPfHToxF != null) {
            return u080fPfHToxF.oZ7qYn("loaderType");
        }
        return null;
    }

    public final String supclA() {
        return oG3PNj().rjljd6i("backBehavior", "back");
    }

    public final String sxIF4R1() {
        String strN84TFkA9;
        Zi.SFMiYa sFMiYaJwHWK = jwHWK();
        return (sFMiYaJwHWK == null || (strN84TFkA9 = sFMiYaJwHWK.n84TFkA9()) == null) ? "" : strN84TFkA9;
    }

    public final void tLvuDX9(String str) {
        gGesuy64().ixFdeR(str);
    }

    public final boolean tV9jQB5() {
        return oG3PNj().eLbhX59K("showTitleBar", true);
    }

    public final int u4hrVG5i() {
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8;
        if (oG3PNj().eszJ2B0a("loader_opaqueness")) {
            return oG3PNj().osx7Pl0E("loader_opaqueness", 1);
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s9 = o2Yc6s8();
        if (vI3TfJlkO2Yc6s9 == null || !vI3TfJlkO2Yc6s9.eszJ2B0a("loader_opaqueness") || (vI3TfJlkO2Yc6s8 = o2Yc6s8()) == null) {
            return 1;
        }
        return vI3TfJlkO2Yc6s8.osx7Pl0E("loader_opaqueness", 1);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009a  */
    public final void vBYu1(Bundle bundleData) {
        String string;
        Intrinsics.checkNotNullParameter(bundleData, "bundleData");
        PhoenixCommonUtils.eszJ2B0a.dUI84(this.eszJ2B0a);
        Set<String> setKeySet = bundleData.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            if (Intrinsics.areEqual(str, "sParams")) {
                Bundle bundle = bundleData.getBundle("sParams");
                if (bundle != null) {
                    this.eszJ2B0a.putBundle("sParams", bundle);
                    Zi.VI3TfJlk vI3TfJlkO2Yc6s8 = o2Yc6s8();
                    if (vI3TfJlkO2Yc6s8 != null) {
                        vI3TfJlkO2Yc6s8.zPJpxWz(bundle);
                    }
                }
            } else if (Intrinsics.areEqual(str, "Phoenix SDK Params")) {
                Bundle bundle2 = bundleData.getBundle("Phoenix SDK Params");
                if (bundle2 != null) {
                    this.eszJ2B0a.putBundle("Phoenix SDK Params", bundle2);
                    Zi.U080F u080fPfHToxF = pfHToxF();
                    if (u080fPfHToxF != null) {
                        u080fPfHToxF.zPJpxWz(bundle2);
                    }
                }
            } else {
                this.eszJ2B0a.putAll(bundleData);
            }
        }
        this.eLbhX59K.putAll(this.eszJ2B0a);
        String strE13FQ6 = e13FQ6();
        if (strE13FQ6 == null || (string = StringsKt.trim((CharSequence) strE13FQ6).toString()) == null) {
            string = "";
        } else {
            if (!StringsKt.startsWith$default(string, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(string, "https://", false, 2, (Object) null)) {
                string = UvR31Td.dUI84(string);
            }
            if (string == null) {
                string = "";
            }
        }
        tLvuDX9(string);
        ksKCnVS(string);
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixContainerRepository", "original Bundle Value as " + this.eLbhX59K);
        ycaGN.eszJ2B0a("PhoenixContainerRepository", "Updated Bundle Value as " + this.eszJ2B0a);
    }

    public final void wZvYQ() {
        Map mapF4bPf = gGesuy64().f4bPf();
        PhoenixUiConfig phoenixUiConfigYRhi0ouT = gGesuy64().yRhi0ouT();
        if (phoenixUiConfigYRhi0ouT != null) {
            mapF4bPf.put("titleBarColor", phoenixUiConfigYRhi0ouT.getTitleBarConfig().getTitleBarColor());
            mapF4bPf.put("titleColor", phoenixUiConfigYRhi0ouT.getTitleBarConfig().getTitleTextColor());
            mapF4bPf.put("paytmChangeBackButtonColor", phoenixUiConfigYRhi0ouT.getTitleBarConfig().getBackButtonColor());
            mapF4bPf.put("backBtnTextColor", phoenixUiConfigYRhi0ouT.getTitleBarConfig().getBackButtonTextColor());
            mapF4bPf.put("paytmChangeStatusBarColor", phoenixUiConfigYRhi0ouT.getStatusBarConfig().getStatusBarColor());
            mapF4bPf.put("statusBarStyle", Integer.valueOf(phoenixUiConfigYRhi0ouT.getStatusBarConfig().getStatusBarStyle()));
        }
    }

    public final UrlRedirectionData wzitIAJ8() {
        Zi.U080F u080fPfHToxF = pfHToxF();
        Boolean boolValueOf = u080fPfHToxF != null ? Boolean.valueOf(u080fPfHToxF.aXYSYCVY("enable")) : null;
        Zi.U080F u080fPfHToxF2 = pfHToxF();
        return new UrlRedirectionData(boolValueOf, u080fPfHToxF2 != null ? Boolean.valueOf(u080fPfHToxF2.aXYSYCVY("allowRedirection")) : null, null, null, null, null, 60, null);
    }

    public final boolean xAepMXB() {
        return oG3PNj().eLbhX59K("renderWithinSafeArea", true);
    }

    public final boolean xtDvlagA() {
        return StringsKt.equals(gGesuy64().jdF33N(), "EXTERNAL_TRANSACTIONAL", true) || StringsKt.equals(gGesuy64().jdF33N(), "EXTERNAL_NON_TRANSACTIONAL", true);
    }

    public final Bundle yRhi0ouT() {
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8;
        if (oG3PNj().eszJ2B0a("loaderConfig")) {
            return oG3PNj().zDWsfFRp("loaderConfig");
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s9 = o2Yc6s8();
        if (vI3TfJlkO2Yc6s9 == null || !vI3TfJlkO2Yc6s9.eszJ2B0a("loaderConfig") || (vI3TfJlkO2Yc6s8 = o2Yc6s8()) == null) {
            return null;
        }
        return vI3TfJlkO2Yc6s8.zDWsfFRp("loaderConfig");
    }

    public final boolean yeAakhkZ() {
        Xi.AAnYcst aAnYcst = Xi.AAnYcst.eszJ2B0a;
        if (!aAnYcst.aXYSYCVY()) {
            return false;
        }
        Boolean bool = this.rjljd6i;
        if (bool != null) {
            return bool != null ? bool.booleanValue() : aAnYcst.aXYSYCVY();
        }
        Zi.VI3TfJlk vI3TfJlkO2Yc6s8 = o2Yc6s8();
        if (vI3TfJlkO2Yc6s8 != null && vI3TfJlkO2Yc6s8.eszJ2B0a(OAuthDataProviderImpl.IS_DARK_MODE)) {
            Zi.VI3TfJlk vI3TfJlkO2Yc6s9 = o2Yc6s8();
            return Intrinsics.areEqual(vI3TfJlkO2Yc6s9 != null ? Boolean.valueOf(vI3TfJlkO2Yc6s9.eLbhX59K(OAuthDataProviderImpl.IS_DARK_MODE, false)) : null, Boolean.TRUE);
        }
        if (oG3PNj().eszJ2B0a(OAuthDataProviderImpl.IS_DARK_MODE)) {
            return oG3PNj().eLbhX59K(OAuthDataProviderImpl.IS_DARK_MODE, false);
        }
        if (cn2fu().getInt(SprintAnalyticsParams.ERROR_TYPE, 0) != 0) {
            return true;
        }
        return aAnYcst.aXYSYCVY();
    }

    public final String zgyCN88q() {
        return TextUtils.isEmpty(gGesuy64().jNLC3lHE()) ? gGesuy64().sgXstV() : gGesuy64().jNLC3lHE();
    }

    public final Bundle zlPyDfl() {
        Bundle bundle = new Bundle();
        bundle.putString("category", gGesuy64().eTQUrp());
        bundle.putString(KYCConstants.EXTRA_DEEPLINK_DATA, gGesuy64().jNLC3lHE());
        bundle.putString("aid", gGesuy64().fk0tr());
        bundle.putString("app_name", gGesuy64().wtGiK9b());
        bundle.putString("appType", gGesuy64().jdF33N());
        return bundle;
    }

    public final String dhljW() {
        String strOZ7qYn;
        Zi.U080F u080fPfHToxF = pfHToxF();
        if (u080fPfHToxF != null && (strOZ7qYn = u080fPfHToxF.oZ7qYn(fsCaRAQgJwKsm.skcAzm)) != null) {
            return strOZ7qYn;
        }
        return "custom";
    }
}
