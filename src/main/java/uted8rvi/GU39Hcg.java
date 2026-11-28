package uted8rvi;

import android.content.DialogInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements DialogInterface.OnClickListener {
    public final /* synthetic */ LNd998w njNibPNp;

    public GU39Hcg(LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        if (this.njNibPNp.xINpNt2d != null) {
            this.njNibPNp.xINpNt2d.cancel();
            this.njNibPNp.xINpNt2d = null;
        }
    }
}
