package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JhemOkF implements GJMKnq {
    public final JRn7sZ aXYSYCVY;
    public final boolean eLbhX59K;
    public final Si68Zh eszJ2B0a;
    public final M9pTPo zDWsfFRp;

    public JhemOkF(JRn7sZ jRn7sZ, M9pTPo m9pTPo, Si68Zh si68Zh) {
        this.aXYSYCVY = jRn7sZ;
        this.eLbhX59K = m9pTPo.zDWsfFRp(si68Zh);
        this.zDWsfFRp = m9pTPo;
        this.eszJ2B0a = si68Zh;
    }

    public static JhemOkF oZ7qYn(JRn7sZ jRn7sZ, M9pTPo m9pTPo, Si68Zh si68Zh) {
        return new JhemOkF(jRn7sZ, m9pTPo, si68Zh);
    }

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final int aXYSYCVY(Object obj) {
        JRn7sZ jRn7sZ = this.aXYSYCVY;
        int iIvfTYNl = jRn7sZ.ivfTYNl(jRn7sZ.qLLw0g(obj));
        return this.eLbhX59K ? iIvfTYNl + this.zDWsfFRp.aXYSYCVY(obj).eszJ2B0a() : iIvfTYNl;
    }

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final boolean dUI84(Object obj, Object obj2) {
        if (!this.aXYSYCVY.qLLw0g(obj).equals(this.aXYSYCVY.qLLw0g(obj2))) {
            return false;
        }
        if (this.eLbhX59K) {
            return this.zDWsfFRp.aXYSYCVY(obj).equals(this.zDWsfFRp.aXYSYCVY(obj2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final void eLbhX59K(Object obj, Object obj2) {
        HIlq5.uYRSwDm(this.aXYSYCVY, obj, obj2);
        if (this.eLbhX59K) {
            HIlq5.q1ORKN(this.zDWsfFRp, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final int eszJ2B0a(Object obj) {
        int iHashCode = this.aXYSYCVY.qLLw0g(obj).hashCode();
        return this.eLbhX59K ? (iHashCode * 53) + this.zDWsfFRp.aXYSYCVY(obj).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final void ivfTYNl(Object obj) {
        this.aXYSYCVY.q1ORKN(obj);
        this.zDWsfFRp.osx7Pl0E(obj);
    }

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final void osx7Pl0E(Object obj, byte[] bArr, int i10, int i11, PURLX purlx) {
        XxnYoM8 xxnYoM8 = (XxnYoM8) obj;
        if (xxnYoM8.zzb == AuAu3wwL.qLLw0g()) {
            xxnYoM8.zzb = AuAu3wwL.q1ORKN();
        }
        android.support.v4.media.MY3jR.eszJ2B0a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final void zDWsfFRp(Object obj, MGkQJbs mGkQJbs) {
        Iterator itQ1ORKN = this.zDWsfFRp.aXYSYCVY(obj).q1ORKN();
        if (itQ1ORKN.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(((Map.Entry) itQ1ORKN.next()).getKey());
            throw null;
        }
        JRn7sZ jRn7sZ = this.aXYSYCVY;
        jRn7sZ.zDWsfFRp(jRn7sZ.qLLw0g(obj), mGkQJbs);
    }

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final Object zza() {
        Si68Zh si68Zh = this.eszJ2B0a;
        return si68Zh instanceof XxnYoM8 ? ((XxnYoM8) si68Zh).sMxPLer() : si68Zh.eLbhX59K().egsKh();
    }

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final boolean zze(Object obj) {
        return this.zDWsfFRp.aXYSYCVY(obj).uYRSwDm();
    }
}
