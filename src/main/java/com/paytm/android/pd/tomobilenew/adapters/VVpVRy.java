package com.paytm.android.pd.tomobilenew.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VVpVRy extends androidx.recyclerview.widget.Gyx10a {
    public RFQ3AA8 gmzPK;
    public final AAnYcst njNibPNp;
    public final boolean vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(ReceiverUserState receiverUserState);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final com.paytm.android.pd.databinding.JQAVH njNibPNp;
        public final /* synthetic */ VVpVRy vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(VVpVRy vVpVRy, com.paytm.android.pd.databinding.JQAVH binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = vVpVRy;
            this.njNibPNp = binding;
        }

        public final void n84TFkA9(com.paytm.android.pd.tomobile.entity.N1vNRFSd n1vNRFSd) {
            this.njNibPNp.vo5p9AUA.setText(n1vNRFSd != null ? n1vNRFSd.getTitle() : null);
            this.njNibPNp.vo5p9AUA.setContentDescription((n1vNRFSd != null ? n1vNRFSd.getTitle() : null) + "Section Header");
            com.paytm.android.pd.tomobile.W7Cnq5.rtsRj(this.njNibPNp.gmzPK, n1vNRFSd != null ? n1vNRFSd.getSubtitle() : null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final com.paytm.android.pd.databinding.Bv3FS njNibPNp;
        public final /* synthetic */ VVpVRy vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(VVpVRy vVpVRy, com.paytm.android.pd.databinding.Bv3FS binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = vVpVRy;
            this.njNibPNp = binding;
        }

        public static final void sMxPLer(VVpVRy vVpVRy, ContactDetail contactDetail, View view) {
            vVpVRy.njNibPNp.eszJ2B0a(contactDetail != null ? contactDetail.getReceiverUserState() : null);
        }

        public final void bsO5Vo(final ContactDetail contactDetail) {
            this.njNibPNp.getRoot().setBackgroundResource(p760z3.Lx1jI.v3_rounded_section_bg);
            com.paytm.android.pd.tomobile.W7Cnq5.jAM6dcNA(this.njNibPNp.vskcqLTQ, contactDetail != null ? contactDetail.getDisplayName() : null);
            if (!com.paytm.android.pd.tomobile.W7Cnq5.c1pvtY(contactDetail != null ? contactDetail.getDisplayName() : null)) {
                this.njNibPNp.fdmP9GD.setImageResource(p760z3.Lx1jI.pd_new_default_user_avatar);
            }
            boolean z10 = false;
            boolean z11 = (contactDetail != null ? contactDetail.getReceiverUserState() : null) != ReceiverUserState.INVITE;
            TextView payCta = this.njNibPNp.dNE3s;
            Intrinsics.checkNotNullExpressionValue(payCta, "payCta");
            com.paytm.android.pd.tomobile.W7Cnq5.n84TFkA9(payCta, z11 && this.vo5p9AUA.vo5p9AUA);
            ImageView ivChevron = this.njNibPNp.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(ivChevron, "ivChevron");
            if (z11 && !this.vo5p9AUA.vo5p9AUA) {
                z10 = true;
            }
            com.paytm.android.pd.tomobile.W7Cnq5.n84TFkA9(ivChevron, z10);
            final VVpVRy vVpVRy = this.vo5p9AUA;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.adapters.SFMiYa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VVpVRy.RFQ3AA8.sMxPLer(vVpVRy, contactDetail, view);
                }
            };
            this.njNibPNp.getRoot().setOnClickListener(onClickListener);
            this.njNibPNp.dNE3s.setOnClickListener(onClickListener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VVpVRy(AAnYcst listener, boolean z10) {
        super(new VI3TfJlk());
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
        this.vo5p9AUA = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        IJRDataModel iJRDataModel = (IJRDataModel) getItem(i10);
        if (iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd) {
            return com.paytm.android.pd.tomobile.N1vNRFSd.LABEL.getType();
        }
        if (iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.Lx1jI) {
            return com.paytm.android.pd.tomobile.N1vNRFSd.CONTACT.getType();
        }
        return -99;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        IJRDataModel iJRDataModel = (IJRDataModel) getItem(i10);
        if (holder instanceof MY3jR) {
            ((MY3jR) holder).n84TFkA9(iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd ? (com.paytm.android.pd.tomobile.entity.N1vNRFSd) iJRDataModel : null);
        } else if (holder instanceof RFQ3AA8) {
            ((RFQ3AA8) holder).bsO5Vo(iJRDataModel instanceof ContactDetail ? (ContactDetail) iJRDataModel : null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == com.paytm.android.pd.tomobile.N1vNRFSd.LABEL.getType()) {
            com.paytm.android.pd.databinding.JQAVH jqavhELbhX59K = com.paytm.android.pd.databinding.JQAVH.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNull(jqavhELbhX59K);
            return new MY3jR(this, jqavhELbhX59K);
        }
        com.paytm.android.pd.databinding.Bv3FS bv3FSELbhX59K = com.paytm.android.pd.databinding.Bv3FS.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNull(bv3FSELbhX59K);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this, bv3FSELbhX59K);
        this.gmzPK = rfq3aa8;
        return rfq3aa8;
    }

    public final void qLLw0g(String strTitle, String strSubTitle, ContactDetail contactDetail) {
        Intrinsics.checkNotNullParameter(strTitle, "strTitle");
        Intrinsics.checkNotNullParameter(strSubTitle, "strSubTitle");
        Intrinsics.checkNotNullParameter(contactDetail, "contactDetail");
        ArrayList arrayList = new ArrayList();
        com.paytm.android.pd.tomobile.entity.N1vNRFSd n1vNRFSd = new com.paytm.android.pd.tomobile.entity.N1vNRFSd();
        n1vNRFSd.setTitle(strTitle);
        n1vNRFSd.setSubtitle(strSubTitle);
        arrayList.add(n1vNRFSd);
        arrayList.add(contactDetail);
        submitList(CollectionsKt.toList(arrayList));
    }
}
