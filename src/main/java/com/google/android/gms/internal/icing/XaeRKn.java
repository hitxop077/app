package com.google.android.gms.internal.icing;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XaeRKn {
    public static final XaeRKn ivfTYNl = new XaeRKn(0, new int[0], new Object[0], false);
    public int[] aXYSYCVY;
    public Object[] eLbhX59K;
    public int zDWsfFRp = -1;
    public int eszJ2B0a = 0;

    public XaeRKn(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.aXYSYCVY = iArr;
        this.eLbhX59K = objArr;
    }

    public static XaeRKn aXYSYCVY(XaeRKn xaeRKn, XaeRKn xaeRKn2) {
        int i10 = xaeRKn.eszJ2B0a;
        int i11 = xaeRKn2.eszJ2B0a;
        int[] iArrCopyOf = Arrays.copyOf(xaeRKn.aXYSYCVY, 0);
        System.arraycopy(xaeRKn2.aXYSYCVY, 0, iArrCopyOf, 0, 0);
        Object[] objArrCopyOf = Arrays.copyOf(xaeRKn.eLbhX59K, 0);
        System.arraycopy(xaeRKn2.eLbhX59K, 0, objArrCopyOf, 0, 0);
        return new XaeRKn(0, iArrCopyOf, objArrCopyOf, true);
    }

    public static XaeRKn eszJ2B0a() {
        return ivfTYNl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof XaeRKn)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 506991;
    }

    public final void eLbhX59K(StringBuilder sb2, int i10) {
    }
}
