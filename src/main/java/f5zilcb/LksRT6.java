package f5zilcb;

import android.content.Intent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LksRT6 extends RkdvoZ {
    public final /* synthetic */ Intent njNibPNp;
    public final /* synthetic */ jcwfs78.JQAVH vo5p9AUA;

    public LksRT6(Intent intent, jcwfs78.JQAVH jqavh, int i10) {
        this.njNibPNp = intent;
        this.vo5p9AUA = jqavh;
    }

    @Override // f5zilcb.RkdvoZ
    public final void eszJ2B0a() {
        Intent intent = this.njNibPNp;
        if (intent != null) {
            this.vo5p9AUA.startActivityForResult(intent, 2);
        }
    }
}
