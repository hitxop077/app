package org.bouncycastle.openpgp;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class U080F implements Iterable {
    public SFMiYa[] njNibPNp;

    public U080F(SFMiYa[] sFMiYaArr) {
        SFMiYa[] sFMiYaArr2 = new SFMiYa[sFMiYaArr.length];
        this.njNibPNp = sFMiYaArr2;
        System.arraycopy(sFMiYaArr, 0, sFMiYaArr2, 0, sFMiYaArr.length);
    }

    public SFMiYa aXYSYCVY(int i10) {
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
