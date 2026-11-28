package net.one97.paytm.phoenix.util;

import android.text.TextUtils;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class CuakH3s9 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r2.equals("SEMI-BOLD") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        if (r2.equals("BOLD") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        return new android.text.style.StyleSpan(1);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final android.text.style.StyleSpan aXYSYCVY(java.lang.String r2) {
        /*
            if (r2 == 0) goto Le
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toUpperCase(r0)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            goto Lf
        Le:
            r2 = 0
        Lf:
            r0 = 0
            if (r2 == 0) goto L51
            int r1 = r2.hashCode()
            switch(r1) {
                case -2125451728: goto L41;
                case 2044549: goto L32;
                case 1804446588: goto L23;
                case 2051801476: goto L1a;
                default: goto L19;
            }
        L19:
            goto L51
        L1a:
            java.lang.String r1 = "SEMI-BOLD"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L3a
            goto L51
        L23:
            java.lang.String r1 = "REGULAR"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L2c
            goto L51
        L2c:
            android.text.style.StyleSpan r2 = new android.text.style.StyleSpan
            r2.<init>(r0)
            return r2
        L32:
            java.lang.String r1 = "BOLD"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L51
        L3a:
            android.text.style.StyleSpan r2 = new android.text.style.StyleSpan
            r0 = 1
            r2.<init>(r0)
            return r2
        L41:
            java.lang.String r1 = "ITALIC"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L4a
            goto L51
        L4a:
            android.text.style.StyleSpan r2 = new android.text.style.StyleSpan
            r0 = 2
            r2.<init>(r0)
            return r2
        L51:
            android.text.style.StyleSpan r2 = new android.text.style.StyleSpan
            r2.<init>(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.util.CuakH3s9.aXYSYCVY(java.lang.String):android.text.style.StyleSpan");
    }

    public static final void eLbhX59K(TextView textView, String str) {
        if (TextUtils.isEmpty(str)) {
            if (textView != null) {
                textView.setVisibility(4);
            }
        } else if (textView != null) {
            textView.setText(str);
        }
    }

    public static final String eszJ2B0a(long j10) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        int hours = ((int) timeUnit.toHours(j10)) % 24;
        int minutes = ((int) timeUnit.toMinutes(j10)) % 60;
        int seconds = ((int) timeUnit.toSeconds(j10)) % 60;
        if (hours > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.ENGLISH, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(hours), Integer.valueOf(minutes), Integer.valueOf(seconds)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (minutes > 0) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.ENGLISH, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(minutes), Integer.valueOf(seconds)}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        if (seconds <= 0) {
            return "00:00";
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str3 = String.format(Locale.ENGLISH, "00:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(seconds)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }
}
