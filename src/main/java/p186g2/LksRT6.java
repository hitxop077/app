package p186g2;

import B2.XbU7b;
import Y2.VI3TfJlk;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.Gyx10a;
import androidx.recyclerview.widget.JQAVH;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.NUIvmoc;
import com.paytm.android.chat.data.models.messages.MessagePaymentStatus;
import com.paytm.android.chat.utils.GU39Hcg;
import com.paytm.android.chat.view.ChatHeadView;
import com.paytm.android.chat.view.PayButtonView;
import fc6oya3h.RFQ3AA8;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LksRT6 extends Gyx10a {
    public VI3TfJlk gmzPK;
    public U080F njNibPNp;
    public P2.AAnYcst vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH.XbU7b {
        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public boolean areItemsTheSame(XbU7b oldItem, XbU7b newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.rtsRj(), newItem.rtsRj());
        }

        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public boolean areContentsTheSame(XbU7b oldItem, XbU7b newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final ChatHeadView dNE3s;
        public final ImageView fdmP9GD;
        public final TextView gmzPK;
        public final View i2VlO;
        public final View njNibPNp;
        public final PayButtonView pz7TsV;
        public final View vo5p9AUA;
        public final ImageView vskcqLTQ;
        public final TextView xINpNt2d;
        public final TextView zYD7SXW6;
        public final /* synthetic */ LksRT6 zigsCJW;

        /* JADX INFO: renamed from: g2.LksRT6$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C1375MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[MessagePaymentStatus.values().length];
                try {
                    iArr[MessagePaymentStatus.IDLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MessagePaymentStatus.PRE_PROCESSING_IN_PROGRESS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MessagePaymentStatus.IN_PROGRESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(final LksRT6 lksRT6, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.zigsCJW = lksRT6;
            this.njNibPNp = view;
            View viewFindViewById = view.findViewById(JmXmcSi.itemContainer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.vo5p9AUA = viewFindViewById;
            View viewFindViewById2 = view.findViewById(JmXmcSi.tvAmount);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.gmzPK = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(JmXmcSi.tvSubText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.zYD7SXW6 = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(JmXmcSi.tvMemberName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.xINpNt2d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(JmXmcSi.ivPaid);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.fdmP9GD = (ImageView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(JmXmcSi.imgSelected);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.vskcqLTQ = (ImageView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(JmXmcSi.btnPay);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            PayButtonView payButtonView = (PayButtonView) viewFindViewById7;
            this.pz7TsV = payButtonView;
            View viewFindViewById8 = view.findViewById(JmXmcSi.chatHeadViewMember);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.dNE3s = (ChatHeadView) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(JmXmcSi.divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.i2VlO = viewFindViewById9;
            payButtonView.setCTAType(PayButtonView.Type.SPLIT_PAY_BUTTON);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: g2.H8UuVVi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LksRT6.MY3jR.sMxPLer(lksRT6, this, view2);
                }
            });
        }

        public static final void eImdmIyv(LksRT6 lksRT6, View view) {
            VI3TfJlk vI3TfJlkZPJpxWz = lksRT6.zPJpxWz();
            if (vI3TfJlkZPJpxWz != null) {
                vI3TfJlkZPJpxWz.eszJ2B0a(new VI3TfJlk.W7Cnq5(null, 1, null));
            }
        }

        private final void mK94T(float f10) {
            this.xINpNt2d.setAlpha(f10);
            this.zYD7SXW6.setAlpha(f10);
            this.gmzPK.setAlpha(f10);
            this.dNE3s.setAlpha(f10);
            this.fdmP9GD.setAlpha(f10);
        }

        public static final void sMxPLer(LksRT6 lksRT6, MY3jR mY3jR, View view) {
            U080F u080fRjljd6i = lksRT6.rjljd6i();
            if (u080fRjljd6i != null) {
                u080fRjljd6i.zDWsfFRp(mY3jR.getAdapterPosition());
            }
        }

        public final void c1pvtY(XbU7b item) {
            int i10;
            String string;
            P2.AAnYcst aAnYcstQLLw0g;
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.jdF33N()) {
                this.vo5p9AUA.setBackgroundColor(-1);
                mK94T(0.5f);
            } else {
                if (item.wtGiK9b()) {
                    View view = this.vo5p9AUA;
                    view.setBackgroundColor(RFQ3AA8.eLbhX59K(view.getContext(), NUIvmoc.chat_color_012a72_opacity3));
                } else {
                    this.vo5p9AUA.setBackgroundColor(-1);
                }
                mK94T(1.0f);
            }
            if (item.nyeBEo()) {
                Bv3FS.nyeBEo(this.fdmP9GD);
                i10 = NUIvmoc.chat_color_21c179;
            } else {
                Bv3FS.qLLw0g(this.fdmP9GD);
                i10 = NUIvmoc.chat_color_54101010;
            }
            this.xINpNt2d.setText(item.eTQUrp() ? "You" : item.qLLw0g());
            TextView textView = this.zYD7SXW6;
            if (item.rjljd6i()) {
                if (item.jdF33N()) {
                    if (item.oyaOvpOs()) {
                        string = eTQUrp().getString(com.paytm.android.chat.LksRT6.chat_account_deactivated_creator);
                    } else {
                        string = item.nyeBEo() ? eTQUrp().getString(com.paytm.android.chat.LksRT6.chat_account_deactivated_paid) : eTQUrp().getString(com.paytm.android.chat.LksRT6.chat_account_deactivated);
                    }
                } else if (item.oyaOvpOs()) {
                    string = eTQUrp().getString(com.paytm.android.chat.LksRT6.chat_text_created_the_split_bill);
                } else {
                    string = item.nyeBEo() ? eTQUrp().getString(com.paytm.android.chat.LksRT6.chat_module_paid) : eTQUrp().getString(com.paytm.android.chat.LksRT6.chat_text_yet_to_pay);
                }
            } else if (item.oyaOvpOs()) {
                string = eTQUrp().getString(com.paytm.android.chat.LksRT6.chat_left_group_creator);
            } else {
                string = item.nyeBEo() ? eTQUrp().getString(com.paytm.android.chat.LksRT6.chat_left_group_paid) : eTQUrp().getString(com.paytm.android.chat.LksRT6.chat_text_left_the_group);
            }
            textView.setText(string);
            String strAXYSYCVY = GU39Hcg.eszJ2B0a.aXYSYCVY(String.valueOf(item.jAM6dcNA()));
            TextView textView2 = this.gmzPK;
            Context context = this.njNibPNp.getContext();
            int i11 = com.paytm.android.chat.LksRT6.chat_append_rupee;
            textView2.setText(context.getString(i11, strAXYSYCVY));
            this.gmzPK.setTextColor(RFQ3AA8.eLbhX59K(this.njNibPNp.getContext(), i10));
            this.dNE3s.setUI(item.yxejkub(), item.qLLw0g());
            if (!item.eTQUrp() || item.nyeBEo() || item.jAM6dcNA() == 0.0d || (aAnYcstQLLw0g = this.zigsCJW.qLLw0g()) == null || !aAnYcstQLLw0g.eszJ2B0a()) {
                Bv3FS.qLLw0g(this.pz7TsV);
                Bv3FS.nyeBEo(this.gmzPK);
            } else {
                this.pz7TsV.setTextSize(12.0f);
                PayButtonView payButtonView = this.pz7TsV;
                Resources resourcesETQUrp = eTQUrp();
                int i12 = com.paytm.android.chat.LksRT6.chat_module_pay;
                payButtonView.setText(resourcesETQUrp.getString(i12) + "   " + eTQUrp().getString(i11, strAXYSYCVY));
                this.pz7TsV.setContentDescription(eTQUrp().getString(i12) + " " + eTQUrp().getString(i11, strAXYSYCVY) + ", " + item.qLLw0g());
                Bv3FS.nyeBEo(this.pz7TsV);
                Bv3FS.uTIfLNK0(this.gmzPK);
            }
            PayButtonView payButtonView2 = this.pz7TsV;
            final LksRT6 lksRT6 = this.zigsCJW;
            payButtonView2.setOnClickListener(new View.OnClickListener() { // from class: g2.XR9Xco
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LksRT6.MY3jR.eImdmIyv(lksRT6, view2);
                }
            });
            this.vskcqLTQ.setVisibility(item.wtGiK9b() ? 0 : 8);
            int i13 = C1375MY3jR.eszJ2B0a[item.uTIfLNK0().ordinal()];
            if (i13 == 1) {
                this.pz7TsV.yxejkub();
                this.pz7TsV.bsO5Vo();
            } else if (i13 == 2) {
                this.pz7TsV.oyaOvpOs();
                this.pz7TsV.sMxPLer();
            } else {
                if (i13 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                this.pz7TsV.oyaOvpOs();
                this.pz7TsV.bsO5Vo();
            }
            this.i2VlO.setVisibility(getAdapterPosition() != this.zigsCJW.getCurrentList().size() - 1 ? 0 : 8);
        }

        public final Resources eTQUrp() {
            Resources resources = this.njNibPNp.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            return resources;
        }
    }

    public LksRT6() {
        super(new AAnYcst());
    }

    public final void jAM6dcNA(P2.AAnYcst aAnYcst) {
        this.vo5p9AUA = aAnYcst;
    }

    public final void mTWLV(U080F u080f) {
        this.njNibPNp = u080f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(i10);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.c1pvtY((XbU7b) item);
    }

    public final P2.AAnYcst qLLw0g() {
        return this.vo5p9AUA;
    }

    public final void rJCQt16(VI3TfJlk vI3TfJlk) {
        this.gmzPK = vI3TfJlk;
    }

    public final U080F rjljd6i() {
        return this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Jg4Z0Io9.chat_split_row_paid_unpaid, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    public final VI3TfJlk zPJpxWz() {
        return this.gmzPK;
    }
}
