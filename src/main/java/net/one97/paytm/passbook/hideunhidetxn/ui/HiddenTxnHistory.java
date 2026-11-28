package net.one97.paytm.passbook.hideunhidetxn.ui;

import Hg.PaymentHistoryResponse;
import Jg.UthFilterValue;
import Jg.UthSearchFilterMetaDataModel;
import Mg.PaymentHistoryTransactionItems;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.YcaGN;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.ZTkvew3;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;
import net.one97.paytm.passbook.search.viewmodel.SearchTransactionHistoryViewModel;
import net.one97.paytm.passbook.upipassbook.UpiPassbookActivity;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Activity;
import net.one97.paytm.passbook.utility.B7egvu;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.O0DWnU;
import net.one97.paytm.passbook.utility.QChIE25g;
import net.one97.paytm.passbook.utility.UvR31Td;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p106dd.ECK8f;
import p386mh.HideUnHideResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000Þ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ø\u00012\u00020\u00012\u00020\u0002:\u0002ù\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u001d\u0010\r\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J!\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J3\u0010#\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00192\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019H\u0002¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u0017\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b/\u0010.J\u001f\u00102\u001a\u00020\u00052\u0006\u00101\u001a\u0002002\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u0010\u0004J\u0019\u00106\u001a\u00020\u00052\b\b\u0002\u00105\u001a\u00020+H\u0002¢\u0006\u0004\b6\u0010.J\u000f\u00107\u001a\u00020\u0005H\u0002¢\u0006\u0004\b7\u0010\u0004J\u0017\u0010:\u001a\u00020\u00052\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010>\u001a\u00020\u00052\b\u0010=\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0005H\u0002¢\u0006\u0004\b@\u0010\u0004J\u0017\u0010B\u001a\u00020\u00052\u0006\u0010=\u001a\u00020AH\u0002¢\u0006\u0004\bB\u0010CJ\u001b\u0010F\u001a\u00020\u00052\n\b\u0002\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00052\u0006\u0010=\u001a\u00020HH\u0002¢\u0006\u0004\bI\u0010JJ'\u0010O\u001a\u00020\u00052\u000e\u0010M\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010K2\u0006\u0010N\u001a\u00020\u001dH\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010Q\u001a\u00020\u00052\u0006\u0010=\u001a\u00020H2\u0006\u0010N\u001a\u00020\u001dH\u0002¢\u0006\u0004\bQ\u0010RJ3\u0010V\u001a\u00020\u00052\b\u0010S\u001a\u0004\u0018\u00010\u001d2\u0006\u0010N\u001a\u00020\u001d2\b\u0010T\u001a\u0004\u0018\u00010\u001d2\u0006\u0010U\u001a\u00020+H\u0002¢\u0006\u0004\bV\u0010WJ)\u0010Y\u001a\u00020\u00052\b\u0010X\u001a\u0004\u0018\u00010\u001d2\u0006\u0010N\u001a\u00020\u001d2\u0006\u0010U\u001a\u00020+H\u0002¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u0005H\u0002¢\u0006\u0004\b[\u0010\u0004J\u001f\u0010_\u001a\u00020\u00052\u000e\u0010^\u001a\n\u0012\u0004\u0012\u00020]\u0018\u00010\\H\u0002¢\u0006\u0004\b_\u0010`J\u001f\u0010a\u001a\u00020\u00052\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020\u001dH\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020\u00052\u0006\u0010c\u001a\u00020+H\u0002¢\u0006\u0004\bd\u0010.J\u0017\u0010f\u001a\u00020\u00052\u0006\u0010=\u001a\u00020eH\u0002¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020\u00052\u0006\u0010=\u001a\u00020hH\u0002¢\u0006\u0004\bi\u0010jJ#\u0010n\u001a\u00020\u001d2\b\u0010l\u001a\u0004\u0018\u00010k2\b\u0010m\u001a\u0004\u0018\u00010kH\u0002¢\u0006\u0004\bn\u0010oJ\u0017\u0010r\u001a\u00020+2\u0006\u0010q\u001a\u00020pH\u0002¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u0005H\u0002¢\u0006\u0004\bt\u0010\u0004J\u000f\u0010u\u001a\u00020\u0005H\u0002¢\u0006\u0004\bu\u0010\u0004J\u000f\u0010v\u001a\u00020\u0005H\u0002¢\u0006\u0004\bv\u0010\u0004J\u0017\u0010x\u001a\u00020\u00052\u0006\u0010w\u001a\u00020+H\u0002¢\u0006\u0004\bx\u0010.JE\u0010~\u001a\u00020\u00052\b\u0010S\u001a\u0004\u0018\u00010\u001d2\b\u0010T\u001a\u0004\u0018\u00010\u001d2\b\u0010z\u001a\u0004\u0018\u00010y2\u0006\u0010{\u001a\u00020y2\u0006\u0010}\u001a\u00020|2\u0006\u0010U\u001a\u00020+H\u0002¢\u0006\u0004\b~\u0010\u007fJ\u0012\u0010\u0080\u0001\u001a\u00020yH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001e\u0010\u0084\u0001\u001a\u00020\u00052\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u0001H\u0014¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0013\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J!\u0010\u0089\u0001\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0005\b\u0089\u0001\u0010\u0015J\u001c\u0010\u008a\u0001\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J<\u0010\u0090\u0001\u001a\u00020\u00052\u0007\u0010\u008c\u0001\u001a\u00020\u001d2!\u0010\u008f\u0001\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u008d\u0001j\r\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u0001`\u008e\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001a\u0010\u0093\u0001\u001a\u00020\u00052\t\b\u0002\u0010\u0092\u0001\u001a\u00020+¢\u0006\u0005\b\u0093\u0001\u0010.J\u000f\u0010\u0094\u0001\u001a\u00020\u0005¢\u0006\u0005\b\u0094\u0001\u0010\u0004J\u0011\u0010\u0095\u0001\u001a\u00020\u0005H\u0014¢\u0006\u0005\b\u0095\u0001\u0010\u0004J\u0011\u0010\u0096\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0005\b\u0096\u0001\u0010\u0004J-\u0010\u009a\u0001\u001a\u00020\u00052\u0007\u0010\u0097\u0001\u001a\u00020y2\u0007\u0010\u0098\u0001\u001a\u00020+2\u0007\u0010\u0099\u0001\u001a\u00020yH\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001a\u0010\u009c\u0001\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J%\u0010\u009f\u0001\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001a\u0010¢\u0001\u001a\u00020\u00052\u0007\u0010¡\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\b¢\u0001\u0010 J\u0011\u0010£\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0005\b£\u0001\u0010\u0004J\u0011\u0010¤\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0005\b¤\u0001\u0010\u0004J\u001a\u0010¥\u0001\u001a\u00020\u00052\u0007\u0010¡\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\b¥\u0001\u0010 J\u0012\u0010¦\u0001\u001a\u00020\u0000H\u0016¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001a\u0010©\u0001\u001a\u00020\u00052\u0007\u0010¨\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\b©\u0001\u0010 R(\u0010ª\u0001\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0005\b®\u0001\u0010.R\u001a\u0010°\u0001\u001a\u00030¯\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001a\u0010³\u0001\u001a\u00030²\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001a\u0010¶\u0001\u001a\u00030µ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001a\u0010¹\u0001\u001a\u00030¸\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001a\u0010¼\u0001\u001a\u00030»\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001a\u0010¿\u0001\u001a\u00030¾\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u0019\u0010Á\u0001\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0019\u0010Ã\u0001\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÃ\u0001\u0010Â\u0001R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R7\u0010È\u0001\u001a \u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0Æ\u0001j\u000f\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d`Ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u0019\u0010Ê\u0001\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010«\u0001R\u0019\u0010Ë\u0001\u001a\u00020y8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u0019\u0010Í\u0001\u001a\u00020y8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Ì\u0001R\u0019\u0010Î\u0001\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010«\u0001R!\u0010Ñ\u0001\u001a\n\u0012\u0005\u0012\u00030Ð\u00010Ï\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u0018\u0010Ô\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u0019\u0010Ö\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0019\u0010Ø\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010×\u0001R\u0019\u0010Ù\u0001\u001a\u00020y8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ì\u0001R*\u0010Û\u0001\u001a\u00030Ú\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R*\u0010â\u0001\u001a\u00030á\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001R*\u0010é\u0001\u001a\u00030è\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R \u0010ó\u0001\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bï\u0001\u0010ð\u0001\u001a\u0006\bñ\u0001\u0010ò\u0001R\u001c\u0010õ\u0001\u001a\u0005\u0018\u00010ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u0017\u0010÷\u0001\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\b\n\u0006\b÷\u0001\u0010×\u0001¨\u0006ú\u0001"}, d2 = {"Lnet/one97/paytm/passbook/hideunhidetxn/ui/HiddenTxnHistory;", "Lnet/one97/paytm/passbook/base/BaseActivity;", "Lni/MY3jR$MY3jR;", "<init>", "()V", "", "deleteUthSearchListingPreferences", "setAnimations", "initialiseViews", "setNoDataAnimations", "Ljava/util/concurrent/CopyOnWriteArrayList;", "LMg/U080F;", "tempUthList", "updateAdapterData", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "observeAdapterEvents", "LMg/JmXmcSi;", TooltipItemAddressModel.TYPE_ITEM, "LJg/Bv3FS;", "uthSearchFilterMetaDataResponse", "navigateToTransactionDetails", "(LMg/JmXmcSi;LJg/Bv3FS;)V", "Landroid/content/Intent;", "createIntentForTransactionDetails", "(LMg/JmXmcSi;LJg/Bv3FS;)Landroid/content/Intent;", "Lkotlin/Function0;", "dragToHide", "openUnHideTxnBottomSheet", "(LMg/U080F;Lkotlin/jvm/functions/Function0;)V", "", "msg", "openErrorBottomSheet", "(Ljava/lang/String;)V", "showSuccessSnackBar", "closeBtmSheet", "unHideTxn", "(LMg/U080F;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lnet/one97/paytm/passbook/search/viewmodel/SearchTransactionHistoryViewModel;", "searchTransactionHistoryViewModel", SDKConstants.PUSH_FROM_INTENT, "fetchDataAndSetUi", "(Lnet/one97/paytm/passbook/search/viewmodel/SearchTransactionHistoryViewModel;Landroid/content/Intent;)V", "setupRecyclerViewAdapter", "", "enable", "showLoaderOnTheBasisOfPage", "(Z)V", "showShimmer", "Lcom/airbnb/lottie/LottieAnimationView;", "loader", "enableLoader", "(Lcom/airbnb/lottie/LottieAnimationView;Z)V", "fetchTransactionHistory", "autoSuggestShowFlag", "fetchPaymentHistoryFromNetwork", "observeSearchStates", "LGh/AAnYcst;", "hideUnHideResponseState", "handleHideUnHideResponse", "(LGh/AAnYcst;)V", "LGh/RFQ3AA8;", "searchTransactionHistoryStates", "handlePaymentHistoryResponse", "(LGh/RFQ3AA8;)V", "showNoConnectionAlert", "LGh/RFQ3AA8$MY3jR;", "handleErrorStates", "(LGh/RFQ3AA8$MY3jR;)V", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "showSessionTimeoutAlertScreen", "(Lcom/paytm/network/model/NetworkCustomError;)V", "LGh/RFQ3AA8$LNd998w;", "handlePaymentHistoryResponseState", "(LGh/RFQ3AA8$LNd998w;)V", "Lth/AAnYcst;", "LHg/JmXmcSi;", "response", "searchResultsSource", "handleError", "(Lth/AAnYcst;Ljava/lang/String;)V", "handleSuccessState", "(LGh/RFQ3AA8$LNd998w;Ljava/lang/String;)V", "message", "responseCode", "isRetryAble", "handleFailureState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "errorMsg", "showErrorPage", "(Ljava/lang/String;Ljava/lang/String;Z)V", "handleNoTransactionState", "", "LMg/GU39Hcg;", "txns", "updateTxnsInAdapter", "(Ljava/util/List;)V", "handleTransactionState", "(LHg/JmXmcSi;Ljava/lang/String;)V", "makeShowMoreVisible", "addShowMoreView", "LGh/RFQ3AA8$RFQ3AA8;", "handlePaymentHistoryResponseCacheState", "(LGh/RFQ3AA8$RFQ3AA8;)V", "LGh/RFQ3AA8$N1vNRFSd;", "handleShowMoreUIState", "(LGh/RFQ3AA8$N1vNRFSd;)V", "", "min", "max", "getFormattedAmount", "(Ljava/lang/Double;Ljava/lang/Double;)Ljava/lang/String;", "Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;", "filterData", "isAmountFilterApplied", "(Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;)Z", "setAccessibilityDelegate", "setBackButtonAccessibilityDelegate", "initialiseHideMediaPlayer", "startAnimation", "animateSound", "", "httpCode", "title", "LGh/MY3jR;", "errorType", "manageComposeView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILGh/MY3jR;Z)V", "getStatusBarColor", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/NUIvmoc;", "getItemViewHolderListener", "()Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/NUIvmoc;", "navigateToPassbookDetails", "removePaymentHistoryItem", "(LMg/U080F;)V", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "sendEvent", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "isRetry", "onLoadMore", "hideErrorView", "onDestroy", "onShowMoreClicked", "position", "onRefresh", "refreshDelay", "refreshUTH", "(IZI)V", "handleOnFilterMetaDataClicked", "(LJg/Bv3FS;)V", "source", "handleOnSearchClicked", "(LJg/Bv3FS;Ljava/lang/String;)V", "deepLink", "handleDownloadClick", "handleDownloadButtonVisible", "onRetryClicked", "onMapperItemClicked", "getContainerActivity", "()Lnet/one97/paytm/passbook/hideunhidetxn/ui/HiddenTxnHistory;", "headerDate", "handleSpendMoneyRefresh", "mIsFilterDeeplinkTriggered", "Z", "getMIsFilterDeeplinkTriggered", "()Z", "setMIsFilterDeeplinkTriggered", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mRootViewCL", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "mTransactionsRV", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/appcompat/widget/AppCompatImageView;", "imgBack", "Landroidx/appcompat/widget/AppCompatImageView;", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "mShimmerLayout", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "Landroidx/compose/ui/platform/ComposeView;", "errorComposeView", "Landroidx/compose/ui/platform/ComposeView;", "Lni/MY3jR;", "uthAdapter", "Lni/MY3jR;", "mLoaderBottom", "Lcom/airbnb/lottie/LottieAnimationView;", "noDataAnimation", "itemToRemove", "LMg/U080F;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mFinalParam", "Ljava/util/HashMap;", "isOldTransScroll", "backToCtaDefaultPosition", "I", "dragPos", "isEventSent", "Lcom/airbnb/lottie/ZTkvew3;", "Lcom/airbnb/lottie/HicDZW;", "compositionTask", "Lcom/airbnb/lottie/ZTkvew3;", "Lnet/one97/paytm/passbook/utility/LksRT6;", "multiMediaPlayerManager", "Lnet/one97/paytm/passbook/utility/LksRT6;", "hideAudioUrl", "Ljava/lang/String;", "appendHideFileFinder", "retryCount", "Lnet/one97/paytm/passbook/uthlisting/data/repo/MY3jR;", "historyRepository", "Lnet/one97/paytm/passbook/uthlisting/data/repo/MY3jR;", "getHistoryRepository", "()Lnet/one97/paytm/passbook/uthlisting/data/repo/MY3jR;", "setHistoryRepository", "(Lnet/one97/paytm/passbook/uthlisting/data/repo/MY3jR;)V", "Lnet/one97/paytm/passbook/uthlisting/data/repo/Bv3FS;", "uthMetadataRepository", "Lnet/one97/paytm/passbook/uthlisting/data/repo/Bv3FS;", "getUthMetadataRepository", "()Lnet/one97/paytm/passbook/uthlisting/data/repo/Bv3FS;", "setUthMetadataRepository", "(Lnet/one97/paytm/passbook/uthlisting/data/repo/Bv3FS;)V", "LBh/MY3jR;", "rolloutManager", "LBh/MY3jR;", "getRolloutManager", "()LBh/MY3jR;", "setRolloutManager", "(LBh/MY3jR;)V", "mSearchTransactionHistoryViewModel$delegate", "Lkotlin/Lazy;", "getMSearchTransactionHistoryViewModel", "()Lnet/one97/paytm/passbook/search/viewmodel/SearchTransactionHistoryViewModel;", "mSearchTransactionHistoryViewModel", "Ldd/ECK8f;", "mErrorAlertDialog", "Ldd/ECK8f;", RkpDetection.RKP_TAG, "Companion", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@AndroidEntryPoint
public final class HiddenTxnHistory extends Hilt_HiddenTxnHistory implements p418ni.MY3jR.InterfaceC2132MY3jR {
    private static final String DateFilterInputFormat = "dd/MM/yyyy";
    private static final String DateFilterOutputFormat = "MMMM dd";
    private ZTkvew3 compositionTask;
    private ComposeView errorComposeView;
    public net.one97.paytm.passbook.uthlisting.data.repo.MY3jR historyRepository;
    private AppCompatImageView imgBack;
    private boolean isEventSent;
    private boolean isOldTransScroll;
    private Mg.U080F itemToRemove;
    private ECK8f mErrorAlertDialog;
    private boolean mIsFilterDeeplinkTriggered;
    private LottieAnimationView mLoaderBottom;
    private ConstraintLayout mRootViewCL;
    private ShimmerFrameLayout mShimmerLayout;
    private RecyclerView mTransactionsRV;
    private LottieAnimationView noDataAnimation;
    public Bh.MY3jR rolloutManager;
    private p418ni.MY3jR uthAdapter;
    public net.one97.paytm.passbook.uthlisting.data.repo.Bv3FS uthMetadataRepository;
    public static final int $stable = 8;
    private HashMap<String, String> mFinalParam = new HashMap<>();
    private int backToCtaDefaultPosition = 20;
    private int dragPos = -1;
    private final net.one97.paytm.passbook.utility.LksRT6 multiMediaPlayerManager = new net.one97.paytm.passbook.utility.LksRT6(null, 1, 0 == true ? 1 : 0);
    private String hideAudioUrl = "";
    private String appendHideFileFinder = "hide";
    private int retryCount = 1;

