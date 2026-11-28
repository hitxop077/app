package net.one97.paytm.referral.fragment;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.referral.viewmodel.ContactReferralViewModel;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AXWzg4r extends androidx.fragment.app.VVpVRy implements View.OnClickListener, net.one97.paytm.referral.utility.AAnYcst {
    public static final MY3jR dNE3s = new MY3jR(null);
    public static final int i2VlO = 8;
    public String fdmP9GD;
    public View gmzPK;
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR njNibPNp;
    public final AAnYcst pz7TsV;
    public final ContactReferralViewModel vo5p9AUA;
    public String vskcqLTQ;
    public AppCompatImageView xINpNt2d;
    public AppCompatImageButton zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements IVerticalCallbackListener {
        public AAnYcst() {
        }

        public static final void eLbhX59K(AXWzg4r aXWzg4r, Pair pair) {
            String str;
            View view = aXWzg4r.gmzPK;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrView");
                view = null;
            }
            AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(Mp.W7Cnq5.imageQrCode_header);
            if (pair == null || (str = (String) pair.getSecond()) == null) {
                str = "";
            }
            appCompatTextView.setText(str);
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void onSuccess(final Pair data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Handler handler = new Handler();
            final AXWzg4r aXWzg4r = AXWzg4r.this;
            handler.post(new Runnable() { // from class: net.one97.paytm.referral.fragment.JmXmcSi
                @Override // java.lang.Runnable
                public final void run() {
                    AXWzg4r.AAnYcst.eLbhX59K(aXWzg4r, data);
                }
            });
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel errorModel) {
            Intrinsics.checkNotNullParameter(errorModel, "errorModel");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AXWzg4r.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmapWtGiK9b;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AppCompatImageView appCompatImageView = null;
            if (StringsKt.equals(Environment.getExternalStorageState(), "mounted", true)) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                Context context = AXWzg4r.this.getContext();
                String str = externalStorageDirectory + p497q7.Lx1jI.r1Qlf(context != null ? context.getApplicationContext() : null) + p497q7.SFMiYa.USER_PROFILE_PIC_FILENAME;
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                FragmentActivity activity = AXWzg4r.this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                bitmapWtGiK9b = companion.wtGiK9b(str, (AppCompatActivity) activity);
            } else {
                bitmapWtGiK9b = null;
            }
            try {
                if (p497q7.Lx1jI.aJzbOa5L(AXWzg4r.this.getContext()) || bitmapWtGiK9b == null) {
                    String strK3b39g5 = p497q7.Lx1jI.k3b39g5(AXWzg4r.this.getContext());
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    FragmentActivity activity2 = AXWzg4r.this.getActivity();
                    Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a((AppCompatActivity) activity2), strK3b39g5, null, 2, null).aXYSYCVY().aB0u11(Boxing.boxInt(Mp.XbU7b.ic_default_user)).oZ7qYn(), null, new AAnYcst(AXWzg4r.this), 1, null);
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    FragmentActivity activity3 = AXWzg4r.this.getActivity();
                    Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a((AppCompatActivity) activity3), bitmapWtGiK9b, null, 2, null).aXYSYCVY().aB0u11(Boxing.boxInt(Mp.XbU7b.ic_default_user)).oZ7qYn(), null, new MY3jR(AXWzg4r.this), 1, null);
                }
            } catch (Exception unused) {
                AppCompatImageView appCompatImageView2 = AXWzg4r.this.xINpNt2d;
                if (appCompatImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("referralProfileImage");
                } else {
                    appCompatImageView = appCompatImageView2;
                }
                FragmentActivity activity4 = AXWzg4r.this.getActivity();
                Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                appCompatImageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E((AppCompatActivity) activity4, Mp.XbU7b.ic_default_user));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements B7.RFQ3AA8 {
            public final /* synthetic */ AXWzg4r eszJ2B0a;

            public AAnYcst(AXWzg4r aXWzg4r) {
                this.eszJ2B0a = aXWzg4r;
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                AppCompatImageView appCompatImageView = this.eszJ2B0a.xINpNt2d;
                if (appCompatImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("referralProfileImage");
                    appCompatImageView = null;
                }
                appCompatImageView.setImageBitmap(bitmap);
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements B7.RFQ3AA8 {
            public final /* synthetic */ AXWzg4r eszJ2B0a;

            public MY3jR(AXWzg4r aXWzg4r) {
                this.eszJ2B0a = aXWzg4r;
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                AppCompatImageView appCompatImageView = this.eszJ2B0a.xINpNt2d;
                if (appCompatImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("referralProfileImage");
                    appCompatImageView = null;
                }
                appCompatImageView.setImageBitmap(bitmap);
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
            }
        }
    }

    public AXWzg4r(ContactReferralViewModel contactReferralViewModel) {
        Intrinsics.checkNotNullParameter(contactReferralViewModel, "contactReferralViewModel");
        this.njNibPNp = new net.one97.paytm.referral.utility.MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));
        this.vo5p9AUA = contactReferralViewModel;
        this.fdmP9GD = "";
        this.vskcqLTQ = "";
        this.pz7TsV = new AAnYcst();
    }

    private final void initUI() {
        View view = this.gmzPK;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view = null;
        }
        this.zYD7SXW6 = (AppCompatImageButton) view.findViewById(Mp.W7Cnq5.dialogCloseButton);
        View view3 = this.gmzPK;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view3 = null;
        }
        this.xINpNt2d = (AppCompatImageView) view3.findViewById(Mp.W7Cnq5.referralProfileImage);
        this.fdmP9GD = this.vo5p9AUA.getIsMultiReferralScreen() ? "contact_section" : "referral new screen";
        this.vskcqLTQ = this.vo5p9AUA.getIsMultiReferralScreen() ? "/referral_landing_r3" : "/referral_landing_r2";
        AppCompatImageButton appCompatImageButton = this.zYD7SXW6;
        if (appCompatImageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogCloseButton");
            appCompatImageButton = null;
        }
        appCompatImageButton.setOnClickListener(this);
        View view4 = this.gmzPK;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view4 = null;
        }
        int i10 = Mp.W7Cnq5.shareQrCodeText;
        TextView textView = (TextView) view4.findViewById(i10);
        net.one97.paytm.vipcashback.utils.MY3jR mY3jR = net.one97.paytm.vipcashback.utils.MY3jR.eszJ2B0a;
        Intrinsics.checkNotNull(textView);
        mY3jR.eszJ2B0a(textView);
        textView.setOnClickListener(this);
        View view5 = this.gmzPK;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view5 = null;
        }
        ((TextView) view5.findViewById(Mp.W7Cnq5.tvReferralCode)).setText(getString(Mp.HicDZW.qrCode_referral_text) + " " + lF33E());
        zECWbFJ();
        oBgel();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        mnnFu((AppCompatActivity) activity, this.fdmP9GD, "qr_code_visible", mEx3H(), this.vskcqLTQ, "referral");
        View view6 = this.gmzPK;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view6 = null;
        }
        ((TextView) view6.findViewById(Mp.W7Cnq5.imageQrCode_header)).setText(p497q7.Lx1jI.ueK9oLv(requireContext()));
        View view7 = this.gmzPK;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view7 = null;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view7.findViewById(Mp.W7Cnq5.qrCodeContainer);
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        View view8 = this.gmzPK;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view8 = null;
        }
        int i11 = Mp.RFQ3AA8.backgroundOffsetWeak;
        constraintLayout.setBackground(companion.htsFy(contextRequireContext, -1, xbU7b.eLbhX59K(view8, i11), 50.0f, 50.0f, 50.0f, 50.0f, -1, -1));
        View view9 = this.gmzPK;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view9 = null;
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) view9.findViewById(Mp.W7Cnq5.imageQrCodeLayout);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        View view10 = this.gmzPK;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view10 = null;
        }
        constraintLayout2.setBackground(companion.htsFy(contextRequireContext2, -1, xbU7b.eLbhX59K(view10, i11), 50.0f, 50.0f, 50.0f, 50.0f, -1, -1));
        View view11 = this.gmzPK;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view11 = null;
        }
        View viewFindViewById = view11.findViewById(Mp.W7Cnq5.brandBandView2);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        viewFindViewById.setBackground(companion.oqgjooY(contextRequireContext3, Mp.LNd998w.brand_secondary, 0.0f, 50.0f));
        View view12 = this.gmzPK;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view12 = null;
        }
        TextView textView2 = (TextView) view12.findViewById(i10);
        View view13 = this.gmzPK;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view13 = null;
        }
        int iELbhX59K = xbU7b.eLbhX59K(view13, Mp.RFQ3AA8.textNeutralInverse);
        View view14 = this.gmzPK;
        if (view14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
        } else {
            view2 = view14;
        }
        textView2.setBackground(companion.pXVfQS(iELbhX59K, 50.0f, 50.0f, 1, xbU7b.eLbhX59K(view2, Mp.RFQ3AA8.borderNeutralStrong)));
    }

    private final String lF33E() {
        String strRJf1uA1G = this.vo5p9AUA.rJf1uA1G();
        if (strRJf1uA1G != null && strRJf1uA1G.length() != 0) {
            return this.vo5p9AUA.rJf1uA1G();
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        String strJQ1un5PA = p497q7.Lx1jI.jQ1un5PA((AppCompatActivity) activity);
        return strJQ1un5PA == null ? "" : strJQ1un5PA;
    }

    public final String dxmdhl6() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("utm_source")) == null) ? "" : string;
    }

    public final ArrayList mEx3H() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.vo5p9AUA.kwniG());
        arrayList.add(String.valueOf(this.vo5p9AUA.eGN7m5()));
        arrayList.add(dxmdhl6());
        arrayList.add(wPmIc());
        arrayList.add("");
        arrayList.add("unsaved_contact");
        return arrayList;
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        this.njNibPNp.mnnFu(context, str, str2, arrayList, str3, str4);
    }

    public final void oBgel() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new RFQ3AA8(null), 2, null);
    }

    public final boolean oXxpXY() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("isMC");
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IOException {
        Intrinsics.checkNotNullParameter(view, "view");
        int id2 = view.getId();
        AppCompatImageButton appCompatImageButton = this.zYD7SXW6;
        View view2 = null;
        if (appCompatImageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogCloseButton");
            appCompatImageButton = null;
        }
        if (id2 == appCompatImageButton.getId()) {
            dismiss();
            return;
        }
        View view3 = this.gmzPK;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
        } else {
            view2 = view3;
        }
        if (id2 == ((TextView) view2.findViewById(Mp.W7Cnq5.shareQrCodeText)).getId()) {
            tGEOvI2();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            String str = this.fdmP9GD;
            ArrayList arrayListMEx3H = mEx3H();
            arrayListMEx3H.add("");
            Unit unit = Unit.INSTANCE;
            mnnFu(appCompatActivity, str, "qr_code_shared", arrayListMEx3H, this.vskcqLTQ, "referral");
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(Mp.GU39Hcg.fragment_share_qr_code, viewGroup, false);
        this.gmzPK = viewInflate;
        if (viewInflate != null) {
            return viewInflate;
        }
        Intrinsics.throwUninitializedPropertyAccessException("qrView");
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Animation animationLoadAnimation = AnimationUtils.loadAnimation((AppCompatActivity) activity, Mp.MY3jR.qr_code_zoom_in);
        View view = this.gmzPK;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view = null;
        }
        ((LinearLayout) view.findViewById(Mp.W7Cnq5.qrCodeRootLayout)).startAnimation(animationLoadAnimation);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initUI();
    }

    public final void tGEOvI2() throws IOException {
        p682wc.RFQ3AA8 rfq3aa8 = p682wc.RFQ3AA8.eszJ2B0a;
        View view = this.gmzPK;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrView");
            view = null;
        }
        View viewFindViewById = view.findViewById(Mp.W7Cnq5.imageQrCodeRootLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Bitmap bitmapRjljd6i = rfq3aa8.rjljd6i(viewFindViewById);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Uri uriOsx7Pl0E = rfq3aa8.osx7Pl0E(contextRequireContext, bitmapRjljd6i);
        String string = getString(Mp.HicDZW.referral_qr_share_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        rfq3aa8.oZ7qYn("", string, uriOsx7Pl0E, "", contextRequireContext2);
    }

    public final String wPmIc() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString(Item.KEY_TAG)) == null) ? "" : string;
    }

    public final void zECWbFJ() {
        try {
            int iMTWLV = p497q7.Lx1jI.mTWLV(180.0f, requireContext());
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            String strOsx7Pl0E = commonUtility.osx7Pl0E(commonUtility.ivfTYNl(this.vo5p9AUA.xh7Miikf()), oXxpXY());
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            Bitmap qrCode = hicDZWELbhX59K.getQrCode(strOsx7Pl0E, (AppCompatActivity) activity, iMTWLV, iMTWLV, false);
            View view = this.gmzPK;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrView");
                view = null;
            }
            ((AppCompatImageView) view.findViewById(Mp.W7Cnq5.qrCodeImage)).setImageBitmap(qrCode);
            View view3 = this.gmzPK;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrView");
            } else {
                view2 = view3;
            }
            ((AppCompatImageView) view2.findViewById(Mp.W7Cnq5.imageQrCodeImage)).setImageBitmap(qrCode);
        } catch (Exception unused) {
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getUserNameFromHomeUtil(this.pz7TsV);
    }
}
