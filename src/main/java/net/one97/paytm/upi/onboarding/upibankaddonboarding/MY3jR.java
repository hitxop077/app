package net.one97.paytm.upi.onboarding.upibankaddonboarding;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR extends RecyclerView.GU39Hcg {
    public final List njNibPNp;
    public final Function2 vo5p9AUA;

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.upibankaddonboarding.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C2063MY3jR extends RecyclerView.GMtmhHQ {
        public final ImageView gmzPK;
        public final View njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ MY3jR zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2063MY3jR(MY3jR mY3jR, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = mY3jR;
            View viewFindViewById = itemView.findViewById(Bv3FS.divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(Bv3FS.serviceTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(Bv3FS.serviceImageView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (ImageView) viewFindViewById3;
        }

        public static final void sMxPLer(MY3jR mY3jR, UpiBankAccountAddedViewModel.MY3jR mY3jR2, View view) {
            mY3jR.vo5p9AUA.invoke(mY3jR2.eszJ2B0a(), mY3jR2.eLbhX59K());
        }

        public final void bsO5Vo(final UpiBankAccountAddedViewModel.MY3jR option) {
            Intrinsics.checkNotNullParameter(option, "option");
            if (getAdapterPosition() == this.zYD7SXW6.njNibPNp.size() - 1) {
                this.njNibPNp.setVisibility(8);
            } else {
                this.njNibPNp.setVisibility(0);
            }
            this.vo5p9AUA.setText(option.eLbhX59K());
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = this.gmzPK.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.MY3jR.C1237MY3jR.oZuW0(mY3jR.eszJ2B0a(context), "TPAP_UPI", null, 2, null), option.aXYSYCVY(), null, 2, null), this.gmzPK, null, 2, null);
            View view = this.itemView;
            final MY3jR mY3jR2 = this.zYD7SXW6;
            view.setOnClickListener(new View.OnClickListener() { // from class: oo.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    net.one97.paytm.upi.onboarding.upibankaddonboarding.MY3jR.C2063MY3jR.sMxPLer(mY3jR2, option, view2);
                }
            });
        }
    }

    public MY3jR(List list, Function2 onOptionItemClick) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(onOptionItemClick, "onOptionItemClick");
        this.njNibPNp = list;
        this.vo5p9AUA = onOptionItemClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C2063MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bsO5Vo((UpiBankAccountAddedViewModel.MY3jR) this.njNibPNp.get(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public C2063MY3jR onCreateViewHolder(ViewGroup viewGroup, int i10) {
        Intrinsics.checkNotNullParameter(viewGroup, lqJkkIVotwJU.FOZFcVMdGGXnAUz);
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(SFMiYa.add_bank_acc_bottom_sheet_item_view, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate);
        return new C2063MY3jR(this, viewInflate);
    }
}
