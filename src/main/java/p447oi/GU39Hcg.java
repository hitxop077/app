package p447oi;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import p418ni.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class GU39Hcg {
    public static final void aXYSYCVY(RecyclerView recyclerView, MY3jR adapter, XbU7b xbU7b, boolean z10) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        N1vNRFSd.eszJ2B0a(recyclerView, z10);
        N1vNRFSd.aXYSYCVY(recyclerView, adapter);
        if (xbU7b != null) {
            eszJ2B0a(xbU7b);
        }
    }

    public static /* synthetic */ void eLbhX59K(RecyclerView recyclerView, MY3jR mY3jR, XbU7b xbU7b, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            xbU7b = null;
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        aXYSYCVY(recyclerView, mY3jR, xbU7b, z10);
    }

    public static final void eszJ2B0a(XbU7b chrome) {
        Intrinsics.checkNotNullParameter(chrome, "chrome");
        View viewEszJ2B0a = chrome.eszJ2B0a();
        if (viewEszJ2B0a != null) {
            W7Cnq5.eszJ2B0a.eszJ2B0a(viewEszJ2B0a, chrome.aXYSYCVY());
        }
        View viewELbhX59K = chrome.eLbhX59K();
        if (viewELbhX59K != null) {
            W7Cnq5.zDWsfFRp(W7Cnq5.eszJ2B0a, viewELbhX59K, 0, 2, null);
        }
    }
}
