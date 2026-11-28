package net.one97.paytm.homepage.utils;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.fragment.SFHomeFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b {
    public static WeakReference aXYSYCVY;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final int eLbhX59K = 8;

    public final boolean aXYSYCVY() {
        SFHomeFragment sFHomeFragment;
        SFHomeFragment sFHomeFragment2;
        WeakReference weakReference = aXYSYCVY;
        if (weakReference == null || (sFHomeFragment = (SFHomeFragment) weakReference.get()) == null || !sFHomeFragment.isAdded()) {
            return false;
        }
        WeakReference weakReference2 = aXYSYCVY;
        return ((weakReference2 == null || (sFHomeFragment2 = (SFHomeFragment) weakReference2.get()) == null) ? null : sFHomeFragment2.getActivity()) != null;
    }

    public final void eLbhX59K(String str, boolean z10) {
        SFHomeFragment sFHomeFragment;
        WeakReference weakReference = aXYSYCVY;
        if (weakReference == null || (sFHomeFragment = (SFHomeFragment) weakReference.get()) == null) {
            return;
        }
        sFHomeFragment.ngrMjD(str, z10);
    }

    public final Nd.Lx1jI eszJ2B0a(String txnId) {
        SFHomeFragment sFHomeFragment;
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        WeakReference weakReference = aXYSYCVY;
        if (weakReference == null || (sFHomeFragment = (SFHomeFragment) weakReference.get()) == null) {
            return null;
        }
        return sFHomeFragment.lKnpM7O(txnId);
    }

    public final void ivfTYNl() {
        aXYSYCVY = null;
    }

    public final void zDWsfFRp(SFHomeFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        aXYSYCVY = new WeakReference(fragment);
    }
}
