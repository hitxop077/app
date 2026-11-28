package Z9;

import android.app.Activity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MYv3LMK implements Runnable {
    public final /* synthetic */ Activity njNibPNp;

    public MYv3LMK(Activity activity) {
        this.njNibPNp = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.njNibPNp.getWindow().clearFlags(8192);
    }
}
