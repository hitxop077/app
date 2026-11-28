package p591tb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 implements HicDZW {
    public long fdmP9GD;
    public Bv3FS gmzPK;
    public final Gyx10a njNibPNp;
    public final MY3jR vo5p9AUA;
    public boolean xINpNt2d;
    public int zYD7SXW6;

    public W7Cnq5(Gyx10a upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        this.njNibPNp = upstream;
        MY3jR mY3jRZDWsfFRp = upstream.zDWsfFRp();
        this.vo5p9AUA = mY3jRZDWsfFRp;
        this.gmzPK = mY3jRZDWsfFRp.oZ7qYn();
        Bv3FS bv3FSOZ7qYn = mY3jRZDWsfFRp.oZ7qYn();
        this.zYD7SXW6 = bv3FSOZ7qYn != null ? bv3FSOZ7qYn.osx7Pl0E() : -1;
    }

    @Override // p591tb.HicDZW, java.lang.AutoCloseable
    public void close() {
        this.xINpNt2d = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if (r3 == r4.osx7Pl0E()) goto L15;
     */
    @Override // p591tb.HicDZW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long rFPiQv6(p591tb.MY3jR r7, long r8) {
        /*
            r6 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.xINpNt2d
            if (r0 != 0) goto La8
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 < 0) goto L88
            tb.Bv3FS r3 = r6.gmzPK
            if (r3 == 0) goto L35
            tb.MY3jR r4 = r6.vo5p9AUA
            tb.Bv3FS r4 = r4.oZ7qYn()
            if (r3 != r4) goto L2d
            int r3 = r6.zYD7SXW6
            tb.MY3jR r4 = r6.vo5p9AUA
            tb.Bv3FS r4 = r4.oZ7qYn()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r4 = r4.osx7Pl0E()
            if (r3 != r4) goto L2d
            goto L35
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Peek source is invalid because upstream source was used"
            r7.<init>(r8)
            throw r7
        L35:
            if (r2 != 0) goto L38
            return r0
        L38:
            tb.Gyx10a r0 = r6.njNibPNp
            long r1 = r6.fdmP9GD
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.request(r1)
            if (r0 != 0) goto L48
            r7 = -1
            return r7
        L48:
            tb.Bv3FS r0 = r6.gmzPK
            if (r0 != 0) goto L6b
            tb.MY3jR r0 = r6.vo5p9AUA
            tb.Bv3FS r0 = r0.oZ7qYn()
            if (r0 == 0) goto L6b
            tb.MY3jR r0 = r6.vo5p9AUA
            tb.Bv3FS r0 = r0.oZ7qYn()
            r6.gmzPK = r0
            tb.MY3jR r0 = r6.vo5p9AUA
            tb.Bv3FS r0 = r0.oZ7qYn()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.osx7Pl0E()
            r6.zYD7SXW6 = r0
        L6b:
            tb.MY3jR r0 = r6.vo5p9AUA
            long r0 = r0.rjljd6i()
            long r2 = r6.fdmP9GD
            long r0 = r0 - r2
            long r8 = java.lang.Math.min(r8, r0)
            tb.MY3jR r0 = r6.vo5p9AUA
            long r2 = r6.fdmP9GD
            long r4 = r2 + r8
            r1 = r7
            r0.osx7Pl0E(r1, r2, r4)
            long r0 = r6.fdmP9GD
            long r0 = r0 + r8
            r6.fdmP9GD = r0
            return r8
        L88:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "byteCount ("
            r7.append(r0)
            r7.append(r8)
            java.lang.String r8 = ") < 0"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        La8:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Source is closed."
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p591tb.W7Cnq5.rFPiQv6(tb.MY3jR, long):long");
    }
}
