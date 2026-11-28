package p186g2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.contact.GU39Hcg;
import com.paytm.android.chat.contact.XbU7b;
import com.paytm.android.chat.view.ChatHeadView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Gyx10a extends androidx.recyclerview.widget.Gyx10a {
    public final GU39Hcg njNibPNp;
    public MY3jR vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final ImageView gmzPK;
        public final ChatHeadView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ Gyx10a zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Gyx10a gyx10a, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.zYD7SXW6 = gyx10a;
            View viewFindViewById = view.findViewById(JmXmcSi.ivRowPicture);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (ChatHeadView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(JmXmcSi.tvRowName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(JmXmcSi.ivRemoveRow);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (ImageView) viewFindViewById3;
        }

        private final void bsO5Vo(float f10) {
            this.njNibPNp.setAlpha(f10);
            this.vo5p9AUA.setAlpha(f10);
        }

        public static final void c1pvtY(Gyx10a gyx10a, XbU7b xbU7b, View view) throws CloneNotSupportedException {
            MY3jR mY3jRQLLw0g = gyx10a.qLLw0g();
            if (mY3jRQLLw0g != null) {
                Object objClone = xbU7b.clone();
                Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.paytm.android.chat.contact.ChatContactItemModel");
                mY3jRQLLw0g.gOqrBax((XbU7b) objClone);
            }
        }

        public final void sMxPLer(final XbU7b contactModel) {
            Intrinsics.checkNotNullParameter(contactModel, "contactModel");
            bsO5Vo(contactModel.isValidUser() ? 1.0f : 0.5f);
            String photoUri = contactModel.getPhotoUri();
            String name = contactModel.getName();
            String phnNo = contactModel.getPhnNo();
            this.vo5p9AUA.setText(contactModel.getName());
            if (photoUri == null || photoUri.length() == 0) {
                this.njNibPNp.setUI(this.zYD7SXW6.zPJpxWz().eLbhX59K(contactModel.getFeatureJson()), name, name, phnNo);
            } else {
                this.njNibPNp.setUI(photoUri, name, name, phnNo);
            }
            final Gyx10a gyx10a = this.zYD7SXW6;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: g2.NUIvmoc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws CloneNotSupportedException {
                    Gyx10a.AAnYcst.c1pvtY(gyx10a, contactModel, view);
                }
            };
            this.gmzPK.setOnClickListener(onClickListener);
            this.njNibPNp.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void gOqrBax(XbU7b xbU7b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(GU39Hcg contactsManager) {
        super(new N1vNRFSd());
        Intrinsics.checkNotNullParameter(contactsManager, "contactsManager");
        this.njNibPNp = contactsManager;
    }

    public final void mTWLV() {
        this.vo5p9AUA = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        XbU7b xbU7b = (XbU7b) getItem(holder.getAdapterPosition());
        Intrinsics.checkNotNull(xbU7b);
        holder.sMxPLer(xbU7b);
    }

    public final MY3jR qLLw0g() {
        return this.vo5p9AUA;
    }

    public final void rjljd6i(MY3jR onItemClickListener) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.vo5p9AUA = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Jg4Z0Io9.chat_selected_members_row_layout, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new AAnYcst(this, viewInflate);
    }

    public final GU39Hcg zPJpxWz() {
        return this.njNibPNp;
    }
}
