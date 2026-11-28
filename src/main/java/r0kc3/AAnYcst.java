package r0kc3;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements Callable {
    public final /* synthetic */ Integer gmzPK;
    public final /* synthetic */ SharedPreferences njNibPNp;
    public final /* synthetic */ String vo5p9AUA;

    public AAnYcst(SharedPreferences sharedPreferences, String str, Integer num) {
        this.njNibPNp = sharedPreferences;
        this.vo5p9AUA = str;
        this.gmzPK = num;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return Integer.valueOf(this.njNibPNp.getInt(this.vo5p9AUA, this.gmzPK.intValue()));
    }
}
