package Z9;

import android.app.Activity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class S104V implements Runnable {
    public final /* synthetic */ Activity njNibPNp;

    public S104V(Activity activity) {
        this.njNibPNp = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.njNibPNp.getWindow().setFlags(8192, 8192);
    }
}
