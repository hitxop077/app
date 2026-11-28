package net.one97.paytm.moneytransfer.collect.view.activity;

import Ce.N1vNRFSd;
import Je.LNd998w;
import Le.RFQ3AA8;
import Pe.Bv3FS;
import Pe.I1KGSb0S;
import Pe.ItX6BnZf;
import Vn.PYiNAdIe;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.moneytransfer.AXWzg4r;
import net.one97.paytm.moneytransfer.O5Z56VT6;
import net.one97.paytm.moneytransfer.base.view.MTBaseActivityV3;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J'\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0017\u0010\rR\u0016\u0010\u001a\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, d2 = {"Lnet/one97/paytm/moneytransfer/collect/view/activity/PaymentReqActivity;", "Lnet/one97/paytm/moneytransfer/base/view/MTBaseActivityV3;", "LLe/RFQ3AA8;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "zqwV0", "Landroidx/fragment/app/Fragment;", "fragment", "", "isAdd", "", RkpDetection.RKP_TAG, "kbvYIwF", "(Landroidx/fragment/app/Fragment;ZLjava/lang/String;)V", "z4RQA", "njNibPNp", "Landroidx/fragment/app/Fragment;", "defaultFragment", "vo5p9AUA", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;", "gmzPK", "Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;", "getViewModel", "()Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;", "setViewModel", "(Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;)V", "viewModel", "LCe/N1vNRFSd;", "zYD7SXW6", "LCe/N1vNRFSd;", "getViewModelFactory", "()LCe/N1vNRFSd;", "setViewModelFactory", "(LCe/N1vNRFSd;)V", "viewModelFactory", "xINpNt2d", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentReqActivity extends MTBaseActivityV3 implements RFQ3AA8 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PaymentRequestVM viewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Fragment defaultFragment;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String TAG = "PaymentReqActivity";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public N1vNRFSd viewModelFactory;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.collect.view.activity.PaymentReqActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent aXYSYCVY(Context context, DeepLinkData deepLinkData) {
            String strWkn69g;
            Uri mDeepLinkUri;
            Uri mDeepLinkUri2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) PaymentReqActivity.class);
            String queryParameter = null;
            intent.putExtra("url", deepLinkData != null ? deepLinkData.getMUrlType() : null);
            intent.putExtra(SFMiYa.EXTRA_INTENT_UPI_PASSBOOK_TAB, deepLinkData != null ? deepLinkData.getMFeatureType() : null);
            if (deepLinkData != null && (mDeepLinkUri2 = deepLinkData.getMDeepLinkUri()) != null) {
                queryParameter = mDeepLinkUri2.getQueryParameter("rrn");
            }
            intent.putExtra("rrn", queryParameter);
            if (deepLinkData == null || (mDeepLinkUri = deepLinkData.getMDeepLinkUri()) == null || (strWkn69g = mDeepLinkUri.getQueryParameter("utm_source")) == null) {
                strWkn69g = PYiNAdIe.eszJ2B0a.wkn69g();
            }
            intent.putExtra("utm_source", strWkn69g);
            intent.setFlags(537001984);
            return intent;
        }

        public final void eLbhX59K(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(eszJ2B0a(context));
        }

        public final Intent eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) PaymentReqActivity.class);
            intent.setFlags(537001984);
            return intent;
        }

        public Companion() {
        }
    }

    public final void kbvYIwF(Fragment fragment, boolean isAdd, String TAG) {
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti(TAG);
        if ((fragmentIQPti == null || !fragmentIQPti.isAdded()) && !isFinishing()) {
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            int i10 = net.one97.paytm.moneytransfer.SFMiYa.money_transfer_fade_in;
            int i11 = net.one97.paytm.moneytransfer.SFMiYa.money_transfer_fade_out;
            uvR31TdRtsRj.c1pvtY(i10, i11, i10, i11);
            if (!isAdd || !uvR31TdRtsRj.jAM6dcNA()) {
                uvR31TdRtsRj.n84TFkA9(O5Z56VT6.container, fragment, TAG);
                uvR31TdRtsRj.qLLw0g();
            } else {
                uvR31TdRtsRj.eLbhX59K(O5Z56VT6.container, fragment, TAG);
                uvR31TdRtsRj.oZ7qYn(TAG);
                uvR31TdRtsRj.qLLw0g();
            }
        }
    }

    @Override // net.one97.paytm.moneytransfer.base.view.MTBaseActivityV3, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LNd998w.aXYSYCVY().dUI84(this);
        setContentView(AXWzg4r.payment_req_activity);
        z4RQA(getIntent());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        z4RQA(intent);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    public final void z4RQA(Intent intent) {
        String strWkn69g;
        String stringExtra;
        Fragment fragment = null;
        if (intent == null || !intent.hasExtra(SFMiYa.EXTRA_INTENT_UPI_PASSBOOK_TAB)) {
            this.TAG = "PaymentReqFragment";
            ItX6BnZf.Companion companion = ItX6BnZf.INSTANCE;
            String stringExtra2 = intent != null ? intent.getStringExtra("rrn") : null;
            if (intent == null || (strWkn69g = intent.getStringExtra("utm_source")) == null) {
                strWkn69g = PYiNAdIe.eszJ2B0a.wkn69g();
            }
            this.defaultFragment = companion.eszJ2B0a(stringExtra2, strWkn69g);
        } else {
            String stringExtra3 = intent.getStringExtra(SFMiYa.EXTRA_INTENT_UPI_PASSBOOK_TAB);
            if (stringExtra3 == null) {
                this.TAG = "PaymentReqFragment";
                ItX6BnZf.Companion companion2 = ItX6BnZf.INSTANCE;
                String stringExtra4 = intent.getStringExtra("rrn");
                stringExtra = intent.getStringExtra("utm_source");
                if (stringExtra == null) {
                    stringExtra = PYiNAdIe.eszJ2B0a.wkn69g();
                }
                this.defaultFragment = companion2.eszJ2B0a(stringExtra4, stringExtra);
            } else {
                int iHashCode = stringExtra3.hashCode();
                if (iHashCode != -1552712635) {
                    if (iHashCode != 1229346774) {
                        if (iHashCode == 1880144622 && stringExtra3.equals("payment_transactions")) {
                            try {
                                UpiUtilsKT.eszJ2B0a.tV9jQB5(this);
                                finish();
                            } catch (Exception unused) {
                                this.TAG = "PaymentReqTransactionsFragment";
                                this.defaultFragment = I1KGSb0S.INSTANCE.eszJ2B0a();
                            }
                        } else {
                            this.TAG = "PaymentReqFragment";
                            ItX6BnZf.Companion companion3 = ItX6BnZf.INSTANCE;
                            String stringExtra5 = intent.getStringExtra("rrn");
                            stringExtra = intent.getStringExtra("utm_source");
                            if (stringExtra == null) {
                                stringExtra = PYiNAdIe.eszJ2B0a.wkn69g();
                            }
                            this.defaultFragment = companion3.eszJ2B0a(stringExtra5, stringExtra);
                        }
                    } else if (stringExtra3.equals("block_users")) {
                        this.defaultFragment = Bv3FS.INSTANCE.eszJ2B0a();
                    } else {
                        this.TAG = "PaymentReqFragment";
                        ItX6BnZf.Companion companion4 = ItX6BnZf.INSTANCE;
                        String stringExtra6 = intent.getStringExtra("rrn");
                        stringExtra = intent.getStringExtra("utm_source");
                        if (stringExtra == null) {
                            stringExtra = PYiNAdIe.eszJ2B0a.wkn69g();
                        }
                        this.defaultFragment = companion4.eszJ2B0a(stringExtra6, stringExtra);
                    }
                } else if (stringExtra3.equals("getpendingrequests")) {
                    ItX6BnZf.Companion companion5 = ItX6BnZf.INSTANCE;
                    String stringExtra7 = intent.getStringExtra("rrn");
                    String stringExtra8 = intent.getStringExtra("utm_source");
                    if (stringExtra8 == null) {
                        stringExtra8 = PYiNAdIe.eszJ2B0a.wkn69g();
                    }
                    this.defaultFragment = companion5.eszJ2B0a(stringExtra7, stringExtra8);
                } else {
                    this.TAG = "PaymentReqFragment";
                    ItX6BnZf.Companion companion6 = ItX6BnZf.INSTANCE;
                    String stringExtra9 = intent.getStringExtra("rrn");
                    stringExtra = intent.getStringExtra("utm_source");
                    if (stringExtra == null) {
                        stringExtra = PYiNAdIe.eszJ2B0a.wkn69g();
                    }
                    this.defaultFragment = companion6.eszJ2B0a(stringExtra9, stringExtra);
                }
            }
        }
        Fragment fragment2 = this.defaultFragment;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultFragment");
        } else {
            fragment = fragment2;
        }
        kbvYIwF(fragment, false, this.TAG);
    }

    @Override // Le.RFQ3AA8
    public void zqwV0() {
        kbvYIwF(Bv3FS.INSTANCE.eszJ2B0a(), true, "PaymentReqBlockedFragment");
    }
}
