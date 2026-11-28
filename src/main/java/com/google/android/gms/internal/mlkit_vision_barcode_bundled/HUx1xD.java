package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HUx1xD {
    public static final HUx1xD zDWsfFRp = new HUx1xD(true);
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public final WK4bFH eszJ2B0a = new OKFkKs();

    public HUx1xD() {
    }

    public static int eszJ2B0a(FtzTzIH2 ftzTzIH2, Object obj) {
        int iZzd;
        int iEszJ2B0a;
        IY86dI iY86dIAXYSYCVY = ftzTzIH2.aXYSYCVY();
        int iZza = ftzTzIH2.zza();
        ftzTzIH2.ivfTYNl();
        int iEszJ2B0a2 = MCUSO.eszJ2B0a(iZza << 3);
        if (iY86dIAXYSYCVY == IY86dI.zzj) {
            Charset charset = S104V.eszJ2B0a;
            iEszJ2B0a2 += iEszJ2B0a2;
        }
        Sg6cNNJ sg6cNNJ = Sg6cNNJ.INT;
        int iAXYSYCVY = 4;
        switch (iY86dIAXYSYCVY.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iAXYSYCVY = 8;
                return iEszJ2B0a2 + iAXYSYCVY;
            case 1:
                ((Float) obj).getClass();
                return iEszJ2B0a2 + iAXYSYCVY;
            case 2:
                iAXYSYCVY = MCUSO.aXYSYCVY(((Long) obj).longValue());
                return iEszJ2B0a2 + iAXYSYCVY;
            case 3:
                iAXYSYCVY = MCUSO.aXYSYCVY(((Long) obj).longValue());
                return iEszJ2B0a2 + iAXYSYCVY;
            case 4:
                iAXYSYCVY = MCUSO.aXYSYCVY(((Integer) obj).intValue());
                return iEszJ2B0a2 + iAXYSYCVY;
            case 5:
                ((Long) obj).getClass();
                iAXYSYCVY = 8;
                return iEszJ2B0a2 + iAXYSYCVY;
            case 6:
                ((Integer) obj).getClass();
                return iEszJ2B0a2 + iAXYSYCVY;
            case 7:
                ((Boolean) obj).getClass();
                iAXYSYCVY = 1;
                return iEszJ2B0a2 + iAXYSYCVY;
            case 8:
                if (obj instanceof CPitRVD) {
                    iZzd = ((CPitRVD) obj).zzd();
                    iEszJ2B0a = MCUSO.eszJ2B0a(iZzd);
                    iAXYSYCVY = iEszJ2B0a + iZzd;
                } else {
                    iAXYSYCVY = MCUSO.wtGiK9b((String) obj);
                }
                return iEszJ2B0a2 + iAXYSYCVY;
            case 9:
                iAXYSYCVY = ((FgkUs1) obj).eszJ2B0a();
                return iEszJ2B0a2 + iAXYSYCVY;
            case 10:
                iAXYSYCVY = MCUSO.eTQUrp((FgkUs1) obj);
                return iEszJ2B0a2 + iAXYSYCVY;
            case 11:
                if (obj instanceof CPitRVD) {
                    iZzd = ((CPitRVD) obj).zzd();
                    iEszJ2B0a = MCUSO.eszJ2B0a(iZzd);
                } else {
                    iZzd = ((byte[]) obj).length;
                    iEszJ2B0a = MCUSO.eszJ2B0a(iZzd);
                }
                iAXYSYCVY = iEszJ2B0a + iZzd;
                return iEszJ2B0a2 + iAXYSYCVY;
            case 12:
                iAXYSYCVY = MCUSO.eszJ2B0a(((Integer) obj).intValue());
                return iEszJ2B0a2 + iAXYSYCVY;
            case 13:
                iAXYSYCVY = obj instanceof IGWlX ? MCUSO.aXYSYCVY(((IGWlX) obj).zza()) : MCUSO.aXYSYCVY(((Integer) obj).intValue());
                return iEszJ2B0a2 + iAXYSYCVY;
            case 14:
                ((Integer) obj).getClass();
                return iEszJ2B0a2 + iAXYSYCVY;
            case 15:
                ((Long) obj).getClass();
                iAXYSYCVY = 8;
                return iEszJ2B0a2 + iAXYSYCVY;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iAXYSYCVY = MCUSO.eszJ2B0a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iEszJ2B0a2 + iAXYSYCVY;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iAXYSYCVY = MCUSO.aXYSYCVY((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iEszJ2B0a2 + iAXYSYCVY;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static Object q1ORKN(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public static boolean uYRSwDm(Map.Entry entry) {
        FtzTzIH2 ftzTzIH2 = (FtzTzIH2) entry.getKey();
        if (ftzTzIH2.eLbhX59K() != Sg6cNNJ.MESSAGE) {
            return true;
        }
        ftzTzIH2.ivfTYNl();
        Object value = entry.getValue();
        if (value instanceof TEyEX) {
            return ((TEyEX) value).rJCQt16();
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public static final int yxejkub(Map.Entry entry) {
        FtzTzIH2 ftzTzIH2 = (FtzTzIH2) entry.getKey();
        Object value = entry.getValue();
        if (ftzTzIH2.eLbhX59K() != Sg6cNNJ.MESSAGE) {
            return eszJ2B0a(ftzTzIH2, value);
        }
        ftzTzIH2.ivfTYNl();
        ftzTzIH2.zDWsfFRp();
        int iZza = ((FtzTzIH2) entry.getKey()).zza();
        int iEszJ2B0a = MCUSO.eszJ2B0a(8);
        return iEszJ2B0a + iEszJ2B0a + MCUSO.eszJ2B0a(16) + MCUSO.eszJ2B0a(iZza) + MCUSO.eszJ2B0a(24) + MCUSO.eTQUrp((FgkUs1) value);
    }

    public static HUx1xD zDWsfFRp() {
        return zDWsfFRp;
    }

    public final int aXYSYCVY() {
        int iDUI84 = this.eszJ2B0a.dUI84();
        int iYxejkub = 0;
        for (int i10 = 0; i10 < iDUI84; i10++) {
            iYxejkub += yxejkub(this.eszJ2B0a.qLLw0g(i10));
        }
        Iterator it2 = this.eszJ2B0a.oZ7qYn().iterator();
        while (it2.hasNext()) {
            iYxejkub += yxejkub((Map.Entry) it2.next());
        }
        return iYxejkub;
    }

    public final void dUI84() {
        if (this.aXYSYCVY) {
            return;
        }
        int iDUI84 = this.eszJ2B0a.dUI84();
        for (int i10 = 0; i10 < iDUI84; i10++) {
            Map.Entry entryQLLw0g = this.eszJ2B0a.qLLw0g(i10);
            if (entryQLLw0g.getValue() instanceof MkXy0K3) {
                ((MkXy0K3) entryQLLw0g.getValue()).eImdmIyv();
            }
        }
        this.eszJ2B0a.eszJ2B0a();
        this.aXYSYCVY = true;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public final HUx1xD clone() {
        HUx1xD hUx1xD = new HUx1xD();
        int iDUI84 = this.eszJ2B0a.dUI84();
        for (int i10 = 0; i10 < iDUI84; i10++) {
            Map.Entry entryQLLw0g = this.eszJ2B0a.qLLw0g(i10);
            hUx1xD.rjljd6i((FtzTzIH2) ((Mxizm49z) entryQLLw0g).eszJ2B0a(), entryQLLw0g.getValue());
        }
        for (Map.Entry entry : this.eszJ2B0a.oZ7qYn()) {
            hUx1xD.rjljd6i((FtzTzIH2) entry.getKey(), entry.getValue());
        }
        hUx1xD.eLbhX59K = this.eLbhX59K;
        return hUx1xD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HUx1xD) {
            return this.eszJ2B0a.equals(((HUx1xD) obj).eszJ2B0a);
        }
        return false;
    }

    public final int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public final Object ivfTYNl(FtzTzIH2 ftzTzIH2) {
        return this.eszJ2B0a.get(ftzTzIH2);
    }

    public final void oZ7qYn(HUx1xD hUx1xD) {
        int iDUI84 = hUx1xD.eszJ2B0a.dUI84();
        for (int i10 = 0; i10 < iDUI84; i10++) {
            uTIfLNK0(hUx1xD.eszJ2B0a.qLLw0g(i10));
        }
        Iterator it2 = hUx1xD.eszJ2B0a.oZ7qYn().iterator();
        while (it2.hasNext()) {
            uTIfLNK0((Map.Entry) it2.next());
        }
    }

    public final Iterator osx7Pl0E() {
        if (this.eszJ2B0a.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.eLbhX59K ? new ANdw3bYe(this.eszJ2B0a.entrySet().iterator()) : this.eszJ2B0a.entrySet().iterator();
    }

    public final boolean qLLw0g() {
        int iDUI84 = this.eszJ2B0a.dUI84();
        for (int i10 = 0; i10 < iDUI84; i10++) {
            if (!uYRSwDm(this.eszJ2B0a.qLLw0g(i10))) {
                return false;
            }
        }
        Iterator it2 = this.eszJ2B0a.oZ7qYn().iterator();
        while (it2.hasNext()) {
            if (!uYRSwDm((Map.Entry) it2.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.IGWlX) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if (r0 != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.FgkUs1) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void rjljd6i(com.google.android.gms.internal.mlkit_vision_barcode_bundled.FtzTzIH2 r3, java.lang.Object r4) {
        /*
            r2 = this;
            r3.ivfTYNl()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.IY86dI r0 = r3.aXYSYCVY()
            java.nio.charset.Charset r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.S104V.eszJ2B0a
            r4.getClass()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.IY86dI r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.IY86dI.zza
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.Sg6cNNJ r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.Sg6cNNJ.INT
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.Sg6cNNJ r0 = r0.zza()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L42;
                case 1: goto L3f;
                case 2: goto L3c;
                case 3: goto L39;
                case 4: goto L36;
                case 5: goto L33;
                case 6: goto L2a;
                case 7: goto L21;
                case 8: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L4c
        L1c:
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.FgkUs1
            if (r0 == 0) goto L4c
            goto L46
        L21:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 != 0) goto L46
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.IGWlX
            if (r0 == 0) goto L4c
            goto L46
        L2a:
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD
            if (r0 != 0) goto L46
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L4c
            goto L46
        L33:
            boolean r0 = r4 instanceof java.lang.String
            goto L44
        L36:
            boolean r0 = r4 instanceof java.lang.Boolean
            goto L44
        L39:
            boolean r0 = r4 instanceof java.lang.Double
            goto L44
        L3c:
            boolean r0 = r4 instanceof java.lang.Float
            goto L44
        L3f:
            boolean r0 = r4 instanceof java.lang.Long
            goto L44
        L42:
            boolean r0 = r4 instanceof java.lang.Integer
        L44:
            if (r0 == 0) goto L4c
        L46:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.WK4bFH r0 = r2.eszJ2B0a
            r0.put(r3, r4)
            return
        L4c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r3.zza()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.IY86dI r3 = r3.aXYSYCVY()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.Sg6cNNJ r3 = r3.zza()
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r4}
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.HUx1xD.rjljd6i(com.google.android.gms.internal.mlkit_vision_barcode_bundled.FtzTzIH2, java.lang.Object):void");
    }

    public final void uTIfLNK0(Map.Entry entry) {
        FtzTzIH2 ftzTzIH2 = (FtzTzIH2) entry.getKey();
        Object value = entry.getValue();
        ftzTzIH2.ivfTYNl();
        if (ftzTzIH2.eLbhX59K() != Sg6cNNJ.MESSAGE) {
            this.eszJ2B0a.put(ftzTzIH2, q1ORKN(value));
            return;
        }
        Object objIvfTYNl = ivfTYNl(ftzTzIH2);
        if (objIvfTYNl == null) {
            this.eszJ2B0a.put(ftzTzIH2, q1ORKN(value));
        } else {
            this.eszJ2B0a.put(ftzTzIH2, ftzTzIH2.sVizei(((FgkUs1) objIvfTYNl).jAM6dcNA(), (FgkUs1) value).dUI84());
        }
    }

    public final boolean zPJpxWz() {
        return this.aXYSYCVY;
    }

    public HUx1xD(boolean z10) {
        dUI84();
        dUI84();
    }
}
