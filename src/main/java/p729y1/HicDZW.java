package p729y1;

import com.google.zxing.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW {
    public final boolean eszJ2B0a;

    public HicDZW(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public void eszJ2B0a(NUIvmoc[] nUIvmocArr) {
        if (!this.eszJ2B0a || nUIvmocArr == null || nUIvmocArr.length < 3) {
            return;
        }
        NUIvmoc nUIvmoc = nUIvmocArr[0];
        nUIvmocArr[0] = nUIvmocArr[2];
        nUIvmocArr[2] = nUIvmoc;
    }
}
