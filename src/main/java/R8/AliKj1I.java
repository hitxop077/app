package R8;

import com.paytmbank.ppssdk.widget.BankPPSCircularProgressBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AliKj1I implements Runnable {
    public final /* synthetic */ BankPPSCircularProgressBar njNibPNp;

    public AliKj1I(BankPPSCircularProgressBar bankPPSCircularProgressBar) {
        this.njNibPNp = bankPPSCircularProgressBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BankPPSCircularProgressBar bankPPSCircularProgressBar = this.njNibPNp;
        boolean z10 = bankPPSCircularProgressBar.kEFka3;
        bankPPSCircularProgressBar.kEFka3 = !z10;
        if (!z10) {
            bankPPSCircularProgressBar.xnFvJEz = ((bankPPSCircularProgressBar.cOkM2 * 2.0f) + bankPPSCircularProgressBar.xnFvJEz) % 360.0f;
        }
        if (bankPPSCircularProgressBar.xINpNt2d.isRunning()) {
            this.njNibPNp.xINpNt2d.cancel();
        }
        BankPPSCircularProgressBar bankPPSCircularProgressBar2 = this.njNibPNp;
        if (bankPPSCircularProgressBar2.nhkrxQ) {
            bankPPSCircularProgressBar2.xINpNt2d.start();
        }
    }
}
