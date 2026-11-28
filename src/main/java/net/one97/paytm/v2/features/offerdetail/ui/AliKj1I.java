package net.one97.paytm.v2.features.offerdetail.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.SprintConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.vipcashback.GameOfferDetailModel;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.offerdetail.viewmodel.GameCampainViewModel;
import net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 L2\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003JE\u0010'\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020 0#2\u0006\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020 H\u0002¢\u0006\u0004\b'\u0010(J-\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0004¢\u0006\u0004\b2\u0010\u0003J\u0015\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001d\u0010;\u001a\u00020:2\u0006\u00107\u001a\u00020 2\u0006\u00109\u001a\u000208¢\u0006\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\"\u0010G\u001a\u00020/8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020 0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lnet/one97/paytm/v2/features/offerdetail/ui/AliKj1I;", "Lsd/HicDZW;", "<init>", "()V", "", "nZA6mbkU", "ncaY0ovd", "eKMa02P", "kizXFy", "", "bPMWP", "()Z", "", "completedTimelineCount", "size", "iQdQxA", "(II)V", "colorCode", "l67YuttP", "(I)V", "ii763sXT", "Lnc/Jg4Z0Io9;", "activeItem", "rVUZ0kT", "(Lnc/Jg4Z0Io9;)V", "Lnc/MY3jR;", "newItem", "k5jtefQd", "(Lnc/MY3jR;)V", "oTNo2", "Landroid/content/Context;", "context", "", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "Ljava/util/ArrayList;", "eventLabels", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "ujRx4Hw0", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "awwDYus", "Lnet/one97/paytm/common/entity/vipcashback/GameOfferDetailModel;", "data", "dtqdTx", "(Lnet/one97/paytm/common/entity/vipcashback/GameOfferDetailModel;)V", "text", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/text/SpannableStringBuilder;", "yhZm6", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)Landroid/text/SpannableStringBuilder;", "Lnet/one97/paytm/v2/features/offerdetail/viewmodel/GameCampainViewModel;", "njNibPNp", "Lnet/one97/paytm/v2/features/offerdetail/viewmodel/GameCampainViewModel;", "mViewModel", "vo5p9AUA", "Landroid/view/View;", "getMView", "()Landroid/view/View;", "setMView", "(Landroid/view/View;)V", "mView", "Landroidx/lifecycle/RNKsLmd;", "gmzPK", "Landroidx/lifecycle/RNKsLmd;", "acceptOfferObserver", "zYD7SXW6", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AliKj1I extends p562sd.HicDZW {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final RNKsLmd acceptOfferObserver = new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.XR9Xco
        @Override // androidx.lifecycle.RNKsLmd
        public final void onChanged(Object obj) {
            AliKj1I.zECWbFJ(this.njNibPNp, (String) obj);
        }
    };

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public GameCampainViewModel mViewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public View mView;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.v2.features.offerdetail.ui.AliKj1I$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AliKj1I eszJ2B0a(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Bundle bundle = new Bundle();
            if (intent.hasExtra(p497q7.SFMiYa.CASHBACK_OFFER_ID)) {
                bundle.putString(p497q7.SFMiYa.CASHBACK_OFFER_ID, intent.getStringExtra(p497q7.SFMiYa.CASHBACK_OFFER_ID));
            }
            if (intent.hasExtra(p497q7.SFMiYa.CASHBACK_CAMPAIGN_ID)) {
                bundle.putString(p497q7.SFMiYa.CASHBACK_CAMPAIGN_ID, intent.getStringExtra(p497q7.SFMiYa.CASHBACK_CAMPAIGN_ID));
            }
            if (intent.hasExtra("campaign")) {
                bundle.putSerializable("campaign", intent.getSerializableExtra("campaign"));
            }
            bundle.putBoolean("isActivated", intent.getBooleanExtra("isActivated", false));
            if (intent.hasExtra("supercashGame")) {
                bundle.putSerializable("supercashGame", intent.getSerializableExtra("supercashGame"));
            }
            AliKj1I aliKj1I = new AliKj1I();
            aliKj1I.setArguments(bundle);
            return aliKj1I;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ClickableSpan {
        public N1vNRFSd() {
        }

        public static final void aXYSYCVY(NestedScrollView nestedScrollView, AliKj1I aliKj1I) {
            nestedScrollView.scrollTo(0, ((TextView) aliKj1I.getMView().findViewById(Mp.W7Cnq5.tv_tnc_label)).getBottom());
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View textView) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            CommonMethods.eszJ2B0a.jdF33N(textView);
            final NestedScrollView nestedScrollView = (NestedScrollView) AliKj1I.this.getMView().findViewById(Mp.W7Cnq5.scrollView);
            final AliKj1I aliKj1I = AliKj1I.this;
            nestedScrollView.post(new Runnable() { // from class: net.one97.paytm.v2.features.offerdetail.ui.ItX6BnZf
                @Override // java.lang.Runnable
                public final void run() {
                    AliKj1I.N1vNRFSd.aXYSYCVY(nestedScrollView, aliKj1I);
                }
            });
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            FragmentActivity activity = AliKj1I.this.getActivity();
            Intrinsics.checkNotNull(activity);
            ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(activity.getApplicationContext(), AliKj1I.this.bPMWP() ? Mp.LNd998w.color_1576DB : Mp.LNd998w.color_00b9f5));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements B7.RFQ3AA8 {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ int eLbhX59K;
        public final /* synthetic */ int zDWsfFRp;

        public RFQ3AA8(Context context, int i10, int i11) {
            this.aXYSYCVY = context;
            this.eLbhX59K = i10;
            this.zDWsfFRp = i11;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            TextView textView;
            SpannableStringBuilder spannableStringBuilderAppend;
            View mView = AliKj1I.this.getMView();
            if (mView == null || (textView = (TextView) mView.findViewById(Mp.W7Cnq5.activeOfferTopBarText)) == null) {
                return;
            }
            if (drawable != null) {
                AliKj1I aliKj1I = AliKj1I.this;
                Context context = this.aXYSYCVY;
                int i10 = this.eLbhX59K;
                int i11 = this.zDWsfFRp;
                String string = context.getString(Mp.HicDZW.cashback_timeline_top_bar_text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                spannableStringBuilderAppend = aliKj1I.yhZm6(string, drawable).append((CharSequence) (context.getString(Mp.HicDZW.cashback_timeline_top_bar_only_sub_text) + (i10 - i11) + context.getString(Mp.HicDZW.cashback_timeline_top_bar_payments_sub_text)));
            } else {
                spannableStringBuilderAppend = null;
            }
            textView.setText(spannableStringBuilderAppend);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            TextView textView;
            View mView = AliKj1I.this.getMView();
            if (mView == null || (textView = (TextView) mView.findViewById(Mp.W7Cnq5.activeOfferTopBarText)) == null) {
                return;
            }
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String string = this.aXYSYCVY.getString(Mp.HicDZW.cashback_timeline_top_bar_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(CommonMethods.Companion.mTWLV(companion, string, Mp.XbU7b.cashback_placeholder, this.aXYSYCVY, false, 8, null).append((CharSequence) (this.aXYSYCVY.getString(Mp.HicDZW.cashback_timeline_top_bar_only_sub_text) + (this.eLbhX59K - this.zDWsfFRp) + this.aXYSYCVY.getString(Mp.HicDZW.cashback_timeline_top_bar_payments_sub_text))));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $eventAction;
        final /* synthetic */ String $eventCategory;
        final /* synthetic */ ArrayList<String> $eventLabels;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, Continuation<? super XbU7b> continuation) {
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
            return new XbU7b(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, this.$screenName, this.$verticalId, continuation);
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void aDAs2Wj(GameOfferDetailModel gameOfferDetailModel, GameOfferDetailModel gameOfferDetailModel2, AliKj1I aliKj1I, View view) {
        ArrayList arrayList;
        String str = gameOfferDetailModel.mCampaignId;
        if (str == null || str.length() == 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.add(gameOfferDetailModel.mCampaignId);
            if (gameOfferDetailModel2.showTimeLine) {
                arrayList.add("journey_offer");
            }
        }
        Context contextRequireContext = aliKj1I.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        aliKj1I.ujRx4Hw0(contextRequireContext, "cashback_offers", "transaction_cta_clicked", arrayList, "/offer-details", "cashback");
        net.one97.paytm.vipcashback.utils.LksRT6.eszJ2B0a.eLbhX59K(true);
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(aliKj1I.getActivity(), gameOfferDetailModel2.ctaLink);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean bPMWP() {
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

    public static final void cHqesYC(AliKj1I aliKj1I, View view) {
        FragmentActivity activity = aliKj1I.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void eKMa02P() {
        Integer numValueOf = Integer.valueOf(Mp.W7Cnq5.cashbackText);
        int i10 = Mp.N1vNRFSd.dimen_16sp;
        Pair pair = TuplesKt.to(numValueOf, Integer.valueOf(i10));
        Pair pair2 = TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.winningTextView), Integer.valueOf(Kc.LNd998w.dimen_20sp));
        Integer numValueOf2 = Integer.valueOf(Mp.W7Cnq5.validity);
        int i11 = Mp.N1vNRFSd.dimen_14sp;
        Pair pair3 = TuplesKt.to(numValueOf2, Integer.valueOf(i11));
        Integer numValueOf3 = Integer.valueOf(Mp.W7Cnq5.voucherCodeLabel);
        int i12 = Kc.LNd998w.dimen_10sp;
        try {
            for (Pair pair4 : CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, pair3, TuplesKt.to(numValueOf3, Integer.valueOf(i12)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.voucherCodeText), Integer.valueOf(i11)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.voucherCopyCode), Integer.valueOf(i11)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.pinCodeLabel), Integer.valueOf(i12)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.pinCodeText), Integer.valueOf(i11)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.pinCopyCode), Integer.valueOf(i11)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.tv_how_to_redeem), Integer.valueOf(i10)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.tv_how_to_redeem_text), Integer.valueOf(i11)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.tv_tnc_label), Integer.valueOf(Kc.LNd998w.dimen_12sp)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.tv_tnc_text), Integer.valueOf(i11)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.payButton), Integer.valueOf(i10)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.activeOfferTopBarText), Integer.valueOf(i11)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.tv_agree_term_condition), Integer.valueOf(i11))})) {
                int iIntValue = ((Number) pair4.component1()).intValue();
                int iIntValue2 = ((Number) pair4.component2()).intValue();
                TextView textView = (TextView) getMView().findViewById(iIntValue);
                if (textView != null) {
                    textView.setTextSize(0, getResources().getDimension(iIntValue2));
                }
            }
        } catch (Exception unused) {
        }
    }

    public static final void eYV4OT(final AliKj1I aliKj1I, CJRCommonNetworkCall cJRCommonNetworkCall) {
        FragmentActivity activity = aliKj1I.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.v2.features.offerdetail.ui.CashbackCompaignGameDetail");
        ((CashbackCompaignGameDetail) activity).showLoader(false);
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        FragmentActivity activity2 = aliKj1I.getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        companion.h50zL1N((AppCompatActivity) activity2, new Function0() { // from class: net.one97.paytm.v2.features.offerdetail.ui.IMpOqqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AliKj1I.xdu68(this.njNibPNp);
            }
        });
    }

    private final void ii763sXT() {
        String string = getString(Mp.HicDZW.cashback_term_and_condition);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(Mp.HicDZW.cashback_agree_term_and_condition);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2 + " " + string);
        spannableString.setSpan(new N1vNRFSd(), spannableString.length() - string.length(), spannableString.length(), 33);
        TextView textView = (TextView) getMView().findViewById(Mp.W7Cnq5.tv_agree_term_condition);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private final void kizXFy() {
        Button button = (Button) getMView().findViewById(Mp.W7Cnq5.payButton);
        if (button != null) {
            int i10 = bPMWP() ? Mp.LNd998w.color_006FBF : Mp.LNd998w.color_004299;
            button.setBackgroundTintList(null);
            float f10 = button.getResources().getDisplayMetrics().density * 4.0f;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(button.getContext(), i10));
            gradientDrawable.setCornerRadius(f10);
            button.setBackground(gradientDrawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l67YuttP(int colorCode) {
        FragmentActivity activity;
        if (getContext() == null || (activity = getActivity()) == null) {
            return;
        }
        activity.getWindow().setStatusBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(activity, colorCode));
    }

    private final void nZA6mbkU() {
        FragmentActivity activity;
        Intent intent;
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("isActivated") || (activity = getActivity()) == null || (intent = activity.getIntent()) == null) {
            return;
        }
        intent.putExtra("isActivated", arguments.getBoolean("isActivated", false));
    }

    private final void ncaY0ovd() {
        View viewFindViewById;
        Window window;
        Drawable[] compoundDrawables;
        List listFilterNotNull;
        View viewFindViewById2;
        kizXFy();
        eKMa02P();
        try {
            Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
            int iELbhX59K = xbU7b.eLbhX59K(getMView(), Mp.RFQ3AA8.surface4);
            int iELbhX59K2 = xbU7b.eLbhX59K(getMView(), Mp.RFQ3AA8.textNeutralStrong);
            int iELbhX59K3 = xbU7b.eLbhX59K(getMView(), Mp.RFQ3AA8.textNeutralMedium);
            int iELbhX59K4 = xbU7b.eLbhX59K(getMView(), Mp.RFQ3AA8.borderNeutralWeak);
            getMView().setBackgroundColor(iELbhX59K);
            FragmentActivity activity = getActivity();
            if (activity != null && (viewFindViewById2 = activity.findViewById(Mp.W7Cnq5.container)) != null) {
                viewFindViewById2.setBackgroundColor(iELbhX59K);
            }
            NestedScrollView nestedScrollView = (NestedScrollView) getMView().findViewById(Mp.W7Cnq5.scrollView);
            View childAt = nestedScrollView != null ? nestedScrollView.getChildAt(0) : null;
            if (childAt == null) {
                childAt = null;
            }
            if (childAt != null) {
                childAt.setBackgroundColor(iELbhX59K);
            }
            View viewFindViewById3 = getMView().findViewById(Mp.W7Cnq5.bottomLayout);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setBackgroundColor(iELbhX59K);
            }
            View viewFindViewById4 = getMView().findViewById(Mp.W7Cnq5.containerActiveOfferDetailHeader);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setBackgroundColor(iELbhX59K);
            }
            View viewFindViewById5 = getMView().findViewById(Mp.W7Cnq5.cl_payment_details);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setBackgroundColor(iELbhX59K);
            }
            TextView textView = (TextView) getMView().findViewById(Mp.W7Cnq5.cashbackText);
            if (textView != null) {
                textView.setTextColor(iELbhX59K3);
            }
            TextView textView2 = (TextView) getMView().findViewById(Mp.W7Cnq5.winningTextView);
            if (textView2 != null) {
                textView2.setTextColor(iELbhX59K2);
            }
            View mView = getMView();
            int i10 = Mp.W7Cnq5.validity;
            TextView textView3 = (TextView) mView.findViewById(i10);
            if (textView3 != null) {
                textView3.setTextColor(iELbhX59K2);
            }
            TextView textView4 = (TextView) getMView().findViewById(i10);
            if (textView4 != null && (compoundDrawables = textView4.getCompoundDrawables()) != null && (listFilterNotNull = ArraysKt.filterNotNull(compoundDrawables)) != null) {
                Iterator it2 = listFilterNotNull.iterator();
                while (it2.hasNext()) {
                    ((Drawable) it2.next()).mutate().setColorFilter(iELbhX59K2, PorterDuff.Mode.SRC_IN);
                }
            }
            TextView textView5 = (TextView) getMView().findViewById(Mp.W7Cnq5.tv_tnc_label);
            if (textView5 != null) {
                textView5.setTextColor(iELbhX59K3);
            }
            TextView textView6 = (TextView) getMView().findViewById(Mp.W7Cnq5.tv_tnc_text);
            if (textView6 != null) {
                textView6.setTextColor(iELbhX59K2);
            }
            TextView textView7 = (TextView) getMView().findViewById(Mp.W7Cnq5.tv_how_to_redeem);
            if (textView7 != null) {
                textView7.setTextColor(iELbhX59K2);
            }
            TextView textView8 = (TextView) getMView().findViewById(Mp.W7Cnq5.tv_how_to_redeem_text);
            if (textView8 != null) {
                textView8.setTextColor(iELbhX59K3);
            }
            TextView textView9 = (TextView) getMView().findViewById(Mp.W7Cnq5.tv_agree_term_condition);
            if (textView9 != null) {
                textView9.setTextColor(iELbhX59K3);
            }
            ImageView imageView = (ImageView) getMView().findViewById(Mp.W7Cnq5.back_arrow);
            if (imageView != null) {
                imageView.clearColorFilter();
                imageView.setImageResource(Mp.XbU7b.ic_back_arrow_cashback_dark);
            }
            Iterator it3 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(Mp.W7Cnq5.seperator1), Integer.valueOf(Mp.W7Cnq5.seperator2), Integer.valueOf(Mp.W7Cnq5.seperator3), Integer.valueOf(Mp.W7Cnq5.seperator4), Integer.valueOf(Mp.W7Cnq5.seperator5)}).iterator();
            while (it3.hasNext()) {
                View viewFindViewById6 = getMView().findViewById(((Number) it3.next()).intValue());
                if (viewFindViewById6 != null) {
                    viewFindViewById6.setBackgroundColor(iELbhX59K4);
                }
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (window = activity2.getWindow()) != null) {
                window.setStatusBarColor(iELbhX59K);
            }
            FragmentActivity activity3 = getActivity();
            AJRCashBackBaseActivity aJRCashBackBaseActivity = activity3 instanceof AJRCashBackBaseActivity ? (AJRCashBackBaseActivity) activity3 : null;
            if (aJRCashBackBaseActivity == null || (viewFindViewById = aJRCashBackBaseActivity.findViewById(aJRCashBackBaseActivity.getStatusBarId())) == null) {
                return;
            }
            viewFindViewById.setBackgroundColor(iELbhX59K);
        } catch (Exception unused) {
        }
    }

    public static final void sxFvHXY(AliKj1I aliKj1I, NetworkCustomError networkCustomError) {
        FragmentActivity activity = aliKj1I.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.v2.features.offerdetail.ui.CashbackCompaignGameDetail");
        ((CashbackCompaignGameDetail) activity).showLoader(false);
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Intrinsics.checkNotNull(networkCustomError);
        FragmentActivity activity2 = aliKj1I.getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        CommonMethods.Companion.e13FQ6(companion, networkCustomError, (AppCompatActivity) activity2, Boolean.FALSE, null, 8, null);
    }

    private final void ujRx4Hw0(Context context, String eventCategory, String eventAction, ArrayList eventLabels, String screenName, String verticalId) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new XbU7b(context, eventCategory, eventAction, eventLabels, screenName, verticalId, null), 2, null);
    }

    public static final Unit verQq(AliKj1I aliKj1I, GameOfferDetailModel gameOfferDetailModel) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(gameOfferDetailModel.mCampaignId);
        if (gameOfferDetailModel.showTimeLine) {
            arrayList.add("journey_offer");
        }
        Context contextRequireContext = aliKj1I.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        aliKj1I.ujRx4Hw0(contextRequireContext, "cashback_offers", "screenview", arrayList, "/offer-details", "cashback");
        return Unit.INSTANCE;
    }

    public static final void wfoNLtWI(ShimmerFrameLayout shimmerFrameLayout, AliKj1I aliKj1I, String str) {
        shimmerFrameLayout.mTWLV();
        shimmerFrameLayout.setVisibility(8);
        if (str == null || StringsKt.isBlank(str) || str.length() <= 0) {
            return;
        }
        TextView textView = (TextView) aliKj1I.getMView().findViewById(Mp.W7Cnq5.tv_tnc_text);
        Spanned spannedFromHtml = Html.fromHtml(str, 63);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        textView.setText(StringsKt.trim(spannedFromHtml));
        aliKj1I.ncaY0ovd();
    }

    public static final Unit xdu68(AliKj1I aliKj1I) {
        FragmentActivity activity = aliKj1I.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        return Unit.INSTANCE;
    }

    public static final void y2LsG(AliKj1I aliKj1I, GameOfferDetailModel gameOfferDetailModel) {
        if (gameOfferDetailModel != null) {
            aliKj1I.dtqdTx(gameOfferDetailModel);
        }
    }

    public static final void zECWbFJ(AliKj1I aliKj1I, String it2) {
        FragmentActivity activity;
        Intent intent;
        Intrinsics.checkNotNullParameter(it2, "it");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aliKj1I.getMView().findViewById(Mp.W7Cnq5.activateLoader);
        TextView textView = (TextView) aliKj1I.getMView().findViewById(Mp.W7Cnq5.ctaBtn);
        Zp.RFQ3AA8.GU39Hcg.MY3jR mY3jR = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a;
        if (Intrinsics.areEqual(it2, mY3jR.eszJ2B0a())) {
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
            if (textView != null) {
                textView.setVisibility(4);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(it2, mY3jR.oZ7qYn())) {
            if (Intrinsics.areEqual(it2, mY3jR.rjljd6i())) {
                net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
                if (textView != null) {
                    textView.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        net.one97.paytm.vipcashback.utils.LksRT6.eszJ2B0a.eLbhX59K(true);
        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
        if (textView != null && (activity = aliKj1I.getActivity()) != null && (intent = activity.getIntent()) != null) {
            intent.putExtra("isActivated", true);
        }
        new net.one97.paytm.vipcashback.helper.H8UuVVi().rtsRj(null, CommonUtility.eszJ2B0a.rrOpSI(), null, aliKj1I.getContext());
    }

    public static final void zHXKq7(GameOfferDetailModel gameOfferDetailModel, GameOfferDetailModel gameOfferDetailModel2, AliKj1I aliKj1I, View view) {
        ArrayList arrayList;
        String str = gameOfferDetailModel.mCampaignId;
        if (str == null || str.length() == 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.add(gameOfferDetailModel.mCampaignId);
            if (gameOfferDetailModel2.showTimeLine) {
                arrayList.add("journey_offer");
            }
        }
        Context contextRequireContext = aliKj1I.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        aliKj1I.ujRx4Hw0(contextRequireContext, "cashback_offers", "activate_offers_clicked", arrayList, "/offer-details", "cashback");
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a((LottieAnimationView) aliKj1I.getMView().findViewById(Mp.W7Cnq5.activateLoader));
        GameCampainViewModel gameCampainViewModel = aliKj1I.mViewModel;
        if (gameCampainViewModel != null) {
            gameCampainViewModel.wsnPLH(true);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void awwDYus() {
        p752yp.JQAVH jqavh;
        AfGFIA gameOfferDetail;
        AfGFIA activateOfferDetailModel;
        androidx.lifecycle.ZKBAd zKBAdPYrsb;
        androidx.lifecycle.ZKBAd zKBAdP5ixf7A;
        Bp.MY3jR.C0013MY3jR c0013MY3jREszJ2B0a = Bp.MY3jR.eszJ2B0a();
        if (getActivity() != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            jqavh = new p752yp.JQAVH(contextRequireContext);
        } else {
            jqavh = null;
        }
        Bp.MY3jR.C0013MY3jR c0013MY3jRAXYSYCVY = c0013MY3jREszJ2B0a.aXYSYCVY(jqavh);
        FragmentActivity activity = getActivity();
        Bp.RFQ3AA8 rfq3aa8EszJ2B0a = c0013MY3jRAXYSYCVY.eLbhX59K(activity != null ? new Cp.MY3jR(activity) : null).eszJ2B0a();
        GameCampainViewModel gameCampainViewModelDUI84 = rfq3aa8EszJ2B0a.dUI84();
        this.mViewModel = gameCampainViewModelDUI84;
        Intrinsics.checkNotNull(gameCampainViewModelDUI84);
        rfq3aa8EszJ2B0a.osx7Pl0E(gameCampainViewModelDUI84);
        Bundle arguments = getArguments();
        if ((arguments != null ? arguments.getString(p497q7.SFMiYa.CASHBACK_CAMPAIGN_ID) : null) != null) {
            GameCampainViewModel gameCampainViewModel = this.mViewModel;
            if (gameCampainViewModel != null) {
                Bundle arguments2 = getArguments();
                String string = arguments2 != null ? arguments2.getString(p497q7.SFMiYa.CASHBACK_CAMPAIGN_ID) : null;
                Intrinsics.checkNotNull(string);
                gameCampainViewModel.n40GqHTQ(string);
            }
            oTNo2();
        } else {
            Bundle arguments3 = getArguments();
            if ((arguments3 != null ? arguments3.getString(p497q7.SFMiYa.CASHBACK_OFFER_ID) : null) != null) {
                GameCampainViewModel gameCampainViewModel2 = this.mViewModel;
                if (gameCampainViewModel2 != null) {
                    Bundle arguments4 = getArguments();
                    String string2 = arguments4 != null ? arguments4.getString(p497q7.SFMiYa.CASHBACK_OFFER_ID) : null;
                    Intrinsics.checkNotNull(string2);
                    gameCampainViewModel2.vY04b(string2);
                }
                oTNo2();
            } else {
                Bundle arguments5 = getArguments();
                if ((arguments5 != null ? arguments5.getSerializable("campaign") : null) != null) {
                    Bundle arguments6 = getArguments();
                    Serializable serializable = arguments6 != null ? arguments6.getSerializable("campaign") : null;
                    Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.cashback.posttxn.Campaign");
                    p411nc.MY3jR mY3jR = (p411nc.MY3jR) serializable;
                    k5jtefQd(mY3jR);
                    GameCampainViewModel gameCampainViewModel3 = this.mViewModel;
                    if (gameCampainViewModel3 != null) {
                        gameCampainViewModel3.lLajV96G(mY3jR);
                    }
                } else {
                    Bundle arguments7 = getArguments();
                    if ((arguments7 != null ? arguments7.getSerializable("supercashGame") : null) != null) {
                        Bundle arguments8 = getArguments();
                        Serializable serializable2 = arguments8 != null ? arguments8.getSerializable("supercashGame") : null;
                        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type net.one97.paytm.cashback.posttxn.VIPCashBackOfferV4");
                        p411nc.Jg4Z0Io9 jg4Z0Io9 = (p411nc.Jg4Z0Io9) serializable2;
                        rVUZ0kT(jg4Z0Io9);
                        GameCampainViewModel gameCampainViewModel4 = this.mViewModel;
                        if (gameCampainViewModel4 != null) {
                            gameCampainViewModel4.lAA5v0F(jg4Z0Io9);
                        }
                    }
                }
            }
        }
        GameCampainViewModel gameCampainViewModel5 = this.mViewModel;
        if (gameCampainViewModel5 != null && (zKBAdP5ixf7A = gameCampainViewModel5.p5ixf7A()) != null) {
            zKBAdP5ixf7A.observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.O5Z56VT6
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AliKj1I.sxFvHXY(this.njNibPNp, (NetworkCustomError) obj);
                }
            });
        }
        GameCampainViewModel gameCampainViewModel6 = this.mViewModel;
        if (gameCampainViewModel6 != null && (zKBAdPYrsb = gameCampainViewModel6.pYrsb()) != null) {
            zKBAdPYrsb.observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.AXWzg4r
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AliKj1I.eYV4OT(this.njNibPNp, (CJRCommonNetworkCall) obj);
                }
            });
        }
        GameCampainViewModel gameCampainViewModel7 = this.mViewModel;
        if (gameCampainViewModel7 != null && (activateOfferDetailModel = gameCampainViewModel7.getActivateOfferDetailModel()) != null) {
            activateOfferDetailModel.observe(getViewLifecycleOwner(), this.acceptOfferObserver);
        }
        ((ImageView) getMView().findViewById(Mp.W7Cnq5.back_arrow)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.offerdetail.ui.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AliKj1I.cHqesYC(this.njNibPNp, view);
            }
        });
        GameCampainViewModel gameCampainViewModel8 = this.mViewModel;
        if (gameCampainViewModel8 == null || (gameOfferDetail = gameCampainViewModel8.getGameOfferDetail()) == null) {
            return;
        }
        gameOfferDetail.observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.Jg4Z0Io9
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AliKj1I.y2LsG(this.njNibPNp, (GameOfferDetailModel) obj);
            }
        });
    }

    public final void dtqdTx(final GameOfferDetailModel data) {
        AfGFIA tncData;
        Resources resources;
        List listLRish;
        GameCampainViewModel gameCampainViewModel;
        Drawable background;
        Intrinsics.checkNotNullParameter(data, "data");
        TextView textView = (TextView) getMView().findViewById(Mp.W7Cnq5.voucherCodeLabel);
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) getMView().findViewById(Mp.W7Cnq5.voucherCodeText);
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = (TextView) getMView().findViewById(Mp.W7Cnq5.voucherCopyCode);
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView4 = (TextView) getMView().findViewById(Mp.W7Cnq5.pinCodeLabel);
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        TextView textView5 = (TextView) getMView().findViewById(Mp.W7Cnq5.pinCodeText);
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        TextView textView6 = (TextView) getMView().findViewById(Mp.W7Cnq5.pinCopyCode);
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        View viewFindViewById = getMView().findViewById(Mp.W7Cnq5.seperator3);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        TextView textView7 = (TextView) getMView().findViewById(Mp.W7Cnq5.tv_how_to_redeem);
        if (textView7 != null) {
            textView7.setVisibility(8);
        }
        TextView textView8 = (TextView) getMView().findViewById(Mp.W7Cnq5.tv_how_to_redeem_text);
        if (textView8 != null) {
            textView8.setVisibility(8);
        }
        View viewFindViewById2 = getMView().findViewById(Mp.W7Cnq5.seperator5);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        ((NestedScrollView) getMView().findViewById(Mp.W7Cnq5.scrollView)).setVisibility(0);
        View mView = getMView();
        int i10 = Mp.W7Cnq5.bottomLayout;
        ((ConstraintLayout) mView.findViewById(i10)).setVisibility(0);
        ((ImageView) getMView().findViewById(Mp.W7Cnq5.back_arrow)).setVisibility(0);
        TextView textView9 = (TextView) getMView().findViewById(Mp.W7Cnq5.validity);
        if (getActivity() instanceof CashbackCompaignGameDetail) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.v2.features.offerdetail.ui.CashbackCompaignGameDetail");
            ((CashbackCompaignGameDetail) activity).showLoader(false);
        }
        String str = data.validityText;
        if (str != null && str != null && str.length() > 0) {
            if (data.isExpiredGame) {
                int i11 = Mp.HicDZW.cb_expired_on;
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                String validityText = data.validityText;
                Intrinsics.checkNotNullExpressionValue(validityText, "validityText");
                textView9.setText(getString(i11, companion.eTQUrp("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", "dd MMM yyyy", validityText)));
            } else {
                int i12 = Mp.HicDZW.cashback_valid_upto;
                CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                String validityText2 = data.validityText;
                Intrinsics.checkNotNullExpressionValue(validityText2, "validityText");
                textView9.setText(getString(i12, companion2.eTQUrp("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", "dd MMM yyyy", validityText2)));
            }
        }
        ImageView imageView = (ImageView) getMView().findViewById(Mp.W7Cnq5.cardImage);
        String string = null;
        Drawable drawableMutate = (imageView == null || (background = imageView.getBackground()) == null) ? null : background.mutate();
        Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
        ((ColorDrawable) drawableMutate).setColor(Color.parseColor("#00AAFF"));
        Context context = getContext();
        if (context != null) {
            String str2 = data.backgroundImageUrl;
            if (str2 != null && str2.length() != 0) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), data.backgroundImageUrl, null, 2, null).aB0u11(Integer.valueOf(Mp.LNd998w.color_00aaff)), imageView, null, 2, null);
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), data.thumbnail, null, 2, null).aB0u11(Integer.valueOf(Mp.XbU7b.cashback_bg_place_holder)), (ImageView) getMView().findViewById(Mp.W7Cnq5.cardOfferImage), null, 2, null);
        }
        String str3 = data.cashbackText;
        if (str3 != null && str3.length() > 0) {
            TextView textView10 = (TextView) getMView().findViewById(Mp.W7Cnq5.winningTextView);
            textView10.setVisibility(0);
            textView10.setText(data.cashbackText);
        }
        String str4 = data.cashbackDescription;
        if (str4 != null && str4.length() > 0) {
            TextView textView11 = (TextView) getMView().findViewById(Mp.W7Cnq5.cashbackText);
            textView11.setVisibility(0);
            textView11.setText(data.cashbackDescription);
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) getMView().findViewById(Mp.W7Cnq5.cl_payment_details);
        RecyclerView recyclerView = (RecyclerView) getMView().findViewById(Mp.W7Cnq5.rv_payment_journey);
        if (data.showTimeLine) {
            iQdQxA(data.completedTimelineCount, data.transactionsInfos.size());
            constraintLayout.setVisibility(0);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            Context context2 = getContext();
            if (context2 == null || (gameCampainViewModel = this.mViewModel) == null) {
                listLRish = null;
            } else {
                String string2 = context2.getString(Mp.HicDZW.cashback_timeline_payment_text);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = context2.getString(Mp.HicDZW.cashback_timeline_to_text);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = context2.getString(Mp.HicDZW.cashback_timeline_done_text);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                listLRish = gameCampainViewModel.lRish(data, string2, string3, string4);
            }
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            recyclerView.setAdapter(new ZKBAd(data, listLRish, contextRequireContext));
        } else {
            constraintLayout.setVisibility(8);
        }
        if (data.showCTA) {
            View mView2 = getMView();
            int i13 = Mp.W7Cnq5.payButton;
            Button button = (Button) mView2.findViewById(i13);
            ii763sXT();
            if (!data.autoActivate) {
                Button button2 = (Button) getMView().findViewById(i13);
                button2.setVisibility(0);
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (resources = activity2.getResources()) != null) {
                    string = resources.getString(Mp.HicDZW.activate_offer);
                }
                button2.setText(string);
                button2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.offerdetail.ui.LksRT6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AliKj1I.zHXKq7(data, data, this, view);
                    }
                });
            } else if (data.ctaLink != null) {
                button.setVisibility(0);
                String str5 = data.ctaText;
                if (str5 == null || str5.length() <= 0) {
                    button.setVisibility(8);
                    ((ConstraintLayout) getMView().findViewById(i10)).setVisibility(8);
                } else {
                    button.setText(data.ctaText);
                }
                button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.offerdetail.ui.H8UuVVi
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AliKj1I.aDAs2Wj(data, data, this, view);
                    }
                });
            }
        } else {
            ((ConstraintLayout) getMView().findViewById(i10)).setVisibility(8);
        }
        String tnc = data.tnc;
        Intrinsics.checkNotNullExpressionValue(tnc, "tnc");
        if (tnc.length() > 0) {
            GameCampainViewModel gameCampainViewModel2 = this.mViewModel;
            if (gameCampainViewModel2 != null) {
                String tnc2 = data.tnc;
                Intrinsics.checkNotNullExpressionValue(tnc2, "tnc");
                gameCampainViewModel2.t6NhO2(tnc2);
            }
            final ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) getMView().findViewById(Mp.W7Cnq5.shimmer_layout);
            shimmerFrameLayout.setVisibility(0);
            shimmerFrameLayout.yxejkub();
            GameCampainViewModel gameCampainViewModel3 = this.mViewModel;
            if (gameCampainViewModel3 != null && (tncData = gameCampainViewModel3.getTncData()) != null) {
                tncData.observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.RkdvoZ
                    @Override // androidx.lifecycle.RNKsLmd
                    public final void onChanged(Object obj) {
                        AliKj1I.wfoNLtWI(shimmerFrameLayout, this, (String) obj);
                    }
                });
            }
        }
        ncaY0ovd();
    }

    public final View getMView() {
        View view = this.mView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    public final void iQdQxA(int completedTimelineCount, int size) {
        TextView textView;
        CharSequence text;
        ConstraintLayout constraintLayout = (ConstraintLayout) getMView().findViewById(Mp.W7Cnq5.activeOfferDetailTopSnackBar);
        if (completedTimelineCount >= 1 && size > 1 && size - completedTimelineCount > 0) {
            constraintLayout.setVisibility(0);
            l67YuttP(Mp.LNd998w.color_21C179);
            Context context = getContext();
            if (context != null) {
                p587t7.MY3jR.eszJ2B0a.aXYSYCVY("confetti.png", context, Integer.valueOf(Mp.XbU7b.cashback_placeholder), new RFQ3AA8(context, size, completedTimelineCount));
            }
        }
        View mView = getMView();
        if (mView != null && (textView = (TextView) mView.findViewById(Mp.W7Cnq5.activeOfferTopBarText)) != null && (text = textView.getText()) != null) {
            constraintLayout.announceForAccessibility(text);
        }
        new LNd998w(constraintLayout, this).start();
    }

    public final void k5jtefQd(p411nc.MY3jR newItem) {
        String string;
        ArrayList arrayList = new ArrayList();
        if (newItem == null || (string = Integer.valueOf(newItem.getId()).toString()) == null) {
            string = "";
        }
        arrayList.add(string);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ujRx4Hw0(contextRequireContext, "cashback_offers", "screenview", arrayList, "/offer-details", "cashback");
    }

    public final void oTNo2() {
        AfGFIA gameOfferDetail;
        GameCampainViewModel gameCampainViewModel = this.mViewModel;
        if (gameCampainViewModel == null || (gameOfferDetail = gameCampainViewModel.getGameOfferDetail()) == null) {
            return;
        }
        gameOfferDetail.observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: net.one97.paytm.v2.features.offerdetail.ui.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AliKj1I.verQq(this.njNibPNp, (GameOfferDetailModel) obj);
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setMView(inflater.inflate(Mp.GU39Hcg.fragment_active_offer_details, container, false));
        if (getActivity() instanceof CashbackCompaignGameDetail) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.v2.features.offerdetail.ui.CashbackCompaignGameDetail");
            ((CashbackCompaignGameDetail) activity).showLoader(true);
        }
        nZA6mbkU();
        awwDYus();
        ncaY0ovd();
        return getMView();
    }

    public final void rVUZ0kT(p411nc.Jg4Z0Io9 activeItem) {
        String string;
        p411nc.NUIvmoc info;
        p411nc.MY3jR campaign;
        ArrayList arrayList = new ArrayList();
        if (activeItem == null || (info = activeItem.getInfo()) == null || (campaign = info.getCampaign()) == null || (string = Integer.valueOf(campaign.getId()).toString()) == null) {
            string = "";
        }
        arrayList.add(string);
        arrayList.add("journey_offer");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ujRx4Hw0(contextRequireContext, "cashback_offers", "screenview", arrayList, "/offer-details", "cashback");
    }

    public final void setMView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mView = view;
    }

    public final SpannableStringBuilder yhZm6(String text, Drawable drawable) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        String str = text + " ";
        drawable.setBounds(0, 0, 35, 35);
        ImageSpan imageSpan = new ImageSpan(drawable, 1);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(imageSpan, str.length() - 1, str.length(), 33);
        return spannableStringBuilder;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends CountDownTimer {
        public final /* synthetic */ AliKj1I aXYSYCVY;
        public final /* synthetic */ ConstraintLayout eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ConstraintLayout constraintLayout, AliKj1I aliKj1I) {
            super(SprintConfig.DEFAULT_CACHE_TIMEOUT, 1000L);
            this.eszJ2B0a = constraintLayout;
            this.aXYSYCVY = aliKj1I;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.eszJ2B0a.setVisibility(8);
            this.aXYSYCVY.l67YuttP(Mp.LNd998w.app_theme_color);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
        }
    }
}
