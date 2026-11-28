package p186g2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.Gyx10a;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.AXWzg4r;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.NUIvmoc;
import com.paytm.android.chat.bean.RegistrationStatus;
import com.paytm.android.chat.utils.GU39Hcg;
import com.paytm.android.chat.view.ChatHeadView;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p217h2.TPlO3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Bv3FS extends Gyx10a {
    public AAnYcst gmzPK;
    public final String njNibPNp;
    public final RFQ3AA8 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void rCZ0V(TPlO3 tPlO3);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ Bv3FS dNE3s;
        public final ImageView fdmP9GD;
        public final TextView gmzPK;
        public final ConstraintLayout njNibPNp;
        public final ImageView pz7TsV;
        public final ChatHeadView vo5p9AUA;
        public final View vskcqLTQ;
        public final TextView xINpNt2d;
        public final TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Bv3FS bv3FS, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.dNE3s = bv3FS;
            View viewFindViewById = itemView.findViewById(JmXmcSi.cl_parent);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (ConstraintLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(JmXmcSi.tv_initials);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (ChatHeadView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(JmXmcSi.tv_contact_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(JmXmcSi.tv_contact_number);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.zYD7SXW6 = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(JmXmcSi.tv_role);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.xINpNt2d = (TextView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(JmXmcSi.iv_selected_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.fdmP9GD = (ImageView) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(JmXmcSi.divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.vskcqLTQ = viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(JmXmcSi.iv_crown);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.pz7TsV = (ImageView) viewFindViewById8;
        }

        private final void c1pvtY(float f10) {
            this.gmzPK.setAlpha(f10);
            this.zYD7SXW6.setAlpha(f10);
            this.vo5p9AUA.setAlpha(f10);
        }

        public static final void sMxPLer(TPlO3 tPlO3, Bv3FS bv3FS, View view) {
            AAnYcst aAnYcstQLLw0g;
            if (!tPlO3.fk0tr() || tPlO3.mK94T() == RegistrationStatus.DELETED_ON_PAYTM || Intrinsics.areEqual(tPlO3.f4bPf(), Boolean.TRUE) || (aAnYcstQLLw0g = bv3FS.qLLw0g()) == null) {
                return;
            }
            aAnYcstQLLw0g.rCZ0V(tPlO3);
        }

        public final void bsO5Vo(final TPlO3 user, int i10) {
            Intrinsics.checkNotNullParameter(user, "user");
            Boolean boolF4bPf = user.f4bPf();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolF4bPf, bool) || user.mK94T() == RegistrationStatus.DELETED_ON_PAYTM) {
                this.itemView.setClickable(false);
                user.rrOpSI(false);
                c1pvtY(0.5f);
            } else {
                c1pvtY(1.0f);
            }
            String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(user.oyaOvpOs());
            if (strGA0EO != null) {
                TextView textView = this.gmzPK;
                if (user.ceTXybVl()) {
                    strGA0EO = this.itemView.getContext().getString(LksRT6.chat_you);
                }
                textView.setText(strGA0EO);
            }
            if (user.ceTXybVl()) {
                if (user.bsO5Vo() != null) {
                    this.zYD7SXW6.setText(GU39Hcg.osx7Pl0E(this.dNE3s.njNibPNp, user.bsO5Vo()));
                } else {
                    com.paytm.android.chat.Bv3FS.qLLw0g(this.zYD7SXW6);
                }
            } else if (Intrinsics.areEqual(user.f4bPf(), bool) || user.mK94T() == RegistrationStatus.DELETED_ON_PAYTM) {
                this.zYD7SXW6.setText(this.itemView.getContext().getString(LksRT6.chat_account_deactivated));
            } else {
                String strUYRSwDm = user.uYRSwDm();
                if (strUYRSwDm == null || StringsKt.isBlank(strUYRSwDm)) {
                    com.paytm.android.chat.Bv3FS.qLLw0g(this.zYD7SXW6);
                } else {
                    com.paytm.android.chat.Bv3FS.nyeBEo(this.zYD7SXW6);
                    this.zYD7SXW6.setText(strUYRSwDm);
                }
            }
            String strOyaOvpOs = user.ceTXybVl() ? "You" : user.oyaOvpOs();
            this.vo5p9AUA.setUI(user.eImdmIyv(), strOyaOvpOs, strOyaOvpOs, user.bsO5Vo());
            if (user.egsKh()) {
                com.paytm.android.chat.Bv3FS.nyeBEo(this.xINpNt2d);
                this.xINpNt2d.setText(this.itemView.getContext().getString(LksRT6.chat_txt_admin));
                if (user.yxejkub() == com.paytm.android.chat.viewmodels.RFQ3AA8.SuperAdmin) {
                    com.paytm.android.chat.Bv3FS.nyeBEo(this.pz7TsV);
                } else {
                    com.paytm.android.chat.Bv3FS.qLLw0g(this.pz7TsV);
                }
            } else {
                com.paytm.android.chat.Bv3FS.qLLw0g(this.xINpNt2d);
            }
            this.fdmP9GD.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.itemView.getContext(), user.ceTXybVl() ? AXWzg4r.ic_deselect_member : AXWzg4r.chat_icon_selected));
            com.paytm.android.chat.Bv3FS.eTQUrp(this.fdmP9GD, user.d3penA());
            View view = this.itemView;
            final Bv3FS bv3FS = this.dNE3s;
            view.setOnClickListener(new View.OnClickListener() { // from class: g2.Lx1jI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Bv3FS.MY3jR.sMxPLer(user, bv3FS, view2);
                }
            });
            if (this.dNE3s.vo5p9AUA == RFQ3AA8.SPLIT_SCREEN && user.d3penA() && !user.ceTXybVl()) {
                ConstraintLayout constraintLayout = this.njNibPNp;
                constraintLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), NUIvmoc.chat_color_012a72_opacity3));
            } else {
                this.njNibPNp.setBackgroundColor(-1);
            }
            com.paytm.android.chat.Bv3FS.eTQUrp(this.vskcqLTQ, i10 != this.dNE3s.getItemCount() - 1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        SPLIT_SCREEN,
        PROFILE_SCREEN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bv3FS(String str, RFQ3AA8 showIn) {
        super(new VVpVRy());
        Intrinsics.checkNotNullParameter(showIn, "showIn");
        this.njNibPNp = str;
        this.vo5p9AUA = showIn;
    }

    public final void mTWLV(AAnYcst aAnYcst) {
        this.gmzPK = aAnYcst;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(i10);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.bsO5Vo((TPlO3) item, i10);
    }

    public final AAnYcst qLLw0g() {
        return this.gmzPK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Jg4Z0Io9.chat_contact_list_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new MY3jR(this, viewInflate);
    }
}
