package dklu2j7;

import android.app.Service;
import android.content.Context;
import android.os.AsyncTask;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RNKsLmd {
    public static final mo6arccs.AAnYcst eszJ2B0a = new mo6arccs.AAnYcst("CastDynamiteModule");

    public static tawlm.HicDZW aXYSYCVY(Context context, AsyncTask asyncTask, tawlm.Lx1jI lx1jI, int i10, int i11, boolean z10, long j10, int i12, int i13, int i14) {
        try {
            return eLbhX59K(context.getApplicationContext()).hOK23P5(i19vi2zz.RFQ3AA8.ahxwvx7(asyncTask), lx1jI, i10, i11, false, 2097152L, 5, 333, ModuleDescriptor.MODULE_VERSION);
        } catch (RemoteException | n6gcj6.AXWzg4r e10) {
            eszJ2B0a.aXYSYCVY(e10, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", UvR31Td.class.getSimpleName());
            return null;
        }
    }

    public static UvR31Td eLbhX59K(Context context) throws n6gcj6.AXWzg4r {
        try {
            IBinder iBinderZDWsfFRp = DynamiteModule.ivfTYNl(context, DynamiteModule.aXYSYCVY, "com.google.android.gms.cast.framework.dynamite").zDWsfFRp("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (iBinderZDWsfFRp == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderZDWsfFRp.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return iInterfaceQueryLocalInterface instanceof UvR31Td ? (UvR31Td) iInterfaceQueryLocalInterface : new I1KGSb0S(iBinderZDWsfFRp);
        } catch (DynamiteModule.MY3jR e10) {
            throw new n6gcj6.AXWzg4r(e10);
        }
    }

    public static n6gcj6.O5Z56VT6 eszJ2B0a(Service service, i19vi2zz.AAnYcst aAnYcst, i19vi2zz.AAnYcst aAnYcst2) {
        if (aAnYcst != null && aAnYcst2 != null) {
            try {
                return eLbhX59K(service.getApplicationContext()).ceTXybVl(i19vi2zz.RFQ3AA8.ahxwvx7(service), aAnYcst, aAnYcst2);
            } catch (RemoteException | n6gcj6.AXWzg4r e10) {
                eszJ2B0a.aXYSYCVY(e10, "Unable to call %s on %s.", "newReconnectionServiceImpl", UvR31Td.class.getSimpleName());
            }
        }
        return null;
    }
}
