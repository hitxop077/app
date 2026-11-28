package com.paytmbank.walletnew;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener;
import com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u0000 «\u00012\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002¬\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0015\u001a\u00020\u000b2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010\bJ\u000f\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010\bJ\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010\bJ)\u0010+\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J1\u00101\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010/\u0018\u00010.j\f\u0012\u0006\u0012\u0004\u0018\u00010/\u0018\u0001`02\b\u0010-\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00105\u001a\u00020\u000b2\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u000b2\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b7\u00106J/\u0010;\u001a\u0004\u0018\u00010\u00112\b\u00108\u001a\u0004\u0018\u00010\u00112\b\u00109\u001a\u0004\u0018\u00010\u00112\b\u0010:\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u00020\u000b2\b\u0010@\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u000bH\u0016¢\u0006\u0004\bC\u0010\bJ-\u0010G\u001a\u00020\u000b2\b\u0010D\u001a\u0004\u0018\u00010\u00112\b\u0010E\u001a\u0004\u0018\u00010\u00132\b\u0010F\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u000bH\u0016¢\u0006\u0004\bI\u0010\bJ\u000f\u0010J\u001a\u00020\u000bH\u0016¢\u0006\u0004\bJ\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020=H\u0016¢\u0006\u0004\b\f\u0010LJ\u000f\u0010M\u001a\u00020=H\u0016¢\u0006\u0004\bM\u0010?J\u0019\u0010O\u001a\u00020\u000b2\b\u0010N\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bO\u0010BJ\u0017\u0010Q\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020&H\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\u0011H\u0016¢\u0006\u0004\bT\u0010BJ\u0017\u0010V\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u0011H\u0016¢\u0006\u0004\bV\u0010BJ\u000f\u0010W\u001a\u00020\u000bH\u0016¢\u0006\u0004\bW\u0010\bJ\u000f\u0010X\u001a\u00020\u000bH\u0016¢\u0006\u0004\bX\u0010\bJ\u000f\u0010Y\u001a\u00020\u000bH\u0016¢\u0006\u0004\bY\u0010\bJ\u001f\u0010[\u001a\u00020\u000b2\u000e\u0010Z\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000fH\u0016¢\u0006\u0004\b[\u0010\\J\u001f\u0010`\u001a\u00020\u000b2\u000e\u0010_\u001a\n\u0018\u00010]j\u0004\u0018\u0001`^H\u0016¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\u000bH\u0016¢\u0006\u0004\bb\u0010\bJ\u000f\u0010c\u001a\u00020\u000bH\u0016¢\u0006\u0004\bc\u0010\bJ\u0019\u0010f\u001a\u00020\u000b2\b\u0010e\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u000bH\u0016¢\u0006\u0004\bh\u0010\bJ\u000f\u0010i\u001a\u00020\u000bH\u0016¢\u0006\u0004\bi\u0010\bJ-\u0010k\u001a\u00020\u000b2\b\u0010D\u001a\u0004\u0018\u00010\u00112\b\u0010E\u001a\u0004\u0018\u00010\u00132\b\u0010j\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u000bH\u0016¢\u0006\u0004\bm\u0010\bJ\u000f\u0010n\u001a\u00020\u000bH\u0016¢\u0006\u0004\bn\u0010\bJ\u0017\u0010p\u001a\u00020\u000b2\b\u0010o\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bp\u0010BR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010x\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010|\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0088\u0001\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b`\u0010\u0087\u0001R\u0019\u0010\u008a\u0001\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0087\u0001Re\u0010\u008f\u0001\u001aP\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010/0.j\n\u0012\u0006\u0012\u0004\u0018\u00010/`0\u0018\u00010\u008b\u0001j'\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010/0.j\n\u0012\u0006\u0012\u0004\u0018\u00010/`0\u0018\u0001`\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R3\u0010\u0091\u0001\u001a\u001c\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u008b\u0001j\r\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u0001`\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008e\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0019\u0010\u0098\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0019\u0010¢\u0001\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u0087\u0001R\u0019\u0010¤\u0001\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010\u0087\u0001R\u0017\u0010¦\u0001\u001a\u00020=8\u0002X\u0082D¢\u0006\b\n\u0006\b¥\u0001\u0010\u0087\u0001R\u001e\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110§\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001¨\u0006\u00ad\u0001"}, d2 = {"Lcom/paytmbank/walletnew/Nk7OP;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Lcom/paytmbank/walletnew/passbook/subWallet/IJRAddMoneyHelperListener;", "Lcom/paytmbank/walletnew/BZKpDF;", "Lcom/paytmbank/walletnew/passbook/utility/CJRConstants;", "Lcom/paytmbank/walletnew/XaeRKn;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRPGTokenList;", "tokenList", "", "postUrl", "Lorg/json/JSONObject;", "postJson", "k1LND7E1", "(Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;Ljava/lang/String;Lorg/json/JSONObject;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onStart", "onStop", "fNlKEW8", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "tab", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "Lkotlin/collections/ArrayList;", "bJd1xA", "(Ljava/lang/String;)Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/Kuh1mAB7;", "notifierList", "kD6QDVn", "(Lcom/paytmbank/walletnew/Kuh1mAB7;)V", "smw6jwGK", "fromFormat", "toFormat", PaytmDbTables$EventLogColumns.COLUMN_TIME, "osx7Pl0E", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "qLLw0g", "()Z", "date", "c", "(Ljava/lang/String;)V", "n", "url", "jsonObject", "PBCJRTransaction", "f6F84m", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;)V", "vjNfR5j", "f4bPf", "mIsLoadingMoreTxns", "(Z)V", "mWpOmnr5", "amount", "b", "visibility", "uYRSwDm", "(I)V", "appliedPromoCode", "onAddMoneyVerifyResponse", AddMoneyConstants.THIRD_PARTY_ERROR, "onAddMoneyInvalidAmountEntered", "onAddMoneyRequestStart", "onAddMoneyRequestComplete", "onDestroy", "cjrpgTokenList", "gzG2nSGx", "(Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "dataModel", "vskcqLTQ", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "o", "B", "", "error1", "cS1hSU", "(Ljava/lang/Throwable;)V", "s", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "walletSsoToken", "pl7gz", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;)V", "d", "u", "str", "wPmIc", "Landroid/app/Activity;", "njNibPNp", "Landroid/app/Activity;", "mParentActivity", "Landroid/widget/LinearLayout;", "vo5p9AUA", "Landroid/widget/LinearLayout;", "mLoaderLl", "Landroid/app/Dialog;", "gmzPK", "Landroid/app/Dialog;", "mProgressDialogModalButton", "Landroid/app/ProgressDialog;", "zYD7SXW6", "Landroid/app/ProgressDialog;", "mProgressDialog", "xINpNt2d", "Ljava/lang/String;", "mPostUrl", "fdmP9GD", "Lorg/json/JSONObject;", "mPostJson", "Z", "mReloadBalance", "pz7TsV", "mShouldPostButtonClick", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "dNE3s", "Ljava/util/LinkedHashMap;", "mMapListTransactionCategory", "i2VlO", "mTransactionCategoryMapListOffline", "Lcom/paytmbank/walletnew/DuA2vx;", "zigsCJW", "Lcom/paytmbank/walletnew/DuA2vx;", "mSubwalletFragmentPresenter", "ca3iT", "I", "mSubWalletType", "Lcom/airbnb/lottie/LottieAnimationView;", "bBHqyf", "Lcom/airbnb/lottie/LottieAnimationView;", "mWalletLoaderView", "Lcom/paytmbank/walletnew/passbook/beans/CJRSubWallet;", "xnFvJEz", "Lcom/paytmbank/walletnew/passbook/beans/CJRSubWallet;", "mSubWalletData", "cOkM2", "showMiniMizeTransaction", "sRtu3PUY", "isFromCST", "ytgMq", "isLimitReached", "", "catQJwg", "()[Ljava/lang/String;", "filterTabArrays", "lw3QOa", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Nk7OP extends W8ZYB implements IJRAddMoneyHelperListener, BZKpDF, CJRConstants, XaeRKn {

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static Nk7OP qLTwSRg;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public LottieAnimationView mWalletLoaderView;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean showMiniMizeTransaction;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public int mSubWalletType;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final LinkedHashMap mMapListTransactionCategory;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public JSONObject mPostJson;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Dialog mProgressDialogModalButton;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public LinkedHashMap mTransactionCategoryMapListOffline;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Activity mParentActivity;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean mShouldPostButtonClick;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public boolean isFromCST;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public LinearLayout mLoaderLl;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean mReloadBalance;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String mPostUrl;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public CJRSubWallet mSubWalletData;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final boolean isLimitReached;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ProgressDialog mProgressDialog;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public DuA2vx mSubwalletFragmentPresenter;

    /* JADX INFO: renamed from: com.paytmbank.walletnew.Nk7OP$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Nk7OP eszJ2B0a() {
            return Nk7OP.qLTwSRg;
        }

        public Companion() {
        }
    }

    public static final void lF33E(String str) {
        PassbookHelper.getImplListener().getAddMoneyMethod(str);
    }

    public static final void mEx3H(Nk7OP nk7OP, String str, JSONObject jSONObject, String str2, DialogInterface dialogInterface, int i10) {
        DuA2vx duA2vx = nk7OP.mSubwalletFragmentPresenter;
        if (duA2vx != null) {
            duA2vx.ivfTYNl(str, jSONObject, str2);
        }
    }

    @Override // com.paytmbank.walletnew.XaeRKn
    public void B() {
        LinearLayout linearLayout = this.mLoaderLl;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        IXjeG.eszJ2B0a.ivfTYNl(this.mWalletLoaderView);
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void b(String amount) {
        try {
            HashMap map = new HashMap();
            map.put("vertical_name", "WALLET");
            Activity activity = this.mParentActivity;
            LzJQZf.aXYSYCVY("wallet_passbook_add_more_clicked", map, activity != null ? activity.getApplicationContext() : null);
        } catch (Exception unused) {
        }
        new PIpdEzP(this.mParentActivity, amount, new Y1YjOjK6() { // from class: com.paytmbank.walletnew.PYiNAdIe
            @Override // com.paytmbank.walletnew.Y1YjOjK6
            public final void a(String str) {
                Nk7OP.lF33E(str);
            }
        }).show();
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public ArrayList bJd1xA(String tab) {
        DuA2vx duA2vx;
        LinkedHashMap linkedHashMap = this.mMapListTransactionCategory;
        if (linkedHashMap != null) {
            return (ArrayList) linkedHashMap.get(tab);
        }
        if (p497q7.Lx1jI.eGN7m5(this.mParentActivity) || this.mParentActivity == null) {
            return null;
        }
        if (this.mTransactionCategoryMapListOffline == null && (duA2vx = this.mSubwalletFragmentPresenter) != null) {
            try {
                this.mTransactionCategoryMapListOffline = duA2vx.osx7Pl0E();
            } catch (Exception unused) {
            }
        }
        LinkedHashMap linkedHashMap2 = this.mTransactionCategoryMapListOffline;
        if (linkedHashMap2 == null) {
            return null;
        }
        Intrinsics.checkNotNull(linkedHashMap2);
        return (ArrayList) linkedHashMap2.get(tab);
    }

    @Override // com.paytmbank.walletnew.XaeRKn
    public void cS1hSU(Throwable error1) {
        Activity activity = this.mParentActivity;
        Intrinsics.checkNotNull(activity);
        if (activity.isFinishing()) {
            return;
        }
        LiQxZ8.eszJ2B0a.eLbhX59K(this.mParentActivity, error1, PassbookSubwalletActivity.class.getName());
    }

    public final String[] catQJwg() {
        if (this.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
            String[] stringArray = getResources().getStringArray(OSWQdga.wallet_passbook_tabs_gift_voucher);
            Intrinsics.checkNotNull(stringArray);
            return stringArray;
        }
        String[] stringArray2 = getResources().getStringArray(OSWQdga.wallet_passbook_tabs);
        Intrinsics.checkNotNull(stringArray2);
        return stringArray2;
    }

    @Override // com.paytmbank.walletnew.XaeRKn
    public void d() {
        try {
            if (this.mProgressDialogModalButton == null) {
                this.mProgressDialogModalButton = XrElQq.rtsRj.yTRok27e(this.mParentActivity);
            }
            Dialog dialog = this.mProgressDialogModalButton;
            if (dialog != null) {
                Intrinsics.checkNotNull(dialog);
                if (dialog.isShowing()) {
                    return;
                }
                Dialog dialog2 = this.mProgressDialogModalButton;
                Intrinsics.checkNotNull(dialog2);
                dialog2.show();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void f6F84m(String url, JSONObject jsonObject, PBCJRTransaction PBCJRTransaction) {
        this.mPostUrl = url;
        this.mPostJson = jsonObject;
        this.mShouldPostButtonClick = true;
        DuA2vx duA2vx = this.mSubwalletFragmentPresenter;
        if (duA2vx != null) {
            duA2vx.oZ7qYn();
        }
    }

    public final void fNlKEW8() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("walletTransactiontype") : null;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Bundle bundle = new Bundle();
        bundle.putSerializable(getString(KOcix7AQ.wallet_passbook_subwallet), this.mSubWalletData);
        bundle.putInt(getString(KOcix7AQ.wallet_passbook_subwallet_type), this.mSubWalletType);
        bundle.putString(getString(KOcix7AQ.wallet_passbook_selected_filter), string);
        Kzoay5 kzoay5 = new Kzoay5();
        kzoay5.setArguments(bundle);
        childFragmentManager.rtsRj().oyaOvpOs(IN53Wicu.subwallet_summury_container, kzoay5).qLLw0g();
    }

    @Override // com.paytmbank.walletnew.XaeRKn
    public void gzG2nSGx(PBPGTokenList cjrpgTokenList) {
        Intrinsics.checkNotNull(cjrpgTokenList);
        k1LND7E1(cjrpgTokenList, this.mPostUrl, this.mPostJson);
        B();
        u();
        m();
    }

    public final void k1LND7E1(PBPGTokenList tokenList, String postUrl, JSONObject postJson) {
        String pgToken = PassbookHelper.getImplListener().getPgToken(tokenList);
        p497q7.Lx1jI.cSLNcU("PVN", "walletSSOToken :: " + pgToken);
        if (TextUtils.isEmpty(pgToken)) {
            o();
            return;
        }
        if (this.mShouldPostButtonClick) {
            this.mShouldPostButtonClick = false;
            DuA2vx duA2vx = this.mSubwalletFragmentPresenter;
            if (duA2vx != null) {
                duA2vx.ivfTYNl(postUrl, postJson, pgToken);
            }
        }
    }

    @Override // com.paytmbank.walletnew.XaeRKn
    public void m() {
        ProgressDialog progressDialog;
        if (this.mParentActivity == null || (progressDialog = this.mProgressDialog) == null) {
            return;
        }
        Intrinsics.checkNotNull(progressDialog);
        if (progressDialog.isShowing()) {
            Activity activity = this.mParentActivity;
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            ProgressDialog progressDialog2 = this.mProgressDialog;
            Intrinsics.checkNotNull(progressDialog2);
            progressDialog2.dismiss();
            this.mProgressDialog = null;
        }
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public boolean mWpOmnr5() {
        return false;
    }

    @Override // com.paytmbank.walletnew.XaeRKn
    public void o() {
        LiQxZ8.eszJ2B0a.aXYSYCVY(requireActivity(), requireActivity().getClass().getName(), null, new PBNetworkCustomError(), false, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        n();
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyInvalidAmountEntered(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.mParentActivity == null || TextUtils.isEmpty(error)) {
            return;
        }
        Activity activity = this.mParentActivity;
        Intrinsics.checkNotNull(activity);
        if (activity.isFinishing()) {
            return;
        }
        p497q7.Lx1jI.vX83xAS8(this.mParentActivity, getString(KOcix7AQ.wallet_passbook_error), error);
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyVerifyResponse(String appliedPromoCode) {
        Intrinsics.checkNotNullParameter(appliedPromoCode, "appliedPromoCode");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mParentActivity = getActivity();
        qLTwSRg = this;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(UpCEL.wallet_pass_fragment_passbook_sub_wallet, (ViewGroup) null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        qLTwSRg = null;
        System.gc();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        PassbookHelper.getImplListener().initializeAddMoneyHelper();
        PassbookHelper.getImplListener().getOnAttachToFragment(this.mParentActivity, this);
        DuA2vx duA2vx = this.mSubwalletFragmentPresenter;
        if (duA2vx != null) {
            duA2vx.rjljd6i();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        PassbookHelper.getImplListener().getOnDetachFromFragment();
        super.onStop();
        DuA2vx duA2vx = this.mSubwalletFragmentPresenter;
        if (duA2vx != null) {
            duA2vx.zPJpxWz();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        this.mSubWalletType = arguments != null ? arguments.getInt("sub_wallet_type") : 0;
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable("subwallet-list") : null;
        this.mSubWalletData = serializable instanceof CJRSubWallet ? (CJRSubWallet) serializable : null;
        Bundle arguments3 = getArguments();
        this.showMiniMizeTransaction = arguments3 != null ? arguments3.getBoolean("intent_extra_cst_minimize_transaction") : false;
        Bundle arguments4 = getArguments();
        this.isFromCST = arguments4 != null ? arguments4.getBoolean("is_from_cst") : false;
        Activity activity = this.mParentActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            this.mSubwalletFragmentPresenter = new DuA2vx(this, activity, this.mSubWalletType, this.mSubWalletData);
        }
        a(view);
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public String osx7Pl0E(String fromFormat, String toFormat, String time) {
        try {
            return new SimpleDateFormat(toFormat).format(new SimpleDateFormat(fromFormat, Locale.ENGLISH).parse(time));
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.paytmbank.walletnew.XaeRKn
    public void pl7gz(final String url, final JSONObject jsonObject, final String walletSsoToken) {
        if (isAdded() && getActivity() != null && (getActivity() instanceof BaseActivity)) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.base.BaseActivity");
            ((BaseActivity) activity).showNetworkDialog(new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.PlBe03vw
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    Nk7OP.mEx3H(this.njNibPNp, url, jsonObject, walletSsoToken, dialogInterface, i10);
                }
            });
        }
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public boolean qLLw0g() {
        return false;
    }

    @Override // com.paytmbank.walletnew.XaeRKn
    public void s() {
        LinearLayout linearLayout = this.mLoaderLl;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        IXjeG.eszJ2B0a.eLbhX59K(this.mWalletLoaderView);
    }

    @Override // com.paytmbank.walletnew.XaeRKn
    public void u() {
        try {
            Dialog dialog = this.mProgressDialogModalButton;
            if (dialog != null) {
                Intrinsics.checkNotNull(dialog);
                if (dialog.isShowing()) {
                    Dialog dialog2 = this.mProgressDialogModalButton;
                    Intrinsics.checkNotNull(dialog2);
                    dialog2.dismiss();
                }
            }
        } catch (Exception unused) {
            String str = p497q7.Lx1jI.eszJ2B0a;
        }
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void vjNfR5j() {
        DuA2vx duA2vx;
        if (this.showMiniMizeTransaction || this.isLimitReached || (duA2vx = this.mSubwalletFragmentPresenter) == null) {
            return;
        }
        int iDUI84 = duA2vx.dUI84();
        DuA2vx duA2vx2 = this.mSubwalletFragmentPresenter;
        Integer numValueOf = duA2vx2 != null ? Integer.valueOf(duA2vx2.eszJ2B0a()) : null;
        Intrinsics.checkNotNull(numValueOf);
        duA2vx.eLbhX59K(iDUI84 + numValueOf.intValue());
    }

    @Override // com.paytmbank.walletnew.XaeRKn
    public void vskcqLTQ(PBNetworkDataModel dataModel) {
        Intrinsics.checkNotNull(dataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBLedgerResponse");
        ANa7XE aNa7XE = (ANa7XE) dataModel;
        if (this.mReloadBalance) {
            this.mReloadBalance = false;
        }
        p497q7.Lx1jI.vX83xAS8(this.mParentActivity, null, aNa7XE.a());
    }

    private final void a(View view) {
        this.mLoaderLl = (LinearLayout) view.findViewById(IN53Wicu.loader_ll);
        this.mWalletLoaderView = (LottieAnimationView) view.findViewById(IN53Wicu.wallet_loader);
        catQJwg();
        fNlKEW8();
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void f4bPf() {
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void n() {
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyRequestComplete() {
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyRequestStart() {
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void a(boolean mIsLoadingMoreTxns) {
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void c(String date) {
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void kD6QDVn(Kuh1mAB7 notifierList) {
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void smw6jwGK(Kuh1mAB7 notifierList) {
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void uYRSwDm(int visibility) {
    }

    public final void wPmIc(String str) {
    }
}
