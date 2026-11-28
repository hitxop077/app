package com.paytm.android.chat.adapter;

import M2.Gyx10a;
import M2.U080F;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.paging.BgOcqi;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.AXWzg4r;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.adapter.MY3jR;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.android.chat.data.models.messages.MPCMessagePreview;
import com.paytm.android.chat.data.models.messages.MPCPreviewDrawable;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.android.chat.utils.JQAVH;
import com.paytm.android.chat.utils.JmXmcSi;
import com.paytm.android.chat.utils.O5Z56VT6;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.HicDZW;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.common.StoreFrontGAHandler;
import p156f2.Jg4Z0Io9;
import p217h2.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends BgOcqi {
    public com.paytm.android.chat.data.MY3jR dNE3s;
    public Q2.RFQ3AA8 fdmP9GD;
    public com.paytm.android.chat.AAnYcst pz7TsV;
    public com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR vskcqLTQ;
    public N1vNRFSd xINpNt2d;
    public static final RFQ3AA8 i2VlO = new RFQ3AA8(null);
    public static final int zigsCJW = 8;
    public static final int ca3iT = O5Z56VT6.aXYSYCVY(16.0f);
    public static final int bBHqyf = O5Z56VT6.aXYSYCVY(8.0f);

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends RecyclerView.GMtmhHQ {
        public final Gyx10a njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        /* JADX INFO: renamed from: com.paytm.android.chat.adapter.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0912MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[ChatMessageState.values().length];
                try {
                    iArr[ChatMessageState.FAILED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ChatMessageState.SENDING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ChatMessageState.SENT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ChatMessageState.DELIVERED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ChatMessageState.READ.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(MY3jR mY3jR, Gyx10a mBinding) {
            super(mBinding.getRoot());
            Intrinsics.checkNotNullParameter(mBinding, "mBinding");
            this.vo5p9AUA = mY3jR;
            this.njNibPNp = mBinding;
        }

        public static final void c1pvtY(N1vNRFSd n1vNRFSd, h2.Gyx10a.RFQ3AA8 rfq3aa8, AAnYcst aAnYcst, View view) {
            if (n1vNRFSd == null || !JmXmcSi.eszJ2B0a()) {
                return;
            }
            n1vNRFSd.pOWyalWZ(rfq3aa8, aAnYcst.getBindingAdapterPosition());
        }

        public static final boolean eImdmIyv(MY3jR mY3jR, N1vNRFSd n1vNRFSd, h2.Gyx10a.RFQ3AA8 rfq3aa8, AAnYcst aAnYcst, View view) {
            if (!mY3jR.bsO5Vo().sVizei() || n1vNRFSd == null) {
                return false;
            }
            n1vNRFSd.rFPiQv6(rfq3aa8, aAnYcst.getBindingAdapterPosition());
            return true;
        }

        public final boolean eTQUrp(String str) {
            TextView textGroupChannelListMessage = this.njNibPNp.cOkM2;
            Intrinsics.checkNotNullExpressionValue(textGroupChannelListMessage, "textGroupChannelListMessage");
            AppCompatImageView ivStatusIcon = this.njNibPNp.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(ivStatusIcon, "ivStatusIcon");
            AppCompatImageView ivFileIcon = this.njNibPNp.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(ivFileIcon, "ivFileIcon");
            return Jg4Z0Io9.eszJ2B0a(textGroupChannelListMessage, ivStatusIcon, ivFileIcon, str);
        }

        public final String fk0tr(MPCMessagePreview mPCMessagePreview) {
            String previewText;
            String string;
            Character chFirstOrNull;
            if (mPCMessagePreview == null || (previewText = mPCMessagePreview.getPreviewText()) == null || (string = StringsKt.trim((CharSequence) previewText).toString()) == null) {
                return null;
            }
            if (mPCMessagePreview.getPreviewDrawable() != MPCPreviewDrawable.RUPEE || (chFirstOrNull = StringsKt.firstOrNull(string)) == null || !Character.isDigit(chFirstOrNull.charValue())) {
                return string;
            }
            return "₹" + string;
        }

        public final String jdF33N(MPCMessagePreview mPCMessagePreview) {
            if (mPCMessagePreview == null || mPCMessagePreview.getTxnStatus() == -1 || mPCMessagePreview.getMsgPreviewTimeStamp() <= 0) {
                return null;
            }
            Context context = this.itemView.getContext();
            long msgPreviewTimeStamp = mPCMessagePreview.getMsgPreviewTimeStamp();
            String string = context.getString(LksRT6.chat_recent_row_at);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getString(LksRT6.chat_recent_row_yesterday);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = context.getString(LksRT6.chat_recent_row_on);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return AppUtilKt.bzHsCEa(msgPreviewTimeStamp, string, string2, string3);
        }

        public final void mK94T(ImageView imageView, Drawable drawable) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
            }
        }

        public final Drawable nyeBEo(MPCMessagePreview mPCMessagePreview) {
            boolean zAreEqual;
            Drawable drawableAXYSYCVY = null;
            if (mPCMessagePreview == null) {
                return null;
            }
            try {
                boolean z10 = false;
                zAreEqual = (Intrinsics.areEqual("ADMM_TEXT", mPCMessagePreview.getCustomType()) || Intrinsics.areEqual("GROUP_ADMM", mPCMessagePreview.getCustomType())) ? false : Intrinsics.areEqual(this.vo5p9AUA.sMxPLer().getUserId(), mPCMessagePreview.getSenderId());
                try {
                    if (StringsKt.equals("TRANSFER", mPCMessagePreview.getCustomType(), true) || StringsKt.equals("TRANSFER_FAIL", mPCMessagePreview.getCustomType(), true)) {
                        zAreEqual = false;
                    }
                    if (StringsKt.equals("UPI_REQUEST", mPCMessagePreview.getCustomType(), true) || StringsKt.equals("UPI_RESPONSE", mPCMessagePreview.getCustomType(), true)) {
                        if (zAreEqual && (StringsKt.equals(TxNotifyData.UPI_STATUS_DECLINED, mPCMessagePreview.getUpiMsgStatus(), true) || StringsKt.equals("EXPIRED", mPCMessagePreview.getUpiMsgStatus(), true))) {
                            z10 = true;
                        }
                        zAreEqual = z10;
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                zAreEqual = true;
            }
            if (zAreEqual) {
                int i10 = C0912MY3jR.eszJ2B0a[mPCMessagePreview.getStatus().ordinal()];
                if (i10 == 1) {
                    drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(this.itemView.getContext(), Kc.N1vNRFSd.failed_tintable);
                    if (drawableAXYSYCVY != null) {
                        Context context = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        drawableAXYSYCVY.setColorFilter(new PorterDuffColorFilter(Bv3FS.z3luKc(context, com.paytm.android.chat.Gyx10a.iconNegativeStrong), PorterDuff.Mode.SRC_IN));
                    }
                } else if (i10 == 2) {
                    drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(this.itemView.getContext(), AXWzg4r.processing);
                    if (drawableAXYSYCVY != null) {
                        Context context2 = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        drawableAXYSYCVY.setColorFilter(new PorterDuffColorFilter(Bv3FS.z3luKc(context2, com.paytm.android.chat.Gyx10a.iconNeutralMedium), PorterDuff.Mode.SRC_IN));
                    }
                } else if (i10 == 3) {
                    drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(this.itemView.getContext(), Kc.N1vNRFSd.tick_blue);
                    if (drawableAXYSYCVY != null) {
                        Context context3 = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        drawableAXYSYCVY.setColorFilter(new PorterDuffColorFilter(Bv3FS.z3luKc(context3, com.paytm.android.chat.Gyx10a.iconNeutralMedium), PorterDuff.Mode.SRC_IN));
                    }
                } else if (i10 == 4) {
                    drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(this.itemView.getContext(), AXWzg4r.double_tick);
                    if (drawableAXYSYCVY != null) {
                        Context context4 = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        drawableAXYSYCVY.setColorFilter(new PorterDuffColorFilter(Bv3FS.z3luKc(context4, com.paytm.android.chat.Gyx10a.iconNeutralMedium), PorterDuff.Mode.SRC_IN));
                    }
                } else if (i10 == 5 && (drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(this.itemView.getContext(), AXWzg4r.double_tick)) != null) {
                    Context context5 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    drawableAXYSYCVY.setColorFilter(new PorterDuffColorFilter(Bv3FS.z3luKc(context5, com.paytm.android.chat.Gyx10a.iconPrimaryMedium), PorterDuff.Mode.SRC_IN));
                }
            }
            return drawableAXYSYCVY;
        }

        public final void sMxPLer(final h2.Gyx10a.RFQ3AA8 channelItem) {
            Intrinsics.checkNotNullParameter(channelItem, "channelItem");
            VI3TfJlk vI3TfJlkEszJ2B0a = channelItem.eszJ2B0a();
            final N1vNRFSd n1vNRFSd = this.vo5p9AUA.xINpNt2d;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: f2.AXWzg4r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MY3jR.AAnYcst.c1pvtY(n1vNRFSd, channelItem, this, view);
                }
            };
            this.njNibPNp.gmzPK.setOnClickListener(onClickListener);
            this.njNibPNp.bBHqyf.setOnClickListener(onClickListener);
            String strRjljd6i = vI3TfJlkEszJ2B0a.rjljd6i();
            String strOZ7qYn = vI3TfJlkEszJ2B0a.oZ7qYn();
            Q2.RFQ3AA8 rfq3aa8OyaOvpOs = this.vo5p9AUA.oyaOvpOs();
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            String str = "Open Chat For " + strRjljd6i;
            String string = this.itemView.getContext().getString(LksRT6.chat_a11y_chat_options);
            if (!this.vo5p9AUA.bsO5Vo().sVizei()) {
                string = null;
            }
            rfq3aa8OyaOvpOs.aXYSYCVY(itemView, str, true, string);
            TextView tvBusinessTag = this.njNibPNp.lw3QOa;
            Intrinsics.checkNotNullExpressionValue(tvBusinessTag, "tvBusinessTag");
            Bv3FS.eImdmIyv(tvBusinessTag, !channelItem.eLbhX59K());
            if (channelItem.ivfTYNl()) {
                this.njNibPNp.ytgMq.setMaxLines(2);
            } else {
                this.njNibPNp.ytgMq.setMaxLines(1);
            }
            this.njNibPNp.ytgMq.setText(strRjljd6i);
            AppCompatImageView ivVerifiedTick = this.njNibPNp.ca3iT;
            Intrinsics.checkNotNullExpressionValue(ivVerifiedTick, "ivVerifiedTick");
            ivVerifiedTick.setVisibility(channelItem.zDWsfFRp() ? 0 : 8);
            this.njNibPNp.xINpNt2d.setUI(strOZ7qYn, strRjljd6i, vI3TfJlkEszJ2B0a.eLbhX59K(), Boolean.FALSE);
            z3luKc(vI3TfJlkEszJ2B0a);
            ImageView imgItemChannelTop = this.njNibPNp.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(imgItemChannelTop, "imgItemChannelTop");
            imgItemChannelTop.setVisibility(vI3TfJlkEszJ2B0a.zPJpxWz() ? 0 : 8);
            TextView payCta = this.njNibPNp.bBHqyf;
            Intrinsics.checkNotNullExpressionValue(payCta, "payCta");
            payCta.setVisibility(this.vo5p9AUA.bsO5Vo().eLbhX59K() ? 0 : 8);
            View view = this.itemView;
            final MY3jR mY3jR = this.vo5p9AUA;
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: f2.JmXmcSi
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return MY3jR.AAnYcst.eImdmIyv(mY3jR, n1vNRFSd, channelItem, this, view2);
                }
            });
        }

        public final String wtGiK9b(String str, String... strArr) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArr) {
                if (str2 != null && !StringsKt.isBlank(str2)) {
                    arrayList.add(str2);
                }
            }
            return CollectionsKt.joinToString$default(arrayList, str, null, null, 0, null, null, 62, null);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0059 A[PHI: r2
  0x0059: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String), (r2v4 java.lang.String), (r2v4 java.lang.String) binds: [B:6:0x0026, B:11:0x0042, B:12:0x0044, B:14:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
        public final void z3luKc(VI3TfJlk vI3TfJlk) {
            TintedDrawable tintedDrawableKOOHmYh;
            Drawable drawableAXYSYCVY;
            Drawable drawable = null;
            this.njNibPNp.cOkM2.setTypeface(null, 0);
            if (eTQUrp(vI3TfJlk.ivfTYNl())) {
                return;
            }
            TextView textGroupChannelListMessage = this.njNibPNp.cOkM2;
            Intrinsics.checkNotNullExpressionValue(textGroupChannelListMessage, "textGroupChannelListMessage");
            textGroupChannelListMessage.setVisibility(0);
            MPCMessagePreview mPCMessagePreviewOsx7Pl0E = vI3TfJlk.osx7Pl0E();
            String senderName = "";
            if (mPCMessagePreviewOsx7Pl0E != null) {
                MPCPreviewDrawable previewDrawable = mPCMessagePreviewOsx7Pl0E.getPreviewDrawable();
                senderName = TextUtils.isEmpty(mPCMessagePreviewOsx7Pl0E.getSenderName()) ? "" : mPCMessagePreviewOsx7Pl0E.getSenderName();
                if (TextUtils.isEmpty(mPCMessagePreviewOsx7Pl0E.getPreviewText()) || previewDrawable == null || previewDrawable == MPCPreviewDrawable.RUPEE) {
                    tintedDrawableKOOHmYh = null;
                } else {
                    tintedDrawableKOOHmYh = this.vo5p9AUA.n84TFkA9().kOOHmYh(previewDrawable.ordinal());
                }
            } else {
                tintedDrawableKOOHmYh = null;
            }
            AppCompatImageView ivStatusIcon = this.njNibPNp.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(ivStatusIcon, "ivStatusIcon");
            mK94T(ivStatusIcon, nyeBEo(mPCMessagePreviewOsx7Pl0E));
            AppCompatImageView ivFileIcon = this.njNibPNp.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(ivFileIcon, "ivFileIcon");
            if (tintedDrawableKOOHmYh != null && (drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(this.itemView.getContext(), tintedDrawableKOOHmYh.getDrawableRes())) != null) {
                Integer tintAttrRes = tintedDrawableKOOHmYh.getTintAttrRes();
                if (tintAttrRes != null) {
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    drawableAXYSYCVY.setColorFilter(new PorterDuffColorFilter(Bv3FS.z3luKc(context, tintAttrRes.intValue()), PorterDuff.Mode.SRC_IN));
                }
                drawable = drawableAXYSYCVY;
            }
            mK94T(ivFileIcon, drawable);
            String strDUI84 = vI3TfJlk.dUI84();
            if (strDUI84 == null) {
                strDUI84 = wtGiK9b(" ", senderName, fk0tr(mPCMessagePreviewOsx7Pl0E), jdF33N(mPCMessagePreviewOsx7Pl0E));
            }
            this.njNibPNp.cOkM2.setText(strDUI84, TextView.BufferType.NORMAL);
            this.njNibPNp.cOkM2.setContentDescription(strDUI84);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends RecyclerView.GMtmhHQ {
        public GU39Hcg(View view) {
            super(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ MY3jR njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(MY3jR mY3jR, M2.GU39Hcg mBinding) {
            super(mBinding.getRoot());
            Intrinsics.checkNotNullParameter(mBinding, "mBinding");
            this.njNibPNp = mY3jR;
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.adapter.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0913MY3jR extends RecyclerView.GMtmhHQ {
        public final SFRVHybridAdapter njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        /* JADX INFO: renamed from: com.paytm.android.chat.adapter.MY3jR$MY3jR$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SFRVHybridAdapter {

            /* JADX INFO: renamed from: com.paytm.android.chat.adapter.MY3jR$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0914MY3jR extends RecyclerView.GMtmhHQ {
                public C0914MY3jR(View view) {
                    super(view);
                }
            }

            public AAnYcst(p156f2.MY3jR mY3jR) {
                super(mY3jR);
            }

            @Override // net.one97.storefront.client.SFRVHybridAdapter
            public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
            }

            @Override // net.one97.storefront.client.SFRVHybridAdapter
            public int getCustomViewItemType(String type, int i10) {
                Intrinsics.checkNotNullParameter(type, "type");
                return 0;
            }

            @Override // net.one97.storefront.client.SFRVHybridAdapter
            public int getItemViewTypeFromVertical(Object model, int i10) {
                Intrinsics.checkNotNullParameter(model, "model");
                return 0;
            }

            @Override // net.one97.storefront.client.SFRVHybridAdapter
            public RecyclerView.GMtmhHQ getViewHolderFromVertical(ViewGroup parent, int i10) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C0914MY3jR(new View(parent.getContext()));
            }

            @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
            public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                RecyclerView.GMtmhHQ gMtmhHQOnCreateViewHolder = super.onCreateViewHolder(parent, i10);
                try {
                    ViewGroup.LayoutParams layoutParams = gMtmhHQOnCreateViewHolder.itemView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                    layoutParams2.setMargins(-MY3jR.ca3iT, -MY3jR.bBHqyf, -MY3jR.ca3iT, -MY3jR.bBHqyf);
                    gMtmhHQOnCreateViewHolder.itemView.setLayoutParams(layoutParams2);
                } catch (Exception unused) {
                }
                return gMtmhHQOnCreateViewHolder;
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.adapter.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0915MY3jR extends StoreFrontGAHandler {
            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getScreenName() {
                return "ChatHome";
            }

            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getVerticalID() {
                String value = CJRCommonNetworkCall.VerticalId.CHAT.value;
                Intrinsics.checkNotNullExpressionValue(value, "value");
                return value;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0913MY3jR(MY3jR mY3jR, U080F mBinding) {
            super(mBinding.getRoot());
            Intrinsics.checkNotNullParameter(mBinding, "mBinding");
            this.vo5p9AUA = mY3jR;
            AAnYcst aAnYcst = new AAnYcst(new p156f2.MY3jR());
            this.njNibPNp = aAnYcst;
            mBinding.vo5p9AUA.setAdapter(aAnYcst);
            aAnYcst.setGaListener(new C0915MY3jR());
        }

        public final void n84TFkA9(h2.Gyx10a.MY3jR item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.njNibPNp.updateAdapter(item.aXYSYCVY(), null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void gUh8W();

        void iH2Sq1o7();

        void pOWyalWZ(p217h2.Gyx10a gyx10a, int i10);

        void rFPiQv6(p217h2.Gyx10a gyx10a, int i10);

        void sgCXktTD(MY3jR mY3jR, HicDZW hicDZW, int i10, Function0 function0);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends RecyclerView.GMtmhHQ {
        public W7Cnq5(View view) {
            super(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends RecyclerView.GMtmhHQ {
        public XbU7b(View view) {
            super(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(JQAVH diffCallback) {
        super(diffCallback, null, null, 6, null);
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        N2.MY3jR.eszJ2B0a().rtsRj(this);
    }

    public final com.paytm.android.chat.data.MY3jR bsO5Vo() {
        com.paytm.android.chat.data.MY3jR mY3jR = this.dNE3s;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configStore");
        return null;
    }

    public final void c1pvtY(N1vNRFSd n1vNRFSd) {
        this.xINpNt2d = n1vNRFSd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        p217h2.Gyx10a gyx10a = (p217h2.Gyx10a) getItem(i10);
        if (gyx10a instanceof h2.Gyx10a.RFQ3AA8) {
            return 1;
        }
        if (gyx10a instanceof h2.Gyx10a.AAnYcst) {
            return 3;
        }
        if (gyx10a instanceof h2.Gyx10a.N1vNRFSd) {
            return 4;
        }
        if (gyx10a instanceof h2.Gyx10a.LNd998w) {
            return 6;
        }
        return gyx10a instanceof h2.Gyx10a.MY3jR ? 5 : 2;
    }

    public final com.paytm.android.chat.AAnYcst n84TFkA9() {
        com.paytm.android.chat.AAnYcst aAnYcst = this.pz7TsV;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chatCommunicator");
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.JmXmcSi recycledViewPool = recyclerView.getRecycledViewPool();
        Intrinsics.checkNotNullExpressionValue(recycledViewPool, "getRecycledViewPool(...)");
        recycledViewPool.uYRSwDm(5, 0);
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        p217h2.Gyx10a gyx10a = (p217h2.Gyx10a) getItem(i10);
        if (holder instanceof AAnYcst) {
            Intrinsics.checkNotNull(gyx10a, "null cannot be cast to non-null type com.paytm.android.chat.bean.ChatHomeItem.ChannelItem");
            ((AAnYcst) holder).sMxPLer((h2.Gyx10a.RFQ3AA8) gyx10a);
        } else {
            if (!(holder instanceof C0913MY3jR)) {
                boolean z10 = holder instanceof LNd998w;
                return;
            }
            Intrinsics.checkNotNull(gyx10a, "null cannot be cast to non-null type com.paytm.android.chat.bean.ChatHomeItem.Ad");
            ((C0913MY3jR) holder).n84TFkA9((h2.Gyx10a.MY3jR) gyx10a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 1) {
            Gyx10a gyx10aELbhX59K = Gyx10a.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(gyx10aELbhX59K, "inflate(...)");
            return new AAnYcst(this, gyx10aELbhX59K);
        }
        if (i10 == 3) {
            View view = new View(parent.getContext());
            view.setMinimumHeight(O5Z56VT6.aXYSYCVY(120.0f));
            return new XbU7b(view);
        }
        if (i10 == 4) {
            View view2 = new View(parent.getContext());
            view2.setMinimumHeight(O5Z56VT6.aXYSYCVY(4.0f));
            return new W7Cnq5(view2);
        }
        if (i10 == 5) {
            U080F u080fELbhX59K = U080F.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(u080fELbhX59K, "inflate(...)");
            return new C0913MY3jR(this, u080fELbhX59K);
        }
        if (i10 != 6) {
            return new GU39Hcg(new View(parent.getContext()));
        }
        M2.GU39Hcg gU39HcgAXYSYCVY = M2.GU39Hcg.aXYSYCVY(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(gU39HcgAXYSYCVY, "inflate(...)");
        return new LNd998w(this, gU39HcgAXYSYCVY);
    }

    public final Q2.RFQ3AA8 oyaOvpOs() {
        Q2.RFQ3AA8 rfq3aa8 = this.fdmP9GD;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sMxPLer() {
        com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR = this.vskcqLTQ;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPref");
        return null;
    }
}
