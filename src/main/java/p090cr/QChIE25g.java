package p090cr;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class QChIE25g implements Kuh1mAB7 {
    public long fdmP9GD;
    public YcaGN gmzPK;
    public final W7Cnq5 njNibPNp;
    public final N1vNRFSd vo5p9AUA;
    public boolean xINpNt2d;
    public int zYD7SXW6;

    public QChIE25g(W7Cnq5 upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        this.njNibPNp = upstream;
        N1vNRFSd n1vNRFSdZDWsfFRp = upstream.zDWsfFRp();
        this.vo5p9AUA = n1vNRFSdZDWsfFRp;
        YcaGN ycaGN = n1vNRFSdZDWsfFRp.njNibPNp;
        this.gmzPK = ycaGN;
        this.zYD7SXW6 = ycaGN != null ? ycaGN.aXYSYCVY : -1;
    }

    @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
    public void close() {
        this.xINpNt2d = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        if (r3 == r4.aXYSYCVY) goto L15;
     */
    @Override // p090cr.Kuh1mAB7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long read(p090cr.N1vNRFSd r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L75
            boolean r3 = r8.xINpNt2d
            if (r3 != 0) goto L6d
            cr.YcaGN r3 = r8.gmzPK
            if (r3 == 0) goto L2c
            cr.N1vNRFSd r4 = r8.vo5p9AUA
            cr.YcaGN r4 = r4.njNibPNp
            if (r3 != r4) goto L24
            int r3 = r8.zYD7SXW6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r4 = r4.aXYSYCVY
            if (r3 != r4) goto L24
            goto L2c
        L24:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2c:
            if (r2 != 0) goto L2f
            return r0
        L2f:
            cr.W7Cnq5 r0 = r8.njNibPNp
            long r1 = r8.fdmP9GD
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.request(r1)
            if (r0 != 0) goto L3f
            r9 = -1
            return r9
        L3f:
            cr.YcaGN r0 = r8.gmzPK
            if (r0 != 0) goto L52
            cr.N1vNRFSd r0 = r8.vo5p9AUA
            cr.YcaGN r0 = r0.njNibPNp
            if (r0 == 0) goto L52
            r8.gmzPK = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.aXYSYCVY
            r8.zYD7SXW6 = r0
        L52:
            cr.N1vNRFSd r0 = r8.vo5p9AUA
            long r0 = r0.size()
            long r2 = r8.fdmP9GD
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            cr.N1vNRFSd r2 = r8.vo5p9AUA
            long r4 = r8.fdmP9GD
            r3 = r9
            r2.rjljd6i(r3, r4, r6)
            long r9 = r8.fdmP9GD
            long r9 = r9 + r6
            r8.fdmP9GD = r9
            return r6
        L6d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L75:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "byteCount < 0: "
            r9.append(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p090cr.QChIE25g.read(cr.N1vNRFSd, long):long");
    }

    @Override // p090cr.Kuh1mAB7
    public ECK8f timeout() {
        return this.njNibPNp.timeout();
    }
}
