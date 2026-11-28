package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class TYys0Y implements Iterator {
    public final ArrayDeque njNibPNp;
    public VaiTyLF vo5p9AUA;

    public /* synthetic */ TYys0Y(CPitRVD cPitRVD, ZwLPSrZ zwLPSrZ) {
        if (!(cPitRVD instanceof LoLNhIF)) {
            this.njNibPNp = null;
            this.vo5p9AUA = (VaiTyLF) cPitRVD;
            return;
        }
        LoLNhIF loLNhIF = (LoLNhIF) cPitRVD;
        ArrayDeque arrayDeque = new ArrayDeque(loLNhIF.zzf());
        this.njNibPNp = arrayDeque;
        arrayDeque.push(loLNhIF);
        this.vo5p9AUA = aXYSYCVY(loLNhIF.zzd);
    }

    public final VaiTyLF aXYSYCVY(CPitRVD cPitRVD) {
        while (cPitRVD instanceof LoLNhIF) {
            LoLNhIF loLNhIF = (LoLNhIF) cPitRVD;
            this.njNibPNp.push(loLNhIF);
            cPitRVD = loLNhIF.zzd;
        }
        return (VaiTyLF) cPitRVD;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public final VaiTyLF next() {
        VaiTyLF vaiTyLFAXYSYCVY;
        VaiTyLF vaiTyLF = this.vo5p9AUA;
        if (vaiTyLF == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.njNibPNp;
            vaiTyLFAXYSYCVY = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            vaiTyLFAXYSYCVY = aXYSYCVY(((LoLNhIF) this.njNibPNp.pop()).zze);
        } while (vaiTyLFAXYSYCVY.zzd() == 0);
        this.vo5p9AUA = vaiTyLFAXYSYCVY;
        return vaiTyLF;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.vo5p9AUA != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
