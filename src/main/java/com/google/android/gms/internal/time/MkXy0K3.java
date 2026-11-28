package com.google.android.gms.internal.time;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MkXy0K3 {
    public final Class aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final long ivfTYNl;
    public final boolean zDWsfFRp;

    public MkXy0K3(String str, Class cls, boolean z10) {
        this(str, cls, z10, true);
    }

    public static MkXy0K3 zDWsfFRp(String str, Class cls) {
        return new MkXy0K3(str, cls, false, false);
    }

    public void aXYSYCVY(Object obj, CadWAic cadWAic) {
        cadWAic.eszJ2B0a(this.eszJ2B0a, obj);
    }

    public final void dUI84(Object obj, CadWAic cadWAic) {
        if (!this.zDWsfFRp || Mxizm49z.eszJ2B0a() <= 20) {
            aXYSYCVY(obj, cadWAic);
        } else {
            cadWAic.eszJ2B0a(this.eszJ2B0a, obj);
        }
    }

    public final long eLbhX59K() {
        return this.ivfTYNl;
    }

    public void eszJ2B0a(Iterator it2, CadWAic cadWAic) {
        while (it2.hasNext()) {
            aXYSYCVY(it2.next(), cadWAic);
        }
    }

    public final Object ivfTYNl(Object obj) {
        return this.aXYSYCVY.cast(obj);
    }

    public final void oZ7qYn(Iterator it2, CadWAic cadWAic) {
        C5n1dZn.zDWsfFRp(this.eLbhX59K, "non repeating key");
        if (!this.zDWsfFRp || Mxizm49z.eszJ2B0a() <= 20) {
            eszJ2B0a(it2, cadWAic);
        } else {
            while (it2.hasNext()) {
                cadWAic.eszJ2B0a(this.eszJ2B0a, it2.next());
            }
        }
    }

    public final String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final boolean rjljd6i() {
        return this.eLbhX59K;
    }

    public final String toString() {
        Class cls = this.aXYSYCVY;
        return getClass().getName() + "/" + this.eszJ2B0a + "[" + cls.getName() + "]";
    }

    public MkXy0K3(String str, Class cls, boolean z10, boolean z11) {
        C5n1dZn.aXYSYCVY(str);
        this.eszJ2B0a = str;
        this.aXYSYCVY = cls;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        int iIdentityHashCode = System.identityHashCode(this);
        long j10 = 0;
        for (int i10 = 0; i10 < 5; i10++) {
            j10 |= 1 << (iIdentityHashCode & 63);
            iIdentityHashCode >>>= 6;
        }
        this.ivfTYNl = j10;
    }
}
