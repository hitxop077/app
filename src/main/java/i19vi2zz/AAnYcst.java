package i19vi2zz;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.common.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface AAnYcst extends IInterface {

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends SFMiYa implements AAnYcst {
        public MY3jR() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        public static AAnYcst ouycaSm(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return iInterfaceQueryLocalInterface instanceof AAnYcst ? (AAnYcst) iInterfaceQueryLocalInterface : new W7Cnq5(iBinder);
        }
    }
}
