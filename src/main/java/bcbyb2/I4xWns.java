package bcbyb2;

import android.content.ComponentName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class I4xWns implements Runnable {
    public final /* synthetic */ ComponentName njNibPNp;
    public final /* synthetic */ BKEAPb vo5p9AUA;

    public I4xWns(BKEAPb bKEAPb, ComponentName componentName) {
        this.njNibPNp = componentName;
        this.vo5p9AUA = bKEAPb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Eu8HaRy.gA0EO(this.vo5p9AUA.gmzPK, this.njNibPNp);
    }
}
