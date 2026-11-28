package com.paytmbank.paymentsBank.passcode;

import G8.AjKBk;
import G8.AliKj1I;
import G8.BgOcqi;
import G8.FOuNY;
import G8.FtRxP0tp;
import G8.FtzTzIH2;
import G8.GMtmhHQ;
import G8.Gyx10a;
import G8.H8UuVVi;
import G8.IvVqPzQ;
import G8.Kuh1mAB7;
import G8.MCUSO;
import G8.MY3jR;
import G8.NUIvmoc;
import G8.O0DWnU;
import G8.O5Z56VT6;
import G8.UjGBKKw;
import G8.UvR31Td;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.bankCommon.utils.PasscodeEncryption;
import com.paytmbank.bankCommon.utils.PinEntryView;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.E;
import com.paytmbank.paymentsBank.GU39Hcg;
import com.paytmbank.paymentsBank.HicDZW;
import com.paytmbank.paymentsBank.U080F;
import com.paytmbank.paymentsBank.VI3TfJlk;
import com.paytmbank.paymentsBank.VerifyPasscodeM;
import com.paytmbank.paymentsBank.Z;
import com.paytmbank.paymentsBank.o0;
import com.paytmbank.paymentsBank.passcode.BankPasscodeActivity;
import com.paytmbank.paymentsBank.twofa.DeviceBindingConfig;
import com.paytmbank.paymentsBank.twofa.DeviceBindingManager;
import com.paytmbank.paymentsBank.twofa.PB2FAWidgetModel;
import com.paytmbank.paymentsBank.twofa.PBAuthStore;
import com.paytmbank.paymentsBank.twofa.PBFailure;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import com.paytmbank.paymentsBank.twofa.PBSucess;
import com.paytmbank.paymentsBank.twofa.PasscodeSetStatus;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PDCSingletonHolder;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u000b2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002¾\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u0018\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\u0006J#\u0010'\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u000f2\b\u0010&\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b'\u0010(J#\u0010\u0018\u001a\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010\u000f2\b\u0010&\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0018\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\u0006J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\u0006J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b\u0018\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u0010\u0006J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b\u0018\u00103J!\u0010\u0018\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u00010\u00162\u0006\u00105\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u00106J\u000f\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u0010\u0006J\u001f\u0010'\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010\u0019J\u000f\u00109\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0007H\u0002¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010\u0006J\u000f\u0010=\u001a\u00020\u0007H\u0002¢\u0006\u0004\b=\u0010\u0006J\u0019\u0010>\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b>\u0010?J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010@\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010?J\u000f\u0010A\u001a\u00020\u0007H\u0014¢\u0006\u0004\bA\u0010\u0006J\u0019\u0010D\u001a\u00020\u00072\b\u0010C\u001a\u0004\u0018\u00010BH\u0014¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u0007¢\u0006\u0004\bF\u0010\u0006J\r\u0010G\u001a\u00020\u0007¢\u0006\u0004\bG\u0010\u0006J\u001d\u0010\u0018\u001a\u00020\u00072\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020J¢\u0006\u0004\b\u0018\u0010LJ\r\u0010M\u001a\u00020\u0007¢\u0006\u0004\bM\u0010\u0006J\r\u0010N\u001a\u00020\u0007¢\u0006\u0004\bN\u0010\u0006J\u000f\u0010O\u001a\u00020\u0007H\u0014¢\u0006\u0004\bO\u0010\u0006JO\u0010\u0018\u001a\u00020\u00072\b\u0010P\u001a\u0004\u0018\u00010\u00162\u000e\u0010S\u001a\n\u0018\u00010Qj\u0004\u0018\u0001`R2\b\u0010T\u001a\u0004\u0018\u00010\u000f2\b\u0010U\u001a\u0004\u0018\u00010\u000f2\b\u0010V\u001a\u0004\u0018\u00010\u00162\b\u0010W\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010XJ\u0015\u0010\u0018\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010ZJ\u000f\u0010[\u001a\u00020\u0007H\u0016¢\u0006\u0004\b[\u0010\u0006J)\u0010`\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020\u00142\u0006\u0010]\u001a\u00020\u00142\b\u0010_\u001a\u0004\u0018\u00010^H\u0014¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bb\u0010\u0006J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b'\u0010?J'\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0011\u0010?J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0013\u0010?J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010f\u001a\u00020\u00162\u0006\u0010g\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010hJ\u000f\u0010i\u001a\u00020\u0007H\u0014¢\u0006\u0004\bi\u0010\u0006J\u000f\u0010j\u001a\u00020\u0007H\u0014¢\u0006\u0004\bj\u0010\u0006J\u0019\u0010m\u001a\u00020\u00072\b\u0010l\u001a\u0004\u0018\u00010kH\u0016¢\u0006\u0004\bm\u0010nJ!\u0010p\u001a\u00020\u00072\u0006\u0010U\u001a\u00020\u000f2\b\u0010S\u001a\u0004\u0018\u00010oH\u0016¢\u0006\u0004\bp\u0010qR\"\u0010v\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010\u0012R\u0018\u0010y\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010xR\u0016\u0010|\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010{R&\u0010\u0083\u0001\u001a\u00020}8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0005\b\u0018\u0010\u0082\u0001R(\u0010\u0089\u0001\u001a\u00020H8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0005\b\u0018\u0010\u0088\u0001R)\u0010\u0090\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0005\b\u0018\u0010\u008f\u0001R)\u0010\u0097\u0001\u001a\u00030\u0091\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0005\b\u0011\u0010\u0096\u0001R)\u0010\u009a\u0001\u001a\u00030\u0091\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u0098\u0001\u0010\u0093\u0001\u001a\u0006\b\u0099\u0001\u0010\u0095\u0001\"\u0005\b'\u0010\u0096\u0001R)\u0010\u009d\u0001\u001a\u00030\u0091\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u009b\u0001\u0010\u0093\u0001\u001a\u0006\b\u009c\u0001\u0010\u0095\u0001\"\u0005\b\u0018\u0010\u0096\u0001R)\u0010¤\u0001\u001a\u00030\u009e\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0005\b\u0018\u0010£\u0001R&\u0010.\u001a\u00020-8\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0004\b'\u0010/R&\u00102\u001a\u0002018\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0004\b'\u00103R'\u0010±\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u00ad\u0001\u0010{\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0005\b°\u0001\u0010?R)\u0010´\u0001\u001a\u00030\u0091\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b²\u0001\u0010\u0093\u0001\u001a\u0006\b³\u0001\u0010\u0095\u0001\"\u0005\b\u0013\u0010\u0096\u0001R)\u0010·\u0001\u001a\u00030\u0091\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\bµ\u0001\u0010\u0093\u0001\u001a\u0006\b¶\u0001\u0010\u0095\u0001\"\u0005\b>\u0010\u0096\u0001R)\u0010º\u0001\u001a\u00030\u0091\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b¸\u0001\u0010\u0093\u0001\u001a\u0006\b¹\u0001\u0010\u0095\u0001\"\u0005\bb\u0010\u0096\u0001R)\u0010Á\u0001\u001a\u00030»\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0005\b\u0018\u0010À\u0001R)\u0010Ä\u0001\u001a\u00030»\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\bÂ\u0001\u0010½\u0001\u001a\u0006\bÃ\u0001\u0010¿\u0001\"\u0005\b'\u0010À\u0001R)\u0010Ë\u0001\u001a\u00030Å\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0005\b>\u0010Ê\u0001R)\u0010Î\u0001\u001a\u00030Å\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\bÌ\u0001\u0010Ç\u0001\u001a\u0006\bÍ\u0001\u0010É\u0001\"\u0005\b\u0011\u0010Ê\u0001R)\u0010Ñ\u0001\u001a\u00030Å\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\bÏ\u0001\u0010Ç\u0001\u001a\u0006\bÐ\u0001\u0010É\u0001\"\u0005\b\u0013\u0010Ê\u0001R(\u0010Ó\u0001\u001a\u00030\u0091\u00018\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0006\bÒ\u0001\u0010\u0093\u0001\u001a\u0005\br\u0010\u0095\u0001\"\u0005\bz\u0010\u0096\u0001R(\u0010Ö\u0001\u001a\u00020H8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\bÔ\u0001\u0010\u0085\u0001\u001a\u0006\bÕ\u0001\u0010\u0087\u0001\"\u0005\b'\u0010\u0088\u0001R)\u0010Ý\u0001\u001a\u00030×\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0005\b=\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R(\u0010ß\u0001\u001a\u00030Å\u00018\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0005\b#\u0010Ç\u0001\u001a\u0006\bÞ\u0001\u0010É\u0001\"\u0005\b\u0018\u0010Ê\u0001R(\u0010á\u0001\u001a\u00030Å\u00018\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0005\b\u000e\u0010Ç\u0001\u001a\u0006\bà\u0001\u0010É\u0001\"\u0005\b'\u0010Ê\u0001R(\u0010ç\u0001\u001a\u00030â\u00018\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0005\bN\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001\"\u0005\b\u0018\u0010æ\u0001R)\u0010ê\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b¡\u0001\u0010{\u001a\u0006\bè\u0001\u0010¯\u0001\"\u0005\bé\u0001\u0010?R\u001b\u0010í\u0001\u001a\u0005\u0018\u00010ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b9\u0010ì\u0001R\u001c\u0010î\u0001\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010Ø\u0001R\u001c\u0010ï\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0093\u0001R'\u0010ò\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b¾\u0001\u0010{\u001a\u0006\bð\u0001\u0010¯\u0001\"\u0005\bñ\u0001\u0010?R'\u0010õ\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bÃ\u0001\u0010{\u001a\u0006\bó\u0001\u0010¯\u0001\"\u0005\bô\u0001\u0010?R&\u0010ö\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bä\u0001\u0010r\u001a\u0005\bö\u0001\u0010t\"\u0005\b÷\u0001\u0010\u0012R)\u0010û\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bø\u0001\u0010{\u001a\u0006\bù\u0001\u0010¯\u0001\"\u0005\bú\u0001\u0010?R)\u0010þ\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u008d\u0001\u0010{\u001a\u0006\bü\u0001\u0010¯\u0001\"\u0005\bý\u0001\u0010?R)\u0010\u0081\u0002\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b§\u0001\u0010{\u001a\u0006\bÿ\u0001\u0010¯\u0001\"\u0005\b\u0080\u0002\u0010?R)\u0010\u0084\u0002\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u009c\u0001\u0010{\u001a\u0006\b\u0082\u0002\u0010¯\u0001\"\u0005\b\u0083\u0002\u0010?R&\u0010\u0085\u0002\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010r\u001a\u0005\b\u0085\u0002\u0010t\"\u0005\b\u0086\u0002\u0010\u0012R&\u0010\u0087\u0002\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¶\u0001\u0010r\u001a\u0005\b\u0087\u0002\u0010t\"\u0005\b\u0088\u0002\u0010\u0012R(\u0010d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0094\u0001\u0010{\u001a\u0006\b\u0089\u0002\u0010¯\u0001\"\u0005\b\u008a\u0002\u0010?RK\u0010\u0092\u0002\u001a$\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u008b\u0002j\u0011\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u008c\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b³\u0001\u0010\u008d\u0002\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002\"\u0006\b\u0090\u0002\u0010\u0091\u0002R&\u0010\u0095\u0002\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¹\u0001\u0010r\u001a\u0005\b\u0093\u0002\u0010t\"\u0005\b\u0094\u0002\u0010\u0012R+\u0010\u009a\u0002\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÕ\u0001\u0010\u0096\u0002\u001a\u0006\bø\u0001\u0010\u0097\u0002\"\u0006\b\u0098\u0002\u0010\u0099\u0002R,\u0010¡\u0002\u001a\u0005\u0018\u00010\u009b\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010\u009c\u0002\u001a\u0006\b\u009d\u0002\u0010\u009e\u0002\"\u0006\b\u009f\u0002\u0010 \u0002R\u0018\u0010¢\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÍ\u0001\u0010rR\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010£\u0002R\u0019\u0010¤\u0002\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010{R\u001c\u0010§\u0002\u001a\u0005\u0018\u00010¥\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010¦\u0002R\u001b\u0010©\u0002\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010¨\u0002R\u0017\u0010ª\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010rR\u0019\u0010\u00ad\u0002\u001a\u00030«\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\n\u0010¬\u0002R\u0019\u0010°\u0002\u001a\u00030®\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010¯\u0002R&\u0010³\u0002\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b\f\u0010{\u001a\u0006\b±\u0002\u0010¯\u0001\"\u0005\b²\u0002\u0010?R(\u0010¶\u0002\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b\u001b\u0010{\u001a\u0006\b´\u0002\u0010¯\u0001\"\u0005\bµ\u0002\u0010?R\u0017\u0010·\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010rR\u0017\u0010¸\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010rR\u001b\u0010»\u0002\u001a\u0005\u0018\u00010¹\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b*\u0010º\u0002R\u001a\u0010½\u0002\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\b\u0010¼\u0002¨\u0006¿\u0002"}, d2 = {"Lcom/paytmbank/paymentsBank/passcode/BankPasscodeActivity;", "Lcom/paytmbank/paymentsBank/Z;", "Lcom/paytmbank/bankCommon/utils/PinEntryView$RFQ3AA8;", "Lcom/paytmbank/paymentsBank/biometricAuthWall/AAnYcst$MY3jR;", "Lcom/paytmbank/paymentsBank/twofa/PBServiceDelegate;", "<init>", "()V", "", "k0", "v0", "d0", "l0", "f0", "t0", SFMiYa.DEBIT_BANK, "", "doShow", "d", "(Z)V", "e", "", "errorCode", "", "errString", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(ILjava/lang/String;)V", "q0", "g0", "r0", "u0", "Lcom/paytmbank/paymentsBank/M0;", "verifyPasscodeM", "(Lcom/paytmbank/paymentsBank/M0;)V", "p0", "s0", SFMiYa.CREDIT_BANK, "o0", "bankTokenPassed", "logIdTokenPassed", "b", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/String;", "j0", "x0", "n0", "LG8/SFMiYa;", "slfdModel", "(LG8/SFMiYa;)V", "e0", "LG8/AliKj1I;", "fdTrialRedeemAmount", "(LG8/AliKj1I;)V", "passcode", "isBiometricFlow", "(Ljava/lang/String;Z)V", "c0", "Landroid/net/ConnectivityManager$NetworkCallback;", "G", "()Landroid/net/ConnectivityManager$NetworkCallback;", "m0", "y0", "B", "c", "(Ljava/lang/String;)V", "digit", "onResume", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "h0", "i0", "Landroid/widget/ImageView;", SFConstants.VIEW, "", "up", "(Landroid/widget/ImageView;F)V", "w0", "E", "onDestroy", "token", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/paymentsBank/pblibalias/BankNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "isError", "isUserCancelled", "logIdToken", "logIdTokenExpires", "(Ljava/lang/String;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "colorId", "(I)V", "onBackPressed", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "f", PaymentBankConstants.BIOMETRIC_XCODE, "flowType", "(ILjava/lang/String;Ljava/lang/String;)V", "ivString", "encryptedData", "(Ljava/lang/String;Ljava/lang/String;)V", "onStart", "onStop", "Lcom/paytmbank/paymentsBank/twofa/PBSucess;", "pbSuccess", "onSuccess", "(Lcom/paytmbank/paymentsBank/twofa/PBSucess;)V", "Lcom/paytmbank/paymentsBank/twofa/PBFailure;", "onError", "(ZLcom/paytmbank/paymentsBank/twofa/PBFailure;)V", "Z", "getBankScopeSingleUseTokenRequired", "()Z", "setBankScopeSingleUseTokenRequired", "bankScopeSingleUseTokenRequired", "Lcom/paytmbank/bankCommon/utils/PasscodeEncryption;", "Lcom/paytmbank/bankCommon/utils/PasscodeEncryption;", "mPasscodeEncrytion", "g", "Ljava/lang/String;", "source", "Lcom/paytmbank/paymentsBank/o0;", "h", "Lcom/paytmbank/paymentsBank/o0;", "b0", "()Lcom/paytmbank/paymentsBank/o0;", "(Lcom/paytmbank/paymentsBank/o0;)V", "viewModel", "i", "Landroid/widget/ImageView;", "I", "()Landroid/widget/ImageView;", "(Landroid/widget/ImageView;)V", "img_back", "Lcom/paytmbank/bankCommon/utils/PinEntryView;", "j", "Lcom/paytmbank/bankCommon/utils/PinEntryView;", "N", "()Lcom/paytmbank/bankCommon/utils/PinEntryView;", "(Lcom/paytmbank/bankCommon/utils/PinEntryView;)V", "pinEntryView", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "S", "()Landroid/widget/TextView;", "(Landroid/widget/TextView;)V", "tvPassCodeError", "l", "Q", "tvForgotPass", SFMiYa.CHANNELS_MERCHANT_TYPE, "P", "titlePasscodeScreen", "Landroid/widget/Button;", "n", "Landroid/widget/Button;", "F", "()Landroid/widget/Button;", "(Landroid/widget/Button;)V", "btnProceed", "o", "LG8/SFMiYa;", "O", "()LG8/SFMiYa;", "p", "LG8/AliKj1I;", "H", "()LG8/AliKj1I;", "q", "getEnteredAmount", "()Ljava/lang/String;", "setEnteredAmount", "enteredAmount", "r", "T", "tvRequestedAmount", "s", "R", "tvInterestEarned", "t", "U", "tvTotalTransferAmount", "Landroid/widget/RelativeLayout;", "u", "Landroid/widget/RelativeLayout;", "J", "()Landroid/widget/RelativeLayout;", "(Landroid/widget/RelativeLayout;)V", "interestWrapper", "v", "K", "interestWrapperInnerLayout", "Landroid/widget/LinearLayout;", "w", "Landroid/widget/LinearLayout;", "W", "()Landroid/widget/LinearLayout;", "(Landroid/widget/LinearLayout;)V", "twoFaFdLayout", "x", "X", "twoFaFdLayoutInner", "y", "Y", "twoFaFdTogglelayout", "z", "twoFaFdViewDetailTextView", PaymentBankConstants.EXTRA_ALL_SLFD, "V", "twoFaFDViewDetailArrowView", "Landroid/view/View;", "Landroid/view/View;", "a0", "()Landroid/view/View;", "setTwofaFdFooterLayout", "(Landroid/view/View;)V", "twofaFdFooterLayout", "getCenterHeaderWrapperLL", "centerHeaderWrapperLL", "getLeftHeaderWrapperLL", "leftHeaderWrapperLL", "Landroid/widget/CheckBox;", "Landroid/widget/CheckBox;", "L", "()Landroid/widget/CheckBox;", "(Landroid/widget/CheckBox;)V", "mBtnShowHide", "getFrom", "setFrom", "from", "Lcom/paytmbank/paymentsBank/E;", "Lcom/paytmbank/paymentsBank/E;", "mBioMetricViewModel", "fingerTouchView", "fingerErrorView", "getBridgeredemAmt", "setBridgeredemAmt", "bridgeredemAmt", "getBridgeinterstEarned", "setBridgeinterstEarned", "bridgeinterstEarned", PaymentBankConstants.ARG_BANK_IS_SINGLE_USE_TOKEN, "setSingleUseToken", "M", "getScope", "setScope", "scope", "getClientId", "setClientId", "clientId", "getUserToken", "setUserToken", "userToken", "getJwToken", "setJwToken", "jwToken", "isBiometricFlowEnable", "setBiometricFlowEnable", "isFogetPasscodeFlowEnable", "setFogetPasscodeFlowEnable", "getFlowType", "setFlowType", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "getPulseMap", "()Ljava/util/HashMap;", "setPulseMap", "(Ljava/util/HashMap;)V", "pulseMap", "getManualBackPress", "setManualBackPress", "manualBackPress", "Lcom/paytmbank/paymentsBank/twofa/PBServiceDelegate;", "()Lcom/paytmbank/paymentsBank/twofa/PBServiceDelegate;", "setPbServiceDelegate", "(Lcom/paytmbank/paymentsBank/twofa/PBServiceDelegate;)V", "pbServiceDelegate", "Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel;", "Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel;", "getPB2FAWidgetModel", "()Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel;", "setPB2FAWidgetModel", "(Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel;)V", "pB2FAWidgetModel", "isConfigDataInModel", "Lcom/paytmbank/paymentsBank/M0;", "contextId", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "contextMetaData", "Ljava/lang/Boolean;", "isLogIdToken", "isFlowFromSessionTimedOut", "Lkotlinx/coroutines/QLaNltKD;", "Lkotlinx/coroutines/QLaNltKD;", "cScope", "Lkotlinx/coroutines/QChIE25g;", "Lkotlinx/coroutines/QChIE25g;", "exceptionHandler", "getScreenTitle", "setScreenTitle", "screenTitle", "getScreenSubtitle", "setScreenSubtitle", "screenSubtitle", "isReceiverRegistered", "isOpenWifiEnabled", "Landroid/net/ConnectivityManager;", "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/net/ConnectivityManager$NetworkCallback;", "networkCallback", "MY3jR", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BankPasscodeActivity extends Z implements PinEntryView.RFQ3AA8, com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR, PBServiceDelegate {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    public ImageView twoFaFDViewDetailArrowView;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    public View twofaFdFooterLayout;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    public LinearLayout centerHeaderWrapperLL;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    public LinearLayout leftHeaderWrapperLL;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    public CheckBox mBtnShowHide;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    public String from;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    public E mBioMetricViewModel;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    public View fingerTouchView;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    public TextView fingerErrorView;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    public HashMap pulseMap;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    public boolean manualBackPress;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    public PBServiceDelegate pbServiceDelegate;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    public PB2FAWidgetModel pB2FAWidgetModel;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public boolean isConfigDataInModel;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    public VerifyPasscodeM verifyPasscodeM;

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    public String contextId;

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    public JSONObject contextMetaData;

    /* JADX INFO: renamed from: c0, reason: collision with root package name and from kotlin metadata */
    public boolean isFlowFromSessionTimedOut;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public boolean bankScopeSingleUseTokenRequired;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public PasscodeEncryption mPasscodeEncrytion;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public String source;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public o0 viewModel;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    public boolean isReceiverRegistered;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public ImageView img_back;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    public boolean isOpenWifiEnabled;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public PinEntryView pinEntryView;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    public ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public TextView tvPassCodeError;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    public ConnectivityManager.NetworkCallback networkCallback;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public TextView tvForgotPass;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public TextView titlePasscodeScreen;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public Button btnProceed;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public G8.SFMiYa slfdModel;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public AliKj1I fdTrialRedeemAmount;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public TextView tvRequestedAmount;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public TextView tvInterestEarned;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public TextView tvTotalTransferAmount;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public RelativeLayout interestWrapper;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public RelativeLayout interestWrapperInnerLayout;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public LinearLayout twoFaFdLayout;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public LinearLayout twoFaFdLayoutInner;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public LinearLayout twoFaFdTogglelayout;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public TextView twoFaFdViewDetailTextView;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final String f2008m0 = "desc";

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final String f2009n0 = "hintAbovePasscodeView";

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final String f2010o0 = "from";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final String f2011p0 = "fd_flow";

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final String f2012q0 = "redeemFd";

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final String f2013r0 = "bank_scope_token_flag";

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final String f2014s0 = "is_biometric_flow_enable";

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final String f2015t0 = "is_forgot_passcode_flow_enable";

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final String f2016u0 = "scope";

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final String f2017v0 = "user_token";

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final String f2018w0 = "jw_token";

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final String f2019x0 = "client_id";

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final String f2020y0 = "two_fa_source";

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final String f2021z0 = "is_singleuse_token";

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final String f1997A0 = "flow_type";

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final String f1998B0 = "widget_model";

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final String f1999C0 = "pulse_map";

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final String f2000D0 = "cust_delegate";

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final String f2001E0 = "contextId";

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final String f2002F0 = "contextMetaData";

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final String f2003G0 = "isLogIdToken";

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final String f2004H0 = "AUTH_TYPE_FOR_DEB";

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final String f2005I0 = "IS_FLOW_FROM_SESSION_TIME_OUT";

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final int f2006J0 = 333333;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public String enteredAmount = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    public String bridgeredemAmt = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    public String bridgeinterstEarned = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    public boolean isSingleUseToken = true;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    public String scope = "";

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    public String clientId = "";

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    public String userToken = "";

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    public String jwToken = "";

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    public boolean isBiometricFlowEnable = true;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    public boolean isFogetPasscodeFlowEnable = true;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    public String flowType = "";

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    public Boolean isLogIdToken = Boolean.FALSE;

    /* JADX INFO: renamed from: d0, reason: collision with root package name and from kotlin metadata */
    public QLaNltKD cScope = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());

    /* JADX INFO: renamed from: e0, reason: collision with root package name and from kotlin metadata */
    public QChIE25g exceptionHandler = new N1vNRFSd(QChIE25g.mK94T);

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    public String screenTitle = "";

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    public String screenSubtitle = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ConnectivityManager.NetworkCallback {
        public AAnYcst() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            BankPasscodeActivity.this.B();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Runnable {
        public final /* synthetic */ boolean vo5p9AUA;

        public LNd998w(boolean z10) {
            this.vo5p9AUA = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                BankPasscodeActivity.this.N().getEditText().requestFocus();
                Object systemService = BankPasscodeActivity.this.getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                boolean z10 = this.vo5p9AUA;
                if (z10) {
                    inputMethodManager.showSoftInput(BankPasscodeActivity.this.N().getEditText(), 0);
                } else {
                    if (z10) {
                        return;
                    }
                    inputMethodManager.hideSoftInputFromWindow(BankPasscodeActivity.this.N().getWindowToken(), 0);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.paymentsBank.passcode.BankPasscodeActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(Activity ctx, VerifyPasscodeM verifyPasscodeM, int i10) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(verifyPasscodeM, "verifyPasscodeM");
            Intent intent = new Intent(ctx, (Class<?>) BankPasscodeActivity.class);
            intent.putExtra("configDataInModel", (Parcelable) verifyPasscodeM);
            intent.putExtra("flow", verifyPasscodeM.getFlow());
            ctx.startActivityForResult(intent, i10);
        }

        public final String bsO5Vo() {
            return BankPasscodeActivity.f2005I0;
        }

        public final String c1pvtY() {
            return BankPasscodeActivity.f2020y0;
        }

        public final String dUI84() {
            return BankPasscodeActivity.f2019x0;
        }

        public final void eLbhX59K(Activity ctx, String title, int i10, String redeemAmt, String totalInterstEarned, String from, boolean z10, String sourceValue, String str, boolean z11) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(redeemAmt, "redeemAmt");
            Intrinsics.checkNotNullParameter(totalInterstEarned, "totalInterstEarned");
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(sourceValue, "sourceValue");
            Intent intent = new Intent(ctx, (Class<?>) BankPasscodeActivity.class);
            intent.putExtra("l_code", n84TFkA9());
            intent.putExtra("title", title);
            intent.putExtra("r_token", true);
            intent.putExtra("redeemAmt", redeemAmt);
            intent.putExtra("intrstEarned", totalInterstEarned);
            intent.putExtra("flow", from);
            intent.putExtra("bank_scope", z10);
            intent.putExtra(SFMiYa.SOURCE_PARAM, sourceValue);
            intent.putExtra("ppb_header_position", IvVqPzQ.CENTER.toString());
            intent.putExtra(mTWLV(), str);
            intent.putExtra(oyaOvpOs(), z11);
            ctx.startActivityForResult(intent, i10);
        }

        public final String eszJ2B0a() {
            return BankPasscodeActivity.f2014s0;
        }

        public final void ivfTYNl(Activity ctx, String str, String str2, Boolean bool, Boolean bool2, String str3, String str4, String str5, String str6, String str7, Boolean bool3, int i10, String str8, boolean z10, HashMap map, PB2FAWidgetModel pB2FAWidgetModel, String str9, Map map2, Boolean bool4, boolean z11, boolean z12, boolean z13, String str10) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intent intent = new Intent(ctx, (Class<?>) BankPasscodeActivity.class);
            intent.setFlags(33554432);
            intent.putExtra("title", str);
            intent.putExtra(zPJpxWz(), str2);
            intent.putExtra(SFMiYa.SOURCE_PARAM, str8);
            intent.putExtra(eszJ2B0a(), bool);
            intent.putExtra(q1ORKN(), bool2);
            intent.putExtra(mTWLV(), str3);
            intent.putExtra(dUI84(), str4);
            intent.putExtra(jAM6dcNA(), str5);
            intent.putExtra(uYRSwDm(), str6);
            intent.putExtra(rJCQt16(), bool3);
            intent.putExtra(qLLw0g(), str7);
            intent.putExtra("bank_scope", z10);
            intent.putExtra("r_token", true);
            intent.putExtra(yxejkub(), map);
            intent.putExtra(rtsRj(), pB2FAWidgetModel);
            intent.putExtra(oyaOvpOs(), z11);
            intent.putExtra(bsO5Vo(), z12);
            intent.putExtra(PaymentBankConstants.ARG_PASSCODE_REQUESTING_VERTICAL_ID, str10);
            if (str9 != null) {
                intent.putExtra(BankPasscodeActivity.INSTANCE.oZ7qYn(), str9);
            }
            if (map2 != null) {
                intent.putExtra(BankPasscodeActivity.INSTANCE.rjljd6i(), (Serializable) map2);
            }
            if (bool4 != null) {
                intent.putExtra(BankPasscodeActivity.INSTANCE.uTIfLNK0(), bool4.booleanValue());
            }
            if (z13) {
                ctx.startActivityForResult(intent, i10);
            } else {
                ctx.startActivity(intent);
            }
        }

        public final String jAM6dcNA() {
            return BankPasscodeActivity.f2017v0;
        }

        public final String mTWLV() {
            return BankPasscodeActivity.f2016u0;
        }

        public final int n84TFkA9() {
            return BankPasscodeActivity.f2006J0;
        }

        public final String oZ7qYn() {
            return BankPasscodeActivity.f2001E0;
        }

        public final String oyaOvpOs() {
            return BankPasscodeActivity.f2004H0;
        }

        public final String q1ORKN() {
            return BankPasscodeActivity.f2015t0;
        }

        public final String qLLw0g() {
            return BankPasscodeActivity.f1997A0;
        }

        public final String rJCQt16() {
            return BankPasscodeActivity.f2021z0;
        }

        public final String rjljd6i() {
            return BankPasscodeActivity.f2002F0;
        }

        public final String rtsRj() {
            return BankPasscodeActivity.f1998B0;
        }

        public final String sMxPLer() {
            return BankPasscodeActivity.f2012q0;
        }

        public final String uTIfLNK0() {
            return BankPasscodeActivity.f2003G0;
        }

        public final String uYRSwDm() {
            return BankPasscodeActivity.f2018w0;
        }

        public final String yxejkub() {
            return BankPasscodeActivity.f1999C0;
        }

        public final void zDWsfFRp(Activity ctx, String title, String flow, int i10) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(flow, "flow");
            Intent intent = new Intent(ctx, (Class<?>) BankPasscodeActivity.class);
            intent.putExtra("l_code", n84TFkA9());
            intent.putExtra("title", title);
            intent.putExtra("flow", flow);
            intent.putExtra("ppb_header_position", IvVqPzQ.CENTER.toString());
            intent.putExtra(mTWLV(), FtRxP0tp.BANK_TRANSACTION.b());
            ctx.startActivityForResult(intent, i10);
        }

        public final String zPJpxWz() {
            return BankPasscodeActivity.f2008m0;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AbstractCoroutineContextElement implements QChIE25g {
        public N1vNRFSd(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getMessage();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2081a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Boolean f2083c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Boolean f2084d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ PBNetworkCustomError f2085e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f2086f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f2087g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f2088h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Boolean bool, Boolean bool2, PBNetworkCustomError pBNetworkCustomError, String str, String str2, String str3, Continuation continuation) {
            super(2, continuation);
            this.f2083c = bool;
            this.f2084d = bool2;
            this.f2085e = pBNetworkCustomError;
            this.f2086f = str;
            this.f2087g = str2;
            this.f2088h = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankPasscodeActivity.this.new RFQ3AA8(this.f2083c, this.f2084d, this.f2085e, this.f2086f, this.f2087g, this.f2088h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f2081a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!PBUtils.INSTANCE.biometricNotRequiredOrCannotEnable()) {
                GMtmhHQ.eszJ2B0a.aXYSYCVY(BankPasscodeActivity.this.b0().q621agW());
            }
            String str = BankPasscodeActivity.this.source;
            String str2 = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                String str3 = BankPasscodeActivity.this.source;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("source");
                } else {
                    str2 = str3;
                }
                if (str2.equals(BankPasscodeActivity.INSTANCE.c1pvtY()) && BankPasscodeActivity.this.getPbServiceDelegate() != null) {
                    Boolean bool = this.f2083c;
                    Intrinsics.checkNotNull(bool);
                    if (bool.booleanValue()) {
                        Boolean bool2 = this.f2084d;
                        Intrinsics.checkNotNull(bool2);
                        if (bool2.booleanValue()) {
                            PBServiceDelegate pbServiceDelegate = BankPasscodeActivity.this.getPbServiceDelegate();
                            if (pbServiceDelegate != null) {
                                pbServiceDelegate.onError(true, PBFailure.VALIDATE_PASSCODE_FAILURE);
                            }
                        } else {
                            PBFailure pBFailure = PBFailure.VALIDATE_PASSCODE_FAILURE;
                            pBFailure.setNetworkCustomError(this.f2085e);
                            PBServiceDelegate pbServiceDelegate2 = BankPasscodeActivity.this.getPbServiceDelegate();
                            if (pbServiceDelegate2 != null) {
                                pbServiceDelegate2.onError(false, pBFailure);
                            }
                        }
                    } else {
                        BankSharedPrefs.INSTANCE.set2FAPasscodeStatus(BankPasscodeActivity.this, PasscodeSetStatus.PASSCODE_SET.getPasscodeStatus());
                        PBSucess pBSucess = PBSucess.VALIDATE_PASSCODE_SUCCESS;
                        pBSucess.setToken(this.f2086f);
                        pBSucess.setLogIdToken(this.f2087g);
                        pBSucess.setLogIdTokenExpires(this.f2088h);
                        PBServiceDelegate pbServiceDelegate3 = BankPasscodeActivity.this.getPbServiceDelegate();
                        if (pbServiceDelegate3 != null) {
                            pbServiceDelegate3.onSuccess(pBSucess);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void D() {
        DeviceBindingConfig deviceBindingConfig = new DeviceBindingConfig("login", "passcode ppbl", MCUSO.eszJ2B0a());
        deviceBindingConfig.setForceDeviceBinding(true);
        DeviceBindingManager deviceBindingManager = new DeviceBindingManager(deviceBindingConfig);
        if (getIntent().getBooleanExtra(f2004H0, false)) {
            deviceBindingManager.initiateBankDeviceBinding(this, this);
        } else {
            deviceBindingManager.initiateDeviceBinding(this, this);
        }
    }

    private final void d0() {
        View view = this.fingerTouchView;
        Intrinsics.checkNotNull(view);
        view.setVisibility(8);
        TextView textView = this.fingerErrorView;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(8);
    }

    private final void f0() {
        if (PBUtils.haveBiometricAuthenticationCompatibility() && this.mBioMetricViewModel == null) {
            this.mBioMetricViewModel = (E) new KpPYc30(this).eszJ2B0a(E.class);
            t0();
            View view = this.fingerTouchView;
            if (view != null) {
                view.setOnClickListener(new View.OnClickListener() { // from class: J8.GU39Hcg
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        BankPasscodeActivity.a(this.njNibPNp, view2);
                    }
                });
            }
        }
    }

    private final void k0() {
        if (PBUtils.haveBiometricAuthenticationCompatibility() && this.isBiometricFlowEnable) {
            v0();
        } else {
            d0();
            e(true);
        }
    }

    private final void l0() {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        if (BankSharedPrefs.getEncryptedXCode(applicationContext) != null) {
            Context applicationContext2 = PaymentsBankHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2);
            String encryptedXCode = BankSharedPrefs.getEncryptedXCode(applicationContext2);
            Intrinsics.checkNotNull(encryptedXCode);
            if (encryptedXCode.length() != 0) {
                com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.C1276AAnYcst c1276AAnYcst = com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.rjljd6i;
                String string = getString(G8.YcaGN.pb_finger_print_login_header);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getString(G8.YcaGN.pb_finger_print_login_desc);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = getString(G8.YcaGN.pb_use_passcode);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst aAnYcst = new com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst(this, c1276AAnYcst.eszJ2B0a(string, "", string2, string3));
                Context applicationContext3 = PaymentsBankHelper.getImplListener().getApplicationContext();
                Intrinsics.checkNotNull(applicationContext3);
                String iv = BankSharedPrefs.getIv(applicationContext3);
                Intrinsics.checkNotNull(iv);
                Context applicationContext4 = PaymentsBankHelper.getImplListener().getApplicationContext();
                Intrinsics.checkNotNull(applicationContext4);
                String encryptedXCode2 = BankSharedPrefs.getEncryptedXCode(applicationContext4);
                Intrinsics.checkNotNull(encryptedXCode2);
                aAnYcst.dUI84(null, iv, encryptedXCode2, this);
                return;
            }
        }
        TextView textView = this.fingerErrorView;
        if (textView != null) {
            textView.setText("");
        }
        TextView textView2 = this.fingerErrorView;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        View view = this.fingerTouchView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private final void q0() {
        PBAuthStore.INSTANCE.setPbServiceDelegate(null);
    }

    private final void t0() {
        E e10 = this.mBioMetricViewModel;
        Intrinsics.checkNotNull(e10);
        e10.hdY4U1I().observe(this, new RNKsLmd() { // from class: J8.W7Cnq5
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                BankPasscodeActivity.a(this.njNibPNp, (Kuh1mAB7) obj);
            }
        });
    }

    private final void v0() {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        if (!Intrinsics.areEqual(BankSharedPrefs.checkBioMetricSettings(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_NOT_SETTUPED_YET), PaymentBankConstants.BIOMETRIC_SETTING_TURNED_ON)) {
            d0();
            e(true);
            return;
        }
        View view = this.fingerTouchView;
        Intrinsics.checkNotNull(view);
        view.setVisibility(0);
        TextView textView = this.fingerErrorView;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        TextView textView2 = this.fingerErrorView;
        Intrinsics.checkNotNull(textView2);
        textView2.setText("");
        l0();
    }

    public final void B() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: J8.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                BankPasscodeActivity.c(this.njNibPNp);
            }
        }, 100L);
    }

    public final void C() {
        String stringExtra;
        if (getIntent().hasExtra(PaymentBankConstants.EXTRA_ALL_SLFD)) {
            Serializable serializableExtra = getIntent().getSerializableExtra(PaymentBankConstants.EXTRA_ALL_SLFD);
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.paytmbank.paymentsBank.model.slfd.SlfdModel");
            b((G8.SFMiYa) serializableExtra);
            if (O() != null) {
                J().setVisibility(0);
                K().setVisibility(0);
                a(O());
                return;
            }
            return;
        }
        if (getIntent().hasExtra(PaymentBankConstants.EXTRA_FD_TRIAL_REDEEM_AMOUNT)) {
            Serializable serializableExtra2 = getIntent().getSerializableExtra(PaymentBankConstants.EXTRA_FD_TRIAL_REDEEM_AMOUNT);
            Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type com.paytmbank.paymentsBank.slfd.interestprojection.model.FDTrialRedeemAmount");
            b((AliKj1I) serializableExtra2);
            if (H() != null) {
                J().setVisibility(0);
                K().setVisibility(0);
                if (!getIntent().hasExtra(PaymentBankConstants.EXTRA_AMOUNT) || TextUtils.isEmpty(getIntent().getStringExtra(PaymentBankConstants.EXTRA_AMOUNT))) {
                    stringExtra = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
                } else {
                    stringExtra = getIntent().getStringExtra(PaymentBankConstants.EXTRA_AMOUNT);
                    Intrinsics.checkNotNull(stringExtra);
                }
                this.enteredAmount = stringExtra;
                a(H());
                return;
            }
            return;
        }
        String str = this.source;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("source");
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            String str3 = this.source;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
            } else {
                str2 = str3;
            }
            if (str2.equals(f2012q0)) {
                J().setVisibility(0);
                K().setVisibility(0);
                return;
            }
        }
        J().setVisibility(8);
        K().setVisibility(8);
    }

    public final void E() {
        TextView textView;
        PB2FAWidgetModel.PBWidgetFooterItem footerItem;
        TextView textView2;
        PB2FAWidgetModel.PBWidgetFooterItem footerItem2;
        Integer image;
        ImageView imageView;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        List<PB2FAWidgetModel.PBWidgetRowItem> rowList;
        try {
            PB2FAWidgetModel pB2FAWidgetModel = this.pB2FAWidgetModel;
            if (pB2FAWidgetModel == null || pB2FAWidgetModel.getRowList() == null) {
                return;
            }
            PB2FAWidgetModel pB2FAWidgetModel2 = this.pB2FAWidgetModel;
            String rightText = null;
            Integer numValueOf = (pB2FAWidgetModel2 == null || (rowList = pB2FAWidgetModel2.getRowList()) == null) ? null : Integer.valueOf(rowList.size());
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > 0) {
                J().setVisibility(0);
                Y().setVisibility(0);
                X().setVisibility(0);
                PB2FAWidgetModel pB2FAWidgetModel3 = this.pB2FAWidgetModel;
                List<PB2FAWidgetModel.PBWidgetRowItem> rowList2 = pB2FAWidgetModel3 != null ? pB2FAWidgetModel3.getRowList() : null;
                Intrinsics.checkNotNull(rowList2);
                for (PB2FAWidgetModel.PBWidgetRowItem pBWidgetRowItem : rowList2) {
                    View viewInflate = getLayoutInflater().inflate(G8.QLaNltKD.twofa_fd_break_down, (ViewGroup) null);
                    if (viewInflate != null && (textView5 = (TextView) viewInflate.findViewById(O0DWnU.accountTitleTv)) != null) {
                        textView5.setText(pBWidgetRowItem.getLeftTitle());
                    }
                    if (viewInflate != null && (textView4 = (TextView) viewInflate.findViewById(O0DWnU.accBalanceTv)) != null) {
                        textView4.setText(pBWidgetRowItem.getLeftSubTitle());
                    }
                    if (viewInflate != null && (textView3 = (TextView) viewInflate.findViewById(O0DWnU.amountTv)) != null) {
                        textView3.setText(pBWidgetRowItem.getRightText());
                    }
                    if (pBWidgetRowItem != null) {
                        try {
                            image = pBWidgetRowItem.getImage();
                        } catch (Exception e10) {
                            e10.getMessage();
                        }
                    } else {
                        image = null;
                    }
                    if (image != null && viewInflate != null && (imageView = (ImageView) viewInflate.findViewById(O0DWnU.bankLogoIv)) != null) {
                        Integer image2 = pBWidgetRowItem.getImage();
                        Intrinsics.checkNotNull(image2);
                        imageView.setImageDrawable(getDrawable(image2.intValue()));
                    }
                    X().addView(viewInflate, new LinearLayout.LayoutParams(-1, -2));
                }
                PB2FAWidgetModel pB2FAWidgetModel4 = this.pB2FAWidgetModel;
                if ((pB2FAWidgetModel4 != null ? pB2FAWidgetModel4.getFooterItem() : null) != null) {
                    a0().setVisibility(0);
                    View viewA0 = a0();
                    if (viewA0 != null && (textView2 = (TextView) viewA0.findViewById(O0DWnU.payeeNameTv)) != null) {
                        PB2FAWidgetModel pB2FAWidgetModel5 = this.pB2FAWidgetModel;
                        textView2.setText((pB2FAWidgetModel5 == null || (footerItem2 = pB2FAWidgetModel5.getFooterItem()) == null) ? null : footerItem2.getLeftText());
                    }
                    View viewA1 = a0();
                    if (viewA1 == null || (textView = (TextView) viewA1.findViewById(O0DWnU.totalAmountTv)) == null) {
                        return;
                    }
                    PB2FAWidgetModel pB2FAWidgetModel6 = this.pB2FAWidgetModel;
                    if (pB2FAWidgetModel6 != null && (footerItem = pB2FAWidgetModel6.getFooterItem()) != null) {
                        rightText = footerItem.getRightText();
                    }
                    textView.setText(rightText);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final Button F() {
        Button button = this.btnProceed;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("btnProceed");
        return null;
    }

    public final ConnectivityManager.NetworkCallback G() {
        AAnYcst aAnYcst = new AAnYcst();
        this.networkCallback = aAnYcst;
        Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type android.net.ConnectivityManager.NetworkCallback");
        return aAnYcst;
    }

    public final AliKj1I H() {
        AliKj1I aliKj1I = this.fdTrialRedeemAmount;
        if (aliKj1I != null) {
            return aliKj1I;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fdTrialRedeemAmount");
        return null;
    }

    public final ImageView I() {
        ImageView imageView = this.img_back;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("img_back");
        return null;
    }

    public final RelativeLayout J() {
        RelativeLayout relativeLayout = this.interestWrapper;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("interestWrapper");
        return null;
    }

    public final RelativeLayout K() {
        RelativeLayout relativeLayout = this.interestWrapperInnerLayout;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("interestWrapperInnerLayout");
        return null;
    }

    public final CheckBox L() {
        CheckBox checkBox = this.mBtnShowHide;
        if (checkBox != null) {
            return checkBox;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBtnShowHide");
        return null;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final PBServiceDelegate getPbServiceDelegate() {
        return this.pbServiceDelegate;
    }

    public final PinEntryView N() {
        PinEntryView pinEntryView = this.pinEntryView;
        if (pinEntryView != null) {
            return pinEntryView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pinEntryView");
        return null;
    }

    public final G8.SFMiYa O() {
        G8.SFMiYa sFMiYa = this.slfdModel;
        if (sFMiYa != null) {
            return sFMiYa;
        }
        Intrinsics.throwUninitializedPropertyAccessException("slfdModel");
        return null;
    }

    public final TextView P() {
        TextView textView = this.titlePasscodeScreen;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titlePasscodeScreen");
        return null;
    }

    public final TextView Q() {
        TextView textView = this.tvForgotPass;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvForgotPass");
        return null;
    }

    public final TextView R() {
        TextView textView = this.tvInterestEarned;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvInterestEarned");
        return null;
    }

    public final TextView S() {
        TextView textView = this.tvPassCodeError;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvPassCodeError");
        return null;
    }

    public final TextView T() {
        TextView textView = this.tvRequestedAmount;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvRequestedAmount");
        return null;
    }

    public final TextView U() {
        TextView textView = this.tvTotalTransferAmount;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvTotalTransferAmount");
        return null;
    }

    public final ImageView V() {
        ImageView imageView = this.twoFaFDViewDetailArrowView;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("twoFaFDViewDetailArrowView");
        return null;
    }

    public final LinearLayout W() {
        LinearLayout linearLayout = this.twoFaFdLayout;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("twoFaFdLayout");
        return null;
    }

    public final LinearLayout X() {
        LinearLayout linearLayout = this.twoFaFdLayoutInner;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("twoFaFdLayoutInner");
        return null;
    }

    public final LinearLayout Y() {
        LinearLayout linearLayout = this.twoFaFdTogglelayout;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("twoFaFdTogglelayout");
        return null;
    }

    public final TextView Z() {
        TextView textView = this.twoFaFdViewDetailTextView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("twoFaFdViewDetailTextView");
        return null;
    }

    public final View a0() {
        View view = this.twofaFdFooterLayout;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("twofaFdFooterLayout");
        return null;
    }

    public final o0 b0() {
        o0 o0Var = this.viewModel;
        if (o0Var != null) {
            return o0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // com.paytmbank.bankCommon.utils.PinEntryView.RFQ3AA8
    public void c(String passcode) {
        e(false);
        a(passcode, false);
    }

    public final void c0() {
        S().setVisibility(0);
        S().setText(getString(G8.YcaGN.check_your_network));
        h();
    }

    public final void d(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvPassCodeError = textView;
    }

    public final void e(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvRequestedAmount = textView;
    }

    public final void e0() {
        try {
            String str = this.source;
            String str2 = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                String str3 = this.source;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("source");
                } else {
                    str2 = str3;
                }
                if (str2.equals(f2012q0)) {
                    J().setVisibility(0);
                    K().setVisibility(0);
                    TextView textViewT = T();
                    int i10 = G8.YcaGN.rs_str;
                    textViewT.setText(getString(i10, this.bridgeredemAmt));
                    R().setText(getString(i10, this.bridgeinterstEarned));
                    U().setText(getString(i10, NUIvmoc.rtsRj.yTRok27e(Double.parseDouble(this.bridgeredemAmt) + Double.parseDouble(this.bridgeinterstEarned))));
                    return;
                }
            }
            J().setVisibility(8);
            K().setVisibility(8);
        } catch (Exception unused) {
            J().setVisibility(8);
            K().setVisibility(8);
        }
    }

    public final void f(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvTotalTransferAmount = textView;
    }

    public final void g(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.twoFaFdViewDetailTextView = textView;
    }

    public final void g0() {
        this.fingerTouchView = findViewById(O0DWnU.iv_fingerprint_validate);
        this.fingerErrorView = (TextView) findViewById(O0DWnU.tv_fingerprint_error);
    }

    public final void h0() {
        String str = this.source;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("source");
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str3 = this.source;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("source");
        } else {
            str2 = str3;
        }
        if (str2.equals(f2012q0)) {
            if (getIntent().hasExtra("redeemAmt")) {
                String stringExtra = getIntent().getStringExtra("redeemAmt");
                Intrinsics.checkNotNull(stringExtra);
                this.bridgeredemAmt = stringExtra;
            }
            if (getIntent().hasExtra("intrstEarned")) {
                String stringExtra2 = getIntent().getStringExtra("intrstEarned");
                Intrinsics.checkNotNull(stringExtra2);
                this.bridgeinterstEarned = stringExtra2;
            }
        }
    }

    public final void i0() {
        if (getIntent() == null) {
            return;
        }
        Intent intent = getIntent();
        String str = f2016u0;
        if (intent.hasExtra(str)) {
            this.scope = getIntent().getStringExtra(str);
        }
        Intent intent2 = getIntent();
        String str2 = f2017v0;
        if (intent2.hasExtra(str2)) {
            this.userToken = getIntent().getStringExtra(str2);
        }
        Intent intent3 = getIntent();
        String str3 = f2018w0;
        if (intent3.hasExtra(str3)) {
            this.jwToken = getIntent().getStringExtra(str3);
        }
        Intent intent4 = getIntent();
        String str4 = f2019x0;
        if (intent4.hasExtra(str4)) {
            this.clientId = getIntent().getStringExtra(str4);
        }
        Intent intent5 = getIntent();
        String str5 = f2021z0;
        if (intent5.hasExtra(str5)) {
            this.isSingleUseToken = getIntent().getBooleanExtra(str5, true);
        }
        Intent intent6 = getIntent();
        String str6 = f2014s0;
        if (intent6.hasExtra(str6)) {
            this.isBiometricFlowEnable = getIntent().getBooleanExtra(str6, true);
        }
        Intent intent7 = getIntent();
        String str7 = f2015t0;
        if (intent7.hasExtra(str7)) {
            this.isFogetPasscodeFlowEnable = getIntent().getBooleanExtra(str7, true);
        }
        Intent intent8 = getIntent();
        String str8 = f1999C0;
        if (intent8.hasExtra(str8)) {
            Intent intent9 = getIntent();
            this.pulseMap = (HashMap) (intent9 != null ? intent9.getSerializableExtra(str8) : null);
        }
        Intent intent10 = getIntent();
        String str9 = f1997A0;
        if (intent10.hasExtra(str9)) {
            this.flowType = getIntent().getStringExtra(str9);
        }
        this.pbServiceDelegate = PBAuthStore.INSTANCE.getPbServiceDelegate();
        Intent intent11 = getIntent();
        String str10 = f1998B0;
        if (intent11.hasExtra(str10)) {
            Serializable serializableExtra = getIntent().getSerializableExtra(str10);
            this.pB2FAWidgetModel = serializableExtra instanceof PB2FAWidgetModel ? (PB2FAWidgetModel) serializableExtra : null;
        }
        Intent intent12 = getIntent();
        String str11 = f2001E0;
        if (intent12.hasExtra(str11)) {
            this.contextId = getIntent().getStringExtra(str11);
        }
        Intent intent13 = getIntent();
        String str12 = f2002F0;
        if (intent13.hasExtra(str12)) {
            Serializable serializableExtra2 = getIntent().getSerializableExtra(str12);
            this.contextMetaData = serializableExtra2 != null ? new JSONObject((Map) serializableExtra2) : null;
        }
        Intent intent14 = getIntent();
        String str13 = f2003G0;
        if (intent14.hasExtra(str13)) {
            this.isLogIdToken = Boolean.valueOf(getIntent().getBooleanExtra(str13, false));
        }
    }

    public final void j0() {
        TextView textViewQ;
        a((TextView) findViewById(O0DWnU.titlePasscodeScreen));
        a((CheckBox) findViewById(O0DWnU.payment_bank_set_passcode_img_show_hide));
        a((LinearLayout) findViewById(O0DWnU.ll_center_header_wrapper));
        b((LinearLayout) findViewById(O0DWnU.ll_left_header_wrapper));
        a((ImageView) findViewById(O0DWnU.iv_back));
        n0();
        d((TextView) findViewById(O0DWnU.tv_passcode_error));
        b((TextView) findViewById(O0DWnU.tv_forgot_passcode));
        a((Button) findViewById(O0DWnU.btn_proceed));
        a((PinEntryView) findViewById(O0DWnU.otpView));
        N().setOnPinEnteredListener(this);
        if (!this.isFogetPasscodeFlowEnable && (textViewQ = Q()) != null) {
            textViewQ.setVisibility(8);
        }
        x0();
        AjKBk.eszJ2B0a(N(), getString(G8.YcaGN.pb_casa_accessibility_passcode_screen_passcode_view_desc), getString(G8.YcaGN.pb_casa_accessibility_passcode_screen_passcode_view_action));
        AjKBk.eszJ2B0a(Q(), getString(G8.YcaGN.pb_casa_accessibility_passcode_screen_forgot_passcode_button_desc), getString(G8.YcaGN.pb_casa_accessibility_passcode_screen_forgot_passcode_button_action));
        Q().setOnClickListener(new View.OnClickListener() { // from class: J8.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankPasscodeActivity.d(this.njNibPNp, view);
            }
        });
        AjKBk.eszJ2B0a(I(), getString(G8.YcaGN.pb_casa_accessibility_passcode_screen_back_button_desc), getString(G8.YcaGN.pb_casa_accessibility_passcode_screen_back_button_action));
        I().setOnClickListener(new View.OnClickListener() { // from class: J8.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankPasscodeActivity.e(this.njNibPNp, view);
            }
        });
        e((TextView) findViewById(O0DWnU.tv_requested_amount_value));
        c((TextView) findViewById(O0DWnU.tv_interest_earned_value));
        f((TextView) findViewById(O0DWnU.tv_total_transfer_amount_value));
        a((RelativeLayout) findViewById(O0DWnU.rl_int_wrapper));
        b((RelativeLayout) findViewById(O0DWnU.rl_int_wrapper_inner));
        c((LinearLayout) findViewById(O0DWnU.twafa_fd_layout));
        d((LinearLayout) findViewById(O0DWnU.twafa_fd_layout_inner));
        setTwofaFdFooterLayout(findViewById(O0DWnU.twofa_footer_layout_view));
        e((LinearLayout) findViewById(O0DWnU.twafa_fd_layout_toggle));
        g((TextView) findViewById(O0DWnU.passfdViewDetailTv));
        b((ImageView) findViewById(O0DWnU.passfdarrowIv));
        Z().setOnClickListener(new View.OnClickListener() { // from class: J8.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankPasscodeActivity.b(this.njNibPNp, view);
            }
        });
        V().setOnClickListener(new View.OnClickListener() { // from class: J8.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankPasscodeActivity.c(this.njNibPNp, view);
            }
        });
    }

    public final void m0() {
        try {
            if (this.isOpenWifiEnabled) {
                ConnectivityManager connectivityManager = this.connectivityManager;
                if (connectivityManager != null) {
                    connectivityManager.registerDefaultNetworkCallback(G());
                }
                this.isReceiverRegistered = true;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void n0() {
        PB2FAWidgetModel pB2FAWidgetModel = this.pB2FAWidgetModel;
        if (pB2FAWidgetModel != null ? Intrinsics.areEqual(pB2FAWidgetModel.getIsShowBackButton(), Boolean.FALSE) : false) {
            I().setVisibility(4);
        } else {
            I().setVisibility(0);
        }
    }

    public final void o0() {
        b0().vZ7b2().observe(this, new RNKsLmd() { // from class: J8.XbU7b
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                BankPasscodeActivity.a(this.njNibPNp, (U080F) obj);
            }
        });
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 7 && resultCode == -1 && data != null && data.hasExtra(PaymentBankConstants.FORGOT_PASSCODE_ACCESS_TOKEN) && PaymentsBankHelper.getImplListener().getAJRForgotPasscodeClass() != null) {
            Intent intent = new Intent(this, PaymentsBankHelper.getImplListener().getAJRForgotPasscodeClass());
            intent.putExtra(PaymentBankConstants.FORGOT_PASSCODE_ACCESS_TOKEN, data.getStringExtra(PaymentBankConstants.FORGOT_PASSCODE_ACCESS_TOKEN));
            startActivityForResult(intent, PaymentBankConstants.REQUEST_CODE_SET_PASSCODE_9856);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        String str;
        super.onBackPressed();
        PBServiceDelegate pBServiceDelegate = this.pbServiceDelegate;
        if (pBServiceDelegate != null) {
            pBServiceDelegate.onBankPasscodeBackPressed();
        }
        if (this.manualBackPress) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        a(null, null, bool, bool, null, null);
        String str2 = this.source;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("source");
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            String str3 = this.source;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
                str3 = null;
            }
            if (str3.equals(f2020y0)) {
                FtzTzIH2.aXYSYCVY(this, "passcode_screen_back", "passcode ppbl", this.pulseMap, this.flowType, this.scope);
                return;
            }
        }
        String str4 = this.source;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("source");
            str = null;
        } else {
            str = str4;
        }
        FtzTzIH2.eszJ2B0a(this, "passcode_screen_back", "passcode ppbl", str, "", CJRConstants.APP);
    }

    @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
    public void onBankPasscodeBackPressed() {
        PBServiceDelegate.MY3jR.eszJ2B0a(this);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0156  */
    /* JADX WARN: Code duplicated, block: B:36:0x015b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0160  */
    @Override // com.paytmbank.paymentsBank.Z, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String str;
        String str2;
        PBUtils pBUtils = PBUtils.INSTANCE;
        pBUtils.checkAndDisableScreenRecording(this);
        super.onCreate(savedInstanceState);
        setContentView(G8.QLaNltKD.activity_bank_passcode);
        Gyx10a.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, UjGBKKw.app_theme_color), true);
        String simpleName = Reflection.getOrCreateKotlinClass(BankPasscodeActivity.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        pBUtils.setEvents("screen_opened", simpleName);
        this.isOpenWifiEnabled = FOuNY.bsO5Vo();
        Object systemService = getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        Intent intent = getIntent();
        String str3 = f2010o0;
        if (intent.hasExtra(str3)) {
            this.from = getIntent().getStringExtra(str3);
        }
        Intent intent2 = getIntent();
        String str4 = f2016u0;
        if (intent2.hasExtra(str4) && !TextUtils.isEmpty(getIntent().getStringExtra(str4))) {
            String stringExtra = getIntent().getStringExtra(str4);
            Intrinsics.checkNotNull(stringExtra);
            this.scope = stringExtra;
        }
        this.mPasscodeEncrytion = new PasscodeEncryption();
        g0();
        this.bankScopeSingleUseTokenRequired = getIntent().getBooleanExtra("bank_scope", false);
        if (getIntent().hasExtra(f2009n0)) {
            ((TextView) findViewById(O0DWnU.hint_tv)).setVisibility(0);
        }
        if (getIntent().hasExtra(SFMiYa.SOURCE_PARAM)) {
            String stringExtra2 = getIntent().getStringExtra(SFMiYa.SOURCE_PARAM);
            Intrinsics.checkNotNull(stringExtra2);
            this.source = stringExtra2;
        } else {
            this.source = "";
        }
        h0();
        GU39Hcg.MY3jR mY3jR = GU39Hcg.eLbhX59K;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        a((o0) new KpPYc30(this, mY3jR.aXYSYCVY(application)).eszJ2B0a(o0.class));
        if (getIntent() == null || !getIntent().hasExtra("configDataInModel")) {
            i0();
        } else {
            Parcelable parcelableExtra = getIntent().getParcelableExtra("configDataInModel");
            Intrinsics.checkNotNull(parcelableExtra);
            a((VerifyPasscodeM) parcelableExtra);
        }
        j0();
        p0();
        s0();
        e0();
        C();
        u0();
        e(true);
        String str5 = this.source;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("source");
            str5 = null;
        }
        if (TextUtils.isEmpty(str5)) {
            str = this.source;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
                str2 = null;
            } else {
                str2 = str;
            }
            FtzTzIH2.eszJ2B0a(this, "passcode_screen_load_successful", "passcode ppbl", str2, "", CJRConstants.APP);
        } else {
            String str6 = this.source;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
                str6 = null;
            }
            if (str6.equals(f2020y0)) {
                FtzTzIH2.aXYSYCVY(this, "passcode_screen_load_successful", "passcode ppbl", this.pulseMap, this.flowType, this.scope);
            } else {
                str = this.source;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("source");
                    str2 = null;
                } else {
                    str2 = str;
                }
                FtzTzIH2.eszJ2B0a(this, "passcode_screen_load_successful", "passcode ppbl", str2, "", CJRConstants.APP);
            }
        }
        o0();
        f0();
        E();
        r0();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        PBAuthStore.INSTANCE.setPbServiceDelegate(null);
    }

    @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
    public void onError(boolean isUserCancelled, PBFailure error) {
        if (error != null) {
            error.name();
        }
        PBServiceDelegate pBServiceDelegate = this.pbServiceDelegate;
        if (pBServiceDelegate != null) {
            pBServiceDelegate.onError(isUserCancelled, error);
            q0();
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        k0();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (Intrinsics.areEqual(this.scope, FtRxP0tp.LOGIN.b())) {
            m0();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        y0();
        super.onStop();
    }

    @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
    public void onSuccess(PBSucess pbSuccess) {
        if (pbSuccess != null) {
            pbSuccess.name();
        }
        if (pbSuccess == PBSucess.DEVICE_BINDING_SUCCESS) {
            k0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    public final void p0() {
        if (getIntent() == null || !getIntent().hasExtra("title") || TextUtils.isEmpty(getIntent().getStringExtra("title"))) {
            String str = this.source;
            String str2 = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                String str3 = this.source;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("source");
                } else {
                    str2 = str3;
                }
                if (str2.equals(f2020y0)) {
                    this.screenTitle = getString(G8.YcaGN.enter_two_fa_passcode);
                } else if (this.screenTitle.length() == 0) {
                    this.screenTitle = getString(G8.YcaGN.enter_current_passcode);
                }
            } else if (this.screenTitle.length() == 0) {
                this.screenTitle = getString(G8.YcaGN.enter_current_passcode);
            }
        } else {
            String stringExtra = getIntent().getStringExtra("title");
            Intrinsics.checkNotNull(stringExtra);
            this.screenTitle = stringExtra;
        }
        P().setText(this.screenTitle);
    }

    public final void r0() {
        this.isFlowFromSessionTimedOut = false;
        Intent intent = getIntent();
        String str = f2005I0;
        if (intent.hasExtra(str)) {
            this.isFlowFromSessionTimedOut = getIntent().getBooleanExtra(str, false);
        }
        if (this.isFlowFromSessionTimedOut) {
            S().setVisibility(0);
            S().setText("You have been logged out from current session. Please enter passcode.");
        } else {
            S().setVisibility(4);
        }
        PBUtils.INSTANCE.sendCustomHawkeyeEvent(this, "BankPasscodeActivity", "2FA Login", "", "Inside setSessionTimeOutMessageIfApplicable isSessionTimedOut: " + this.isFlowFromSessionTimedOut);
    }

    public final void s0() {
        Intent intent = getIntent();
        String str = f2008m0;
        if (intent.hasExtra(str) && !TextUtils.isEmpty(getIntent().getStringExtra(str))) {
            this.screenSubtitle = getIntent().getStringExtra(str);
        }
        String str2 = this.screenSubtitle;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        TextView textView = (TextView) findViewById(O0DWnU.desc);
        textView.setText(this.screenSubtitle);
        textView.setVisibility(0);
    }

    public final void setTwofaFdFooterLayout(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.twofaFdFooterLayout = view;
    }

    public final void u0() {
        F().setOnClickListener(new View.OnClickListener() { // from class: J8.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankPasscodeActivity.f(this.njNibPNp, view);
            }
        });
        L().setOnClickListener(new View.OnClickListener() { // from class: J8.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankPasscodeActivity.g(this.njNibPNp, view);
            }
        });
    }

    public final void w0() {
        LinearLayout linearLayoutW = W();
        if (linearLayoutW != null && linearLayoutW.getVisibility() == 8) {
            LinearLayout linearLayoutW2 = W();
            if (linearLayoutW2 != null) {
                linearLayoutW2.setVisibility(0);
            }
            TextView textViewZ = Z();
            if (textViewZ != null) {
                textViewZ.setText(getString(G8.YcaGN.pb_pass_hide_payment_details));
            }
            ImageView imageViewV = V();
            if (imageViewV != null) {
                imageViewV.setContentDescription(getString(G8.YcaGN.pb_pass_hide_payment_details));
            }
            a(V(), 0.0f);
            return;
        }
        LinearLayout linearLayoutW3 = W();
        if (linearLayoutW3 != null) {
            linearLayoutW3.setVisibility(8);
        }
        TextView textViewZ2 = Z();
        if (textViewZ2 != null) {
            textViewZ2.setText(getString(G8.YcaGN.pb_pass_view_payment_details));
        }
        ImageView imageViewV2 = V();
        if (imageViewV2 != null) {
            imageViewV2.setContentDescription(getString(G8.YcaGN.pb_pass_view_payment_details));
        }
        a(V(), 1.0f);
        ImageView imageViewV3 = V();
        if (imageViewV3 != null) {
            imageViewV3.setImageDrawable(getDrawable(UvR31Td.pb_fd_pass_arrow_down_blue));
        }
    }

    public final void y0() {
        ConnectivityManager connectivityManager;
        try {
            if (this.isReceiverRegistered) {
                this.isReceiverRegistered = false;
                ConnectivityManager.NetworkCallback networkCallback = this.networkCallback;
                if (networkCallback == null || (connectivityManager = this.connectivityManager) == null) {
                    return;
                }
                connectivityManager.unregisterNetworkCallback(networkCallback);
            }
        } catch (IllegalArgumentException e10) {
            e10.getMessage();
        }
    }

    public static final void f(BankPasscodeActivity bankPasscodeActivity, View view) {
        String string = bankPasscodeActivity.N().getText().toString();
        if (string.length() != bankPasscodeActivity.N().getDigits()) {
            bankPasscodeActivity.S().setText(G8.YcaGN.pb_forgot_passwrd_invalid_passcode);
            bankPasscodeActivity.d(true);
        } else if (bankPasscodeActivity.getIntent().getBooleanExtra("r_token", false)) {
            bankPasscodeActivity.a(string, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    public static final void g(BankPasscodeActivity bankPasscodeActivity, View view) {
        BankPasscodeActivity bankPasscodeActivity2;
        String str = null;
        if (bankPasscodeActivity.L().isChecked()) {
            bankPasscodeActivity.L().setContentDescription(bankPasscodeActivity.getString(G8.YcaGN.pb_accessibility_show_passcode));
            String str2 = bankPasscodeActivity.source;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                FtzTzIH2.eszJ2B0a(bankPasscodeActivity, "passcode_show", "forgot passcode", "login", "", CJRConstants.APP);
            } else {
                String str3 = bankPasscodeActivity.source;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("source");
                    str3 = null;
                }
                if (str3.equals(f2020y0)) {
                    FtzTzIH2.aXYSYCVY(bankPasscodeActivity, "passcode_show", "forgot passcode", bankPasscodeActivity.pulseMap, bankPasscodeActivity.flowType, bankPasscodeActivity.scope);
                } else {
                    FtzTzIH2.eszJ2B0a(bankPasscodeActivity, "passcode_show", "forgot passcode", "login", "", CJRConstants.APP);
                }
            }
            bankPasscodeActivity.N().setMask(null);
            bankPasscodeActivity.N().setText(bankPasscodeActivity.N().getText().toString());
            return;
        }
        bankPasscodeActivity.L().setContentDescription(bankPasscodeActivity.getString(G8.YcaGN.pb_accessibility_hide_passcode));
        String str4 = bankPasscodeActivity.source;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("source");
            str4 = null;
        }
        if (TextUtils.isEmpty(str4)) {
            bankPasscodeActivity2 = bankPasscodeActivity;
            FtzTzIH2.eszJ2B0a(bankPasscodeActivity2, "passcode_hide", "forgot passcode", "login", "", CJRConstants.APP);
        } else {
            String str5 = bankPasscodeActivity.source;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
            } else {
                str = str5;
            }
            if (str.equals(f2020y0)) {
                FtzTzIH2.aXYSYCVY(bankPasscodeActivity, "passcode_hide", "forgot passcode", bankPasscodeActivity.pulseMap, bankPasscodeActivity.flowType, bankPasscodeActivity.scope);
                bankPasscodeActivity2 = bankPasscodeActivity;
            } else {
                bankPasscodeActivity2 = bankPasscodeActivity;
                FtzTzIH2.eszJ2B0a(bankPasscodeActivity2, "passcode_hide", "forgot passcode", "login", "", CJRConstants.APP);
            }
        }
        bankPasscodeActivity2.N().setMask("•");
        bankPasscodeActivity2.N().setText(bankPasscodeActivity2.N().getText().toString());
    }

    @Override // com.paytmbank.bankCommon.utils.PinEntryView.RFQ3AA8
    public void a(String digit) {
        d(false);
    }

    public final void b(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvForgotPass = textView;
    }

    public final void d(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.twoFaFdLayoutInner = linearLayout;
    }

    public final void e(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.twoFaFdTogglelayout = linearLayout;
    }

    private final void d(boolean doShow) {
        if (doShow) {
            a(UjGBKKw.fp_color_ffefef);
            S().setVisibility(0);
        } else {
            a(UjGBKKw.prv_passcode_color);
            S().setVisibility(4);
        }
    }

    public static final void e(BankPasscodeActivity bankPasscodeActivity, View view) {
        bankPasscodeActivity.manualBackPress = false;
        bankPasscodeActivity.onBackPressed();
    }

    public final void a(o0 o0Var) {
        Intrinsics.checkNotNullParameter(o0Var, "<set-?>");
        this.viewModel = o0Var;
    }

    public final void b(G8.SFMiYa sFMiYa) {
        Intrinsics.checkNotNullParameter(sFMiYa, "<set-?>");
        this.slfdModel = sFMiYa;
    }

    public final void c(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvInterestEarned = textView;
    }

    public final void a(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.img_back = imageView;
    }

    public final void b(AliKj1I aliKj1I) {
        Intrinsics.checkNotNullParameter(aliKj1I, "<set-?>");
        this.fdTrialRedeemAmount = aliKj1I;
    }

    public final void c(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.twoFaFdLayout = linearLayout;
    }

    public static final void c(BankPasscodeActivity bankPasscodeActivity, View view) {
        bankPasscodeActivity.w0();
    }

    private final void e(boolean doShow) {
        N().getEditText().postDelayed(new LNd998w(doShow), 200L);
    }

    public final void a(PinEntryView pinEntryView) {
        Intrinsics.checkNotNullParameter(pinEntryView, "<set-?>");
        this.pinEntryView = pinEntryView;
    }

    public final void b(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.interestWrapperInnerLayout = relativeLayout;
    }

    public static final void c(BankPasscodeActivity bankPasscodeActivity) {
        if (bankPasscodeActivity.isFinishing() || bankPasscodeActivity.isDestroyed() || !PBUtils.INSTANCE.isOpenWifi(false)) {
            return;
        }
        BgOcqi.eszJ2B0a.rjljd6i(false);
    }

    public final void a(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.titlePasscodeScreen = textView;
    }

    public final void b(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.twoFaFDViewDetailArrowView = imageView;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    public static final void d(BankPasscodeActivity bankPasscodeActivity, View view) {
        BankPasscodeActivity bankPasscodeActivity2;
        String str;
        String str2;
        String str3 = bankPasscodeActivity.source;
        String str4 = null;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("source");
            str3 = null;
        }
        if (TextUtils.isEmpty(str3)) {
            bankPasscodeActivity2 = bankPasscodeActivity;
            str = bankPasscodeActivity2.source;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
                str2 = null;
            } else {
                str2 = str;
            }
            FtzTzIH2.eszJ2B0a(bankPasscodeActivity2, "passcode_forgot", "passcode ppbl", str2, "", CJRConstants.APP);
        } else {
            String str5 = bankPasscodeActivity.source;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
                str5 = null;
            }
            if (str5.equals(f2020y0)) {
                bankPasscodeActivity2 = bankPasscodeActivity;
                FtzTzIH2.aXYSYCVY(bankPasscodeActivity2, "passcode_forgot", "passcode ppbl", bankPasscodeActivity.pulseMap, bankPasscodeActivity.flowType, bankPasscodeActivity.scope);
            } else {
                bankPasscodeActivity2 = bankPasscodeActivity;
                str = bankPasscodeActivity2.source;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("source");
                    str2 = null;
                } else {
                    str2 = str;
                }
                FtzTzIH2.eszJ2B0a(bankPasscodeActivity2, "passcode_forgot", "passcode ppbl", str2, "", CJRConstants.APP);
            }
        }
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        if (hicDZW.rJCQt16()) {
            Bundle bundle = new Bundle();
            String str6 = bankPasscodeActivity2.source;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
            } else {
                str4 = str6;
            }
            hicDZW.zPJpxWz(bankPasscodeActivity2, bundle, Intrinsics.areEqual(str4, f2020y0) ? bankPasscodeActivity2.flowType : PaymentBankConstants.DEFAULT_FLOW_TYPE_FORGOT_PASSCODE);
        }
    }

    public final void a(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.btnProceed = button;
    }

    public final void b(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.leftHeaderWrapperLL = linearLayout;
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void e(String flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        H8UuVVi.eszJ2B0a(this, "biometric_login", "login_failure", "keyInvalidated", "", "/bank/saving-account/login", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        TextView textView = this.fingerErrorView;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.fingerErrorView;
        if (textView2 != null) {
            textView2.setText(getString(G8.YcaGN.pb_biometric_changes_detected));
        }
        d(true);
        View view = this.fingerTouchView;
        if (view != null) {
            view.setVisibility(8);
        }
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        BankSharedPrefs.clearPreviousBiometricCaches(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
    }

    public final void a(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.interestWrapper = relativeLayout;
    }

    public final void b(Boolean bankTokenPassed, Boolean logIdTokenPassed) {
        PaymentsBankHelper.getImplListener().logHawkEyeEventForRootedDeviceCheck(this, "BankPasscodeActivity", "2FA_CallBack", "", a(bankTokenPassed, logIdTokenPassed));
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void f() {
        e(true);
    }

    public final void a(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.centerHeaderWrapperLL = linearLayout;
    }

    public final void a(CheckBox checkBox) {
        Intrinsics.checkNotNullParameter(checkBox, "<set-?>");
        this.mBtnShowHide = checkBox;
    }

    public static final void b(BankPasscodeActivity bankPasscodeActivity, View view) {
        bankPasscodeActivity.w0();
    }

    public final void a(VerifyPasscodeM verifyPasscodeM) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        this.isConfigDataInModel = true;
        this.verifyPasscodeM = verifyPasscodeM;
        String bankScopeValue = verifyPasscodeM.getBankScopeValue();
        Boolean boolValueOf4 = null;
        if (bankScopeValue != null) {
            boolValueOf = Boolean.valueOf(bankScopeValue.length() > 0);
        } else {
            boolValueOf = null;
        }
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            this.scope = verifyPasscodeM.getBankScopeValue();
        }
        String clientId = verifyPasscodeM.getClientId();
        if (clientId != null) {
            boolValueOf2 = Boolean.valueOf(clientId.length() > 0);
        } else {
            boolValueOf2 = null;
        }
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            this.clientId = verifyPasscodeM.getClientId();
        }
        String flowType = verifyPasscodeM.getFlowType();
        if (flowType != null) {
            boolValueOf3 = Boolean.valueOf(flowType.length() > 0);
        } else {
            boolValueOf3 = null;
        }
        Intrinsics.checkNotNull(boolValueOf3);
        if (boolValueOf3.booleanValue()) {
            this.flowType = verifyPasscodeM.getFlowType();
        }
        String source = verifyPasscodeM.getSource();
        if (source != null) {
            boolValueOf4 = Boolean.valueOf(source.length() > 0);
        }
        Intrinsics.checkNotNull(boolValueOf4);
        if (boolValueOf4.booleanValue()) {
            String source2 = verifyPasscodeM.getSource();
            Intrinsics.checkNotNull(source2);
            this.source = source2;
        }
        this.isSingleUseToken = verifyPasscodeM.getIsSingleUseToken();
        String title = verifyPasscodeM.getTitle();
        if (title == null) {
            title = "";
        }
        this.screenTitle = title;
        String subTitle = verifyPasscodeM.getSubTitle();
        this.screenSubtitle = subTitle != null ? subTitle : "";
    }

    public final void b(int errorCode, String errString) {
        H8UuVVi.eszJ2B0a(this, "biometric_first_setup", "biometric_validate_failure", errorCode + ": " + errString, "", "/bank/biometric_first_setup/validate_biometric", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        BankSharedPrefs.updateBiometricSettings(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
        if (errorCode == -1 || errorCode == 13 || errorCode == 10) {
            return;
        }
        E e10 = this.mBioMetricViewModel;
        Intrinsics.checkNotNull(e10);
        e10.wsnPLH().postValue(new G8.LNd998w(errorCode, errString));
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void d(String flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        if (flowType.equals("encryption_flow")) {
            b(-1, "onAuthenticationFailed");
        } else {
            H8UuVVi.eszJ2B0a(this, "biometric_login", "login_failure", "onAuthenticationFailed", "", "/bank/saving-account/login", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        }
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void b(String xCode) {
        Intrinsics.checkNotNullParameter(xCode, "xCode");
        a(xCode, true);
    }

    public final void a(ImageView view, float up2) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.clearAnimation();
        view.animate().rotation(up2 == 0.0f ? 180.0f : 0.0f);
    }

    public final void x0() {
    }

    public static final void a(BankPasscodeActivity bankPasscodeActivity, View view) {
        bankPasscodeActivity.l0();
    }

    public static final void a(BankPasscodeActivity bankPasscodeActivity, Kuh1mAB7 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        MY3jR mY3jR = (MY3jR) it2.eszJ2B0a();
        if (mY3jR != null && "Proceed FingerPrint".equals(mY3jR.eszJ2B0a()) && mY3jR.aXYSYCVY() != null) {
            com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.C1276AAnYcst c1276AAnYcst = com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.rjljd6i;
            String string = bankPasscodeActivity.getString(G8.YcaGN.pb_finger_print_signup_header);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = bankPasscodeActivity.getString(G8.YcaGN.pb_finger_print_signup_desc);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = bankPasscodeActivity.getString(G8.YcaGN.pb_cancel);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst aAnYcst = new com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst(bankPasscodeActivity, c1276AAnYcst.eszJ2B0a(string, "", string2, string3));
            String strAXYSYCVY = mY3jR.aXYSYCVY();
            Intrinsics.checkNotNull(strAXYSYCVY);
            aAnYcst.uYRSwDm(bankPasscodeActivity, strAXYSYCVY);
            H8UuVVi.eszJ2B0a(bankPasscodeActivity, "biometric_first_setup", "biometric_validate_success", "", "", "/bank/biometric_first_setup/validate_biometric", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
            return;
        }
        if (mY3jR == null || !mY3jR.eszJ2B0a().equals("Will do it later")) {
            return;
        }
        H8UuVVi.eszJ2B0a(bankPasscodeActivity, "biometric_first_setup", "intent_no", "", "", "/bank/biometric_first_setup", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        BankSharedPrefs.updateBiometricSettings(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
    }

    public final void a(String token, PBNetworkCustomError error, Boolean isError, Boolean isUserCancelled, String logIdToken, String logIdTokenExpires) {
        if (this.source == null) {
            Intrinsics.throwUninitializedPropertyAccessException("source");
        }
        Lx1jI.zDWsfFRp(this.cScope, this.exceptionHandler, null, new RFQ3AA8(isError, isUserCancelled, error, token, logIdToken, logIdTokenExpires, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x021e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0222  */
    /* JADX WARN: Code duplicated, block: B:83:0x0227  */
    public static final void a(BankPasscodeActivity bankPasscodeActivity, U080F u080f) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (u080f != null) {
            bankPasscodeActivity.h();
            if (u080f.eLbhX59K() == G8.U080F.SUCCESS) {
                if (bankPasscodeActivity.isFlowFromSessionTimedOut) {
                    PDCSingletonHolder.getInstance().setTokenRefreshInNative(true);
                } else {
                    PDCSingletonHolder.getInstance().setTokenRefreshInNative(false);
                }
                Object objEszJ2B0a = u080f.eszJ2B0a();
                Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type com.paytmbank.bankCommon.data.bankscope.mode.tokengeneration.TokenData");
                O5Z56VT6 o5z56vt6 = (O5Z56VT6) objEszJ2B0a;
                String accessToken = o5z56vt6.getAccessToken();
                if (!bankPasscodeActivity.b0().pYrsb() && accessToken != null) {
                    BankTokenManager.INSTANCE.setToken(accessToken);
                    String stringExtra = bankPasscodeActivity.getIntent().getStringExtra(PaymentBankConstants.ARG_PASSCODE_REQUESTING_VERTICAL_ID);
                    if (stringExtra != null) {
                        VI3TfJlk.eszJ2B0a.zPJpxWz(PBCommonNetworkCall.VerticalId.valueOf(stringExtra));
                    }
                }
                String logIdToken = o5z56vt6.getLogIdToken();
                String logIdTokenExpires = o5z56vt6.getLogIdTokenExpires();
                bankPasscodeActivity.b(Boolean.valueOf(!(accessToken == null || accessToken.length() == 0)), Boolean.valueOf(!(logIdToken == null || logIdToken.length() == 0)));
                H8UuVVi.eszJ2B0a(bankPasscodeActivity, "biometric_settings_setup", "passcode_input_sucess", "", "", "/bank/biometric_settings_setup/validate_passcode", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
                String str8 = bankPasscodeActivity.source;
                if (str8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("source");
                    str8 = null;
                }
                if (TextUtils.isEmpty(str8)) {
                    str3 = bankPasscodeActivity.source;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("source");
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    FtzTzIH2.eszJ2B0a(bankPasscodeActivity, "passcode_right", "passcode ppbl", str4, "", CJRConstants.APP);
                } else {
                    String str9 = bankPasscodeActivity.source;
                    if (str9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("source");
                        str9 = null;
                    }
                    if (str9.equals(f2020y0)) {
                        FtzTzIH2.aXYSYCVY(bankPasscodeActivity, "passcode_right", "passcode ppbl", bankPasscodeActivity.pulseMap, bankPasscodeActivity.flowType, bankPasscodeActivity.scope);
                    } else {
                        str3 = bankPasscodeActivity.source;
                        if (str3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("source");
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        FtzTzIH2.eszJ2B0a(bankPasscodeActivity, "passcode_right", "passcode ppbl", str4, "", CJRConstants.APP);
                    }
                }
                Intent intent = new Intent();
                if (bankPasscodeActivity.getIntent().hasExtra("flow") && Intrinsics.areEqual(bankPasscodeActivity.getIntent().getStringExtra("flow"), PaymentBankConstants.FLOW_BIOMETRIC)) {
                    String strQ621agW = bankPasscodeActivity.b0().q621agW();
                    Boolean bool = Boolean.FALSE;
                    str5 = logIdToken;
                    str6 = logIdTokenExpires;
                    bankPasscodeActivity.a(strQ621agW, null, bool, bool, str5, str6);
                    Intent intent2 = new Intent();
                    intent2.putExtra(PaymentBankConstants.BIOMETRIC_XCODE, bankPasscodeActivity.b0().q621agW());
                    bankPasscodeActivity.setResult(-1, intent2);
                    bankPasscodeActivity.manualBackPress = true;
                    bankPasscodeActivity.finish();
                } else {
                    str5 = logIdToken;
                    str6 = logIdTokenExpires;
                }
                if (bankPasscodeActivity.getIntent().hasExtra("flow") && Intrinsics.areEqual(bankPasscodeActivity.getIntent().getStringExtra("flow"), PaymentBankConstants.FLOW_H5)) {
                    Boolean bool2 = Boolean.FALSE;
                    str7 = accessToken;
                    bankPasscodeActivity.a(str7, null, bool2, bool2, str5, str6);
                    Intent intent3 = new Intent();
                    intent3.putExtra("passcode", str7);
                    bankPasscodeActivity.setResult(-1, intent3);
                    bankPasscodeActivity.manualBackPress = true;
                    bankPasscodeActivity.finish();
                } else {
                    str7 = accessToken;
                }
                if (bankPasscodeActivity.getIntent().getBooleanExtra("r_token", false)) {
                    Boolean bool3 = Boolean.FALSE;
                    bankPasscodeActivity.a(str7, null, bool3, bool3, str5, str6);
                    intent.putExtra("passcode", str7);
                    bankPasscodeActivity.setResult(-1, intent);
                    bankPasscodeActivity.finish();
                    return;
                }
                if (bankPasscodeActivity.getIntent().hasExtra(PaymentBankConstants.ARG_REDIRECT_INTENT)) {
                    String strQ621agW2 = bankPasscodeActivity.b0().q621agW();
                    Boolean bool4 = Boolean.FALSE;
                    bankPasscodeActivity.a(strQ621agW2, null, bool4, bool4, str5, str6);
                    Parcelable parcelableExtra = bankPasscodeActivity.getIntent().getParcelableExtra(PaymentBankConstants.ARG_REDIRECT_INTENT);
                    Intrinsics.checkNotNull(parcelableExtra);
                    Intent intent4 = (Intent) parcelableExtra;
                    intent4.putExtra("passcode", bankPasscodeActivity.b0().q621agW());
                    bankPasscodeActivity.startActivity(intent4);
                    return;
                }
                Boolean bool5 = Boolean.FALSE;
                bankPasscodeActivity.a("", null, bool5, bool5, str5, str6);
                new Intent();
                bankPasscodeActivity.setResult(-1);
                bankPasscodeActivity.finish();
                return;
            }
            if (u080f.eLbhX59K() == G8.U080F.ERROR) {
                Throwable thAXYSYCVY = u080f.aXYSYCVY();
                Intrinsics.checkNotNull(thAXYSYCVY, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
                PBNetworkCustomError pBNetworkCustomError = (PBNetworkCustomError) thAXYSYCVY;
                pBNetworkCustomError.getStatusCode();
                bankPasscodeActivity.a(null, pBNetworkCustomError, Boolean.TRUE, Boolean.FALSE, null, null);
                String str10 = bankPasscodeActivity.source;
                if (str10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("source");
                    str10 = null;
                }
                if (TextUtils.isEmpty(str10)) {
                    str = bankPasscodeActivity.source;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("source");
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    FtzTzIH2.eszJ2B0a(bankPasscodeActivity, "passcode_wrong", "passcode ppbl", str2, "", CJRConstants.APP);
                } else {
                    String str11 = bankPasscodeActivity.source;
                    if (str11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("source");
                        str11 = null;
                    }
                    if (str11.equals(f2020y0)) {
                        FtzTzIH2.aXYSYCVY(bankPasscodeActivity, "passcode_wrong", "passcode ppbl", bankPasscodeActivity.pulseMap, bankPasscodeActivity.flowType, bankPasscodeActivity.scope);
                    } else {
                        str = bankPasscodeActivity.source;
                        if (str == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("source");
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        FtzTzIH2.eszJ2B0a(bankPasscodeActivity, "passcode_wrong", "passcode ppbl", str2, "", CJRConstants.APP);
                    }
                }
                H8UuVVi.eszJ2B0a(bankPasscodeActivity, "biometric_settings_setup", "passcode_input_failure", pBNetworkCustomError.getAlertMessage(), "", "/bank/biometric_settings_setup/validate_passcode", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
                bankPasscodeActivity.N().aXYSYCVY();
                pBNetworkCustomError.getStatusCode();
                if (pBNetworkCustomError.getStatusCode() != 4051 && pBNetworkCustomError.getStatusCode() != 1919) {
                    String alertMessage = pBNetworkCustomError.getAlertMessage();
                    if (alertMessage != null && alertMessage.length() != 0) {
                        if (pBNetworkCustomError.getStatusCode() == 1103 && bankPasscodeActivity.b0() != null && bankPasscodeActivity.b0().p5ixf7A()) {
                            bankPasscodeActivity.S().setText(bankPasscodeActivity.getString(G8.YcaGN.pb_passcode_changed));
                            Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
                            Intrinsics.checkNotNull(applicationContext);
                            BankSharedPrefs.clearPreviousBiometricCaches(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_NOT_SETTUPED_YET);
                            View view = bankPasscodeActivity.fingerTouchView;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                            TextView textView = bankPasscodeActivity.fingerErrorView;
                            if (textView != null) {
                                textView.setVisibility(8);
                            }
                        } else {
                            bankPasscodeActivity.S().setText(pBNetworkCustomError.getAlertMessage());
                        }
                        bankPasscodeActivity.d(true);
                        return;
                    }
                    p497q7.Lx1jI.iu8f9oI(bankPasscodeActivity, bankPasscodeActivity.getString(G8.YcaGN.error), bankPasscodeActivity.getString(G8.YcaGN.some_went_wrong));
                    return;
                }
                bankPasscodeActivity.D();
                return;
            }
            if (u080f.eLbhX59K() == G8.U080F.SESSION_EXPIRED) {
                PaymentsBankHelper.getImplListener().handleSessionTimeOut(bankPasscodeActivity, "", new Bundle(), null, false, false);
            }
        }
    }

    public final String a(Boolean bankTokenPassed, Boolean logIdTokenPassed) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bankTokenPassed", bankTokenPassed);
        jSONObject.put("LogIdTokenPassed", logIdTokenPassed);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void a(int colorId) {
        if (N() != null) {
            N().setDigitBackground(colorId);
        }
    }

    public final void a(G8.SFMiYa slfdModel) {
        TextView textViewR = R();
        int i10 = G8.YcaGN.rs_str;
        NUIvmoc nUIvmoc = NUIvmoc.rtsRj;
        textViewR.setText(getString(i10, nUIvmoc.yTRok27e(slfdModel.getInterestEarned())));
        T().setText(getString(i10, nUIvmoc.yTRok27e(slfdModel.getNetInvestedAmount())));
        U().setText(getString(i10, nUIvmoc.yTRok27e(slfdModel.getNetInvestedAmount() + slfdModel.getInterestEarned())));
    }

    public final void a(AliKj1I fdTrialRedeemAmount) {
        try {
            double d10 = Double.parseDouble(this.enteredAmount);
            List fdList = fdTrialRedeemAmount.getFdList();
            Intrinsics.checkNotNull(fdList);
            Iterator it2 = fdList.iterator();
            double interestEarned = 0.0d;
            while (it2.hasNext()) {
                interestEarned += ((AliKj1I.MY3jR) it2.next()).getInterestEarned();
            }
            TextView textViewR = R();
            int i10 = G8.YcaGN.rs_str;
            NUIvmoc nUIvmoc = NUIvmoc.rtsRj;
            textViewR.setText(getString(i10, nUIvmoc.yTRok27e(interestEarned)));
            T().setText(getString(i10, this.enteredAmount));
            U().setText(getString(i10, nUIvmoc.yTRok27e(d10 + interestEarned)));
        } catch (Exception unused) {
            String str = this.source;
            String str2 = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                String str3 = this.source;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("source");
                } else {
                    str2 = str3;
                }
                if (str2.equals(f2012q0)) {
                    J().setVisibility(0);
                    K().setVisibility(0);
                    return;
                }
            }
            J().setVisibility(8);
            K().setVisibility(8);
        }
    }

    public final void a(String passcode, boolean isBiometricFlow) {
        BankPasscodeActivity bankPasscodeActivity;
        if (getIntent().hasExtra("flow") && Intrinsics.areEqual(getIntent().getStringExtra("flow"), PaymentBankConstants.FLOW_BIOMETRIC)) {
            BankPasscodeActivity bankPasscodeActivity2 = this;
            H8UuVVi.eszJ2B0a(bankPasscodeActivity2, "biometric_settings_setup", "passcode_input", "", "", "/bank/biometric_settings_setup/validate_passcode", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
            bankPasscodeActivity = bankPasscodeActivity2;
        } else {
            bankPasscodeActivity = this;
        }
        o0 o0VarB0 = bankPasscodeActivity.b0();
        Intrinsics.checkNotNull(passcode);
        o0VarB0.pRC4y(passcode);
        bankPasscodeActivity.b0().i8UtiT(isBiometricFlow);
        String str = bankPasscodeActivity.source;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("source");
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            String str3 = bankPasscodeActivity.source;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
            } else {
                str2 = str3;
            }
            if (str2.equals(f2020y0)) {
                bankPasscodeActivity.a(bankPasscodeActivity, bankPasscodeActivity.getString(G8.YcaGN.please_wait_progress_msg));
                String encryptedString = PasscodeEncryption.INSTANCE.getEncryptedString(passcode);
                if (p497q7.Lx1jI.eGN7m5(bankPasscodeActivity.getApplication())) {
                    o0 o0VarB1 = bankPasscodeActivity.b0();
                    String name = BankPasscodeActivity.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    o0VarB1.vY04b(encryptedString, name, bankPasscodeActivity.clientId, bankPasscodeActivity.userToken, bankPasscodeActivity.jwToken, bankPasscodeActivity.scope, bankPasscodeActivity.flowType, bankPasscodeActivity.isSingleUseToken, bankPasscodeActivity.contextId, bankPasscodeActivity.contextMetaData, bankPasscodeActivity.isLogIdToken);
                    return;
                }
                bankPasscodeActivity.c0();
                return;
            }
        }
        if (bankPasscodeActivity.isConfigDataInModel && bankPasscodeActivity.verifyPasscodeM != null) {
            bankPasscodeActivity.a(bankPasscodeActivity, bankPasscodeActivity.getString(G8.YcaGN.please_wait_progress_msg));
            String encryptedString2 = PasscodeEncryption.INSTANCE.getEncryptedString(passcode);
            if (p497q7.Lx1jI.eGN7m5(bankPasscodeActivity.getApplication())) {
                o0 o0VarB2 = bankPasscodeActivity.b0();
                String name2 = BankPasscodeActivity.class.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                VerifyPasscodeM verifyPasscodeM = bankPasscodeActivity.verifyPasscodeM;
                Intrinsics.checkNotNull(verifyPasscodeM);
                o0VarB2.n40GqHTQ(encryptedString2, name2, verifyPasscodeM);
                return;
            }
            bankPasscodeActivity.c0();
            return;
        }
        bankPasscodeActivity.a(bankPasscodeActivity, bankPasscodeActivity.getString(G8.YcaGN.please_wait_progress_msg));
        String encryptedString3 = PasscodeEncryption.INSTANCE.getEncryptedString(passcode);
        if (p497q7.Lx1jI.eGN7m5(bankPasscodeActivity.getApplication())) {
            o0 o0VarB3 = bankPasscodeActivity.b0();
            String name3 = BankPasscodeActivity.class.getName();
            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
            o0VarB3.ueK9oLv(encryptedString3, name3, bankPasscodeActivity.scope);
            return;
        }
        bankPasscodeActivity.c0();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    /* JADX WARN: Code duplicated, block: B:12:0x0014  */
    private final void a(int errorCode, String errString) {
        if (errorCode == 7) {
            View view = this.fingerTouchView;
            Intrinsics.checkNotNull(view);
            view.setVisibility(8);
            TextView textView = this.fingerErrorView;
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s %s", Arrays.copyOf(new Object[]{getString(G8.YcaGN.bank_fingerprint_access), errString}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            TextView textView2 = this.fingerErrorView;
            Intrinsics.checkNotNull(textView2);
            textView2.setText(str);
            d(true);
        } else if (errorCode == 13) {
            f();
        } else if (errorCode == 9) {
            View view2 = this.fingerTouchView;
            Intrinsics.checkNotNull(view2);
            view2.setVisibility(8);
            TextView textView3 = this.fingerErrorView;
            Intrinsics.checkNotNull(textView3);
            textView3.setVisibility(0);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%s %s", Arrays.copyOf(new Object[]{getString(G8.YcaGN.bank_fingerprint_access), errString}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            TextView textView4 = this.fingerErrorView;
            Intrinsics.checkNotNull(textView4);
            textView4.setText(str2);
            d(true);
        } else if (errorCode == 10) {
            f();
        }
        H8UuVVi.eszJ2B0a(this, "biometric_login", "login_failure", errString, "", "/bank/saving-account/login", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void a(int errorCode, String errString, String flowType) {
        Intrinsics.checkNotNullParameter(errString, "errString");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        if (flowType.equals("decryption_flow")) {
            a(errorCode, errString);
        } else {
            b(errorCode, errString);
        }
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void a(String ivString, String encryptedData) {
        Intrinsics.checkNotNullParameter(ivString, "ivString");
        Intrinsics.checkNotNullParameter(encryptedData, "encryptedData");
        H8UuVVi.eszJ2B0a(this, "biometric_first_setup", "biometric_validate_success", "", "", "/bank/biometric_first_setup/validate_biometric", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        View view = this.fingerTouchView;
        Intrinsics.checkNotNull(view);
        view.setVisibility(0);
        TextView textView = this.fingerErrorView;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        TextView textView2 = this.fingerErrorView;
        Intrinsics.checkNotNull(textView2);
        textView2.setText("");
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        BankSharedPrefs.saveEncryptedData(applicationContext, ivString, encryptedData, PaymentBankConstants.BIOMETRIC_SETTING_TURNED_ON);
    }
}
