package p361ln;

import Ac.HicDZW;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.N1vNRFSd;
import net.one97.paytm.smssdk.XbU7b;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import net.one97.paytm.smssdk.consent.LNd998w;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p392mn.MY3jR;
import p482pn.AccessibilityText;
import p482pn.ConsentMetaData;
import p482pn.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 Q2\u00020\u0001:\u0001RB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0006J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0019\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0006J\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u0013J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010\u0006J=\u0010-\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020)H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0007H\u0003¢\u0006\u0004\b2\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00108\u001a\n 5*\u0004\u0018\u00010)0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010CR\u0018\u0010J\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010CR\u0018\u0010L\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010CR\u0018\u0010N\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010CR\u0018\u0010P\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010?¨\u0006S"}, d2 = {"Lln/RFQ3AA8;", "Lln/LNd998w;", "Lnet/one97/paytm/smssdk/consent/LNd998w;", "listener", "<init>", "(Lnet/one97/paytm/smssdk/consent/LNd998w;)V", "()V", "", "setData", "", "yhZm6", "()I", "Landroid/view/View;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "eKMa02P", "(Landroid/view/View;)V", "ncaY0ovd", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "sxFvHXY", "awwDYus", "oTNo2", "Lnet/one97/paytm/smssdk/consent/N1vNRFSd;", "aDAs2Wj", "()Lnet/one97/paytm/smssdk/consent/N1vNRFSd;", "onDestroy", "eLTtT", "egPsQi", "ujRx4Hw0", "wfoNLtWI", "bbm3Ae8Q", "xUx1Ru", "", "status", "httpResponseCode", "", "upsStatus", "upsStatusCode", "statusMessage", "zHXKq7", "(ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", GAUtil.EVENT, "iQdQxA", "(Ljava/lang/String;)V", "ii763sXT", "zigsCJW", "Lnet/one97/paytm/smssdk/consent/LNd998w;", "kotlin.jvm.PlatformType", "ca3iT", "Ljava/lang/String;", RkpDetection.RKP_TAG, "Landroidx/recyclerview/widget/RecyclerView;", "bBHqyf", "Landroidx/recyclerview/widget/RecyclerView;", "rvPointers", "Lcom/airbnb/lottie/LottieAnimationView;", "xnFvJEz", "Lcom/airbnb/lottie/LottieAnimationView;", "lvConsentAnimationView", "Landroidx/appcompat/widget/AppCompatTextView;", "cOkM2", "Landroidx/appcompat/widget/AppCompatTextView;", "titleAckTv", "sRtu3PUY", "descAckTv", "ytgMq", "tvErrorSmsConsent", "lw3QOa", "tvTalkBackBodySmsConsent", "qLTwSRg", "tvTalkBackDoneSmsConsent", "kEFka3", "tvTalkBackHeadingSmsConsent", "nhkrxQ", "lvSuccess", "gzG2nSGx", "MY3jR", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends LNd998w {

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public RecyclerView rvPointers;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public AppCompatTextView titleAckTv;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public AppCompatTextView tvTalkBackHeadingSmsConsent;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public AppCompatTextView tvTalkBackBodySmsConsent;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public LottieAnimationView lvSuccess;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public AppCompatTextView tvTalkBackDoneSmsConsent;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public AppCompatTextView descAckTv;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public LottieAnimationView lvConsentAnimationView;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public AppCompatTextView tvErrorSmsConsent;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final LNd998w listener;

    /* JADX INFO: renamed from: ln.RFQ3AA8$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(FragmentActivity activity, ConsentMetaData consentMetaData, LNd998w listener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(consentMetaData, "consentMetaData");
            Intrinsics.checkNotNullParameter(listener, "listener");
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(listener);
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_extra_sms_consent_meta", consentMetaData);
            rfq3aa8.setArguments(bundle);
            if (!Intrinsics.areEqual(Thread.currentThread().getName(), SFMiYa.URL_TYPE_MAIN)) {
                rfq3aa8.show(activity.getSupportFragmentManager(), "CombinedConsentGlobalDailog");
                return;
            }
            Thread.currentThread().getName();
            try {
                rfq3aa8.showNow(activity.getSupportFragmentManager(), "CombinedConsentGlobalDailog");
            } catch (IllegalStateException e10) {
                e10.getMessage();
                HicDZW.zDWsfFRp(e10);
                rfq3aa8.show(activity.getSupportFragmentManager(), "CombinedConsentGlobalDailog");
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: ln.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1556RFQ3AA8 extends ClickableSpan {
        public C1556RFQ3AA8() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            RFQ3AA8.this.ii763sXT();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(RFQ3AA8.this.requireActivity(), net.one97.paytm.smssdk.AAnYcst.paytm_blue));
            ds2.setUnderlineText(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(LNd998w listener) {
        super(listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        this.TAG = RFQ3AA8.class.getName();
    }

    public static final void b2Rm3GCi(RFQ3AA8 rfq3aa8, View view) {
        rfq3aa8.ii763sXT();
    }

    private final void setData() {
        RecyclerView recyclerView;
        List<Lx1jI> pointers = zECWbFJ().getPointers();
        if (pointers != null && (recyclerView = this.rvPointers) != null) {
            recyclerView.setVisibility(0);
            recyclerView.setAdapter(new MY3jR(pointers, N1vNRFSd.item_combined_consent_pointer));
            recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        }
        boolean booleanFromGTM = JQAVH.eszJ2B0a.oyaOvpOs().getBooleanFromGTM("global_consent_has_know_more", true);
        String seekDescription = zECWbFJ().getSeekDescription();
        if (seekDescription == null || !booleanFromGTM) {
            return;
        }
        String string = getString(XbU7b.globalcombined_pre_consent_footer_link);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(zECWbFJ().getSeekDescription() + " " + string);
        int length = seekDescription.length();
        int length2 = seekDescription.length() + string.length() + 1;
        spannableString.setSpan(new StyleSpan(1), length, length2, 33);
        spannableString.setSpan(new C1556RFQ3AA8(), length, length2, 33);
        AppCompatTextView appCompatTextViewZQo6G = zQo6G();
        if (appCompatTextViewZQo6G != null) {
            appCompatTextViewZQo6G.setText(spannableString);
        }
        AppCompatTextView appCompatTextViewZQo6G2 = zQo6G();
        if (appCompatTextViewZQo6G2 != null) {
            appCompatTextViewZQo6G2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        AppCompatTextView appCompatTextView = this.tvTalkBackBodySmsConsent;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: ln.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RFQ3AA8.b2Rm3GCi(this.njNibPNp, view);
                }
            });
        }
    }

    @Override // p361ln.LNd998w
    /* JADX INFO: renamed from: aDAs2Wj, reason: merged with bridge method [inline-methods] */
    public net.one97.paytm.smssdk.consent.N1vNRFSd tGEOvI2() {
        return new AAnYcst();
    }

    @Override // p361ln.LNd998w
    public void awwDYus() {
        iQdQxA(p542rn.MY3jR.eszJ2B0a.eszJ2B0a());
    }

    public final void bbm3Ae8Q() {
        for (Object obj : CollectionsKt.listOf(this.titleAckTv, this.descAckTv, this.tvTalkBackDoneSmsConsent, this.lvSuccess)) {
            if (obj != null) {
                ((View) obj).setVisibility(0);
            }
        }
        AppCompatTextView appCompatTextView = this.tvTalkBackDoneSmsConsent;
        if (appCompatTextView != null) {
            appCompatTextView.sendAccessibilityEvent(8);
        }
    }

    @Override // p361ln.LNd998w
    public void eKMa02P(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.eKMa02P(view);
        this.rvPointers = (RecyclerView) view.findViewById(net.one97.paytm.smssdk.LNd998w.rvPointers);
        this.lvConsentAnimationView = (LottieAnimationView) view.findViewById(net.one97.paytm.smssdk.LNd998w.lvConsentAnimationView);
        this.titleAckTv = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.title_ack_tv);
        this.descAckTv = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.descAckTv);
        this.tvErrorSmsConsent = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.tvErrorSmsConsent);
        this.tvTalkBackBodySmsConsent = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.tvTalkBackBodySmsConsent);
        this.tvTalkBackDoneSmsConsent = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.tvTalkBackDoneSmsConsent);
        this.tvTalkBackHeadingSmsConsent = (AppCompatTextView) view.findViewById(net.one97.paytm.smssdk.LNd998w.tvTalkBackHeadingSmsConsent);
        this.lvSuccess = (LottieAnimationView) view.findViewById(net.one97.paytm.smssdk.LNd998w.lvSuccess);
    }

    public final void eLTtT() {
        AppCompatImageView appCompatImageViewOXxpXY = oXxpXY();
        if (appCompatImageViewOXxpXY != null) {
            AccessibilityText accessibilityText$smssdk_release = zECWbFJ().getAccessibilityText$smssdk_release();
            appCompatImageViewOXxpXY.setContentDescription(accessibilityText$smssdk_release != null ? accessibilityText$smssdk_release.getCancelButton() : null);
        }
        AppCompatTextView appCompatTextView = this.tvTalkBackHeadingSmsConsent;
        if (appCompatTextView != null) {
            AccessibilityText accessibilityText$smssdk_release2 = zECWbFJ().getAccessibilityText$smssdk_release();
            appCompatTextView.setContentDescription(accessibilityText$smssdk_release2 != null ? accessibilityText$smssdk_release2.getHeading() : null);
            AccessibilityText accessibilityText$smssdk_release3 = zECWbFJ().getAccessibilityText$smssdk_release();
            appCompatTextView.setContentDescription(accessibilityText$smssdk_release3 != null ? accessibilityText$smssdk_release3.getBody() : null);
        }
    }

    public final void egPsQi(View view) {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(net.one97.paytm.smssdk.LNd998w.lvConsentAnimationView);
        if (lottieAnimationView != null) {
            lottieAnimationView.setRepeatCount(-1);
            lottieAnimationView.setAnimation("combined_consent.zip");
            lottieAnimationView.setRepeatMode(1);
            lottieAnimationView.playAnimation();
        }
    }

    public final void iQdQxA(String event) {
        String strRJCQt16;
        p542rn.MY3jR mY3jR = p542rn.MY3jR.eszJ2B0a;
        ConsentMetaData consentMetaDataZECWbFJ = zECWbFJ();
        if (consentMetaDataZECWbFJ == null || (strRJCQt16 = consentMetaDataZECWbFJ.getScreenName()) == null) {
            SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            strRJCQt16 = companion.rJCQt16(fragmentActivityRequireActivity);
        }
        mY3jR.rjljd6i(event, strRJCQt16);
    }

    public final void ii763sXT() {
        iQdQxA(p542rn.MY3jR.eszJ2B0a.ivfTYNl());
        JQAVH jqavh = JQAVH.eszJ2B0a;
        p056bn.MY3jR mY3jROyaOvpOs = jqavh.oyaOvpOs();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        String stringFromGTM = jqavh.oyaOvpOs().getStringFromGTM("global_consent_know_more_url", "paytmmp://mini-app?aId=c16ff022b4bd1378ca02214ec26e41250ed5b542&data=eyJwYXJhbXMiOiI/IiwicGF0aCI6Ii9oNS1zZXR0aW5nc3Z1ZS9iZXRhL2luZGV4Lmh0bWwjL2g1LWdsb2JhbC1jb25zZW50LWtub3ctbW9yZT9sYW5kaW5nPXRydWUiLCJzcGFyYW1zIjp7InB1bGxSZWZyZXNoIjpmYWxzZSwiY2FuUHVsbERvd24iOmZhbHNlLCJzaG93VGl0bGVCYXIiOmZhbHNlfX0=");
        Intrinsics.checkNotNull(stringFromGTM);
        mY3jROyaOvpOs.handleDeeplink(fragmentActivityRequireActivity, stringFromGTM);
    }

    @Override // p361ln.LNd998w
    public void ncaY0ovd() {
        wfoNLtWI();
        ujRx4Hw0();
        iQdQxA(p542rn.MY3jR.eszJ2B0a.dUI84());
    }

    @Override // p361ln.LNd998w
    public void oTNo2() {
        List<String> consentPrefArray;
        Context context = getContext();
        if (context != null) {
            if (!p497q7.Lx1jI.eGN7m5(context)) {
                AppCompatTextView appCompatTextView = this.tvErrorSmsConsent;
                if (appCompatTextView != null) {
                    SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
                    String string = getString(XbU7b.text_consent_no_internet_desc);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    companion.sgXstV(appCompatTextView, string, oBgel(), zQo6G());
                    return;
                }
                return;
            }
            Objects.toString(Thread.currentThread());
            AppCompatTextView appCompatTextView2 = this.tvErrorSmsConsent;
            if (appCompatTextView2 != null) {
                SmsSdkUtils.eszJ2B0a.eTQUrp(appCompatTextView2, zQo6G());
            }
            cHqesYC();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ConsentMetaData consentMetaDataZECWbFJ = zECWbFJ();
            if (consentMetaDataZECWbFJ != null && (consentPrefArray = consentMetaDataZECWbFJ.getConsentPrefArray()) != null) {
                Iterator<T> it2 = consentPrefArray.iterator();
                while (it2.hasNext()) {
                    linkedHashMap.put((String) it2.next(), Boolean.TRUE);
                }
            }
            net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.jAM6dcNA(context, true, linkedHashMap, tGEOvI2());
        }
    }

    @Override // p361ln.LNd998w, androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (SmsSdkUtils.eszJ2B0a.wtGiK9b(dialog)) {
            iQdQxA(p542rn.MY3jR.eszJ2B0a.osx7Pl0E());
        }
        super.onCancel(dialog);
    }

    @Override // p361ln.LNd998w, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // p361ln.LNd998w, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        eKMa02P(view);
        setData();
        eLTtT();
        egPsQi(view);
        iQdQxA(p542rn.MY3jR.eszJ2B0a.oZ7qYn());
    }

    @Override // p361ln.LNd998w
    public void sxFvHXY() {
        iQdQxA(p542rn.MY3jR.eszJ2B0a.aXYSYCVY());
    }

    public final void ujRx4Hw0() {
        xUx1Ru();
        bbm3Ae8Q();
        AppCompatButton appCompatButtonOBgel = oBgel();
        if (appCompatButtonOBgel != null) {
            appCompatButtonOBgel.setEnabled(false);
        }
        LottieAnimationView lottieAnimationView = this.lvSuccess;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation("consent_success.zip");
            lottieAnimationView.addAnimatorListener(SmsSdkUtils.eszJ2B0a.q1ORKN(this));
            lottieAnimationView.playAnimation();
        }
    }

    public final void wfoNLtWI() {
        kizXFy();
        LottieAnimationView lottieAnimationView = this.lvConsentAnimationView;
        if (lottieAnimationView != null) {
            SmsSdkUtils.eszJ2B0a.mK94T(lottieAnimationView);
        }
        RecyclerView recyclerView = this.rvPointers;
        if (recyclerView != null) {
            SmsSdkUtils.eszJ2B0a.mK94T(recyclerView);
        }
    }

    public final void xUx1Ru() {
        AppCompatTextView appCompatTextView = this.titleAckTv;
        if (appCompatTextView != null) {
            appCompatTextView.setText(zECWbFJ().getAckTitle());
        }
        AppCompatTextView appCompatTextView2 = this.descAckTv;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(zECWbFJ().getAckDescription());
        }
        AppCompatTextView appCompatTextView3 = this.tvTalkBackDoneSmsConsent;
        if (appCompatTextView3 != null) {
            AccessibilityText accessibilityText$smssdk_release = zECWbFJ().getAccessibilityText$smssdk_release();
            appCompatTextView3.setContentDescription(accessibilityText$smssdk_release != null ? accessibilityText$smssdk_release.getPostConsentMessage() : null);
        }
    }

    @Override // p361ln.LNd998w
    public int yhZm6() {
        return N1vNRFSd.consent_global_bottom_sheet_layout;
    }

    public final void zHXKq7(boolean status, int httpResponseCode, String upsStatus, String upsStatusCode, String statusMessage) {
        if (getContext() == null || !isVisible()) {
            return;
        }
        rVUZ0kT();
        this.listener.aXYSYCVY(status, httpResponseCode, upsStatus, upsStatusCode, statusMessage);
        if (status) {
            ncaY0ovd();
            return;
        }
        AppCompatTextView appCompatTextView = this.tvErrorSmsConsent;
        if (appCompatTextView != null) {
            SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
            String string = getString(XbU7b.text_consent_update_failed_desc);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            companion.sgXstV(appCompatTextView, string, oBgel(), zQo6G());
        }
    }

    public RFQ3AA8() {
        this(W7Cnq5.eszJ2B0a.eszJ2B0a());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.smssdk.consent.N1vNRFSd {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.smssdk.consent.LNd998w
        public void aXYSYCVY(boolean z10, int i10, String str, String str2, String str3) {
            RFQ3AA8.this.zHXKq7(z10, i10, str, str2, str3);
        }

        @Override // net.one97.paytm.smssdk.consent.N1vNRFSd
        public void eLbhX59K(boolean z10, Map map, int i10, String str, String str2, String str3) {
            RFQ3AA8.this.zHXKq7(z10, i10, str, str2, str3);
        }

        @Override // net.one97.paytm.smssdk.consent.LNd998w
        public void eszJ2B0a(Map map, int i10, String str, String str2, String str3) {
        }
    }
}
