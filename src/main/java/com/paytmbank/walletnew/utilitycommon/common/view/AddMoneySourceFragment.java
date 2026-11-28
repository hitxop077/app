package com.paytmbank.walletnew.utilitycommon.common.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.paymentsBank.utils.DeeplinkManager;
import com.paytmbank.walletnew.AfGFIA;
import com.paytmbank.walletnew.Ak77mr0Z;
import com.paytmbank.walletnew.BlLMP4ep;
import com.paytmbank.walletnew.EAJDrZif;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.JL24N4;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.MkXy0K3;
import com.paytmbank.walletnew.N5eB4Pb;
import com.paytmbank.walletnew.Ojk7cd;
import com.paytmbank.walletnew.P79vkN;
import com.paytmbank.walletnew.QKCGraM;
import com.paytmbank.walletnew.SQB1Upd;
import com.paytmbank.walletnew.U2;
import com.paytmbank.walletnew.UEMbFFg;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VX4rr;
import com.paytmbank.walletnew.Vaeqw;
import com.paytmbank.walletnew.VvllXs;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.XVd5q;
import com.paytmbank.walletnew.Xz7dCg;
import com.paytmbank.walletnew.YPuLKyXn;
import com.paytmbank.walletnew.YjkkZ6uJ;
import com.paytmbank.walletnew.ZbNvtLI;
import com.paytmbank.walletnew.coreModel.PBRechargeCart;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CustomAmountTextInputEditText;
import com.paytmbank.walletnew.utilitycommon.NearbyPoints;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse;
import com.paytmbank.walletnew.utilitycommon.d;
import com.paytmbank.walletnew.walletaddmoney.addmoneysource.wallet.view.SourceWalletFragment;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.view.NearByAddMoneyActivity;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AddMoneySourceFragment extends p562sd.HicDZW implements SQB1Upd, XVd5q {
    public static final long ANIMATION_TIME = 350;
    public static final String EXTRAS_TAB_NEARBY = "showTab";
    private ImageView bankMotifIV;
    private QKCGraM customWalletLoaderDialog;
    private RelativeLayout editTextLayout;
    private int editTextLayoutTopMargin;
    private boolean isBackAlreadyPressed;
    private LinearLayout mAccountLayout;
    private TextView mAccountNumber;
    private WalletRoboTextView mAddMoneyFromTV;
    private ScaleAnimation mAddMoneyFromTvInVisibiliyAnimation;
    private ScaleAnimation mAddMoneyFromTvVisibiliyAnimation;
    private EditText mAmountEt;
    private RelativeLayout mAmountLayout;
    private TextView mAvailableBalanceTv;
    private ImageView mBankIcon;
    private ScaleAnimation mBankIconInVisibilityAnimation;
    private ScaleAnimation mBankIconVisibilityAnimation;
    private int mDestinationPaymentPoint;
    private TextView mHaveAPromoCodeTv;
    private LottieAnimationView mListLoader;
    private LinearLayoutManager mLlManager;
    private LinearLayout mLytPromoCodeApplied;
    private TranslateAnimation mNonEditableAmountInVisibilityAnimation;
    private TranslateAnimation mNonEditableAmountVisibilityAnimation;
    private ViewGroup mOpenCardLayout;
    public VvllXs mPresenter;
    private ProgressDialog mProgressDialog;
    private P79vkN mPromoCodeDialog;
    private String mPromoCodeFromEditText;
    private TextView mPromoCodeLabelTv;
    private RelativeLayout mRlPromoCode;
    private TextView mRupeeSymbolBesideAmount;
    private boolean mSetResultAndDestroy;
    private ScaleAnimation mSourceCardInvisiblityAnimation;
    private ScaleAnimation mSourceCardVisiblityAnimation;
    private TextView mTextViewIFSC;
    private TextView mTitle;
    private TextView mTvCashPointText;
    private TextView mTvErrorMsg;
    private String mVerifiedPromoCode;
    private View mView;
    private ImageView mcollapse;
    private TextView nonEditableAmountTv;
    private TextView nonEditableTitleTv;
    private AppCompatImageView openItemHeaderIcon;
    private ViewGroup openItemHeaderLayout;
    private TextView openItemHeaderSubTitle;
    private TextView openItemHeaderTitle;
    private NestedScrollView scrollView;
    private RecyclerView sourceCardRV;
    private N5eB4Pb sourceCardsAdapter;
    private TextView toolbarSubtitle;
    private TextView toolbarTitle;
    private int totalTopLayoutheight = 0;
    private final BroadcastReceiver reciever = new k();

    /* JADX INFO: compiled from: Obfuscated */
    public class AXWzg4r implements View.OnClickListener {
        public AXWzg4r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddMoneySourceFragment.this.requestPermissions();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS implements View.OnClickListener {
        public final /* synthetic */ p497q7.JmXmcSi njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public Bv3FS(p497q7.JmXmcSi jmXmcSi, String str) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.dismiss();
            AddMoneyListenerProvider.getAddMoneyListener().checkDeepLinking(AddMoneySourceFragment.this.getActivity(), this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ int eLbhX59K;
        public final /* synthetic */ View eszJ2B0a;

        public GU39Hcg(View view, int i10, int i11) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ViewGroup.LayoutParams layoutParams = this.eszJ2B0a.getLayoutParams();
            layoutParams.height = iIntValue;
            this.eszJ2B0a.setLayoutParams(layoutParams);
            int i10 = iIntValue - this.aXYSYCVY;
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) AddMoneySourceFragment.this.mAmountLayout.getLayoutParams();
            layoutParams2.topMargin = this.eLbhX59K + ((int) (((double) i10) * 1.5d));
            AddMoneySourceFragment.this.mAmountLayout.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Gyx10a implements DialogInterface.OnClickListener {
        public Gyx10a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AddMoneySourceFragment addMoneySourceFragment = AddMoneySourceFragment.this;
            addMoneySourceFragment.mVerifiedPromoCode = null;
            addMoneySourceFragment.setApplyPromoLayout(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class H8UuVVi implements View.OnClickListener {
        public H8UuVVi() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddMoneySourceFragment.this.popUpPromoCodeClearDialog();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Jg4Z0Io9 implements View.OnClickListener {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Xz7dCg {
            public MY3jR() {
            }

            @Override // com.paytmbank.walletnew.Xz7dCg
            public void onApplyPromoCodeClick(String str) {
                AddMoneySourceFragment addMoneySourceFragment = AddMoneySourceFragment.this;
                addMoneySourceFragment.mPromoCodeFromEditText = str;
                addMoneySourceFragment.mPresenter.k();
            }
        }

        public Jg4Z0Io9() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextUtils.isEmpty(AddMoneySourceFragment.this.getUserAmount())) {
                AddMoneySourceFragment.this.showEditTextError(YjkkZ6uJ.VALID_AMOUNT);
                return;
            }
            String string = AddMoneySourceFragment.this.getActivity().getString(KOcix7AQ.apply_promo_code);
            AddMoneySourceFragment.this.mPromoCodeDialog = new P79vkN(AddMoneySourceFragment.this.getActivity(), string, AddMoneySourceFragment.this.getActivity().getString(KOcix7AQ.apply), new MY3jR());
            AddMoneySourceFragment.this.mPromoCodeDialog.setCanceledOnTouchOutside(true);
            AddMoneySourceFragment.this.mPromoCodeDialog.show();
            AddMoneySourceFragment.this.mPromoCodeDialog.qLLw0g();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JmXmcSi implements View.OnClickListener {
        public JmXmcSi() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AddMoneySourceFragment.this.mTextViewIFSC.getVisibility() == 0) {
                AddMoneySourceFragment.this.setBankNameForArrowDownClick();
            } else {
                AddMoneySourceFragment.this.setBankNameForArrowUpClick();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LksRT6 implements NestedScrollView.N1vNRFSd {
        public LksRT6() {
        }

        @Override // androidx.core.widget.NestedScrollView.N1vNRFSd
        public void eszJ2B0a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
            int height = AddMoneySourceFragment.this.editTextLayout.getHeight();
            AddMoneySourceFragment addMoneySourceFragment = AddMoneySourceFragment.this;
            if (height + addMoneySourceFragment.editTextLayoutTopMargin >= i11) {
                addMoneySourceFragment.toolbarSubtitle.setVisibility(8);
                AddMoneySourceFragment.this.toolbarTitle.setVisibility(8);
            } else if (addMoneySourceFragment.toolbarSubtitle.getVisibility() == 8) {
                AddMoneySourceFragment.this.toolbarSubtitle.setVisibility(0);
                AddMoneySourceFragment.this.toolbarTitle.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ View eszJ2B0a;

        public N1vNRFSd(View view) {
            this.eszJ2B0a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ViewGroup.LayoutParams layoutParams = this.eszJ2B0a.getLayoutParams();
            layoutParams.height = iIntValue;
            this.eszJ2B0a.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class O5Z56VT6 extends com.paytm.utility.permission.JQAVH {
        public O5Z56VT6() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            AddMoneySourceFragment.this.sendPulseEventForLocationPermission(false);
            Toast.makeText(AddMoneySourceFragment.this.requireContext().getApplicationContext(), "Please go to setting and enable the location permission", 0).show();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            AddMoneySourceFragment.this.sendPulseEventForLocationPermission(true);
            AddMoneySourceFragment.this.openNearbyCashActivity();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa implements Runnable {
        public final /* synthetic */ int njNibPNp;

        public SFMiYa(int i10) {
            this.njNibPNp = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            View childAt = AddMoneySourceFragment.this.sourceCardRV.getLayoutManager().getChildAt(this.njNibPNp);
            if (childAt != null) {
                ObjectAnimator.ofInt(AddMoneySourceFragment.this.scrollView, "scrollY", childAt.getBottom()).setDuration(500L).start();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class U080F implements DialogInterface.OnClickListener {
        public U080F() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (AddMoneySourceFragment.this.getActivity() != null) {
                d dVar = d.eszJ2B0a;
                dVar.oZ7qYn(dVar.rtsRj(), AddMoneySourceFragment.this.getActivity());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VI3TfJlk implements DialogInterface.OnClickListener {
        public VI3TfJlk() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (AddMoneySourceFragment.this.getActivity() == null) {
                AddMoneySourceFragment.this.getActivity().isFinishing();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy implements View.OnClickListener {
        public VVpVRy() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddMoneySourceFragment.this.onBackPressed();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XR9Xco implements View.OnClickListener {
        public XR9Xco() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddMoneySourceFragment.this.showPromoDescription();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ View aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public XbU7b(int i10, View view) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            valueAnimator.getAnimatedFraction();
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            int i10 = this.eszJ2B0a - ((int) ((AddMoneySourceFragment.this.totalTopLayoutheight - iIntValue) * 1.5f));
            ViewGroup.LayoutParams layoutParams = this.aXYSYCVY.getLayoutParams();
            layoutParams.height = iIntValue;
            this.aXYSYCVY.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) AddMoneySourceFragment.this.mAmountLayout.getLayoutParams();
            layoutParams2.topMargin = i10;
            AddMoneySourceFragment.this.mAmountLayout.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class k extends BroadcastReceiver {
        public k() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            VvllXs vvllXs;
            if (intent.getAction().equalsIgnoreCase(AddMoneyConstants.ACTION_DC_BUTTON_CLICKED)) {
                AddMoneySourceFragment.this.hideErrorTextIfAmountEntered();
                if (intent.getBooleanExtra(AddMoneyConstants.EXTRA_NEW_CARD, false)) {
                    AddMoneySourceFragment.this.openItemHeaderSubTitle.setText(KOcix7AQ.uam_enter_dc_detail);
                    return;
                } else {
                    AddMoneySourceFragment.this.openItemHeaderSubTitle.setText(KOcix7AQ.uam_sel_saved_card_add_money);
                    return;
                }
            }
            if (intent.getAction().equalsIgnoreCase(AddMoneyConstants.ACTION_PAYMENT_ITEM_SELECTED)) {
                int intExtra = intent.getIntExtra(AddMoneyConstants.EXTRA_PAYMENT_ITEM_TYPE, -1);
                if (intExtra == Ojk7cd.NO_CARD.b() && (vvllXs = AddMoneySourceFragment.this.mPresenter) != null) {
                    vvllXs.o();
                }
                if (intExtra == Ojk7cd.OTHER_BANKS.b()) {
                    AddMoneySourceFragment.this.hideErrorTextIfAmountEntered();
                    return;
                }
                return;
            }
            if (intent.getAction().equals(AddMoneyConstants.ACTION_PAYMENT_ITEM_VALIDATE_SELECTION)) {
                int intExtra2 = intent.getIntExtra(AddMoneyConstants.EXTRA_PAYMENT_ITEM_TYPE, -1);
                if (intExtra2 == Ojk7cd.PAYMENT_ITEM_TYPE_UPI.b() || intExtra2 == Ojk7cd.PAYMENT_ITEM_TYPE_DC.b() || intExtra2 == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
                    AddMoneySourceFragment.this.hideErrorTextIfAmountEntered();
                    AddMoneySourceFragment.this.mPresenter.yxejkub(intExtra2);
                }
            }
        }
    }

    private void animateOpenView(int i10, int i11) {
        if (i10 <= i11) {
            expand(this.mOpenCardLayout);
        } else {
            collapse(this.mOpenCardLayout);
        }
    }

    private void animateTopViewParentLayout(boolean z10) {
        View viewFindViewById = findViewById(IN53Wicu.editTextLayout);
        View viewFindViewById2 = findViewById(IN53Wicu.rootLayout);
        if (!z10) {
            int height = viewFindViewById.getHeight();
            int i10 = ((RelativeLayout.LayoutParams) this.mAmountLayout.getLayoutParams()).topMargin;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, ((int) getResources().getDimension(BlLMP4ep.dimen_60dp)) + height);
            valueAnimatorOfInt.addUpdateListener(new GU39Hcg(viewFindViewById, height, i10));
            valueAnimatorOfInt.addListener(new HicDZW());
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.bankMotifIV, "alpha", 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mTitle, "alpha", 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.nonEditableTitleTv, "alpha", 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat);
            animatorSet.setDuration(350L);
            animatorSet.start();
            Resources resources = getResources();
            int i11 = GOEop.white;
            setStatusBarColor(resources.getColor(i11));
            viewFindViewById2.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getActivity(), i11));
            return;
        }
        int dimension = (int) getResources().getDimension(BlLMP4ep.dimen_0dp);
        getResources().getDimension(BlLMP4ep.dimen_40dp);
        int i12 = this.totalTopLayoutheight;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i12, i12 - ((int) getResources().getDimension(BlLMP4ep.dimen_60dp)));
        valueAnimatorOfInt2.addUpdateListener(new XbU7b(dimension, viewFindViewById));
        valueAnimatorOfInt2.addListener(new W7Cnq5());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.bankMotifIV, "alpha", 0.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.mTitle, "alpha", 0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.nonEditableTitleTv, "alpha", 1.0f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(valueAnimatorOfInt2, objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat4);
        animatorSet2.setDuration(350L);
        animatorSet2.start();
        Resources resources2 = getResources();
        int i13 = GOEop.color_f3f7f8;
        setStatusBarColor(resources2.getColor(i13));
        viewFindViewById2.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getActivity(), i13));
    }

    private void checkErrorShowingPossible(String str) {
        if (this.mAmountEt.getVisibility() == 0) {
            this.mTvErrorMsg.setText(str);
            this.mTvErrorMsg.setVisibility(0);
            this.mAmountEt.requestFocus();
        } else {
            onBackPressed();
            this.mTvErrorMsg.setText(str);
            this.mTvErrorMsg.setVisibility(0);
            this.mAmountEt.requestFocus();
        }
        this.scrollView.scrollTo(0, 0);
    }

    private void collapse(View view) {
        ValueAnimator valueAnimatorSlideAnimator = slideAnimator(view.getHeight(), 0, view);
        valueAnimatorSlideAnimator.addListener(new LNd998w());
        valueAnimatorSlideAnimator.start();
    }

    private void expand(View view) {
        view.setVisibility(0);
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        ValueAnimator valueAnimatorSlideAnimator = slideAnimator(0, view.getMeasuredHeight(), view);
        valueAnimatorSlideAnimator.addListener(new RFQ3AA8());
        valueAnimatorSlideAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View findViewById(int i10) {
        return this.mView.findViewById(i10);
    }

    public static AddMoneySourceFragment getInstance(int i10) {
        AddMoneySourceFragment addMoneySourceFragment = new AddMoneySourceFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("destinationAddMoney", i10);
        addMoneySourceFragment.setArguments(bundle);
        return addMoneySourceFragment;
    }

    private void handlePromocodeLayout() {
        if (this.mDestinationPaymentPoint == UEMbFFg.TO_WALLET.b()) {
            this.mRlPromoCode.setVisibility(0);
        }
        TextView textView = (TextView) findViewById(IN53Wicu.uam_have_a_promo_code_tv);
        this.mHaveAPromoCodeTv = textView;
        textView.setOnClickListener(new Jg4Z0Io9());
        this.mPromoCodeLabelTv = (TextView) findViewById(IN53Wicu.uam_promo_code_label_tv);
        this.mPromoCodeLabelTv.setMaxWidth(p497q7.Lx1jI.yRR2N(getActivity()) * 6);
        this.mPromoCodeLabelTv.setOnClickListener(new XR9Xco());
        findViewById(IN53Wicu.uam_promo_code_clear_iv).setOnClickListener(new H8UuVVi());
    }

    private void handleToolbarButton() {
        findViewById(IN53Wicu.payments_bank_info_btn_close).setOnClickListener(new VVpVRy());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideErrorTextIfAmountEntered() {
        if (TextUtils.isEmpty(getUserAmount())) {
            return;
        }
        this.mTvErrorMsg.setText("");
        this.mTvErrorMsg.setVisibility(4);
    }

    private void initScrollView() {
        NestedScrollView nestedScrollView = (NestedScrollView) findViewById(IN53Wicu.scrollview);
        this.scrollView = nestedScrollView;
        nestedScrollView.setOnScrollChangeListener(new LksRT6());
    }

    private void initTitles() {
        if (this.mDestinationPaymentPoint != UEMbFFg.TO_WALLET.b()) {
            if (this.mDestinationPaymentPoint == UEMbFFg.TO_PAYTM_BANK.b()) {
                this.nonEditableTitleTv.setText(KOcix7AQ.uam_ppb_add_money_title_non_edit);
                this.toolbarTitle.setText(KOcix7AQ.uam_toolbar_title_ppb_new);
                this.mBankIcon.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_ppb_header_icon));
                return;
            }
            return;
        }
        TextView textView = this.nonEditableTitleTv;
        int i10 = KOcix7AQ.uam_toolbar_title_wallet;
        textView.setText(i10);
        this.mTitle.setText(i10);
        this.toolbarTitle.setText(i10);
        this.mBankIcon.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_wallet_source_list_icon));
    }

    private void initValues() {
        String string = getArguments().getString("Amount");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.mAmountEt.setText(string.replace(".00", "").replace(".0", ""));
        EditText editText = this.mAmountEt;
        editText.setSelection(editText.getText().length());
    }

    private void initView() {
        TextView textView = (TextView) findViewById(IN53Wicu.tv_add_cash_wallet);
        this.mTvCashPointText = textView;
        textView.setOnClickListener(new AXWzg4r());
        if (this.mDestinationPaymentPoint == UEMbFFg.TO_PAYTM_BANK.b()) {
            this.mTvCashPointText.setText(getString(KOcix7AQ.uam_ppb_cash_point_text));
        }
        this.mcollapse = (ImageView) findViewById(IN53Wicu.img_collapse);
        this.mAccountLayout = (LinearLayout) findViewById(IN53Wicu.acc_ly);
        this.mAccountNumber = (TextView) findViewById(IN53Wicu.tv_acc_no);
        this.mTextViewIFSC = (TextView) findViewById(IN53Wicu.tv_ifsc_code);
        this.sourceCardRV = (RecyclerView) findViewById(IN53Wicu.sourceCardRV);
        this.mAccountLayout.setOnClickListener(new JmXmcSi());
        this.sourceCardRV.setNestedScrollingEnabled(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        this.mLlManager = linearLayoutManager;
        this.sourceCardRV.setLayoutManager(linearLayoutManager);
        N5eB4Pb n5eB4Pb = new N5eB4Pb(this, this.mPresenter, this.mDestinationPaymentPoint, this.mSetResultAndDestroy);
        this.sourceCardsAdapter = n5eB4Pb;
        this.sourceCardRV.setAdapter(n5eB4Pb);
        this.nonEditableTitleTv = (TextView) findViewById(IN53Wicu.nonEditableTitleTV);
        this.nonEditableAmountTv = (TextView) findViewById(IN53Wicu.nonEditableAmountTV);
        this.mAmountEt = (EditText) findViewById(IN53Wicu.amount_et);
        this.mTvErrorMsg = (TextView) findViewById(IN53Wicu.tv_error_message);
        this.mRupeeSymbolBesideAmount = (TextView) findViewById(IN53Wicu.rupee_beside_et);
        this.mAmountLayout = (RelativeLayout) findViewById(IN53Wicu.amountEditableLayout);
        this.mBankIcon = (ImageView) findViewById(IN53Wicu.bank_icon);
        this.mAvailableBalanceTv = (TextView) findViewById(IN53Wicu.balanceTv);
        this.mTitle = (TextView) findViewById(IN53Wicu.title);
        this.mOpenCardLayout = (ViewGroup) findViewById(IN53Wicu.open_item_layout);
        this.mAddMoneyFromTV = (WalletRoboTextView) findViewById(IN53Wicu.add_money_from_tv);
        this.mListLoader = (LottieAnimationView) findViewById(IN53Wicu.content_loader);
        this.openItemHeaderLayout = (ViewGroup) findViewById(IN53Wicu.open_item_header);
        this.openItemHeaderIcon = (AppCompatImageView) findViewById(IN53Wicu.open_item_header_icon);
        this.openItemHeaderTitle = (TextView) findViewById(IN53Wicu.open_item_header_title);
        this.openItemHeaderSubTitle = (TextView) findViewById(IN53Wicu.open_item_header_subtitle);
        this.bankMotifIV = (ImageView) findViewById(IN53Wicu.bankMotifIV);
        this.editTextLayout = (RelativeLayout) findViewById(IN53Wicu.editTextLayout);
        this.mRlPromoCode = (RelativeLayout) findViewById(IN53Wicu.rl_uam_promo_code);
        this.toolbarTitle = (TextView) findViewById(IN53Wicu.toolbarTitle);
        this.toolbarSubtitle = (TextView) findViewById(IN53Wicu.toolbarSubTitle);
        this.mLytPromoCodeApplied = (LinearLayout) findViewById(IN53Wicu.lnr_promo_applied);
        this.totalTopLayoutheight = (int) getResources().getDimension(BlLMP4ep.uam_et_layout_height);
        this.editTextLayoutTopMargin = ((LinearLayout.LayoutParams) this.editTextLayout.getLayoutParams()).topMargin;
        initTitles();
        initScrollView();
        handleToolbarButton();
        setAnimations();
        setTextWatcher();
        initValues();
        handlePromocodeLayout();
    }

    private void openDebitCardFragment(boolean z10) {
        U2 u10 = new U2();
        Bundle bundle = new Bundle();
        bundle.putBoolean("destroy_self", this.mSetResultAndDestroy);
        bundle.putDouble("amount", getAmountInDouble());
        bundle.putInt("destinationAddMoney", this.mDestinationPaymentPoint);
        bundle.putString("paymentMode", z10 ? "DEBIT_CARD" : "CREDIT_CARD");
        bundle.putString("mid", getMerchantId());
        u10.setArguments(bundle);
        u10.mEx3H(this);
        getChildFragmentManager().rtsRj().oyaOvpOs(IN53Wicu.open_item_layout, u10).qLLw0g();
    }

    private void openNetBankingFragment() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("destroy_self", this.mSetResultAndDestroy);
        bundle.putInt("destinationAddMoney", this.mDestinationPaymentPoint);
        bundle.putDouble("amount", getAmountInDouble());
        bundle.putString("mid", getMerchantId());
        AfGFIA afGFIA = new AfGFIA();
        afGFIA.setArguments(bundle);
        afGFIA.ekiPo(this);
        getChildFragmentManager().rtsRj().oyaOvpOs(IN53Wicu.open_item_layout, afGFIA).qLLw0g();
    }

    private void openOtherBankFragment() {
        EAJDrZif eAJDrZif = new EAJDrZif();
        Bundle bundle = new Bundle();
        bundle.putBoolean("destroy_self", this.mSetResultAndDestroy);
        Ak77mr0Z.MY3jR mY3jR = Ak77mr0Z.qLLw0g;
        bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_NUMBER, mY3jR.eszJ2B0a().q1ORKN().a());
        bundle.putInt("destinationAddMoney", this.mDestinationPaymentPoint);
        bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_IFSC, mY3jR.eszJ2B0a().q1ORKN().b());
        eAJDrZif.setArguments(bundle);
        eAJDrZif.catQJwg(this);
        getChildFragmentManager().rtsRj().oyaOvpOs(IN53Wicu.open_item_layout, eAJDrZif).qLLw0g();
    }

    private void openPPBFragment() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("destroy_self", this.mSetResultAndDestroy);
        bundle.putInt("destinationAddMoney", this.mDestinationPaymentPoint);
        bundle.putDouble("amount", getAmountInDouble());
        bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_BALANCE, this.mPresenter.d());
        Vaeqw vaeqw = new Vaeqw();
        vaeqw.setArguments(bundle);
        vaeqw.ekiPo(this);
        getChildFragmentManager().rtsRj().oyaOvpOs(IN53Wicu.open_item_layout, vaeqw).qLLw0g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestPermissions() {
        if (com.paytm.utility.permission.VVpVRy.eLbhX59K(requireContext(), "android.permission.ACCESS_FINE_LOCATION")) {
            openNearbyCashActivity();
        } else {
            com.paytm.utility.permission.VVpVRy.osx7Pl0E(requireContext(), "android.permission.ACCESS_FINE_LOCATION", com.paytm.utility.permission.VVpVRy.MY3jR.LOCATION, "add_money", getClass().getName(), "add_money", new O5Z56VT6());
        }
    }

    public static void rotateViewBy180Degrees(ImageView imageView, int i10) {
        imageView.clearAnimation();
        imageView.animate().rotation(i10 == 0 ? 180.0f : 0.0f).setDuration(300L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPulseEventForLocationPermission(boolean z10) {
        HashMap map = new HashMap();
        map.put("app_permissions_and_status", z10 ? "location=true" : "location=false");
        MkXy0K3.dUI84("app_permissions_provided", map, getActivity().getApplicationContext());
    }

    private void sendScreenLoadGaEvent() {
        if (this.mDestinationPaymentPoint == UEMbFFg.TO_WALLET.b()) {
            MkXy0K3.eszJ2B0a(getActivity(), Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY_WALLET);
        }
    }

    private void setAnimations() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 150.0f, 0.0f);
        this.mNonEditableAmountVisibilityAnimation = translateAnimation;
        translateAnimation.setFillAfter(true);
        this.mNonEditableAmountVisibilityAnimation.setDuration(350L);
        this.mNonEditableAmountVisibilityAnimation.setAnimationListener(new MY3jR());
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, -150.0f, 0.0f);
        this.mNonEditableAmountInVisibilityAnimation = translateAnimation2;
        translateAnimation2.setFillAfter(true);
        this.mNonEditableAmountInVisibilityAnimation.setDuration(350L);
        this.mNonEditableAmountInVisibilityAnimation.setAnimationListener(new AAnYcst());
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        this.mBankIconVisibilityAnimation = scaleAnimation;
        scaleAnimation.setDuration(350L);
        this.mBankIconVisibilityAnimation.setFillAfter(true);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.mBankIconInVisibilityAnimation = scaleAnimation2;
        scaleAnimation2.setDuration(350L);
        this.mBankIconInVisibilityAnimation.setFillAfter(true);
        ScaleAnimation scaleAnimation3 = new ScaleAnimation(1.0f, 1.0f, 1.0f, 0.0f);
        this.mSourceCardInvisiblityAnimation = scaleAnimation3;
        scaleAnimation3.setDuration(350L);
        this.mSourceCardInvisiblityAnimation.setFillAfter(true);
        ScaleAnimation scaleAnimation4 = new ScaleAnimation(1.0f, 1.0f, 0.0f, 1.0f);
        this.mSourceCardVisiblityAnimation = scaleAnimation4;
        scaleAnimation4.setDuration(350L);
        this.mSourceCardVisiblityAnimation.setFillAfter(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBankNameForArrowDownClick() {
        this.mTextViewIFSC.setVisibility(8);
        rotateViewBy180Degrees(this.mcollapse, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBankNameForArrowUpClick() {
        this.mTextViewIFSC.setVisibility(0);
        this.mTextViewIFSC.setText(getString(KOcix7AQ.ifsc_ppb));
        rotateViewBy180Degrees(this.mcollapse, 0);
    }

    private void setOpenItemHeader(Ojk7cd ojk7cd) {
        if (ojk7cd == Ojk7cd.NO_CARD) {
            this.openItemHeaderLayout.setVisibility(8);
            return;
        }
        if (ojk7cd == Ojk7cd.BHIM_UPI) {
            int i10 = KOcix7AQ.uam_upi_open_layout_header_sub_title;
            int iG = this.mPresenter.g();
            if (iG == VX4rr.NO_UPI_USER.b()) {
                i10 = KOcix7AQ.uam_open_header_no_upi_user_subtitle;
            } else if (iG == VX4rr.NO_ACCOUNT_LINKED.b()) {
                i10 = KOcix7AQ.uam_open_header_no_acc_linked_subtitle;
            }
            this.openItemHeaderSubTitle.setText(i10);
            this.openItemHeaderSubTitle.setVisibility(0);
            this.openItemHeaderTitle.setText(KOcix7AQ.uam_upi_open_layout_header_title);
            this.openItemHeaderIcon.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_upi_source_list_icon_addmoney));
        } else if (ojk7cd == Ojk7cd.DEBIT_CARD) {
            this.openItemHeaderSubTitle.setText("");
            this.openItemHeaderTitle.setText(KOcix7AQ.uam_dc_open_layout_header_title);
            this.openItemHeaderSubTitle.setVisibility(0);
            this.openItemHeaderIcon.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_upi_source_list_icon_addmoney));
        } else if (ojk7cd == Ojk7cd.CREDIT_CARD) {
            this.openItemHeaderSubTitle.setText(KOcix7AQ.uam_cc_open_layout_header_sub_title);
            this.openItemHeaderTitle.setText(KOcix7AQ.uam_cc_open_layout_header_title);
            this.openItemHeaderSubTitle.setVisibility(0);
            this.openItemHeaderIcon.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_upi_source_list_icon_addmoney));
        } else if (ojk7cd == Ojk7cd.OTHER_BANKS) {
            this.openItemHeaderSubTitle.setText("");
            this.openItemHeaderTitle.setText(KOcix7AQ.uam_ppb_src_another_bank);
            this.openItemHeaderSubTitle.setVisibility(8);
            this.openItemHeaderIcon.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_upi_source_list_icon_addmoney));
        } else if (ojk7cd == Ojk7cd.WALLET) {
            this.openItemHeaderSubTitle.setText(String.format(getString(KOcix7AQ.uam_available_for_transfer), Double.valueOf(this.mPresenter.f4bPf())));
            this.openItemHeaderTitle.setText(KOcix7AQ.uam_source_paytm_wallet);
            this.openItemHeaderIcon.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_wallet_source_list_icon));
            this.openItemHeaderSubTitle.setVisibility(0);
        } else if (ojk7cd == Ojk7cd.NET_BANKING) {
            this.openItemHeaderSubTitle.setText(KOcix7AQ.uam_netbanking_subtitle);
            this.openItemHeaderTitle.setText(KOcix7AQ.uam_source_netbanking);
            this.openItemHeaderIcon.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_ob_source_list_icon));
            this.openItemHeaderSubTitle.setVisibility(0);
        } else if (ojk7cd == Ojk7cd.PPB) {
            this.openItemHeaderTitle.setText(KOcix7AQ.uam_source_ppb);
            this.openItemHeaderSubTitle.setText(String.format(getString(KOcix7AQ.uam_available_ppb_balance), this.mPresenter.d()));
            this.openItemHeaderIcon.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), VxC6IxVA.uam_ppb_header_icon));
            this.openItemHeaderSubTitle.setVisibility(0);
        }
        this.openItemHeaderLayout.setVisibility(0);
    }

    private void setTextWatcher() {
        Ak77mr0Z.qLLw0g.eszJ2B0a().rjljd6i(null);
        ((CustomAmountTextInputEditText) this.mAmountEt).setPrefix("");
        ((CustomAmountTextInputEditText) this.mAmountEt).setMaxDigitsBeforeDecimalPoint(6);
        this.mAmountEt.addTextChangedListener(new RkdvoZ());
    }

    private ValueAnimator slideAnimator(int i10, int i11, View view) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i10, i11);
        valueAnimatorOfInt.addUpdateListener(new N1vNRFSd(view));
        return valueAnimatorOfInt;
    }

    public void animateAddMoneyFrom(boolean z10) {
        if (z10) {
            this.mAddMoneyFromTV.setFontType(1);
            this.mAddMoneyFromTV.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getActivity(), GOEop.white));
        } else {
            this.mAddMoneyFromTV.setFontType(4);
            this.mAddMoneyFromTV.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getActivity(), GOEop.color_f3f7f8));
        }
    }

    public void animateNonEditableTitle(boolean z10) {
        AlphaAnimation alphaAnimation = z10 ? new AlphaAnimation(0.0f, 1.0f) : new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setDuration(350L);
        this.nonEditableTitleTv.startAnimation(alphaAnimation);
    }

    public void animateTitle(boolean z10) {
        AlphaAnimation alphaAnimation;
        if (z10) {
            alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setAnimationListener(new JQAVH());
        } else {
            alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setAnimationListener(new Lx1jI());
        }
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setDuration(350L);
        this.mTitle.startAnimation(alphaAnimation);
    }

    public void animateTopView(boolean z10) {
        String str;
        if (z10 || this.mAmountEt.getVisibility() != 0) {
            if (!z10 && this.mAmountEt.getVisibility() == 4) {
                animateAddMoneyFrom(true);
                return;
            }
            if (z10 && this.mAmountEt.getVisibility() == 4) {
                this.nonEditableTitleTv.setVisibility(8);
                this.mAddMoneyFromTV.setVisibility(0);
                this.mBankIcon.startAnimation(this.mBankIconInVisibilityAnimation);
                this.mAvailableBalanceTv.setVisibility(0);
                animateTopViewParentLayout(false);
                animateAddMoneyFrom(false);
                return;
            }
            return;
        }
        String string = this.mAmountEt.getText().toString();
        if (TextUtils.isEmpty(string)) {
            str = "";
        } else {
            str = getString(KOcix7AQ.uam_rupee_symbol) + " " + string;
        }
        this.nonEditableAmountTv.setText(str);
        this.nonEditableAmountTv.setVisibility(0);
        this.nonEditableTitleTv.setVisibility(0);
        this.mAvailableBalanceTv.setVisibility(4);
        this.mBankIcon.setVisibility(0);
        this.mBankIcon.startAnimation(this.mBankIconVisibilityAnimation);
        animateTopViewParentLayout(true);
        animateAddMoneyFrom(true);
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void checkPromoStatus(CJRCart cJRCart) {
        String promoText;
        P79vkN p79vkN;
        String promoFailureText = null;
        if (cJRCart == null || cJRCart.getPromoStatus() == null || !cJRCart.getPromoStatus().equalsIgnoreCase("SUCCESS")) {
            this.mVerifiedPromoCode = null;
            promoFailureText = cJRCart != null ? cJRCart.getPromoFailureText() : null;
            if (promoFailureText == null || promoFailureText.trim().length() == 0) {
                promoFailureText = getActivity().getResources().getString(KOcix7AQ.msg_invalid_recharge_promo_code);
            }
            P79vkN p79vkN2 = this.mPromoCodeDialog;
            if (p79vkN2 != null && p79vkN2.isShowing()) {
                this.mPromoCodeDialog.eLbhX59K(promoFailureText);
            }
        } else {
            if (cJRCart.getCartItems() == null || cJRCart.getCartItems().size() <= 0) {
                promoText = null;
            } else {
                CJRCartProduct cJRCartProduct = cJRCart.getCartItems().get(0);
                String promoCode = cJRCartProduct.getPromoCode();
                promoText = cJRCartProduct.getPromoText();
                promoFailureText = promoCode;
            }
            if (TextUtils.isEmpty(promoFailureText) && (p79vkN = this.mPromoCodeDialog) != null) {
                promoFailureText = p79vkN.eszJ2B0a();
            }
            this.mVerifiedPromoCode = promoFailureText;
            if (TextUtils.isEmpty(promoText)) {
                promoText = cJRCart.getPromoText();
            }
            P79vkN p79vkN3 = this.mPromoCodeDialog;
            if (p79vkN3 != null && p79vkN3.isShowing()) {
                this.mPromoCodeDialog.zDWsfFRp(promoFailureText, promoText);
                p497q7.Lx1jI.mO2eijT(getActivity());
            }
        }
        setApplyPromoLayout(this.mVerifiedPromoCode);
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public boolean containsError(PBRechargeCart pBRechargeCart) {
        return c.eszJ2B0a.jAM6dcNA(pBRechargeCart, getActivity(), getString(KOcix7AQ.proceed));
    }

    @Override // com.paytmbank.walletnew.XVd5q
    public Double getAmount() {
        return Double.valueOf(getAmountInDouble());
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public double getAmountInDouble() {
        try {
            return Double.parseDouble(getUserAmount());
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            return 0.0d;
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public double getBhimMaxAmount() {
        return 0.0d;
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public double getBhimMinAmount() {
        return 0.0d;
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public double getDebitCardLimit() {
        return this.mDestinationPaymentPoint == UEMbFFg.TO_PAYTM_BANK.b() ? AddMoneyListenerProvider.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.KEY_ADD_MONEY_PPB_DC_LIMIT) : AddMoneyListenerProvider.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.KEY_ADD_MONEY_WALLET_DC_LIMIT);
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public String getMerchantId() {
        if (this.mDestinationPaymentPoint == UEMbFFg.TO_PAYTM_BANK.b()) {
            return AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_ADD_MONEY_PPB_MERCHANT_ID);
        }
        return this.mDestinationPaymentPoint == UEMbFFg.TO_WALLET.b() ? AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_ADD_MONEY_WALLET_MERCHANT_ID) : "";
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public String getPaymentMethodOrderForPpb() {
        return AddMoneyListenerProvider.getAddMoneyListener().getPaymentMethodOrderForPpb();
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public String getPaymentMethodOrderForWallet() {
        return AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_ADD_MONEY_PAY_METHOD_ORDER);
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public String getPromoFromEdittext() {
        return this.mPromoCodeFromEditText;
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public String getSSOToken() {
        return p497q7.VVpVRy.zDWsfFRp(getActivity());
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public String getUserAmount() {
        return this.mAmountEt.getText().toString().replace(",", "");
    }

    public String getVerifiedPromoValue() {
        return this.mVerifiedPromoCode;
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void handleFDClickedDeeplink(String str) {
        if (!isAdded() || getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        AddMoneyListenerProvider.getAddMoneyListener().checkDeepLinking(getContext(), str);
        if (str.contains(DeeplinkManager.PPB_REDEEM_FD_DEEPLIN)) {
            Intent intent = new Intent();
            intent.putExtra("fd_clicked", true);
            getActivity().setResult(-1, intent);
        }
        getActivity().finish();
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void handleLimitError(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase(CJRWalletConstants.PRIME)) {
            p497q7.Lx1jI.iu8f9oI(getActivity(), getActivity().getString(KOcix7AQ.add_money), str2);
            return;
        }
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
            builder.setTitle(getActivity().getString(KOcix7AQ.add_money));
            builder.setMessage(str2);
            builder.setPositiveButton(getActivity().getString(KOcix7AQ.f2581ok), new U080F());
            builder.setNegativeButton(getActivity().getString(KOcix7AQ.cancel), new VI3TfJlk());
            builder.setCancelable(true);
            builder.show();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void hideItemInSourceCardList(int i10) {
        this.sourceCardsAdapter.notifyItemRemoved(i10);
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public boolean isNetworkAvailable() {
        return p497q7.Lx1jI.eGN7m5(getActivity());
    }

    public void itemAddedInSourceCardList(int i10) {
        this.sourceCardsAdapter.notifyItemInserted(i10);
    }

    public void itemUpdatedInSourceCardList(int i10, boolean z10) {
        this.sourceCardsAdapter.notifyItemChanged(i10);
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void notifyAdapter() {
        if (isAdded()) {
            this.sourceCardsAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void notifyItemChanged(int i10) {
        this.sourceCardsAdapter.notifyItemChanged(i10);
    }

    public void onBackPressed() {
        if (this.isBackAlreadyPressed) {
            getActivity().finish();
        } else {
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mSetResultAndDestroy = getArguments().getBoolean("destroy_self", false);
        int i10 = getArguments().getInt("destinationAddMoney");
        this.mDestinationPaymentPoint = i10;
        this.mPresenter = new ZbNvtLI(this, i10, YPuLKyXn.eszJ2B0a(getContext(), getParentFragment()));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mView = layoutInflater.inflate(UpCEL.uam_fragment_common_add_money, viewGroup, false);
        sendScreenLoadGaEvent();
        initView();
        this.mPresenter.start();
        setStatusBarColor(getResources().getColor(GOEop.white));
        registerBroadcast();
        return this.mView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        unregisterBroadcast();
        super.onDestroyView();
    }

    public synchronized void onItemClick(JL24N4 jl24n4) {
        try {
            Ojk7cd ojk7cdELbhX59K = jl24n4.eLbhX59K();
            p497q7.Lx1jI.mO2eijT(getActivity());
            this.mOpenCardLayout.setVisibility(0);
            setOpenItemHeader(ojk7cdELbhX59K);
            this.mTvErrorMsg.setText("");
            this.mTvErrorMsg.setVisibility(8);
            if (ojk7cdELbhX59K == Ojk7cd.BHIM_UPI) {
                this.mPresenter.i();
            } else if (ojk7cdELbhX59K == Ojk7cd.DEBIT_CARD) {
                openDebitCardFragment(true);
            } else if (ojk7cdELbhX59K == Ojk7cd.CREDIT_CARD) {
                openDebitCardFragment(false);
            } else if (ojk7cdELbhX59K == Ojk7cd.WALLET) {
                this.mPresenter.h();
            } else if (ojk7cdELbhX59K == Ojk7cd.OTHER_BANKS) {
                openOtherBankFragment();
            } else if (ojk7cdELbhX59K == Ojk7cd.NET_BANKING) {
                openNetBankingFragment();
            } else if (ojk7cdELbhX59K == Ojk7cd.PPB) {
                openPPBFragment();
            }
            sendPaymentOptionGaEvent(ojk7cdELbhX59K.b());
            animateTopView(false);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void onSessionTimeoutError(PBNetworkCustomError pBNetworkCustomError) {
        if (isAdded()) {
            AddMoneyListenerProvider.getAddMoneyListener().showSessionTimeoutAlert(getActivity(), AddMoneySourceFragment.class.getCanonicalName(), null, pBNetworkCustomError);
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void openBhimUpiFragment(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("destroy_self", this.mSetResultAndDestroy);
        bundle.putInt("destinationAddMoney", this.mDestinationPaymentPoint);
        bundle.putDouble("amount", getAmountInDouble());
        bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_NUMBER, str);
        bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_NAME, str2);
        bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_IFSC, str3);
    }

    public void openNearbyCashActivity() {
        Intent intent = new Intent(getActivity(), (Class<?>) NearByAddMoneyActivity.class);
        intent.putExtra(EXTRAS_TAB_NEARBY, true);
        if (this.mDestinationPaymentPoint == UEMbFFg.TO_PAYTM_BANK.b()) {
            intent.putExtra(AddMoneyConstants.EXTRA_NEARBY_POINTS, NearbyPoints.NEARBY_BANKING_POINT.getIdentifier());
        } else if (this.mDestinationPaymentPoint == UEMbFFg.TO_WALLET.b()) {
            intent.putExtra(AddMoneyConstants.EXTRA_NEARBY_POINTS, NearbyPoints.NEARBY_CASH_POINT.getIdentifier());
        }
        startActivity(intent);
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void openWalletFragment(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("destroy_self", this.mSetResultAndDestroy);
        bundle.putInt("destinationAddMoney", this.mDestinationPaymentPoint);
        bundle.putDouble("amount", getAmountInDouble());
        bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_NUMBER, str);
        bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_NAME, str2);
        bundle.putString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_IFSC, str3);
        bundle.putDouble("wallet_balance", this.mPresenter.a());
        bundle.putBoolean(AddMoneyConstants.EXTRA_OPEN_CONFIRMATION, true);
        SourceWalletFragment sourceWalletFragment = new SourceWalletFragment();
        sourceWalletFragment.setArguments(bundle);
        sourceWalletFragment.dxmdhl6(this);
        getChildFragmentManager().rtsRj().oyaOvpOs(IN53Wicu.open_item_layout, sourceWalletFragment).qLLw0g();
    }

    public void popUpPromoCodeClearDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(getResources().getString(KOcix7AQ.remove_code_title));
        builder.setMessage(getResources().getString(KOcix7AQ.remove_code_msg));
        builder.setPositiveButton(getResources().getString(KOcix7AQ.yes), new Gyx10a());
        builder.setNegativeButton(getResources().getString(KOcix7AQ.f2580no), new NUIvmoc());
        if (getActivity().isFinishing()) {
            return;
        }
        builder.show();
    }

    public void registerBroadcast() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(AddMoneyConstants.ACTION_DC_BUTTON_CLICKED);
        intentFilter.addAction(AddMoneyConstants.ACTION_PAYMENT_ITEM_SELECTED);
        intentFilter.addAction(AddMoneyConstants.ACTION_PAYMENT_ITEM_VALIDATE_SELECTION);
        aedbszp.MY3jR.aXYSYCVY(getActivity()).eLbhX59K(this.reciever, intentFilter);
    }

    public void removeProgressDialog() {
        try {
            ProgressDialog progressDialog = this.mProgressDialog;
            if (progressDialog != null && progressDialog.isShowing() && isResumed()) {
                this.mProgressDialog.dismiss();
                this.mProgressDialog = null;
            }
        } catch (Exception e10) {
            AddMoneyListenerProvider.getAddMoneyListener().logCrash(e10);
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void resetAndFinishPromoDialog() {
        P79vkN p79vkN = this.mPromoCodeDialog;
        if (p79vkN != null) {
            p79vkN.zPJpxWz();
            if (this.mPromoCodeDialog.isShowing()) {
                this.mPromoCodeDialog.dismiss();
            }
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void scrollToItem(int i10) {
        NestedScrollView nestedScrollView;
        if (i10 <= 2 || (nestedScrollView = this.scrollView) == null || this.sourceCardRV == null) {
            return;
        }
        nestedScrollView.postDelayed(new SFMiYa(i10), 100L);
    }

    public void sendPaymentOptionGaEvent(int i10) {
        String str;
        if (this.mDestinationPaymentPoint == UEMbFFg.TO_WALLET.b()) {
            if (i10 == Ojk7cd.BHIM_UPI.b() || i10 == Ojk7cd.PAYMENT_ITEM_TYPE_UPI.b()) {
                str = "upi";
            } else if (i10 == Ojk7cd.DEBIT_CARD.b() || i10 == Ojk7cd.PAYMENT_ITEM_TYPE_DC.b()) {
                str = Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_DEBIT_CARD;
            } else if (i10 == Ojk7cd.CREDIT_CARD.b() || i10 == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
                str = "credit_card";
            } else if (i10 == Ojk7cd.WALLET.b()) {
                str = "paytm_wallet";
            } else if (i10 == Ojk7cd.FD.b()) {
                str = "fixed_deposit";
            } else if (i10 == Ojk7cd.OTHER_BANKS.b()) {
                str = Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_OTHER_BANK;
            } else if (i10 == Ojk7cd.GOLD.b()) {
                str = "paytm_gold";
            } else {
                str = i10 == Ojk7cd.PPB.b() ? "paytm_bank" : null;
            }
            MkXy0K3.aXYSYCVY(getActivity(), Ac.RFQ3AA8.GTM_EVENT_CATEGORY_ADD_MONEY_WALLET, "payment_option_selected", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY_WALLET, str, null);
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void sendValidationBroadcast(boolean z10, int i10) {
        String str;
        if (i10 == Ojk7cd.PAYMENT_ITEM_TYPE_DC.b()) {
            str = AddMoneyConstants.ACTION_PAYMENT_ITEM_VALIDATE_SELECTION_STATUS_DC;
        } else if (i10 == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
            str = AddMoneyConstants.ACTION_PAYMENT_ITEM_VALIDATE_SELECTION_STATUS_CC;
        } else {
            str = i10 == Ojk7cd.PAYMENT_ITEM_TYPE_UPI.b() ? AddMoneyConstants.ACTION_PAYMENT_ITEM_VALIDATE_SELECTION_STATUS_UPI : "";
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent(str);
        intent.putExtra(AddMoneyConstants.EXTRA_PAYMENT_ITEM_IS_VALID, z10);
        intent.putExtra(AddMoneyConstants.EXTRA_PAYMENT_ITEM_TYPE, i10);
        aedbszp.MY3jR.aXYSYCVY(getContext()).zDWsfFRp(intent);
    }

    public void setAmountEditable(boolean z10) {
        this.mAmountEt.setEnabled(z10);
    }

    public void setApplyPromoLayout(String str) {
        if (TextUtils.isEmpty(str)) {
            this.mHaveAPromoCodeTv.setVisibility(0);
            this.mLytPromoCodeApplied.setVisibility(8);
        } else {
            this.mHaveAPromoCodeTv.setVisibility(8);
            this.mLytPromoCodeApplied.setVisibility(0);
            this.mPromoCodeLabelTv.setText(str);
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void setAvailableBalanceOnHeader(String str) {
        if (isAdded()) {
            this.mAvailableBalanceTv.setText(getString(KOcix7AQ.uam_available_ppb_balance, p497q7.Lx1jI.rJf1uA1G(str)));
            String strC = this.mPresenter.c();
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            this.mAccountNumber.setText(getString(KOcix7AQ.uam_ppb_acc_no, c.eszJ2B0a.mK94T(strC)));
            this.mTvCashPointText.setVisibility(0);
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void setPayOptions(CJPayMethodResponse cJPayMethodResponse) {
        com.paytmbank.walletnew.utilitycommon.AAnYcst.MY3jR mY3jR = com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj;
        mY3jR.eszJ2B0a().aXYSYCVY(cJPayMethodResponse);
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        mY3jR.eszJ2B0a().yxejkub(getActivity());
    }

    public void setStatusBarColor(int i10) {
        Window window = getActivity().getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
            View decorView = window.getDecorView();
            window.addFlags(Integer.MIN_VALUE);
            if (decorView != null) {
                decorView.setSystemUiVisibility(8192);
            }
            window.setStatusBarColor(i10);
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void showCustomErrorDialog(String str, String str2, String str3) {
        if (isAdded()) {
            p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(getActivity());
            jmXmcSi.eszJ2B0a();
            if (str == null) {
                str = getString(KOcix7AQ.title_400);
            }
            jmXmcSi.zDWsfFRp(str);
            jmXmcSi.eLbhX59K(-1, str3, new Bv3FS(jmXmcSi, str2));
            jmXmcSi.show();
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void showEditTextError(YjkkZ6uJ yjkkZ6uJ) {
        String string;
        if (yjkkZ6uJ == YjkkZ6uJ.AMOUNTNULL) {
            string = getString(KOcix7AQ.uam_please_enter_amount);
        } else if (yjkkZ6uJ == YjkkZ6uJ.VALID_AMOUNT) {
            string = getString(KOcix7AQ.uam_please_enter_valid_amount);
        } else if (yjkkZ6uJ == YjkkZ6uJ.MORE_THAN_AVAILABLE) {
            string = getString(KOcix7AQ.uam_amt_more_than_available);
        } else if (yjkkZ6uJ == YjkkZ6uJ.INVALID_AMOUNT) {
            string = getString(KOcix7AQ.uam_invalid_amount);
        } else {
            string = yjkkZ6uJ == YjkkZ6uJ.INSUFFICIENT_BALANCE ? getString(KOcix7AQ.uam_bhim_low_bal_error) : "";
        }
        checkErrorShowingPossible(string);
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void showError(PBNetworkCustomError pBNetworkCustomError) {
        c.eszJ2B0a.qLLw0g(getActivity(), pBNetworkCustomError, null, null, Boolean.FALSE);
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void showErrorDialog(String str) {
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            String string = getString(KOcix7AQ.error);
            if (str == null) {
                str = getString(KOcix7AQ.title_400);
            }
            p497q7.Lx1jI.iu8f9oI(activity, string, str);
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void showFetchingInstrumentLoader() {
        if (isAdded()) {
            showWalletDialogLoader(true, getString(KOcix7AQ.uam_fetching_instruments), getString(KOcix7AQ.please_wait));
        }
    }

    public void showItemInSourceCardList(int i10) {
        this.sourceCardsAdapter.notifyItemInserted(i10);
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void showLoader(boolean z10) {
        showWalletDialogLoader(z10, null, null);
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void showNoNetworkError() {
        if (isAdded()) {
            p497q7.Lx1jI.iu8f9oI(getActivity(), getString(KOcix7AQ.uam_error), getString(KOcix7AQ.uam_check_network));
        }
    }

    public void showProgressDialog(Context context, String str) {
        if (context != null || getActivity().isFinishing()) {
            ProgressDialog progressDialog = this.mProgressDialog;
            if (progressDialog == null || !progressDialog.isShowing()) {
                ProgressDialog progressDialog2 = new ProgressDialog(context);
                this.mProgressDialog = progressDialog2;
                try {
                    progressDialog2.setProgressStyle(0);
                    this.mProgressDialog.setMessage(str);
                    this.mProgressDialog.setCancelable(false);
                    this.mProgressDialog.setCanceledOnTouchOutside(false);
                    this.mProgressDialog.show();
                } catch (IllegalArgumentException e10) {
                    if (p497q7.Lx1jI.jAM6dcNA) {
                        e10.printStackTrace();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void showProgressLoading(boolean z10) {
        if (isAdded()) {
            if (z10) {
                showProgressDialog(getActivity(), getString(KOcix7AQ.please_wait));
            } else {
                removeProgressDialog();
            }
        }
    }

    public void showPromoDescription() {
        try {
            P79vkN p79vkN = this.mPromoCodeDialog;
            if (p79vkN == null || p79vkN.isShowing()) {
                return;
            }
            this.mPromoCodeDialog.show();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void showSessionTimeoutAlert() {
        if (isAdded()) {
            AddMoneyListenerProvider.getAddMoneyListener().showSessionTimeoutAlert(getActivity(), null, null, null);
        }
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void showToast(YjkkZ6uJ yjkkZ6uJ) {
        if (isAdded() && yjkkZ6uJ == YjkkZ6uJ.PLEASE_WAIT) {
            p497q7.Lx1jI.jeZdGEk(getActivity(), getString(KOcix7AQ.uam_please_wait));
        }
    }

    public void showWalletDialogLoader(boolean z10, String str, String str2) {
        try {
            if (this.customWalletLoaderDialog == null) {
                this.customWalletLoaderDialog = new QKCGraM(getActivity());
            }
            if (!TextUtils.isEmpty(str)) {
                this.customWalletLoaderDialog.zDWsfFRp(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                this.customWalletLoaderDialog.aXYSYCVY(str2);
            }
            if (z10) {
                this.customWalletLoaderDialog.eLbhX59K();
            } else {
                this.customWalletLoaderDialog.eszJ2B0a();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void unregisterBroadcast() {
        aedbszp.MY3jR.aXYSYCVY(getActivity()).osx7Pl0E(this.reciever);
    }

    @Override // com.paytmbank.walletnew.XVd5q
    public boolean validateOnProceed() {
        return this.mPresenter.validateOnProceed();
    }

    @Override // com.paytmbank.walletnew.SQB1Upd
    public void showEditTextError(String str, String str2, JL24N4 jl24n4) {
        String string = getString(KOcix7AQ.uam_enter_amount_between, p497q7.Lx1jI.rJf1uA1G(str), p497q7.Lx1jI.rJf1uA1G(str2));
        if (TextUtils.isEmpty(str)) {
            if (jl24n4.eLbhX59K() != Ojk7cd.BHIM_UPI && jl24n4.eLbhX59K() != Ojk7cd.PAYMENT_ITEM_TYPE_UPI) {
                if (jl24n4.eLbhX59K() != Ojk7cd.DEBIT_CARD && jl24n4.eLbhX59K() != Ojk7cd.PAYMENT_ITEM_TYPE_DC) {
                    if (jl24n4.eLbhX59K() == Ojk7cd.CREDIT_CARD || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                        string = getString(KOcix7AQ.uam_cc_max_amount_error, p497q7.Lx1jI.rJf1uA1G(str2));
                    }
                } else {
                    string = getString(KOcix7AQ.uam_dc_max_amount_error, p497q7.Lx1jI.rJf1uA1G(str2));
                }
            } else {
                string = getString(KOcix7AQ.uam_bhim_max_amount_error, p497q7.Lx1jI.rJf1uA1G(str2));
            }
        } else if (TextUtils.isEmpty(str2)) {
            if (jl24n4.eLbhX59K() == Ojk7cd.WALLET) {
                string = getString(KOcix7AQ.uam_wallet_max_amount_error, p497q7.Lx1jI.rJf1uA1G(str));
            } else if (jl24n4.eLbhX59K() != Ojk7cd.DEBIT_CARD && jl24n4.eLbhX59K() != Ojk7cd.PAYMENT_ITEM_TYPE_DC) {
                if (jl24n4.eLbhX59K() == Ojk7cd.CREDIT_CARD || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                    string = getString(KOcix7AQ.uam_cc_max_amount_error, p497q7.Lx1jI.rJf1uA1G(str));
                }
            } else {
                string = getString(KOcix7AQ.uam_dc_max_amount_error, p497q7.Lx1jI.rJf1uA1G(str));
            }
        }
        checkErrorShowingPossible(string);
    }

    public void onAccountNameError() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Animation.AnimationListener {
        public AAnYcst() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AddMoneySourceFragment.this.nonEditableAmountTv.setVisibility(8);
            AddMoneySourceFragment.this.mAmountLayout.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements Animator.AnimatorListener {
        public HicDZW() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AddMoneySourceFragment.this.nonEditableAmountTv.setVisibility(8);
            AddMoneySourceFragment.this.mRupeeSymbolBesideAmount.setVisibility(0);
            AddMoneySourceFragment.this.mAmountEt.setVisibility(0);
            AddMoneySourceFragment.this.findViewById(IN53Wicu.v_uni_et_sep_1).setVisibility(0);
            AddMoneySourceFragment addMoneySourceFragment = AddMoneySourceFragment.this;
            addMoneySourceFragment.isBackAlreadyPressed = false;
            addMoneySourceFragment.scrollView.scrollTo(0, 0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AddMoneySourceFragment.this.isBackAlreadyPressed = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements Animation.AnimationListener {
        public JQAVH() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AddMoneySourceFragment.this.mTitle.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Animator.AnimatorListener {
        public LNd998w() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AddMoneySourceFragment.this.mOpenCardLayout.setVisibility(8);
            Fragment fragmentYRhi0ouT = AddMoneySourceFragment.this.getChildFragmentManager().yRhi0ouT(IN53Wicu.open_item_layout);
            if (fragmentYRhi0ouT != null) {
                AddMoneySourceFragment.this.getChildFragmentManager().rtsRj().rtsRj(fragmentYRhi0ouT).qLLw0g();
            }
            AddMoneySourceFragment.this.mOpenCardLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements Animation.AnimationListener {
        public Lx1jI() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            AddMoneySourceFragment.this.mTitle.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Animation.AnimationListener {
        public MY3jR() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            AddMoneySourceFragment.this.mAmountLayout.setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Animator.AnimatorListener {
        public RFQ3AA8() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements Animator.AnimatorListener {
        public W7Cnq5() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AddMoneySourceFragment.this.nonEditableAmountTv.setVisibility(0);
            AddMoneySourceFragment.this.mRupeeSymbolBesideAmount.setVisibility(4);
            AddMoneySourceFragment.this.mAmountEt.setVisibility(4);
            AddMoneySourceFragment.this.findViewById(IN53Wicu.v_uni_et_sep_1).setVisibility(4);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    public void setPresenter(VvllXs vvllXs) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class NUIvmoc implements DialogInterface.OnClickListener {
        public NUIvmoc() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RkdvoZ implements TextWatcher {
        public RkdvoZ() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string = editable.toString();
            Ak77mr0Z.MY3jR mY3jR = Ak77mr0Z.qLLw0g;
            if (!string.equalsIgnoreCase(mY3jR.eszJ2B0a().jAM6dcNA())) {
                aedbszp.MY3jR.aXYSYCVY(AddMoneySourceFragment.this.getActivity()).zDWsfFRp(new Intent(AddMoneyConstants.ACTION_ADDMOENY_TO_PPB_AMOUNT_CHANGED));
                AddMoneySourceFragment.this.mPresenter.s();
                if (AddMoneySourceFragment.this.mDestinationPaymentPoint == UEMbFFg.TO_WALLET.b()) {
                    AddMoneySourceFragment addMoneySourceFragment = AddMoneySourceFragment.this;
                    addMoneySourceFragment.mVerifiedPromoCode = null;
                    addMoneySourceFragment.setApplyPromoLayout(null);
                }
            }
            mY3jR.eszJ2B0a().rjljd6i(string);
            if (editable.length() > 0) {
                AddMoneySourceFragment addMoneySourceFragment2 = AddMoneySourceFragment.this;
                addMoneySourceFragment2.mRupeeSymbolBesideAmount.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(addMoneySourceFragment2.getActivity(), GOEop.black));
            } else {
                AddMoneySourceFragment addMoneySourceFragment3 = AddMoneySourceFragment.this;
                addMoneySourceFragment3.mRupeeSymbolBesideAmount.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(addMoneySourceFragment3.getActivity(), GOEop.color_b8c2cb));
            }
            if (TextUtils.isEmpty(AddMoneySourceFragment.this.getUserAmount())) {
                AddMoneySourceFragment.this.toolbarSubtitle.setText("");
            } else {
                AddMoneySourceFragment addMoneySourceFragment4 = AddMoneySourceFragment.this;
                addMoneySourceFragment4.toolbarSubtitle.setText(addMoneySourceFragment4.getString(KOcix7AQ.uam_rs_amount, p497q7.Lx1jI.rJf1uA1G(addMoneySourceFragment4.getUserAmount())));
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            AddMoneySourceFragment.this.mTvErrorMsg.setVisibility(4);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
