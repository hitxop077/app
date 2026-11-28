package net.one97.paytm.oauth.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AL02fFI {
    public static final AL02fFI eszJ2B0a = new AL02fFI();

    public final HashMap eszJ2B0a() {
        Context applicationContext;
        String strANB31q;
        Context applicationContext2 = OauthModule.uTIfLNK0().getApplicationContext();
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Authorization", OauthModule.q1ORKN().zDWsfFRp());
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        if (n1vNRFSdUTIfLNK0 != null && (applicationContext = n1vNRFSdUTIfLNK0.getApplicationContext()) != null && (strANB31q = p497q7.Lx1jI.aNB31q(applicationContext)) != null) {
            map.put("x-app-version", strANB31q);
        }
        map.put("x-epoch", String.valueOf(System.currentTimeMillis() / ((long) 1000)));
        try {
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            map.put("x-device-manufacturer", StringsKt.replace$default(MANUFACTURER, " ", "_", false, 4, (Object) null));
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            map.put("x-device-name", StringsKt.replace$default(MODEL, " ", "_", false, 4, (Object) null));
            map.put("x-device-identifier", UjGBKKw.ivfTYNl(null, 1, null));
            map.put("x-short-device-id", UjGBKKw.dUI84(null, 1, null));
        } catch (UnsupportedEncodingException e10) {
            e10.getMessage();
        }
        if (!TextUtils.isEmpty(p497q7.Lx1jI.h50zL1N(applicationContext2))) {
            map.put("x-latitude", p497q7.Lx1jI.h50zL1N(applicationContext2));
        }
        if (!TextUtils.isEmpty(p497q7.Lx1jI.sxIF4R1(applicationContext2))) {
            map.put("x-longitude", p497q7.Lx1jI.sxIF4R1(applicationContext2));
        }
        return map;
    }
}
