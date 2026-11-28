package r0kc3;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements Callable {
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ SharedPreferences njNibPNp;
    public final /* synthetic */ String vo5p9AUA;

    public LNd998w(SharedPreferences sharedPreferences, String str, String str2) {
        this.njNibPNp = sharedPreferences;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return this.njNibPNp.getString(this.vo5p9AUA, this.gmzPK);
    }
}
