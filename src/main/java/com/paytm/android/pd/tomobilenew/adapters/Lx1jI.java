package com.paytm.android.pd.tomobilenew.adapters;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import com.paytm.android.pd.tomobile.widgets.CircularImageView;
import com.paytm.android.pd.tomobile.widgets.CircularTextView;
import com.paytm.android.pd.tomobile.widgets.ShimmerFrameLayout;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.Utils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Lx1jI extends androidx.recyclerview.widget.Gyx10a {
    public final O5Z56VT6 njNibPNp;
    public final boolean vo5p9AUA;
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final int zYD7SXW6 = 8;
    public static final float xINpNt2d = Utils.dp2px(6.0f);

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final com.paytm.android.pd.databinding.JQAVH njNibPNp;
        public final /* synthetic */ Lx1jI vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Lx1jI lx1jI, com.paytm.android.pd.databinding.JQAVH binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = lx1jI;
            this.njNibPNp = binding;
        }

        public final void n84TFkA9(com.paytm.android.pd.tomobile.entity.N1vNRFSd n1vNRFSd) {
            this.njNibPNp.vo5p9AUA.setText(n1vNRFSd != null ? n1vNRFSd.getTitle() : null);
            this.njNibPNp.vo5p9AUA.setContentDescription((n1vNRFSd != null ? n1vNRFSd.getTitle() : null) + "Section Header");
            com.paytm.android.pd.tomobile.W7Cnq5.rtsRj(this.njNibPNp.gmzPK, n1vNRFSd != null ? n1vNRFSd.getSubtitle() : null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GMtmhHQ {
        public final com.paytm.android.pd.databinding.SFMiYa njNibPNp;
        public final /* synthetic */ Lx1jI vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Lx1jI lx1jI, com.paytm.android.pd.databinding.SFMiYa binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = lx1jI;
            this.njNibPNp = binding;
        }

        public final void n84TFkA9() {
            this.njNibPNp.gmzPK.uTIfLNK0();
            ShimmerFrameLayout shimmer = this.njNibPNp.gmzPK;
            Intrinsics.checkNotNullExpressionValue(shimmer, "shimmer");
            com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(shimmer, false, 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float eszJ2B0a() {
            return Lx1jI.xINpNt2d;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final com.paytm.android.pd.databinding.Lx1jI njNibPNp;
        public final /* synthetic */ Lx1jI vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Lx1jI lx1jI, com.paytm.android.pd.databinding.Lx1jI binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = lx1jI;
            this.njNibPNp = binding;
        }

        public static final void sMxPLer(ContactDetail contactDetail, Lx1jI lx1jI, RFQ3AA8 rfq3aa8, View view) {
            if (contactDetail != null) {
                if (Intrinsics.areEqual(contactDetail.getIsReceiverItem(), Boolean.TRUE)) {
                    lx1jI.njNibPNp.qTUhfZ(contactDetail);
                } else {
                    lx1jI.njNibPNp.lCjgB6Qn(contactDetail, rfq3aa8.getBindingAdapterPosition());
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:106:0x0213  */
        /* JADX WARN: Code duplicated, block: B:15:0x0041  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        public final void bsO5Vo(final ContactDetail contactDetail, int i10) {
            boolean z10;
            boolean z11;
            int i11;
            String contactName;
            if (i10 != 0) {
                List currentList = this.vo5p9AUA.getCurrentList();
                Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
                if (CollectionsKt.getOrNull(currentList, i10 - 1) instanceof ContactDetail) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            List currentList2 = this.vo5p9AUA.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList2, "getCurrentList(...)");
            if (i10 != CollectionsKt.getLastIndex(currentList2)) {
                List currentList3 = this.vo5p9AUA.getCurrentList();
                Intrinsics.checkNotNullExpressionValue(currentList3, "getCurrentList(...)");
                if (CollectionsKt.getOrNull(currentList3, i10 + 1) instanceof ContactDetail) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            ConstraintLayout root = this.njNibPNp.getRoot();
            if (z10 && z11) {
                i11 = p760z3.Lx1jI.v3_rounded_section_bg;
            } else if (z10) {
                i11 = p760z3.Lx1jI.v3_section_bg_top;
            } else {
                i11 = z11 ? p760z3.Lx1jI.v3_section_bg_bottom : p760z3.Lx1jI.v3_section_bg_middle;
            }
            root.setBackgroundResource(i11);
            AppCompatImageView ivVerifiedTick = this.njNibPNp.cOkM2;
            Intrinsics.checkNotNullExpressionValue(ivVerifiedTick, "ivVerifiedTick");
            ivVerifiedTick.setVisibility(contactDetail != null ? Intrinsics.areEqual(contactDetail.getShowVerifiedTick(), Boolean.TRUE) : false ? 0 : 8);
            if (contactDetail != null ? Intrinsics.areEqual(contactDetail.getShowVerifiedTick(), Boolean.TRUE) : false) {
                this.njNibPNp.cOkM2.setImageResource(StringsKt.equals("MERCHANT", contactDetail.getReceiverType(), true) ? Kc.N1vNRFSd.txn_success_themed : Kc.N1vNRFSd.badge_check_themed_v3);
            }
            TextView textView = this.njNibPNp.qLTwSRg;
            if (contactDetail != null ? Intrinsics.areEqual(contactDetail.getShowBusinessTag(), Boolean.TRUE) : false) {
                textView.setMaxHeight(IntCompanionObject.MAX_VALUE);
                Intrinsics.checkNotNull(textView);
                textView.setVisibility(0);
            } else {
                textView.setMaxHeight(0);
                Intrinsics.checkNotNull(textView);
                textView.setVisibility(8);
            }
            View itemDivider = this.njNibPNp.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(itemDivider, "itemDivider");
            com.paytm.android.pd.tomobile.W7Cnq5.qLLw0g(itemDivider);
            if (contactDetail != null ? Intrinsics.areEqual(contactDetail.getShowContactDataInMapperResult(), Boolean.TRUE) : false) {
                AppCompatImageView appCompatImageView = this.njNibPNp.bBHqyf;
                Intrinsics.checkNotNull(appCompatImageView);
                com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(appCompatImageView, false, 1, null);
                appCompatImageView.setImageResource(Kc.N1vNRFSd.contacts);
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                appCompatImageView.setColorFilter(new PorterDuffColorFilter(com.paytm.android.pd.tomobile.W7Cnq5.mK94T(context, Kc.AAnYcst.iconNeutralMedium), PorterDuff.Mode.SRC_IN));
                AppCompatTextView itemSubtitle = this.njNibPNp.i2VlO;
                Intrinsics.checkNotNullExpressionValue(itemSubtitle, "itemSubtitle");
                com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(itemSubtitle, false, 1, null);
                AppCompatTextView appCompatTextView = this.njNibPNp.i2VlO;
                Lx1jI lx1jI = this.vo5p9AUA;
                String primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
                if (primaryPhoneNumber == null || StringsKt.isBlank(primaryPhoneNumber)) {
                    contactName = contactDetail.getContactName();
                } else {
                    contactName = contactDetail.getContactName() + " - " + contactDetail.getPrimaryPhoneNumber();
                }
                Intrinsics.checkNotNull(appCompatTextView);
                c1pvtY(appCompatTextView, lx1jI.njNibPNp.jAM6dcNA(), contactName);
            } else {
                AppCompatImageView ivInstrument = this.njNibPNp.bBHqyf;
                Intrinsics.checkNotNullExpressionValue(ivInstrument, "ivInstrument");
                com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(ivInstrument);
                AppCompatTextView itemSubtitle2 = this.njNibPNp.i2VlO;
                Intrinsics.checkNotNullExpressionValue(itemSubtitle2, "itemSubtitle");
                com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(itemSubtitle2, false, 1, null);
                AppCompatTextView itemSubtitle3 = this.njNibPNp.i2VlO;
                Intrinsics.checkNotNullExpressionValue(itemSubtitle3, "itemSubtitle");
                c1pvtY(itemSubtitle3, this.vo5p9AUA.njNibPNp.jAM6dcNA(), contactDetail != null ? contactDetail.getContactDisplayDetail() : null);
            }
            com.paytm.android.pd.tomobile.W7Cnq5.jAM6dcNA(this.njNibPNp.dNE3s, contactDetail != null ? contactDetail.getSubText2() : null);
            TextView itemMeta = this.njNibPNp.dNE3s;
            Intrinsics.checkNotNullExpressionValue(itemMeta, "itemMeta");
            com.paytm.android.pd.tomobile.W7Cnq5.eszJ2B0a(itemMeta);
            AppCompatImageView ivStatusIcon = this.njNibPNp.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(ivStatusIcon, "ivStatusIcon");
            com.paytm.android.pd.tomobile.W7Cnq5.oyaOvpOs(ivStatusIcon, contactDetail != null ? contactDetail.getInstrumentImageUrl() : null);
            AppCompatTextView appCompatTextView2 = this.njNibPNp.zigsCJW;
            com.paytm.android.pd.tomobile.W7Cnq5.jAM6dcNA(appCompatTextView2, contactDetail != null ? contactDetail.getDisplayName() : null);
            String contactDisplayDetail = contactDetail != null ? contactDetail.getContactDisplayDetail() : null;
            if (contactDisplayDetail == null || contactDisplayDetail.length() == 0) {
                String subText2 = contactDetail != null ? contactDetail.getSubText2() : null;
                if (subText2 == null || subText2.length() == 0) {
                    appCompatTextView2.setPadding(0, (int) Lx1jI.gmzPK.eszJ2B0a(), 0, 0);
                } else {
                    appCompatTextView2.setPadding(0, 0, 0, 0);
                }
            } else {
                appCompatTextView2.setPadding(0, 0, 0, 0);
            }
            String displayName = contactDetail != null ? contactDetail.getDisplayName() : null;
            String displayImageUrl = contactDetail != null ? contactDetail.getDisplayImageUrl() : null;
            if (displayImageUrl == null || StringsKt.isBlank(displayImageUrl)) {
                if ((displayName == null || StringsKt.isBlank(displayName)) || !com.paytm.android.pd.tomobile.W7Cnq5.c1pvtY(displayName)) {
                    CircularImageView itemImage = this.njNibPNp.vskcqLTQ;
                    Intrinsics.checkNotNullExpressionValue(itemImage, "itemImage");
                    com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(itemImage, false, 1, null);
                    CircularTextView itemInitials = this.njNibPNp.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(itemInitials, "itemInitials");
                    com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(itemInitials);
                    this.njNibPNp.vskcqLTQ.setImageResource(p760z3.Lx1jI.pd_new_default_user_avatar);
                } else {
                    Pair pairZDWsfFRp = Yc.W7Cnq5.zDWsfFRp(displayName);
                    CircularImageView itemImage2 = this.njNibPNp.vskcqLTQ;
                    Intrinsics.checkNotNullExpressionValue(itemImage2, "itemImage");
                    com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(itemImage2);
                    CircularTextView itemInitials2 = this.njNibPNp.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(itemInitials2, "itemInitials");
                    com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(itemInitials2, false, 1, null);
                    this.njNibPNp.pz7TsV.setSolidColor(((Number) pairZDWsfFRp.getFirst()).intValue());
                    this.njNibPNp.pz7TsV.setTextColor(((Number) pairZDWsfFRp.getSecond()).intValue());
                    com.paytm.android.pd.tomobile.W7Cnq5.jAM6dcNA(this.njNibPNp.pz7TsV, com.paytm.android.pd.tomobile.W7Cnq5.zPJpxWz(displayName));
                }
            } else {
                CircularTextView itemInitials3 = this.njNibPNp.pz7TsV;
                Intrinsics.checkNotNullExpressionValue(itemInitials3, "itemInitials");
                com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(itemInitials3);
                CircularImageView itemImage3 = this.njNibPNp.vskcqLTQ;
                Intrinsics.checkNotNullExpressionValue(itemImage3, "itemImage");
                com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(itemImage3, false, 1, null);
                CircularImageView itemImage4 = this.njNibPNp.vskcqLTQ;
                Intrinsics.checkNotNullExpressionValue(itemImage4, "itemImage");
                com.paytm.android.pd.tomobile.W7Cnq5.oyaOvpOs(itemImage4, contactDetail != null ? contactDetail.getDisplayImageUrl() : null);
            }
            final Lx1jI lx1jI2 = this.vo5p9AUA;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.adapters.Bv3FS
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Lx1jI.RFQ3AA8.sMxPLer(contactDetail, lx1jI2, this, view);
                }
            };
            this.njNibPNp.getRoot().setOnClickListener(onClickListener);
            TextView payCta = this.njNibPNp.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(payCta, "payCta");
            com.paytm.android.pd.tomobile.W7Cnq5.n84TFkA9(payCta, this.vo5p9AUA.vo5p9AUA);
            this.njNibPNp.sRtu3PUY.setOnClickListener(onClickListener);
            ImageView ivChevron = this.njNibPNp.ca3iT;
            Intrinsics.checkNotNullExpressionValue(ivChevron, "ivChevron");
            com.paytm.android.pd.tomobile.W7Cnq5.n84TFkA9(ivChevron, !this.vo5p9AUA.vo5p9AUA);
        }

        public final void c1pvtY(TextView textView, String str, String str2) {
            if (str2 == null) {
                com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(textView);
                return;
            }
            if (StringsKt.isBlank(str) || !StringsKt.contains((CharSequence) str2, (CharSequence) str, true)) {
                com.paytm.android.pd.tomobile.W7Cnq5.rtsRj(textView, str2);
                return;
            }
            SpannableString spannableString = new SpannableString(str2);
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, str, 0, true, 2, (Object) null);
            int length = str.length() + iIndexOf$default;
            Context context = textView.getContext();
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(context, com.paytm.android.pd.tomobile.W7Cnq5.eTQUrp(context2, p760z3.GU39Hcg.textNeutralStrong))), iIndexOf$default, length, 33);
            spannableString.setSpan(new StyleSpan(1), iIndexOf$default, length, 33);
            textView.setText(spannableString);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(O5Z56VT6 listener, boolean z10) {
        super(new AXWzg4r());
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
        this.vo5p9AUA = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        IJRDataModel iJRDataModel = (IJRDataModel) getItem(i10);
        if (iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd) {
            return com.paytm.android.pd.tomobile.entity.JQAVH.LABEL.getType();
        }
        return iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.Bv3FS ? com.paytm.android.pd.tomobile.entity.JQAVH.SHIMMER.getType() : com.paytm.android.pd.tomobile.entity.JQAVH.CONTACT.getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        IJRDataModel iJRDataModel = (IJRDataModel) getItem(i10);
        if (holder instanceof AAnYcst) {
            com.paytm.android.pd.tomobile.entity.N1vNRFSd n1vNRFSd = iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd ? (com.paytm.android.pd.tomobile.entity.N1vNRFSd) iJRDataModel : null;
            if (n1vNRFSd != null) {
                ((AAnYcst) holder).n84TFkA9(n1vNRFSd);
                return;
            }
            return;
        }
        if (holder instanceof RFQ3AA8) {
            ContactDetail contactDetail = iJRDataModel instanceof ContactDetail ? (ContactDetail) iJRDataModel : null;
            if (contactDetail != null) {
                ((RFQ3AA8) holder).bsO5Vo(contactDetail, i10);
                return;
            }
            return;
        }
        if ((holder instanceof LNd998w) && (iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.Bv3FS)) {
            ((LNd998w) holder).n84TFkA9();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == com.paytm.android.pd.tomobile.entity.JQAVH.LABEL.getType()) {
            com.paytm.android.pd.databinding.JQAVH jqavhELbhX59K = com.paytm.android.pd.databinding.JQAVH.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNull(jqavhELbhX59K);
            return new AAnYcst(this, jqavhELbhX59K);
        }
        if (i10 == com.paytm.android.pd.tomobile.entity.JQAVH.SHIMMER.getType()) {
            com.paytm.android.pd.databinding.SFMiYa sFMiYaELbhX59K = com.paytm.android.pd.databinding.SFMiYa.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNull(sFMiYaELbhX59K);
            return new LNd998w(this, sFMiYaELbhX59K);
        }
        com.paytm.android.pd.databinding.Lx1jI lx1jIELbhX59K = com.paytm.android.pd.databinding.Lx1jI.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNull(lx1jIELbhX59K);
        return new RFQ3AA8(this, lx1jIELbhX59K);
    }
}
