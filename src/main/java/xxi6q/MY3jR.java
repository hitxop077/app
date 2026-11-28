package xxi6q;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface MY3jR extends IInterface {
    public static final String kbvYIwF = "android$support$customtabs$IAuthTabCallback".replace(Typography.dollar, '.');

    /* JADX INFO: renamed from: xxi6q.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractBinderC2348MY3jR extends Binder implements MY3jR {

        /* JADX INFO: renamed from: xxi6q.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C2349MY3jR implements MY3jR {
            public IBinder njNibPNp;
            public int vo5p9AUA = -1;

            public C2349MY3jR(IBinder iBinder) {
                this.njNibPNp = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.njNibPNp;
            }
        }

        public static MY3jR m8rcW6(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(MY3jR.kbvYIwF);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof MY3jR)) ? new C2349MY3jR(iBinder) : (MY3jR) iInterfaceQueryLocalInterface;
        }
    }
}
