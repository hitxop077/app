package p632um;

import Mp.GU39Hcg;
import Mp.HicDZW;
import Mp.LNd998w;
import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.referral.fragment.ContactReferralLandingFragment;
import net.one97.paytm.referral.fragments.SpeedyLinearLayoutManager;
import net.one97.paytm.referral.model.W7Cnq5;
import net.one97.paytm.referral.viewmodel.ContactReferralViewModel;
import net.one97.paytm.vipcashback.helper.N1vNRFSd;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.utils.SFConstants;
import p571sm.JQAVH;
import p682wc.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Lx1jI extends Fragment implements View.OnClickListener, net.one97.paytm.referral.utility.AAnYcst {
    public RecyclerView bBHqyf;
    public ConstraintLayout cOkM2;
    public AppCompatTextView ca3iT;
    public AppCompatButton dNE3s;
    public W7Cnq5 fdmP9GD;
    public ContactReferralViewModel gmzPK;
    public CardView i2VlO;
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR njNibPNp;
    public AppCompatTextView pz7TsV;
    public final Fragment vo5p9AUA;
    public AppCompatImageView vskcqLTQ;
    public SpeedyLinearLayoutManager xINpNt2d;
    public FrameLayout xnFvJEz;
    public View zYD7SXW6;
    public AppCompatTextView zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Animator.AnimatorListener {
        public final /* synthetic */ LottieAnimationView eszJ2B0a;

        public MY3jR(LottieAnimationView lottieAnimationView) {
            this.eszJ2B0a = lottieAnimationView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            this.eszJ2B0a.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }
    }

    public Lx1jI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.njNibPNp = new net.one97.paytm.referral.utility.MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));
        this.vo5p9AUA = fragment;
    }

    public static final void awwDYus(Lx1jI lx1jI) {
        lx1jI.zECWbFJ();
    }

    public static final void eYV4OT(Lx1jI lx1jI) {
        lx1jI.kizXFy();
        lx1jI.ncaY0ovd();
    }

    private final void initUI() {
        this.vskcqLTQ = (AppCompatImageView) getMView().findViewById(Mp.W7Cnq5.closeSuggestion);
        this.pz7TsV = (AppCompatTextView) getMView().findViewById(Mp.W7Cnq5.suggestAnotherFriendText);
        this.dNE3s = (AppCompatButton) getMView().findViewById(Mp.W7Cnq5.suggstionInviteButton);
        this.i2VlO = (CardView) getMView().findViewById(Mp.W7Cnq5.cardShuffleList);
        this.zigsCJW = (AppCompatTextView) getMView().findViewById(Mp.W7Cnq5.friendSuggestionName);
        this.ca3iT = (AppCompatTextView) getMView().findViewById(Mp.W7Cnq5.friendSuggestionNumber);
        this.bBHqyf = (RecyclerView) getMView().findViewById(Mp.W7Cnq5.shuffleList);
        this.xnFvJEz = (FrameLayout) getMView().findViewById(Mp.W7Cnq5.friendSuggestionDisableView);
        this.cOkM2 = (ConstraintLayout) getMView().findViewById(Mp.W7Cnq5.suggestionDialog);
        AppCompatImageView appCompatImageView = this.vskcqLTQ;
        ConstraintLayout constraintLayout = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeSuggestion");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(this);
        AppCompatTextView appCompatTextView = this.pz7TsV;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestAnotherFriendText");
            appCompatTextView = null;
        }
        appCompatTextView.setOnClickListener(this);
        AppCompatButton appCompatButton = this.dNE3s;
        if (appCompatButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggstionInviteButton");
            appCompatButton = null;
        }
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        appCompatButton.setBackground(CommonMethods.Companion.dhljW(companion, contextRequireContext, LNd998w.color_00B8F5, 0, 20.0f, 20.0f, 20.0f, 20.0f, -1, -1, 4, null));
        AppCompatButton appCompatButton2 = this.dNE3s;
        if (appCompatButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggstionInviteButton");
            appCompatButton2 = null;
        }
        appCompatButton2.setOnClickListener(this);
        CardView cardView = this.i2VlO;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardShuffleList");
            cardView = null;
        }
        cardView.setOnClickListener(this);
        ConstraintLayout constraintLayout2 = this.cOkM2;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestionDialog");
        } else {
            constraintLayout = constraintLayout2;
        }
        constraintLayout.setOnClickListener(this);
        eKMa02P();
    }

    public static final boolean nZA6mbkU(View view, MotionEvent motionEvent) {
        return true;
    }

    public static final void sxFvHXY(Lx1jI lx1jI) {
        lx1jI.cHqesYC();
    }

    public final void cHqesYC() {
        if (getActivity() != null) {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, rfq3aa8.aXYSYCVY(contextRequireContext, -68.0f));
            translateAnimation.setDuration(1000L);
            translateAnimation.setFillAfter(true);
            CardView cardView = this.i2VlO;
            if (cardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardShuffleList");
                cardView = null;
            }
            cardView.startAnimation(translateAnimation);
            ((AppCompatTextView) getMView().findViewById(Mp.W7Cnq5.shuffleText)).animate().alpha(0.0f).setDuration(500L);
        }
    }

    public final SpeedyLinearLayoutManager dxmdhl6() {
        SpeedyLinearLayoutManager speedyLinearLayoutManager = this.xINpNt2d;
        if (speedyLinearLayoutManager != null) {
            return speedyLinearLayoutManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
        return null;
    }

    public final void eKMa02P() {
        ArrayList arrayListNuVNgEgU = wPmIc().nuVNgEgU();
        if (arrayListNuVNgEgU.isEmpty()) {
            mEx3H();
            return;
        }
        yhZm6((W7Cnq5) CollectionsKt.last((List) arrayListNuVNgEgU));
        AppCompatTextView appCompatTextView = this.zigsCJW;
        RecyclerView recyclerView = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendSuggestionName");
            appCompatTextView = null;
        }
        appCompatTextView.setText(oXxpXY().rJCQt16());
        AppCompatTextView appCompatTextView2 = this.ca3iT;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendSuggestionNumber");
            appCompatTextView2 = null;
        }
        appCompatTextView2.setText(oXxpXY().jAM6dcNA());
        zQo6G(new SpeedyLinearLayoutManager(getContext(), 1, true));
        RecyclerView recyclerView2 = this.bBHqyf;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shuffleList");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(dxmdhl6());
        RecyclerView recyclerView3 = this.bBHqyf;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shuffleList");
            recyclerView3 = null;
        }
        recyclerView3.setOnTouchListener(new AAnYcst());
        FrameLayout frameLayout = this.xnFvJEz;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendSuggestionDisableView");
            frameLayout = null;
        }
        frameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: um.W7Cnq5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return Lx1jI.nZA6mbkU(view, motionEvent);
            }
        });
        RecyclerView recyclerView4 = this.bBHqyf;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shuffleList");
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView.setAdapter(new JQAVH(arrayListNuVNgEgU));
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: um.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.awwDYus(this.njNibPNp);
            }
        }, 500L);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: um.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.sxFvHXY(this.njNibPNp);
            }
        }, SFConstants.SF_INFO_BAR_SWITCHING_DELAY);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: um.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.eYV4OT(this.njNibPNp);
            }
        }, 2000L);
    }

    public final View getMView() {
        View view = this.zYD7SXW6;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    public final void kizXFy() {
        if (getActivity() != null) {
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            ((ConstraintLayout) getMView().findViewById(Mp.W7Cnq5.friendDetailMainLayout)).animate().alpha(1.0f).translationYBy(TypedValue.applyDimension(1, -68.0f, resources.getDisplayMetrics()));
        }
    }

    public final void lF33E(String str) {
        if (getActivity() != null) {
            Context applicationContext = requireContext().getApplicationContext();
            String str2 = str == null ? "" : str;
            String strKwniG = wPmIc().kwniG();
            String strValueOf = String.valueOf(wPmIc().eGN7m5());
            Fragment fragment = this.vo5p9AUA;
            String strTfU2Um2C = fragment instanceof ContactReferralLandingFragment ? ((ContactReferralLandingFragment) fragment).tfU2Um2C() : "";
            Fragment fragment2 = this.vo5p9AUA;
            mnnFu(applicationContext, "friend suggestion", str2, CollectionsKt.arrayListOf(strKwniG, strValueOf, strTfU2Um2C, fragment2 instanceof ContactReferralLandingFragment ? ((ContactReferralLandingFragment) fragment2).cAStK() : "", "new_flow"), "/referral_landing_r2", "referral");
        }
    }

    public final void mEx3H() {
        lF33E("suggestion_cancel_clicked");
        Fragment fragment = this.vo5p9AUA;
        if (fragment instanceof ContactReferralLandingFragment) {
            ((ContactReferralLandingFragment) fragment).onBackPressed();
        }
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        this.njNibPNp.mnnFu(context, str, str2, arrayList, str3, str4);
    }

    public final void ncaY0ovd() {
        if (getActivity() != null) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) getMView().findViewById(Mp.W7Cnq5.suggestionKonfetti);
            Intrinsics.checkNotNull(lottieAnimationView, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("referral_confetti.json");
            lottieAnimationView.addAnimatorListener(new MY3jR(lottieAnimationView));
            lottieAnimationView.setMinFrame(30);
            lottieAnimationView.playAnimation();
        }
    }

    public final void oBgel() {
        Context applicationContext;
        String string;
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        AppCompatButton appCompatButton = this.dNE3s;
        if (appCompatButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggstionInviteButton");
            appCompatButton = null;
        }
        companion.jdF33N(appCompatButton);
        ContactReferralViewModel contactReferralViewModelWPmIc = wPmIc();
        String strJAM6dcNA = oXxpXY().jAM6dcNA();
        Intrinsics.checkNotNullExpressionValue(strJAM6dcNA, "getNumber(...)");
        String strF65E22u = contactReferralViewModelWPmIc.f65E22u(strJAM6dcNA);
        Context context = getContext();
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            HashMap map = new HashMap();
            map.put("campaign", wPmIc().kwniG());
            map.put("afVerifier", "referral");
            N1vNRFSd.eLbhX59K().sendReferralAppFlyerEvent(applicationContext, "referral_share", map);
            if (getActivity() != null) {
                net.one97.paytm.referral.utility.Lx1jI lx1jI = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
                ContactReferralViewModel contactReferralViewModelWPmIc2 = wPmIc();
                Fragment fragment = this.vo5p9AUA;
                boolean zXpah1X = fragment instanceof ContactReferralLandingFragment ? ((ContactReferralLandingFragment) fragment).xpah1X() : false;
                Context context2 = getContext();
                if (context2 == null || (string = context2.getString(HicDZW.referral_share_prefix)) == null) {
                    string = "";
                }
                lx1jI.dUI84(contactReferralViewModelWPmIc2.l7N8t(zXpah1X, string), wPmIc().jG8vLKI(), strF65E22u, applicationContext);
            }
        }
        lF33E("suggestion_invite_clicked");
    }

    public final W7Cnq5 oXxpXY() {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedContact");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        tGEOvI2((ContactReferralViewModel) net.one97.paytm.referral.utility.RFQ3AA8.eLbhX59K((AppCompatActivity) activity, ContactReferralViewModel.class));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AppCompatButton appCompatButton = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = ((ConstraintLayout) getMView().findViewById(Mp.W7Cnq5.topLayoutSuggestion)).getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            return;
        }
        int id3 = ((CardView) getMView().findViewById(Mp.W7Cnq5.cardSuggestionDialog)).getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            return;
        }
        CardView cardView = this.i2VlO;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardShuffleList");
            cardView = null;
        }
        int id4 = cardView.getId();
        if (numValueOf != null && numValueOf.intValue() == id4) {
            return;
        }
        ConstraintLayout constraintLayout = this.cOkM2;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestionDialog");
            constraintLayout = null;
        }
        int id5 = constraintLayout.getId();
        if (numValueOf != null && numValueOf.intValue() == id5) {
            return;
        }
        AppCompatImageView appCompatImageView = this.vskcqLTQ;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeSuggestion");
            appCompatImageView = null;
        }
        int id6 = appCompatImageView.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            mEx3H();
            return;
        }
        AppCompatTextView appCompatTextView = this.pz7TsV;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestAnotherFriendText");
            appCompatTextView = null;
        }
        int id7 = appCompatTextView.getId();
        if (numValueOf != null && numValueOf.intValue() == id7) {
            xdu68();
            return;
        }
        AppCompatButton appCompatButton2 = this.dNE3s;
        if (appCompatButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggstionInviteButton");
        } else {
            appCompatButton = appCompatButton2;
        }
        int id8 = appCompatButton.getId();
        if (numValueOf != null && numValueOf.intValue() == id8) {
            oBgel();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setMView(inflater.inflate(GU39Hcg.fragment_referral_friend_suggestion, viewGroup, false));
        return getMView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initUI();
    }

    public final void setMView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.zYD7SXW6 = view;
    }

    public final void tGEOvI2(ContactReferralViewModel contactReferralViewModel) {
        Intrinsics.checkNotNullParameter(contactReferralViewModel, "<set-?>");
        this.gmzPK = contactReferralViewModel;
    }

    public final ContactReferralViewModel wPmIc() {
        ContactReferralViewModel contactReferralViewModel = this.gmzPK;
        if (contactReferralViewModel != null) {
            return contactReferralViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
        return null;
    }

    public final void xdu68() {
        lF33E("suggest_another_friend_clicked");
        Fragment fragment = this.vo5p9AUA;
        if (fragment instanceof ContactReferralLandingFragment) {
            ((ContactReferralLandingFragment) fragment).yxMZMDE();
        }
    }

    public final void yhZm6(W7Cnq5 w7Cnq5) {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<set-?>");
        this.fdmP9GD = w7Cnq5;
    }

    public final void zECWbFJ() {
        SpeedyLinearLayoutManager speedyLinearLayoutManagerDxmdhl6 = dxmdhl6();
        float[] fArr = net.one97.paytm.referral.utility.N1vNRFSd.eszJ2B0a;
        speedyLinearLayoutManagerDxmdhl6.gOqrBax(fArr[0]);
        RecyclerView recyclerView = this.bBHqyf;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shuffleList");
            recyclerView = null;
        }
        int[] iArr = net.one97.paytm.referral.utility.N1vNRFSd.aXYSYCVY;
        recyclerView.smoothScrollToPosition(iArr[0]);
        dxmdhl6().gOqrBax(fArr[1]);
        RecyclerView recyclerView3 = this.bBHqyf;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shuffleList");
            recyclerView3 = null;
        }
        recyclerView3.smoothScrollToPosition(iArr[1]);
        dxmdhl6().gOqrBax(fArr[2]);
        RecyclerView recyclerView4 = this.bBHqyf;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shuffleList");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.smoothScrollToPosition(iArr[2]);
    }

    public final void zQo6G(SpeedyLinearLayoutManager speedyLinearLayoutManager) {
        Intrinsics.checkNotNullParameter(speedyLinearLayoutManager, "<set-?>");
        this.xINpNt2d = speedyLinearLayoutManager;
    }
}
