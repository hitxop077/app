package r0kc3;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements Callable {
    public final /* synthetic */ Long gmzPK;
    public final /* synthetic */ SharedPreferences njNibPNp;
    public final /* synthetic */ String vo5p9AUA;

    public RFQ3AA8(SharedPreferences sharedPreferences, String str, Long l10) {
        this.njNibPNp = sharedPreferences;
        this.vo5p9AUA = str;
        this.gmzPK = l10;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return Long.valueOf(this.njNibPNp.getLong(this.vo5p9AUA, this.gmzPK.longValue()));
    }
}
