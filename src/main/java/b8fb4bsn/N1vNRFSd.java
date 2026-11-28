package b8fb4bsn;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd extends AAnYcst implements XbU7b {
    public static XbU7b ouycaSm(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
        return iInterfaceQueryLocalInterface instanceof XbU7b ? (XbU7b) iInterfaceQueryLocalInterface : new LNd998w(iBinder);
    }
}
