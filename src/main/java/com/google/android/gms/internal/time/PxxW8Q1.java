package com.google.android.gms.internal.time;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.Formattable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PxxW8Q1 extends WNxFDvX implements GOAYge {
    public final StringBuilder ivfTYNl;
    public int osx7Pl0E;
    public final Object[] zDWsfFRp;

    public PxxW8Q1(Jgaqro jgaqro, Object[] objArr, StringBuilder sb2) {
        super(jgaqro);
        this.osx7Pl0E = 0;
        this.zDWsfFRp = objArr;
        this.ivfTYNl = sb2;
    }

    public static StringBuilder q1ORKN(JnxaAci jnxaAci, StringBuilder sb2) {
        if (jnxaAci.zzh() == null) {
            sb2.append(A1EmNsWL.eszJ2B0a(jnxaAci.oZ7qYn()));
            return sb2;
        }
        PxxW8Q1 pxxW8Q1 = new PxxW8Q1(jnxaAci.zzh(), jnxaAci.uYRSwDm(), sb2);
        StringBuilder sb3 = (StringBuilder) pxxW8Q1.rjljd6i();
        if (jnxaAci.uYRSwDm().length > pxxW8Q1.dUI84()) {
            sb3.append(" [ERROR: UNUSED LOG ARGUMENTS]");
        }
        return sb3;
    }

    public static void uTIfLNK0(StringBuilder sb2, Object obj, String str) {
        sb2.append("[INVALID: format=");
        sb2.append(str);
        sb2.append(", type=");
        sb2.append(obj.getClass().getCanonicalName());
        sb2.append(", value=");
        sb2.append(A1EmNsWL.eszJ2B0a(obj));
        sb2.append("]");
    }

    @Override // com.google.android.gms.internal.time.GOAYge
    public final void aXYSYCVY(Object obj, RVhqXS rVhqXS, S9Hj6Bxi s9Hj6Bxi) {
        if ((obj instanceof Date) || (obj instanceof Calendar) || (obj instanceof Long)) {
            StringBuilder sb2 = new StringBuilder(Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
            s9Hj6Bxi.oZ7qYn(sb2);
            sb2.append(true != s9Hj6Bxi.qLLw0g() ? 't' : 'T');
            sb2.append(rVhqXS.zza());
            this.ivfTYNl.append(String.format(A1EmNsWL.eszJ2B0a, sb2.toString(), obj));
            return;
        }
        uTIfLNK0(this.ivfTYNl, obj, "%t" + rVhqXS.zza());
    }

    @Override // com.google.android.gms.internal.time.WNxFDvX
    public final /* bridge */ /* synthetic */ Object eLbhX59K() {
        oZ7qYn().aXYSYCVY(this.ivfTYNl, zPJpxWz(), this.osx7Pl0E, zPJpxWz().length());
        return this.ivfTYNl;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    /* JADX WARN: Code duplicated, block: B:16:0x0025  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    @Override // com.google.android.gms.internal.time.GOAYge
    public final void eszJ2B0a(Object obj, KPH7ZX6 kph7zx6, S9Hj6Bxi s9Hj6Bxi) {
        boolean zIsValidCodePoint;
        int iOrdinal = kph7zx6.zzd().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zIsValidCodePoint = obj instanceof Boolean;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw null;
                    }
                    if ((obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal)) {
                        zIsValidCodePoint = true;
                    } else {
                        zIsValidCodePoint = false;
                    }
                } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof BigInteger)) {
                    zIsValidCodePoint = true;
                } else {
                    zIsValidCodePoint = false;
                }
            } else if (obj instanceof Character) {
                zIsValidCodePoint = true;
            } else if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                zIsValidCodePoint = Character.isValidCodePoint(((Number) obj).intValue());
            } else {
                zIsValidCodePoint = false;
            }
            if (!zIsValidCodePoint) {
                uTIfLNK0(this.ivfTYNl, obj, kph7zx6.zze());
                return;
            }
        }
        StringBuilder sb2 = this.ivfTYNl;
        int iOrdinal2 = kph7zx6.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                if (s9Hj6Bxi.zPJpxWz()) {
                    sb2.append(obj);
                    return;
                }
            } else if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3) {
                    if (iOrdinal2 == 5 && s9Hj6Bxi.ivfTYNl(128, false, false).equals(s9Hj6Bxi)) {
                        A1EmNsWL.aXYSYCVY(sb2, (Number) obj, s9Hj6Bxi);
                        return;
                    }
                } else if (s9Hj6Bxi.zPJpxWz()) {
                    sb2.append(obj);
                    return;
                }
            } else if (s9Hj6Bxi.zPJpxWz()) {
                if (obj instanceof Character) {
                    sb2.append(obj);
                    return;
                }
                int iIntValue = ((Number) obj).intValue();
                if ((iIntValue >>> 16) == 0) {
                    sb2.append((char) iIntValue);
                    return;
                } else {
                    sb2.append(Character.toChars(iIntValue));
                    return;
                }
            }
        } else if (obj instanceof Formattable) {
            A1EmNsWL.eLbhX59K((Formattable) obj, sb2, s9Hj6Bxi);
            return;
        } else if (s9Hj6Bxi.zPJpxWz()) {
            sb2.append(A1EmNsWL.eszJ2B0a(obj));
            return;
        }
        String strZze = kph7zx6.zze();
        if (!s9Hj6Bxi.zPJpxWz()) {
            int iZza = kph7zx6.zza();
            if (s9Hj6Bxi.qLLw0g()) {
                iZza &= 65503;
            }
            StringBuilder sb3 = new StringBuilder(Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
            s9Hj6Bxi.oZ7qYn(sb3);
            sb3.append((char) iZza);
            strZze = sb3.toString();
        }
        sb2.append(String.format(A1EmNsWL.eszJ2B0a, strZze, obj));
    }

    @Override // com.google.android.gms.internal.time.GOAYge
    public final void ivfTYNl() {
        this.ivfTYNl.append(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
    }

    @Override // com.google.android.gms.internal.time.WNxFDvX
    public final void osx7Pl0E(int i10, int i11, JWMyM jWMyM) {
        oZ7qYn().aXYSYCVY(this.ivfTYNl, zPJpxWz(), this.osx7Pl0E, i10);
        jWMyM.zDWsfFRp(this, this.zDWsfFRp);
        this.osx7Pl0E = i11;
    }

    @Override // com.google.android.gms.internal.time.GOAYge
    public final void zDWsfFRp() {
        this.ivfTYNl.append("[ERROR: MISSING LOG ARGUMENT]");
    }
}
