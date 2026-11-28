package net.one97.paytm.v2.features.offerdetail.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.model.NetworkCustomError;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.vipcashback.GameOfferDetailModel;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.v2.features.offerdetail.viewmodel.GameCampainViewModel;
import net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJE\u0010\u0015\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0003R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u00106R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000e0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lnet/one97/paytm/v2/features/offerdetail/ui/CashbackDetailActivity;", "Lnet/one97/paytm/vipcashback/activity/AJRCashBackBaseActivity;", "<init>", "()V", "", "initUI", "getData", "jac3rpKK", "Lnet/one97/paytm/common/entity/vipcashback/GameOfferDetailModel;", "detailData", "gWHlGdCk", "(Lnet/one97/paytm/common/entity/vipcashback/GameOfferDetailModel;)V", "Landroid/content/Context;", "context", "", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "Ljava/util/ArrayList;", "eventLabels", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "iKLSkMU1", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "onBackPressed", "Lnet/one97/paytm/v2/features/offerdetail/viewmodel/GameCampainViewModel;", "xINpNt2d", "Lnet/one97/paytm/v2/features/offerdetail/viewmodel/GameCampainViewModel;", "mViewModel", "fdmP9GD", "Ljava/lang/String;", "gameId", "vskcqLTQ", "campaignId", "", "pz7TsV", "Z", "activated", "Landroid/widget/ImageView;", "dNE3s", "Landroid/widget/ImageView;", "backArrow", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "i2VlO", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "tncShimmerLayout", "Landroid/widget/TextView;", "zigsCJW", "Landroid/widget/TextView;", "tncText", "Lcom/airbnb/lottie/LottieAnimationView;", "ca3iT", "Lcom/airbnb/lottie/LottieAnimationView;", "activateLoader", "bBHqyf", "ctaBtn", "Landroidx/lifecycle/RNKsLmd;", "xnFvJEz", "Landroidx/lifecycle/RNKsLmd;", "acceptOfferObserver", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CashbackDetailActivity extends AJRCashBackBaseActivity {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public TextView ctaBtn;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public LottieAnimationView activateLoader;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ImageView backArrow;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ShimmerFrameLayout tncShimmerLayout;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean activated;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public GameCampainViewModel mViewModel;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView tncText;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String gameId = "";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String campaignId = "";

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final RNKsLmd acceptOfferObserver = new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.Lx1jI
        @Override // androidx.lifecycle.RNKsLmd
        public final void onChanged(Object obj) {
            CashbackDetailActivity.unpHX(this.njNibPNp, (String) obj);
        }
    };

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
    public static final class MY3jR implements RNKsLmd {
        public final /* synthetic */ androidx.lifecycle.ZKBAd njNibPNp;
        public final /* synthetic */ CashbackDetailActivity vo5p9AUA;

        public MY3jR(androidx.lifecycle.ZKBAd zKBAd, CashbackDetailActivity cashbackDetailActivity) {
            this.njNibPNp = zKBAd;
            this.vo5p9AUA = cashbackDetailActivity;
        }

        @Override // androidx.lifecycle.RNKsLmd
        public void onChanged(Object t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            Intent intent = new Intent();
            intent.putExtra("isActivated", true);
            if (t10 instanceof p411nc.Jg4Z0Io9) {
                intent.putExtra("supercashGame", (Serializable) t10);
            } else if (t10 instanceof p411nc.MY3jR) {
                intent.putExtra("campaign", (Serializable) t10);
            }
            androidx.lifecycle.ZKBAd zKBAd = this.njNibPNp;
            if (zKBAd != null) {
                zKBAd.removeObserver(this);
            }
            this.vo5p9AUA.setResult(-1, intent);
            this.vo5p9AUA.finish();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8, types: [T, java.util.ArrayList] */
    private final void gWHlGdCk(final GameOfferDetailModel detailData) {
        ((TextView) findViewById(Mp.W7Cnq5.cahsbacktext)).setText(detailData.cashbackText);
        ((TextView) findViewById(Mp.W7Cnq5.cashbackdescription)).setText(detailData.cashbackDescription);
        String str = detailData.validityText;
        if (str != null && str.length() > 0) {
            if (detailData.isExpiredGame) {
                TextView textView = (TextView) findViewById(Mp.W7Cnq5.datetext);
                int i10 = Mp.HicDZW.cb_expired_on;
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                String validityText = detailData.validityText;
                Intrinsics.checkNotNullExpressionValue(validityText, "validityText");
                textView.setText(getString(i10, companion.eTQUrp("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", "dd MMM yyyy", validityText)));
            } else {
                TextView textView2 = (TextView) findViewById(Mp.W7Cnq5.datetext);
                int i11 = Mp.HicDZW.valid_upto;
                CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                String validityText2 = detailData.validityText;
                Intrinsics.checkNotNullExpressionValue(validityText2, "validityText");
                textView2.setText(getString(i11, companion2.eTQUrp("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", "dd MMM yyyy", validityText2)));
            }
        }
        ImageView imageView = this.backArrow;
        TextView textView3 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrow");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.offerdetail.ui.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CashbackDetailActivity.jjhZYMmG(this.njNibPNp, view);
            }
        });
        if (!detailData.showCTA) {
            TextView textView4 = this.ctaBtn;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaBtn");
            } else {
                textView3 = textView4;
            }
            textView3.setVisibility(8);
            return;
        }
        if (!detailData.autoActivate) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String str2 = detailData.mCampaignId;
            if (str2 == null || str2.length() == 0) {
                objectRef.element = null;
            } else {
                ?? arrayList = new ArrayList();
                objectRef.element = arrayList;
                arrayList.add(detailData.mCampaignId);
            }
            TextView textView5 = this.ctaBtn;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaBtn");
                textView5 = null;
            }
            textView5.setVisibility(0);
            TextView textView6 = this.ctaBtn;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaBtn");
                textView6 = null;
            }
            Resources resources = getResources();
            textView6.setText(resources != null ? resources.getString(Mp.HicDZW.activate_offer) : null);
            TextView textView7 = this.ctaBtn;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaBtn");
            } else {
                textView3 = textView7;
            }
            textView3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.offerdetail.ui.Gyx10a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CashbackDetailActivity.qfNLGfG(this.njNibPNp, objectRef, detailData, view);
                }
            });
            return;
        }
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        String str3 = detailData.mCampaignId;
        if (str3 == null || str3.length() == 0) {
            objectRef2.element = null;
        } else {
            ?? arrayList2 = new ArrayList();
            objectRef2.element = arrayList2;
            arrayList2.add(detailData.mCampaignId);
        }
        if (detailData.ctaLink != null) {
            TextView textView8 = this.ctaBtn;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaBtn");
                textView8 = null;
            }
            textView8.setVisibility(0);
            String str4 = detailData.ctaText;
            if (str4 == null || str4.length() <= 0) {
                TextView textView9 = this.ctaBtn;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ctaBtn");
                    textView9 = null;
                }
                textView9.setVisibility(8);
            } else {
                TextView textView10 = this.ctaBtn;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ctaBtn");
                    textView10 = null;
                }
                textView10.setText(detailData.ctaText);
            }
            TextView textView11 = this.ctaBtn;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaBtn");
            } else {
                textView3 = textView11;
            }
            textView3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.offerdetail.ui.VI3TfJlk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CashbackDetailActivity.xDFeab8G(this.njNibPNp, objectRef2, detailData, view);
                }
            });
        }
    }

    private final void getData() {
        GameCampainViewModel gameCampainViewModel;
        Serializable serializableExtra;
        if (getIntent() != null) {
            Intent intent = getIntent();
            if ((intent != null ? intent.getSerializableExtra("campaign") : null) != null) {
                GameCampainViewModel gameCampainViewModel2 = this.mViewModel;
                if (gameCampainViewModel2 != null) {
                    Intent intent2 = getIntent();
                    serializableExtra = intent2 != null ? intent2.getSerializableExtra("campaign") : null;
                    Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.cashback.posttxn.Campaign");
                    gameCampainViewModel2.lLajV96G((p411nc.MY3jR) serializableExtra);
                    return;
                }
                return;
            }
            Intent intent3 = getIntent();
            if ((intent3 != null ? intent3.getSerializableExtra("supercashGame") : null) == null || (gameCampainViewModel = this.mViewModel) == null) {
                return;
            }
            Intent intent4 = getIntent();
            serializableExtra = intent4 != null ? intent4.getSerializableExtra("supercashGame") : null;
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.cashback.posttxn.VIPCashBackOfferV4");
            gameCampainViewModel.lAA5v0F((p411nc.Jg4Z0Io9) serializableExtra);
        }
    }

    private final void iKLSkMU1(Context context, String eventCategory, String eventAction, ArrayList eventLabels, String screenName, String verticalId) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new AAnYcst(context, eventCategory, eventAction, eventLabels, screenName, verticalId, null), 2, null);
    }

    private final void initUI() {
        this.backArrow = (ImageView) findViewById(Mp.W7Cnq5.back_arrow);
        this.tncShimmerLayout = (ShimmerFrameLayout) findViewById(Mp.W7Cnq5.tncShimmerLayout);
        this.tncText = (TextView) findViewById(Mp.W7Cnq5.tncText);
        this.activateLoader = (LottieAnimationView) findViewById(Mp.W7Cnq5.activateLoader);
        this.ctaBtn = (TextView) findViewById(Mp.W7Cnq5.ctaBtn);
    }

    private final void jac3rpKK() {
        androidx.lifecycle.ZKBAd zKBAdP5ixf7A;
        AfGFIA tncData;
        AfGFIA gameOfferDetail;
        AfGFIA activateOfferDetailModel;
        Bp.RFQ3AA8 rfq3aa8EszJ2B0a = Bp.MY3jR.eszJ2B0a().aXYSYCVY(new p752yp.JQAVH(this)).eLbhX59K(new Cp.MY3jR(this)).eszJ2B0a();
        GameCampainViewModel gameCampainViewModelDUI84 = rfq3aa8EszJ2B0a.dUI84();
        this.mViewModel = gameCampainViewModelDUI84;
        Intrinsics.checkNotNull(gameCampainViewModelDUI84);
        rfq3aa8EszJ2B0a.osx7Pl0E(gameCampainViewModelDUI84);
        GameCampainViewModel gameCampainViewModel = this.mViewModel;
        if (gameCampainViewModel != null && (activateOfferDetailModel = gameCampainViewModel.getActivateOfferDetailModel()) != null) {
            activateOfferDetailModel.observe(this, this.acceptOfferObserver);
        }
        GameCampainViewModel gameCampainViewModel2 = this.mViewModel;
        if (gameCampainViewModel2 != null && (gameOfferDetail = gameCampainViewModel2.getGameOfferDetail()) != null) {
            gameOfferDetail.observe(this, new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.Bv3FS
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    CashbackDetailActivity.tEbMphw(this.njNibPNp, (GameOfferDetailModel) obj);
                }
            });
        }
        GameCampainViewModel gameCampainViewModel3 = this.mViewModel;
        if (gameCampainViewModel3 != null && (tncData = gameCampainViewModel3.getTncData()) != null) {
            tncData.observe(this, new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.VVpVRy
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    CashbackDetailActivity.vzUOf(this.njNibPNp, (String) obj);
                }
            });
        }
        GameCampainViewModel gameCampainViewModel4 = this.mViewModel;
        if (gameCampainViewModel4 == null || (zKBAdP5ixf7A = gameCampainViewModel4.p5ixf7A()) == null) {
            return;
        }
        zKBAdP5ixf7A.observe(this, new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.SFMiYa
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                CashbackDetailActivity.tsE7SX(this.njNibPNp, (NetworkCustomError) obj);
            }
        });
    }

    public static final void jjhZYMmG(CashbackDetailActivity cashbackDetailActivity, View view) {
        cashbackDetailActivity.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void qfNLGfG(CashbackDetailActivity cashbackDetailActivity, Ref.ObjectRef objectRef, GameOfferDetailModel gameOfferDetailModel, View view) {
        ArrayList arrayList = (ArrayList) objectRef.element;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        cashbackDetailActivity.iKLSkMU1(cashbackDetailActivity, "cashback_offers", "activate_offers_clicked", arrayList, "/cashback-landing", "cashback");
        String str = gameOfferDetailModel.mGameId;
        if (str != null && str.length() > 0) {
            cashbackDetailActivity.gameId = gameOfferDetailModel.mGameId;
        }
        String str2 = gameOfferDetailModel.mGameId;
        if (str2 != null && str2.length() > 0) {
            cashbackDetailActivity.campaignId = gameOfferDetailModel.mCampaignId;
        }
        GameCampainViewModel gameCampainViewModel = cashbackDetailActivity.mViewModel;
        if (gameCampainViewModel != null) {
            gameCampainViewModel.wsnPLH(true);
        }
    }

    public static final Unit rNBr2J6(CashbackDetailActivity cashbackDetailActivity) {
        cashbackDetailActivity.finish();
        return Unit.INSTANCE;
    }

    public static final void tEbMphw(CashbackDetailActivity cashbackDetailActivity, GameOfferDetailModel gameOfferDetailModel) {
        if (gameOfferDetailModel != null) {
            GameCampainViewModel gameCampainViewModel = cashbackDetailActivity.mViewModel;
            if (gameCampainViewModel != null) {
                String tnc = gameOfferDetailModel.tnc;
                Intrinsics.checkNotNullExpressionValue(tnc, "tnc");
                gameCampainViewModel.t6NhO2(tnc);
            }
            cashbackDetailActivity.gWHlGdCk(gameOfferDetailModel);
        }
    }

    public static final void tsE7SX(final CashbackDetailActivity cashbackDetailActivity, NetworkCustomError networkCustomError) {
        ShimmerFrameLayout shimmerFrameLayout = cashbackDetailActivity.tncShimmerLayout;
        ShimmerFrameLayout shimmerFrameLayout2 = null;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncShimmerLayout");
            shimmerFrameLayout = null;
        }
        shimmerFrameLayout.mTWLV();
        ShimmerFrameLayout shimmerFrameLayout3 = cashbackDetailActivity.tncShimmerLayout;
        if (shimmerFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncShimmerLayout");
        } else {
            shimmerFrameLayout2 = shimmerFrameLayout3;
        }
        shimmerFrameLayout2.setVisibility(8);
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Intrinsics.checkNotNull(networkCustomError);
        companion.qCP0O(networkCustomError, cashbackDetailActivity, Boolean.FALSE, new Function0() { // from class: net.one97.paytm.v2.features.offerdetail.ui.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CashbackDetailActivity.rNBr2J6(this.njNibPNp);
            }
        });
    }

    public static final void unpHX(CashbackDetailActivity cashbackDetailActivity, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Zp.RFQ3AA8.GU39Hcg.MY3jR mY3jR = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a;
        TextView textView = null;
        if (Intrinsics.areEqual(it2, mY3jR.eszJ2B0a())) {
            LottieAnimationView lottieAnimationView = cashbackDetailActivity.activateLoader;
            if (lottieAnimationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activateLoader");
                lottieAnimationView = null;
            }
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
            if (cashbackDetailActivity.ctaBtn == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaBtn");
            }
            TextView textView2 = cashbackDetailActivity.ctaBtn;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaBtn");
            } else {
                textView = textView2;
            }
            textView.setVisibility(4);
            return;
        }
        if (Intrinsics.areEqual(it2, mY3jR.oZ7qYn())) {
            net.one97.paytm.vipcashback.utils.LksRT6.eszJ2B0a.eLbhX59K(true);
            LottieAnimationView lottieAnimationView2 = cashbackDetailActivity.activateLoader;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activateLoader");
                lottieAnimationView2 = null;
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView2);
            cashbackDetailActivity.activated = true;
            new net.one97.paytm.vipcashback.helper.H8UuVVi().rtsRj(null, CommonUtility.eszJ2B0a.rrOpSI(), null, cashbackDetailActivity);
            return;
        }
        if (Intrinsics.areEqual(it2, mY3jR.rjljd6i())) {
            LottieAnimationView lottieAnimationView3 = cashbackDetailActivity.activateLoader;
            if (lottieAnimationView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activateLoader");
                lottieAnimationView3 = null;
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView3);
            TextView textView3 = cashbackDetailActivity.ctaBtn;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaBtn");
            } else {
                textView = textView3;
            }
            textView.setVisibility(0);
        }
    }

    public static final void vzUOf(CashbackDetailActivity cashbackDetailActivity, String str) {
        ShimmerFrameLayout shimmerFrameLayout = cashbackDetailActivity.tncShimmerLayout;
        TextView textView = null;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncShimmerLayout");
            shimmerFrameLayout = null;
        }
        shimmerFrameLayout.mTWLV();
        ShimmerFrameLayout shimmerFrameLayout2 = cashbackDetailActivity.tncShimmerLayout;
        if (shimmerFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncShimmerLayout");
            shimmerFrameLayout2 = null;
        }
        shimmerFrameLayout2.setVisibility(8);
        TextView textView2 = cashbackDetailActivity.tncText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncText");
            textView2 = null;
        }
        textView2.setText(Html.fromHtml(str, 63));
        TextView textView3 = cashbackDetailActivity.tncText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncText");
        } else {
            textView = textView3;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void xDFeab8G(CashbackDetailActivity cashbackDetailActivity, Ref.ObjectRef objectRef, GameOfferDetailModel gameOfferDetailModel, View view) {
        ArrayList arrayList = (ArrayList) objectRef.element;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        cashbackDetailActivity.iKLSkMU1(cashbackDetailActivity, "cashback_offers", "transaction_cta_clicked", arrayList, "/cashback-landing", "cashback");
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(cashbackDetailActivity, gameOfferDetailModel.ctaLink);
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.activated) {
            super.onBackPressed();
            finish();
            return;
        }
        GameCampainViewModel gameCampainViewModel = this.mViewModel;
        androidx.lifecycle.ZKBAd zKBAdUeK9oLv = gameCampainViewModel != null ? gameCampainViewModel.ueK9oLv() : null;
        if (zKBAdUeK9oLv != null) {
            zKBAdUeK9oLv.observe(this, new MY3jR(zKBAdUeK9oLv, this));
        }
    }

    @Override // net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        nimiGA(Kc.RFQ3AA8.color_002d90);
        setContentView(Mp.GU39Hcg.activity_cashback_offer_detail);
        initUI();
        ImageView imageView = this.backArrow;
        ShimmerFrameLayout shimmerFrameLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrow");
            imageView = null;
        }
        ImageView imageView2 = this.backArrow;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backArrow");
            imageView2 = null;
        }
        imageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(imageView2.getContext(), Mp.LNd998w.color_1d252d));
        ShimmerFrameLayout shimmerFrameLayout2 = this.tncShimmerLayout;
        if (shimmerFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncShimmerLayout");
        } else {
            shimmerFrameLayout = shimmerFrameLayout2;
        }
        shimmerFrameLayout.yxejkub();
        jac3rpKK();
        getData();
    }
}
