package net.one97.paytm.recharge.ordersummary.widget;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.imps.CJRImpsRefundBodyModel;
import net.one97.paytm.recharge.model.imps.CJRImpsRefundConsultViewV8;
import net.one97.paytm.recharge.model.imps.CJRImpsRefundModel;
import net.one97.paytm.recharge.model.imps.CJRImpsRefundResultInfo;
import net.one97.paytm.recharge.model.imps.CJRRefundAllocatedInfoV8;
import net.one97.paytm.recharge.model.imps.CJRRefundConsultViewV8;
import net.one97.paytm.recharge.model.imps.CJRWalletViewV8;
import net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity;
import net.one97.storefront.utils.SFConstants;
import p298jm.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 À\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\nÁ\u0001Â\u0001Ã\u0001Ä\u0001Å\u0001BS\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0013H\u0004¢\u0006\u0004\b\"\u0010\u0015J#\u0010%\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\u0017¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\u00132\u0006\u0010+\u001a\u00020(2\b\u0010$\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0013¢\u0006\u0004\b.\u0010\u0015J\u0015\u00101\u001a\u00020\u00132\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0013¢\u0006\u0004\b3\u0010\u0015J\u0017\u00106\u001a\u00020\u00132\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0013¢\u0006\u0004\b8\u0010\u0015J\u0015\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00132\u0006\u0010:\u001a\u000209¢\u0006\u0004\b=\u0010<J\r\u0010>\u001a\u00020\u0013¢\u0006\u0004\b>\u0010\u0015J\r\u0010?\u001a\u00020\u0013¢\u0006\u0004\b?\u0010\u0015J\u001d\u0010B\u001a\u00020\u00132\u0006\u0010@\u001a\u0002042\u0006\u0010A\u001a\u00020\n¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0013¢\u0006\u0004\bD\u0010\u0015J\r\u0010E\u001a\u00020\u0013¢\u0006\u0004\bE\u0010\u0015J)\u0010J\u001a\u00020\u00132\u0006\u0010F\u001a\u00020\n2\u0006\u0010G\u001a\u00020\n2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0013H\u0016¢\u0006\u0004\bL\u0010\u0015J\u0019\u0010N\u001a\u00020\u00132\b\u0010M\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\bN\u00107R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010q\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010s\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010pR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u001c\u0010~\u001a\b\u0012\u0004\u0012\u00020{0z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001e\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010}R)\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0082\u0001\u0010p\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0005\b\u0085\u0001\u0010!R+\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bL\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0019\u0010\u0090\u0001\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R,\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R)\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0099\u0001\u0010p\u001a\u0006\b\u009a\u0001\u0010\u0084\u0001\"\u0005\b\u009b\u0001\u0010!R)\u0010 \u0001\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u009d\u0001\u0010p\u001a\u0006\b\u009e\u0001\u0010\u0084\u0001\"\u0005\b\u009f\u0001\u0010!R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001c\u0010§\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u0093\u0001R\u001c\u0010\u00ad\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001b\u0010¯\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¢\u0001R\u001b\u0010²\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001b\u0010µ\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001b\u0010·\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010´\u0001R\u001b\u0010¹\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¢\u0001R\u001b\u0010»\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010¢\u0001R\u001b\u0010½\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¢\u0001R\u001b\u0010¿\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010±\u0001¨\u0006Æ\u0001"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget;", "Ljm/AXWzg4r;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Ljm/VI3TfJlk;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "rootLayout", "Lcom/paytm/network/model/IJRPaytmDataModel;", "instantRefundModal", "", "layoutID", "Landroidx/fragment/app/Fragment;", "fragment", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$LNd998w;", "parentRefreshListener", "impsProgressListener", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Integer;Landroidx/fragment/app/Fragment;Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$LNd998w;Ljm/VI3TfJlk;)V", "", "gA0EO", "()V", "rtsRj", "", "errorId", "eTQUrp", "(Ljava/lang/String;)Ljava/lang/String;", "refundUnit", "refundValue", "nyeBEo", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "errorCodeid", "ceTXybVl", "(Ljava/lang/String;)V", "aVvcBYIN", "dataModel", "callBackId", "aXYSYCVY", "(Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Integer;)V", "errorMessage", "Lcom/paytm/network/model/NetworkCustomError;", "mK94T", "(Ljava/lang/String;)Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "eszJ2B0a", "(Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/Integer;)V", "getInstantRefundPresenter", "Landroid/view/View;", SFConstants.VIEW, "fk0tr", "(Landroid/view/View;)V", "z3luKc", "", "isInstantRefund", "eImdmIyv", "(Ljava/lang/Boolean;)V", "egsKh", "Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundModel;", "impsRefundModal", "jdF33N", "(Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundModel;)V", "wtGiK9b", "oyaOvpOs", "d3penA", "selection", "index", "f4bPf", "(ZI)V", "setAddAccountText", "n84TFkA9", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "xnFvJEz", "launchNewScreen", "rezJjFJo", "njNibPNp", "Lcom/paytm/network/model/IJRPaytmDataModel;", "getInstantRefundModal", "()Lcom/paytm/network/model/IJRPaytmDataModel;", "setInstantRefundModal", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "vo5p9AUA", "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "setFragment", "(Landroidx/fragment/app/Fragment;)V", "gmzPK", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$LNd998w;", "getParentRefreshListener", "()Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$LNd998w;", "setParentRefreshListener", "(Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$LNd998w;)V", "zYD7SXW6", "Ljm/VI3TfJlk;", "getImpsProgressListener", "()Ljm/VI3TfJlk;", "setImpsProgressListener", "(Ljm/VI3TfJlk;)V", "Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundConsultViewV8;", "xINpNt2d", "Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundConsultViewV8;", "refundModal", "Lkm/W7Cnq5;", "fdmP9GD", "Lkm/W7Cnq5;", "mPresenter", "vskcqLTQ", "Ljava/lang/String;", "pgAccountRemovalError", "pz7TsV", "cancelUrl", "dNE3s", "orderId", "Landroid/app/ProgressDialog;", "i2VlO", "Landroid/app/ProgressDialog;", "progressDialog", "", "Landroid/widget/RadioButton;", "zigsCJW", "Ljava/util/List;", "radioButtonList", "Landroid/widget/TextView;", "ca3iT", "textViewList", "bBHqyf", "getCancelAppendString", "()Ljava/lang/String;", "setCancelAppendString", "cancelAppendString", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$AAnYcst;", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$AAnYcst;", "getCloseWidgetListener", "()Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$AAnYcst;", "setCloseWidgetListener", "(Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$AAnYcst;)V", "closeWidgetListener", "cOkM2", "Z", "viewAllClicked", "Landroidx/recyclerview/widget/RecyclerView;", "sRtu3PUY", "Landroidx/recyclerview/widget/RecyclerView;", "getRvPaymentDetails", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvPaymentDetails", "(Landroidx/recyclerview/widget/RecyclerView;)V", "rvPaymentDetails", "ytgMq", "getErrorCode", "setErrorCode", "errorCode", "lw3QOa", "getRefundAmount", "setRefundAmount", "refundAmount", "qLTwSRg", "Landroid/widget/TextView;", "tv_add_account", "Landroid/widget/Button;", "kEFka3", "Landroid/widget/Button;", "btn_proceed", "nhkrxQ", "lyt_bank_list", "Landroid/widget/RelativeLayout;", "gzG2nSGx", "Landroid/widget/RelativeLayout;", "lyt_org_account", "aunfN", "tv_total_refund", "lxTJQA", "Landroidx/constraintlayout/widget/ConstraintLayout;", "walletLayout", "c7YX1WU9", "Landroid/view/View;", "firstdivider", "unpHX", "seconddivider", "jac3rpKK", "tv_wv_amount", "egwiL", "tv_wv_primarytext", "hPPIn", "tv_wv_secondarytext", "tEbMphw", "instantrefundLayout", "vzUOf", "LNd998w", "RFQ3AA8", "MY3jR", "N1vNRFSd", "AAnYcst", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRInstantRefundWidget extends ConstraintLayout implements AXWzg4r, p298jm.VI3TfJlk {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public TextView tv_total_refund;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String cancelAppendString;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public View firstdivider;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean viewAllClicked;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public List textViewList;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String orderId;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public TextView tv_wv_primarytext;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public p329km.W7Cnq5 mPresenter;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LNd998w parentRefreshListener;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public RelativeLayout lyt_org_account;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public TextView tv_wv_secondarytext;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ProgressDialog progressDialog;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public TextView tv_wv_amount;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public Button btn_proceed;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String refundAmount;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public ConstraintLayout walletLayout;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public RecyclerView lyt_bank_list;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public IJRPaytmDataModel instantRefundModal;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String cancelUrl;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public TextView tv_add_account;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public RecyclerView rvPaymentDetails;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public ConstraintLayout instantrefundLayout;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public View seconddivider;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Fragment fragment;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String pgAccountRemovalError;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public CJRImpsRefundConsultViewV8 refundModal;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public AAnYcst closeWidgetListener;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String errorCode;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public p298jm.VI3TfJlk impsProgressListener;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public List radioButtonList;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static String tsE7SX = p497q7.SFMiYa.TO_INSTANT_SOURCE;
    public static String rNBr2J6 = p497q7.SFMiYa.TO_SOURCE;
    public static int gWHlGdCk = 1;
    public static int mmRtg = 2;
    public static int iAc5tE = 1000;
    public static int jjhZYMmG = -1;
    public static Boolean xDFeab8G = Boolean.FALSE;
    public static ArrayList kTQyJgB = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void jG8vLKI();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void eexffCIX();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.GMtmhHQ {
        public final View dNE3s;
        public final TextView fdmP9GD;
        public final TextView gmzPK;
        public final TextView njNibPNp;
        public TextView pz7TsV;
        public final TextView vo5p9AUA;
        public final View vskcqLTQ;
        public final RadioButton xINpNt2d;
        public final ImageView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.tv_bankname);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.tv_account_number);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.tv_bank_descp);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.img_bankimage);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
            this.zYD7SXW6 = (ImageView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.view_selector);
            Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.RadioButton");
            this.xINpNt2d = (RadioButton) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.tv_inline_error);
            Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type android.widget.TextView");
            this.fdmP9GD = (TextView) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.alphaView);
            Intrinsics.checkNotNull(viewFindViewById7, "null cannot be cast to non-null type android.view.View");
            this.vskcqLTQ = viewFindViewById7;
            this.pz7TsV = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.tv_instant_refund_amt);
            this.dNE3s = itemView;
        }

        public final View bsO5Vo() {
            return this.vskcqLTQ;
        }

        public final ImageView c1pvtY() {
            return this.zYD7SXW6;
        }

        public final TextView eImdmIyv() {
            return this.njNibPNp;
        }

        public final TextView eTQUrp() {
            return this.fdmP9GD;
        }

        public final RadioButton getRadioButton() {
            return this.xINpNt2d;
        }

        public final View mK94T() {
            return this.dNE3s;
        }

        public final TextView n84TFkA9() {
            return this.vo5p9AUA;
        }

        public final TextView nyeBEo() {
            return this.pz7TsV;
        }

        public final TextView sMxPLer() {
            return this.gmzPK;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends RecyclerView.GMtmhHQ {
        public ImageView fdmP9GD;
        public TextView gmzPK;
        public RadioButton njNibPNp;
        public View pz7TsV;
        public TextView vo5p9AUA;
        public TextView vskcqLTQ;
        public TextView xINpNt2d;
        public TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.njNibPNp = (RadioButton) view.findViewById(net.one97.paytm.recharge.VVpVRy.view_selector);
            this.vo5p9AUA = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.tv_bank_details);
            this.gmzPK = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.tv_account_number);
            this.zYD7SXW6 = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.tv_os_refunddetail);
            this.xINpNt2d = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.tv_primary_label);
            this.fdmP9GD = (ImageView) view.findViewById(net.one97.paytm.recharge.VVpVRy.img_bank_logo);
            this.vskcqLTQ = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.tv_instant_refund_amt);
            this.pz7TsV = view;
        }

        public final TextView bsO5Vo() {
            return this.vo5p9AUA;
        }

        public final View c1pvtY() {
            return this.pz7TsV;
        }

        public final TextView eImdmIyv() {
            return this.xINpNt2d;
        }

        public final TextView eTQUrp() {
            return this.vskcqLTQ;
        }

        public final RadioButton getRadioButton() {
            return this.njNibPNp;
        }

        public final TextView mK94T() {
            return this.zYD7SXW6;
        }

        public final TextView n84TFkA9() {
            return this.gmzPK;
        }

        public final ImageView sMxPLer() {
            return this.fdmP9GD;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.recharge.ordersummary.widget.CJRInstantRefundWidget$RFQ3AA8, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a() {
            return CJRInstantRefundWidget.tsE7SX;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends RecyclerView.GU39Hcg {
        public final /* synthetic */ CJRImpsRefundConsultViewV8 gmzPK;
        public Boolean njNibPNp = Boolean.FALSE;

        public W7Cnq5(CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8) {
            this.gmzPK = cJRImpsRefundConsultViewV8;
        }

        public static final void qLLw0g(N1vNRFSd n1vNRFSd, CJRInstantRefundWidget cJRInstantRefundWidget, W7Cnq5 w7Cnq5, CJRRefundAllocatedInfoV8 cJRRefundAllocatedInfoV8, int i10, CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8, View view) {
            RadioButton radioButton;
            if (n1vNRFSd != null && (radioButton = n1vNRFSd.getRadioButton()) != null) {
                radioButton.setChecked(true);
            }
            cJRInstantRefundWidget.setErrorCode("");
            Companion companion = CJRInstantRefundWidget.INSTANCE;
            CJRInstantRefundWidget.jjhZYMmG = n1vNRFSd.getAdapterPosition();
            w7Cnq5.notifyDataSetChanged();
            cJRInstantRefundWidget.d3penA();
            if (StringsKt.equals(cJRRefundAllocatedInfoV8 != null ? cJRRefundAllocatedInfoV8.getStatus() : null, CJRInstantRefundWidget.INSTANCE.eszJ2B0a(), true)) {
                CJRInstantRefundWidget.xDFeab8G = Boolean.TRUE;
            } else {
                CJRInstantRefundWidget.xDFeab8G = Boolean.FALSE;
            }
            if (cJRRefundAllocatedInfoV8 != null) {
                cJRRefundAllocatedInfoV8.setSelectedIndex(Integer.valueOf(i10));
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                cJRImpsRefundConsultViewV8.setLocallySelectedRefundAccount(cJRRefundAllocatedInfoV8);
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                cJRImpsRefundConsultViewV8.setSelectedIndex(i10);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return CJRInstantRefundWidget.kTQyJgB.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(CJRInstantRefundWidget.this.getContext()).inflate(net.one97.paytm.recharge.SFMiYa.imps_org_payment_source_layout_v8, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new N1vNRFSd(viewInflate);
        }

        /* JADX WARN: Code duplicated, block: B:95:0x01ab  */
        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(N1vNRFSd holder, int i10) {
            final W7Cnq5 w7Cnq5;
            final N1vNRFSd n1vNRFSd;
            final int i11;
            String string;
            Intrinsics.checkNotNullParameter(holder, "holder");
            Object obj = CJRInstantRefundWidget.kTQyJgB.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            final CJRRefundAllocatedInfoV8 cJRRefundAllocatedInfoV8 = (CJRRefundAllocatedInfoV8) obj;
            HashMap<String, String> amount = cJRRefundAllocatedInfoV8.getAmount();
            String str = StringsKt.equals(amount != null ? amount.get(PayUtility.CURRENCY) : null, "INR", true) ? "₹" : null;
            try {
                HashMap<String, String> amount2 = cJRRefundAllocatedInfoV8.getAmount();
                String strMyMyVU = AL02fFI.myMyVU(amount2 != null ? amount2.get("value") : null);
                TextView textViewETQUrp = holder.eTQUrp();
                if (textViewETQUrp != null) {
                    textViewETQUrp.setText(str + strMyMyVU);
                }
            } catch (Exception unused) {
                TextView textViewETQUrp2 = holder.eTQUrp();
                if (textViewETQUrp2 != null) {
                    HashMap<String, String> amount3 = cJRRefundAllocatedInfoV8.getAmount();
                    textViewETQUrp2.setText(str + (amount3 != null ? amount3.get("value") : null));
                }
            }
            String bankName = !TextUtils.isEmpty(cJRRefundAllocatedInfoV8.getBankName()) ? cJRRefundAllocatedInfoV8.getBankName() : "";
            if (!TextUtils.isEmpty(cJRRefundAllocatedInfoV8.getPayMethod())) {
                if (!TextUtils.isEmpty(bankName)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(bankName);
                    sb2.append(" - ");
                }
                cJRRefundAllocatedInfoV8.getPayMethod();
            }
            View viewC1pvtY = holder.c1pvtY();
            if (viewC1pvtY != null) {
                final CJRInstantRefundWidget cJRInstantRefundWidget = CJRInstantRefundWidget.this;
                final CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = this.gmzPK;
                w7Cnq5 = this;
                n1vNRFSd = holder;
                i11 = i10;
                viewC1pvtY.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.recharge.ordersummary.widget.W7Cnq5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CJRInstantRefundWidget.W7Cnq5.qLLw0g(n1vNRFSd, cJRInstantRefundWidget, w7Cnq5, cJRRefundAllocatedInfoV8, i11, cJRImpsRefundConsultViewV8, view);
                    }
                });
            } else {
                w7Cnq5 = this;
                n1vNRFSd = holder;
                i11 = i10;
            }
            String source_text = cJRRefundAllocatedInfoV8.getSource_text();
            RadioButton radioButton = n1vNRFSd.getRadioButton();
            if (radioButton != null) {
                radioButton.setChecked(CJRInstantRefundWidget.jjhZYMmG == i11);
            }
            if (TextUtils.isEmpty(source_text)) {
                TextView textViewBsO5Vo = n1vNRFSd.bsO5Vo();
                if (textViewBsO5Vo != null) {
                    ExtensionsKt.eszJ2B0a(textViewBsO5Vo);
                }
            } else {
                TextView textViewBsO5Vo2 = n1vNRFSd.bsO5Vo();
                if (textViewBsO5Vo2 != null) {
                    ExtensionsKt.qLLw0g(textViewBsO5Vo2);
                }
                TextView textViewBsO5Vo3 = n1vNRFSd.bsO5Vo();
                if (textViewBsO5Vo3 != null) {
                    textViewBsO5Vo3.setText(source_text);
                }
            }
            if (TextUtils.isEmpty(cJRRefundAllocatedInfoV8.getMaskedAccountNo())) {
                TextView textViewN84TFkA9 = n1vNRFSd.n84TFkA9();
                if (textViewN84TFkA9 != null) {
                    ExtensionsKt.eszJ2B0a(textViewN84TFkA9);
                }
            } else {
                TextView textViewN84TFkA10 = n1vNRFSd.n84TFkA9();
                if (textViewN84TFkA10 != null) {
                    ExtensionsKt.qLLw0g(textViewN84TFkA10);
                }
                TextView textViewN84TFkA11 = n1vNRFSd.n84TFkA9();
                if (textViewN84TFkA11 != null) {
                    textViewN84TFkA11.setText(cJRRefundAllocatedInfoV8.getMaskedAccountNo());
                }
            }
            HashMap<String, String> maxRefundTime = cJRRefundAllocatedInfoV8.getMaxRefundTime();
            if (TextUtils.isEmpty(maxRefundTime != null ? maxRefundTime.get("value") : null)) {
                TextView textViewMK94T = n1vNRFSd.mK94T();
                if (textViewMK94T != null) {
                    ExtensionsKt.eszJ2B0a(textViewMK94T);
                }
            } else {
                CJRInstantRefundWidget cJRInstantRefundWidget2 = CJRInstantRefundWidget.this;
                HashMap<String, String> maxRefundTime2 = cJRRefundAllocatedInfoV8.getMaxRefundTime();
                String str2 = maxRefundTime2 != null ? maxRefundTime2.get("timeUnit") : null;
                HashMap<String, String> maxRefundTime3 = cJRRefundAllocatedInfoV8.getMaxRefundTime();
                String strNyeBEo = cJRInstantRefundWidget2.nyeBEo(str2, maxRefundTime3 != null ? maxRefundTime3.get("value") : null);
                if (StringsKt.equals(cJRRefundAllocatedInfoV8.getStatus(), CJRInstantRefundWidget.INSTANCE.eszJ2B0a(), true)) {
                    Context context = CJRInstantRefundWidget.this.getContext();
                    if (context != null) {
                        int i12 = net.one97.paytm.recharge.Gyx10a.imps_refund_time_details;
                        HashMap<String, String> maxRefundTime4 = cJRRefundAllocatedInfoV8.getMaxRefundTime();
                        String str3 = maxRefundTime4 != null ? maxRefundTime4.get("value") : null;
                        HashMap<String, String> maxRefundTime5 = cJRRefundAllocatedInfoV8.getMaxRefundTime();
                        string = context.getString(i12, str3, maxRefundTime5 != null ? maxRefundTime5.get("timeUnit") : null);
                    } else {
                        string = null;
                    }
                } else {
                    Context context2 = CJRInstantRefundWidget.this.getContext();
                    if (context2 != null) {
                        int i13 = net.one97.paytm.recharge.Gyx10a.imps_org_refung_dur_key;
                        HashMap<String, String> maxRefundTime6 = cJRRefundAllocatedInfoV8.getMaxRefundTime();
                        string = context2.getString(i13, maxRefundTime6 != null ? maxRefundTime6.get("value") : null, strNyeBEo);
                    } else {
                        string = null;
                    }
                }
                TextView textViewMK94T2 = n1vNRFSd.mK94T();
                if (textViewMK94T2 != null) {
                    ExtensionsKt.qLLw0g(textViewMK94T2);
                }
                TextView textViewMK94T3 = n1vNRFSd.mK94T();
                if (textViewMK94T3 != null) {
                    textViewMK94T3.setText(string);
                }
            }
            if (TextUtils.isEmpty(cJRRefundAllocatedInfoV8.getDestinationText())) {
                TextView textViewEImdmIyv = n1vNRFSd.eImdmIyv();
                if (textViewEImdmIyv != null) {
                    ExtensionsKt.eszJ2B0a(textViewEImdmIyv);
                }
            } else {
                TextView textViewEImdmIyv2 = n1vNRFSd.eImdmIyv();
                if (textViewEImdmIyv2 != null) {
                    ExtensionsKt.qLLw0g(textViewEImdmIyv2);
                }
                if (TextUtils.isEmpty(cJRRefundAllocatedInfoV8.getStatus()) || !StringsKt.equals(cJRRefundAllocatedInfoV8.getStatus(), CJRInstantRefundWidget.INSTANCE.eszJ2B0a(), true)) {
                    TextView textViewEImdmIyv3 = n1vNRFSd.eImdmIyv();
                    if (textViewEImdmIyv3 != null) {
                        textViewEImdmIyv3.setText(cJRRefundAllocatedInfoV8.getDestinationText());
                    }
                } else {
                    TextView textViewEImdmIyv4 = n1vNRFSd.eImdmIyv();
                    if (textViewEImdmIyv4 != null) {
                        Context context3 = CJRInstantRefundWidget.this.getContext();
                        textViewEImdmIyv4.setText(context3 != null ? context3.getString(net.one97.paytm.recharge.Gyx10a.rc_imps_refund_to_bank) : null);
                    }
                }
            }
            RadioButton radioButton2 = n1vNRFSd.getRadioButton();
            ViewGroup.LayoutParams layoutParams = radioButton2 != null ? radioButton2.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setMargins(0, 0, 0, 0);
            }
            TextView textViewEImdmIyv5 = n1vNRFSd.eImdmIyv();
            ViewGroup.LayoutParams layoutParams3 = textViewEImdmIyv5 != null ? textViewEImdmIyv5.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.setMargins((int) AL02fFI.oZ7qYn(12.0f), 0, 0, 0);
            }
            TextView textViewMK94T4 = n1vNRFSd.mK94T();
            if (textViewMK94T4 != null) {
                if (StringsKt.equals(cJRRefundAllocatedInfoV8.getStatus(), CJRInstantRefundWidget.INSTANCE.eszJ2B0a(), true)) {
                    if (CJRInstantRefundWidget.jjhZYMmG == i11) {
                        androidx.core.widget.Lx1jI.mTWLV(textViewMK94T4, net.one97.paytm.recharge.NUIvmoc.impsInstantRefundStyle);
                    } else {
                        androidx.core.widget.Lx1jI.mTWLV(textViewMK94T4, net.one97.paytm.recharge.NUIvmoc.impsInstantRefundStyledefault);
                    }
                } else if (CJRInstantRefundWidget.jjhZYMmG == i11) {
                    androidx.core.widget.Lx1jI.mTWLV(textViewMK94T4, net.one97.paytm.recharge.NUIvmoc.impsSourceRefundStyle);
                } else {
                    androidx.core.widget.Lx1jI.mTWLV(textViewMK94T4, net.one97.paytm.recharge.NUIvmoc.impsSourceRefundStyledefault);
                }
            }
            TextView textViewEImdmIyv6 = n1vNRFSd.eImdmIyv();
            if (textViewEImdmIyv6 != null) {
                if (CJRInstantRefundWidget.jjhZYMmG == i11) {
                    androidx.core.widget.Lx1jI.mTWLV(textViewEImdmIyv6, net.one97.paytm.recharge.NUIvmoc.impsStyleSelectedNoBank);
                } else {
                    androidx.core.widget.Lx1jI.mTWLV(textViewEImdmIyv6, net.one97.paytm.recharge.NUIvmoc.impsStyleDefaultNoBank);
                }
            }
            if (TextUtils.isEmpty(cJRRefundAllocatedInfoV8.getBankImageUrl())) {
                ImageView imageViewSMxPLer = n1vNRFSd.sMxPLer();
                if (imageViewSMxPLer != null) {
                    ExtensionsKt.eszJ2B0a(imageViewSMxPLer);
                    return;
                }
                return;
            }
            ImageView imageViewSMxPLer2 = n1vNRFSd.sMxPLer();
            if (imageViewSMxPLer2 != null) {
                String bankImageUrl = cJRRefundAllocatedInfoV8.getBankImageUrl();
                ExtensionsKt.eLbhX59K(imageViewSMxPLer2, bankImageUrl != null ? bankImageUrl : "");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends RecyclerView.GU39Hcg {
        public final /* synthetic */ CJRInstantRefundWidget gmzPK;
        public Boolean njNibPNp = Boolean.FALSE;
        public final /* synthetic */ CJRImpsRefundConsultViewV8 vo5p9AUA;

        public XbU7b(CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8, CJRInstantRefundWidget cJRInstantRefundWidget) {
            this.vo5p9AUA = cJRImpsRefundConsultViewV8;
            this.gmzPK = cJRInstantRefundWidget;
        }

        public static final void qLLw0g(MY3jR mY3jR, CJRInstantRefundWidget cJRInstantRefundWidget, XbU7b xbU7b, CJRRefundAllocatedInfoV8 cJRRefundAllocatedInfoV8, int i10, CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8, View view) {
            RadioButton radioButton;
            View viewBsO5Vo;
            if (mY3jR == null || (viewBsO5Vo = mY3jR.bsO5Vo()) == null || viewBsO5Vo.getVisibility() != 0) {
                if (mY3jR != null && (radioButton = mY3jR.getRadioButton()) != null) {
                    radioButton.setChecked(true);
                }
                cJRInstantRefundWidget.setErrorCode("");
                Companion companion = CJRInstantRefundWidget.INSTANCE;
                CJRInstantRefundWidget.jjhZYMmG = mY3jR.getAdapterPosition();
                xbU7b.notifyDataSetChanged();
                cJRInstantRefundWidget.d3penA();
                CJRInstantRefundWidget.xDFeab8G = Boolean.TRUE;
                if (cJRRefundAllocatedInfoV8 != null) {
                    cJRRefundAllocatedInfoV8.setSelectedIndex(Integer.valueOf(i10));
                }
                if (cJRImpsRefundConsultViewV8 != null) {
                    cJRImpsRefundConsultViewV8.setLocallySelectedRefundAccount(cJRRefundAllocatedInfoV8);
                }
                if (cJRImpsRefundConsultViewV8 != null) {
                    cJRImpsRefundConsultViewV8.setSelectedIndex(i10);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            if (this.gmzPK.viewAllClicked) {
                return CJRInstantRefundWidget.kTQyJgB.size();
            }
            return 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(this.gmzPK.getContext()).inflate(net.one97.paytm.recharge.SFMiYa.imps_banks_layout_v8, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new MY3jR(viewInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(MY3jR holder, int i10) {
            final XbU7b xbU7b;
            final MY3jR mY3jR;
            final int i11;
            ImageView imageViewC1pvtY;
            TextView textViewETQUrp;
            TextView textViewEImdmIyv;
            Intrinsics.checkNotNullParameter(holder, "holder");
            Object obj = CJRInstantRefundWidget.kTQyJgB.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            final CJRRefundAllocatedInfoV8 cJRRefundAllocatedInfoV8 = (CJRRefundAllocatedInfoV8) obj;
            View viewMK94T = holder.mK94T();
            if (viewMK94T != null) {
                final CJRInstantRefundWidget cJRInstantRefundWidget = this.gmzPK;
                final CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = this.vo5p9AUA;
                xbU7b = this;
                mY3jR = holder;
                i11 = i10;
                viewMK94T.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.recharge.ordersummary.widget.XbU7b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CJRInstantRefundWidget.XbU7b.qLLw0g(mY3jR, cJRInstantRefundWidget, xbU7b, cJRRefundAllocatedInfoV8, i11, cJRImpsRefundConsultViewV8, view);
                    }
                });
            } else {
                xbU7b = this;
                mY3jR = holder;
                i11 = i10;
            }
            CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV9 = xbU7b.vo5p9AUA;
            String string = null;
            if (cJRImpsRefundConsultViewV9 == null || i11 != cJRImpsRefundConsultViewV9.getOrgSelectedRefundAccountIndex()) {
                RadioButton radioButton = mY3jR.getRadioButton();
                if (radioButton != null) {
                    radioButton.setChecked(CJRInstantRefundWidget.jjhZYMmG == i11);
                }
            } else {
                CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV10 = xbU7b.vo5p9AUA;
                CJRRefundAllocatedInfoV8 orgSelectedRefundAccount = cJRImpsRefundConsultViewV10 != null ? cJRImpsRefundConsultViewV10.getOrgSelectedRefundAccount() : null;
                if (TextUtils.isEmpty(orgSelectedRefundAccount != null ? orgSelectedRefundAccount.getAssetId() : null)) {
                    View viewBsO5Vo = mY3jR.bsO5Vo();
                    if (viewBsO5Vo != null) {
                        ExtensionsKt.qLLw0g(viewBsO5Vo);
                    }
                } else {
                    View viewBsO5Vo2 = mY3jR.bsO5Vo();
                    if (viewBsO5Vo2 != null) {
                        ExtensionsKt.eszJ2B0a(viewBsO5Vo2);
                    }
                    RadioButton radioButton2 = mY3jR.getRadioButton();
                    if (radioButton2 != null) {
                        radioButton2.setChecked(CJRInstantRefundWidget.jjhZYMmG == i11);
                    }
                }
            }
            if (CJRInstantRefundWidget.jjhZYMmG == i11) {
                CJRInstantRefundWidget cJRInstantRefundWidget2 = xbU7b.gmzPK;
                String strETQUrp = cJRInstantRefundWidget2.eTQUrp(cJRInstantRefundWidget2.getErrorCode());
                if (TextUtils.isEmpty(strETQUrp)) {
                    TextView textViewETQUrp2 = mY3jR.eTQUrp();
                    if (textViewETQUrp2 != null) {
                        ExtensionsKt.eszJ2B0a(textViewETQUrp2);
                    }
                } else {
                    TextView textViewETQUrp3 = mY3jR.eTQUrp();
                    if (textViewETQUrp3 != null) {
                        textViewETQUrp3.setText(strETQUrp);
                    }
                    TextView textViewETQUrp4 = mY3jR.eTQUrp();
                    if (textViewETQUrp4 != null) {
                        ExtensionsKt.qLLw0g(textViewETQUrp4);
                    }
                }
            } else {
                TextView textViewETQUrp5 = mY3jR.eTQUrp();
                if (textViewETQUrp5 != null) {
                    ExtensionsKt.eszJ2B0a(textViewETQUrp5);
                }
            }
            HashMap<String, String> amount = cJRRefundAllocatedInfoV8.getAmount();
            String str = StringsKt.equals(amount != null ? amount.get(PayUtility.CURRENCY) : null, "INR", true) ? "₹" : null;
            try {
                HashMap<String, String> amount2 = cJRRefundAllocatedInfoV8.getAmount();
                String strMyMyVU = AL02fFI.myMyVU(amount2 != null ? amount2.get("value") : null);
                TextView textViewNyeBEo = mY3jR.nyeBEo();
                if (textViewNyeBEo != null) {
                    textViewNyeBEo.setText(str + strMyMyVU);
                }
            } catch (Exception unused) {
                TextView textViewNyeBEo2 = mY3jR.nyeBEo();
                if (textViewNyeBEo2 != null) {
                    HashMap<String, String> amount3 = cJRRefundAllocatedInfoV8.getAmount();
                    textViewNyeBEo2.setText(str + (amount3 != null ? amount3.get("value") : null));
                }
            }
            if (!TextUtils.isEmpty(cJRRefundAllocatedInfoV8.getBankName()) && (textViewEImdmIyv = mY3jR.eImdmIyv()) != null) {
                textViewEImdmIyv.setText(cJRRefundAllocatedInfoV8.getBankName());
            }
            if (!TextUtils.isEmpty(cJRRefundAllocatedInfoV8.getMaskedAccountNo())) {
                Context context = xbU7b.gmzPK.getContext();
                String string2 = context != null ? context.getString(net.one97.paytm.recharge.Gyx10a.imps_account_num, cJRRefundAllocatedInfoV8.getMaskedAccountNo()) : null;
                TextView textViewN84TFkA9 = mY3jR.n84TFkA9();
                if (textViewN84TFkA9 != null) {
                    textViewN84TFkA9.setText(string2);
                }
            }
            HashMap<String, String> maxRefundTime = cJRRefundAllocatedInfoV8.getMaxRefundTime();
            if (TextUtils.isEmpty(maxRefundTime != null ? maxRefundTime.get("value") : null) || (textViewETQUrp = mY3jR.eTQUrp()) == null || textViewETQUrp.getVisibility() != 8) {
                TextView textViewSMxPLer = mY3jR.sMxPLer();
                if (textViewSMxPLer != null) {
                    textViewSMxPLer.setVisibility(8);
                }
            } else {
                CJRInstantRefundWidget cJRInstantRefundWidget3 = xbU7b.gmzPK;
                HashMap<String, String> maxRefundTime2 = cJRRefundAllocatedInfoV8.getMaxRefundTime();
                String str2 = maxRefundTime2 != null ? maxRefundTime2.get("timeUnit") : null;
                HashMap<String, String> maxRefundTime3 = cJRRefundAllocatedInfoV8.getMaxRefundTime();
                String strNyeBEo = cJRInstantRefundWidget3.nyeBEo(str2, maxRefundTime3 != null ? maxRefundTime3.get("value") : null);
                Context context2 = xbU7b.gmzPK.getContext();
                if (context2 != null) {
                    int i12 = net.one97.paytm.recharge.Gyx10a.imps_refund_time_details;
                    HashMap<String, String> maxRefundTime4 = cJRRefundAllocatedInfoV8.getMaxRefundTime();
                    string = context2.getString(i12, maxRefundTime4 != null ? maxRefundTime4.get("value") : null, strNyeBEo);
                }
                TextView textViewSMxPLer2 = mY3jR.sMxPLer();
                if (textViewSMxPLer2 != null) {
                    textViewSMxPLer2.setVisibility(0);
                }
                TextView textViewSMxPLer3 = mY3jR.sMxPLer();
                if (textViewSMxPLer3 != null) {
                    textViewSMxPLer3.setText(string);
                }
                if (CJRInstantRefundWidget.jjhZYMmG == i11) {
                    TextView textViewSMxPLer4 = mY3jR.sMxPLer();
                    if (textViewSMxPLer4 != null) {
                        textViewSMxPLer4.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(xbU7b.gmzPK.getContext(), net.one97.paytm.recharge.JQAVH.rc_green_color));
                    }
                } else {
                    TextView textViewSMxPLer5 = mY3jR.sMxPLer();
                    if (textViewSMxPLer5 != null) {
                        textViewSMxPLer5.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(xbU7b.gmzPK.getContext(), net.one97.paytm.recharge.JQAVH.color_trans_black));
                    }
                }
            }
            if (TextUtils.isEmpty(cJRRefundAllocatedInfoV8.getBankImageUrl()) || (imageViewC1pvtY = mY3jR.c1pvtY()) == null) {
                return;
            }
            String bankImageUrl = cJRRefundAllocatedInfoV8.getBankImageUrl();
            if (bankImageUrl == null) {
                bankImageUrl = "";
            }
            ExtensionsKt.eLbhX59K(imageViewC1pvtY, bankImageUrl);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRInstantRefundWidget(Context context, ViewGroup viewGroup, IJRPaytmDataModel iJRPaytmDataModel, Integer num, Fragment fragment, LNd998w lNd998w, p298jm.VI3TfJlk vI3TfJlk) {
        Double refundAmount;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.instantRefundModal = iJRPaytmDataModel;
        this.fragment = fragment;
        this.parentRefreshListener = lNd998w;
        this.impsProgressListener = vI3TfJlk;
        this.pgAccountRemovalError = "";
        this.radioButtonList = new ArrayList();
        this.textViewList = new ArrayList();
        this.cancelAppendString = "&destination=TO_INSTANT";
        this.errorCode = "";
        this.refundAmount = "";
        if (this.impsProgressListener == null) {
            this.impsProgressListener = this;
        }
        RkdvoZ rkdvoZ = this.fragment;
        String string = null;
        if (rkdvoZ instanceof AAnYcst) {
            this.closeWidgetListener = rkdvoZ instanceof AAnYcst ? (AAnYcst) rkdvoZ : null;
        }
        List list = this.radioButtonList;
        if (list != null) {
            list.clear();
        }
        IJRPaytmDataModel iJRPaytmDataModel2 = this.instantRefundModal;
        CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = iJRPaytmDataModel2 instanceof CJRImpsRefundConsultViewV8 ? (CJRImpsRefundConsultViewV8) iJRPaytmDataModel2 : null;
        this.refundModal = cJRImpsRefundConsultViewV8;
        this.cancelUrl = cJRImpsRefundConsultViewV8 != null ? cJRImpsRefundConsultViewV8.getCancelUrl() : null;
        CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV9 = this.refundModal;
        this.orderId = cJRImpsRefundConsultViewV9 != null ? cJRImpsRefundConsultViewV9.getOrderId() : null;
        CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV10 = this.refundModal;
        if (cJRImpsRefundConsultViewV10 != null && (refundAmount = cJRImpsRefundConsultViewV10.getRefundAmount()) != null) {
            string = refundAmount.toString();
        }
        this.refundAmount = context.getString(net.one97.paytm.recharge.Gyx10a.imps_total_refund, AL02fFI.myMyVU(string));
        this.tv_add_account = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.tv_add_account);
        this.btn_proceed = (Button) findViewById(net.one97.paytm.recharge.VVpVRy.btn_proceed);
        this.lyt_bank_list = (RecyclerView) findViewById(net.one97.paytm.recharge.VVpVRy.lyt_bank_list);
        this.lyt_org_account = (RelativeLayout) findViewById(net.one97.paytm.recharge.VVpVRy.lyt_org_account);
        this.tv_total_refund = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.tv_total_refund);
        this.walletLayout = (ConstraintLayout) findViewById(net.one97.paytm.recharge.VVpVRy.walletLayout);
        this.firstdivider = findViewById(net.one97.paytm.recharge.VVpVRy.firstdivider);
        this.seconddivider = findViewById(net.one97.paytm.recharge.VVpVRy.seconddivider);
        this.tv_wv_amount = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.tv_wv_amount);
        this.tv_wv_primarytext = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.tv_wv_primarytext);
        this.tv_wv_secondarytext = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.tv_wv_secondarytext);
        this.instantrefundLayout = (ConstraintLayout) findViewById(net.one97.paytm.recharge.VVpVRy.instantrefundLayout);
        if (this.refundModal != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics.checkNotNull(num);
            layoutInflaterFrom.inflate(num.intValue(), (ViewGroup) this, true);
            getInstantRefundPresenter();
            n84TFkA9();
        }
    }

    public static final void bsO5Vo(CJRInstantRefundWidget cJRInstantRefundWidget, View view) {
        Intrinsics.checkNotNull(view);
        cJRInstantRefundWidget.fk0tr(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c1pvtY(Ref.ObjectRef objectRef, CJRInstantRefundWidget cJRInstantRefundWidget, CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8, int i10, Ref.ObjectRef objectRef2, View view) {
        RecyclerView.GU39Hcg adapter;
        RadioButton radioButton = (RadioButton) objectRef.element;
        if (radioButton != null) {
            radioButton.setChecked(true);
        }
        cJRInstantRefundWidget.errorCode = "";
        if (cJRImpsRefundConsultViewV8 != null) {
            cJRImpsRefundConsultViewV8.setSelectedIndex(i10);
        }
        jjhZYMmG = -1;
        RecyclerView recyclerView = cJRInstantRefundWidget.rvPaymentDetails;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        xDFeab8G = Boolean.FALSE;
        TextView textView = (TextView) objectRef2.element;
        if (textView != null) {
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(cJRInstantRefundWidget.getContext(), net.one97.paytm.recharge.JQAVH.rc_header_pending_color));
        }
    }

    private final void gA0EO() {
        try {
            ProgressDialog progressDialog = this.progressDialog;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        } catch (IllegalStateException unused) {
        }
    }

    public static final void sMxPLer(CJRInstantRefundWidget cJRInstantRefundWidget, View view) {
        cJRInstantRefundWidget.z3luKc();
    }

    public final void aVvcBYIN() {
        ProgressDialog progressDialog;
        if (this.progressDialog == null) {
            this.progressDialog = ProgressDialog.show(getContext(), "", getContext().getString(net.one97.paytm.recharge.Gyx10a.please_wait));
        }
        ProgressDialog progressDialog2 = this.progressDialog;
        if (progressDialog2 == null || progressDialog2.isShowing() || (progressDialog = this.progressDialog) == null) {
            return;
        }
        progressDialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p298jm.AXWzg4r
    public void aXYSYCVY(IJRPaytmDataModel dataModel, Integer callBackId) {
        CJROrderSummaryProductDetail productDetail;
        if ((callBackId != null && callBackId.intValue() == 2) || (callBackId != null && callBackId.intValue() == 1)) {
            if (dataModel == null) {
                eszJ2B0a(mK94T(this.pgAccountRemovalError), callBackId);
                return;
            }
            CJRImpsRefundModel cJRImpsRefundModel = dataModel instanceof CJRImpsRefundModel ? (CJRImpsRefundModel) dataModel : null;
            if (cJRImpsRefundModel == null) {
                eszJ2B0a(mK94T(this.pgAccountRemovalError), callBackId);
                return;
            } else if (callBackId != null && callBackId.intValue() == 2) {
                jdF33N(cJRImpsRefundModel);
                return;
            } else {
                wtGiK9b(cJRImpsRefundModel);
                return;
            }
        }
        if (callBackId == null || callBackId.intValue() != 3) {
            if (callBackId != null && callBackId.intValue() == 0) {
                p298jm.VI3TfJlk vI3TfJlk = this.impsProgressListener;
                if (vI3TfJlk != null) {
                    vI3TfJlk.rezJjFJo(Boolean.FALSE);
                }
                if (dataModel instanceof CJRImpsRefundConsultViewV8) {
                    CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = this.refundModal;
                    CJROrderSummary orderSummary = cJRImpsRefundConsultViewV8 != null ? cJRImpsRefundConsultViewV8.getOrderSummary() : null;
                    CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV9 = dataModel != null ? (CJRImpsRefundConsultViewV8) dataModel : null;
                    this.refundModal = cJRImpsRefundConsultViewV9;
                    if (orderSummary != null && cJRImpsRefundConsultViewV9 != null) {
                        cJRImpsRefundConsultViewV9.setOrderSummary(orderSummary);
                    }
                    n84TFkA9();
                    return;
                }
                return;
            }
            return;
        }
        if (this.orderId != null) {
            CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV10 = this.refundModal;
            CJROrderSummary orderSummary2 = cJRImpsRefundConsultViewV10 != null ? cJRImpsRefundConsultViewV10.getOrderSummary() : null;
            Intrinsics.checkNotNull(orderSummary2);
            CJROrderedCart cJROrderedCart = orderSummary2.getOrderedCartList().get(0);
            try {
                Ql.AAnYcst.eszJ2B0a.rjljd6i(getContext(), AL02fFI.rJCQt16(String.valueOf((cJROrderedCart == null || (productDetail = cJROrderedCart.getProductDetail()) == null) ? null : Long.valueOf(productDetail.getCategoryId()))), "transaction_cancelled_screen_loaded", null);
            } catch (Throwable unused) {
            }
            p298jm.VI3TfJlk vI3TfJlk2 = this.impsProgressListener;
            if (vI3TfJlk2 != null) {
                vI3TfJlk2.rezJjFJo(Boolean.TRUE);
            }
            AAnYcst aAnYcst = this.closeWidgetListener;
            if (aAnYcst != null) {
                aAnYcst.jG8vLKI();
            }
            LNd998w lNd998w = this.parentRefreshListener;
            if (lNd998w != null) {
                if (lNd998w != null) {
                    lNd998w.eexffCIX();
                    return;
                }
                return;
            }
            if (getContext() instanceof Ml.XbU7b) {
                if (dataModel != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.common.listener.IJRRechargeListener");
                    ((Ml.XbU7b) context).onResponse(dataModel);
                    return;
                }
                return;
            }
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.zPJpxWz("OS_INSTANT_REFUND");
            }
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.q1ORKN("UNDEFINED");
            }
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity");
            String str = this.orderId;
            Intrinsics.checkNotNull(str);
            ((CJRBaseOrderSummaryActivity) context2).vzUOf(str, true, aAnYcstRtsRj);
        }
    }

    public final void ceTXybVl(String errorCodeid) {
        RecyclerView.GU39Hcg adapter;
        this.errorCode = errorCodeid;
        RecyclerView recyclerView = this.rvPaymentDetails;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    public final void d3penA() {
        List list = this.radioButtonList;
        if (list != null) {
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RadioButton radioButton = (RadioButton) obj;
                if (radioButton != null) {
                    radioButton.setChecked(false);
                }
                f4bPf(false, i10);
                i10 = i11;
            }
        }
    }

    public final void eImdmIyv(Boolean isInstantRefund) {
        String str;
        if (this.cancelUrl == null) {
            p298jm.VI3TfJlk vI3TfJlk = this.impsProgressListener;
            if (vI3TfJlk != null) {
                vI3TfJlk.rezJjFJo(Boolean.FALSE);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(isInstantRefund, Boolean.TRUE) && (str = this.cancelUrl) != null) {
            String str2 = this.cancelAppendString;
            Intrinsics.checkNotNull(str2);
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                this.cancelUrl = this.cancelUrl + this.cancelAppendString;
            }
        }
        if (TextUtils.isEmpty(this.cancelUrl)) {
            return;
        }
        p298jm.VI3TfJlk vI3TfJlk2 = this.impsProgressListener;
        if (vI3TfJlk2 != null) {
            vI3TfJlk2.xnFvJEz();
        }
        p329km.W7Cnq5 w7Cnq5 = this.mPresenter;
        if (w7Cnq5 != null) {
            w7Cnq5.aXYSYCVY(3, this.cancelUrl);
        }
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
  (r0v0 int) from 0x000a: IF  (r0v0 int) == (1507426 int)  -> B:83:0x00ef A[HIDDEN] (LINE:11)
  (r0v0 int) from 0x000f: IF  (r0v0 int) == (1537246 int)  -> B:75:0x00d8 A[HIDDEN] (LINE:16)
  (r0v0 int) from 0x0014: IF  (r0v0 int) == (1537254 int)  -> B:67:0x00c1 A[HIDDEN] (LINE:21)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    public final String eTQUrp(String errorId) {
        if (errorId == null) {
            return "";
        }
        if (iHashCode == 1507426) {
            if (!errorId.equals("1003")) {
                return "";
            }
            Context context = getContext();
            if (context != null) {
                return context.getString(net.one97.paytm.recharge.Gyx10a.imps_1003);
            }
            return null;
        }
        if (iHashCode == 1537246) {
            if (!errorId.equals("2011")) {
                return "";
            }
            Context context2 = getContext();
            if (context2 != null) {
                return context2.getString(net.one97.paytm.recharge.Gyx10a.imps_2011);
            }
            return null;
        }
        if (iHashCode == 1537254) {
            if (!errorId.equals("2019")) {
                return "";
            }
            Context context3 = getContext();
            if (context3 != null) {
                return context3.getString(net.one97.paytm.recharge.Gyx10a.imps_2019);
            }
            return null;
        }
        switch (errorId) {
            case "2001":
                Context context4 = getContext();
                if (context4 != null) {
                    return context4.getString(net.one97.paytm.recharge.Gyx10a.imps_2001);
                }
                return null;
            case "2002":
                Context context5 = getContext();
                if (context5 != null) {
                    return context5.getString(net.one97.paytm.recharge.Gyx10a.imps_2002);
                }
                return null;
            case "2003":
                Context context6 = getContext();
                if (context6 != null) {
                    return context6.getString(net.one97.paytm.recharge.Gyx10a.imps_2003);
                }
                return null;
            case "2004":
                Context context7 = getContext();
                if (context7 != null) {
                    return context7.getString(net.one97.paytm.recharge.Gyx10a.imps_2004);
                }
                return null;
            case "2005":
                Context context8 = getContext();
                if (context8 != null) {
                    return context8.getString(net.one97.paytm.recharge.Gyx10a.imps_2005);
                }
                return null;
            case "2006":
                Context context9 = getContext();
                if (context9 != null) {
                    return context9.getString(net.one97.paytm.recharge.Gyx10a.imps_2006);
                }
                return null;
            case "2007":
                Context context10 = getContext();
                if (context10 != null) {
                    return context10.getString(net.one97.paytm.recharge.Gyx10a.imps_2007);
                }
                return null;
            default:
                return "";
        }
    }

    public final void egsKh() {
        p298jm.VI3TfJlk vI3TfJlk = this.impsProgressListener;
        if (vI3TfJlk != null) {
            vI3TfJlk.xnFvJEz();
        }
        CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = this.refundModal;
        CJRRefundAllocatedInfoV8 orgSelectedRefundAccount = cJRImpsRefundConsultViewV8 != null ? cJRImpsRefundConsultViewV8.getOrgSelectedRefundAccount() : null;
        p329km.W7Cnq5 w7Cnq5 = this.mPresenter;
        if (w7Cnq5 != null) {
            w7Cnq5.aXYSYCVY(2, orgSelectedRefundAccount != null ? orgSelectedRefundAccount.getAssetId() : null);
        }
    }

    @Override // p298jm.AXWzg4r
    public void eszJ2B0a(NetworkCustomError error, Integer callBackId) {
        Intrinsics.checkNotNullParameter(error, "error");
        p298jm.VI3TfJlk vI3TfJlk = this.impsProgressListener;
        if (vI3TfJlk != null) {
            vI3TfJlk.rezJjFJo(Boolean.FALSE);
        }
        if (!TextUtils.isEmpty(error.getMessage())) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            if (cJRRechargeUtilities.isAuthError(error) && getContext() != null) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                cJRRechargeUtilities.showSessionTimeoutAlert((Activity) context, null, null, error, false, true);
                return;
            }
        }
        Context context2 = getContext();
        String string = context2 != null ? context2.getString(net.one97.paytm.recharge.Gyx10a.imps_api_error_msg) : null;
        if (!TextUtils.isEmpty(error.getAlertMessage())) {
            string = error.getAlertMessage();
        }
        String alertTitle = !TextUtils.isEmpty(error.getAlertTitle()) ? error.getAlertTitle() : "";
        if (callBackId != null && callBackId.intValue() == 2) {
            ZQB7k.eszJ2B0a.z3luKc(getContext(), p451om.N1vNRFSd.UNDEFINED, p451om.MY3jR.OS_CTA_CANCEL, alertTitle, string);
            return;
        }
        String str = string;
        if (callBackId != null && callBackId.intValue() == 1) {
            rtsRj();
            ZQB7k.eszJ2B0a.z3luKc(getContext(), p451om.N1vNRFSd.UNDEFINED, p451om.MY3jR.OS_CTA_CANCEL, alertTitle, str);
        } else if (callBackId != null && callBackId.intValue() == 3) {
            rtsRj();
            AAnYcst aAnYcst = this.closeWidgetListener;
            if (aAnYcst != null) {
                aAnYcst.jG8vLKI();
            }
            ZQB7k.eszJ2B0a.z3luKc(getContext(), p451om.N1vNRFSd.UNDEFINED, p451om.MY3jR.OS_CTA_CANCEL, alertTitle, str);
        }
    }

    public final void f4bPf(boolean selection, int index) {
        TextView textView = (TextView) this.textViewList.get(index);
        if (textView != null) {
            if (selection) {
                if (textView != null) {
                    textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), net.one97.paytm.recharge.JQAVH.rc_header_pending_color));
                }
            } else if (textView != null) {
                textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), net.one97.paytm.recharge.JQAVH.color_trans_black));
            }
        }
    }

    public final void fk0tr(View view) {
        RecyclerView.GU39Hcg adapter;
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(view.getTag(), Integer.valueOf(mmRtg))) {
            this.viewAllClicked = true;
            RecyclerView recyclerView = this.rvPaymentDetails;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
            TextView textView = view instanceof TextView ? (TextView) view : null;
            if (textView != null) {
                Context context = getContext();
                textView.setText(context != null ? context.getString(net.one97.paytm.recharge.Gyx10a.imps_add_another_account) : null);
            }
            view.setTag(Integer.valueOf(gWHlGdCk));
            return;
        }
        Intent intent = new Intent("net.one97.paytm.action.upi.onboarding.CHECK");
        Fragment fragment = this.fragment;
        if (fragment != null) {
            if (fragment != null) {
                fragment.startActivityForResult(intent, iAc5tE);
            }
        } else if (getContext() != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context2).startActivityForResult(intent, iAc5tE);
        }
    }

    public final String getCancelAppendString() {
        return this.cancelAppendString;
    }

    public final AAnYcst getCloseWidgetListener() {
        return this.closeWidgetListener;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final p298jm.VI3TfJlk getImpsProgressListener() {
        return this.impsProgressListener;
    }

    public final IJRPaytmDataModel getInstantRefundModal() {
        return this.instantRefundModal;
    }

    public final void getInstantRefundPresenter() {
        if (this.mPresenter == null) {
            Il.N1vNRFSd.MY3jR mY3jR = Il.N1vNRFSd.zDWsfFRp;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Il.N1vNRFSd n1vNRFSdEszJ2B0a = mY3jR.eszJ2B0a(context);
            CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = this.refundModal;
            this.mPresenter = new p329km.W7Cnq5(this, n1vNRFSdEszJ2B0a, cJRImpsRefundConsultViewV8 != null ? cJRImpsRefundConsultViewV8.getOrderSummary() : null);
        }
    }

    public final LNd998w getParentRefreshListener() {
        return this.parentRefreshListener;
    }

    public final String getRefundAmount() {
        return this.refundAmount;
    }

    public final RecyclerView getRvPaymentDetails() {
        return this.rvPaymentDetails;
    }

    public final void jdF33N(CJRImpsRefundModel impsRefundModal) {
        CJRImpsRefundResultInfo mResultInfo;
        CJRImpsRefundResultInfo mResultInfo2;
        String resultStatus;
        CJRImpsRefundResultInfo mResultInfo3;
        String resultStatus2;
        Intrinsics.checkNotNullParameter(impsRefundModal, "impsRefundModal");
        CJRImpsRefundBodyModel body = impsRefundModal.getBody();
        String resultCodeId = null;
        Boolean boolValueOf = (body == null || (mResultInfo3 = body.getMResultInfo()) == null || (resultStatus2 = mResultInfo3.getResultStatus()) == null) ? null : Boolean.valueOf(StringsKt.equals(resultStatus2, "S", true));
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            oyaOvpOs();
            return;
        }
        CJRImpsRefundBodyModel body2 = impsRefundModal.getBody();
        Boolean boolValueOf2 = (body2 == null || (mResultInfo2 = body2.getMResultInfo()) == null || (resultStatus = mResultInfo2.getResultStatus()) == null) ? null : Boolean.valueOf(StringsKt.equals(resultStatus, "F", true));
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            p298jm.VI3TfJlk vI3TfJlk = this.impsProgressListener;
            if (vI3TfJlk != null) {
                vI3TfJlk.rezJjFJo(Boolean.FALSE);
            }
            CJRImpsRefundBodyModel body3 = impsRefundModal.getBody();
            if (body3 != null && (mResultInfo = body3.getMResultInfo()) != null) {
                resultCodeId = mResultInfo.getResultCodeId();
            }
            ceTXybVl(resultCodeId);
        }
    }

    public final NetworkCustomError mK94T(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        NetworkCustomError networkCustomError = new NetworkCustomError();
        networkCustomError.setmAlertTitle(errorMessage);
        return networkCustomError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n84TFkA9() {
        boolean z10;
        Iterator<CJRRefundConsultViewV8> it2;
        boolean z11;
        View view;
        ImageView imageView;
        String string;
        List list;
        List list2;
        ArrayList arrayList;
        HashMap<String, String> maxRefundTime;
        HashMap<String, String> maxRefundTime2;
        String string2;
        boolean z12 = true;
        TextView textView = this.tv_add_account;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.recharge.ordersummary.widget.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CJRInstantRefundWidget.bsO5Vo(this.njNibPNp, view2);
                }
            });
            Unit unit = Unit.INSTANCE;
        }
        Button button = this.btn_proceed;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.recharge.ordersummary.widget.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CJRInstantRefundWidget.sMxPLer(this.njNibPNp, view2);
                }
            });
            Unit unit2 = Unit.INSTANCE;
        }
        final CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = this.refundModal;
        if (cJRImpsRefundConsultViewV8 != null) {
            jjhZYMmG = -1;
            List list3 = this.radioButtonList;
            if (list3 != null) {
                list3.clear();
                Unit unit3 = Unit.INSTANCE;
            }
            List list4 = this.textViewList;
            if (list4 != null) {
                list4.clear();
                Unit unit4 = Unit.INSTANCE;
            }
            ArrayList arrayList2 = kTQyJgB;
            if (arrayList2 != null) {
                arrayList2.clear();
                Unit unit5 = Unit.INSTANCE;
            }
            int i10 = 0;
            this.viewAllClicked = false;
            RecyclerView recyclerView = this.lyt_bank_list;
            if (recyclerView != null) {
                recyclerView.removeAllViews();
                Unit unit6 = Unit.INSTANCE;
            }
            RelativeLayout relativeLayout = this.lyt_org_account;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
                Unit unit7 = Unit.INSTANCE;
            }
            if (TextUtils.isEmpty(this.refundAmount)) {
                TextView textView2 = this.tv_total_refund;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    Unit unit8 = Unit.INSTANCE;
                }
            } else {
                TextView textView3 = this.tv_total_refund;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                    Unit unit9 = Unit.INSTANCE;
                }
                try {
                    TextView textView4 = this.tv_total_refund;
                    if (textView4 != null) {
                        textView4.setText(this.refundAmount);
                        Unit unit10 = Unit.INSTANCE;
                    }
                } catch (Exception unused) {
                }
            }
            CJRWalletViewV8 walletView = cJRImpsRefundConsultViewV8.getWalletView();
            if (walletView != null) {
                ConstraintLayout constraintLayout = this.walletLayout;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                    Unit unit11 = Unit.INSTANCE;
                }
                View view2 = this.firstdivider;
                if (view2 != null) {
                    view2.setVisibility(0);
                    Unit unit12 = Unit.INSTANCE;
                }
                TextView textView5 = this.tv_wv_primarytext;
                if (textView5 != null) {
                    Context context = getContext();
                    textView5.setText(context != null ? context.getString(net.one97.paytm.recharge.Gyx10a.imps_refund_to, walletView.getDestinationText()) : null);
                    Unit unit13 = Unit.INSTANCE;
                }
                HashMap<String, String> maxRefundTime3 = walletView.getMaxRefundTime();
                if (TextUtils.isEmpty(maxRefundTime3 != null ? maxRefundTime3.get("value") : null)) {
                    TextView textView6 = this.tv_wv_secondarytext;
                    if (textView6 != null) {
                        ExtensionsKt.eszJ2B0a(textView6);
                        Unit unit14 = Unit.INSTANCE;
                    }
                } else {
                    HashMap<String, String> maxRefundTime4 = walletView.getMaxRefundTime();
                    String str = maxRefundTime4 != null ? maxRefundTime4.get("timeUnit") : null;
                    HashMap<String, String> maxRefundTime5 = walletView.getMaxRefundTime();
                    String strNyeBEo = nyeBEo(str, maxRefundTime5 != null ? maxRefundTime5.get("value") : null);
                    Context context2 = getContext();
                    if (context2 != null) {
                        int i11 = net.one97.paytm.recharge.Gyx10a.imps_refund_time_details;
                        HashMap<String, String> maxRefundTime6 = walletView.getMaxRefundTime();
                        string2 = context2.getString(i11, maxRefundTime6 != null ? maxRefundTime6.get("value") : null, strNyeBEo);
                    } else {
                        string2 = null;
                    }
                    TextView textView7 = this.tv_wv_secondarytext;
                    if (textView7 != null) {
                        ExtensionsKt.qLLw0g(textView7);
                        Unit unit15 = Unit.INSTANCE;
                    }
                    TextView textView8 = this.tv_wv_secondarytext;
                    if (textView8 != null) {
                        textView8.setText(string2);
                        Unit unit16 = Unit.INSTANCE;
                    }
                }
                HashMap<String, String> amount = walletView.getAmount();
                String str2 = StringsKt.equals(amount != null ? amount.get(PayUtility.CURRENCY) : null, "INR", true) ? "₹" : null;
                try {
                    HashMap<String, String> amount2 = walletView.getAmount();
                    String strMyMyVU = AL02fFI.myMyVU(amount2 != null ? amount2.get("value") : null);
                    TextView textView9 = this.tv_wv_amount;
                    if (textView9 != null) {
                        textView9.setText(str2 + strMyMyVU);
                        Unit unit17 = Unit.INSTANCE;
                    }
                } catch (Exception unused2) {
                    TextView textView10 = this.tv_wv_amount;
                    if (textView10 != null) {
                        HashMap<String, String> amount3 = walletView.getAmount();
                        textView10.setText(str2 + (amount3 != null ? amount3.get("value") : null));
                        Unit unit18 = Unit.INSTANCE;
                    }
                }
                Unit unit19 = Unit.INSTANCE;
            } else {
                ConstraintLayout constraintLayout2 = this.walletLayout;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(8);
                    Unit unit20 = Unit.INSTANCE;
                }
                View view3 = this.firstdivider;
                if (view3 != null) {
                    view3.setVisibility(8);
                    Unit unit21 = Unit.INSTANCE;
                }
                Unit unit22 = Unit.INSTANCE;
            }
            List<CJRRefundConsultViewV8> otherRefundConsultView = cJRImpsRefundConsultViewV8.getOtherRefundConsultView();
            if (otherRefundConsultView == null) {
                ConstraintLayout constraintLayout3 = this.instantrefundLayout;
                if (constraintLayout3 != null) {
                    ExtensionsKt.eszJ2B0a(constraintLayout3);
                    return;
                }
                return;
            }
            if (!otherRefundConsultView.isEmpty()) {
                Iterator<CJRRefundConsultViewV8> it3 = otherRefundConsultView.iterator();
                while (it3.hasNext()) {
                    CJRRefundConsultViewV8 next = it3.next();
                    if (next != null) {
                        if (Intrinsics.areEqual(next.getDestination(), p497q7.SFMiYa.TO_INSTANT_SOURCE)) {
                            ConstraintLayout constraintLayout4 = this.instantrefundLayout;
                            if (constraintLayout4 != null) {
                                ExtensionsKt.qLLw0g(constraintLayout4);
                                Unit unit23 = Unit.INSTANCE;
                            }
                            List<CJRRefundAllocatedInfoV8> refundAllocatedInfos = next.getRefundAllocatedInfos();
                            if (refundAllocatedInfos != null && refundAllocatedInfos.size() > 0) {
                                int i12 = i10;
                                CJRRefundAllocatedInfoV8 cJRRefundAllocatedInfoV8 = null;
                                for (Object obj : refundAllocatedInfos) {
                                    int i13 = i12 + 1;
                                    if (i12 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    CJRRefundAllocatedInfoV8 cJRRefundAllocatedInfoV9 = (CJRRefundAllocatedInfoV8) obj;
                                    if (next.getDisableReason() == null || StringsKt.equals(next.getDisableReason(), p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, z12)) {
                                        cJRImpsRefundConsultViewV8.setStatus(2);
                                        Unit unit24 = Unit.INSTANCE;
                                        if (TextUtils.isEmpty(cJRRefundAllocatedInfoV9 != null ? cJRRefundAllocatedInfoV9.getAssetId() : null)) {
                                            ArrayList arrayList3 = kTQyJgB;
                                            if (arrayList3 != null) {
                                                arrayList3.add(cJRRefundAllocatedInfoV9);
                                            }
                                        } else {
                                            cJRRefundAllocatedInfoV8 = cJRRefundAllocatedInfoV9;
                                        }
                                    } else if (StringsKt.equals(next.getDisableReason(), p497q7.SFMiYa.IMPS_ACCOUNT_NOT_EXIST, z12)) {
                                        if (cJRRefundAllocatedInfoV9 != null && (maxRefundTime2 = cJRRefundAllocatedInfoV9.getMaxRefundTime()) != null) {
                                            maxRefundTime2.put("value", "24");
                                        }
                                        if (cJRRefundAllocatedInfoV9 != null && (maxRefundTime = cJRRefundAllocatedInfoV9.getMaxRefundTime()) != null) {
                                            maxRefundTime.put("timeUnit", "Hrs");
                                        }
                                        if (cJRRefundAllocatedInfoV9 != null) {
                                            cJRRefundAllocatedInfoV9.setStatus(tsE7SX);
                                            Unit unit25 = Unit.INSTANCE;
                                        }
                                        ArrayList arrayList4 = kTQyJgB;
                                        if (arrayList4 != null) {
                                            arrayList4.add(cJRRefundAllocatedInfoV9);
                                        }
                                        cJRImpsRefundConsultViewV8.setStatus(Integer.valueOf(z12 ? 1 : 0));
                                        Unit unit26 = Unit.INSTANCE;
                                    }
                                    i12 = i13;
                                }
                                Unit unit27 = Unit.INSTANCE;
                                if (cJRRefundAllocatedInfoV8 != null && (arrayList = kTQyJgB) != null) {
                                    arrayList.add(i10, cJRRefundAllocatedInfoV8);
                                }
                            }
                        } else if (Intrinsics.areEqual(next.getDestination(), p497q7.SFMiYa.TO_SOURCE)) {
                            RelativeLayout relativeLayout2 = this.lyt_org_account;
                            if (relativeLayout2 != null) {
                                ExtensionsKt.qLLw0g(relativeLayout2);
                                Unit unit28 = Unit.INSTANCE;
                            }
                            List<CJRRefundAllocatedInfoV8> refundAllocatedInfos2 = next.getRefundAllocatedInfos();
                            List<CJRRefundAllocatedInfoV8> list5 = refundAllocatedInfos2;
                            if (list5 != null && !list5.isEmpty()) {
                                LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                                final int i14 = i10;
                                for (CJRRefundAllocatedInfoV8 cJRRefundAllocatedInfoV10 : refundAllocatedInfos2) {
                                    int i15 = i14 + 1;
                                    if (cJRRefundAllocatedInfoV10 == null) {
                                        z11 = z12 ? 1 : 0;
                                        it3 = it3;
                                    } else {
                                        String bankName = !TextUtils.isEmpty(cJRRefundAllocatedInfoV10.getBankName()) ? cJRRefundAllocatedInfoV10.getBankName() : "";
                                        if (!TextUtils.isEmpty(cJRRefundAllocatedInfoV10.getPayMethod())) {
                                            if (!TextUtils.isEmpty(bankName)) {
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append(bankName);
                                                sb2.append(" - ");
                                            }
                                            cJRRefundAllocatedInfoV10.getPayMethod();
                                        }
                                        String source_text = cJRRefundAllocatedInfoV10.getSource_text();
                                        Integer status = cJRImpsRefundConsultViewV8.getStatus();
                                        Boolean boolValueOf = status != null ? Boolean.valueOf(status.equals(Integer.valueOf(z12 ? 1 : 0))) : null;
                                        Intrinsics.checkNotNull(boolValueOf);
                                        if (boolValueOf.booleanValue()) {
                                            ArrayList arrayList5 = kTQyJgB;
                                            if (arrayList5 != null) {
                                                arrayList5.add(cJRRefundAllocatedInfoV10);
                                            }
                                            cJRRefundAllocatedInfoV10.setStatus(rNBr2J6);
                                            Unit unit29 = Unit.INSTANCE;
                                            RelativeLayout relativeLayout3 = this.lyt_org_account;
                                            if (relativeLayout3 != null) {
                                                ExtensionsKt.eszJ2B0a(relativeLayout3);
                                            }
                                            View view4 = this.seconddivider;
                                            if (view4 != null) {
                                                ExtensionsKt.eszJ2B0a(view4);
                                            }
                                            TextView textView11 = this.tv_add_account;
                                            if (textView11 != null) {
                                                ExtensionsKt.eszJ2B0a(textView11);
                                            }
                                            z11 = z12 ? 1 : 0;
                                            it3 = it3;
                                        } else {
                                            RelativeLayout relativeLayout4 = this.lyt_org_account;
                                            if (relativeLayout4 != null) {
                                                ExtensionsKt.qLLw0g(relativeLayout4);
                                                Unit unit30 = Unit.INSTANCE;
                                            }
                                            View view5 = this.seconddivider;
                                            if (view5 != null) {
                                                ExtensionsKt.qLLw0g(view5);
                                                Unit unit31 = Unit.INSTANCE;
                                            }
                                            TextView textView12 = this.tv_add_account;
                                            if (textView12 != null) {
                                                ExtensionsKt.qLLw0g(textView12);
                                                Unit unit32 = Unit.INSTANCE;
                                            }
                                            View viewInflate = layoutInflaterFrom.inflate(net.one97.paytm.recharge.SFMiYa.imps_org_payment_source_layout_v8, this.lyt_org_account, z12);
                                            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                            T t10 = viewInflate != null ? (RadioButton) viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.view_selector) : 0;
                                            objectRef.element = t10;
                                            z11 = z12 ? 1 : 0;
                                            if (t10 != 0 && (list2 = this.radioButtonList) != null) {
                                                list2.add(t10);
                                            }
                                            TextView textView13 = viewInflate != null ? (TextView) viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.tv_bank_details) : null;
                                            TextView textView14 = viewInflate != null ? (TextView) viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.tv_account_number) : null;
                                            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                                            objectRef2.element = viewInflate != null ? (TextView) viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.tv_os_refunddetail) : 0;
                                            TextView textView15 = viewInflate != null ? (TextView) viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.tv_primary_label) : null;
                                            T t11 = objectRef2.element;
                                            if (t11 != 0 && (list = this.textViewList) != null) {
                                                list.add(t11);
                                            }
                                            if (viewInflate != null) {
                                                view = viewInflate;
                                                view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.recharge.ordersummary.widget.N1vNRFSd
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view6) {
                                                        CJRInstantRefundWidget.c1pvtY(objectRef, this, cJRImpsRefundConsultViewV8, i14, objectRef2, view6);
                                                    }
                                                });
                                                Unit unit33 = Unit.INSTANCE;
                                            } else {
                                                view = viewInflate;
                                            }
                                            if (!TextUtils.isEmpty(
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r20v0 ??
                                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                                */
                                            /*
                                                Method dump skipped, instruction units count: 1547
                                                To view this dump change 'Code comments level' option to 'DEBUG'
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.recharge.ordersummary.widget.CJRInstantRefundWidget.n84TFkA9():void");
                                        }

                                        public final String nyeBEo(String refundUnit, String refundValue) {
                                            if (!TextUtils.isEmpty(refundUnit) && !TextUtils.isEmpty(refundValue) && refundUnit != null) {
                                                int iHashCode = refundUnit.hashCode();
                                                if (iHashCode != -2020697580) {
                                                    if (iHashCode != 67452) {
                                                        if (iHashCode == 2223588 && refundUnit.equals("HOUR")) {
                                                            Integer numValueOf = refundValue != null ? Integer.valueOf(Integer.parseInt(refundValue)) : null;
                                                            if (numValueOf != null && numValueOf.intValue() == 1) {
                                                                Context context = getContext();
                                                                if (context != null) {
                                                                    return context.getString(net.one97.paytm.recharge.Gyx10a.imps_hour);
                                                                }
                                                                return null;
                                                            }
                                                            Context context2 = getContext();
                                                            if (context2 != null) {
                                                                return context2.getString(net.one97.paytm.recharge.Gyx10a.imps_hours);
                                                            }
                                                            return null;
                                                        }
                                                    } else if (refundUnit.equals(p497q7.SFMiYa.DAY)) {
                                                        Integer numValueOf2 = refundValue != null ? Integer.valueOf(Integer.parseInt(refundValue)) : null;
                                                        if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                                                            Context context3 = getContext();
                                                            if (context3 != null) {
                                                                return context3.getString(net.one97.paytm.recharge.Gyx10a.imps_day);
                                                            }
                                                            return null;
                                                        }
                                                        Context context4 = getContext();
                                                        if (context4 != null) {
                                                            return context4.getString(net.one97.paytm.recharge.Gyx10a.imps_days);
                                                        }
                                                        return null;
                                                    }
                                                } else if (refundUnit.equals("MINUTE")) {
                                                    Integer numValueOf3 = refundValue != null ? Integer.valueOf(Integer.parseInt(refundValue)) : null;
                                                    if (numValueOf3 != null && numValueOf3.intValue() == 1) {
                                                        Context context5 = getContext();
                                                        if (context5 != null) {
                                                            return context5.getString(net.one97.paytm.recharge.Gyx10a.imps_minute);
                                                        }
                                                        return null;
                                                    }
                                                    Context context6 = getContext();
                                                    if (context6 != null) {
                                                        return context6.getString(net.one97.paytm.recharge.Gyx10a.imps_minutes);
                                                    }
                                                    return null;
                                                }
                                            }
                                            return "";
                                        }

                                        @Override // p298jm.AXWzg4r
                                        public void onActivityResult(int requestCode, int resultCode, Intent data) {
                                            if (requestCode == iAc5tE && resultCode == -1) {
                                                p298jm.VI3TfJlk vI3TfJlk = this.impsProgressListener;
                                                if (vI3TfJlk != null) {
                                                    vI3TfJlk.xnFvJEz();
                                                }
                                                p329km.W7Cnq5 w7Cnq5 = this.mPresenter;
                                                if (w7Cnq5 != null) {
                                                    jm.O5Z56VT6.MY3jR.eszJ2B0a(w7Cnq5, 0, null, 2, null);
                                                }
                                            }
                                        }

                                        public final void oyaOvpOs() {
                                            CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = this.refundModal;
                                            CJRRefundAllocatedInfoV8 locallySelectedRefundAccount = cJRImpsRefundConsultViewV8 != null ? cJRImpsRefundConsultViewV8.getLocallySelectedRefundAccount() : null;
                                            if (TextUtils.isEmpty(locallySelectedRefundAccount != null ? locallySelectedRefundAccount.getMAccountId() : null)) {
                                                return;
                                            }
                                            p298jm.VI3TfJlk vI3TfJlk = this.impsProgressListener;
                                            if (vI3TfJlk != null) {
                                                vI3TfJlk.xnFvJEz();
                                            }
                                            p329km.W7Cnq5 w7Cnq5 = this.mPresenter;
                                            if (w7Cnq5 != null) {
                                                w7Cnq5.aXYSYCVY(1, locallySelectedRefundAccount != null ? locallySelectedRefundAccount.getMAccountId() : null);
                                            }
                                        }

                                        @Override // p298jm.VI3TfJlk
                                        public void rezJjFJo(Boolean launchNewScreen) {
                                            gA0EO();
                                        }

                                        public final void rtsRj() {
                                            RecyclerView.GU39Hcg adapter;
                                            CJRRefundAllocatedInfoV8 orgSelectedRefundAccount;
                                            CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = this.refundModal;
                                            if (cJRImpsRefundConsultViewV8 != null && (orgSelectedRefundAccount = cJRImpsRefundConsultViewV8.getOrgSelectedRefundAccount()) != null) {
                                                orgSelectedRefundAccount.setAssetId(null);
                                            }
                                            RecyclerView recyclerView = this.rvPaymentDetails;
                                            if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
                                                return;
                                            }
                                            adapter.notifyDataSetChanged();
                                        }

                                        public final void setAddAccountText() {
                                            if (kTQyJgB.size() > 1) {
                                                this.viewAllClicked = false;
                                                TextView textView = this.tv_add_account;
                                                if (textView != null) {
                                                    Context context = getContext();
                                                    textView.setText(context != null ? context.getString(net.one97.paytm.recharge.Gyx10a.imps_view_all_linked_account) : null);
                                                }
                                                TextView textView2 = this.tv_add_account;
                                                if (textView2 != null) {
                                                    textView2.setTag(Integer.valueOf(mmRtg));
                                                    return;
                                                }
                                                return;
                                            }
                                            this.viewAllClicked = true;
                                            TextView textView3 = this.tv_add_account;
                                            if (textView3 != null) {
                                                Context context2 = getContext();
                                                textView3.setText(context2 != null ? context2.getString(net.one97.paytm.recharge.Gyx10a.imps_add_another_account) : null);
                                            }
                                            TextView textView4 = this.tv_add_account;
                                            if (textView4 != null) {
                                                textView4.setTag(Integer.valueOf(gWHlGdCk));
                                            }
                                        }

                                        public final void setCancelAppendString(String str) {
                                            this.cancelAppendString = str;
                                        }

                                        public final void setCloseWidgetListener(AAnYcst aAnYcst) {
                                            this.closeWidgetListener = aAnYcst;
                                        }

                                        public final void setErrorCode(String str) {
                                            this.errorCode = str;
                                        }

                                        public final void setFragment(Fragment fragment) {
                                            this.fragment = fragment;
                                        }

                                        public final void setImpsProgressListener(p298jm.VI3TfJlk vI3TfJlk) {
                                            this.impsProgressListener = vI3TfJlk;
                                        }

                                        public final void setInstantRefundModal(IJRPaytmDataModel iJRPaytmDataModel) {
                                            this.instantRefundModal = iJRPaytmDataModel;
                                        }

                                        public final void setParentRefreshListener(LNd998w lNd998w) {
                                            this.parentRefreshListener = lNd998w;
                                        }

                                        public final void setRefundAmount(String str) {
                                            this.refundAmount = str;
                                        }

                                        public final void setRvPaymentDetails(RecyclerView recyclerView) {
                                            this.rvPaymentDetails = recyclerView;
                                        }

                                        public final void wtGiK9b(CJRImpsRefundModel impsRefundModal) {
                                            CJRImpsRefundResultInfo mResultInfo;
                                            CJRImpsRefundResultInfo mResultInfo2;
                                            String resultStatus;
                                            CJRImpsRefundResultInfo mResultInfo3;
                                            String resultStatus2;
                                            Intrinsics.checkNotNullParameter(impsRefundModal, "impsRefundModal");
                                            CJRImpsRefundBodyModel body = impsRefundModal.getBody();
                                            String resultCodeId = null;
                                            Boolean boolValueOf = (body == null || (mResultInfo3 = body.getMResultInfo()) == null || (resultStatus2 = mResultInfo3.getResultStatus()) == null) ? null : Boolean.valueOf(StringsKt.equals(resultStatus2, "S", true));
                                            Intrinsics.checkNotNull(boolValueOf);
                                            if (boolValueOf.booleanValue()) {
                                                eImdmIyv(Boolean.TRUE);
                                                return;
                                            }
                                            CJRImpsRefundBodyModel body2 = impsRefundModal.getBody();
                                            Boolean boolValueOf2 = (body2 == null || (mResultInfo2 = body2.getMResultInfo()) == null || (resultStatus = mResultInfo2.getResultStatus()) == null) ? null : Boolean.valueOf(StringsKt.equals(resultStatus, "F", true));
                                            Intrinsics.checkNotNull(boolValueOf2);
                                            if (boolValueOf2.booleanValue()) {
                                                CJRImpsRefundBodyModel body3 = impsRefundModal.getBody();
                                                if (body3 != null && (mResultInfo = body3.getMResultInfo()) != null) {
                                                    resultCodeId = mResultInfo.getResultCodeId();
                                                }
                                                if (Intrinsics.areEqual(resultCodeId, "2003")) {
                                                    eImdmIyv(Boolean.TRUE);
                                                    return;
                                                }
                                                p298jm.VI3TfJlk vI3TfJlk = this.impsProgressListener;
                                                if (vI3TfJlk != null) {
                                                    vI3TfJlk.rezJjFJo(Boolean.FALSE);
                                                }
                                                rtsRj();
                                                ceTXybVl(resultCodeId);
                                            }
                                        }

                                        @Override // p298jm.VI3TfJlk
                                        public void xnFvJEz() {
                                            aVvcBYIN();
                                        }

                                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                         */
                                        public final void z3luKc() {
                                            CJROrderSummaryProductDetail productDetail;
                                            CJROrderSummaryProductDetail productDetail2;
                                            Integer status;
                                            ceTXybVl("");
                                            CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = this.refundModal;
                                            Long lValueOf = null;
                                            lValueOf = null;
                                            if (cJRImpsRefundConsultViewV8 != null && cJRImpsRefundConsultViewV8.getSelectedIndex() == -1) {
                                                Context context = getContext();
                                                String string = context != null ? context.getString(net.one97.paytm.recharge.Gyx10a.imps_no_bank_selected_error_msg) : null;
                                                Context context2 = getContext();
                                                ZQB7k.eszJ2B0a.z3luKc(getContext(), p451om.N1vNRFSd.UNDEFINED, p451om.MY3jR.OS_CTA_CANCEL, context2 != null ? context2.getString(net.one97.paytm.recharge.Gyx10a.error) : null, string);
                                                return;
                                            }
                                            if (!Intrinsics.areEqual(xDFeab8G, Boolean.TRUE)) {
                                                try {
                                                    CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV9 = this.refundModal;
                                                    CJROrderSummary orderSummary = cJRImpsRefundConsultViewV9 != null ? cJRImpsRefundConsultViewV9.getOrderSummary() : null;
                                                    Intrinsics.checkNotNull(orderSummary);
                                                    CJROrderedCart cJROrderedCart = orderSummary.getOrderedCartList().get(0);
                                                    if (cJROrderedCart != null && (productDetail = cJROrderedCart.getProductDetail()) != null) {
                                                        lValueOf = Long.valueOf(productDetail.getCategoryId());
                                                    }
                                                    Ql.AAnYcst.eszJ2B0a.rjljd6i(getContext(), AL02fFI.rJCQt16(String.valueOf(lValueOf)), "popup_procced_clicked", "original_payment_source");
                                                } catch (Throwable unused) {
                                                }
                                                eImdmIyv(Boolean.FALSE);
                                                return;
                                            }
                                            CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV10 = this.refundModal;
                                            Boolean boolValueOf = (cJRImpsRefundConsultViewV10 == null || (status = cJRImpsRefundConsultViewV10.getStatus()) == null) ? null : Boolean.valueOf(status.equals(1));
                                            Intrinsics.checkNotNull(boolValueOf);
                                            if (boolValueOf.booleanValue()) {
                                                View view = new View(getContext());
                                                view.setTag(Integer.valueOf(gWHlGdCk));
                                                fk0tr(view);
                                                return;
                                            }
                                            CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV11 = this.refundModal;
                                            CJROrderSummary orderSummary2 = cJRImpsRefundConsultViewV11 != null ? cJRImpsRefundConsultViewV11.getOrderSummary() : null;
                                            Intrinsics.checkNotNull(orderSummary2);
                                            CJROrderedCart cJROrderedCart2 = orderSummary2.getOrderedCartList().get(0);
                                            try {
                                                Ql.AAnYcst.eszJ2B0a.rjljd6i(getContext(), AL02fFI.rJCQt16(String.valueOf((cJROrderedCart2 == null || (productDetail2 = cJROrderedCart2.getProductDetail()) == null) ? null : Long.valueOf(productDetail2.getCategoryId()))), "popup_procced_clicked", "get_instant_refund");
                                            } catch (Throwable unused2) {
                                            }
                                            CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV12 = this.refundModal;
                                            CJRRefundAllocatedInfoV8 locallySelectedRefundAccount = cJRImpsRefundConsultViewV12 != null ? cJRImpsRefundConsultViewV12.getLocallySelectedRefundAccount() : null;
                                            if (locallySelectedRefundAccount == null) {
                                                eImdmIyv(Boolean.TRUE);
                                                return;
                                            }
                                            if (!TextUtils.isEmpty(locallySelectedRefundAccount.getAssetId())) {
                                                eImdmIyv(Boolean.TRUE);
                                                return;
                                            }
                                            CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV13 = this.refundModal;
                                            CJRRefundAllocatedInfoV8 orgSelectedRefundAccount = cJRImpsRefundConsultViewV13 != null ? cJRImpsRefundConsultViewV13.getOrgSelectedRefundAccount() : null;
                                            if (orgSelectedRefundAccount == null || TextUtils.isEmpty(orgSelectedRefundAccount.getAssetId())) {
                                                oyaOvpOs();
                                            } else {
                                                egsKh();
                                            }
                                        }
                                    }
