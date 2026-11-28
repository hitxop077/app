package f5zilcb;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.gms.common.internal.zax;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O0DWnU extends i19vi2zz.N1vNRFSd {
    public static final O0DWnU eLbhX59K = new O0DWnU();

    public O0DWnU() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    public static View eLbhX59K(Context context, int i10, int i11) throws i19vi2zz.N1vNRFSd.MY3jR {
        O0DWnU o0DWnU = eLbhX59K;
        try {
            return (View) i19vi2zz.RFQ3AA8.jcL6PiUV(((ZKBAd) o0DWnU.aXYSYCVY(context)).mnnFu(i19vi2zz.RFQ3AA8.ahxwvx7(context), new zax(1, i10, i11, null)));
        } catch (Exception e10) {
            throw new i19vi2zz.N1vNRFSd.MY3jR("Could not get button with size " + i10 + " and color " + i11, e10);
        }
    }

    @Override // i19vi2zz.N1vNRFSd
    public final /* synthetic */ Object eszJ2B0a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        return iInterfaceQueryLocalInterface instanceof ZKBAd ? (ZKBAd) iInterfaceQueryLocalInterface : new ZKBAd(iBinder);
    }
}
