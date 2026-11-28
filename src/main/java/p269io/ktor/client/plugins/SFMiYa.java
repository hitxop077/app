package p269io.ktor.client.plugins;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SFMiYa {
    public final List eszJ2B0a = new ArrayList();
    public final List aXYSYCVY = new ArrayList();
    public boolean eLbhX59K = true;

    public final List aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final List eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final boolean eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final void ivfTYNl(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.eszJ2B0a.add(block);
    }

    public final void zDWsfFRp(boolean z10) {
        this.eLbhX59K = z10;
    }
}
