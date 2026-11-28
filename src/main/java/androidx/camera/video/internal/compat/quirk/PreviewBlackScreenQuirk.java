package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/camera/video/internal/compat/quirk/PreviewBlackScreenQuirk;", "Landroidx/camera/core/internal/compat/quirk/SurfaceProcessingQuirk;", "<init>", "()V", "eszJ2B0a", "MY3jR", "camera-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreviewBlackScreenQuirk implements SurfaceProcessingQuirk {
    public static final boolean aXYSYCVY;
    public static final boolean eLbhX59K;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: androidx.camera.video.internal.compat.quirk.PreviewBlackScreenQuirk$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean eszJ2B0a() {
            return PreviewBlackScreenQuirk.aXYSYCVY || PreviewBlackScreenQuirk.eLbhX59K;
        }

        public Companion() {
        }
    }

    static {
        String str = Build.BRAND;
        aXYSYCVY = StringsKt.equals(str, "motorola", true) && StringsKt.equals(Build.MODEL, "motorola edge 20 fusion", true);
        eLbhX59K = StringsKt.equals(str, "samsung", true) && StringsKt.equals(Build.MODEL, "sm-t580", true);
    }

    public static final boolean rjljd6i() {
        return INSTANCE.eszJ2B0a();
    }
}
