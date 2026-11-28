package p300jo;

import Mj.UpiMultiPspBankAccount;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.SFMiYa;
import p688wj.GU39Hcg;
import p688wj.HicDZW;
import p688wj.N1vNRFSd;
import p688wj.O5Z56VT6;
import p688wj.RFQ3AA8;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst extends RecyclerView.GU39Hcg {
    public int gmzPK;
    public final String njNibPNp;
    public List vo5p9AUA;
    public boolean xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Boolean.valueOf(Intrinsics.areEqual(UpiGTMLoader.pv6OM().nhkrxQ(), ((UpiMultiPspBankAccount) obj).getIfsc())), Boolean.valueOf(Intrinsics.areEqual(UpiGTMLoader.pv6OM().nhkrxQ(), ((UpiMultiPspBankAccount) obj2).getIfsc())));
        }
    }

    public AAnYcst(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.njNibPNp = source;
        this.vo5p9AUA = CollectionsKt.emptyList();
        this.zYD7SXW6 = -1;
    }

    public static final void q1ORKN(AAnYcst aAnYcst, int i10, View view) {
        if (UpiGTMLoader.pv6OM().oZ7qYn() && StringsKt.equals(UpiGTMLoader.pv6OM().nhkrxQ(), ((UpiMultiPspBankAccount) aAnYcst.vo5p9AUA.get(i10)).getIfsc(), true)) {
            return;
        }
        int i11 = aAnYcst.gmzPK;
        aAnYcst.gmzPK = i10;
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        Context applicationContext = QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        O5Z56VT6.zDWsfFRp(o5z56vt6, applicationContext, HicDZW.LOCAL, GU39Hcg.ClickEvent, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new RFQ3AA8("bankCard", "action: set radio button"), null, 64, null);
        int i12 = aAnYcst.gmzPK;
        if (i12 != -1) {
            aAnYcst.notifyItemChanged(i12);
        }
        if (i11 != -1) {
            aAnYcst.notifyItemChanged(i11);
        }
        Context applicationContext2 = QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext();
        String str = aAnYcst.njNibPNp;
        String strValueOf = String.valueOf(aAnYcst.getItemCount());
        String strValueOf2 = String.valueOf(i10 + 1);
        String name = aAnYcst.zPJpxWz().getName();
        if (name == null) {
            name = "";
        }
        Qq2TyU2J.ivfTYNl(applicationContext2, "change_primary_bank_bottom_sheet", Ac.RFQ3AA8.GTM_EVENT_ACTION_BANK_SELECTED, CollectionsKt.arrayListOf(str, strValueOf, strValueOf2, name), "", "/change_primary_bank_bottom_sheet", "");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    public final int getSelectedPosition() {
        return this.gmzPK;
    }

    public final List mTWLV(List list) {
        List listEmptyList = CollectionsKt.emptyList();
        if (!UpiGTMLoader.pv6OM().oZ7qYn()) {
            return listEmptyList;
        }
        List<UpiMultiPspBankAccount> listSortedWith = CollectionsKt.sortedWith(list, new MY3jR());
        for (UpiMultiPspBankAccount upiMultiPspBankAccount : listSortedWith) {
            if (StringsKt.equals$default(upiMultiPspBankAccount.getIfsc(), UpiGTMLoader.pv6OM().nhkrxQ(), false, 2, null) && Intrinsics.areEqual(upiMultiPspBankAccount.isPrimary(), Boolean.TRUE)) {
                this.xINpNt2d = true;
            }
        }
        return listSortedWith;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(RFQ3AA8 holder, final int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.n84TFkA9((UpiMultiPspBankAccount) this.vo5p9AUA.get(i10), i10 == this.gmzPK, i10 != this.vo5p9AUA.size() - 1, this.xINpNt2d);
        holder.bsO5Vo().getRoot().setOnClickListener(new View.OnClickListener() { // from class: jo.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AAnYcst.q1ORKN(this.njNibPNp, i10, view);
            }
        });
    }

    public final void rJCQt16(List upiPluginBankAccountList, int i10) {
        Intrinsics.checkNotNullParameter(upiPluginBankAccountList, "upiPluginBankAccountList");
        this.zYD7SXW6 = i10;
        if (UpiGTMLoader.pv6OM().oZ7qYn()) {
            this.vo5p9AUA = mTWLV(upiPluginBankAccountList);
            this.gmzPK = this.xINpNt2d ? -1 : 0;
        } else {
            this.vo5p9AUA = upiPluginBankAccountList;
            this.gmzPK = 0;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public RFQ3AA8 onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(SFMiYa.upi_layout_item_set_primary_bank, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new RFQ3AA8(viewInflate);
    }

    public final UpiMultiPspBankAccount zPJpxWz() {
        if (!UpiGTMLoader.pv6OM().oZ7qYn()) {
            return (UpiMultiPspBankAccount) this.vo5p9AUA.get(this.gmzPK);
        }
        List list = this.vo5p9AUA;
        int size = this.gmzPK;
        if (size == -1) {
            size = list.size() - 1;
        }
        return (UpiMultiPspBankAccount) list.get(size);
    }
}
