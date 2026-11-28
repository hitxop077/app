package p563se;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class RFQ3AA8 extends ContextWrapper {
    public Resources eszJ2B0a;

    public RFQ3AA8(Context context, Resources resources) {
        super(context);
        this.eszJ2B0a = resources;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.eszJ2B0a;
    }
}
