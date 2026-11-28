package com.google.android.gms.internal.time;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XHtY1tQ implements Iterator {
    public int njNibPNp = 0;
    public final /* synthetic */ ZwLPSrZ vo5p9AUA;

    public XHtY1tQ(ZwLPSrZ zwLPSrZ) {
        this.vo5p9AUA = zwLPSrZ;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp < this.vo5p9AUA.njNibPNp.ivfTYNl;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        EmRtIy emRtIy = this.vo5p9AUA.njNibPNp;
        int[] iArr = emRtIy.zDWsfFRp;
        int i10 = this.njNibPNp;
        this.njNibPNp = i10 + 1;
        return emRtIy.rjljd6i(iArr[i10] & 31);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
