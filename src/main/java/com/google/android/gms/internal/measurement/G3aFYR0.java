package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class G3aFYR0 extends ContentObserver {
    public final /* synthetic */ KOcix7AQ eszJ2B0a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G3aFYR0(KOcix7AQ kOcix7AQ, Handler handler) {
        super(null);
        this.eszJ2B0a = kOcix7AQ;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.eszJ2B0a.ivfTYNl();
    }
}
