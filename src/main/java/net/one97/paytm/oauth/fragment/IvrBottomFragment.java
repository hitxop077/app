package net.one97.paytm.oauth.fragment;

import android.R;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SubscriptionInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.view.ProgressViewButton;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 02\u00020\u00012\u00020\u0002:\u00011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J1\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\b0\nj\b\u0012\u0004\u0012\u00020\b`\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004R\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lnet/one97/paytm/oauth/fragment/IvrBottomFragment;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initViews", "setListeners", "", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "oXxpXY", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "dxmdhl6", "", "Landroid/telephony/SubscriptionInfo;", "njNibPNp", "Ljava/util/List;", "simSubscriptionList", "", "vo5p9AUA", "I", "simSlotIndex", "gmzPK", "Ljava/lang/String;", "forgotPwdIvrNumber", "zYD7SXW6", RkpDetection.RKP_TAG, "Lmg/SFMiYa;", "xINpNt2d", "Lmg/SFMiYa;", "binding", "fdmP9GD", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IvrBottomFragment extends p562sd.W7Cnq5 implements View.OnClickListener {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vskcqLTQ = 8;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int simSlotIndex;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public p385mg.SFMiYa binding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public List simSubscriptionList = new ArrayList();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String forgotPwdIvrNumber = "";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String TAG = "IvrBottomFragment";

    /* JADX INFO: renamed from: net.one97.paytm.oauth.fragment.IvrBottomFragment$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IvrBottomFragment eszJ2B0a(String mobileNo) {
            Intrinsics.checkNotNullParameter(mobileNo, "mobileNo");
            Bundle bundle = new Bundle();
            bundle.putString("login_mobile", mobileNo);
            IvrBottomFragment ivrBottomFragment = new IvrBottomFragment();
            ivrBottomFragment.setArguments(bundle);
            return ivrBottomFragment;
        }

        public Companion() {
        }
    }

    private final void initViews() {
        ProgressViewButton progressViewButton;
        String strOsx7Pl0E = OauthModule.q1ORKN().osx7Pl0E();
        this.forgotPwdIvrNumber = strOsx7Pl0E;
        if (strOsx7Pl0E == null || StringsKt.isBlank(strOsx7Pl0E)) {
            this.forgotPwdIvrNumber = p261ig.LNd998w.bsO5Vo().rtsRj();
        }
        p385mg.SFMiYa sFMiYa = this.binding;
        if (sFMiYa == null || (progressViewButton = sFMiYa.vo5p9AUA) == null) {
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(p261ig.NUIvmoc.lbl_call_ivr);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this.forgotPwdIvrNumber}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        progressViewButton.setButtonText(str);
    }

    private final void oXxpXY(String action, ArrayList labels) {
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "forgot_password", action, labels, null, "/forgot_password_ivr", "oauth", null, 128, null);
    }

    private final void setListeners() {
        ProgressViewButton progressViewButton;
        AppCompatImageView appCompatImageView;
        p385mg.SFMiYa sFMiYa = this.binding;
        if (sFMiYa != null && (appCompatImageView = sFMiYa.gmzPK) != null) {
            appCompatImageView.setOnClickListener(this);
        }
        p385mg.SFMiYa sFMiYa2 = this.binding;
        if (sFMiYa2 == null || (progressViewButton = sFMiYa2.vo5p9AUA) == null) {
            return;
        }
        progressViewButton.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wPmIc(DialogInterface dialogInterface) {
        View viewFindViewById;
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        Window window = bottomSheetDialog.getWindow();
        if (window != null && (viewFindViewById = window.findViewById(g13xi.W7Cnq5.design_bottom_sheet)) != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
        }
        View viewFindViewById2 = bottomSheetDialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById2 != null) {
            BottomSheetBehavior.from(viewFindViewById2).setState(3);
        }
    }

    public final void dxmdhl6() {
        Intent intent = new Intent();
        intent.setData(Uri.parse(p497q7.SFMiYa.CALL_URI_CONSTANT_PREFIX + this.forgotPwdIvrNumber));
        intent.setAction("android.intent.action.DIAL");
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e10) {
            if (e10.getMessage() == null) {
                e10.toString();
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        n1vNRFSdUTIfLNK0.sendOpenScreenWithDeviceInfo("/forgot_password_ivr", "oauth", contextRequireContext);
        List listYxejkub = OAuthUtils.yxejkub();
        Intrinsics.checkNotNull(listYxejkub, "null cannot be cast to non-null type kotlin.collections.MutableList<android.telephony.SubscriptionInfo>");
        List listAsMutableList = TypeIntrinsics.asMutableList(listYxejkub);
        this.simSubscriptionList = listAsMutableList;
        oXxpXY("forgot_password_ivr_pop_up_loaded", CollectionsKt.arrayListOf("/forgot_password_phone_number", listAsMutableList.size() < 2 ? "single" : "dual"));
        initViews();
        setListeners();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        List list;
        int i10;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = p261ig.VI3TfJlk.imgCross;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            dismissAllowingStateLoss();
            return;
        }
        int i12 = p261ig.VI3TfJlk.btnCall;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            ArrayList arrayList = new ArrayList();
            if (!this.simSubscriptionList.isEmpty()) {
                arrayList.add(this.simSlotIndex == 0 ? "sim 1" : "sim 2");
                if (this.simSlotIndex == 0) {
                    list = this.simSubscriptionList;
                    i10 = 0;
                } else {
                    list = this.simSubscriptionList;
                    i10 = 1;
                }
                arrayList.add(((SubscriptionInfo) list.get(i10)).getCarrierName().toString());
            }
            oXxpXY("ivr_pop_up_clicked", arrayList);
            dxmdhl6();
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.oauth.fragment.XR9Xco
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    IvrBottomFragment.wPmIc(dialogInterface);
                }
            });
        }
        p385mg.SFMiYa sFMiYaELbhX59K = p385mg.SFMiYa.eLbhX59K(inflater, container, false);
        this.binding = sFMiYaELbhX59K;
        if (sFMiYaELbhX59K != null) {
            return sFMiYaELbhX59K.getRoot();
        }
        return null;
    }
}
