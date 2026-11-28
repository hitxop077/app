package org.bouncycastle.openpgp;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class PGzD6265 implements Iterable {
    public RkdvoZ[] njNibPNp;

    public PGzD6265(RkdvoZ[] rkdvoZArr) {
        RkdvoZ[] rkdvoZArr2 = new RkdvoZ[rkdvoZArr.length];
        this.njNibPNp = rkdvoZArr2;
        System.arraycopy(rkdvoZArr, 0, rkdvoZArr2, 0, rkdvoZArr.length);
    }

    public RkdvoZ aXYSYCVY(int i10) {
        return this.njNibPNp[i10];
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new wt.MY3jR.C2324MY3jR(this.njNibPNp);
    }

    public int size() {
        return this.njNibPNp.length;
    }
}
