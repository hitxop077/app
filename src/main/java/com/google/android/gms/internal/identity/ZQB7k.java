package com.google.android.gms.internal.identity;

import Ac.RFQ3AA8;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.LongCompanionObject;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ZQB7k {
    public static final SimpleDateFormat aXYSYCVY;
    public static final StringBuilder eLbhX59K;
    public static final SimpleDateFormat eszJ2B0a;

    static {
        Locale locale = Locale.ROOT;
        eszJ2B0a = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", locale);
        aXYSYCVY = new SimpleDateFormat("MM-dd HH:mm:ss", locale);
        eLbhX59K = new StringBuilder(33);
    }

    public static String aXYSYCVY(long j10) {
        String string;
        StringBuilder sb2 = eLbhX59K;
        synchronized (sb2) {
            sb2.setLength(0);
            eLbhX59K(j10, sb2);
            string = sb2.toString();
        }
        return string;
    }

    public static StringBuilder eLbhX59K(long j10, StringBuilder sb2) {
        if (j10 == 0) {
            sb2.append("0s");
            return sb2;
        }
        sb2.ensureCapacity(sb2.length() + 27);
        boolean z10 = false;
        if (j10 < 0) {
            sb2.append(RFQ3AA8.GTM_CONSTANTS_SEPERATER);
            if (j10 != Long.MIN_VALUE) {
                j10 = -j10;
            } else {
                j10 = LongCompanionObject.MAX_VALUE;
                z10 = true;
            }
        }
        if (j10 >= BonusExtensionDefaults.MILLIS_PER_DAY) {
            sb2.append(j10 / BonusExtensionDefaults.MILLIS_PER_DAY);
            sb2.append("d");
            j10 %= BonusExtensionDefaults.MILLIS_PER_DAY;
        }
        if (true == z10) {
            j10 = 25975808;
        }
        if (j10 >= BonusExtensionDefaults.MILLIS_PER_HOUR) {
            sb2.append(j10 / BonusExtensionDefaults.MILLIS_PER_HOUR);
            sb2.append("h");
            j10 %= BonusExtensionDefaults.MILLIS_PER_HOUR;
        }
        if (j10 >= 60000) {
            sb2.append(j10 / 60000);
            sb2.append(SFMiYa.CHANNELS_MERCHANT_TYPE);
            j10 %= 60000;
        }
        if (j10 >= 1000) {
            sb2.append(j10 / 1000);
            sb2.append("s");
            j10 %= 1000;
        }
        if (j10 > 0) {
            sb2.append(j10);
            sb2.append("ms");
        }
        return sb2;
    }

    public static String eszJ2B0a(long j10) {
        return j10 >= 0 ? eszJ2B0a.format(new Date(j10)) : Long.toString(j10);
    }
}
