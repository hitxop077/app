package f5kfo1;

import android.text.StaticLayout;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TPlO3 {
    public static final TPlO3 eszJ2B0a = new TPlO3();

    @JvmStatic
    public static final void aXYSYCVY(StaticLayout.Builder builder, int i10, int i11) {
        builder.setLineBreakConfig(Db8eU7XV.eszJ2B0a().setLineBreakStyle(i10).setLineBreakWordStyle(i11).build());
    }

    @JvmStatic
    public static final boolean eszJ2B0a(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }
}
