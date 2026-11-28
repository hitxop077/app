package p467p7;

import U5.MY3jR;
import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 implements ThreadFactory {
    public int njNibPNp;
    public String vo5p9AUA;

    public RFQ3AA8(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.vo5p9AUA = type;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.njNibPNp++;
        MY3jR.eszJ2B0a.eszJ2B0a("poolTest", "PaytmThreadFactory   index  type- " + this.vo5p9AUA + " value  :" + this.njNibPNp);
        return new Thread(runnable, this.vo5p9AUA + "-paytm-thread-" + this.njNibPNp);
    }
}
