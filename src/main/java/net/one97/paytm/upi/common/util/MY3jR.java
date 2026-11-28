package net.one97.paytm.upi.common.util;

import android.os.SystemClock;
import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR implements View.OnClickListener {
    public long gmzPK;
    public final int njNibPNp;
    public final Function1 vo5p9AUA;

    public MY3jR(int i10, Function1 onSafeClick) {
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
