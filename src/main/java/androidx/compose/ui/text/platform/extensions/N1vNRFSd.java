package androidx.compose.ui.text.platform.extensions;

import android.text.style.TtsSpan;
import androidx.compose.ui.text.AL02fFI;
import androidx.compose.ui.text.ZnYtB8l;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {
    public static final TtsSpan aXYSYCVY(ZnYtB8l znYtB8l) {
        return new TtsSpan.VerbatimBuilder(znYtB8l.eszJ2B0a()).build();
    }

    public static final TtsSpan eszJ2B0a(AL02fFI aL02fFI) {
        if (aL02fFI instanceof ZnYtB8l) {
            return aXYSYCVY((ZnYtB8l) aL02fFI);
        }
        throw new NoWhenBranchMatchedException();
    }
}
