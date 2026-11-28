package p361ln;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.RFQ3AA8;
import com.paytm.utility.imagelib.VVpVRy;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.LNd998w;
import net.one97.paytm.smssdk.N1vNRFSd;
import net.one97.paytm.smssdk.W7Cnq5;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p482pn.ConsentMetaData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001<B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\tJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u001c\u0010&\u001a\n #*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109¨\u0006="}, d2 = {"Lln/MY3jR;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "initViews", "(Landroid/view/View;)V", "setData", "lF33E", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "dismiss", "", "getTheme", "()I", "", "kotlin.jvm.PlatformType", "njNibPNp", "Ljava/lang/String;", RkpDetection.RKP_TAG, "Landroidx/appcompat/widget/AppCompatButton;", "vo5p9AUA", "Landroidx/appcompat/widget/AppCompatButton;", "consentBt", "Landroidx/appcompat/widget/AppCompatTextView;", "gmzPK", "Landroidx/appcompat/widget/AppCompatTextView;", "titleTv", "zYD7SXW6", "descriptionTv", "Landroidx/appcompat/widget/AppCompatImageView;", "xINpNt2d", "Landroidx/appcompat/widget/AppCompatImageView;", "cancelIv", "fdmP9GD", "consentTypeIv", "Lpn/LNd998w;", "vskcqLTQ", "Lpn/LNd998w;", "consentMetaData", "pz7TsV", "MY3jR", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends RFQ3AA8 implements View.OnClickListener {

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AppCompatImageView consentTypeIv;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AppCompatTextView titleTv;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = MY3jR.class.getSimpleName();

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AppCompatButton consentBt;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ConsentMetaData consentMetaData;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AppCompatImageView cancelIv;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AppCompatTextView descriptionTv;

    /* JADX INFO: renamed from: ln.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(FragmentActivity activity, ConsentMetaData consentMetaData) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(consentMetaData, "consentMetaData");
            MY3jR mY3jR = new MY3jR();
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_extra_sms_consent_meta", consentMetaData);
            mY3jR.setArguments(bundle);
            mY3jR.show(activity.getSupportFragmentManager(), mY3jR.getTag());
        }

        public Companion() {
        }
    }

    private final void initViews(View view) {
        this.consentBt = (AppCompatButton) view.findViewById(LNd998w.enable_reminder_bt);
        this.titleTv = (AppCompatTextView) view.findViewById(LNd998w.title_tv);
        this.descriptionTv = (AppCompatTextView) view.findViewById(LNd998w.description_tv);
        this.cancelIv = (AppCompatImageView) view.findViewById(LNd998w.dialog_cancel_iv);
        this.consentTypeIv = (AppCompatImageView) view.findViewById(LNd998w.consent_type_iv);
    }

    private final void lF33E() {
        AppCompatButton appCompatButton = this.consentBt;
        if (appCompatButton != null) {
            appCompatButton.setOnClickListener(this);
        }
        AppCompatImageView appCompatImageView = this.cancelIv;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(this);
        }
    }

    private final void setData() {
        if (getContext() != null) {
            AppCompatTextView appCompatTextView = this.titleTv;
            if (appCompatTextView != null) {
                ConsentMetaData consentMetaData = this.consentMetaData;
                if (consentMetaData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
                    consentMetaData = null;
                }
                appCompatTextView.setText(consentMetaData.getAckTitle());
            }
            AppCompatTextView appCompatTextView2 = this.descriptionTv;
            if (appCompatTextView2 != null) {
                ConsentMetaData consentMetaData2 = this.consentMetaData;
                if (consentMetaData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
                    consentMetaData2 = null;
                }
                appCompatTextView2.setText(consentMetaData2.getAckDescription());
            }
            AppCompatButton appCompatButton = this.consentBt;
            if (appCompatButton != null) {
                ConsentMetaData consentMetaData3 = this.consentMetaData;
                if (consentMetaData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
                    consentMetaData3 = null;
                }
                appCompatButton.setText(consentMetaData3.getAckButtonText());
            }
            AppCompatImageView appCompatImageView = this.consentTypeIv;
            if (appCompatImageView != null) {
                VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(contextRequireContext);
                ConsentMetaData consentMetaData4 = this.consentMetaData;
                if (consentMetaData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
                    consentMetaData4 = null;
                }
                VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, consentMetaData4.getAckImageUrl(), null, 2, null).oZ7qYn(), appCompatImageView, null, 2, null);
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.fragment.app.VVpVRy
    public void dismiss() {
        super.dismiss();
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return W7Cnq5.CommonConsentDialogBottomSheet;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = LNd998w.enable_reminder_bt;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            dismiss();
            return;
        }
        int i11 = LNd998w.dialog_cancel_iv;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("key_extra_sms_consent_meta");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.smssdk.model.ConsentMetaData");
            this.consentMetaData = (ConsentMetaData) serializable;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(N1vNRFSd.consent_bottom_sheet_layout, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
        lF33E();
        setData();
    }
}
