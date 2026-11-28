package bcbyb2;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QtOdFx9 implements Callable {
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ String njNibPNp;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ BlcPEwBI zYD7SXW6;

    public QtOdFx9(BlcPEwBI blcPEwBI, String str, String str2, String str3) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.zYD7SXW6 = blcPEwBI;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        this.zYD7SXW6.njNibPNp.cNOKsX();
        return this.zYD7SXW6.njNibPNp.supclA().fIz14cTt(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
    }
}
