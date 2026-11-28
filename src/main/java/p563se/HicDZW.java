package p563se;

import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class HicDZW extends ContextThemeWrapper {
    public JQAVH eszJ2B0a;

    public HicDZW(JQAVH jqavh) {
        super(jqavh, 2132083778);
        this.eszJ2B0a = jqavh;
    }

    public static HicDZW eszJ2B0a(Context context, N1vNRFSd n1vNRFSd, AXWzg4r aXWzg4r) {
        return new HicDZW(JQAVH.eszJ2B0a(context, n1vNRFSd, aXWzg4r));
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.eszJ2B0a.getResources();
    }
}
