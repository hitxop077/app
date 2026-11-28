package net.one97.paytm.vipcashback.activity;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UjGBKKw;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.MerchantStage;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.vipcashback.fragment.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R2\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!¨\u0006$"}, d2 = {"Lnet/one97/paytm/vipcashback/activity/MerchantPaymentDetailsActivity;", "Lnet/one97/paytm/vipcashback/activity/AJRCashBackBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "nhkrxQ", "", "xINpNt2d", "Ljava/lang/String;", "i2VlO", "()Ljava/lang/String;", "ytgMq", "(Ljava/lang/String;)V", "mGameId", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/MerchantStage;", "Lkotlin/collections/ArrayList;", "fdmP9GD", "Ljava/util/ArrayList;", "xnFvJEz", "()Ljava/util/ArrayList;", "qLTwSRg", "(Ljava/util/ArrayList;)V", "mStages", "Lcom/google/android/material/tabs/TabLayout;", "vskcqLTQ", "Lcom/google/android/material/tabs/TabLayout;", "tabLayout", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MerchantPaymentDetailsActivity extends AJRCashBackBaseActivity {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ArrayList mStages;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TabLayout tabLayout;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String mGameId;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends UjGBKKw {
        public MY3jR() {
            super(MerchantPaymentDetailsActivity.this.getSupportFragmentManager());
        }

        @Override // androidx.viewpager.widget.MY3jR
        public int getCount() {
            return MerchantPaymentDetailsActivity.this.xnFvJEz().size();
        }

        @Override // androidx.fragment.app.UjGBKKw
        public Fragment getItem(int i10) {
            Qq2TyU2J.Companion mY3jR = Qq2TyU2J.INSTANCE;
            String strI2VlO = MerchantPaymentDetailsActivity.this.i2VlO();
            Object obj = MerchantPaymentDetailsActivity.this.xnFvJEz().get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            return mY3jR.eszJ2B0a(strI2VlO, (MerchantStage) obj);
        }

        @Override // androidx.viewpager.widget.MY3jR
        public CharSequence getPageTitle(int i10) {
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendOpenScreenWithDeviceInfo("\"/business-app/cashback_details/payment_details/\"" + ((MerchantStage) MerchantPaymentDetailsActivity.this.xnFvJEz().get(i10)).getStageScreenConstruct1(), CommonUtility.eszJ2B0a.bzHsCEa(), MerchantPaymentDetailsActivity.this);
            return ((MerchantStage) MerchantPaymentDetailsActivity.this.xnFvJEz().get(i10)).getStageScreenConstruct1();
        }
    }

    public static final void sRtu3PUY(MerchantPaymentDetailsActivity merchantPaymentDetailsActivity, View view) {
        merchantPaymentDetailsActivity.finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    public final String i2VlO() {
        String str = this.mGameId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mGameId");
        return null;
    }

    public final void nhkrxQ() {
        TabLayout tabLayout = this.tabLayout;
        TabLayout tabLayout2 = null;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        tabLayout.setSelectedTabIndicatorColor(getResources().getColor(Kc.RFQ3AA8.excl_color_00b9f5));
        TabLayout tabLayout3 = this.tabLayout;
        if (tabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout3 = null;
        }
        tabLayout3.setSelectedTabIndicatorHeight(getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_3dp));
        TabLayout tabLayout4 = this.tabLayout;
        if (tabLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout4 = null;
        }
        tabLayout4.setTabTextColors(Color.parseColor("#b8c2cb"), Color.parseColor("#000000"));
        TabLayout tabLayout5 = this.tabLayout;
        if (tabLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout5 = null;
        }
        tabLayout5.setTabGravity(1);
        TabLayout tabLayout6 = this.tabLayout;
        if (tabLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout6 = null;
        }
        tabLayout6.setTabMode(0);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_12dp);
        TabLayout tabLayout7 = this.tabLayout;
        if (tabLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout7 = null;
        }
        tabLayout7.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
        TabLayout tabLayout8 = this.tabLayout;
        if (tabLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout8 = null;
        }
        if (tabLayout8.getChildAt(0) instanceof ViewGroup) {
            TabLayout tabLayout9 = this.tabLayout;
            if (tabLayout9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            } else {
                tabLayout2 = tabLayout9;
            }
            View childAt = tabLayout2.getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) childAt;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt2 = viewGroup.getChildAt(i10);
                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup2 = (ViewGroup) childAt2;
                int childCount2 = viewGroup2.getChildCount();
                for (int i11 = 0; i11 < childCount2; i11++) {
                    View childAt3 = viewGroup2.getChildAt(i11);
                    Intrinsics.checkNotNullExpressionValue(childAt3, "getChildAt(...)");
                    if (childAt3 instanceof TextView) {
                        TextView textView = (TextView) childAt3;
                        textView.setTextSize(textView.getResources().getDimensionPixelOffset(Kc.LNd998w.dimen_14sp));
                        textView.setPadding(0, 0, 0, dimensionPixelOffset);
                        textView.setTypeface(Typeface.DEFAULT_BOLD);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        textView.setSingleLine(true);
                    }
                }
            }
        }
    }

    @Override // net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(Mp.GU39Hcg.activity_merchant_payment_details);
        this.tabLayout = (TabLayout) findViewById(Mp.W7Cnq5.tabLayout);
        String stringExtra = getIntent().getStringExtra(p497q7.SFMiYa.CASHBACK_OFFER_ID);
        if (stringExtra == null) {
            stringExtra = "";
        }
        ytgMq(stringExtra);
        Serializable serializableExtra = getIntent().getSerializableExtra("stageItems");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.common.entity.vipcashback.MerchantStage>");
        qLTwSRg((ArrayList) serializableExtra);
        MY3jR mY3jR = new MY3jR();
        ViewPager viewPager = (ViewPager) findViewById(Mp.W7Cnq5.viewPager);
        viewPager.setAdapter(mY3jR);
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        tabLayout.setupWithViewPager(viewPager);
        nhkrxQ();
        ((ImageView) findViewById(Mp.W7Cnq5.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.activity.RkdvoZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MerchantPaymentDetailsActivity.sRtu3PUY(this.njNibPNp, view);
            }
        });
    }

    public final void qLTwSRg(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mStages = arrayList;
    }

    public final ArrayList xnFvJEz() {
        ArrayList arrayList = this.mStages;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mStages");
        return null;
    }

    public final void ytgMq(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mGameId = str;
    }
}
