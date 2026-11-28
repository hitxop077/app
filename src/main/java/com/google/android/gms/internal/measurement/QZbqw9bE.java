package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QZbqw9bE implements GYgUjW6 {
    public final androidx.collection.ZQB7k eszJ2B0a;

    public QZbqw9bE(androidx.collection.ZQB7k zQB7k) {
        this.eszJ2B0a = zQB7k;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0019 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    /* JADX WARN: Code duplicated, block: B:8:0x000e  */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x001b, please report this as an issue */
    @Override // com.google.android.gms.internal.measurement.GYgUjW6
    public final String eszJ2B0a(Uri uri, String str, String str2, String str3) {
        androidx.collection.ZQB7k zQB7k;
        if (uri == null) {
            if (str == null) {
                zQB7k = null;
            }
            if (zQB7k == null) {
                return null;
            }
            if (str2 != null) {
                str3 = str2 + str3;
            }
            return (String) zQB7k.get(str3);
        }
        str = uri.toString();
        androidx.collection.ZQB7k zQB7k2 = this.eszJ2B0a;
        if (zQB7k2 == null) {
            zQB7k = null;
        } else {
            zQB7k = (androidx.collection.ZQB7k) zQB7k2.get(str);
        }
        if (zQB7k == null) {
            return null;
        }
        if (str2 != null) {
            str3 = str2 + str3;
        }
        return (String) zQB7k.get(str3);
    }
}
