package p614u3;

import Kc.N1vNRFSd;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.paging.BgOcqi;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.pd.tomobile.W7Cnq5;
import com.paytm.android.pd.tomobile.widgets.CircularImageView;
import com.paytm.android.pd.tomobile.widgets.CircularTextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n61oxo9k.LksRT6;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import p760z3.Bv3FS;
import p760z3.Lx1jI;
import p760z3.VI3TfJlk;
import p760z3.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b extends BgOcqi {
    public final Function2 fdmP9GD;
    public final Lazy pz7TsV;
    public final Lazy vskcqLTQ;
    public final Function2 xINpNt2d;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final TextView njNibPNp;
        public final /* synthetic */ XbU7b vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(XbU7b xbU7b, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.vo5p9AUA = xbU7b;
            this.njNibPNp = (TextView) itemView.findViewById(Bv3FS.tv_label);
        }

        public final void n84TFkA9(u3.MY3jR.AAnYcst header) {
            Intrinsics.checkNotNullParameter(header, "header");
            this.njNibPNp.setText(header.eszJ2B0a());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final ImageView dNE3s;
        public TextView fdmP9GD;
        public final TextView gmzPK;
        public final TextView i2VlO;
        public final CircularImageView njNibPNp;
        public final ImageView pz7TsV;
        public final CircularTextView vo5p9AUA;
        public final ImageView vskcqLTQ;
        public View xINpNt2d;
        public final TextView zYD7SXW6;
        public final /* synthetic */ XbU7b zigsCJW;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(final XbU7b xbU7b, View itemView, final Function2 onClick, final Function2 function2) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.zigsCJW = xbU7b;
            this.njNibPNp = (CircularImageView) itemView.findViewById(Bv3FS.item_image);
            this.vo5p9AUA = (CircularTextView) itemView.findViewById(Bv3FS.item_initials);
            this.gmzPK = (TextView) itemView.findViewById(Bv3FS.item_title);
            this.zYD7SXW6 = (TextView) itemView.findViewById(Bv3FS.item_subtitle);
            this.xINpNt2d = itemView.findViewById(Bv3FS.item_divider);
            this.fdmP9GD = (TextView) itemView.findViewById(Bv3FS.item_meta);
            this.vskcqLTQ = (ImageView) itemView.findViewById(Bv3FS.iv_status_icon);
            this.pz7TsV = (ImageView) itemView.findViewById(Bv3FS.iv_file_icon);
            this.dNE3s = (ImageView) itemView.findViewById(Bv3FS.ivPinUnPin);
            TextView textView = (TextView) itemView.findViewById(Bv3FS.payCta);
            this.i2VlO = textView;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: u3.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XbU7b.MY3jR.sMxPLer(this.njNibPNp, xbU7b, onClick, view);
                }
            };
            itemView.setOnClickListener(onClickListener);
            textView.setOnClickListener(onClickListener);
            if (function2 == null || !xbU7b.bsO5Vo()) {
                return;
            }
            itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: u3.N1vNRFSd
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return XbU7b.MY3jR.c1pvtY(this.njNibPNp, xbU7b, function2, view);
                }
            });
            B7egvu.qCP0O(itemView, LksRT6.MY3jR.zPJpxWz, itemView.getContext().getString(VI3TfJlk.pd_a11y_recent_item_long_press), null);
        }

        public static final boolean c1pvtY(MY3jR mY3jR, XbU7b xbU7b, Function2 function2, View view) {
            if (mY3jR.getLayoutPosition() == -1) {
                return true;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                p614u3.MY3jR mY3jRRtsRj = XbU7b.rtsRj(xbU7b, mY3jR.getLayoutPosition());
                Unit unit = null;
                p614u3.MY3jR.C2276MY3jR c2276MY3jR = mY3jRRtsRj instanceof p614u3.MY3jR.C2276MY3jR ? (p614u3.MY3jR.C2276MY3jR) mY3jRRtsRj : null;
                if (c2276MY3jR != null) {
                    function2.invoke(Integer.valueOf(mY3jR.getLayoutPosition()), c2276MY3jR);
                    unit = Unit.INSTANCE;
                }
                Result.m429constructorimpl(unit);
                return true;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
                return true;
            }
        }

        public static final void sMxPLer(MY3jR mY3jR, XbU7b xbU7b, Function2 function2, View view) {
            if (mY3jR.getLayoutPosition() != -1) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    p614u3.MY3jR mY3jRRtsRj = XbU7b.rtsRj(xbU7b, mY3jR.getLayoutPosition());
                    Unit unit = null;
                    p614u3.MY3jR.C2276MY3jR c2276MY3jR = mY3jRRtsRj instanceof p614u3.MY3jR.C2276MY3jR ? (p614u3.MY3jR.C2276MY3jR) mY3jRRtsRj : null;
                    if (c2276MY3jR != null) {
                        function2.invoke(Integer.valueOf(mY3jR.getLayoutPosition()), c2276MY3jR);
                        unit = Unit.INSTANCE;
                    }
                    Result.m429constructorimpl(unit);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }

        public final void eImdmIyv(p614u3.MY3jR.C2276MY3jR chat, int i10) {
            Intrinsics.checkNotNullParameter(chat, "chat");
            MPCChatChannel mPCChatChannelAXYSYCVY = chat.aXYSYCVY();
            if (i10 != this.zigsCJW.getItemCount() - 1) {
                View divider = this.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(divider, "divider");
                p618u7.MY3jR.eLbhX59K(divider);
            } else {
                View divider2 = this.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(divider2, "divider");
                p618u7.MY3jR.eszJ2B0a(divider2);
            }
            String str = mPCChatChannelAXYSYCVY.channelImageUrl;
            if (str != null && !StringsKt.isBlank(str)) {
                CircularTextView initials = this.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(initials, "initials");
                p618u7.MY3jR.eszJ2B0a(initials);
                CircularImageView image = this.njNibPNp;
                Intrinsics.checkNotNullExpressionValue(image, "image");
                p618u7.MY3jR.eLbhX59K(image);
                CircularImageView image2 = this.njNibPNp;
                Intrinsics.checkNotNullExpressionValue(image2, "image");
                W7Cnq5.mTWLV(image2, mPCChatChannelAXYSYCVY.channelImageUrl, 0, 2, null);
            } else if (W7Cnq5.c1pvtY(mPCChatChannelAXYSYCVY.channelName)) {
                CircularImageView image3 = this.njNibPNp;
                Intrinsics.checkNotNullExpressionValue(image3, "image");
                p618u7.MY3jR.eszJ2B0a(image3);
                CircularTextView initials2 = this.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(initials2, "initials");
                p618u7.MY3jR.eLbhX59K(initials2);
                this.vo5p9AUA.setText(mPCChatChannelAXYSYCVY.getInitials());
                this.vo5p9AUA.setSolidColor(((Number) chat.eszJ2B0a().getFirst()).intValue());
                this.vo5p9AUA.setTextColor(((Number) chat.eszJ2B0a().getSecond()).intValue());
            } else {
                CircularImageView image4 = this.njNibPNp;
                Intrinsics.checkNotNullExpressionValue(image4, "image");
                p618u7.MY3jR.eLbhX59K(image4);
                CircularTextView initials3 = this.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(initials3, "initials");
                p618u7.MY3jR.eszJ2B0a(initials3);
                this.njNibPNp.setImageResource(Lx1jI.pd_default_user_avatar);
            }
            this.gmzPK.setText(mPCChatChannelAXYSYCVY.channelName);
            String str2 = mPCChatChannelAXYSYCVY.subtitle;
            if (str2 == null || StringsKt.isBlank(str2)) {
                TextView subtitle = this.zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(subtitle, "subtitle");
                p618u7.MY3jR.eszJ2B0a(subtitle);
            } else {
                TextView subtitle2 = this.zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(subtitle2, "subtitle");
                p618u7.MY3jR.eLbhX59K(subtitle2);
                this.zYD7SXW6.setText(mPCChatChannelAXYSYCVY.subtitle);
            }
            if (mPCChatChannelAXYSYCVY.isPinned) {
                ImageView ivPinUnPin = this.dNE3s;
                Intrinsics.checkNotNullExpressionValue(ivPinUnPin, "ivPinUnPin");
                p618u7.MY3jR.eLbhX59K(ivPinUnPin);
            } else {
                ImageView ivPinUnPin2 = this.dNE3s;
                Intrinsics.checkNotNullExpressionValue(ivPinUnPin2, "ivPinUnPin");
                p618u7.MY3jR.eszJ2B0a(ivPinUnPin2);
            }
            if (this.zigsCJW.sMxPLer()) {
                TextView payCta = this.i2VlO;
                Intrinsics.checkNotNullExpressionValue(payCta, "payCta");
                p618u7.MY3jR.eLbhX59K(payCta);
            } else {
                TextView payCta2 = this.i2VlO;
                Intrinsics.checkNotNullExpressionValue(payCta2, "payCta");
                p618u7.MY3jR.eszJ2B0a(payCta2);
            }
            this.zYD7SXW6.setText(mPCChatChannelAXYSYCVY.subtitle);
            LastMessage lastMessage = mPCChatChannelAXYSYCVY.lastMessage;
            if (lastMessage instanceof LastMessage.PaymentMessage) {
                Intrinsics.checkNotNull(lastMessage, "null cannot be cast to non-null type net.one97.paytm.common.entity.chat.moneytransfer.LastMessage.PaymentMessage");
                this.pz7TsV.setVisibility(8);
                TintedDrawable tintedDrawableOZ7qYn = com.paytm.android.pd.common.usecases.Lx1jI.oZ7qYn((LastMessage.PaymentMessage) lastMessage, p760z3.RFQ3AA8.eszJ2B0a().oyaOvpOs());
                if (tintedDrawableOZ7qYn != null) {
                    this.vskcqLTQ.setImageResource(tintedDrawableOZ7qYn.getDrawableRes());
                    Integer tintAttrRes = tintedDrawableOZ7qYn.getTintAttrRes();
                    if (tintAttrRes != null) {
                        ImageView imageView = this.vskcqLTQ;
                        Context context = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        imageView.setColorFilter(new PorterDuffColorFilter(W7Cnq5.mK94T(context, tintAttrRes.intValue()), PorterDuff.Mode.SRC_IN));
                    } else {
                        this.vskcqLTQ.clearColorFilter();
                    }
                    this.vskcqLTQ.setVisibility(0);
                } else {
                    this.vskcqLTQ.setVisibility(8);
                }
                this.fdmP9GD.setText(chat.eLbhX59K());
                this.fdmP9GD.setVisibility(0);
                return;
            }
            if (lastMessage instanceof LastMessage.OtherMessage) {
                Intrinsics.checkNotNull(lastMessage, "null cannot be cast to non-null type net.one97.paytm.common.entity.chat.moneytransfer.LastMessage.OtherMessage");
                LastMessage.OtherMessage otherMessage = (LastMessage.OtherMessage) lastMessage;
                z3.AAnYcst.MY3jR mY3jR = p760z3.AAnYcst.zDWsfFRp;
                TintedDrawable tintedDrawableSgCXktTD = mY3jR.eszJ2B0a().zDWsfFRp().sgCXktTD(otherMessage.getPrefixIcon());
                if (tintedDrawableSgCXktTD != null) {
                    this.pz7TsV.setImageResource(tintedDrawableSgCXktTD.getDrawableRes());
                    Integer tintAttrRes2 = tintedDrawableSgCXktTD.getTintAttrRes();
                    if (tintAttrRes2 != null) {
                        ImageView imageView2 = this.pz7TsV;
                        Context context2 = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        imageView2.setColorFilter(new PorterDuffColorFilter(W7Cnq5.mK94T(context2, tintAttrRes2.intValue()), PorterDuff.Mode.SRC_IN));
                    } else {
                        this.pz7TsV.clearColorFilter();
                    }
                    this.pz7TsV.setVisibility(0);
                } else {
                    this.pz7TsV.setVisibility(8);
                }
                if (mY3jR.eszJ2B0a().zDWsfFRp().qCP0O(otherMessage.getMessageStatus()) == null || !StringsKt.equals(otherMessage.getMessageType(), "text", true)) {
                    this.vskcqLTQ.setVisibility(8);
                } else {
                    this.vskcqLTQ.setImageResource(N1vNRFSd.chat);
                    ImageView imageView3 = this.vskcqLTQ;
                    Context context3 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    imageView3.setColorFilter(new PorterDuffColorFilter(W7Cnq5.mK94T(context3, Kc.AAnYcst.iconNeutralMedium), PorterDuff.Mode.SRC_IN));
                    this.vskcqLTQ.setVisibility(0);
                }
                this.fdmP9GD.setText(chat.eLbhX59K());
                this.fdmP9GD.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public RFQ3AA8(View view) {
            super(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(Function2 onClick, Function2 function2) {
        super(new W7Cnq5(), null, null, 6, null);
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.xINpNt2d = onClick;
        this.fdmP9GD = function2;
        this.vskcqLTQ = LazyKt.lazy(new Function0() { // from class: u3.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(XbU7b.eImdmIyv());
            }
        });
        this.pz7TsV = LazyKt.lazy(new Function0() { // from class: u3.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(XbU7b.c1pvtY());
            }
        });
    }

    public static final boolean c1pvtY() {
        Boolean enableLongPress = p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().bJd1xA().getEnableLongPress();
        if (enableLongPress != null) {
            return enableLongPress.booleanValue();
        }
        return true;
    }

    public static final boolean eImdmIyv() {
        return p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().eLbhX59K();
    }

    public static final /* synthetic */ p614u3.MY3jR rtsRj(XbU7b xbU7b, int i10) {
        return (p614u3.MY3jR) xbU7b.getItem(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean sMxPLer() {
        return ((Boolean) this.vskcqLTQ.getValue()).booleanValue();
    }

    public final boolean bsO5Vo() {
        return ((Boolean) this.pz7TsV.getValue()).booleanValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        p614u3.MY3jR mY3jR = (p614u3.MY3jR) getItem(i10);
        if (mY3jR instanceof p614u3.MY3jR.C2276MY3jR) {
            return 100;
        }
        return mY3jR instanceof u3.MY3jR.AAnYcst ? 101 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        p614u3.MY3jR mY3jR = (p614u3.MY3jR) getItem(i10);
        if (mY3jR instanceof p614u3.MY3jR.C2276MY3jR) {
            MY3jR mY3jR2 = holder instanceof MY3jR ? (MY3jR) holder : null;
            if (mY3jR2 != null) {
                mY3jR2.eImdmIyv((p614u3.MY3jR.C2276MY3jR) mY3jR, i10);
                return;
            }
            return;
        }
        if (mY3jR instanceof u3.MY3jR.AAnYcst) {
            AAnYcst aAnYcst = holder instanceof AAnYcst ? (AAnYcst) holder : null;
            if (aAnYcst != null) {
                aAnYcst.n84TFkA9((u3.MY3jR.AAnYcst) mY3jR);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 != 100) {
            if (i10 != 101) {
                return new RFQ3AA8(new View(parent.getContext()));
            }
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(VVpVRy.ebd_chat_layout_header, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new AAnYcst(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(VVpVRy.pd_recent_row, parent, false);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        viewInflate2.setBackgroundColor(W7Cnq5.mK94T(context, Kc.AAnYcst.surface1));
        Intrinsics.checkNotNull(viewInflate2);
        return new MY3jR(this, viewInflate2, this.xINpNt2d, this.fdmP9GD);
    }
}
