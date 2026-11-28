package p298jm;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.VVpVRy;
import java.util.HashMap;
import java.util.Set;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJROrderActionsListView;
import p269io.reactivex.rxjava3.subjects.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public interface RFQ3AA8 {
    void aVvcBYIN();

    void dqdxF(String str);

    void f65E22u();

    void fDw2PHn(HashMap map);

    void gWHlGdCk(String str);

    void gYrer6(Lx1jI lx1jI);

    CJROrderActionsListView getOrderActionClickListener();

    FragmentManager getSupportFragmentManager();

    void gmzPK(CJROrderSummaryViewModel cJROrderSummaryViewModel, CJROrderedCart cJROrderedCart, Bundle bundle);

    VVpVRy jQ1un5PA(CJROrderSummaryViewModel cJROrderSummaryViewModel, CJROrderedCart cJROrderedCart, int i10, View.OnClickListener onClickListener, DialogInterface.OnDismissListener onDismissListener);

    void mHsPVeZ1(DialogInterface dialogInterface, CJROrderSummaryAction cJROrderSummaryAction, DialogInterface.OnDismissListener onDismissListener);

    void mpAwBV(CJROrderedCart cJROrderedCart);

    boolean p9kPGd(String str, LNd998w lNd998w, LNd998w lNd998w2);

    void pGHyP(String str);

    void pYrsb(CJROrderSummaryAction cJROrderSummaryAction, DialogInterface.OnDismissListener onDismissListener);

    void puVo4fuE(String str, String str2);

    void pwNLHN6(CJROrderSummaryViewModel cJROrderSummaryViewModel, CJROrderedCart cJROrderedCart);

    void rJf1uA1G(DialogInterface.OnClickListener onClickListener);

    void rNBr2J6(CJROrderSummaryViewModel cJROrderSummaryViewModel, DialogInterface.OnDismissListener onDismissListener);

    void removeProgressDialog();

    void setBillConsent(CJROrderSummaryAction cJROrderSummaryAction);

    void setupAutoPay(CJROrderSummaryViewModel cJROrderSummaryViewModel, CJROrderedCart cJROrderedCart, CJROrderSummaryAction cJROrderSummaryAction);

    void sgXstV(String str, String str2, String str3);

    void v5dmPkk(String str, String str2);

    void vZVj6pRS(String str, Set set);

    void wsnPLH(String str);

    void yRhi0ouT(CJROrderedCart cJROrderedCart, String str);

    void z4RQA(CJROrderSummaryAction cJROrderSummaryAction);
}
