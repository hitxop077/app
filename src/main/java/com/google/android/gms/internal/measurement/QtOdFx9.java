package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QtOdFx9 extends ContentObserver {
    public final /* synthetic */ W4ATocO eszJ2B0a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QtOdFx9(W4ATocO w4ATocO, Handler handler) {
        super(null);
        this.eszJ2B0a = w4ATocO;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.eszJ2B0a.eszJ2B0a.set(true);
    }
}
