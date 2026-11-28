package p186g2;

import B2.LNd998w;
import B2.XbU7b;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.Gyx10a;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.NUIvmoc;
import com.paytm.android.chat.utils.CustomAmountTextInputEditText;
import com.paytm.android.chat.utils.ItX6BnZf;
import com.paytm.android.chat.view.AmountInputLayout;
import com.paytm.android.chat.view.ChatHeadView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Jg4Z0Io9 extends Gyx10a {
    public SFMiYa gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.GMtmhHQ {
        public AAnYcst(View view) {
            super(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final ImageView fdmP9GD;
        public final TextView gmzPK;
        public final TextView njNibPNp;
        public final /* synthetic */ Jg4Z0Io9 pz7TsV;
        public final ConstraintLayout vo5p9AUA;
        public final View vskcqLTQ;
        public final ChatHeadView xINpNt2d;
        public final AmountInputLayout zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Jg4Z0Io9 jg4Z0Io9, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.pz7TsV = jg4Z0Io9;
            View viewFindViewById = view.findViewById(JmXmcSi.tvSubText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(JmXmcSi.clSplitRow);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (ConstraintLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(JmXmcSi.tvMemberName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(JmXmcSi.edtAmount);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            AmountInputLayout amountInputLayout = (AmountInputLayout) viewFindViewById4;
            this.zYD7SXW6 = amountInputLayout;
            View viewFindViewById5 = view.findViewById(JmXmcSi.chatHeadViewMember);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.xINpNt2d = (ChatHeadView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(JmXmcSi.ivPaid);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.fdmP9GD = (ImageView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(JmXmcSi.divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.vskcqLTQ = viewFindViewById7;
            int i10 = NUIvmoc.chat_color_8A101010;
            amountInputLayout.setTextColor(i10);
            amountInputLayout.setTextHintColor(i10);
            amountInputLayout.setAllowOnlyZero(true);
            amountInputLayout.setSetStroke(true);
            amountInputLayout.setTextSize(14.0f);
        }

        public static final void eImdmIyv(MY3jR mY3jR, XbU7b xbU7b, Jg4Z0Io9 jg4Z0Io9, int i10, View view, boolean z10) {
            Double dUTIfLNK0 = mY3jR.zYD7SXW6.uTIfLNK0();
            double dDoubleValue = dUTIfLNK0 != null ? dUTIfLNK0.doubleValue() : 0.0d;
            boolean z11 = dDoubleValue == xbU7b.jAM6dcNA();
            if (!z10 && !z11 && jg4Z0Io9.getCurrentList().size() != 0) {
                jg4Z0Io9.zPJpxWz(i10);
                SFMiYa sFMiYaRjljd6i = jg4Z0Io9.rjljd6i();
                if (sFMiYaRjljd6i != null) {
                    sFMiYaRjljd6i.aXYSYCVY(dDoubleValue, xbU7b);
                }
            }
            Editable text = mY3jR.zYD7SXW6.getEtAmount().getText();
            if (text == null || StringsKt.isBlank(text)) {
                mY3jR.zYD7SXW6.setAmount("0");
            }
            mY3jR.zYD7SXW6.setBackgroundStrokeColor(z10 ? NUIvmoc.chat_color_00B8F5 : NUIvmoc.chat_color_21101010);
            mY3jR.zYD7SXW6.setTextColor(mY3jR.sMxPLer(z10, !z11 || xbU7b.bsO5Vo()));
        }

        public static final Unit mK94T(MY3jR mY3jR, Jg4Z0Io9 jg4Z0Io9, XbU7b xbU7b, String str) {
            SFMiYa sFMiYaRjljd6i;
            Intrinsics.checkNotNullParameter(str, "str");
            if (mY3jR.zYD7SXW6.getEtAmount().isFocused() && (sFMiYaRjljd6i = jg4Z0Io9.rjljd6i()) != null) {
                String strRtsRj = xbU7b.rtsRj();
                String strGOqrBax = Lx1jI.gOqrBax(str);
                Intrinsics.checkNotNullExpressionValue(strGOqrBax, "getCleanString(...)");
                Double doubleOrNull = StringsKt.toDoubleOrNull(strGOqrBax);
                sFMiYaRjljd6i.eszJ2B0a(strRtsRj, doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d, xbU7b.jAM6dcNA());
            }
            AmountInputLayout amountInputLayout = mY3jR.zYD7SXW6;
            int i10 = NUIvmoc.chat_color_00B8F5;
            amountInputLayout.setTextColor(i10);
            if (mY3jR.zYD7SXW6.hasFocus()) {
                mY3jR.zYD7SXW6.setBackgroundStrokeColor(i10);
            }
            AmountInputLayout amountInputLayout2 = mY3jR.zYD7SXW6;
            if (!Intrinsics.areEqual(str, "")) {
                i10 = NUIvmoc.chat_color_8A101010;
            }
            amountInputLayout2.setTextHintColor(i10);
            return Unit.INSTANCE;
        }

        public final void c1pvtY(final int i10, final XbU7b splitModel) {
            String strQLLw0g;
            Intrinsics.checkNotNullParameter(splitModel, "splitModel");
            if (splitModel.jdF33N()) {
                this.vo5p9AUA.setAlpha(0.5f);
                splitModel.z3luKc(false);
            } else {
                this.vo5p9AUA.setAlpha(1.0f);
            }
            this.zYD7SXW6.setTextChangeListener(null);
            TextView textView = this.gmzPK;
            if (splitModel.eTQUrp()) {
                Bv3FS.nyeBEo(this.fdmP9GD);
                strQLLw0g = this.itemView.getContext().getString(LksRT6.chat_you);
            } else {
                Bv3FS.qLLw0g(this.fdmP9GD);
                strQLLw0g = splitModel.qLLw0g();
            }
            textView.setText(strQLLw0g);
            String string = splitModel.eTQUrp() ? this.itemView.getContext().getString(LksRT6.chat_already_paid) : splitModel.oZ7qYn();
            Intrinsics.checkNotNull(string);
            this.njNibPNp.setText(splitModel.jdF33N() ? this.itemView.getContext().getString(LksRT6.chat_account_deactivated) : string);
            Bv3FS.eTQUrp(this.njNibPNp, splitModel.jdF33N() || !StringsKt.isBlank(string));
            this.xINpNt2d.setUI(splitModel.yxejkub(), splitModel.qLLw0g());
            this.zYD7SXW6.setAmount(ItX6BnZf.aXYSYCVY(splitModel.jAM6dcNA(), 0, null, 3, null));
            this.zYD7SXW6.setTouchEnable(splitModel.eImdmIyv());
            Bv3FS.eTQUrp(this.vskcqLTQ, splitModel.n84TFkA9());
            AmountInputLayout amountInputLayout = this.zYD7SXW6;
            amountInputLayout.setTextColor(sMxPLer(amountInputLayout.hasFocus(), splitModel.bsO5Vo()));
            if (this.zYD7SXW6.getEtAmount().isFocused()) {
                this.zYD7SXW6.getEtAmount().selectAll();
            }
            CustomAmountTextInputEditText etAmount = this.zYD7SXW6.getEtAmount();
            final Jg4Z0Io9 jg4Z0Io9 = this.pz7TsV;
            etAmount.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: g2.AXWzg4r
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    Jg4Z0Io9.MY3jR.eImdmIyv(this.njNibPNp, splitModel, jg4Z0Io9, i10, view, z10);
                }
            });
            AmountInputLayout amountInputLayout2 = this.zYD7SXW6;
            final Jg4Z0Io9 jg4Z0Io10 = this.pz7TsV;
            amountInputLayout2.setTextChangeListener(new Function1() { // from class: g2.JmXmcSi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Jg4Z0Io9.MY3jR.mK94T(this.njNibPNp, jg4Z0Io10, splitModel, (String) obj);
                }
            });
        }

        public final int sMxPLer(boolean z10, boolean z11) {
            if (z10) {
                return NUIvmoc.chat_color_00B8F5;
            }
            return z11 ? NUIvmoc.chat_color_101010 : NUIvmoc.chat_color_54101010;
        }
    }

    public Jg4Z0Io9() {
        super(new O5Z56VT6());
        this.vo5p9AUA = 1;
        this.zYD7SXW6 = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        super.getItemViewType(i10);
        return getItem(i10) instanceof XbU7b ? this.vo5p9AUA : this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LNd998w lNd998w = (LNd998w) getItem(holder.getAdapterPosition());
        if (holder instanceof MY3jR) {
            MY3jR mY3jR = (MY3jR) holder;
            int adapterPosition = mY3jR.getAdapterPosition();
            Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type com.paytm.android.chat.data.models.groups.SplitModel");
            mY3jR.c1pvtY(adapterPosition, (XbU7b) lNd998w);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 != this.vo5p9AUA) {
            return new AAnYcst(LayoutInflater.from(parent.getContext()).inflate(com.paytm.android.chat.Jg4Z0Io9.chat_split_divider, parent, false));
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(com.paytm.android.chat.Jg4Z0Io9.chat_split_row_layout, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    public final void qLLw0g(SFMiYa sFMiYa) {
        this.gmzPK = sFMiYa;
    }

    public final SFMiYa rjljd6i() {
        return this.gmzPK;
    }

    public final void zPJpxWz(int i10) {
        this.zYD7SXW6 = i10;
    }
}
