package r0kc3;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements Callable {
    public final /* synthetic */ Context njNibPNp;

    public N1vNRFSd(Context context) {
        this.njNibPNp = context;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return this.njNibPNp.getSharedPreferences("google_sdk_flags", 0);
    }
}
