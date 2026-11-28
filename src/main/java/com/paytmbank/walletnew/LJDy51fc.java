package com.paytmbank.walletnew;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LJDy51fc extends RecyclerView.GU39Hcg {
    public final MY3jR gmzPK;
    public final FragmentActivity njNibPNp;
    public final ArrayList vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ implements View.OnClickListener {
        public final /* synthetic */ LJDy51fc fdmP9GD;
        public final ImageView gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;
        public final ConstraintLayout xINpNt2d;
        public final View zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(LJDy51fc lJDy51fc, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.fdmP9GD = lJDy51fc;
            this.njNibPNp = (TextView) itemView.findViewById(IN53Wicu.beneficiary_bank_name);
            this.vo5p9AUA = (TextView) itemView.findViewById(IN53Wicu.beneficiary_account_number);
            this.gmzPK = (ImageView) itemView.findViewById(IN53Wicu.beneficiary_circle);
            ConstraintLayout constraintLayout = (ConstraintLayout) itemView.findViewById(IN53Wicu.beneficiary_item);
            this.xINpNt2d = constraintLayout;
            constraintLayout.setOnClickListener(this);
            this.zYD7SXW6 = itemView.findViewById(IN53Wicu.divider);
        }

        public final void a(int i10) {
            if (((BeneficiaryEntity) this.fdmP9GD.vo5p9AUA.get(i10)).instrumentPreferences.otherBank != null) {
                Object obj = this.fdmP9GD.vo5p9AUA.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                BeneficiaryEntity.OtherBank otherBank = ((BeneficiaryEntity) obj).instrumentPreferences.otherBank;
                Intrinsics.checkNotNullExpressionValue(otherBank, "otherBank");
                String str = otherBank.accounts.get(0).accountDetail.accountHolderName;
                String str2 = otherBank.accounts.get(0).accountDetail.accountNumber;
                String str3 = otherBank.accounts.get(0).accountDetail.ifscCode;
                String strJdF33N = CLofV.jdF33N(str);
                if (!TextUtils.isEmpty(strJdF33N)) {
                    this.njNibPNp.setText(strJdF33N);
                }
                if (!TextUtils.isEmpty(str2)) {
                    TextView textView = this.vo5p9AUA;
                    textView.setText(textView.getContext().getString(KOcix7AQ.p2b_acc_number_initial, CLofV.oZ7qYn(str2, 4, 2)));
                }
                this.fdmP9GD.zPJpxWz(this.gmzPK, str3);
                if (i10 == this.fdmP9GD.vo5p9AUA.size() - 1) {
                    this.zYD7SXW6.setVisibility(8);
                } else {
                    this.zYD7SXW6.setVisibility(0);
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
            MY3jR mY3jR = this.fdmP9GD.gmzPK;
            if (mY3jR != null) {
                mY3jR.sxIF4R1((BeneficiaryEntity) this.fdmP9GD.vo5p9AUA.get(getAdapterPosition()));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void sxIF4R1(BeneficiaryEntity beneficiaryEntity);
    }

    public LJDy51fc(FragmentActivity activity, ArrayList filteredBeneficiaryItems, MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(filteredBeneficiaryItems, "filteredBeneficiaryItems");
        this.njNibPNp = activity;
        this.vo5p9AUA = filteredBeneficiaryItems;
        this.gmzPK = mY3jR;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.a(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(UpCEL.p2b_beneficiary_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new AAnYcst(this, viewInflate);
    }

    public final void zPJpxWz(ImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        CLofV.uYRSwDm(imageView.getContext(), imageView, str);
    }
}
