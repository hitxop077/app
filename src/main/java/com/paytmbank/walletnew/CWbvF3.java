package com.paytmbank.walletnew;

import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 &2\u00060\u0001j\u0002`\u0002:\u0001'B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B5\b\u0017\u0012*\u0010\t\u001a&\u0012\f\u0012\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0018\u00010\u0005j\u0012\u0012\f\u0012\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0018\u0001`\b¢\u0006\u0004\b\u0003\u0010\nJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR:\u0010\t\u001a&\u0012\f\u0012\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0018\u00010\u0005j\u0012\u0012\f\u0012\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0018\u0001`\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/paytmbank/walletnew/CWbvF3;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "<init>", "()V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/ExtendedTxnInfo;", "Lcom/paytmbank/walletnew/walletlibalias/WalletExtendedTxnInfo;", "Lkotlin/collections/ArrayList;", "extendedTxnInfo", "(Ljava/util/ArrayList;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/recyclerview/widget/RecyclerView;", "njNibPNp", "Landroidx/recyclerview/widget/RecyclerView;", "mRecentHistoryRv", "Landroid/widget/TextView;", "vo5p9AUA", "Landroid/widget/TextView;", "mHeaderTv", "gmzPK", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/Q8PMSc;", "zYD7SXW6", "Lcom/paytmbank/walletnew/Q8PMSc;", "adapter", "xINpNt2d", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CWbvF3 extends OkJT6HP {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ArrayList extendedTxnInfo;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RecyclerView mRecentHistoryRv;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView mHeaderTv;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Q8PMSc adapter;

    public CWbvF3() {
    }

    public static final void lF33E(CWbvF3 cWbvF3, View view) {
        cWbvF3.dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(UpCEL.wallet_pass_dialog_gv_details_list, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(IN53Wicu.data_rv);
        this.mRecentHistoryRv = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        this.adapter = new Q8PMSc();
        this.mHeaderTv = (TextView) view.findViewById(IN53Wicu.header_tv);
        view.findViewById(IN53Wicu.cross_imv).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Ucjw5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CWbvF3.lF33E(this.njNibPNp, view2);
            }
        });
        RecyclerView recyclerView2 = this.mRecentHistoryRv;
        if (recyclerView2 != null) {
            recyclerView2.setFocusable(false);
        }
        RecyclerView recyclerView3 = this.mRecentHistoryRv;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.adapter);
        }
        String giftVoucherTitleNew = PassbookHelper.getImplListener().getGiftVoucherTitleNew(getContext());
        if (giftVoucherTitleNew == null) {
            giftVoucherTitleNew = "";
        }
        TextView textView = this.mHeaderTv;
        if (textView != null) {
            String string = getString(KOcix7AQ.wallet_passbook_no_of);
            ArrayList arrayList = this.extendedTxnInfo;
            Intrinsics.checkNotNull(arrayList);
            textView.setText(string + " " + giftVoucherTitleNew + ": " + arrayList.size());
        }
        if (this.extendedTxnInfo != null) {
            Q8PMSc q8PMSc = this.adapter;
            Intrinsics.checkNotNull(q8PMSc);
            ArrayList arrayList2 = this.extendedTxnInfo;
            Intrinsics.checkNotNull(arrayList2);
            q8PMSc.rjljd6i(arrayList2);
        }
        try {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setBackgroundColor(getResources().getColor(R.color.transparent));
        } catch (Exception unused) {
        }
    }

    public CWbvF3(ArrayList arrayList) {
        this.extendedTxnInfo = arrayList;
    }
}
