package p447oi;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.utility.UvR31Td;
import p418ni.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class N1vNRFSd {
    public static final void aXYSYCVY(RecyclerView recyclerView, MY3jR adapter) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        for (int i10 = 0; i10 < itemDecorationCount; i10++) {
            if (recyclerView.getItemDecorationAt(i10) instanceof LNd998w) {
                return;
            }
        }
        LNd998w lNd998w = new LNd998w(adapter);
        lNd998w.ivfTYNl(recyclerView);
        recyclerView.addItemDecoration(lNd998w);
    }

    public static final void eszJ2B0a(RecyclerView recyclerView, boolean z10) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setBackgroundColor(UvR31Td.dUI84(context, Bv3FS.surface4));
    }
}
