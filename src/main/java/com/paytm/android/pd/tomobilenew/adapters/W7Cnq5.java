package com.paytm.android.pd.tomobilenew.adapters;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.pd.common.compose.ZKBAd;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import com.paytm.android.pd.tomobile.widgets.CircularImageView;
import com.paytm.android.pd.tomobile.widgets.CircularTextView;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 extends androidx.recyclerview.widget.Gyx10a {
    public final boolean gmzPK;
    public final Gyx10a njNibPNp;
    public final boolean vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ W7Cnq5 njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(W7Cnq5 w7Cnq5, View v10) {
            super(v10);
            Intrinsics.checkNotNullParameter(v10, "v");
            this.njNibPNp = w7Cnq5;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GMtmhHQ {
        public final ComposeView njNibPNp;
        public final /* synthetic */ W7Cnq5 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ com.paytm.android.pd.tomobile.entity.MY3jR njNibPNp;
            public final /* synthetic */ W7Cnq5 vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.adapters.W7Cnq5$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1115MY3jR implements Function2 {
                public final /* synthetic */ com.paytm.android.pd.tomobile.entity.MY3jR njNibPNp;
                public final /* synthetic */ W7Cnq5 vo5p9AUA;

                public C1115MY3jR(com.paytm.android.pd.tomobile.entity.MY3jR mY3jR, W7Cnq5 w7Cnq5) {
                    this.njNibPNp = mY3jR;
                    this.vo5p9AUA = w7Cnq5;
                }

                public static final Unit ivfTYNl(W7Cnq5 w7Cnq5) {
                    w7Cnq5.njNibPNp.ziEMq();
                    return Unit.INSTANCE;
                }

                public static final Unit zDWsfFRp(W7Cnq5 w7Cnq5) {
                    w7Cnq5.njNibPNp.kYt7w();
                    return Unit.INSTANCE;
                }

                public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-102532593, i10, -1, "com.paytm.android.pd.tomobilenew.adapters.APDNewContactsAdapter.PermissionBigBannerViewHolder.updateData.<anonymous>.<anonymous> (APDNewContactsAdapter.kt:205)");
                    }
                    boolean zIsPermissionBlocked = this.njNibPNp.isPermissionBlocked();
                    sFMiYa.rJCQt16(-391002467);
                    boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA);
                    final W7Cnq5 w7Cnq5 = this.vo5p9AUA;
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.pd.tomobilenew.adapters.GU39Hcg
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return W7Cnq5.LNd998w.MY3jR.C1115MY3jR.zDWsfFRp(w7Cnq5);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    Function0 function0 = (Function0) objSgXstV;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-390997947);
                    boolean zANB31q2 = sFMiYa.aNB31q(this.vo5p9AUA);
                    final W7Cnq5 w7Cnq6 = this.vo5p9AUA;
                    Object objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.adapters.HicDZW
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return W7Cnq5.LNd998w.MY3jR.C1115MY3jR.ivfTYNl(w7Cnq6);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    sFMiYa.uYRSwDm();
                    com.paytm.android.pd.tomobilenew.compose.ui.Lx1jI.osx7Pl0E(null, true, true, zIsPermissionBlocked, function0, (Function0) objSgXstV2, sFMiYa, 432, 1);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            public MY3jR(com.paytm.android.pd.tomobile.entity.MY3jR mY3jR, W7Cnq5 w7Cnq5) {
                this.njNibPNp = mY3jR;
                this.vo5p9AUA = w7Cnq5;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1034723518, i10, -1, "com.paytm.android.pd.tomobilenew.adapters.APDNewContactsAdapter.PermissionBigBannerViewHolder.updateData.<anonymous> (APDNewContactsAdapter.kt:204)");
                }
                Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
                Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
                ZKBAd.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-102532593, true, new C1115MY3jR(this.njNibPNp, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 48, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(W7Cnq5 w7Cnq5, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.vo5p9AUA = w7Cnq5;
            this.njNibPNp = composeView;
        }

        public final void n84TFkA9(com.paytm.android.pd.tomobile.entity.MY3jR item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.njNibPNp.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1034723518, true, new MY3jR(item, this.vo5p9AUA)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final CircularImageView gmzPK;
        public final com.paytm.android.pd.databinding.U080F njNibPNp;
        public final CircularTextView vo5p9AUA;
        public final /* synthetic */ W7Cnq5 zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(W7Cnq5 w7Cnq5, com.paytm.android.pd.databinding.U080F binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.zYD7SXW6 = w7Cnq5;
            this.njNibPNp = binding;
            CircularTextView itemInitials = binding.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(itemInitials, "itemInitials");
            this.vo5p9AUA = itemInitials;
            CircularImageView itemImage = binding.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(itemImage, "itemImage");
            this.gmzPK = itemImage;
        }

        public static final void c1pvtY(ContactDetail contactDetail, W7Cnq5 w7Cnq5, int i10, View view) {
            contactDetail.setEnteredMobileNo(Boolean.TRUE);
            w7Cnq5.njNibPNp.iu8f9oI(contactDetail, i10);
        }

        public final void bsO5Vo(ContactDetail contactDetail) {
            String contactName = contactDetail.getContactName();
            if (!TextUtils.isEmpty(contactDetail.getImageUrl())) {
                this.gmzPK.setVisibility(0);
                this.vo5p9AUA.setVisibility(8);
                com.paytm.android.pd.tomobile.W7Cnq5.mTWLV(this.gmzPK, contactDetail.getImageUrl(), 0, 2, null);
                return;
            }
            String localImageUrl = contactDetail.getLocalImageUrl();
            if (localImageUrl != null && localImageUrl.length() != 0) {
                this.gmzPK.setVisibility(0);
                this.vo5p9AUA.setVisibility(8);
                com.paytm.android.pd.tomobile.W7Cnq5.mTWLV(this.gmzPK, contactDetail.getLocalImageUrl(), 0, 2, null);
            } else {
                if (contactName == null || !com.paytm.android.pd.tomobile.W7Cnq5.c1pvtY(contactName)) {
                    this.gmzPK.setVisibility(0);
                    this.vo5p9AUA.setVisibility(8);
                    this.gmzPK.setImageResource(p760z3.Lx1jI.pd_default_user_avatar);
                    return;
                }
                Pair pairZDWsfFRp = Yc.W7Cnq5.zDWsfFRp(contactName);
                this.gmzPK.setVisibility(8);
                this.vo5p9AUA.setVisibility(0);
                this.vo5p9AUA.setSolidColor(((Number) pairZDWsfFRp.getFirst()).intValue());
                CircularTextView circularTextView = this.vo5p9AUA;
                String contactName2 = contactDetail.getContactName();
                circularTextView.setText(contactName2 != null ? com.paytm.android.pd.tomobile.W7Cnq5.zPJpxWz(contactName2) : null);
                this.vo5p9AUA.setTextColor(((Number) pairZDWsfFRp.getSecond()).intValue());
            }
        }

        public final void eImdmIyv(AppCompatTextView appCompatTextView, String str, Integer num, Integer num2) {
            if (str == null || StringsKt.isBlank(str) || num == null || num2 == null) {
                com.paytm.android.pd.tomobile.W7Cnq5.rtsRj(appCompatTextView, str);
                return;
            }
            SpannableString spannableString = new SpannableString(str);
            Context context = appCompatTextView.getContext();
            Context context2 = appCompatTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(context, com.paytm.android.pd.tomobile.W7Cnq5.eTQUrp(context2, p760z3.GU39Hcg.textNeutralStrong))), num.intValue(), num2.intValue(), 33);
            spannableString.setSpan(new StyleSpan(1), num.intValue(), num2.intValue(), 33);
            appCompatTextView.setText(spannableString);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0044  */
        /* JADX WARN: Code duplicated, block: B:8:0x0021  */
        public final void sMxPLer(final ContactDetail item, final int i10) {
            boolean z10;
            boolean z11;
            int i11;
            Intrinsics.checkNotNullParameter(item, "item");
            if (i10 != 0) {
                List currentList = this.zYD7SXW6.getCurrentList();
                Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
                if (CollectionsKt.getOrNull(currentList, i10 - 1) instanceof ContactDetail) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            List currentList2 = this.zYD7SXW6.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList2, "getCurrentList(...)");
            if (i10 != CollectionsKt.getLastIndex(currentList2)) {
                List currentList3 = this.zYD7SXW6.getCurrentList();
                Intrinsics.checkNotNullExpressionValue(currentList3, "getCurrentList(...)");
                z11 = CollectionsKt.getOrNull(currentList3, i10 + 1) instanceof ContactDetail ? false : true;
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
            View itemDivider = this.njNibPNp.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(itemDivider, "itemDivider");
            com.paytm.android.pd.tomobile.W7Cnq5.sMxPLer(itemDivider, !z11);
            AppCompatTextView itemTitle = this.njNibPNp.dNE3s;
            Intrinsics.checkNotNullExpressionValue(itemTitle, "itemTitle");
            eImdmIyv(itemTitle, item.getContactName(), item.getNameSearchStartIndex(), item.getNameSearchEndIndex());
            AppCompatTextView itemSubtitle = this.njNibPNp.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(itemSubtitle, "itemSubtitle");
            eImdmIyv(itemSubtitle, item.getMobileWithCountryCode(), item.getNumberSearchStartIndex(), item.getNumberSearchEndIndex());
            bsO5Vo(item);
            final W7Cnq5 w7Cnq5 = this.zYD7SXW6;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.adapters.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    W7Cnq5.MY3jR.c1pvtY(item, w7Cnq5, i10, view);
                }
            };
            this.njNibPNp.gmzPK.setOnClickListener(onClickListener);
            TextView payCta = this.njNibPNp.i2VlO;
            Intrinsics.checkNotNullExpressionValue(payCta, "payCta");
            com.paytm.android.pd.tomobile.W7Cnq5.n84TFkA9(payCta, this.zYD7SXW6.vo5p9AUA);
            this.njNibPNp.i2VlO.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends RecyclerView.GMtmhHQ {
        public final com.paytm.android.pd.databinding.GU39Hcg njNibPNp;
        public final /* synthetic */ W7Cnq5 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends ClickableSpan {
            public MY3jR() {
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                N1vNRFSd.this.sMxPLer();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(W7Cnq5 w7Cnq5, com.paytm.android.pd.databinding.GU39Hcg binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = w7Cnq5;
            this.njNibPNp = binding;
        }

        public static final void mK94T(W7Cnq5 w7Cnq5, View view) {
            w7Cnq5.njNibPNp.ziEMq();
        }

        public final void c1pvtY() {
            Context context = this.njNibPNp.getRoot().getContext();
            String string = context != null ? context.getString(p760z3.VI3TfJlk.pd_new_permission_small_banner_privacy_policy) : null;
            if (string == null || string.length() == 0) {
                return;
            }
            MY3jR mY3jR = new MY3jR();
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(context, com.paytm.android.pd.tomobile.W7Cnq5.eTQUrp(context, Kc.AAnYcst.textPrimaryMedium))), 0, spannableString.length(), 33);
            spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            spannableString.setSpan(mY3jR, 0, spannableString.length(), 33);
            AppCompatTextView appCompatTextView = this.njNibPNp.zYD7SXW6;
            CharSequence text = appCompatTextView.getText();
            if (text == null || text.length() == 0) {
                appCompatTextView.setText(spannableString);
                appCompatTextView.setVisibility(0);
            } else {
                appCompatTextView.setText(new SpannableStringBuilder().append(appCompatTextView.getText()).append((CharSequence) " ").append((CharSequence) spannableString));
                appCompatTextView.setVisibility(0);
            }
            appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
        }

        public final void eImdmIyv(com.paytm.android.pd.tomobile.entity.RFQ3AA8 item) {
            Intrinsics.checkNotNullParameter(item, "item");
            com.paytm.android.pd.tomobile.W7Cnq5.rtsRj(this.njNibPNp.xINpNt2d, item.getTitle());
            com.paytm.android.pd.tomobile.W7Cnq5.rtsRj(this.njNibPNp.zYD7SXW6, item.getSubtitle());
            AppCompatTextView ctaAllow = this.njNibPNp.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(ctaAllow, "ctaAllow");
            com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(ctaAllow, false, 1, null);
            AppCompatTextView appCompatTextView = this.njNibPNp.vo5p9AUA;
            final W7Cnq5 w7Cnq5 = this.vo5p9AUA;
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.adapters.JQAVH
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    W7Cnq5.N1vNRFSd.mK94T(w7Cnq5, view);
                }
            });
            if (this.vo5p9AUA.gmzPK) {
                c1pvtY();
            }
        }

        public final void sMxPLer() {
            this.vo5p9AUA.njNibPNp.kYt7w();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final com.paytm.android.pd.databinding.HicDZW njNibPNp;
        public final /* synthetic */ W7Cnq5 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(W7Cnq5 w7Cnq5, com.paytm.android.pd.databinding.HicDZW binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = w7Cnq5;
            this.njNibPNp = binding;
        }

        public final void n84TFkA9(com.paytm.android.pd.tomobile.entity.N1vNRFSd contact) {
            Intrinsics.checkNotNullParameter(contact, "contact");
            this.njNibPNp.vo5p9AUA.setText(contact.getTitle());
            this.njNibPNp.vo5p9AUA.setContentDescription(contact.getTitle() + "Section Header");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(Gyx10a listener, boolean z10) {
        super(new VI3TfJlk());
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
        this.vo5p9AUA = z10;
        this.gmzPK = p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().qCP0O();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        IJRDataModel iJRDataModel = (IJRDataModel) getItem(i10);
        if (iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd) {
            return com.paytm.android.pd.tomobile.N1vNRFSd.LABEL.getType();
        }
        if (iJRDataModel instanceof ContactDetail) {
            return com.paytm.android.pd.tomobile.N1vNRFSd.CONTACT.getType();
        }
        if (iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.RFQ3AA8) {
            return com.paytm.android.pd.tomobile.N1vNRFSd.PERMISSION_BANNER.getType();
        }
        if (iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.MY3jR) {
            return com.paytm.android.pd.tomobile.N1vNRFSd.PERMISSION_BANNER_BIG.getType();
        }
        return -99;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        IJRDataModel iJRDataModel = (IJRDataModel) getItem(i10);
        if (holder instanceof RFQ3AA8) {
            com.paytm.android.pd.tomobile.entity.N1vNRFSd n1vNRFSd = iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd ? (com.paytm.android.pd.tomobile.entity.N1vNRFSd) iJRDataModel : null;
            if (n1vNRFSd != null) {
                ((RFQ3AA8) holder).n84TFkA9(n1vNRFSd);
                return;
            }
            return;
        }
        if (holder instanceof MY3jR) {
            ContactDetail contactDetail = iJRDataModel instanceof ContactDetail ? (ContactDetail) iJRDataModel : null;
            if (contactDetail != null) {
                ((MY3jR) holder).sMxPLer(contactDetail, i10);
                return;
            }
            return;
        }
        if (holder instanceof N1vNRFSd) {
            com.paytm.android.pd.tomobile.entity.RFQ3AA8 rfq3aa8 = iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.RFQ3AA8 ? (com.paytm.android.pd.tomobile.entity.RFQ3AA8) iJRDataModel : null;
            if (rfq3aa8 != null) {
                ((N1vNRFSd) holder).eImdmIyv(rfq3aa8);
                return;
            }
            return;
        }
        if (holder instanceof LNd998w) {
            com.paytm.android.pd.tomobile.entity.MY3jR mY3jR = iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.MY3jR ? (com.paytm.android.pd.tomobile.entity.MY3jR) iJRDataModel : null;
            if (mY3jR != null) {
                ((LNd998w) holder).n84TFkA9(mY3jR);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == com.paytm.android.pd.tomobile.N1vNRFSd.LABEL.getType()) {
            com.paytm.android.pd.databinding.HicDZW hicDZWELbhX59K = com.paytm.android.pd.databinding.HicDZW.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNull(hicDZWELbhX59K);
            return new RFQ3AA8(this, hicDZWELbhX59K);
        }
        if (i10 == com.paytm.android.pd.tomobile.N1vNRFSd.CONTACT.getType()) {
            com.paytm.android.pd.databinding.U080F u080fELbhX59K = com.paytm.android.pd.databinding.U080F.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNull(u080fELbhX59K);
            return new MY3jR(this, u080fELbhX59K);
        }
        if (i10 == com.paytm.android.pd.tomobile.N1vNRFSd.PERMISSION_BANNER.getType()) {
            com.paytm.android.pd.databinding.GU39Hcg gU39HcgELbhX59K = com.paytm.android.pd.databinding.GU39Hcg.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNull(gU39HcgELbhX59K);
            return new N1vNRFSd(this, gU39HcgELbhX59K);
        }
        if (i10 != com.paytm.android.pd.tomobile.N1vNRFSd.PERMISSION_BANNER_BIG.getType()) {
            return new AAnYcst(this, new View(parent.getContext()));
        }
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new LNd998w(this, new ComposeView(context, null, 0, 6, null));
    }
}
