package com.google.android.gms.internal.time;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SvaBAkIt implements CadWAic {
    public static final Set ivfTYNl = new HashSet(Arrays.asList(Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class));
    public final StringBuilder eLbhX59K;
    public boolean zDWsfFRp = false;
    public final String eszJ2B0a = "[CONTEXT ";
    public final String aXYSYCVY = " ]";

    public SvaBAkIt(String str, String str2, StringBuilder sb2) {
        this.eLbhX59K = sb2;
    }

    public static int eLbhX59K(String str, int i10) {
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < ' ' || cCharAt == '\"' || cCharAt == '\\') {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public final void aXYSYCVY() {
        if (this.zDWsfFRp) {
            this.eLbhX59K.append(this.aXYSYCVY);
        }
    }

    @Override // com.google.android.gms.internal.time.CadWAic
    public final void eszJ2B0a(String str, Object obj) {
        if (this.zDWsfFRp) {
            this.eLbhX59K.append(' ');
        } else {
            if (this.eLbhX59K.length() > 0) {
                StringBuilder sb2 = this.eLbhX59K;
                sb2.append((sb2.length() > 1000 || this.eLbhX59K.indexOf("\n") != -1) ? '\n' : ' ');
            }
            this.eLbhX59K.append(this.eszJ2B0a);
            this.zDWsfFRp = true;
        }
        StringBuilder sb3 = this.eLbhX59K;
        sb3.append(str);
        sb3.append('=');
        if (obj == null) {
            sb3.append(true);
            return;
        }
        if (ivfTYNl.contains(obj.getClass())) {
            sb3.append(obj);
            return;
        }
        sb3.append(Typography.quote);
        String string = obj.toString();
        int i10 = 0;
        while (true) {
            int iELbhX59K = eLbhX59K(string, i10);
            if (iELbhX59K == -1) {
                sb3.append((CharSequence) string, i10, string.length());
                sb3.append(Typography.quote);
                return;
            }
            sb3.append((CharSequence) string, i10, iELbhX59K);
            i10 = iELbhX59K + 1;
            char cCharAt = string.charAt(iELbhX59K);
            if (cCharAt == '\t') {
                cCharAt = 't';
            } else if (cCharAt == '\n') {
                cCharAt = 'n';
            } else if (cCharAt == '\r') {
                cCharAt = 'r';
            } else if (cCharAt != '\"' && cCharAt != '\\') {
                sb3.append((char) 65533);
            }
            sb3.append("\\");
            sb3.append(cCharAt);
        }
    }
}
