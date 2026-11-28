package tawlm;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg extends dklu2j7.W7Cnq5 implements HicDZW {
    public static HicDZW ouycaSm(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
        return iInterfaceQueryLocalInterface instanceof HicDZW ? (HicDZW) iInterfaceQueryLocalInterface : new W7Cnq5(iBinder);
    }
}
