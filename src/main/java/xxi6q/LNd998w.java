package xxi6q;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface LNd998w extends IInterface {
    public static final String ldrPnFf5 = "android$support$customtabs$IEngagementSignalsCallback".replace(Typography.dollar, '.');

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends Binder implements LNd998w {

        /* JADX INFO: renamed from: xxi6q.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C2347MY3jR implements LNd998w {
            public IBinder njNibPNp;
            public int vo5p9AUA = -1;

            public C2347MY3jR(IBinder iBinder) {
                this.njNibPNp = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.njNibPNp;
            }
        }

        public static LNd998w m8rcW6(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(LNd998w.ldrPnFf5);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof LNd998w)) ? new C2347MY3jR(iBinder) : (LNd998w) iInterfaceQueryLocalInterface;
        }
    }
}
