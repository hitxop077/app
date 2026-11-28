package com.paytmbank.walletnew.walletaddmoney.addmoneysource.wallet.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.CkUmZ9;
import com.paytmbank.walletnew.G3aFYR0;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.KvB4f;
import com.paytmbank.walletnew.Ln4GY;
import com.paytmbank.walletnew.Lz95qjo;
import com.paytmbank.walletnew.M5kWDf;
import com.paytmbank.walletnew.Ojk7cd;
import com.paytmbank.walletnew.PxxW8Q1;
import com.paytmbank.walletnew.TYys0Y;
import com.paytmbank.walletnew.UEMbFFg;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VvCWING;
import com.paytmbank.walletnew.W8ZYB;
import com.paytmbank.walletnew.Wk92Wgca;
import com.paytmbank.walletnew.XOzzWYO;
import com.paytmbank.walletnew.XVd5q;
import com.paytmbank.walletnew.YPuLKyXn;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.walletaddmoney.addmoneysource.wallet.view.SourceWalletFragment;
import com.paytmbank.walletnew.walletaddmoney.listeners.IJRSendMoneyHelperListenerAddMoney;
import com.paytmbank.walletnew.walletaddmoney.status.view.AddMoneyStatusActivity;
import easypay.manager.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.FeeDetailsBreakupList;
import net.one97.paytm.common.entity.wallet.P2BCommissionMetaObject;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\t2\u000e\u0010\u0012\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0019\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJg\u0010&\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u00172\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\t2\u000e\u0010\u0012\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u0011H\u0002¢\u0006\u0004\b(\u0010\u0014J\u0017\u0010+\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J-\u00105\u001a\u0004\u0018\u00010\u00072\u0006\u00102\u001a\u0002012\b\u00104\u001a\u0004\u0018\u0001032\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u0010\u0006J\u001f\u0010;\u001a\u00020\t2\u000e\u0010:\u001a\n\u0018\u000108j\u0004\u0018\u0001`9H\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010>\u001a\u00020\t2\b\u0010=\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010\u0006J\u001f\u0010B\u001a\u00020\t2\u000e\u0010A\u001a\n\u0018\u000108j\u0004\u0018\u0001`9H\u0016¢\u0006\u0004\bB\u0010<J)\u0010I\u001a\u00020\t2\u0006\u0010D\u001a\u00020C2\u0012\u0010H\u001a\u000e\u0012\b\u0012\u00060Fj\u0002`G\u0018\u00010E¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\tH\u0016¢\u0006\u0004\bK\u0010\u0006J\u0017\u0010M\u001a\u00020\t2\u0006\u0010L\u001a\u00020#H\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020CH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\tH\u0016¢\u0006\u0004\bQ\u0010\u0006J\u000f\u0010R\u001a\u00020\tH\u0016¢\u0006\u0004\bR\u0010\u0006J\u001f\u0010V\u001a\u00020\t2\u000e\u0010U\u001a\n\u0018\u00010Sj\u0004\u0018\u0001`TH\u0016¢\u0006\u0004\bV\u0010WJ\u001f\u0010[\u001a\u00020\t2\u000e\u0010Z\u001a\n\u0018\u00010Xj\u0004\u0018\u0001`YH\u0016¢\u0006\u0004\b[\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010i\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010_R\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010p\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010s\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010v\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010x\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010uR\u0018\u0010z\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010uR\u0018\u0010|\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010uR\u0018\u0010~\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010uR\u0017\u0010\u0080\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010rR\u0018\u0010\u0082\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010rR\u0018\u0010\u0084\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010rR\u0018\u0010\u0086\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010rR\u0018\u0010\u0088\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010rR\u0018\u0010\u008a\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010rR\u0019\u0010\u008d\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0019\u0010\u008f\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008c\u0001R\u001a\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001a\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010bR\u001a\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010bR\u001a\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010bR\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001a\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010bR\u001a\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010bR\u001a\u0010¡\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010bR\u001a\u0010£\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¢\u0001\u0010bR\u001a\u0010¥\u0001\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¤\u0001\u0010_R\u001a\u0010§\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¦\u0001\u0010bR\u001a\u0010©\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¨\u0001\u0010bR\u001b\u0010¬\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u0017\u0010%\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u00ad\u0001\u0010rR!\u0010°\u0001\u001a\n\u0018\u000108j\u0004\u0018\u0001`98\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001c\u0010´\u0001\u001a\u0005\u0018\u00010±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0017\u0010·\u0001\u001a\u00020#8BX\u0082\u0004¢\u0006\b\u001a\u0006\bµ\u0001\u0010¶\u0001¨\u0006¸\u0001"}, d2 = {"Lcom/paytmbank/walletnew/walletaddmoney/addmoneysource/wallet/view/SourceWalletFragment;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Lcom/paytmbank/walletnew/VvCWING;", "Lcom/paytmbank/walletnew/walletaddmoney/listeners/IJRSendMoneyHelperListenerAddMoney;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "", "slotCount", "nZA6mbkU", "(I)V", "Lnet/one97/paytm/common/entity/wallet/P2BCommissionMetaObject;", "Lcom/paytmbank/walletnew/walletlibalias/WalletP2BCommissionMetaObject;", "p2BCommissionMetaObject", "kizXFy", "(Lnet/one97/paytm/common/entity/wallet/P2BCommissionMetaObject;)V", "Landroid/widget/TextView;", "textView", "", "value", "k1LND7E1", "(Landroid/widget/TextView;Ljava/lang/String;)V", "nickName", "senderName", Constants.EVENTS_BANK_NAME, "ifscCode", "bankAccountNo", "contactNo", "amount", "comment", "", "isWalletSelected", "mNetCommisionValue", "zQo6G", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "yhZm6", "Lcom/paytmbank/walletnew/XVd5q;", "addMoneyInterface", "dxmdhl6", "(Lcom/paytmbank/walletnew/XVd5q;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "g", "Lcom/paytmbank/walletnew/PxxW8Q1;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRP2BStatus;", AddMoneyGTMConstants.KEY_P2B_STATUS, "oyaOvpOs", "(Lcom/paytmbank/walletnew/PxxW8Q1;)V", "errorMessage", "showErrorDialog", "(Ljava/lang/String;)V", "i", "cjrp2BStatus", "eKMa02P", "", "interestRate", "", "Lnet/one97/paytm/common/entity/wallet/FeeDetailsBreakupList;", "Lcom/paytmbank/walletnew/walletlibalias/WalletFeeDetailsBreakupList;", "feeDetailsBreakupLists", "fNlKEW8", "(DLjava/util/List;)V", "onDestroyView", "doShow", "showLoader", "(Z)V", "getAmount", "()D", "onSendMoneyRequestStart", "onSendMoneyRequestComplete", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRDataModel;", "obj", "onMoneySent", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "onSessionTimeoutError", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "Landroid/widget/LinearLayout;", "njNibPNp", "Landroid/widget/LinearLayout;", "mBtnPay", "vo5p9AUA", "Landroid/widget/TextView;", "mTvCommission", "Lcom/airbnb/lottie/LottieAnimationView;", "gmzPK", "Lcom/airbnb/lottie/LottieAnimationView;", "mLavProgress", "zYD7SXW6", "mLlPay", "Lcom/paytmbank/walletnew/KvB4f;", "xINpNt2d", "Lcom/paytmbank/walletnew/KvB4f;", "mPresenter", "fdmP9GD", "I", "mDestinationType", "vskcqLTQ", SFMiYa.DEBIT_BANK, "mAmount", "pz7TsV", "Ljava/lang/String;", "mPpbAccountNumber", "dNE3s", "mPpbAccountName", "i2VlO", "mPpbAccountIfsc", "zigsCJW", "mPpbBalance", "ca3iT", "mComment", "bBHqyf", "mMinP2BAmount", "xnFvJEz", "mMaxP2BAmount", "cOkM2", "mFixedCommission", "sRtu3PUY", "mFloatCommissionRate", "ytgMq", "mNetPayableAmount", "lw3QOa", "mWalletBalance", "qLTwSRg", "Z", "mOpenConfirmationDirectly", "kEFka3", "mSetResultAndDestroy", "nhkrxQ", "Lcom/paytmbank/walletnew/XVd5q;", "gzG2nSGx", "mKnowMoreTv", "aunfN", "mTermsText", "lxTJQA", "mSlotText", "Landroid/widget/RelativeLayout;", "c7YX1WU9", "Landroid/widget/RelativeLayout;", "mUserQueryLayout", "unpHX", "mTvFeeSummary", "jac3rpKK", "mTvFeeLabelSummary", "egwiL", "mTvAccountNumber", "hPPIn", "mTvAccountHolderName", "tEbMphw", "mSlabLayout", "vzUOf", "mTvAmountToBeSentSummary", "tsE7SX", "mTvNetPayableSummary", "rNBr2J6", "Landroid/view/View;", "mCvSummary", "gWHlGdCk", "mmRtg", "Lcom/paytmbank/walletnew/PxxW8Q1;", "mP2BStatus", "Landroid/content/BroadcastReceiver;", "iAc5tE", "Landroid/content/BroadcastReceiver;", "mReceiver", "catQJwg", "()Z", "isValidAmount", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SourceWalletFragment extends W8ZYB implements VvCWING, IJRSendMoneyHelperListenerAddMoney {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public TextView mTermsText;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public double mMinP2BAmount;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public RelativeLayout mUserQueryLayout;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public double mFixedCommission;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String mComment;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String mPpbAccountName;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public TextView mTvAccountNumber;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int mDestinationType;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public double mNetCommisionValue;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LottieAnimationView mLavProgress;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public TextView mKnowMoreTv;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public TextView mTvAccountHolderName;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String mPpbAccountIfsc;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.paytmbank.walletnew.walletaddmoney.addmoneysource.wallet.view.SourceWalletFragment$mReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.areEqual(intent.getAction(), AddMoneyConstants.ACTION_ADDMOENY_TO_PPB_AMOUNT_CHANGED)) {
                this.eszJ2B0a.mP2BStatus = null;
            }
        }
    };

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public TextView mTvFeeLabelSummary;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public boolean mSetResultAndDestroy;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public double mWalletBalance;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public TextView mSlotText;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public PxxW8Q1 mP2BStatus;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public XVd5q addMoneyInterface;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public LinearLayout mBtnPay;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String mPpbAccountNumber;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean mOpenConfirmationDirectly;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public View mCvSummary;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public double mFloatCommissionRate;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public LinearLayout mSlabLayout;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public TextView mTvNetPayableSummary;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public TextView mTvFeeSummary;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView mTvCommission;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public double mAmount;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public TextView mTvAmountToBeSentSummary;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public KvB4f mPresenter;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public double mMaxP2BAmount;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public double mNetPayableAmount;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public LinearLayout mLlPay;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String mPpbBalance;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends BottomSheetBehavior.W7Cnq5 {
        public final /* synthetic */ BottomSheetDialog eszJ2B0a;

        public AAnYcst(BottomSheetDialog bottomSheetDialog) {
            this.eszJ2B0a = bottomSheetDialog;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            this.eszJ2B0a.cancel();
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements DialogInterface.OnDismissListener {
        public final /* synthetic */ BottomSheetBehavior njNibPNp;

        public MY3jR(BottomSheetBehavior bottomSheetBehavior) {
            this.njNibPNp = bottomSheetBehavior;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.njNibPNp.setState(4);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ClickableSpan {
        public RFQ3AA8() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            FragmentActivity activity;
            Intrinsics.checkNotNullParameter(widget, "widget");
            if (SourceWalletFragment.this.getActivity() == null || (activity = SourceWalletFragment.this.getActivity()) == null) {
                return;
            }
            activity.finish();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(SourceWalletFragment.this.getResources().getColor(GOEop.blue));
            ds2.setUnderlineText(false);
        }
    }

    private final void a(View view) {
        this.mTvCommission = (TextView) view.findViewById(IN53Wicu.tv_commission_header);
        this.mLavProgress = (LottieAnimationView) view.findViewById(IN53Wicu.lav_progress);
        this.mLlPay = (LinearLayout) view.findViewById(IN53Wicu.ll_pay);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(IN53Wicu.btn_pay);
        this.mBtnPay = linearLayout;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: p9.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SourceWalletFragment.oXxpXY(this.njNibPNp, view2);
                }
            });
        }
    }

    private final void k1LND7E1(TextView textView, String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (textView != null) {
            textView.setText(value);
        }
    }

    public static final void lF33E(BottomSheetDialog bottomSheetDialog, View view) {
        bottomSheetDialog.cancel();
    }

    public static final void mEx3H(BottomSheetBehavior bottomSheetBehavior, DialogInterface dialogInterface) {
        bottomSheetBehavior.setState(4);
    }

    private final void nZA6mbkU(int slotCount) {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        if (!companion.getAddMoneyListener().getBooleanfromGTM(AddMoneyGTMConstants.ENABLE_KNOW_MORE_P2B, false) || slotCount <= 1) {
            return;
        }
        TextView textView = this.mTermsText;
        if (textView != null) {
            textView.setVisibility(0);
        }
        final String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KNOW_MORE_P2B_LINK);
        TextView textView2 = this.mSlotText;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.slab_text, Integer.valueOf(slotCount)));
        }
        RelativeLayout relativeLayout = this.mUserQueryLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        TextView textView3 = this.mKnowMoreTv;
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: p9.N1vNRFSd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SourceWalletFragment.zECWbFJ(this.njNibPNp, stringfromGTM, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ncaY0ovd(BottomSheetDialog bottomSheetDialog, View view) {
        bottomSheetDialog.cancel();
    }

    public static final void oXxpXY(SourceWalletFragment sourceWalletFragment, View view) {
        XVd5q xVd5q = sourceWalletFragment.addMoneyInterface;
        if (xVd5q == null) {
            return;
        }
        Intrinsics.checkNotNull(xVd5q);
        if (xVd5q.validateOnProceed()) {
            if (sourceWalletFragment.mP2BStatus == null) {
                KvB4f kvB4f = sourceWalletFragment.mPresenter;
                Intrinsics.checkNotNull(kvB4f);
                String str = sourceWalletFragment.mPpbAccountIfsc;
                String str2 = sourceWalletFragment.mPpbAccountNumber;
                double amount = sourceWalletFragment.getAmount();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(amount);
                kvB4f.osx7Pl0E(str, str2, sb2.toString());
                return;
            }
            CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
            String string = Double.toString(sourceWalletFragment.mNetPayableAmount);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (cJRWalletUtility.isValidP2BAmount(string, sourceWalletFragment.mMinP2BAmount, sourceWalletFragment.mMaxP2BAmount)) {
                sourceWalletFragment.eKMa02P(sourceWalletFragment.mP2BStatus);
                return;
            }
            Toast.makeText(sourceWalletFragment.getActivity(), "Net Payable amount should be between " + sourceWalletFragment.mMinP2BAmount + " - " + sourceWalletFragment.mMaxP2BAmount, 0).show();
        }
    }

    public static final void tGEOvI2(SourceWalletFragment sourceWalletFragment, FeeDetailsBreakupList feeDetailsBreakupList, List list, View view) {
        Double slabFeePercentage = feeDetailsBreakupList.getSlabFeePercentage();
        Intrinsics.checkNotNullExpressionValue(slabFeePercentage, "getSlabFeePercentage(...)");
        sourceWalletFragment.fNlKEW8(slabFeePercentage.doubleValue(), list);
    }

    public static final void wPmIc(BottomSheetDialog bottomSheetDialog, String str, SourceWalletFragment sourceWalletFragment, String str2, View view) {
        bottomSheetDialog.cancel();
        Intrinsics.checkNotNull(str);
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(str, "\\n", "", false, 4, (Object) null), "\\r", "", false, 4, (Object) null);
        String string = Double.toString(sourceWalletFragment.mNetPayableAmount);
        if (Double.compare(sourceWalletFragment.mNetPayableAmount, sourceWalletFragment.getAmount()) < 0) {
            string = Double.toString(sourceWalletFragment.mAmount);
        }
        String str3 = string;
        if (sourceWalletFragment.isAdded()) {
            String str4 = sourceWalletFragment.mPpbAccountIfsc;
            String strJQ1un5PA = Lx1jI.jQ1un5PA(sourceWalletFragment.getActivity());
            Intrinsics.checkNotNullExpressionValue(strJQ1un5PA, "getMobile(...)");
            Intrinsics.checkNotNull(str3);
            String str5 = sourceWalletFragment.mComment;
            double d10 = sourceWalletFragment.mNetCommisionValue;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(d10);
            sourceWalletFragment.zQo6G(str2, str2, "Paytm Payments Bank", str4, strReplace$default, strJQ1un5PA, str3, str5, true, sb2.toString());
        }
    }

    public static final void zECWbFJ(SourceWalletFragment sourceWalletFragment, String str, View view) {
        sourceWalletFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    public final boolean catQJwg() {
        try {
            double amount = getAmount();
            return Double.compare(amount, 0.0d) > 0 && Double.compare(amount, this.mMaxP2BAmount) <= 0 && Double.compare(amount, this.mMinP2BAmount) >= 0 && Double.compare(amount, this.mMaxP2BAmount) <= 0;
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public final void dxmdhl6(XVd5q addMoneyInterface) {
        this.addMoneyInterface = addMoneyInterface;
    }

    public void eKMa02P(PxxW8Q1 cjrp2BStatus) {
        TYys0Y tYys0YC;
        CkUmZ9 ckUmZ9A;
        CkUmZ9 ckUmZ9A2;
        final String str = this.mPpbAccountName;
        final String str2 = this.mPpbAccountNumber;
        if (!isAdded() || getActivity() == null) {
            return;
        }
        P2BCommissionMetaObject p2BCommissionMetaObjectB = null;
        View viewInflate = getLayoutInflater().inflate(UpCEL.uam_layout_p2b_confirmation_v2, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(activity);
        bottomSheetDialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: p9.AAnYcst
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SourceWalletFragment.mEx3H(bottomSheetBehaviorFrom, dialogInterface);
            }
        });
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setPeekHeight(Lx1jI.leZeY(getActivity()) - Lx1jI.mTWLV(100.0f, getActivity()));
        bottomSheetDialog.show();
        this.mKnowMoreTv = (TextView) viewInflate.findViewById(IN53Wicu.know_more);
        this.mTermsText = (TextView) viewInflate.findViewById(IN53Wicu.terms_text);
        this.mSlotText = (TextView) viewInflate.findViewById(IN53Wicu.user_slab_text);
        this.mUserQueryLayout = (RelativeLayout) viewInflate.findViewById(IN53Wicu.user_slab_query_layout);
        this.mTvFeeSummary = (TextView) viewInflate.findViewById(IN53Wicu.tv_fee);
        this.mTvFeeLabelSummary = (TextView) viewInflate.findViewById(IN53Wicu.tv_fee_label);
        this.mTvAccountNumber = (TextView) viewInflate.findViewById(IN53Wicu.tv_account_number);
        this.mTvAccountHolderName = (TextView) viewInflate.findViewById(IN53Wicu.tv_account_holder_name);
        this.mTvAmountToBeSentSummary = (TextView) viewInflate.findViewById(IN53Wicu.tv_amount_to_sent);
        this.mTvNetPayableSummary = (TextView) viewInflate.findViewById(IN53Wicu.tv_net_payable);
        this.mSlabLayout = (LinearLayout) viewInflate.findViewById(IN53Wicu.slab_layout);
        this.mCvSummary = viewInflate.findViewById(IN53Wicu.include_summary);
        if (this.mP2BStatus != null) {
            if (cjrp2BStatus == null || (ckUmZ9A2 = cjrp2BStatus.a()) == null || (tYys0YC = ckUmZ9A2.c()) == null) {
                tYys0YC = null;
            }
            if (cjrp2BStatus != null && (ckUmZ9A = cjrp2BStatus.a()) != null) {
                p2BCommissionMetaObjectB = ckUmZ9A.b();
            }
            if (p2BCommissionMetaObjectB != null) {
                this.mNetCommisionValue = p2BCommissionMetaObjectB.getCommissionAmount().doubleValue();
                this.mNetPayableAmount = p2BCommissionMetaObjectB.getTotalPayableAmount().doubleValue();
                if (tYys0YC != null) {
                    this.mFloatCommissionRate = Double.valueOf(tYys0YC.b()).doubleValue();
                }
            }
        }
        k1LND7E1(this.mTvAccountNumber, c.eszJ2B0a.oZ7qYn("Paytm Payments Bank", str2 == null ? "" : str2, 4, 2));
        k1LND7E1(this.mTvAccountHolderName, str);
        yhZm6(p2BCommissionMetaObjectB);
        viewInflate.findViewById(IN53Wicu.btn_proceed).setOnClickListener(new View.OnClickListener() { // from class: p9.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SourceWalletFragment.wPmIc(bottomSheetDialog, str2, this, str, view);
            }
        });
    }

    public final void fNlKEW8(double interestRate, List feeDetailsBreakupLists) {
        View viewInflate = getLayoutInflater().inflate(UpCEL.p2b_informatory_popup, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        if (getContext() == null || getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        if (activity.isFinishing()) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, G3aFYR0.p2bAppBottomSheetDialogTheme);
        bottomSheetDialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetDialog.setOnDismissListener(new MY3jR(bottomSheetBehaviorFrom));
        bottomSheetBehaviorFrom.setBottomSheetCallback(new AAnYcst(bottomSheetDialog));
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setPeekHeight(Lx1jI.leZeY(getActivity()));
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        bottomSheetDialog.show();
        viewInflate.findViewById(IN53Wicu.iv_cross).setOnClickListener(new View.OnClickListener() { // from class: p9.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SourceWalletFragment.lF33E(bottomSheetDialog, view);
            }
        });
        viewInflate.findViewById(IN53Wicu.tv_i_understand).setOnClickListener(new View.OnClickListener() { // from class: p9.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SourceWalletFragment.ncaY0ovd(bottomSheetDialog, view);
            }
        });
        View viewFindViewById = viewInflate.findViewById(IN53Wicu.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.tv_info_via_money_transfer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(IN53Wicu.tv_pop_up_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(IN53Wicu.tv_rbi_guideline);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(IN53Wicu.iv_transfer_flow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById5;
        if (feeDetailsBreakupLists == null || feeDetailsBreakupLists.size() <= 1) {
            int i10 = KOcix7AQ.p2b_interest_charge;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(interestRate);
            textView.setText(getString(i10, sb2.toString()));
            int i11 = KOcix7AQ.p2b_rbi_guideline;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(interestRate);
            textView4.setText(getString(i11, sb3.toString()));
        } else {
            textView.setText(getString(KOcix7AQ.p2b_slab_heading));
            textView4.setText(c.eszJ2B0a.eLbhX59K(getActivity(), feeDetailsBreakupLists));
        }
        textView3.setVisibility(8);
        textView4.setVisibility(0);
        textView2.setVisibility(0);
        imageView.setVisibility(0);
        try {
            int i12 = KOcix7AQ.p2b_recommend_via_money_transfer;
            String string = getString(i12);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            SpannableString spannableString = new SpannableString(string);
            String string2 = getString(KOcix7AQ.p2b_money_transfer);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
            if (iIndexOf$default > 0) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8();
                String string3 = getString(i12);
                spannableString.setSpan(rfq3aa8, iIndexOf$default, string3 != null ? string3.length() : 0, 33);
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
            }
            textView2.setText(spannableString);
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.VvCWING
    public void g() {
        if (catQJwg()) {
            KvB4f kvB4f = this.mPresenter;
            Intrinsics.checkNotNull(kvB4f);
            String str = this.mPpbAccountIfsc;
            String str2 = this.mPpbAccountNumber;
            double d10 = this.mAmount;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(d10);
            kvB4f.osx7Pl0E(str, str2, sb2.toString());
        }
    }

    public double getAmount() {
        XVd5q xVd5q = this.addMoneyInterface;
        if (xVd5q == null) {
            return 0.0d;
        }
        Intrinsics.checkNotNull(xVd5q);
        double dDoubleValue = xVd5q.getAmount().doubleValue();
        this.mAmount = dDoubleValue;
        return dDoubleValue;
    }

    @Override // com.paytmbank.walletnew.VvCWING
    public void i() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            Lx1jI.gQqCm(getContext(), getString(KOcix7AQ.some_went_wrong), false, false);
        }
    }

    public final void kizXFy(P2BCommissionMetaObject p2BCommissionMetaObject) {
        if (p2BCommissionMetaObject == null) {
            return;
        }
        final List<FeeDetailsBreakupList> feeDetailsBreakupList = p2BCommissionMetaObject.getFeeDetailsBreakupList();
        Intrinsics.checkNotNullExpressionValue(feeDetailsBreakupList, "getFeeDetailsBreakupList(...)");
        LinearLayout linearLayout = this.mSlabLayout;
        if (linearLayout != null) {
            int size = feeDetailsBreakupList.size();
            nZA6mbkU(feeDetailsBreakupList.size());
            int size2 = feeDetailsBreakupList.size();
            for (int i10 = 0; i10 < size2; i10++) {
                final FeeDetailsBreakupList feeDetailsBreakupList2 = feeDetailsBreakupList.get(i10);
                View viewInflate = View.inflate(getContext(), UpCEL.p2b_amount_row, null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                View viewFindViewById = viewInflate.findViewById(IN53Wicu.tv_fee_item_label_item);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                TextView textView = (TextView) viewFindViewById;
                View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.iv_info_icon_item);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                ImageView imageView = (ImageView) viewFindViewById2;
                View viewFindViewById3 = viewInflate.findViewById(IN53Wicu.tv_fee_item);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                TextView textView2 = (TextView) viewFindViewById3;
                if (i10 != 0 || Double.compare(feeDetailsBreakupList2.getSlabFeePercentage().doubleValue(), 0.0d) == 0) {
                    imageView.setVisibility(8);
                }
                imageView.setOnClickListener(new View.OnClickListener() { // from class: p9.LNd998w
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SourceWalletFragment.tGEOvI2(this.njNibPNp, feeDetailsBreakupList2, feeDetailsBreakupList, view);
                    }
                });
                if (size > 1) {
                    textView.setText(getString(KOcix7AQ.p2b_fee_with_interest_slab, feeDetailsBreakupList2.getSlabTxnAmount().toString(), feeDetailsBreakupList2.getSlabFeePercentage().toString()));
                } else {
                    textView.setText(getString(KOcix7AQ.p2b_fee_with_interest_new, feeDetailsBreakupList2.getSlabFeePercentage().toString()));
                }
                int i11 = KOcix7AQ.uam_rs_amount_without_space;
                Double slabFeeAmount = feeDetailsBreakupList2.getSlabFeeAmount();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(slabFeeAmount);
                textView2.setText(getString(i11, Lx1jI.asrpyB(sb2.toString())));
                linearLayout.addView(viewInflate);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mDestinationType = arguments.getInt("destinationAddMoney", UEMbFFg.NO_CARD.b());
            this.mAmount = arguments.getDouble("amount");
            this.mPpbAccountNumber = arguments.getString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_NUMBER);
            this.mPpbAccountName = arguments.getString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_NAME);
            this.mPpbAccountIfsc = arguments.getString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_IFSC);
            this.mPpbBalance = arguments.getString(AddMoneyConstants.EXTRA_PPB_ACCOUNT_BALANCE);
            this.mWalletBalance = arguments.getDouble("wallet_balance");
            this.mOpenConfirmationDirectly = arguments.getBoolean(AddMoneyConstants.EXTRA_OPEN_CONFIRMATION);
            this.mSetResultAndDestroy = arguments.getBoolean("destroy_self", false);
        }
        this.mMinP2BAmount = 100.0d;
        this.mMaxP2BAmount = 5000.0d;
        this.mComment = "NA";
        if (getContext() != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            Lz95qjo lz95qjoIvfTYNl = YPuLKyXn.ivfTYNl(context);
            Intrinsics.checkNotNullExpressionValue(lz95qjoIvfTYNl, "provideWalletRepository(...)");
            this.mPresenter = new Wk92Wgca(this, lz95qjoIvfTYNl, this.mDestinationType);
        }
        if (getContext() == null || this.mReceiver == null) {
            return;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(context2);
        BroadcastReceiver broadcastReceiver = this.mReceiver;
        Intrinsics.checkNotNull(broadcastReceiver);
        mY3jRAXYSYCVY.eLbhX59K(broadcastReceiver, new IntentFilter(AddMoneyConstants.ACTION_ADDMOENY_TO_PPB_AMOUNT_CHANGED));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.uam_fragment_source_wallet, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        a(viewInflate);
        KvB4f kvB4f = this.mPresenter;
        Intrinsics.checkNotNull(kvB4f);
        kvB4f.start();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        KvB4f kvB4f = this.mPresenter;
        Intrinsics.checkNotNull(kvB4f);
        kvB4f.destroy();
        if (this.mReceiver == null || getContext() == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(context);
        BroadcastReceiver broadcastReceiver = this.mReceiver;
        Intrinsics.checkNotNull(broadcastReceiver);
        mY3jRAXYSYCVY.osx7Pl0E(broadcastReceiver);
        this.mReceiver = null;
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRSendMoneyHelperListenerAddMoney
    public void onMoneySent(PBNetworkDataModel obj) {
        if (isAdded()) {
            if (this.mSetResultAndDestroy) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.setResult(-1);
                }
            } else if (obj instanceof Ln4GY) {
                Intent intent = new Intent(getActivity(), (Class<?>) AddMoneyStatusActivity.class);
                intent.putExtra(AddMoneyConstants.SOURCE_TYPE, Ojk7cd.WALLET.b());
                intent.putExtra("destinationAddMoney", this.mDestinationType);
                intent.putExtra(AddMoneyConstants.PPB_ACCOUNT_NO, this.mPpbAccountNumber);
                intent.putExtra(AddMoneyConstants.PPB_BALANCE, this.mPpbBalance);
                intent.putExtra("Amount", this.mAmount);
                intent.putExtra("sourceName", getString(KOcix7AQ.uam_wallet_open_layout_header_title));
                intent.putExtra(AddMoneyConstants.SOURCE_IMAGE, "");
                intent.putExtra(AddMoneyConstants.PPB_PAYMENT_RESPONSE_OBJECT, obj);
                startActivity(intent);
            } else if (obj instanceof M5kWDf) {
                Intent intent2 = new Intent(getActivity(), (Class<?>) AddMoneyStatusActivity.class);
                intent2.putExtra(AddMoneyConstants.SOURCE_TYPE, Ojk7cd.WALLET.b());
                intent2.putExtra("destinationAddMoney", this.mDestinationType);
                intent2.putExtra(AddMoneyConstants.PPB_ACCOUNT_NO, this.mPpbAccountNumber);
                intent2.putExtra(AddMoneyConstants.PPB_BALANCE, this.mPpbBalance);
                intent2.putExtra("Amount", this.mAmount);
                intent2.putExtra("sourceName", getString(KOcix7AQ.uam_wallet_open_layout_header_title));
                intent2.putExtra(AddMoneyConstants.SOURCE_IMAGE, "");
                intent2.putExtra(AddMoneyConstants.PPB_PAYMENT_RESPONSE_OBJECT, obj);
                startActivity(intent2);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void onSessionTimeoutError(PBNetworkCustomError error) {
        if (isAdded()) {
            IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            addMoneyListener.showSessionTimeoutAlert(activity, SourceWalletFragment.class.getCanonicalName(), null, error);
        }
    }

    @Override // com.paytmbank.walletnew.VvCWING
    public void oyaOvpOs(PxxW8Q1 p2bStatus) {
        this.mP2BStatus = p2bStatus;
        if (p2bStatus != null && p2bStatus.a() != null && p2bStatus.a().c() != null) {
            TYys0Y tYys0YC = p2bStatus.a().c();
            Intrinsics.checkNotNullExpressionValue(tYys0YC, "getStatusTxnWiseResponse(...)");
            try {
                if (!TextUtils.isEmpty(tYys0YC.d())) {
                    String strD = tYys0YC.d();
                    Intrinsics.checkNotNullExpressionValue(strD, "getMinTxnAmount(...)");
                    this.mMinP2BAmount = Double.parseDouble(strD);
                }
                if (!TextUtils.isEmpty(tYys0YC.c())) {
                    String strC = tYys0YC.c();
                    Intrinsics.checkNotNullExpressionValue(strC, "getMaxTxnAmount(...)");
                    this.mMaxP2BAmount = Double.parseDouble(strC);
                }
                if (!TextUtils.isEmpty(tYys0YC.a())) {
                    String strA = tYys0YC.a();
                    Intrinsics.checkNotNullExpressionValue(strA, "getFixedCommission(...)");
                    this.mFixedCommission = Double.parseDouble(strA);
                }
                if (!TextUtils.isEmpty(tYys0YC.b())) {
                    String strB = tYys0YC.b();
                    Intrinsics.checkNotNullExpressionValue(strB, "getFloatCommission(...)");
                    this.mFloatCommissionRate = Double.parseDouble(strB);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        if (!this.mOpenConfirmationDirectly || p2bStatus == null) {
            return;
        }
        eKMa02P(p2bStatus);
    }

    @Override // com.paytmbank.walletnew.VvCWING
    public void showErrorDialog(String errorMessage) {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            if (errorMessage != null) {
                Lx1jI.gQqCm(getContext(), errorMessage, false, false);
            } else {
                i();
            }
        }
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void showLoader(boolean doShow) {
        if (doShow) {
            LinearLayout linearLayout = this.mLlPay;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            c.eszJ2B0a.uYRSwDm(this.mLavProgress);
            return;
        }
        LinearLayout linearLayout2 = this.mLlPay;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        c.eszJ2B0a.bsO5Vo(this.mLavProgress);
    }

    public final void yhZm6(P2BCommissionMetaObject p2BCommissionMetaObject) {
        View view = this.mCvSummary;
        Intrinsics.checkNotNull(view);
        view.setVisibility(0);
        TextView textView = this.mTvAmountToBeSentSummary;
        if (textView != null) {
            int i10 = KOcix7AQ.uam_rs_amount_without_space;
            double amount = getAmount();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(amount);
            textView.setText(getString(i10, Lx1jI.asrpyB(sb2.toString())));
        }
        TextView textView2 = this.mTvNetPayableSummary;
        if (textView2 != null) {
            int i11 = KOcix7AQ.uam_rs_amount_without_space;
            double d10 = this.mNetPayableAmount;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(d10);
            textView2.setText(getString(i11, Lx1jI.asrpyB(sb3.toString())));
        }
        kizXFy(p2BCommissionMetaObject);
    }

    public final void zQo6G(String nickName, String senderName, String bankName, String ifscCode, String bankAccountNo, String contactNo, String amount, String comment, boolean isWalletSelected, String mNetCommisionValue) {
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(bankAccountNo, "\\n", "", false, 4, (Object) null), "\\r", "", false, 4, (Object) null);
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        companion.getAddMoneyListener().setRiskExtendedInfo(getActivity(), senderName, contactNo, false, XOzzWYO.P2B.b());
        if (isAdded()) {
            IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            addMoneyListener.onSendMoney(activity, "P2B_TRANSFER", this, nickName == null ? "" : nickName, senderName == null ? "" : senderName, bankName, ifscCode == null ? "" : ifscCode, strReplace$default, contactNo, amount, comment == null ? "" : comment, mNetCommisionValue, isWalletSelected);
        }
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRSendMoneyHelperListenerAddMoney
    public void onSendMoneyRequestComplete() {
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRSendMoneyHelperListenerAddMoney
    public void onSendMoneyRequestStart() {
    }
}
