package com.paytmbank.networkmodule;

import android.content.Context;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.io.File;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.CronetEngine;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class IvVqPzQ {
    public static CronetEngine aXYSYCVY;
    public static Boolean ivfTYNl;
    public static final IvVqPzQ eszJ2B0a = new IvVqPzQ();
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: com.paytmbank.networkmodule.ANa7XE
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return IvVqPzQ.osx7Pl0E();
        }
    });
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: com.paytmbank.networkmodule.CpUzy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return IvVqPzQ.dUI84();
        }
    });
    public static String osx7Pl0E = "";

    public static CronetEngine aXYSYCVY() {
        if (aXYSYCVY == null) {
            PBNetworkVolley.getTimeDiffFromStart();
            File file = new File(PBNetworkModule.getContext().getCacheDir(), "cronet-cache");
            if (!file.exists()) {
                file.mkdirs();
            }
            CronetEngine.Builder threadPriority = new CronetEngine.Builder(PBNetworkModule.getContext()).enableHttp2(true).enableBrotli(BcXKTU.zDWsfFRp()).enableQuic(PBNetworkModule.isHttp3Enabled()).setStoragePath(file.getAbsolutePath()).enableHttpCache(3, 10485760L).addQuicHint("www.google.com", 443, 443).addQuicHint("api.paytmbank.com", 443, 443).setUserAgent(PBNetworkModule.getUserAgent()).setThreadPriority(PBNetworkModule.getCronetThreadPriority());
            Intrinsics.checkNotNullExpressionValue(threadPriority, "setThreadPriority(...)");
            LinkedHashMap linkedHashMapAXYSYCVY = ZQB7k.aXYSYCVY(PBNetworkModule.getContext());
            Date date = new Date();
            date.setTime(253402108200000L);
            for (Map.Entry entry : linkedHashMapAXYSYCVY.entrySet()) {
                threadPriority.addPublicKeyPins((String) entry.getKey(), (Set) entry.getValue(), true, date);
            }
            if (!linkedHashMapAXYSYCVY.isEmpty()) {
                threadPriority.enablePublicKeyPinningBypassForLocalTrustAnchors(false);
            }
            CronetEngine cronetEngineBuild = threadPriority.build();
            Intrinsics.checkNotNullExpressionValue(cronetEngineBuild, "build(...)");
            aXYSYCVY = cronetEngineBuild;
            PBNetworkVolley.getTimeDiffFromStart();
        }
        return aXYSYCVY;
    }

    public static final ExecutorService dUI84() {
        return Executors.newFixedThreadPool(8);
    }

    public static boolean eLbhX59K() {
        try {
            if (ivfTYNl == null) {
                aXYSYCVY();
                ivfTYNl = Boolean.TRUE;
                PBNetworkVolley.getTimeDiffFromStart();
                PBNetworkModule.setNetworkStackUsed(CJRNetworkConstants.KEY_CRONET_STACK);
                if (PBNetworkModule.getProvider() != null) {
                    PBNetworkModule.setUserAgent(PBNetworkModule.getProvider().getUserAgent());
                }
            }
            Boolean bool = ivfTYNl;
            Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
            return bool.booleanValue();
        } catch (Exception e10) {
            e10.getMessage();
            osx7Pl0E = String.valueOf(e10.getMessage());
            ivfTYNl = Boolean.FALSE;
            return false;
        }
    }

    public static String eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a(context);
    }

    public static boolean ivfTYNl() {
        return com.google.android.gms.net.MY3jR.eszJ2B0a();
    }

    public static final ExecutorService osx7Pl0E() {
        return Executors.newFixedThreadPool(8);
    }

    public final synchronized boolean zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PBNetworkModule.isCronetEnabled() && eLbhX59K();
    }
}
