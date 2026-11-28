package net.one97.paytm.vipcashback.pps.activity;

import Mp.GU39Hcg;
import Mp.W7Cnq5;
import Mp.XbU7b;
import Tm.Ulw.WLAGPlVMjw;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.ZKBAd;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewpager2.widget.ViewPager2;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.vipcashback.GoldCoinShareConfigStore;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView;
import net.one97.paytm.v2.utils.StatusBarBaseActivity;
import net.one97.paytm.vipcashback.pps.utils.Lx1jI;
import net.one97.paytm.vipcashback.pps.utils.TPlO3;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.network.RequestType;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0005*\u0001o\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0019\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u0019\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0014¢\u0006\u0004\b \u0010\u0006J\u0019\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J7\u00103\u001a\u00020\n2\u001c\u00101\u001a\u0018\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b3\u00104J7\u00105\u001a\u00020\n2\u001c\u00101\u001a\u0018\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b5\u00104J7\u00106\u001a\u00020\n2\u001c\u00101\u001a\u0018\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b6\u00104J#\u0010;\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u0001072\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J#\u0010?\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u0001072\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\nH\u0014¢\u0006\u0004\bA\u0010\u0006J\u0017\u0010D\u001a\u00020\n2\u0006\u0010C\u001a\u00020BH\u0014¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u0013¢\u0006\u0004\bF\u0010\u0017J\r\u0010G\u001a\u00020\u0013¢\u0006\u0004\bG\u0010\u0017J\r\u0010H\u001a\u00020\u0007¢\u0006\u0004\bH\u0010\tJ\r\u0010I\u001a\u00020\u000e¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u000e¢\u0006\u0004\bK\u0010JJ\r\u0010L\u001a\u00020\u0013¢\u0006\u0004\bL\u0010\u0017J\r\u0010M\u001a\u00020\u0013¢\u0006\u0004\bM\u0010\u0017J\r\u0010N\u001a\u00020\u000e¢\u0006\u0004\bN\u0010JJ\r\u0010O\u001a\u00020\u000e¢\u0006\u0004\bO\u0010JJ\u0019\u0010R\u001a\u00020\n2\b\u0010Q\u001a\u0004\u0018\u00010PH\u0016¢\u0006\u0004\bR\u0010SJ^\u0010\\\u001a\u00020\n2\b\u0010T\u001a\u0004\u0018\u00010B2\b\u0010U\u001a\u0004\u0018\u00010\u000e2\b\u0010V\u001a\u0004\u0018\u00010\u000e2\u001a\u0010Y\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010Wj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`X2\b\u0010Z\u001a\u0004\u0018\u00010\u000e2\b\u0010[\u001a\u0004\u0018\u00010\u000eH\u0096\u0001¢\u0006\u0004\b\\\u0010]R\"\u0010e\u001a\u00020^8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010fR\u0016\u0010j\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010iR\u0016\u0010l\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010iR\u0016\u0010n\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010iR\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010q¨\u0006s"}, d2 = {"Lnet/one97/paytm/vipcashback/pps/activity/V4ScratchCardCarouselActivity;", "Lnet/one97/paytm/v2/utils/StatusBarBaseActivity;", "Lnet/one97/paytm/vipcashback/pps/utils/Lx1jI;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/referral/utility/AAnYcst;", "<init>", "()V", "", "gmzPK", "()I", "", "initUI", "gWHlGdCk", "tsE7SX", "", "deeplink", "ytgMq", "(Ljava/lang/String;)V", "originalRedemptionType", "", "vzUOf", "(Ljava/lang/String;)Z", "nhkrxQ", "()Z", "vo5p9AUA", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "onResume", "Lnet/one97/paytm/vipcashback/helper/XbU7b;", "it", "pe41HzYS", "(Lnet/one97/paytm/vipcashback/helper/XbU7b;)V", "Laq/RFQ3AA8;", "adapter", "setAdapter", "(Laq/RFQ3AA8;)V", "Landroidx/viewpager2/widget/ViewPager2$Lx1jI;", "pageTransformer", "setSnapMovementsInCards", "(Landroidx/viewpager2/widget/ViewPager2$Lx1jI;)V", "Landroidx/viewpager2/widget/ViewPager2;", "getMainViewPager", "()Landroidx/viewpager2/widget/ViewPager2;", "LZp/AAnYcst;", "quadruple", "isSFResponseSuccess", "setCashbackPoint", "(LZp/AAnYcst;Ljava/lang/Boolean;)V", "setCashbackWon", "setCashbackVoucher", "Lnet/one97/storefront/network/RequestType;", "requestType", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "data", "xtDvlagA", "(Lnet/one97/storefront/network/RequestType;Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "", AddMoneyConstants.THIRD_PARTY_ERROR, "dSqtT", "(Lnet/one97/storefront/network/RequestType;Ljava/lang/Throwable;)V", "onDestroy", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "unpHX", "qLTwSRg", "jac3rpKK", "sRtu3PUY", "()Ljava/lang/String;", "xnFvJEz", "c7YX1WU9", "tEbMphw", "fdmP9GD", "i2VlO", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "context", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "screenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "mnnFu", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/vipcashback/pps/utils/TPlO3;", "zYD7SXW6", "Lnet/one97/paytm/vipcashback/pps/utils/TPlO3;", "xINpNt2d", "()Lnet/one97/paytm/vipcashback/pps/utils/TPlO3;", "rNBr2J6", "(Lnet/one97/paytm/vipcashback/pps/utils/TPlO3;)V", "cashbackHelpher", "Landroidx/viewpager2/widget/ViewPager2;", "rvCarousel", "Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView;", "Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView;", "cashbackWonCount", "vskcqLTQ", "cashbackPointsCount", "pz7TsV", "cashbackVoucherCount", "net/one97/paytm/vipcashback/pps/activity/V4ScratchCardCarouselActivity$MY3jR", "dNE3s", "Lnet/one97/paytm/vipcashback/pps/activity/V4ScratchCardCarouselActivity$MY3jR;", "callback", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class V4ScratchCardCarouselActivity extends StatusBarBaseActivity implements Lx1jI, View.OnClickListener, net.one97.paytm.referral.utility.AAnYcst {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public CounterAnimationTextView cashbackWonCount;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public CounterAnimationTextView cashbackVoucherCount;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public CounterAnimationTextView cashbackPointsCount;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ViewPager2 rvCarousel;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TPlO3 cashbackHelpher;
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR gmzPK = new net.one97.paytm.referral.utility.MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final MY3jR callback = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ViewPager2.HicDZW {
        public AAnYcst() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageScrollStateChanged(int i10) {
            super.onPageScrollStateChanged(i10);
            V4ScratchCardCarouselActivity.this.xINpNt2d().owktvLvb(i10);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            V4ScratchCardCarouselActivity.this.xINpNt2d().jAMNa31d(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ZKBAd {
        public MY3jR() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            V4ScratchCardCarouselActivity.this.tsE7SX();
        }
    }

    private final void initUI() {
        this.rvCarousel = (ViewPager2) findViewById(W7Cnq5.rvCarousel);
        findViewById(W7Cnq5.v2isccroot).setBackgroundColor(gmzPK());
        this.cashbackPointsCount = (CounterAnimationTextView) findViewById(W7Cnq5.v4CoinsSummary);
        this.cashbackWonCount = (CounterAnimationTextView) findViewById(W7Cnq5.v4CashbackSummary);
        this.cashbackVoucherCount = (CounterAnimationTextView) findViewById(W7Cnq5.v4VoucherSummary);
        ViewPager2 viewPager2 = this.rvCarousel;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager2 = null;
        }
        viewPager2.zPJpxWz(new AAnYcst());
        ((AppCompatImageView) findViewById(W7Cnq5.v4Close)).setOnClickListener(this);
        getOnBackPressedDispatcher().rjljd6i(this, this.callback);
    }

    private final boolean vzUOf(String originalRedemptionType) {
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        if (commonUtility.jNLC3lHE() && Intrinsics.areEqual("GOLDCOINS", originalRedemptionType)) {
            return true;
        }
        return !commonUtility.jNLC3lHE() && Intrinsics.areEqual("COINS", originalRedemptionType);
    }

    private final void ytgMq(String deeplink) {
        if (deeplink == null || deeplink.length() <= 0) {
            return;
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(this, deeplink);
    }

    @Override // net.one97.paytm.v2.utils.StatusBarBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ContextWrapper baseContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBaseContext(newBase);
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        super.attachBaseContext(baseContext);
    }

    public final boolean c7YX1WU9() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return false;
        }
        return extras.getBoolean("finishOnGoldClick", false);
    }

    public final String fdmP9GD() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("scIds")) == null) ? "" : string;
    }

    public final void gWHlGdCk() {
        ImageView imageView;
        LinearLayout linearLayout = (LinearLayout) findViewById(W7Cnq5.v4CashbackSummaryLayout);
        linearLayout.setVisibility(0);
        linearLayout.setOnClickListener(this);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(W7Cnq5.v4VoucherSummaryLayout);
        linearLayout2.setVisibility(0);
        linearLayout2.setOnClickListener(this);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(W7Cnq5.v4CoinsSummaryLayout);
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        if (commonUtility.jNLC3lHE() && (imageView = (ImageView) linearLayout3.findViewById(W7Cnq5.v4CoinImage)) != null) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this, XbU7b.cashback_ic_goldcoins));
        }
        linearLayout3.setVisibility(0);
        linearLayout3.setOnClickListener(this);
        CounterAnimationTextView counterAnimationTextView = this.cashbackPointsCount;
        CounterAnimationTextView counterAnimationTextView2 = null;
        if (counterAnimationTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsCount");
            counterAnimationTextView = null;
        }
        counterAnimationTextView.setText(p682wc.LNd998w.eszJ2B0a(Double.parseDouble(commonUtility.jNLC3lHE() ? commonUtility.z3luKc() : commonUtility.eImdmIyv())));
        CounterAnimationTextView counterAnimationTextView3 = this.cashbackWonCount;
        if (counterAnimationTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackWonCount");
            counterAnimationTextView3 = null;
        }
        counterAnimationTextView3.setText("₹" + p682wc.LNd998w.eszJ2B0a(Double.parseDouble(commonUtility.nyeBEo())));
        CounterAnimationTextView counterAnimationTextView4 = this.cashbackVoucherCount;
        if (counterAnimationTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackVoucherCount");
        } else {
            counterAnimationTextView2 = counterAnimationTextView4;
        }
        counterAnimationTextView2.setText(p682wc.LNd998w.eszJ2B0a(Double.parseDouble(commonUtility.aNB31q())));
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public ViewPager2 getMainViewPager() {
        ViewPager2 viewPager2 = this.rvCarousel;
        if (viewPager2 != null) {
            return viewPager2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
        return null;
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NONE;
    }

    public final int gmzPK() {
        return CommonUtility.eszJ2B0a.wtGiK9b(Tp.N1vNRFSd.eszJ2B0a.supclA(), "#F0000000");
    }

    public final String i2VlO() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("dealIds")) == null) ? "" : string;
    }

    public final int jac3rpKK() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return 0;
        }
        return extras.getInt("pps_item_position", 0);
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String eventCategory, String eventAction, ArrayList labels, String screenName, String verticalId) {
        this.gmzPK.mnnFu(context, eventCategory, eventAction, labels, screenName, verticalId);
    }

    public final boolean nhkrxQ() {
        return !TextUtils.isEmpty(xnFvJEz());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        if (v10 != null) {
            int id2 = v10.getId();
            if (id2 == W7Cnq5.v4CashbackSummaryLayout) {
                ytgMq(CommonUtility.eszJ2B0a.eTQUrp());
                net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(this, this, "cashback_offers", "SC_cashback_won_clicked", null, "new_mt_post_txn_screen_sdk_carousel", "cashback", 8, null);
                return;
            }
            if (id2 == W7Cnq5.v4CoinsSummaryLayout) {
                CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                if (!commonUtility.jNLC3lHE()) {
                    ytgMq(commonUtility.mK94T());
                } else if (c7YX1WU9()) {
                    tsE7SX();
                } else {
                    ytgMq(commonUtility.fk0tr());
                }
                net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(this, this, "cashback_offers", commonUtility.jNLC3lHE() ? "SC_gold_points_won_clicked" : "SC_points_won_clicked", null, "new_mt_post_txn_screen_sdk_carousel", "cashback", 8, null);
                return;
            }
            if (id2 == W7Cnq5.v4VoucherSummaryLayout) {
                ytgMq(CommonUtility.eszJ2B0a.ydGaB1bU());
                net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(this, this, "cashback_offers", "SC_vouchers_won_clicked", null, "new_mt_post_txn_screen_sdk_carousel", "cashback", 8, null);
            } else if (id2 == W7Cnq5.v4Close) {
                tsE7SX();
            }
        }
    }

    @Override // net.one97.paytm.v2.utils.StatusBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT == 26) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(1);
        }
        if (getWindow() != null) {
            getWindow().setStatusBarColor(gmzPK());
        }
        setContentView(GU39Hcg.activity_v4_scratch_card_carousel);
        nimiGA(gmzPK());
        initUI();
        rNBr2J6(new TPlO3());
        if (unpHX()) {
            xINpNt2d().jQ1un5PA(this, this, true, jac3rpKK(), "", false, "", "");
        } else if (!qLTwSRg()) {
            xINpNt2d().hFmLjv(this, this, false, jac3rpKK(), sRtu3PUY(), tEbMphw(), fdmP9GD(), xnFvJEz(), i2VlO());
        } else {
            xINpNt2d().rxiMtKDl(this, this, jac3rpKK());
            gWHlGdCk();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        xINpNt2d().dSqtT();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        xINpNt2d().vBYu1();
        xINpNt2d().pYrsb();
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void pe41HzYS(net.one97.paytm.vipcashback.helper.XbU7b it2) {
        if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
            vo5p9AUA();
            return;
        }
        if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst) {
            return;
        }
        if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
            if (qLTwSRg()) {
                return;
            }
            xINpNt2d().q621agW(true);
        } else {
            if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.LNd998w) {
                return;
            }
            boolean z10 = it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd;
        }
    }

    public final boolean qLTwSRg() {
        Intent intent = getIntent();
        return Intrinsics.areEqual(intent != null ? intent.getStringExtra("flow_key") : null, "cashback_landing_flow");
    }

    public final void rNBr2J6(TPlO3 tPlO3) {
        Intrinsics.checkNotNullParameter(tPlO3, "<set-?>");
        this.cashbackHelpher = tPlO3;
    }

    public final String sRtu3PUY() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("ids")) == null) ? "" : string;
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void setAdapter(p029aq.RFQ3AA8 adapter) {
        ViewPager2 viewPager2 = this.rvCarousel;
        ViewPager2 viewPager3 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager2 = null;
        }
        viewPager2.setAdapter(adapter);
        ViewPager2 viewPager4 = this.rvCarousel;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
        } else {
            viewPager3 = viewPager4;
        }
        viewPager3.setOffscreenPageLimit(1);
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void setCashbackPoint(Zp.AAnYcst quadruple, Boolean isSFResponseSuccess) {
        Intrinsics.checkNotNull(quadruple, "null cannot be cast to non-null type net.one97.paytm.vipcashback.model.Quadruple<*, *, *, *, *>");
        Object fourth = quadruple.getFourth();
        Intrinsics.checkNotNull(fourth, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) fourth).booleanValue();
        Object first = quadruple.getFirst();
        CounterAnimationTextView counterAnimationTextView = null;
        String str = first instanceof String ? (String) first : null;
        if (str == null) {
            str = "";
        }
        if (!zBooleanValue || !vzUOf(str)) {
            CounterAnimationTextView counterAnimationTextView2 = this.cashbackPointsCount;
            if (counterAnimationTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsCount");
            } else {
                counterAnimationTextView = counterAnimationTextView2;
            }
            counterAnimationTextView.setTextColor(getColor(Mp.LNd998w.white));
            return;
        }
        Object second = quadruple.getSecond();
        Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) second).intValue();
        Object third = quadruple.getThird();
        Intrinsics.checkNotNull(third, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue2 = ((Integer) third).intValue();
        CounterAnimationTextView counterAnimationTextView3 = this.cashbackPointsCount;
        if (counterAnimationTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsCount");
            counterAnimationTextView3 = null;
        }
        counterAnimationTextView3.uTIfLNK0(false).oyaOvpOs(false).rJCQt16(true).q1ORKN(1000L).qLLw0g(iIntValue, iIntValue2);
        CounterAnimationTextView counterAnimationTextView4 = this.cashbackPointsCount;
        if (counterAnimationTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackPointsCount");
        } else {
            counterAnimationTextView = counterAnimationTextView4;
        }
        counterAnimationTextView.jAM6dcNA(new RFQ3AA8());
        if (Intrinsics.areEqual(str, "COINS")) {
            Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "PAYTM_FIRST_COINS", String.valueOf(iIntValue2), false, 4, null);
        } else if (Intrinsics.areEqual(str, "GOLDCOINS")) {
            Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "PAYTM_GOLD_COINS", String.valueOf(iIntValue2), false, 4, null);
        }
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void setCashbackVoucher(Zp.AAnYcst quadruple, Boolean isSFResponseSuccess) {
        Intrinsics.checkNotNull(quadruple, "null cannot be cast to non-null type net.one97.paytm.vipcashback.model.Quadruple<*, *, *, *, *>");
        Object fourth = quadruple.getFourth();
        Intrinsics.checkNotNull(fourth, "null cannot be cast to non-null type kotlin.Boolean");
        CounterAnimationTextView counterAnimationTextView = null;
        if (!((Boolean) fourth).booleanValue()) {
            CounterAnimationTextView counterAnimationTextView2 = this.cashbackVoucherCount;
            if (counterAnimationTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackVoucherCount");
            } else {
                counterAnimationTextView = counterAnimationTextView2;
            }
            counterAnimationTextView.setTextColor(getColor(Mp.LNd998w.white));
            return;
        }
        Object second = quadruple.getSecond();
        Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) second).intValue();
        Object third = quadruple.getThird();
        Intrinsics.checkNotNull(third, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue2 = ((Integer) third).intValue();
        CounterAnimationTextView counterAnimationTextView3 = this.cashbackVoucherCount;
        if (counterAnimationTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackVoucherCount");
            counterAnimationTextView3 = null;
        }
        counterAnimationTextView3.uTIfLNK0(false).oyaOvpOs(false).rJCQt16(true).q1ORKN(1000L).qLLw0g(iIntValue, iIntValue2);
        CounterAnimationTextView counterAnimationTextView4 = this.cashbackVoucherCount;
        if (counterAnimationTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackVoucherCount");
        } else {
            counterAnimationTextView = counterAnimationTextView4;
        }
        counterAnimationTextView.jAM6dcNA(new LNd998w());
        Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "MY_VOUCHER", String.valueOf(iIntValue2), false, 4, null);
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void setCashbackWon(Zp.AAnYcst quadruple, Boolean isSFResponseSuccess) {
        Intrinsics.checkNotNull(quadruple, "null cannot be cast to non-null type net.one97.paytm.vipcashback.model.Quadruple<*, *, *, *, *>");
        Object fourth = quadruple.getFourth();
        Intrinsics.checkNotNull(fourth, "null cannot be cast to non-null type kotlin.Boolean");
        CounterAnimationTextView counterAnimationTextView = null;
        if (!((Boolean) fourth).booleanValue()) {
            CounterAnimationTextView counterAnimationTextView2 = this.cashbackWonCount;
            if (counterAnimationTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackWonCount");
            } else {
                counterAnimationTextView = counterAnimationTextView2;
            }
            counterAnimationTextView.setTextColor(getColor(Mp.LNd998w.white));
            return;
        }
        Object second = quadruple.getSecond();
        Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) second).intValue();
        Object third = quadruple.getThird();
        Intrinsics.checkNotNull(third, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue2 = ((Integer) third).intValue();
        CounterAnimationTextView counterAnimationTextView3 = this.cashbackWonCount;
        if (counterAnimationTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackWonCount");
            counterAnimationTextView3 = null;
        }
        counterAnimationTextView3.uTIfLNK0(false).oyaOvpOs(true).rJCQt16(true).q1ORKN(1000L).qLLw0g(iIntValue, iIntValue2);
        CounterAnimationTextView counterAnimationTextView4 = this.cashbackWonCount;
        if (counterAnimationTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashbackWonCount");
        } else {
            counterAnimationTextView = counterAnimationTextView4;
        }
        counterAnimationTextView.jAM6dcNA(new N1vNRFSd());
        Op.RFQ3AA8.uYRSwDm(Op.RFQ3AA8.njNibPNp, "CASHBACK", String.valueOf(iIntValue2), false, 4, null);
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void setSnapMovementsInCards(ViewPager2.Lx1jI pageTransformer) {
        Intrinsics.checkNotNullParameter(pageTransformer, "pageTransformer");
        ViewPager2 viewPager2 = this.rvCarousel;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCarousel");
            viewPager2 = null;
        }
        viewPager2.setPageTransformer(pageTransformer);
    }

    public final boolean tEbMphw() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return false;
        }
        return extras.getBoolean("show_home_on_back", false);
    }

    public final void tsE7SX() {
        xINpNt2d().eS7gMnr();
        finish();
    }

    public final boolean unpHX() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return false;
        }
        return extras.getBoolean("is_pps_flow", false);
    }

    public final void vo5p9AUA() {
        if (nhkrxQ()) {
            TPlO3.mdZSo(xINpNt2d(), false, 1, null);
        }
    }

    public final TPlO3 xINpNt2d() {
        TPlO3 tPlO3 = this.cashbackHelpher;
        if (tPlO3 != null) {
            return tPlO3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cashbackHelpher");
        return null;
    }

    public final String xnFvJEz() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("dummyscid")) == null) ? "" : string;
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void xtDvlagA(RequestType requestType, SanitizedResponseModel data) {
        List<net.one97.storefront.modal.sfcommon.View> rvWidgets;
        String type;
        String type2;
        String string;
        SFJsonObject propertiesMap;
        SFJsonObject propertiesMap2;
        String string2;
        SFJsonObject propertiesMap3;
        GoldCoinShareConfigStore.INSTANCE.applyFromStorefrontWidgets(data != null ? data.getRvWidgets() : null);
        if (data != null && (rvWidgets = data.getRvWidgets()) != null) {
            for (net.one97.storefront.modal.sfcommon.View view : rvWidgets) {
                String str = WLAGPlVMjw.BVLaD;
                if (view == null || (type = view.getType()) == null) {
                    type = str;
                }
                if (Intrinsics.areEqual("custom", type)) {
                    if (Intrinsics.areEqual("pro_tip_info", (view == null || (propertiesMap3 = view.getPropertiesMap()) == null) ? null : propertiesMap3.getOrDefault((Object) "custom_type", (Object) str))) {
                        if (view != null && (propertiesMap2 = view.getPropertiesMap()) != null && (string2 = propertiesMap2.getString("pro_tip_data")) != null) {
                            str = string2;
                        }
                        if (str.length() > 0) {
                            CommonUtility.eszJ2B0a.r5PETn(str);
                        }
                    }
                }
                if (view == null || (type2 = view.getType()) == null) {
                    type2 = str;
                }
                if (Intrinsics.areEqual("custom", type2)) {
                    if (Intrinsics.areEqual("blnt_pro_tip_info", (view == null || (propertiesMap = view.getPropertiesMap()) == null) ? null : propertiesMap.getOrDefault((Object) "custom_type", (Object) str))) {
                        SFJsonObject propertiesMap4 = view.getPropertiesMap();
                        if (propertiesMap4 != null && (string = propertiesMap4.getString("blnt_pro_tip_data")) != null) {
                            str = string;
                        }
                        if (str.length() > 0) {
                            CommonUtility.eszJ2B0a.o2Yc6s8(str);
                        }
                    }
                }
            }
        }
        gWHlGdCk();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements CounterAnimationTextView.AAnYcst {
        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void aXYSYCVY(Object obj) {
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void eszJ2B0a(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements CounterAnimationTextView.AAnYcst {
        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void aXYSYCVY(Object obj) {
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void eszJ2B0a(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements CounterAnimationTextView.AAnYcst {
        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void aXYSYCVY(Object obj) {
        }

        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
        public void eszJ2B0a(Object obj) {
        }
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.Lx1jI
    public void dSqtT(RequestType requestType, Throwable error) {
    }
}