    /* JADX INFO: renamed from: mSearchTransactionHistoryViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mSearchTransactionHistoryViewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(SearchTransactionHistoryViewModel.class), new Bv3FS(this), new Lx1jI(this), new VVpVRy(null, this));
    private final String TAG = "HiddenTxnHistory";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $startAnimation;
        int label;
        final /* synthetic */ HiddenTxnHistory this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, HiddenTxnHistory hiddenTxnHistory, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$startAnimation = z10;
            this.this$0 = hiddenTxnHistory;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$startAnimation, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.passbook.utility.LksRT6 lksRT6 = this.this$0.multiMediaPlayerManager;
            net.one97.paytm.passbook.utility.XR9Xco xR9Xco = net.one97.paytm.passbook.utility.XR9Xco.FIRST_PLAYER;
            lksRT6.qLLw0g(xR9Xco);
            try {
                if (this.$startAnimation) {
                    if (!this.this$0.multiMediaPlayerManager.qLLw0g(xR9Xco)) {
                        this.this$0.multiMediaPlayerManager.uTIfLNK0(xR9Xco);
                    }
                } else if (this.this$0.multiMediaPlayerManager.qLLw0g(xR9Xco)) {
                    this.this$0.multiMediaPlayerManager.yxejkub(xR9Xco);
                }
            } catch (Exception e10) {
                e10.getMessage();
                Ac.HicDZW.zDWsfFRp(e10);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public GU39Hcg(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends View.AccessibilityDelegate {
        public HicDZW() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, HiddenTxnHistory.this.getString(net.one97.paytm.passbook.Gyx10a.passbook_go_back)));
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View host, int i10, Bundle bundle) {
            Intrinsics.checkNotNullParameter(host, "host");
            if (i10 == 64) {
                host.sendAccessibilityEvent(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
            }
            return super.performAccessibilityAction(host, i10, bundle);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends RecyclerView.AXWzg4r {
        public JQAVH() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            RecyclerView recyclerView2 = HiddenTxnHistory.this.mTransactionsRV;
            RecyclerView recyclerView3 = null;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
                recyclerView2 = null;
            }
            if (recyclerView2.canScrollVertically(1)) {
                return;
            }
            HiddenTxnHistory.onLoadMore$default(HiddenTxnHistory.this, false, 1, null);
            RecyclerView recyclerView4 = HiddenTxnHistory.this.mTransactionsRV;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
            } else {
                recyclerView3 = recyclerView4;
            }
            RecyclerView.VI3TfJlk layoutManager = recyclerView3.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition() > HiddenTxnHistory.this.backToCtaDefaultPosition) {
                HiddenTxnHistory.this.isOldTransScroll = true;
            } else {
                HiddenTxnHistory.this.isOldTransScroll = false;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc {
        public LNd998w() {
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void aXYSYCVY(String action, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(action, "action");
            HiddenTxnHistory.this.sendEvent(action, arrayList);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void dUI84(String tag, int i10, long j10) throws UnsupportedEncodingException {
            Intrinsics.checkNotNullParameter(tag, "tag");
            net.one97.paytm.passbook.utility.RNKsLmd rNKsLmd = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a;
            if (!rNKsLmd.rtsRj(HiddenTxnHistory.this) || tag.length() <= 0) {
                return;
            }
            rNKsLmd.pjLCAo(tag, j10, HiddenTxnHistory.this.TAG, HiddenTxnHistory.this);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void eLbhX59K(String str, String str2) {
            net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc.MY3jR.osx7Pl0E(this, str, str2);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void eszJ2B0a(int i10, PaymentHistoryTransactionItems paymentHistoryTransactionItems, ArrayList arrayList) {
            Long txnDate;
            if (i10 != HiddenTxnHistory.this.dragPos) {
                HiddenTxnHistory.this.dragPos = i10;
                String strValueOf = String.valueOf((paymentHistoryTransactionItems == null || (txnDate = paymentHistoryTransactionItems.getTxnDate()) == null) ? 0L : net.one97.paytm.passbook.utility.JQAVH.rtsRj.adXMZ(txnDate.longValue()));
                String str = (String) HiddenTxnHistory.this.getMSearchTransactionHistoryViewModel().getTagToTxdIDMap().getOrDefault(paymentHistoryTransactionItems != null ? paymentHistoryTransactionItems.getSourceTxnId() : null, null);
                Double amount = paymentHistoryTransactionItems != null ? paymentHistoryTransactionItems.getAmount() : null;
                HiddenTxnHistory hiddenTxnHistory = HiddenTxnHistory.this;
                hiddenTxnHistory.sendEvent("unhide_initiated", CollectionsKt.arrayListOf(String.valueOf(hiddenTxnHistory.isOldTransScroll), null, strValueOf, str, String.valueOf(amount)));
            }
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public FragmentActivity getContainerActivity() {
            return HiddenTxnHistory.this;
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void ivfTYNl(PaymentHistoryTransactionItems item, int i10) {
            long jAdXMZ;
            Intrinsics.checkNotNullParameter(item, "item");
            HiddenTxnHistory hiddenTxnHistory = HiddenTxnHistory.this;
            hiddenTxnHistory.navigateToPassbookDetails(item, (UthSearchFilterMetaDataModel) hiddenTxnHistory.getMSearchTransactionHistoryViewModel().rjEcYLh().getValue());
            Long txnDate = item.getTxnDate();
            if (txnDate != null) {
                jAdXMZ = net.one97.paytm.passbook.utility.JQAVH.rtsRj.adXMZ(txnDate.longValue());
            } else {
                jAdXMZ = 0;
            }
            String strValueOf = String.valueOf(jAdXMZ);
            Double amount = item.getAmount();
            String str = (String) HiddenTxnHistory.this.getMSearchTransactionHistoryViewModel().getTagToTxdIDMap().getOrDefault(item.getSourceTxnId(), null);
            HiddenTxnHistory hiddenTxnHistory2 = HiddenTxnHistory.this;
            hiddenTxnHistory2.sendEvent("hidden_payments_history_results_detailpage_clicked", CollectionsKt.arrayListOf(String.valueOf(hiddenTxnHistory2.isOldTransScroll), null, strValueOf, str, String.valueOf(amount)));
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void oZ7qYn(Mg.U080F item, int i10, Function0 dragToHide) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(dragToHide, "dragToHide");
            HiddenTxnHistory.this.sendEvent("unhide_clicked", CollectionsKt.arrayListOf("direct"));
            if (net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(HiddenTxnHistory.this)) {
                HiddenTxnHistory.this.openUnHideTxnBottomSheet(item, dragToHide);
            } else {
                HiddenTxnHistory.this.showNoConnectionAlert();
            }
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void osx7Pl0E(Mg.U080F u080f) {
            HiddenTxnHistory.removePaymentHistoryItem$default(HiddenTxnHistory.this, null, 1, null);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public List rjljd6i() {
            return CollectionsKt.listOf("UNHIDE");
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public String zDWsfFRp() {
            return net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc.MY3jR.eLbhX59K(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function2 {
        public final /* synthetic */ p744yh.MY3jR njNibPNp;
        public final /* synthetic */ HiddenTxnHistory vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ p744yh.MY3jR njNibPNp;
            public final /* synthetic */ HiddenTxnHistory vo5p9AUA;

            public MY3jR(p744yh.MY3jR mY3jR, HiddenTxnHistory hiddenTxnHistory) {
                this.njNibPNp = mY3jR;
                this.vo5p9AUA = hiddenTxnHistory;
            }

            public static final Unit eLbhX59K(HiddenTxnHistory hiddenTxnHistory) {
                hiddenTxnHistory.onLoadMore(true);
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(188109674, i10, -1, "net.one97.paytm.passbook.hideunhidetxn.ui.HiddenTxnHistory.manageComposeView.<anonymous>.<anonymous> (HiddenTxnHistory.kt:1130)");
                }
                p744yh.MY3jR mY3jR = this.njNibPNp;
                sFMiYa.rJCQt16(1357903843);
                boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA);
                final HiddenTxnHistory hiddenTxnHistory = this.vo5p9AUA;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.AXWzg4r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HiddenTxnHistory.N1vNRFSd.MY3jR.eLbhX59K(hiddenTxnHistory);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                net.one97.paytm.passbook.receivemoney.ui.AXWzg4r.osx7Pl0E(mY3jR, null, (Function0) objSgXstV, sFMiYa, 0, 2);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public N1vNRFSd(p744yh.MY3jR mY3jR, HiddenTxnHistory hiddenTxnHistory) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = hiddenTxnHistory;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1871727514, i10, -1, "net.one97.paytm.passbook.hideunhidetxn.ui.HiddenTxnHistory.manageComposeView.<anonymous> (HiddenTxnHistory.kt:1129)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(188109674, true, new MY3jR(this.njNibPNp, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HiddenTxnHistory.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = HiddenTxnHistory.this.getMSearchTransactionHistoryViewModel();
                RecyclerView recyclerView = HiddenTxnHistory.this.mTransactionsRV;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
                    recyclerView = null;
                }
                Context context = recyclerView.getContext();
                boolean zWtGiK9b = context != null ? net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(context) : false;
                HashMap map = HiddenTxnHistory.this.mFinalParam;
                this.label = 1;
                if (mSearchTransactionHistoryViewModel.dQccS3(zWtGiK9b, map, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $dragToHide;
        final /* synthetic */ Mg.U080F $item;
        final /* synthetic */ RkdvoZ.MY3jR $this_buildHideTxnBottomSheet;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Mg.U080F u080f, Function0<Unit> function0, RkdvoZ.MY3jR mY3jR, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$item = u080f;
            this.$dragToHide = function0;
            this.$this_buildHideTxnBottomSheet = mY3jR;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(RkdvoZ.MY3jR mY3jR) {
            mY3jR.zDWsfFRp();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HiddenTxnHistory.this.new W7Cnq5(this.$item, this.$dragToHide, this.$this_buildHideTxnBottomSheet, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (VX4rr.aXYSYCVY(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HiddenTxnHistory hiddenTxnHistory = HiddenTxnHistory.this;
            Mg.U080F u080f = this.$item;
            Function0<Unit> function0 = this.$dragToHide;
            final RkdvoZ.MY3jR mY3jR = this.$this_buildHideTxnBottomSheet;
            hiddenTxnHistory.unHideTxn(u080f, function0, new Function0() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.JmXmcSi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HiddenTxnHistory.W7Cnq5.invokeSuspend$lambda$0(mY3jR);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ HiddenTxnHistory this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.hideunhidetxn.ui.HiddenTxnHistory$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1746MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ HiddenTxnHistory njNibPNp;

                public C1746MY3jR(HiddenTxnHistory hiddenTxnHistory) {
                    this.njNibPNp = hiddenTxnHistory;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(p658vi.AAnYcst aAnYcst, Continuation continuation) {
                    if (aAnYcst instanceof p658vi.AAnYcst.C2298AAnYcst) {
                        String strEszJ2B0a = ((p658vi.AAnYcst.C2298AAnYcst) aAnYcst).eszJ2B0a();
                        if (this.njNibPNp.hideAudioUrl.length() > 0 && strEszJ2B0a.length() > 0 && StringsKt.contains$default((CharSequence) this.njNibPNp.hideAudioUrl, (CharSequence) O0DWnU.eszJ2B0a.zDWsfFRp(strEszJ2B0a), false, 2, (Object) null)) {
                            this.njNibPNp.initialiseHideMediaPlayer();
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(HiddenTxnHistory hiddenTxnHistory, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = hiddenTxnHistory;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CWlPQz9u cWlPQz9uKYt7w = this.this$0.getMSearchTransactionHistoryViewModel().kYt7w();
                    C1746MY3jR c1746MY3jR = new C1746MY3jR(this.this$0);
                    this.label = 1;
                    if (cWlPQz9uKYt7w.collect(c1746MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HiddenTxnHistory.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HiddenTxnHistory hiddenTxnHistory = HiddenTxnHistory.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED;
                MY3jR mY3jR = new MY3jR(hiddenTxnHistory, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(hiddenTxnHistory, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void addShowMoreView(boolean makeShowMoreVisible) {
        Object next;
        SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = getMSearchTransactionHistoryViewModel();
        Iterator it2 = mSearchTransactionHistoryViewModel.getTempUthList().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((Mg.U080F) next).zDWsfFRp() != 21);
        Mg.U080F u080f = (Mg.U080F) next;
        if (u080f != null) {
            mSearchTransactionHistoryViewModel.getTempUthList().remove(u080f);
            mSearchTransactionHistoryViewModel.sjlceay();
        }
        if (!makeShowMoreVisible || mSearchTransactionHistoryViewModel.getTempUthList().size() <= 1 || getMSearchTransactionHistoryViewModel().cSLNcU()) {
            return;
        }
        mSearchTransactionHistoryViewModel.getTempUthList().add(new Mg.U080F(21, new Mg.Bv3FS(true)));
        mSearchTransactionHistoryViewModel.sjlceay();
    }

    private final void animateSound(boolean startAnimation) {
        if (p477pi.HicDZW.eszJ2B0a.rjljd6i()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new AAnYcst(startAnimation, this, null), 3, null);
        }
    }

    private final Intent createIntentForTransactionDetails(Mg.JmXmcSi item, UthSearchFilterMetaDataModel uthSearchFilterMetaDataResponse) {
        Intent intent = new Intent(this, (Class<?>) TransactionDetailsV2Activity.class);
        intent.addFlags(67108864);
        String json = new Gson().toJson(uthSearchFilterMetaDataResponse);
        PaymentHistoryTransactionItems paymentHistoryTransactionItems = item instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) item : null;
        if (paymentHistoryTransactionItems != null) {
            TransactionDetailsV2Activity.INSTANCE.eszJ2B0a(paymentHistoryTransactionItems, intent, json, "search_results");
        }
        intent.putExtra(CJRConstants.PASS_IS_CACHE_CHECK_DETAIL_KEY, net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.sMxPLer(this));
        return intent;
    }

    private final void deleteUthSearchListingPreferences() {
        p477pi.HicDZW.eszJ2B0a.eLbhX59K();
    }

    private final void enableLoader(LottieAnimationView loader, boolean enable) {
        if (enable) {
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(loader, false, 1, null);
            net.one97.paytm.passbook.utility.RFQ3AA8.eszJ2B0a.aXYSYCVY(loader);
        } else {
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(loader);
            net.one97.paytm.passbook.utility.RFQ3AA8.eszJ2B0a.eLbhX59K(loader);
        }
    }

    private final void fetchDataAndSetUi(final SearchTransactionHistoryViewModel searchTransactionHistoryViewModel, Intent intent) {
        if (intent != null) {
            final String stringExtra = intent.getStringExtra("deeplinkQuery");
            net.one97.paytm.passbook.utility.NUIvmoc.gA0EO(stringExtra, new Function1() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.VVpVRy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HiddenTxnHistory.fetchDataAndSetUi$lambda$16$lambda$15(searchTransactionHistoryViewModel, stringExtra, this, (String) obj);
                }
            }, null, 2, null);
            searchTransactionHistoryViewModel.bxY7oY(intent.getBooleanExtra(UpiPassbookActivity.EXTRA_IS_CC_UPI_PASSBOOK, false));
            String stringExtra2 = intent.getStringExtra(CJRConstants.PASS_UTH_SOURCE_SCREEN);
            if (stringExtra2 == null) {
                stringExtra2 = CJRConstants.PASS_UTH_SOURCE_SCREEN_PASSBOOK_LANDING;
            }
            searchTransactionHistoryViewModel.vvJ24K(stringExtra2);
        }
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(this);
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "";
        }
        searchTransactionHistoryViewModel.ziEMq(strZDWsfFRp);
        String strUTIfLNK0 = net.one97.paytm.passbook.utility.NUIvmoc.uTIfLNK0(this);
        searchTransactionHistoryViewModel.sgsBv(strUTIfLNK0 != null ? strUTIfLNK0 : "");
        if (searchTransactionHistoryViewModel.getSsoToken().length() == 0) {
            net.one97.paytm.passbook.utility.JQAVH.rtsRj.pVONR3(this, null, null, true, false);
        } else if (this.mIsFilterDeeplinkTriggered) {
            this.mFinalParam.put("showHiddenTxn", "true");
            fetchTransactionHistory();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchDataAndSetUi$lambda$16$lambda$15(SearchTransactionHistoryViewModel searchTransactionHistoryViewModel, String str, HiddenTxnHistory hiddenTxnHistory, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        searchTransactionHistoryViewModel.p9kPGd(net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.sgCXktTD(str));
        hiddenTxnHistory.mIsFilterDeeplinkTriggered = true;
        return Unit.INSTANCE;
    }

    private final void fetchPaymentHistoryFromNetwork(boolean autoSuggestShowFlag) {
        SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = getMSearchTransactionHistoryViewModel();
        HashMap<String, String> map = this.mFinalParam;
        RecyclerView recyclerView = this.mTransactionsRV;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
            recyclerView = null;
        }
        Context context = recyclerView.getContext();
        String strQ1ORKN = context != null ? net.one97.paytm.passbook.utility.NUIvmoc.q1ORKN(context) : null;
        RecyclerView recyclerView3 = this.mTransactionsRV;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
            recyclerView3 = null;
        }
        Context context2 = recyclerView3.getContext();
        String strUTIfLNK0 = context2 != null ? net.one97.paytm.passbook.utility.NUIvmoc.uTIfLNK0(context2) : null;
        RecyclerView recyclerView4 = this.mTransactionsRV;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
        } else {
            recyclerView2 = recyclerView4;
        }
        Context context3 = recyclerView2.getContext();
        SearchTransactionHistoryViewModel.cS1hSU(mSearchTransactionHistoryViewModel, map, autoSuggestShowFlag, strQ1ORKN, strUTIfLNK0, context3 != null ? net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(context3) : false, false, 32, null);
    }

    public static /* synthetic */ void fetchPaymentHistoryFromNetwork$default(HiddenTxnHistory hiddenTxnHistory, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        hiddenTxnHistory.fetchPaymentHistoryFromNetwork(z10);
    }

    private final void fetchTransactionHistory() {
        showLoaderOnTheBasisOfPage(true);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
    }

    private final String getFormattedAmount(Double min, Double max) {
        int i10 = net.one97.paytm.passbook.Gyx10a.passbook_pass_rupee;
        String string = getString(i10, min != null ? net.one97.paytm.passbook.utility.NUIvmoc.ivfTYNl(min.doubleValue()) : null);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(i10, max != null ? net.one97.paytm.passbook.utility.NUIvmoc.ivfTYNl(max.doubleValue()) : null);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(net.one97.paytm.passbook.Gyx10a.passbook_amount_filter, string, string2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleError(p597th.AAnYcst response, String searchResultsSource) {
        NetworkResponse networkResponse;
        byte[] bArr;
        JSONObject jSONObjectAx4dV;
        p597th.MY3jR mY3jRAXYSYCVY;
        sendEvent("hidden_payments_history_loaded", CollectionsKt.arrayListOf("zero", getMSearchTransactionHistoryViewModel().getDeeplinkQueryParams().get("source")));
        PaymentHistoryResponse paymentHistoryResponse = response != null ? (PaymentHistoryResponse) response.eszJ2B0a() : null;
        NetworkCustomError networkCustomErrorAXYSYCVY = (response == null || (mY3jRAXYSYCVY = response.aXYSYCVY()) == null) ? null : mY3jRAXYSYCVY.aXYSYCVY();
        if (((networkCustomErrorAXYSYCVY == null || networkCustomErrorAXYSYCVY.getStatusCode() != -1) && networkCustomErrorAXYSYCVY != null && networkCustomErrorAXYSYCVY.getStatusCode() == 410) || ((networkCustomErrorAXYSYCVY != null && networkCustomErrorAXYSYCVY.getStatusCode() == 401) || (networkCustomErrorAXYSYCVY != null && networkCustomErrorAXYSYCVY.getStatusCode() == 403))) {
            showSessionTimeoutAlertScreen(networkCustomErrorAXYSYCVY);
        } else {
            handleFailureState((networkCustomErrorAXYSYCVY == null || (networkResponse = networkCustomErrorAXYSYCVY.networkResponse) == null || (bArr = networkResponse.data) == null || (jSONObjectAx4dV = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.ax4dV(bArr)) == null) ? null : jSONObjectAx4dV.optString("message"), searchResultsSource, paymentHistoryResponse != null ? paymentHistoryResponse.getResponseCode() : null, paymentHistoryResponse != null ? Intrinsics.areEqual(paymentHistoryResponse.isRetryAble(), Boolean.TRUE) : false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleErrorStates(Gh.RFQ3AA8.MY3jR searchTransactionHistoryStates) {
        Gh.MY3jR mY3jREszJ2B0a = searchTransactionHistoryStates.eszJ2B0a();
        Gh.MY3jR.RFQ3AA8 rfq3aa8 = Gh.MY3jR.RFQ3AA8.eszJ2B0a;
        if (Intrinsics.areEqual(mY3jREszJ2B0a, rfq3aa8)) {
            manageComposeView(null, null, null, net.one97.paytm.passbook.Gyx10a.passbook_no_connection, rfq3aa8, true);
        } else if (Intrinsics.areEqual(mY3jREszJ2B0a, Gh.MY3jR.N1vNRFSd.eszJ2B0a)) {
            showSessionTimeoutAlertScreen$default(this, null, 1, null);
        } else if (Intrinsics.areEqual(mY3jREszJ2B0a, Gh.MY3jR.AAnYcst.eszJ2B0a)) {
            manageComposeView(null, null, null, net.one97.paytm.passbook.Gyx10a.pb_error_title, Gh.MY3jR.C0062MY3jR.eszJ2B0a, true);
        } else if (Intrinsics.areEqual(mY3jREszJ2B0a, Gh.MY3jR.LNd998w.eszJ2B0a)) {
            handleNoTransactionState();
        }
        sendEvent("hidden_payments_history_loaded", CollectionsKt.arrayListOf("zero", getMSearchTransactionHistoryViewModel().getDeeplinkQueryParams().get("source")));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleFailureState(String message, String searchResultsSource, String responseCode, boolean isRetryAble) {
        int asInt;
        JsonElement jsonElement;
        try {
            JsonObject jsonObjectC1pvtY = p477pi.HicDZW.eszJ2B0a.c1pvtY();
            asInt = (jsonObjectC1pvtY == null || (jsonElement = jsonObjectC1pvtY.get(CJRConstants.PAGE_NO)) == null) ? 1 : jsonElement.getAsInt();
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        if (asInt <= 1) {
            if (TextUtils.isEmpty(message)) {
                message = getString(net.one97.paytm.passbook.Gyx10a.passbook_payment_history_list_default_failure_msg);
            }
            showErrorPage(message, searchResultsSource, isRetryAble);
        } else {
            manageComposeView(message, responseCode, null, net.one97.paytm.passbook.Gyx10a.pb_error_title, Gh.MY3jR.C0062MY3jR.eszJ2B0a, isRetryAble);
        }
        sendEvent("hidden_payments_history_loaded", CollectionsKt.arrayListOf("zero", getMSearchTransactionHistoryViewModel().getDeeplinkQueryParams().get("source")));
    }

    private final void handleHideUnHideResponse(Gh.AAnYcst hideUnHideResponseState) {
        String string;
        NetworkCustomError networkCustomErrorAXYSYCVY;
        NetworkCustomError networkCustomErrorAXYSYCVY2;
        if (hideUnHideResponseState instanceof Gh.AAnYcst.C0061AAnYcst) {
            ((Gh.AAnYcst.C0061AAnYcst) hideUnHideResponseState).eszJ2B0a().invoke();
            Mg.U080F u080f = this.itemToRemove;
            if (u080f != null) {
                Mg.JmXmcSi jmXmcSiELbhX59K = u080f.eLbhX59K();
                Intrinsics.checkNotNull(jmXmcSiELbhX59K, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
                PaymentHistoryTransactionItems paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) jmXmcSiELbhX59K;
                Long txnDate = paymentHistoryTransactionItems.getTxnDate();
                String strValueOf = String.valueOf(txnDate != null ? net.one97.paytm.passbook.utility.JQAVH.rtsRj.adXMZ(txnDate.longValue()) : 0L);
                String str = (String) getMSearchTransactionHistoryViewModel().getTagToTxdIDMap().getOrDefault(paymentHistoryTransactionItems.getSourceTxnId(), null);
                p418ni.MY3jR mY3jR = this.uthAdapter;
                if (mY3jR == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uthAdapter");
                    mY3jR = null;
                }
                mY3jR.jdF33N(u080f);
                sendEvent("unhide_result", CollectionsKt.arrayListOf("success", null, strValueOf, str, String.valueOf(paymentHistoryTransactionItems.getAmount())));
            }
            QChIE25g.njNibPNp.zDWsfFRp();
            animateSound(true);
            return;
        }
        if (hideUnHideResponseState instanceof Gh.AAnYcst.MY3jR) {
            Gh.AAnYcst.MY3jR mY3jR2 = (Gh.AAnYcst.MY3jR) hideUnHideResponseState;
            mY3jR2.eszJ2B0a().invoke();
            Gh.MY3jR mY3jRAXYSYCVY = mY3jR2.aXYSYCVY();
            Object objELbhX59K = mY3jR2.eLbhX59K();
            if (!Intrinsics.areEqual(mY3jRAXYSYCVY, Gh.MY3jR.C0062MY3jR.eszJ2B0a)) {
                if (Intrinsics.areEqual(mY3jRAXYSYCVY, Gh.MY3jR.AAnYcst.eszJ2B0a)) {
                    Intrinsics.checkNotNull(objELbhX59K, "null cannot be cast to non-null type net.one97.paytm.passbook.hideunhidetxn.data.model.HideUnHideResponse");
                    String message = ((HideUnHideResponse) objELbhX59K).getMessage();
                    if (message == null) {
                        message = getString(net.one97.paytm.passbook.Gyx10a.api_no_resp_generic_msg);
                        Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                    }
                    openErrorBottomSheet(message);
                    return;
                }
                return;
            }
            if (objELbhX59K == null) {
                String string2 = getString(net.one97.paytm.passbook.Gyx10a.api_no_resp_generic_msg);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                openErrorBottomSheet(string2);
                return;
            }
            p597th.AAnYcst aAnYcst = (p597th.AAnYcst) objELbhX59K;
            p597th.MY3jR mY3jRAXYSYCVY2 = aAnYcst.aXYSYCVY();
            if (mY3jRAXYSYCVY2 != null && (networkCustomErrorAXYSYCVY2 = mY3jRAXYSYCVY2.aXYSYCVY()) != null && networkCustomErrorAXYSYCVY2.getStatusCode() == -1) {
                String string3 = getString(net.one97.paytm.passbook.Gyx10a.api_no_resp_generic_msg);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                openErrorBottomSheet(string3);
                return;
            }
            p597th.MY3jR mY3jRAXYSYCVY3 = aAnYcst.aXYSYCVY();
            if (mY3jRAXYSYCVY3 == null || (networkCustomErrorAXYSYCVY = mY3jRAXYSYCVY3.aXYSYCVY()) == null || (string = networkCustomErrorAXYSYCVY.getMessage()) == null) {
                string = getString(net.one97.paytm.passbook.Gyx10a.api_no_resp_generic_msg);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            openErrorBottomSheet(string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleNoTransactionState() {
        sendEvent("hidden_payments_history_loaded", CollectionsKt.arrayListOf("zero", getMSearchTransactionHistoryViewModel().getDeeplinkQueryParams().get("source")));
        LottieAnimationView lottieAnimationView = this.noDataAnimation;
        LottieAnimationView lottieAnimationView2 = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noDataAnimation");
            lottieAnimationView = null;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(lottieAnimationView, false, 1, null);
        setNoDataAnimations();
        RecyclerView recyclerView = this.mTransactionsRV;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
            recyclerView = null;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(recyclerView);
        hideErrorView();
        LottieAnimationView lottieAnimationView3 = this.noDataAnimation;
        if (lottieAnimationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noDataAnimation");
        } else {
            lottieAnimationView2 = lottieAnimationView3;
        }
        String.valueOf(lottieAnimationView2.getVisibility());
    }

    private final void handlePaymentHistoryResponse(Gh.RFQ3AA8 searchTransactionHistoryStates) {
        if (searchTransactionHistoryStates instanceof Gh.RFQ3AA8.LNd998w) {
            handlePaymentHistoryResponseState((Gh.RFQ3AA8.LNd998w) searchTransactionHistoryStates);
            return;
        }
        if (searchTransactionHistoryStates instanceof Gh.RFQ3AA8.MY3jR) {
            showLoaderOnTheBasisOfPage(false);
            handleErrorStates((Gh.RFQ3AA8.MY3jR) searchTransactionHistoryStates);
            return;
        }
        if (searchTransactionHistoryStates instanceof Gh.RFQ3AA8.C0063RFQ3AA8) {
            handlePaymentHistoryResponseCacheState((Gh.RFQ3AA8.C0063RFQ3AA8) searchTransactionHistoryStates);
            return;
        }
        if (searchTransactionHistoryStates instanceof Gh.RFQ3AA8.N1vNRFSd) {
            handleShowMoreUIState((Gh.RFQ3AA8.N1vNRFSd) searchTransactionHistoryStates);
        } else if (searchTransactionHistoryStates instanceof Gh.RFQ3AA8.XbU7b) {
            handleNoTransactionState();
        } else if (searchTransactionHistoryStates instanceof Gh.RFQ3AA8.AAnYcst) {
            fetchPaymentHistoryFromNetwork$default(this, false, 1, null);
        }
    }

    private final void handlePaymentHistoryResponseCacheState(Gh.RFQ3AA8.C0063RFQ3AA8 searchTransactionHistoryStates) {
        showLoaderOnTheBasisOfPage(false);
        addShowMoreView(false);
        updateTxnsInAdapter(searchTransactionHistoryStates.eszJ2B0a());
    }

    private final void handlePaymentHistoryResponseState(Gh.RFQ3AA8.LNd998w searchTransactionHistoryStates) {
        if (searchTransactionHistoryStates.eszJ2B0a() == null) {
            showLoaderOnTheBasisOfPage(false);
        } else if (searchTransactionHistoryStates.eszJ2B0a().eLbhX59K() == p597th.XbU7b.SUCCESS) {
            handleSuccessState(searchTransactionHistoryStates, "api");
        } else {
            showLoaderOnTheBasisOfPage(false);
            handleError(searchTransactionHistoryStates.eszJ2B0a(), "api");
        }
    }

    private final void handleShowMoreUIState(Gh.RFQ3AA8.N1vNRFSd searchTransactionHistoryStates) {
        showLoaderOnTheBasisOfPage(false);
        if (GTMLoader.eszJ2B0a.qIyFhFZs()) {
            getMSearchTransactionHistoryViewModel().sisiEl(searchTransactionHistoryStates.eszJ2B0a());
            addShowMoreView(searchTransactionHistoryStates.eszJ2B0a());
        }
    }

    private final void handleSuccessState(Gh.RFQ3AA8.LNd998w searchTransactionHistoryStates, String searchResultsSource) {
        PaymentHistoryResponse paymentHistoryResponse;
        JsonElement paginationParams;
        ArrayList<PaymentHistoryTransactionItems> txns;
        p597th.AAnYcst aAnYcstEszJ2B0a = searchTransactionHistoryStates.eszJ2B0a();
        if (aAnYcstEszJ2B0a != null && (paymentHistoryResponse = (PaymentHistoryResponse) aAnYcstEszJ2B0a.eszJ2B0a()) != null) {
            hideErrorView();
            if (TextUtils.isEmpty(paymentHistoryResponse.getStatus()) || !StringsKt.equals(paymentHistoryResponse.getStatus(), "failure", true) || TextUtils.isEmpty(paymentHistoryResponse.getResponseCode()) || StringsKt.equals(paymentHistoryResponse.getResponseCode(), "4010", true)) {
                p418ni.MY3jR mY3jR = this.uthAdapter;
                if (mY3jR == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uthAdapter");
                    mY3jR = null;
                }
                if (mY3jR.q1ORKN() != 0 || ((paymentHistoryResponse.getTxns() != null && ((txns = paymentHistoryResponse.getTxns()) == null || txns.size() != 0)) || (paginationParams = paymentHistoryResponse.getPaginationParams()) == null || !paginationParams.isJsonNull())) {
                    handleTransactionState(paymentHistoryResponse, searchResultsSource);
                } else {
                    showLoaderOnTheBasisOfPage(false);
                    p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
                    JsonElement paginationParams2 = paymentHistoryResponse.getPaginationParams();
                    JsonObject jsonObject = paginationParams2 instanceof JsonObject ? (JsonObject) paginationParams2 : null;
                    JsonElement extendedInfo = paymentHistoryResponse.getExtendedInfo();
                    hicDZW.sVizei(jsonObject, extendedInfo instanceof JsonObject ? (JsonObject) extendedInfo : null);
                    handleNoTransactionState();
                }
            } else {
                showLoaderOnTheBasisOfPage(false);
                handleFailureState(paymentHistoryResponse.getMessage(), searchResultsSource, paymentHistoryResponse.getResponseCode(), Intrinsics.areEqual(paymentHistoryResponse.isRetryAble(), Boolean.TRUE));
            }
        }
        p597th.AAnYcst aAnYcstEszJ2B0a2 = searchTransactionHistoryStates.eszJ2B0a();
        if ((aAnYcstEszJ2B0a2 != null ? (PaymentHistoryResponse) aAnYcstEszJ2B0a2.eszJ2B0a() : null) == null) {
            showLoaderOnTheBasisOfPage(false);
            handleError(null, searchResultsSource);
        }
    }

    private final void handleTransactionState(PaymentHistoryResponse response, String searchResultsSource) {
        p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
        JsonElement paginationParams = response.getPaginationParams();
        JsonObject jsonObject = paginationParams instanceof JsonObject ? (JsonObject) paginationParams : null;
        JsonElement extendedInfo = response.getExtendedInfo();
        hicDZW.sVizei(jsonObject, extendedInfo instanceof JsonObject ? (JsonObject) extendedInfo : null);
        updateTxnsInAdapter(response.getTxns());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initialiseHideMediaPlayer() {
        String strF4bPf = GTMLoader.eszJ2B0a.f4bPf();
        this.hideAudioUrl = strF4bPf;
        if (strF4bPf.length() != 0 && p497q7.Lx1jI.yFlnvGrD(this.hideAudioUrl)) {
            net.one97.paytm.passbook.utility.LksRT6 lksRT6 = this.multiMediaPlayerManager;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            lksRT6.oZ7qYn(applicationContext, net.one97.paytm.passbook.utility.XR9Xco.FIRST_PLAYER, this.hideAudioUrl, this.appendHideFileFinder, new Function0() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.NUIvmoc
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, new Function1() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.O5Z56VT6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HiddenTxnHistory.initialiseHideMediaPlayer$lambda$35(this.njNibPNp, (net.one97.paytm.passbook.utility.Jg4Z0Io9) obj);
                }
            }, (64 & 64) != 0 ? new AudioAttributes.Builder().setContentType(2).setUsage(1) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseHideMediaPlayer$lambda$35(HiddenTxnHistory hiddenTxnHistory, net.one97.paytm.passbook.utility.Jg4Z0Io9 errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        if (hiddenTxnHistory.retryCount > 0) {
            hiddenTxnHistory.getMSearchTransactionHistoryViewModel().rOicYIrx(hiddenTxnHistory.hideAudioUrl, hiddenTxnHistory.appendHideFileFinder);
        }
        hiddenTxnHistory.retryCount = -1;
        return Unit.INSTANCE;
    }

    private final void initialiseViews() {
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(net.one97.paytm.passbook.U080F.rootViewCLView);
        this.mRootViewCL = constraintLayout;
        AppCompatImageView appCompatImageView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootViewCL");
            constraintLayout = null;
        }
        constraintLayout.setBackgroundColor(UvR31Td.dUI84(this, net.one97.paytm.passbook.Bv3FS.surface4));
        this.mTransactionsRV = (RecyclerView) findViewById(net.one97.paytm.passbook.U080F.transactionsRV);
        this.imgBack = (AppCompatImageView) findViewById(net.one97.paytm.passbook.U080F.img_back);
        this.mShimmerLayout = (ShimmerFrameLayout) findViewById(net.one97.paytm.passbook.U080F.paymentHistoryShimmerLayout);
        this.errorComposeView = (ComposeView) findViewById(net.one97.paytm.passbook.U080F.errorComposeView);
        this.mLoaderBottom = (LottieAnimationView) findViewById(net.one97.paytm.passbook.U080F.loaderBottom);
        this.noDataAnimation = (LottieAnimationView) findViewById(net.one97.paytm.passbook.U080F.noDataAnimation);
        setupRecyclerViewAdapter();
        observeAdapterEvents();
        AppCompatImageView appCompatImageView2 = this.imgBack;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imgBack");
        } else {
            appCompatImageView = appCompatImageView2;
        }
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.passbook.utility.NUIvmoc.sgXstV(this.njNibPNp);
            }
        });
        initialiseHideMediaPlayer();
    }

    private final boolean isAmountFilterApplied(UthFilter filterData) {
        if (!Intrinsics.areEqual(filterData.getRequestParam(), "amountRange")) {
            return false;
        }
        List<UthFilterValue> values = filterData.getValues();
        if (values == null) {
            return true;
        }
        Iterator<T> it2 = values.iterator();
        while (it2.hasNext()) {
            if (((UthFilterValue) it2.next()).getAmountValue() == null) {
                return false;
            }
        }
        return true;
    }

    private final void manageComposeView(String message, String responseCode, Integer httpCode, int title, Gh.MY3jR errorType, boolean isRetryAble) {
        addShowMoreView(false);
        p744yh.MY3jR mY3jR = new p744yh.MY3jR(message, isRetryAble, errorType, Integer.valueOf(errorType instanceof Gh.MY3jR.RFQ3AA8 ? net.one97.paytm.passbook.SFMiYa.no_network : net.one97.paytm.passbook.SFMiYa.placeholder_receive_money), Integer.valueOf(title), false, 0, 0, 192, null);
        p418ni.MY3jR mY3jR2 = this.uthAdapter;
        Object obj = null;
        ComposeView composeView = null;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uthAdapter");
            mY3jR2 = null;
        }
        if (mY3jR2.q1ORKN() == 0) {
            ComposeView composeView2 = this.errorComposeView;
            if (composeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
                composeView2 = null;
            }
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(composeView2, false, 1, null);
            ComposeView composeView3 = this.errorComposeView;
            if (composeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
            } else {
                composeView = composeView3;
            }
            composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1871727514, true, new N1vNRFSd(mY3jR, this)));
            return;
        }
        SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = getMSearchTransactionHistoryViewModel();
        for (Object obj2 : mSearchTransactionHistoryViewModel.getTempUthList()) {
            if (((Mg.U080F) obj2).zDWsfFRp() == 5) {
                obj = obj2;
                break;
            }
        }
        Mg.U080F u080f = (Mg.U080F) obj;
        if (u080f != null) {
            mSearchTransactionHistoryViewModel.getTempUthList().remove(u080f);
        }
        mSearchTransactionHistoryViewModel.getTempUthList().add(new Mg.U080F(5, mY3jR));
        mSearchTransactionHistoryViewModel.sjlceay();
    }

    private final void navigateToTransactionDetails(Mg.JmXmcSi item, UthSearchFilterMetaDataModel uthSearchFilterMetaDataResponse) {
        startActivity(createIntentForTransactionDetails(item, uthSearchFilterMetaDataResponse));
    }

    private final void observeAdapterEvents() {
        getMSearchTransactionHistoryViewModel().wbdsoq().observe(this, new GU39Hcg(new Function1() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HiddenTxnHistory.observeAdapterEvents$lambda$3(this.njNibPNp, (CopyOnWriteArrayList) obj);
            }
        }));
        getMSearchTransactionHistoryViewModel().ywA25jds().observe(this, new GU39Hcg(new Function1() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HiddenTxnHistory.observeAdapterEvents$lambda$4(this.njNibPNp, (Gh.AAnYcst) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAdapterEvents$lambda$3(HiddenTxnHistory hiddenTxnHistory, CopyOnWriteArrayList copyOnWriteArrayList) {
        Intrinsics.checkNotNull(copyOnWriteArrayList);
        hiddenTxnHistory.updateAdapterData(copyOnWriteArrayList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAdapterEvents$lambda$4(HiddenTxnHistory hiddenTxnHistory, Gh.AAnYcst aAnYcst) {
        Intrinsics.checkNotNull(aAnYcst);
        hiddenTxnHistory.handleHideUnHideResponse(aAnYcst);
        return Unit.INSTANCE;
    }

    private final void observeSearchStates() {
        getMSearchTransactionHistoryViewModel().rFPiQv6().observe(this, new GU39Hcg(new Function1() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HiddenTxnHistory.observeSearchStates$lambda$22(this.njNibPNp, (Gh.RFQ3AA8) obj);
            }
        }));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new XbU7b(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeSearchStates$lambda$22(HiddenTxnHistory hiddenTxnHistory, Gh.RFQ3AA8 rfq3aa8) {
        hiddenTxnHistory.handlePaymentHistoryResponse(rfq3aa8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$0(HiddenTxnHistory hiddenTxnHistory) {
        hiddenTxnHistory.deleteUthSearchListingPreferences();
        hiddenTxnHistory.overridePendingTransition(net.one97.paytm.passbook.Lx1jI.slide_in_bottom, net.one97.paytm.passbook.Lx1jI.slide_out_bottom);
        return false;
    }

    public static /* synthetic */ void onLoadMore$default(HiddenTxnHistory hiddenTxnHistory, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        hiddenTxnHistory.onLoadMore(z10);
    }

    private final void openErrorBottomSheet(String msg) {
        long jAdXMZ;
        final RkdvoZ.MY3jR mY3jR = new RkdvoZ.MY3jR();
        String string = getString(net.one97.paytm.passbook.Gyx10a.pb_cannot_unhide_this_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        mY3jR.osx7Pl0E(string, msg);
        String string2 = getString(net.one97.paytm.passbook.Gyx10a.pb_got_it);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        mY3jR.ivfTYNl(string2);
        mY3jR.eLbhX59K(false);
        mY3jR.aXYSYCVY(new Function1() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HiddenTxnHistory.openErrorBottomSheet$lambda$9$lambda$8(mY3jR, (GU39Hcg) obj);
            }
        });
        RkdvoZ rkdvoZEszJ2B0a = mY3jR.eszJ2B0a();
        if (rkdvoZEszJ2B0a != null) {
            rkdvoZEszJ2B0a.setCancelable(false);
        }
        if (rkdvoZEszJ2B0a != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            rkdvoZEszJ2B0a.show(supportFragmentManager, "HideTxnBottomSheet");
        }
        Mg.U080F u080f = this.itemToRemove;
        if (u080f != null) {
            Mg.JmXmcSi jmXmcSiELbhX59K = u080f.eLbhX59K();
            Intrinsics.checkNotNull(jmXmcSiELbhX59K, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
            PaymentHistoryTransactionItems paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) jmXmcSiELbhX59K;
            Long txnDate = paymentHistoryTransactionItems.getTxnDate();
            if (txnDate != null) {
                jAdXMZ = net.one97.paytm.passbook.utility.JQAVH.rtsRj.adXMZ(txnDate.longValue());
            } else {
                jAdXMZ = 0;
            }
            sendEvent("unhide_result", CollectionsKt.arrayListOf("failure", msg, String.valueOf(jAdXMZ), (String) getMSearchTransactionHistoryViewModel().getTagToTxdIDMap().getOrDefault(paymentHistoryTransactionItems.getSourceTxnId(), null), String.valueOf(paymentHistoryTransactionItems.getAmount())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openErrorBottomSheet$lambda$9$lambda$8(RkdvoZ.MY3jR mY3jR, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!Intrinsics.areEqual(action, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.MY3jR.eszJ2B0a)) {
            if (!Intrinsics.areEqual(action, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.AAnYcst.eszJ2B0a)) {
                throw new NoWhenBranchMatchedException();
            }
            mY3jR.zDWsfFRp();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openUnHideTxnBottomSheet(final Mg.U080F item, final Function0<Unit> dragToHide) {
        final RkdvoZ.MY3jR mY3jR = new RkdvoZ.MY3jR();
        String string = getString(net.one97.paytm.passbook.Gyx10a.pb_unhiding_this_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(net.one97.paytm.passbook.Gyx10a.pb_unhide_msg);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        mY3jR.osx7Pl0E(string, string2);
        mY3jR.dUI84(true);
        mY3jR.aXYSYCVY(new Function1() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HiddenTxnHistory.openUnHideTxnBottomSheet$lambda$7$lambda$6(this.njNibPNp, item, dragToHide, mY3jR, (GU39Hcg) obj);
            }
        });
        RkdvoZ rkdvoZEszJ2B0a = mY3jR.eszJ2B0a();
        if (rkdvoZEszJ2B0a != null) {
            rkdvoZEszJ2B0a.setCancelable(false);
        }
        if (rkdvoZEszJ2B0a != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            rkdvoZEszJ2B0a.show(supportFragmentManager, "HideTxnBottomSheet");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openUnHideTxnBottomSheet$lambda$7$lambda$6(HiddenTxnHistory hiddenTxnHistory, Mg.U080F u080f, Function0 function0, RkdvoZ.MY3jR mY3jR, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.AAnYcst) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(hiddenTxnHistory), null, null, hiddenTxnHistory.new W7Cnq5(u080f, function0, mY3jR, null), 3, null);
        } else if (!Intrinsics.areEqual(action, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.MY3jR.eszJ2B0a)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void removePaymentHistoryItem$default(HiddenTxnHistory hiddenTxnHistory, Mg.U080F u080f, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            u080f = hiddenTxnHistory.itemToRemove;
        }
        hiddenTxnHistory.removePaymentHistoryItem(u080f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removePaymentHistoryItem$lambda$12(Mg.U080F u080f, HiddenTxnHistory hiddenTxnHistory) {
        p418ni.MY3jR mY3jR = null;
        Mg.JmXmcSi jmXmcSiELbhX59K = u080f != null ? u080f.eLbhX59K() : null;
        Intrinsics.checkNotNull(jmXmcSiELbhX59K, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
        ((PaymentHistoryTransactionItems) jmXmcSiELbhX59K).setHiddenTxn(Boolean.FALSE);
        hiddenTxnHistory.showSuccessSnackBar();
        p418ni.MY3jR mY3jR2 = hiddenTxnHistory.uthAdapter;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uthAdapter");
        } else {
            mY3jR = mY3jR2;
        }
        mY3jR.eImdmIyv(u080f);
        hiddenTxnHistory.getMSearchTransactionHistoryViewModel().sjlceay();
    }

    private final void setAccessibilityDelegate() {
        setBackButtonAccessibilityDelegate();
    }

    private final void setAnimations() {
        this.compositionTask = com.airbnb.lottie.AXWzg4r.fk0tr(this, GTMLoader.eszJ2B0a.dhljW());
    }

    private final void setBackButtonAccessibilityDelegate() {
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(net.one97.paytm.passbook.U080F.ivClose);
        if (appCompatImageView != null) {
            appCompatImageView.setAccessibilityDelegate(new HicDZW());
        }
    }

    private final void setNoDataAnimations() {
        LottieAnimationView lottieAnimationView = this.noDataAnimation;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noDataAnimation");
            lottieAnimationView = null;
        }
        String strHtsFy = GTMLoader.eszJ2B0a.htsFy();
        if (strHtsFy == null) {
            strHtsFy = "";
        }
        net.one97.paytm.passbook.utility.NUIvmoc.m7KrVcu(lottieAnimationView, strHtsFy);
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.playAnimation();
    }

    private final void setupRecyclerViewAdapter() {
        RecyclerView recyclerView;
        p418ni.MY3jR mY3jR;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.uthAdapter = new p418ni.MY3jR(this, true, true, false, getMSearchTransactionHistoryViewModel().getMSourceScreen(), false, true, 8, null);
        RecyclerView recyclerView2 = this.mTransactionsRV;
        RecyclerView recyclerView3 = null;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView4 = this.mTransactionsRV;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
            recyclerView4 = null;
        }
        p418ni.MY3jR mY3jR2 = this.uthAdapter;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uthAdapter");
            mY3jR2 = null;
        }
        recyclerView4.setAdapter(mY3jR2);
        RecyclerView recyclerView5 = this.mTransactionsRV;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
            recyclerView = null;
        } else {
            recyclerView = recyclerView5;
        }
        p418ni.MY3jR mY3jR3 = this.uthAdapter;
        if (mY3jR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uthAdapter");
            mY3jR = null;
        } else {
            mY3jR = mY3jR3;
        }
        LottieAnimationView lottieAnimationView = this.mLoaderBottom;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoaderBottom");
            lottieAnimationView = null;
        }
        ComposeView composeView = this.errorComposeView;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
            composeView = null;
        }
        p447oi.GU39Hcg.eLbhX59K(recyclerView, mY3jR, new p447oi.XbU7b(lottieAnimationView, composeView, false), false, 8, null);
        RecyclerView recyclerView6 = this.mTransactionsRV;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
        } else {
            recyclerView3 = recyclerView6;
        }
        recyclerView3.addOnScrollListener(new JQAVH());
    }

    private final void showErrorPage(String errorMsg, String searchResultsSource, boolean isRetryAble) {
        RecyclerView recyclerView = this.mTransactionsRV;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
            recyclerView = null;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(recyclerView);
        manageComposeView(errorMsg, null, null, net.one97.paytm.passbook.Gyx10a.pb_error_title, Gh.MY3jR.C0062MY3jR.eszJ2B0a, isRetryAble);
    }

    private final void showLoaderOnTheBasisOfPage(boolean enable) {
        LottieAnimationView lottieAnimationView = null;
        RecyclerView recyclerView = null;
        if (!getMSearchTransactionHistoryViewModel().getPaymentHistoryTransactionItems().isEmpty()) {
            showShimmer(false);
            LottieAnimationView lottieAnimationView2 = this.mLoaderBottom;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoaderBottom");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            enableLoader(lottieAnimationView, enable);
            return;
        }
        RecyclerView recyclerView2 = this.mTransactionsRV;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
        } else {
            recyclerView = recyclerView2;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(recyclerView);
        hideErrorView();
        showShimmer(enable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNoConnectionAlert() {
        ECK8f eCK8f = this.mErrorAlertDialog;
        if (eCK8f == null || !(eCK8f == null || eCK8f.isAdded())) {
            this.mErrorAlertDialog = net.one97.paytm.passbook.utility.JQAVH.rtsRj.xAtQNfA(this);
        }
    }

    private final void showSessionTimeoutAlertScreen(NetworkCustomError error) {
        net.one97.paytm.passbook.utility.JQAVH.rtsRj.pVONR3(this, null, error, false, true);
    }

    public static /* synthetic */ void showSessionTimeoutAlertScreen$default(HiddenTxnHistory hiddenTxnHistory, NetworkCustomError networkCustomError, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            networkCustomError = null;
        }
        hiddenTxnHistory.showSessionTimeoutAlertScreen(networkCustomError);
    }

    private final void showShimmer(boolean enable) {
        ShimmerFrameLayout shimmerFrameLayout = null;
        if (enable) {
            ShimmerFrameLayout shimmerFrameLayout2 = this.mShimmerLayout;
            if (shimmerFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mShimmerLayout");
                shimmerFrameLayout2 = null;
            }
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(shimmerFrameLayout2, false, 1, null);
            shimmerFrameLayout2.yxejkub();
            return;
        }
        ShimmerFrameLayout shimmerFrameLayout3 = this.mShimmerLayout;
        if (shimmerFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mShimmerLayout");
        } else {
            shimmerFrameLayout = shimmerFrameLayout3;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(shimmerFrameLayout);
        shimmerFrameLayout.mTWLV();
    }

    private final void showSuccessSnackBar() {
        B7egvu b7egvu = B7egvu.eszJ2B0a;
        String string = getString(net.one97.paytm.passbook.Gyx10a.pb_payment_unhidden_successfully);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        b7egvu.osx7Pl0E(this, string, net.one97.paytm.passbook.SFMiYa.txn_success_inverse_themed, UvR31Td.dUI84(this, net.one97.paytm.passbook.Bv3FS.backgroundPositiveStrong), customStatusbarEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unHideTxn(Mg.U080F item, Function0<Unit> dragToHide, Function0<Unit> closeBtmSheet) {
        this.itemToRemove = item;
        if (item != null) {
            Mg.JmXmcSi jmXmcSiELbhX59K = item.eLbhX59K();
            Intrinsics.checkNotNull(jmXmcSiELbhX59K, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
            ((PaymentHistoryTransactionItems) jmXmcSiELbhX59K).setStartDragAnim(true);
        }
        getMSearchTransactionHistoryViewModel().mHsPVeZ1(item, dragToHide, closeBtmSheet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateAdapterData(CopyOnWriteArrayList<Mg.U080F> tempUthList) {
        tempUthList.size();
        if (!this.isEventSent) {
            this.isEventSent = true;
            sendEvent("hidden_payments_history_loaded", tempUthList.size() > 0 ? CollectionsKt.arrayListOf("non-zero", getMSearchTransactionHistoryViewModel().getDeeplinkQueryParams().get("source")) : CollectionsKt.arrayListOf("zero", getMSearchTransactionHistoryViewModel().getDeeplinkQueryParams().get("source")));
        }
        p418ni.MY3jR mY3jR = this.uthAdapter;
        ZTkvew3 zTkvew3 = null;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uthAdapter");
            mY3jR = null;
        }
        List mutableList = CollectionsKt.toMutableList((Collection) tempUthList);
        ArrayList arrayList = mutableList instanceof ArrayList ? (ArrayList) mutableList : null;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc itemViewHolderListener = getItemViewHolderListener();
        ZTkvew3 zTkvew4 = this.compositionTask;
        if (zTkvew4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("compositionTask");
        } else {
            zTkvew3 = zTkvew4;
        }
        mY3jR.mTWLV(arrayList, itemViewHolderListener, zTkvew3);
    }

    private final void updateTxnsInAdapter(List<PaymentHistoryTransactionItems> txns) {
        List<PaymentHistoryTransactionItems> list = txns;
        if ((list != null && !list.isEmpty()) || p477pi.HicDZW.eszJ2B0a.c1pvtY() == null) {
            showLoaderOnTheBasisOfPage(false);
        }
        RecyclerView recyclerView = this.mTransactionsRV;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
            recyclerView = null;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(recyclerView, false, 1, null);
        getMSearchTransactionHistoryViewModel().gSaZIdj(txns);
    }

    public final net.one97.paytm.passbook.uthlisting.data.repo.MY3jR getHistoryRepository() {
        net.one97.paytm.passbook.uthlisting.data.repo.MY3jR mY3jR = this.historyRepository;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("historyRepository");
        return null;
    }

    public final net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc getItemViewHolderListener() {
        return new LNd998w();
    }

    public final boolean getMIsFilterDeeplinkTriggered() {
        return this.mIsFilterDeeplinkTriggered;
    }

    public final SearchTransactionHistoryViewModel getMSearchTransactionHistoryViewModel() {
        return (SearchTransactionHistoryViewModel) this.mSearchTransactionHistoryViewModel.getValue();
    }

    public final Bh.MY3jR getRolloutManager() {
        Bh.MY3jR mY3jR = this.rolloutManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rolloutManager");
        return null;
    }

    @Override // net.one97.paytm.passbook.base.BaseActivity
    public int getStatusBarColor() {
        return net.one97.paytm.passbook.Bv3FS.surface4;
    }

    public final net.one97.paytm.passbook.uthlisting.data.repo.Bv3FS getUthMetadataRepository() {
        net.one97.paytm.passbook.uthlisting.data.repo.Bv3FS bv3FS = this.uthMetadataRepository;
        if (bv3FS != null) {
            return bv3FS;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uthMetadataRepository");
        return null;
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void handleDownloadClick(String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void handleOnFilterMetaDataClicked(UthSearchFilterMetaDataModel uthSearchFilterMetaDataResponse) {
        Intrinsics.checkNotNullParameter(uthSearchFilterMetaDataResponse, "uthSearchFilterMetaDataResponse");
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void handleOnSearchClicked(UthSearchFilterMetaDataModel uthSearchFilterMetaDataResponse, String source) {
        Intrinsics.checkNotNullParameter(uthSearchFilterMetaDataResponse, "uthSearchFilterMetaDataResponse");
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void handleSpendMoneyRefresh(String headerDate) {
        Intrinsics.checkNotNullParameter(headerDate, "headerDate");
    }

    public final void hideErrorView() {
        ComposeView composeView = this.errorComposeView;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
            composeView = null;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(composeView);
    }

    public final void navigateToPassbookDetails(Mg.JmXmcSi item, UthSearchFilterMetaDataModel uthSearchFilterMetaDataResponse) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(this)) {
            navigateToTransactionDetails(item, uthSearchFilterMetaDataResponse);
        } else {
            showNoConnectionAlert();
        }
    }

    @Override // net.one97.paytm.passbook.hideunhidetxn.ui.Hilt_HiddenTxnHistory, net.one97.paytm.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            finish();
        }
        deleteUthSearchListingPreferences();
        setContentView(net.one97.paytm.passbook.VI3TfJlk.uth_hideen_payment_lyt);
        initialiseViews();
        getMSearchTransactionHistoryViewModel().mK94T(this.TAG);
        getMSearchTransactionHistoryViewModel().pOWyalWZ();
        observeSearchStates();
        fetchDataAndSetUi(getMSearchTransactionHistoryViewModel(), getIntent());
        setAccessibilityDelegate();
        setAnimations();
        net.one97.paytm.passbook.utility.NUIvmoc.myMyVU(this, new Function0() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HiddenTxnHistory.onCreate$lambda$0(this.njNibPNp));
            }
        });
        net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.rE2D9ww(this, GTMLoader.eszJ2B0a.ksKCnVS(), (LinearLayoutCompat) findViewById(net.one97.paytm.passbook.U080F.uth_footer), (AppCompatImageView) findViewById(net.one97.paytm.passbook.U080F.iv_uth_footer));
    }

    @Override // net.one97.paytm.passbook.hideunhidetxn.ui.Hilt_HiddenTxnHistory, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.multiMediaPlayerManager.zPJpxWz()) {
            this.multiMediaPlayerManager.osx7Pl0E();
        }
        super.onDestroy();
    }

    public final void onLoadMore(boolean isRetry) {
        SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = getMSearchTransactionHistoryViewModel();
        if (mSearchTransactionHistoryViewModel.getPaymentHistoryTransactionItems().isEmpty() && !isRetry) {
            if (getMSearchTransactionHistoryViewModel().cSLNcU()) {
                handleNoTransactionState();
                return;
            }
            showLoaderOnTheBasisOfPage(true);
            addShowMoreView(false);
            fetchPaymentHistoryFromNetwork$default(this, false, 1, null);
            return;
        }
        if (mSearchTransactionHistoryViewModel.getIsFetchNetworkTransaction()) {
            showLoaderOnTheBasisOfPage(true);
            fetchPaymentHistoryFromNetwork$default(this, false, 1, null);
        } else {
            if (mSearchTransactionHistoryViewModel.getIsShowMoreVisible()) {
                return;
            }
            showLoaderOnTheBasisOfPage(true);
            fetchTransactionHistory();
        }
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void onMapperItemClicked(String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void onShowMoreClicked() {
        SearchTransactionHistoryViewModel mSearchTransactionHistoryViewModel = getMSearchTransactionHistoryViewModel();
        addShowMoreView(false);
        boolean zWtGiK9b = net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(this);
        getMSearchTransactionHistoryViewModel().sisiEl(false);
        mSearchTransactionHistoryViewModel.aaT6EaG(this.mFinalParam, false, net.one97.paytm.passbook.utility.NUIvmoc.q1ORKN(this), net.one97.paytm.passbook.utility.NUIvmoc.uTIfLNK0(this), zWtGiK9b, true);
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void refreshUTH(int position, boolean onRefresh, int refreshDelay) {
        getMSearchTransactionHistoryViewModel().mVyDwN(true);
        onLoadMore(true);
    }

    public final void removePaymentHistoryItem(final Mg.U080F item) {
        RecyclerView recyclerView = this.mTransactionsRV;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTransactionsRV");
            recyclerView = null;
        }
        recyclerView.post(new Runnable() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                HiddenTxnHistory.removePaymentHistoryItem$lambda$12(item, this);
            }
        });
    }

    public final void sendEvent(String action, ArrayList<String> labels) {
        Intrinsics.checkNotNullParameter(action, "action");
        CuakH3s9.eszJ2B0a.eszJ2B0a(this, getMSearchTransactionHistoryViewModel().getPulseCategory(), action, labels, null, "/uth_search_filter/hidden_payments", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public final void setHistoryRepository(net.one97.paytm.passbook.uthlisting.data.repo.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.historyRepository = mY3jR;
    }

    public final void setMIsFilterDeeplinkTriggered(boolean z10) {
        this.mIsFilterDeeplinkTriggered = z10;
    }

    public final void setRolloutManager(Bh.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.rolloutManager = mY3jR;
    }

    public final void setUthMetadataRepository(net.one97.paytm.passbook.uthlisting.data.repo.Bv3FS bv3FS) {
        Intrinsics.checkNotNullParameter(bv3FS, "<set-?>");
        this.uthMetadataRepository = bv3FS;
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public HiddenTxnHistory getContainerActivity() {
        return this;
    }

    public void handleDownloadButtonVisible() {
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void onRetryClicked() {
    }
}
