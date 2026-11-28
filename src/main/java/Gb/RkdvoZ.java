package Gb;

import android.content.Context;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RkdvoZ {
    public final Lazy aXYSYCVY;
    public final vu.U080F eszJ2B0a;

    public RkdvoZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = vu.MY3jR.eszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        vu.XbU7b.zDWsfFRp(context);
        this.eszJ2B0a = vu.U080F.eszJ2B0a;
        this.aXYSYCVY = LazyKt.lazy(new EY5bX(this));
    }

    public static String eszJ2B0a(String str, long j10) {
        return str + "|" + j10;
    }
}
