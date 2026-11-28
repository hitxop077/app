package ce98vs;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public byte[] eszJ2B0a(List list) {
        ArrayList<? extends Parcelable> arrayListDUI84 = t3jmd7k.RFQ3AA8.dUI84(list);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayListDUI84);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
