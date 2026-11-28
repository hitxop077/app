package com.paytmbank.bankmt;

import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class CPitRVD implements View.OnClickListener {
    public final MY3jR njNibPNp;
    public final int vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a(int i10, View view);
    }

    public CPitRVD(MY3jR mY3jR, int i10) {
        this.njNibPNp = mY3jR;
        this.vo5p9AUA = i10;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.njNibPNp.a(this.vo5p9AUA, view);
    }
}
