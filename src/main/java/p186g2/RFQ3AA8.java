package p186g2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.Gyx10a;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.AXWzg4r;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.NUIvmoc;
import com.paytm.android.chat.contact.GU39Hcg;
import com.paytm.android.chat.contact.LNd998w;
import com.paytm.android.chat.view.ChatHeadView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 extends Gyx10a {
    public final AAnYcst njNibPNp;
    public final GU39Hcg vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void rJCQt16(LNd998w lNd998w);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final ImageView fdmP9GD;
        public final TextView gmzPK;
        public final ChatHeadView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ RFQ3AA8 vskcqLTQ;
        public final View xINpNt2d;
        public final TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(RFQ3AA8 rfq3aa8, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.vskcqLTQ = rfq3aa8;
            View viewFindViewById = itemView.findViewById(JmXmcSi.tv_initials);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (ChatHeadView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(JmXmcSi.tv_contact_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(JmXmcSi.tv_contact_number);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(JmXmcSi.tv_already_added_member);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.zYD7SXW6 = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(JmXmcSi.divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.xINpNt2d = viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(JmXmcSi.iv_selected_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.fdmP9GD = (ImageView) viewFindViewById6;
        }

        public static final void sMxPLer(boolean z10, RFQ3AA8 rfq3aa8, LNd998w lNd998w, View view) {
            if (z10) {
                return;
            }
            rfq3aa8.zPJpxWz().rJCQt16(lNd998w);
        }

        public final void bsO5Vo(final LNd998w contactModel) {
            Intrinsics.checkNotNullParameter(contactModel, "contactModel");
            String strDUI84 = contactModel.dUI84();
            String strIvfTYNl = contactModel.ivfTYNl();
            String strOsx7Pl0E = contactModel.osx7Pl0E();
            TextView textView = this.vo5p9AUA;
            textView.setTypeface(textView.getTypeface(), 1);
            Boolean boolOZ7qYn = contactModel.oZ7qYn();
            Boolean bool = Boolean.TRUE;
            final boolean zAreEqual = Intrinsics.areEqual(boolOZ7qYn, bool);
            if (Intrinsics.areEqual(contactModel.zPJpxWz(), bool) || zAreEqual) {
                if (zAreEqual) {
                    this.fdmP9GD.setImageResource(AXWzg4r.ic_deselect_member);
                } else {
                    this.fdmP9GD.setImageResource(AXWzg4r.chat_icon_selected);
                }
                Bv3FS.nyeBEo(this.fdmP9GD);
            } else {
                Bv3FS.qLLw0g(this.fdmP9GD);
            }
            this.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), zAreEqual ? NUIvmoc.chat_color_54101010 : NUIvmoc.chat_color_101010));
            if (strIvfTYNl != null && !StringsKt.isBlank(strIvfTYNl)) {
                this.vo5p9AUA.setText(strIvfTYNl);
            }
            Bv3FS.eTQUrp(this.zYD7SXW6, zAreEqual);
            Bv3FS.eImdmIyv(this.gmzPK, zAreEqual);
            if (strOsx7Pl0E != null && !StringsKt.isBlank(strOsx7Pl0E)) {
                this.gmzPK.setText(contactModel.eLbhX59K());
            }
            if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                this.njNibPNp.setUI(this.vskcqLTQ.rjljd6i().eLbhX59K(contactModel.zDWsfFRp()), strIvfTYNl, strIvfTYNl, strOsx7Pl0E);
            } else {
                this.njNibPNp.setUI(strDUI84, strIvfTYNl, strIvfTYNl, strOsx7Pl0E);
            }
            Bv3FS.eTQUrp(this.xINpNt2d, contactModel.rjljd6i());
            View view = this.itemView;
            final RFQ3AA8 rfq3aa8 = this.vskcqLTQ;
            view.setOnClickListener(new View.OnClickListener() { // from class: g2.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RFQ3AA8.MY3jR.sMxPLer(zAreEqual, rfq3aa8, contactModel, view2);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(AAnYcst listener, GU39Hcg contactsManager) {
        super(new p186g2.MY3jR());
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(contactsManager, "contactsManager");
        this.njNibPNp = listener;
        this.vo5p9AUA = contactsManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(i10);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.paytm.android.chat.contact.ChatAddMembersItemModel");
        ((MY3jR) holder).bsO5Vo((LNd998w) item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Jg4Z0Io9.chat_contact_list_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new MY3jR(this, viewInflate);
    }

    public final GU39Hcg rjljd6i() {
        return this.vo5p9AUA;
    }

    public final AAnYcst zPJpxWz() {
        return this.njNibPNp;
    }
}
