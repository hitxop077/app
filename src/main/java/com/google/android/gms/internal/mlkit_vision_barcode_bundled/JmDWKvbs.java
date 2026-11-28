package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmDWKvbs {
    public final ArrayDeque eszJ2B0a = new ArrayDeque();

    public /* synthetic */ JmDWKvbs(WEiZIW wEiZIW) {
    }

    public static final int eLbhX59K(int i10) {
        int iBinarySearch = Arrays.binarySearch(LoLNhIF.zza, i10);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }

    public static /* bridge */ /* synthetic */ CPitRVD eszJ2B0a(JmDWKvbs jmDWKvbs, CPitRVD cPitRVD, CPitRVD cPitRVD2) {
        jmDWKvbs.aXYSYCVY(cPitRVD);
        jmDWKvbs.aXYSYCVY(cPitRVD2);
        CPitRVD loLNhIF = (CPitRVD) jmDWKvbs.eszJ2B0a.pop();
        while (!jmDWKvbs.eszJ2B0a.isEmpty()) {
            loLNhIF = new LoLNhIF((CPitRVD) jmDWKvbs.eszJ2B0a.pop(), loLNhIF);
        }
        return loLNhIF;
    }

    public final void aXYSYCVY(CPitRVD cPitRVD) {
        EmRtIy emRtIy;
        if (!cPitRVD.zzh()) {
            if (!(cPitRVD instanceof LoLNhIF)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(cPitRVD.getClass())));
            }
            LoLNhIF loLNhIF = (LoLNhIF) cPitRVD;
            aXYSYCVY(loLNhIF.zzd);
            aXYSYCVY(loLNhIF.zze);
            return;
        }
        int iELbhX59K = eLbhX59K(cPitRVD.zzd());
        ArrayDeque arrayDeque = this.eszJ2B0a;
        int iZzc = LoLNhIF.zzc(iELbhX59K + 1);
        if (arrayDeque.isEmpty() || ((CPitRVD) this.eszJ2B0a.peek()).zzd() >= iZzc) {
            this.eszJ2B0a.push(cPitRVD);
            return;
        }
        int iZzc2 = LoLNhIF.zzc(iELbhX59K);
        CPitRVD loLNhIF2 = (CPitRVD) this.eszJ2B0a.pop();
        while (true) {
            emRtIy = null;
            if (this.eszJ2B0a.isEmpty() || ((CPitRVD) this.eszJ2B0a.peek()).zzd() >= iZzc2) {
                break;
            } else {
                loLNhIF2 = new LoLNhIF((CPitRVD) this.eszJ2B0a.pop(), loLNhIF2);
            }
        }
        LoLNhIF loLNhIF3 = new LoLNhIF(loLNhIF2, cPitRVD);
        while (!this.eszJ2B0a.isEmpty()) {
            int iELbhX59K2 = eLbhX59K(loLNhIF3.zzd()) + 1;
            ArrayDeque arrayDeque2 = this.eszJ2B0a;
            if (((CPitRVD) arrayDeque2.peek()).zzd() >= LoLNhIF.zzc(iELbhX59K2)) {
                break;
            } else {
                loLNhIF3 = new LoLNhIF((CPitRVD) this.eszJ2B0a.pop(), loLNhIF3);
            }
        }
        this.eszJ2B0a.push(loLNhIF3);
    }
}
