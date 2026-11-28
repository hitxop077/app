package com.paytmbank.oauth.viewmodel;

import C8.MY3jR;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import p765z8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VerificationTimerViewModel extends Q5YIo {
    public MY3jR gmzPK;
    public final AfGFIA njNibPNp;
    public final AfGFIA vo5p9AUA;
    public long zYD7SXW6;

    public VerificationTimerViewModel() {
        AfGFIA afGFIA = new AfGFIA();
        this.njNibPNp = afGFIA;
        this.vo5p9AUA = afGFIA;
    }

    public final void hdY4U1I() {
        this.njNibPNp.postValue(new AAnYcst(0L, true));
    }

    public final void mdZSo(long j10) {
        this.njNibPNp.postValue(new AAnYcst(j10, false));
    }

    public final void pRC4y(long j10, long j11, boolean z10) {
        this.gmzPK = new MY3jR(this);
        if (z10) {
            j10 -= System.currentTimeMillis() - this.zYD7SXW6;
        }
        if (j10 <= 0) {
            hdY4U1I();
            return;
        }
        MY3jR mY3jR = this.gmzPK;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customCountdownTimer");
            mY3jR = null;
        }
        mY3jR.aXYSYCVY(j10, j11);
    }

    public final AfGFIA q621agW() {
        return this.vo5p9AUA;
    }

    public final void wsnPLH() {
        if (this.gmzPK != null) {
            this.zYD7SXW6 = System.currentTimeMillis();
            MY3jR mY3jR = this.gmzPK;
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customCountdownTimer");
                mY3jR = null;
            }
            mY3jR.eLbhX59K();
        }
    }
}
