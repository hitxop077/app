package Hp;

import Mp.GU39Hcg;
import Mp.W7Cnq5;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.vipcashback.activity.AJRVIPCashBackActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.utils.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XbU7b {
    public final FragmentActivity aXYSYCVY;
    public ImageView dUI84;
    public final int eLbhX59K;
    public final ViewGroup eszJ2B0a;
    public ScratchCardData ivfTYNl;
    public RelativeLayout oZ7qYn;
    public View osx7Pl0E;
    public final ScratchCardViewModel zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements View.OnTouchListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent != null && 1 == motionEvent.getAction()) {
                XbU7b.this.jAM6dcNA();
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements View.OnTouchListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent != null && 1 == motionEvent.getAction()) {
                XbU7b.this.rJCQt16();
                XbU7b.this.mTWLV();
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public XbU7b(ViewGroup decorView, FragmentActivity activity, int i10, ScratchCardViewModel mScratchCardViewModel) {
        Intrinsics.checkNotNullParameter(decorView, "decorView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mScratchCardViewModel, "mScratchCardViewModel");
        this.eszJ2B0a = decorView;
        this.aXYSYCVY = activity;
        this.eLbhX59K = i10;
        this.zDWsfFRp = mScratchCardViewModel;
    }

    public static final Unit oyaOvpOs(ScratchCardData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Unit.INSTANCE;
    }

    public static final void q1ORKN(XbU7b xbU7b, CJRCommonNetworkCall cJRCommonNetworkCall) {
        if (cJRCommonNetworkCall == null) {
            return;
        }
        CommonMethods.eszJ2B0a.pwNLHN6(xbU7b.aXYSYCVY, cJRCommonNetworkCall, false);
    }

    public static final void qLLw0g(XbU7b xbU7b, NetworkCustomError networkCustomError) {
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Intrinsics.checkNotNull(networkCustomError);
        CommonMethods.Companion.e13FQ6(companion, networkCustomError, xbU7b.aXYSYCVY, Boolean.FALSE, null, 8, null);
    }

    public static final void uTIfLNK0(XbU7b xbU7b, Boolean bool) {
        if (bool.booleanValue()) {
            xbU7b.mTWLV();
        }
    }

    public static final void zPJpxWz(XbU7b xbU7b, ArrayList arrayList) {
        Intrinsics.checkNotNull(arrayList);
        xbU7b.rtsRj(arrayList);
    }

    public final void jAM6dcNA() {
        uYRSwDm();
        if (this.eLbhX59K != Zp.RFQ3AA8.AAnYcst.eszJ2B0a.rjljd6i()) {
            return;
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(this.aXYSYCVY, "cashback_offers", "scratch_card_negativespace_clicked", new ArrayList(), null, this.aXYSYCVY instanceof AJRVIPCashBackActivity ? "/cashback-landing" : "/cashback-offers", "cashback");
    }

    public final void mTWLV() {
        yxejkub();
        View view = this.osx7Pl0E;
        if (view != null) {
            this.eszJ2B0a.removeView(view);
        }
    }

    public final int oZ7qYn(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 70;
    }

    public final void rJCQt16() {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add("Scratched");
        ScratchCardData scratchCardData = this.ivfTYNl;
        if (scratchCardData != null && (str = scratchCardData.originalRedeemptionType) != null) {
            arrayList.add(str);
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(this.aXYSYCVY, "cashback_offers", "scratch_card_cross_clicked", arrayList, null, this.aXYSYCVY instanceof AJRVIPCashBackActivity ? "/cashback-landing" : "cashback_won_details", "cashback");
    }

    public final void rjljd6i(ScratchCard card) {
        ZKBAd zKBAdO8XBpFs;
        AfGFIA showNetworkError;
        ZKBAd zKBAdRjEcYLh;
        ZKBAd zKBAdRFPiQv6;
        Intrinsics.checkNotNullParameter(card, "card");
        ArrayList arrayList = new ArrayList();
        arrayList.add(card);
        ScratchCardViewModel scratchCardViewModel = this.zDWsfFRp;
        if (scratchCardViewModel != null) {
            scratchCardViewModel.aVvcBYIN(null, arrayList, CommonMethods.eszJ2B0a.zlPyDfl());
        }
        ScratchCardViewModel scratchCardViewModel2 = this.zDWsfFRp;
        if (scratchCardViewModel2 != null && (zKBAdRFPiQv6 = scratchCardViewModel2.rFPiQv6()) != null) {
            zKBAdRFPiQv6.observe(this.aXYSYCVY, new RNKsLmd() { // from class: Hp.MY3jR
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    XbU7b.zPJpxWz(this.njNibPNp, (ArrayList) obj);
                }
            });
        }
        ScratchCardViewModel scratchCardViewModel3 = this.zDWsfFRp;
        if (scratchCardViewModel3 != null && (zKBAdRjEcYLh = scratchCardViewModel3.rjEcYLh()) != null) {
            zKBAdRjEcYLh.observe(this.aXYSYCVY, new RNKsLmd() { // from class: Hp.AAnYcst
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    XbU7b.qLLw0g(this.njNibPNp, (NetworkCustomError) obj);
                }
            });
        }
        ScratchCardViewModel scratchCardViewModel4 = this.zDWsfFRp;
        if (scratchCardViewModel4 != null && (showNetworkError = scratchCardViewModel4.getShowNetworkError()) != null) {
            showNetworkError.observe(this.aXYSYCVY, new RNKsLmd() { // from class: Hp.RFQ3AA8
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    XbU7b.q1ORKN(this.njNibPNp, (CJRCommonNetworkCall) obj);
                }
            });
        }
        ScratchCardViewModel scratchCardViewModel5 = this.zDWsfFRp;
        if (scratchCardViewModel5 == null || (zKBAdO8XBpFs = scratchCardViewModel5.o8XBpFs()) == null) {
            return;
        }
        zKBAdO8XBpFs.observe(this.aXYSYCVY, new RNKsLmd() { // from class: Hp.LNd998w
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                XbU7b.uTIfLNK0(this.njNibPNp, (Boolean) obj);
            }
        });
    }

    public final void rtsRj(ArrayList arrayList) {
        ImageView imageView;
        String str;
        String str2;
        ScratchCardData scratchCardData = (ScratchCardData) arrayList.get(0);
        this.ivfTYNl = scratchCardData;
        if (scratchCardData != null) {
            scratchCardData.isCardViewed = true;
        }
        if (scratchCardData != null) {
            scratchCardData.isCardScratched = true;
        }
        if (scratchCardData != null && (str = scratchCardData.originalRedeemptionType) != null && CommonMethods.eszJ2B0a.rCZ0V(str)) {
            ScratchCardData scratchCardData2 = this.ivfTYNl;
            if (scratchCardData2 == null || (str2 = scratchCardData2.redemptionType) == null || str2.equals("COINS")) {
                ScratchCardData scratchCardData3 = this.ivfTYNl;
                if (scratchCardData3 != null) {
                    scratchCardData3.endCashbackAmount = CommonUtility.eszJ2B0a.eImdmIyv();
                }
            } else {
                ScratchCardData scratchCardData4 = this.ivfTYNl;
                if (scratchCardData4 != null) {
                    scratchCardData4.endCashbackAmount = CommonUtility.eszJ2B0a.nyeBEo();
                }
            }
        }
        if (this.eszJ2B0a.getChildCount() > 2) {
            for (int childCount = this.eszJ2B0a.getChildCount(); 2 < childCount; childCount--) {
                ViewGroup viewGroup = this.eszJ2B0a;
                viewGroup.removeView(viewGroup.getChildAt(childCount));
            }
        }
        View viewInflate = LayoutInflater.from(this.aXYSYCVY).inflate(GU39Hcg.activity_scratchcard, (ViewGroup) null);
        this.osx7Pl0E = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(W7Cnq5.main_close_button);
        this.dUI84 = imageView2;
        net.one97.paytm.vipcashback.utils.RNKsLmd rNKsLmd = net.one97.paytm.vipcashback.utils.RNKsLmd.eszJ2B0a;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainCloseButton");
            imageView2 = null;
        }
        net.one97.paytm.vipcashback.utils.RNKsLmd.eLbhX59K(rNKsLmd, imageView2, 0, 2, null);
        View view = this.osx7Pl0E;
        Intrinsics.checkNotNull(view);
        int i10 = W7Cnq5.scratchCardLayout;
        this.oZ7qYn = (RelativeLayout) view.findViewById(i10);
        ImageView imageView3 = this.dUI84;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainCloseButton");
            imageView3 = null;
        }
        if (imageView3.getContext() != null) {
            ImageView imageView4 = this.dUI84;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainCloseButton");
                imageView4 = null;
            }
            if (imageView4 != null) {
                ImageView imageView5 = this.dUI84;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainCloseButton");
                    imageView5 = null;
                }
                Context context = imageView5 != null ? imageView5.getContext() : null;
                Intrinsics.checkNotNull(context);
                imageView4.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(context, Mp.LNd998w.white));
            }
        }
        ImageView imageView6 = this.dUI84;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainCloseButton");
            imageView6 = null;
        }
        ImageView imageView7 = this.dUI84;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainCloseButton");
            imageView7 = null;
        }
        Context context2 = imageView7.getContext();
        Intrinsics.checkNotNull(context2);
        imageView6.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(context2, Mp.LNd998w.white));
        View view2 = this.osx7Pl0E;
        if (view2 != null && (imageView = (ImageView) view2.findViewById(W7Cnq5.dismiss)) != null) {
            View view3 = this.osx7Pl0E;
            Context context3 = view3 != null ? view3.getContext() : null;
            Intrinsics.checkNotNull(context3);
            imageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(context3, Mp.LNd998w.color_506d85));
        }
        this.eszJ2B0a.addView(this.osx7Pl0E);
        ImageView imageView8 = this.dUI84;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainCloseButton");
            imageView8 = null;
        }
        imageView8.setOnTouchListener(new MY3jR());
        View view4 = this.osx7Pl0E;
        ConstraintLayout constraintLayout = view4 != null ? (ConstraintLayout) view4.findViewById(W7Cnq5.cardLayout) : null;
        if (constraintLayout != null) {
            constraintLayout.setOnTouchListener(new AAnYcst());
        }
        ImageView imageView9 = this.dUI84;
        if (imageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainCloseButton");
            imageView9 = null;
        }
        Context context4 = imageView9.getContext();
        Integer numValueOf = context4 != null ? Integer.valueOf(oZ7qYn(context4)) : null;
        ViewGroup.LayoutParams layoutParams = imageView9.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Intrinsics.checkNotNull(numValueOf);
        marginLayoutParams.topMargin = numValueOf.intValue() + 45;
        imageView9.setLayoutParams(marginLayoutParams);
        EY5bX.MY3jR mY3jR = EY5bX.eszJ2B0a;
        Object obj = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        View viewDUI84 = mY3jR.dUI84((ScratchCardData) obj, this.aXYSYCVY, false, false, new Function1() { // from class: Hp.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return XbU7b.oyaOvpOs((ScratchCardData) obj2);
            }
        });
        View view5 = this.osx7Pl0E;
        RelativeLayout relativeLayout = view5 != null ? (RelativeLayout) view5.findViewById(i10) : null;
        if (relativeLayout != null) {
            relativeLayout.setOnTouchListener(new RFQ3AA8());
        }
        if (relativeLayout != null) {
            relativeLayout.addView(viewDUI84);
        }
    }

    public final void uYRSwDm() {
        mTWLV();
    }

    public final void yxejkub() {
        ZKBAd zKBAdO8XBpFs;
        AfGFIA showNetworkError;
        AfGFIA showNetworkError2;
        ZKBAd zKBAdRjEcYLh;
        ZKBAd zKBAdRFPiQv6;
        ScratchCardViewModel scratchCardViewModel = this.zDWsfFRp;
        if (scratchCardViewModel != null && (zKBAdRFPiQv6 = scratchCardViewModel.rFPiQv6()) != null) {
            zKBAdRFPiQv6.removeObservers(this.aXYSYCVY);
        }
        ScratchCardViewModel scratchCardViewModel2 = this.zDWsfFRp;
        if (scratchCardViewModel2 != null && (zKBAdRjEcYLh = scratchCardViewModel2.rjEcYLh()) != null) {
            zKBAdRjEcYLh.removeObservers(this.aXYSYCVY);
        }
        ScratchCardViewModel scratchCardViewModel3 = this.zDWsfFRp;
        if (scratchCardViewModel3 != null && (showNetworkError2 = scratchCardViewModel3.getShowNetworkError()) != null) {
            showNetworkError2.removeObservers(this.aXYSYCVY);
        }
        ScratchCardViewModel scratchCardViewModel4 = this.zDWsfFRp;
        if (scratchCardViewModel4 != null && (showNetworkError = scratchCardViewModel4.getShowNetworkError()) != null) {
            showNetworkError.setValue(null);
        }
        ScratchCardViewModel scratchCardViewModel5 = this.zDWsfFRp;
        if (scratchCardViewModel5 == null || (zKBAdO8XBpFs = scratchCardViewModel5.o8XBpFs()) == null) {
            return;
        }
        zKBAdO8XBpFs.removeObservers(this.aXYSYCVY);
    }
}
