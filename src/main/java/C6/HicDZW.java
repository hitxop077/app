package C6;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends Handler {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(Looper sharedPrefHandlerThreadLooper) {
        super(sharedPrefHandlerThreadLooper);
        Intrinsics.checkNotNullParameter(sharedPrefHandlerThreadLooper, "sharedPrefHandlerThreadLooper");
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) throws Throwable {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.handleMessage(msg);
        try {
            int i10 = msg.what;
            if (i10 == 1) {
                Object obj = msg.obj;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytm.preference.CJRPreferenceManager");
                ((B6.LNd998w) obj).fk0tr();
            } else if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                AAnYcst.aXYSYCVY.zDWsfFRp();
            } else {
                Object obj2 = msg.obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.paytm.preference.CJRPreferenceManager");
                ((B6.LNd998w) obj2).fIz14cTt();
            }
        } catch (Exception e10) {
            int i11 = msg.what;
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }
}
