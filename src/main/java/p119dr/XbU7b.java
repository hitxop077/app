package p119dr;

import kotlin.jvm.internal.Intrinsics;
import p090cr.AAnYcst;
import p090cr.GU39Hcg;
import p090cr.N1vNRFSd;
import p090cr.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class XbU7b {
    public static /* synthetic */ long aXYSYCVY(QLaNltKD qLaNltKD, GU39Hcg gU39Hcg, int i10, int i11, long j10, long j11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        int i13 = i10;
        if ((i12 & 4) != 0) {
            i11 = gU39Hcg.size();
        }
        return eszJ2B0a(qLaNltKD, gU39Hcg, i13, i11, j10, (i12 & 16) != 0 ? Long.MAX_VALUE : j11);
    }

    public static final boolean eLbhX59K(N1vNRFSd n1vNRFSd, GU39Hcg gU39Hcg, int i10, int i11, long j10, long j11) {
        if (n1vNRFSd.size() < j11) {
            return true;
        }
        int iMax = (int) Math.max(1L, (n1vNRFSd.size() - j11) + 1);
        int iMin = ((int) Math.min(i11, (n1vNRFSd.size() - j10) + 1)) - 1;
        if (iMax > iMin) {
            return false;
        }
        int i12 = iMin;
        while (true) {
            N1vNRFSd n1vNRFSd2 = n1vNRFSd;
            GU39Hcg gU39Hcg2 = gU39Hcg;
            int i13 = i10;
            if (n1vNRFSd2.oyaOvpOs(n1vNRFSd.size() - ((long) i12), gU39Hcg2, i13, i12)) {
                return true;
            }
            if (i12 == iMax) {
                return false;
            }
            i12--;
            n1vNRFSd = n1vNRFSd2;
            gU39Hcg = gU39Hcg2;
            i10 = i13;
        }
    }

    public static final long eszJ2B0a(QLaNltKD qLaNltKD, GU39Hcg gU39Hcg, int i10, int i11, long j10, long j11) {
        Intrinsics.checkNotNullParameter(qLaNltKD, "<this>");
        GU39Hcg bytes = gU39Hcg;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i12 = i10;
        long j12 = i11;
        AAnYcst.aXYSYCVY(bytes.size(), i12, j12);
        if (qLaNltKD.gmzPK) {
            throw new IllegalStateException("closed");
        }
        long jMax = j10;
        while (true) {
            long jAXYSYCVY = MY3jR.aXYSYCVY(qLaNltKD.vo5p9AUA, bytes, jMax, j11, i12, i11);
            if (jAXYSYCVY != -1) {
                return jAXYSYCVY;
            }
            long size = (qLaNltKD.vo5p9AUA.size() - j12) + 1;
            if (size >= j11) {
                return -1L;
            }
            long j13 = jMax;
            if (!eLbhX59K(qLaNltKD.vo5p9AUA, gU39Hcg, i10, i11, j13, j11) || qLaNltKD.njNibPNp.read(qLaNltKD.vo5p9AUA, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(j13, size);
            bytes = gU39Hcg;
            i12 = i10;
        }
    }
}
