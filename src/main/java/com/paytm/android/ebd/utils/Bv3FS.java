package com.paytm.android.ebd.utils;

import android.os.SystemClock;
import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Bv3FS implements View.OnClickListener {
    public long gmzPK;
    public final int njNibPNp;
    public final Function1 vo5p9AUA;

    public Bv3FS(int i10, Function1 onSafeClick) {
        Intrinsics.checkNotNullParameter(onSafeClick, "onSafeClick");
        this.njNibPNp = i10;
        this.vo5p9AUA = onSafeClick;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (SystemClock.elapsedRealtime() - this.gmzPK < this.njNibPNp) {
            return;
        }
        this.gmzPK = SystemClock.elapsedRealtime();
        this.vo5p9AUA.invoke(v10);
    }
}
