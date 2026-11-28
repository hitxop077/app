package r0kc3;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements Callable {
    public final /* synthetic */ Boolean gmzPK;
    public final /* synthetic */ SharedPreferences njNibPNp;
    public final /* synthetic */ String vo5p9AUA;

    public MY3jR(SharedPreferences sharedPreferences, String str, Boolean bool) {
        this.njNibPNp = sharedPreferences;
        this.vo5p9AUA = str;
        this.gmzPK = bool;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return Boolean.valueOf(this.njNibPNp.getBoolean(this.vo5p9AUA, this.gmzPK.booleanValue()));
    }
}
