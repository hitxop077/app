package uted8rvi;

import android.content.DialogInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements DialogInterface.OnClickListener {
    public final /* synthetic */ LNd998w gmzPK;
    public final /* synthetic */ Bv3FS njNibPNp;
    public final /* synthetic */ Bv3FS vo5p9AUA;

    public HicDZW(LNd998w lNd998w, Bv3FS bv3FS, Bv3FS bv3FS2) {
        this.gmzPK = lNd998w;
        this.njNibPNp = bv3FS;
        this.vo5p9AUA = bv3FS2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        LNd998w.lF33E(this.gmzPK, this.njNibPNp, this.vo5p9AUA);
    }
}
