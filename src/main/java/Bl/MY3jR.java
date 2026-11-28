package Bl;

import Yl.SFMiYa;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.Jg4Z0Io9;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR extends Jg4Z0Io9 {
    public final Context aXYSYCVY;

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.aXYSYCVY = context;
    }

    @Override // androidx.fragment.app.Jg4Z0Io9
    public Fragment eszJ2B0a(ClassLoader classLoader, String className) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        Intrinsics.checkNotNullParameter(className, "className");
        if (Intrinsics.areEqual(className, SFMiYa.class.getName())) {
            return new SFMiYa();
        }
        Fragment fragmentEszJ2B0a = super.eszJ2B0a(classLoader, className);
        Intrinsics.checkNotNullExpressionValue(fragmentEszJ2B0a, "instantiate(...)");
        return fragmentEszJ2B0a;
    }
}
