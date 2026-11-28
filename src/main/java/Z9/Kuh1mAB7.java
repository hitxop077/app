package Z9;

import android.content.Context;
import android.media.AudioManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Kuh1mAB7 {
    public final GJpNs6 aXYSYCVY;
    public volatile Rule dUI84;
    public final ZNtCTIY eLbhX59K;
    public final GMtmhHQ eszJ2B0a;
    public final kotlinx.coroutines.QLaNltKD ivfTYNl;
    public volatile boolean oZ7qYn;
    public final AtomicBoolean osx7Pl0E;
    public kotlinx.coroutines.IDClkQ0 rjljd6i;
    public final AudioManager zDWsfFRp;

    public Kuh1mAB7(Context context, GMtmhHQ onUnsafe, GJpNs6 onSafe, ZNtCTIY log) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onUnsafe, "onUnsafe");
        Intrinsics.checkNotNullParameter(onSafe, "onSafe");
        Intrinsics.checkNotNullParameter(log, "log");
        this.eszJ2B0a = onUnsafe;
        this.aXYSYCVY = onSafe;
        this.eLbhX59K = log;
        Object systemService = context.getApplicationContext().getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.zDWsfFRp = (AudioManager) systemService;
        this.ivfTYNl = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.eszJ2B0a()));
        this.osx7Pl0E = new AtomicBoolean(false);
    }
}
