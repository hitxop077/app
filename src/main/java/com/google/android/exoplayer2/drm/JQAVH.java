package com.google.android.exoplayer2.drm;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import w071tq0.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(JQAVH jqavh, byte[] bArr, int i10, int i11, byte[] bArr2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final String aXYSYCVY;
        public final byte[] eszJ2B0a;

        public LNd998w(byte[] bArr, String str) {
            this.eszJ2B0a = bArr;
            this.aXYSYCVY = str;
        }

        public String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public byte[] eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final int eLbhX59K;
        public final byte[] eszJ2B0a;

        public MY3jR(byte[] bArr, String str, int i10) {
            this.eszJ2B0a = bArr;
            this.aXYSYCVY = str;
            this.eLbhX59K = i10;
        }

        public String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public byte[] eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        JQAVH eszJ2B0a(UUID uuid);
    }

    LNd998w aXYSYCVY();

    byte[] dUI84(byte[] bArr, byte[] bArr2);

    byte[] eLbhX59K();

    Map eszJ2B0a(byte[] bArr);

    void ivfTYNl(AAnYcst aAnYcst);

    void oZ7qYn(byte[] bArr);

    void q1ORKN(byte[] bArr);

    boolean qLLw0g(byte[] bArr, String str);

    void release();

    int rjljd6i();

    MY3jR uTIfLNK0(byte[] bArr, List list, int i10, HashMap map);

    void zDWsfFRp(byte[] bArr, byte[] bArr2);

    btej7.AAnYcst zPJpxWz(byte[] bArr);

    default void osx7Pl0E(byte[] bArr, CPitRVD cPitRVD) {
    }
}
