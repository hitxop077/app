package Cl;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UjGBKKw;
import com.google.android.material.tabs.TabLayout;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.CJRItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR extends UjGBKKw {
    public HashMap fdmP9GD;
    public final List gmzPK;
    public final Activity njNibPNp;
    public final FragmentManager vo5p9AUA;
    public final HashMap vskcqLTQ;
    public final TabLayout xINpNt2d;
    public final Ml.AAnYcst zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(Activity context, FragmentManager fragmentManager, List tabsList, Ml.AAnYcst fragmentHelper, TabLayout tabLayout) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(tabsList, "tabsList");
        Intrinsics.checkNotNullParameter(fragmentHelper, "fragmentHelper");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        this.njNibPNp = context;
        this.vo5p9AUA = fragmentManager;
        this.gmzPK = tabsList;
        this.zYD7SXW6 = fragmentHelper;
        this.xINpNt2d = tabLayout;
        this.fdmP9GD = new HashMap();
    }

    @Override // androidx.fragment.app.UjGBKKw, androidx.viewpager.widget.MY3jR
    public void destroyItem(ViewGroup container, int i10, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        return this.gmzPK.size();
    }

    @Override // androidx.fragment.app.UjGBKKw
    public Fragment getItem(int i10) {
        Objects.toString(getPageTitle(i10));
        Fragment fragmentHOK23P5 = this.zYD7SXW6.hOK23P5(Boolean.TRUE, (CJRItem) this.gmzPK.get(i10));
        this.fdmP9GD.put(Integer.valueOf(i10), fragmentHOK23P5);
        HashMap map = this.vskcqLTQ;
        if (map != null) {
        }
        if (this.xINpNt2d.getSelectedTabPosition() != i10) {
            Ll.LNd998w lNd998w = new Ll.LNd998w();
            Bundle bundle = new Bundle();
            bundle.putSerializable("fragment_position", Integer.valueOf(i10));
            lNd998w.setArguments(bundle);
            return lNd998w;
        }
        p451om.AAnYcst aAnYcstN84TFkA9 = p481pm.AAnYcst.eszJ2B0a.n84TFkA9();
        aAnYcstN84TFkA9.eszJ2B0a();
        aAnYcstN84TFkA9.mK94T(p451om.XbU7b.UTILITIES);
        aAnYcstN84TFkA9.mTWLV(((CJRItem) this.gmzPK.get(i10)).getCategoryId());
        CharSequence pageTitle = getPageTitle(i10);
        aAnYcstN84TFkA9.sMxPLer(pageTitle != null ? pageTitle.toString() : null);
        Intrinsics.checkNotNull(fragmentHOK23P5);
        return fragmentHOK23P5;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public CharSequence getPageTitle(int i10) {
        return ((CJRItem) this.gmzPK.get(i10)).getName();
    }

    public final Fragment ivfTYNl(int i10) {
        String str;
        HashMap map = this.vskcqLTQ;
        return (map == null || (str = (String) map.get(Integer.valueOf(i10))) == null) ? (Fragment) this.fdmP9GD.get(Integer.valueOf(i10)) : this.vo5p9AUA.iQPti(str);
    }
}
