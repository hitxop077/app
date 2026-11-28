package com.google.android.gms.internal.identity;

import jcwfs78.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements RNKsLmd {
    public Lx1jI eszJ2B0a;

    public XbU7b(Lx1jI lx1jI) {
        this.eszJ2B0a = lx1jI;
    }

    @Override // com.google.android.gms.internal.identity.RNKsLmd
    public final synchronized void aXYSYCVY(Lx1jI lx1jI) {
        Lx1jI lx1jI2 = this.eszJ2B0a;
        if (lx1jI2 != lx1jI) {
            lx1jI2.eszJ2B0a();
            this.eszJ2B0a = lx1jI;
        }
    }

    @Override // com.google.android.gms.internal.identity.RNKsLmd
    public final synchronized Lx1jI zza() {
        return this.eszJ2B0a;
    }

    @Override // com.google.android.gms.internal.identity.RNKsLmd
    public final void eszJ2B0a() {
    }
}
