package p571sm;

import B7.LNd998w;
import B7.RFQ3AA8;
import Mp.XbU7b;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.camera.camera2.internal.compat.GU39Hcg;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.referral.model.W7Cnq5;
import net.one97.paytm.referral.viewmodel.ReferralDashboardViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Jg4Z0Io9 extends RecyclerView.GU39Hcg {
    public ReferralDashboardViewModel gmzPK;
    public ArrayList njNibPNp;
    public Function3 vo5p9AUA;
    public Handler zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        public final /* synthetic */ W7Cnq5 aXYSYCVY;
        public final /* synthetic */ AppCompatImageView eLbhX59K;
        public final /* synthetic */ AppCompatTextView eszJ2B0a;

        public AAnYcst(AppCompatTextView appCompatTextView, W7Cnq5 w7Cnq5, AppCompatImageView appCompatImageView) {
            this.eszJ2B0a = appCompatTextView;
            this.aXYSYCVY = w7Cnq5;
            this.eLbhX59K = appCompatImageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, LNd998w lNd998w) {
            this.eLbhX59K.setVisibility(0);
            this.eszJ2B0a.setVisibility(4);
            this.eLbhX59K.setImageDrawable(drawable);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.setVisibility(0);
            String strUTIfLNK0 = this.aXYSYCVY.uTIfLNK0();
            if (strUTIfLNK0 == null || StringsKt.isBlank(strUTIfLNK0)) {
                AppCompatImageView appCompatImageView = this.eLbhX59K;
                appCompatImageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(appCompatImageView.getContext(), XbU7b.ic_referral_referee_no_image));
            } else {
                this.eLbhX59K.setVisibility(4);
                this.eszJ2B0a.setText(this.aXYSYCVY.uTIfLNK0());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ Jg4Z0Io9 njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Jg4Z0Io9 jg4Z0Io9, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.njNibPNp = jg4Z0Io9;
        }
    }

    public Jg4Z0Io9(ArrayList contactDataList, Function3 getClickEvent, ReferralDashboardViewModel referralDashboardViewModel) {
        Intrinsics.checkNotNullParameter(contactDataList, "contactDataList");
        Intrinsics.checkNotNullParameter(getClickEvent, "getClickEvent");
        Intrinsics.checkNotNullParameter(referralDashboardViewModel, "referralDashboardViewModel");
        this.njNibPNp = contactDataList;
        this.vo5p9AUA = getClickEvent;
        this.gmzPK = referralDashboardViewModel;
        this.zYD7SXW6 = new Handler(Looper.getMainLooper());
    }

    public static final void zPJpxWz(Jg4Z0Io9 jg4Z0Io9, W7Cnq5 w7Cnq5, int i10, View view) {
        if (!jg4Z0Io9.gmzPK.getIsWhatsAppInstalled() || w7Cnq5.q1ORKN() == 0) {
            jg4Z0Io9.vo5p9AUA.invoke(Integer.valueOf(i10), Integer.valueOf(GU39Hcg.CAMERA_CHARACTERISTICS_CREATION_ERROR), "");
        } else {
            jg4Z0Io9.vo5p9AUA.invoke(Integer.valueOf(i10), 10003, "");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ viewHolder, final int i10) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        MY3jR mY3jR = (MY3jR) viewHolder;
        Object obj = this.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        final W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        if (!this.gmzPK.getIsWhatsAppInstalled() || w7Cnq5.q1ORKN() == 0) {
            ((AppCompatImageView) mY3jR.itemView.findViewById(Mp.W7Cnq5.ivDReferRowAction)).setImageDrawable(null);
        } else {
            ((AppCompatImageView) mY3jR.itemView.findViewById(Mp.W7Cnq5.ivDReferRowAction)).setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(mY3jR.itemView.getContext(), XbU7b.ic_whatsapp));
        }
        ((AppCompatTextView) mY3jR.itemView.findViewById(Mp.W7Cnq5.tvDReferRowName)).setText(w7Cnq5.rJCQt16());
        net.one97.paytm.vipcashback.utils.MY3jR mY3jR2 = net.one97.paytm.vipcashback.utils.MY3jR.eszJ2B0a;
        View itemView = mY3jR.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        mY3jR2.eszJ2B0a(itemView);
        mY3jR.itemView.setOnClickListener(new View.OnClickListener() { // from class: sm.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Jg4Z0Io9.zPJpxWz(this.njNibPNp, w7Cnq5, i10, view);
            }
        });
        qLLw0g(w7Cnq5, mY3jR);
        AppCompatTextView appCompatTextView = (AppCompatTextView) mY3jR.itemView.findViewById(Mp.W7Cnq5.tvDReferRowInitial);
        AppCompatImageView appCompatImageView = (AppCompatImageView) mY3jR.itemView.findViewById(Mp.W7Cnq5.ivDReferRowProfile);
        String strRtsRj = w7Cnq5.rtsRj();
        if (strRtsRj != null && strRtsRj.length() != 0) {
            VVpVRy.MY3jR mY3jR3 = VVpVRy.dhljW;
            Context context = appCompatImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR3.eszJ2B0a(context), w7Cnq5.rtsRj(), null, 2, null).asrpyB(false).gbFHS2(null, new AAnYcst(appCompatTextView, w7Cnq5, appCompatImageView));
            return;
        }
        appCompatTextView.setVisibility(0);
        String strUTIfLNK0 = w7Cnq5.uTIfLNK0();
        if (strUTIfLNK0 == null || StringsKt.isBlank(strUTIfLNK0)) {
            appCompatImageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(appCompatImageView.getContext(), XbU7b.ic_referral_referee_no_image));
        } else {
            appCompatTextView.setVisibility(0);
            appCompatTextView.setText(w7Cnq5.uTIfLNK0());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.item_dashboard_refer_contact_row, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new MY3jR(this, viewInflate);
    }

    public final void qLLw0g(W7Cnq5 w7Cnq5, MY3jR mY3jR) {
        CardView cardView = (CardView) mY3jR.itemView.findViewById(Mp.W7Cnq5.cvDReferRow);
        try {
            cardView.setCardBackgroundColor(w7Cnq5.zDWsfFRp());
            ((AppCompatTextView) mY3jR.itemView.findViewById(Mp.W7Cnq5.tvDReferRowInitial)).setTextColor(w7Cnq5.uYRSwDm());
        } catch (Exception unused) {
            cardView.setCardBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(cardView.getContext(), Mp.LNd998w.color_51768d));
        }
    }
}
