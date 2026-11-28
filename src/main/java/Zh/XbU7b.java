package Zh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XbU7b extends RecyclerView.GU39Hcg {
    public Context gmzPK;
    public final AAnYcst njNibPNp;
    public List vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final LottieAnimationView gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ XbU7b zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(XbU7b xbU7b, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.zYD7SXW6 = xbU7b;
            View viewFindViewById = view.findViewById(U080F.tv_tag_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(U080F.bt_edit_tag);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(U080F.loader_tag_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (LottieAnimationView) viewFindViewById3;
        }

        public static final Unit c1pvtY(XbU7b xbU7b, RFQ3AA8 rfq3aa8) {
            xbU7b.njNibPNp.eLbhX59K(rfq3aa8.eszJ2B0a());
            return Unit.INSTANCE;
        }

        public static final Unit eImdmIyv(XbU7b xbU7b) {
            xbU7b.njNibPNp.eszJ2B0a(Zh.MY3jR.EDIT_TAG, false);
            return Unit.INSTANCE;
        }

        public final void mK94T(boolean z10, boolean z11) {
            BgOcqi.eszJ2B0a.aXYSYCVY(this.gmzPK, z10);
            this.vo5p9AUA.setClickable(!z10);
            if (z10 || !z11) {
                NUIvmoc.rtsRj(this.vo5p9AUA);
            } else {
                NUIvmoc.eImdmIyv(this.vo5p9AUA, false, 1, null);
            }
        }

        public final void sMxPLer(final RFQ3AA8 transactionTagRVData, int i10) {
            Intrinsics.checkNotNullParameter(transactionTagRVData, "transactionTagRVData");
            TextView textView = this.njNibPNp;
            final XbU7b xbU7b = this.zYD7SXW6;
            textView.setText(transactionTagRVData.eszJ2B0a());
            NUIvmoc.zPJpxWz(textView, 0L, new Function0() { // from class: Zh.LNd998w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return XbU7b.MY3jR.c1pvtY(xbU7b, transactionTagRVData);
                }
            }, 1, null);
            if (transactionTagRVData.eLbhX59K()) {
                xbU7b.njNibPNp.aXYSYCVY(textView);
            }
            if (i10 == xbU7b.zPJpxWz().size() - 1) {
                mK94T(transactionTagRVData.zDWsfFRp(), transactionTagRVData.aXYSYCVY());
            } else {
                NUIvmoc.jAM6dcNA(this.vo5p9AUA);
            }
            NUIvmoc.zPJpxWz(this.vo5p9AUA, 0L, new Function0() { // from class: Zh.N1vNRFSd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return XbU7b.MY3jR.eImdmIyv(xbU7b);
                }
            }, 1, null);
        }
    }

    public XbU7b(AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
        this.vo5p9AUA = CollectionsKt.emptyList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        this.gmzPK = context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        View viewInflate = LayoutInflater.from(context).inflate(VI3TfJlk.item_transaction_tag, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.sMxPLer((RFQ3AA8) this.vo5p9AUA.get(i10), i10);
    }

    public final void uTIfLNK0(List value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.vo5p9AUA = CollectionsKt.toList(value);
        notifyDataSetChanged();
    }

    public final List zPJpxWz() {
        return this.vo5p9AUA;
    }
}
