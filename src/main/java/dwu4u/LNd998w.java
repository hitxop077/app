package dwu4u;

import android.R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final Map aXYSYCVY = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        Unknown(-1),
        Core(0),
        AppEvents(65536),
        CodelessEvents(65792),
        CloudBridge(67584),
        RestrictiveDataFiltering(66048),
        AAM(66304),
        PrivacyProtection(66560),
        SuggestedEvents(66561),
        IntelligentIntegrity(66562),
        ModelRequest(66563),
        ProtectedMode(66564),
        MACARuleMatching(66565),
        BlocklistEvents(66566),
        FilterRedactedEvents(66567),
        FilterSensitiveParams(66568),
        EventDeactivation(66816),
        OnDeviceEventProcessing(67072),
        OnDevicePostInstallEventProcessing(67073),
        IapLogging(67328),
        IapLoggingLib2(67329),
        Instrument(131072),
        CrashReport(131328),
        CrashShield(131329),
        ThreadCheck(131330),
        ErrorReport(131584),
        AnrReport(131840),
        Monitoring(196608),
        ServiceUpdateCompliance(196864),
        Megatron(262144),
        Elora(327680),
        Login(16777216),
        ChromeCustomTabsPrefetching(R.attr.theme),
        IgnoreAppSwitchToLoggedOut(R.id.background),
        BypassAppSwitch(R.style.Animation),
        Share(33554432);

        public static final MY3jR Companion = new MY3jR(null);
        private final int code;

        /* JADX INFO: renamed from: dwu4u.LNd998w$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C1327AAnYcst {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[AAnYcst.valuesCustom().length];
                iArr[AAnYcst.Core.ordinal()] = 1;
                iArr[AAnYcst.AppEvents.ordinal()] = 2;
                iArr[AAnYcst.CodelessEvents.ordinal()] = 3;
                iArr[AAnYcst.RestrictiveDataFiltering.ordinal()] = 4;
                iArr[AAnYcst.Instrument.ordinal()] = 5;
                iArr[AAnYcst.CrashReport.ordinal()] = 6;
                iArr[AAnYcst.CrashShield.ordinal()] = 7;
                iArr[AAnYcst.ThreadCheck.ordinal()] = 8;
                iArr[AAnYcst.ErrorReport.ordinal()] = 9;
                iArr[AAnYcst.AnrReport.ordinal()] = 10;
                iArr[AAnYcst.AAM.ordinal()] = 11;
                iArr[AAnYcst.CloudBridge.ordinal()] = 12;
                iArr[AAnYcst.PrivacyProtection.ordinal()] = 13;
                iArr[AAnYcst.SuggestedEvents.ordinal()] = 14;
                iArr[AAnYcst.IntelligentIntegrity.ordinal()] = 15;
                iArr[AAnYcst.ProtectedMode.ordinal()] = 16;
                iArr[AAnYcst.MACARuleMatching.ordinal()] = 17;
                iArr[AAnYcst.BlocklistEvents.ordinal()] = 18;
                iArr[AAnYcst.FilterRedactedEvents.ordinal()] = 19;
                iArr[AAnYcst.FilterSensitiveParams.ordinal()] = 20;
                iArr[AAnYcst.ModelRequest.ordinal()] = 21;
                iArr[AAnYcst.EventDeactivation.ordinal()] = 22;
                iArr[AAnYcst.OnDeviceEventProcessing.ordinal()] = 23;
                iArr[AAnYcst.OnDevicePostInstallEventProcessing.ordinal()] = 24;
                iArr[AAnYcst.IapLogging.ordinal()] = 25;
                iArr[AAnYcst.IapLoggingLib2.ordinal()] = 26;
                iArr[AAnYcst.Monitoring.ordinal()] = 27;
                iArr[AAnYcst.Megatron.ordinal()] = 28;
                iArr[AAnYcst.Elora.ordinal()] = 29;
                iArr[AAnYcst.ServiceUpdateCompliance.ordinal()] = 30;
                iArr[AAnYcst.Login.ordinal()] = 31;
                iArr[AAnYcst.ChromeCustomTabsPrefetching.ordinal()] = 32;
                iArr[AAnYcst.IgnoreAppSwitchToLoggedOut.ordinal()] = 33;
                iArr[AAnYcst.BypassAppSwitch.ordinal()] = 34;
                iArr[AAnYcst.Share.ordinal()] = 35;
                eszJ2B0a = iArr;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final AAnYcst eszJ2B0a(int i10) {
                AAnYcst[] aAnYcstArrValuesCustom = AAnYcst.valuesCustom();
                int length = aAnYcstArrValuesCustom.length;
                int i11 = 0;
                while (i11 < length) {
                    AAnYcst aAnYcst = aAnYcstArrValuesCustom[i11];
                    i11++;
                    if (aAnYcst.code == i10) {
                        return aAnYcst;
                    }
                }
                return AAnYcst.Unknown;
            }

            public MY3jR() {
            }
        }

        AAnYcst(int i10) {
            this.code = i10;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static AAnYcst[] valuesCustom() {
            AAnYcst[] aAnYcstArrValuesCustom = values();
            return (AAnYcst[]) Arrays.copyOf(aAnYcstArrValuesCustom, aAnYcstArrValuesCustom.length);
        }

        public final AAnYcst getParent() {
            int i10 = this.code;
            if ((i10 & 255) > 0) {
                return Companion.eszJ2B0a(i10 & (-256));
            }
            if ((65280 & i10) > 0) {
                return Companion.eszJ2B0a(i10 & (-65536));
            }
            return (16711680 & i10) > 0 ? Companion.eszJ2B0a(i10 & p497q7.SFMiYa.QR_KEY_BLACK) : Companion.eszJ2B0a(0);
        }

        public final String toKey() {
            return Intrinsics.stringPlus("FBSDKFeature", this);
        }

        @Override // java.lang.Enum
        public String toString() {
            switch (C1327AAnYcst.eszJ2B0a[ordinal()]) {
                case 1:
                    return "CoreKit";
                case 2:
                    return "AppEvents";
                case 3:
                    return "CodelessEvents";
                case 4:
                    return "RestrictiveDataFiltering";
                case 5:
                    return "Instrument";
                case 6:
                    return "CrashReport";
                case 7:
                    return "CrashShield";
                case 8:
                    return "ThreadCheck";
                case 9:
                    return "ErrorReport";
                case 10:
                    return "AnrReport";
                case 11:
                    return "AAM";
                case 12:
                    return "AppEventsCloudbridge";
                case 13:
                    return "PrivacyProtection";
                case 14:
                    return "SuggestedEvents";
                case 15:
                    return "IntelligentIntegrity";
                case 16:
                    return "ProtectedMode";
                case 17:
                    return "MACARuleMatching";
                case 18:
                    return "BlocklistEvents";
                case 19:
                    return "FilterRedactedEvents";
                case 20:
                    return "FilterSensitiveParams";
                case 21:
                    return "ModelRequest";
                case 22:
                    return "EventDeactivation";
                case 23:
                    return "OnDeviceEventProcessing";
                case 24:
                    return "OnDevicePostInstallEventProcessing";
                case 25:
                    return "IAPLogging";
                case 26:
                    return "IAPLoggingLib2";
                case 27:
                    return "Monitoring";
                case 28:
                    return "Megatron";
                case 29:
                    return "Elora";
                case 30:
                    return "ServiceUpdateCompliance";
                case 31:
                    return "LoginKit";
                case 32:
                    return "ChromeCustomTabsPrefetching";
                case 33:
                    return "IgnoreAppSwitchToLoggedOut";
                case 34:
                    return "BypassAppSwitch";
                case 35:
                    return "ShareKit";
                default:
                    return SDKConstants.UNKNOWN;
            }
        }
    }

    /* JADX INFO: renamed from: dwu4u.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1328LNd998w implements W7Cnq5.MY3jR {
        public final /* synthetic */ AAnYcst aXYSYCVY;
        public final /* synthetic */ MY3jR eszJ2B0a;

        public C1328LNd998w(MY3jR mY3jR, AAnYcst aAnYcst) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = aAnYcst;
        }

        @Override // dwu4u.W7Cnq5.MY3jR
        public void onCompleted() {
            MY3jR mY3jR = this.eszJ2B0a;
            LNd998w lNd998w = LNd998w.eszJ2B0a;
            mY3jR.eszJ2B0a(LNd998w.dUI84(this.aXYSYCVY));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        void eszJ2B0a(boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.valuesCustom().length];
            iArr[AAnYcst.RestrictiveDataFiltering.ordinal()] = 1;
            iArr[AAnYcst.Instrument.ordinal()] = 2;
            iArr[AAnYcst.CrashReport.ordinal()] = 3;
            iArr[AAnYcst.CrashShield.ordinal()] = 4;
            iArr[AAnYcst.ThreadCheck.ordinal()] = 5;
            iArr[AAnYcst.ErrorReport.ordinal()] = 6;
            iArr[AAnYcst.AnrReport.ordinal()] = 7;
            iArr[AAnYcst.AAM.ordinal()] = 8;
            iArr[AAnYcst.CloudBridge.ordinal()] = 9;
            iArr[AAnYcst.PrivacyProtection.ordinal()] = 10;
            iArr[AAnYcst.SuggestedEvents.ordinal()] = 11;
            iArr[AAnYcst.IntelligentIntegrity.ordinal()] = 12;
            iArr[AAnYcst.ModelRequest.ordinal()] = 13;
            iArr[AAnYcst.EventDeactivation.ordinal()] = 14;
            iArr[AAnYcst.OnDeviceEventProcessing.ordinal()] = 15;
            iArr[AAnYcst.OnDevicePostInstallEventProcessing.ordinal()] = 16;
            iArr[AAnYcst.IapLogging.ordinal()] = 17;
            iArr[AAnYcst.IapLoggingLib2.ordinal()] = 18;
            iArr[AAnYcst.ProtectedMode.ordinal()] = 19;
            iArr[AAnYcst.MACARuleMatching.ordinal()] = 20;
            iArr[AAnYcst.BlocklistEvents.ordinal()] = 21;
            iArr[AAnYcst.FilterRedactedEvents.ordinal()] = 22;
            iArr[AAnYcst.FilterSensitiveParams.ordinal()] = 23;
            iArr[AAnYcst.ChromeCustomTabsPrefetching.ordinal()] = 24;
            iArr[AAnYcst.Monitoring.ordinal()] = 25;
            iArr[AAnYcst.IgnoreAppSwitchToLoggedOut.ordinal()] = 26;
            iArr[AAnYcst.BypassAppSwitch.ordinal()] = 27;
            eszJ2B0a = iArr;
        }
    }

    public static final boolean dUI84(AAnYcst feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (AAnYcst.Unknown == feature) {
            return false;
        }
        if (AAnYcst.Core == feature) {
            return true;
        }
        String string = ui8rywy.O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).getString(feature.toKey(), null);
        if (string != null && Intrinsics.areEqual(string, ui8rywy.O5Z56VT6.eImdmIyv())) {
            return false;
        }
        AAnYcst parent = feature.getParent();
        if (parent == feature) {
            return eszJ2B0a.ivfTYNl(feature);
        }
        return dUI84(parent) && eszJ2B0a.ivfTYNl(feature);
    }

    public static final void eLbhX59K(AAnYcst feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        ui8rywy.O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).edit().putString(feature.toKey(), ui8rywy.O5Z56VT6.eImdmIyv()).apply();
    }

    public static final void eszJ2B0a(AAnYcst feature, MY3jR callback) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(callback, "callback");
        W7Cnq5 w7Cnq5 = W7Cnq5.eszJ2B0a;
        W7Cnq5.oZ7qYn(new C1328LNd998w(callback, feature));
    }

    public static final AAnYcst zDWsfFRp(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        eszJ2B0a.osx7Pl0E();
        for (Map.Entry entry : aXYSYCVY.entrySet()) {
            AAnYcst aAnYcst = (AAnYcst) entry.getKey();
            String[] strArr = (String[]) entry.getValue();
            int length = strArr.length;
            int i10 = 0;
            while (i10 < length) {
                String str = strArr[i10];
                i10++;
                if (StringsKt.startsWith$default(className, str, false, 2, (Object) null)) {
                    return aAnYcst;
                }
            }
        }
        return AAnYcst.Unknown;
    }

    public final boolean aXYSYCVY(AAnYcst aAnYcst) {
        switch (RFQ3AA8.eszJ2B0a[aAnYcst.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
                return false;
            default:
                return true;
        }
    }

    public final boolean ivfTYNl(AAnYcst aAnYcst) {
        boolean zAXYSYCVY = aXYSYCVY(aAnYcst);
        W7Cnq5 w7Cnq5 = W7Cnq5.eszJ2B0a;
        return W7Cnq5.zDWsfFRp(aAnYcst.toKey(), ui8rywy.O5Z56VT6.uTIfLNK0(), zAXYSYCVY);
    }

    public final synchronized void osx7Pl0E() {
        Map map = aXYSYCVY;
        if (map.isEmpty()) {
            map.put(AAnYcst.AAM, new String[]{"com.facebook.appevents.aam."});
            map.put(AAnYcst.CodelessEvents, new String[]{"com.facebook.appevents.codeless."});
            map.put(AAnYcst.CloudBridge, new String[]{"com.facebook.appevents.cloudbridge."});
            map.put(AAnYcst.ErrorReport, new String[]{"com.facebook.internal.instrument.errorreport."});
            map.put(AAnYcst.AnrReport, new String[]{"com.facebook.internal.instrument.anrreport."});
            map.put(AAnYcst.PrivacyProtection, new String[]{"com.facebook.appevents.ml."});
            map.put(AAnYcst.SuggestedEvents, new String[]{"com.facebook.appevents.suggestedevents."});
            map.put(AAnYcst.RestrictiveDataFiltering, new String[]{"com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager"});
            map.put(AAnYcst.IntelligentIntegrity, new String[]{"com.facebook.appevents.integrity.IntegrityManager"});
            map.put(AAnYcst.ProtectedMode, new String[]{"com.facebook.appevents.integrity.ProtectedModeManager"});
            map.put(AAnYcst.MACARuleMatching, new String[]{"com.facebook.appevents.integrity.MACARuleMatchingManager"});
            map.put(AAnYcst.BlocklistEvents, new String[]{"com.facebook.appevents.integrity.BlocklistEventsManager"});
            map.put(AAnYcst.FilterRedactedEvents, new String[]{"com.facebook.appevents.integrity.RedactedEventsManager"});
            map.put(AAnYcst.FilterSensitiveParams, new String[]{"com.facebook.appevents.integrity.SensitiveParamsManager"});
            map.put(AAnYcst.EventDeactivation, new String[]{"com.facebook.appevents.eventdeactivation."});
            map.put(AAnYcst.OnDeviceEventProcessing, new String[]{"com.facebook.appevents.ondeviceprocessing."});
            map.put(AAnYcst.IapLogging, new String[]{"com.facebook.appevents.iap."});
            map.put(AAnYcst.Monitoring, new String[]{"com.facebook.internal.logging.monitor"});
        }
    }
}
