package N5;

import android.telephony.PhoneStateListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW extends PhoneStateListener {
    public final /* synthetic */ Lx1jI eszJ2B0a;

    public HicDZW(Lx1jI lx1jI) {
        this.eszJ2B0a = lx1jI;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i10, String str) {
        this.eszJ2B0a.aXYSYCVY(i10);
    }
}
