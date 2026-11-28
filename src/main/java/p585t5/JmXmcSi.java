package p585t5;

import C5.VI3TfJlk;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JmXmcSi implements Runnable {
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ VI3TfJlk njNibPNp;
    public final /* synthetic */ Context vo5p9AUA;

    public JmXmcSi(VI3TfJlk vI3TfJlk, Context context, String str) {
        this.njNibPNp = vI3TfJlk;
        this.vo5p9AUA = context;
        this.gmzPK = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VI3TfJlk vI3TfJlk = this.njNibPNp;
        Context context = this.vo5p9AUA;
        W7Cnq5 w7Cnq5 = RFQ3AA8.ivfTYNl;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            w7Cnq5 = null;
        }
        vI3TfJlk.zDWsfFRp(context, w7Cnq5, this.gmzPK);
    }
}
