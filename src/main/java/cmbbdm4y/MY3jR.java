package cmbbdm4y;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface MY3jR extends IInterface {
    public static final String uTIfLNK0 = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportCallback".replace(Typography.dollar, '.');

    /* JADX INFO: renamed from: cmbbdm4y.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractBinderC0789MY3jR extends Binder implements MY3jR {

        /* JADX INFO: renamed from: cmbbdm4y.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C0790MY3jR implements MY3jR {
            public IBinder njNibPNp;

            public C0790MY3jR(IBinder iBinder) {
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
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(MY3jR.uTIfLNK0);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof MY3jR)) ? new C0790MY3jR(iBinder) : (MY3jR) iInterfaceQueryLocalInterface;
        }
    }
}
