package net.one97.paytm.v2.features.offerdetail.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.vipcashback.GameOfferDetailModel;
import net.one97.paytm.common.entity.vipcashback.TransactionsInfo;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class ZKBAd extends RecyclerView.GU39Hcg {
    public final Context gmzPK;
    public GameOfferDetailModel njNibPNp;
    public List vo5p9AUA;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $eventAction;
        final /* synthetic */ String $eventCategory;
        final /* synthetic */ ArrayList<String> $eventLabels;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$eventCategory = str;
            this.$eventAction = str2;
            this.$eventLabels = arrayList;
            this.$screenName = str3;
            this.$verticalId = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, this.$screenName, this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, null, this.$screenName, this.$verticalId);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final View fdmP9GD;
        public final LottieAnimationView gmzPK;
        public final TextView njNibPNp;
        public final /* synthetic */ ZKBAd pz7TsV;
        public final AppCompatImageView vo5p9AUA;
        public final View vskcqLTQ;
        public final AppCompatTextView xINpNt2d;
        public final AppCompatTextView zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements B7.RFQ3AA8 {
            public final /* synthetic */ TransactionsInfo aXYSYCVY;

            public AAnYcst(TransactionsInfo transactionsInfo) {
                this.aXYSYCVY = transactionsInfo;
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                SpannableStringBuilder spannableStringBuilderBsO5Vo;
                AppCompatTextView appCompatTextViewETQUrp = MY3jR.this.eTQUrp();
                if (appCompatTextViewETQUrp != null) {
                    if (drawable != null) {
                        spannableStringBuilderBsO5Vo = MY3jR.this.bsO5Vo(this.aXYSYCVY.getCashBackText() + " ", drawable);
                    } else {
                        spannableStringBuilderBsO5Vo = null;
                    }
                    appCompatTextViewETQUrp.setText(spannableStringBuilderBsO5Vo);
                }
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
                Context context = MY3jR.this.itemView.getContext();
                if (context != null) {
                    MY3jR mY3jR = MY3jR.this;
                    TransactionsInfo transactionsInfo = this.aXYSYCVY;
                    AppCompatTextView appCompatTextViewETQUrp = mY3jR.eTQUrp();
                    if (appCompatTextViewETQUrp != null) {
                        appCompatTextViewETQUrp.setText(CommonMethods.Companion.mTWLV(CommonMethods.eszJ2B0a, transactionsInfo.getCashBackText() + " ", Mp.XbU7b.cashback_placeholder, context, false, 8, null));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.v2.features.offerdetail.ui.ZKBAd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2083MY3jR implements B7.RFQ3AA8 {
            public final /* synthetic */ TransactionsInfo aXYSYCVY;

            public C2083MY3jR(TransactionsInfo transactionsInfo) {
                this.aXYSYCVY = transactionsInfo;
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                SpannableStringBuilder spannableStringBuilderBsO5Vo;
                AppCompatTextView appCompatTextViewETQUrp = MY3jR.this.eTQUrp();
                if (appCompatTextViewETQUrp != null) {
                    if (drawable != null) {
                        spannableStringBuilderBsO5Vo = MY3jR.this.bsO5Vo(this.aXYSYCVY.getCashBackText() + " ", drawable);
                    } else {
                        spannableStringBuilderBsO5Vo = null;
                    }
                    appCompatTextViewETQUrp.setText(spannableStringBuilderBsO5Vo);
                }
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
                Context context = MY3jR.this.itemView.getContext();
                if (context != null) {
                    MY3jR mY3jR = MY3jR.this;
                    TransactionsInfo transactionsInfo = this.aXYSYCVY;
                    AppCompatTextView appCompatTextViewETQUrp = mY3jR.eTQUrp();
                    if (appCompatTextViewETQUrp != null) {
                        appCompatTextViewETQUrp.setText(CommonMethods.Companion.mTWLV(CommonMethods.eszJ2B0a, transactionsInfo.getCashBackText() + " ", Mp.XbU7b.cashback_placeholder, context, false, 8, null));
                    }
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements B7.RFQ3AA8 {
            public RFQ3AA8() {
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                SpannableStringBuilder spannableStringBuilderBsO5Vo;
                AppCompatTextView appCompatTextViewETQUrp = MY3jR.this.eTQUrp();
                if (appCompatTextViewETQUrp != null) {
                    if (drawable != null) {
                        MY3jR mY3jR = MY3jR.this;
                        String string = mY3jR.itemView.getContext().getString(Mp.HicDZW.cashback_timeline_you_are_here_text);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        spannableStringBuilderBsO5Vo = mY3jR.bsO5Vo(string, drawable);
                    } else {
                        spannableStringBuilderBsO5Vo = null;
                    }
                    appCompatTextViewETQUrp.setText(spannableStringBuilderBsO5Vo);
                }
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
                MY3jR mY3jR;
                AppCompatTextView appCompatTextViewETQUrp;
                Context context = MY3jR.this.itemView.getContext();
                if (context == null || (appCompatTextViewETQUrp = (mY3jR = MY3jR.this).eTQUrp()) == null) {
                    return;
                }
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                String string = mY3jR.itemView.getContext().getString(Mp.HicDZW.cashback_timeline_you_are_here_text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                appCompatTextViewETQUrp.setText(CommonMethods.Companion.mTWLV(companion, string, Mp.XbU7b.cashback_placeholder, context, false, 8, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ZKBAd zKBAd, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.pz7TsV = zKBAd;
            this.njNibPNp = (TextView) itemView.findViewById(Mp.W7Cnq5.tv_timeline_stage_title);
            this.vo5p9AUA = (AppCompatImageView) itemView.findViewById(Mp.W7Cnq5.iv_timeline_status_icon);
            this.gmzPK = (LottieAnimationView) itemView.findViewById(Mp.W7Cnq5.tv_timeline_current_stage);
            this.zYD7SXW6 = (AppCompatTextView) itemView.findViewById(Mp.W7Cnq5.tv_view_all_link);
            this.xINpNt2d = (AppCompatTextView) itemView.findViewById(Mp.W7Cnq5.tv_timeline_stage_description);
            this.fdmP9GD = itemView.findViewById(Mp.W7Cnq5.timeline_status_line_bottom);
            this.vskcqLTQ = itemView.findViewById(Mp.W7Cnq5.timeline_status_line_top);
        }

        public static final void d3penA(ZKBAd zKBAd, MY3jR mY3jR, View view) {
            List listMTWLV = zKBAd.mTWLV();
            if (listMTWLV != null) {
                listMTWLV.clear();
            }
            zKBAd.n84TFkA9(zKBAd.q1ORKN().transactionsInfos);
            zKBAd.notifyDataSetChanged();
            zKBAd.bsO5Vo(true);
            Context context = mY3jR.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ArrayList arrayListUTIfLNK0 = zKBAd.uTIfLNK0();
            if (arrayListUTIfLNK0 == null) {
                arrayListUTIfLNK0 = new ArrayList();
            }
            zKBAd.sMxPLer(context, "cashback_offers", "view_all_clicked", arrayListUTIfLNK0, "/offer-details", "cashback");
        }

        public final SpannableStringBuilder bsO5Vo(String text, Drawable drawable) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            String str = text + " ";
            drawable.setBounds(0, 0, 35, 35);
            ImageSpan imageSpan = new ImageSpan(drawable, 1);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.setSpan(imageSpan, str.length() - 1, str.length(), 33);
            return spannableStringBuilder;
        }

        public final void c1pvtY() {
            if (this.pz7TsV.rJCQt16()) {
                try {
                    Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    int iELbhX59K = xbU7b.eLbhX59K(itemView, Mp.RFQ3AA8.textNeutralStrong);
                    this.njNibPNp.setTextColor(iELbhX59K);
                    this.xINpNt2d.setTextColor(iELbhX59K);
                } catch (Exception unused) {
                }
            }
        }

        public final void ceTXybVl() {
            if (this.pz7TsV.q1ORKN().completedTimelineCount <= 1 || getPosition() != 0 || this.pz7TsV.jAM6dcNA()) {
                this.zYD7SXW6.setVisibility(8);
                return;
            }
            this.zYD7SXW6.setVisibility(0);
            this.zYD7SXW6.setText(this.itemView.getContext().getString(Mp.HicDZW.cashback_timeline_view_all_text));
            AppCompatTextView appCompatTextView = this.zYD7SXW6;
            final ZKBAd zKBAd = this.pz7TsV;
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.offerdetail.ui.GMtmhHQ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ZKBAd.MY3jR.d3penA(zKBAd, this, view);
                }
            });
        }

        public final void eImdmIyv(TransactionsInfo transaction) {
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            c1pvtY();
            sMxPLer();
            z3luKc(transaction);
            fk0tr(transaction);
            if (transaction.getIsSuccessful()) {
                String message = transaction.getMessage();
                if (message == null || StringsKt.isBlank(message) || this.pz7TsV.jAM6dcNA()) {
                    TextView textView = this.njNibPNp;
                    if (textView != null) {
                        textView.setText(this.itemView.getContext().getString(Mp.HicDZW.cashback_payment_done, CommonMethods.eszJ2B0a.gbFHS2(transaction.getStage() + 1)) + this.itemView.getContext().getString(Mp.HicDZW.cashback_timeline_done_text));
                    }
                } else {
                    this.njNibPNp.setText(transaction.getMessage());
                    ((TextView) this.itemView.findViewById(Mp.W7Cnq5.tv_timeline_stage_description)).setVisibility(8);
                }
                this.vo5p9AUA.setVisibility(0);
                this.vo5p9AUA.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.itemView.getContext(), Mp.XbU7b.success_themed));
                this.gmzPK.setVisibility(4);
            } else {
                mK94T(transaction);
            }
            jdF33N(transaction);
            ceTXybVl();
        }

        public final AppCompatTextView eTQUrp() {
            return this.xINpNt2d;
        }

        public final void egsKh(TransactionsInfo transactionsInfo) {
            String cashBackText = transactionsInfo.getCashBackText();
            if (cashBackText == null || StringsKt.isBlank(cashBackText)) {
                this.xINpNt2d.setVisibility(8);
            } else {
                this.xINpNt2d.setVisibility(0);
                wtGiK9b(transactionsInfo);
            }
        }

        public final void fk0tr(TransactionsInfo transactionsInfo) {
            if (!nyeBEo(transactionsInfo)) {
                egsKh(transactionsInfo);
            } else {
                this.xINpNt2d.setVisibility(0);
                this.xINpNt2d.setText(this.itemView.getContext().getString(Mp.HicDZW.cashback_timeline_halfway_there_text));
            }
        }

        public final void jdF33N(TransactionsInfo transactionsInfo) {
            if (this.pz7TsV.q1ORKN().currentPayment != transactionsInfo.getStage()) {
                this.njNibPNp.setTypeface(Typeface.DEFAULT);
                return;
            }
            this.njNibPNp.setText(this.itemView.getContext().getString(Mp.HicDZW.cashback_timeline_make_payment_text) + this.itemView.getContext().getString(Mp.HicDZW.cashback_payment_done, CommonMethods.eszJ2B0a.gbFHS2(transactionsInfo.getStage() + 1)) + this.itemView.getContext().getString(Mp.HicDZW.cashback_timeline_now_text));
            this.njNibPNp.setTypeface(Typeface.DEFAULT_BOLD);
            this.xINpNt2d.setVisibility(0);
            if (this.pz7TsV.q1ORKN().transactionsInfos.size() > 1) {
                p587t7.MY3jR.eszJ2B0a.aXYSYCVY("pin.png", this.pz7TsV.getContext(), Integer.valueOf(Mp.XbU7b.cashback_placeholder), new RFQ3AA8());
            }
        }

        public final void mK94T(TransactionsInfo transactionsInfo) {
            GradientDrawable gradientDrawable;
            if (this.pz7TsV.q1ORKN().currentPayment == transactionsInfo.getStage()) {
                this.vo5p9AUA.setVisibility(4);
                LottieAnimationView lottieAnimationView = this.gmzPK;
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setAnimation("cashback_payment_check_pulse.json");
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.playAnimation();
            } else {
                this.gmzPK.setVisibility(4);
                if (this.pz7TsV.rJCQt16()) {
                    Context context = this.itemView.getContext();
                    int i10 = Mp.XbU7b.active_offer_detail_timeline_journey_circle_dark;
                    Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
                    Drawable drawableMutate = drawableOsx7Pl0E != null ? drawableOsx7Pl0E.mutate() : null;
                    gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
                    if (gradientDrawable != null) {
                        try {
                            Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
                            View itemView = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                            gradientDrawable.setColor(xbU7b.eLbhX59K(itemView, Mp.RFQ3AA8.surface4));
                        } catch (Exception unused) {
                            gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), Mp.LNd998w.color_1d252d));
                        }
                        this.vo5p9AUA.setImageDrawable(gradientDrawable);
                    } else {
                        this.vo5p9AUA.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.itemView.getContext(), i10));
                    }
                } else {
                    this.vo5p9AUA.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.itemView.getContext(), Mp.XbU7b.active_offer_detail_timeline_journey_circle));
                    Drawable drawable = this.vo5p9AUA.getDrawable();
                    Drawable drawableMutate2 = drawable != null ? drawable.mutate() : null;
                    gradientDrawable = drawableMutate2 instanceof GradientDrawable ? (GradientDrawable) drawableMutate2 : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), Mp.LNd998w.white));
                    }
                }
                this.vo5p9AUA.setVisibility(0);
            }
            this.njNibPNp.setText(this.itemView.getContext().getString(Mp.HicDZW.cashback_payment_done, CommonMethods.eszJ2B0a.gbFHS2(transactionsInfo.getStage() + 1)));
            if (!this.pz7TsV.rJCQt16()) {
                this.njNibPNp.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), Mp.LNd998w.color_333333));
                return;
            }
            try {
                TextView textView = this.njNibPNp;
                Yc.XbU7b xbU7b2 = Yc.XbU7b.eszJ2B0a;
                View itemView2 = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                textView.setTextColor(xbU7b2.eLbhX59K(itemView2, Mp.RFQ3AA8.textNeutralStrong));
            } catch (Exception unused2) {
                this.njNibPNp.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), Mp.LNd998w.color_333333));
            }
        }

        public final boolean nyeBEo(TransactionsInfo transactionsInfo) {
            return this.pz7TsV.q1ORKN().transactionsInfos.size() / 2 == transactionsInfo.getStage() + 1 && transactionsInfo.getIsSuccessful() && this.pz7TsV.q1ORKN().transactionsInfos.size() / 2 >= 4 && transactionsInfo.getStage() != this.pz7TsV.q1ORKN().currentPayment;
        }

        public final void sMxPLer() {
            if (this.pz7TsV.rJCQt16()) {
                View view = this.vskcqLTQ;
                int i10 = Mp.XbU7b.vertical_timeline_journey_line_dark;
                view.setBackgroundResource(i10);
                this.fdmP9GD.setBackgroundResource(i10);
                return;
            }
            View view2 = this.vskcqLTQ;
            int i11 = Mp.XbU7b.vertical_timeline_journey_line;
            view2.setBackgroundResource(i11);
            this.fdmP9GD.setBackgroundResource(i11);
        }

        public final void wtGiK9b(TransactionsInfo transactionsInfo) {
            if (transactionsInfo.getStage() + 1 == this.pz7TsV.q1ORKN().transactionsInfos.size()) {
                p587t7.MY3jR.eszJ2B0a.aXYSYCVY("confetti.png", this.pz7TsV.getContext(), Integer.valueOf(Mp.XbU7b.cashback_placeholder), new C2083MY3jR(transactionsInfo));
            } else {
                p587t7.MY3jR.eszJ2B0a.aXYSYCVY("gift.png", this.pz7TsV.getContext(), Integer.valueOf(Mp.XbU7b.cashback_placeholder), new AAnYcst(transactionsInfo));
            }
        }

        public final void z3luKc(TransactionsInfo transactionsInfo) {
            List listMTWLV;
            List listMTWLV2;
            if (this.pz7TsV.q1ORKN().transactionsInfos.size() == 1 || !((listMTWLV = this.pz7TsV.mTWLV()) == null || listMTWLV.isEmpty() || (listMTWLV2 = this.pz7TsV.mTWLV()) == null || listMTWLV2.size() != 1)) {
                this.fdmP9GD.setVisibility(8);
                this.vskcqLTQ.setVisibility(8);
                return;
            }
            if (transactionsInfo.getStage() == this.pz7TsV.q1ORKN().transactionsInfos.size() - 1) {
                this.fdmP9GD.setVisibility(8);
            } else {
                this.fdmP9GD.setVisibility(0);
            }
            if (transactionsInfo.getStage() == 0) {
                this.vskcqLTQ.setVisibility(8);
            } else {
                this.vskcqLTQ.setVisibility(0);
            }
        }
    }

    public ZKBAd(GameOfferDetailModel gameGameOfferDetailModel, List list, Context context) {
        Intrinsics.checkNotNullParameter(gameGameOfferDetailModel, "gameGameOfferDetailModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = gameGameOfferDetailModel;
        this.vo5p9AUA = list;
        this.gmzPK = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean rJCQt16() {
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                return hicDZWELbhX59K.isDarkModeEnabled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sMxPLer(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(context, str, str2, arrayList, str3, str4, null), 3, null);
    }

    public final void bsO5Vo(boolean z10) {
        this.zYD7SXW6 = z10;
    }

    public final Context getContext() {
        return this.gmzPK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.vo5p9AUA;
        return list != null ? list.size() : this.njNibPNp.transactionsInfos.size();
    }

    public final boolean jAM6dcNA() {
        return this.zYD7SXW6;
    }

    public final List mTWLV() {
        return this.vo5p9AUA;
    }

    public final void n84TFkA9(List list) {
        this.vo5p9AUA = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.item_game_vertical_timeline, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new MY3jR(this, viewInflate);
    }

    public final GameOfferDetailModel q1ORKN() {
        return this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        TransactionsInfo transactionsInfo;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List list = this.vo5p9AUA;
        if (list == null || (transactionsInfo = (TransactionsInfo) list.get(i10)) == null) {
            transactionsInfo = this.njNibPNp.transactionsInfos.get(i10);
        }
        Intrinsics.checkNotNull(transactionsInfo);
        holder.eImdmIyv(transactionsInfo);
    }

    public final ArrayList uTIfLNK0() {
        ArrayList arrayList = new ArrayList();
        String str = this.njNibPNp.mCampaignId;
        if (str != null && str.length() != 0) {
            arrayList.add(this.njNibPNp.mCampaignId);
        }
        arrayList.add("journey_offer");
        return arrayList;
    }
}
