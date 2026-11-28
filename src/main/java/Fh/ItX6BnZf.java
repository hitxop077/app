package Fh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ItX6BnZf extends androidx.recyclerview.widget.Gyx10a {
    public GU39Hcg njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final ConstraintLayout gmzPK;
        public final AppCompatTextView njNibPNp;
        public final AppCompatTextView vo5p9AUA;
        public final /* synthetic */ ItX6BnZf xINpNt2d;
        public final Context zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ItX6BnZf itX6BnZf, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.xINpNt2d = itX6BnZf;
            View viewFindViewById = view.findViewById(net.one97.paytm.passbook.U080F.tv_filter_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (AppCompatTextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(net.one97.paytm.passbook.U080F.tv_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (AppCompatTextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(net.one97.paytm.passbook.U080F.item_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (ConstraintLayout) viewFindViewById3;
            this.zYD7SXW6 = view.getContext();
        }

        public static final void sMxPLer(HicDZW hicDZW, ItX6BnZf itX6BnZf, View view) {
            GU39Hcg gU39Hcg;
            if (hicDZW.ivfTYNl() || (gU39Hcg = itX6BnZf.njNibPNp) == null) {
                return;
            }
            gU39Hcg.nDrscDv(hicDZW);
        }

        public final void bsO5Vo(final HicDZW data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.njNibPNp.setText(data.zDWsfFRp());
            if (data.eLbhX59K() == 0) {
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(this.vo5p9AUA);
            } else {
                net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(this.vo5p9AUA, false, 1, null);
            }
            this.vo5p9AUA.setText(String.valueOf(data.eLbhX59K()));
            ConstraintLayout constraintLayout = this.gmzPK;
            Context context = this.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            constraintLayout.setBackgroundColor(net.one97.paytm.passbook.utility.UvR31Td.dUI84(context, data.ivfTYNl() ? net.one97.paytm.passbook.Bv3FS.surface4 : net.one97.paytm.passbook.Bv3FS.backgroundOffset1Weak));
            this.xINpNt2d.mTWLV(data.ivfTYNl(), this.njNibPNp);
            ConstraintLayout constraintLayout2 = this.gmzPK;
            final ItX6BnZf itX6BnZf = this.xINpNt2d;
            constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: Fh.AliKj1I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ItX6BnZf.MY3jR.sMxPLer(data, itX6BnZf, view);
                }
            });
        }
    }

    public ItX6BnZf() {
        super(new JQAVH());
    }

    public final void mTWLV(boolean z10, AppCompatTextView appCompatTextView) {
        Context context = appCompatTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatTextView.setTextAppearance(net.one97.paytm.passbook.utility.UvR31Td.rjljd6i(context, z10 ? net.one97.paytm.passbook.Bv3FS.paytmTextAppearanceBodyBold : net.one97.paytm.passbook.Bv3FS.paytmTextAppearanceBody));
        Context context2 = appCompatTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        appCompatTextView.setTextColor(net.one97.paytm.passbook.utility.UvR31Td.dUI84(context2, net.one97.paytm.passbook.Bv3FS.textNeutralStrong));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(net.one97.paytm.passbook.VI3TfJlk.pb_layout_main_fiter_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(i10);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.bsO5Vo((HicDZW) item);
    }

    public final void uTIfLNK0(GU39Hcg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
    }
}
