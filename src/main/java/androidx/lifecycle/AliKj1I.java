package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AliKj1I {
    public static final void eszJ2B0a(RkdvoZ rkdvoZ, VI3TfJlk.AAnYcst current, VI3TfJlk.AAnYcst next) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(next, "next");
        if (current == VI3TfJlk.AAnYcst.INITIALIZED && next == VI3TfJlk.AAnYcst.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + VI3TfJlk.AAnYcst.CREATED + "' to be moved to '" + next + "' in component " + rkdvoZ).toString());
        }
        VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.DESTROYED;
        if (current != aAnYcst || current == next) {
            return;
        }
        throw new IllegalStateException(("State is '" + aAnYcst + "' and cannot be moved to `" + next + "` in component " + rkdvoZ).toString());
    }
}
