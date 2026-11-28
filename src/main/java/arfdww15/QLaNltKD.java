package arfdww15;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class QLaNltKD extends PNhZ1c implements YcaGN {
    public QLaNltKD() {
        super("com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceCallback");
    }

    @Override // arfdww15.PNhZ1c
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 2:
                int i12 = parcel.readInt();
                Bundle bundle = (Bundle) VaiTyLF.eszJ2B0a(parcel, Bundle.CREATOR);
                VaiTyLF.aXYSYCVY(parcel);
                r1Qlf(i12, bundle);
                return true;
            case 3:
                int i13 = parcel.readInt();
                Bundle bundle2 = (Bundle) VaiTyLF.eszJ2B0a(parcel, Bundle.CREATOR);
                VaiTyLF.aXYSYCVY(parcel);
                fDw2PHn(i13, bundle2);
                return true;
            case 4:
                int i14 = parcel.readInt();
                Bundle bundle3 = (Bundle) VaiTyLF.eszJ2B0a(parcel, Bundle.CREATOR);
                VaiTyLF.aXYSYCVY(parcel);
                uYRSwDm(i14, bundle3);
                return true;
            case 5:
                int i15 = parcel.readInt();
                Bundle bundle4 = (Bundle) VaiTyLF.eszJ2B0a(parcel, Bundle.CREATOR);
                VaiTyLF.aXYSYCVY(parcel);
                eS7gMnr(i15, bundle4);
                return true;
            case 6:
                Bundle bundle5 = (Bundle) VaiTyLF.eszJ2B0a(parcel, Bundle.CREATOR);
                VaiTyLF.aXYSYCVY(parcel);
                k3b39g5(bundle5);
                return true;
            case 7:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                VaiTyLF.aXYSYCVY(parcel);
                h50zL1N(arrayListCreateTypedArrayList);
                return true;
            case 8:
                Bundle bundle6 = (Bundle) VaiTyLF.eszJ2B0a(parcel, Bundle.CREATOR);
                VaiTyLF.aXYSYCVY(parcel);
                oFBLnx7(bundle6);
                return true;
            case 9:
                Bundle bundle7 = (Bundle) VaiTyLF.eszJ2B0a(parcel, Bundle.CREATOR);
                VaiTyLF.aXYSYCVY(parcel);
                yxejkub(bundle7);
                return true;
            case 10:
                Bundle bundle8 = (Bundle) VaiTyLF.eszJ2B0a(parcel, Bundle.CREATOR);
                VaiTyLF.aXYSYCVY(parcel);
                e0iijGfH(bundle8);
                return true;
            case 11:
                Bundle bundle9 = (Bundle) VaiTyLF.eszJ2B0a(parcel, Bundle.CREATOR);
                VaiTyLF.aXYSYCVY(parcel);
                tF6en9aP(bundle9);
                return true;
            case 12:
                Bundle bundle10 = (Bundle) VaiTyLF.eszJ2B0a(parcel, Bundle.CREATOR);
                VaiTyLF.aXYSYCVY(parcel);
                e13FQ6(bundle10);
                return true;
            case 13:
                Bundle bundle11 = (Bundle) VaiTyLF.eszJ2B0a(parcel, Bundle.CREATOR);
                VaiTyLF.aXYSYCVY(parcel);
                cn2fu(bundle11);
                return true;
            default:
                return false;
        }
    }
}
