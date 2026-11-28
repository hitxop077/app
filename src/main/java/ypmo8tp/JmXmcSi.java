package ypmo8tp;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JmXmcSi {
    public static final Object eszJ2B0a = new Object();
    public static final Object aXYSYCVY = new Object();

    public static Bundle aXYSYCVY(PGzD6265 pGzD6265) {
        new Bundle();
        throw null;
    }

    public static Bundle[] eLbhX59K(PGzD6265[] pGzD6265Arr) {
        if (pGzD6265Arr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[pGzD6265Arr.length];
        for (int i10 = 0; i10 < pGzD6265Arr.length; i10++) {
            PGzD6265 pGzD6265 = pGzD6265Arr[i10];
            bundleArr[i10] = aXYSYCVY(null);
        }
        return bundleArr;
    }

    public static Bundle eszJ2B0a(O5Z56VT6.MY3jR mY3jR) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatZDWsfFRp = mY3jR.zDWsfFRp();
        bundle.putInt(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, iconCompatZDWsfFRp != null ? iconCompatZDWsfFRp.uTIfLNK0() : 0);
        bundle.putCharSequence("title", mY3jR.oZ7qYn());
        bundle.putParcelable("actionIntent", mY3jR.eszJ2B0a());
        Bundle bundle2 = mY3jR.eLbhX59K() != null ? new Bundle(mY3jR.eLbhX59K()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", mY3jR.aXYSYCVY());
        bundle.putBundle(p497q7.SFMiYa.EXTRAS, bundle2);
        bundle.putParcelableArray("remoteInputs", eLbhX59K(mY3jR.ivfTYNl()));
        bundle.putBoolean("showsUserInterface", mY3jR.dUI84());
        bundle.putInt("semanticAction", mY3jR.osx7Pl0E());
        return bundle;
    }
}
