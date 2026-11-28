package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.ResultReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
final class zze extends ResultReceiver {
    public final /* synthetic */ a4dh7ol.HicDZW njNibPNp;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        if (i10 == 1) {
            this.njNibPNp.ivfTYNl(-1);
        } else if (i10 != 2) {
            this.njNibPNp.ivfTYNl(1);
        } else {
            this.njNibPNp.ivfTYNl(0);
        }
    }
}
