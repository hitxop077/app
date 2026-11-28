package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi {
    public final O5Z56VT6 aXYSYCVY;
    public O5Z56VT6 eLbhX59K;
    public final String eszJ2B0a;

    public /* synthetic */ JmXmcSi(String str, AXWzg4r aXWzg4r) {
        O5Z56VT6 o5z56vt6 = new O5Z56VT6();
        this.aXYSYCVY = o5z56vt6;
        this.eLbhX59K = o5z56vt6;
        str.getClass();
        this.eszJ2B0a = str;
    }

    public final JmXmcSi eszJ2B0a(Object obj) {
        O5Z56VT6 o5z56vt6 = new O5Z56VT6();
        this.eLbhX59K.aXYSYCVY = o5z56vt6;
        this.eLbhX59K = o5z56vt6;
        o5z56vt6.eszJ2B0a = obj;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.eszJ2B0a);
        sb2.append('{');
        O5Z56VT6 o5z56vt6 = this.aXYSYCVY.aXYSYCVY;
        String str = "";
        while (o5z56vt6 != null) {
            Object obj = o5z56vt6.eszJ2B0a;
            sb2.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            o5z56vt6 = o5z56vt6.aXYSYCVY;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
