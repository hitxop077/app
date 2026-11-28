package Jd;

import Nd.W7Cnq5;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.utils.ROakya;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w extends RecyclerView.GU39Hcg {
    public int gmzPK;
    public final List njNibPNp;
    public final p231hg.AAnYcst vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final RadioButton njNibPNp;
        public final /* synthetic */ LNd998w vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(LNd998w lNd998w, View itemView, RadioButton radioButton) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(radioButton, "radioButton");
            this.vo5p9AUA = lNd998w;
            this.njNibPNp = radioButton;
        }

        public static final void sMxPLer(int i10, LNd998w lNd998w, CompoundButton buttonView, boolean z10) {
            Intrinsics.checkNotNullParameter(buttonView, "buttonView");
            if (!z10 || i10 == lNd998w.gmzPK) {
                return;
            }
            int i11 = lNd998w.gmzPK;
            lNd998w.gmzPK = i10;
            lNd998w.notifyItemChanged(i11);
            lNd998w.notifyItemChanged(lNd998w.gmzPK);
            Objects.toString(lNd998w.njNibPNp.get(lNd998w.gmzPK));
            lNd998w.vo5p9AUA.gQqCm((W7Cnq5) lNd998w.njNibPNp.get(lNd998w.gmzPK));
        }

        public final void bsO5Vo(W7Cnq5 option, final int i10) {
            Intrinsics.checkNotNullParameter(option, "option");
            this.vo5p9AUA.vo5p9AUA.gQqCm((W7Cnq5) this.vo5p9AUA.njNibPNp.get(this.vo5p9AUA.gmzPK));
            net.one97.paytm.homepage.utils.W7Cnq5 w7Cnq5 = net.one97.paytm.homepage.utils.W7Cnq5.eszJ2B0a;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strELbhX59K = w7Cnq5.eLbhX59K(context, option);
            RadioButton radioButton = this.njNibPNp;
            LNd998w lNd998w = this.vo5p9AUA;
            radioButton.isChecked();
            radioButton.setText(strELbhX59K);
            radioButton.setChecked(i10 == lNd998w.gmzPK);
            radioButton.setContentDescription(strELbhX59K);
            RadioButton radioButton2 = this.njNibPNp;
            final LNd998w lNd998w2 = this.vo5p9AUA;
            radioButton2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: Jd.RFQ3AA8
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    LNd998w.MY3jR.sMxPLer(i10, lNd998w2, compoundButton, z10);
                }
            });
        }
    }

    public LNd998w(List options, p231hg.AAnYcst selectedListener) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(selectedListener, "selectedListener");
        this.njNibPNp = options;
        this.vo5p9AUA = selectedListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(GU39Hcg.mute_option_item, parent, false);
        RadioButton radioButton = (RadioButton) viewInflate.findViewById(p229he.W7Cnq5.radioButton);
        ROakya rOakya = ROakya.TEXT_NEUTRAL_STRONG;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i11 = p229he.LNd998w.home_text_color;
        radioButton.setTextColor(rOakya.resolveColor(context, i11, null, false));
        ROakya rOakya2 = ROakya.BACKGROUND_OFFSET_2_MEDIUM;
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int i12 = p229he.LNd998w.color_F5F9FE;
        viewInflate.setBackgroundTintList(ColorStateList.valueOf(rOakya2.resolveColor(context2, i12, null, false)));
        ROakya rOakya3 = ROakya.ICON_PRIMARY_MEDIUM;
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iResolveColor = rOakya3.resolveColor(context3, p229he.LNd998w.color_00B8F5, null, false);
        ROakya rOakya4 = ROakya.ICON_NEUTRAL_MEDIUM;
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        radioButton.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}}, new int[]{iResolveColor, rOakya4.resolveColor(context4, p229he.LNd998w.color_7E7E7E, null, false)}));
        Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        radioButton.setTextColor(rOakya.resolveColor(context5, i11, null, false));
        Context context6 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        radioButton.setBackgroundTintList(ColorStateList.valueOf(rOakya2.resolveColor(context6, i12, null, false)));
        Intrinsics.checkNotNull(viewInflate);
        Intrinsics.checkNotNull(radioButton);
        return new MY3jR(this, viewInflate, radioButton);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bsO5Vo((W7Cnq5) this.njNibPNp.get(i10), i10);
    }
}
