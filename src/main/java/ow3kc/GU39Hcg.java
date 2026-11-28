package ow3kc;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.common.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends com.google.android.gms.internal.common.MY3jR implements IInterface {
    public GU39Hcg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int aJzbOa5L() {
        Parcel parcelM8rcW6 = m8rcW6(6, ouycaSm());
        int i10 = parcelM8rcW6.readInt();
        parcelM8rcW6.recycle();
        return i10;
    }

    public final int ahxwvx7(i19vi2zz.AAnYcst aAnYcst, String str, boolean z10) {
        Parcel parcelOuycaSm = ouycaSm();
        U080F.zDWsfFRp(parcelOuycaSm, aAnYcst);
        parcelOuycaSm.writeString(str);
        parcelOuycaSm.writeInt(z10 ? 1 : 0);
        Parcel parcelM8rcW6 = m8rcW6(3, parcelOuycaSm);
        int i10 = parcelM8rcW6.readInt();
        parcelM8rcW6.recycle();
        return i10;
    }

    public final i19vi2zz.AAnYcst jcL6PiUV(i19vi2zz.AAnYcst aAnYcst, String str, int i10) {
        Parcel parcelOuycaSm = ouycaSm();
        U080F.zDWsfFRp(parcelOuycaSm, aAnYcst);
        parcelOuycaSm.writeString(str);
        parcelOuycaSm.writeInt(i10);
        Parcel parcelM8rcW6 = m8rcW6(2, parcelOuycaSm);
        i19vi2zz.AAnYcst aAnYcstOuycaSm = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcelM8rcW6.readStrongBinder());
        parcelM8rcW6.recycle();
        return aAnYcstOuycaSm;
    }

    public final int mbqfW(i19vi2zz.AAnYcst aAnYcst, String str, boolean z10) {
        Parcel parcelOuycaSm = ouycaSm();
        U080F.zDWsfFRp(parcelOuycaSm, aAnYcst);
        parcelOuycaSm.writeString(str);
        parcelOuycaSm.writeInt(z10 ? 1 : 0);
        Parcel parcelM8rcW6 = m8rcW6(5, parcelOuycaSm);
        int i10 = parcelM8rcW6.readInt();
        parcelM8rcW6.recycle();
        return i10;
    }

    public final i19vi2zz.AAnYcst mnnFu(i19vi2zz.AAnYcst aAnYcst, String str, int i10) {
        Parcel parcelOuycaSm = ouycaSm();
        U080F.zDWsfFRp(parcelOuycaSm, aAnYcst);
        parcelOuycaSm.writeString(str);
        parcelOuycaSm.writeInt(i10);
        Parcel parcelM8rcW6 = m8rcW6(4, parcelOuycaSm);
        i19vi2zz.AAnYcst aAnYcstOuycaSm = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcelM8rcW6.readStrongBinder());
        parcelM8rcW6.recycle();
        return aAnYcstOuycaSm;
    }

    public final i19vi2zz.AAnYcst mpAwBV(i19vi2zz.AAnYcst aAnYcst, String str, int i10, i19vi2zz.AAnYcst aAnYcst2) {
        Parcel parcelOuycaSm = ouycaSm();
        U080F.zDWsfFRp(parcelOuycaSm, aAnYcst);
        parcelOuycaSm.writeString(str);
        parcelOuycaSm.writeInt(i10);
        U080F.zDWsfFRp(parcelOuycaSm, aAnYcst2);
        Parcel parcelM8rcW6 = m8rcW6(8, parcelOuycaSm);
        i19vi2zz.AAnYcst aAnYcstOuycaSm = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcelM8rcW6.readStrongBinder());
        parcelM8rcW6.recycle();
        return aAnYcstOuycaSm;
    }

    public final i19vi2zz.AAnYcst ygu2r(i19vi2zz.AAnYcst aAnYcst, String str, boolean z10, long j10) {
        Parcel parcelOuycaSm = ouycaSm();
        U080F.zDWsfFRp(parcelOuycaSm, aAnYcst);
        parcelOuycaSm.writeString(str);
        parcelOuycaSm.writeInt(z10 ? 1 : 0);
        parcelOuycaSm.writeLong(j10);
        Parcel parcelM8rcW6 = m8rcW6(7, parcelOuycaSm);
        i19vi2zz.AAnYcst aAnYcstOuycaSm = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcelM8rcW6.readStrongBinder());
        parcelM8rcW6.recycle();
        return aAnYcstOuycaSm;
    }
}
