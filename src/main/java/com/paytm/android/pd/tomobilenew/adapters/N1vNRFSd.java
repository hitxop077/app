package com.paytm.android.pd.tomobilenew.adapters;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableString;
import android.text.TextUtils;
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
import androidx.core.view.B7egvu;
import androidx.paging.BgOcqi;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.pd.tomobile.widgets.CircularImageView;
import com.paytm.android.pd.tomobile.widgets.CircularTextView;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd extends BgOcqi {
    public final boolean fdmP9GD;
    public final Lazy vskcqLTQ;
    public final U080F xINpNt2d;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ N1vNRFSd njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(N1vNRFSd n1vNRFSd, View v10) {
            super(v10);
            Intrinsics.checkNotNullParameter(v10, "v");
            this.njNibPNp = n1vNRFSd;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final AppCompatTextView gmzPK;
        public final com.paytm.android.pd.databinding.VI3TfJlk njNibPNp;
        public final CircularTextView vo5p9AUA;
        public final /* synthetic */ N1vNRFSd xINpNt2d;
        public final CircularImageView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(N1vNRFSd n1vNRFSd, com.paytm.android.pd.databinding.VI3TfJlk binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.xINpNt2d = n1vNRFSd;
            this.njNibPNp = binding;
            CircularTextView itemInitials = binding.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(itemInitials, "itemInitials");
            this.vo5p9AUA = itemInitials;
            AppCompatTextView itemTitle = binding.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(itemTitle, "itemTitle");
            this.gmzPK = itemTitle;
            CircularImageView itemImage = binding.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(itemImage, "itemImage");
            this.zYD7SXW6 = itemImage;
        }

        public static final void eImdmIyv(N1vNRFSd n1vNRFSd, com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR c1149MY3jR, int i10, View view) {
            n1vNRFSd.xINpNt2d.g6RGH0(c1149MY3jR, i10);
        }

        public static final boolean eTQUrp(N1vNRFSd n1vNRFSd, com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR c1149MY3jR, int i10, View view) {
            n1vNRFSd.xINpNt2d.q621agW(c1149MY3jR, i10);
            return true;
        }

        public static final void mK94T(N1vNRFSd n1vNRFSd, com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR c1149MY3jR, int i10, View view) {
            n1vNRFSd.xINpNt2d.g6RGH0(c1149MY3jR, i10);
        }

        public final void c1pvtY(final com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR itemUpgraded, final int i10) throws IOException {
            Object objM429constructorimpl;
            Object objM429constructorimpl2;
            int i11;
            String str;
            Intrinsics.checkNotNullParameter(itemUpgraded, "itemUpgraded");
            MPCChatChannel mpcChatChannel = itemUpgraded.eszJ2B0a().getMpcChatChannel();
            Context context = this.itemView.getContext();
            N1vNRFSd n1vNRFSd = this.xINpNt2d;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(N1vNRFSd.rtsRj(n1vNRFSd, i10 - 1));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            boolean z10 = objM429constructorimpl instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR;
            try {
                objM429constructorimpl2 = Result.m429constructorimpl(N1vNRFSd.rtsRj(this.xINpNt2d, i10 + 1));
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                objM429constructorimpl2 = null;
            }
            boolean z11 = objM429constructorimpl2 instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR;
            ConstraintLayout root = this.njNibPNp.getRoot();
            if (!z10 && !z11) {
                i11 = p760z3.Lx1jI.v3_rounded_section_bg;
            } else if (z10) {
                i11 = !z11 ? p760z3.Lx1jI.v3_section_bg_bottom : p760z3.Lx1jI.v3_section_bg_middle;
            } else {
                i11 = p760z3.Lx1jI.v3_section_bg_top;
            }
            root.setBackgroundResource(i11);
            View itemDivider = this.njNibPNp.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(itemDivider, "itemDivider");
            com.paytm.android.pd.tomobile.W7Cnq5.sMxPLer(itemDivider, z11);
            this.xINpNt2d.eTQUrp(this.gmzPK, itemUpgraded.eszJ2B0a().getShowVerifiedNameInTitle() ? mpcChatChannel.verifiedName : mpcChatChannel.channelName);
            if (!itemUpgraded.eszJ2B0a().getShowSubtitle()) {
                AppCompatImageView ivInstrument = this.njNibPNp.bBHqyf;
                Intrinsics.checkNotNullExpressionValue(ivInstrument, "ivInstrument");
                com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(ivInstrument);
                this.xINpNt2d.eTQUrp(this.gmzPK, mpcChatChannel.channelName);
                AppCompatTextView itemSubtitle = this.njNibPNp.i2VlO;
                Intrinsics.checkNotNullExpressionValue(itemSubtitle, "itemSubtitle");
                com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(itemSubtitle);
            } else if (itemUpgraded.eszJ2B0a().getShowVerifiedNameInTitle()) {
                AppCompatImageView appCompatImageView = this.njNibPNp.bBHqyf;
                appCompatImageView.setImageResource(Kc.N1vNRFSd.contacts);
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                appCompatImageView.setColorFilter(new PorterDuffColorFilter(com.paytm.android.pd.tomobile.W7Cnq5.mK94T(context2, Kc.AAnYcst.iconNeutralMedium), PorterDuff.Mode.SRC_IN));
                Intrinsics.checkNotNull(appCompatImageView);
                com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(appCompatImageView, false, 1, null);
                this.xINpNt2d.eTQUrp(this.gmzPK, mpcChatChannel.verifiedName);
                AppCompatTextView itemSubtitle2 = this.njNibPNp.i2VlO;
                Intrinsics.checkNotNullExpressionValue(itemSubtitle2, "itemSubtitle");
                com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(itemSubtitle2, false, 1, null);
                this.njNibPNp.i2VlO.setText(mpcChatChannel.phoneNumber + " - " + mpcChatChannel.contactName);
            } else {
                AppCompatImageView ivInstrument2 = this.njNibPNp.bBHqyf;
                Intrinsics.checkNotNullExpressionValue(ivInstrument2, "ivInstrument");
                com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(ivInstrument2);
                this.xINpNt2d.eTQUrp(this.gmzPK, mpcChatChannel.channelName);
                String strC1pvtY = this.xINpNt2d.c1pvtY(mpcChatChannel);
                if (strC1pvtY == null || (str = mpcChatChannel.subtitle) == null || !StringsKt.contains$default((CharSequence) str, '*', false, 2, (Object) null)) {
                    strC1pvtY = mpcChatChannel.subtitle;
                } else {
                    String str2 = mpcChatChannel.subtitle;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) str2).toString(), "+91", false, 2, (Object) null)) {
                        strC1pvtY = "+91 " + strC1pvtY;
                    }
                }
                N1vNRFSd n1vNRFSd2 = this.xINpNt2d;
                AppCompatTextView itemSubtitle3 = this.njNibPNp.i2VlO;
                Intrinsics.checkNotNullExpressionValue(itemSubtitle3, "itemSubtitle");
                n1vNRFSd2.eTQUrp(itemSubtitle3, strC1pvtY);
            }
            AppCompatTextView itemSubtitle4 = this.njNibPNp.i2VlO;
            Intrinsics.checkNotNullExpressionValue(itemSubtitle4, "itemSubtitle");
            com.paytm.android.pd.tomobile.W7Cnq5.eszJ2B0a(itemSubtitle4);
            if (!TextUtils.isEmpty(mpcChatChannel.channelImageUrl)) {
                com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(this.vo5p9AUA);
                com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(this.zYD7SXW6, false, 1, null);
                com.paytm.android.pd.tomobile.W7Cnq5.mTWLV(this.zYD7SXW6, mpcChatChannel.channelImageUrl, 0, 2, null);
            } else if (com.paytm.android.pd.tomobile.W7Cnq5.c1pvtY(mpcChatChannel.channelName)) {
                com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(this.zYD7SXW6);
                com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(this.vo5p9AUA, false, 1, null);
                this.vo5p9AUA.setText(mpcChatChannel.getInitials());
                this.vo5p9AUA.setSolidColor(itemUpgraded.eszJ2B0a().getAvatarColors().getFirst().intValue());
                this.vo5p9AUA.setTextColor(itemUpgraded.eszJ2B0a().getAvatarColors().getSecond().intValue());
            } else {
                com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(this.zYD7SXW6, false, 1, null);
                com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(this.vo5p9AUA);
                this.zYD7SXW6.setImageResource(p760z3.Lx1jI.pd_default_user_avatar);
            }
            AppCompatImageView ivVerifiedTick = this.njNibPNp.ytgMq;
            Intrinsics.checkNotNullExpressionValue(ivVerifiedTick, "ivVerifiedTick");
            ivVerifiedTick.setVisibility(itemUpgraded.eszJ2B0a().getShowVerifiedTick() ? 0 : 8);
            TextView txtBusinessProfile = this.njNibPNp.nhkrxQ;
            Intrinsics.checkNotNullExpressionValue(txtBusinessProfile, "txtBusinessProfile");
            txtBusinessProfile.setVisibility(itemUpgraded.eszJ2B0a().isBusinessProfile() ? 0 : 8);
            String identifierLine = itemUpgraded.eszJ2B0a().getIdentifierLine();
            if (identifierLine != null) {
                com.paytm.android.pd.tomobile.W7Cnq5.rtsRj(this.njNibPNp.dNE3s, identifierLine);
                AppCompatImageView ivStatusIcon = this.njNibPNp.sRtu3PUY;
                Intrinsics.checkNotNullExpressionValue(ivStatusIcon, "ivStatusIcon");
                com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(ivStatusIcon);
                AppCompatImageView ivFileIcon = this.njNibPNp.ca3iT;
                Intrinsics.checkNotNullExpressionValue(ivFileIcon, "ivFileIcon");
                com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(ivFileIcon);
            } else {
                LastMessage lastMessage = mpcChatChannel.lastMessage;
                if (lastMessage instanceof LastMessage.PaymentMessage) {
                    Intrinsics.checkNotNull(lastMessage, "null cannot be cast to non-null type net.one97.paytm.common.entity.chat.moneytransfer.LastMessage.PaymentMessage");
                    AppCompatImageView ivFileIcon2 = this.njNibPNp.ca3iT;
                    Intrinsics.checkNotNullExpressionValue(ivFileIcon2, "ivFileIcon");
                    com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(ivFileIcon2);
                    TintedDrawable tintedDrawableOZ7qYn = com.paytm.android.pd.common.usecases.Lx1jI.oZ7qYn((LastMessage.PaymentMessage) lastMessage, p760z3.RFQ3AA8.eszJ2B0a().oyaOvpOs());
                    if (tintedDrawableOZ7qYn != null) {
                        this.njNibPNp.sRtu3PUY.setImageResource(tintedDrawableOZ7qYn.getDrawableRes());
                        Integer tintAttrRes = tintedDrawableOZ7qYn.getTintAttrRes();
                        if (tintAttrRes != null) {
                            AppCompatImageView appCompatImageView2 = this.njNibPNp.sRtu3PUY;
                            Context context3 = this.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            appCompatImageView2.setColorFilter(new PorterDuffColorFilter(com.paytm.android.pd.tomobile.W7Cnq5.mK94T(context3, tintAttrRes.intValue()), PorterDuff.Mode.SRC_IN));
                        } else {
                            this.njNibPNp.sRtu3PUY.clearColorFilter();
                        }
                        AppCompatImageView ivStatusIcon2 = this.njNibPNp.sRtu3PUY;
                        Intrinsics.checkNotNullExpressionValue(ivStatusIcon2, "ivStatusIcon");
                        com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(ivStatusIcon2, false, 1, null);
                    } else {
                        AppCompatImageView ivStatusIcon3 = this.njNibPNp.sRtu3PUY;
                        Intrinsics.checkNotNullExpressionValue(ivStatusIcon3, "ivStatusIcon");
                        com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(ivStatusIcon3);
                    }
                    com.paytm.android.pd.tomobile.W7Cnq5.rtsRj(this.njNibPNp.dNE3s, itemUpgraded.eszJ2B0a().getPreviewTextAndDate());
                } else if (lastMessage instanceof LastMessage.OtherMessage) {
                    Intrinsics.checkNotNull(lastMessage, "null cannot be cast to non-null type net.one97.paytm.common.entity.chat.moneytransfer.LastMessage.OtherMessage");
                    LastMessage.OtherMessage otherMessage = (LastMessage.OtherMessage) lastMessage;
                    TintedDrawable tintedDrawableSgCXktTD = p760z3.RFQ3AA8.eszJ2B0a().oyaOvpOs().sgCXktTD(otherMessage.getPrefixIcon());
                    if (tintedDrawableSgCXktTD != null) {
                        this.njNibPNp.ca3iT.setImageResource(tintedDrawableSgCXktTD.getDrawableRes());
                        Integer tintAttrRes2 = tintedDrawableSgCXktTD.getTintAttrRes();
                        if (tintAttrRes2 != null) {
                            AppCompatImageView appCompatImageView3 = this.njNibPNp.ca3iT;
                            Context context4 = this.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                            appCompatImageView3.setColorFilter(new PorterDuffColorFilter(com.paytm.android.pd.tomobile.W7Cnq5.mK94T(context4, tintAttrRes2.intValue()), PorterDuff.Mode.SRC_IN));
                        } else {
                            this.njNibPNp.ca3iT.clearColorFilter();
                        }
                        AppCompatImageView ivFileIcon3 = this.njNibPNp.ca3iT;
                        Intrinsics.checkNotNullExpressionValue(ivFileIcon3, "ivFileIcon");
                        com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(ivFileIcon3, false, 1, null);
                    } else {
                        AppCompatImageView ivFileIcon4 = this.njNibPNp.ca3iT;
                        Intrinsics.checkNotNullExpressionValue(ivFileIcon4, "ivFileIcon");
                        com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(ivFileIcon4);
                    }
                    if (p760z3.RFQ3AA8.eszJ2B0a().oyaOvpOs().qCP0O(otherMessage.getMessageStatus()) == null || !StringsKt.equals(otherMessage.getMessageType(), "text", true)) {
                        AppCompatImageView ivStatusIcon4 = this.njNibPNp.sRtu3PUY;
                        Intrinsics.checkNotNullExpressionValue(ivStatusIcon4, "ivStatusIcon");
                        com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(ivStatusIcon4);
                    } else {
                        this.njNibPNp.sRtu3PUY.setImageResource(Kc.N1vNRFSd.chat);
                        AppCompatImageView appCompatImageView4 = this.njNibPNp.sRtu3PUY;
                        Context context5 = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        appCompatImageView4.setColorFilter(new PorterDuffColorFilter(com.paytm.android.pd.tomobile.W7Cnq5.mK94T(context5, Kc.AAnYcst.iconNeutralMedium), PorterDuff.Mode.SRC_IN));
                        AppCompatImageView ivStatusIcon5 = this.njNibPNp.sRtu3PUY;
                        Intrinsics.checkNotNullExpressionValue(ivStatusIcon5, "ivStatusIcon");
                        com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(ivStatusIcon5, false, 1, null);
                    }
                    com.paytm.android.pd.tomobile.W7Cnq5.rtsRj(this.njNibPNp.dNE3s, itemUpgraded.eszJ2B0a().getPreviewTextAndDate());
                } else {
                    TextView itemMeta = this.njNibPNp.dNE3s;
                    Intrinsics.checkNotNullExpressionValue(itemMeta, "itemMeta");
                    com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(itemMeta);
                    AppCompatImageView ivStatusIcon6 = this.njNibPNp.sRtu3PUY;
                    Intrinsics.checkNotNullExpressionValue(ivStatusIcon6, "ivStatusIcon");
                    com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(ivStatusIcon6);
                    AppCompatImageView ivFileIcon5 = this.njNibPNp.ca3iT;
                    Intrinsics.checkNotNullExpressionValue(ivFileIcon5, "ivFileIcon");
                    com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(ivFileIcon5);
                }
            }
            View imgBlurSearch = this.njNibPNp.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(imgBlurSearch, "imgBlurSearch");
            com.paytm.android.pd.tomobile.W7Cnq5.n84TFkA9(imgBlurSearch, itemUpgraded.eszJ2B0a().getApplyBlur());
            boolean z12 = mpcChatChannel.isPinned;
            ImageView ivPinUnPin = this.njNibPNp.cOkM2;
            Intrinsics.checkNotNullExpressionValue(ivPinUnPin, "ivPinUnPin");
            com.paytm.android.pd.tomobile.W7Cnq5.n84TFkA9(ivPinUnPin, z12);
            ImageView ivInwardIcon = this.njNibPNp.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(ivInwardIcon, "ivInwardIcon");
            com.paytm.android.pd.tomobile.W7Cnq5.n84TFkA9(ivInwardIcon, !z12 && itemUpgraded.eszJ2B0a().getCanShowInwardTxnIcon());
            TextView payCta = this.njNibPNp.lw3QOa;
            Intrinsics.checkNotNullExpressionValue(payCta, "payCta");
            com.paytm.android.pd.tomobile.W7Cnq5.n84TFkA9(payCta, this.xINpNt2d.fdmP9GD);
            TextView textView = this.njNibPNp.lw3QOa;
            final N1vNRFSd n1vNRFSd3 = this.xINpNt2d;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.adapters.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    N1vNRFSd.MY3jR.eImdmIyv(n1vNRFSd3, itemUpgraded, i10, view);
                }
            });
            ConstraintLayout constraintLayout = this.njNibPNp.gmzPK;
            final N1vNRFSd n1vNRFSd4 = this.xINpNt2d;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(p760z3.JQAVH.dimen_8dp);
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), i10 == 0 ? dimensionPixelSize : 0, constraintLayout.getPaddingRight(), i10 == n1vNRFSd4.getItemCount() - 1 ? dimensionPixelSize : 0);
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.adapters.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    N1vNRFSd.MY3jR.mK94T(n1vNRFSd4, itemUpgraded, i10, view);
                }
            });
            constraintLayout.setOnLongClickListener(n1vNRFSd4.eImdmIyv() ? new View.OnLongClickListener() { // from class: com.paytm.android.pd.tomobilenew.adapters.LNd998w
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return N1vNRFSd.MY3jR.eTQUrp(n1vNRFSd4, itemUpgraded, i10, view);
                }
            } : null);
            B7egvu.qCP0O(constraintLayout, n61oxo9k.LksRT6.MY3jR.zPJpxWz, n1vNRFSd4.eImdmIyv() ? context.getString(p760z3.VI3TfJlk.pd_a11y_recent_item_long_press) : null, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final com.paytm.android.pd.databinding.HicDZW njNibPNp;
        public final /* synthetic */ N1vNRFSd vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(N1vNRFSd n1vNRFSd, com.paytm.android.pd.databinding.HicDZW binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = n1vNRFSd;
            this.njNibPNp = binding;
        }

        public final void n84TFkA9(String title, String str) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.njNibPNp.vo5p9AUA.setText(title);
            this.njNibPNp.vo5p9AUA.setContentDescription(title + "Section Header");
            com.paytm.android.pd.tomobile.W7Cnq5.rtsRj(this.njNibPNp.gmzPK, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(U080F listener, boolean z10) {
        super(new p464p4.MY3jR(), null, null, 6, null);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.xINpNt2d = listener;
        this.fdmP9GD = z10;
        this.vskcqLTQ = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.adapters.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(N1vNRFSd.mK94T());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean eImdmIyv() {
        return ((Boolean) this.vskcqLTQ.getValue()).booleanValue();
    }

    public static final boolean mK94T() {
        Boolean enableLongPress = p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().bJd1xA().getEnableLongPress();
        if (enableLongPress != null) {
            return enableLongPress.booleanValue();
        }
        return true;
    }

    public static final /* synthetic */ com.paytm.android.pd.tomobilenew.viewmodels.MY3jR rtsRj(N1vNRFSd n1vNRFSd, int i10) {
        return (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR) n1vNRFSd.getItem(i10);
    }

    public final String c1pvtY(MPCChatChannel mPCChatChannel) throws IOException {
        String string;
        String string2 = StringsKt.trim((CharSequence) this.xINpNt2d.jAM6dcNA()).toString();
        if (string2.length() < 8) {
            return null;
        }
        ChatPayeeUser chatPayeeUser = mPCChatChannel.userPaymentInfo;
        VpaChatPayeeUser vpaChatPayeeUser = chatPayeeUser instanceof VpaChatPayeeUser ? (VpaChatPayeeUser) chatPayeeUser : null;
        String vpa = vpaChatPayeeUser != null ? vpaChatPayeeUser.getVpa() : null;
        if (vpa != null && !StringsKt.isBlank(vpa) && StringsKt.equals(string2, vpa, true)) {
            return vpa;
        }
        String str = mPCChatChannel.phoneNumber;
        if (str != null) {
            StringBuilder sb2 = new StringBuilder();
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            string = sb2.toString();
        } else {
            string = null;
        }
        StringBuilder sb3 = new StringBuilder();
        int length2 = string2.length();
        for (int i11 = 0; i11 < length2; i11++) {
            char cCharAt2 = string2.charAt(i11);
            if (Character.isDigit(cCharAt2)) {
                sb3.append(cCharAt2);
            }
        }
        String string3 = sb3.toString();
        if (string == null || StringsKt.isBlank(string) || string.length() < 10 || !Intrinsics.areEqual(string3, string)) {
            return null;
        }
        return mPCChatChannel.phoneNumber;
    }

    public final void eTQUrp(TextView textView, String str) {
        if (str == null) {
            com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(textView);
            return;
        }
        String strJAM6dcNA = this.xINpNt2d.jAM6dcNA();
        if (StringsKt.isBlank(strJAM6dcNA) || !StringsKt.contains((CharSequence) str, (CharSequence) strJAM6dcNA, true)) {
            com.paytm.android.pd.tomobile.W7Cnq5.rtsRj(textView, str);
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, strJAM6dcNA, 0, true, 2, (Object) null);
        int length = strJAM6dcNA.length() + iIndexOf$default;
        Context context = textView.getContext();
        Context context2 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(context, com.paytm.android.pd.tomobile.W7Cnq5.eTQUrp(context2, p760z3.GU39Hcg.textNeutralStrong))), iIndexOf$default, length, 33);
        spannableString.setSpan(new StyleSpan(1), iIndexOf$default, length, 33);
        com.paytm.android.pd.tomobile.W7Cnq5.bsO5Vo(textView, false, 1, null);
        textView.setText(spannableString);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl((com.paytm.android.pd.tomobilenew.viewmodels.MY3jR) getItem(i10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        com.paytm.android.pd.tomobilenew.viewmodels.MY3jR mY3jR = (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR) objM429constructorimpl;
        if (mY3jR instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR) {
            return 1001;
        }
        return mY3jR instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst ? 1002 : 1003;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) throws IOException {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl((com.paytm.android.pd.tomobilenew.viewmodels.MY3jR) getItem(i10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        com.paytm.android.pd.tomobilenew.viewmodels.MY3jR mY3jR = (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR) objM429constructorimpl;
        if (mY3jR != null) {
            if ((holder instanceof MY3jR) && (mY3jR instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR)) {
                ((MY3jR) holder).c1pvtY((com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR) mY3jR, i10);
            } else if ((holder instanceof RFQ3AA8) && (mY3jR instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst)) {
                com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst aAnYcst = (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst) mY3jR;
                ((RFQ3AA8) holder).n84TFkA9(aAnYcst.aXYSYCVY(), aAnYcst.eszJ2B0a());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 1001) {
            com.paytm.android.pd.databinding.VI3TfJlk vI3TfJlkELbhX59K = com.paytm.android.pd.databinding.VI3TfJlk.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNull(vI3TfJlkELbhX59K);
            return new MY3jR(this, vI3TfJlkELbhX59K);
        }
        if (i10 != 1002) {
            return new AAnYcst(this, new View(parent.getContext()));
        }
        com.paytm.android.pd.databinding.HicDZW hicDZWELbhX59K = com.paytm.android.pd.databinding.HicDZW.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNull(hicDZWELbhX59K);
        return new RFQ3AA8(this, hicDZWELbhX59K);
    }
}
