package net.one97.paytm.instrumentation.broadcast;

import Xd.MY3jR;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import java.io.PrintStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class InstrumentationBroadcast extends BroadcastReceiver {
    public MY3jR eszJ2B0a;

    public void eszJ2B0a(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equalsIgnoreCase("net.one97.paytm.END.INSTRUMENTATION")) {
            MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.aXYSYCVY();
            }
            Process.killProcess(Process.myPid());
        }
        if (!intent.getAction().equalsIgnoreCase("net.one97.paytm.DELETE.EC.FILE") || this.eszJ2B0a == null) {
            return;
        }
        PrintStream printStream = System.out;
        this.eszJ2B0a.eszJ2B0a();
        printStream.getClass();
    }
}
