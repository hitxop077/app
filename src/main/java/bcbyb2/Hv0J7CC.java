package bcbyb2;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Hv0J7CC implements LcwHaE {
    public final /* synthetic */ YTT5ppK eszJ2B0a;

    public Hv0J7CC(YTT5ppK yTT5ppK) {
        this.eszJ2B0a = yTT5ppK;
    }

    @Override // bcbyb2.LcwHaE
    public final void q1ORKN(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.eszJ2B0a.qLLw0g().nyeBEo(new SSyfW(this, str, str2, bundle));
        } else if (this.eszJ2B0a.q1ORKN != null) {
            this.eszJ2B0a.q1ORKN.dUI84().gA0EO().aXYSYCVY("AppId not known when logging event", str2);
        }
    }
}
