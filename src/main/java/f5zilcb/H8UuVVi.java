package f5zilcb;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class H8UuVVi extends RkdvoZ {
    public final /* synthetic */ int gmzPK;
    public final /* synthetic */ Intent njNibPNp;
    public final /* synthetic */ Activity vo5p9AUA;

    public H8UuVVi(Intent intent, Activity activity, int i10) {
        this.njNibPNp = intent;
        this.vo5p9AUA = activity;
        this.gmzPK = i10;
    }

    @Override // f5zilcb.RkdvoZ
    public final void eszJ2B0a() {
        Intent intent = this.njNibPNp;
        if (intent != null) {
            this.vo5p9AUA.startActivityForResult(intent, this.gmzPK);
        }
    }
}
