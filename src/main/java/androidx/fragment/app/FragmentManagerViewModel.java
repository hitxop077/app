package androidx.fragment.app;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.Q5YIo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
final class FragmentManagerViewModel extends Q5YIo {
    public static final KpPYc30.RFQ3AA8 pz7TsV = new MY3jR();
    public final boolean zYD7SXW6;
    public final HashMap njNibPNp = new HashMap();
    public final HashMap vo5p9AUA = new HashMap();
    public final HashMap gmzPK = new HashMap();
    public boolean xINpNt2d = false;
    public boolean fdmP9GD = false;
    public boolean vskcqLTQ = false;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements KpPYc30.RFQ3AA8 {
        @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
        public Q5YIo create(Class cls) {
            return new FragmentManagerViewModel(true);
        }
    }

    public FragmentManagerViewModel(boolean z10) {
        this.zYD7SXW6 = z10;
    }

    public static FragmentManagerViewModel ueK9oLv(PNhZ1c pNhZ1c) {
        return (FragmentManagerViewModel) new KpPYc30(pNhZ1c, pz7TsV).eszJ2B0a(FragmentManagerViewModel.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && FragmentManagerViewModel.class == obj.getClass()) {
            FragmentManagerViewModel fragmentManagerViewModel = (FragmentManagerViewModel) obj;
            if (this.njNibPNp.equals(fragmentManagerViewModel.njNibPNp) && this.vo5p9AUA.equals(fragmentManagerViewModel.vo5p9AUA) && this.gmzPK.equals(fragmentManagerViewModel.gmzPK)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.njNibPNp.hashCode() * 31) + this.vo5p9AUA.hashCode()) * 31) + this.gmzPK.hashCode();
    }

    public void hdY4U1I(Fragment fragment) {
        if (this.vskcqLTQ) {
            FragmentManager.sxIF4R1(2);
        } else {
            if (this.njNibPNp.containsKey(fragment.mWho)) {
                return;
            }
            this.njNibPNp.put(fragment.mWho, fragment);
            if (FragmentManager.sxIF4R1(2)) {
                fragment.toString();
            }
        }
    }

    public void hk3cm(Fragment fragment) {
        if (this.vskcqLTQ) {
            FragmentManager.sxIF4R1(2);
        } else {
            if (this.njNibPNp.remove(fragment.mWho) == null || !FragmentManager.sxIF4R1(2)) {
                return;
            }
            fragment.toString();
        }
    }

    public PNhZ1c i8UtiT(Fragment fragment) {
        PNhZ1c pNhZ1c = (PNhZ1c) this.gmzPK.get(fragment.mWho);
        if (pNhZ1c != null) {
            return pNhZ1c;
        }
        PNhZ1c pNhZ1c2 = new PNhZ1c();
        this.gmzPK.put(fragment.mWho, pNhZ1c2);
        return pNhZ1c2;
    }

    public final void mdZSo(String str, boolean z10) {
        FragmentManagerViewModel fragmentManagerViewModel = (FragmentManagerViewModel) this.vo5p9AUA.get(str);
        if (fragmentManagerViewModel != null) {
            if (z10) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(fragmentManagerViewModel.vo5p9AUA.keySet());
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    fragmentManagerViewModel.wsnPLH((String) it2.next(), true);
                }
            }
            fragmentManagerViewModel.onCleared();
            this.vo5p9AUA.remove(str);
        }
        PNhZ1c pNhZ1c = (PNhZ1c) this.gmzPK.get(str);
        if (pNhZ1c != null) {
            pNhZ1c.eszJ2B0a();
            this.gmzPK.remove(str);
        }
    }

    public FragmentManagerViewModel n40GqHTQ(Fragment fragment) {
        FragmentManagerViewModel fragmentManagerViewModel = (FragmentManagerViewModel) this.vo5p9AUA.get(fragment.mWho);
        if (fragmentManagerViewModel != null) {
            return fragmentManagerViewModel;
        }
        FragmentManagerViewModel fragmentManagerViewModel2 = new FragmentManagerViewModel(this.zYD7SXW6);
        this.vo5p9AUA.put(fragment.mWho, fragmentManagerViewModel2);
        return fragmentManagerViewModel2;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        if (FragmentManager.sxIF4R1(3)) {
            toString();
        }
        this.xINpNt2d = true;
    }

    public void p5ixf7A(boolean z10) {
        this.vskcqLTQ = z10;
    }

    public Fragment pRC4y(String str) {
        return (Fragment) this.njNibPNp.get(str);
    }

    public boolean pYrsb(Fragment fragment) {
        if (this.njNibPNp.containsKey(fragment.mWho)) {
            return this.zYD7SXW6 ? this.xINpNt2d : !this.fdmP9GD;
        }
        return true;
    }

    public void q621agW(Fragment fragment, boolean z10) {
        if (FragmentManager.sxIF4R1(3)) {
            Objects.toString(fragment);
        }
        mdZSo(fragment.mWho, z10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator it2 = this.njNibPNp.values().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator it3 = this.vo5p9AUA.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append((String) it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator it4 = this.gmzPK.keySet().iterator();
        while (it4.hasNext()) {
            sb2.append((String) it4.next());
            if (it4.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public Collection vY04b() {
        return new ArrayList(this.njNibPNp.values());
    }

    public boolean vZ7b2() {
        return this.xINpNt2d;
    }

    public void wsnPLH(String str, boolean z10) {
        FragmentManager.sxIF4R1(3);
        mdZSo(str, z10);
    }
}
