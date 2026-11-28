package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
final class zzc extends ResultReceiver {
    public final /* synthetic */ a4dh7ol.HicDZW njNibPNp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(N1vNRFSd n1vNRFSd, Handler handler, a4dh7ol.HicDZW hicDZW) {
        super(handler);
        this.njNibPNp = hicDZW;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        this.njNibPNp.ivfTYNl(null);
    }
}
