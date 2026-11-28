package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.S104V;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/camera/video/internal/compat/quirk/PrematureEndOfStreamVideoQuirk;", "Landroidx/camera/core/impl/S104V;", "<init>", "()V", "", "dUI84", "()Z", "aXYSYCVY", "Z", "isCph1931", "camera-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PrematureEndOfStreamVideoQuirk implements S104V {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public static final boolean isCph1931;
    public static final PrematureEndOfStreamVideoQuirk eszJ2B0a = new PrematureEndOfStreamVideoQuirk();

    static {
        isCph1931 = StringsKt.equals("OPPO", Build.BRAND, true) && StringsKt.equals("CPH1931", Build.MODEL, true);
    }

    private PrematureEndOfStreamVideoQuirk() {
    }

    public static final boolean dUI84() {
        return isCph1931;
    }
}
