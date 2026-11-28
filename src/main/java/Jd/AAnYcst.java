package Jd;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.AfGFIA;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.List;
import net.one97.paytm.homepage.fragment.Lx1jI;
import net.one97.paytm.homepage.fragment.SFHomeFragment;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AAnYcst extends AfGFIA {
    public Lx1jI gmzPK;
    public final List njNibPNp;
    public SFHomeFragment vo5p9AUA;

    public AAnYcst(FragmentManager fragmentManager, Context context, List list) {
        super(fragmentManager, 1);
        this.njNibPNp = list;
    }

    public Lx1jI dUI84() {
        return this.gmzPK;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        List list = this.njNibPNp;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.fragment.app.AfGFIA
    public Fragment getItem(int i10) {
        Fragment fragment = (Fragment) this.njNibPNp.get(i10);
        if (fragment instanceof SFHomeFragment) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(SFConstants.IS_PREWARMING_INITIALISED, true);
            bundle.putInt(SFConstants.HOME_FRAGMENT_POSITION, -1);
            fragment.setArguments(bundle);
            SFHomeFragment sFHomeFragment = (SFHomeFragment) fragment;
            this.vo5p9AUA = sFHomeFragment;
            sFHomeFragment.catQJwg(new net.one97.paytm.homepage.applaunch.AAnYcst());
        }
        if (fragment instanceof Lx1jI) {
            fragment.setArguments(new Bundle());
            Lx1jI lx1jI = (Lx1jI) fragment;
            this.gmzPK = lx1jI;
            lx1jI.catQJwg(new net.one97.paytm.homepage.applaunch.AAnYcst());
        }
        return fragment;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public CharSequence getPageTitle(int i10) {
        return this.njNibPNp.get(i10) instanceof SFHomeFragment ? "sf_home_fragment" : super.getPageTitle(i10);
    }

    public SFHomeFragment osx7Pl0E() {
        return this.vo5p9AUA;
    }
}
