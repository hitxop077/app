package p239ho;

import Mj.UpiSinglePspBankAccount;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UjGBKKw;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class XbU7b extends UjGBKKw {
    public final List njNibPNp;
    public boolean vo5p9AUA;

    public XbU7b(FragmentManager fragmentManager, List list, boolean z10) {
        super(fragmentManager);
        this.njNibPNp = list;
        this.vo5p9AUA = z10;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        List list = this.njNibPNp;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.fragment.app.UjGBKKw
    public Fragment getItem(int i10) {
        return net.one97.paytm.upi.onboarding.profile.view.XbU7b.wPmIc((UpiSinglePspBankAccount) this.njNibPNp.get(i10), this.vo5p9AUA);
    }

    public void ivfTYNl(boolean z10) {
        this.vo5p9AUA = z10;
    }
}
