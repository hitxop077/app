package ce98vs;

import android.os.Bundle;
import android.os.Parcel;
import com.google.common.collect.UhFXwfhx;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public UhFXwfhx eszJ2B0a(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return t3jmd7k.RFQ3AA8.aXYSYCVY(AAnYcst.qLTwSRg, (ArrayList) t3jmd7k.MY3jR.ivfTYNl(bundle.getParcelableArrayList("c")));
    }
}
