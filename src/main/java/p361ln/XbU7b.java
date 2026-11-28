package p361ln;

import Ac.HicDZW;
import M7.U080F;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.RFQ3AA8;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.smssdk.N1vNRFSd;
import net.one97.paytm.smssdk.W7Cnq5;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import net.one97.paytm.smssdk.consent.LNd998w;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p482pn.AccessibilityText;
import p482pn.ConsentMetaData;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p542rn.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¥\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\r*\u00019\u0018\u0000 \u0088\u00012\u00020\u00012\u00020\u0002:\u0002\u0089\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010!\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001aH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u0007J\u000f\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\u0007J\u0017\u0010+\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010\u0019J\u000f\u0010,\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010\u0007J\u0019\u0010/\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\nH\u0002¢\u0006\u0004\b2\u0010\u0007J\u000f\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u0010\u0007J\u000f\u00104\u001a\u00020\nH\u0003¢\u0006\u0004\b4\u0010\u0007J\u000f\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u0010\u0007J\u000f\u00106\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u0010\u0007J\u000f\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u0010\u0007J\u000f\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\b8\u0010\u0007J\u000f\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\nH\u0002¢\u0006\u0004\b<\u0010\u0007J\u000f\u0010=\u001a\u00020\nH\u0002¢\u0006\u0004\b=\u0010\u0007J\u0019\u0010?\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bA\u0010@J\u000f\u0010B\u001a\u00020\nH\u0002¢\u0006\u0004\bB\u0010\u0007J#\u0010D\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010>2\b\u0010C\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u001dH\u0003¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010MR\u0018\u0010T\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010MR\u001c\u0010X\u001a\n U*\u0004\u0018\u00010\u001d0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010_\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010MR\u0018\u0010c\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010MR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010l\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010iR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010r\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010iR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010x\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010uR\u0018\u0010|\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u001f\u0010\u0080\u0001\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR \u0010\u0082\u0001\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u007fR\u001a\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010WR\u0019\u0010\u0087\u0001\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u008a\u0001"}, d2 = {"Lln/XbU7b;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/smssdk/consent/LNd998w;", "listener", "<init>", "(Lnet/one97/paytm/smssdk/consent/LNd998w;)V", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "(Landroid/view/View;)V", "", CJRWalletConstants.REQUEST_CODE, "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "getTheme", "()I", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "dismiss", "onDestroy", "initViews", "xdu68", "Lpn/LNd998w;", "data", "eYV4OT", "(Lpn/LNd998w;)V", "sxFvHXY", "cHqesYC", "k5jtefQd", "zQo6G", "l67YuttP", "ncaY0ovd", "y2LsG", "nZA6mbkU", "ln/XbU7b$AAnYcst", "yhZm6", "()Lln/XbU7b$AAnYcst;", "bPMWP", "oTNo2", "Lcom/airbnb/lottie/LottieAnimationView;", "rVUZ0kT", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "verQq", "kizXFy", "animation", "awwDYus", "(Lcom/airbnb/lottie/LottieAnimationView;Ljava/lang/String;)V", "eventAction", "eKMa02P", "(Ljava/lang/String;)V", "njNibPNp", "Lnet/one97/paytm/smssdk/consent/LNd998w;", "Landroidx/appcompat/widget/AppCompatTextView;", "vo5p9AUA", "Landroidx/appcompat/widget/AppCompatTextView;", "tvTalkBackDoneSmsConsent", "gmzPK", "tvErrorSmsConsent", "zYD7SXW6", "tvTalkBackBodySmsConsent", "xINpNt2d", "tvTalkBackHeadingSmsConsent", "kotlin.jvm.PlatformType", "fdmP9GD", "Ljava/lang/String;", RkpDetection.RKP_TAG, "Landroidx/appcompat/widget/AppCompatButton;", "vskcqLTQ", "Landroidx/appcompat/widget/AppCompatButton;", "consentBt", "pz7TsV", "I", "SMS_PERMISSION_READ_REQ_CODE", "dNE3s", "titleTv", "i2VlO", "descriptionTv", "Landroidx/appcompat/widget/AppCompatImageView;", "zigsCJW", "Landroidx/appcompat/widget/AppCompatImageView;", "cancelIv", "ca3iT", "Lcom/airbnb/lottie/LottieAnimationView;", "progressViewThreeDots", "bBHqyf", "consentTypeLv", "Landroidx/recyclerview/widget/RecyclerView;", "xnFvJEz", "Landroidx/recyclerview/widget/RecyclerView;", "rvPointers", "cOkM2", "ackTypeLv", "Landroid/widget/TextView;", "sRtu3PUY", "Landroid/widget/TextView;", "titleAckTv", "ytgMq", "descAckTv", "Landroidx/constraintlayout/widget/ConstraintLayout;", "lw3QOa", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clRootView", "", "qLTwSRg", "Ljava/util/List;", "consentsRemaining", "kEFka3", "consentKeys", "nhkrxQ", "currentConsentKey", "gzG2nSGx", "Lpn/LNd998w;", "consentMetaData", "aunfN", "MY3jR", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XbU7b extends RFQ3AA8 implements View.OnClickListener {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public LottieAnimationView consentTypeLv;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public LottieAnimationView ackTypeLv;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public LottieAnimationView progressViewThreeDots;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public AppCompatTextView titleTv;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AppCompatTextView tvErrorSmsConsent;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public ConsentMetaData consentMetaData;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public AppCompatTextView descriptionTv;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public List consentKeys;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ConstraintLayout clRootView;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public String currentConsentKey;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final LNd998w listener;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int SMS_PERMISSION_READ_REQ_CODE;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public List consentsRemaining;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView titleAckTv;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AppCompatTextView tvTalkBackDoneSmsConsent;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AppCompatButton consentBt;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AppCompatTextView tvTalkBackHeadingSmsConsent;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public RecyclerView rvPointers;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView descAckTv;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AppCompatTextView tvTalkBackBodySmsConsent;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public AppCompatImageView cancelIv;

    /* JADX INFO: renamed from: ln.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(FragmentActivity activity, ConsentMetaData consentMetaData, LNd998w listener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(consentMetaData, "consentMetaData");
            Intrinsics.checkNotNullParameter(listener, "listener");
            XbU7b xbU7b = new XbU7b(listener);
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_extra_sms_consent_meta", consentMetaData);
            xbU7b.setArguments(bundle);
            if (!Intrinsics.areEqual(Thread.currentThread().getName(), SFMiYa.URL_TYPE_MAIN)) {
                xbU7b.show(activity.getSupportFragmentManager(), "SingleConsentGlobalDialog");
                return;
            }
            Thread.currentThread().getName();
            try {
                xbU7b.showNow(activity.getSupportFragmentManager(), "SingleConsentGlobalDialog");
            } catch (IllegalStateException e10) {
                e10.getMessage();
                HicDZW.zDWsfFRp(e10);
                xbU7b.show(activity.getSupportFragmentManager(), "SingleConsentGlobalDialog");
            }
        }

        public Companion() {
        }
    }

    public XbU7b(LNd998w listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        this.TAG = N1vNRFSd.class.getName();
        this.SMS_PERMISSION_READ_REQ_CODE = 5001;
    }

    private final void bPMWP() {
        AppCompatButton appCompatButton = this.consentBt;
        if (appCompatButton != null) {
            appCompatButton.setEnabled(false);
        }
        try {
            rVUZ0kT(this.progressViewThreeDots);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private final void cHqesYC() {
        AppCompatButton appCompatButton = this.consentBt;
        if (appCompatButton != null) {
            appCompatButton.setOnClickListener(this);
        }
        AppCompatImageView appCompatImageView = this.cancelIv;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(this);
        }
    }

    private final void eKMa02P(String eventAction) {
        String strELbhX59K;
        boolean zELbhX59K;
        p542rn.RFQ3AA8 rfq3aa8;
        if (Intrinsics.areEqual(this.currentConsentKey, "ocl.permission.universal.whatsapp_consent")) {
            strELbhX59K = MY3jR.eszJ2B0a.zDWsfFRp();
            zELbhX59K = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.eLbhX59K("ocl.permission.universal.sms_read_consent");
        } else {
            strELbhX59K = MY3jR.eszJ2B0a.eLbhX59K();
            zELbhX59K = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.eLbhX59K("ocl.permission.universal.whatsapp_consent");
        }
        String str = strELbhX59K;
        boolean z10 = zELbhX59K;
        if (this.consentMetaData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
        }
        ConsentMetaData consentMetaData = this.consentMetaData;
        if (consentMetaData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
            consentMetaData = null;
        }
        if (consentMetaData.getConsentPrefArray() != null) {
            ConsentMetaData consentMetaData2 = this.consentMetaData;
            if (consentMetaData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
                consentMetaData2 = null;
            }
            List<String> consentPrefArray = consentMetaData2.getConsentPrefArray();
            Intrinsics.checkNotNull(consentPrefArray);
            rfq3aa8 = consentPrefArray.size() > 1 ? p542rn.RFQ3AA8.MULTIPLE : p542rn.RFQ3AA8.INDIVIDUAL;
        } else {
            rfq3aa8 = p542rn.RFQ3AA8.INDIVIDUAL;
        }
        p542rn.RFQ3AA8 rfq3aa9 = rfq3aa8;
        ConsentMetaData consentMetaData3 = null;
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        ConsentMetaData consentMetaData4 = this.consentMetaData;
        if (consentMetaData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
        } else {
            consentMetaData3 = consentMetaData4;
        }
        String screenName = consentMetaData3.getScreenName();
        if (screenName == null) {
            SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            screenName = companion.rJCQt16(fragmentActivityRequireActivity);
        }
        mY3jR.zPJpxWz(str, eventAction, screenName, rfq3aa9, z10);
    }

    private final void initViews(View view) {
        this.consentBt = (AppCompatButton) view.findViewById(net.one97.paytm.smssdk.LNd998w.enable_reminder_bt);
        this.titleTv = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.title_tv);
        this.descriptionTv = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.description_tv);
        this.cancelIv = (AppCompatImageView) view.findViewById(net.one97.paytm.smssdk.LNd998w.dialog_cancel_iv);
        this.progressViewThreeDots = (LottieAnimationView) view.findViewById(net.one97.paytm.smssdk.LNd998w.loading_three_dots_view);
        this.consentTypeLv = (LottieAnimationView) view.findViewById(net.one97.paytm.smssdk.LNd998w.consent_type_lv);
        this.rvPointers = (RecyclerView) view.findViewById(net.one97.paytm.smssdk.LNd998w.pointers_rv);
        this.ackTypeLv = (LottieAnimationView) view.findViewById(net.one97.paytm.smssdk.LNd998w.ack_type_lv);
        this.titleAckTv = (TextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.title_ack_tv);
        this.descAckTv = (TextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.desc_ack_tv);
        this.clRootView = (ConstraintLayout) view.findViewById(net.one97.paytm.smssdk.LNd998w.cl_root_view);
        int i10 = net.one97.paytm.smssdk.LNd998w.tvTalkBackDoneSmsConsent;
        this.tvTalkBackDoneSmsConsent = (AppCompatTextView) view.findViewById(i10);
        this.tvErrorSmsConsent = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.tvErrorSmsConsent);
        this.tvTalkBackDoneSmsConsent = (AppCompatTextView) view.findViewById(i10);
        this.tvTalkBackBodySmsConsent = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.tvTalkBackBodySmsConsent);
        this.tvTalkBackHeadingSmsConsent = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.tvTalkBackHeadingSmsConsent);
    }

    private final void k5jtefQd() {
        zQo6G();
    }

    private final void kizXFy() {
        for (View view : CollectionsKt.listOf((Object[]) new View[]{this.consentBt, this.titleTv, this.descriptionTv, this.consentTypeLv, this.rvPointers})) {
            if (view != null) {
                SmsSdkUtils.eszJ2B0a.mK94T(view);
            }
        }
    }

    private final void l67YuttP() {
        Context context = getContext();
        if (context != null) {
            if (!Lx1jI.eGN7m5(context)) {
                AppCompatTextView appCompatTextView = this.tvErrorSmsConsent;
                if (appCompatTextView != null) {
                    SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
                    String string = getString(net.one97.paytm.smssdk.XbU7b.text_consent_no_internet_desc);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    companion.sgXstV(appCompatTextView, string, this.consentBt, this.descriptionTv);
                    return;
                }
                return;
            }
            Objects.toString(Thread.currentThread());
            AppCompatTextView appCompatTextView2 = this.tvErrorSmsConsent;
            if (appCompatTextView2 != null) {
                SmsSdkUtils.eszJ2B0a.eTQUrp(appCompatTextView2, this.descriptionTv);
            }
            bPMWP();
            String str = this.currentConsentKey;
            if (str != null) {
                net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.rtsRj(context, true, str, true, yhZm6());
            }
        }
    }

    private final void nZA6mbkU() {
        this.listener.aXYSYCVY(false, -2, "FAILURE", null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ncaY0ovd() {
        List list = this.consentsRemaining;
        if (list != null && !list.isEmpty()) {
            xdu68();
        } else {
            y2LsG();
            eKMa02P(MY3jR.eszJ2B0a.dUI84());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oTNo2() {
        AppCompatButton appCompatButton = this.consentBt;
        if (appCompatButton != null) {
            appCompatButton.setEnabled(true);
        }
        try {
            verQq(this.progressViewThreeDots);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private final void rVUZ0kT(LottieAnimationView view) {
        if (view != null) {
            view.setVisibility(0);
            view.setAnimation("Payments-Loader.json");
            view.loop(true);
            view.playAnimation();
        }
    }

    private final void verQq(LottieAnimationView view) {
        if (view != null) {
            view.cancelAnimation();
            view.setVisibility(8);
        }
    }

    private final void zQo6G() {
        if (getContext() != null) {
            if (StringsKt.equals$default(this.currentConsentKey, "ocl.permission.universal.sms_read_consent", false, 2, null)) {
                SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                if (!companion.eLbhX59K(fragmentActivityRequireActivity, "android.permission.READ_SMS")) {
                    if (shouldShowRequestPermissionRationale("android.permission.READ_SMS")) {
                        requestPermissions(new String[]{"android.permission.READ_SMS"}, this.SMS_PERMISSION_READ_REQ_CODE);
                        return;
                    }
                    net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
                    FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                    if (!c2013MY3jR.eszJ2B0a(fragmentActivityRequireActivity2).qLLw0g("sms_permission_never_ask", false, false)) {
                        requestPermissions(new String[]{"android.permission.READ_SMS"}, this.SMS_PERMISSION_READ_REQ_CODE);
                        return;
                    }
                    FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                    companion.osx7Pl0E(fragmentActivityRequireActivity3);
                    return;
                }
            }
            l67YuttP();
        }
    }

    public final void awwDYus(LottieAnimationView view, String animation) {
        if (view != null) {
            view.setAnimation(animation);
        }
        if (view != null) {
            view.setRepeatCount(-1);
        }
        if (view != null) {
            view.setRepeatMode(1);
        }
        if (view != null) {
            view.playAnimation();
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.fragment.app.VVpVRy
    public void dismiss() {
        super.dismiss();
    }

    public final void eYV4OT(ConsentMetaData data) {
        if (getContext() != null && data != null) {
            AppCompatTextView appCompatTextView = this.titleTv;
            if (appCompatTextView != null) {
                appCompatTextView.setText(data.getSeekTitle());
            }
            AppCompatTextView appCompatTextView2 = this.descriptionTv;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(data.getSeekDescription());
            }
            AppCompatButton appCompatButton = this.consentBt;
            if (appCompatButton != null) {
                appCompatButton.setText(data.getSeekButtonText());
            }
            awwDYus(this.consentTypeLv, data.getSeekImageUrl());
            List<p482pn.Lx1jI> pointers = data.getPointers();
            if (pointers != null) {
                RecyclerView recyclerView = this.rvPointers;
                if (recyclerView != null) {
                    recyclerView.setVisibility(0);
                }
                RecyclerView recyclerView2 = this.rvPointers;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(new p392mn.MY3jR(pointers, N1vNRFSd.item_single_consent_pointer));
                }
                RecyclerView recyclerView3 = this.rvPointers;
                if (recyclerView3 != null) {
                    recyclerView3.setLayoutManager(new GridLayoutManager(getActivity(), 2));
                }
            }
            eKMa02P(MY3jR.eszJ2B0a.oZ7qYn());
        }
        sxFvHXY(data);
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return W7Cnq5.CommonConsentDialogBottomSheet;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (SmsSdkUtils.eszJ2B0a.wtGiK9b(dialog)) {
            eKMa02P(MY3jR.eszJ2B0a.osx7Pl0E());
        }
        super.onCancel(dialog);
        nZA6mbkU();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        ConsentMetaData consentMetaData = null;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = net.one97.paytm.smssdk.LNd998w.enable_reminder_bt;
        if (numValueOf == null || numValueOf.intValue() != i10) {
            int i11 = net.one97.paytm.smssdk.LNd998w.dialog_cancel_iv;
            if (numValueOf != null && numValueOf.intValue() == i11) {
                eKMa02P(MY3jR.eszJ2B0a.aXYSYCVY());
                dismiss();
                nZA6mbkU();
                return;
            }
            return;
        }
        Context context = getContext();
        if (context != null) {
            SmsSdkUtils.eszJ2B0a.eLbhX59K(context, "android.permission.READ_SMS");
            ConsentMetaData consentMetaData2 = this.consentMetaData;
            if (consentMetaData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
                consentMetaData2 = null;
            }
            consentMetaData2.getConsentKey();
            net.one97.paytm.smssdk.consent.RFQ3AA8 rfq3aa8 = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a;
            ConsentMetaData consentMetaData3 = this.consentMetaData;
            if (consentMetaData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
            } else {
                consentMetaData = consentMetaData3;
            }
            String consentKey = consentMetaData.getConsentKey();
            if (consentKey == null) {
                consentKey = "";
            }
            rfq3aa8.eLbhX59K(consentKey);
            k5jtefQd();
        }
        eKMa02P(MY3jR.eszJ2B0a.eszJ2B0a());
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
        return inflater.inflate(N1vNRFSd.fragment_single_consent_global, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        p056bn.RFQ3AA8.njNibPNp.eszJ2B0a(EventType.SMS_CONSENT_DISMISS, new p320kd.AAnYcst(net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.eLbhX59K("ocl.permission.universal.sms_read_consent")));
        U080F.eszJ2B0a.n84TFkA9();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == this.SMS_PERMISSION_READ_REQ_CODE) {
            if (!(grantResults.length == 0) && grantResults[0] == 0) {
                l67YuttP();
                return;
            }
            if (!shouldShowRequestPermissionRationale("android.permission.READ_SMS")) {
                net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                c2013MY3jR.eszJ2B0a(fragmentActivityRequireActivity).eImdmIyv("sms_permission_never_ask", true, false);
            }
            dismiss();
            nZA6mbkU();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ConsentMetaData consentMetaData = this.consentMetaData;
        if (consentMetaData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
            consentMetaData = null;
        }
        List<String> consentsToDisplay$smssdk_release = consentMetaData.getConsentsToDisplay$smssdk_release();
        this.consentsRemaining = consentsToDisplay$smssdk_release != null ? CollectionsKt.toMutableList((Collection) consentsToDisplay$smssdk_release) : null;
        ConsentMetaData consentMetaData2 = this.consentMetaData;
        if (consentMetaData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
            consentMetaData2 = null;
        }
        List<String> consentPrefArray = consentMetaData2.getConsentPrefArray();
        this.consentKeys = consentPrefArray != null ? CollectionsKt.toMutableList((Collection) consentPrefArray) : null;
        initViews(view);
        cHqesYC();
        xdu68();
        Dialog dialog = getDialog();
        if (dialog != null) {
            SmsSdkUtils.eszJ2B0a.oZ7qYn(dialog);
        }
    }

    public final void sxFvHXY(ConsentMetaData data) {
        AccessibilityText accessibilityText$smssdk_release;
        AccessibilityText accessibilityText$smssdk_release2;
        AccessibilityText accessibilityText$smssdk_release3;
        AppCompatImageView appCompatImageView = this.cancelIv;
        String body = null;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription((data == null || (accessibilityText$smssdk_release3 = data.getAccessibilityText$smssdk_release()) == null) ? null : accessibilityText$smssdk_release3.getCancelButton());
        }
        AppCompatTextView appCompatTextView = this.tvTalkBackHeadingSmsConsent;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription((data == null || (accessibilityText$smssdk_release2 = data.getAccessibilityText$smssdk_release()) == null) ? null : accessibilityText$smssdk_release2.getHeading());
        }
        AppCompatTextView appCompatTextView2 = this.tvTalkBackBodySmsConsent;
        if (appCompatTextView2 != null) {
            if (data != null && (accessibilityText$smssdk_release = data.getAccessibilityText$smssdk_release()) != null) {
                body = accessibilityText$smssdk_release.getBody();
            }
            appCompatTextView2.setContentDescription(body);
        }
    }

    public final void xdu68() {
        List list = this.consentsRemaining;
        if (list != null) {
            String str = (String) list.remove(0);
            this.currentConsentKey = str;
            ConsentMetaData consentMetaData = null;
            if (Intrinsics.areEqual(str, "ocl.permission.universal.whatsapp_consent")) {
                ConsentMetaData consentMetaData2 = this.consentMetaData;
                if (consentMetaData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
                } else {
                    consentMetaData = consentMetaData2;
                }
                eYV4OT(consentMetaData.getSingleConsentMetaData$smssdk_release().get("ocl.permission.universal.whatsapp_consent"));
                return;
            }
            if (Intrinsics.areEqual(this.currentConsentKey, "ocl.permission.universal.sms_read_consent")) {
                ConsentMetaData consentMetaData3 = this.consentMetaData;
                if (consentMetaData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
                } else {
                    consentMetaData = consentMetaData3;
                }
                eYV4OT(consentMetaData.getSingleConsentMetaData$smssdk_release().get("ocl.permission.universal.sms_read_consent"));
            }
        }
    }

    public final void y2LsG() {
        kizXFy();
        AppCompatButton appCompatButton = this.consentBt;
        if (appCompatButton != null) {
            appCompatButton.setEnabled(false);
        }
        TextView textView = this.titleAckTv;
        if (textView != null) {
            ConsentMetaData consentMetaData = this.consentMetaData;
            if (consentMetaData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
                consentMetaData = null;
            }
            textView.setText(consentMetaData.getAckTitle());
        }
        TextView textView2 = this.descAckTv;
        if (textView2 != null) {
            ConsentMetaData consentMetaData2 = this.consentMetaData;
            if (consentMetaData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
                consentMetaData2 = null;
            }
            textView2.setText(consentMetaData2.getAckDescription());
        }
        LottieAnimationView lottieAnimationView = this.ackTypeLv;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation("consent_success.zip");
        }
        LottieAnimationView lottieAnimationView2 = this.ackTypeLv;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.addAnimatorListener(SmsSdkUtils.eszJ2B0a.q1ORKN(this));
        }
        LottieAnimationView lottieAnimationView3 = this.ackTypeLv;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.playAnimation();
        }
        List<View> listListOf = CollectionsKt.listOf((Object[]) new View[]{this.ackTypeLv, this.titleAckTv, this.descAckTv});
        for (View view : listListOf) {
            if (view != null) {
                view.setVisibility(0);
            }
        }
        for (View view2 : listListOf) {
            if (view2 != null) {
                SmsSdkUtils.eszJ2B0a.myMyVU(view2);
            }
        }
        AppCompatTextView appCompatTextView = this.tvTalkBackDoneSmsConsent;
        if (appCompatTextView != null) {
            ConsentMetaData consentMetaData3 = this.consentMetaData;
            if (consentMetaData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
                consentMetaData3 = null;
            }
            AccessibilityText accessibilityText$smssdk_release = consentMetaData3.getAccessibilityText$smssdk_release();
            appCompatTextView.setContentDescription(accessibilityText$smssdk_release != null ? accessibilityText$smssdk_release.getPostConsentMessage() : null);
        }
        AppCompatTextView appCompatTextView2 = this.tvTalkBackDoneSmsConsent;
        if (appCompatTextView2 != null) {
            appCompatTextView2.sendAccessibilityEvent(8);
        }
    }

    public final AAnYcst yhZm6() {
        return new AAnYcst();
    }

    public XbU7b() {
        this(W7Cnq5.eszJ2B0a.eszJ2B0a());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements LNd998w {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.smssdk.consent.LNd998w
        public void aXYSYCVY(boolean z10, int i10, String str, String str2, String str3) {
            String unused = XbU7b.this.TAG;
            if (XbU7b.this.getContext() == null || !XbU7b.this.isVisible()) {
                return;
            }
            XbU7b.this.oTNo2();
            String unused2 = XbU7b.this.TAG;
            XbU7b.this.listener.aXYSYCVY(z10, i10, str, str2, str3);
            if (z10) {
                XbU7b.this.ncaY0ovd();
                return;
            }
            AppCompatTextView appCompatTextView = XbU7b.this.tvErrorSmsConsent;
            if (appCompatTextView != null) {
                XbU7b xbU7b = XbU7b.this;
                SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
                String string = xbU7b.getString(net.one97.paytm.smssdk.XbU7b.text_consent_update_failed_desc);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                companion.sgXstV(appCompatTextView, string, xbU7b.consentBt, xbU7b.descriptionTv);
            }
        }

        @Override // net.one97.paytm.smssdk.consent.LNd998w
        public void eszJ2B0a(Map map, int i10, String str, String str2, String str3) {
        }
    }
}
