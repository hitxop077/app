package com.google.android.exoplayer2.drm;

import android.os.Looper;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.OTtpwH;
import w071tq0.CPitRVD;
import zy642j.IMpOqqn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface XbU7b {
    public static final XbU7b aXYSYCVY;
    public static final XbU7b eszJ2B0a;

    static {
        MY3jR mY3jR = new MY3jR();
        eszJ2B0a = mY3jR;
        aXYSYCVY = mY3jR;
    }

    LNd998w aXYSYCVY(N1vNRFSd.MY3jR mY3jR, LzHtV lzHtV);

    default AAnYcst eLbhX59K(N1vNRFSd.MY3jR mY3jR, LzHtV lzHtV) {
        return AAnYcst.eszJ2B0a;
    }

    void eszJ2B0a(Looper looper, CPitRVD cPitRVD);

    int zDWsfFRp(LzHtV lzHtV);

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst() { // from class: zy642j.VI3TfJlk
            @Override // com.google.android.exoplayer2.drm.XbU7b.AAnYcst
            public final void release() {
                com.google.android.exoplayer2.drm.XbU7b.AAnYcst.eszJ2B0a();
            }
        };

        void release();

        static /* synthetic */ void eszJ2B0a() {
        }
    }

    default void dUI84() {
    }

    default void release() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements XbU7b {
        @Override // com.google.android.exoplayer2.drm.XbU7b
        public LNd998w aXYSYCVY(N1vNRFSd.MY3jR mY3jR, LzHtV lzHtV) {
            if (lzHtV.cOkM2 == null) {
                return null;
            }
            return new HicDZW(new LNd998w.MY3jR(new IMpOqqn(1), OTtpwH.ERROR_CODE_DRM_SCHEME_UNSUPPORTED));
        }

        @Override // com.google.android.exoplayer2.drm.XbU7b
        public int zDWsfFRp(LzHtV lzHtV) {
            return lzHtV.cOkM2 != null ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.drm.XbU7b
        public void eszJ2B0a(Looper looper, CPitRVD cPitRVD) {
        }
    }
}
