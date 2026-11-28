package Fh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class U080F extends RecyclerView.GU39Hcg {
    public Context gmzPK;
    public ArrayList njNibPNp;
    public final MY3jR vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final AppCompatImageView gmzPK;
        public final View njNibPNp;
        public final AppCompatTextView vo5p9AUA;
        public final /* synthetic */ U080F zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(U080F u080f, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.zYD7SXW6 = u080f;
            this.njNibPNp = view;
            View viewFindViewById = view.findViewById(net.one97.paytm.passbook.U080F.searchSuggestionTV);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.vo5p9AUA = (AppCompatTextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(net.one97.paytm.passbook.U080F.closeIconIV);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.gmzPK = (AppCompatImageView) viewFindViewById2;
        }

        public final AppCompatTextView bsO5Vo() {
            return this.vo5p9AUA;
        }

        public final AppCompatImageView n84TFkA9() {
            return this.gmzPK;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(Xg.RFQ3AA8 rfq3aa8);

        void eszJ2B0a(Xg.RFQ3AA8 rfq3aa8);
    }

    public U080F(ArrayList cacheList, MY3jR callbackListener) {
        Intrinsics.checkNotNullParameter(cacheList, "cacheList");
        Intrinsics.checkNotNullParameter(callbackListener, "callbackListener");
        this.njNibPNp = cacheList;
        this.vo5p9AUA = callbackListener;
    }

    public static final void jAM6dcNA(U080F u080f, net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst aAnYcst, View view) {
        u080f.vo5p9AUA.eszJ2B0a(aAnYcst);
    }

    public static final void oyaOvpOs(U080F u080f, net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR mY3jR, View view) {
        u080f.vo5p9AUA.eszJ2B0a(mY3jR);
    }

    public static final void rJCQt16(U080F u080f, net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst aAnYcst, View view) {
        u080f.vo5p9AUA.aXYSYCVY(aAnYcst);
    }

    public static final void rtsRj(U080F u080f, net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR mY3jR, View view) {
        u080f.vo5p9AUA.aXYSYCVY(mY3jR);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.gmzPK = parent.getContext();
        Context context = this.gmzPK;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        View viewInflate = LayoutInflater.from(context).inflate(net.one97.paytm.passbook.VI3TfJlk.recent_search_suggestions_item_layout, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new AAnYcst(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    public final void mTWLV(final net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR mY3jR, AAnYcst aAnYcst) {
        aAnYcst.bsO5Vo().setText(mY3jR.ivfTYNl());
        aAnYcst.bsO5Vo().setOnClickListener(new View.OnClickListener() { // from class: Fh.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                U080F.rtsRj(this.njNibPNp, mY3jR, view);
            }
        });
        aAnYcst.n84TFkA9().setOnClickListener(new View.OnClickListener() { // from class: Fh.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                U080F.oyaOvpOs(this.njNibPNp, mY3jR, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Xg.RFQ3AA8 rfq3aa8 = (Xg.RFQ3AA8) obj;
        if (rfq3aa8 instanceof net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR) {
            mTWLV((net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR) rfq3aa8, holder);
        } else {
            uTIfLNK0((net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst) rfq3aa8, holder);
        }
    }

    public final void uTIfLNK0(final net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        aAnYcst2.bsO5Vo().setText(aAnYcst.ivfTYNl());
        aAnYcst2.bsO5Vo().setOnClickListener(new View.OnClickListener() { // from class: Fh.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                U080F.rJCQt16(this.njNibPNp, aAnYcst, view);
            }
        });
        aAnYcst2.n84TFkA9().setOnClickListener(new View.OnClickListener() { // from class: Fh.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                U080F.jAM6dcNA(this.njNibPNp, aAnYcst, view);
            }
        });
    }

    public final void updateList(List dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        if (net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.jAM6dcNA(this.njNibPNp, dataList)) {
            return;
        }
        this.njNibPNp = (ArrayList) dataList;
        notifyDataSetChanged();
    }
}
