package com.paytmbank.walletnew;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.Ih1fpx.AAnYcst;
import com.paytmbank.walletnew.Ih1fpx.RFQ3AA8;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.NearbyPoints;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.walletaddmoney.newdesign.view.NearByAddMoneyActivity;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 x2\u00060\u0001j\u0002`\u00022\u00060\u0003j\u0002`\u00042\u00020\u0005:\u0002yzB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\n2\u000e\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\"\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010\u001e\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\u000e\u0010!\u001a\n\u0018\u00010\u001fj\u0004\u0018\u0001` H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\u0007J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u001cH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\nH\u0002¢\u0006\u0004\b0\u0010\u0007J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J7\u0010<\u001a\u0002012\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\u0006\u0010;\u001a\u00020\u001cH\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\n2\u0006\u0010>\u001a\u00020)H\u0002¢\u0006\u0004\b?\u0010,R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u0004\u0018\u0001088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010e\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010k\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010hR\"\u0010p\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010d\u001a\u0004\bm\u0010n\"\u0004\bo\u0010,R\"\u0010t\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010d\u001a\u0004\br\u0010n\"\u0004\bs\u0010,R\u0016\u0010w\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006{"}, d2 = {"Lcom/paytmbank/walletnew/ZzUok5;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankCommonApiListener;", "Lcom/paytmbank/walletnew/PNhZ1c;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "response", "onApiSuccess", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "", "i", "ijrPaytmDataModel", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "networkCustomError", "handleErrorCode", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "", "location", "cSLNcU", "([D)V", "onDestroy", "", "menuVisible", "setMenuVisibility", "(Z)V", "currentpositon", "zECWbFJ", "(I)V", "ekiPo", "Lcom/paytmbank/walletnew/Ih1fpx;", "requestModal", "lF33E", "(Lcom/paytmbank/walletnew/Ih1fpx;)V", "", SDKConstants.LATITUDE, "lng", "", "cat", "subCat", "currentlistSize", "catQJwg", "(DDLjava/lang/String;Ljava/lang/String;I)Lcom/paytmbank/walletnew/Ih1fpx;", "isresponseSuccess", "b", "Landroidx/recyclerview/widget/RecyclerView;", "njNibPNp", "Landroidx/recyclerview/widget/RecyclerView;", "nearbyMerchantList", "Landroidx/recyclerview/widget/LinearLayoutManager;", "vo5p9AUA", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mCategeoyLayoutManager", "Lcom/paytmbank/walletnew/walletaddmoney/newdesign/view/NearByAddMoneyActivity;", "gmzPK", "Lcom/paytmbank/walletnew/walletaddmoney/newdesign/view/NearByAddMoneyActivity;", "nearbyActivity", "Lcom/paytmbank/walletnew/SIr4G1u;", "zYD7SXW6", "Lcom/paytmbank/walletnew/SIr4G1u;", "mLocationNotifierRegistration", "Landroid/widget/ScrollView;", "xINpNt2d", "Landroid/widget/ScrollView;", "mSvError", "Landroid/widget/LinearLayout;", "fdmP9GD", "Landroid/widget/LinearLayout;", "errorLayout", "vskcqLTQ", "Ljava/lang/String;", "tabName", "Landroid/widget/ProgressBar;", "pz7TsV", "Landroid/widget/ProgressBar;", "progress_nearbyLoader", "Lcom/paytmbank/walletnew/Uk7yCdcm;", "dNE3s", "Lcom/paytmbank/walletnew/Uk7yCdcm;", "recyclcerAdapter", "i2VlO", "Z", "hasReachedEnd", "Landroid/widget/Toast;", "zigsCJW", "Landroid/widget/Toast;", "noInternetToast", "ca3iT", "noNearbydatToast", "bBHqyf", "getFromWithoutFilter", "()Z", "setFromWithoutFilter", "fromWithoutFilter", "xnFvJEz", "getMIsAPIInprogress", "setMIsAPIInprogress", "mIsAPIInprogress", "cOkM2", "I", "mNearbyPoints", "sRtu3PUY", "AAnYcst", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ZzUok5 extends W8ZYB implements PBNetworkCommonApiListener, PNhZ1c {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean fromWithoutFilter;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public int mNearbyPoints;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Toast noNearbydatToast;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Uk7yCdcm recyclcerAdapter;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public LinearLayout errorLayout;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public NearByAddMoneyActivity nearbyActivity;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean hasReachedEnd;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RecyclerView nearbyMerchantList;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public ProgressBar progress_nearbyLoader;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public LinearLayoutManager mCategeoyLayoutManager;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final String tabName = "ADD_CASH";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ScrollView mSvError;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public boolean mIsAPIInprogress;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public SIr4G1u mLocationNotifierRegistration;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Toast noInternetToast;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.AXWzg4r {
        public AAnYcst() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i10);
            if (i10 != 0) {
                return;
            }
            if (ZzUok5.this.hasReachedEnd) {
                if (ZzUok5.this.noNearbydatToast == null) {
                    ZzUok5 zzUok5 = ZzUok5.this;
                    zzUok5.noNearbydatToast = Toast.makeText(zzUok5.getActivity(), ZzUok5.this.getResources().getString(KOcix7AQ.no_nearby_data), 1);
                    Toast toast = ZzUok5.this.noNearbydatToast;
                    if (toast != null) {
                        toast.show();
                        return;
                    }
                    return;
                }
                Toast toast2 = ZzUok5.this.noNearbydatToast;
                if (toast2 != null) {
                    toast2.cancel();
                }
                ZzUok5 zzUok6 = ZzUok5.this;
                zzUok6.noNearbydatToast = Toast.makeText(zzUok6.getActivity(), ZzUok5.this.getResources().getString(KOcix7AQ.no_nearby_data), 1);
                Toast toast3 = ZzUok5.this.noNearbydatToast;
                if (toast3 != null) {
                    toast3.show();
                    return;
                }
                return;
            }
            LinearLayoutManager linearLayoutManager = ZzUok5.this.mCategeoyLayoutManager;
            Integer numValueOf = linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.getChildCount()) : null;
            LinearLayoutManager linearLayoutManager2 = ZzUok5.this.mCategeoyLayoutManager;
            Integer numValueOf2 = linearLayoutManager2 != null ? Integer.valueOf(linearLayoutManager2.getItemCount()) : null;
            LinearLayoutManager linearLayoutManager3 = ZzUok5.this.mCategeoyLayoutManager;
            Integer numValueOf3 = linearLayoutManager3 != null ? Integer.valueOf(linearLayoutManager3.findFirstVisibleItemPosition()) : null;
            ProgressBar progressBar = ZzUok5.this.progress_nearbyLoader;
            if ((progressBar == null || progressBar.getVisibility() != 0) && numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                Intrinsics.checkNotNull(numValueOf3);
                int iIntValue2 = iIntValue + numValueOf3.intValue();
                Intrinsics.checkNotNull(numValueOf2);
                if (iIntValue2 < numValueOf2.intValue() || numValueOf3.intValue() < 0) {
                    return;
                }
                ZzUok5 zzUok7 = ZzUok5.this;
                NearByAddMoneyActivity nearByAddMoneyActivity = zzUok7.nearbyActivity;
                Intrinsics.checkNotNull(nearByAddMoneyActivity);
                String str = ZzUok5.this.tabName;
                if (str == null) {
                    str = "";
                }
                zzUok7.zECWbFJ(nearByAddMoneyActivity.getCurrenttabCurrentData(str).size());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
        }
    }

    private final void a(View view) {
        this.progress_nearbyLoader = (ProgressBar) view.findViewById(IN53Wicu.progress_nearbyLoader);
        this.nearbyMerchantList = (RecyclerView) view.findViewById(IN53Wicu.nearby_recycler_list);
        this.errorLayout = (LinearLayout) view.findViewById(IN53Wicu.nearbyfragment_error_layout_id);
        this.mSvError = (ScrollView) view.findViewById(IN53Wicu.sv_error);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.mCategeoyLayoutManager = linearLayoutManager;
        RecyclerView recyclerView = this.nearbyMerchantList;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.nearbyMerchantList;
        if (recyclerView2 != null) {
            recyclerView2.setItemAnimator(new androidx.recyclerview.widget.HicDZW());
        }
        if (getContext() != null) {
            ArrayList arrayList = new ArrayList();
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            Uk7yCdcm uk7yCdcm = new Uk7yCdcm(this, arrayList, context, this.fromWithoutFilter);
            this.recyclcerAdapter = uk7yCdcm;
            RecyclerView recyclerView3 = this.nearbyMerchantList;
            if (recyclerView3 != null) {
                recyclerView3.setAdapter(uk7yCdcm);
            }
        }
        ekiPo();
        NearByAddMoneyActivity nearByAddMoneyActivity = this.nearbyActivity;
        if (nearByAddMoneyActivity != null) {
            this.mLocationNotifierRegistration = nearByAddMoneyActivity;
            nearByAddMoneyActivity.registerNewLocationNotifier(this);
        }
        this.mIsAPIInprogress = true;
        zECWbFJ(0);
    }

    public static final void fNlKEW8(PBNetworkCustomError pBNetworkCustomError, ZzUok5 zzUok5) {
        if (pBNetworkCustomError != null) {
            if (pBNetworkCustomError.getMessage() != null) {
                String message = pBNetworkCustomError.getMessage();
                Boolean boolValueOf = message != null ? Boolean.valueOf(StringsKt.equals(message, "parsing_error", true)) : null;
                Intrinsics.checkNotNull(boolValueOf);
                if (boolValueOf.booleanValue()) {
                    p497q7.Lx1jI.dalcauvV(zzUok5.getActivity(), pBNetworkCustomError.getUrl(), String.valueOf(pBNetworkCustomError.getNetworkResponse().statusCode));
                    return;
                }
            }
            p497q7.Lx1jI.iu8f9oI(zzUok5.getActivity(), zzUok5.getResources().getString(KOcix7AQ.network_error_heading), zzUok5.getResources().getString(KOcix7AQ.network_error_message) + " " + pBNetworkCustomError.getUrl());
        }
    }

    public final void b(boolean isresponseSuccess) {
        NearByAddMoneyActivity nearByAddMoneyActivity = this.nearbyActivity;
        if (nearByAddMoneyActivity != null) {
            Boolean boolValueOf = Boolean.valueOf(nearByAddMoneyActivity.isFinishing());
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                NearByAddMoneyActivity nearByAddMoneyActivity2 = this.nearbyActivity;
                Boolean boolValueOf2 = nearByAddMoneyActivity2 != null ? Boolean.valueOf(nearByAddMoneyActivity2.isDestroyed()) : null;
                Intrinsics.checkNotNull(boolValueOf2);
                if (boolValueOf2.booleanValue()) {
                    return;
                }
            }
        }
        if (this.nearbyActivity == null) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        if (isresponseSuccess) {
            View viewInflate = layoutInflaterFrom.inflate(UpCEL.error_network_notresponding_addmoney, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            LinearLayout linearLayout = this.errorLayout;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            LinearLayout linearLayout2 = this.errorLayout;
            if (linearLayout2 != null) {
                linearLayout2.addView(viewInflate);
            }
            LinearLayout linearLayout3 = this.errorLayout;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            ScrollView scrollView = this.mSvError;
            if (scrollView != null) {
                scrollView.setVisibility(0);
                return;
            }
            return;
        }
        if (isresponseSuccess) {
            return;
        }
        View viewInflate2 = layoutInflaterFrom.inflate(UpCEL.error_no_nearby_addmoney, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        LinearLayout linearLayout4 = this.errorLayout;
        if (linearLayout4 != null) {
            linearLayout4.removeAllViews();
        }
        LinearLayout linearLayout5 = this.errorLayout;
        if (linearLayout5 != null) {
            linearLayout5.addView(viewInflate2);
        }
        LinearLayout linearLayout6 = this.errorLayout;
        if (linearLayout6 != null) {
            linearLayout6.setVisibility(0);
        }
        ScrollView scrollView2 = this.mSvError;
        if (scrollView2 != null) {
            scrollView2.setVisibility(0);
        }
    }

    @Override // com.paytmbank.walletnew.PNhZ1c
    public void cSLNcU(double[] location) {
        Intrinsics.checkNotNullParameter(location, "location");
        if (this.mIsAPIInprogress) {
            return;
        }
        Uk7yCdcm uk7yCdcm = this.recyclcerAdapter;
        if (uk7yCdcm != null) {
            uk7yCdcm.rjljd6i();
        }
        NearByAddMoneyActivity nearByAddMoneyActivity = this.nearbyActivity;
        Intrinsics.checkNotNull(nearByAddMoneyActivity);
        nearByAddMoneyActivity.clearTabData();
        zECWbFJ(0);
    }

    public final Ih1fpx catQJwg(double lat, double lng, String cat, String subCat, int currentlistSize) {
        Ih1fpx ih1fpx = new Ih1fpx();
        Ih1fpx.AAnYcst aAnYcst = ih1fpx.new AAnYcst();
        ih1fpx.f2458a = aAnYcst;
        aAnYcst.f2469g = new ArrayList(1);
        HashMap map = new HashMap();
        Ih1fpx.AAnYcst aAnYcst2 = ih1fpx.f2458a;
        aAnYcst2.f2468f = map;
        aAnYcst2.f2466d = Integer.valueOf(currentlistSize);
        ih1fpx.f2458a.f2467e = 20;
        Ih1fpx.RFQ3AA8 rfq3aa8 = ih1fpx.new RFQ3AA8();
        rfq3aa8.f2475a = cat;
        rfq3aa8.f2476b = subCat;
        ih1fpx.f2458a.f2469g.add(0, rfq3aa8);
        Ih1fpx.AAnYcst aAnYcst3 = ih1fpx.f2458a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(lat);
        aAnYcst3.f2463a = sb2.toString();
        Ih1fpx.AAnYcst aAnYcst4 = ih1fpx.f2458a;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(lng);
        aAnYcst4.f2464b = sb3.toString();
        return ih1fpx;
    }

    public final void ekiPo() {
        RecyclerView recyclerView = this.nearbyMerchantList;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new AAnYcst());
        }
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public void handleErrorCode(int i10, PBNetworkDataModel ijrPaytmDataModel, final PBNetworkCustomError networkCustomError) {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                return;
            }
            ProgressBar progressBar = this.progress_nearbyLoader;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            this.mIsAPIInprogress = false;
            b(false);
            if (networkCustomError != null) {
                if (networkCustomError.getNetworkResponse() != null && (networkCustomError.getNetworkResponse().statusCode == 410 || networkCustomError.getNetworkResponse().statusCode == 401 || networkCustomError.getNetworkResponse().statusCode == 403)) {
                    c.eszJ2B0a.qLLw0g(getActivity(), networkCustomError, null, null, Boolean.FALSE);
                    return;
                }
                if (networkCustomError.getMessage() != null) {
                    IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
                    FragmentActivity activity2 = getActivity();
                    Intrinsics.checkNotNull(activity2);
                    if (addMoneyListener.checkErrorCode(activity2, networkCustomError)) {
                        return;
                    }
                    try {
                        getResources().getString(KOcix7AQ.network_error_message);
                        networkCustomError.getUrl();
                        FragmentActivity activity3 = getActivity();
                        if (activity3 != null) {
                            activity3.runOnUiThread(new Runnable() { // from class: com.paytmbank.walletnew.WK4bFH
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ZzUok5.fNlKEW8(networkCustomError, this);
                                }
                            });
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
    }

    public final void lF33E(Ih1fpx requestModal) {
        try {
            NearByAddMoneyActivity nearByAddMoneyActivity = this.nearbyActivity;
            if (nearByAddMoneyActivity != null) {
                Boolean boolValueOf = Boolean.valueOf(nearByAddMoneyActivity.isFinishing());
                Intrinsics.checkNotNull(boolValueOf);
                if (boolValueOf.booleanValue()) {
                    return;
                }
                AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
                String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_NEARBY_ADDMONEYPOINTURL);
                if (this.mNearbyPoints == NearbyPoints.NEARBY_BANKING_POINT.getIdentifier()) {
                    stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_NEARBY_BANKING_POINT);
                }
                if (stringfromGTM != null && URLUtil.isValidUrl(stringfromGTM)) {
                    HashMap map = new HashMap();
                    map.put("Content-Type", "application/json");
                    map.put("ssotoken", p497q7.VVpVRy.zDWsfFRp(this.nearbyActivity));
                    p497q7.Lx1jI.cSLNcU("Nearby", "SSO Token :: " + p497q7.VVpVRy.zDWsfFRp(this.nearbyActivity));
                    JSONObject jSONObjectAXYSYCVY = Whcesk.eszJ2B0a().aXYSYCVY(requestModal);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectAXYSYCVY, "createNearByRequestBody(...)");
                    NearByAddMoneyActivity nearByAddMoneyActivity2 = this.nearbyActivity;
                    if (p497q7.Lx1jI.eGN7m5(nearByAddMoneyActivity2 != null ? nearByAddMoneyActivity2.getApplicationContext() : null)) {
                        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(this).setModel(new LVoHSi()).setUrl(p497q7.Lx1jI.aXYSYCVY(getContext(), stringfromGTM)).setRequestBody(jSONObjectAXYSYCVY.toString()).setContext(getActivity()).setRequestHeaders(map).build();
                        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
                        pBCommonNetworkCallBuild.performNetworkRequest();
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public void onApiSuccess(PBNetworkDataModel response) {
        RecyclerView recyclerView;
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                return;
            }
            ProgressBar progressBar = this.progress_nearbyLoader;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            this.mIsAPIInprogress = false;
            if (response != null && (response instanceof LVoHSi)) {
                LVoHSi lVoHSi = (LVoHSi) response;
                if (!TextUtils.isEmpty(lVoHSi.b()) && StringsKt.equals(lVoHSi.b(), "SUCCESS", true)) {
                    NearByAddMoneyActivity nearByAddMoneyActivity = this.nearbyActivity;
                    if (nearByAddMoneyActivity != null) {
                        Intrinsics.checkNotNull(nearByAddMoneyActivity);
                        ArrayList<Object> arrayListA = lVoHSi.a();
                        String str = this.tabName;
                        if (str == null) {
                            str = "";
                        }
                        nearByAddMoneyActivity.setTabsPaytmPartnerList(arrayListA, str);
                        Uk7yCdcm uk7yCdcm = this.recyclcerAdapter;
                        if (uk7yCdcm != null) {
                            NearByAddMoneyActivity nearByAddMoneyActivity2 = this.nearbyActivity;
                            Intrinsics.checkNotNull(nearByAddMoneyActivity2);
                            String str2 = this.tabName;
                            uk7yCdcm.qLLw0g(nearByAddMoneyActivity2.getCurrenttabCurrentData(str2 != null ? str2 : ""));
                        }
                    }
                    RecyclerView recyclerView2 = this.nearbyMerchantList;
                    if ((recyclerView2 != null ? recyclerView2.getAdapter() : null) == null && (recyclerView = this.nearbyMerchantList) != null) {
                        recyclerView.setAdapter(this.recyclcerAdapter);
                    }
                    if (lVoHSi.a() != null) {
                        ArrayList arrayListA2 = lVoHSi.a();
                        Integer numValueOf = arrayListA2 != null ? Integer.valueOf(arrayListA2.size()) : null;
                        Intrinsics.checkNotNull(numValueOf);
                        if (numValueOf.intValue() < 10) {
                            this.hasReachedEnd = true;
                        }
                    }
                } else if (!TextUtils.isEmpty(lVoHSi.b())) {
                    StringsKt.equals(lVoHSi.b(), "failure", true);
                }
            }
            if (this.tabName != null) {
                NearByAddMoneyActivity nearByAddMoneyActivity3 = this.nearbyActivity;
                Intrinsics.checkNotNull(nearByAddMoneyActivity3);
                if (nearByAddMoneyActivity3.getCurrenttabCurrentData(this.tabName).size() == 0) {
                    b(false);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt(AddMoneyConstants.EXTRA_NEARBY_POINTS, NearbyPoints.NEARBY_CASH_POINT.getIdentifier())) : null;
        Intrinsics.checkNotNull(numValueOf);
        this.mNearbyPoints = numValueOf.intValue();
        if (activity instanceof NearByAddMoneyActivity) {
            this.nearbyActivity = (NearByAddMoneyActivity) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.fragment_nearby_addmoney, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        a(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.mLocationNotifierRegistration != null) {
            NearByAddMoneyActivity nearByAddMoneyActivity = this.nearbyActivity;
            Intrinsics.checkNotNull(nearByAddMoneyActivity);
            nearByAddMoneyActivity.unRegisterLocationNotifier(this);
        }
        Toast toast = this.noInternetToast;
        if (toast != null) {
            toast.cancel();
        }
        Toast toast2 = this.noNearbydatToast;
        if (toast2 != null) {
            toast2.cancel();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setMenuVisibility(boolean menuVisible) {
        super.setMenuVisibility(menuVisible);
        if (!menuVisible || getActivity() == null) {
            return;
        }
        HashMap map = new HashMap();
        FragmentActivity activity = getActivity();
        MkXy0K3.dUI84("wallet_nearby_add_cash_points_clicked", map, activity != null ? activity.getApplicationContext() : null);
    }

    public final void zECWbFJ(int currentpositon) {
        if (p497q7.Lx1jI.eGN7m5(getActivity())) {
            ProgressBar progressBar = this.progress_nearbyLoader;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            NearByAddMoneyActivity nearByAddMoneyActivity = this.nearbyActivity;
            Intrinsics.checkNotNull(nearByAddMoneyActivity);
            double[] lastSelectedLocation = nearByAddMoneyActivity.getLastSelectedLocation();
            if (lastSelectedLocation != null && Double.compare(lastSelectedLocation[0], 0.0d) == 0 && Double.compare(lastSelectedLocation[1], 0.0d) == 0) {
                return;
            }
            String string = Ih1fpx.MY3jR.CASH_POINT.toString();
            if (this.mNearbyPoints == NearbyPoints.NEARBY_BANKING_POINT.getIdentifier()) {
                string = Ih1fpx.MY3jR.KYC_POINT.toString();
            }
            Intrinsics.checkNotNull(lastSelectedLocation);
            lF33E(catQJwg(lastSelectedLocation[0], lastSelectedLocation[1], "SERVICE", string, currentpositon));
            return;
        }
        Toast toast = this.noInternetToast;
        if (toast == null) {
            FragmentActivity activity = getActivity();
            FragmentActivity activity2 = getActivity();
            Toast toastMakeText = Toast.makeText(activity, activity2 != null ? activity2.getString(KOcix7AQ.no_internet) : null, 1);
            this.noInternetToast = toastMakeText;
            if (toastMakeText != null) {
                toastMakeText.show();
                return;
            }
            return;
        }
        toast.cancel();
        FragmentActivity activity3 = getActivity();
        FragmentActivity activity4 = getActivity();
        Toast toastMakeText2 = Toast.makeText(activity3, activity4 != null ? activity4.getString(KOcix7AQ.no_internet) : null, 1);
        this.noInternetToast = toastMakeText2;
        if (toastMakeText2 != null) {
            toastMakeText2.show();
        }
    }
}
