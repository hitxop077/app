package com.paytmbank.walletnew;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LgYNFRin extends RecyclerView.GU39Hcg {
    public AAnYcst gmzPK;
    public int njNibPNp;
    public List vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onCheckChanged(boolean z10, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ implements View.OnClickListener {
        public CardView gmzPK;
        public TextView njNibPNp;
        public CheckBox vo5p9AUA;
        public final /* synthetic */ LgYNFRin zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(LgYNFRin lgYNFRin, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.zYD7SXW6 = lgYNFRin;
            this.njNibPNp = (TextView) view.findViewById(IN53Wicu.tv_amount);
            this.vo5p9AUA = (CheckBox) view.findViewById(IN53Wicu.cb_selected);
            CardView cardView = (CardView) view.findViewById(IN53Wicu.parent);
            this.gmzPK = cardView;
            if (cardView != null) {
                cardView.setOnClickListener(this);
            }
            CheckBox checkBox = this.vo5p9AUA;
            if (checkBox != null) {
                checkBox.setOnClickListener(this);
            }
        }

        public final TextView bsO5Vo() {
            return this.njNibPNp;
        }

        public final CheckBox n84TFkA9() {
            return this.vo5p9AUA;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AAnYcst aAnYcstUTIfLNK0 = this.zYD7SXW6.uTIfLNK0();
            if (aAnYcstUTIfLNK0 != null) {
                CheckBox checkBox = this.vo5p9AUA;
                Boolean boolValueOf = checkBox != null ? Boolean.valueOf(checkBox.isChecked()) : null;
                Intrinsics.checkNotNull(boolValueOf);
                aAnYcstUTIfLNK0.onCheckChanged(boolValueOf.booleanValue(), getAdapterPosition());
            }
        }
    }

    public LgYNFRin(List list, AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = -1;
        this.vo5p9AUA = list;
        this.gmzPK = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.vo5p9AUA;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List list = this.vo5p9AUA;
        String str = list != null ? (String) list.get(i10) : null;
        if (str != null) {
            String strZDWsfFRp = WsnPoj.eszJ2B0a.zDWsfFRp(str);
            TextView textViewBsO5Vo = holder.bsO5Vo();
            if (textViewBsO5Vo != null) {
                textViewBsO5Vo.setText(strZDWsfFRp);
            }
            CheckBox checkBoxN84TFkA9 = holder.n84TFkA9();
            if (checkBoxN84TFkA9 != null) {
                checkBoxN84TFkA9.setChecked(this.njNibPNp == i10);
            }
        }
    }

    public final void mTWLV(int i10) {
        this.njNibPNp = i10;
    }

    public final void q1ORKN(int i10) {
        int i11 = this.njNibPNp;
        if (i10 != i11) {
            this.njNibPNp = i10;
            if (i11 != -1) {
                notifyItemChanged(i11);
            }
            int i12 = this.njNibPNp;
            if (i12 != -1) {
                notifyItemChanged(i12);
            }
        }
    }

    public final Integer qLLw0g() {
        return Integer.valueOf(this.njNibPNp);
    }

    public final String rJCQt16() {
        return rjljd6i(this.njNibPNp);
    }

    public final String rjljd6i(int i10) {
        List list = this.vo5p9AUA;
        if (list != null) {
            return (String) list.get(i10);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(UpCEL.uam_gv_amount_select_item, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new MY3jR(this, viewInflate);
    }

    public final AAnYcst uTIfLNK0() {
        return this.gmzPK;
    }

    public final void zPJpxWz() {
        q1ORKN(-1);
    }
}
