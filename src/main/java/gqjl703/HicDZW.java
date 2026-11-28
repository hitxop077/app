package gqjl703;

import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements View.OnClickListener {
    public final /* synthetic */ long njNibPNp;
    public final /* synthetic */ AAnYcst vo5p9AUA;

    public HicDZW(AAnYcst aAnYcst, long j10) {
        this.vo5p9AUA = aAnYcst;
        this.njNibPNp = j10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.vo5p9AUA.rtsRj(view, this.njNibPNp);
    }
}
