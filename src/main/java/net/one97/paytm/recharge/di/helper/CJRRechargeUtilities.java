package net.one97.paytm.recharge.di.helper;

import Ml.JQAVH;
import Ml.MY3jR;
import Pl.XbU7b;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.aa.AnumatiStartActivity;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.ErrorUtility;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.common.entity.CJRItem;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryPayment;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener;
import net.one97.paytm.nativesdk.common.listeners.NativeSDKListener;
import net.one97.paytm.nativesdk.orflow.interfaces.OnPromoActivityDestroyListener;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.ItX6BnZf;
import net.one97.paytm.recharge.common.utils.O0DWnU;
import net.one97.paytm.recharge.common.utils.QChIE25g;
import net.one97.paytm.recharge.common.utils.UvR31Td;
import net.one97.paytm.recharge.common.utils.VX4rr;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p269io.reactivex.rxjava3.subjects.RFQ3AA8;
import p298jm.N1vNRFSd;
import p451om.AAnYcst;
import p451om.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000î\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J'\u0010*\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u0004\u0018\u00010\u000b2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b0\u0010$J\u0015\u00101\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b3\u0010$J\u0015\u00106\u001a\u00020\u000e2\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107Jk\u0010D\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\b\u00108\u001a\u0004\u0018\u00010\u000b2\u0006\u0010:\u001a\u0002092\b\u0010;\u001a\u0004\u0018\u00010\u000b2\u0006\u0010=\u001a\u00020<2\u001e\u0010A\u001a\u001a\u0012\u0006\b\u0001\u0012\u00020?\u0018\u00010>j\f\u0012\u0006\b\u0001\u0012\u00020?\u0018\u0001`@2\u0006\u0010B\u001a\u00020\u00112\b\u0010C\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u000e¢\u0006\u0004\bF\u0010\u0003J)\u0010I\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0Gj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`H¢\u0006\u0004\bI\u0010JJ%\u0010O\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010L\u001a\u00020K2\u0006\u0010N\u001a\u00020M¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\bQ\u0010$J#\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010R2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\bS\u0010TJ\u0015\u0010V\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u000b¢\u0006\u0004\bV\u0010WJ]\u0010d\u001a\u0004\u0018\u00010c2\u0006\u0010\u0007\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010<2\u0006\u0010Z\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020<2\b\u0010\\\u001a\u0004\u0018\u00010\u000b2\u0006\u0010]\u001a\u00020\u000b2\u000e\u0010`\u001a\n\u0012\u0004\u0012\u00020_\u0018\u00010^2\b\u0010b\u001a\u0004\u0018\u00010a¢\u0006\u0004\bd\u0010eJ\r\u0010g\u001a\u00020f¢\u0006\u0004\bg\u0010hJ\u001d\u0010j\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010i\u001a\u00020\u000b¢\u0006\u0004\bj\u0010kJ\u001d\u0010m\u001a\u00020l2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u000b¢\u0006\u0004\bm\u0010nJ%\u0010q\u001a\u00020p2\u0006\u0010U\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010o\u001a\u00020l¢\u0006\u0004\bq\u0010rJ%\u0010v\u001a\u00020\u000e2\u0006\u0010s\u001a\u00020%2\u0006\u0010t\u001a\u00020p2\u0006\u0010u\u001a\u00020\u0011¢\u0006\u0004\bv\u0010wJ\u001f\u0010y\u001a\u00020\u000e2\u0006\u0010s\u001a\u00020%2\b\u0010x\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\by\u0010zJ)\u0010{\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0Gj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`H¢\u0006\u0004\b{\u0010JJ\u0015\u0010}\u001a\u00020\u000e2\u0006\u0010|\u001a\u00020\u000b¢\u0006\u0004\b}\u0010WJ\u001a\u0010\u0080\u0001\u001a\u00020\u000e2\b\u0010\u007f\u001a\u0004\u0018\u00010~¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u000f\u0010\u0082\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0082\u0001\u0010\u0003JB\u0010\u0087\u0001\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u000b2\u0007\u0010\u0085\u0001\u001a\u00020\u00112\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u000b¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0010\u0010\u0089\u0001\u001a\u00020\u000b¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001JM\u0010\u0092\u0001\u001a\u00020\u000e2\b\u0010s\u001a\u0004\u0018\u00010%2\u0011\u0010\u008d\u0001\u001a\f\u0018\u00010\u008b\u0001j\u0005\u0018\u0001`\u008c\u00012\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000b2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0007\u0010\u0091\u0001\u001a\u00020\u0011¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J>\u0010\u0096\u0001\u001a\u00020\u00112\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\f\u0010)\u001a\b0\u008b\u0001j\u0003`\u008c\u00012\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J+\u0010\u0099\u0001\u001a\u00020\u00112\b\u0010s\u001a\u0004\u0018\u00010\u00042\u0006\u0010)\u001a\u00020(2\u0007\u0010\u0098\u0001\u001a\u00020\u000b¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J;\u0010\u009b\u0001\u001a\u00020\u000e2\b\u0010s\u001a\u0004\u0018\u00010%2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000b2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001JD\u0010\u009b\u0001\u001a\u00020\u000e2\b\u0010s\u001a\u0004\u0018\u00010%2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000b2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\b\u0010)\u001a\u0004\u0018\u00010(2\u0007\u0010\u009d\u0001\u001a\u00020\u0011¢\u0006\u0006\b\u009b\u0001\u0010\u009e\u0001JK\u0010\u009b\u0001\u001a\u00020\u000e2\b\u0010s\u001a\u0004\u0018\u00010%2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000b2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0006\u0010)\u001a\u00020(2\u0007\u0010\u009d\u0001\u001a\u00020\u00112\u0007\u0010\u009f\u0001\u001a\u00020\u0011¢\u0006\u0006\b\u009b\u0001\u0010 \u0001JV\u0010\u009b\u0001\u001a\u00020\u000e2\b\u0010s\u001a\u0004\u0018\u00010%2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000b2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\b\u0010)\u001a\u0004\u0018\u00010(2\u0007\u0010\u009d\u0001\u001a\u00020\u00112\u0007\u0010\u009f\u0001\u001a\u00020\u00112\u0007\u0010¡\u0001\u001a\u00020<¢\u0006\u0006\b\u009b\u0001\u0010¢\u0001JT\u0010\u009b\u0001\u001a\u00020\u000e2\b\u0010s\u001a\u0004\u0018\u00010%2\u0007\u0010£\u0001\u001a\u00020f2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000b2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0006\u0010)\u001a\u00020(2\u0007\u0010\u009d\u0001\u001a\u00020\u00112\u0007\u0010\u009f\u0001\u001a\u00020\u0011¢\u0006\u0006\b\u009b\u0001\u0010¤\u0001J_\u0010\u009b\u0001\u001a\u00020\u000e2\b\u0010s\u001a\u0004\u0018\u00010%2\u0007\u0010£\u0001\u001a\u00020f2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000b2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\b\u0010)\u001a\u0004\u0018\u00010(2\u0007\u0010\u009d\u0001\u001a\u00020\u00112\u0007\u0010\u009f\u0001\u001a\u00020\u00112\u0007\u0010¡\u0001\u001a\u00020<¢\u0006\u0006\b\u009b\u0001\u0010¥\u0001J/\u0010©\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u00042\u0007\u0010§\u0001\u001a\u00020\u000b2\u0007\u0010¨\u0001\u001a\u00020\u000b¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0019\u0010¬\u0001\u001a\u00020\u000e2\u0007\u0010«\u0001\u001a\u00020\u0004¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001Jw\u0010»\u0001\u001a\f\u0012\u0005\u0012\u00030º\u0001\u0018\u00010¹\u00012\b\u0010¯\u0001\u001a\u00030®\u00012\u0006\u0010s\u001a\u00020X2\u0006\u0010-\u001a\u00020\u001d2\u0007\u0010°\u0001\u001a\u00020\u000b2\b\u0010²\u0001\u001a\u00030±\u00012\b\u0010o\u001a\u0004\u0018\u00010?2\u0007\u0010³\u0001\u001a\u00020c2\b\u0010µ\u0001\u001a\u00030´\u00012\b\u0010·\u0001\u001a\u00030¶\u00012\u0007\u0010¸\u0001\u001a\u00020\u0011¢\u0006\u0006\b»\u0001\u0010¼\u0001J<\u0010¿\u0001\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020%2\u000f\u0010½\u0001\u001a\n\u0012\u0005\u0012\u00030º\u00010¹\u00012\b\u0010µ\u0001\u001a\u00030´\u00012\u0007\u0010¾\u0001\u001a\u00020\u001d¢\u0006\u0006\b¿\u0001\u0010À\u0001J\"\u0010Á\u0001\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J0\u0010Å\u0001\u001a\u00020\u000e2\b\u0010s\u001a\u0004\u0018\u00010%2\b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\n\u0010Ä\u0001\u001a\u0005\u0018\u00010Ã\u0001¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J)\u0010È\u0001\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u000b2\u0007\u0010Ç\u0001\u001a\u00020l¢\u0006\u0006\bÈ\u0001\u0010É\u0001J\"\u0010Ì\u0001\u001a\u00020\u000e2\b\u0010Ë\u0001\u001a\u00030Ê\u00012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u0017\u0010Î\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0005\bÎ\u0001\u0010$J\u0010\u0010Ï\u0001\u001a\u00020\u000b¢\u0006\u0006\bÏ\u0001\u0010\u008a\u0001J!\u0010Ð\u0001\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\u0007\u0010¡\u0001\u001a\u00020<¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001JR\u0010Ú\u0001\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\t\u0010Ò\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010Ô\u0001\u001a\u00030Ó\u00012\u0007\u0010Õ\u0001\u001a\u00020\u000b2\u0007\u0010Ö\u0001\u001a\u00020\u000b2\u0007\u0010N\u001a\u00030×\u00012\b\u0010Ù\u0001\u001a\u00030Ø\u0001¢\u0006\u0006\bÚ\u0001\u0010Û\u0001J\u001a\u0010Ü\u0001\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J]\u0010\u0092\u0001\u001a\u00020\u000e2\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010s\u001a\u0004\u0018\u00010%2\u000b\b\u0002\u0010£\u0001\u001a\u0004\u0018\u00010f2\b\u0010)\u001a\u0004\u0018\u00010(2\t\b\u0002\u0010Þ\u0001\u001a\u00020\u00112\t\b\u0002\u0010¡\u0001\u001a\u00020<2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0092\u0001\u0010ß\u0001J!\u0010á\u0001\u001a\u00020\u000e2\u0006\u0010s\u001a\u00020\u00042\u0007\u0010N\u001a\u00030à\u0001¢\u0006\u0006\bá\u0001\u0010â\u0001J:\u0010ã\u0001\u001a\u00020\u000e2\u0006\u0010s\u001a\u00020%2\b\u0010[\u001a\u0004\u0018\u00010\u000b2\u0016\u0010i\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010R¢\u0006\u0006\bã\u0001\u0010ä\u0001J!\u0010æ\u0001\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020%2\u0007\u0010N\u001a\u00030å\u0001¢\u0006\u0006\bæ\u0001\u0010ç\u0001J\"\u0010ê\u0001\u001a\u00020\u000e2\u0007\u0010è\u0001\u001a\u00020p2\u0007\u0010é\u0001\u001a\u00020<¢\u0006\u0006\bê\u0001\u0010ë\u0001JV\u0010ð\u0001\u001a\u00020\u000e2\b\u0010Ô\u0001\u001a\u00030Ó\u00012\u0007\u0010Ò\u0001\u001a\u00020\u000b2\t\u0010ì\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010\\\u001a\u0004\u0018\u00010\u000b2\t\u0010í\u0001\u001a\u0004\u0018\u00010\u000b2\u0007\u0010é\u0001\u001a\u00020<2\b\u0010ï\u0001\u001a\u00030î\u0001¢\u0006\u0006\bð\u0001\u0010ñ\u0001J\u000f\u0010ò\u0001\u001a\u00020\u000e¢\u0006\u0005\bò\u0001\u0010\u0003J\u000f\u0010ó\u0001\u001a\u00020\u0011¢\u0006\u0005\bó\u0001\u0010\u0013R0\u0010õ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110ô\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001\"\u0006\bù\u0001\u0010ú\u0001¨\u0006û\u0001"}, d2 = {"Lnet/one97/paytm/recharge/di/helper/CJRRechargeUtilities;", "", "<init>", "()V", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "context", "Landroid/content/ContextWrapper;", "getRestringValue", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "", "simpleName", "activity_created", "", "dropBreadCrumb", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getPicassoIsInMemory", "()Z", "Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrderList;", "getFrequentOrderList", "()Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrderList;", "frequentOrderList", "setFrequentOrderList", "(Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrderList;)V", "", "getFrequentOrderListLastUpdatedTime", "()J", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;", "getRechargeHomePageTabs", "()Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;", "rechargeHomePageTabs", "setRechargeHomePageTabs", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;)V", "getSSOToken", "(Landroid/content/Context;)Ljava/lang/String;", "Landroid/app/Activity;", "mSelectCardActivity", "isSessionTimeOut", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "signOut", "(Landroid/app/Activity;ZLcom/paytm/network/model/NetworkCustomError;)V", "Lnet/one97/paytm/common/entity/CJRPGTokenList;", "response", "getPgToken", "(Lnet/one97/paytm/common/entity/CJRPGTokenList;)Ljava/lang/String;", "getWalletSSOToken", "getWalletTokenExpireTime", "(Landroid/content/Context;)J", "getResourceId", "LMl/JQAVH;", "ijrPaytmDataModelListener", "getWalletToken", "(LMl/JQAVH;)V", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "Lnet/one97/paytm/common/entity/IJRDataModel;", "dataModel", "parentActivity", "", "position", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/CJRItem;", "Lkotlin/collections/ArrayList;", "itemList", "isFromCatalog", "origin", "loadPage", "(Landroid/content/Context;Ljava/lang/String;Lnet/one97/paytm/common/entity/IJRDataModel;Ljava/lang/String;ILjava/util/ArrayList;ZLjava/lang/String;)V", "updateRecentHistory", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getCategoryIdUrl", "()Ljava/util/HashMap;", "Landroid/widget/LinearLayout;", "bottomTabsLinearLayout", "Landroid/view/View$OnClickListener;", "listener", "setupBottomTabs", "(Landroid/content/Context;Landroid/widget/LinearLayout;Landroid/view/View$OnClickListener;)V", "getCartID", "", "getHeader", "(Landroid/content/Context;)Ljava/util/Map;", "url", "openDetailPage", "(Ljava/lang/String;)V", "Landroidx/fragment/app/FragmentActivity;", SDKConstants.OFFER_ID, SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "categoryId", "orderId", TxnTagBottomSheetV3.TRANSACTION_TYPE, "", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryPayment;", "paymentInfoList", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "floatingBarWidgetView", "Landroid/view/View;", "getPostTxnCashBackView", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lnet/one97/storefront/widgets/blueprints/SFWidget;)Landroid/view/View;", "Landroidx/fragment/app/Fragment;", "getFJRGoldSubscriptionListFragment", "()Landroidx/fragment/app/Fragment;", "deeplink", "checkDeepLinking", "(Landroid/content/Context;Ljava/lang/String;)V", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", "getDeepLinkDataItem", "(Landroid/content/Context;Ljava/lang/String;)Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", TooltipItemAddressModel.TYPE_ITEM, "Landroid/content/Intent;", "getIntent", "(Ljava/lang/String;Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;)Landroid/content/Intent;", "activity", AnumatiStartActivity.RESULT_INTENT, "boolean", "startBCLLSuccessBookingActivity", "(Landroid/app/Activity;Landroid/content/Intent;Z)V", "id", "openHoHoPaymentSuccessActivity", "(Landroid/app/Activity;Ljava/lang/String;)V", "getCategoryIdUrlType", "message", "debugLog", "", "e", "debugLogExceptions", "(Ljava/lang/Throwable;)V", "clearRiskData", "rechargedUserName", SFMiYa.FAV_RECHARGE_NUMBER, "otpReadFlag", "txnType", "setRiskExtendedInfo", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getRiskJsonData", "()Ljava/lang/String;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error1", "targetClassName", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "isPreProcess", "handleError", "(Landroid/app/Activity;Ljava/lang/Exception;Ljava/lang/String;Landroid/os/Bundle;Z)V", Item.KEY_TAG, "extra", "checkErrorCode", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/Exception;Ljava/lang/Object;)Z", "mailId", "reportError", "(Landroid/content/Context;Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/String;)Z", "showSessionTimeoutAlert", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Lcom/paytm/network/model/NetworkCustomError;)V", "finishCurrent", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Lcom/paytm/network/model/NetworkCustomError;Z)V", "startForResult", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Lcom/paytm/network/model/NetworkCustomError;ZZ)V", "reqCode", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Lcom/paytm/network/model/NetworkCustomError;ZZI)V", "fragment", "(Landroid/app/Activity;Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/os/Bundle;Lcom/paytm/network/model/NetworkCustomError;ZZ)V", "(Landroid/app/Activity;Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/os/Bundle;Lcom/paytm/network/model/NetworkCustomError;ZZI)V", "applicationContext", "prevPage", "currentPage", "postRequestBodyForV2", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "mContext", "startHelpAndSupport", "(Landroid/content/Context;)V", "Ljm/AAnYcst;", "clickListener", "GAKey", "Landroidx/recyclerview/widget/RecyclerView;", "fixedInfiniteGridHeader", "infiniteTabBorder", "Ljm/N1vNRFSd;", "dataPopulatedListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaHandlerListener", "isVerticalOrientation", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "getHomeFragmentWidgetAdapter", "(Ljm/AAnYcst;Landroidx/fragment/app/FragmentActivity;Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;Ljava/lang/String;Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/paytm/common/entity/CJRItem;Landroid/view/View;Ljm/N1vNRFSd;Lnet/one97/storefront/listeners/IGAHandlerListener;Z)Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "adapter", "newResponse", "updateStoreFrontResponseData", "(Landroid/app/Activity;Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;Ljm/N1vNRFSd;Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;)V", "getCstOrderIssueIntent", "(Landroid/content/Context;Landroid/os/Bundle;)V", "Lnet/one97/paytm/DuA2vx;", "progressBarHandler", "getUpdatedCstOrderIssueIntent", "(Landroid/app/Activity;Landroid/os/Bundle;Lnet/one97/paytm/DuA2vx;)V", "searchItem", "launchDeeplink", "(Landroid/content/Context;Ljava/lang/String;Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;)V", "Lom/AAnYcst;", "t", "sendEventToPaytmAnalytics", "(Lom/AAnYcst;Landroid/content/Context;)V", "getStoreFrontAdApiBody", "getBankAuthPasscodeRSA", "openIFSCCodeActivity", "(Landroid/content/Context;I)V", "mid", "", "amount", "promoSearchApiResponse", "reqUrl", "Lnet/one97/paytm/nativesdk/app/VerifyPromoCallbackListener;", "Lnet/one97/paytm/nativesdk/orflow/interfaces/OnPromoActivityDestroyListener;", "destroyListener", "openPromoSelectionScreen", "(Landroid/content/Context;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/app/VerifyPromoCallbackListener;Lnet/one97/paytm/nativesdk/orflow/interfaces/OnPromoActivityDestroyListener;)V", "isAuthError", "(Lcom/paytm/network/model/NetworkCustomError;)Z", "showDialog", "(Ljava/lang/String;Landroid/app/Activity;Landroidx/fragment/app/Fragment;Lcom/paytm/network/model/NetworkCustomError;ZILjava/lang/Object;)V", "LMl/MY3jR;", "fetchWalletToken", "(Landroid/content/Context;LMl/MY3jR;)V", "launchDeeplinkOnRecreate", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;)V", "Lnet/one97/paytm/nativesdk/common/listeners/NativeSDKListener;", "initializeNativeSdkHelper", "(Landroid/app/Activity;Lnet/one97/paytm/nativesdk/common/listeners/NativeSDKListener;)V", SDKConstants.PUSH_FROM_INTENT, "peekHeight", "initiateTransaction", "(Landroid/content/Intent;I)V", "paymentInstruments", "txnToken", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "pRechargeCart", "updateTransactionData", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILnet/one97/paytm/common/entity/CJRRechargeCart;)V", "clearNativeSdkHelper", "isBuildTypeStaging", "Lio/reactivex/rxjava3/subjects/RFQ3AA8;", "gtmContainerInitializationObservable", "Lio/reactivex/rxjava3/subjects/RFQ3AA8;", "getGtmContainerInitializationObservable", "()Lio/reactivex/rxjava3/subjects/RFQ3AA8;", "setGtmContainerInitializationObservable", "(Lio/reactivex/rxjava3/subjects/RFQ3AA8;)V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRRechargeUtilities {
    public static final CJRRechargeUtilities INSTANCE = new CJRRechargeUtilities();
    private static RFQ3AA8 gtmContainerInitializationObservable;

    static {
        RFQ3AA8 rfq3aa8SMxPLer = RFQ3AA8.sMxPLer();
        Intrinsics.checkNotNullExpressionValue(rfq3aa8SMxPLer, "create(...)");
        gtmContainerInitializationObservable = rfq3aa8SMxPLer;
    }

    private CJRRechargeUtilities() {
    }

    public static /* synthetic */ void handleError$default(CJRRechargeUtilities cJRRechargeUtilities, String str, Activity activity, Fragment fragment, NetworkCustomError networkCustomError, boolean z10, int i10, Object obj, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            fragment = null;
        }
        Fragment fragment2 = fragment;
        if ((i11 & 16) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i11 & 32) != 0) {
            i10 = 3;
        }
        cJRRechargeUtilities.handleError(str, activity, fragment2, networkCustomError, z11, i10, obj);
    }

    public final void checkDeepLinking(Context context, String deeplink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        XbU7b.eszJ2B0a.ivfTYNl().checkDeepLinking(context, deeplink);
    }

    public final boolean checkErrorCode(String tag, Context context, Exception error, Object extra) {
        Intrinsics.checkNotNullParameter(error, "error");
        boolean zCheckErrorCode = XbU7b.eszJ2B0a.ivfTYNl().checkErrorCode(context, error);
        if (zCheckErrorCode && (extra instanceof AAnYcst)) {
            ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) extra);
        }
        return zCheckErrorCode;
    }

    public final void clearNativeSdkHelper() {
        XbU7b.eszJ2B0a.ivfTYNl().clearNativeSdkHelper();
    }

    public final void clearRiskData() {
        XbU7b.eszJ2B0a.ivfTYNl().clearRiskData();
    }

    public final void debugLog(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        p481pm.AAnYcst.eszJ2B0a.dUI84(message);
    }

    public final void debugLogExceptions(Throwable e10) {
        p481pm.AAnYcst.eszJ2B0a.oZ7qYn(e10);
    }

    public final void dropBreadCrumb(String simpleName, String activity_created) {
        Intrinsics.checkNotNullParameter(simpleName, "simpleName");
        Intrinsics.checkNotNullParameter(activity_created, "activity_created");
        XbU7b.eszJ2B0a.ivfTYNl().dropBreadCrumb(simpleName, activity_created);
    }

    public final void fetchWalletToken(Context activity, MY3jR listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        XbU7b.eszJ2B0a.ivfTYNl().fetchWalletToken(activity, listener);
    }

    public final Context getApplicationContext() {
        return XbU7b.eszJ2B0a.ivfTYNl().getApplicationContext();
    }

    public final String getBankAuthPasscodeRSA() {
        return XbU7b.eszJ2B0a.ivfTYNl().getBankAuthPasscodeRSA();
    }

    public final String getCartID(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.ivfTYNl().getCartID(context);
    }

    public final HashMap<String, String> getCategoryIdUrl() {
        return XbU7b.eszJ2B0a.ivfTYNl().getCategoryIdUrl();
    }

    public final HashMap<String, String> getCategoryIdUrlType() {
        return XbU7b.eszJ2B0a.ivfTYNl().getCategoryIdUrlType();
    }

    public final void getCstOrderIssueIntent(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        XbU7b.eszJ2B0a.ivfTYNl().getCstOrderIssueIntent(context, bundle);
    }

    public final CJRHomePageItem getDeepLinkDataItem(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return XbU7b.eszJ2B0a.ivfTYNl().getDeepLinkDataItem(context, url);
    }

    public final Fragment getFJRGoldSubscriptionListFragment() {
        return XbU7b.eszJ2B0a.ivfTYNl().getFJRGoldSubscriptionListFragment();
    }

    public final CJRFrequentOrderList getFrequentOrderList() {
        return XbU7b.eszJ2B0a.ivfTYNl().getFrequentOrderList();
    }

    public final long getFrequentOrderListLastUpdatedTime() {
        return XbU7b.eszJ2B0a.ivfTYNl().getFrequentOrderListLastUpdatedTime();
    }

    public final RFQ3AA8 getGtmContainerInitializationObservable() {
        return gtmContainerInitializationObservable;
    }

    public final Map<String, String> getHeader(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.ivfTYNl().getHeader(context);
    }

    public final RecyclerView.GU39Hcg getHomeFragmentWidgetAdapter(p298jm.AAnYcst clickListener, FragmentActivity activity, CJRHomePageV2 response, String GAKey, RecyclerView fixedInfiniteGridHeader, CJRItem item, View infiniteTabBorder, N1vNRFSd dataPopulatedListener, IGAHandlerListener gaHandlerListener, boolean isVerticalOrientation) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(GAKey, "GAKey");
        Intrinsics.checkNotNullParameter(fixedInfiniteGridHeader, "fixedInfiniteGridHeader");
        Intrinsics.checkNotNullParameter(infiniteTabBorder, "infiniteTabBorder");
        Intrinsics.checkNotNullParameter(dataPopulatedListener, "dataPopulatedListener");
        Intrinsics.checkNotNullParameter(gaHandlerListener, "gaHandlerListener");
        return XbU7b.eszJ2B0a.ivfTYNl().getHomeFragmentWidgetAdapter(clickListener, activity, response, GAKey, fixedInfiniteGridHeader, item, infiniteTabBorder, dataPopulatedListener, gaHandlerListener, isVerticalOrientation);
    }

    public final Intent getIntent(String url, Context context, CJRHomePageItem item) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        return XbU7b.eszJ2B0a.ivfTYNl().getIntent(url, context, item);
    }

    public final String getPgToken(CJRPGTokenList response) {
        return XbU7b.eszJ2B0a.ivfTYNl().getPgToken(response);
    }

    public final boolean getPicassoIsInMemory() {
        return XbU7b.eszJ2B0a.ivfTYNl().getPicassoIsInMemory();
    }

    public final View getPostTxnCashBackView(FragmentActivity context, Integer offerId, String verticalId, int categoryId, String orderId, String transactionType, List<? extends CJROrderSummaryPayment> paymentInfoList, SFWidget floatingBarWidgetView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(transactionType, "transactionType");
        return XbU7b.eszJ2B0a.ivfTYNl().getPostTxnCashBackView(context, offerId, verticalId, categoryId, orderId, transactionType, paymentInfoList, floatingBarWidgetView);
    }

    public final CJRHomePageV2 getRechargeHomePageTabs() {
        return XbU7b.eszJ2B0a.ivfTYNl().getRechargeHomePageTabs();
    }

    public final String getResourceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.ivfTYNl().getResourceId(context);
    }

    public final ContextWrapper getRestringValue(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.ivfTYNl().getWrapedContextWithRestring(context);
    }

    public final String getRiskJsonData() {
        return XbU7b.eszJ2B0a.ivfTYNl().getRistJsonData();
    }

    public final String getSSOToken(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String sSOToken = XbU7b.eszJ2B0a.ivfTYNl().getSSOToken(context);
        return sSOToken == null ? "" : sSOToken;
    }

    public final String getStoreFrontAdApiBody(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.ivfTYNl().getStoreFrontAdApiBody(context);
    }

    public final void getUpdatedCstOrderIssueIntent(Activity activity, Bundle bundle, DuA2vx progressBarHandler) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        XbU7b.eszJ2B0a.ivfTYNl().getUpdatedCstOrderIssueIntent(activity, bundle, progressBarHandler);
    }

    public final String getWalletSSOToken(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.ivfTYNl().getWalletSSOToken(context);
    }

    public final void getWalletToken(JQAVH ijrPaytmDataModelListener) {
        Intrinsics.checkNotNullParameter(ijrPaytmDataModelListener, "ijrPaytmDataModelListener");
        if (getApplicationContext() != null) {
            Pl.N1vNRFSd n1vNRFSdIvfTYNl = XbU7b.eszJ2B0a.ivfTYNl();
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            n1vNRFSdIvfTYNl.fetchWalletToken(applicationContext, new MY3jR(ijrPaytmDataModelListener, SFMiYa.KEY_WALLET_TOKEN));
        }
    }

    public final long getWalletTokenExpireTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.ivfTYNl().getWalletTokenExpireTime(context);
    }

    public final void handleError(Activity activity, Exception error1, String targetClassName, Bundle bundle, boolean isPreProcess) {
        XbU7b.eszJ2B0a.ivfTYNl().handleError(activity, error1, targetClassName, bundle, isPreProcess);
    }

    public final void initializeNativeSdkHelper(Activity context, NativeSDKListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        XbU7b.eszJ2B0a.ivfTYNl().initializeNativeSdkHelper(context, listener);
    }

    public final void initiateTransaction(Intent intent, int peekHeight) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        XbU7b.eszJ2B0a.ivfTYNl().initiateTransaction(intent, peekHeight);
    }

    public final boolean isAuthError(NetworkCustomError error) {
        if (error == null) {
            return false;
        }
        int statusCode = error.getStatusCode();
        return statusCode == 401 || statusCode == 403 || statusCode == 410;
    }

    public final boolean isBuildTypeStaging() {
        return XbU7b.eszJ2B0a.ivfTYNl().isBuildTypeStaging();
    }

    public final void launchDeeplink(Context context, String url, CJRHomePageItem searchItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(searchItem, "searchItem");
        if (!StringsKt.contains$default((CharSequence) url, (CharSequence) "update_recent", false, 2, (Object) null)) {
            try {
                Pl.N1vNRFSd n1vNRFSdIvfTYNl = XbU7b.eszJ2B0a.ivfTYNl();
                String string = Uri.parse(url).buildUpon().appendQueryParameter("update_recent", "0").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                n1vNRFSdIvfTYNl.launchDeelink(context, string, searchItem);
                return;
            } catch (Throwable unused) {
            }
        }
        XbU7b.eszJ2B0a.ivfTYNl().launchDeelink(context, url, searchItem);
    }

    public final void launchDeeplinkOnRecreate(Activity activity, String categoryId, Map<String, String> deeplink) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        p481pm.AAnYcst.eszJ2B0a.dUI84("Deeplink fired onReCreate");
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        Rl.AAnYcst aAnYcstOyaOvpOs = gTMLoader.oyaOvpOs();
        String dataUrlForCategoryId = aAnYcstOyaOvpOs != null ? aAnYcstOyaOvpOs.getDataUrlForCategoryId(categoryId) : null;
        if (dataUrlForCategoryId == null) {
            ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
            dataUrlForCategoryId = itX6BnZf.zDWsfFRp().containsKey(categoryId) ? (String) itX6BnZf.zDWsfFRp().get(categoryId) : null;
        }
        Rl.AAnYcst aAnYcstOyaOvpOs2 = gTMLoader.oyaOvpOs();
        String urlTypeForCategoryId = aAnYcstOyaOvpOs2 != null ? aAnYcstOyaOvpOs2.getUrlTypeForCategoryId(categoryId) : null;
        if (urlTypeForCategoryId == null) {
            ItX6BnZf itX6BnZf2 = ItX6BnZf.eszJ2B0a;
            if (itX6BnZf2.ivfTYNl().containsKey(categoryId)) {
                urlTypeForCategoryId = (String) itX6BnZf2.ivfTYNl().get(categoryId);
                str = urlTypeForCategoryId;
            } else {
                str = null;
            }
        } else {
            str = urlTypeForCategoryId;
        }
        if (TextUtils.isEmpty(dataUrlForCategoryId) || TextUtils.isEmpty(str)) {
            AL02fFI.fk0tr(null, true, activity);
            return;
        }
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        StringBuilder sb2 = new StringBuilder("paytmmp://" + str + SFMiYa.DEEPLINK_APPEND_URL + dataUrlForCategoryId);
        if (deeplink != null) {
            for (Map.Entry<String, String> entry : deeplink.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(value)) {
                    sb2.append("&" + key + SFMiYa.EQUAL_TO + value);
                }
            }
        }
        cJRHomePageItem.setUrlType(str);
        cJRHomePageItem.setUrl(new String(sb2));
        try {
            CJRRechargeUtilities cJRRechargeUtilities = INSTANCE;
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            cJRRechargeUtilities.loadPage(applicationContext, str, cJRHomePageItem, null, 0, null, false, null);
        } catch (Exception e10) {
            INSTANCE.debugLog("Unable to handle activity-recreate : " + e10.getMessage());
            AL02fFI.fk0tr(null, true, activity);
        }
    }

    public final void loadPage(Context context, String urlType, IJRDataModel dataModel, String parentActivity, int position, ArrayList<? extends CJRItem> itemList, boolean isFromCatalog, String origin) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        XbU7b.eszJ2B0a.ivfTYNl().loadPage(context, urlType, dataModel, parentActivity, position, itemList, isFromCatalog, origin);
    }

    public final void openDetailPage(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        XbU7b.eszJ2B0a.ivfTYNl().openDetailPage(url);
    }

    public final void openHoHoPaymentSuccessActivity(Activity activity, String id2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        XbU7b.eszJ2B0a.ivfTYNl().openHoHoPaymentSuccessActivity(activity, id2);
    }

    public final void openIFSCCodeActivity(Context context, int reqCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        XbU7b.eszJ2B0a.ivfTYNl().openIFSCCodeActivity(context, reqCode);
    }

    public final void openPromoSelectionScreen(Context context, String mid, double amount, String promoSearchApiResponse, String reqUrl, VerifyPromoCallbackListener listener, OnPromoActivityDestroyListener destroyListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(promoSearchApiResponse, "promoSearchApiResponse");
        Intrinsics.checkNotNullParameter(reqUrl, "reqUrl");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(destroyListener, "destroyListener");
        XbU7b.eszJ2B0a.ivfTYNl().openPromoSelectionScreen(context, mid, amount, promoSearchApiResponse, reqUrl, listener, destroyListener);
    }

    public final String postRequestBodyForV2(Context applicationContext, String prevPage, String currentPage) {
        Intrinsics.checkNotNullParameter(prevPage, "prevPage");
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        return XbU7b.eszJ2B0a.ivfTYNl().postRequestBodyForV2(applicationContext, prevPage, currentPage);
    }

    public final boolean reportError(Context activity, NetworkCustomError error, String mailId) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(mailId, "mailId");
        return XbU7b.eszJ2B0a.ivfTYNl().reportError(activity, error, mailId);
    }

    public final void sendEventToPaytmAnalytics(AAnYcst t10, Context context) {
        LNd998w lNd998wRjljd6i;
        Intrinsics.checkNotNullParameter(t10, "t");
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998wRjljd6i2 = t10.rjljd6i();
        if (Intrinsics.areEqual("NO_CONNECTION", lNd998wRjljd6i2 != null ? lNd998wRjljd6i2.ivfTYNl() : null)) {
            return;
        }
        if (t10.qLLw0g() != null) {
            LNd998w lNd998wRjljd6i3 = t10.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.rjljd6i((Stack) t10.zDWsfFRp().get(t10.qLLw0g()));
            }
        } else {
            LNd998w lNd998wRjljd6i4 = t10.rjljd6i();
            if (lNd998wRjljd6i4 != null) {
                lNd998wRjljd6i4.rjljd6i(null);
            }
        }
        LNd998w lNd998wRjljd6i5 = t10.rjljd6i();
        if (TextUtils.isEmpty(lNd998wRjljd6i5 != null ? lNd998wRjljd6i5.osx7Pl0E() : null) && (lNd998wRjljd6i = t10.rjljd6i()) != null) {
            lNd998wRjljd6i.uTIfLNK0(null);
        }
        LNd998w lNd998wRjljd6i6 = t10.rjljd6i();
        if (Intrinsics.areEqual(ErrorUtility.AUTH, lNd998wRjljd6i6 != null ? lNd998wRjljd6i6.ivfTYNl() : null)) {
            LNd998w lNd998wRjljd6i7 = t10.rjljd6i();
            if (lNd998wRjljd6i7 != null) {
                lNd998wRjljd6i7.qLLw0g(null);
            }
            LNd998w lNd998wRjljd6i8 = t10.rjljd6i();
            if (lNd998wRjljd6i8 != null) {
                lNd998wRjljd6i8.uTIfLNK0(null);
            }
        }
        try {
            String strOsx7Pl0E = t10.osx7Pl0E();
            if (strOsx7Pl0E != null) {
                Integer.parseInt(strOsx7Pl0E);
            }
        } catch (Exception unused) {
            t10.rJCQt16(null);
        }
        XbU7b.eszJ2B0a.ivfTYNl().sendEventToPaytmAnalytics(t10, context);
    }

    public final void setFrequentOrderList(CJRFrequentOrderList frequentOrderList) {
        Intrinsics.checkNotNullParameter(frequentOrderList, "frequentOrderList");
        XbU7b.eszJ2B0a.ivfTYNl().setFrequentOrderList(frequentOrderList);
    }

    public final void setGtmContainerInitializationObservable(RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        gtmContainerInitializationObservable = rfq3aa8;
    }

    public final void setRechargeHomePageTabs(CJRHomePageV2 rechargeHomePageTabs) {
        Intrinsics.checkNotNullParameter(rechargeHomePageTabs, "rechargeHomePageTabs");
        XbU7b.eszJ2B0a.ivfTYNl().setRechargeHomePageTabs(rechargeHomePageTabs);
    }

    public final void setRiskExtendedInfo(Context context, String rechargedUserName, String rechargeNumber, boolean otpReadFlag, String txnType) {
        Intrinsics.checkNotNullParameter(context, "context");
        XbU7b.eszJ2B0a.ivfTYNl().setRiskExtendedInfo(context, rechargedUserName, rechargeNumber, otpReadFlag, txnType);
    }

    public final void setupBottomTabs(Context context, LinearLayout bottomTabsLinearLayout, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bottomTabsLinearLayout, "bottomTabsLinearLayout");
        Intrinsics.checkNotNullParameter(listener, "listener");
        XbU7b.eszJ2B0a.ivfTYNl().setupBottomTabs(context, bottomTabsLinearLayout, listener);
    }

    public final void showSessionTimeoutAlert(Activity activity, String targetClassName, Bundle bundle, NetworkCustomError error) {
        XbU7b.eszJ2B0a.ivfTYNl().showSessionTimeoutAlert(activity, targetClassName, bundle, error);
    }

    public final void signOut(Activity mSelectCardActivity, boolean isSessionTimeOut, NetworkCustomError error) {
        Intrinsics.checkNotNullParameter(mSelectCardActivity, "mSelectCardActivity");
        XbU7b.eszJ2B0a.ivfTYNl().signOut(mSelectCardActivity, isSessionTimeOut, error);
    }

    public final void startBCLLSuccessBookingActivity(Activity activity, Intent resultIntent, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
        XbU7b.eszJ2B0a.ivfTYNl().startBCLLSuccessBookingActivity(activity, resultIntent, z10);
    }

    public final void startHelpAndSupport(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        XbU7b.eszJ2B0a.ivfTYNl().startHelpAndSupport(mContext);
    }

    public final void updateRecentHistory() {
        XbU7b.eszJ2B0a.ivfTYNl().updateRecentHistory();
    }

    public final void updateTransactionData(double amount, String mid, String paymentInstruments, String orderId, String txnToken, int peekHeight, CJRRechargeCart pRechargeCart) {
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(pRechargeCart, "pRechargeCart");
        XbU7b.eszJ2B0a.ivfTYNl().updateTransactionData(amount, mid, paymentInstruments, orderId, txnToken, peekHeight, pRechargeCart);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:136:0x0261  */
    /* JADX WARN: Code duplicated, block: B:138:0x027e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x0280  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x017b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0181  */
    /* JADX WARN: Code duplicated, block: B:90:0x0185  */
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
    public final void handleError(String tag, Activity activity, Fragment fragment, NetworkCustomError error, boolean showDialog, int reqCode, Object extra) {
        StringBuilder sbOsx7Pl0E;
        boolean z10;
        AAnYcst aAnYcst;
        String string;
        LNd998w lNd998wRjljd6i;
        LNd998w lNd998wRjljd6i2;
        AAnYcst aAnYcst2;
        AAnYcst aAnYcst3;
        AAnYcst aAnYcst4;
        if (activity == null) {
            if (extra instanceof AAnYcst) {
                ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) extra);
                return;
            }
            return;
        }
        if (!(error instanceof net.one97.paytm.recharge.common.utils.RFQ3AA8)) {
            p451om.MY3jR mY3jREszJ2B0a = null;
            p451om.MY3jR mY3jREszJ2B0a2 = null;
            p451om.MY3jR mY3jREszJ2B0a3 = null;
            p451om.MY3jR mY3jREszJ2B0a4 = null;
            if (NetworkCustomError.ErrorType.AuthFailureError != (error != null ? error.getErrorType() : null) && !isAuthError(error) && !(error instanceof VX4rr)) {
                if (error instanceof QChIE25g) {
                    boolean z11 = extra instanceof AAnYcst;
                    if (z11) {
                        AAnYcst aAnYcst5 = (AAnYcst) extra;
                        aAnYcst5.rtsRj(p451om.N1vNRFSd.INVALID_URL);
                        LNd998w lNd998wRjljd6i3 = aAnYcst5.rjljd6i();
                        if (lNd998wRjljd6i3 != null) {
                            lNd998wRjljd6i3.q1ORKN(lkIInf.QlmQl);
                        }
                        p451om.MY3jR.C2145MY3jR c2145MY3jR = p451om.MY3jR.Companion;
                        LNd998w lNd998wRjljd6i4 = aAnYcst5.rjljd6i();
                        mY3jREszJ2B0a2 = c2145MY3jR.eszJ2B0a(lNd998wRjljd6i4 != null ? lNd998wRjljd6i4.zDWsfFRp() : null, p451om.MY3jR.UNDEFINED);
                        aAnYcst4 = aAnYcst5;
                    } else {
                        aAnYcst4 = null;
                    }
                    String string2 = activity.getResources().getString(Gyx10a.msg_invalid_url);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    if (showDialog) {
                        ZQB7k.d3penA(ZQB7k.eszJ2B0a, activity, p451om.N1vNRFSd.INVALID_URL, mY3jREszJ2B0a2, activity.getResources().getString(Gyx10a.error), string2, false, null, null, null, aAnYcst4, false, 1504, null);
                        return;
                    } else {
                        if (z11) {
                            ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) extra);
                            return;
                        }
                        return;
                    }
                }
                if (error instanceof p481pm.LNd998w) {
                    boolean z12 = extra instanceof AAnYcst;
                    if (z12) {
                        AAnYcst aAnYcst6 = (AAnYcst) extra;
                        aAnYcst6.rtsRj(p451om.N1vNRFSd.NO_CONNECTION);
                        LNd998w lNd998wRjljd6i5 = aAnYcst6.rjljd6i();
                        if (lNd998wRjljd6i5 != null) {
                            lNd998wRjljd6i5.q1ORKN("NO_CONNECTION");
                        }
                        p451om.MY3jR.C2145MY3jR c2145MY3jR2 = p451om.MY3jR.Companion;
                        LNd998w lNd998wRjljd6i6 = aAnYcst6.rjljd6i();
                        mY3jREszJ2B0a3 = c2145MY3jR2.eszJ2B0a(lNd998wRjljd6i6 != null ? lNd998wRjljd6i6.zDWsfFRp() : null, p451om.MY3jR.UNDEFINED);
                        aAnYcst3 = aAnYcst6;
                    } else {
                        aAnYcst3 = null;
                    }
                    String string3 = activity.getResources().getString(Gyx10a.network_error_message);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    if (showDialog) {
                        ZQB7k.d3penA(ZQB7k.eszJ2B0a, activity, p451om.N1vNRFSd.NO_CONNECTION, mY3jREszJ2B0a3, activity.getResources().getString(Gyx10a.network_error_heading), string3, false, null, null, null, aAnYcst3, false, 1504, null);
                        return;
                    } else {
                        if (z12) {
                            ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) extra);
                            return;
                        }
                        return;
                    }
                }
                if (error instanceof UvR31Td) {
                    boolean z13 = extra instanceof AAnYcst;
                    if (z13) {
                        AAnYcst aAnYcst7 = (AAnYcst) extra;
                        aAnYcst7.rtsRj(p451om.N1vNRFSd.UNDEFINED);
                        LNd998w lNd998wRjljd6i7 = aAnYcst7.rjljd6i();
                        if (lNd998wRjljd6i7 != null) {
                            lNd998wRjljd6i7.q1ORKN("UNDEFINED");
                        }
                        p451om.MY3jR.C2145MY3jR c2145MY3jR3 = p451om.MY3jR.Companion;
                        LNd998w lNd998wRjljd6i8 = aAnYcst7.rjljd6i();
                        mY3jREszJ2B0a4 = c2145MY3jR3.eszJ2B0a(lNd998wRjljd6i8 != null ? lNd998wRjljd6i8.zDWsfFRp() : null, p451om.MY3jR.UNDEFINED);
                        aAnYcst2 = aAnYcst7;
                    } else {
                        aAnYcst2 = null;
                    }
                    String string4 = activity.getResources().getString(Gyx10a.network_error_message);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    if (showDialog) {
                        ZQB7k.d3penA(ZQB7k.eszJ2B0a, activity, p451om.N1vNRFSd.UNDEFINED, mY3jREszJ2B0a4, activity.getResources().getString(Gyx10a.network_error_heading), string4, false, null, null, null, aAnYcst2, false, 1504, null);
                        return;
                    } else {
                        if (z13) {
                            ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) extra);
                            return;
                        }
                        return;
                    }
                }
                if ((error != null ? error.getMessage() : null) == null) {
                    if ((error != null ? error.getAlertMessage() : null) != null) {
                        if (checkErrorCode(tag, activity, error, extra)) {
                            if (extra instanceof AAnYcst) {
                                ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) extra);
                                return;
                            }
                            return;
                        }
                    }
                } else if (checkErrorCode(tag, activity, error, extra)) {
                    if (extra instanceof AAnYcst) {
                        ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) extra);
                        return;
                    }
                    return;
                }
                if ((error != null ? error.getMessage() : null) == null) {
                    if ((error != null ? error.getAlertMessage() : null) != null) {
                        if (!checkErrorCode(tag, activity, error, extra)) {
                            z10 = extra instanceof AAnYcst;
                            if (z10) {
                                AAnYcst aAnYcst8 = (AAnYcst) extra;
                                aAnYcst8.rtsRj(p451om.N1vNRFSd.UNDEFINED);
                                lNd998wRjljd6i2 = aAnYcst8.rjljd6i();
                                if (lNd998wRjljd6i2 != null) {
                                    lNd998wRjljd6i2.q1ORKN("UNDEFINED");
                                }
                                p451om.MY3jR.C2145MY3jR c2145MY3jR4 = p451om.MY3jR.Companion;
                                LNd998w lNd998wRjljd6i9 = aAnYcst8.rjljd6i();
                                mY3jREszJ2B0a = c2145MY3jR4.eszJ2B0a(lNd998wRjljd6i9 != null ? lNd998wRjljd6i9.zDWsfFRp() : null, p451om.MY3jR.UNDEFINED);
                                aAnYcst = aAnYcst8;
                            } else {
                                aAnYcst = null;
                            }
                            if (error.getMessage() == null) {
                            }
                            if (TextUtils.isEmpty(error.getAlertMessage())) {
                            }
                            string = activity.getResources().getString(Gyx10a.network_error_message);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            if (showDialog) {
                                ZQB7k.d3penA(ZQB7k.eszJ2B0a, activity, p451om.N1vNRFSd.UNDEFINED, mY3jREszJ2B0a, activity.getResources().getString(Gyx10a.network_error_heading), string, false, null, null, null, aAnYcst, false, 1504, null);
                                return;
                            } else {
                                if (z10) {
                                    ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) extra);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                } else if (!checkErrorCode(tag, activity, error, extra)) {
                    z10 = extra instanceof AAnYcst;
                    if (z10) {
                        AAnYcst aAnYcst9 = (AAnYcst) extra;
                        aAnYcst9.rtsRj(p451om.N1vNRFSd.UNDEFINED);
                        lNd998wRjljd6i2 = aAnYcst9.rjljd6i();
                        if (lNd998wRjljd6i2 != null) {
                            lNd998wRjljd6i2.q1ORKN("UNDEFINED");
                        }
                        p451om.MY3jR.C2145MY3jR c2145MY3jR5 = p451om.MY3jR.Companion;
                        LNd998w lNd998wRjljd6i10 = aAnYcst9.rjljd6i();
                        mY3jREszJ2B0a = c2145MY3jR5.eszJ2B0a(lNd998wRjljd6i10 != null ? lNd998wRjljd6i10.zDWsfFRp() : null, p451om.MY3jR.UNDEFINED);
                        aAnYcst = aAnYcst9;
                    } else {
                        aAnYcst = null;
                    }
                    if (error.getMessage() == null && StringsKt.equals(error.getMessage(), "parsing_error", true)) {
                        if (aAnYcst != null) {
                            aAnYcst.rtsRj(p451om.N1vNRFSd.PARSING);
                        }
                        if (aAnYcst != null && (lNd998wRjljd6i = aAnYcst.rjljd6i()) != null) {
                            lNd998wRjljd6i.q1ORKN("PARSING");
                        }
                        if (showDialog) {
                            ZQB7k.d3penA(ZQB7k.eszJ2B0a, activity, p451om.N1vNRFSd.PARSING, mY3jREszJ2B0a, error.getUrl(), String.valueOf(error.getStatusCode()), false, null, null, null, aAnYcst, false, 1504, null);
                            return;
                        } else {
                            if (z10) {
                                ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) extra);
                                return;
                            }
                            return;
                        }
                    }
                    if (TextUtils.isEmpty(error.getAlertMessage()) && !TextUtils.isEmpty(error.getAlertTitle())) {
                        ZQB7k.d3penA(ZQB7k.eszJ2B0a, activity, p451om.N1vNRFSd.UNDEFINED, mY3jREszJ2B0a, error.getAlertTitle(), error.getAlertMessage(), false, null, null, null, aAnYcst, false, 1504, null);
                        return;
                    }
                    string = activity.getResources().getString(Gyx10a.network_error_message);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (showDialog) {
                        ZQB7k.d3penA(ZQB7k.eszJ2B0a, activity, p451om.N1vNRFSd.UNDEFINED, mY3jREszJ2B0a, activity.getResources().getString(Gyx10a.network_error_heading), string, false, null, null, null, aAnYcst, false, 1504, null);
                        return;
                    } else {
                        if (z10) {
                            ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) extra);
                            return;
                        }
                        return;
                    }
                }
                if (extra instanceof AAnYcst) {
                    ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) extra);
                    return;
                }
                return;
            }
        }
        if (!showDialog) {
            if (extra instanceof AAnYcst) {
                ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) extra);
                return;
            }
            return;
        }
        if (extra instanceof AAnYcst) {
            AAnYcst aAnYcst10 = (AAnYcst) extra;
            aAnYcst10.rtsRj(p451om.N1vNRFSd.AUTH);
            LNd998w lNd998wRjljd6i11 = aAnYcst10.rjljd6i();
            if (lNd998wRjljd6i11 != null) {
                lNd998wRjljd6i11.q1ORKN(ErrorUtility.AUTH);
            }
            LNd998w lNd998wRjljd6i12 = aAnYcst10.rjljd6i();
            if (lNd998wRjljd6i12 != null) {
                lNd998wRjljd6i12.qLLw0g("");
            }
            LNd998w lNd998wRjljd6i13 = aAnYcst10.rjljd6i();
            if (lNd998wRjljd6i13 != null && (sbOsx7Pl0E = lNd998wRjljd6i13.osx7Pl0E()) != null) {
                StringsKt.clear(sbOsx7Pl0E);
            }
            if (!(error instanceof O0DWnU) || !((O0DWnU) error).isFrontEndError()) {
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst10);
            }
        }
        if (fragment != null) {
            Intrinsics.checkNotNull(error);
            showSessionTimeoutAlert(activity, fragment, null, null, error, false, true, reqCode);
        } else {
            Intrinsics.checkNotNull(error);
            showSessionTimeoutAlert(activity, (String) null, (Bundle) null, error, false, true, reqCode);
        }
    }

    public final void showSessionTimeoutAlert(Activity activity, String targetClassName, Bundle bundle, NetworkCustomError error, boolean finishCurrent) {
        XbU7b.eszJ2B0a.ivfTYNl().showSessionTimeoutAlert(activity, targetClassName, bundle, error, finishCurrent);
    }

    public final void updateStoreFrontResponseData(Activity context, RecyclerView.GU39Hcg adapter, N1vNRFSd dataPopulatedListener, CJRHomePageV2 newResponse) {
        Intrinsics.checkNotNullParameter(context, cGjUweLtXwkulA.JkgVcCeOffmIAVa);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(dataPopulatedListener, "dataPopulatedListener");
        Intrinsics.checkNotNullParameter(newResponse, "newResponse");
        XbU7b.eszJ2B0a.ivfTYNl().updateStoreFrontResponseData(context, adapter, dataPopulatedListener, newResponse);
    }

    public final void showSessionTimeoutAlert(Activity activity, String targetClassName, Bundle bundle, NetworkCustomError error, boolean finishCurrent, boolean startForResult) {
        Intrinsics.checkNotNullParameter(error, "error");
        XbU7b.eszJ2B0a.ivfTYNl().showSessionTimeoutAlert(activity, targetClassName, bundle, error, finishCurrent, startForResult);
    }

    public final void showSessionTimeoutAlert(Activity activity, String targetClassName, Bundle bundle, NetworkCustomError error, boolean finishCurrent, boolean startForResult, int reqCode) {
        XbU7b.eszJ2B0a.ivfTYNl().showSessionTimeoutAlert(activity, targetClassName, bundle, error, finishCurrent, startForResult, reqCode);
    }

    public final void showSessionTimeoutAlert(Activity activity, Fragment fragment, String targetClassName, Bundle bundle, NetworkCustomError error, boolean finishCurrent, boolean startForResult) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(error, "error");
        XbU7b.eszJ2B0a.ivfTYNl().showSessionTimeoutAlert(activity, fragment, targetClassName, bundle, error, finishCurrent, startForResult);
    }

    public final void showSessionTimeoutAlert(Activity activity, Fragment fragment, String targetClassName, Bundle bundle, NetworkCustomError error, boolean finishCurrent, boolean startForResult, int reqCode) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        XbU7b.eszJ2B0a.ivfTYNl().showSessionTimeoutAlert(activity, fragment, targetClassName, bundle, error, finishCurrent, startForResult, reqCode);
    }
}
