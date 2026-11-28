package uted8rvi;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.cast.framework.media.NotificationAction;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa extends dklu2j7.MY3jR implements U080F {
    public SFMiYa(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.cast.framework.media.INotificationActionsProvider");
    }

    @Override // uted8rvi.U080F
    public final int[] ivfTYNl() {
        Parcel parcelOuycaSm = ouycaSm(4, m8rcW6());
        int[] iArrCreateIntArray = parcelOuycaSm.createIntArray();
        parcelOuycaSm.recycle();
        return iArrCreateIntArray;
    }

    @Override // uted8rvi.U080F
    public final List zDWsfFRp() {
        Parcel parcelOuycaSm = ouycaSm(3, m8rcW6());
        ArrayList arrayListCreateTypedArrayList = parcelOuycaSm.createTypedArrayList(NotificationAction.CREATOR);
        parcelOuycaSm.recycle();
        return arrayListCreateTypedArrayList;
    }
}
