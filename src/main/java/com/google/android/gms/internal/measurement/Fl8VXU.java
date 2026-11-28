package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Fl8VXU extends RQTZZt00 {
    public final /* synthetic */ LY3N1znH vo5p9AUA;

    @Override // com.google.android.gms.internal.measurement.RQTZZt00, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new WjPD3pJK(this.vo5p9AUA);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fl8VXU(LY3N1znH lY3N1znH) {
        super(lY3N1znH);
        this.vo5p9AUA = lY3N1znH;
    }
}
