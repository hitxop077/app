package androidx.compose.ui.text.platform;

import androidx.compose.ui.text.ZTkvew3;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final androidx.compose.ui.text.O5Z56VT6 aXYSYCVY(String str, ZTkvew3 zTkvew3, List list, List list2, int i10, boolean z10, long j10, fxz8mb.LNd998w lNd998w, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst) {
        return new androidx.compose.ui.text.MY3jR(new LNd998w(str, zTkvew3, list, list2, aAnYcst, lNd998w), i10, z10, j10, null);
    }

    public static final androidx.compose.ui.text.O5Z56VT6 eszJ2B0a(androidx.compose.ui.text.Jg4Z0Io9 jg4Z0Io9, int i10, boolean z10, long j10) {
        Intrinsics.checkNotNull(jg4Z0Io9, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidParagraphIntrinsics");
        return new androidx.compose.ui.text.MY3jR((LNd998w) jg4Z0Io9, i10, z10, j10, null);
    }
}
