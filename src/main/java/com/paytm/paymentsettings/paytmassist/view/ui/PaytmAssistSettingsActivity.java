package com.paytm.paymentsettings.paytmassist.view.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.HicDZW;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.paymentsettings.common.data.PaymentSettingsCallBacks;
import com.paytm.paymentsettings.common.data.PaymentSettingsHelper;
import easypay.manager.PaytmAssist;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u00013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0013\u0010\u0004R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$RL\u0010*\u001a8\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0'\u0018\u00010%j \u0012\u0004\u0012\u00020&\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020&0'j\b\u0012\u0004\u0012\u00020&`)\u0018\u0001`(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R&\u0010-\u001a\u0012\u0012\u0004\u0012\u00020,0'j\b\u0012\u0004\u0012\u00020,`)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u001e¨\u00064"}, d2 = {"Lcom/paytm/paymentsettings/paytmassist/view/ui/PaytmAssistSettingsActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lw6/AAnYcst;", "<init>", "()V", "", "fetchUserId", "processUserIdMap", "initViews", "", "isChecked", "sendGTMEventForClick", "(Z)V", "showEmptyList", "hideEmptyList", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/widget/ImageView;", "mIvBackArrow", "Landroid/widget/ImageView;", "Landroid/widget/Switch;", "mToggleSwitch", "Landroid/widget/Switch;", "mHowItWorks", "mIvEmptyListImage", "Landroid/widget/TextView;", "mTvEmptyListText", "Landroid/widget/TextView;", "Landroidx/recyclerview/widget/RecyclerView;", "mRvBankUserName", "Landroidx/recyclerview/widget/RecyclerView;", "Lx6/MY3jR;", "mBankUserAdapter", "Lx6/MY3jR;", "Ljava/util/HashMap;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/HashMap;", "Lkotlin/collections/ArrayList;", "mUserIdMap", "Ljava/util/HashMap;", "Lw6/MY3jR;", "mBankNameUserList", "Ljava/util/ArrayList;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "bottomSheetFragment", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "mTvHowItWorks", "MY3jR", "paymentsettings_debug"}, k = 1, mv = {1, 4, 0})
public final class PaytmAssistSettingsActivity extends PaytmActivity implements p676w6.AAnYcst {
    private HashMap _$_findViewCache;
    private com.google.android.material.bottomsheet.RFQ3AA8 bottomSheetFragment;
    private ArrayList<p676w6.MY3jR> mBankNameUserList = new ArrayList<>();
    private p705x6.MY3jR mBankUserAdapter;
    private ImageView mHowItWorks;
    private ImageView mIvBackArrow;
    private ImageView mIvEmptyListImage;
    private RecyclerView mRvBankUserName;
    private Switch mToggleSwitch;
    private TextView mTvEmptyListText;
    private TextView mTvHowItWorks;
    private HashMap<String, ArrayList<String>> mUserIdMap;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements View.OnClickListener {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements p676w6.AAnYcst {
            public MY3jR() {
            }

            @Override // p676w6.AAnYcst
            public void onDismiss() {
                com.google.android.material.bottomsheet.RFQ3AA8 rfq3aa8 = PaytmAssistSettingsActivity.this.bottomSheetFragment;
                if (rfq3aa8 != null) {
                    rfq3aa8.isAdded();
                }
                com.google.android.material.bottomsheet.RFQ3AA8 rfq3aa9 = PaytmAssistSettingsActivity.this.bottomSheetFragment;
                if (rfq3aa9 != null) {
                    rfq3aa9.dismiss();
                }
            }

            @Override // p676w6.AAnYcst
            public void onNegative() {
                w6.AAnYcst.MY3jR.aXYSYCVY(this);
            }

            @Override // p676w6.AAnYcst
            public void onPositive() {
                w6.AAnYcst.MY3jR.eLbhX59K(this);
            }
        }

        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PaytmAssistSettingsActivity.this.bottomSheetFragment = p734y6.MY3jR.INSTANCE.eszJ2B0a("how_it_works", new MY3jR());
            com.google.android.material.bottomsheet.RFQ3AA8 rfq3aa8 = PaytmAssistSettingsActivity.this.bottomSheetFragment;
            if (rfq3aa8 == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.paytm.paymentsettings.paytmassist.view.ui.PaytmAssistBottomSheetFragment");
            }
            ((p734y6.MY3jR) rfq3aa8).show(PaytmAssistSettingsActivity.this.getSupportFragmentManager(), "how_it_works");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements View.OnClickListener {
        public LNd998w() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PaytmAssistSettingsActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ C6.AAnYcst vo5p9AUA;

        public N1vNRFSd(C6.AAnYcst aAnYcst) {
            this.vo5p9AUA = aAnYcst;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            PaytmAssistSettingsActivity.this.sendGTMEventForClick(z10);
            this.vo5p9AUA.eImdmIyv(SFMiYa.PREF_KEY_EASY_PAY, z10, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PaytmAssistSettingsActivity.access$getMHowItWorks$p(PaytmAssistSettingsActivity.this).performClick();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements p676w6.RFQ3AA8 {
        public XbU7b() {
        }

        @Override // p676w6.RFQ3AA8
        public void aXYSYCVY(String str, String str2) {
            PaytmAssist.deleteNbUserId(PaytmAssistSettingsActivity.this, str2, str);
            PaymentSettingsCallBacks paymentSettingsCallBacksAXYSYCVY = PaymentSettingsHelper.INSTANCE.aXYSYCVY();
            if (paymentSettingsCallBacksAXYSYCVY != null) {
                paymentSettingsCallBacksAXYSYCVY.sendCustomGtmEventWithMap("paytm_assist_username_delete", new HashMap<>(), PaytmAssistSettingsActivity.this);
            }
        }

        @Override // p676w6.RFQ3AA8
        public void eszJ2B0a(boolean z10) {
            if (z10) {
                PaytmAssistSettingsActivity.this.showEmptyList();
            } else {
                PaytmAssistSettingsActivity.this.hideEmptyList();
            }
        }
    }

    public static final /* synthetic */ ImageView access$getMHowItWorks$p(PaytmAssistSettingsActivity paytmAssistSettingsActivity) {
        ImageView imageView = paytmAssistSettingsActivity.mHowItWorks;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHowItWorks");
        }
        return imageView;
    }

    private final void fetchUserId() {
        Lx1jI.eexffCIX(this, getString(p526r6.N1vNRFSd.please_wait_subscriptions));
        Map<String, ArrayList<String>> mapFetchNBUserIds = PaytmAssist.fetchNBUserIds(this);
        if (!(mapFetchNBUserIds instanceof HashMap)) {
            mapFetchNBUserIds = null;
        }
        this.mUserIdMap = (HashMap) mapFetchNBUserIds;
        processUserIdMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideEmptyList() {
        TextView textView = this.mTvEmptyListText;
        if (textView != null) {
            textView.setVisibility(4);
        }
        ImageView imageView = this.mIvEmptyListImage;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        RecyclerView recyclerView = this.mRvBankUserName;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
    }

    private final void initViews() {
        this.mIvBackArrow = (ImageView) findViewById(p526r6.RFQ3AA8.iv_back_arrow_pas);
        this.mToggleSwitch = (Switch) findViewById(p526r6.RFQ3AA8.s_toggle_button_pas);
        this.mIvEmptyListImage = (ImageView) findViewById(p526r6.RFQ3AA8.iv_empty_list);
        this.mTvEmptyListText = (TextView) findViewById(p526r6.RFQ3AA8.tv_empty_list);
        View viewFindViewById = findViewById(p526r6.RFQ3AA8.iv_play_button_pas);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.iv_play_button_pas)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.mHowItWorks = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHowItWorks");
        }
        imageView.setOnClickListener(new AAnYcst());
        this.mRvBankUserName = (RecyclerView) findViewById(p526r6.RFQ3AA8.rv_parent_recycler_view);
        XbU7b xbU7b = new XbU7b();
        ArrayList<p676w6.MY3jR> arrayList = this.mBankNameUserList;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "this.supportFragmentManager");
        this.mBankUserAdapter = new p705x6.MY3jR(this, arrayList, supportFragmentManager, xbU7b);
        RecyclerView recyclerView = this.mRvBankUserName;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        }
        RecyclerView recyclerView2 = this.mRvBankUserName;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.mBankUserAdapter);
        }
        RecyclerView recyclerView3 = this.mRvBankUserName;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new MY3jR(this, p526r6.AAnYcst.bg_seperator_pas));
        }
        RecyclerView recyclerView4 = this.mRvBankUserName;
        RecyclerView.VVpVRy itemAnimator = recyclerView4 != null ? recyclerView4.getItemAnimator() : null;
        if (itemAnimator == null) {
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.DefaultItemAnimator");
        }
        ((HicDZW) itemAnimator).yiLiUsMh(false);
        TextView textView = (TextView) findViewById(p526r6.RFQ3AA8.tv_how_it_works_pas);
        this.mTvHowItWorks = textView;
        if (textView != null) {
            textView.setOnClickListener(new RFQ3AA8());
        }
        ImageView imageView2 = this.mIvBackArrow;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new LNd998w());
        }
        com.paytm.paymentsettings.common.utils.RFQ3AA8.MY3jR mY3jR = com.paytm.paymentsettings.common.utils.RFQ3AA8.aXYSYCVY;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "applicationContext");
        C6.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(applicationContext);
        Switch r10 = this.mToggleSwitch;
        if (r10 != null) {
            r10.setChecked(aAnYcstEszJ2B0a.qLLw0g(SFMiYa.PREF_KEY_EASY_PAY, true, true));
        }
        Switch r11 = this.mToggleSwitch;
        if (r11 != null) {
            r11.setOnCheckedChangeListener(new N1vNRFSd(aAnYcstEszJ2B0a));
        }
        PaymentSettingsCallBacks paymentSettingsCallBacksAXYSYCVY = PaymentSettingsHelper.INSTANCE.aXYSYCVY();
        if (paymentSettingsCallBacksAXYSYCVY != null) {
            paymentSettingsCallBacksAXYSYCVY.sendCustomGtmEventWithMap("paytm_assist_settings_screen", new HashMap<>(), this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendGTMEventForClick(boolean isChecked) {
        HashMap<String, String> map = new HashMap<>();
        if (isChecked) {
            map.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_TOGGLE_STATE, "toggle_set_on");
        } else {
            map.put(Ac.RFQ3AA8.GA_KEY_PAYTM_ASSIST_TOGGLE_STATE, "toggle_set_off");
        }
        PaymentSettingsCallBacks paymentSettingsCallBacksAXYSYCVY = PaymentSettingsHelper.INSTANCE.aXYSYCVY();
        if (paymentSettingsCallBacksAXYSYCVY != null) {
            paymentSettingsCallBacksAXYSYCVY.sendCustomGtmEventWithMap("paytm_assist_toggle", map, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEmptyList() {
        TextView textView = this.mTvEmptyListText;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ImageView imageView = this.mIvEmptyListImage;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        RecyclerView recyclerView = this.mRvBankUserName;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i10) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i10);
        this._$_findViewCache.put(Integer.valueOf(i10), viewFindViewById);
        return viewFindViewById;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(p526r6.LNd998w.activity_settings_paytm_assist);
        initViews();
    }

    @Override // p676w6.AAnYcst
    public void onDismiss() {
        w6.AAnYcst.MY3jR.eszJ2B0a(this);
    }

    @Override // p676w6.AAnYcst
    public void onNegative() {
        w6.AAnYcst.MY3jR.aXYSYCVY(this);
    }

    @Override // p676w6.AAnYcst
    public void onPositive() {
        w6.AAnYcst.MY3jR.eLbhX59K(this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        fetchUserId();
    }

    private final void processUserIdMap() {
        HashMap<String, ArrayList<String>> map = this.mUserIdMap;
        if (map == null || map.isEmpty()) {
            showEmptyList();
        } else {
            hideEmptyList();
            HashMap<String, ArrayList<String>> map2 = this.mUserIdMap;
            Set<String> setKeySet = map2 != null ? map2.keySet() : null;
            if (setKeySet == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(setKeySet, "mUserIdMap?.keys!!");
            for (String str : setKeySet) {
                String str2 = SDKConstants.PS_BANK_LOGO_BASE_URL + str + ".png";
                HashMap<String, ArrayList<String>> map3 = this.mUserIdMap;
                ArrayList<String> arrayList = map3 != null ? map3.get(str) : null;
                if (arrayList != null && !arrayList.isEmpty()) {
                    boolean zIsEmpty = this.mBankNameUserList.isEmpty();
                    String str3 = pJAFbdR.yldHxE;
                    if (zIsEmpty) {
                        ListIterator<p676w6.MY3jR> listIterator = this.mBankNameUserList.listIterator();
                        Intrinsics.checkExpressionValueIsNotNull(listIterator, "mBankNameUserList.listIterator()");
                        com.paytm.paymentsettings.common.utils.LNd998w.MY3jR mY3jR = com.paytm.paymentsettings.common.utils.LNd998w.eszJ2B0a;
                        Intrinsics.checkExpressionValueIsNotNull(str, str3);
                        String strAXYSYCVY = mY3jR.aXYSYCVY(str);
                        HashMap<String, ArrayList<String>> map4 = this.mUserIdMap;
                        listIterator.add(new p676w6.MY3jR(strAXYSYCVY, str2, map4 != null ? map4.get(str) : null, false, str));
                    } else {
                        ListIterator<p676w6.MY3jR> listIterator2 = this.mBankNameUserList.listIterator();
                        Intrinsics.checkExpressionValueIsNotNull(listIterator2, "mBankNameUserList.listIterator()");
                        boolean z10 = false;
                        while (listIterator2.hasNext()) {
                            p676w6.MY3jR next = listIterator2.next();
                            Intrinsics.checkExpressionValueIsNotNull(next, "iterator.next()");
                            p676w6.MY3jR mY3jR2 = next;
                            if (StringsKt.equals$default(mY3jR2.getMBankChannelCode(), str, false, 2, null)) {
                                HashMap<String, ArrayList<String>> map5 = this.mUserIdMap;
                                mY3jR2.setMUserNameList(map5 != null ? map5.get(str) : null);
                                listIterator2.set(mY3jR2);
                                z10 = true;
                            }
                        }
                        if (!z10) {
                            com.paytm.paymentsettings.common.utils.LNd998w.MY3jR mY3jR3 = com.paytm.paymentsettings.common.utils.LNd998w.eszJ2B0a;
                            Intrinsics.checkExpressionValueIsNotNull(str, str3);
                            String strAXYSYCVY2 = mY3jR3.aXYSYCVY(str);
                            HashMap<String, ArrayList<String>> map6 = this.mUserIdMap;
                            listIterator2.add(new p676w6.MY3jR(strAXYSYCVY2, str2, map6 != null ? map6.get(str) : null, false, str));
                        }
                    }
                }
            }
            p705x6.MY3jR mY3jR4 = this.mBankUserAdapter;
            if (mY3jR4 != null) {
                mY3jR4.notifyDataSetChanged();
            }
        }
        Lx1jI.um2Aw(this);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends RecyclerView.U080F {
        public final Context gmzPK;
        public final int[] njNibPNp;
        public Drawable vo5p9AUA;

        public MY3jR(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            this.gmzPK = context;
            int[] iArr = {R.attr.listDivider};
            this.njNibPNp = iArr;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
            this.vo5p9AUA = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void onDraw(Canvas c10, RecyclerView parent, RecyclerView.IMpOqqn state) {
            Intrinsics.checkParameterIsNotNull(c10, "c");
            Intrinsics.checkParameterIsNotNull(parent, "parent");
            Intrinsics.checkParameterIsNotNull(state, "state");
            int paddingLeft = parent.getPaddingLeft() + com.paytm.paymentsettings.common.utils.LNd998w.eszJ2B0a.eszJ2B0a(this.gmzPK, 36);
            int width = parent.getWidth() - parent.getPaddingRight();
            int childCount = parent.getChildCount() - 1;
            for (int i10 = 0; i10 < childCount; i10++) {
                View child = parent.getChildAt(i10);
                Intrinsics.checkExpressionValueIsNotNull(child, "child");
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                if (layoutParams == null) {
                    throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                }
                int bottom = child.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).bottomMargin;
                Drawable drawable = this.vo5p9AUA;
                Integer numValueOf = drawable != null ? Integer.valueOf(drawable.getIntrinsicHeight()) : null;
                if (numValueOf == null) {
                    Intrinsics.throwNpe();
                }
                int iIntValue = numValueOf.intValue() + bottom;
                Drawable drawable2 = this.vo5p9AUA;
                if (drawable2 != null) {
                    drawable2.setBounds(paddingLeft, bottom, width, iIntValue);
                }
                Drawable drawable3 = this.vo5p9AUA;
                if (drawable3 != null) {
                    drawable3.draw(c10);
                }
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, int i10) {
            this(context);
            Intrinsics.checkParameterIsNotNull(context, "context");
            this.vo5p9AUA = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
        }
    }
}
