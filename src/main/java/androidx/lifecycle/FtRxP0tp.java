package androidx.lifecycle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FtRxP0tp {
    public static KpPYc30 aXYSYCVY(Fragment fragment, KpPYc30.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 == null) {
            rfq3aa8 = fragment.getDefaultViewModelProviderFactory();
        }
        return new KpPYc30(fragment.getViewModelStore(), rfq3aa8);
    }

    public static KpPYc30 eLbhX59K(FragmentActivity fragmentActivity) {
        return new KpPYc30(fragmentActivity);
    }

    public static KpPYc30 eszJ2B0a(Fragment fragment) {
        return new KpPYc30(fragment);
    }

    public static KpPYc30 zDWsfFRp(FragmentActivity fragmentActivity, KpPYc30.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 == null) {
            rfq3aa8 = fragmentActivity.getDefaultViewModelProviderFactory();
        }
        return new KpPYc30(fragmentActivity.getViewModelStore(), rfq3aa8);
    }
}
