package bcbyb2;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UpCEL implements Callable {
    public final /* synthetic */ String njNibPNp;
    public final /* synthetic */ BlcPEwBI vo5p9AUA;

    public UpCEL(BlcPEwBI blcPEwBI, String str) {
        this.njNibPNp = str;
        this.vo5p9AUA = blcPEwBI;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        this.vo5p9AUA.njNibPNp.cNOKsX();
        return this.vo5p9AUA.njNibPNp.supclA().rxiMtKDl(this.njNibPNp);
    }
}
