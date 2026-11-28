package net.one97.paytm.vipcashback.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.utility.RoboTextView;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseMyOfferModal;
import net.one97.paytm.common.entity.vipcashback.CashbackDeeplinkItem;
import net.one97.paytm.common.entity.vipcashback.CashbackStageItem;
import net.one97.paytm.common.entity.vipcashback.VIPCashBackOffer;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.view.CircularImageViewCashback;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00102¨\u00066"}, d2 = {"Lnet/one97/paytm/vipcashback/activity/CashbackAdditionalOfferActivity;", "Lnet/one97/paytm/vipcashback/activity/AJRCashBackBaseActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "showProgress", "zPJpxWz", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "showViews", "tEbMphw", "(Z)V", "Lnet/one97/paytm/common/entity/vipcashback/CashbackStageItem;", "cashbackStageItem", "unpHX", "(Lnet/one97/paytm/common/entity/vipcashback/CashbackStageItem;)V", "", SDKConstants.OFFER_ID, "c7YX1WU9", "(Ljava/lang/String;)V", "xINpNt2d", "Z", "showOfferDetailOnBack", "Lnet/one97/paytm/common/entity/vipcashback/VIPCashBackOffer;", "fdmP9GD", "Lnet/one97/paytm/common/entity/vipcashback/VIPCashBackOffer;", "mOffer", "", "vskcqLTQ", "I", "mTxnNumber", "Landroidx/appcompat/widget/AppCompatImageView;", "pz7TsV", "Landroidx/appcompat/widget/AppCompatImageView;", "imgCopy", "Lcom/paytm/utility/RoboTextView;", "dNE3s", "Lcom/paytm/utility/RoboTextView;", "txtPromoCode", "i2VlO", "txtValidity", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CashbackAdditionalOfferActivity extends AJRCashBackBaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public RoboTextView txtPromoCode;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public VIPCashBackOffer mOffer;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public RoboTextView txtValidity;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public AppCompatImageView imgCopy;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int mTxnNumber = -1;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean showOfferDetailOnBack;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public MY3jR() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel p10, NetworkCustomError p11) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            Intrinsics.checkNotNullParameter(p11, "p2");
            CashbackAdditionalOfferActivity.this.gmzPK(p11);
            CashbackAdditionalOfferActivity.this.zPJpxWz();
        }

        /* JADX WARN: Code restructure failed: missing block: B:74:0x0112, code lost:
        
            if (r1.equals(r0) != false) goto L75;
         */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onApiSuccess(com.paytm.network.model.IJRPaytmDataModel r6) {
            /*
                Method dump skipped, instruction units count: 348
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.vipcashback.activity.CashbackAdditionalOfferActivity.MY3jR.onApiSuccess(com.paytm.network.model.IJRPaytmDataModel):void");
        }
    }

    public static final void jac3rpKK(CashbackAdditionalOfferActivity cashbackAdditionalOfferActivity, p411nc.GU39Hcg gU39Hcg, View view) {
        CommonMethods.eszJ2B0a.wzitIAJ8(cashbackAdditionalOfferActivity, cashbackAdditionalOfferActivity.getString(Mp.HicDZW.offer_tnc), gU39Hcg.getDealTerms());
    }

    private final void showProgress() {
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a((LottieAnimationView) findViewById(Mp.W7Cnq5.loader));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zPJpxWz() {
        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) findViewById(Mp.W7Cnq5.loader));
    }

    public final void c7YX1WU9(String offerId) {
        String str = Tp.N1vNRFSd.eszJ2B0a.eLbhX59K() + "/" + offerId;
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = companion.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str).setRequestHeaders(companion.gOqrBax()).setModel(new CashBackBaseMyOfferModal()).setScreenName(getAi.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String()).setPaytmCommonApiListener(new MY3jR()).build();
        if (p497q7.Lx1jI.eGN7m5(this)) {
            showProgress();
            cJRCommonNetworkCallBuild.performNetworkRequest();
        } else {
            Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
            xINpNt2d(cJRCommonNetworkCallBuild);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.showOfferDetailOnBack || this.mOffer == null) {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        RoboTextView roboTextView = null;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = Mp.W7Cnq5.imgCopy;
        if (numValueOf == null || numValueOf.intValue() != i10) {
            int i11 = Mp.W7Cnq5.txtPromoCode;
            if (numValueOf == null || numValueOf.intValue() != i11) {
                return;
            }
        }
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        RoboTextView roboTextView2 = this.txtPromoCode;
        if (roboTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("txtPromoCode");
        } else {
            roboTextView = roboTextView2;
        }
        CommonMethods.Companion.mK94T(companion, this, new Regex("\\s").replace(roboTextView.getText().toString(), ""), false, 4, null);
    }

    @Override // net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(Mp.GU39Hcg.activity_cashback_additional_offer);
        this.imgCopy = (AppCompatImageView) findViewById(Mp.W7Cnq5.imgCopy);
        this.txtPromoCode = (RoboTextView) findViewById(Mp.W7Cnq5.txtPromoCode);
        this.txtValidity = (RoboTextView) findViewById(Mp.W7Cnq5.txtValidity);
        AppCompatImageView appCompatImageView = this.imgCopy;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imgCopy");
            appCompatImageView = null;
        }
        AppCompatImageView appCompatImageView2 = this.imgCopy;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imgCopy");
            appCompatImageView2 = null;
        }
        appCompatImageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(appCompatImageView2.getContext(), Mp.LNd998w.color_222222));
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.f4bPf("");
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.sMxPLer(true);
        }
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra(p497q7.SFMiYa.CASHBACK_OFFER_ID) : null;
        Intent intent2 = getIntent();
        this.mTxnNumber = intent2 != null ? intent2.getIntExtra("txnnumber", -1) : -1;
        CashbackDeeplinkItem cashbackDeeplinkItem = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getCashbackDeeplinkItem((IJRDataModel) getIntent().getSerializableExtra("extra_home_data"));
        if (TextUtils.isEmpty(stringExtra) && cashbackDeeplinkItem != null) {
            stringExtra = cashbackDeeplinkItem.getCashbackOfferId();
            this.mTxnNumber = cashbackDeeplinkItem.getCashbackTxnNo().intValue();
        }
        if (TextUtils.isEmpty(stringExtra)) {
            Serializable serializableExtra = getIntent().getSerializableExtra(p497q7.SFMiYa.CASHBACK_STAGE_ITEM);
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.CashbackStageItem");
            unpHX((CashbackStageItem) serializableExtra);
        } else {
            tEbMphw(false);
            Intrinsics.checkNotNull(stringExtra);
            c7YX1WU9(stringExtra);
        }
        ImageView imageView = (ImageView) findViewById(Mp.W7Cnq5.iv_vector_confetti);
        if (imageView != null) {
            p587t7.MY3jR.eszJ2B0a.eLbhX59K("ic_vector_confetti.webp", imageView, null);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    public final void tEbMphw(boolean showViews) {
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(Mp.W7Cnq5.consLayoutMain);
        CardView cardView = (CardView) findViewById(Mp.W7Cnq5.cardViewDetails);
        RoboTextView roboTextView = (RoboTextView) findViewById(Mp.W7Cnq5.lblViewDetails);
        RoboTextView roboTextView2 = null;
        if (showViews) {
            constraintLayout.setVisibility(0);
            cardView.setVisibility(0);
            RoboTextView roboTextView3 = this.txtValidity;
            if (roboTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("txtValidity");
            } else {
                roboTextView2 = roboTextView3;
            }
            roboTextView2.setVisibility(0);
            roboTextView.setVisibility(0);
            return;
        }
        constraintLayout.setVisibility(8);
        cardView.setVisibility(8);
        RoboTextView roboTextView4 = this.txtValidity;
        if (roboTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("txtValidity");
        } else {
            roboTextView2 = roboTextView4;
        }
        roboTextView2.setVisibility(8);
        roboTextView.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0120  */
    /* JADX WARN: Code duplicated, block: B:59:0x0124  */
    public final void unpHX(CashbackStageItem cashbackStageItem) {
        RoboTextView roboTextView;
        String secretPin;
        String dealCode;
        tEbMphw(true);
        if (cashbackStageItem == null) {
            onBackPressed();
        }
        if ((cashbackStageItem != null ? cashbackStageItem.getCashbackDealData() : null) != null) {
            final p411nc.GU39Hcg cashbackDealData = cashbackStageItem.getCashbackDealData();
            ((RoboTextView) findViewById(Mp.W7Cnq5.txtTitle)).setText(cashbackDealData.getDealText());
            CircularImageViewCashback circularImageViewCashback = (CircularImageViewCashback) findViewById(Mp.W7Cnq5.imgVoucher);
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            Intrinsics.checkNotNull(circularImageViewCashback);
            companion.cSo0B(this, circularImageViewCashback, true, cashbackDealData.getDealIcon());
            circularImageViewCashback.setCircularBorder(true);
            AppCompatImageView appCompatImageView = this.imgCopy;
            if (appCompatImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imgCopy");
                appCompatImageView = null;
            }
            appCompatImageView.setOnClickListener(this);
            RoboTextView roboTextView2 = this.txtPromoCode;
            if (roboTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("txtPromoCode");
                roboTextView2 = null;
            }
            roboTextView2.setOnClickListener(this);
            if (!TextUtils.isEmpty(cashbackDealData.getDealCode()) && (dealCode = cashbackDealData.getDealCode()) != null && StringsKt.equals(dealCode, "No Coupon code Required", true)) {
                RoboTextView roboTextView3 = this.txtPromoCode;
                if (roboTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txtPromoCode");
                    roboTextView3 = null;
                }
                roboTextView3.setText(cashbackDealData.getDealCode());
                AppCompatImageView appCompatImageView2 = this.imgCopy;
                if (appCompatImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imgCopy");
                    appCompatImageView2 = null;
                }
                appCompatImageView2.setVisibility(8);
                AppCompatImageView appCompatImageView3 = this.imgCopy;
                if (appCompatImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imgCopy");
                    appCompatImageView3 = null;
                }
                appCompatImageView3.setOnClickListener(null);
                RoboTextView roboTextView4 = this.txtPromoCode;
                if (roboTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txtPromoCode");
                    roboTextView4 = null;
                }
                roboTextView4.setOnClickListener(null);
            } else if (TextUtils.isEmpty(cashbackDealData.getDealCode())) {
                RoboTextView roboTextView5 = this.txtPromoCode;
                if (roboTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txtPromoCode");
                    roboTextView5 = null;
                }
                roboTextView5.setVisibility(8);
            } else {
                RoboTextView roboTextView6 = this.txtPromoCode;
                if (roboTextView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txtPromoCode");
                    roboTextView6 = null;
                }
                roboTextView6.setText(cashbackDealData.getDealCode());
            }
            ((TextView) findViewById(Mp.W7Cnq5.tv_voucher_decription)).setText(cashbackDealData.getDealUsageText());
            String dealValidFrom = cashbackDealData.getDealValidFrom();
            Intrinsics.checkNotNullExpressionValue(dealValidFrom, "getDealValidFrom(...)");
            String strD3penA = companion.d3penA(dealValidFrom, "dd/MM/yyyy", "dd MMM yyyy");
            String dealExpiry = cashbackDealData.getDealExpiry();
            if (dealExpiry == null) {
                roboTextView = this.txtValidity;
                if (roboTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("txtValidity");
                    roboTextView = null;
                }
                roboTextView.setText(getString(Mp.HicDZW.offer_validity_from_date, strD3penA));
            } else {
                if (!(dealExpiry.length() == 0)) {
                    String dealExpiry2 = cashbackDealData.getDealExpiry();
                    Intrinsics.checkNotNullExpressionValue(dealExpiry2, "getDealExpiry(...)");
                    String strD3penA2 = companion.d3penA(dealExpiry2, "dd/MM/yyyy", "dd MMM yyyy");
                    RoboTextView roboTextView7 = this.txtValidity;
                    if (roboTextView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("txtValidity");
                        roboTextView7 = null;
                    }
                    roboTextView7.setText(getString(Mp.HicDZW.offer_validity_from, strD3penA, strD3penA2));
                } else {
                    roboTextView = this.txtValidity;
                    if (roboTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("txtValidity");
                        roboTextView = null;
                    }
                    roboTextView.setText(getString(Mp.HicDZW.offer_validity_from_date, strD3penA));
                }
            }
            ((RoboTextView) findViewById(Mp.W7Cnq5.lblViewDetails)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.activity.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CashbackAdditionalOfferActivity.jac3rpKK(this.njNibPNp, cashbackDealData, view);
                }
            });
            p411nc.GU39Hcg cashbackDealData2 = cashbackStageItem.getCashbackDealData();
            if (cashbackDealData2 == null || (secretPin = cashbackDealData2.getSecretPin()) == null) {
                return;
            }
            if (!(secretPin.length() == 0)) {
                findViewById(Mp.W7Cnq5.divider).setVisibility(0);
                RoboTextView roboTextView8 = (RoboTextView) findViewById(Mp.W7Cnq5.pinNumber);
                roboTextView8.setVisibility(0);
                String string = getString(Mp.HicDZW.deal_pin);
                p411nc.GU39Hcg cashbackDealData3 = cashbackStageItem.getCashbackDealData();
                roboTextView8.setText(string + " " + (cashbackDealData3 != null ? cashbackDealData3.getSecretPin() : null));
            }
        }
    }
}
