package net.one97.paytm.utils.facebook;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst implements raf40zu3.MY3jR.AAnYcst {
    public final String aXYSYCVY;
    public final Context eszJ2B0a;

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = "Flush completed";
    }

    @Override // raf40zu3.MY3jR.AAnYcst
    public void eszJ2B0a(raf40zu3.MY3jR mY3jR) {
        if (mY3jR != null) {
            Uri uriDUI84 = mY3jR.dUI84();
            if (uriDUI84 == null) {
                mY3jR.toString();
                return;
            }
            String string = uriDUI84.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, this.eszJ2B0a, string, null, null, 8, null);
        }
    }
}
