package dklu2j7;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class I1KGSb0S extends MY3jR implements UvR31Td {
    public I1KGSb0S(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
    }

    @Override // dklu2j7.UvR31Td
    public final n6gcj6.O5Z56VT6 ceTXybVl(i19vi2zz.AAnYcst aAnYcst, i19vi2zz.AAnYcst aAnYcst2, i19vi2zz.AAnYcst aAnYcst3) {
        Parcel parcelM8rcW6 = m8rcW6();
        JmXmcSi.zDWsfFRp(parcelM8rcW6, aAnYcst);
        JmXmcSi.zDWsfFRp(parcelM8rcW6, aAnYcst2);
        JmXmcSi.zDWsfFRp(parcelM8rcW6, aAnYcst3);
        Parcel parcelOuycaSm = ouycaSm(5, parcelM8rcW6);
        n6gcj6.O5Z56VT6 o5z56vt6OuycaSm = n6gcj6.NUIvmoc.ouycaSm(parcelOuycaSm.readStrongBinder());
        parcelOuycaSm.recycle();
        return o5z56vt6OuycaSm;
    }

    @Override // dklu2j7.UvR31Td
    public final tawlm.HicDZW hOK23P5(i19vi2zz.AAnYcst aAnYcst, tawlm.Lx1jI lx1jI, int i10, int i11, boolean z10, long j10, int i12, int i13, int i14) {
        Parcel parcelM8rcW6 = m8rcW6();
        JmXmcSi.zDWsfFRp(parcelM8rcW6, aAnYcst);
        JmXmcSi.zDWsfFRp(parcelM8rcW6, lx1jI);
        parcelM8rcW6.writeInt(i10);
        parcelM8rcW6.writeInt(i11);
        JmXmcSi.aXYSYCVY(parcelM8rcW6, false);
        parcelM8rcW6.writeLong(2097152L);
        parcelM8rcW6.writeInt(5);
        parcelM8rcW6.writeInt(333);
        parcelM8rcW6.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelOuycaSm = ouycaSm(6, parcelM8rcW6);
        tawlm.HicDZW hicDZWOuycaSm = tawlm.GU39Hcg.ouycaSm(parcelOuycaSm.readStrongBinder());
        parcelOuycaSm.recycle();
        return hicDZWOuycaSm;
    }
}
