package giothpj5;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public final KpPYc30.RFQ3AA8 aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final PNhZ1c eszJ2B0a;
    public final bwv65fs.XbU7b zDWsfFRp;

    public W7Cnq5(PNhZ1c store, KpPYc30.RFQ3AA8 factory, MY3jR defaultExtras) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultExtras, "defaultExtras");
        this.eszJ2B0a = store;
        this.aXYSYCVY = factory;
        this.eLbhX59K = defaultExtras;
        this.zDWsfFRp = new bwv65fs.XbU7b();
    }

    public static /* synthetic */ Q5YIo ivfTYNl(W7Cnq5 w7Cnq5, KClass kClass, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = bwv65fs.GU39Hcg.eszJ2B0a.ivfTYNl(kClass);
        }
        return w7Cnq5.zDWsfFRp(kClass, str);
    }

    public final Q5YIo zDWsfFRp(KClass modelClass, String key) {
        Q5YIo q5YIoAXYSYCVY;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.zDWsfFRp) {
            try {
                q5YIoAXYSYCVY = this.eszJ2B0a.aXYSYCVY(key);
                if (modelClass.isInstance(q5YIoAXYSYCVY)) {
                    if (this.aXYSYCVY instanceof KpPYc30.N1vNRFSd) {
                        KpPYc30.N1vNRFSd n1vNRFSd = (KpPYc30.N1vNRFSd) this.aXYSYCVY;
                        Intrinsics.checkNotNull(q5YIoAXYSYCVY);
                        n1vNRFSd.eszJ2B0a(q5YIoAXYSYCVY);
                    }
                    Intrinsics.checkNotNull(q5YIoAXYSYCVY, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                } else {
                    LNd998w lNd998w = new LNd998w(this.eLbhX59K);
                    lNd998w.eLbhX59K(KpPYc30.eLbhX59K, key);
                    q5YIoAXYSYCVY = GU39Hcg.eszJ2B0a(this.aXYSYCVY, modelClass, lNd998w);
                    this.eszJ2B0a.zDWsfFRp(key, q5YIoAXYSYCVY);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return q5YIoAXYSYCVY;
    }
}
