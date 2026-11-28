package Z9;

import android.telephony.PhoneStateListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Uax1Qkb extends PhoneStateListener {
    public final /* synthetic */ PYjlD eszJ2B0a;

    public Uax1Qkb(PYjlD pYjlD) {
        this.eszJ2B0a = pYjlD;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i10, String str) {
        PYjlD.eszJ2B0a(this.eszJ2B0a, i10);
    }
}
