package com.paytmbank.walletnew;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.utilitycommon.d;
import com.paytmbank.walletnew.walletlanding.model.AMSubWallet;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.UserWalletFreezeDetails;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Xuk0Xw extends RecyclerView.GMtmhHQ {
    public final UHllT gmzPK;
    public final T0 njNibPNp;
    public final x0 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements H1bwTCnZ.MY3jR {
        public final /* synthetic */ List aXYSYCVY;
        public final /* synthetic */ List eLbhX59K;

        public AAnYcst(List list, List list2) {
            this.aXYSYCVY = list;
            this.eLbhX59K = list2;
        }

        @Override // com.paytmbank.walletnew.H1bwTCnZ.MY3jR
        public void a(int i10) {
            Xuk0Xw.this.aNB31q().ksKCnVS(this.aXYSYCVY, (AMSubWallet) this.eLbhX59K.get(i10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[WNxFDvX.values().length];
            try {
                iArr[WNxFDvX.FREEZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WNxFDvX.INACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WNxFDvX.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Xuk0Xw(T0 binding, x0 x0Var, UHllT listener) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = binding;
        this.vo5p9AUA = x0Var;
        this.gmzPK = listener;
    }

    public static final void eTQUrp(Xuk0Xw xuk0Xw, View view) {
        xuk0Xw.sMxPLer();
    }

    public static final void fk0tr(Xuk0Xw xuk0Xw, String str, WNxFDvX wNxFDvX, String str2, UserWalletFreezeDetails userWalletFreezeDetails, View view) {
        if (xuk0Xw.gmzPK.i()) {
            if (str == null || str.length() == 0) {
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName("SFWalletLandingFragment", "showBannerDetails()", String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOG_DATA", "WALLET_LANDING", null, 32, null), "Banner CTA deep link is null or empty, Legacy banner type: " + wNxFDvX.name() + " CTA text: " + str2, str != null ? str : "");
            } else {
                String strIvfTYNl = Latkr.eszJ2B0a.ivfTYNl(str);
                int i10 = MY3jR.eszJ2B0a[wNxFDvX.ordinal()];
                if (i10 == 1) {
                    UHllT uHllT = xuk0Xw.gmzPK;
                    String walletRbiState = userWalletFreezeDetails.getWalletRbiState();
                    String strValueOf = String.valueOf(userWalletFreezeDetails.getFreezeStatus());
                    String freezeCode = userWalletFreezeDetails.getFreezeCode();
                    uHllT.xINpNt2d("freeze_banner_cta_clicked", strIvfTYNl, CollectionsKt.arrayListOf("source_gtm", "", "", "", walletRbiState, strValueOf, freezeCode == null ? "" : freezeCode, SDKConstants.FALSE));
                } else if (i10 == 2) {
                    UHllT uHllT2 = xuk0Xw.gmzPK;
                    String walletRbiState2 = userWalletFreezeDetails.getWalletRbiState();
                    String strValueOf2 = String.valueOf(userWalletFreezeDetails.getFreezeStatus());
                    String freezeCode2 = userWalletFreezeDetails.getFreezeCode();
                    uHllT2.xINpNt2d("inactive_banner_cta_clicked", strIvfTYNl, CollectionsKt.arrayListOf("source_gtm", "", "", "", walletRbiState2, strValueOf2, freezeCode2 == null ? "" : freezeCode2, "true"));
                } else if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if (str == null || str.length() == 0) {
            return;
        }
        xuk0Xw.gmzPK.e(str);
    }

    public static final void jdF33N(Xuk0Xw xuk0Xw, PaytmBalanceWalletInteropCta paytmBalanceWalletInteropCta, View view) {
        UHllT uHllT = xuk0Xw.gmzPK;
        if (uHllT != null) {
            uHllT.f(GAConstants.EVENT_ACTION_VPA_CLICKED);
        }
        xuk0Xw.ceTXybVl(paytmBalanceWalletInteropCta != null ? paytmBalanceWalletInteropCta.getUrl() : null);
    }

    public static final void m7KrVcu(Xuk0Xw xuk0Xw, PaytmBalanceWalletInteropCta paytmBalanceWalletInteropCta, View view) {
        xuk0Xw.ceTXybVl(paytmBalanceWalletInteropCta != null ? paytmBalanceWalletInteropCta.getUrl() : null);
    }

    public static final void nyeBEo(Xuk0Xw xuk0Xw, AmCta amCta, View view) {
        xuk0Xw.gmzPK.n40GqHTQ(amCta);
    }

    public static final void sVizei(Xuk0Xw xuk0Xw, View view) {
        xuk0Xw.sMxPLer();
    }

    public static final void wtGiK9b(Xuk0Xw xuk0Xw, DUbrP2J.MY3jR mY3jR, WNxFDvX wNxFDvX, String str, int i10, String str2, View view) {
        String strName;
        if (xuk0Xw.gmzPK.i()) {
            String strB = mY3jR.b();
            if (strB != null && strB.length() != 0) {
                String strIvfTYNl = Latkr.eszJ2B0a.ivfTYNl(mY3jR.b());
                int i11 = wNxFDvX == null ? -1 : MY3jR.eszJ2B0a[wNxFDvX.ordinal()];
                if (i11 == 1) {
                    xuk0Xw.gmzPK.xINpNt2d("freeze_banner_cta_clicked", strIvfTYNl, CollectionsKt.arrayListOf("source_bff_api", "", "", "", str, String.valueOf(i10), str2, SDKConstants.FALSE));
                } else if (i11 == 2) {
                    xuk0Xw.gmzPK.xINpNt2d("inactive_banner_cta_clicked", strIvfTYNl, CollectionsKt.arrayListOf("source_bff_api", "", "", "", str, String.valueOf(i10), str2, "true"));
                }
                xuk0Xw.gmzPK.e(mY3jR.b());
                return;
            }
            HawkEyeFlowName hawkEyeFlowName = new HawkEyeFlowName("SFWalletLandingFragment", "showWalletFreezeStatus()", String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOG_DATA", "WALLET_LANDING", null, 32, null);
            if (wNxFDvX == null || (strName = wNxFDvX.name()) == null) {
                strName = "";
            }
            String str3 = "Banner CTA deep link is null or empty, API driven type: " + strName + " CTA text: " + mY3jR.c();
            String strB2 = mY3jR.b();
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, hawkEyeFlowName, str3, strB2 != null ? strB2 : "");
        }
    }

    public final void a(int i10) {
        View view;
        T0 t10 = this.njNibPNp;
        if (t10 == null || (view = t10.f3050r) == null) {
            return;
        }
        view.setVisibility(i10);
    }

    public final UHllT aNB31q() {
        return this.gmzPK;
    }

    public final CharSequence bsO5Vo(String str, String str2) {
        if (str == null || str.length() == 0) {
            return str2 == null ? "" : str2;
        }
        if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "_", false, 2, (Object) null)) {
            return str;
        }
        d dVar = d.eszJ2B0a;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iEszJ2B0a = dVar.eszJ2B0a(context, str);
        if (iEszJ2B0a != 0) {
            return this.itemView.getContext().getResources().getString(iEszJ2B0a);
        }
        return str2 == null ? "" : str2;
    }

    public final void c1pvtY(final WNxFDvX wNxFDvX, final DUbrP2J.MY3jR mY3jR, final String str, final int i10, final String str2) {
        String strA;
        String strB;
        String strName;
        String strC;
        mK94T(this.njNibPNp, 8);
        this.njNibPNp.f3037e.setVisibility(8);
        this.njNibPNp.f3036d.f2384f.setVisibility(8);
        this.njNibPNp.f3036d.f2384f.setDisplayedChild(0);
        if (mY3jR != null) {
            TextView textView = this.njNibPNp.f3037e;
            String strE = mY3jR.e();
            if (strE == null || strE.length() == 0) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(mY3jR.e());
            }
            if (wNxFDvX == WNxFDvX.INACTIVE) {
                mK94T(this.njNibPNp, 0);
            }
            String strD = mY3jR.d();
            if ((strD == null || strD.length() == 0) && (((strA = mY3jR.a()) == null || strA.length() == 0) && ((strB = mY3jR.b()) == null || strB.length() == 0 || (strC = mY3jR.c()) == null || strC.length() == 0))) {
                this.njNibPNp.f3036d.f2384f.setVisibility(8);
                HawkEyeFlowName hawkEyeFlowName = new HawkEyeFlowName("SFWalletLandingFragment", "showWalletFreezeStatus()", String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOG_DATA", "WALLET_LANDING", null, 32, null);
                if (wNxFDvX == null || (strName = wNxFDvX.name()) == null) {
                    strName = "";
                }
                String str3 = "Freeze/Inactive banner not visible from API: " + strName + ", because all value coming empty";
                String strB2 = mY3jR.b();
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, hawkEyeFlowName, str3, strB2 != null ? strB2 : "");
                return;
            }
            this.njNibPNp.f3036d.f2384f.setVisibility(0);
            H0 h10 = this.njNibPNp.f3036d;
            String strD2 = mY3jR.d();
            if (strD2 == null || strD2.length() == 0) {
                h10.f2382d.setVisibility(8);
            } else {
                h10.f2382d.setVisibility(0);
                h10.f2382d.setText(mY3jR.d());
            }
            String strA2 = mY3jR.a();
            if (strA2 == null || strA2.length() == 0) {
                h10.f2380b.setVisibility(8);
            } else {
                h10.f2380b.setVisibility(0);
                h10.f2380b.setText(mY3jR.a());
            }
            String strC2 = mY3jR.c();
            if (strC2 == null || strC2.length() == 0) {
                h10.f2379a.setVisibility(8);
            } else {
                h10.f2379a.setVisibility(0);
                h10.f2379a.setText(mY3jR.c());
                h10.f2379a.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.F913YR
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Xuk0Xw.wtGiK9b(this.njNibPNp, mY3jR, wNxFDvX, str, i10, str2, view);
                    }
                });
            }
            if (this.gmzPK.k()) {
                return;
            }
            this.gmzPK.a(true);
            if (this.gmzPK.i()) {
                String strIvfTYNl = Latkr.eszJ2B0a.ivfTYNl(mY3jR.b());
                int i11 = wNxFDvX == null ? -1 : MY3jR.eszJ2B0a[wNxFDvX.ordinal()];
                if (i11 == 1) {
                    this.gmzPK.xINpNt2d("freeze_banner_text_visibility", strIvfTYNl, CollectionsKt.arrayListOf("source_bff_api", "", "", "", str, String.valueOf(i10), str2, SDKConstants.FALSE));
                } else {
                    if (i11 != 2) {
                        return;
                    }
                    this.gmzPK.xINpNt2d("inactive_banner_text_visibility", strIvfTYNl, CollectionsKt.arrayListOf("source_bff_api", "", "", "", str, String.valueOf(i10), str2, "true"));
                }
            }
        }
    }

    public final void ceTXybVl(String str) {
        UHllT uHllT = this.gmzPK;
        if (uHllT != null) {
            uHllT.e(str);
        }
    }

    public final void d3penA(ArrayList arrayList) {
        x0 x0Var = this.vo5p9AUA;
        Unit unit = null;
        if (!TextUtils.isEmpty(x0Var != null ? x0Var.wbdsoq() : null)) {
            x0 x0Var2 = this.vo5p9AUA;
            Boolean boolValueOf = x0Var2 != null ? Boolean.valueOf(x0Var2.gW1Jxr()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                Integer numValueOf = arrayList != null ? Integer.valueOf(arrayList.size()) : null;
                Intrinsics.checkNotNull(numValueOf);
                if (numValueOf.intValue() > 0) {
                    a(0);
                    if (arrayList != null) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            final PaytmBalanceWalletInteropCta paytmBalanceWalletInteropCta = (PaytmBalanceWalletInteropCta) it2.next();
                            if (paytmBalanceWalletInteropCta != null) {
                                if (StringsKt.equals(paytmBalanceWalletInteropCta.getTag(), UtilsConstants.VPA_DETAILS_TAG, true)) {
                                    ImageView imageView = (ImageView) this.njNibPNp.f3050r.findViewById(IN53Wicu.vpaimgView);
                                    TextView textView = (TextView) this.njNibPNp.f3050r.findViewById(IN53Wicu.vpaTextView);
                                    if (imageView != null) {
                                        String imageUrl = paytmBalanceWalletInteropCta.getImageUrl();
                                        if (imageUrl == null || imageUrl.length() == 0) {
                                            imageView.setVisibility(8);
                                        } else {
                                            imageView.setVisibility(0);
                                            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                                            Context context = this.itemView.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), paytmBalanceWalletInteropCta.getImageUrl(), null, 2, null), imageView, null, 2, null);
                                        }
                                    }
                                    if (textView != null) {
                                        String name = paytmBalanceWalletInteropCta.getName();
                                        x0 x0Var3 = this.vo5p9AUA;
                                        textView.setText(name + " " + (x0Var3 != null ? x0Var3.wbdsoq() : null));
                                    }
                                    if (textView != null) {
                                        textView.setEllipsize(null);
                                    }
                                    if (textView != null) {
                                        textView.setMovementMethod(new ScrollingMovementMethod());
                                    }
                                    if (textView != null) {
                                        textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.R8q743X
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                Xuk0Xw.jdF33N(this.njNibPNp, paytmBalanceWalletInteropCta, view);
                                            }
                                        });
                                    }
                                } else if (StringsKt.equals(paytmBalanceWalletInteropCta.getTag(), UtilsConstants.KNOW_MORE_TAG, true)) {
                                    TextView textView2 = (TextView) this.njNibPNp.f3050r.findViewById(IN53Wicu.linktextView);
                                    if (textView2 != null) {
                                        textView2.setVisibility(0);
                                    }
                                    if (textView2 != null) {
                                        textView2.setText(paytmBalanceWalletInteropCta.getName());
                                    }
                                    if (textView2 != null) {
                                        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Y90ykx
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                Xuk0Xw.m7KrVcu(this.njNibPNp, paytmBalanceWalletInteropCta, view);
                                            }
                                        });
                                    }
                                }
                            }
                        }
                        unit = Unit.INSTANCE;
                    }
                } else {
                    a(8);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    a(8);
                    return;
                }
                return;
            }
        }
        a(8);
    }

    public final void eImdmIyv(final WNxFDvX wNxFDvX, final UserWalletFreezeDetails userWalletFreezeDetails, String str, String str2, String str3, String str4, String str5, String str6, String str7, final String str8, String str9, final String str10) {
        TextView textView = this.njNibPNp.f3037e;
        textView.setVisibility(0);
        textView.setText(bsO5Vo(str, str2));
        if (d.eszJ2B0a.sMxPLer(str3)) {
            textView.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(str3)));
        }
        H0 h10 = this.njNibPNp.f3036d;
        h10.f2384f.setVisibility(0);
        h10.f2382d.setText(bsO5Vo(str4, str5));
        h10.f2380b.setText(bsO5Vo(str6, str7));
        h10.f2379a.setVisibility(0);
        h10.f2379a.setText(bsO5Vo(str9, str10));
        h10.f2379a.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.XVyQ5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Xuk0Xw.fk0tr(this.njNibPNp, str8, wNxFDvX, str10, userWalletFreezeDetails, view);
            }
        });
        if (this.gmzPK.k()) {
            return;
        }
        this.gmzPK.a(true);
        if (this.gmzPK.i()) {
            String strIvfTYNl = Latkr.eszJ2B0a.ivfTYNl(str8);
            int i10 = MY3jR.eszJ2B0a[wNxFDvX.ordinal()];
            if (i10 == 1) {
                UHllT uHllT = this.gmzPK;
                String walletRbiState = userWalletFreezeDetails.getWalletRbiState();
                String strValueOf = String.valueOf(userWalletFreezeDetails.getFreezeStatus());
                String freezeCode = userWalletFreezeDetails.getFreezeCode();
                uHllT.xINpNt2d("freeze_banner_text_visibility", strIvfTYNl, CollectionsKt.arrayListOf("source_gtm", "", "", "", walletRbiState, strValueOf, freezeCode == null ? "" : freezeCode, SDKConstants.FALSE));
                return;
            }
            if (i10 != 2) {
                return;
            }
            UHllT uHllT2 = this.gmzPK;
            String walletRbiState2 = userWalletFreezeDetails.getWalletRbiState();
            String strValueOf2 = String.valueOf(userWalletFreezeDetails.getFreezeStatus());
            String freezeCode2 = userWalletFreezeDetails.getFreezeCode();
            uHllT2.xINpNt2d("inactive_banner_text_visibility", strIvfTYNl, CollectionsKt.arrayListOf("source_gtm", "", "", "", walletRbiState2, strValueOf2, freezeCode2 == null ? "" : freezeCode2, "true"));
        }
    }

    public final void egsKh(Object paytmBalance) {
        androidx.lifecycle.AfGFIA afGFIAQ621agW;
        Intrinsics.checkNotNullParameter(paytmBalance, "paytmBalance");
        T0 t10 = this.njNibPNp;
        if (paytmBalance instanceof AmPaytmBalance) {
            TextView textView = t10.f3047o;
            AmPaytmBalance amPaytmBalance = (AmPaytmBalance) paytmBalance;
            String title = amPaytmBalance.getTitle();
            if (title == null) {
                title = this.itemView.getContext().getString(KOcix7AQ.am_paytm_balance);
                Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            }
            textView.setText(title);
            String imageUrl = amPaytmBalance.getImageUrl();
            Boolean bool = null;
            if (imageUrl == null || imageUrl.length() == 0) {
                t10.f3053u.setImageResource(VxC6IxVA.ic_wallet_bal_copy);
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), amPaytmBalance.getImageUrl(), null, 2, null), t10.f3053u, null, 2, null);
            }
            ArrayList topCtaItemList = amPaytmBalance.getTopCtaItemList();
            if (topCtaItemList == null) {
                topCtaItemList = new ArrayList();
            }
            if (topCtaItemList.size() > 0) {
                LinearLayout topCtasContainer = t10.f3046n;
                Intrinsics.checkNotNullExpressionValue(topCtasContainer, "topCtasContainer");
                Context context2 = this.njNibPNp.f3046n.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                myMyVU(topCtaItemList, topCtasContainer, context2);
            }
            d3penA(amPaytmBalance.getBottomViewItemList());
            z3luKc(amPaytmBalance.getTotalBalance());
            f4bPf(amPaytmBalance.getSubWalletList());
            rrOpSI(amPaytmBalance.getIsWalletLoaderVisible());
            String string = this.njNibPNp.f3043k.getText().toString();
            String cachedKycStatus = amPaytmBalance.getCachedKycStatus();
            if (cachedKycStatus == null || cachedKycStatus.length() == 0 || !Intrinsics.areEqual(cachedKycStatus, "PAYTM_BASIC_PLUS_CASH_LOADING")) {
                this.njNibPNp.f3035c.setVisibility(8);
            } else if (amPaytmBalance.getMinKycCashLoadingExpired()) {
                this.njNibPNp.f3035c.setText(this.itemView.getContext().getString(KOcix7AQ.wallet_expired_upgrade_now));
                this.njNibPNp.f3035c.setVisibility(0);
            } else {
                long minKycCashLoadingExpiryDate = amPaytmBalance.getMinKycCashLoadingExpiryDate();
                Long lValueOf = Long.valueOf(minKycCashLoadingExpiryDate);
                if (minKycCashLoadingExpiryDate <= 0) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    String str = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date(lValueOf.longValue()));
                    this.njNibPNp.f3035c.setText(this.itemView.getContext().getString(KOcix7AQ.expired_date) + " " + str);
                    this.njNibPNp.f3035c.setVisibility(0);
                } else {
                    this.njNibPNp.f3035c.setVisibility(8);
                }
            }
            if (amPaytmBalance.getWalletFreezeDetailsNew() != null) {
                ydGaB1bU(com.paytmbank.walletnew.utilitycommon.XbU7b.eLbhX59K(amPaytmBalance.getTotalBalance(), amPaytmBalance.getCachedFreezeCode(), Boolean.valueOf(StringsKt.equals(amPaytmBalance.getCachedUserState(), "ACTIVE", true)), this.gmzPK, string));
                c1pvtY(amPaytmBalance.getWalletFreezeType(), amPaytmBalance.getWalletFreezeDetailsNew(), amPaytmBalance.getCachedKycStatus(), amPaytmBalance.getCachedFreezeStatus(), amPaytmBalance.getCachedFreezeCode());
            } else if (amPaytmBalance.getWalletFreezeDetails() != null) {
                Double totalBalance = amPaytmBalance.getTotalBalance();
                UserWalletFreezeDetails walletFreezeDetails = amPaytmBalance.getWalletFreezeDetails();
                String freezeCode = walletFreezeDetails != null ? walletFreezeDetails.getFreezeCode() : null;
                x0 x0Var = this.vo5p9AUA;
                if (x0Var != null && (afGFIAQ621agW = x0Var.q621agW()) != null) {
                    bool = (Boolean) afGFIAQ621agW.getValue();
                }
                ydGaB1bU(com.paytmbank.walletnew.utilitycommon.XbU7b.eLbhX59K(totalBalance, freezeCode, bool, this.gmzPK, string));
                sgXstV(amPaytmBalance.getWalletFreezeDetails());
            } else if (amPaytmBalance.getWalletFreezeType() == WNxFDvX.INACTIVE) {
                mK94T(this.njNibPNp, 0);
            } else {
                mK94T(this.njNibPNp, 8);
            }
            t10.f3039g.requestFocus();
            t10.f3041i.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.LcwHaE
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Xuk0Xw.eTQUrp(this.njNibPNp, view);
                }
            });
            t10.f3049q.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.UmEcNy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Xuk0Xw.sVizei(this.njNibPNp, view);
                }
            });
        }
    }

    public final void f4bPf(List list) {
        this.njNibPNp.f3034b.setVisibility(8);
        if (list == null || list.isEmpty()) {
            return;
        }
        List listV = this.gmzPK.v();
        List listFIz14cTt = fIz14cTt(list);
        x0 x0Var = this.vo5p9AUA;
        if (x0Var != null) {
            x0Var.lfkSI(listFIz14cTt);
        }
        RecyclerView recyclerView = (RecyclerView) this.njNibPNp.f3034b.findViewById(IN53Wicu.rv_wallet_balances);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.itemView.getContext()));
        recyclerView.setAdapter(new H1bwTCnZ(this.gmzPK.o(), listFIz14cTt, new AAnYcst(listV, list)));
        if (!this.gmzPK.m()) {
            x0 x0Var2 = this.vo5p9AUA;
            if (x0Var2 != null) {
                x0Var2.iAHTCl();
            }
            this.njNibPNp.f3034b.setVisibility(8);
            return;
        }
        x0 x0Var3 = this.vo5p9AUA;
        if (x0Var3 != null) {
            x0Var3.vZ7b2();
        }
        this.njNibPNp.f3034b.setVisibility(0);
        gOqrBax();
    }

    public final List fIz14cTt(List list) {
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AMSubWallet aMSubWallet = (AMSubWallet) obj;
            int size = list.size() - 1;
            for (int i12 = i11; i12 < size; i12++) {
                if (aMSubWallet.getSubWalletType() == ((AMSubWallet) list.get(i12)).getSubWalletType()) {
                    AMSubWallet aMSubWallet2 = (AMSubWallet) mutableList.get(i12);
                    aMSubWallet2.setBalance(aMSubWallet2.getBalance() + aMSubWallet.getBalance());
                    mutableList.remove(aMSubWallet);
                }
            }
            i10 = i11;
        }
        return mutableList;
    }

    public final void gOqrBax() {
        List<AMSubWallet> listJG8vLKI;
        if (!this.gmzPK.d() || this.gmzPK.j().c()) {
            return;
        }
        this.gmzPK.j().c(true);
        x0 x0Var = this.vo5p9AUA;
        if (x0Var == null || (listJG8vLKI = x0Var.jG8vLKI()) == null) {
            return;
        }
        for (AMSubWallet aMSubWallet : listJG8vLKI) {
            UHllT uHllT = this.gmzPK;
            String displayName = aMSubWallet.getDisplayName();
            if (displayName == null) {
                displayName = "";
            }
            UHllT.MY3jR.eszJ2B0a(uHllT, "custom_event", GAConstants.EVENT_ACTION_WIDGET_ITEM_LOADED, CollectionsKt.arrayListOf(displayName, "", "", "", String.valueOf(aMSubWallet.getSubWalletType())), null, 8, null);
        }
    }

    public final void hOK23P5() {
        mK94T(this.njNibPNp, 8);
        this.njNibPNp.f3037e.setVisibility(8);
        this.njNibPNp.f3036d.f2384f.setVisibility(8);
        this.njNibPNp.f3036d.f2384f.setDisplayedChild(0);
    }

    public final void mK94T(T0 t10, int i10) {
        this.gmzPK.qCP0O(i10 == 0);
        t10.f3045m.setVisibility(i10);
    }

    public final void myMyVU(List list, LinearLayout linearLayout, Context context) {
        linearLayout.removeAllViews();
        int size = list.size();
        int iCoerceIn = RangesKt.coerceIn(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.PB_WALLET_MAX_ITEM_PER_ROW, 4), 1, 4);
        int i10 = ((size + iCoerceIn) - 1) / iCoerceIn;
        int i11 = 0;
        while (i11 < i10) {
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = i11 > 0 ? c.eszJ2B0a.eszJ2B0a(8) : 0;
            linearLayout2.setLayoutParams(layoutParams);
            linearLayout2.setWeightSum(iCoerceIn);
            for (int i12 = 0; i12 < iCoerceIn; i12++) {
                int i13 = (i11 * iCoerceIn) + i12;
                if (i13 >= size) {
                    break;
                }
                View viewN84TFkA9 = n84TFkA9((AmCta) list.get(i13));
                if (viewN84TFkA9 != null) {
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    c cVar = c.eszJ2B0a;
                    layoutParams2.setMarginStart(cVar.eszJ2B0a(4));
                    layoutParams2.setMarginEnd(cVar.eszJ2B0a(4));
                    viewN84TFkA9.setLayoutParams(layoutParams2);
                }
                linearLayout2.addView(viewN84TFkA9);
            }
            linearLayout.addView(linearLayout2);
            i11++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x015b A[PHI: r2
  0x015b: PHI (r2v10 java.lang.String) = (r2v9 java.lang.String), (r2v16 java.lang.String) binds: [B:66:0x0166, B:61:0x0158] A[DONT_GENERATE, DONT_INLINE]] */
    public final View n84TFkA9(final AmCta amCta) {
        String title;
        String bgColor;
        String text;
        String text2;
        View viewInflate = LayoutInflater.from(this.itemView.getContext()).inflate(UpCEL.am_sf_custom_action_item, (ViewGroup) this.njNibPNp.f3046n, false);
        TextView textView = (TextView) viewInflate.findViewById(IN53Wicu.cta_tv);
        ImageView imageView = (ImageView) viewInflate.findViewById(IN53Wicu.cta_image);
        String icon = amCta.getIcon();
        if (icon == null || icon.length() == 0) {
            Integer image = amCta.getImage();
            if (image != null) {
                imageView.setImageResource(image.intValue());
            }
        } else {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), amCta.getIcon(), null, 2, null), imageView, null, 2, null);
        }
        TextView textView2 = (TextView) viewInflate.findViewById(IN53Wicu.tag);
        Tag tag = amCta.getTag();
        if (tag != null && (bgColor = tag.getBgColor()) != null && bgColor.length() != 0 && (text = tag.getText()) != null && text.length() != 0) {
            textView2.setVisibility(0);
            String key = tag.getKey();
            if (key == null || key.length() == 0) {
                text2 = tag.getText();
            } else {
                String key2 = tag.getKey();
                if (key2 == null || !StringsKt.contains$default((CharSequence) key2, (CharSequence) "_", false, 2, (Object) null)) {
                    text2 = tag.getKey();
                } else {
                    d dVar = d.eszJ2B0a;
                    Context context2 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    int iEszJ2B0a = dVar.eszJ2B0a(context2, tag.getKey());
                    text2 = iEszJ2B0a != 0 ? this.itemView.getResources().getString(iEszJ2B0a) : tag.getText();
                }
            }
            textView2.setText(text2);
            Integer size = tag.getSize();
            textView2.setTextSize(2, size != null ? size.intValue() : 10.0f);
            d dVar2 = d.eszJ2B0a;
            if (dVar2.sMxPLer(tag.getFgColor())) {
                textView2.setTextColor(Color.parseColor(tag.getFgColor()));
            }
            if (dVar2.sMxPLer(tag.getBgColor())) {
                textView2.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(tag.getBgColor())));
            }
        }
        String titleKey = amCta.getTitleKey();
        String titleKey2 = "";
        if (titleKey == null || titleKey.length() == 0) {
            title = amCta.getTitle();
            if (title != null) {
                titleKey2 = title;
            }
        } else {
            String titleKey3 = amCta.getTitleKey();
            if (titleKey3 == null || !StringsKt.contains$default((CharSequence) titleKey3, (CharSequence) "_", false, 2, (Object) null)) {
                titleKey2 = amCta.getTitleKey();
            } else {
                d dVar3 = d.eszJ2B0a;
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                int iEszJ2B0a2 = dVar3.eszJ2B0a(context3, amCta.getTitleKey());
                if (iEszJ2B0a2 != 0) {
                    titleKey2 = this.itemView.getResources().getString(iEszJ2B0a2);
                } else {
                    title = amCta.getTitle();
                    if (title != null) {
                        titleKey2 = title;
                    }
                }
            }
        }
        textView.setText(titleKey2);
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.ZM7caB
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Xuk0Xw.nyeBEo(this.njNibPNp, amCta, view);
            }
        });
        return viewInflate;
    }

    public final void rrOpSI(boolean z10) {
        if (z10) {
            this.njNibPNp.f3042j.setVisibility(0);
            this.njNibPNp.f3052t.qLLw0g();
        } else {
            this.njNibPNp.f3052t.q1ORKN();
            this.njNibPNp.f3042j.setVisibility(8);
        }
    }

    public final void sMxPLer() {
        androidx.lifecycle.ZKBAd zKBAdROicYIrx;
        androidx.databinding.JQAVH jqavhRJf1uA1G;
        String string = this.itemView.getContext().getString(KOcix7AQ.am_sf_no_amount_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        x0 x0Var = this.vo5p9AUA;
        if (Intrinsics.areEqual(string, String.valueOf((x0Var == null || (jqavhRJf1uA1G = x0Var.rJf1uA1G()) == null) ? null : (SpannableStringBuilder) jqavhRJf1uA1G.get()))) {
            return;
        }
        x0 x0Var2 = this.vo5p9AUA;
        UHllT.MY3jR.eszJ2B0a(this.gmzPK, "custom_event", GAConstants.PAYTM_BALANCE_DROPDOWN_CLICKED, CollectionsKt.arrayListOf((x0Var2 == null || (zKBAdROicYIrx = x0Var2.rOicYIrx()) == null) ? false : Intrinsics.areEqual(zKBAdROicYIrx.getValue(), Boolean.TRUE) ? "closed" : "opened"), null, 8, null);
        gOqrBax();
        x0 x0Var3 = this.vo5p9AUA;
        if (x0Var3 != null) {
            x0Var3.rFPiQv6();
        }
    }

    public final void sgXstV(UserWalletFreezeDetails userWalletFreezeDetails) {
        mK94T(this.njNibPNp, 8);
        this.njNibPNp.f3037e.setVisibility(8);
        this.njNibPNp.f3036d.f2384f.setVisibility(8);
        this.njNibPNp.f3036d.f2384f.setDisplayedChild(0);
        if (userWalletFreezeDetails != null) {
            if (!userWalletFreezeDetails.getActive()) {
                mK94T(this.njNibPNp, 0);
                InactiveType inactiveTypeW = this.gmzPK.w();
                if (inactiveTypeW != null) {
                    eImdmIyv(WNxFDvX.INACTIVE, userWalletFreezeDetails, inactiveTypeW.getTagKey(), inactiveTypeW.getTagText(), inactiveTypeW.getTagBg(), inactiveTypeW.getHeaderKey(), inactiveTypeW.getHeaderText(), inactiveTypeW.getBodyKey(), inactiveTypeW.getBodyText(), inactiveTypeW.getCtaDeeplink(), inactiveTypeW.getCtaKey(), inactiveTypeW.getCtaText());
                    return;
                }
                return;
            }
            if (userWalletFreezeDetails.getFreezeStatus() != 0) {
                for (FreezeType freezeType : this.gmzPK.e()) {
                    Integer freezeStatus = freezeType.getFreezeStatus();
                    int freezeStatus2 = userWalletFreezeDetails.getFreezeStatus();
                    if (freezeStatus != null && freezeStatus.intValue() == freezeStatus2) {
                        eImdmIyv(WNxFDvX.FREEZE, userWalletFreezeDetails, freezeType.getTagKey(), freezeType.getTagText(), freezeType.getTagBg(), freezeType.getHeaderKey(), freezeType.getHeaderText(), freezeType.getBodyKey(), freezeType.getBodyText(), freezeType.getCtaDeeplink(), freezeType.getCtaKey(), freezeType.getCtaText());
                        return;
                    }
                }
            }
        }
    }

    public final void ydGaB1bU(boolean z10) {
        if (z10) {
            this.njNibPNp.f3043k.setVisibility(0);
        } else {
            this.njNibPNp.f3043k.setVisibility(8);
        }
        this.gmzPK.pXVfQS(z10);
    }

    public final void yiLiUsMh(boolean z10) {
        if (z10) {
            this.njNibPNp.f3036d.f2384f.setVisibility(0);
            this.njNibPNp.f3036d.f2384f.setDisplayedChild(1);
            this.njNibPNp.f3036d.f2383e.setVisibility(0);
            this.njNibPNp.f3036d.f2383e.qLLw0g();
            return;
        }
        this.njNibPNp.f3036d.f2384f.setVisibility(8);
        this.njNibPNp.f3052t.q1ORKN();
        this.njNibPNp.f3036d.f2384f.setDisplayedChild(0);
        this.njNibPNp.f3036d.f2383e.setVisibility(8);
    }

    public final void z3luKc(Double d10) {
        if (d10 != null) {
            ((TextView) this.njNibPNp.f3034b.findViewById(IN53Wicu.tv_toal_bal_value)).setText(this.itemView.getContext().getString(KOcix7AQ.am_balance, p497q7.Lx1jI.asrpyB(d10.toString())));
        }
    }
}
