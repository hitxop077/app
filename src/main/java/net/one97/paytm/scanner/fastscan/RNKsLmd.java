package net.one97.paytm.scanner.fastscan;

import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RNKsLmd implements ScanConfigStore {
    public static final /* synthetic */ KProperty[] aXYSYCVY = {Reflection.property1(new PropertyReference1Impl(RNKsLmd.class, "isRecentsEnabled", "isRecentsEnabled()Z", 0)), Reflection.property1(new PropertyReference1Impl(RNKsLmd.class, "showMyQrOnScanner", "getShowMyQrOnScanner()Z", 0)), Reflection.property1(new PropertyReference1Impl(RNKsLmd.class, "myQrRedirectDeeplink", "getMyQrRedirectDeeplink()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(RNKsLmd.class, "enableScannerNetAnimation", "getEnableScannerNetAnimation()Z", 0)), Reflection.property1(new PropertyReference1Impl(RNKsLmd.class, "enableDarkModePulseAnimation", "getEnableDarkModePulseAnimation()Z", 0)), Reflection.property1(new PropertyReference1Impl(RNKsLmd.class, "isAutoZoomEnabled", "isAutoZoomEnabled()Z", 0)), Reflection.property1(new PropertyReference1Impl(RNKsLmd.class, "isMotionDetectionEnabled", "isMotionDetectionEnabled()Z", 0)), Reflection.property1(new PropertyReference1Impl(RNKsLmd.class, "resolutionOptimization", "getResolutionOptimization()Z", 0)), Reflection.property1(new PropertyReference1Impl(RNKsLmd.class, "isFullScreenScannerEnabled", "isFullScreenScannerEnabled()Z", 0))};
    public static final Lazy dUI84;
    public static final P4.AAnYcst eLbhX59K;
    public static final RNKsLmd eszJ2B0a;
    public static final MY3jR ivfTYNl;
    public static final P4.AAnYcst oZ7qYn;
    public static final MY3jR osx7Pl0E;
    public static final MY3jR q1ORKN;
    public static final P4.AAnYcst qLLw0g;
    public static final P4.AAnYcst rjljd6i;
    public static final Lazy uTIfLNK0;
    public static final MY3jR uYRSwDm;
    public static final boolean zDWsfFRp;
    public static final P4.AAnYcst zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ReadOnlyProperty {
        public final Function0 aXYSYCVY;
        public Object eLbhX59K;
        public final Object eszJ2B0a;
        public final MY3jR zDWsfFRp;

        /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.RNKsLmd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1968MY3jR {
            public static final C1968MY3jR eszJ2B0a = new C1968MY3jR();
        }

        public MY3jR(Object obj, Function0 getValue) {
            Intrinsics.checkNotNullParameter(getValue, "getValue");
            this.eszJ2B0a = obj;
            this.aXYSYCVY = getValue;
            this.eLbhX59K = C1968MY3jR.eszJ2B0a;
            this.zDWsfFRp = this;
        }

        @Override // kotlin.properties.ReadOnlyProperty
        public Object getValue(Object obj, KProperty property) {
            Object obj2;
            Intrinsics.checkNotNullParameter(property, "property");
            Object obj3 = this.eLbhX59K;
            C1968MY3jR c1968MY3jR = C1968MY3jR.eszJ2B0a;
            if (obj3 != c1968MY3jR) {
                return obj3;
            }
            synchronized (this.zDWsfFRp) {
                try {
                    obj2 = this.eLbhX59K;
                    if (obj2 == c1968MY3jR) {
                        Object objInvoke = this.aXYSYCVY.invoke();
                        if (objInvoke == null) {
                            objInvoke = this.eszJ2B0a;
                        }
                        obj2 = objInvoke;
                        this.eLbhX59K = obj2;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return obj2;
        }
    }

    static {
        RNKsLmd rNKsLmd = new RNKsLmd();
        eszJ2B0a = rNKsLmd;
        eLbhX59K = P4.RFQ3AA8.eszJ2B0a(ScanPayGtmKeys.KEY_ENABLE_RECENTS, new Function1() { // from class: net.one97.paytm.scanner.fastscan.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RNKsLmd.mTWLV((p763z6.AAnYcst) obj));
            }
        });
        zDWsfFRp = true;
        ivfTYNl = rNKsLmd.zPJpxWz(ScanPayGtmKeys.KEY_SHOW_SCAN_MY_QR, false);
        osx7Pl0E = rNKsLmd.rtsRj(ScanPayGtmKeys.KEY_SCAN_MY_QR_REDIRECT_DEEPLINK, "paytmmp://hamburger");
        dUI84 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.PGzD6265
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RNKsLmd.jAM6dcNA();
            }
        });
        oZ7qYn = P4.RFQ3AA8.eszJ2B0a(ScanPayGtmKeys.IS_SCANNER_NET_ANIM_ENABLED, new Function1() { // from class: net.one97.paytm.scanner.fastscan.AliKj1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RNKsLmd.uTIfLNK0((p763z6.AAnYcst) obj));
            }
        });
        rjljd6i = P4.RFQ3AA8.eszJ2B0a(ScanPayGtmKeys.IS_DARK_MODE_PULSE_ANIM_ENABLED, new Function1() { // from class: net.one97.paytm.scanner.fastscan.ItX6BnZf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RNKsLmd.q1ORKN((p763z6.AAnYcst) obj));
            }
        });
        zPJpxWz = P4.RFQ3AA8.eszJ2B0a(ScanPayGtmKeys.KEY_SCANNER_AUTO_ZOOM_ENABLED, new Function1() { // from class: net.one97.paytm.scanner.fastscan.GMtmhHQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RNKsLmd.uYRSwDm((p763z6.AAnYcst) obj));
            }
        });
        qLLw0g = P4.RFQ3AA8.eszJ2B0a(ScanPayGtmKeys.KEY_MOTION_DETECTION_ENABLED, new Function1() { // from class: net.one97.paytm.scanner.fastscan.ZKBAd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RNKsLmd.yxejkub((p763z6.AAnYcst) obj));
            }
        });
        q1ORKN = rNKsLmd.zPJpxWz(ScanPayGtmKeys.IS_RESOLUTION_OPTIMIZATION_ENABLED, false);
        uTIfLNK0 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.EY5bX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RNKsLmd.rJCQt16();
            }
        });
        uYRSwDm = rNKsLmd.zPJpxWz(ScanPayGtmKeys.KEY_ENABLE_FULL_SCREEN_SCANNER, false);
    }

    public static final Gm.MY3jR jAM6dcNA() {
        Object objM429constructorimpl;
        String stringFromGTM = p454op.AAnYcst.zDWsfFRp().getStringFromGTM(ScanPayGtmKeys.KEY_SCANNER_SCANOSAUR_CONFIG);
        if (stringFromGTM == null || StringsKt.isBlank(stringFromGTM)) {
            return new Gm.MY3jR(0, 0, 3, null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl((Gm.MY3jR) new Gson().fromJson(stringFromGTM, Gm.MY3jR.class));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            Ac.HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
            thM432exceptionOrNullimpl.getMessage();
        }
        Gm.MY3jR mY3jR = new Gm.MY3jR(0, 0, 3, null);
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = mY3jR;
        }
        return (Gm.MY3jR) objM429constructorimpl;
    }

    public static final boolean mTWLV(p763z6.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2 != p763z6.AAnYcst.LOW;
    }

    public static final String oyaOvpOs(String str, String str2) {
        return p454op.AAnYcst.zDWsfFRp().getStringFromGTM(str, str2);
    }

    public static final boolean q1ORKN(p763z6.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2 == p763z6.AAnYcst.HIGH;
    }

    public static final Boolean qLLw0g(String str, boolean z10) {
        return Boolean.valueOf(p454op.AAnYcst.zDWsfFRp().getBooleanFromGTM(str, z10));
    }

    public static final Regex rJCQt16() {
        try {
            String stringFromGTM = p454op.AAnYcst.zDWsfFRp().getStringFromGTM(ScanPayGtmKeys.KEY_PRIORITY_QR_PAYEE_REGEX, "^(paytmocl\\.[dse].+@axisbank|yespay\\.pt(ds|ms|es).+@yesbankltd)|(.+@(paytm|ptaxis|ptsbi|pthdfc|ptyes))$");
            Intrinsics.checkNotNullExpressionValue(stringFromGTM, "getStringFromGTM(...)");
            return new Regex(stringFromGTM);
        } catch (Throwable th2) {
            Ac.HicDZW.zDWsfFRp(th2);
            return new Regex("^(paytmocl\\.[dse].+@axisbank|yespay\\.pt(ds|ms|es).+@yesbankltd)|(.+@(paytm|ptaxis|ptsbi|pthdfc|ptyes))$");
        }
    }

    public static final boolean uTIfLNK0(p763z6.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2 == p763z6.AAnYcst.HIGH;
    }

    public static final boolean uYRSwDm(p763z6.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return false;
    }

    public static final boolean yxejkub(p763z6.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return false;
    }

    @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
    public boolean getEnableDarkModePulseAnimation() {
        return rjljd6i.getValue(this, aXYSYCVY[4]).booleanValue();
    }

    @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
    public boolean getEnableScannerNetAnimation() {
        return oZ7qYn.getValue(this, aXYSYCVY[3]).booleanValue();
    }

    @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
    public String getMyQrRedirectDeeplink() {
        return (String) osx7Pl0E.getValue(this, aXYSYCVY[2]);
    }

    @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
    public Regex getPriorityQrPayeeRegex() {
        return (Regex) uTIfLNK0.getValue();
    }

    @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
    public boolean getResolutionOptimization() {
        return ((Boolean) q1ORKN.getValue(this, aXYSYCVY[7])).booleanValue();
    }

    @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
    public Gm.MY3jR getScanosaurConfig() {
        return (Gm.MY3jR) dUI84.getValue();
    }

    @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
    public boolean getShowMyQrOnScanner() {
        return ((Boolean) ivfTYNl.getValue(this, aXYSYCVY[1])).booleanValue();
    }

    @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
    public boolean isAutoZoomEnabled() {
        return zPJpxWz.getValue(this, aXYSYCVY[5]).booleanValue();
    }

    @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
    public boolean isFullScreenScannerEnabled() {
        return ((Boolean) uYRSwDm.getValue(this, aXYSYCVY[8])).booleanValue();
    }

    @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
    public boolean isGrowthWidgetEnabled() {
        return zDWsfFRp;
    }

    @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
    public boolean isMotionDetectionEnabled() {
        return qLLw0g.getValue(this, aXYSYCVY[6]).booleanValue();
    }

    @Override // net.one97.paytm.scanner.fastscan.ScanConfigStore
    public boolean isRecentsEnabled() {
        return eLbhX59K.getValue(this, aXYSYCVY[0]).booleanValue();
    }

    public final MY3jR rtsRj(final String key, final String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return new MY3jR(defaultValue, new Function0() { // from class: net.one97.paytm.scanner.fastscan.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RNKsLmd.oyaOvpOs(key, defaultValue);
            }
        });
    }

    public final MY3jR zPJpxWz(final String key, final boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new MY3jR(Boolean.valueOf(z10), new Function0() { // from class: net.one97.paytm.scanner.fastscan.AfGFIA
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RNKsLmd.qLLw0g(key, z10);
            }
        });
    }
}
