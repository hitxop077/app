package androidx.compose.ui.platform;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Kuh1mAB7 implements TEyEX {
    public final ViewConfiguration eszJ2B0a;

    public Kuh1mAB7(ViewConfiguration viewConfiguration) {
        this.eszJ2B0a = viewConfiguration;
    }

    @Override // androidx.compose.ui.platform.TEyEX
    public float aXYSYCVY() {
        return Build.VERSION.SDK_INT >= 34 ? ZQB7k.eszJ2B0a.aXYSYCVY(this.eszJ2B0a) : super.aXYSYCVY();
    }

    @Override // androidx.compose.ui.platform.TEyEX
    public float eLbhX59K() {
        return this.eszJ2B0a.getScaledTouchSlop();
    }

    @Override // androidx.compose.ui.platform.TEyEX
    public long eszJ2B0a() {
        return 40L;
    }

    @Override // androidx.compose.ui.platform.TEyEX
    public long ivfTYNl() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // androidx.compose.ui.platform.TEyEX
    public float oZ7qYn() {
        return this.eszJ2B0a.getScaledMaximumFlingVelocity();
    }

    @Override // androidx.compose.ui.platform.TEyEX
    public long osx7Pl0E() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // androidx.compose.ui.platform.TEyEX
    public float zDWsfFRp() {
        return Build.VERSION.SDK_INT >= 34 ? ZQB7k.eszJ2B0a.eszJ2B0a(this.eszJ2B0a) : super.zDWsfFRp();
    }
}
