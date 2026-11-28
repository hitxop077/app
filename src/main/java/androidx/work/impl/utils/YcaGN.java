package androidx.work.impl.utils;

import androidx.work.BgOcqi;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class YcaGN {
    public static final void eszJ2B0a(wodoxfe.MY3jR mY3jR, BgOcqi info, String tag) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            mY3jR.accept(info);
        } catch (Throwable th2) {
            androidx.work.H8UuVVi.ivfTYNl().zDWsfFRp(tag, "Exception handler threw an exception", th2);
        }
    }
}
