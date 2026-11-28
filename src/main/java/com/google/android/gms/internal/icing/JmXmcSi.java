package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi implements AXWzg4r {
    public volatile AXWzg4r eszJ2B0a;

    public JmXmcSi(AXWzg4r aXWzg4r) {
        this.eszJ2B0a = aXWzg4r;
    }

    public final String toString() {
        Object string = this.eszJ2B0a;
        if (string == null) {
            StringBuilder sb2 = new StringBuilder(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL.length() + 25);
            sb2.append("<supplier that returned ");
            sb2.append(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
            sb2.append(">");
            string = sb2.toString();
        }
        String strValueOf = String.valueOf(string);
        StringBuilder sb3 = new StringBuilder(strValueOf.length() + 19);
        sb3.append("Suppliers.memoize(");
        sb3.append(strValueOf);
        sb3.append(")");
        return sb3.toString();
    }
}
