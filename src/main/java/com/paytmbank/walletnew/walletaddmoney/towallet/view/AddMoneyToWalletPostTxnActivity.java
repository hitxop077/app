package com.paytmbank.walletnew.walletaddmoney.towallet.view;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.A0;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.MkXy0K3;
import com.paytmbank.walletnew.Q1tGL;
import com.paytmbank.walletnew.SubscriptionResponseBody;
import com.paytmbank.walletnew.SubscriptionStatusModel;
import com.paytmbank.walletnew.U080F;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.V5yw5Kcl;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.coreModel.PBOrderSummary;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.q;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.utilitycommon.d;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0094\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u001b\u0010#\u001a\u00020\b2\n\u0010\"\u001a\u00060 j\u0002`!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\b2\u0006\u0010\"\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0003J=\u00102\u001a\u00020\b2\u0006\u0010-\u001a\u00020\f2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\f2\u0018\b\u0002\u00101\u001a\u0012\u0012\u0004\u0012\u00020\f0/j\b\u0012\u0004\u0012\u00020\f`0H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\u0003J\u000f\u00105\u001a\u00020\bH\u0003¢\u0006\u0004\b5\u0010\u0003J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u00020\f2\b\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b=\u0010>J\u0019\u0010A\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u00010?H\u0014¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\b2\u0006\u0010D\u001a\u00020CH\u0014¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bG\u0010\u000fJ\u0015\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\b¢\u0006\u0004\bL\u0010\u0003J\u000f\u0010M\u001a\u00020\bH\u0016¢\u0006\u0004\bM\u0010\u0003J\u0015\u0010N\u001a\u00020\b2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\bN\u0010OJ%\u0010U\u001a\u00020\b2\n\u0010R\u001a\u00060Pj\u0002`Q2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010S¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\b¢\u0006\u0004\bW\u0010\u0003R\u0016\u0010X\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0005\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010q\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010Y\u001a\u0004\bq\u0010\u0017\"\u0004\br\u0010sR\"\u0010t\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010Y\u001a\u0004\bu\u0010\u0017\"\u0004\bv\u0010sR\"\u0010w\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010Y\u001a\u0004\bw\u0010\u0017\"\u0004\bx\u0010sR$\u0010z\u001a\u0004\u0018\u00010y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR'\u0010\u0080\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0080\u0001\u0010^\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0005\b\u0083\u0001\u0010\u000fR\u001d\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u0089\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010Y\u001a\u0005\b\u008a\u0001\u0010\u0017\"\u0005\b\u008b\u0001\u0010sR1\u0010\u008e\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u0095\u0001"}, d2 = {"Lcom/paytmbank/walletnew/walletaddmoney/towallet/view/AddMoneyToWalletPostTxnActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "<init>", "()V", "Lcom/paytmbank/walletnew/q;", "binder", "Lcom/paytmbank/walletnew/A0;", "viewModel", "", "getAndSetData", "(Lcom/paytmbank/walletnew/q;Lcom/paytmbank/walletnew/A0;)V", "init", "", "downloadUrl", "downloadInvoiceFile", "(Ljava/lang/String;)V", "Landroid/net/Uri;", "uri", "", "downloadData", "(Landroid/net/Uri;)J", "", "isDownloadManagerEnabled", "()Z", "isExternalStorageWritable", "Landroid/app/Activity;", "context", "loadHomeButton", "(Landroid/app/Activity;)V", "addWidgetScrollListner", "loadDoneButton", "addDealsView", "Lcom/paytmbank/walletnew/coreModel/PBOrderSummary;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJROrderSummary;", "response", "updateOrderData", "(Lcom/paytmbank/walletnew/coreModel/PBOrderSummary;)V", "Lcom/paytmbank/walletnew/RyQme;", "updateSubscriptionAddMoneyData", "(Lcom/paytmbank/walletnew/RyQme;)V", "handleSubscriptionDetailsClick", "openSendMoneyToBank", "sendEventForSendMoneyToBank", "openScanActivity", "downloadInvoice", GAUtil.EVENT, "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "sendGAEventWithLabel", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "openPassbook", "shareScreen", "Landroid/view/View;", SFConstants.VIEW, "Landroid/graphics/Bitmap;", "viewToBitmap", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "Lcom/paytmbank/walletnew/Q1tGL;", "state", "getState", "(Lcom/paytmbank/walletnew/Q1tGL;)Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "downloadFile", "Ljava/io/File;", "file", "showPdf", "(Ljava/io/File;)V", "openCST", "onBackPressed", "updateState", "(Lcom/paytmbank/walletnew/Q1tGL;)V", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRCommonNetworkCall;", "request", "Landroid/content/DialogInterface$OnClickListener;", "onCancelClickListener", "showNetworkDialog", "(Lcom/paytmbank/networkmodule/PBCommonNetworkCall;Landroid/content/DialogInterface$OnClickListener;)V", "onCallbackReturn", "isFileAlreadyExists", "Z", "FILE_ALREADY_EXISTS", "J", "isAutomaticSubscriptionAdded", "mOrderId", "Ljava/lang/String;", "subscriptionID", "Lcom/paytmbank/walletnew/A0;", "getViewModel", "()Lcom/paytmbank/walletnew/A0;", "setViewModel", "(Lcom/paytmbank/walletnew/A0;)V", "Lcom/paytmbank/walletnew/q;", "getBinder", "()Lcom/paytmbank/walletnew/q;", "setBinder", "(Lcom/paytmbank/walletnew/q;)V", "Lcom/paytmbank/walletnew/walletaddmoney/towallet/view/AddMoneyToWalletPostTxnDetailFragment;", "postTxnDetailFragment", "Lcom/paytmbank/walletnew/walletaddmoney/towallet/view/AddMoneyToWalletPostTxnDetailFragment;", "getPostTxnDetailFragment", "()Lcom/paytmbank/walletnew/walletaddmoney/towallet/view/AddMoneyToWalletPostTxnDetailFragment;", "setPostTxnDetailFragment", "(Lcom/paytmbank/walletnew/walletaddmoney/towallet/view/AddMoneyToWalletPostTxnDetailFragment;)V", "isFromOrderScreen", "setFromOrderScreen", "(Z)V", "doCheckOrderStatusByPolling", "getDoCheckOrderStatusByPolling", "setDoCheckOrderStatusByPolling", AddMoneyConstants.KEY_IS_CALLBACK_NEED, "setCallbackRequired", "", "mHomewidget", "Ljava/lang/Object;", "getMHomewidget", "()Ljava/lang/Object;", "setMHomewidget", "(Ljava/lang/Object;)V", "deeplinkSource", "getDeeplinkSource", "()Ljava/lang/String;", "setDeeplinkSource", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "shouldShowSetupAutomaticAddMoneyView", "getShouldShowSetupAutomaticAddMoneyView", "setShouldShowSetupAutomaticAddMoneyView", "Landroidx/lifecycle/RNKsLmd;", "", "clickListener", "Landroidx/lifecycle/RNKsLmd;", "getClickListener", "()Landroidx/lifecycle/RNKsLmd;", "setClickListener", "(Landroidx/lifecycle/RNKsLmd;)V", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyToWalletPostTxnActivity extends BaseActivity {
    public q binder;
    private boolean doCheckOrderStatusByPolling;
    private boolean isAutomaticSubscriptionAdded;
    private boolean isCallbackRequired;
    private boolean isFileAlreadyExists;
    private boolean isFromOrderScreen;
    private Object mHomewidget;
    private String mOrderId;
    public AddMoneyToWalletPostTxnDetailFragment postTxnDetailFragment;
    private boolean shouldShowSetupAutomaticAddMoneyView;
    private String subscriptionID;
    public A0 viewModel;
    private long FILE_ALREADY_EXISTS = -2;
    private String deeplinkSource = "";
    private final Handler handler = new Handler();
    private RNKsLmd clickListener = new RNKsLmd() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.Lx1jI
        @Override // androidx.lifecycle.RNKsLmd
        public final void onChanged(Object obj) {
            AddMoneyToWalletPostTxnActivity.clickListener$lambda$18(this.njNibPNp, ((Integer) obj).intValue());
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends com.paytm.utility.permission.JQAVH {
        public final /* synthetic */ String aXYSYCVY;

        public AAnYcst(String str) {
            this.aXYSYCVY = str;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            Toast.makeText(AddMoneyToWalletPostTxnActivity.this, "Permission denied", 0).show();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            AddMoneyToWalletPostTxnActivity.this.downloadInvoiceFile(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements DialogInterface.OnClickListener {
            public final /* synthetic */ AddMoneyToWalletPostTxnActivity njNibPNp;

            public MY3jR(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity) {
                this.njNibPNp = addMoneyToWalletPostTxnActivity;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                if (this.njNibPNp.isFinishing()) {
                    return;
                }
                this.njNibPNp.finish();
            }
        }

        public LNd998w() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(PBCommonNetworkCall value) {
            Intrinsics.checkNotNullParameter(value, "value");
            AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity = AddMoneyToWalletPostTxnActivity.this;
            addMoneyToWalletPostTxnActivity.showNetworkDialog(value, new MY3jR(addMoneyToWalletPostTxnActivity));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[U080F.values().length];
            try {
                iArr[U080F.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U080F.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U080F.FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[Q1tGL.values().length];
            try {
                iArr2[Q1tGL.SUCCESS_INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Q1tGL.SUCCESS_DETAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Q1tGL.FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements View.OnClickListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddMoneyToWalletPostTxnActivity.this.onCallbackReturn();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd {
        public RFQ3AA8() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Q1tGL value) {
            Intrinsics.checkNotNullParameter(value, "value");
            AddMoneyToWalletPostTxnActivity.this.getBinder().a(value);
            AddMoneyToWalletPostTxnActivity.this.getPostTxnDetailFragment().cHqesYC(AddMoneyToWalletPostTxnActivity.this.getDeeplinkSource());
            AddMoneyToWalletPostTxnActivity.this.getPostTxnDetailFragment().sxFvHXY(value);
            if (value == Q1tGL.LOADING) {
                net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(AddMoneyToWalletPostTxnActivity.this.getBinder().f3686K);
                return;
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(AddMoneyToWalletPostTxnActivity.this.getBinder().f3686K);
            if (AddMoneyToWalletPostTxnActivity.this.getIsCallbackRequired()) {
                AddMoneyToWalletPostTxnActivity.this.loadDoneButton();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class a extends BroadcastReceiver {
        public final long eszJ2B0a;

        public a(long j10) {
            this.eszJ2B0a = j10;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Long lValueOf;
            Uri uri;
            if (intent != null) {
                try {
                    lValueOf = Long.valueOf(intent.getLongExtra("extra_download_id", -1L));
                } catch (Exception unused) {
                    return;
                }
            } else {
                lValueOf = null;
            }
            Bundle extras = intent != null ? intent.getExtras() : null;
            DownloadManager.Query query = new DownloadManager.Query();
            Intrinsics.checkNotNull(extras);
            query.setFilterById(extras.getLong("extra_download_id"));
            Object systemService = context != null ? context.getSystemService(Item.CTA_URL_TYPE_DOWNLOAD) : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
            Cursor cursorQuery = ((DownloadManager) systemService).query(query);
            AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity = AddMoneyToWalletPostTxnActivity.this;
            try {
                if (cursorQuery.moveToFirst()) {
                    int i10 = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                    if (i10 == 8) {
                        long j10 = cursorQuery.getInt(0);
                        if (lValueOf != null && lValueOf.longValue() == j10 && lValueOf.longValue() == this.eszJ2B0a && (uri = Uri.parse(cursorQuery.getString(cursorQuery.getColumnIndex("local_uri")))) != null) {
                            addMoneyToWalletPostTxnActivity.showPdf(new File(addMoneyToWalletPostTxnActivity.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), uri.getLastPathSegment()));
                        }
                    } else if (i10 == 16) {
                        cursorQuery.getInt(0);
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorQuery, th2);
                    throw th3;
                }
            }
        }
    }

    private final void addDealsView() {
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        addMoneyListener.loadPostPaymentDealFragment(supportFragmentManager, IN53Wicu.deals_fragment_container);
    }

    private final void addWidgetScrollListner() {
        getBinder().f3712w.setOnScrollChangeListener(new NestedScrollView.N1vNRFSd() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.AAnYcst
            @Override // androidx.core.widget.NestedScrollView.N1vNRFSd
            public final void eszJ2B0a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
                AddMoneyToWalletPostTxnActivity.addWidgetScrollListner$lambda$14(this.eszJ2B0a, nestedScrollView, i10, i11, i12, i13);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addWidgetScrollListner$lambda$14(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity, NestedScrollView v10, int i10, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (i11 > i13) {
            addMoneyToWalletPostTxnActivity.getBinder().f3705p.setVisibility(8);
        }
        if (i11 < i13) {
            addMoneyToWalletPostTxnActivity.getBinder().f3705p.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clickListener$lambda$18(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity, int i10) {
        if (i10 == IN53Wicu.backArrowImv) {
            addMoneyToWalletPostTxnActivity.onBackPressed();
            return;
        }
        if (i10 == IN53Wicu.rl_view_passbook) {
            addMoneyToWalletPostTxnActivity.openPassbook();
            return;
        }
        if (i10 == IN53Wicu.rl_add_wallet) {
            addMoneyToWalletPostTxnActivity.openScanActivity();
            return;
        }
        if (i10 == IN53Wicu.rl_dl_invoice) {
            addMoneyToWalletPostTxnActivity.downloadInvoice();
            return;
        }
        if (i10 == IN53Wicu.rl_help) {
            addMoneyToWalletPostTxnActivity.openCST();
            return;
        }
        if (i10 == IN53Wicu.shareImv) {
            addMoneyToWalletPostTxnActivity.shareScreen();
            return;
        }
        if (i10 == IN53Wicu.rl_sendmoney) {
            addMoneyToWalletPostTxnActivity.openSendMoneyToBank();
        } else if (i10 == IN53Wicu.subscriptionDetails) {
            addMoneyToWalletPostTxnActivity.handler.removeCallbacksAndMessages(null);
            addMoneyToWalletPostTxnActivity.handleSubscriptionDetailsClick();
        }
    }

    private final long downloadData(Uri uri) {
        try {
            if (!isDownloadManagerEnabled() || !isExternalStorageWritable()) {
                return 0L;
            }
            Object systemService = getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
            DownloadManager downloadManager = (DownloadManager) systemService;
            DownloadManager.Request request = new DownloadManager.Request(uri);
            Object value = getViewModel().zqwV0().getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBOrderSummary");
            String str = SFMiYa.INVOICE_TEXT + ((PBOrderSummary) value).getId();
            File file = new File(getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), str + ".pdf");
            if (file.exists()) {
                showPdf(file);
                this.isFileAlreadyExists = true;
                return this.FILE_ALREADY_EXISTS;
            }
            this.isFileAlreadyExists = false;
            request.setTitle(str);
            request.setDescription("Downloading...");
            request.setDestinationInExternalFilesDir(this, Environment.DIRECTORY_DOWNLOADS, str + ".pdf");
            request.setNotificationVisibility(1);
            return downloadManager.enqueue(request);
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    private final void downloadInvoice() {
        getViewModel().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void downloadInvoiceFile(String downloadUrl) {
        if (!d.bsO5Vo() && !com.paytm.utility.permission.VVpVRy.eLbhX59K(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            com.paytm.utility.permission.VVpVRy.osx7Pl0E(this, "android.permission.WRITE_EXTERNAL_STORAGE", com.paytm.utility.permission.VVpVRy.MY3jR.FILE, "addMoney", AddMoneyToWalletPostTxnActivity.class.getName(), "addMoney", new AAnYcst(downloadUrl));
            return;
        }
        try {
            downloadFile(downloadUrl);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private final void getAndSetData(q binder, A0 viewModel) {
        Intent intent = getIntent();
        if (intent != null) {
            this.isCallbackRequired = intent.getBooleanExtra(AddMoneyConstants.KEY_IS_CALLBACK_NEED, false);
            if (intent.hasExtra("source")) {
                String stringExtra = intent.getStringExtra("source");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                this.deeplinkSource = stringExtra;
            }
            if (intent.hasExtra(AddMoneyConstants.ADD_MONEY_KYC_STATUS)) {
                A0 viewModel2 = getViewModel();
                String stringExtra2 = intent.getStringExtra(AddMoneyConstants.ADD_MONEY_KYC_STATUS);
                viewModel2.aaT6EaG(stringExtra2 != null ? stringExtra2 : "");
            }
            this.isAutomaticSubscriptionAdded = intent.getBooleanExtra(AddMoneyConstants.IS_ADD_MONEY_POST_TXN_AUTOMATIC, false);
            this.subscriptionID = intent.getStringExtra(AddMoneyConstants.SUBSCRIPTION_ID);
            this.isFromOrderScreen = StringsKt.equals(AddMoneyDeepLinkConstant.QUERY_PARAMETER_ORDER_DETAIL, intent.getStringExtra("key_source"), true);
            this.doCheckOrderStatusByPolling = intent.getBooleanExtra(AddMoneyConstants.DO_CHECK_ORDER_STATUS_BY_POLLING, false);
            this.mOrderId = intent.getStringExtra("order_id");
        }
        viewModel.dQccS3(this.isFromOrderScreen);
        if (TextUtils.isEmpty(this.mOrderId) && TextUtils.isEmpty(this.subscriptionID)) {
            finish();
            return;
        }
        binder.a(viewModel);
        Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(IN53Wicu.addMoneyToWalletDetailFragment);
        Intrinsics.checkNotNull(fragmentYRhi0ouT, "null cannot be cast to non-null type com.paytmbank.walletnew.walletaddmoney.towallet.view.AddMoneyToWalletPostTxnDetailFragment");
        setPostTxnDetailFragment((AddMoneyToWalletPostTxnDetailFragment) fragmentYRhi0ouT);
        init();
    }

    private final String getState(Q1tGL state) {
        if (state == null) {
            return "PENDING";
        }
        int i10 = MY3jR.aXYSYCVY[state.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return "SUCCESS";
        }
        return i10 != 3 ? "PENDING" : "FAILURE";
    }

    private final void handleSubscriptionDetailsClick() {
        U080F u080fCS1hSU = getViewModel().cS1hSU();
        int i10 = u080fCS1hSU == null ? -1 : MY3jR.eszJ2B0a[u080fCS1hSU.ordinal()];
        if (i10 == 1 || i10 == 2) {
            sendGAEventWithLabel("custom_event", "view_details_clicked", CollectionsKt.arrayListOf(this.isAutomaticSubscriptionAdded ? "auto_add" : "add_money"));
            c.eszJ2B0a.n84TFkA9(this);
        } else {
            if (i10 != 3) {
                return;
            }
            sendGAEventWithLabel("custom_event", GAConstants.SETUP_AUTOMATIC_CLICKED, CollectionsKt.arrayListOf(this.isAutomaticSubscriptionAdded ? "auto_add" : "add_money"));
            c.eszJ2B0a.c1pvtY(this);
        }
    }

    private final void init() {
        updateState(Q1tGL.INITIAL);
        getViewModel().rGuJugJ().observe(this, new RFQ3AA8());
        if (!this.isCallbackRequired) {
            loadHomeButton(this);
        }
        getViewModel().kYt7w().observe(this, new LNd998w());
        getViewModel().zqwV0().observe(this, new RNKsLmd() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.RFQ3AA8
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AddMoneyToWalletPostTxnActivity.init$lambda$5(this.njNibPNp, (PBNetworkDataModel) obj);
            }
        });
        getViewModel().nTsRtF9().observe(this, new RNKsLmd() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.LNd998w
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AddMoneyToWalletPostTxnActivity.init$lambda$7(this.njNibPNp, (Pair) obj);
            }
        });
        getViewModel().uGNMI().observe(this, new RNKsLmd() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.N1vNRFSd
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AddMoneyToWalletPostTxnActivity.init$lambda$8(this.njNibPNp, (Boolean) obj);
            }
        });
        getViewModel().lJEvO().observe(this, new RNKsLmd() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.XbU7b
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AddMoneyToWalletPostTxnActivity.init$lambda$9(this.njNibPNp, (Boolean) obj);
            }
        });
        getViewModel().rJZoEBN().observe(this, new RNKsLmd() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.W7Cnq5
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AddMoneyToWalletPostTxnActivity.init$lambda$10(this.njNibPNp, (String) obj);
            }
        });
        getViewModel().kwniG().observe(this, this.clickListener);
        getViewModel().m8rcW6().observe(this, new RNKsLmd() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.GU39Hcg
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AddMoneyToWalletPostTxnActivity.init$lambda$11(this.njNibPNp, (U080F) obj);
            }
        });
        getViewModel().ahxwvx7().observe(this, new RNKsLmd() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.HicDZW
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AddMoneyToWalletPostTxnActivity.init$lambda$12(this.njNibPNp, (SubscriptionResponseBody) obj);
            }
        });
        if (this.isAutomaticSubscriptionAdded) {
            getViewModel().kHUok5hr(this.subscriptionID);
        } else {
            getViewModel().hk3cm(U080F.NO_STATE);
            A0.i8UtiT(getViewModel(), null, 1, null);
            getViewModel().fxjjp3L(this.mOrderId, this.doCheckOrderStatusByPolling);
        }
        addDealsView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$10(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        addMoneyToWalletPostTxnActivity.downloadInvoiceFile(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$11(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity, U080F state) {
        SubscriptionResponseBody responseBody;
        Intrinsics.checkNotNullParameter(state, "state");
        addMoneyToWalletPostTxnActivity.getBinder().a(state);
        androidx.databinding.JQAVH jqavhJcL6PiUV = addMoneyToWalletPostTxnActivity.getViewModel().jcL6PiUV();
        SubscriptionStatusModel subscriptionStatusModelMnnFu = addMoneyToWalletPostTxnActivity.getViewModel().mnnFu();
        jqavhJcL6PiUV.set((subscriptionStatusModelMnnFu == null || (responseBody = subscriptionStatusModelMnnFu.getResponseBody()) == null) ? null : responseBody.getSubscriptionDetail());
        addMoneyToWalletPostTxnActivity.getPostTxnDetailFragment().oXxpXY(state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$12(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity, SubscriptionResponseBody subscriptionResponseBody) {
        Intrinsics.checkNotNull(subscriptionResponseBody);
        addMoneyToWalletPostTxnActivity.updateSubscriptionAddMoneyData(subscriptionResponseBody);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$5(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity, PBNetworkDataModel response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof PBOrderSummary) {
            addMoneyToWalletPostTxnActivity.updateOrderData((PBOrderSummary) response);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$7(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity, Pair error) {
        Intrinsics.checkNotNullParameter(error, "error");
        c.eszJ2B0a.qLLw0g(addMoneyToWalletPostTxnActivity, (PBNetworkCustomError) error.getSecond(), "javaClass", null, Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$8(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity, Boolean bool) {
        if (bool.booleanValue()) {
            if (addMoneyToWalletPostTxnActivity.getViewModel().rGuJugJ().getValue() == Q1tGL.SUCCESS_DETAIL || addMoneyToWalletPostTxnActivity.getViewModel().rGuJugJ().getValue() == Q1tGL.SUCCESS_INITIAL) {
                addMoneyToWalletPostTxnActivity.getBinder().f3710u.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$9(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity, Boolean bool) {
        if (bool.booleanValue()) {
            addMoneyToWalletPostTxnActivity.getBinder().f3708s.setVisibility(0);
        }
    }

    private final boolean isDownloadManagerEnabled() {
        int applicationEnabledSetting = getPackageManager().getApplicationEnabledSetting("com.android.providers.downloads");
        return (applicationEnabledSetting == 2 || applicationEnabledSetting == 3 || applicationEnabledSetting == 4) ? false : true;
    }

    private final boolean isExternalStorageWritable() {
        return Intrinsics.areEqual("mounted", Environment.getExternalStorageState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadDoneButton() {
        String stringExtra;
        if (getBinder().f3677B != null) {
            getBinder().f3677B.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this, VxC6IxVA.elevation_effect_background));
            View view = getBinder().f3677B;
            Button button = view != null ? (Button) view.findViewById(IN53Wicu.btn_done) : null;
            if (button != null) {
                button.setVisibility(0);
            }
            Intent intent = getIntent();
            if (intent != null && (stringExtra = intent.getStringExtra(AddMoneyConstants.EXTRA_DONE_BUTTON_TEXT)) != null && button != null) {
                button.setText(stringExtra);
            }
            if (button != null) {
                button.setOnClickListener(new N1vNRFSd());
            }
        }
    }

    private final void loadHomeButton(Activity context) {
        if (context != null) {
            addWidgetScrollListner();
        }
    }

    private final void openPassbook() {
        sendGAEventWithLabel$default(this, "custom_event", GAConstants.PASSBOOK_CLICKED, null, 4, null);
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().handleDeepLink(this, AddMoneyDeepLinkConstant.DL_OPEN_PB_WALLET, null);
    }

    private final void openScanActivity() {
        sendGAEventWithLabel$default(this, "custom_event", GAConstants.MAKE_PAYMENT_CLICKED, null, 4, null);
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().handleDeepLink(this, SFMiYa.SCAN_DEEP_LINKING_URL, null);
    }

    private final void openSendMoneyToBank() {
        sendEventForSendMoneyToBank();
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().handleDeepLink(this, "paytmmp://cash_wallet?featuretype=wallet_to_ppb", null);
    }

    private final void sendEventForSendMoneyToBank() {
        String str = this.isFromOrderScreen ? AddMoneyConstants.ORDER_CATEGORY : AddMoneyConstants.POST_TRANSACTION_CATEGORY;
        MkXy0K3.zDWsfFRp(this, str, "Send_money_to_bank_clicked", AddMoneyConstants.POST_TRANSACTION_SCREEN_NAME, CollectionsKt.arrayListOf("", str, "", this.deeplinkSource), "");
    }

    private final void sendGAEventWithLabel(String event, String action, ArrayList<String> labels) {
        V5yw5Kcl.rJCQt16(this, event, action, labels, com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn(), this.deeplinkSource, GAConstants.WALLET_HOME_SCREEN_NAME, null, 64, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendGAEventWithLabel$default(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity, String str, String str2, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            arrayList = new ArrayList();
        }
        addMoneyToWalletPostTxnActivity.sendGAEventWithLabel(str, str2, arrayList);
    }

    private final void shareScreen() {
        MkXy0K3.zDWsfFRp(this, "add_money", "add_money_share_clicked", AddMoneyConstants.ADD_MONEY_POSTTRANSACTION_SCREEN_FLOW_NAME, CollectionsKt.arrayListOf("", "share_app", "", this.deeplinkSource), "");
        if (!d.bsO5Vo() && VX4rr.dUI84() && checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            VX4rr.zPJpxWz(this);
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.SUBJECT", getString(KOcix7AQ.post_payment_share_subject));
            String string = getString(KOcix7AQ.post_payment_add_money);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            intent.putExtra("android.intent.extra.TEXT", string);
            LinearLayout scrollViewContainer = getBinder().f3713x;
            Intrinsics.checkNotNullExpressionValue(scrollViewContainer, "scrollViewContainer");
            Uri uriJAM6dcNA = d.jAM6dcNA(this, viewToBitmap(scrollViewContainer));
            if (uriJAM6dcNA == null) {
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", uriJAM6dcNA);
            Intent intentCreateChooser = Intent.createChooser(intent, getString(KOcix7AQ.post_payment_share_title));
            if (intentCreateChooser.resolveActivity(getPackageManager()) != null) {
                startActivity(intentCreateChooser);
            } else {
                Toast.makeText(this, getString(KOcix7AQ.no_app_found), 1).show();
            }
        } catch (IOException e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        } catch (Exception e11) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e11.printStackTrace();
            }
        }
    }

    public static /* synthetic */ void showNetworkDialog$default(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity, PBCommonNetworkCall pBCommonNetworkCall, DialogInterface.OnClickListener onClickListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            onClickListener = null;
        }
        addMoneyToWalletPostTxnActivity.showNetworkDialog(pBCommonNetworkCall, onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNetworkDialog$lambda$19(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity, PBCommonNetworkCall pBCommonNetworkCall, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        if (p497q7.Lx1jI.eGN7m5(addMoneyToWalletPostTxnActivity)) {
            addMoneyToWalletPostTxnActivity.getViewModel().pRC4y(pBCommonNetworkCall);
        } else {
            showNetworkDialog$default(addMoneyToWalletPostTxnActivity, pBCommonNetworkCall, (DialogInterface.OnClickListener) null, 2, (Object) null);
        }
    }

    private final void updateOrderData(PBOrderSummary response) {
        getViewModel().vtWRdB6(response);
        getPostTxnDetailFragment().awwDYus(response);
    }

    private final void updateSubscriptionAddMoneyData(SubscriptionResponseBody response) {
        getViewModel().znIff(response.getSubscriptionDetail());
        getPostTxnDetailFragment().nZA6mbkU(response);
        long intfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_AUTOMATIC_TIMER_ADD_MONEY, 2000);
        if (intfromGTM >= 0) {
            this.handler.postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    AddMoneyToWalletPostTxnActivity.updateSubscriptionAddMoneyData$lambda$17(this.njNibPNp);
                }
            }, intfromGTM);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateSubscriptionAddMoneyData$lambda$17(AddMoneyToWalletPostTxnActivity addMoneyToWalletPostTxnActivity) {
        c.eszJ2B0a.n84TFkA9(addMoneyToWalletPostTxnActivity);
    }

    private final Bitmap viewToBitmap(View view) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().wrapContext(newBase));
    }

    public final void downloadFile(String downloadUrl) {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Uri uri = Uri.parse(downloadUrl);
        Intrinsics.checkNotNull(uri);
        long jDownloadData = downloadData(uri);
        if (jDownloadData > 0) {
            IntentFilter intentFilter = new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
            a aVar = new a(jDownloadData);
            if (Build.VERSION.SDK_INT >= 26) {
                fc6oya3h.RFQ3AA8.yxejkub(this, aVar, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null, 4);
            } else {
                registerReceiver(aVar, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null);
            }
        }
    }

    public final q getBinder() {
        q qVar = this.binder;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binder");
        return null;
    }

    public final RNKsLmd getClickListener() {
        return this.clickListener;
    }

    public final String getDeeplinkSource() {
        return this.deeplinkSource;
    }

    public final boolean getDoCheckOrderStatusByPolling() {
        return this.doCheckOrderStatusByPolling;
    }

    public final Handler getHandler() {
        return this.handler;
    }

    public final Object getMHomewidget() {
        return this.mHomewidget;
    }

    public final AddMoneyToWalletPostTxnDetailFragment getPostTxnDetailFragment() {
        AddMoneyToWalletPostTxnDetailFragment addMoneyToWalletPostTxnDetailFragment = this.postTxnDetailFragment;
        if (addMoneyToWalletPostTxnDetailFragment != null) {
            return addMoneyToWalletPostTxnDetailFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("postTxnDetailFragment");
        return null;
    }

    public final boolean getShouldShowSetupAutomaticAddMoneyView() {
        return this.shouldShowSetupAutomaticAddMoneyView;
    }

    public final A0 getViewModel() {
        A0 a10 = this.viewModel;
        if (a10 != null) {
            return a10;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    /* JADX INFO: renamed from: isCallbackRequired, reason: from getter */
    public final boolean getIsCallbackRequired() {
        return this.isCallbackRequired;
    }

    /* JADX INFO: renamed from: isFromOrderScreen, reason: from getter */
    public final boolean getIsFromOrderScreen() {
        return this.isFromOrderScreen;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getViewModel().lLajV96G() != null && getViewModel().lLajV96G() == Q1tGL.SUCCESS_DETAIL && !this.isFromOrderScreen) {
            getViewModel().bbHLTg0(Q1tGL.SUCCESS_INITIAL);
            return;
        }
        if (this.isCallbackRequired) {
            onCallbackReturn();
        } else {
            finish();
        }
        BaseActivity.Companion companion = BaseActivity.INSTANCE;
        if (companion.eszJ2B0a() == 1 || companion.eszJ2B0a() == 0) {
            showLogoutDialog();
        } else {
            super.onBackPressed();
        }
    }

    public final void onCallbackReturn() {
        Intent intent = new Intent();
        intent.putExtra(AddMoneyConstants.KEY_ADDMONEY_STATUS, getState(getViewModel().lLajV96G()));
        intent.putExtra("wallet_balance", getString(KOcix7AQ.add_paytm_balance_new) + " ₹ " + CJRWalletUtility.INSTANCE.getPrefMainWalletBalance(getApplicationContext()));
        setResult(-1, intent);
        finish();
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String strANB31q;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(AddMoneyConstants.KEY_SETUP_AUTOMATIC_ADD_MONEY_VIEW) && (strANB31q = p497q7.Lx1jI.aNB31q(this)) != null) {
            String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.WALLET_AUTO_ADD_MONEY_CTA_ENABLED, AddMoneyConstants.WALLET_COMPLIANCE_DEFAULT_VERSION);
            if (stringfromGTM.length() > 0 && CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q) && intent.getBooleanExtra(AddMoneyConstants.KEY_SETUP_AUTOMATIC_ADD_MONEY_VIEW, false)) {
                this.shouldShowSetupAutomaticAddMoneyView = true;
            }
        }
        setBinder((q) androidx.databinding.W7Cnq5.zPJpxWz(this, UpCEL.activity_add_money_post_transaction));
        setViewModel((A0) new KpPYc30(this).eszJ2B0a(A0.class));
        getAndSetData(getBinder(), getViewModel());
        MkXy0K3.eszJ2B0a(this, "/summary/add-money");
    }

    public final void openCST() {
        sendGAEventWithLabel$default(this, "custom_event", GAConstants.HELP_SECTION_CLICKED, null, 4, null);
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        companion.getAddMoneyListener().handleDeepLink(this, companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_ADD_MONEY_TO_WALLET_POST_TXN_CST_DEEPLINK, "paytmmp://mini-app?aId=5bdde7c737ee423b98beb769b281df5e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/ZmVhdHVyZXR5cGU9Y29tbW9uX21pbmkmb3Blbl9zY3JlZW49Y3N0X2Zsb3cifQ==&verticalId=2"), null);
        MkXy0K3.zDWsfFRp(this, "add_money", "add_money_24x7", AddMoneyConstants.ADD_MONEY_POSTTRANSACTION_SCREEN_FLOW_NAME, CollectionsKt.arrayListOf("", "", "", this.deeplinkSource), "");
    }

    public final void setBinder(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "<set-?>");
        this.binder = qVar;
    }

    public final void setCallbackRequired(boolean z10) {
        this.isCallbackRequired = z10;
    }

    public final void setClickListener(RNKsLmd rNKsLmd) {
        Intrinsics.checkNotNullParameter(rNKsLmd, "<set-?>");
        this.clickListener = rNKsLmd;
    }

    public final void setDeeplinkSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deeplinkSource = str;
    }

    public final void setDoCheckOrderStatusByPolling(boolean z10) {
        this.doCheckOrderStatusByPolling = z10;
    }

    public final void setFromOrderScreen(boolean z10) {
        this.isFromOrderScreen = z10;
    }

    public final void setMHomewidget(Object obj) {
        this.mHomewidget = obj;
    }

    public final void setPostTxnDetailFragment(AddMoneyToWalletPostTxnDetailFragment addMoneyToWalletPostTxnDetailFragment) {
        Intrinsics.checkNotNullParameter(addMoneyToWalletPostTxnDetailFragment, "<set-?>");
        this.postTxnDetailFragment = addMoneyToWalletPostTxnDetailFragment;
    }

    public final void setShouldShowSetupAutomaticAddMoneyView(boolean z10) {
        this.shouldShowSetupAutomaticAddMoneyView = z10;
    }

    public final void setViewModel(A0 a10) {
        Intrinsics.checkNotNullParameter(a10, "<set-?>");
        this.viewModel = a10;
    }

    public final void showNetworkDialog(final PBCommonNetworkCall request, DialogInterface.OnClickListener onCancelClickListener) {
        Intrinsics.checkNotNullParameter(request, "request");
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(KOcix7AQ.no_connection));
        builder.setMessage(getResources().getString(KOcix7AQ.no_internet));
        builder.setPositiveButton(getResources().getString(KOcix7AQ.network_retry_yes), new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.walletaddmoney.towallet.view.JQAVH
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                AddMoneyToWalletPostTxnActivity.showNetworkDialog$lambda$19(this.njNibPNp, request, dialogInterface, i10);
            }
        });
        if (onCancelClickListener != null) {
            builder.setCancelable(false);
            builder.setNegativeButton(KOcix7AQ.cancel, onCancelClickListener);
        }
        builder.show();
    }

    public final void showPdf(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(335544320);
            intent.setDataAndType(FileProvider.oZ7qYn(this, getApplicationContext().getPackageName() + ".provider", file), "application/pdf");
            intent.setFlags(1);
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(this, getString(KOcix7AQ.no_pdf), 0).show();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void updateState(Q1tGL state) {
        Intrinsics.checkNotNullParameter(state, "state");
        getViewModel().bbHLTg0(state);
    }
}
