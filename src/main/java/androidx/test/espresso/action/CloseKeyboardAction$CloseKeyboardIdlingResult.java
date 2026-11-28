package androidx.test.espresso.action;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.test.espresso.IdlingResource$ResourceCallback;
import androidx.test.internal.util.Checks;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
class CloseKeyboardAction$CloseKeyboardIdlingResult extends ResultReceiver {
    public boolean gmzPK;
    public boolean njNibPNp;
    public int vo5p9AUA;
    public final Handler zYD7SXW6;

    public static /* bridge */ /* synthetic */ IdlingResource$ResourceCallback eszJ2B0a(CloseKeyboardAction$CloseKeyboardIdlingResult closeKeyboardAction$CloseKeyboardIdlingResult) {
        closeKeyboardAction$CloseKeyboardIdlingResult.getClass();
        return null;
    }

    public final void eLbhX59K(long j10) {
        Checks.eLbhX59K(this.njNibPNp);
        this.zYD7SXW6.postDelayed(new Runnable() { // from class: androidx.test.espresso.action.CloseKeyboardAction$CloseKeyboardIdlingResult.2
            @Override // java.lang.Runnable
            public void run() {
                CloseKeyboardAction$CloseKeyboardIdlingResult.this.gmzPK = true;
                CloseKeyboardAction$CloseKeyboardIdlingResult.eszJ2B0a(CloseKeyboardAction$CloseKeyboardIdlingResult.this);
            }
        }, j10);
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i10, Bundle bundle) {
        this.vo5p9AUA = i10;
        this.njNibPNp = true;
        eLbhX59K(300L);
    }
}
