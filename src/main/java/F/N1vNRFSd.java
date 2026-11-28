package F;

import java.util.Stack;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd {
    public final String aXYSYCVY;
    public final StackTraceElement[] eLbhX59K;
    public final String eszJ2B0a;
    public final N1vNRFSd zDWsfFRp;

    public N1vNRFSd(String str, String str2, StackTraceElement[] stackTraceElementArr, N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = stackTraceElementArr;
        this.zDWsfFRp = n1vNRFSd;
    }

    public static N1vNRFSd eszJ2B0a(Throwable th2, LNd998w lNd998w) {
        Stack stack = new Stack();
        while (th2 != null) {
            stack.push(th2);
            th2 = th2.getCause();
        }
        N1vNRFSd n1vNRFSd = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            n1vNRFSd = new N1vNRFSd(th3.getLocalizedMessage(), th3.getClass().getName(), lNd998w.eszJ2B0a(th3.getStackTrace()), n1vNRFSd);
        }
        return n1vNRFSd;
    }
}
