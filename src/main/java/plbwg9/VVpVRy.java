package plbwg9;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy {
    public final U080F.AAnYcst aXYSYCVY;
    public final Map eszJ2B0a = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public final class AAnYcst implements VI3TfJlk {
        public final FragmentManager eszJ2B0a;

        public AAnYcst(FragmentManager fragmentManager) {
            this.eszJ2B0a = fragmentManager;
        }

        public final void aXYSYCVY(FragmentManager fragmentManager, Set set) {
            List listOG3PNj = fragmentManager.oG3PNj();
            int size = listOG3PNj.size();
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = (Fragment) listOG3PNj.get(i10);
                aXYSYCVY(fragment.getChildFragmentManager(), set);
                com.bumptech.glide.VVpVRy vVpVRyEszJ2B0a = VVpVRy.this.eszJ2B0a(fragment.getLifecycle());
                if (vVpVRyEszJ2B0a != null) {
                    set.add(vVpVRyEszJ2B0a);
                }
            }
        }

        @Override // plbwg9.VI3TfJlk
        public Set eszJ2B0a() {
            HashSet hashSet = new HashSet();
            aXYSYCVY(this.eszJ2B0a, hashSet);
            return hashSet;
        }
    }

    public VVpVRy(U080F.AAnYcst aAnYcst) {
        this.aXYSYCVY = aAnYcst;
    }

    public com.bumptech.glide.VVpVRy aXYSYCVY(Context context, com.bumptech.glide.RFQ3AA8 rfq3aa8, androidx.lifecycle.VI3TfJlk vI3TfJlk, FragmentManager fragmentManager, boolean z10) {
        wjvz9nzo.Bv3FS.aXYSYCVY();
        com.bumptech.glide.VVpVRy vVpVRyEszJ2B0a = eszJ2B0a(vI3TfJlk);
        if (vVpVRyEszJ2B0a != null) {
            return vVpVRyEszJ2B0a;
        }
        Lx1jI lx1jI = new Lx1jI(vI3TfJlk);
        com.bumptech.glide.VVpVRy vVpVRyEszJ2B0a2 = this.aXYSYCVY.eszJ2B0a(rfq3aa8, lx1jI, new AAnYcst(fragmentManager), context);
        this.eszJ2B0a.put(vI3TfJlk, vVpVRyEszJ2B0a2);
        lx1jI.aXYSYCVY(new MY3jR(vI3TfJlk));
        if (z10) {
            vVpVRyEszJ2B0a2.onStart();
        }
        return vVpVRyEszJ2B0a2;
    }

    public com.bumptech.glide.VVpVRy eszJ2B0a(androidx.lifecycle.VI3TfJlk vI3TfJlk) {
        wjvz9nzo.Bv3FS.aXYSYCVY();
        return (com.bumptech.glide.VVpVRy) this.eszJ2B0a.get(vI3TfJlk);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class MY3jR implements Bv3FS {
        public final /* synthetic */ androidx.lifecycle.VI3TfJlk njNibPNp;

        public MY3jR(androidx.lifecycle.VI3TfJlk vI3TfJlk) {
            this.njNibPNp = vI3TfJlk;
        }

        @Override // plbwg9.Bv3FS
        public void onDestroy() {
            VVpVRy.this.eszJ2B0a.remove(this.njNibPNp);
        }

        @Override // plbwg9.Bv3FS
        public void onStart() {
        }

        @Override // plbwg9.Bv3FS
        public void onStop() {
        }
    }
}
