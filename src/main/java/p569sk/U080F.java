package p569sk;

import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import p394mp.Gyx10a;
import p394mp.SFMiYa;
import p394mp.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class U080F extends RecyclerView.GU39Hcg {
    public final int fdmP9GD;
    public int gmzPK;
    public final Lx1jI njNibPNp;
    public boolean pz7TsV;
    public List vo5p9AUA;
    public final int vskcqLTQ;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    public U080F(Lx1jI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
        this.xINpNt2d = 3;
        this.fdmP9GD = 1;
        this.vskcqLTQ = 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = null;
        if (UpiGTMLoader.pv6OM().dNE3s()) {
            List list2 = this.vo5p9AUA;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankList");
            } else {
                list = list2;
            }
            return list.size() + 2;
        }
        List list3 = this.vo5p9AUA;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
        } else {
            list = list3;
        }
        return list.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        List list = this.vo5p9AUA;
        List list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            list = null;
        }
        if (i10 == list.size()) {
            return this.fdmP9GD;
        }
        List list3 = this.vo5p9AUA;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            list3 = null;
        }
        if (i10 == list3.size() + 1) {
            return this.vskcqLTQ;
        }
        List list4 = this.vo5p9AUA;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            list4 = null;
        }
        if (Intrinsics.areEqual(((UpiSinglePspBankAccount) list4.get(i10)).getAccountType(), "CREDIT")) {
            return this.xINpNt2d;
        }
        List list5 = this.vo5p9AUA;
        if (list5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
        } else {
            list2 = list5;
        }
        if (Intrinsics.areEqual(((UpiSinglePspBankAccount) list2.get(i10)).getAccountType(), "CREDIT")) {
            return -1;
        }
        return this.zYD7SXW6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List list = null;
        if (holder instanceof JQAVH) {
            JQAVH jqavh = (JQAVH) holder;
            List list2 = this.vo5p9AUA;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankList");
                list2 = null;
            }
            UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) list2.get(i10);
            List list3 = this.vo5p9AUA;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankList");
            } else {
                list = list3;
            }
            jqavh.c1pvtY(upiSinglePspBankAccount, list.size() == 1);
            return;
        }
        if (!(holder instanceof XbU7b)) {
            if (holder instanceof AAnYcst) {
                ((AAnYcst) holder).bind();
                return;
            } else {
                if ((holder instanceof SFMiYa) && UpiGTMLoader.pv6OM().dNE3s()) {
                    ((SFMiYa) holder).sMxPLer(this.pz7TsV);
                    return;
                }
                return;
            }
        }
        XbU7b xbU7b = (XbU7b) holder;
        List list4 = this.vo5p9AUA;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            list4 = null;
        }
        UpiSinglePspBankAccount upiSinglePspBankAccount2 = (UpiSinglePspBankAccount) list4.get(i10);
        List list5 = this.vo5p9AUA;
        if (list5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
        } else {
            list = list5;
        }
        xbU7b.eTQUrp(upiSinglePspBankAccount2, list.size() == 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == this.fdmP9GD) {
            SFMiYa sFMiYaELbhX59K = SFMiYa.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(sFMiYaELbhX59K, "inflate(...)");
            return new AAnYcst(sFMiYaELbhX59K, this.njNibPNp);
        }
        if (i10 == this.vskcqLTQ) {
            Gyx10a gyx10aELbhX59K = Gyx10a.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(gyx10aELbhX59K, "inflate(...)");
            return new SFMiYa(gyx10aELbhX59K, this.njNibPNp);
        }
        if (i10 != this.xINpNt2d) {
            VI3TfJlk vI3TfJlkELbhX59K = VI3TfJlk.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(vI3TfJlkELbhX59K, "inflate(...)");
            return new XbU7b(vI3TfJlkELbhX59K, this.njNibPNp, this.gmzPK);
        }
        p394mp.U080F u080fELbhX59K = p394mp.U080F.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(u080fELbhX59K, "inflate(...)");
        Lx1jI lx1jI = this.njNibPNp;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new JQAVH(u080fELbhX59K, lx1jI, context);
    }

    public final void rjljd6i(List upiPluginBankAccountList) {
        Intrinsics.checkNotNullParameter(upiPluginBankAccountList, "upiPluginBankAccountList");
        List list = upiPluginBankAccountList;
        int i10 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!Intrinsics.areEqual(((UpiSinglePspBankAccount) it2.next()).getAccountType(), "CREDIT") && (i10 = i10 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        this.gmzPK = i10;
        this.vo5p9AUA = upiPluginBankAccountList;
        notifyDataSetChanged();
    }

    public final void zPJpxWz(boolean z10) {
        this.pz7TsV = z10;
        List list = this.vo5p9AUA;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            list = null;
        }
        notifyItemChanged(list.size() + 1);
    }
}
