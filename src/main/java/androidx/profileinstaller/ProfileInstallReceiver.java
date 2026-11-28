package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import x5f8mmu.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RFQ3AA8.InterfaceC0678RFQ3AA8 {
        public MY3jR() {
        }

        @Override // androidx.profileinstaller.RFQ3AA8.InterfaceC0678RFQ3AA8
        public void aXYSYCVY(int i10, Object obj) {
            RFQ3AA8.aXYSYCVY.aXYSYCVY(i10, obj);
        }

        @Override // androidx.profileinstaller.RFQ3AA8.InterfaceC0678RFQ3AA8
        public void eszJ2B0a(int i10, Object obj) {
            RFQ3AA8.aXYSYCVY.eszJ2B0a(i10, obj);
            ProfileInstallReceiver.this.setResultCode(i10);
        }
    }

    public static void aXYSYCVY(RFQ3AA8.InterfaceC0678RFQ3AA8 interfaceC0678RFQ3AA8) {
        eszJ2B0a(Process.myPid(), interfaceC0678RFQ3AA8);
    }

    public static void eszJ2B0a(int i10, RFQ3AA8.InterfaceC0678RFQ3AA8 interfaceC0678RFQ3AA8) {
        Process.sendSignal(i10, 10);
        interfaceC0678RFQ3AA8.eszJ2B0a(12, null);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            RFQ3AA8.zPJpxWz(context, new VVpVRy(), new MY3jR(), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if ("WRITE_SKIP_FILE".equals(string)) {
                    RFQ3AA8.qLLw0g(context, new VVpVRy(), new MY3jR());
                    return;
                } else {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        RFQ3AA8.eLbhX59K(context, new VVpVRy(), new MY3jR());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            aXYSYCVY(new MY3jR());
            return;
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        MY3jR mY3jR = new MY3jR();
        if ("DROP_SHADER_CACHE".equals(string2)) {
            androidx.profileinstaller.MY3jR.aXYSYCVY(context, mY3jR);
        } else if ("SAVE_PROFILE".equals(string2)) {
            eszJ2B0a(extras.getInt("EXTRA_PID", Process.myPid()), mY3jR);
        } else {
            mY3jR.eszJ2B0a(16, null);
        }
    }
}
