package com.google.android.gms.internal.time;

import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZwLPSrZ extends AbstractSet {
    public final /* synthetic */ EmRtIy njNibPNp;

    public ZwLPSrZ(EmRtIy emRtIy) {
        this.njNibPNp = emRtIy;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new XHtY1tQ(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.njNibPNp.ivfTYNl;
    }
}
