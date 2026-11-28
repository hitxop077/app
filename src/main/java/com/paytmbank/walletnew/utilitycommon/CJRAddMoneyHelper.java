package com.paytmbank.walletnew.utilitycommon;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.AZpXlk8;
import com.paytmbank.walletnew.CpUzy;
import com.paytmbank.walletnew.IWF8xU2q;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.MkXy0K3;
import com.paytmbank.walletnew.P79vkN;
import com.paytmbank.walletnew.XHtY1tQ;
import com.paytmbank.walletnew.XpQK7;
import com.paytmbank.walletnew.Xz7dCg;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.coreModel.PBRechargeCart;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.gv.contract.FetchPaymentListener;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.CJRAddMoneyHelper;
import com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse;
import com.paytmbank.walletnew.utils.PgUtils;
import com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Bv3FS;
import p497q7.IJQvNt;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bO\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 ´\u00022\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u0004:\u0002´\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\tJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\tJ!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\u001b\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJC\u0010#\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010$J+\u0010&\u001a\u00020%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\u00052\u000e\u0010*\u001a\n\u0018\u00010(j\u0004\u0018\u0001`)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\n2\u000e\u0010-\u001a\n\u0018\u00010(j\u0004\u0018\u0001`)H\u0002¢\u0006\u0004\b.\u0010/J\u001b\u00103\u001a\u00020\n2\n\u00102\u001a\u000600j\u0002`1H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\n2\u000e\u00105\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001aH\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u00020\n2\u000e\u0010:\u001a\n\u0018\u000108j\u0004\u0018\u0001`9H\u0002¢\u0006\u0004\b;\u0010<J\u001b\u0010=\u001a\u00020\n2\n\u0010:\u001a\u000608j\u0002`9H\u0002¢\u0006\u0004\b=\u0010<J\u001f\u0010>\u001a\u00020\u00052\u000e\u00105\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001aH\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u000eH\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u00020\n2\u000e\u0010:\u001a\n\u0018\u000108j\u0004\u0018\u0001`9H\u0002¢\u0006\u0004\bD\u0010<J\u001f\u0010H\u001a\u00020\n2\u000e\u0010G\u001a\n\u0018\u00010Ej\u0004\u0018\u0001`FH\u0002¢\u0006\u0004\bH\u0010IJ/\u0010L\u001a\u00020\n2\n\u0010G\u001a\u00060Ej\u0002`F2\b\u0010J\u001a\u0004\u0018\u00010\u000e2\b\u0010K\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\bL\u0010MJ#\u0010N\u001a\n\u0018\u00010(j\u0004\u0018\u0001`)2\n\u0010-\u001a\u00060(j\u0002`)H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\n2\b\u0010P\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bQ\u0010\u0011J\u000f\u0010R\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\n2\b\u0010T\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bU\u0010\u0011J\u0017\u0010W\u001a\u00020\n2\b\u0010V\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bW\u0010\u0011J\u0015\u0010Z\u001a\u00020\n2\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\bZ\u0010[J\u0015\u0010]\u001a\u00020\n2\u0006\u0010\\\u001a\u00020X¢\u0006\u0004\b]\u0010[J\u0017\u0010_\u001a\u00020\n2\b\u0010^\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b_\u0010\u0011J\u0017\u0010a\u001a\u00020\n2\b\u0010`\u001a\u0004\u0018\u00010%¢\u0006\u0004\ba\u0010bJ!\u0010g\u001a\u00020\n2\b\u0010d\u001a\u0004\u0018\u00010c2\b\u0010f\u001a\u0004\u0018\u00010e¢\u0006\u0004\bg\u0010hJ+\u0010g\u001a\u00020\n2\b\u0010d\u001a\u0004\u0018\u00010c2\b\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010i\u001a\u00020\u000eH\u0007¢\u0006\u0004\bg\u0010jJ\u0017\u0010m\u001a\u00020\n2\b\u0010l\u001a\u0004\u0018\u00010k¢\u0006\u0004\bm\u0010nJ+\u0010g\u001a\u00020\n2\b\u0010d\u001a\u0004\u0018\u00010c2\b\u0010f\u001a\u0004\u0018\u00010e2\b\u0010p\u001a\u0004\u0018\u00010o¢\u0006\u0004\bg\u0010qJ\u0015\u0010s\u001a\u00020\n2\u0006\u0010r\u001a\u00020\u0005¢\u0006\u0004\bs\u0010\bJ\r\u0010t\u001a\u00020\n¢\u0006\u0004\bt\u0010\tJ\r\u0010u\u001a\u00020\n¢\u0006\u0004\bu\u0010\tJ\u000f\u0010v\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bv\u0010SJ\r\u0010w\u001a\u00020\u0005¢\u0006\u0004\bw\u0010xJ\u0015\u0010z\u001a\u00020\n2\u0006\u0010y\u001a\u00020\u0005¢\u0006\u0004\bz\u0010\bJ>\u0010\u0080\u0001\u001a\u00020\n2\u0006\u0010{\u001a\u00020X2\b\u0010|\u001a\u0004\u0018\u00010\u000e2\b\u0010}\u001a\u0004\u0018\u00010\u000e2\b\u0010~\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u007f\u001a\u00020\u0005¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J.\u0010\u0084\u0001\u001a\u00020\n2\b\u0010{\u001a\u0004\u0018\u00010\u000e2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010\u0083\u0001\u001a\u00020\u0005¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001b\u0010\u0087\u0001\u001a\u00020\u00052\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u000e¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001b\u0010\u008a\u0001\u001a\u00020\n2\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0083\u0001\u0010\u0097\u0001\u001a\u00020\n2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010\u008d\u0001\u001a\u00020\u00052\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010\u0094\u0001\u001a\u00020\u000e2\u0007\u0010\u0095\u0001\u001a\u00020\u000e2\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u000e¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J/\u0010\u0097\u0001\u001a\u00020\n2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010\u008d\u0001\u001a\u00020\u00052\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u000e¢\u0006\u0006\b\u0097\u0001\u0010\u0099\u0001JE\u0010\u0097\u0001\u001a\u00020\n2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010\u008d\u0001\u001a\u00020\u00052\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u000e¢\u0006\u0006\b\u0097\u0001\u0010\u009c\u0001J\u0019\u0010\u009d\u0001\u001a\u00020\n2\b\u0010{\u001a\u0004\u0018\u00010\u000e¢\u0006\u0005\b\u009d\u0001\u0010\u0011J!\u0010\u009e\u0001\u001a\u00020\n2\b\u0010{\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u000e¢\u0006\u0005\b\u009e\u0001\u0010CJ\u000f\u0010\u009f\u0001\u001a\u00020\n¢\u0006\u0005\b\u009f\u0001\u0010\tJ\u001a\u0010¡\u0001\u001a\u00020\n2\t\u0010 \u0001\u001a\u0004\u0018\u00010\u000e¢\u0006\u0005\b¡\u0001\u0010\u0011J\u0011\u0010¢\u0001\u001a\u0004\u0018\u00010\u000e¢\u0006\u0005\b¢\u0001\u0010SJ\u000f\u0010£\u0001\u001a\u00020\n¢\u0006\u0005\b£\u0001\u0010\tJ\u001a\u0010¤\u0001\u001a\u00020\u00052\b\u0010{\u001a\u0004\u0018\u00010\u000e¢\u0006\u0006\b¤\u0001\u0010\u0088\u0001J\u001b\u0010¦\u0001\u001a\u00020\u00052\t\u0010¥\u0001\u001a\u0004\u0018\u00010\u000e¢\u0006\u0006\b¦\u0001\u0010\u0088\u0001J\u001b\u0010§\u0001\u001a\u00020\u00052\t\u0010¥\u0001\u001a\u0004\u0018\u00010\u000e¢\u0006\u0006\b§\u0001\u0010\u0088\u0001J\u0018\u0010¨\u0001\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001a¢\u0006\u0006\b¨\u0001\u0010©\u0001J2\u0010¬\u0001\u001a\u00020\n2\b\u0010P\u001a\u0004\u0018\u00010\u000e2\t\u0010ª\u0001\u001a\u0004\u0018\u00010\u000e2\u000b\u0010«\u0001\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001d\u0010¬\u0001\u001a\u00020\n2\u000b\u0010«\u0001\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0006\b¬\u0001\u0010®\u0001J\u001a\u0010°\u0001\u001a\u00020\n2\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u000e¢\u0006\u0005\b°\u0001\u0010\u0011JA\u0010°\u0001\u001a\u00020\n2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010±\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u000e2\u000e\u0010l\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002¢\u0006\u0006\b°\u0001\u0010²\u0001J-\u0010°\u0001\u001a\u00020\n2\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u000e2\u000e\u0010l\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002H\u0007¢\u0006\u0006\b°\u0001\u0010³\u0001J\u001f\u0010´\u0001\u001a\u00020\n2\u000e\u0010:\u001a\n\u0018\u000108j\u0004\u0018\u0001`9¢\u0006\u0005\b´\u0001\u0010<J\u0019\u0010µ\u0001\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0005\bµ\u0001\u0010\u0011J\u0018\u0010·\u0001\u001a\u00020\n2\u0007\u0010¶\u0001\u001a\u00020\u0005¢\u0006\u0005\b·\u0001\u0010\bJ\u0018\u0010¹\u0001\u001a\u00020\n2\u0007\u0010¸\u0001\u001a\u00020\u0005¢\u0006\u0005\b¹\u0001\u0010\bJ%\u0010¼\u0001\u001a\u00020\n2\t\u0010º\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010»\u0001\u001a\u0004\u0018\u00010\u000e¢\u0006\u0005\b¼\u0001\u0010CJ\u000f\u0010½\u0001\u001a\u00020\n¢\u0006\u0005\b½\u0001\u0010\tJ\u0019\u0010¾\u0001\u001a\u00020\n2\b\u0010r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0005\b¾\u0001\u0010\u0011J!\u0010Â\u0001\u001a\u00020\n2\r\u0010Á\u0001\u001a\b0¿\u0001j\u0003`À\u0001H\u0016¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J6\u0010Æ\u0001\u001a\u00020\n2\u0007\u0010Ä\u0001\u001a\u00020\u00172\r\u0010Å\u0001\u001a\b0¿\u0001j\u0003`À\u00012\n\u0010*\u001a\u00060(j\u0002`)H\u0016¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u0017\u0010È\u0001\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0005¢\u0006\u0005\bÈ\u0001\u0010\bJQ\u0010Ê\u0001\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u00172\b\u0010{\u001a\u0004\u0018\u00010\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u000e2\t\u0010^\u001a\u0005\u0018\u00010É\u00012\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u001d\u0010Í\u0001\u001a\u00020\n2\t\u0010Ì\u0001\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0006\bÍ\u0001\u0010Î\u0001R\u001b\u0010Ï\u0001\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u001c\u0010Ò\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001b\u0010Ô\u0001\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u001b\u0010Ö\u0001\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001b\u0010Ø\u0001\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u0019\u0010P\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bP\u0010Ú\u0001R,\u0010Û\u0001\u001a\u0004\u0018\u00010\u000e2\b\u0010r\u001a\u0004\u0018\u00010\u000e8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bÛ\u0001\u0010Ú\u0001\u001a\u0005\bÜ\u0001\u0010SR*\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\b\u0010r\u001a\u0004\u0018\u00010\u000e8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b\u001e\u0010Ú\u0001\u001a\u0005\bÝ\u0001\u0010SR\u001b\u0010Þ\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010Ú\u0001R\u0019\u0010T\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bT\u0010Ú\u0001R'\u0010ß\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bß\u0001\u0010à\u0001\u001a\u0005\bß\u0001\u0010x\"\u0005\bá\u0001\u0010\bR\u0019\u0010â\u0001\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u0019\u0010ä\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010à\u0001R\u001c\u0010æ\u0001\u001a\u0005\u0018\u00010å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u001b\u0010è\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010Ú\u0001R\u0019\u0010é\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010à\u0001R\u001b\u0010ê\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010Ú\u0001R\u001b\u0010ë\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010Ú\u0001R\u001b\u0010ì\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010Ú\u0001R\u001b\u0010í\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010Ú\u0001R\u001b\u0010î\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010Ú\u0001R\u001b\u0010ï\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010Ú\u0001R\u0019\u0010ð\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010Ú\u0001R\u0019\u0010ñ\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010Ú\u0001R\u0019\u0010ò\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010à\u0001R\u001b\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010Ú\u0001R\u0019\u0010¶\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010à\u0001R\u0019\u0010¸\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010à\u0001R\u0019\u0010ó\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010à\u0001R\u001b\u0010ô\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010Ú\u0001R\u001b\u0010õ\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010Ú\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010Ú\u0001R\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010Ú\u0001R\u0019\u0010ö\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010à\u0001R!\u0010÷\u0001\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u0017\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0006\u0010à\u0001R\u0019\u0010ù\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010à\u0001R\u001c\u0010ú\u0001\u001a\u0005\u0018\u00010É\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u001b\u0010ü\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010Ú\u0001R\u0019\u0010ý\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010à\u0001R\u0019\u0010þ\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010Ú\u0001R\u0017\u0010ÿ\u0001\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\b\n\u0006\bÿ\u0001\u0010Ú\u0001R\u0019\u0010\u0080\u0002\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010Ú\u0001R\u001a\u0010\u0082\u0002\u001a\u00030\u0081\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R\u001a\u0010\u0084\u0002\u001a\u00030\u0081\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0083\u0002R\u0019\u0010\u0085\u0002\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010ã\u0001R\u0019\u0010\u0086\u0002\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010ã\u0001R\u0019\u0010`\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b`\u0010\u0087\u0002R\u0017\u0010\u0088\u0002\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0088\u0002\u0010Ú\u0001R\u0019\u0010\u0089\u0002\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010à\u0001R\u0019\u0010|\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b|\u0010Ú\u0001R\u0019\u0010}\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b}\u0010Ú\u0001R\u0019\u0010~\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010Ú\u0001R\u0017\u0010\u007f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010à\u0001R\u0019\u0010\u008a\u0002\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010à\u0001R\u001b\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R\u0019\u0010\u008d\u0002\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010à\u0001R\u0019\u0010\u008e\u0002\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010à\u0001R'\u0010\u008f\u0002\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u008f\u0002\u0010à\u0001\u001a\u0005\b\u008f\u0002\u0010x\"\u0005\b\u0090\u0002\u0010\bR)\u0010\u0091\u0002\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0002\u0010\u0092\u0002\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002\"\u0006\b\u0095\u0002\u0010\u0096\u0002R,\u0010\u0098\u0002\u001a\u0005\u0018\u00010\u0097\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0098\u0002\u0010\u0099\u0002\u001a\u0006\b\u009a\u0002\u0010\u009b\u0002\"\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0017\u0010w\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bw\u0010à\u0001R/\u0010\u009e\u0002\u001a\u00020\u00052\u0006\u0010r\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\u0016\n\u0006\b\u009e\u0002\u0010à\u0001\u001a\u0005\b\u009f\u0002\u0010x\"\u0005\b \u0002\u0010\bR\u0019\u0010¡\u0002\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010à\u0001R,\u0010£\u0002\u001a\u0005\u0018\u00010¢\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b£\u0002\u0010¤\u0002\u001a\u0006\b¥\u0002\u0010¦\u0002\"\u0006\b§\u0002\u0010¨\u0002R,\u0010©\u0002\u001a\u0005\u0018\u00010¢\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b©\u0002\u0010¤\u0002\u001a\u0006\bª\u0002\u0010¦\u0002\"\u0006\b«\u0002\u0010¨\u0002R,\u0010¬\u0002\u001a\u0005\u0018\u00010¢\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0002\u0010¤\u0002\u001a\u0006\b\u00ad\u0002\u0010¦\u0002\"\u0006\b®\u0002\u0010¨\u0002R\u0015\u0010\u0015\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0015\u0010à\u0001R\u0017\u0010±\u0002\u001a\u00020\n8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¯\u0002\u0010°\u0002R\u0016\u0010³\u0002\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b²\u0002\u0010S¨\u0006µ\u0002"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/CJRAddMoneyHelper;", "Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankCommonApiListener;", "Lcom/paytmbank/walletnew/Xz7dCg;", "Lcom/paytmbank/walletnew/CpUzy;", "", "isShowLoader", "<init>", "(Z)V", "()V", "", "showProgressDialog", "hideProgressDialog", "onRequestStart", "", "type", "sendInsufficientGTM", "(Ljava/lang/String;)V", "onNetworkError", "jsonResponse", "manualPromoCode", SDKConstants.IS_BANK_OFFER, "(Ljava/lang/String;Ljava/lang/String;)Z", "", "manualPromo", "Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRRechargeCart;", "response", "isManualPromoBankPromo", "(ILjava/lang/String;Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;)Z", "promoCode", "isFromAddMoneyClick", "paymentFilters", "isPromoClicked", "isPaymodeClicked", "postVerify", "(Ljava/lang/String;ZILjava/lang/String;ZZ)V", "Lorg/json/JSONObject;", "getWalletCart", "(Ljava/lang/String;Ljava/lang/String;I)Lorg/json/JSONObject;", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "isSessionTimeoutError", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)Z", "volleyError", "handleCartVerifyError", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRPGTokenList;", "tokenList", "handlePGTokenRequest", "(Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;)V", "rechargeCart", "handleRechargeCartResponse", "(Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;)V", "Lnet/one97/paytm/common/entity/shopping/CJRCart;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRCart;", "cart", "sendFbAppsFlyerApplyPromoEvent", "(Lnet/one97/paytm/common/entity/shopping/CJRCart;)V", "sendFbAppsFlyerCheckOutEvent", "containsWalletUpgradeError", "(Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;)Z", "errorInfo", "message", "showLimitError", "(Ljava/lang/String;Ljava/lang/String;)V", "checkPromoStatus", "Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRRechargePayment;", "rechargePayment", "handleRechargePaymentResponse", "(Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;)V", "paymentInstruments", "promoContext", "hitPg", "(Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;Ljava/lang/String;Ljava/lang/String;)V", "getVolleyError", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "mAddMoneyAmount", "setmAddMoneyAmount", "getmPromoTextMsg", "()Ljava/lang/String;", "mPromoTextMsg", "setmPromoTextMsg", "s", "setSource", "", "rcf", "setAddMoneyRcf", "(D)V", "convFee", "setWalletConvFee", "paymentIntents", "setmPaymentIntents", "offerBody", "setOfferBody", "(Lorg/json/JSONObject;)V", "Landroid/app/Activity;", "activity", "Lcom/paytmbank/walletnew/walletaddmoney/listeners/IJRAddMoneyHelperListener;", "addMoneyHelperListener", "onAttachToFragment", "(Landroid/app/Activity;Lcom/paytmbank/walletnew/walletaddmoney/listeners/IJRAddMoneyHelperListener;)V", "screenNameForPulse", "(Landroid/app/Activity;Lcom/paytmbank/walletnew/walletaddmoney/listeners/IJRAddMoneyHelperListener;Ljava/lang/String;)V", "Lcom/paytmbank/walletnew/XHtY1tQ;", "listener", "setmAddMoneyH5SessionExpiryListener", "(Lcom/paytmbank/walletnew/XHtY1tQ;)V", "Lcom/paytmbank/walletnew/IWF8xU2q;", "addMoneyListener", "(Landroid/app/Activity;Lcom/paytmbank/walletnew/walletaddmoney/listeners/IJRAddMoneyHelperListener;Lcom/paytmbank/walletnew/IWF8xU2q;)V", "value", "setIsFromH5", "onDetachFromFragment", "onRequestComplete", "getmAddMoneyAmount", "isProceedButtonClicked", "()Z", "proceedButtonClicked", "setProceedButtonClicked", "amount", "mobileNumber", "giftMessage", "receiverName", "isSelf", "addGV", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", EMIConstants.PAYMENT_INTENT, "extraVerifyCAllStarted", "addMoney", "(Ljava/lang/String;Ljava/lang/String;Z)V", "amt", "isZeroAmt", "(Ljava/lang/String;)Z", "ccDcEnabled", "setCcDcEnabled", "(Ljava/lang/Boolean;)V", SDKConstants.ADD_MONEY_AMOUNT, "inSendMoneyInsufficientBalanceError", "email", "phoneNumber", "payeeSSOID", "sendMoneyAmount", "comment", CJRWalletConstants.REQUEST_CODE, "isToVerify", "isLimitApplicable", "uniqRef", "addMoneyForInsufficientBalanceError", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;ZLjava/lang/String;)V", CJRQRScanResultModel.KEY_LINK_TYPE, "id", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onClickApplyPromo", "onClickApplyPromoWithCode", "removePromocode", "promocode", "setPromocode", "getmAppliedPromoCode", "showPromoDescription", "validateAmount", "currentAmount", "hasCrossedMaximumAmount", "isLessThanMinimumAmt", "getVerifyCardResponse", "()Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;", "uniqRefId", "paytmCommonApiListener", "verifyCart", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;)V", "(Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;)V", "walletToken", "postCheckout", "uniqueRefId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;)V", "(Ljava/lang/String;Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;)V", "getPromoMsg", "onApplyPromoCodeClick", "isForBank", "setIsForBank", "isForGiftVoucher", "setIsForGiftVoucher", "postPaidLender", "paymentProductId", "setIsForPostPaid", "updateUiFroAppliedPromo", "applyAnotherOffer", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "dataModel", "onApiSuccess", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "i", "ijrPaytmDataModel", "handleErrorCode", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "setBankOffer", "Lorg/json/JSONArray;", "promoAppliedFromNewFlow", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lorg/json/JSONArray;ZZ)V", SFMiYa.URL_TYPE_FEE_LOWER_CASE, "savedConvienenceFee", "(Ljava/lang/Double;)V", "mActivity", "Landroid/app/Activity;", "Lcom/paytmbank/walletnew/P79vkN;", "mPromoCodeDialog", "Lcom/paytmbank/walletnew/P79vkN;", "mAddMoneyHelperListener", "Lcom/paytmbank/walletnew/walletaddmoney/listeners/IJRAddMoneyHelperListener;", "mAddMoneyH5SessionExpiryListener", "Lcom/paytmbank/walletnew/XHtY1tQ;", "mAddMoneyListener", "Lcom/paytmbank/walletnew/IWF8xU2q;", "Ljava/lang/String;", "maxAllowedAmount", "getMaxAllowedAmount", "getPromoCode", "mVerifyCartUrl", "isPromoCodeApplied", "Z", "setPromoCodeApplied", "mRcf", SFMiYa.DEBIT_BANK, "mIsFromAddMoneyClick", "Landroid/app/Dialog;", "mProgressDialog", "Landroid/app/Dialog;", "mselectedPromoCode", "sendMoneyInsufficientBalanceError", "mEmail", "mPhoneNumber", "mPayeeSSOID", "mSendMoneyAmount", "mComment", "mRequestCode", "mIsToVerify", "mIsLimitApplicable", "mIsPromoCodeApplyClick", "isForPostPaid", "mPostPaidLender", "mPostPaidPaymentProductId", "mIsInvokedFromAddMoneyForNativeSdk", "mCart", "Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;", "isHideUpi_DebitCardOptions", "mPaymentIntents", "Lorg/json/JSONArray;", "mPaymentFilters", "isFromH5", "screenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "source", "", "startTime", "J", "startTimeFetchPay", "wallet_conv_fee", "saved_wallet_conv_fee", "Lorg/json/JSONObject;", "bankOfferPromo", "isFullDiscount", "isGVFlow", "isCcDcEnabled", "Ljava/lang/Boolean;", "isFromNewApplyPromoFlow", "mPaymentIntentAvailable", "isManualPromoOffer", "setManualPromoOffer", "manualPromoValue", "I", "getManualPromoValue", "()I", "setManualPromoValue", "(I)V", "Lcom/paytmbank/walletnew/utils/PgUtils;", "pgutils", "Lcom/paytmbank/walletnew/utils/PgUtils;", "getPgutils", "()Lcom/paytmbank/walletnew/utils/PgUtils;", "setPgutils", "(Lcom/paytmbank/walletnew/utils/PgUtils;)V", "proceedCallStarted", "getProceedCallStarted", "setProceedCallStarted", "extraVerifyCallStarted", "Lcom/google/gson/JsonObject;", "savedPaymentInfo", "Lcom/google/gson/JsonObject;", "getSavedPaymentInfo", "()Lcom/google/gson/JsonObject;", "setSavedPaymentInfo", "(Lcom/google/gson/JsonObject;)V", "savedPaymentInstrument", "getSavedPaymentInstrument", "setSavedPaymentInstrument", "savedPromoContext", "getSavedPromoContext", "setSavedPromoContext", "getWalletSSotoken", "()Lkotlin/Unit;", "walletSSotoken", "getFetchPayUrl", "fetchPayUrl", "Companion", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJRAddMoneyHelper implements PBNetworkCommonApiListener, Xz7dCg, CpUzy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String bankOfferPromo;
    private boolean extraVerifyCallStarted;
    private String giftMessage;
    private String id;
    private final boolean isBankOffer;
    private Boolean isCcDcEnabled;
    private boolean isForBank;
    private boolean isForGiftVoucher;
    private boolean isForPostPaid;
    private boolean isFromH5;
    private boolean isFromNewApplyPromoFlow;
    private boolean isFullDiscount;
    private boolean isGVFlow;
    private boolean isHideUpi_DebitCardOptions;
    private boolean isManualPromoOffer;
    public boolean isProceedButtonClicked;
    private boolean isPromoCodeApplied;
    private boolean isSelf;
    private boolean isShowLoader;
    private String linkType;
    private Activity mActivity;
    private String mAddMoneyAmount;
    private XHtY1tQ mAddMoneyH5SessionExpiryListener;
    private IJRAddMoneyHelperListener mAddMoneyHelperListener;
    private IWF8xU2q mAddMoneyListener;
    private PBRechargeCart mCart;
    private String mComment;
    private String mEmail;
    private boolean mIsFromAddMoneyClick;
    private boolean mIsInvokedFromAddMoneyForNativeSdk;
    private String mIsLimitApplicable;
    private boolean mIsPromoCodeApplyClick;
    private String mIsToVerify;
    private String mPayeeSSOID;
    private String mPaymentFilters;
    private boolean mPaymentIntentAvailable;
    private JSONArray mPaymentIntents;
    private String mPhoneNumber;
    private String mPostPaidLender;
    private String mPostPaidPaymentProductId;
    private Dialog mProgressDialog;
    private P79vkN mPromoCodeDialog;
    private String mPromoTextMsg;
    private double mRcf;
    private String mRequestCode;
    private String mSendMoneyAmount;
    private String mVerifyCartUrl;
    private int manualPromoValue;
    private String maxAllowedAmount;
    private String mobileNumber;
    private String mselectedPromoCode;
    private JSONObject offerBody;
    private PgUtils pgutils;
    private boolean proceedCallStarted;
    private String promoCode;
    private String receiverName;
    private JsonObject savedPaymentInfo;
    private JsonObject savedPaymentInstrument;
    private JsonObject savedPromoContext;
    private double saved_wallet_conv_fee;
    private String screenName;
    private boolean sendMoneyInsufficientBalanceError;
    private String source;
    private long startTime;
    private long startTimeFetchPay;
    private String uniqRef;
    private final String verticalId;
    private double wallet_conv_fee;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/CJRAddMoneyHelper$Companion;", "", "<init>", "()V", "containsError", "", "rechargeCart", "Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRRechargeCart;", "context", "Landroid/content/Context;", "defaultErrorTitle", "", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
        public final boolean containsError(PBRechargeCart rechargeCart, Context context, String defaultErrorTitle) {
            if ((rechargeCart != null ? rechargeCart.getCart() : null) != null) {
                if (rechargeCart.getCart().getCartItems() != null) {
                    ArrayList<CJRCartProduct> cartItems = rechargeCart.getCart().getCartItems();
                    Intrinsics.checkNotNullExpressionValue(cartItems, "getCartItems(...)");
                    Iterator<CJRCartProduct> it2 = cartItems.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        CJRCartProduct next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        CJRCartProduct cJRCartProduct = next;
                        if (cJRCartProduct.getError() != null) {
                            String errorCode = cJRCartProduct.getErrorCode();
                            Intrinsics.checkNotNullExpressionValue(errorCode, "getErrorCode(...)");
                            if (!TextUtils.isEmpty(errorCode) && (StringsKt.equals("CT_CP_4001", errorCode, true) || StringsKt.equals("CT_CP_4010", errorCode, true))) {
                                Intrinsics.checkNotNull(context);
                                Lx1jI.iu8f9oI(context, context.getResources().getString(KOcix7AQ.title_msg_for_deals), context.getResources().getString(KOcix7AQ.error_msg_for_deals));
                                return true;
                            }
                            String errorTitle = cJRCartProduct.getErrorTitle();
                            if (errorTitle != null) {
                                int length = errorTitle.length() - 1;
                                int i10 = 0;
                                boolean z10 = false;
                                while (i10 <= length) {
                                    boolean z11 = Intrinsics.compare((int) errorTitle.charAt(!z10 ? i10 : length), 32) <= 0;
                                    if (z10) {
                                        if (!z11) {
                                            break;
                                        }
                                        length--;
                                    } else if (z11) {
                                        i10++;
                                    } else {
                                        z10 = true;
                                    }
                                }
                                if (errorTitle.subSequence(i10, length + 1).toString().length() > 0) {
                                    Lx1jI.iu8f9oI(context, errorTitle, cJRCartProduct.getError());
                                } else {
                                    Lx1jI.iu8f9oI(context, defaultErrorTitle, cJRCartProduct.getError());
                                }
                            } else {
                                Lx1jI.iu8f9oI(context, defaultErrorTitle, cJRCartProduct.getError());
                            }
                            return true;
                        }
                    }
                }
                if (rechargeCart.getCart().getError() != null) {
                    if (rechargeCart.getCart() != null) {
                        String errorTitle2 = rechargeCart.getCart().getErrorTitle();
                        if (errorTitle2 != null) {
                            int length2 = errorTitle2.length() - 1;
                            int i11 = 0;
                            boolean z12 = false;
                            while (i11 <= length2) {
                                boolean z13 = Intrinsics.compare((int) errorTitle2.charAt(!z12 ? i11 : length2), 32) <= 0;
                                if (z12) {
                                    if (!z13) {
                                        break;
                                    }
                                    length2--;
                                } else if (z13) {
                                    i11++;
                                } else {
                                    z12 = true;
                                }
                            }
                            if (errorTitle2.subSequence(i11, length2 + 1).toString().length() > 0) {
                                defaultErrorTitle = errorTitle2;
                            }
                        }
                        Lx1jI.iu8f9oI(context, defaultErrorTitle, rechargeCart.getCart().getError());
                    } else {
                        Intrinsics.checkNotNull(context);
                        Lx1jI.iu8f9oI(context, context.getResources().getString(KOcix7AQ.network_error_heading), context.getResources().getString(KOcix7AQ.network_error_message));
                    }
                    return true;
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements FetchPaymentListener {
        public final /* synthetic */ Activity aXYSYCVY;
        public final /* synthetic */ PBRechargePayment eLbhX59K;

        public MY3jR(Activity activity, PBRechargePayment pBRechargePayment) {
            this.aXYSYCVY = activity;
            this.eLbhX59K = pBRechargePayment;
        }

        @Override // com.paytmbank.walletnew.gv.contract.FetchPaymentListener
        public void onPaymentOptionsError() {
            CJRAddMoneyHelper.this.extraVerifyCallStarted = false;
            CJRAddMoneyHelper.this.onRequestComplete();
            CJRAddMoneyHelper.this.hitPg(this.eLbhX59K, null, null);
        }

        @Override // com.paytmbank.walletnew.gv.contract.FetchPaymentListener
        public void onPaymentOptionsReceived(CJPayMethodResponse cjPayMethodResponse) {
            Intrinsics.checkNotNullParameter(cjPayMethodResponse, "cjPayMethodResponse");
            long jCurrentTimeMillis = System.currentTimeMillis() - CJRAddMoneyHelper.this.startTimeFetchPay;
            Activity activity = this.aXYSYCVY;
            String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_ADD_MONEY_WALLET_MERCHANT_ID);
            String str = CJRAddMoneyHelper.this.screenName;
            ArrayList arrayList = new ArrayList(CollectionsKt.listOf((Object[]) new String[]{CJRAddMoneyHelper.this.getFetchPayUrl(), "", "", CJRAddMoneyHelper.this.source}));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(jCurrentTimeMillis);
            MkXy0K3.zDWsfFRp(activity, "payment_gateway", stringfromGTM, str, arrayList, sb2.toString());
        }

        @Override // com.paytmbank.walletnew.gv.contract.FetchPaymentListener
        public void onRequestEnd() {
            CJRAddMoneyHelper.this.extraVerifyCallStarted = false;
            CJRAddMoneyHelper.this.onRequestComplete();
            CJRAddMoneyHelper.this.hitPg(this.eLbhX59K, null, null);
        }

        @Override // com.paytmbank.walletnew.gv.contract.FetchPaymentListener
        public void onRequestStart() {
            CJRAddMoneyHelper.this.onRequestStart();
            CJRAddMoneyHelper.this.startTimeFetchPay = System.currentTimeMillis();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements PBNetworkCommonApiListener {
        public final /* synthetic */ PBNetworkCommonApiListener gmzPK;
        public final /* synthetic */ Activity vo5p9AUA;

        public XbU7b(Activity activity, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
            this.vo5p9AUA = activity;
            this.gmzPK = pBNetworkCommonApiListener;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel ijrPaytmDataModel, PBNetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            CJRAddMoneyHelper.this.onRequestComplete();
            this.gmzPK.handleErrorCode(i10, ijrPaytmDataModel, networkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel ijrPaytmDataModel) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            CJRAddMoneyHelper.this.onRequestComplete();
            if (ijrPaytmDataModel instanceof PBRechargeCart) {
                PBRechargeCart pBRechargeCart = (PBRechargeCart) ijrPaytmDataModel;
                if (CJRAddMoneyHelper.this.containsWalletUpgradeError(pBRechargeCart)) {
                    return;
                }
                Companion companion = CJRAddMoneyHelper.INSTANCE;
                Activity activity = this.vo5p9AUA;
                if (companion.containsError(pBRechargeCart, activity, activity.getString(KOcix7AQ.unable_to_proceed)) || pBRechargeCart.getCartStatus() == null || !StringsKt.equals("SUCCESS", pBRechargeCart.getCartStatus().getResult(), true)) {
                    return;
                }
                this.gmzPK.onApiSuccess(ijrPaytmDataModel);
            }
        }
    }

    public CJRAddMoneyHelper(boolean z10) {
        this.mIsToVerify = "0";
        this.mIsLimitApplicable = "0";
        this.isShowLoader = true;
        this.screenName = "";
        this.verticalId = "wallet";
        this.source = "";
        this.bankOfferPromo = "";
        this.isProceedButtonClicked = true;
        this.pgutils = new PgUtils(this.mActivity, this);
        this.isShowLoader = z10;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00c3  */
    private final void checkPromoStatus(CJRCart cart) {
        String promoText;
        String strEszJ2B0a;
        P79vkN p79vkN;
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (cart == null || cart.getPromoStatus() == null || !StringsKt.equals(cart.getPromoStatus(), "SUCCESS", true)) {
            this.mPromoTextMsg = null;
            this.promoCode = null;
            String promoFailureText = cart != null ? cart.getPromoFailureText() : null;
            if (promoFailureText != null) {
                int length = promoFailureText.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.compare((int) promoFailureText.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                if (promoFailureText.subSequence(i10, length + 1).toString().length() == 0) {
                    promoFailureText = activity.getResources().getString(KOcix7AQ.msg_invalid_recharge_promo_code);
                }
            } else {
                promoFailureText = activity.getResources().getString(KOcix7AQ.msg_invalid_recharge_promo_code);
            }
            try {
                HashMap map = new HashMap();
                map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_TYPE, Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_ADD);
                map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_TEXT, promoFailureText);
                P79vkN p79vkN2 = this.mPromoCodeDialog;
                if (p79vkN2 != null) {
                    String strEszJ2B0a2 = p79vkN2.eszJ2B0a();
                    Intrinsics.checkNotNull(strEszJ2B0a2);
                    map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_PROMOCODE, strEszJ2B0a2);
                }
                map.put("event_label4", this.source);
                MkXy0K3.dUI84(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR, map, activity.getApplicationContext());
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
            }
            P79vkN p79vkN3 = this.mPromoCodeDialog;
            if (p79vkN3 != null && p79vkN3.isShowing()) {
                p79vkN3.eLbhX59K(promoFailureText);
            }
        } else {
            if (cart.getCartItems() == null || cart.getCartItems().size() <= 0) {
                promoText = null;
                strEszJ2B0a = null;
            } else {
                CJRCartProduct cJRCartProduct = cart.getCartItems().get(0);
                Intrinsics.checkNotNullExpressionValue(cJRCartProduct, "get(...)");
                CJRCartProduct cJRCartProduct2 = cJRCartProduct;
                strEszJ2B0a = cJRCartProduct2.getPromoCode();
                promoText = cJRCartProduct2.getPromoText();
                this.mPromoTextMsg = promoText;
            }
            if (TextUtils.isEmpty(strEszJ2B0a) && (p79vkN = this.mPromoCodeDialog) != null) {
                strEszJ2B0a = p79vkN.eszJ2B0a();
            }
            this.promoCode = strEszJ2B0a;
            if (TextUtils.isEmpty(promoText)) {
                promoText = cart.getPromoText();
                this.mPromoTextMsg = promoText;
            }
            P79vkN p79vkN4 = this.mPromoCodeDialog;
            if (p79vkN4 != null && p79vkN4.isShowing()) {
                p79vkN4.zDWsfFRp(strEszJ2B0a, promoText);
            }
        }
        this.mselectedPromoCode = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean containsWalletUpgradeError(PBRechargeCart rechargeCart) {
        if ((rechargeCart != null ? rechargeCart.getCart() : null) == null || TextUtils.isEmpty(rechargeCart.getCart().getErrorCode())) {
            return false;
        }
        String errorCode = rechargeCart.getCart().getErrorCode();
        Intrinsics.checkNotNullExpressionValue(errorCode, "getErrorCode(...)");
        if (!StringsKt.equals(errorCode, CJRWalletConstants.ERROR_CODE_ADD_MONEY_LIMIT_ERROR_1, true) && !StringsKt.equals(errorCode, CJRWalletConstants.ERROR_CODE_ADD_MONEY_LIMIT_ERROR_2, true) && !StringsKt.equals(errorCode, CJRWalletConstants.ERROR_CODE_ADD_MONEY_LIMIT_ERROR_3, true)) {
            return false;
        }
        String errorInfo = rechargeCart.getCart().getErrorInfo();
        Intrinsics.checkNotNullExpressionValue(errorInfo, "getErrorInfo(...)");
        String error = rechargeCart.getCart().getError();
        Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
        showLimitError(errorInfo, error);
        onRequestComplete();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFetchPayUrl() {
        String fetchPaymentOptionURL = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getFetchPaymentOptionURL();
        return fetchPaymentOptionURL == null ? "" : fetchPaymentOptionURL;
    }

    private final PBNetworkCustomError getVolleyError(PBNetworkCustomError volleyError) {
        try {
            PBNetworkResponse pBNetworkResponse = volleyError.networkResponse;
            if (pBNetworkResponse == null) {
                return null;
            }
            byte[] data = pBNetworkResponse.data;
            Intrinsics.checkNotNullExpressionValue(data, "data");
            JsonElement jsonElement = new JsonParser().parse(new String(data, Charsets.UTF_8));
            Intrinsics.checkNotNull(jsonElement, "null cannot be cast to non-null type com.google.gson.JsonObject");
            JsonObject jsonObject = (JsonObject) jsonElement;
            volleyError.setmAlertTitle("Error");
            if (jsonObject.get(AddMoneyConstants.THIRD_PARTY_ERROR) == null) {
                return volleyError;
            }
            String asString = jsonObject.get(AddMoneyConstants.THIRD_PARTY_ERROR).getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            volleyError.setAlertMessage(asString);
            return volleyError;
        } catch (JsonParseException e10) {
            e10.printStackTrace();
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private final JSONObject getWalletCart(String promoCode, String paymentFilters, int manualPromoCode) {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (this.isForBank) {
                jSONObject2.put("product_id", AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_BANK_PRODUCT_ID));
            } else {
                this.mIsInvokedFromAddMoneyForNativeSdk = true;
                jSONObject2.put("product_id", AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_PAYTM_CASH_PRODUCT_ID));
            }
            if (this.isForGiftVoucher) {
                jSONObject2.put("product_id", AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.GTM_KEY_PAYTM_GIFT_VOUCHER_PRODUCT_ID));
            }
            if (this.isForPostPaid) {
                jSONObject2.put("product_id", this.mPostPaidPaymentProductId);
            }
            jSONObject2.put("qty", 1);
            if (Double.compare(this.wallet_conv_fee, 0.0d) != 0) {
                jSONObject2.put("wallet_conv_fee", this.wallet_conv_fee);
            } else if (Double.compare(this.saved_wallet_conv_fee, 0.0d) != 0) {
                jSONObject2.put("wallet_conv_fee", this.saved_wallet_conv_fee);
            }
            JSONObject jSONObject3 = new JSONObject();
            String str = this.mAddMoneyAmount;
            Intrinsics.checkNotNull(str);
            jSONObject3.put("price", Double.parseDouble(str));
            if (Double.compare(this.mRcf, 0.0d) != 0) {
                jSONObject3.put("rcf", this.mRcf);
            }
            if (this.isGVFlow) {
                if (!this.isSelf) {
                    jSONObject3.put(AddMoneyDeepLinkConstant.QUERY_PARAMETER_TARGET_MOBILE, this.mobileNumber);
                }
                jSONObject3.put("comment", this.giftMessage);
                jSONObject3.put("name", this.receiverName);
            }
            jSONObject2.put("configuration", jSONObject3);
            JSONObject jSONObject4 = this.offerBody;
            if (jSONObject4 != null) {
                jSONObject.put("payment_offers_applied", jSONObject4);
                if (jSONObject4.has("offerBreakup") && jSONObject4.optJSONArray("offerBreakup") != null && jSONObject4.getJSONArray("offerBreakup").length() > 0 && jSONObject4.getJSONArray("offerBreakup").getJSONObject(0).has("promocodeApplied") && !TextUtils.isEmpty(jSONObject4.getJSONArray("offerBreakup").getJSONObject(0).getString("promocodeApplied"))) {
                    jSONObject2.put("bank_promocode", jSONObject4.getJSONArray("offerBreakup").getJSONObject(0).getString("promocodeApplied"));
                }
                this.offerBody = null;
            }
            jSONArray2.put(jSONObject2);
            jSONObject.put("cart_items", jSONArray2);
            IJRAddMoneyHelperListener iJRAddMoneyHelperListener = this.mAddMoneyHelperListener;
            if (iJRAddMoneyHelperListener == null || !iJRAddMoneyHelperListener.isOROffersFlowEnabled()) {
                if (!TextUtils.isEmpty(promoCode)) {
                    jSONObject.put("promocode", promoCode);
                }
            } else if (!TextUtils.isEmpty(promoCode) && (manualPromoCode == 1 || ((jSONArray = this.mPaymentIntents) != null && jSONArray.length() > 0))) {
                jSONObject.put("promocode", promoCode);
            } else if (!IJQvNt.aXYSYCVY(paymentFilters)) {
                jSONObject.put("paymentFilters", new JSONObject(paymentFilters));
            } else if (!TextUtils.isEmpty(promoCode) && (manualPromoCode == 1 || (this.mPaymentIntents == null && paymentFilters == null))) {
                jSONObject.put("promocode", promoCode);
            }
            if (this.isForPostPaid) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(SFMiYa.INTENT_EXTRA_DIGITAL_CREDIT_LENDER, this.mPostPaidLender);
                jSONObject5.put("source", "ANDROID");
                jSONObject2.put("meta_data", jSONObject5);
            } else if (!TextUtils.isEmpty(this.uniqRef)) {
                jSONObject.put("merc_uniq_ref", this.uniqRef);
            }
            JSONArray jSONArray3 = this.mPaymentIntents;
            if (jSONArray3 != null && jSONArray3.length() > 0 && AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_DEFERED_API_VERSION) != 1) {
                jSONObject.put("payment_intent", this.mPaymentIntents);
                if (!this.mPaymentIntentAvailable) {
                    this.mPaymentIntents = null;
                }
            }
            Object obj = this.isCcDcEnabled;
            if (obj != null) {
                jSONObject.put("enabled_CC_DD_paymethods", obj);
                return jSONObject;
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
        return jSONObject;
    }

    private final Unit getWalletSSotoken() {
        XHtY1tQ xHtY1tQ;
        Activity activity = this.mActivity;
        if (activity != null) {
            if (activity.isFinishing()) {
                return Unit.INSTANCE;
            }
            String strZDWsfFRp = AZpXlk8.eszJ2B0a.zDWsfFRp(activity.getApplicationContext(), "sso_token=", "", true);
            if (TextUtils.isEmpty(strZDWsfFRp)) {
                this.isFullDiscount = false;
                if (!this.isFromH5 || (xHtY1tQ = this.mAddMoneyH5SessionExpiryListener) == null) {
                    AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().showSessionTimeoutAlert(activity, null, null, null);
                } else {
                    xHtY1tQ.a();
                }
            } else {
                onRequestStart();
                AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getWalletToken(strZDWsfFRp, (Context) this.mActivity, (PBNetworkCommonApiListener) this);
            }
        }
        return Unit.INSTANCE;
    }

    private final void handleCartVerifyError(PBNetworkCustomError volleyError) {
        XHtY1tQ xHtY1tQ;
        P79vkN p79vkN;
        P79vkN p79vkN2;
        PgUtils pgUtils;
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (volleyError != null) {
            if (this.isFromNewApplyPromoFlow && (pgUtils = this.pgutils) != null) {
                pgUtils.onVerifyPromoError(volleyError.getAlertMessage());
            }
            this.isFromNewApplyPromoFlow = false;
            String fullUrl = volleyError.getFullUrl();
            Intrinsics.checkNotNullExpressionValue(fullUrl, "getFullUrl(...)");
            String str = this.mVerifyCartUrl;
            if (str != null && StringsKt.equals(fullUrl, str, true) && (p79vkN = this.mPromoCodeDialog) != null && p79vkN.isShowing() && (p79vkN2 = this.mPromoCodeDialog) != null) {
                p79vkN2.dismiss();
            }
        }
        if (!this.isFromH5 || this.mAddMoneyH5SessionExpiryListener == null || !isSessionTimeoutError(volleyError) || (xHtY1tQ = this.mAddMoneyH5SessionExpiryListener) == null) {
            return;
        }
        xHtY1tQ.a();
    }

    private final void handlePGTokenRequest(PBPGTokenList tokenList) {
        XHtY1tQ xHtY1tQ;
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String pgToken = companion.getAddMoneyListener().getPgToken(tokenList);
        if (!TextUtils.isEmpty(pgToken)) {
            postCheckout(pgToken);
            return;
        }
        this.isFullDiscount = false;
        if (this.isFromH5 && (xHtY1tQ = this.mAddMoneyH5SessionExpiryListener) != null) {
            xHtY1tQ.a();
            return;
        }
        Activity activity = this.mActivity;
        if (activity != null) {
            companion.getAddMoneyListener().showSessionTimeoutAlert(activity, null, null, null);
        }
    }

    private final void handleRechargeCartResponse(PBRechargeCart rechargeCart) {
        PgUtils pgUtils;
        if (!containsWalletUpgradeError(rechargeCart)) {
            Companion companion = INSTANCE;
            Activity activity = this.mActivity;
            if (!companion.containsError(rechargeCart, activity, activity != null ? activity.getString(KOcix7AQ.unable_to_proceed) : null)) {
                if ((rechargeCart != null ? rechargeCart.getCartStatus() : null) != null && StringsKt.equals("SUCCESS", rechargeCart.getCartStatus().getResult(), true)) {
                    CJRCart cart = rechargeCart.getCart();
                    Intrinsics.checkNotNullExpressionValue(cart, "getCart(...)");
                    sendFbAppsFlyerCheckOutEvent(cart);
                    if (this.mIsPromoCodeApplyClick) {
                        this.mIsPromoCodeApplyClick = false;
                        sendFbAppsFlyerApplyPromoEvent(cart);
                    }
                    checkPromoStatus(cart);
                    if (this.mPaymentIntentAvailable && (pgUtils = this.pgutils) != null) {
                        pgUtils.applyConvienceFee(this.mPaymentIntents, this.mCart, this.savedPaymentInfo, this.savedPaymentInstrument, this.mAddMoneyAmount);
                    }
                    if (!CJRWalletUtility.INSTANCE.isAddMoneyDefferedFlowEnabled() || !this.mIsFromAddMoneyClick || !this.isProceedButtonClicked) {
                        if (this.mIsFromAddMoneyClick && this.isProceedButtonClicked) {
                            getWalletSSotoken();
                            return;
                        }
                        return;
                    }
                    JsonObject paymentInfo = cart.getPaymentInfo();
                    if (paymentInfo == null) {
                        paymentInfo = this.savedPaymentInfo;
                    }
                    JsonElement jsonElement = paymentInfo != null ? paymentInfo.get(SFMiYa.URL_NATIVE_WITHDRAW_KEY) : null;
                    if (jsonElement == null || !Intrinsics.areEqual("1", jsonElement.getAsString())) {
                        if (this.mIsFromAddMoneyClick && this.isProceedButtonClicked) {
                            this.isFullDiscount = true;
                            getWalletSSotoken();
                            return;
                        }
                        return;
                    }
                    Gson gson = new Gson();
                    String json = gson.toJson((JsonElement) paymentInfo);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    PBRechargePayment pBRechargePayment = new PBRechargePayment();
                    try {
                        pBRechargePayment.parseResponse(json, gson);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    JsonObject paymentInstruments = rechargeCart.getCart().getPaymentInstruments();
                    if (paymentInstruments == null) {
                        paymentInstruments = this.savedPaymentInstrument;
                    }
                    JsonObject mPromoContext = rechargeCart.getCart().getMPromoContext();
                    if (mPromoContext == null) {
                        mPromoContext = this.savedPromoContext;
                    }
                    hitPg(pBRechargePayment, new Gson().toJson((JsonElement) paymentInstruments), mPromoContext != null ? new Gson().toJson((JsonElement) mPromoContext) : null);
                    return;
                }
            }
        }
        P79vkN p79vkN = this.mPromoCodeDialog;
        if (p79vkN != null) {
            p79vkN.zPJpxWz();
            if (p79vkN.isShowing()) {
                p79vkN.dismiss();
            }
        }
    }

    private final void handleRechargePaymentResponse(PBRechargePayment rechargePayment) {
        XHtY1tQ xHtY1tQ;
        if ((rechargePayment != null ? rechargePayment.getStatus() : null) == null || !StringsKt.equals(rechargePayment.getStatus(), "SUCCESS", true)) {
            if (rechargePayment != null && (rechargePayment.getCode() == 401 || rechargePayment.getCode() == 403 || rechargePayment.getCode() == 410)) {
                PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
                if (this.isFromH5 && (xHtY1tQ = this.mAddMoneyH5SessionExpiryListener) != null) {
                    xHtY1tQ.a();
                    return;
                }
                AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
                if (!TextUtils.isEmpty(companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_CHECKOUT))) {
                    pBNetworkCustomError.setUrl(companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_CHECKOUT));
                    if (rechargePayment.getError() != null && !TextUtils.isEmpty(rechargePayment.getError().getMessage())) {
                        pBNetworkCustomError.setAlertMessage(rechargePayment.getError().getMessage());
                    }
                }
                Activity activity = this.mActivity;
                if (activity != null) {
                    companion.getAddMoneyListener().showSessionTimeoutAlert(activity, null, null, pBNetworkCustomError);
                    return;
                }
                return;
            }
            if ((rechargePayment != null ? rechargePayment.getError() : null) != null) {
                CJRWalletUtility.INSTANCE.showCustomAlert(this.mActivity, rechargePayment.getError().getTitle(), rechargePayment.getError().getMessage());
            }
        } else if (Intrinsics.areEqual("1", rechargePayment.isNativeEnabled())) {
            Activity activity2 = this.mActivity;
            if (activity2 != null) {
                AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().fetchpaymentOptions(activity2.getApplicationContext(), rechargePayment, new MY3jR(activity2, rechargePayment));
            }
        } else {
            hitPg(rechargePayment, null, null);
        }
        this.isFullDiscount = false;
    }

    private final void hideProgressDialog() {
        try {
            Dialog dialog = this.mProgressDialog;
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            dialog.dismiss();
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hitPg(PBRechargePayment rechargePayment, String paymentInstruments, String promoContext) {
        HashMap<String, String> map;
        Activity activity = this.mActivity;
        if (activity != null) {
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            Intent intentForAJRRechargePaymentActivity = companion.getAddMoneyListener().getIntentForAJRRechargePaymentActivity(activity);
            intentForAJRRechargePaymentActivity.putExtra("Recharge_Payment_info", rechargePayment);
            intentForAJRRechargePaymentActivity.putExtra("From", SFMiYa.ADD_TO_PAYTM_CASH);
            intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_SEND_MONEY_INSUFFICIENT_BALANCE_ERROR, true);
            intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_EMAIL, this.mEmail);
            intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_PHONE_NUMBER, this.mPhoneNumber);
            intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_PAYEE_SSO_ID, this.mPayeeSSOID);
            intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_SEND_MONEY_AMOUNT, this.mSendMoneyAmount);
            intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_COMMENT, this.mComment);
            intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_REQUEST_CODE, this.mRequestCode);
            intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_TO_VERIFY, this.mIsToVerify);
            intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_LIMIT_APPLICABLE, this.mIsLimitApplicable);
            intentForAJRRechargePaymentActivity.putExtra("is_bank_add_money", this.isForBank);
            intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, this.isForGiftVoucher);
            intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_STO_CB_H5, this.isFromH5);
            intentForAJRRechargePaymentActivity.putExtra("vertical_name", this.screenName);
            if (paymentInstruments != null) {
                intentForAJRRechargePaymentActivity.putExtra("payment_instruments", paymentInstruments);
            }
            IJRAddMoneyHelperListener iJRAddMoneyHelperListener = this.mAddMoneyHelperListener;
            if (iJRAddMoneyHelperListener != null) {
                Intrinsics.checkNotNull(iJRAddMoneyHelperListener);
                if (iJRAddMoneyHelperListener.isFromThirdPartyApp()) {
                    intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_FROM_THIRD_PARTY_APP, true);
                }
            }
            if (this.mPaymentIntentAvailable) {
                PgUtils pgUtils = this.pgutils;
                intentForAJRRechargePaymentActivity.putExtra(pgUtils != null ? pgUtils.getBankOfferKey() : null, true);
            }
            intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.IS_BANK_OFFER_NEW, true);
            if (promoContext != null) {
                intentForAJRRechargePaymentActivity.putExtra("promo_context", promoContext);
            }
            companion.getAddMoneyListener().initPostVerifyNativePGFlow(rechargePayment, intentForAJRRechargePaymentActivity);
            if (this.sendMoneyInsufficientBalanceError) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = activity.getString(KOcix7AQ.add_n_pay_money_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{this.mAddMoneyAmount}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                intentForAJRRechargePaymentActivity.putExtra(CJRWalletConstants.KEY_ADD_MONEY_TITLE, str);
            }
            if (!TextUtils.isEmpty(this.linkType) && (map = rechargePayment.getmPGParams()) != null) {
                map.put((StringsKt.equals(this.linkType, "FIXED", true) || StringsKt.equals(this.linkType, "GENERIC", true)) ? CJRPGTransactionRequestUtils.LINK_ID : CJRPGTransactionRequestUtils.INVOICE_ID, this.id);
            }
            companion.getAddMoneyListener().invokePaymentDeferred(activity, intentForAJRRechargePaymentActivity, this);
        }
    }

    private final boolean isBankOffer(String jsonResponse, String manualPromoCode) {
        JSONObject jSONObjectOptJSONObject;
        if (manualPromoCode == null) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = new JSONObject(jsonResponse);
        } catch (JSONException e10) {
            e10.getMessage();
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("cart");
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("promoMetaData") : null;
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("campData") : null;
        if (jSONObjectOptJSONObject4 != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = manualPromoCode.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject(upperCase);
        } else {
            jSONObjectOptJSONObject = null;
        }
        return StringsKt.equals(Constants.BANK_OFFER_KEY, String.valueOf(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("campaignType") : null), true);
    }

    private final boolean isManualPromoBankPromo(int manualPromo, String manualPromoCode, PBRechargeCart response) {
        try {
            IJRAddMoneyHelperListener iJRAddMoneyHelperListener = this.mAddMoneyHelperListener;
            if (iJRAddMoneyHelperListener == null || !iJRAddMoneyHelperListener.isManualPromoAppmanagerEnabled()) {
                return manualPromo == 1;
            }
            if (manualPromo == 1) {
                String json = new Gson().toJson(response);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                if (isBankOffer(json, manualPromoCode)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            HashMap map = new HashMap();
            map.put(HawkEyeUtils.FILE_NAME, CJRAddMoneyHelper.class.getSimpleName());
            map.put("origin", SDKConstants.API_ERROR);
            map.put("flowType", "WALLET_LANDING");
            int lineNumber = e10.getStackTrace()[0].getLineNumber();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(lineNumber);
            map.put(HawkEyeUtils.LINE_NUMBER, sb2.toString());
            new AAnYcst();
            map.put(HawkEyeUtils.FUNCTION_NAME, AAnYcst.class.getEnclosingMethod().getName());
            AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_PROMO_API_UNKNWN_ERROR_KEY, AddMoneyGTMConstants.AM_PROMO_API_UNKNWN_ERROR_VALUE);
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.APPLY_PROMO_FLOW_NAME, (HashMap<String, String>) map, e10.getMessage(), "");
            return manualPromo == 1;
        }
    }

    private final boolean isSessionTimeoutError(PBNetworkCustomError error) {
        if ((error != null ? error.networkResponse : null) == null) {
            return false;
        }
        int i10 = error.networkResponse.statusCode;
        return i10 == 403 || i10 == 401 || i10 == 410;
    }

    private final void onNetworkError() {
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.extraVerifyCallStarted = false;
        onRequestComplete();
        CJRWalletUtility.INSTANCE.showNetworkErrorAlert(this.mActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRequestStart() {
        setProceedCallStarted(true);
        IJRAddMoneyHelperListener iJRAddMoneyHelperListener = this.mAddMoneyHelperListener;
        if (iJRAddMoneyHelperListener != null) {
            iJRAddMoneyHelperListener.onAddMoneyRequestStart();
        }
        if (this.isShowLoader) {
            showProgressDialog();
        }
    }

    private final void postVerify(String promoCode, boolean isFromAddMoneyClick, int manualPromoCode, String paymentFilters, boolean isPromoClicked, boolean isPaymodeClicked) {
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.mIsFromAddMoneyClick = isFromAddMoneyClick;
        JSONObject walletCart = getWalletCart(promoCode, paymentFilters, manualPromoCode);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("sso_token", VVpVRy.zDWsfFRp(activity));
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        if (cJRWalletUtility.isAddMoneyDefferedFlowEnabled() && this.mIsFromAddMoneyClick) {
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            if (companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_DEFERED_API_VERSION) == 1) {
                String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_DEFERED_VERIFY);
                this.mVerifyCartUrl = stringfromGTM;
                this.mVerifyCartUrl = stringfromGTM + "?payment_info=1&payment_info_version=2";
            } else {
                IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
                String orderVerifyURL = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getOrderVerifyURL();
                if (orderVerifyURL == null) {
                    orderVerifyURL = "";
                }
                String stringfromGTM2 = addMoneyListener.getStringfromGTM(AddMoneyGTMConstants.KEY_CART_DEFERED_VERIFY_V3, orderVerifyURL);
                this.mVerifyCartUrl = stringfromGTM2;
                this.mVerifyCartUrl = stringfromGTM2 + "?payment_info=1&payment_info_version=2&child_site_id=1&site_id=1";
                if (companion.getAddMoneyListener().getBooleanfromGTM(AddMoneyGTMConstants.AM_IS_BANK_OFFERS_ENABLED_ON_PG, true)) {
                    this.mVerifyCartUrl = this.mVerifyCartUrl + "&show_bank_offers=1";
                }
            }
        } else {
            this.mVerifyCartUrl = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_VERIFY);
        }
        if (this.mPaymentIntentAvailable && cJRWalletUtility.isAddMoneyDefferedFlowEnabled()) {
            AddMoneyListenerProvider.Companion companion2 = AddMoneyListenerProvider.INSTANCE;
            if (companion2.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_DEFERED_API_VERSION) != 1) {
                IAddMoneyListener addMoneyListener2 = companion2.getAddMoneyListener();
                String orderVerifyURL2 = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getOrderVerifyURL();
                this.mVerifyCartUrl = addMoneyListener2.getStringfromGTM(AddMoneyGTMConstants.KEY_CART_DEFERED_VERIFY_V3, orderVerifyURL2 != null ? orderVerifyURL2 : "");
            }
        }
        String strOsx7Pl0E = Bv3FS.osx7Pl0E(this.mVerifyCartUrl, activity);
        this.mVerifyCartUrl = strOsx7Pl0E;
        com.paytmbank.walletnew.utilitycommon.LNd998w lNd998w = com.paytmbank.walletnew.utilitycommon.LNd998w.eszJ2B0a;
        String strAXYSYCVY = lNd998w.aXYSYCVY(strOsx7Pl0E);
        this.mVerifyCartUrl = strAXYSYCVY;
        this.mVerifyCartUrl = lNd998w.eszJ2B0a(strAXYSYCVY);
        IAddMoneyListener addMoneyListener3 = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        String str = this.mVerifyCartUrl;
        Intrinsics.checkNotNull(str);
        String strInitPreVerifyNativePGFlow = addMoneyListener3.initPreVerifyNativePGFlow(str);
        this.mVerifyCartUrl = strInitPreVerifyNativePGFlow;
        String str2 = strInitPreVerifyNativePGFlow + "&source=paytm-app";
        this.mVerifyCartUrl = str2;
        this.manualPromoValue = manualPromoCode;
        if (manualPromoCode == 1) {
            this.mVerifyCartUrl = str2 + "&manual_promocode=1";
            this.isManualPromoOffer = true;
        } else {
            this.isManualPromoOffer = false;
        }
        if (!Lx1jI.eGN7m5(activity)) {
            onNetworkError();
            return;
        }
        this.mselectedPromoCode = promoCode;
        onRequestStart();
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(this).setContext(activity.getApplicationContext()).setRequestBody(walletCart.toString()).setDefaultParamsNeeded(false).setModel(new PBRechargeCart()).setRequestHeaders(map).setUrl(this.mVerifyCartUrl).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(activity.getClass().getSimpleName());
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    private final void sendFbAppsFlyerApplyPromoEvent(CJRCart cart) {
        if (cart == null || cart.getCartItems() == null) {
            return;
        }
        cart.getCartItems().size();
    }

    private final void sendFbAppsFlyerCheckOutEvent(CJRCart cart) {
        Activity activity = this.mActivity;
        if (activity != null) {
            AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().sendRechargeCheckOutEvent(activity, cart);
        }
    }

    private final void sendInsufficientGTM(String type) {
        try {
            HashMap map = new HashMap();
            map.put("new_wallet_screen_type", type);
            map.put("event_label4", this.source);
            Activity activity = this.mActivity;
            MkXy0K3.dUI84("new_wallet_pay_insufficient_balance_screen_loaded", map, activity != null ? activity.getApplicationContext() : null);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    private final void showLimitError(String errorInfo, String message) {
        final Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing() || TextUtils.isEmpty(message)) {
            return;
        }
        if (!TextUtils.isEmpty(errorInfo) && StringsKt.equals(errorInfo, CJRWalletConstants.PRIME, true)) {
            Lx1jI.iu8f9oI(activity, activity.getString(KOcix7AQ.add_money), message);
            return;
        }
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle(activity.getString(KOcix7AQ.add_money));
            builder.setMessage(message);
            builder.setPositiveButton(activity.getString(KOcix7AQ.f2581ok), new DialogInterface.OnClickListener() { // from class: o9.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    CJRAddMoneyHelper.showLimitError$lambda$17$lambda$15(activity, dialogInterface, i10);
                }
            });
            builder.setNegativeButton(activity.getString(KOcix7AQ.cancel), new DialogInterface.OnClickListener() { // from class: o9.AAnYcst
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    activity.isFinishing();
                }
            });
            builder.setCancelable(true);
            builder.show();
        } catch (Exception e10) {
            e10.printStackTrace();
            try {
                HashMap map = new HashMap();
                map.put(HawkEyeUtils.FILE_NAME, CJRAddMoneyHelper.class.getSimpleName());
                map.put("origin", "LOCAL_ERROR");
                map.put("flowType", "WALLET_LANDING");
                int lineNumber = e10.getStackTrace()[0].getLineNumber();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(lineNumber);
                map.put(HawkEyeUtils.LINE_NUMBER, sb2.toString());
                new N1vNRFSd();
                map.put(HawkEyeUtils.FUNCTION_NAME, N1vNRFSd.class.getEnclosingMethod().getName());
                String string = activity.getString(KOcix7AQ.am_wallet_limit_hawkeye_msg);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SHOW_LIMIT_ERROR_FLOW_NAME, (HashMap<String, String>) map, string, "");
            } catch (Exception e11) {
                e11.getMessage();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLimitError$lambda$17$lambda$15(Activity activity, DialogInterface dialogInterface, int i10) {
        d dVar = d.eszJ2B0a;
        dVar.oZ7qYn(dVar.rtsRj(), activity);
    }

    private final void showProgressDialog() {
        try {
            if (this.mProgressDialog == null) {
                this.mProgressDialog = CJRWalletUtility.INSTANCE.getWalletStyleProgressDialog(this.mActivity);
            }
            Dialog dialog = this.mProgressDialog;
            if (dialog == null || dialog.isShowing()) {
                return;
            }
            dialog.show();
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public final void addGV(double amount, String mobileNumber, String giftMessage, String receiverName, boolean isSelf) {
        try {
            this.mAddMoneyAmount = String.valueOf(amount);
            this.mobileNumber = mobileNumber;
            this.giftMessage = giftMessage;
            this.receiverName = receiverName;
            this.isSelf = isSelf;
            this.isGVFlow = true;
            this.isFromNewApplyPromoFlow = false;
            try {
                if (CJRWalletUtility.INSTANCE.isAddMoneyDefferedFlowEnabled()) {
                    postVerify(this.promoCode, true, 0, null, false, false);
                    return;
                } else {
                    postCheckout("");
                    return;
                }
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        e.printStackTrace();
    }

    public final void addMoney(String amount, String paymentIntent, boolean extraVerifyCAllStarted) {
        Exception exc;
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.extraVerifyCallStarted = extraVerifyCAllStarted;
        if (TextUtils.isEmpty(this.uniqRef)) {
            this.uniqRef = "Add_Money";
        }
        if (this.sendMoneyInsufficientBalanceError) {
            sendInsufficientGTM("send_money");
        }
        try {
            this.mRcf = 0.0d;
            this.mAddMoneyAmount = amount;
            if (paymentIntent != null) {
                try {
                    this.mPaymentIntents = new JSONArray(paymentIntent);
                    this.mPaymentIntentAvailable = true;
                } catch (Exception e10) {
                    exc = e10;
                }
            } else {
                this.mPaymentIntents = null;
                this.mPaymentIntentAvailable = false;
            }
            String string = "";
            try {
                if (TextUtils.isEmpty(amount) || StringsKt.equals(amount, ".", true) || isZeroAmt(amount) || !validateAmount(this.mAddMoneyAmount)) {
                    Resources resources = activity.getResources();
                    if (resources != null) {
                        if (hasCrossedMaximumAmount(this.mAddMoneyAmount)) {
                            string = resources.getString(KOcix7AQ.add_money_max_amount_error, activity.getString(KOcix7AQ.rupees) + " " + this.maxAllowedAmount);
                            Intrinsics.checkNotNull(string);
                        } else {
                            string = resources.getString(KOcix7AQ.invalid_amount);
                            Intrinsics.checkNotNull(string);
                        }
                    }
                    try {
                        HashMap map = new HashMap();
                        map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_TYPE, Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_ADD);
                        map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_TEXT, string);
                        map.put("event_label4", this.source);
                        MkXy0K3.dUI84(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR, map, activity.getApplicationContext());
                    } catch (Exception e11) {
                        if (Lx1jI.jAM6dcNA) {
                            e11.printStackTrace();
                        }
                    }
                    IJRAddMoneyHelperListener iJRAddMoneyHelperListener = this.mAddMoneyHelperListener;
                    if (iJRAddMoneyHelperListener != null) {
                        iJRAddMoneyHelperListener.onAddMoneyInvalidAmountEntered(string);
                        return;
                    }
                    return;
                }
                try {
                    HashMap map2 = new HashMap();
                    map2.put("screenName", Ac.RFQ3AA8.GTM_KEY_SCREEN_BOTTOM_NAV);
                    map2.put(Ac.RFQ3AA8.GTM_KEY_AMOUNT_ADD, amount);
                    map2.put("event_label4", this.source);
                    MkXy0K3.dUI84(Ac.RFQ3AA8.GTM_EVENT_WALLET_AMOUNT_ENTERED, map2, activity.getApplicationContext());
                } catch (Exception e12) {
                    if (Lx1jI.jAM6dcNA) {
                        e12.printStackTrace();
                    }
                }
                if (!CJRWalletUtility.INSTANCE.isAddMoneyDefferedFlowEnabled()) {
                    postCheckout("");
                    return;
                }
                this.isFromNewApplyPromoFlow = false;
                try {
                    postVerify(this.promoCode, true, 0, null, false, false);
                    return;
                } catch (Exception e13) {
                    e = e13;
                }
            } catch (Exception e14) {
                e = e14;
            }
        } catch (Exception e15) {
            e = e15;
        }
        exc = e;
        if (Lx1jI.jAM6dcNA) {
            exc.printStackTrace();
        }
    }

    public final void addMoneyForInsufficientBalanceError(String addMoneyAmount, boolean inSendMoneyInsufficientBalanceError, String email, String phoneNumber, String payeeSSOID, String sendMoneyAmount, String comment, String requestCode, String isToVerify, String isLimitApplicable, String uniqRef) {
        Intrinsics.checkNotNullParameter(isToVerify, "isToVerify");
        Intrinsics.checkNotNullParameter(isLimitApplicable, "isLimitApplicable");
        this.mAddMoneyAmount = addMoneyAmount;
        this.sendMoneyInsufficientBalanceError = inSendMoneyInsufficientBalanceError;
        this.mEmail = email;
        this.mPhoneNumber = phoneNumber;
        this.mPayeeSSOID = payeeSSOID;
        this.mSendMoneyAmount = sendMoneyAmount;
        this.mComment = comment;
        this.mRequestCode = requestCode;
        this.mIsToVerify = isToVerify;
        this.mIsLimitApplicable = isLimitApplicable;
        this.uniqRef = uniqRef;
        addMoney(addMoneyAmount, null, false);
    }

    public final void applyAnotherOffer(String value) {
        IJRAddMoneyHelperListener iJRAddMoneyHelperListener;
        if (TextUtils.isEmpty(value) || (iJRAddMoneyHelperListener = this.mAddMoneyHelperListener) == null) {
            return;
        }
        iJRAddMoneyHelperListener.handlePromoClick(value);
    }

    public final int getManualPromoValue() {
        return this.manualPromoValue;
    }

    public final String getMaxAllowedAmount() {
        return this.maxAllowedAmount;
    }

    public final PgUtils getPgutils() {
        return this.pgutils;
    }

    public final boolean getProceedCallStarted() {
        return this.proceedCallStarted;
    }

    public final String getPromoCode() {
        return this.promoCode;
    }

    public final void getPromoMsg(CJRCart cart) {
        String promoText = null;
        if (cart == null || cart.getPromoStatus() == null || !StringsKt.equals(cart.getPromoStatus(), "SUCCESS", true)) {
            this.mPromoTextMsg = null;
            return;
        }
        if (cart.getCartItems() != null && cart.getCartItems().size() > 0) {
            CJRCartProduct cJRCartProduct = cart.getCartItems().get(0);
            Intrinsics.checkNotNullExpressionValue(cJRCartProduct, "get(...)");
            CJRCartProduct cJRCartProduct2 = cJRCartProduct;
            cJRCartProduct2.getPromoCode();
            promoText = cJRCartProduct2.getPromoText();
            this.mPromoTextMsg = promoText;
        }
        if (TextUtils.isEmpty(promoText)) {
            this.mPromoTextMsg = cart.getPromoText();
        }
    }

    public final JsonObject getSavedPaymentInfo() {
        return this.savedPaymentInfo;
    }

    public final JsonObject getSavedPaymentInstrument() {
        return this.savedPaymentInstrument;
    }

    public final JsonObject getSavedPromoContext() {
        return this.savedPromoContext;
    }

    /* JADX INFO: renamed from: getVerifyCardResponse, reason: from getter */
    public final PBRechargeCart getMCart() {
        return this.mCart;
    }

    /* JADX INFO: renamed from: getmAddMoneyAmount, reason: from getter */
    public final String getMAddMoneyAmount() {
        return this.mAddMoneyAmount;
    }

    public final String getmAppliedPromoCode() {
        return this.promoCode;
    }

    /* JADX INFO: renamed from: getmPromoTextMsg, reason: from getter */
    public final String getMPromoTextMsg() {
        return this.mPromoTextMsg;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006e A[Catch: Exception -> 0x005c, NotFoundException -> 0x0060, TryCatch #2 {NotFoundException -> 0x0060, Exception -> 0x005c, blocks: (B:18:0x003b, B:21:0x0047, B:23:0x0051, B:32:0x006e, B:34:0x007b, B:35:0x0090, B:39:0x009c, B:41:0x00a3, B:90:0x01ba, B:94:0x01d0, B:96:0x01d6, B:42:0x00b8, B:30:0x0064, B:43:0x00c5, B:46:0x00cf, B:48:0x00dc, B:50:0x00e8, B:52:0x00ee, B:54:0x00fa, B:55:0x0103, B:57:0x0109, B:59:0x0111, B:60:0x0120, B:61:0x0151, B:63:0x0157, B:65:0x015f, B:66:0x016d, B:68:0x0173, B:70:0x017b, B:71:0x0187, B:74:0x018d, B:78:0x0197, B:80:0x019d, B:84:0x01a9, B:87:0x01b1, B:89:0x01b7), top: B:105:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[Catch: Exception -> 0x005c, NotFoundException -> 0x0060, TryCatch #2 {NotFoundException -> 0x0060, Exception -> 0x005c, blocks: (B:18:0x003b, B:21:0x0047, B:23:0x0051, B:32:0x006e, B:34:0x007b, B:35:0x0090, B:39:0x009c, B:41:0x00a3, B:90:0x01ba, B:94:0x01d0, B:96:0x01d6, B:42:0x00b8, B:30:0x0064, B:43:0x00c5, B:46:0x00cf, B:48:0x00dc, B:50:0x00e8, B:52:0x00ee, B:54:0x00fa, B:55:0x0103, B:57:0x0109, B:59:0x0111, B:60:0x0120, B:61:0x0151, B:63:0x0157, B:65:0x015f, B:66:0x016d, B:68:0x0173, B:70:0x017b, B:71:0x0187, B:74:0x018d, B:78:0x0197, B:80:0x019d, B:84:0x01a9, B:87:0x01b1, B:89:0x01b7), top: B:105:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3 A[Catch: Exception -> 0x005c, NotFoundException -> 0x0060, TryCatch #2 {NotFoundException -> 0x0060, Exception -> 0x005c, blocks: (B:18:0x003b, B:21:0x0047, B:23:0x0051, B:32:0x006e, B:34:0x007b, B:35:0x0090, B:39:0x009c, B:41:0x00a3, B:90:0x01ba, B:94:0x01d0, B:96:0x01d6, B:42:0x00b8, B:30:0x0064, B:43:0x00c5, B:46:0x00cf, B:48:0x00dc, B:50:0x00e8, B:52:0x00ee, B:54:0x00fa, B:55:0x0103, B:57:0x0109, B:59:0x0111, B:60:0x0120, B:61:0x0151, B:63:0x0157, B:65:0x015f, B:66:0x016d, B:68:0x0173, B:70:0x017b, B:71:0x0187, B:74:0x018d, B:78:0x0197, B:80:0x019d, B:84:0x01a9, B:87:0x01b1, B:89:0x01b7), top: B:105:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8 A[Catch: Exception -> 0x005c, NotFoundException -> 0x0060, TryCatch #2 {NotFoundException -> 0x0060, Exception -> 0x005c, blocks: (B:18:0x003b, B:21:0x0047, B:23:0x0051, B:32:0x006e, B:34:0x007b, B:35:0x0090, B:39:0x009c, B:41:0x00a3, B:90:0x01ba, B:94:0x01d0, B:96:0x01d6, B:42:0x00b8, B:30:0x0064, B:43:0x00c5, B:46:0x00cf, B:48:0x00dc, B:50:0x00e8, B:52:0x00ee, B:54:0x00fa, B:55:0x0103, B:57:0x0109, B:59:0x0111, B:60:0x0120, B:61:0x0151, B:63:0x0157, B:65:0x015f, B:66:0x016d, B:68:0x0173, B:70:0x017b, B:71:0x0187, B:74:0x018d, B:78:0x0197, B:80:0x019d, B:84:0x01a9, B:87:0x01b1, B:89:0x01b7), top: B:105:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0151 A[Catch: Exception -> 0x005c, NotFoundException -> 0x0060, TryCatch #2 {NotFoundException -> 0x0060, Exception -> 0x005c, blocks: (B:18:0x003b, B:21:0x0047, B:23:0x0051, B:32:0x006e, B:34:0x007b, B:35:0x0090, B:39:0x009c, B:41:0x00a3, B:90:0x01ba, B:94:0x01d0, B:96:0x01d6, B:42:0x00b8, B:30:0x0064, B:43:0x00c5, B:46:0x00cf, B:48:0x00dc, B:50:0x00e8, B:52:0x00ee, B:54:0x00fa, B:55:0x0103, B:57:0x0109, B:59:0x0111, B:60:0x0120, B:61:0x0151, B:63:0x0157, B:65:0x015f, B:66:0x016d, B:68:0x0173, B:70:0x017b, B:71:0x0187, B:74:0x018d, B:78:0x0197, B:80:0x019d, B:84:0x01a9, B:87:0x01b1, B:89:0x01b7), top: B:105:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:66:0x016d A[Catch: Exception -> 0x005c, NotFoundException -> 0x0060, TryCatch #2 {NotFoundException -> 0x0060, Exception -> 0x005c, blocks: (B:18:0x003b, B:21:0x0047, B:23:0x0051, B:32:0x006e, B:34:0x007b, B:35:0x0090, B:39:0x009c, B:41:0x00a3, B:90:0x01ba, B:94:0x01d0, B:96:0x01d6, B:42:0x00b8, B:30:0x0064, B:43:0x00c5, B:46:0x00cf, B:48:0x00dc, B:50:0x00e8, B:52:0x00ee, B:54:0x00fa, B:55:0x0103, B:57:0x0109, B:59:0x0111, B:60:0x0120, B:61:0x0151, B:63:0x0157, B:65:0x015f, B:66:0x016d, B:68:0x0173, B:70:0x017b, B:71:0x0187, B:74:0x018d, B:78:0x0197, B:80:0x019d, B:84:0x01a9, B:87:0x01b1, B:89:0x01b7), top: B:105:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0173 A[Catch: Exception -> 0x005c, NotFoundException -> 0x0060, TryCatch #2 {NotFoundException -> 0x0060, Exception -> 0x005c, blocks: (B:18:0x003b, B:21:0x0047, B:23:0x0051, B:32:0x006e, B:34:0x007b, B:35:0x0090, B:39:0x009c, B:41:0x00a3, B:90:0x01ba, B:94:0x01d0, B:96:0x01d6, B:42:0x00b8, B:30:0x0064, B:43:0x00c5, B:46:0x00cf, B:48:0x00dc, B:50:0x00e8, B:52:0x00ee, B:54:0x00fa, B:55:0x0103, B:57:0x0109, B:59:0x0111, B:60:0x0120, B:61:0x0151, B:63:0x0157, B:65:0x015f, B:66:0x016d, B:68:0x0173, B:70:0x017b, B:71:0x0187, B:74:0x018d, B:78:0x0197, B:80:0x019d, B:84:0x01a9, B:87:0x01b1, B:89:0x01b7), top: B:105:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0187 A[Catch: Exception -> 0x005c, NotFoundException -> 0x0060, TryCatch #2 {NotFoundException -> 0x0060, Exception -> 0x005c, blocks: (B:18:0x003b, B:21:0x0047, B:23:0x0051, B:32:0x006e, B:34:0x007b, B:35:0x0090, B:39:0x009c, B:41:0x00a3, B:90:0x01ba, B:94:0x01d0, B:96:0x01d6, B:42:0x00b8, B:30:0x0064, B:43:0x00c5, B:46:0x00cf, B:48:0x00dc, B:50:0x00e8, B:52:0x00ee, B:54:0x00fa, B:55:0x0103, B:57:0x0109, B:59:0x0111, B:60:0x0120, B:61:0x0151, B:63:0x0157, B:65:0x015f, B:66:0x016d, B:68:0x0173, B:70:0x017b, B:71:0x0187, B:74:0x018d, B:78:0x0197, B:80:0x019d, B:84:0x01a9, B:87:0x01b1, B:89:0x01b7), top: B:105:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:73:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x018d A[Catch: Exception -> 0x005c, NotFoundException -> 0x0060, TryCatch #2 {NotFoundException -> 0x0060, Exception -> 0x005c, blocks: (B:18:0x003b, B:21:0x0047, B:23:0x0051, B:32:0x006e, B:34:0x007b, B:35:0x0090, B:39:0x009c, B:41:0x00a3, B:90:0x01ba, B:94:0x01d0, B:96:0x01d6, B:42:0x00b8, B:30:0x0064, B:43:0x00c5, B:46:0x00cf, B:48:0x00dc, B:50:0x00e8, B:52:0x00ee, B:54:0x00fa, B:55:0x0103, B:57:0x0109, B:59:0x0111, B:60:0x0120, B:61:0x0151, B:63:0x0157, B:65:0x015f, B:66:0x016d, B:68:0x0173, B:70:0x017b, B:71:0x0187, B:74:0x018d, B:78:0x0197, B:80:0x019d, B:84:0x01a9, B:87:0x01b1, B:89:0x01b7), top: B:105:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0192  */
    /* JADX WARN: Code duplicated, block: B:77:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0197 A[Catch: Exception -> 0x005c, NotFoundException -> 0x0060, TryCatch #2 {NotFoundException -> 0x0060, Exception -> 0x005c, blocks: (B:18:0x003b, B:21:0x0047, B:23:0x0051, B:32:0x006e, B:34:0x007b, B:35:0x0090, B:39:0x009c, B:41:0x00a3, B:90:0x01ba, B:94:0x01d0, B:96:0x01d6, B:42:0x00b8, B:30:0x0064, B:43:0x00c5, B:46:0x00cf, B:48:0x00dc, B:50:0x00e8, B:52:0x00ee, B:54:0x00fa, B:55:0x0103, B:57:0x0109, B:59:0x0111, B:60:0x0120, B:61:0x0151, B:63:0x0157, B:65:0x015f, B:66:0x016d, B:68:0x0173, B:70:0x017b, B:71:0x0187, B:74:0x018d, B:78:0x0197, B:80:0x019d, B:84:0x01a9, B:87:0x01b1, B:89:0x01b7), top: B:105:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:79:0x019c  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a9 A[Catch: Exception -> 0x005c, NotFoundException -> 0x0060, TryCatch #2 {NotFoundException -> 0x0060, Exception -> 0x005c, blocks: (B:18:0x003b, B:21:0x0047, B:23:0x0051, B:32:0x006e, B:34:0x007b, B:35:0x0090, B:39:0x009c, B:41:0x00a3, B:90:0x01ba, B:94:0x01d0, B:96:0x01d6, B:42:0x00b8, B:30:0x0064, B:43:0x00c5, B:46:0x00cf, B:48:0x00dc, B:50:0x00e8, B:52:0x00ee, B:54:0x00fa, B:55:0x0103, B:57:0x0109, B:59:0x0111, B:60:0x0120, B:61:0x0151, B:63:0x0157, B:65:0x015f, B:66:0x016d, B:68:0x0173, B:70:0x017b, B:71:0x0187, B:74:0x018d, B:78:0x0197, B:80:0x019d, B:84:0x01a9, B:87:0x01b1, B:89:0x01b7), top: B:105:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b1 A[Catch: Exception -> 0x005c, NotFoundException -> 0x0060, TryCatch #2 {NotFoundException -> 0x0060, Exception -> 0x005c, blocks: (B:18:0x003b, B:21:0x0047, B:23:0x0051, B:32:0x006e, B:34:0x007b, B:35:0x0090, B:39:0x009c, B:41:0x00a3, B:90:0x01ba, B:94:0x01d0, B:96:0x01d6, B:42:0x00b8, B:30:0x0064, B:43:0x00c5, B:46:0x00cf, B:48:0x00dc, B:50:0x00e8, B:52:0x00ee, B:54:0x00fa, B:55:0x0103, B:57:0x0109, B:59:0x0111, B:60:0x0120, B:61:0x0151, B:63:0x0157, B:65:0x015f, B:66:0x016d, B:68:0x0173, B:70:0x017b, B:71:0x0187, B:74:0x018d, B:78:0x0197, B:80:0x019d, B:84:0x01a9, B:87:0x01b1, B:89:0x01b7), top: B:105:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b6  */
    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public void handleErrorCode(int i10, PBNetworkDataModel ijrPaytmDataModel, PBNetworkCustomError error) {
        PBNetworkCustomError pBNetworkCustomError;
        String alertTitle;
        String alertMessage;
        String fullUrl;
        String fullUrl2;
        Bundle bundle;
        String str;
        Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
        Intrinsics.checkNotNullParameter(error, "error");
        this.isFullDiscount = false;
        PBNetworkCustomError volleyError = getVolleyError(error);
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.extraVerifyCallStarted = false;
        onRequestComplete();
        if (this.isFromH5 && this.mAddMoneyH5SessionExpiryListener != null && isSessionTimeoutError(error)) {
            XHtY1tQ xHtY1tQ = this.mAddMoneyH5SessionExpiryListener;
            if (xHtY1tQ != null) {
                xHtY1tQ.a();
                return;
            }
            return;
        }
        handleCartVerifyError(volleyError);
        try {
            if (error.getNetworkResponse() != null && (error.getNetworkResponse().statusCode == 410 || error.getNetworkResponse().statusCode == 401)) {
                bundle = new Bundle();
                if (!TextUtils.isEmpty(this.mAddMoneyAmount)) {
                    Double dValueOf = Double.valueOf(this.mAddMoneyAmount);
                    Intrinsics.checkNotNullExpressionValue(dValueOf, "valueOf(...)");
                    bundle.putDouble("amount", dValueOf.doubleValue());
                }
                if (this.isForGiftVoucher) {
                    str = AddMoneyConstants.GIFT_VOUCHER;
                } else {
                    str = "wallet";
                }
                bundle.putString("tab", str);
                if (activity instanceof AddMoneyNewActivity) {
                    pBNetworkCustomError = error;
                    c.eszJ2B0a.q1ORKN(activity, pBNetworkCustomError, AddMoneyNewActivity.class.getCanonicalName(), bundle, Boolean.FALSE, false, true);
                } else {
                    pBNetworkCustomError = error;
                    c.eszJ2B0a.q1ORKN(activity, pBNetworkCustomError, null, bundle, Boolean.FALSE, false, true);
                }
            } else if (error.getNetworkResponse().statusCode == 403) {
                bundle = new Bundle();
                if (!TextUtils.isEmpty(this.mAddMoneyAmount)) {
                    Double dValueOf2 = Double.valueOf(this.mAddMoneyAmount);
                    Intrinsics.checkNotNullExpressionValue(dValueOf2, "valueOf(...)");
                    bundle.putDouble("amount", dValueOf2.doubleValue());
                }
                if (this.isForGiftVoucher) {
                    str = AddMoneyConstants.GIFT_VOUCHER;
                } else {
                    str = "wallet";
                }
                bundle.putString("tab", str);
                if (activity instanceof AddMoneyNewActivity) {
                    pBNetworkCustomError = error;
                    c.eszJ2B0a.q1ORKN(activity, pBNetworkCustomError, AddMoneyNewActivity.class.getCanonicalName(), bundle, Boolean.FALSE, false, true);
                } else {
                    pBNetworkCustomError = error;
                    c.eszJ2B0a.q1ORKN(activity, pBNetworkCustomError, null, bundle, Boolean.FALSE, false, true);
                }
            } else {
                pBNetworkCustomError = error;
                if (pBNetworkCustomError.getMessage() != null) {
                    String fullUrl3 = pBNetworkCustomError.getFullUrl();
                    Intrinsics.checkNotNullExpressionValue(fullUrl3, "getFullUrl(...)");
                    if (StringsKt.contains$default((CharSequence) fullUrl3, (CharSequence) AddMoneyGTMConstants.KEY_CART_CHECKOUT, false, 2, (Object) null) || !AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().checkErrorCode(activity, pBNetworkCustomError)) {
                        if (pBNetworkCustomError.getErrorType() == null && pBNetworkCustomError.getErrorType() == PBNetworkCustomError.ErrorType.TimeOutError) {
                            Lx1jI.iu8f9oI(activity, activity.getResources().getString(KOcix7AQ.network_error_heading), "We could not process the transaction. Please try again.");
                        } else if (pBNetworkCustomError.getErrorType() == null && pBNetworkCustomError.getErrorType() == PBNetworkCustomError.ErrorType.ServerError) {
                            Lx1jI.iu8f9oI(activity, pBNetworkCustomError.getAlertTitle(), pBNetworkCustomError.getAlertMessage());
                        } else {
                            if (this.mVerifyCartUrl != null) {
                                if (volleyError != null) {
                                    fullUrl = volleyError.getFullUrl();
                                } else {
                                    fullUrl = null;
                                }
                                if (fullUrl != null) {
                                    if (volleyError != null) {
                                        fullUrl2 = volleyError.getFullUrl();
                                    } else {
                                        fullUrl2 = null;
                                    }
                                    if (StringsKt.equals(fullUrl2, this.mVerifyCartUrl, true)) {
                                        return;
                                    }
                                }
                            }
                            if (volleyError != null) {
                                alertTitle = volleyError.getAlertTitle();
                            } else {
                                alertTitle = null;
                            }
                            if (volleyError != null) {
                                alertMessage = volleyError.getAlertMessage();
                            } else {
                                alertMessage = null;
                            }
                            Lx1jI.iu8f9oI(activity, alertTitle, alertMessage);
                        }
                    } else if (pBNetworkCustomError.getMessage() != null && StringsKt.equals(pBNetworkCustomError.getMessage(), "parsing_error", true)) {
                        Lx1jI.dalcauvV(activity, pBNetworkCustomError.getUrl(), null);
                    } else if (pBNetworkCustomError.getErrorType() == null || pBNetworkCustomError.getErrorType() != PBNetworkCustomError.ErrorType.TimeOutError) {
                        Lx1jI.iu8f9oI(activity, activity.getResources().getString(KOcix7AQ.network_error_heading), activity.getResources().getString(KOcix7AQ.network_error_message) + " " + pBNetworkCustomError.getUrl());
                    } else {
                        Lx1jI.iu8f9oI(activity, activity.getResources().getString(KOcix7AQ.network_error_heading), "We could not process the transaction. Please try again.");
                    }
                } else if (pBNetworkCustomError.getErrorType() == null) {
                    if (pBNetworkCustomError.getErrorType() == null) {
                        if (this.mVerifyCartUrl != null) {
                            if (volleyError != null) {
                                fullUrl = volleyError.getFullUrl();
                            } else {
                                fullUrl = null;
                            }
                            if (fullUrl != null) {
                                if (volleyError != null) {
                                    fullUrl2 = volleyError.getFullUrl();
                                } else {
                                    fullUrl2 = null;
                                }
                                if (StringsKt.equals(fullUrl2, this.mVerifyCartUrl, true)) {
                                    return;
                                }
                            }
                        }
                        if (volleyError != null) {
                            alertTitle = volleyError.getAlertTitle();
                        } else {
                            alertTitle = null;
                        }
                        if (volleyError != null) {
                            alertMessage = volleyError.getAlertMessage();
                        } else {
                            alertMessage = null;
                        }
                        Lx1jI.iu8f9oI(activity, alertTitle, alertMessage);
                    } else {
                        if (this.mVerifyCartUrl != null) {
                            if (volleyError != null) {
                                fullUrl = volleyError.getFullUrl();
                            } else {
                                fullUrl = null;
                            }
                            if (fullUrl != null) {
                                if (volleyError != null) {
                                    fullUrl2 = volleyError.getFullUrl();
                                } else {
                                    fullUrl2 = null;
                                }
                                if (StringsKt.equals(fullUrl2, this.mVerifyCartUrl, true)) {
                                    return;
                                }
                            }
                        }
                        if (volleyError != null) {
                            alertTitle = volleyError.getAlertTitle();
                        } else {
                            alertTitle = null;
                        }
                        if (volleyError != null) {
                            alertMessage = volleyError.getAlertMessage();
                        } else {
                            alertMessage = null;
                        }
                        Lx1jI.iu8f9oI(activity, alertTitle, alertMessage);
                    }
                } else if (pBNetworkCustomError.getErrorType() == null) {
                    if (this.mVerifyCartUrl != null) {
                        if (volleyError != null) {
                            fullUrl = volleyError.getFullUrl();
                        } else {
                            fullUrl = null;
                        }
                        if (fullUrl != null) {
                            if (volleyError != null) {
                                fullUrl2 = volleyError.getFullUrl();
                            } else {
                                fullUrl2 = null;
                            }
                            if (StringsKt.equals(fullUrl2, this.mVerifyCartUrl, true)) {
                                return;
                            }
                        }
                    }
                    if (volleyError != null) {
                        alertTitle = volleyError.getAlertTitle();
                    } else {
                        alertTitle = null;
                    }
                    if (volleyError != null) {
                        alertMessage = volleyError.getAlertMessage();
                    } else {
                        alertMessage = null;
                    }
                    Lx1jI.iu8f9oI(activity, alertTitle, alertMessage);
                } else {
                    if (this.mVerifyCartUrl != null) {
                        if (volleyError != null) {
                            fullUrl = volleyError.getFullUrl();
                        } else {
                            fullUrl = null;
                        }
                        if (fullUrl != null) {
                            if (volleyError != null) {
                                fullUrl2 = volleyError.getFullUrl();
                            } else {
                                fullUrl2 = null;
                            }
                            if (StringsKt.equals(fullUrl2, this.mVerifyCartUrl, true)) {
                                return;
                            }
                        }
                    }
                    if (volleyError != null) {
                        alertTitle = volleyError.getAlertTitle();
                    } else {
                        alertTitle = null;
                    }
                    if (volleyError != null) {
                        alertMessage = volleyError.getAlertMessage();
                    } else {
                        alertMessage = null;
                    }
                    Lx1jI.iu8f9oI(activity, alertTitle, alertMessage);
                }
            }
            String fullUrl4 = pBNetworkCustomError.getFullUrl();
            Intrinsics.checkNotNullExpressionValue(fullUrl4, "getFullUrl(...)");
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_CHECKOUT);
            if (stringfromGTM == null) {
                stringfromGTM = "";
            }
            if (StringsKt.contains$default((CharSequence) fullUrl4, (CharSequence) stringfromGTM, false, 2, (Object) null)) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.startTime;
                this.startTime = 0L;
                String stringfromGTM2 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_ADD_MONEY_WALLET_MERCHANT_ID);
                String str2 = this.screenName;
                ArrayList arrayList = new ArrayList(Arrays.asList(companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_CHECKOUT), "", "", this.source));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(jCurrentTimeMillis);
                MkXy0K3.zDWsfFRp(activity, "payment_gateway", stringfromGTM2, str2, arrayList, sb2.toString());
            }
        } catch (Resources.NotFoundException e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        } catch (Exception e11) {
            if (Lx1jI.jAM6dcNA) {
                e11.printStackTrace();
            }
        }
    }

    public final boolean hasCrossedMaximumAmount(String currentAmount) {
        Activity activity = this.mActivity;
        if (activity != null && !activity.isFinishing()) {
            try {
                if (!TextUtils.isEmpty(this.maxAllowedAmount) && !TextUtils.isEmpty(currentAmount)) {
                    String str = this.maxAllowedAmount;
                    Intrinsics.checkNotNull(str);
                    double d10 = Double.parseDouble(str);
                    Intrinsics.checkNotNull(currentAmount);
                    if (Double.parseDouble(currentAmount) > d10) {
                        return true;
                    }
                }
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
            }
        }
        return false;
    }

    public final boolean isLessThanMinimumAmt(String currentAmount) {
        Activity activity = this.mActivity;
        if (activity != null && !activity.isFinishing()) {
            try {
                if (!TextUtils.isEmpty(currentAmount)) {
                    Intrinsics.checkNotNull(currentAmount);
                    if (Double.parseDouble(currentAmount) < 1.0d) {
                        return true;
                    }
                }
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: isManualPromoOffer, reason: from getter */
    public final boolean getIsManualPromoOffer() {
        return this.isManualPromoOffer;
    }

    /* JADX INFO: renamed from: isProceedButtonClicked, reason: from getter */
    public final boolean getIsProceedButtonClicked() {
        return this.isProceedButtonClicked;
    }

    /* JADX INFO: renamed from: isPromoCodeApplied, reason: from getter */
    public final boolean getIsPromoCodeApplied() {
        return this.isPromoCodeApplied;
    }

    public final boolean isZeroAmt(String amt) {
        Double dValueOf;
        if (amt != null) {
            try {
                dValueOf = Double.valueOf(Double.parseDouble(amt));
            } catch (Exception e10) {
                if (!Lx1jI.jAM6dcNA) {
                    return false;
                }
                e10.printStackTrace();
                return false;
            }
        } else {
            dValueOf = null;
        }
        return Intrinsics.areEqual(dValueOf, 0.0d);
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public void onApiSuccess(PBNetworkDataModel dataModel) {
        CJRCart cart;
        CJRCart cart2;
        CJRCart cart3;
        boolean zAreEqual;
        String promoFailureText;
        IJRAddMoneyHelperListener iJRAddMoneyHelperListener;
        String string;
        Activity activity;
        Resources resources;
        PBRechargeCart pBRechargeCart;
        CJRCart cart4;
        CJRCart cart5;
        String string2;
        Activity activity2;
        Resources resources2;
        PBRechargeCart pBRechargeCart2;
        CJRCart cart6;
        CJRCart cart7;
        PBRechargeCart pBRechargeCart3;
        CJRCart cart8;
        CJRCart cart9;
        PBRechargeCart pBRechargeCart4;
        CJRCart cart10;
        CJRCart cart11;
        CJRCart cart12;
        CJRCart cart13;
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        Activity activity3 = this.mActivity;
        if (activity3 == null || activity3.isFinishing()) {
            return;
        }
        IJRAddMoneyHelperListener iJRAddMoneyHelperListener2 = this.mAddMoneyHelperListener;
        if (iJRAddMoneyHelperListener2 != null && iJRAddMoneyHelperListener2.isOROffersFlowEnabled() && this.extraVerifyCallStarted && this.mPaymentIntentAvailable && !this.isFromNewApplyPromoFlow) {
            onRequestComplete();
            this.extraVerifyCallStarted = false;
            return;
        }
        if (!(dataModel instanceof PBRechargeCart)) {
            if (dataModel instanceof PBPGTokenList) {
                onRequestComplete();
                handlePGTokenRequest((PBPGTokenList) dataModel);
                return;
            }
            if (dataModel instanceof PBRechargePayment) {
                onRequestComplete();
                handleRechargePaymentResponse((PBRechargePayment) dataModel);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.startTime;
                Activity activity4 = this.mActivity;
                AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
                String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_ADD_MONEY_WALLET_MERCHANT_ID);
                String str = this.screenName;
                ArrayList arrayList = new ArrayList(Arrays.asList(companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_CHECKOUT), "", "", this.source));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(jCurrentTimeMillis);
                MkXy0K3.zDWsfFRp(activity4, "payment_gateway", stringfromGTM, str, arrayList, sb2.toString());
                return;
            }
            return;
        }
        PBRechargeCart pBRechargeCart5 = (PBRechargeCart) dataModel;
        this.mCart = pBRechargeCart5;
        PgUtils pgUtils = this.pgutils;
        if (pgUtils != null) {
            pgUtils.setCartValue(pBRechargeCart5);
        }
        if (this.isFromNewApplyPromoFlow) {
            onRequestComplete();
            PBRechargeCart pBRechargeCart6 = this.mCart;
            if (pBRechargeCart6 == null || pBRechargeCart6.getCart() == null) {
                String stringfromGTM2 = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_PROMO_API_CART_EMPTY_KEY, AddMoneyGTMConstants.AM_PROMO_API_CART_EMPTY_VALUE);
                try {
                    HashMap map = new HashMap();
                    map.put(HawkEyeUtils.FILE_NAME, CJRAddMoneyHelper.class.getSimpleName());
                    map.put("origin", SDKConstants.API_ERROR);
                    map.put("flowType", "WALLET_LANDING");
                    map.put(HawkEyeUtils.LINE_NUMBER, stringfromGTM2);
                    new RFQ3AA8();
                    map.put(HawkEyeUtils.FUNCTION_NAME, RFQ3AA8.class.getEnclosingMethod().getName());
                    HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.APPLY_PROMO_FLOW_NAME, (HashMap<String, String>) map, stringfromGTM2, "");
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                PgUtils pgUtils2 = this.pgutils;
                if (pgUtils2 != null) {
                    pgUtils2.onVerifyPromoError(stringfromGTM2);
                    return;
                }
                return;
            }
            boolean zIsManualPromoBankPromo = isManualPromoBankPromo(this.manualPromoValue, this.promoCode, this.mCart);
            if (this.mPaymentFilters != null || zIsManualPromoBankPromo) {
                PBRechargeCart pBRechargeCart7 = this.mCart;
                this.savedPaymentInfo = (pBRechargeCart7 == null || (cart3 = pBRechargeCart7.getCart()) == null) ? null : cart3.getPaymentInfo();
                PBRechargeCart pBRechargeCart8 = this.mCart;
                this.savedPaymentInstrument = (pBRechargeCart8 == null || (cart2 = pBRechargeCart8.getCart()) == null) ? null : cart2.getPaymentInstruments();
                PBRechargeCart pBRechargeCart9 = this.mCart;
                this.savedPromoContext = (pBRechargeCart9 == null || (cart = pBRechargeCart9.getCart()) == null) ? null : cart.getMPromoContext();
            }
            try {
                PBRechargeCart pBRechargeCart10 = this.mCart;
                if (TextUtils.isEmpty((pBRechargeCart10 == null || (cart13 = pBRechargeCart10.getCart()) == null) ? null : cart13.getmPromoStatus())) {
                    zAreEqual = false;
                } else {
                    PBRechargeCart pBRechargeCart11 = this.mCart;
                    zAreEqual = Intrinsics.areEqual((pBRechargeCart11 == null || (cart12 = pBRechargeCart11.getCart()) == null) ? null : cart12.getmPromoStatus(), "success");
                }
                try {
                    PBRechargeCart pBRechargeCart12 = this.mCart;
                    if (TextUtils.isEmpty((pBRechargeCart12 == null || (cart11 = pBRechargeCart12.getCart()) == null) ? null : cart11.getPromoFailureTextU()) || (pBRechargeCart4 = this.mCart) == null || (cart10 = pBRechargeCart4.getCart()) == null || (promoFailureText = cart10.getPromoFailureTextU()) == null) {
                        promoFailureText = "";
                    }
                    if (TextUtils.isEmpty(promoFailureText)) {
                        PBRechargeCart pBRechargeCart13 = this.mCart;
                        if (!TextUtils.isEmpty((pBRechargeCart13 == null || (cart9 = pBRechargeCart13.getCart()) == null) ? null : cart9.getPromoFailureText()) && ((pBRechargeCart3 = this.mCart) == null || (cart8 = pBRechargeCart3.getCart()) == null || (promoFailureText = cart8.getPromoFailureText()) == null)) {
                            promoFailureText = "";
                        }
                    }
                    if (!zAreEqual && this.mPaymentIntentAvailable) {
                        PBRechargeCart pBRechargeCart14 = this.mCart;
                        if (pBRechargeCart14 == null || (cart7 = pBRechargeCart14.getCart()) == null || (string2 = cart7.getPromoFailureTextU()) == null) {
                            string2 = "";
                        }
                        if (TextUtils.isEmpty(string2) && ((pBRechargeCart2 = this.mCart) == null || (cart6 = pBRechargeCart2.getCart()) == null || (string2 = cart6.getPromoFailureText()) == null)) {
                            string2 = "";
                        }
                        if (TextUtils.isEmpty(string2) && ((activity2 = this.mActivity) == null || (resources2 = activity2.getResources()) == null || (string2 = resources2.getString(KOcix7AQ.msg_invalid_recharge_promo_code)) == null)) {
                            string2 = "";
                        }
                        PgUtils pgUtils3 = this.pgutils;
                        if (pgUtils3 != null) {
                            pgUtils3.onVerifyPromoError(string2);
                        }
                    } else if (this.manualPromoValue != 0 || zAreEqual || !TextUtils.isEmpty(this.mPaymentFilters) || this.mPaymentIntentAvailable) {
                        String str2 = promoFailureText;
                        if (this.manualPromoValue != 1) {
                            if (zAreEqual && this.mPaymentIntentAvailable && (iJRAddMoneyHelperListener = this.mAddMoneyHelperListener) != null) {
                                iJRAddMoneyHelperListener.isExtraVerifyCall(true);
                            }
                            PgUtils pgUtils4 = this.pgutils;
                            if (pgUtils4 != null) {
                                pgUtils4.callPgSuccessCallback(zAreEqual);
                            }
                        } else if (zAreEqual) {
                            PgUtils pgUtils5 = this.pgutils;
                            if (pgUtils5 != null) {
                                pgUtils5.callPgSuccessCallback(zAreEqual);
                            }
                        } else if (zIsManualPromoBankPromo) {
                            PgUtils pgUtils6 = this.pgutils;
                            if (pgUtils6 != null) {
                                pgUtils6.callPgSuccessCallback(zAreEqual);
                            }
                        } else {
                            String stringfromGTM3 = TextUtils.isEmpty(str2) ? AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_PROMO_API_UNKNWN_ERROR_KEY, AddMoneyGTMConstants.AM_PROMO_API_UNKNWN_ERROR_VALUE) : str2;
                            PgUtils pgUtils7 = this.pgutils;
                            if (pgUtils7 != null) {
                                pgUtils7.onVerifyPromoError(stringfromGTM3);
                            }
                        }
                    } else {
                        PBRechargeCart pBRechargeCart15 = this.mCart;
                        if (pBRechargeCart15 == null || (cart5 = pBRechargeCart15.getCart()) == null || (string = cart5.getPromoFailureTextU()) == null) {
                            string = "";
                        }
                        if (TextUtils.isEmpty(string) && ((pBRechargeCart = this.mCart) == null || (cart4 = pBRechargeCart.getCart()) == null || (string = cart4.getPromoFailureText()) == null)) {
                            string = "";
                        }
                        if (TextUtils.isEmpty(string) && ((activity = this.mActivity) == null || (resources = activity.getResources()) == null || (string = resources.getString(KOcix7AQ.msg_invalid_recharge_promo_code)) == null)) {
                            string = "";
                        }
                        PgUtils pgUtils8 = this.pgutils;
                        if (pgUtils8 != null) {
                            pgUtils8.onVerifyPromoError(string);
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                    HashMap map2 = new HashMap();
                    map2.put(HawkEyeUtils.FILE_NAME, CJRAddMoneyHelper.class.getSimpleName());
                    map2.put("origin", SDKConstants.API_ERROR);
                    map2.put("flowType", "WALLET_LANDING");
                    int lineNumber = e.getStackTrace()[0].getLineNumber();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(lineNumber);
                    map2.put(HawkEyeUtils.LINE_NUMBER, sb3.toString());
                    new LNd998w();
                    map2.put(HawkEyeUtils.FUNCTION_NAME, LNd998w.class.getEnclosingMethod().getName());
                    String stringfromGTM4 = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_PROMO_API_UNKNWN_ERROR_KEY, AddMoneyGTMConstants.AM_PROMO_API_UNKNWN_ERROR_VALUE);
                    HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.APPLY_PROMO_FLOW_NAME, (HashMap<String, String>) map2, e.getMessage(), "");
                    PgUtils pgUtils9 = this.pgutils;
                    if (pgUtils9 != null) {
                        pgUtils9.onVerifyPromoError(stringfromGTM4);
                    }
                }
            } catch (Exception e12) {
                e = e12;
                zAreEqual = false;
            }
            this.isFromNewApplyPromoFlow = false;
            if (!zAreEqual) {
                this.isPromoCodeApplied = false;
                return;
            }
        } else {
            onRequestComplete();
            handleRechargeCartResponse(this.mCart);
            IJRAddMoneyHelperListener iJRAddMoneyHelperListener3 = this.mAddMoneyHelperListener;
            if (iJRAddMoneyHelperListener3 != null && iJRAddMoneyHelperListener3.isOROffersFlowEnabled()) {
                return;
            }
        }
        PBRechargeCart pBRechargeCart16 = this.mCart;
        getPromoMsg(pBRechargeCart16 != null ? pBRechargeCart16.getCart() : null);
        if (this.mAddMoneyHelperListener != null) {
            this.isPromoCodeApplied = !TextUtils.isEmpty(this.promoCode);
            IJRAddMoneyHelperListener iJRAddMoneyHelperListener4 = this.mAddMoneyHelperListener;
            if (iJRAddMoneyHelperListener4 != null) {
                String str3 = this.promoCode;
                iJRAddMoneyHelperListener4.onAddMoneyVerifyResponse(str3 != null ? str3 : "");
            }
        }
    }

    @Override // com.paytmbank.walletnew.Xz7dCg
    public void onApplyPromoCodeClick(String promoCode) {
        Intrinsics.checkNotNullParameter(promoCode, "promoCode");
        this.mIsPromoCodeApplyClick = true;
        this.isFromNewApplyPromoFlow = false;
        postVerify(promoCode, false, 0, null, false, false);
    }

    public final void onAttachToFragment(Activity activity, IJRAddMoneyHelperListener addMoneyHelperListener) {
        onAttachToFragment(activity, addMoneyHelperListener, "addPayMoneyWallet");
    }

    public final void onClickApplyPromo(String amount) {
        String string;
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.mAddMoneyAmount = amount;
        if (TextUtils.isEmpty(amount)) {
            IJRAddMoneyHelperListener iJRAddMoneyHelperListener = this.mAddMoneyHelperListener;
            if (iJRAddMoneyHelperListener != null) {
                Resources resources = activity.getResources();
                if (resources == null || (string = resources.getString(KOcix7AQ.invalid_amount)) == null) {
                    string = "";
                }
                iJRAddMoneyHelperListener.onAddMoneyInvalidAmountEntered(string);
                return;
            }
            return;
        }
        String string2 = activity.getString(KOcix7AQ.apply_promo_code);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        P79vkN p79vkN = new P79vkN(activity, string2, activity.getString(KOcix7AQ.apply), this);
        this.mPromoCodeDialog = p79vkN;
        p79vkN.setCanceledOnTouchOutside(true);
        P79vkN p79vkN2 = this.mPromoCodeDialog;
        if (p79vkN2 != null) {
            p79vkN2.show();
        }
    }

    public final void onClickApplyPromoWithCode(String amount, String promoCode) {
        Resources resources;
        Intrinsics.checkNotNullParameter(promoCode, "promoCode");
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.mAddMoneyAmount = amount;
        if (!TextUtils.isEmpty(amount)) {
            onApplyPromoCodeClick(promoCode);
            return;
        }
        IJRAddMoneyHelperListener iJRAddMoneyHelperListener = this.mAddMoneyHelperListener;
        if (iJRAddMoneyHelperListener != null) {
            Activity activity2 = this.mActivity;
            iJRAddMoneyHelperListener.onAddMoneyInvalidAmountEntered((activity2 == null || (resources = activity2.getResources()) == null) ? null : resources.getString(KOcix7AQ.invalid_amount));
        }
    }

    public final void onDetachFromFragment() {
        this.mActivity = null;
        this.mAddMoneyHelperListener = null;
        this.uniqRef = null;
        this.isHideUpi_DebitCardOptions = false;
    }

    public final void onRequestComplete() {
        setProceedCallStarted(false);
        IJRAddMoneyHelperListener iJRAddMoneyHelperListener = this.mAddMoneyHelperListener;
        if (iJRAddMoneyHelperListener != null) {
            iJRAddMoneyHelperListener.onAddMoneyRequestComplete();
        }
        if (this.isShowLoader) {
            hideProgressDialog();
        }
    }

    public final void postCheckout(String walletToken) {
        postCheckout(walletToken, this);
    }

    public final void promoAppliedFromNewFlow(String promoCode, int manualPromoCode, String amount, String paymentFilters, JSONArray paymentIntents, boolean isPromoClicked, boolean isPaymodeClicked) {
        this.mIsPromoCodeApplyClick = true;
        this.promoCode = promoCode;
        this.isFromNewApplyPromoFlow = true;
        this.mAddMoneyAmount = amount;
        if (TextUtils.isEmpty(this.uniqRef)) {
            this.uniqRef = "Add_Money";
        }
        if (paymentIntents == null || paymentIntents.length() <= 0) {
            this.mPaymentIntents = null;
            this.mPaymentIntentAvailable = false;
        } else {
            try {
                this.mPaymentIntents = paymentIntents;
                this.mPaymentIntentAvailable = true;
            } catch (JSONException e10) {
                throw new RuntimeException(e10);
            }
        }
        this.mPaymentFilters = paymentFilters;
        postVerify(promoCode, true, manualPromoCode, paymentFilters, isPromoClicked, isPaymodeClicked);
    }

    public final void removePromocode() {
        setProceedCallStarted(false);
        this.mPromoTextMsg = null;
        this.promoCode = null;
        this.mPaymentIntents = null;
        this.mPaymentIntentAvailable = false;
        this.savedPromoContext = null;
        this.savedPaymentInstrument = null;
        this.savedPaymentInfo = null;
        this.saved_wallet_conv_fee = 0.0d;
        this.extraVerifyCallStarted = false;
        this.isPromoCodeApplied = false;
    }

    @Override // com.paytmbank.walletnew.CpUzy
    public void savedConvienenceFee(Double fee) {
        if (fee != null) {
            this.saved_wallet_conv_fee = fee.doubleValue();
        }
    }

    public final void setAddMoneyRcf(double rcf) {
        this.mRcf = rcf;
    }

    public final void setCcDcEnabled(Boolean ccDcEnabled) {
        this.isCcDcEnabled = ccDcEnabled;
    }

    public final void setIsForBank(boolean isForBank) {
        this.isForBank = isForBank;
    }

    public final void setIsForGiftVoucher(boolean isForGiftVoucher) {
        this.isForGiftVoucher = isForGiftVoucher;
    }

    public final void setIsForPostPaid(String postPaidLender, String paymentProductId) {
        this.isForPostPaid = true;
        this.mPostPaidLender = postPaidLender;
        this.mPostPaidPaymentProductId = paymentProductId;
    }

    public final void setIsFromH5(boolean value) {
        this.isFromH5 = value;
    }

    public final void setManualPromoOffer(boolean z10) {
        this.isManualPromoOffer = z10;
    }

    public final void setManualPromoValue(int i10) {
        this.manualPromoValue = i10;
    }

    public final void setOfferBody(JSONObject offerBody) {
        this.offerBody = offerBody;
    }

    public final void setPgutils(PgUtils pgUtils) {
        this.pgutils = pgUtils;
    }

    public final void setProceedButtonClicked(boolean proceedButtonClicked) {
        this.isProceedButtonClicked = proceedButtonClicked;
    }

    public final void setProceedCallStarted(boolean z10) {
        this.proceedCallStarted = z10;
    }

    public final void setPromoCodeApplied(boolean z10) {
        this.isPromoCodeApplied = z10;
    }

    public final void setPromocode(String promocode) {
        this.promoCode = promocode;
    }

    public final void setSavedPaymentInfo(JsonObject jsonObject) {
        this.savedPaymentInfo = jsonObject;
    }

    public final void setSavedPaymentInstrument(JsonObject jsonObject) {
        this.savedPaymentInstrument = jsonObject;
    }

    public final void setSavedPromoContext(JsonObject jsonObject) {
        this.savedPromoContext = jsonObject;
    }

    public final void setSource(String s10) {
        if (TextUtils.isEmpty(s10)) {
            return;
        }
        Intrinsics.checkNotNull(s10);
        this.source = s10;
    }

    public final void setWalletConvFee(double convFee) {
        this.wallet_conv_fee = convFee;
    }

    public final void setmAddMoneyAmount(String mAddMoneyAmount) {
        this.mAddMoneyAmount = mAddMoneyAmount;
    }

    public final void setmAddMoneyH5SessionExpiryListener(XHtY1tQ listener) {
        this.mAddMoneyH5SessionExpiryListener = listener;
    }

    public final void setmPaymentIntents(String paymentIntents) {
        if (TextUtils.isEmpty(paymentIntents)) {
            this.mPaymentIntentAvailable = false;
            return;
        }
        try {
            this.mPaymentIntentAvailable = true;
            JSONArray jSONArray = new JSONArray(paymentIntents);
            this.mPaymentIntents = jSONArray;
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                if (jSONArray.getJSONObject(i10).has("txnAmount")) {
                    jSONArray.getJSONObject(i10).remove("txnAmount");
                }
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public final void setmPromoTextMsg(String mPromoTextMsg) {
        this.mPromoTextMsg = mPromoTextMsg;
    }

    public final void showPromoDescription() {
        P79vkN p79vkN;
        try {
            P79vkN p79vkN2 = this.mPromoCodeDialog;
            if (p79vkN2 == null || p79vkN2.isShowing() || (p79vkN = this.mPromoCodeDialog) == null) {
                return;
            }
            p79vkN.show();
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public final void updateUiFroAppliedPromo() {
        if (this.mAddMoneyHelperListener != null) {
            this.isPromoCodeApplied = !TextUtils.isEmpty(this.promoCode);
            IJRAddMoneyHelperListener iJRAddMoneyHelperListener = this.mAddMoneyHelperListener;
            if (iJRAddMoneyHelperListener != null) {
                iJRAddMoneyHelperListener.onAddMoneyVerifyResponse(this.promoCode);
            }
        }
    }

    public final boolean validateAmount(String amount) {
        Activity activity = this.mActivity;
        if (activity != null && !activity.isFinishing()) {
            try {
                if (!TextUtils.isEmpty(amount) && !hasCrossedMaximumAmount(this.mAddMoneyAmount) && !isLessThanMinimumAmt(this.mAddMoneyAmount)) {
                    return true;
                }
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
            }
        }
        return false;
    }

    public final void verifyCart(String mAddMoneyAmount, String uniqRefId, PBNetworkCommonApiListener paytmCommonApiListener) {
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        this.mAddMoneyAmount = mAddMoneyAmount;
        this.uniqRef = uniqRefId;
        verifyCart(paytmCommonApiListener);
    }

    public final void onAttachToFragment(Activity activity, IJRAddMoneyHelperListener addMoneyHelperListener, String screenNameForPulse) {
        Intrinsics.checkNotNullParameter(screenNameForPulse, "screenNameForPulse");
        this.mActivity = activity;
        this.mAddMoneyHelperListener = addMoneyHelperListener;
        try {
            this.maxAllowedAmount = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_PAYTM_CASH_MAX_AMOUNT);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
        this.screenName = screenNameForPulse;
    }

    public final void postCheckout(String addMoneyAmount, String uniqueRefId, String walletToken, PBNetworkCommonApiListener listener) {
        this.uniqRef = uniqueRefId;
        this.mAddMoneyAmount = addMoneyAmount;
        postCheckout(walletToken, listener);
    }

    public final void verifyCart(PBNetworkCommonApiListener paytmCommonApiListener) {
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.mIsFromAddMoneyClick = true;
        JSONObject walletCart = getWalletCart(this.promoCode, null, 0);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("sso_token", VVpVRy.zDWsfFRp(activity));
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        if (companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_DEFERED_API_VERSION) == 1) {
            this.mVerifyCartUrl = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_DEFERED_VERIFY_V2) + "?payment_info_version=2";
        } else {
            IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
            String orderVerifyURL = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getOrderVerifyURL();
            if (orderVerifyURL == null) {
                orderVerifyURL = "";
            }
            String stringfromGTM = addMoneyListener.getStringfromGTM(AddMoneyGTMConstants.KEY_CART_DEFERED_VERIFY_V3, orderVerifyURL);
            this.mVerifyCartUrl = stringfromGTM;
            this.mVerifyCartUrl = stringfromGTM + "?payment_info=1&payment_info_version=2&child_site_id=1&site_id=1";
        }
        if (companion.getAddMoneyListener().getBooleanfromGTM(AddMoneyGTMConstants.AM_IS_BANK_OFFERS_ENABLED_ON_PG, true)) {
            this.mVerifyCartUrl = this.mVerifyCartUrl + "&show_bank_offers=1";
        }
        if (this.mPaymentIntentAvailable && CJRWalletUtility.INSTANCE.isAddMoneyDefferedFlowEnabled() && companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_DEFERED_API_VERSION) != 1) {
            IAddMoneyListener addMoneyListener2 = companion.getAddMoneyListener();
            String orderVerifyURL2 = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getOrderVerifyURL();
            this.mVerifyCartUrl = addMoneyListener2.getStringfromGTM(AddMoneyGTMConstants.KEY_CART_DEFERED_VERIFY_V3, orderVerifyURL2 != null ? orderVerifyURL2 : "");
        }
        String strIvfTYNl = Lx1jI.ivfTYNl(activity, this.mVerifyCartUrl);
        this.mVerifyCartUrl = strIvfTYNl;
        com.paytmbank.walletnew.utilitycommon.LNd998w lNd998w = com.paytmbank.walletnew.utilitycommon.LNd998w.eszJ2B0a;
        String strAXYSYCVY = lNd998w.aXYSYCVY(strIvfTYNl);
        this.mVerifyCartUrl = strAXYSYCVY;
        this.mVerifyCartUrl = lNd998w.eszJ2B0a(strAXYSYCVY);
        IAddMoneyListener addMoneyListener3 = companion.getAddMoneyListener();
        String str = this.mVerifyCartUrl;
        Intrinsics.checkNotNull(str);
        String strInitPreVerifyNativePGFlow = addMoneyListener3.initPreVerifyNativePGFlow(str);
        this.mVerifyCartUrl = strInitPreVerifyNativePGFlow;
        this.mVerifyCartUrl = strInitPreVerifyNativePGFlow + "&source=paytm-app";
        if (Lx1jI.eGN7m5(activity)) {
            onRequestStart();
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new XbU7b(activity, paytmCommonApiListener)).setContext(activity.getApplicationContext()).setRequestBody(walletCart.toString()).setModel(new PBRechargeCart()).setRequestHeaders(map).setDefaultParamsNeeded(false).setUrl(this.mVerifyCartUrl).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(activity.getClass().getSimpleName());
            pBCommonNetworkCallBuild.performNetworkRequest();
            return;
        }
        onNetworkError();
    }

    public final void postCheckout(String walletToken, PBNetworkCommonApiListener listener) {
        String stringfromGTM;
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        JSONObject walletCart = getWalletCart(this.promoCode, null, 0);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("sso_token", VVpVRy.zDWsfFRp(this.mActivity));
        if (walletToken != null && !TextUtils.isEmpty(walletToken)) {
            map.put(SFMiYa.KEY_WALLET_TOKEN, walletToken);
        }
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        companion.getAddMoneyListener().clearRiskInformationController();
        Activity activity2 = this.mActivity;
        if (activity2 != null) {
            companion.getAddMoneyListener().setRiskExtendedInfo(activity2, null, null, false, null);
        }
        String jsonOfRiskExtendedInfo = companion.getAddMoneyListener().getJsonOfRiskExtendedInfo();
        if (!TextUtils.isEmpty(jsonOfRiskExtendedInfo)) {
            map.put("risk_extended_info", jsonOfRiskExtendedInfo);
        }
        companion.getAddMoneyListener().clearRiskInformationController();
        if (CJRWalletUtility.INSTANCE.isAddMoneyDefferedFlowEnabled()) {
            if (!this.isFullDiscount && companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.AM_DEFERED_API_VERSION) != 1) {
                IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
                String orderCheckOutURL = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getOrderCheckOutURL();
                if (orderCheckOutURL == null) {
                    orderCheckOutURL = "";
                }
                stringfromGTM = addMoneyListener.getStringfromGTM(AddMoneyGTMConstants.KEY_CART_DEFERED_CHECKOUT_V3, orderCheckOutURL);
            } else {
                stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_DEFERED_CHECKOUT);
            }
        } else {
            stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_CHECKOUT);
        }
        String strOsx7Pl0E = Bv3FS.osx7Pl0E(stringfromGTM, this.mActivity);
        com.paytmbank.walletnew.utilitycommon.LNd998w lNd998w = com.paytmbank.walletnew.utilitycommon.LNd998w.eszJ2B0a;
        String strAXYSYCVY = lNd998w.aXYSYCVY(strOsx7Pl0E);
        String strBzHsCEa = Lx1jI.bzHsCEa();
        Intrinsics.checkNotNullExpressionValue(strBzHsCEa, "getClientId(...)");
        Uri.Builder builderBuildUpon = Uri.parse(strAXYSYCVY).buildUpon();
        builderBuildUpon.appendQueryParameter("client_id", strBzHsCEa);
        String strJAMNa31d = Lx1jI.jAMNa31d(lNd998w.eszJ2B0a(builderBuildUpon.build().toString()), "POST");
        if (companion.getAddMoneyListener().getBooleanfromGTM(AddMoneyGTMConstants.KEY_ADD_MONEY_USING_NATIVE_SDK, false) && this.mIsInvokedFromAddMoneyForNativeSdk) {
            IAddMoneyListener addMoneyListener2 = companion.getAddMoneyListener();
            Intrinsics.checkNotNull(strJAMNa31d);
            strJAMNa31d = addMoneyListener2.initPreVerifyNativePGFlow(strJAMNa31d);
        }
        String str = strJAMNa31d + "&source=paytm-app";
        if (Lx1jI.eGN7m5(this.mActivity)) {
            onRequestStart();
            PBCommonNetworkCallBuilder pBCommonNetworkCallBuilderEszJ2B0a = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(listener);
            Activity activity3 = this.mActivity;
            PBCommonNetworkCall pBCommonNetworkCallBuild = pBCommonNetworkCallBuilderEszJ2B0a.setContext(activity3 != null ? activity3.getApplicationContext() : null).setRequestBody(walletCart.toString()).setModel(new PBRechargePayment()).setRequestHeaders(map).setDefaultParamsNeeded(false).setUrl(str).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            Activity activity4 = this.mActivity;
            pBCommonNetworkCallBuild.setTag(activity4 != null ? activity4.getClass().getSimpleName() : null);
            pBCommonNetworkCallBuild.performNetworkRequest();
            this.startTime = System.currentTimeMillis();
            return;
        }
        onNetworkError();
    }

    public final void onAttachToFragment(Activity activity, IJRAddMoneyHelperListener addMoneyHelperListener, IWF8xU2q addMoneyListener) {
        this.mActivity = activity;
        this.mAddMoneyHelperListener = addMoneyHelperListener;
        try {
            this.maxAllowedAmount = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_PAYTM_CASH_MAX_AMOUNT);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public CJRAddMoneyHelper() {
        this.mIsToVerify = "0";
        this.mIsLimitApplicable = "0";
        this.isShowLoader = true;
        this.screenName = "";
        this.verticalId = "wallet";
        this.source = "";
        this.bankOfferPromo = "";
        this.isProceedButtonClicked = true;
        this.pgutils = new PgUtils(this.mActivity, this);
    }

    public final void addMoneyForInsufficientBalanceError(String addMoneyAmount, boolean inSendMoneyInsufficientBalanceError, String uniqRef) {
        this.mAddMoneyAmount = addMoneyAmount;
        this.sendMoneyInsufficientBalanceError = inSendMoneyInsufficientBalanceError;
        this.uniqRef = uniqRef;
        addMoney(addMoneyAmount, null, false);
    }

    public final void addMoneyForInsufficientBalanceError(String addMoneyAmount, boolean inSendMoneyInsufficientBalanceError, String uniqRef, String linkType, String id2) {
        this.mAddMoneyAmount = addMoneyAmount;
        this.sendMoneyInsufficientBalanceError = inSendMoneyInsufficientBalanceError;
        this.uniqRef = uniqRef;
        this.linkType = linkType;
        this.id = id2;
        addMoney(addMoneyAmount, null, false);
    }

    public final void setBankOffer(boolean isBankOffer) {
    }
}
