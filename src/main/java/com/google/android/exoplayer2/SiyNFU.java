package com.google.android.exoplayer2;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SiyNFU implements NUIvmoc {
    public static final NUIvmoc.MY3jR njNibPNp = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.I8loLBkM
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final NUIvmoc eszJ2B0a(Bundle bundle) {
            return SiyNFU.aXYSYCVY(bundle);
        }
    };

    public static SiyNFU aXYSYCVY(Bundle bundle) {
        int i10 = bundle.getInt(eLbhX59K(0), -1);
        if (i10 == 0) {
            return (SiyNFU) IvVqPzQ.zYD7SXW6.eszJ2B0a(bundle);
        }
        if (i10 == 1) {
            return (SiyNFU) Sk4GIh.gmzPK.eszJ2B0a(bundle);
        }
        if (i10 == 2) {
            return (SiyNFU) SvaBAkIt.zYD7SXW6.eszJ2B0a(bundle);
        }
        if (i10 == 3) {
            return (SiyNFU) AWBQ0Hz.zYD7SXW6.eszJ2B0a(bundle);
        }
        StringBuilder sb2 = new StringBuilder(31);
        sb2.append("Unknown RatingType: ");
        sb2.append(i10);
        throw new IllegalArgumentException(sb2.toString());
    }

    private static String eLbhX59K(int i10) {
        return Integer.toString(i10, 36);
    }
}
