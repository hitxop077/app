package G9;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.travel.train.databinding.PreTRecentlyUsedIrctcIdItemBinding;
import com.travel.train.model.CJRIRCTCuserId;
import com.travel.train.model.CJRMonthlyCount;
import com.travel.train.utils.NUIvmoc;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends RecyclerView.GU39Hcg {
    public final Function1 gmzPK;
    public List njNibPNp;
    public final Function1 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final PreTRecentlyUsedIrctcIdItemBinding njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(final RFQ3AA8 rfq3aa8, PreTRecentlyUsedIrctcIdItemBinding itemBinding) {
            super(itemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = itemBinding;
            itemBinding.tvForgotPassword.setOnClickListener(new View.OnClickListener() { // from class: G9.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RFQ3AA8.MY3jR.n84TFkA9(this.njNibPNp, rfq3aa8, view);
                }
            });
            itemBinding.rbIrctcId.setOnClickListener(new View.OnClickListener() { // from class: G9.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RFQ3AA8.MY3jR.bsO5Vo(this.njNibPNp, rfq3aa8, view);
                }
            });
        }

        public static void bsO5Vo(MY3jR mY3jR, RFQ3AA8 rfq3aa8, View view) {
            if (mY3jR.getBindingAdapterPosition() != -1) {
                Iterator it2 = rfq3aa8.qLLw0g().iterator();
                int i10 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i10 = -1;
                        break;
                    } else if (((CJRIRCTCuserId) it2.next()).isChecked()) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 != -1) {
                    CJRIRCTCuserId cJRIRCTCuserId = (CJRIRCTCuserId) CollectionsKt.getOrNull(rfq3aa8.qLLw0g(), i10);
                    if (cJRIRCTCuserId != null) {
                        cJRIRCTCuserId.setChecked(false);
                        cJRIRCTCuserId.setErrorMessage("");
                    }
                    rfq3aa8.notifyItemChanged(i10);
                }
                CJRIRCTCuserId cJRIRCTCuserId2 = (CJRIRCTCuserId) CollectionsKt.getOrNull(rfq3aa8.qLLw0g(), mY3jR.getBindingAdapterPosition());
                if (cJRIRCTCuserId2 != null) {
                    cJRIRCTCuserId2.setChecked(true);
                }
                rfq3aa8.notifyItemChanged(mY3jR.getBindingAdapterPosition());
                CJRIRCTCuserId cJRIRCTCuserId3 = (CJRIRCTCuserId) CollectionsKt.getOrNull(rfq3aa8.qLLw0g(), mY3jR.getBindingAdapterPosition());
                if (cJRIRCTCuserId3 != null) {
                    rfq3aa8.gmzPK.invoke(cJRIRCTCuserId3);
                }
            }
        }

        public static void n84TFkA9(MY3jR mY3jR, RFQ3AA8 rfq3aa8, View view) {
            CJRIRCTCuserId cJRIRCTCuserId;
            if (mY3jR.getBindingAdapterPosition() == -1 || (cJRIRCTCuserId = (CJRIRCTCuserId) CollectionsKt.getOrNull(rfq3aa8.qLLw0g(), mY3jR.getBindingAdapterPosition())) == null) {
                return;
            }
            Function1 function1 = rfq3aa8.vo5p9AUA;
            String str = cJRIRCTCuserId.getmUserId();
            if (str == null) {
                str = "";
            }
            function1.invoke(str);
        }

        public final void sMxPLer(CJRIRCTCuserId irctcUserIdDetails) {
            String color;
            int iELbhX59K;
            Intrinsics.checkNotNullParameter(irctcUserIdDetails, "irctcUserIdDetails");
            PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding = this.njNibPNp;
            preTRecentlyUsedIrctcIdItemBinding.rbIrctcId.setChecked(irctcUserIdDetails.isChecked());
            TextView textView = preTRecentlyUsedIrctcIdItemBinding.tvIrctcId;
            String str = irctcUserIdDetails.getmUserId();
            if (str == null) {
                str = "";
            }
            textView.setText(str);
            CJRMonthlyCount monthlyCount = irctcUserIdDetails.getMonthlyCount();
            if (!TextUtils.isEmpty(monthlyCount != null ? monthlyCount.getText() : null)) {
                TextView textView2 = preTRecentlyUsedIrctcIdItemBinding.tvIrctcIdMonthlyCount;
                CJRMonthlyCount monthlyCount2 = irctcUserIdDetails.getMonthlyCount();
                textView2.setText(monthlyCount2 != null ? monthlyCount2.getText() : null);
                CJRMonthlyCount monthlyCount3 = irctcUserIdDetails.getMonthlyCount();
                if (monthlyCount3 != null && (color = monthlyCount3.getColor()) != null) {
                    try {
                        iELbhX59K = Color.parseColor(color);
                    } catch (IllegalArgumentException unused) {
                        iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(textView2.getContext(), F9.AAnYcst.color_101010);
                    }
                    textView2.setTextColor(iELbhX59K);
                }
                NUIvmoc.eszJ2B0a.uYRSwDm(textView2);
            } else if (!TextUtils.isEmpty(irctcUserIdDetails.getmDisplayTime())) {
                TextView textView3 = preTRecentlyUsedIrctcIdItemBinding.tvIrctcIdMonthlyCount;
                textView3.setText(irctcUserIdDetails.getmDisplayTime());
                textView3.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView3.getContext(), F9.AAnYcst.color_101010));
                NUIvmoc.eszJ2B0a.uYRSwDm(textView3);
            }
            if (!TextUtils.isEmpty(irctcUserIdDetails.getForgotPassword())) {
                TextView textView4 = preTRecentlyUsedIrctcIdItemBinding.tvForgotPassword;
                String forgotPassword = irctcUserIdDetails.getForgotPassword();
                textView4.setText(forgotPassword != null ? forgotPassword : "");
                if (preTRecentlyUsedIrctcIdItemBinding.rbIrctcId.isChecked()) {
                    NUIvmoc.eszJ2B0a.uYRSwDm(textView4);
                } else {
                    NUIvmoc.eszJ2B0a.eLbhX59K(textView4);
                }
            }
            TextView textView5 = preTRecentlyUsedIrctcIdItemBinding.tvErrorMessage;
            if (TextUtils.isEmpty(irctcUserIdDetails.getErrorMessage())) {
                NUIvmoc.eszJ2B0a.eLbhX59K(textView5);
            } else {
                textView5.setText(irctcUserIdDetails.getErrorMessage());
                NUIvmoc.eszJ2B0a.uYRSwDm(textView5);
            }
        }
    }

    public RFQ3AA8(List irctcIdsDetailsList, Function1 onForgotPasswordClick, Function1 onIrctcIdRadioButtonClick) {
        Intrinsics.checkNotNullParameter(irctcIdsDetailsList, "irctcIdsDetailsList");
        Intrinsics.checkNotNullParameter(onForgotPasswordClick, "onForgotPasswordClick");
        Intrinsics.checkNotNullParameter(onIrctcIdRadioButtonClick, "onIrctcIdRadioButtonClick");
        this.njNibPNp = irctcIdsDetailsList;
        this.vo5p9AUA = onForgotPasswordClick;
        this.gmzPK = onIrctcIdRadioButtonClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    public final void mTWLV(List newIrctcIdsDetailsList) {
        Intrinsics.checkNotNullParameter(newIrctcIdsDetailsList, "newIrctcIdsDetailsList");
        this.njNibPNp = newIrctcIdsDetailsList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        CJRIRCTCuserId cJRIRCTCuserId = (CJRIRCTCuserId) CollectionsKt.getOrNull(this.njNibPNp, i10);
        if (cJRIRCTCuserId != null) {
            holder.sMxPLer(cJRIRCTCuserId);
        }
    }

    public final List qLLw0g() {
        return this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBindingInflate = PreTRecentlyUsedIrctcIdItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(preTRecentlyUsedIrctcIdItemBindingInflate, "inflate(...)");
        return new MY3jR(this, preTRecentlyUsedIrctcIdItemBindingInflate);
    }
}
