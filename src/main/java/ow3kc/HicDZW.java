package ow3kc;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.common.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends com.google.android.gms.internal.common.MY3jR implements IInterface {
    public HicDZW(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final i19vi2zz.AAnYcst ahxwvx7(i19vi2zz.AAnYcst aAnYcst, String str, int i10, i19vi2zz.AAnYcst aAnYcst2) {
        Parcel parcelOuycaSm = ouycaSm();
        U080F.zDWsfFRp(parcelOuycaSm, aAnYcst);
        parcelOuycaSm.writeString(str);
        parcelOuycaSm.writeInt(i10);
        U080F.zDWsfFRp(parcelOuycaSm, aAnYcst2);
        Parcel parcelM8rcW6 = m8rcW6(3, parcelOuycaSm);
        i19vi2zz.AAnYcst aAnYcstOuycaSm = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcelM8rcW6.readStrongBinder());
        parcelM8rcW6.recycle();
        return aAnYcstOuycaSm;
    }

    public final i19vi2zz.AAnYcst jcL6PiUV(i19vi2zz.AAnYcst aAnYcst, String str, int i10, i19vi2zz.AAnYcst aAnYcst2) {
        Parcel parcelOuycaSm = ouycaSm();
        U080F.zDWsfFRp(parcelOuycaSm, aAnYcst);
        parcelOuycaSm.writeString(str);
        parcelOuycaSm.writeInt(i10);
        U080F.zDWsfFRp(parcelOuycaSm, aAnYcst2);
        Parcel parcelM8rcW6 = m8rcW6(2, parcelOuycaSm);
        i19vi2zz.AAnYcst aAnYcstOuycaSm = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcelM8rcW6.readStrongBinder());
        parcelM8rcW6.recycle();
        return aAnYcstOuycaSm;
    }
}
