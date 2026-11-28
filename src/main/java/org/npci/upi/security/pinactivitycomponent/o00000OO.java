package org.npci.upi.security.pinactivitycomponent;

import android.os.Process;
import java.io.PrintWriter;
import java.io.StringWriter;
import net.one97.paytm.scannpay.BR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o00000OO implements Thread.UncaughtExceptionHandler {
    public String OooO00o = "\n";

    public static int OooO00o(String str) {
        str.getClass();
        switch (str) {
            case "Invalid token":
                return 114;
            case "Duplicate token":
                return 115;
            case "Conditions of use not satisfied":
                return 101;
            case "Incompatible purse country":
                return 124;
            case "Declined – purse action code":
                return 113;
            case "Invalid issuer certificate":
                return 120;
            case "Incompatible purse currency":
                return 123;
            case "Invalid purse certificate":
                return 121;
            case "Invalid issuer signature":
                return 134;
            case "Success":
                return 0;
            case "Invalid request value signature":
                return 131;
            case "Invalid acknowledge value signature":
                return 133;
            case "Invalid authentication signature":
                return 130;
            case "Invalid transfer value signature":
                return 132;
            case "Incompatible purse product type":
                return 122;
            case "Purse on deny list":
                return BR.viewModel;
            case "Tokens not available":
                return 111;
            case "Insufficient funds":
                return 110;
            case "Invalid token mix":
                return 112;
            default:
                return 100;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        stringWriter.toString();
        Process.killProcess(Process.myPid());
    }
}
