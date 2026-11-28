package net.one97.paytm.phoenix.MenuDialog;

import Li.Lx1jI;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.O5Z56VT6;
import net.one97.paytm.phoenix.data.PhoenixMenuDialogItems;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends RecyclerView.GU39Hcg {
    public MY3jR gmzPK;
    public List njNibPNp;
    public Lx1jI vo5p9AUA;

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.MenuDialog.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C1816AAnYcst extends RecyclerView.GMtmhHQ {
        public TextView gmzPK;
        public final View njNibPNp;
        public ImageView vo5p9AUA;
        public final /* synthetic */ AAnYcst xINpNt2d;
        public PhoenixMenuDialogItems zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1816AAnYcst(AAnYcst aAnYcst, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.xINpNt2d = aAnYcst;
            this.njNibPNp = view;
            Lx1jI lx1jI = aAnYcst.vo5p9AUA;
            Lx1jI lx1jI2 = null;
            if (lx1jI == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                lx1jI = null;
            }
            this.vo5p9AUA = lx1jI.vo5p9AUA;
            Lx1jI lx1jI3 = aAnYcst.vo5p9AUA;
            if (lx1jI3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                lx1jI2 = lx1jI3;
            }
            this.gmzPK = lx1jI2.gmzPK;
        }

        public final void n84TFkA9(PhoenixMenuDialogItems menuDialogSheetItems, int i10) {
            Intrinsics.checkNotNullParameter(menuDialogSheetItems, "menuDialogSheetItems");
            this.zYD7SXW6 = menuDialogSheetItems;
            TextView textView = this.gmzPK;
            if (textView != null) {
                textView.setText(menuDialogSheetItems.getDescription());
            }
            if (i10 == 0) {
                ImageView imageView = this.vo5p9AUA;
                if (imageView != null) {
                    imageView.setBackgroundResource(O5Z56VT6.ic_invite_friends);
                }
                this.njNibPNp.setContentDescription("Double tap to share miniapp");
            }
            if (i10 == 1) {
                ImageView imageView2 = this.vo5p9AUA;
                if (imageView2 != null) {
                    imageView2.setBackgroundResource(O5Z56VT6.ic_add_to_homescreen);
                }
                this.njNibPNp.setContentDescription("Double tap to add shortcut for miniapp");
            }
            if (i10 == 2) {
                ImageView imageView3 = this.vo5p9AUA;
                if (imageView3 != null) {
                    imageView3.setBackgroundResource(O5Z56VT6.ic_revoke_consent);
                }
                this.njNibPNp.setContentDescription("Double tap to logout of miniapp");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void lMYBjm1Z(PhoenixMenuDialogItems phoenixMenuDialogItems);
    }

    public AAnYcst(List list, MY3jR mListener) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.njNibPNp = list;
        this.gmzPK = mListener;
    }

    public static final void q1ORKN(AAnYcst aAnYcst, PhoenixMenuDialogItems phoenixMenuDialogItems, View view) {
        aAnYcst.gmzPK.lMYBjm1Z(phoenixMenuDialogItems);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.njNibPNp;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C1816AAnYcst holder, int i10) {
        final PhoenixMenuDialogItems phoenixMenuDialogItems;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List list = this.njNibPNp;
        if (list == null || (phoenixMenuDialogItems = (PhoenixMenuDialogItems) list.get(i10)) == null) {
            return;
        }
        holder.n84TFkA9(phoenixMenuDialogItems, i10);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.MenuDialog.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AAnYcst.q1ORKN(this.njNibPNp, phoenixMenuDialogItems, view);
            }
        });
        if (i10 == 1) {
            if (Build.VERSION.SDK_INT <= 25) {
                holder.itemView.setVisibility(8);
                holder.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
            } else {
                holder.itemView.setVisibility(0);
                holder.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public C1816AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Lx1jI lx1jIELbhX59K = Lx1jI.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        this.vo5p9AUA = lx1jIELbhX59K;
        if (lx1jIELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lx1jIELbhX59K = null;
        }
        ConstraintLayout root = lx1jIELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return new C1816AAnYcst(this, root);
    }
}
