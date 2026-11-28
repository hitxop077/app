package Z9;

import android.telephony.TelephonyCallback;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IDClkQ0 extends TelephonyCallback implements TelephonyCallback.CallStateListener {
    public final /* synthetic */ PYjlD eszJ2B0a;

    public IDClkQ0(PYjlD pYjlD) {
        this.eszJ2B0a = pYjlD;
    }

    public final void onCallStateChanged(int i10) {
        PYjlD.eszJ2B0a(this.eszJ2B0a, i10);
    }
}
