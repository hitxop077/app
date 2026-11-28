package p625uf;

import Je.JQAVH;
import android.content.Context;
import fc6oya3h.RFQ3AA8;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd implements JQAVH {
    public final Context aXYSYCVY;
    public final Context eszJ2B0a;

    public N1vNRFSd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = SvaBAkIt.aXYSYCVY.eLbhX59K().getBaseContext(context);
    }

    @Override // Je.JQAVH
    public int aXYSYCVY(int i10) {
        return RFQ3AA8.eLbhX59K(this.eszJ2B0a, i10);
    }

    @Override // Je.JQAVH
    public String eszJ2B0a(int i10, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        String string = this.aXYSYCVY.getString(i10, Arrays.copyOf(args, args.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
