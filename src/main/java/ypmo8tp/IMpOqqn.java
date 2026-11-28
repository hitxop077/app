package ypmo8tp;

import android.content.res.Configuration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IMpOqqn {
    public Configuration aXYSYCVY;
    public final boolean eszJ2B0a;

    public IMpOqqn(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public final boolean eszJ2B0a() {
        return this.eszJ2B0a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMpOqqn(boolean z10, Configuration newConfig) {
        this(z10);
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.aXYSYCVY = newConfig;
    }
}
