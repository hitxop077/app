package N5;

import com.paytm.integrity.frida.FridaChecker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class SFMiYa {
    public static final CWlPQz9u aXYSYCVY;
    public static final ItX6BnZf eLbhX59K;
    public static final FridaChecker eszJ2B0a;

    static {
        YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.eszJ2B0a()));
        eszJ2B0a = new FridaChecker();
        Boolean bool = Boolean.FALSE;
        aXYSYCVY = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(FsJiNjAN.eszJ2B0a(bool));
        eLbhX59K = FsJiNjAN.eszJ2B0a(bool);
    }

    public static boolean eszJ2B0a(List methods) {
        Intrinsics.checkNotNullParameter(methods, "methods");
        if (((Boolean) eLbhX59K.getValue()).booleanValue()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = methods.iterator();
        while (it2.hasNext()) {
            int iOrdinal = ((A5.LNd998w) it2.next()).ordinal();
            if (iOrdinal == 0) {
                String strCheckFridaPipes = eszJ2B0a.checkFridaPipes();
                if (strCheckFridaPipes != null && strCheckFridaPipes.length() != 0) {
                    arrayList.add("Pipe Detected: " + strCheckFridaPipes);
                }
            } else if (iOrdinal == 1) {
                String strCheckFridaThreads = eszJ2B0a.checkFridaThreads();
                if (strCheckFridaThreads != null && strCheckFridaThreads.length() != 0) {
                    arrayList.add("Thread Detected: " + strCheckFridaThreads);
                }
            } else if (iOrdinal == 2) {
                String strCheckMemoryTampering = eszJ2B0a.checkMemoryTampering();
                if (strCheckMemoryTampering != null && strCheckMemoryTampering.length() != 0) {
                    arrayList.add("MemoryTemper: " + strCheckMemoryTampering);
                }
            } else {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                String strCheckFridaWebSocket = eszJ2B0a.checkFridaWebSocket();
                if (strCheckFridaWebSocket != null && strCheckFridaWebSocket.length() != 0) {
                    arrayList.add("WebSocket: " + strCheckFridaWebSocket);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            eLbhX59K.setValue(Boolean.TRUE);
            p585t5.AAnYcst.eszJ2B0a.c1pvtY("appRuntime", "hookFW", CollectionsKt.joinToString$default(arrayList, " | ", null, null, 0, null, null, 62, null));
        }
        return false;
    }
}
