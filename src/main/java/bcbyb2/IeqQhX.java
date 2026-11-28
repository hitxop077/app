package bcbyb2;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzak;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzok;
import com.google.android.gms.measurement.internal.zzp;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class IeqQhX extends com.google.android.gms.internal.measurement.ZnYtB8l implements Rdh1Vb {
    public IeqQhX() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.ZnYtB8l
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 1:
                zzbh zzbhVar = (zzbh) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzbh.CREATOR);
                zzp zzpVar = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                htsFy(zzbhVar, zzpVar);
                parcel2.writeNoException();
                return true;
            case 2:
                zzok zzokVar = (zzok) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzok.CREATOR);
                zzp zzpVar2 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                o2Yc6s8(zzokVar, zzpVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            default:
                return false;
            case 4:
                zzp zzpVar3 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                vY04b(zzpVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                zzbh zzbhVar2 = (zzbh) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzbh.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                oqgjooY(zzbhVar2, string, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                zzp zzpVar4 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                cS1hSU(zzpVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                zzp zzpVar5 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                boolean zOZ7qYn = com.google.android.gms.internal.measurement.VX4rr.oZ7qYn(parcel);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                List listMyMyVU = myMyVU(zzpVar5, zOZ7qYn);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMyMyVU);
                return true;
            case 9:
                zzbh zzbhVar3 = (zzbh) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzbh.CREATOR);
                String string3 = parcel.readString();
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                byte[] bArrQ621agW = q621agW(zzbhVar3, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrQ621agW);
                return true;
            case 10:
                long j10 = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                sVizei(j10, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case 11:
                zzp zzpVar6 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                String strKHUok5hr = kHUok5hr(zzpVar6);
                parcel2.writeNoException();
                parcel2.writeString(strKHUok5hr);
                break;
            case 12:
                zzaf zzafVar = (zzaf) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzaf.CREATOR);
                zzp zzpVar7 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                pXVfQS(zzafVar, zzpVar7);
                parcel2.writeNoException();
                break;
            case 13:
                zzaf zzafVar2 = (zzaf) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzaf.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                mO2eijT(zzafVar2);
                parcel2.writeNoException();
                break;
            case 14:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zOZ7qYn2 = com.google.android.gms.internal.measurement.VX4rr.oZ7qYn(parcel);
                zzp zzpVar8 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                List listRJZoEBN = rJZoEBN(string7, string8, zOZ7qYn2, zzpVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listRJZoEBN);
                break;
            case 15:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                boolean zOZ7qYn3 = com.google.android.gms.internal.measurement.VX4rr.oZ7qYn(parcel);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                List listMK94T = mK94T(string9, string10, string11, zOZ7qYn3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMK94T);
                break;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                zzp zzpVar9 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                List listSMxPLer = sMxPLer(string12, string13, zzpVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listSMxPLer);
                break;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                List listRrOpSI = rrOpSI(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listRrOpSI);
                break;
            case 18:
                zzp zzpVar10 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                i8UtiT(zzpVar10);
                parcel2.writeNoException();
                break;
            case 19:
                Bundle bundle = (Bundle) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                zzp zzpVar11 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                hdY4U1I(bundle, zzpVar11);
                parcel2.writeNoException();
                break;
            case 20:
                zzp zzpVar12 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                nTsRtF9(zzpVar12);
                parcel2.writeNoException();
                break;
            case 21:
                zzp zzpVar13 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                zzak zzakVarPYrsb = pYrsb(zzpVar13);
                parcel2.writeNoException();
                com.google.android.gms.internal.measurement.VX4rr.dUI84(parcel2, zzakVarPYrsb);
                break;
            case 24:
                zzp zzpVar14 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                Bundle bundle2 = (Bundle) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                List listM7KrVcu = m7KrVcu(zzpVar14, bundle2);
                parcel2.writeNoException();
                parcel2.writeTypedList(listM7KrVcu);
                break;
            case 25:
                zzp zzpVar15 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                lJEvO(zzpVar15);
                parcel2.writeNoException();
                break;
            case 26:
                zzp zzpVar16 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                uGNMI(zzpVar16);
                parcel2.writeNoException();
                break;
            case 27:
                zzp zzpVar17 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                wsnPLH(zzpVar17);
                parcel2.writeNoException();
                break;
            case 28:
                Bundle bundle3 = (Bundle) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                zzp zzpVar18 = (zzp) com.google.android.gms.internal.measurement.VX4rr.eszJ2B0a(parcel, zzp.CREATOR);
                com.google.android.gms.internal.measurement.VX4rr.osx7Pl0E(parcel);
                zY0gbzI(bundle3, zzpVar18);
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
