package com.paytmbank.contactDiscovery;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.contactDiscovery.AXWzg4r;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import p072c8.JnxaAci;
import p072c8.MTTopViewBean;
import p072c8.PxxW8Q1;
import p072c8.S9Hj6Bxi;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AXWzg4r extends RecyclerView.GU39Hcg {
    public boolean gmzPK;
    public final MTTopViewBean njNibPNp;
    public final b0 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final JnxaAci njNibPNp;
        public final /* synthetic */ AXWzg4r vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(AXWzg4r aXWzg4r, JnxaAci binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = aXWzg4r;
            this.njNibPNp = binding;
        }

        public static final void bsO5Vo(MTTopViewBean mTTopViewBean, AXWzg4r aXWzg4r, Ref.IntRef intRef, View view) {
            if (mTTopViewBean.getShowSettingOption()) {
                aXWzg4r.vo5p9AUA.rJZoEBN();
            }
            aXWzg4r.vo5p9AUA.znIff(intRef.element == 0);
        }

        public static final void c1pvtY(AXWzg4r aXWzg4r, MY3jR mY3jR, View view) {
            aXWzg4r.gmzPK = false;
            aXWzg4r.notifyItemRemoved(mY3jR.getAdapterPosition());
        }

        public static final void eTQUrp(MY3jR mY3jR, View view) {
            ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
            if (contactInterfaceAXYSYCVY != null) {
                contactInterfaceAXYSYCVY.handleDeepLink(mY3jR.njNibPNp.getRoot().getContext(), S9Hj6Bxi.eszJ2B0a.aXYSYCVY() + "://embed?url=https://www.paytmbank.com/PrivacyPolicy", new Bundle());
            }
        }

        public static final void sMxPLer(MY3jR mY3jR, View view) {
            ConstraintLayout clPermissionDialog = mY3jR.njNibPNp.vo5p9AUA.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(clPermissionDialog, "clPermissionDialog");
            PxxW8Q1.osx7Pl0E(clPermissionDialog);
        }

        public final boolean eImdmIyv() {
            Boolean boolEszJ2B0a = Gyx10a.f1717a.eszJ2B0a();
            Intrinsics.checkNotNull(boolEszJ2B0a);
            return !boolEszJ2B0a.booleanValue();
        }

        public final boolean mK94T(Context context) {
            return VX4rr.eLbhX59K(context);
        }

        public final void n84TFkA9(final MTTopViewBean MTTopViewBean, int i10) {
            Intrinsics.checkNotNullParameter(MTTopViewBean, "MTTopViewBean");
            if (!MTTopViewBean.getIsAdded()) {
                MTTopViewBean.a(true);
                new Bundle().putInt("launch_from", this.vo5p9AUA.vo5p9AUA.lRish());
            }
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (mK94T(context)) {
                ConstraintLayout rootContactCardPermissionLayout = this.njNibPNp.vo5p9AUA.fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(rootContactCardPermissionLayout, "rootContactCardPermissionLayout");
                PxxW8Q1.osx7Pl0E(rootContactCardPermissionLayout);
            } else {
                ConstraintLayout rootContactCardPermissionLayout2 = this.njNibPNp.vo5p9AUA.fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(rootContactCardPermissionLayout2, "rootContactCardPermissionLayout");
                PxxW8Q1.oZ7qYn(rootContactCardPermissionLayout2, false, 1, null);
            }
            this.njNibPNp.vo5p9AUA.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: c8.S104V
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AXWzg4r.MY3jR.sMxPLer(this.njNibPNp, view);
                }
            });
            final Ref.IntRef intRef = new Ref.IntRef();
            if (!eImdmIyv()) {
                intRef.element = 8;
            }
            AppCompatTextView appCompatTextView = this.njNibPNp.vo5p9AUA.vskcqLTQ;
            final AXWzg4r aXWzg4r = this.vo5p9AUA;
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: c8.Xad7syi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AXWzg4r.MY3jR.bsO5Vo(MTTopViewBean, aXWzg4r, intRef, view);
                }
            });
            AppCompatImageView appCompatImageView = this.njNibPNp.vo5p9AUA.zYD7SXW6;
            final AXWzg4r aXWzg4r2 = this.vo5p9AUA;
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: c8.MHwrO
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AXWzg4r.MY3jR.c1pvtY(aXWzg4r2, this, view);
                }
            });
            ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
            if (contactInterfaceAXYSYCVY == null || !contactInterfaceAXYSYCVY.getBooleanFromGTM("pbIsMtContactPermissionPrivacyTextVisible", true)) {
                return;
            }
            AppCompatTextView tvPolicy = this.njNibPNp.vo5p9AUA.dNE3s;
            Intrinsics.checkNotNullExpressionValue(tvPolicy, "tvPolicy");
            PxxW8Q1.oZ7qYn(tvPolicy, false, 1, null);
            this.njNibPNp.vo5p9AUA.dNE3s.setOnClickListener(new View.OnClickListener() { // from class: c8.DuA2vx
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AXWzg4r.MY3jR.eTQUrp(this.njNibPNp, view);
                }
            });
        }
    }

    public AXWzg4r(MTTopViewBean mtTopViewBean, b0 viewModel) {
        Intrinsics.checkNotNullParameter(mtTopViewBean, "mtTopViewBean");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.njNibPNp = mtTopViewBean;
        this.vo5p9AUA = viewModel;
        this.gmzPK = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        JnxaAci jnxaAciAXYSYCVY = JnxaAci.aXYSYCVY(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(jnxaAciAXYSYCVY, "inflate(...)");
        return new MY3jR(this, jnxaAciAXYSYCVY);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.n84TFkA9(this.njNibPNp, i10);
    }
}
