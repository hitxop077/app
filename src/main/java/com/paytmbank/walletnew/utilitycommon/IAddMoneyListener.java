package com.paytmbank.walletnew.utilitycommon;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBOrderSummary;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.gv.contract.FetchPaymentListener;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utils.CasaAccountExistListener;
import com.paytmbank.walletnew.walletaddmoney.AddMoneyPromoCallbackListener;
import com.paytmbank.walletnew.walletaddmoney.listeners.IJRSendMoneyHelperListenerAddMoney;
import com.paytmbank.walletnew.walletaddmoney.newdesign.listeners.NameInitailizeListenerAddMoneyKYC;
import com.paytmbank.walletnew.walletaddmoney.restring.LangEntity;
import com.paytmbank.walletnew.walletlanding.model.AMSubWallet;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.Mxizm49z;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008a\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0004Ð\u0002Ñ\u0002J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\u0007J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0005H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0001H&¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u0001H&¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J'\u0010+\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H&¢\u0006\u0004\b+\u0010,J%\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0005H&¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b7\u00106J\u0017\u00108\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b8\u00106J\u001f\u0010;\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010:\u001a\u000209H&¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b=\u00104J\u0017\u0010>\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b>\u00104J\u0017\u0010?\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b?\u00104J\u0017\u0010A\u001a\u00020@2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020@2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bC\u0010BJ\u0017\u0010D\u001a\u00020@2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bD\u0010BJ\u0017\u0010E\u001a\u00020@2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bE\u0010BJ\u0017\u0010F\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bF\u00104J\u0017\u0010G\u001a\u00020@2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bG\u0010BJ\u0017\u0010H\u001a\u00020@2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bH\u0010BJ\u000f\u0010I\u001a\u00020\u0005H&¢\u0006\u0004\bI\u0010\u0007J!\u0010K\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020J2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020@2\u0006\u0010$\u001a\u00020\u0013H&¢\u0006\u0004\bM\u0010BJ\u0017\u0010N\u001a\u00020@2\u0006\u0010$\u001a\u00020JH&¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020@2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0005H\u0016¢\u0006\u0004\bR\u0010\u0007J\u000f\u0010S\u001a\u00020\u0005H&¢\u0006\u0004\bS\u0010\u0007J\u000f\u0010T\u001a\u00020\u0005H&¢\u0006\u0004\bT\u0010\u0007J\u0019\u0010U\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020W2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bX\u0010YJ\u0019\u0010Z\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bZ\u0010VJ\u0017\u0010[\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b[\u0010&J\u0017\u0010\\\u001a\u00020@2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b\\\u0010QJ\u000f\u0010]\u001a\u000209H&¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0002H&¢\u0006\u0004\b_\u0010\u0004J\u000f\u0010`\u001a\u00020\u0005H&¢\u0006\u0004\b`\u0010\u0007J\u0011\u0010a\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\ba\u0010\u0007J\u0017\u0010d\u001a\u00020\u000e2\u0006\u0010c\u001a\u00020bH&¢\u0006\u0004\bd\u0010eJ\u0017\u0010f\u001a\u00020@2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\bf\u0010QJ;\u0010j\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\b\u0010g\u001a\u0004\u0018\u00010\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u000e\u0010i\u001a\n\u0018\u00010bj\u0004\u0018\u0001`hH&¢\u0006\u0004\bj\u0010kJ\u001d\u0010o\u001a\u0004\u0018\u00010\u00052\n\u0010n\u001a\u00060lj\u0002`mH&¢\u0006\u0004\bo\u0010pJ\u001f\u0010s\u001a\u00020\u00052\u0006\u0010q\u001a\u00020\u00052\u0006\u0010r\u001a\u00020\u0005H&¢\u0006\u0004\bs\u0010tJ\u001f\u0010v\u001a\u00020\u00052\u0006\u0010q\u001a\u00020\u00052\u0006\u0010u\u001a\u00020\u0005H&¢\u0006\u0004\bv\u0010tJ\u000f\u0010w\u001a\u00020\u0013H&¢\u0006\u0004\bw\u0010xJ\u0017\u0010z\u001a\u00020y2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bz\u0010{J\u0019\u0010}\u001a\u0004\u0018\u00010\u00052\u0006\u0010|\u001a\u00020\u0005H&¢\u0006\u0004\b}\u0010~J\u001f\u0010}\u001a\u00020\u00052\u0006\u0010|\u001a\u00020\u00052\u0006\u0010\u007f\u001a\u00020\u0005H&¢\u0006\u0004\b}\u0010tJ\"\u0010\u0080\u0001\u001a\u00020\u00022\u0006\u0010|\u001a\u00020\u00052\u0006\u0010\u007f\u001a\u00020\u0002H'¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\"\u0010\u0082\u0001\u001a\u00020\u00022\u0006\u0010|\u001a\u00020\u00052\u0006\u0010\u007f\u001a\u00020\u0002H&¢\u0006\u0006\b\u0082\u0001\u0010\u0081\u0001J\u001a\u0010\u0083\u0001\u001a\u0002092\u0006\u0010|\u001a\u00020\u0005H&¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\"\u0010\u0083\u0001\u001a\u0002092\u0006\u0010|\u001a\u00020\u00052\u0006\u0010\u007f\u001a\u000209H&¢\u0006\u0006\b\u0083\u0001\u0010\u0085\u0001J\"\u0010\u0086\u0001\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0005H&¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0082\u0001\u0010\u0092\u0001\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010\u0088\u0001\u001a\u00020\u00052\u0007\u0010\u0089\u0001\u001a\u00020\u00052\u001d\u0010\u008c\u0001\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u008a\u0001j\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u008b\u00012\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u008e\u0001\u001a\u00020\u00052\u0007\u0010\u008f\u0001\u001a\u00020\u00052\u0018\b\u0002\u0010\u0091\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0090\u0001H&¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001Ja\u0010\u0096\u0001\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010\u0088\u0001\u001a\u00020\u00052\u0007\u0010\u0089\u0001\u001a\u00020\u00052\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u008f\u0001\u001a\u00020\u0005H&¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J,\u0010\u0099\u0001\u001a\u00020\u000e2\u0007\u0010\u008e\u0001\u001a\u00020\u00052\u0007\u0010\u0098\u0001\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J=\u0010\u009d\u0001\u001a\u00020\u000e2\u0007\u0010\u009b\u0001\u001a\u00020\u00052\u0007\u0010\u009c\u0001\u001a\u00020\u00052\u0006\u0010|\u001a\u00020\u00052\u0007\u0010\u008d\u0001\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001a\u0010 \u0001\u001a\u00020\u000e2\u0007\u0010\u009f\u0001\u001a\u00020#H&¢\u0006\u0005\b \u0001\u0010&J:\u0010¥\u0001\u001a\u00020\u000e2\u0007\u0010¡\u0001\u001a\u00020\u00052\u0014\u0010£\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010¢\u00012\u0007\u0010¤\u0001\u001a\u00020\u0013H&¢\u0006\u0006\b¥\u0001\u0010¦\u0001J,\u0010©\u0001\u001a\u00020\u000e2\u0007\u0010§\u0001\u001a\u00020\u00052\u0007\u0010¨\u0001\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0006\b©\u0001\u0010\u009a\u0001J,\u0010¬\u0001\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020J2\u0007\u0010ª\u0001\u001a\u00020\u00052\u0007\u0010«\u0001\u001a\u00020\u0000H&¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0088\u0001\u0010¸\u0001\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020J2\u0007\u0010ª\u0001\u001a\u00020\u00052\b\u0010«\u0001\u001a\u00030®\u00012\u0007\u0010¯\u0001\u001a\u00020\u00052\u0007\u0010°\u0001\u001a\u00020\u00052\u0007\u0010±\u0001\u001a\u00020\u00052\u0007\u0010²\u0001\u001a\u00020\u00052\u0007\u0010³\u0001\u001a\u00020\u00052\t\u0010´\u0001\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0007\u0010µ\u0001\u001a\u00020\u00052\u0007\u0010¶\u0001\u001a\u00020\u00052\u0007\u0010·\u0001\u001a\u00020\u0002H&¢\u0006\u0006\b¸\u0001\u0010¹\u0001JF\u0010»\u0001\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010\u00132\t\u0010°\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010´\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010º\u0001\u001a\u00020\u00022\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0006\b»\u0001\u0010¼\u0001J*\u0010Á\u0001\u001a\u00020\u000e2\r\u0010¿\u0001\u001a\b0½\u0001j\u0003`¾\u00012\u0007\u0010À\u0001\u001a\u00020@H&¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J.\u0010Ä\u0001\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0007\u0010º\u0001\u001a\u00020\u00022\t\u0010Ã\u0001\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u0019\u0010Æ\u0001\u001a\u00020@2\u0006\u0010$\u001a\u00020JH&¢\u0006\u0005\bÆ\u0001\u0010OJ1\u0010Ê\u0001\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\f\u0010i\u001a\b0Ç\u0001j\u0003`È\u00012\u0007\u0010É\u0001\u001a\u00020\u0002H&¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J6\u0010Î\u0001\u001a\u00020\u000e2\t\u0010¤\u0001\u001a\u0004\u0018\u00010\u00132\r\u0010¿\u0001\u001a\b0½\u0001j\u0003`¾\u00012\b\u0010Í\u0001\u001a\u00030Ì\u0001H&¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J5\u0010Õ\u0001\u001a\u00020\u000e2\t\u0010Ð\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010Ñ\u0001\u001a\u00020#2\r\u0010Ô\u0001\u001a\b0Ò\u0001j\u0003`Ó\u0001H&¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J7\u0010Õ\u0001\u001a\u00020\u000e2\t\u0010Ð\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010×\u0001\u001a\u0004\u0018\u00010\u00132\r\u0010Ô\u0001\u001a\b0Ò\u0001j\u0003`Ó\u0001H&¢\u0006\u0006\bÕ\u0001\u0010Ø\u0001J\u0012\u0010Ù\u0001\u001a\u00020\u000eH&¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J%\u0010Þ\u0001\u001a\u00020\u000e2\b\u0010Ü\u0001\u001a\u00030Û\u00012\u0007\u0010Ý\u0001\u001a\u000209H&¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J9\u0010â\u0001\u001a\u00030á\u00012\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010Ü\u0001\u001a\u00030Û\u00012\u0007\u0010à\u0001\u001a\u00020\u00052\t\u0010Ã\u0001\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0006\bâ\u0001\u0010ã\u0001Jr\u0010â\u0001\u001a\u0005\u0018\u00010á\u00012\t\u0010ä\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010Ü\u0001\u001a\u00030Û\u00012\t\u0010à\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010Ã\u0001\u001a\u0004\u0018\u00010\u00012\b\u0010u\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u008f\u0001\u001a\u00020\u00052\f\u0010-\u001a\b0å\u0001j\u0003`æ\u00012\u0007\u0010ç\u0001\u001a\u00020\u0005H&¢\u0006\u0006\bâ\u0001\u0010è\u0001J)\u0010é\u0001\u001a\u00020\u00022\u0007\u0010Ñ\u0001\u001a\u00020\u00132\f\u0010i\u001a\b0Ç\u0001j\u0003`È\u0001H&¢\u0006\u0006\bé\u0001\u0010ê\u0001J\u0019\u0010ë\u0001\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H&¢\u0006\u0005\bë\u0001\u0010~J*\u0010ï\u0001\u001a\u00020\u000e2\u0007\u0010Ñ\u0001\u001a\u00020#2\r\u0010î\u0001\u001a\b0ì\u0001j\u0003`í\u0001H&¢\u0006\u0006\bï\u0001\u0010ð\u0001J8\u0010÷\u0001\u001a\u00020\u000e2\r\u0010ó\u0001\u001a\b0ñ\u0001j\u0003`ò\u00012\r\u0010ö\u0001\u001a\b0ô\u0001j\u0003`õ\u00012\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0006\b÷\u0001\u0010ø\u0001J)\u0010ú\u0001\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\r\u0010ù\u0001\u001a\b0ñ\u0001j\u0003`ò\u0001H&¢\u0006\u0006\bú\u0001\u0010û\u0001J7\u0010ÿ\u0001\u001a\u00020\u000e2\u0011\u0010þ\u0001\u001a\f\u0018\u00010ü\u0001j\u0005\u0018\u0001`ý\u00012\b\u0010$\u001a\u0004\u0018\u00010\u00132\u0006\u0010-\u001a\u00020\u0005H&¢\u0006\u0006\bÿ\u0001\u0010\u0080\u0002J@\u0010\u0082\u0002\u001a\u00020\u000e2\u0011\u0010þ\u0001\u001a\f\u0018\u00010ü\u0001j\u0005\u0018\u0001`ý\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0007\u0010\u0081\u0002\u001a\u0002092\u0006\u0010-\u001a\u00020\u0005H&¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J@\u0010\u0084\u0002\u001a\u00020\u000e2\u0011\u0010þ\u0001\u001a\f\u0018\u00010ü\u0001j\u0005\u0018\u0001`ý\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0007\u0010\u0081\u0002\u001a\u0002092\u0006\u0010-\u001a\u00020\u0005H&¢\u0006\u0006\b\u0084\u0002\u0010\u0083\u0002J0\u0010\u0087\u0002\u001a\u00020\u000e2\u0007\u0010\u0085\u0002\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\u000b\u0010\u0086\u0002\u001a\u00060bj\u0002`hH&¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002J%\u0010\u008b\u0002\u001a\u00020\u000e2\u0007\u0010×\u0001\u001a\u00020\u00132\b\u0010\u008a\u0002\u001a\u00030\u0089\u0002H&¢\u0006\u0006\b\u008b\u0002\u0010\u008c\u0002J,\u0010\u008e\u0002\u001a\u00020\u000e2\u0007\u0010\u008d\u0002\u001a\u00020\u00052\u0006\u0010|\u001a\u00020\u00052\u0007\u0010\u008d\u0001\u001a\u00020\u0005H&¢\u0006\u0006\b\u008e\u0002\u0010\u008f\u0002J\u0019\u0010\u0090\u0002\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0005\b\u0090\u0002\u0010&J\u001b\u0010\u0092\u0002\u001a\u00020\u00132\u0007\u0010\u0091\u0002\u001a\u00020\u0013H&¢\u0006\u0006\b\u0092\u0002\u0010\u0093\u0002J!\u0010\u0097\u0002\u001a\b0\u0095\u0002j\u0003`\u0096\u00022\u0007\u0010\u0094\u0002\u001a\u00020\u0005H&¢\u0006\u0006\b\u0097\u0002\u0010\u0098\u0002J#\u0010\u009a\u0002\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020#0\u0099\u00022\u0006\u0010-\u001a\u00020\u0005H&¢\u0006\u0006\b\u009a\u0002\u0010\u009b\u0002J\u001b\u0010\u009d\u0002\u001a\u00020\u00052\u0007\u0010\u009c\u0002\u001a\u000209H&¢\u0006\u0006\b\u009d\u0002\u0010\u009e\u0002JR\u0010j\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\b\u0010g\u001a\u0004\u0018\u00010\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u000e\u0010i\u001a\n\u0018\u00010bj\u0004\u0018\u0001`h2\t\u0010\u009f\u0002\u001a\u0004\u0018\u00010\u00022\t\u0010 \u0002\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bj\u0010¡\u0002J\u0011\u0010¢\u0002\u001a\u000209H&¢\u0006\u0005\b¢\u0002\u0010^J\u0019\u0010£\u0002\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0005\b£\u0002\u00104J-\u0010¦\u0002\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0007\u0010À\u0001\u001a\u00020@2\b\u0010¥\u0002\u001a\u00030¤\u0002H&¢\u0006\u0006\b¦\u0002\u0010§\u0002J#\u0010¨\u0002\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0007\u0010À\u0001\u001a\u00020@H&¢\u0006\u0006\b¨\u0002\u0010©\u0002J\"\u0010«\u0002\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010ª\u0002\u001a\u000209H&¢\u0006\u0005\b«\u0002\u0010<J\u0011\u0010¬\u0002\u001a\u00020\u0002H&¢\u0006\u0005\b¬\u0002\u0010\u0004J\u0013\u0010\u00ad\u0002\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0005\b\u00ad\u0002\u0010\u0007J;\u0010±\u0002\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\t\u0010®\u0002\u001a\u0004\u0018\u0001092\t\u0010¯\u0002\u001a\u0004\u0018\u0001092\t\u0010°\u0002\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0006\b±\u0002\u0010²\u0002J/\u0010µ\u0002\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\t\u0010®\u0002\u001a\u0004\u0018\u0001092\b\u0010´\u0002\u001a\u00030³\u0002H&¢\u0006\u0006\bµ\u0002\u0010¶\u0002J\u0011\u0010·\u0002\u001a\u00020\u0005H&¢\u0006\u0005\b·\u0002\u0010\u0007J\u0011\u0010¸\u0002\u001a\u00020\u0002H&¢\u0006\u0005\b¸\u0002\u0010\u0004J\u001d\u0010º\u0002\u001a\u00020\u000e2\t\u0010¹\u0002\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0006\bº\u0002\u0010»\u0002J8\u0010¾\u0002\u001a\u00020\u000e2$\u0010i\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050¼\u0002j\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`½\u0002H&¢\u0006\u0006\b¾\u0002\u0010¿\u0002JJ\u0010Á\u0002\u001a\u00020\u000e2$\u0010i\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050¼\u0002j\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`½\u00022\u0007\u0010À\u0002\u001a\u00020\u00052\u0007\u0010\u009c\u0002\u001a\u00020\u0005H&¢\u0006\u0006\bÁ\u0002\u0010Â\u0002J$\u0010Å\u0002\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\b\u0010Ä\u0002\u001a\u00030Ã\u0002H&¢\u0006\u0006\bÅ\u0002\u0010Æ\u0002J%\u0010Ç\u0002\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010#2\u0007\u0010\u008e\u0001\u001a\u00020\u0005H&¢\u0006\u0006\bÇ\u0002\u0010È\u0002J\u0013\u0010É\u0002\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0005\bÉ\u0002\u0010\u0007J\u0013\u0010Ê\u0002\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0005\bÊ\u0002\u0010\u0007J\u0012\u0010Ë\u0002\u001a\u00020\u000eH&¢\u0006\u0006\bË\u0002\u0010Ú\u0001J\u001c\u0010Î\u0002\u001a\f\u0018\u00010Ì\u0002j\u0005\u0018\u0001`Í\u0002H&¢\u0006\u0006\bÎ\u0002\u0010Ï\u0002¨\u0006Ò\u0002"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/IAddMoneyListener;", "", "", "p4BApp", "()Z", "", "getApplicationId", "()Ljava/lang/String;", "getSiteId", "getChildSiteId", "objects", SDKConstants.ADD_MONEY_AMOUNT, "inSendMoneyInsufficientBalanceError", "uniqRef", "", "addMoneyForInsufficientBalanceError", "(Ljava/lang/Object;Ljava/lang/String;ZLjava/lang/String;)V", "initCJRAddmoneyHelper", "()Ljava/lang/Object;", "Landroid/content/Context;", "context", "", "amount", "reqUrl", "Lcom/paytmbank/walletnew/walletaddmoney/AddMoneyPromoCallbackListener;", "addMoneyPromoCallbackListener", "initApplyPromoFlow", "(Landroid/content/Context;DLjava/lang/String;Lcom/paytmbank/walletnew/walletaddmoney/AddMoneyPromoCallbackListener;)V", "url", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "handleDeepLink", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V", "getHomeTabUrL", "(Ljava/lang/Object;)Ljava/lang/String;", "Landroid/app/Activity;", "activity", "getPaymentsBankBaseOpenAccountActivityIntent", "(Landroid/app/Activity;)V", "Landroid/widget/LinearLayout;", "tabContainer", "Landroid/view/View$OnClickListener;", "viewClickListener", "addBottomBarTab", "(Landroid/content/Context;Landroid/widget/LinearLayout;Landroid/view/View$OnClickListener;)V", "s", SFMiYa.SELLAR_S1, "", "Lcom/paytmbank/walletnew/walletaddmoney/restring/LangEntity;", "getDataList", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "getIsPaymentBankuser", "(Landroid/content/Context;)Z", "setIsAccStatusNotApplied", "(Landroid/content/Context;)V", "setAccountStatusprocessing", "setBankAccStatusissued", "", "numVal", "setBankAccstatus", "(Landroid/content/Context;I)V", "getISPBCUStomer", "getISBankAccountIsuued", "getIsuserpasswordSet", "Landroid/content/Intent;", "getIntentForAddBankActivity", "(Landroid/content/Context;)Landroid/content/Intent;", "getAJREmbedWebViewIntent", "getIntentForAJRAccountActivity", "getIntentForAJRAutomaticSubscriptionList", "isMinKycDone", "getIntentForAJRAuthActivity", "getIntentForAJRAddMoneyNativeActivity", "getJsonOfRiskExtendedInfo", "Landroidx/fragment/app/FragmentActivity;", "getIntentForAJRCSTOrderIssues", "(Landroidx/fragment/app/FragmentActivity;Landroid/os/Bundle;)V", "getIntentForAJRMainActivity", "getAJRAuthActivityIntent", "(Landroidx/fragment/app/FragmentActivity;)Landroid/content/Intent;", "getIntentForAJRWebViewActivity", "(Landroid/app/Activity;)Landroid/content/Intent;", "getPaymentMethodOrderForPpb", "getBankRSA", "getClientId", "getResourceId", "(Landroid/content/Context;)Ljava/lang/String;", "", "getWalletTokenExpireTime", "(Landroid/content/Context;)J", "getWalletSSOToken", "getAJRSetPasscodeIntent", "getAJRForgotpasswordIntent", "getKYCUserStatus", "()I", "getIsMinKyc", "getDeeplinkScheme", "getGiftVoucherTitleNew", "Ljava/lang/Exception;", "exception", "logCrash", "(Ljava/lang/Exception;)V", "getIntentForAJRRechargePaymentActivity", "targetClassName", "Lkotlin/Exception;", AddMoneyConstants.THIRD_PARTY_ERROR, "showSessionTimeoutAlert", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Exception;)V", "Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRPGTokenList;", "tokenList", "getPgToken", "(Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;)Ljava/lang/String;", "mid", SFMiYa.EXTRA_INTENT_ORDER_ID, "getFetchPay", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "orderId", "getBinDetails", "getApplicationContext", "()Landroid/content/Context;", "Landroid/content/ContextWrapper;", "getBaseContext", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "key", "getStringfromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "getBooleanfromGTM", "(Ljava/lang/String;Z)Z", "getBooleanValueFromGTM", "getIntfromGTM", "(Ljava/lang/String;)I", "(Ljava/lang/String;I)I", "checkDeepLinking", "(Landroid/content/Context;Ljava/lang/String;)V", "category", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "value", "screenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "", "customMap", "sendNewCustomGTMEventsWithMultipleLabel", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "label1", "label2", "sendNewCustomGTMEvents", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "vertical", "sendOpenScreenWithDeviceInfo", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", GAUtil.EVENT, "screenValue", "sendCustomEventScreenWithMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "ctx", "callLoginActivity", "gtmEventWalletError", "", Item.CTA_URL_TYPE_MAP, "applicationContext", "sendCustomEventWithMap", "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V", "gtmEventWalletInvalidPromoCode", "gtmKeyScreenBottomNav", "sendCustomEventsWithScreenName", "p2B_transfer", "listenerIAddMoneyListener", "onAttachToFragment", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/paytmbank/walletnew/utilitycommon/IAddMoneyListener;)V", "Lcom/paytmbank/walletnew/walletaddmoney/listeners/IJRSendMoneyHelperListenerAddMoney;", "nickName", "senderName", Constants.EVENTS_BANK_NAME, "ifscCode", "cleanAccountNumber", "contactNo", "comment", "commissionValue", "isWalletSelected", "onSendMoney", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/paytmbank/walletnew/walletaddmoney/listeners/IJRSendMoneyHelperListenerAddMoney;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "b", "setRiskExtendedInfo", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRRechargePayment;", "rechargePayment", SDKConstants.PUSH_FROM_INTENT, "initPostVerifyNativePGFlow", "(Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;Landroid/content/Intent;)V", "o", "performSignOut", "(Landroid/app/Activity;ZLjava/lang/Object;)V", "getAJROrderSummaryActivity", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "errorMail", "reportError", "(Landroid/app/Activity;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;Z)Z", "Lcom/paytmbank/walletnew/gv/contract/FetchPaymentListener;", "fetchPaymentListener", "fetchpaymentOptions", "(Landroid/content/Context;Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;Lcom/paytmbank/walletnew/gv/contract/FetchPaymentListener;)V", SDKConstants.KEY_SSO_TOKEN, "mActivity", "Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankCommonApiListener;", "paytmCommonApiListener", "getWalletToken", "(Ljava/lang/String;Landroid/app/Activity;Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;)V", "mContext", "(Ljava/lang/String;Landroid/content/Context;Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;)V", "clearRiskInformationController", "()V", "Landroidx/fragment/app/FragmentManager;", "supportFragmentManager", "deals_fragment_container", "loadPostPaymentDealFragment", "(Landroidx/fragment/app/FragmentManager;I)V", "mBankTransactionId", "Landroid/view/View;", "onTransactionComplete", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Ljava/lang/Object;)Landroid/view/View;", "sfWidget", "Lqp/MY3jR;", "Lcom/paytmbank/walletnew/walletlibalias/WalletTransactionType;", SFMiYa.SELLAR_S2, "(Ljava/lang/Object;Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lqp/MY3jR;Ljava/lang/String;)Landroid/view/View;", "checkErrorCode", "(Landroid/content/Context;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)Z", "initPreVerifyNativePGFlow", "Lnet/one97/paytm/common/entity/shopping/CJRCart;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRCart;", "cart", "sendRechargeCheckOutEvent", "(Landroid/app/Activity;Lnet/one97/paytm/common/entity/shopping/CJRCart;)V", "Lcom/paytmbank/walletnew/coreModel/PBOrderSummary;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJROrderSummary;", "orderSummary", "Lnet/one97/paytm/Mxizm49z;", "Lcom/paytmbank/walletnew/walletlibalias/BasePaytmBankAssistGAEventsData;", "mPaytmAssistGAEventsData", "sendPaytmAssistGAEvents", "(Lcom/paytmbank/walletnew/coreModel/PBOrderSummary;Lnet/one97/paytm/Mxizm49z;Landroid/content/Context;)V", "mOrderSummary", "saveTransactionId", "(Landroid/content/Context;Lcom/paytmbank/walletnew/coreModel/PBOrderSummary;)V", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRHomePageItem;", TooltipItemAddressModel.TYPE_ITEM, "navigateScreenByUrlType", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;Landroid/content/Context;Ljava/lang/String;)V", "i", "sendPromotionClickforevents", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;Landroid/content/Context;ILjava/lang/String;)V", "sendPromotionImpression", "restringResources", "e", "logCrashlyticsException", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V", "Lcom/paytmbank/walletnew/walletaddmoney/newdesign/listeners/NameInitailizeListenerAddMoneyKYC;", "nameInitailizeListner", "getKycName", "(Landroid/content/Context;Lcom/paytmbank/walletnew/walletaddmoney/newdesign/listeners/NameInitailizeListenerAddMoneyKYC;)V", "currentLang", "saveData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "startWalletAddAndFinishCurrent", "newBase", "wrapContext", "(Landroid/content/Context;)Landroid/content/Context;", "response", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "jsonToModel", "(Ljava/lang/String;)Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Ljava/lang/Class;", "getClassName", "(Ljava/lang/String;)Ljava/lang/Class;", "message", "getString", "(I)Ljava/lang/String;", "finishCurrent", "startActivityForResult", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Exception;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getSignInReqCode", "onAddMoneyCardClick", "Lcom/paytmbank/walletnew/utilitycommon/CJRAddMoneyHelper;", "addMoneyHelper", "invokePaymentDeferred", "(Landroid/app/Activity;Landroid/content/Intent;Lcom/paytmbank/walletnew/utilitycommon/CJRAddMoneyHelper;)V", "verifyPasscodeActivity", "(Landroid/app/Activity;Landroid/content/Intent;)V", "transactionStatus", "createFDActivity", "checkNoKycUser", "getClientForForP4bApp", "passbookType", "wId", AddMoneyDeepLinkConstant.QUERY_PARAMETER_ISSUER_ID, "openGenericPassbook", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;", "wallet", "openOldPassbook", "(Landroid/content/Context;Ljava/lang/Integer;Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;)V", "getBuildConfigVersionName", "isStaging", "passcodeToken", "handlePasscodeSuccessForP2B", "(Ljava/lang/String;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "sendSilentHawkEyeEvent", "(Ljava/util/HashMap;)V", "title", "sendHawkEyeWithAlertEvent", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/paytmbank/walletnew/utils/CasaAccountExistListener;", "accountListener", "isCasaAccountExist", "(Landroid/app/Activity;Lcom/paytmbank/walletnew/utils/CasaAccountExistListener;)V", "logoutBank", "(Landroid/app/Activity;Ljava/lang/String;)V", "getBuildConfigBuildType", "getBankSSOToken", "clearBankToken", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRCommonNetworkCallVerticalId;", "getPassCodeVerticalID", "()Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "StorefrontSdkListener", "HomeWidgetSFListener", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IAddMoneyListener {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/IAddMoneyListener$HomeWidgetSFListener;", "", "onWidgetLoaded", "", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface HomeWidgetSFListener {
        void onWidgetLoaded();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR {
        public static String aXYSYCVY(IAddMoneyListener iAddMoneyListener) {
            return "DEBIT_CARD,CREDIT_CARD,NET_BANKING,UPI,NET_BANKING_PPBL";
        }

        public static void eLbhX59K(IAddMoneyListener iAddMoneyListener, String gtmEventWalletInvalidPromoCode, String gtmKeyScreenBottomNav, Context context) {
            Intrinsics.checkNotNullParameter(gtmEventWalletInvalidPromoCode, "gtmEventWalletInvalidPromoCode");
            Intrinsics.checkNotNullParameter(gtmKeyScreenBottomNav, "gtmKeyScreenBottomNav");
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public static String eszJ2B0a(IAddMoneyListener iAddMoneyListener) {
            String stringfromGTM = iAddMoneyListener.getStringfromGTM(AddMoneyGTMConstants.KEY_GV_TITLE);
            return stringfromGTM == null ? "" : stringfromGTM;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H&¨\u0006\u0005"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/IAddMoneyListener$StorefrontSdkListener;", "", "onFloatNavWidgetLoaded", "", "sfWidget", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface StorefrontSdkListener {
        void onFloatNavWidgetLoaded(Object sfWidget);
    }

    void addBottomBarTab(Context context, LinearLayout tabContainer, View.OnClickListener viewClickListener);

    void addMoneyForInsufficientBalanceError(Object objects, String addMoneyAmount, boolean inSendMoneyInsufficientBalanceError, String uniqRef);

    void callLoginActivity(Activity ctx);

    void checkDeepLinking(Context context, String url);

    boolean checkErrorCode(Context mActivity, PBNetworkCustomError error);

    boolean checkNoKycUser();

    void clearBankToken();

    void clearRiskInformationController();

    void createFDActivity(Context context, int transactionStatus);

    void fetchpaymentOptions(Context applicationContext, PBRechargePayment rechargePayment, FetchPaymentListener fetchPaymentListener);

    Intent getAJRAuthActivityIntent(FragmentActivity activity);

    Intent getAJREmbedWebViewIntent(Context context);

    Intent getAJRForgotpasswordIntent(Activity activity);

    Intent getAJROrderSummaryActivity(FragmentActivity activity);

    void getAJRSetPasscodeIntent(Activity activity);

    Context getApplicationContext();

    String getApplicationId();

    String getBankRSA();

    String getBankSSOToken();

    ContextWrapper getBaseContext(Context context);

    String getBinDetails(String mid, String orderId);

    boolean getBooleanValueFromGTM(String key, boolean defaultValue);

    @Deprecated(level = DeprecationLevel.WARNING, message = "Hard coded default value: false is used in Jarvis", replaceWith = @ReplaceWith(expression = "getBooleanValueFromGTM(key: String, defaultValue: Boolean)", imports = {}))
    boolean getBooleanfromGTM(String key, boolean defaultValue);

    String getBuildConfigBuildType();

    String getBuildConfigVersionName();

    String getChildSiteId();

    Class<? extends Activity> getClassName(String s10);

    String getClientForForP4bApp();

    String getClientId();

    List<LangEntity> getDataList(String s10, String s11);

    String getDeeplinkScheme();

    String getFetchPay(String mid, String orderID);

    String getGiftVoucherTitleNew();

    String getHomeTabUrL(Object objects);

    boolean getISBankAccountIsuued(Context context);

    boolean getISPBCUStomer(Context context);

    Intent getIntentForAJRAccountActivity(Context context);

    Intent getIntentForAJRAddMoneyNativeActivity(Context context);

    Intent getIntentForAJRAuthActivity(Context context);

    Intent getIntentForAJRAutomaticSubscriptionList(Context context);

    void getIntentForAJRCSTOrderIssues(FragmentActivity activity, Bundle bundle);

    Intent getIntentForAJRMainActivity(Context activity);

    Intent getIntentForAJRRechargePaymentActivity(Activity activity);

    Intent getIntentForAJRWebViewActivity(Activity activity);

    Intent getIntentForAddBankActivity(Context context);

    int getIntfromGTM(String key);

    int getIntfromGTM(String key, int defaultValue);

    boolean getIsMinKyc();

    boolean getIsPaymentBankuser(Context context);

    boolean getIsuserpasswordSet(Context context);

    String getJsonOfRiskExtendedInfo();

    int getKYCUserStatus();

    void getKycName(Context mContext, NameInitailizeListenerAddMoneyKYC nameInitailizeListner);

    PBCommonNetworkCall.VerticalId getPassCodeVerticalID();

    String getPaymentMethodOrderForPpb();

    void getPaymentsBankBaseOpenAccountActivityIntent(Activity activity);

    String getPgToken(PBPGTokenList tokenList);

    String getResourceId(Context context);

    int getSignInReqCode();

    String getSiteId();

    String getString(int message);

    String getStringfromGTM(String key);

    String getStringfromGTM(String key, String defaultValue);

    String getWalletSSOToken(Context context);

    void getWalletToken(String ssoToken, Activity mActivity, PBNetworkCommonApiListener paytmCommonApiListener);

    void getWalletToken(String ssoToken, Context mContext, PBNetworkCommonApiListener paytmCommonApiListener);

    long getWalletTokenExpireTime(Context context);

    void handleDeepLink(Context context, String url, Bundle bundle);

    void handlePasscodeSuccessForP2B(String passcodeToken);

    void initApplyPromoFlow(Context context, double amount, String reqUrl, AddMoneyPromoCallbackListener addMoneyPromoCallbackListener);

    Object initCJRAddmoneyHelper();

    void initPostVerifyNativePGFlow(PBRechargePayment rechargePayment, Intent intent);

    String initPreVerifyNativePGFlow(String url);

    void invokePaymentDeferred(Activity activity, Intent intent, CJRAddMoneyHelper addMoneyHelper);

    void isCasaAccountExist(Activity activity, CasaAccountExistListener accountListener);

    boolean isMinKycDone(Context context);

    boolean isStaging();

    PBNetworkDataModel jsonToModel(String response);

    void loadPostPaymentDealFragment(FragmentManager supportFragmentManager, int deals_fragment_container);

    void logCrash(Exception exception);

    void logCrashlyticsException(String restringResources, String s10, Exception e10);

    void logoutBank(Activity context, String screenName);

    void navigateScreenByUrlType(CJRHomePageItem item, Context activity, String s10);

    boolean onAddMoneyCardClick(Context context);

    void onAttachToFragment(FragmentActivity activity, String p2B_transfer, IAddMoneyListener listenerIAddMoneyListener);

    void onSendMoney(FragmentActivity activity, String p2B_transfer, IJRSendMoneyHelperListenerAddMoney listenerIAddMoneyListener, String nickName, String senderName, String bankName, String ifscCode, String cleanAccountNumber, String contactNo, String amount, String comment, String commissionValue, boolean isWalletSelected);

    View onTransactionComplete(Context context, FragmentManager supportFragmentManager, String mBankTransactionId, Object o10);

    View onTransactionComplete(Object sfWidget, Context context, FragmentManager supportFragmentManager, String mBankTransactionId, Object o10, String orderId, String verticalId, p514qp.MY3jR s10, String s11);

    void openGenericPassbook(Context context, Integer passbookType, Integer wId, String issuerId);

    void openOldPassbook(Context context, Integer passbookType, AMSubWallet wallet);

    boolean p4BApp();

    void performSignOut(Activity activity, boolean b10, Object o10);

    boolean reportError(Activity activity, PBNetworkCustomError error, boolean errorMail);

    void saveData(String currentLang, String key, String value);

    void saveTransactionId(Context context, PBOrderSummary mOrderSummary);

    void sendCustomEventScreenWithMap(String event, String screenValue, String key, String value, Context context);

    void sendCustomEventWithMap(String gtmEventWalletError, Map<String, Object> map, Context applicationContext);

    void sendCustomEventsWithScreenName(String gtmEventWalletInvalidPromoCode, String gtmKeyScreenBottomNav, Context context);

    void sendHawkEyeWithAlertEvent(HashMap<String, String> error, String title, String message);

    void sendNewCustomGTMEvents(Context context, String category, String action, String label1, String label2, String value, String screenName, String verticalId);

    void sendNewCustomGTMEventsWithMultipleLabel(Context context, String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId, Map<String, String> customMap);

    void sendOpenScreenWithDeviceInfo(String screenName, String vertical, Context context);

    void sendPaytmAssistGAEvents(PBOrderSummary orderSummary, Mxizm49z mPaytmAssistGAEventsData, Context context);

    void sendPromotionClickforevents(CJRHomePageItem item, Context context, int i10, String s10);

    void sendPromotionImpression(CJRHomePageItem item, Context context, int i10, String s10);

    void sendRechargeCheckOutEvent(Activity mActivity, CJRCart cart);

    void sendSilentHawkEyeEvent(HashMap<String, String> error);

    void setAccountStatusprocessing(Context context);

    void setBankAccStatusissued(Context context);

    void setBankAccstatus(Context context, int numVal);

    void setIsAccStatusNotApplied(Context context);

    void setRiskExtendedInfo(Context activity, String senderName, String contactNo, boolean b10, String value);

    void showSessionTimeoutAlert(Activity activity, String targetClassName, Bundle bundle, Exception error);

    void showSessionTimeoutAlert(Activity activity, String targetClassName, Bundle bundle, Exception error, Boolean finishCurrent, Boolean startActivityForResult);

    void startWalletAddAndFinishCurrent(Activity activity);

    void verifyPasscodeActivity(Activity activity, Intent intent);

    Context wrapContext(Context newBase);
}
