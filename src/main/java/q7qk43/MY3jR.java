package q7qk43;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import ia9oex.AAnYcst;
import ia9oex.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface MY3jR extends IInterface {

    /* JADX INFO: renamed from: q7qk43.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractBinderC2205MY3jR extends AAnYcst implements MY3jR {

        /* JADX INFO: renamed from: q7qk43.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C2206MY3jR extends ia9oex.MY3jR implements MY3jR {
            public C2206MY3jR(IBinder iBinder) {
                super(iBinder);
            }

            @Override // q7qk43.MY3jR
            public final Bundle q1ORKN(Bundle bundle) {
                Parcel parcelM8rcW6 = m8rcW6();
                RFQ3AA8.aXYSYCVY(parcelM8rcW6, bundle);
                Parcel parcelOuycaSm = ouycaSm(parcelM8rcW6);
                Bundle bundle2 = (Bundle) RFQ3AA8.eszJ2B0a(parcelOuycaSm, Bundle.CREATOR);
                parcelOuycaSm.recycle();
                return bundle2;
            }
        }

        public static MY3jR m8rcW6(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof MY3jR ? (MY3jR) iInterfaceQueryLocalInterface : new C2206MY3jR(iBinder);
        }
    }

    Bundle q1ORKN(Bundle bundle);
}
