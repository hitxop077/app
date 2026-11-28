package p186g2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.Gyx10a;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.contact.GU39Hcg;
import com.paytm.android.chat.contact.XbU7b;
import com.paytm.android.chat.view.ChatHeadView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 extends Gyx10a {
    public final AAnYcst njNibPNp;
    public final GU39Hcg vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void fIz14cTt(XbU7b xbU7b);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ W7Cnq5 fdmP9GD;
        public final TextView gmzPK;
        public final ChatHeadView njNibPNp;
        public final TextView vo5p9AUA;
        public final View xINpNt2d;
        public final ImageView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(W7Cnq5 w7Cnq5, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.fdmP9GD = w7Cnq5;
            View viewFindViewById = itemView.findViewById(JmXmcSi.tv_initials);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (ChatHeadView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(JmXmcSi.tv_contact_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(JmXmcSi.tv_contact_number);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(JmXmcSi.iv_selected_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.zYD7SXW6 = (ImageView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(JmXmcSi.divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.xINpNt2d = viewFindViewById5;
        }

        public static final void sMxPLer(W7Cnq5 w7Cnq5, XbU7b xbU7b, View view) throws CloneNotSupportedException {
            AAnYcst aAnYcstZPJpxWz = w7Cnq5.zPJpxWz();
            Object objClone = xbU7b.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.paytm.android.chat.contact.ChatContactItemModel");
            aAnYcstZPJpxWz.fIz14cTt((XbU7b) objClone);
        }

        public final void bsO5Vo(final XbU7b contactModel) {
            Intrinsics.checkNotNullParameter(contactModel, "contactModel");
            String photoUri = contactModel.getPhotoUri();
            String name = contactModel.getName();
            String strOsx7Pl0E = com.paytm.android.chat.utils.GU39Hcg.osx7Pl0E(null, contactModel.getPhnNo());
            TextView textView = this.vo5p9AUA;
            textView.setTypeface(textView.getTypeface(), 1);
            if (contactModel.isSelected()) {
                Bv3FS.nyeBEo(this.zYD7SXW6);
            } else {
                Bv3FS.qLLw0g(this.zYD7SXW6);
            }
            String strGA0EO = Bv3FS.gA0EO(name);
            if (strGA0EO != null) {
                this.vo5p9AUA.setText(strGA0EO);
            }
            String strGA0EO2 = Bv3FS.gA0EO(strOsx7Pl0E);
            if (strGA0EO2 != null) {
                this.gmzPK.setText(strGA0EO2);
            }
            if (photoUri == null || photoUri.length() == 0) {
                this.njNibPNp.setUI(this.fdmP9GD.rjljd6i().eLbhX59K(contactModel.getFeatureJson()), name, name, strOsx7Pl0E);
            } else {
                this.njNibPNp.setUI(photoUri, name, name, strOsx7Pl0E);
            }
            View view = this.itemView;
            final W7Cnq5 w7Cnq5 = this.fdmP9GD;
            view.setOnClickListener(new View.OnClickListener() { // from class: g2.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws CloneNotSupportedException {
                    W7Cnq5.MY3jR.sMxPLer(w7Cnq5, contactModel, view2);
                }
            });
            Bv3FS.eTQUrp(this.xINpNt2d, contactModel.isDividerVisible());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(AAnYcst listener, GU39Hcg contactsManager) {
        super(new N1vNRFSd());
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(contactsManager, "contactsManager");
        this.njNibPNp = listener;
        this.vo5p9AUA = contactsManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(i10);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.paytm.android.chat.contact.ChatContactItemModel");
        ((MY3jR) holder).bsO5Vo((XbU7b) item);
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
