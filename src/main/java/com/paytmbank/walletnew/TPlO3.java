package com.paytmbank.walletnew;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.auth.TncData;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u00022\u00060\u0003j\u0002`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J7\u0010\u0011\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\u000e\u0010\u0010\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010\u0006J\u000f\u0010'\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010\u0006J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\u0006R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00103R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR,\u0010L\u001a\f\u0012\b\u0012\u00060Dj\u0002`E0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lcom/paytmbank/walletnew/TPlO3;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankCommonApiListener;", "<init>", "()V", "", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "", "p0", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "p1", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "p2", "handleErrorCode", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "onApiSuccess", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "o", "n", "d", "h", "", "isActivated", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Z)V", "f", "Lcom/airbnb/lottie/LottieAnimationView;", "njNibPNp", "Lcom/airbnb/lottie/LottieAnimationView;", "walletLoader", "Landroid/widget/TextView;", "vo5p9AUA", "Landroid/widget/TextView;", "activateWalletTv", "Landroid/widget/CheckBox;", "gmzPK", "Landroid/widget/CheckBox;", "tncCb", "Landroidx/constraintlayout/widget/ConstraintLayout;", "zYD7SXW6", "Landroidx/constraintlayout/widget/ConstraintLayout;", "activateWalletParentLyt", "xINpNt2d", "tncTv", "Landroid/widget/ImageView;", "fdmP9GD", "Landroid/widget/ImageView;", "crossBtn", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/auth/TncData;", "Lcom/paytmbank/walletnew/walletlibalias/WalletTncData;", "vskcqLTQ", "Ljava/util/ArrayList;", "getTncArrayList", "()Ljava/util/ArrayList;", "setTncArrayList", "(Ljava/util/ArrayList;)V", "tncArrayList", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TPlO3 extends OkJT6HP implements PBNetworkCommonApiListener {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ImageView crossBtn;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public CheckBox tncCb;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public LottieAnimationView walletLoader;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView activateWalletTv;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ArrayList tncArrayList = new ArrayList();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView tncTv;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ConstraintLayout activateWalletParentLyt;

    public static final void dxmdhl6(TPlO3 tPlO3, View view) {
        tPlO3.dismiss();
    }

    private final void m() {
        d();
        ImageView imageView = this.crossBtn;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.B7egvu
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TPlO3.dxmdhl6(this.njNibPNp, view);
                }
            });
        }
    }

    public static final void oBgel(TPlO3 tPlO3, View view) {
        if (!tPlO3.tncArrayList.isEmpty()) {
            tPlO3.n();
            return;
        }
        ConstraintLayout constraintLayout = tPlO3.activateWalletParentLyt;
        if (constraintLayout != null) {
            Snackbar.e13FQ6(constraintLayout, tPlO3.getString(KOcix7AQ.please_wait), -1).kOOHmYh();
        }
    }

    public static final void oXxpXY(TPlO3 tPlO3, View view) throws JSONException {
        if (tPlO3.tncArrayList.isEmpty()) {
            ConstraintLayout constraintLayout = tPlO3.activateWalletParentLyt;
            if (constraintLayout != null) {
                Snackbar.e13FQ6(constraintLayout, tPlO3.getString(KOcix7AQ.please_wait), -1).kOOHmYh();
                return;
            }
            return;
        }
        CheckBox checkBox = tPlO3.tncCb;
        if (checkBox != null && checkBox.isChecked()) {
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(tPlO3.walletLoader);
            tPlO3.h();
        } else {
            ConstraintLayout constraintLayout2 = tPlO3.activateWalletParentLyt;
            if (constraintLayout2 != null) {
                Snackbar.e13FQ6(constraintLayout2, tPlO3.getString(KOcix7AQ.am_accept_tnc), -1).kOOHmYh();
            }
        }
    }

    public final void a(boolean isActivated) {
        YcaGN ycaGN = new YcaGN();
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_activated", isActivated);
        ycaGN.setArguments(bundle);
        ycaGN.show(requireFragmentManager(), YcaGN.class.getName());
        dismiss();
    }

    public final void d() {
        if (getActivity() == null) {
            return;
        }
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("fetchTncActivateWalletUrl");
        if (URLUtil.isValidUrl(stringfromGTM)) {
            String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(getActivity(), stringfromGTM);
            HashMap map = new HashMap();
            map.put("session_token", p497q7.VVpVRy.zDWsfFRp(getActivity()));
            map.put("Accept", "application/json");
            map.put("Content-Type", "application/json");
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(this).setUrl(strAXYSYCVY).setRequestHeaders(map).setModel(new EY5bX()).setShouldSkipCache(true).setScreenName(AddMoneyConstants.BANK_WALLET + TPlO3.class.getName()).build();
            if (p497q7.Lx1jI.eGN7m5(getActivity())) {
                pBCommonNetworkCallBuild.performNetworkRequest();
            } else {
                p497q7.Lx1jI.iu8f9oI(getActivity(), getString(KOcix7AQ.error), getString(KOcix7AQ.no_internet));
            }
        }
    }

    public final void f() throws JSONException {
        if (getActivity() == null) {
            return;
        }
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("createWalletUrl");
        if (URLUtil.isValidUrl(stringfromGTM)) {
            HashMap map = new HashMap();
            map.put("session_token", p497q7.VVpVRy.zDWsfFRp(getActivity()));
            map.put("Accept", "application/json");
            map.put("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            String strEszJ2B0a = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a();
            if (!TextUtils.isEmpty(strEszJ2B0a)) {
                jSONObject.put("custId", Integer.parseInt(strEszJ2B0a));
            }
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(this).setUrl(stringfromGTM).setRequestHeaders(map).setRequestBody(jSONObject.toString()).setModel(new CJRAddmoneyActivateWallet(null, null, 3, null)).setShouldSkipCache(true).setScreenName(AddMoneyConstants.BANK_WALLET + TPlO3.class.getName()).build();
            if (p497q7.Lx1jI.eGN7m5(getActivity())) {
                pBCommonNetworkCallBuild.performNetworkRequest();
            } else {
                p497q7.Lx1jI.iu8f9oI(getActivity(), getString(KOcix7AQ.error), getString(KOcix7AQ.no_internet));
            }
        }
    }

    public final void h() throws JSONException {
        if (getActivity() == null) {
            return;
        }
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("acceptTncActivateWalletUrl");
        if (URLUtil.isValidUrl(stringfromGTM)) {
            HashMap map = new HashMap();
            map.put("session_token", p497q7.VVpVRy.zDWsfFRp(getActivity()));
            map.put("Accept", "application/json");
            map.put("Content-Type", "application/json");
            map.put("Authorization", p497q7.Lx1jI.m7KrVcu());
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", ((TncData) this.tncArrayList.get(0)).getCode());
            jSONObject.put("version", ((TncData) this.tncArrayList.get(0)).getVersion());
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("mode", p497q7.SFMiYa.AUTOMATIC_TNC_MODE_CLICKTHROUGH);
            jSONObject2.put("tnCList", jSONArray);
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.zDWsfFRp().eszJ2B0a(this).setUrl(stringfromGTM).setRequestHeaders(map).setRequestBody(jSONObject2.toString()).setModel(new ECK8f()).setShouldSkipCache(true).setScreenName(AddMoneyConstants.BANK_WALLET + TPlO3.class.getName()).build();
            if (p497q7.Lx1jI.eGN7m5(getActivity())) {
                pBCommonNetworkCallBuild.performNetworkRequest();
            } else {
                p497q7.Lx1jI.iu8f9oI(getActivity(), getString(KOcix7AQ.error), getString(KOcix7AQ.no_internet));
            }
        }
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public void handleErrorCode(int p10, PBNetworkDataModel p11, PBNetworkCustomError p12) {
        a(false);
    }

    public final void n() {
        if (getActivity() != null) {
            IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Intent aJREmbedWebViewIntent = addMoneyListener.getAJREmbedWebViewIntent(contextRequireContext);
            aJREmbedWebViewIntent.putExtra("url", ((TncData) this.tncArrayList.get(0)).getUrl());
            aJREmbedWebViewIntent.putExtra("title", getString(KOcix7AQ.terms_and_conditions_title));
            startActivity(aJREmbedWebViewIntent);
        }
    }

    public final void o() {
        TextView textView = this.activateWalletTv;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.ZnYtB8l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    TPlO3.oXxpXY(this.njNibPNp, view);
                }
            });
        }
        TextView textView2 = this.tncTv;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.DrXCNOo9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TPlO3.oBgel(this.njNibPNp, view);
                }
            });
        }
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public void onApiSuccess(PBNetworkDataModel p10) throws JSONException {
        ArrayList arrayListC;
        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(this.walletLoader);
        if (p10 instanceof EY5bX) {
            EY5bX eY5bX = (EY5bX) p10;
            if (eY5bX.b() != null) {
                if (StringsKt.equals(eY5bX.b(), AddMoneyConstants.THIRD_PARTY_ERROR, true)) {
                    if (TextUtils.isEmpty(eY5bX.a())) {
                        p497q7.Lx1jI.iu8f9oI(getActivity(), getString(KOcix7AQ.error), getString(KOcix7AQ.some_went_wrong));
                        return;
                    } else {
                        p497q7.Lx1jI.iu8f9oI(getActivity(), getString(KOcix7AQ.error), eY5bX.a());
                        return;
                    }
                }
                if (StringsKt.equals(eY5bX.b(), "success", true) && (arrayListC = eY5bX.c()) != null && (!arrayListC.isEmpty())) {
                    this.tncArrayList = eY5bX.c();
                    return;
                }
                return;
            }
            return;
        }
        if (p10 instanceof ECK8f) {
            ECK8f eCK8f = (ECK8f) p10;
            if (StringsKt.equals(eCK8f.b(), "success", true) && Intrinsics.areEqual(eCK8f.a(), "2004")) {
                f();
                return;
            } else {
                p497q7.Lx1jI.iu8f9oI(getActivity(), getString(KOcix7AQ.error), getString(KOcix7AQ.some_went_wrong));
                return;
            }
        }
        if (p10 instanceof CJRAddmoneyActivateWallet) {
            String msg = ((CJRAddmoneyActivateWallet) p10).getMsg();
            if (msg == null || !StringsKt.equals(msg, "SUCCESS", true)) {
                a(false);
            } else {
                a(true);
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytmbank.walletnew.Db8eU7XV
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                TPlO3.wPmIc(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.am_activate_wallet_bottom_sheet, container, false);
        this.walletLoader = (LottieAnimationView) viewInflate.findViewById(IN53Wicu.wallet_loader);
        this.activateWalletTv = (TextView) viewInflate.findViewById(IN53Wicu.activate_wallet_tv);
        this.tncCb = (CheckBox) viewInflate.findViewById(IN53Wicu.tnc_cb);
        this.activateWalletParentLyt = (ConstraintLayout) viewInflate.findViewById(IN53Wicu.activate_wallet_parent_lyt);
        this.tncTv = (TextView) viewInflate.findViewById(IN53Wicu.tnc_tv);
        this.crossBtn = (ImageView) viewInflate.findViewById(IN53Wicu.cross_btn);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m();
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wPmIc(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        Intrinsics.checkNotNull(viewFindViewById, AKXHYEfN.OwpyKFfDS);
        BottomSheetBehavior.from((FrameLayout) viewFindViewById).setState(3);
    }
}
