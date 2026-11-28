package net.one97.paytm.passbook.uthlisting.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ItX6BnZf extends RecyclerView.GMtmhHQ {
    public static final MY3jR fdmP9GD = new MY3jR(null);
    public static final int vskcqLTQ = 8;
    public final ConstraintLayout gmzPK;
    public final View njNibPNp;
    public final p418ni.MY3jR.InterfaceC2132MY3jR vo5p9AUA;
    public boolean xINpNt2d;
    public final RecyclerView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ItX6BnZf eszJ2B0a(LayoutInflater layoutInflater, ViewGroup viewGroupParent, p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR) {
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(viewGroupParent, "viewGroupParent");
            View viewInflate = layoutInflater.inflate(net.one97.paytm.passbook.VI3TfJlk.item_pb_banner, viewGroupParent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new ItX6BnZf(viewInflate, interfaceC2132MY3jR);
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItX6BnZf(View holderView, p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR) {
        super(holderView);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        this.njNibPNp = holderView;
        this.vo5p9AUA = interfaceC2132MY3jR;
        View viewFindViewById = holderView.findViewById(net.one97.paytm.passbook.U080F.banner_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.gmzPK = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = holderView.findViewById(net.one97.paytm.passbook.U080F.rv_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.zYD7SXW6 = (RecyclerView) viewFindViewById2;
        this.xINpNt2d = true;
    }

    public final void n84TFkA9(Mg.JmXmcSi uthItem) {
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(uthItem, "uthItem");
        p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR = this.vo5p9AUA;
        if (interfaceC2132MY3jR == null || (containerActivity = interfaceC2132MY3jR.getContainerActivity()) == null) {
            return;
        }
        Mg.MY3jR mY3jR = uthItem instanceof Mg.MY3jR ? (Mg.MY3jR) uthItem : null;
        if (mY3jR == null || !this.xINpNt2d) {
            return;
        }
        Integer bgColorRes = mY3jR.getBgColorRes();
        if (bgColorRes != null) {
            this.gmzPK.setBackgroundColor(UvR31Td.dUI84(containerActivity, bgColorRes.intValue()));
        }
        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().setPassbookAdBanner(containerActivity, mY3jR.getUrl(), new WeakReference(this.zYD7SXW6), containerActivity, null, mY3jR.getBgColorRes() != null ? this.gmzPK : null);
        this.xINpNt2d = false;
    }
}
