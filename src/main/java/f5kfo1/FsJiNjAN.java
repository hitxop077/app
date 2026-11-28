package f5kfo1;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FsJiNjAN implements CuakH3s9 {
    @Override // f5kfo1.CuakH3s9
    public StaticLayout aXYSYCVY(IJQvNt iJQvNt) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(iJQvNt.jAM6dcNA(), iJQvNt.rJCQt16(), iJQvNt.ivfTYNl(), iJQvNt.yxejkub(), iJQvNt.n84TFkA9());
        builderObtain.setTextDirection(iJQvNt.rtsRj());
        builderObtain.setAlignment(iJQvNt.eszJ2B0a());
        builderObtain.setMaxLines(iJQvNt.uYRSwDm());
        builderObtain.setEllipsize(iJQvNt.eLbhX59K());
        builderObtain.setEllipsizedWidth(iJQvNt.zDWsfFRp());
        builderObtain.setLineSpacing(iJQvNt.q1ORKN(), iJQvNt.uTIfLNK0());
        builderObtain.setIncludePad(iJQvNt.dUI84());
        builderObtain.setBreakStrategy(iJQvNt.aXYSYCVY());
        builderObtain.setHyphenationFrequency(iJQvNt.osx7Pl0E());
        builderObtain.setIndents(iJQvNt.rjljd6i(), iJQvNt.mTWLV());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            ECK8f.eszJ2B0a(builderObtain, iJQvNt.oZ7qYn());
        }
        if (i10 >= 28) {
            ZQB7k.eszJ2B0a(builderObtain, iJQvNt.oyaOvpOs());
        }
        if (i10 >= 33) {
            TPlO3.aXYSYCVY(builderObtain, iJQvNt.zPJpxWz(), iJQvNt.qLLw0g());
        }
        return builderObtain.build();
    }

    @Override // f5kfo1.CuakH3s9
    public boolean eszJ2B0a(StaticLayout staticLayout, boolean z10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return TPlO3.eszJ2B0a(staticLayout);
        }
        if (i10 >= 28) {
            return z10;
        }
        return false;
    }
}
