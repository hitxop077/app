package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
final class aw extends ResultReceiver {
    public final /* synthetic */ LksRT6 njNibPNp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw(LksRT6 lksRT6, Handler handler) {
        super(handler);
        Objects.requireNonNull(lksRT6);
        this.njNibPNp = lksRT6;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        if (i10 == 1) {
            this.njNibPNp.zYD7SXW6.ivfTYNl(3);
        } else if (i10 == 2) {
            this.njNibPNp.zYD7SXW6.ivfTYNl(2);
        } else {
            if (i10 != 3) {
                return;
            }
            this.njNibPNp.zYD7SXW6.ivfTYNl(1);
        }
    }
}
