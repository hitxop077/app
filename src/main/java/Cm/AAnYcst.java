package Cm;

import Yc.W7Cnq5;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.scanner.helper.ScanRecentCallbacks;
import net.one97.paytm.scanner.models.ActionCTA;
import net.one97.paytm.scannpay.databinding.LytNewRecentBinding;
import net.one97.paytm.widget.CircularImageView;
import net.one97.paytm.widget.CircularTextView;
import net.one97.paytm.widget.ScanNPayCircularProgressBar;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends RecyclerView.GU39Hcg {
    public final ArrayList gmzPK;
    public final ScanRecentCallbacks njNibPNp;
    public final boolean vo5p9AUA;

    /* JADX INFO: renamed from: Cm.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0022AAnYcst extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ AAnYcst njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0022AAnYcst(AAnYcst aAnYcst, View v10) {
            super(v10);
            Intrinsics.checkNotNullParameter(v10, "v");
            this.njNibPNp = aAnYcst;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final LytNewRecentBinding njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(final AAnYcst aAnYcst, LytNewRecentBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = aAnYcst;
            this.njNibPNp = binding;
            binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: Cm.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AAnYcst.MY3jR.bsO5Vo(aAnYcst, view);
                }
            });
        }

        public static final void bsO5Vo(AAnYcst aAnYcst, View view) {
            ScanRecentCallbacks scanRecentCallbacksRjljd6i = aAnYcst.rjljd6i();
            if (scanRecentCallbacksRjljd6i != null) {
                scanRecentCallbacksRjljd6i.openToMobileSlider();
            }
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.oyaOvpOs();
        }

        public final void sMxPLer(ActionCTA model) {
            Intrinsics.checkNotNullParameter(model, "model");
            CircularTextView tvInitials = this.njNibPNp.tvInitials;
            Intrinsics.checkNotNullExpressionValue(tvInitials, "tvInitials");
            p454op.AAnYcst.ivfTYNl(tvInitials);
            this.njNibPNp.ivLogo.setBackground(null);
            LytNewRecentBinding lytNewRecentBinding = this.njNibPNp;
            lytNewRecentBinding.ivLogo.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(lytNewRecentBinding.getRoot().getContext(), model.getIcon()));
            CircularImageView ivLogo = this.njNibPNp.ivLogo;
            Intrinsics.checkNotNullExpressionValue(ivLogo, "ivLogo");
            p454op.AAnYcst.rJCQt16(ivLogo, false, 1, null);
            this.njNibPNp.tvName.setText(model.getTitle());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ AAnYcst gmzPK;
        public final LytNewRecentBinding njNibPNp;
        public final Context vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(AAnYcst aAnYcst, LytNewRecentBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.gmzPK = aAnYcst;
            this.njNibPNp = binding;
            this.vo5p9AUA = binding.getRoot().getContext();
        }

        public static final void c1pvtY(RFQ3AA8 rfq3aa8) {
            rfq3aa8.njNibPNp.getRoot().setEnabled(true);
            rfq3aa8.njNibPNp.getRoot().setClickable(true);
            ScanNPayCircularProgressBar progressBar = rfq3aa8.njNibPNp.progressBar;
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
            p454op.AAnYcst.ivfTYNl(progressBar);
        }

        public static final void eTQUrp(RFQ3AA8 rfq3aa8, IJRDataModel iJRDataModel, int i10, View view) {
            rfq3aa8.sMxPLer(iJRDataModel, i10);
        }

        public final void eImdmIyv(MPCChatChannel mPCChatChannel) {
            if (TextUtils.isEmpty(mPCChatChannel.channelImageUrl)) {
                CircularImageView ivLogo = this.njNibPNp.ivLogo;
                Intrinsics.checkNotNullExpressionValue(ivLogo, "ivLogo");
                p454op.AAnYcst.ivfTYNl(ivLogo);
                CircularTextView tvInitials = this.njNibPNp.tvInitials;
                Intrinsics.checkNotNullExpressionValue(tvInitials, "tvInitials");
                p454op.AAnYcst.rJCQt16(tvInitials, false, 1, null);
                this.njNibPNp.tvInitials.setSolidColor((String) W7Cnq5.eLbhX59K(mPCChatChannel.channelName).getFirst());
                this.njNibPNp.tvInitials.setText(Lx1jI.yeAakhkZ(mPCChatChannel.channelName));
                this.njNibPNp.tvInitials.setTextColor(((Number) W7Cnq5.zDWsfFRp(mPCChatChannel.channelName).getSecond()).intValue());
                return;
            }
            CircularImageView ivLogo2 = this.njNibPNp.ivLogo;
            Intrinsics.checkNotNullExpressionValue(ivLogo2, "ivLogo");
            p454op.AAnYcst.rjljd6i(ivLogo2, mPCChatChannel.channelImageUrl, 0, 2, null);
            CircularImageView ivLogo3 = this.njNibPNp.ivLogo;
            Intrinsics.checkNotNullExpressionValue(ivLogo3, "ivLogo");
            p454op.AAnYcst.rJCQt16(ivLogo3, false, 1, null);
            CircularTextView tvInitials2 = this.njNibPNp.tvInitials;
            Intrinsics.checkNotNullExpressionValue(tvInitials2, "tvInitials");
            p454op.AAnYcst.ivfTYNl(tvInitials2);
        }

        public final void mK94T(final IJRDataModel model, final int i10) {
            Intrinsics.checkNotNullParameter(model, "model");
            if (model instanceof MPCChatChannel) {
                MPCChatChannel mPCChatChannel = (MPCChatChannel) model;
                eImdmIyv(mPCChatChannel);
                p454op.AAnYcst.yxejkub(this.njNibPNp.tvName, mPCChatChannel.channelName);
                this.njNibPNp.getRoot().setOnClickListener(new View.OnClickListener() { // from class: Cm.RFQ3AA8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AAnYcst.RFQ3AA8.eTQUrp(this.njNibPNp, model, i10, view);
                    }
                });
            }
        }

        public final void sMxPLer(IJRDataModel iJRDataModel, int i10) {
            this.njNibPNp.getRoot().setEnabled(false);
            this.njNibPNp.getRoot().setClickable(false);
            if (iJRDataModel instanceof MPCChatChannel) {
                ScanNPayCircularProgressBar progressBar = this.njNibPNp.progressBar;
                Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
                p454op.AAnYcst.rJCQt16(progressBar, false, 1, null);
                ScanRecentCallbacks scanRecentCallbacksRjljd6i = this.gmzPK.rjljd6i();
                if (scanRecentCallbacksRjljd6i != null) {
                    scanRecentCallbacksRjljd6i.onClick(iJRDataModel, i10 + 1);
                }
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: Cm.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    AAnYcst.RFQ3AA8.c1pvtY(this.njNibPNp);
                }
            }, SFConstants.SF_INFO_BAR_SWITCHING_DELAY);
        }
    }

    public AAnYcst(ScanRecentCallbacks scanRecentCallbacks, boolean z10) {
        this.njNibPNp = scanRecentCallbacks;
        this.vo5p9AUA = z10;
        this.gmzPK = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.gmzPK.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        IJRDataModel iJRDataModel = (IJRDataModel) this.gmzPK.get(i10);
        if (iJRDataModel instanceof MPCChatChannel) {
            return 101;
        }
        return iJRDataModel instanceof ActionCTA ? 102 : 103;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof RFQ3AA8) {
            Object obj = this.gmzPK.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((RFQ3AA8) holder).mK94T((IJRDataModel) obj, i10);
        } else if (holder instanceof MY3jR) {
            Object obj2 = this.gmzPK.get(i10);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type net.one97.paytm.scanner.models.ActionCTA");
            ((MY3jR) holder).sMxPLer((ActionCTA) obj2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 101) {
            LytNewRecentBinding lytNewRecentBindingInflate = LytNewRecentBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(lytNewRecentBindingInflate, "inflate(...)");
            return new RFQ3AA8(this, lytNewRecentBindingInflate);
        }
        if (i10 != 102) {
            return new C0022AAnYcst(this, new View(parent.getContext()));
        }
        LytNewRecentBinding lytNewRecentBindingInflate2 = LytNewRecentBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(lytNewRecentBindingInflate2, "inflate(...)");
        return new MY3jR(this, lytNewRecentBindingInflate2);
    }

    public final ScanRecentCallbacks rjljd6i() {
        return this.njNibPNp;
    }

    public final void zPJpxWz(ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.gmzPK.addAll(list);
        notifyDataSetChanged();
    }

    public /* synthetic */ AAnYcst(ScanRecentCallbacks scanRecentCallbacks, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(scanRecentCallbacks, (i10 & 2) != 0 ? false : z10);
    }
}
