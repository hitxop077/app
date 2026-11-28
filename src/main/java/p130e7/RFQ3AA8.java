package p130e7;

import android.os.Debug;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class RFQ3AA8 {
    public static String eszJ2B0a = "TracerPid";

    public static boolean aXYSYCVY() {
        return Debug.isDebuggerConnected();
    }

    public static boolean eszJ2B0a() throws Throwable {
        BufferedReader bufferedReader;
        Exception e10;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/self/status")), 1000);
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            if (line.length() > eszJ2B0a.length() && line.substring(0, eszJ2B0a.length()).equalsIgnoreCase(eszJ2B0a)) {
                                if (Integer.decode(line.substring(eszJ2B0a.length() + 1).trim()).intValue() <= 0) {
                                    break;
                                }
                                bufferedReader.close();
                                return true;
                            }
                        } else {
                            break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        bufferedReader2.close();
                        throw th;
                    }
                } catch (Exception e11) {
                    e10 = e11;
                    e10.getMessage();
                }
            }
        } catch (Exception e12) {
            bufferedReader = null;
            e10 = e12;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2.close();
            throw th;
        }
        bufferedReader.close();
        return false;
    }
}
