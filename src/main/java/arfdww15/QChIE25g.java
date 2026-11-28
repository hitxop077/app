package arfdww15;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QChIE25g extends FtRxP0tp implements O0DWnU {
    public QChIE25g(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // arfdww15.O0DWnU
    public final void baBvqf(String str, List list, Bundle bundle, YcaGN ycaGN) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeTypedList(list);
        VaiTyLF.eLbhX59K(parcelM8rcW6, bundle);
        parcelM8rcW6.writeStrongBinder(ycaGN);
        ouycaSm(7, parcelM8rcW6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // arfdww15.O0DWnU
    public final void jNLC3lHE(String str, List list, Bundle bundle, YcaGN ycaGN) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeTypedList(list);
        VaiTyLF.eLbhX59K(parcelM8rcW6, bundle);
        parcelM8rcW6.writeStrongBinder(ycaGN);
        ouycaSm(2, parcelM8rcW6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // arfdww15.O0DWnU
    public final void pwNLHN6(String str, List list, Bundle bundle, YcaGN ycaGN) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeTypedList(list);
        VaiTyLF.eLbhX59K(parcelM8rcW6, bundle);
        parcelM8rcW6.writeStrongBinder(ycaGN);
        ouycaSm(8, parcelM8rcW6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // arfdww15.O0DWnU
    public final void wzitIAJ8(String str, YcaGN ycaGN) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        ClassLoader classLoader = VaiTyLF.eszJ2B0a;
        parcelM8rcW6.writeStrongBinder(ycaGN);
        ouycaSm(6, parcelM8rcW6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // arfdww15.O0DWnU
    public final void xAepMXB(String str, int i10, Bundle bundle, YcaGN ycaGN) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeInt(i10);
        VaiTyLF.eLbhX59K(parcelM8rcW6, bundle);
        parcelM8rcW6.writeStrongBinder(ycaGN);
        ouycaSm(4, parcelM8rcW6);
    }
}
