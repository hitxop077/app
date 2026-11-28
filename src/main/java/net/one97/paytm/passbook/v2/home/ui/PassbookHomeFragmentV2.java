package net.one97.paytm.passbook.v2.home.ui;

import Jg.UthFilterValue;
import Jg.UthSearchFilterMetaDataModel;
import Mg.PaymentHistoryTransactionItems;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.PxxW8Q1;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.passbook.beans.searchFilterV2.Entry;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Activity;
import net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel;
import net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p537ri.Info;
import p537ri.Instrument;
import p537ri.Meta;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 ç\u00012\u00020\u00012\u00020\u0002:\u0002è\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J%\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0019\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J;\u0010$\u001a\u00020\u00052\u0016\u0010!\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u00172\b\u0010#\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u0017\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b/\u0010.JA\u00105\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00172\u001e\u00103\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u000101j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u0001`22\b\b\u0002\u00104\u001a\u00020\u0017H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0017H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0005H\u0002¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010:\u001a\u00020\u0005H\u0002¢\u0006\u0004\b:\u0010\u0004J\u0019\u0010=\u001a\u00020\u00052\b\b\u0002\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0005H\u0002¢\u0006\u0004\b?\u0010\u0004J\u000f\u0010@\u001a\u00020\u0005H\u0002¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010A\u001a\u00020\u0005H\u0002¢\u0006\u0004\bA\u0010\u0004J\u0017\u0010C\u001a\u00020\u00052\u0006\u0010B\u001a\u00020;H\u0002¢\u0006\u0004\bC\u0010>J\u000f\u0010D\u001a\u00020\u0005H\u0002¢\u0006\u0004\bD\u0010\u0004J\u000f\u0010E\u001a\u00020\u0005H\u0002¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0002¢\u0006\u0004\bF\u0010\u0004J\u000f\u0010G\u001a\u00020;H\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0005H\u0002¢\u0006\u0004\bI\u0010\u0004J\u000f\u0010J\u001a\u00020;H\u0002¢\u0006\u0004\bJ\u0010HJ\u000f\u0010K\u001a\u00020\u0005H\u0002¢\u0006\u0004\bK\u0010\u0004J\u0011\u0010L\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\bL\u0010MJ\u0011\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bO\u0010PJ\u0011\u0010Q\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\bQ\u00108J\u0011\u0010S\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bS\u0010TJ\u0011\u0010U\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\bU\u00108J\u000f\u0010V\u001a\u00020;H\u0016¢\u0006\u0004\bV\u0010HJ\u001d\u0010W\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001eH\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020;H\u0016¢\u0006\u0004\b\\\u0010HJ\u000f\u0010]\u001a\u00020;H\u0016¢\u0006\u0004\b]\u0010HJ\u000f\u0010^\u001a\u00020;H\u0016¢\u0006\u0004\b^\u0010HJ\u0011\u0010_\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\b_\u0010TJ\u001f\u0010c\u001a\u00020\u00052\u000e\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010a0`H\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u001fH\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020;H\u0016¢\u0006\u0004\bg\u0010HJ\u000f\u0010h\u001a\u00020;H\u0016¢\u0006\u0004\bh\u0010HJ\u000f\u0010i\u001a\u00020;H\u0016¢\u0006\u0004\bi\u0010HJ\u000f\u0010j\u001a\u00020;H\u0016¢\u0006\u0004\bj\u0010HJ\u000f\u0010k\u001a\u00020;H\u0016¢\u0006\u0004\bk\u0010HJ\u000f\u0010l\u001a\u00020;H\u0016¢\u0006\u0004\bl\u0010HJ\u001d\u0010o\u001a\u0010\u0012\f\u0012\n n*\u0004\u0018\u00010;0;0mH\u0016¢\u0006\u0004\bo\u0010pJ\u0011\u0010r\u001a\u0004\u0018\u00010qH\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020;H\u0016¢\u0006\u0004\bt\u0010HJ\u001d\u0010u\u001a\u0010\u0012\f\u0012\n n*\u0004\u0018\u00010;0;0mH\u0016¢\u0006\u0004\bu\u0010pJ\u0011\u0010w\u001a\u0004\u0018\u00010vH\u0016¢\u0006\u0004\bw\u0010xJ\u0017\u0010y\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\by\u0010.J\u000f\u0010z\u001a\u00020;H\u0016¢\u0006\u0004\bz\u0010HJ\u000f\u0010{\u001a\u00020\u0005H\u0016¢\u0006\u0004\b{\u0010\u0004J\u0017\u0010}\u001a\n\u0012\u0004\u0012\u00020|\u0018\u00010`H\u0016¢\u0006\u0004\b}\u0010~J-\u0010\u0081\u0001\u001a\u001d\u0012\u0017\u0012\u0015\u0012\u0004\u0012\u00020;\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\t0\u0080\u00010\u001e\u0018\u00010\u007fH\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0015\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J0\u0010\u008a\u0001\u001a\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020\u001f2\u0007\u0010\u0087\u0001\u001a\u00020\u001f2\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0005\b\u008c\u0001\u0010\u0004J\u0011\u0010\u008d\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u0004J\u0011\u0010\u008e\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0005\b\u008e\u0001\u0010\u0004J\u0011\u0010\u008f\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0005\b\u008f\u0001\u0010\u0004J6\u0010\u0094\u0001\u001a\u00020\u00052\u0007\u0010\u0090\u0001\u001a\u00020\u001f2\u0007\u0010\u0091\u0001\u001a\u00020;2\u0007\u0010\u0092\u0001\u001a\u00020;2\u0007\u0010\u0093\u0001\u001a\u00020\u001fH\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0015\u0010{\u001a\u00020\u00052\u0006\u0010B\u001a\u00020;¢\u0006\u0004\b{\u0010>J$\u0010\u0098\u0001\u001a\u00020\u00052\u0007\u0010\u0096\u0001\u001a\u00020\u00172\u0007\u0010\u0097\u0001\u001a\u00020;H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001b\u0010\u009b\u0001\u001a\u00020\u00052\u0007\u0010\u009a\u0001\u001a\u00020\u001fH\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0019\u0010\u009d\u0001\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0019\u0010\u009f\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R%\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170`8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0005\b£\u0001\u0010~R!\u0010©\u0001\u001a\u00030¥\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¦\u0001\u0010¢\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R*\u0010«\u0001\u001a\u00030ª\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R\u001b\u0010±\u0001\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001b\u0010³\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001b\u0010µ\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010´\u0001R\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001c\u0010¹\u0001\u001a\u0005\u0018\u00010¸\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u0019\u0010\u0091\u0001\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u009e\u0001R\u0018\u0010¼\u0001\u001a\u00030»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u0019\u0010¾\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010À\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010¿\u0001R\u0019\u0010Á\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010¿\u0001R\u0019\u0010Â\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010¿\u0001R\u0019\u0010Ã\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010 \u0001R!\u0010Æ\u0001\u001a\u0004\u0018\u00010+8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÄ\u0001\u0010¢\u0001\u001a\u0005\bÅ\u0001\u0010MR\u001f\u0010É\u0001\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÇ\u0001\u0010¢\u0001\u001a\u0005\bÈ\u0001\u0010HR!\u0010Î\u0001\u001a\u00030Ê\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bË\u0001\u0010¢\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001R!\u0010Ñ\u0001\u001a\u00030Ê\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÏ\u0001\u0010¢\u0001\u001a\u0006\bÐ\u0001\u0010Í\u0001R\u001a\u0010Ò\u0001\u001a\u00030Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010Ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R(\u0010\u0096\u0001\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0096\u0001\u0010¿\u0001\u001a\u0005\b×\u0001\u00108\"\u0006\bØ\u0001\u0010Ù\u0001R,\u0010Û\u0001\u001a\u0005\u0018\u00010Ú\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R(\u0010á\u0001\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bá\u0001\u0010¿\u0001\u001a\u0005\bâ\u0001\u00108\"\u0006\bã\u0001\u0010Ù\u0001R\"\u0010å\u0001\u001a\u000b\u0012\u0004\u0012\u00020;\u0018\u00010ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001¨\u0006é\u0001"}, d2 = {"Lnet/one97/paytm/passbook/v2/home/ui/PassbookHomeFragmentV2;", "Lnet/one97/paytm/passbook/uthlisting/ui/view/UTHBaseFragment;", "Lnet/one97/paytm/vipcashback/pps/utils/N1vNRFSd;", "<init>", "()V", "", "refreshUserAccountInstruments", "fetchAccounts", "initObserveres", "LMg/U080F;", TooltipItemAddressModel.TYPE_ITEM, "Lkotlin/Function0;", "dragToHide", "openHideTxnBottomSheet", "(LMg/U080F;Lkotlin/jvm/functions/Function0;)V", "openErrorHideTxnBottomSheet", "LMg/JmXmcSi;", "navigateToUTHDetails", "(LMg/JmXmcSi;)V", "LMg/GU39Hcg;", "paymentHistoryTransactionItems", "Landroidx/fragment/app/FragmentActivity;", "activity", "", "uthResponseString", "putIntentValuesAndStartTransactionDetailsV2Activity", "(LMg/GU39Hcg;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)V", "getUpiProfile", "setTopIdentifierCounts", "observeEvent", "Lkotlin/Pair;", "", "Lri/GU39Hcg;", "pair", "totalBalance", PayUtility.AVAILABLE_BALANCE, "onCheckBalanceSuccess", "(Lkotlin/Pair;Ljava/lang/String;Ljava/lang/String;)V", "Lxi/MY3jR;", "errorBottomSheetData", "openErrorBottomSheet", "(Lxi/MY3jR;)V", "showNudge", "Landroid/view/View;", SFConstants.VIEW, "toolbarSetup", "(Landroid/view/View;)V", "setToolbarAnimations", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "category", "firePulseEvents", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "getCategoryForEvent", "()Ljava/lang/String;", "changeStatusBar", "passbookEventForOpenSource", "", "isLight", "changeStatusBarIconColor", "(Z)V", "changeBgColor", "initialiseCoinMediaPlayer", "initialiseHideMediaPlayer", "startAnimation", "playCoinSound", "initAwardScratchCard", "resetScratchCard", "subscribeForAppBackgroundEvent", "onBackgroundEventReceived", "()Z", "updateTopWidgetContent", "isOneStepBioAuthRolloutEnabled", "checkAndLogUserIdChange", "getStickyHeaderToolbarSettings", "()Landroid/view/View;", "Landroid/widget/TextView;", "getTitleOfToolbarForStickyHeader", "()Landroid/widget/TextView;", "getToolbarTitleDefault", "Landroid/widget/ImageView;", "getStickyHeaderToolbarRightButton", "()Landroid/widget/ImageView;", "getTitleUpperSection", "getGenericUTHState", "getTitleDataUTHSection", "()Lkotlin/Pair;", "Lnet/one97/paytm/passbook/uthlisting/ui/view/MY3jR;", "getPassbookSourceScreen", "()Lnet/one97/paytm/passbook/uthlisting/ui/view/MY3jR;", "showTxnTagInListing", "isSwipeEnabledInListing", "getUTHCacheEnabledState", "get3DotMenuBtn", "", "Lnet/one97/paytm/passbook/beans/searchFilterV2/Entry;", "filterList", "generateTooltipUI", "(Ljava/util/List;)V", "getToolbarResourceId", "()I", "getToNotShowFirstMonthLabelState", "getUTHSearchBarFilterEnabledState", "getUTHSearchBarEnabledState", "getUTHFilterLogoEnabledState", "getUTHSearchLogoEnabledState", "getBackToTopState", "Landroidx/lifecycle/AfGFIA;", "kotlin.jvm.PlatformType", "getPullToRefreshEnabledState", "()Landroidx/lifecycle/AfGFIA;", "", "getTextForRootHeaderRecent", "()Ljava/lang/Void;", "isChatEventEnabled", "getRightAnimationInSearchVisibleState", "Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/MY3jR$MY3jR;", "getListenerFirstWidget", "()Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/MY3jR$MY3jR;", "initialiseViews", "getUthFooterEnabledState", "playHideSound", "LJg/Lx1jI;", "fetchAccountsInstrumentList", "()Ljava/util/List;", "Landroidx/lifecycle/ZKBAd;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getListForUpperWidget", "()Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/NUIvmoc;", "getListenerItemViewHolder", "()Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/NUIvmoc;", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "pullToRefreshStartState", "refreshOnValidChatEvent", "onStart", "onDestroy", "recScrollPosition", "isScrollingInUTH", "isSearchVisible", "dy", "passbookHeaderHandlerGeneric", "(IZZI)V", "txnId", "isScratchCardAvailable", "scratchCardUpdate", "(Ljava/lang/String;Z)V", "count", "updateScratchCardCountValue", "(I)V", "isRefreshRequired", "Z", "dragPos", "I", "swipeItemsList$delegate", "Lkotlin/Lazy;", "getSwipeItemsList", "swipeItemsList", "Lnet/one97/paytm/passbook/v2/home/ui/PassbookAccountsViewModel;", "passbookAccountViewModel$delegate", "getPassbookAccountViewModel", "()Lnet/one97/paytm/passbook/v2/home/ui/PassbookAccountsViewModel;", "passbookAccountViewModel", "LBh/MY3jR;", "rolloutManager", "LBh/MY3jR;", "getRolloutManager", "()LBh/MY3jR;", "setRolloutManager", "(LBh/MY3jR;)V", "toolbarTitle", "Landroid/widget/TextView;", "toolbarRightButton", "Landroid/widget/ImageView;", "toolbar3DotButton", "layoutBg", "Landroid/view/View;", "Landroidx/compose/ui/platform/ComposeView;", "topWidget", "Landroidx/compose/ui/platform/ComposeView;", "Lnet/one97/paytm/passbook/utility/LksRT6;", "multiMediaPlayerManager", "Lnet/one97/paytm/passbook/utility/LksRT6;", "coinAudioUrl", "Ljava/lang/String;", "hideAudioUrl", "appendCoinFileFinder", "appendHideFileFinder", "retryCount", "container$delegate", "getContainer", "container", "scratchCardEnabled$delegate", "getScratchCardEnabled", "scratchCardEnabled", "", "scratchCardRequestTime$delegate", "getScratchCardRequestTime", "()J", "scratchCardRequestTime", "scratchCardFetchDelayMs$delegate", "getScratchCardFetchDelayMs", "scratchCardFetchDelayMs", "scratchCardStartTime", "J", "Lkotlinx/coroutines/IDClkQ0;", "eventFluxJob", "Lkotlinx/coroutines/IDClkQ0;", "getTxnId", "setTxnId", "(Ljava/lang/String;)V", "Lnet/one97/paytm/vipcashback/pps/utils/LNd998w;", "awardScratchCardOnEventHelper", "Lnet/one97/paytm/vipcashback/pps/utils/LNd998w;", "getAwardScratchCardOnEventHelper", "()Lnet/one97/paytm/vipcashback/pps/utils/LNd998w;", "setAwardScratchCardOnEventHelper", "(Lnet/one97/paytm/vipcashback/pps/utils/LNd998w;)V", "requestId", "getRequestId", "setRequestId", "Lkotlinx/coroutines/H8UuVVi;", "scratchGate", "Lkotlinx/coroutines/H8UuVVi;", "Companion", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@AndroidEntryPoint
public class PassbookHomeFragmentV2 extends Hilt_PassbookHomeFragmentV2 implements net.one97.paytm.vipcashback.pps.utils.N1vNRFSd {
    private net.one97.paytm.vipcashback.pps.utils.LNd998w awardScratchCardOnEventHelper;
    private IDClkQ0 eventFluxJob;
    private boolean isRefreshRequired;
    private boolean isScrollingInUTH;
    private View layoutBg;
    public Bh.MY3jR rolloutManager;
    private kotlinx.coroutines.H8UuVVi scratchGate;
    private ImageView toolbar3DotButton;
    private ImageView toolbarRightButton;
    private TextView toolbarTitle;
    private ComposeView topWidget;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private int dragPos = -1;

    /* JADX INFO: renamed from: swipeItemsList$delegate, reason: from kotlin metadata */
    private final Lazy swipeItemsList = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.ItX6BnZf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PassbookHomeFragmentV2.swipeItemsList_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: passbookAccountViewModel$delegate, reason: from kotlin metadata */
    private final Lazy passbookAccountViewModel = androidx.fragment.app.BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(PassbookAccountsViewModel.class), new VI3TfJlk(this), new Gyx10a(null, this), new NUIvmoc(this));
    private final net.one97.paytm.passbook.utility.LksRT6 multiMediaPlayerManager = new net.one97.paytm.passbook.utility.LksRT6(null, 1, null);
    private String coinAudioUrl = "";
    private String hideAudioUrl = "";
    private String appendCoinFileFinder = "coin";
    private String appendHideFileFinder = "hide";
    private int retryCount = 1;

    /* JADX INFO: renamed from: container$delegate, reason: from kotlin metadata */
    private final Lazy container = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.GMtmhHQ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PassbookHomeFragmentV2.container_delegate$lambda$1(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: scratchCardEnabled$delegate, reason: from kotlin metadata */
    private final Lazy scratchCardEnabled = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.ZKBAd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(PassbookHomeFragmentV2.scratchCardEnabled_delegate$lambda$2());
        }
    });

    /* JADX INFO: renamed from: scratchCardRequestTime$delegate, reason: from kotlin metadata */
    private final Lazy scratchCardRequestTime = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.EY5bX
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(PassbookHomeFragmentV2.scratchCardRequestTime_delegate$lambda$3());
        }
    });

    /* JADX INFO: renamed from: scratchCardFetchDelayMs$delegate, reason: from kotlin metadata */
    private final Lazy scratchCardFetchDelayMs = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.Qq2TyU2J
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(PassbookHomeFragmentV2.scratchCardFetchDelayMs_delegate$lambda$4());
        }
    });
    private long scratchCardStartTime = -1;
    private String txnId = "";
    private String requestId = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ PassbookHomeFragmentV2 njNibPNp;

            public MY3jR(PassbookHomeFragmentV2 passbookHomeFragmentV2) {
                this.njNibPNp = passbookHomeFragmentV2;
            }

            public static final Unit eLbhX59K(PassbookHomeFragmentV2 passbookHomeFragmentV2) {
                net.one97.paytm.vipcashback.pps.utils.LNd998w awardScratchCardOnEventHelper = passbookHomeFragmentV2.getAwardScratchCardOnEventHelper();
                if (awardScratchCardOnEventHelper != null) {
                    awardScratchCardOnEventHelper.rtsRj();
                }
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1193554150, i10, -1, "net.one97.paytm.passbook.v2.home.ui.PassbookHomeFragmentV2.updateTopWidgetContent.<anonymous>.<anonymous> (PassbookHomeFragmentV2.kt:1259)");
                }
                p658vi.RFQ3AA8 rfq3aa8 = (p658vi.RFQ3AA8) this.njNibPNp.getPassbookAccountViewModel().get_topWidgetInstrument().getValue();
                p716xi.RFQ3AA8 rfq3aa9 = (p716xi.RFQ3AA8) this.njNibPNp.getPassbookAccountViewModel().get_scratchCardDetails().getValue();
                sFMiYa.rJCQt16(1491243560);
                boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                final PassbookHomeFragmentV2 passbookHomeFragmentV2 = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.D4KLUvX
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PassbookHomeFragmentV2.AXWzg4r.MY3jR.eLbhX59K(passbookHomeFragmentV2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                net.one97.paytm.passbook.v2.home.ui.component.YcaGN.nyeBEo(rfq3aa8, "carousel view", rfq3aa9, (Function0) objSgXstV, sFMiYa, 48, 0);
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

        public AXWzg4r() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1350499985, i10, -1, "net.one97.paytm.passbook.v2.home.ui.PassbookHomeFragmentV2.updateTopWidgetContent.<anonymous> (PassbookHomeFragmentV2.kt:1255)");
            }
            if (PassbookHomeFragmentV2.this.getPassbookAccountViewModel().get_topWidgetInstrument().getValue() != null || PassbookHomeFragmentV2.this.getPassbookAccountViewModel().get_scratchCardDetails().getValue() != null) {
                net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1193554150, true, new MY3jR(PassbookHomeFragmentV2.this), sFMiYa, 54), sFMiYa, 6);
            }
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
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $dragToHide;
        final /* synthetic */ Mg.U080F $item;
        final /* synthetic */ net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR $this_buildHideTxnBottomSheet;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(Mg.U080F u080f, Function0<Unit> function0, net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$item = u080f;
            this.$dragToHide = function0;
            this.$this_buildHideTxnBottomSheet = mY3jR;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR) {
            mY3jR.zDWsfFRp();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassbookHomeFragmentV2.this.new Bv3FS(this.$item, this.$dragToHide, this.$this_buildHideTxnBottomSheet, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PassbookHomeFragmentV2.this.sendPulseEvent("hide_bottomsheet_action", CollectionsKt.arrayListOf("confirmed"), "uth_passbook");
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PassbookHomeFragmentV2 passbookHomeFragmentV2 = PassbookHomeFragmentV2.this;
            Mg.U080F u080f = this.$item;
            Function0<Unit> function0 = this.$dragToHide;
            final net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR = this.$this_buildHideTxnBottomSheet;
            passbookHomeFragmentV2.hideTxn(u080f, function0, new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.IJQvNt
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PassbookHomeFragmentV2.Bv3FS.invokeSuspend$lambda$0(mY3jR);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PassbookHomeFragmentV2 this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.ui.PassbookHomeFragmentV2$GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1799MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ PassbookHomeFragmentV2 njNibPNp;

                public C1799MY3jR(PassbookHomeFragmentV2 passbookHomeFragmentV2) {
                    this.njNibPNp = passbookHomeFragmentV2;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(p658vi.AAnYcst aAnYcst, Continuation continuation) {
                    if (aAnYcst instanceof p658vi.AAnYcst.C2298AAnYcst) {
                        String strEszJ2B0a = ((p658vi.AAnYcst.C2298AAnYcst) aAnYcst).eszJ2B0a();
                        Thread.currentThread().getName();
                        if (this.njNibPNp.coinAudioUrl.length() > 0 && strEszJ2B0a.length() > 0 && StringsKt.contains$default((CharSequence) this.njNibPNp.coinAudioUrl, (CharSequence) net.one97.paytm.passbook.utility.O0DWnU.eszJ2B0a.zDWsfFRp(strEszJ2B0a), false, 2, (Object) null)) {
                            this.njNibPNp.initialiseCoinMediaPlayer();
                        } else if (this.njNibPNp.hideAudioUrl.length() > 0 && strEszJ2B0a.length() > 0 && StringsKt.contains$default((CharSequence) this.njNibPNp.hideAudioUrl, (CharSequence) net.one97.paytm.passbook.utility.O0DWnU.eszJ2B0a.zDWsfFRp(strEszJ2B0a), false, 2, (Object) null)) {
                            this.njNibPNp.initialiseHideMediaPlayer();
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PassbookHomeFragmentV2 passbookHomeFragmentV2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = passbookHomeFragmentV2;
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
                    kotlinx.coroutines.flow.CWlPQz9u cWlPQz9uAaT6EaG = this.this$0.getPassbookAccountViewModel().aaT6EaG();
                    C1799MY3jR c1799MY3jR = new C1799MY3jR(this.this$0);
                    this.label = 1;
                    if (cWlPQz9uAaT6EaG.collect(c1799MY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassbookHomeFragmentV2.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PassbookHomeFragmentV2 passbookHomeFragmentV2 = PassbookHomeFragmentV2.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED;
                MY3jR mY3jR = new MY3jR(passbookHomeFragmentV2, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(passbookHomeFragmentV2, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(Function0 function0, Fragment fragment) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PassbookHomeFragmentV2 this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.ui.PassbookHomeFragmentV2$HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1800MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ PassbookHomeFragmentV2 njNibPNp;

                public C1800MY3jR(PassbookHomeFragmentV2 passbookHomeFragmentV2) {
                    this.njNibPNp = passbookHomeFragmentV2;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(p716xi.MY3jR mY3jR, Continuation continuation) {
                    this.njNibPNp.openErrorBottomSheet(mY3jR);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PassbookHomeFragmentV2 passbookHomeFragmentV2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = passbookHomeFragmentV2;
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
                    kotlinx.coroutines.flow.Qq2TyU2J showErrorBottomSheet = this.this$0.getPassbookAccountViewModel().getShowErrorBottomSheet();
                    C1800MY3jR c1800MY3jR = new C1800MY3jR(this.this$0);
                    this.label = 1;
                    if (showErrorBottomSheet.collect(c1800MY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassbookHomeFragmentV2.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PassbookHomeFragmentV2 passbookHomeFragmentV2 = PassbookHomeFragmentV2.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED;
                MY3jR mY3jR = new MY3jR(passbookHomeFragmentV2, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(passbookHomeFragmentV2, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ String $availableBalance;
        final /* synthetic */ Pair<Integer, Instrument> $pair;
        final /* synthetic */ String $totalBalance;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PassbookHomeFragmentV2 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PassbookHomeFragmentV2 passbookHomeFragmentV2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = passbookHomeFragmentV2;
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
                    kotlinx.coroutines.H8UuVVi h8UuVVi = this.this$0.scratchGate;
                    if (h8UuVVi == null) {
                        return null;
                    }
                    this.label = 1;
                    obj = h8UuVVi.rjljd6i(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (Boolean) obj;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String str, Pair<Integer, Instrument> pair, String str2, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$availableBalance = str;
            this.$pair = pair;
            this.$totalBalance = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassbookHomeFragmentV2.this.new JQAVH(this.$availableBalance, this.$pair, this.$totalBalance, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0094  */
        /* JADX WARN: Code duplicated, block: B:31:0x009c  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:40:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:47:0x00ee A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:52:0x0100  */
        /* JADX WARN: Code duplicated, block: B:55:0x010e  */
        /* JADX WARN: Code duplicated, block: B:71:0x0150  */
        /* JADX WARN: Code duplicated, block: B:74:0x0162  */
        /* JADX WARN: Code duplicated, block: B:77:0x016d  */
        /* JADX WARN: Code duplicated, block: B:80:0x017d  */
        /* JADX WARN: Code duplicated, block: B:86:0x018c  */
        /* JADX WARN: Code duplicated, block: B:89:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:90:0x01a6  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean zAreEqual;
            Triple tripleUTIfLNK0;
            boolean z10;
            String str;
            String str2;
            net.one97.paytm.passbook.v2.home.ui.MY3jR c1798MY3jR;
            Instrument second;
            String accRefId;
            Instrument second2;
            String str3;
            Instrument second3;
            String title;
            Info info;
            String action;
            Meta meta;
            Info info2;
            ArrayList arrayList;
            String str4;
            ArrayList arrayList2;
            net.one97.paytm.vipcashback.pps.utils.LNd998w awardScratchCardOnEventHelper;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z11 = PassbookHomeFragmentV2.this.getRequestId().length() > 0 && PassbookHomeFragmentV2.this.getScratchCardEnabled();
                if (z11) {
                    kotlinx.coroutines.H8UuVVi h8UuVVi = PassbookHomeFragmentV2.this.scratchGate;
                    if (h8UuVVi != null) {
                        IDClkQ0.MY3jR.eszJ2B0a(h8UuVVi, null, 1, null);
                    }
                    PassbookHomeFragmentV2.this.scratchCardStartTime = net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a();
                    net.one97.paytm.vipcashback.pps.utils.LNd998w awardScratchCardOnEventHelper2 = PassbookHomeFragmentV2.this.getAwardScratchCardOnEventHelper();
                    if (awardScratchCardOnEventHelper2 != null) {
                        awardScratchCardOnEventHelper2.rjljd6i("bal_enq", PassbookHomeFragmentV2.this.getRequestId(), "/uth_passbook_myaccounts", PassbookHomeFragmentV2.this.getScratchCardFetchDelayMs());
                    }
                    PassbookHomeFragmentV2.this.scratchGate = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);
                }
                if (z11) {
                    long scratchCardRequestTime = PassbookHomeFragmentV2.this.getScratchCardRequestTime();
                    MY3jR mY3jR = new MY3jR(PassbookHomeFragmentV2.this, null);
                    this.label = 1;
                    obj = PxxW8Q1.ivfTYNl(scratchCardRequestTime, mY3jR, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    zAreEqual = false;
                }
                if (zAreEqual) {
                    awardScratchCardOnEventHelper = PassbookHomeFragmentV2.this.getAwardScratchCardOnEventHelper();
                    if (awardScratchCardOnEventHelper != null) {
                        tripleUTIfLNK0 = awardScratchCardOnEventHelper.uTIfLNK0(PassbookHomeFragmentV2.this.getRequestId());
                    }
                    PassbookHomeFragmentV2.this.getPassbookAccountViewModel().xh7Miikf(false);
                    if (!zAreEqual) {
                        if (tripleUTIfLNK0 != null || (arrayList2 = (ArrayList) tripleUTIfLNK0.getSecond()) == null) {
                            str4 = null;
                        } else {
                            str4 = (String) arrayList2.get(0);
                        }
                        z10 = str4 == null && str4.length() != 0;
                    }
                    if (zAreEqual || tripleUTIfLNK0 == null || (arrayList = (ArrayList) tripleUTIfLNK0.getSecond()) == null || (str = (String) arrayList.get(0)) == null) {
                        str = "";
                    }
                    net.one97.paytm.passbook.v2.home.ui.MY3jR.N1vNRFSd n1vNRFSd = new net.one97.paytm.passbook.v2.home.ui.MY3jR.N1vNRFSd(z10, str, net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a());
                    str2 = this.$availableBalance;
                    if (str2 != null || str2.length() == 0) {
                        c1798MY3jR = net.one97.paytm.passbook.v2.home.ui.MY3jR.RFQ3AA8.eszJ2B0a;
                    } else {
                        Instrument second4 = this.$pair.getSecond();
                        if (net.one97.paytm.passbook.v2.util.JQAVH.rjljd6i((second4 == null || (info2 = second4.getInfo()) == null) ? null : info2.getAction())) {
                            String str5 = this.$availableBalance;
                            String str6 = this.$totalBalance;
                            if (str6 == null) {
                                str6 = "0";
                            }
                            c1798MY3jR = new net.one97.paytm.passbook.v2.home.ui.MY3jR.AAnYcst(str5, str6, n1vNRFSd, false, 8, null);
                        } else {
                            c1798MY3jR = new net.one97.paytm.passbook.v2.home.ui.MY3jR.C1798MY3jR(this.$availableBalance, n1vNRFSd, false, 4, null);
                        }
                    }
                    PassbookAccountsViewModel passbookAccountViewModel = PassbookHomeFragmentV2.this.getPassbookAccountViewModel();
                    second = this.$pair.getSecond();
                    if (second != null || (meta = second.getMeta()) == null) {
                        accRefId = null;
                    } else {
                        accRefId = meta.getAccRefId();
                    }
                    passbookAccountViewModel.rjEcYLh(accRefId, c1798MY3jR);
                    PassbookHomeFragmentV2 passbookHomeFragmentV2 = PassbookHomeFragmentV2.this;
                    second2 = this.$pair.getSecond();
                    if (second2 != null || (info = second2.getInfo()) == null || (action = info.getAction()) == null) {
                        str3 = "";
                    } else {
                        str3 = action;
                    }
                    String strValueOf = String.valueOf(this.$pair.getFirst());
                    second3 = this.$pair.getSecond();
                    if (second3 != null) {
                        title = second3.getTitle();
                    } else {
                        title = null;
                    }
                    UTHBaseFragment.sendPulseEvent$default(passbookHomeFragmentV2, str3, CollectionsKt.arrayListOf(strValueOf, title, "success", null, "carousel view"), null, 4, null);
                    return Unit.INSTANCE;
                }
                net.one97.paytm.passbook.utility.ZKBAd.eszJ2B0a.aXYSYCVY(net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a() - PassbookHomeFragmentV2.this.scratchCardStartTime, PassbookHomeFragmentV2.this.getScratchCardRequestTime());
                tripleUTIfLNK0 = null;
                PassbookHomeFragmentV2.this.getPassbookAccountViewModel().xh7Miikf(false);
                if (!zAreEqual) {
                    if (tripleUTIfLNK0 != null) {
                        str4 = null;
                    } else {
                        str4 = null;
                    }
                    if (str4 == null) {
                    }
                }
                if (zAreEqual) {
                    str = "";
                } else {
                    str = "";
                }
                net.one97.paytm.passbook.v2.home.ui.MY3jR.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.passbook.v2.home.ui.MY3jR.N1vNRFSd(z10, str, net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a());
                str2 = this.$availableBalance;
                if (str2 != null) {
                    c1798MY3jR = net.one97.paytm.passbook.v2.home.ui.MY3jR.RFQ3AA8.eszJ2B0a;
                } else {
                    c1798MY3jR = net.one97.paytm.passbook.v2.home.ui.MY3jR.RFQ3AA8.eszJ2B0a;
                }
                PassbookAccountsViewModel passbookAccountViewModel2 = PassbookHomeFragmentV2.this.getPassbookAccountViewModel();
                second = this.$pair.getSecond();
                if (second != null) {
                    accRefId = null;
                } else {
                    accRefId = null;
                }
                passbookAccountViewModel2.rjEcYLh(accRefId, c1798MY3jR);
                PassbookHomeFragmentV2 passbookHomeFragmentV3 = PassbookHomeFragmentV2.this;
                second2 = this.$pair.getSecond();
                if (second2 != null) {
                    str3 = "";
                } else {
                    str3 = "";
                }
                String strValueOf2 = String.valueOf(this.$pair.getFirst());
                second3 = this.$pair.getSecond();
                if (second3 != null) {
                    title = second3.getTitle();
                } else {
                    title = null;
                }
                UTHBaseFragment.sendPulseEvent$default(passbookHomeFragmentV3, str3, CollectionsKt.arrayListOf(strValueOf2, title, "success", null, "carousel view"), null, 4, null);
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            zAreEqual = Intrinsics.areEqual(obj, Boxing.boxBoolean(true));
            if (zAreEqual) {
                awardScratchCardOnEventHelper = PassbookHomeFragmentV2.this.getAwardScratchCardOnEventHelper();
                if (awardScratchCardOnEventHelper != null) {
                    tripleUTIfLNK0 = awardScratchCardOnEventHelper.uTIfLNK0(PassbookHomeFragmentV2.this.getRequestId());
                }
                PassbookHomeFragmentV2.this.getPassbookAccountViewModel().xh7Miikf(false);
                if (!zAreEqual) {
                    if (tripleUTIfLNK0 != null) {
                        str4 = null;
                    } else {
                        str4 = null;
                    }
                    if (str4 == null) {
                    }
                }
                if (zAreEqual) {
                    str = "";
                } else {
                    str = "";
                }
                net.one97.paytm.passbook.v2.home.ui.MY3jR.N1vNRFSd n1vNRFSd3 = new net.one97.paytm.passbook.v2.home.ui.MY3jR.N1vNRFSd(z10, str, net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a());
                str2 = this.$availableBalance;
                if (str2 != null) {
                    c1798MY3jR = net.one97.paytm.passbook.v2.home.ui.MY3jR.RFQ3AA8.eszJ2B0a;
                } else {
                    c1798MY3jR = net.one97.paytm.passbook.v2.home.ui.MY3jR.RFQ3AA8.eszJ2B0a;
                }
                PassbookAccountsViewModel passbookAccountViewModel3 = PassbookHomeFragmentV2.this.getPassbookAccountViewModel();
                second = this.$pair.getSecond();
                if (second != null) {
                    accRefId = null;
                } else {
                    accRefId = null;
                }
                passbookAccountViewModel3.rjEcYLh(accRefId, c1798MY3jR);
                PassbookHomeFragmentV2 passbookHomeFragmentV4 = PassbookHomeFragmentV2.this;
                second2 = this.$pair.getSecond();
                if (second2 != null) {
                    str3 = "";
                } else {
                    str3 = "";
                }
                String strValueOf3 = String.valueOf(this.$pair.getFirst());
                second3 = this.$pair.getSecond();
                if (second3 != null) {
                    title = second3.getTitle();
                } else {
                    title = null;
                }
                UTHBaseFragment.sendPulseEvent$default(passbookHomeFragmentV4, str3, CollectionsKt.arrayListOf(strValueOf3, title, "success", null, "carousel view"), null, 4, null);
                return Unit.INSTANCE;
            }
            net.one97.paytm.passbook.utility.ZKBAd.eszJ2B0a.aXYSYCVY(net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a() - PassbookHomeFragmentV2.this.scratchCardStartTime, PassbookHomeFragmentV2.this.getScratchCardRequestTime());
            tripleUTIfLNK0 = null;
            PassbookHomeFragmentV2.this.getPassbookAccountViewModel().xh7Miikf(false);
            if (!zAreEqual) {
                if (tripleUTIfLNK0 != null) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                if (str4 == null) {
                }
            }
            if (zAreEqual) {
                str = "";
            } else {
                str = "";
            }
            net.one97.paytm.passbook.v2.home.ui.MY3jR.N1vNRFSd n1vNRFSd4 = new net.one97.paytm.passbook.v2.home.ui.MY3jR.N1vNRFSd(z10, str, net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a());
            str2 = this.$availableBalance;
            if (str2 != null) {
                c1798MY3jR = net.one97.paytm.passbook.v2.home.ui.MY3jR.RFQ3AA8.eszJ2B0a;
            } else {
                c1798MY3jR = net.one97.paytm.passbook.v2.home.ui.MY3jR.RFQ3AA8.eszJ2B0a;
            }
            PassbookAccountsViewModel passbookAccountViewModel4 = PassbookHomeFragmentV2.this.getPassbookAccountViewModel();
            second = this.$pair.getSecond();
            if (second != null) {
                accRefId = null;
            } else {
                accRefId = null;
            }
            passbookAccountViewModel4.rjEcYLh(accRefId, c1798MY3jR);
            PassbookHomeFragmentV2 passbookHomeFragmentV5 = PassbookHomeFragmentV2.this;
            second2 = this.$pair.getSecond();
            if (second2 != null) {
                str3 = "";
            } else {
                str3 = "";
            }
            String strValueOf4 = String.valueOf(this.$pair.getFirst());
            second3 = this.$pair.getSecond();
            if (second3 != null) {
                title = second3.getTitle();
            } else {
                title = null;
            }
            UTHBaseFragment.sendPulseEvent$default(passbookHomeFragmentV5, str3, CollectionsKt.arrayListOf(strValueOf4, title, "success", null, "carousel view"), null, 4, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PassbookHomeFragmentV2 this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.ui.PassbookHomeFragmentV2$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1801MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ PassbookHomeFragmentV2 njNibPNp;

                public C1801MY3jR(PassbookHomeFragmentV2 passbookHomeFragmentV2) {
                    this.njNibPNp = passbookHomeFragmentV2;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(String str, Continuation continuation) {
                    this.njNibPNp.getPassbookAccountViewModel().yFlnvGrD(str);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PassbookHomeFragmentV2 passbookHomeFragmentV2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = passbookHomeFragmentV2;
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
                    kotlinx.coroutines.flow.CWlPQz9u cWlPQz9uJZtQfzH = this.this$0.getUthViewModel().jZtQfzH();
                    C1801MY3jR c1801MY3jR = new C1801MY3jR(this.this$0);
                    this.label = 1;
                    if (cWlPQz9uJZtQfzH.collect(c1801MY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassbookHomeFragmentV2.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PassbookHomeFragmentV2 passbookHomeFragmentV2 = PassbookHomeFragmentV2.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED;
                MY3jR mY3jR = new MY3jR(passbookHomeFragmentV2, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(passbookHomeFragmentV2, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $dragToHide;
        final /* synthetic */ Mg.U080F $item;
        final /* synthetic */ net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR $this_buildHideTxnBottomSheet;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(Mg.U080F u080f, Function0<Unit> function0, net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$item = u080f;
            this.$dragToHide = function0;
            this.$this_buildHideTxnBottomSheet = mY3jR;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR) {
            mY3jR.zDWsfFRp();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassbookHomeFragmentV2.this.new Lx1jI(this.$item, this.$dragToHide, this.$this_buildHideTxnBottomSheet, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException(jGfEYZZVjlBl.hWStGUlBesHp);
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PassbookHomeFragmentV2 passbookHomeFragmentV2 = PassbookHomeFragmentV2.this;
            Mg.U080F u080f = this.$item;
            Function0<Unit> function0 = this.$dragToHide;
            final net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR = this.$this_buildHideTxnBottomSheet;
            passbookHomeFragmentV2.hideTxn(u080f, function0, new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.CuakH3s9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PassbookHomeFragmentV2.Lx1jI.invokeSuspend$lambda$0(mY3jR);
                }
            });
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.ui.PassbookHomeFragmentV2$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PassbookHomeFragmentV2 eszJ2B0a(String str) {
            PassbookHomeFragmentV2 passbookHomeFragmentV2 = new PassbookHomeFragmentV2();
            Bundle bundle = new Bundle();
            bundle.putString("tooltip_enabled_feature", str);
            passbookHomeFragmentV2.setArguments(bundle);
            return passbookHomeFragmentV2;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PassbookHomeFragmentV2 this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.ui.PassbookHomeFragmentV2$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1802MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ PassbookHomeFragmentV2 njNibPNp;

                public C1802MY3jR(PassbookHomeFragmentV2 passbookHomeFragmentV2) {
                    this.njNibPNp = passbookHomeFragmentV2;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
                }

                public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                    if (z10) {
                        this.njNibPNp.isRefreshRequired = false;
                        this.njNibPNp.fetchAccounts();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PassbookHomeFragmentV2 passbookHomeFragmentV2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = passbookHomeFragmentV2;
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
                    kotlinx.coroutines.flow.Qq2TyU2J qq2TyU2JAXYSYCVY = net.one97.paytm.passbook.v2.util.H8UuVVi.eszJ2B0a.aXYSYCVY();
                    C1802MY3jR c1802MY3jR = new C1802MY3jR(this.this$0);
                    this.label = 1;
                    if (qq2TyU2JAXYSYCVY.collect(c1802MY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassbookHomeFragmentV2.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PassbookHomeFragmentV2 passbookHomeFragmentV2 = PassbookHomeFragmentV2.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED;
                MY3jR mY3jR = new MY3jR(passbookHomeFragmentV2, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(passbookHomeFragmentV2, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.KpPYc30.RFQ3AA8 invoke() {
            return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 implements com.paytm.eventflux.sdk.Lx1jI {
        @Override // com.paytm.eventflux.sdk.Lx1jI
        public String getSubscriberName() {
            return net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().name();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc {
        public RFQ3AA8() {
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void aXYSYCVY(String action, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(action, "action");
            UTHBaseFragment.sendPulseEvent$default(PassbookHomeFragmentV2.this, action, arrayList, null, 4, null);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void dUI84(String tag, int i10, long j10) throws UnsupportedEncodingException {
            Intrinsics.checkNotNullParameter(tag, "tag");
            FragmentActivity activity = PassbookHomeFragmentV2.this.getActivity();
            if (activity != null) {
                PassbookHomeFragmentV2 passbookHomeFragmentV2 = PassbookHomeFragmentV2.this;
                net.one97.paytm.passbook.utility.RNKsLmd rNKsLmd = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a;
                if (!rNKsLmd.rtsRj(activity) || tag.length() <= 0) {
                    return;
                }
                passbookHomeFragmentV2.sendPulseEvent("tag_clicked", CollectionsKt.arrayListOf(tag, String.valueOf(passbookHomeFragmentV2.getIsOldTransScroll())), "uth_passbook");
                rNKsLmd.pjLCAo(tag, j10, "pb_home", activity);
            }
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void eLbhX59K(String sourceTxnId, String tag) {
            Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (PassbookHomeFragmentV2.this.getUthViewModel().x7Pg0Y()) {
                PassbookHomeFragmentV2.this.refreshPageAfterTagUpdate();
            } else {
                PassbookHomeFragmentV2.this.getUthViewModel().mWpOmnr5(sourceTxnId, tag);
            }
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void eszJ2B0a(int i10, PaymentHistoryTransactionItems paymentHistoryTransactionItems, ArrayList arrayList) {
            if (i10 != PassbookHomeFragmentV2.this.dragPos) {
                PassbookHomeFragmentV2.this.dragPos = i10;
                PassbookHomeFragmentV2 passbookHomeFragmentV2 = PassbookHomeFragmentV2.this;
                UTHBaseFragment.sendPulseEvent$default(passbookHomeFragmentV2, "listing_swipe_initiated", CollectionsKt.arrayListOf(String.valueOf(passbookHomeFragmentV2.getIsOldTransScroll()), arrayList != null ? CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null) : null), null, 4, null);
            }
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public FragmentActivity getContainerActivity() {
            return PassbookHomeFragmentV2.this.getActivity();
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void ivfTYNl(PaymentHistoryTransactionItems item, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            PassbookHomeFragmentV2.this.navigateToUTHDetails(item);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void oZ7qYn(Mg.U080F item, int i10, Function0 dragToHide) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(dragToHide, "dragToHide");
            if (net.one97.paytm.passbook.v2.util.Lx1jI.eszJ2B0a.eLbhX59K()) {
                PassbookHomeFragmentV2.this.openErrorHideTxnBottomSheet(item, dragToHide);
            } else {
                PassbookHomeFragmentV2.this.openHideTxnBottomSheet(item, dragToHide);
            }
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void osx7Pl0E(Mg.U080F u080f) {
            UTHBaseFragment.removePaymentHistoryItem$default(PassbookHomeFragmentV2.this, null, 1, null);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public List rjljd6i() {
            return PassbookHomeFragmentV2.this.getSwipeItemsList();
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public String zDWsfFRp() {
            Bundle arguments = PassbookHomeFragmentV2.this.getArguments();
            if (arguments != null) {
                return arguments.getString("tooltip_enabled_feature");
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $startAnimation;
        int label;
        final /* synthetic */ PassbookHomeFragmentV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(boolean z10, PassbookHomeFragmentV2 passbookHomeFragmentV2, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$startAnimation = z10;
            this.this$0 = passbookHomeFragmentV2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new SFMiYa(this.$startAnimation, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.passbook.utility.LksRT6 lksRT6 = this.this$0.multiMediaPlayerManager;
            net.one97.paytm.passbook.utility.XR9Xco xR9Xco = net.one97.paytm.passbook.utility.XR9Xco.SECOND_PLAYER;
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public U080F(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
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
    public static final class VI3TfJlk extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.PNhZ1c invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $startAnimation;
        int label;
        final /* synthetic */ PassbookHomeFragmentV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(boolean z10, PassbookHomeFragmentV2 passbookHomeFragmentV2, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$startAnimation = z10;
            this.this$0 = passbookHomeFragmentV2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$startAnimation, this.this$0, continuation);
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PassbookHomeFragmentV2 this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.ui.PassbookHomeFragmentV2$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1803MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ PassbookHomeFragmentV2 njNibPNp;

                public C1803MY3jR(PassbookHomeFragmentV2 passbookHomeFragmentV2) {
                    this.njNibPNp = passbookHomeFragmentV2;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Unit unit, Continuation continuation) {
                    this.njNibPNp.scrollToTop();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PassbookHomeFragmentV2 passbookHomeFragmentV2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = passbookHomeFragmentV2;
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
                    kotlinx.coroutines.flow.Qq2TyU2J scrollToTopEvents = this.this$0.getPassbookAccountViewModel().getScrollToTopEvents();
                    C1803MY3jR c1803MY3jR = new C1803MY3jR(this.this$0);
                    this.label = 1;
                    if (scrollToTopEvents.collect(c1803MY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassbookHomeFragmentV2.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PassbookHomeFragmentV2 passbookHomeFragmentV2 = PassbookHomeFragmentV2.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(passbookHomeFragmentV2, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(passbookHomeFragmentV2, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void changeBgColor() {
        if (this.isScrollingInUTH) {
            ComposeView composeView = this.topWidget;
            if (composeView != null) {
                composeView.setVisibility(8);
                return;
            }
            return;
        }
        ComposeView composeView2 = this.topWidget;
        if (composeView2 != null) {
            composeView2.setVisibility(0);
        }
    }

    private final void changeStatusBar() {
        changeBgColor();
    }

    private final void changeStatusBarIconColor(boolean isLight) {
        Window window;
        View decorView;
        Window window2;
        View decorView2;
        WindowInsetsController windowInsetsController;
        try {
            if (Build.VERSION.SDK_INT < 30) {
                FragmentActivity activity = getActivity();
                if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                    return;
                }
                decorView.setSystemUiVisibility(isLight ? 8192 : 0);
                return;
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 == null || (window2 = activity2.getWindow()) == null || (decorView2 = window2.getDecorView()) == null || (windowInsetsController = decorView2.getWindowInsetsController()) == null) {
                return;
            }
            if (isLight) {
                windowInsetsController.setSystemBarsAppearance(8, 8);
            } else {
                windowInsetsController.setSystemBarsAppearance(0, 8);
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public static /* synthetic */ void changeStatusBarIconColor$default(PassbookHomeFragmentV2 passbookHomeFragmentV2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changeStatusBarIconColor");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        passbookHomeFragmentV2.changeStatusBarIconColor(z10);
    }

    private final void checkAndLogUserIdChange() {
        FragmentActivity activity = getActivity();
        if (activity == null || !GTMLoader.eszJ2B0a.ygu2r()) {
            return;
        }
        C6.AAnYcst aAnYcstEszJ2B0a = net.one97.paytm.passbook.utility.CWlPQz9u.eszJ2B0a.eszJ2B0a(activity);
        String strBsO5Vo = aAnYcstEszJ2B0a.bsO5Vo("pb_previous_user_id", null, true);
        FragmentActivity activity2 = getActivity();
        String strUTIfLNK0 = activity2 != null ? net.one97.paytm.passbook.utility.NUIvmoc.uTIfLNK0(activity2) : null;
        if (strBsO5Vo != null && !Intrinsics.areEqual(strBsO5Vo, strUTIfLNK0)) {
            net.one97.paytm.passbook.utility.Q5YIo.eszJ2B0a.eszJ2B0a(new net.one97.paytm.passbook.utility.Q5YIo.MY3jR("UTH_Others", "UserId_Mismatch_On_Login", strBsO5Vo, strUTIfLNK0 == null ? "UserID_Nil_New" : strUTIfLNK0, null, null, null, 112, null));
        }
        if (strUTIfLNK0 == null) {
            strUTIfLNK0 = "UserID_Nil_Existing";
        }
        aAnYcstEszJ2B0a.wtGiK9b("pb_previous_user_id", strUTIfLNK0, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View container_delegate$lambda$1(PassbookHomeFragmentV2 passbookHomeFragmentV2) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(passbookHomeFragmentV2.getActivity());
        if (layoutInflaterFrom != null) {
            return layoutInflaterFrom.inflate(net.one97.paytm.passbook.VI3TfJlk.menu_info_container_lyt, (ViewGroup) null, false);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchAccounts() {
        getPassbookAccountViewModel().nTsRtF9("home");
    }

    private final void firePulseEvents(String action, ArrayList<String> labels, String category) {
        net.one97.paytm.passbook.utility.CuakH3s9.eszJ2B0a.eszJ2B0a(getActivity(), category, action, labels, null, "/uth_passbook_myaccounts", (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public static /* synthetic */ void firePulseEvents$default(PassbookHomeFragmentV2 passbookHomeFragmentV2, String str, ArrayList arrayList, String str2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: firePulseEvents");
        }
        if ((i10 & 4) != 0) {
            str2 = passbookHomeFragmentV2.getCategoryForEvent();
        }
        passbookHomeFragmentV2.firePulseEvents(str, arrayList, str2);
    }

    private final String getCategoryForEvent() {
        return "uth_passbook";
    }

    private final View getContainer() {
        return (View) this.container.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PassbookAccountsViewModel getPassbookAccountViewModel() {
        return (PassbookAccountsViewModel) this.passbookAccountViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getScratchCardEnabled() {
        return ((Boolean) this.scratchCardEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getScratchCardFetchDelayMs() {
        return ((Number) this.scratchCardFetchDelayMs.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getScratchCardRequestTime() {
        return ((Number) this.scratchCardRequestTime.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> getSwipeItemsList() {
        return (List) this.swipeItemsList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUpiProfile$lambda$28$lambda$27(FragmentActivity fragmentActivity, final PassbookHomeFragmentV2 passbookHomeFragmentV2, net.one97.paytm.pluginupi.common.utils.GMtmhHQ avlResponse) {
        Intrinsics.checkNotNullParameter(avlResponse, "avlResponse");
        if ((avlResponse instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) && ((p023ak.MY3jR) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) avlResponse).eLbhX59K()).qLLw0g()) {
            net.one97.paytm.passbook.AAnYcst.eLbhX59K().eszJ2B0a(fragmentActivity, "/uth_passbook_myaccounts", new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.IMpOqqn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PassbookHomeFragmentV2.getUpiProfile$lambda$28$lambda$27$lambda$26(this.njNibPNp, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                }
            });
        } else {
            passbookHomeFragmentV2.getPassbookAccountViewModel().jG8vLKI(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUpiProfile$lambda$28$lambda$27$lambda$26(PassbookHomeFragmentV2 passbookHomeFragmentV2, net.one97.paytm.pluginupi.common.utils.GMtmhHQ profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        passbookHomeFragmentV2.getPassbookAccountViewModel().jG8vLKI(profile);
        return Unit.INSTANCE;
    }

    private final void initAwardScratchCard() {
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null || !getScratchCardEnabled()) {
            return;
        }
        net.one97.paytm.vipcashback.pps.utils.LNd998w lNd998w = new net.one97.paytm.vipcashback.pps.utils.LNd998w();
        this.awardScratchCardOnEventHelper = lNd998w;
        lNd998w.uYRSwDm(appCompatActivity, this);
    }

    private final void initObserveres() {
        getPassbookAccountViewModel().get_passbookIsAuthFailure().observe(getViewLifecycleOwner(), new U080F(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.LksRT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.initObserveres$lambda$14(this.njNibPNp, (Boolean) obj);
            }
        }));
        getUTHSharedViewModel().hdY4U1I().observe(getViewLifecycleOwner(), new U080F(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.RNKsLmd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.initObserveres$lambda$15(this.njNibPNp, (Unit) obj);
            }
        }));
        getPassbookAccountViewModel().get_refreshLater().observe(getViewLifecycleOwner(), new U080F(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.initObserveres$lambda$16(this.njNibPNp, (Boolean) obj);
            }
        }));
        getPassbookAccountViewModel().get_refreshOnError().observe(getViewLifecycleOwner(), new U080F(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.VX4rr
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.initObserveres$lambda$17(this.njNibPNp, (Boolean) obj);
            }
        }));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new LNd998w(null), 3, null);
        getPassbookAccountViewModel().get_fallbackToProfile().observe(getViewLifecycleOwner(), new U080F(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.ZnYtB8l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.initObserveres$lambda$18(this.njNibPNp, (Boolean) obj);
            }
        }));
        getPassbookAccountViewModel().get_loadingStateLiveData().observe(getViewLifecycleOwner(), new U080F(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.DrXCNOo9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.initObserveres$lambda$19(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserveres$lambda$14(PassbookHomeFragmentV2 passbookHomeFragmentV2, Boolean bool) {
        if (bool.booleanValue()) {
            passbookHomeFragmentV2.handleSessionTimeout();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserveres$lambda$15(PassbookHomeFragmentV2 passbookHomeFragmentV2, Unit unit) {
        passbookHomeFragmentV2.fetchAccounts();
        UTHBaseFragment.refreshData$default(passbookHomeFragmentV2, 0, false, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserveres$lambda$16(PassbookHomeFragmentV2 passbookHomeFragmentV2, Boolean bool) {
        passbookHomeFragmentV2.isRefreshRequired = bool.booleanValue();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserveres$lambda$17(PassbookHomeFragmentV2 passbookHomeFragmentV2, Boolean bool) {
        if (bool.booleanValue()) {
            passbookHomeFragmentV2.refreshUserAccountInstruments();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserveres$lambda$18(PassbookHomeFragmentV2 passbookHomeFragmentV2, Boolean bool) {
        if (bool.booleanValue()) {
            passbookHomeFragmentV2.getUpiProfile();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserveres$lambda$19(PassbookHomeFragmentV2 passbookHomeFragmentV2, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        passbookHomeFragmentV2.accountsLoadedState(bool.booleanValue());
        if (!bool.booleanValue()) {
            passbookHomeFragmentV2.pullToRefreshEndState();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initialiseCoinMediaPlayer() {
        String strRtsRj = GTMLoader.eszJ2B0a.rtsRj();
        this.coinAudioUrl = strRtsRj;
        if (strRtsRj.length() != 0 && p497q7.Lx1jI.yFlnvGrD(this.coinAudioUrl)) {
            Thread.currentThread().getName();
            this.multiMediaPlayerManager.oZ7qYn(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext(), net.one97.paytm.passbook.utility.XR9Xco.FIRST_PLAYER, this.coinAudioUrl, this.appendCoinFileFinder, new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.B7egvu
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PassbookHomeFragmentV2.initialiseCoinMediaPlayer$lambda$49();
                }
            }, new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.Db8eU7XV
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PassbookHomeFragmentV2.initialiseCoinMediaPlayer$lambda$50(this.njNibPNp, (net.one97.paytm.passbook.utility.Jg4Z0Io9) obj);
                }
            }, (64 & 64) != 0 ? new AudioAttributes.Builder().setContentType(2).setUsage(1) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseCoinMediaPlayer$lambda$49() {
        Thread.currentThread().getName();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseCoinMediaPlayer$lambda$50(PassbookHomeFragmentV2 passbookHomeFragmentV2, net.one97.paytm.passbook.utility.Jg4Z0Io9 errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        if (passbookHomeFragmentV2.retryCount > 0) {
            passbookHomeFragmentV2.getPassbookAccountViewModel().lRish(passbookHomeFragmentV2.coinAudioUrl, passbookHomeFragmentV2.appendCoinFileFinder);
        }
        passbookHomeFragmentV2.retryCount = -1;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initialiseHideMediaPlayer() {
        String strF4bPf = GTMLoader.eszJ2B0a.f4bPf();
        this.hideAudioUrl = strF4bPf;
        if (strF4bPf.length() != 0 && p497q7.Lx1jI.yFlnvGrD(this.hideAudioUrl)) {
            this.multiMediaPlayerManager.oZ7qYn(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext(), net.one97.paytm.passbook.utility.XR9Xco.SECOND_PLAYER, this.hideAudioUrl, this.appendHideFileFinder, new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.UjGBKKw
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.QChIE25g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PassbookHomeFragmentV2.initialiseHideMediaPlayer$lambda$52(this.njNibPNp, (net.one97.paytm.passbook.utility.Jg4Z0Io9) obj);
                }
            }, (64 & 64) != 0 ? new AudioAttributes.Builder().setContentType(2).setUsage(1) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseHideMediaPlayer$lambda$52(PassbookHomeFragmentV2 passbookHomeFragmentV2, net.one97.paytm.passbook.utility.Jg4Z0Io9 errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        net.one97.paytm.passbook.utility.O0DWnU.eszJ2B0a.aXYSYCVY(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext(), passbookHomeFragmentV2.appendHideFileFinder);
        passbookHomeFragmentV2.getPassbookAccountViewModel().lRish(passbookHomeFragmentV2.hideAudioUrl, passbookHomeFragmentV2.appendHideFileFinder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialiseViews$lambda$13(PassbookHomeFragmentV2 passbookHomeFragmentV2, float f10, float f11, float f12, AppBarLayout appBarLayout, int i10) {
        float fAbs = 1.0f - (Math.abs(i10) / RangesKt.coerceAtLeast(appBarLayout.getTotalScrollRange(), 1));
        TextView textView = passbookHomeFragmentV2.toolbarTitle;
        if (textView != null) {
            float f13 = ((f10 - 1.0f) * fAbs) + 1.0f;
            textView.setScaleX(f13);
            textView.setScaleY(f13);
            textView.setTranslationX(f11 * fAbs);
            textView.setTranslationY(f12 * fAbs);
        }
        passbookHomeFragmentV2.setPullToRefreshState(Math.abs(i10) == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isOneStepBioAuthRolloutEnabled() {
        return getRolloutManager().aXYSYCVY("OneStepBioAuth");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToUTHDetails(Mg.JmXmcSi item) {
        androidx.lifecycle.ZKBAd zKBAdXINpNt2d;
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (!net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity)) {
                showNoInternetError();
                return;
            }
            UTHBaseFragment.sendPulseEvent$default(this, "uth_detail_screen_clicked", null, null, 4, null);
            UTHViewModel uthViewModel = getUthViewModel();
            putIntentValuesAndStartTransactionDetailsV2Activity(item instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) item : null, activity, (uthViewModel == null || (zKBAdXINpNt2d = uthViewModel.xINpNt2d()) == null || (uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) zKBAdXINpNt2d.getValue()) == null) ? null : new Gson().toJson(handleMetadata(uthSearchFilterMetaDataModel)));
        }
    }

    private final void observeEvent() {
        getPassbookAccountViewModel().hOufK().observe(this, new U080F(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.Q5YIo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.observeEvent$lambda$31(this.njNibPNp, (Pair) obj);
            }
        }));
        getPassbookAccountViewModel().get_animateSound().observe(this, new U080F(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.RkdvoZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.observeEvent$lambda$32(this.njNibPNp, (Boolean) obj);
            }
        }));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new GU39Hcg(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new HicDZW(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeEvent$lambda$31(final PassbookHomeFragmentV2 passbookHomeFragmentV2, Pair pair) {
        final FragmentActivity activity = passbookHomeFragmentV2.getActivity();
        if (activity == null) {
            return Unit.INSTANCE;
        }
        final Instrument instrument = (Instrument) pair.getSecond();
        final W7Cnq5 w7Cnq5 = passbookHomeFragmentV2.new W7Cnq5(instrument, pair);
        Function1 function1 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.BgOcqi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.observeEvent$lambda$31$lambda$30(activity, instrument, w7Cnq5, passbookHomeFragmentV2, (p628ui.MY3jR) obj);
            }
        };
        if (!p628ui.AAnYcst.eszJ2B0a.eLbhX59K(instrument) || instrument == null) {
            function1.invoke(p628ui.MY3jR.zDWsfFRp.eszJ2B0a());
        } else {
            net.one97.paytm.passbook.utility.AXWzg4r.eszJ2B0a.rjljd6i();
            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().showCheckBalanceBioAuthActivation(activity, instrument, function1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeEvent$lambda$31$lambda$30(FragmentActivity fragmentActivity, Instrument instrument, W7Cnq5 w7Cnq5, final PassbookHomeFragmentV2 passbookHomeFragmentV2, p628ui.MY3jR completion) {
        Meta meta;
        String accRefId;
        Intrinsics.checkNotNullParameter(completion, "completion");
        String str = "";
        if (fragmentActivity.isFinishing() || !p628ui.AAnYcst.eszJ2B0a.zDWsfFRp(instrument, completion, new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.AliKj1I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.njNibPNp.isOneStepBioAuthRolloutEnabled());
            }
        })) {
            net.one97.paytm.passbook.passbookupiinteractor.MY3jR mY3jRELbhX59K = net.one97.paytm.passbook.AAnYcst.eLbhX59K();
            if (instrument != null && (meta = instrument.getMeta()) != null && (accRefId = meta.getAccRefId()) != null) {
                str = accRefId;
            }
            mY3jRELbhX59K.ivfTYNl(str, fragmentActivity, "/uth_passbook_myaccounts", w7Cnq5);
        } else {
            net.one97.paytm.passbook.passbookupiinteractor.MY3jR mY3jRELbhX59K2 = net.one97.paytm.passbook.AAnYcst.eLbhX59K();
            String strAXYSYCVY = completion.aXYSYCVY();
            String str2 = strAXYSYCVY == null ? "" : strAXYSYCVY;
            String strZDWsfFRp = completion.zDWsfFRp();
            String str3 = strZDWsfFRp == null ? "" : strZDWsfFRp;
            String strELbhX59K = completion.eLbhX59K();
            mY3jRELbhX59K2.eLbhX59K(str2, fragmentActivity, str3, strELbhX59K == null ? "" : strELbhX59K, null, "/uth_passbook_myaccounts", w7Cnq5);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeEvent$lambda$32(PassbookHomeFragmentV2 passbookHomeFragmentV2, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        passbookHomeFragmentV2.playCoinSound(bool.booleanValue());
        return Unit.INSTANCE;
    }

    private final boolean onBackgroundEventReceived() {
        getPassbookAccountViewModel().rFPiQv6();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCheckBalanceSuccess(Pair<Integer, Instrument> pair, String totalBalance, String availableBalance) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new JQAVH(availableBalance, pair, totalBalance, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openErrorBottomSheet(final p716xi.MY3jR errorBottomSheetData) {
        Exception exc;
        String title = null;
        if ((errorBottomSheetData != null ? errorBottomSheetData.aXYSYCVY() : null) == null) {
            return;
        }
        if (!isAdded()) {
            Ac.HicDZW.aXYSYCVY(6, "PBErrorBottomSheet", "Activity is finishing/destroyed");
            return;
        }
        try {
            String strValueOf = String.valueOf(errorBottomSheetData.ivfTYNl());
            Instrument instrumentZDWsfFRp = errorBottomSheetData.zDWsfFRp();
            if (instrumentZDWsfFRp != null) {
                try {
                    title = instrumentZDWsfFRp.getTitle();
                } catch (Exception e10) {
                    exc = e10;
                    Ac.HicDZW.aXYSYCVY(6, "PBErrorBottomSheet", "Error showing bottom sheet: " + exc.getMessage());
                    Ac.HicDZW.zDWsfFRp(exc);
                }
            }
            try {
                UTHBaseFragment.sendPulseEvent$default(this, "uth_passbook_check_balance_error_bs_visible", CollectionsKt.arrayListOf(strValueOf, title, errorBottomSheetData.eLbhX59K(), errorBottomSheetData.eszJ2B0a(), "carousel view"), null, 4, null);
                net.one97.paytm.passbook.v2.home.ui.AAnYcst.Companion companion = net.one97.paytm.passbook.v2.home.ui.AAnYcst.INSTANCE;
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                companion.eszJ2B0a(childFragmentManager, errorBottomSheetData.aXYSYCVY(), new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.ZTkvew3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PassbookHomeFragmentV2.openErrorBottomSheet$lambda$33(this.njNibPNp, errorBottomSheetData, (net.one97.paytm.passbook.common.compose.RFQ3AA8) obj);
                    }
                });
            } catch (Exception e11) {
                e = e11;
                exc = e;
                Ac.HicDZW.aXYSYCVY(6, "PBErrorBottomSheet", "Error showing bottom sheet: " + exc.getMessage());
                Ac.HicDZW.zDWsfFRp(exc);
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openErrorBottomSheet$lambda$33(PassbookHomeFragmentV2 passbookHomeFragmentV2, p716xi.MY3jR mY3jR, net.one97.paytm.passbook.common.compose.RFQ3AA8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof net.one97.paytm.passbook.common.compose.RFQ3AA8.AAnYcst) {
            net.one97.paytm.passbook.common.compose.RFQ3AA8.AAnYcst aAnYcst = (net.one97.paytm.passbook.common.compose.RFQ3AA8.AAnYcst) event;
            String strEszJ2B0a = aAnYcst.eszJ2B0a();
            if (strEszJ2B0a != null && strEszJ2B0a.length() > 0) {
                passbookHomeFragmentV2.fireDeeplink(aAnYcst.eszJ2B0a());
            }
            String strValueOf = String.valueOf(mY3jR.ivfTYNl());
            Instrument instrumentZDWsfFRp = mY3jR.zDWsfFRp();
            UTHBaseFragment.sendPulseEvent$default(passbookHomeFragmentV2, "uth_passbook_check_balance_error_bs_cta_clicked", CollectionsKt.arrayListOf(strValueOf, instrumentZDWsfFRp != null ? instrumentZDWsfFRp.getTitle() : null, mY3jR.eLbhX59K(), mY3jR.eszJ2B0a(), "carousel view"), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openErrorHideTxnBottomSheet(final Mg.U080F item, final Function0<Unit> dragToHide) {
        final net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR = new net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR();
        String string = getString(net.one97.paytm.passbook.Gyx10a.pb_hiding_this_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(net.one97.paytm.passbook.Gyx10a.pb_hiding_payment_msg);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        mY3jR.osx7Pl0E(string, string2);
        mY3jR.dUI84(true);
        mY3jR.aXYSYCVY(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.FsJiNjAN
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.openErrorHideTxnBottomSheet$lambda$23$lambda$22(this.njNibPNp, item, dragToHide, mY3jR, (net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg) obj);
            }
        });
        net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ rkdvoZEszJ2B0a = mY3jR.eszJ2B0a();
        if (rkdvoZEszJ2B0a != null) {
            rkdvoZEszJ2B0a.setCancelable(false);
        }
        if (rkdvoZEszJ2B0a != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            rkdvoZEszJ2B0a.show(childFragmentManager, "HideTxnBottomSheet");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openErrorHideTxnBottomSheet$lambda$23$lambda$22(PassbookHomeFragmentV2 passbookHomeFragmentV2, Mg.U080F u080f, Function0 function0, net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.AAnYcst) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(passbookHomeFragmentV2), null, null, passbookHomeFragmentV2.new Lx1jI(u080f, function0, mY3jR, null), 3, null);
        } else if (!Intrinsics.areEqual(action, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.MY3jR.eszJ2B0a)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openHideTxnBottomSheet(final Mg.U080F item, final Function0<Unit> dragToHide) {
        final net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR = new net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR();
        String string = getString(net.one97.paytm.passbook.Gyx10a.pb_title_hide_this_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(net.one97.paytm.passbook.Gyx10a.pb_hiding_payment_msg);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        mY3jR.osx7Pl0E(string, string2);
        mY3jR.aXYSYCVY(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.I1KGSb0S
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.openHideTxnBottomSheet$lambda$21$lambda$20(this.njNibPNp, item, dragToHide, mY3jR, (net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg) obj);
            }
        });
        net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ rkdvoZEszJ2B0a = mY3jR.eszJ2B0a();
        if (rkdvoZEszJ2B0a != null) {
            rkdvoZEszJ2B0a.setCancelable(false);
        }
        if (rkdvoZEszJ2B0a != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            rkdvoZEszJ2B0a.show(childFragmentManager, "HideTxnBottomSheet");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openHideTxnBottomSheet$lambda$21$lambda$20(PassbookHomeFragmentV2 passbookHomeFragmentV2, Mg.U080F u080f, Function0 function0, net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.AAnYcst) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(passbookHomeFragmentV2), null, null, passbookHomeFragmentV2.new Bv3FS(u080f, function0, mY3jR, null), 3, null);
        } else {
            if (!Intrinsics.areEqual(action, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.MY3jR.eszJ2B0a)) {
                throw new NoWhenBranchMatchedException();
            }
            passbookHomeFragmentV2.sendPulseEvent("hide_bottomsheet_action", CollectionsKt.arrayListOf("cancelled"), "uth_passbook");
        }
        return Unit.INSTANCE;
    }

    private final void passbookEventForOpenSource() {
        net.one97.paytm.passbook.utility.CuakH3s9.eszJ2B0a.eszJ2B0a(getActivity(), "Homepage", "Passbook_icon_clicked", CollectionsKt.arrayListOf(null, "Homepage"), null, "/passbook", (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    private final void playCoinSound(boolean startAnimation) {
        if (p477pi.HicDZW.eszJ2B0a.rjljd6i()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new VVpVRy(startAnimation, this, null), 3, null);
        }
    }

    private final void putIntentValuesAndStartTransactionDetailsV2Activity(PaymentHistoryTransactionItems paymentHistoryTransactionItems, FragmentActivity activity, String uthResponseString) {
        Intent intent = new Intent(activity, (Class<?>) TransactionDetailsV2Activity.class);
        TransactionDetailsV2Activity.INSTANCE.eszJ2B0a(paymentHistoryTransactionItems, intent, uthResponseString, "uth_listing");
        intent.putExtra(CJRConstants.PASS_IS_CACHE_CHECK_DETAIL_KEY, getUTHCacheEnabledState());
        startActivity(intent);
    }

    public static /* synthetic */ void putIntentValuesAndStartTransactionDetailsV2Activity$default(PassbookHomeFragmentV2 passbookHomeFragmentV2, PaymentHistoryTransactionItems paymentHistoryTransactionItems, FragmentActivity fragmentActivity, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: putIntentValuesAndStartTransactionDetailsV2Activity");
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        passbookHomeFragmentV2.putIntentValuesAndStartTransactionDetailsV2Activity(paymentHistoryTransactionItems, fragmentActivity, str);
    }

    private final void refreshUserAccountInstruments() {
        fetchAccounts();
        getUTHMetaData();
        UTHBaseFragment.fetchTransactionHistory$default(this, false, 0, 3, null);
    }

    private final void resetScratchCard() {
        net.one97.paytm.vipcashback.pps.utils.LNd998w lNd998w = this.awardScratchCardOnEventHelper;
        if (lNd998w != null) {
            lNd998w.jAM6dcNA();
        }
        initAwardScratchCard();
        getPassbookAccountViewModel().cSLNcU(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean scratchCardEnabled_delegate$lambda$2() {
        return GTMLoader.eszJ2B0a.pfHToxF();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long scratchCardFetchDelayMs_delegate$lambda$4() {
        return GTMLoader.eszJ2B0a.o2Yc6s8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long scratchCardRequestTime_delegate$lambda$3() {
        return GTMLoader.eszJ2B0a.cSo0B();
    }

    private final void setToolbarAnimations(View view) {
        LottieAnimationView lottieAnimationView;
        final LottieAnimationView lottieAnimationView2;
        View viewFindViewById = view.findViewById(net.one97.paytm.passbook.U080F.pb_toolbar);
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        if (gTMLoader.cNOKsX() && viewFindViewById != null && (lottieAnimationView2 = (LottieAnimationView) viewFindViewById.findViewById(net.one97.paytm.passbook.U080F.toolbar_animation)) != null) {
            lottieAnimationView2.postDelayed(new Runnable() { // from class: net.one97.paytm.passbook.v2.home.ui.ZQB7k
                @Override // java.lang.Runnable
                public final void run() {
                    PassbookHomeFragmentV2.setToolbarAnimations$lambda$45$lambda$44(lottieAnimationView2);
                }
            }, 300L);
            lottieAnimationView2.setRepeatCount(gTMLoader.hdY4U1I() - 1);
            net.one97.paytm.passbook.utility.NUIvmoc.m7KrVcu(lottieAnimationView2, GTMLoader.ydGaB1bU(gTMLoader, "passbook_UTHToolbarAnimationUrl_v2", null, 2, null));
        }
        if (!gTMLoader.rCZ0V() || viewFindViewById == null || (lottieAnimationView = (LottieAnimationView) viewFindViewById.findViewById(net.one97.paytm.passbook.U080F.toolbar_bg_anim)) == null) {
            return;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(lottieAnimationView, false, 1, null);
        net.one97.paytm.passbook.utility.NUIvmoc.m7KrVcu(lottieAnimationView, GTMLoader.ydGaB1bU(gTMLoader, "passbook_home_toolbar_bg_anim_url_v2", null, 2, null));
        if (gTMLoader.yFlnvGrD()) {
            net.one97.paytm.passbook.utility.NUIvmoc.zPJpxWz(lottieAnimationView, 0L, new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.AL02fFI
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PassbookHomeFragmentV2.setToolbarAnimations$lambda$47$lambda$46(this.njNibPNp);
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setToolbarAnimations$lambda$45$lambda$44(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.playAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setToolbarAnimations$lambda$47$lambda$46(PassbookHomeFragmentV2 passbookHomeFragmentV2) {
        passbookHomeFragmentV2.fireDeeplink(GTMLoader.eszJ2B0a.ajI4U());
        return Unit.INSTANCE;
    }

    private final void setTopIdentifierCounts() {
        if (GTMLoader.eszJ2B0a.zgyCN88q()) {
            getUthViewModel().aYNvW();
        }
    }

    private final void showNudge() {
        final ImageView imageView = this.toolbar3DotButton;
        if (imageView != null) {
            imageView.postDelayed(new Runnable() { // from class: net.one97.paytm.passbook.v2.home.ui.ECK8f
                @Override // java.lang.Runnable
                public final void run() {
                    PassbookHomeFragmentV2.showNudge$lambda$38$lambda$37(this.njNibPNp, imageView);
                }
            }, GTMLoader.eszJ2B0a.yRR2N());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNudge$lambda$38$lambda$37(final PassbookHomeFragmentV2 passbookHomeFragmentV2, ImageView imageView) {
        final View container;
        FragmentActivity activity = passbookHomeFragmentV2.getActivity();
        if (activity == null || (container = passbookHomeFragmentV2.getContainer()) == null) {
            return;
        }
        new Nc.VI3TfJlk.MY3jR(activity, container, imageView).osx7Pl0E(Nc.MY3jR.CENTER).dUI84(Nc.AAnYcst.CUSTOM_VIEW_FLOATING).qLLw0g(Nc.ECK8f.BOTTOM).aXYSYCVY(true).eLbhX59K(GTMLoader.eszJ2B0a.iqeJCB()).zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNeutralInverse, net.one97.paytm.passbook.Bv3FS.borderNeutralWeak).rjljd6i(new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.AfGFIA
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PassbookHomeFragmentV2.showNudge$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34(this.njNibPNp, container);
            }
        }).eszJ2B0a().bsO5Vo();
        p355lh.N1vNRFSd.eszJ2B0a.qLLw0g(lh.N1vNRFSd.MY3jR.ThreeDotMenu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showNudge$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34(PassbookHomeFragmentV2 passbookHomeFragmentV2, View view) {
        Object tag;
        firePulseEvents$default(passbookHomeFragmentV2, "uth_passbook_menu_info_animation_shown", CollectionsKt.arrayListOf((view == null || (tag = view.getTag()) == null) ? null : tag.toString(), null, null, null, "carousel view"), null, 4, null);
        return Unit.INSTANCE;
    }

    private final void subscribeForAppBackgroundEvent() {
        if (this.eventFluxJob == null) {
            this.eventFluxJob = com.paytm.eventflux.sdk.N1vNRFSd.jAM6dcNA(com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a, new O5Z56VT6(), EventType.APP_IN_BACKGROUND, null, new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.CWlPQz9u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(PassbookHomeFragmentV2.subscribeForAppBackgroundEvent$lambda$54(this.njNibPNp, (com.paytm.eventflux.sdk.MY3jR) obj));
                }
            }, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean subscribeForAppBackgroundEvent$lambda$54(PassbookHomeFragmentV2 passbookHomeFragmentV2, com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return passbookHomeFragmentV2.onBackgroundEventReceived();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List swipeItemsList_delegate$lambda$0() {
        return CollectionsKt.reversed(StringsKt.split$default((CharSequence) GTMLoader.eszJ2B0a.iH2Sq1o7(), new String[]{","}, false, 0, 6, (Object) null));
    }

    private final void toolbarSetup(View view) {
        ImageView imageView;
        View viewFindViewById = view.findViewById(net.one97.paytm.passbook.U080F.pb_toolbar);
        if (viewFindViewById != null && (imageView = (ImageView) viewFindViewById.findViewById(net.one97.paytm.passbook.U080F.back_btn)) != null) {
            if (isOpenedInHomeTab()) {
                imageView.setVisibility(8);
                View viewFindViewById2 = viewFindViewById.findViewById(net.one97.paytm.passbook.U080F.title_gap);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                }
            } else {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.v2.home.ui.UvR31Td
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        PassbookHomeFragmentV2.toolbarSetup$lambda$40$lambda$39(this.njNibPNp, view2);
                    }
                });
            }
        }
        this.toolbarTitle = viewFindViewById != null ? (AppCompatTextView) viewFindViewById.findViewById(net.one97.paytm.passbook.U080F.toolbar_title) : null;
        ImageView imageView2 = this.toolbarRightButton;
        if (imageView2 != null) {
            net.one97.paytm.passbook.utility.YcaGN.eszJ2B0a.aXYSYCVY(imageView2, net.one97.paytm.passbook.Bv3FS.iconPrimaryStrong);
        }
        if (GTMLoader.eszJ2B0a.cSLNcU()) {
            ImageView imageView3 = viewFindViewById != null ? (ImageView) viewFindViewById.findViewById(net.one97.paytm.passbook.U080F.toolbar_right_btn) : null;
            this.toolbarRightButton = imageView3;
            if (imageView3 != null) {
                imageView3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.v2.home.ui.O0DWnU
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.njNibPNp.launchSearch("uth_search_icon_clicked");
                    }
                });
            }
        }
        getPassbookAccountViewModel().get_topWidgetInstrument().observe(this, new U080F(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.QLaNltKD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.toolbarSetup$lambda$42(this.njNibPNp, (p658vi.RFQ3AA8) obj);
            }
        }));
        getPassbookAccountViewModel().get_scratchCardDetails().observe(this, new U080F(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.YcaGN
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookHomeFragmentV2.toolbarSetup$lambda$43(this.njNibPNp, (p716xi.RFQ3AA8) obj);
            }
        }));
        if (isOpenedInHomeTab()) {
            return;
        }
        setToolbarAnimations(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toolbarSetup$lambda$40$lambda$39(PassbookHomeFragmentV2 passbookHomeFragmentV2, View view) {
        androidx.activity.EY5bX onBackPressedDispatcher;
        FragmentActivity activity = passbookHomeFragmentV2.getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.q1ORKN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toolbarSetup$lambda$42(PassbookHomeFragmentV2 passbookHomeFragmentV2, p658vi.RFQ3AA8 rfq3aa8) {
        passbookHomeFragmentV2.updateTopWidgetContent();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toolbarSetup$lambda$43(PassbookHomeFragmentV2 passbookHomeFragmentV2, p716xi.RFQ3AA8 rfq3aa8) {
        passbookHomeFragmentV2.updateTopWidgetContent();
        return Unit.INSTANCE;
    }

    private final void updateTopWidgetContent() {
        if (this.topWidget == null) {
            View view = getView();
            this.topWidget = view != null ? (ComposeView) view.findViewById(net.one97.paytm.passbook.U080F.top_widget) : null;
        }
        Objects.toString(getPassbookAccountViewModel().get_scratchCardDetails().getValue());
        ComposeView composeView = this.topWidget;
        if (composeView != null) {
            composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1350499985, true, new AXWzg4r()));
        }
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public List<UthFilterValue> fetchAccountsInstrumentList() {
        return net.one97.paytm.passbook.v2.util.W7Cnq5.eszJ2B0a.aXYSYCVY(getPassbookAccountViewModel().m8rcW6());
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public void generateTooltipUI(List<Entry> filterList) {
        Context context;
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        if (filterList.isEmpty() || !p355lh.N1vNRFSd.eszJ2B0a.uYRSwDm(lh.N1vNRFSd.MY3jR.ThreeDotMenu)) {
            return;
        }
        View container = getContainer();
        LinearLayout linearLayout = container != null ? (LinearLayout) container.findViewById(net.one97.paytm.passbook.U080F.menuContainerLLyt) : null;
        View container2 = getContainer();
        TextView textView = container2 != null ? (TextView) container2.findViewById(net.one97.paytm.passbook.U080F.tvHeader) : null;
        if (textView != null) {
            textView.setText(getString(net.one97.paytm.passbook.Gyx10a.pb_menu_tooltip_header));
        }
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        ArrayList arrayList = new ArrayList();
        for (Entry entry : filterList) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
            View viewInflate = layoutInflaterFrom != null ? layoutInflaterFrom.inflate(net.one97.paytm.passbook.VI3TfJlk.menu_info_row_lyt, (ViewGroup) null, false) : null;
            AppCompatImageView appCompatImageView = viewInflate != null ? (AppCompatImageView) viewInflate.findViewById(net.one97.paytm.passbook.U080F.ivLogo) : null;
            AppCompatTextView appCompatTextView = viewInflate != null ? (AppCompatTextView) viewInflate.findViewById(net.one97.paytm.passbook.U080F.tvLabel) : null;
            if (appCompatImageView != null && (context = appCompatImageView.getContext()) != null) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), entry != null ? entry.getLogo() : null, null, 2, null), appCompatImageView, null, 2, null);
            }
            if (appCompatTextView != null) {
                appCompatTextView.setText(entry != null ? entry.getTitle() : null);
            }
            arrayList.add(String.valueOf(entry != null ? entry.getTitle() : null));
            if (linearLayout != null) {
                linearLayout.addView(viewInflate);
            }
        }
        View container3 = getContainer();
        if (container3 != null) {
            container3.setTag(CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null));
        }
        showNudge();
    }

    public final net.one97.paytm.vipcashback.pps.utils.LNd998w getAwardScratchCardOnEventHelper() {
        return this.awardScratchCardOnEventHelper;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getBackToTopState() {
        return true;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getGenericUTHState() {
        return true;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public androidx.lifecycle.ZKBAd getListForUpperWidget() {
        return getPassbookAccountViewModel().get_upperViewList();
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR getListenerFirstWidget() {
        return new AAnYcst();
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc getListenerItemViewHolder() {
        return new RFQ3AA8();
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public net.one97.paytm.passbook.uthlisting.ui.view.MY3jR getPassbookSourceScreen() {
        return net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final Bh.MY3jR getRolloutManager() {
        Bh.MY3jR mY3jR = this.rolloutManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rolloutManager");
        return null;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    /* JADX INFO: renamed from: getStickyHeaderToolbarRightButton, reason: from getter */
    public ImageView getToolbarRightButton() {
        return this.toolbarRightButton;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public View getStickyHeaderToolbarSettings() {
        return this.topWidget;
    }

    /* JADX INFO: renamed from: getTextForRootHeaderRecent, reason: collision with other method in class */
    public Void m1987getTextForRootHeaderRecent() {
        return null;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public Pair<Boolean, String> getTitleDataUTHSection() {
        return new Pair<>(Boolean.TRUE, getString(net.one97.paytm.passbook.Gyx10a.passbook_pass_payment_history));
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    /* JADX INFO: renamed from: getTitleOfToolbarForStickyHeader, reason: from getter */
    public TextView getToolbarTitle() {
        return this.toolbarTitle;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    /* JADX INFO: renamed from: getTitleUpperSection */
    public String getBankName() {
        return null;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getToNotShowFirstMonthLabelState() {
        return true;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public int getToolbarResourceId() {
        return net.one97.paytm.passbook.VI3TfJlk.layout_toolbar_home_v2;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public String getToolbarTitleDefault() {
        return getString(net.one97.paytm.passbook.Gyx10a.passbook_ac_bal_history);
    }

    public final String getTxnId() {
        return this.txnId;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getUTHCacheEnabledState() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.sMxPLer(activity);
        }
        return false;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getUTHFilterLogoEnabledState() {
        return false;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getUTHSearchBarEnabledState() {
        return true;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getUTHSearchBarFilterEnabledState() {
        return true;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getUTHSearchLogoEnabledState() {
        return false;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getUthFooterEnabledState() {
        return getPassbookAccountViewModel().ygu2r();
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public void initialiseViews(View view) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        getUthViewModel().xDFeab8G();
        this.layoutBg = view;
        setTopIdentifierCounts();
        boolean zOsx7Pl0E = net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.osx7Pl0E();
        if (!zOsx7Pl0E && (activity = getActivity()) != null) {
            int iDUI84 = net.one97.paytm.passbook.utility.UvR31Td.dUI84(activity, net.one97.paytm.passbook.Bv3FS.surface4);
            View view2 = this.layoutBg;
            if (view2 != null) {
                view2.setBackgroundColor(iDUI84);
            }
        }
        this.toolbar3DotButton = (ImageView) view.findViewById(net.one97.paytm.passbook.U080F.toolbar_3_dot_btn);
        TextView textView = (TextView) view.findViewById(net.one97.paytm.passbook.U080F.toolbar_title);
        if (textView != null) {
            textView.setText(getString(net.one97.paytm.passbook.Gyx10a.passbook_ac_bal_history));
        }
        changeStatusBarIconColor(!zOsx7Pl0E);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            int iDUI85 = net.one97.paytm.passbook.utility.UvR31Td.dUI84(activity2, net.one97.paytm.passbook.Bv3FS.surface4);
            View view3 = this.layoutBg;
            if (view3 != null) {
                view3.setBackgroundColor(iDUI85);
            }
            setCustomStatusBarColor(iDUI85);
        }
        changeStatusBar();
        toolbarSetup(view);
        passbookEventForOpenSource();
        initialiseCoinMediaPlayer();
        initialiseHideMediaPlayer();
        observeEvent();
        subscribeForAppBackgroundEvent();
        initAwardScratchCard();
        getPassbookAccountViewModel().roOlr(getCategoryForEvent());
        initObserveres();
        fetchAccounts();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new N1vNRFSd(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new XbU7b(null), 3, null);
        checkAndLogUserIdChange();
        float f10 = getResources().getDisplayMetrics().density;
        final float f11 = (-36.0f) * f10;
        final float f12 = f10 * 36.0f;
        TextView textView2 = this.toolbarTitle;
        final float f13 = 1.75f;
        if (textView2 != null) {
            textView2.setVisibility(0);
            textView2.setPivotX(0.0f);
            textView2.setPivotY(0.0f);
            textView2.setScaleX(1.75f);
            textView2.setScaleY(1.75f);
            textView2.setTranslationX(f11);
            textView2.setTranslationY(f12);
        }
        ((AppBarLayout) view.findViewById(net.one97.paytm.passbook.U080F.app_bar_layout)).zDWsfFRp(new AppBarLayout.N1vNRFSd() { // from class: net.one97.paytm.passbook.v2.home.ui.PGzD6265
            @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i10) {
                PassbookHomeFragmentV2.initialiseViews$lambda$13(this.njNibPNp, f13, f11, f12, appBarLayout, i10);
            }
        });
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean isChatEventEnabled() {
        return true;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean isSwipeEnabledInListing() {
        return true;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3) {
            fetchAccounts();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        if (!getUTHCacheEnabledState()) {
            p263ii.AAnYcst.aXYSYCVY(p263ii.AAnYcst.eszJ2B0a, p263ii.MY3jR.CACHE_FEATURE_DISABLED, false, getPassbookSourceScreen().name(), null, 10, null);
            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheDataExceptPPSDataFailureCases(true);
        }
        if (this.multiMediaPlayerManager.zPJpxWz()) {
            this.multiMediaPlayerManager.osx7Pl0E();
        }
        net.one97.paytm.vipcashback.pps.utils.LNd998w lNd998w = this.awardScratchCardOnEventHelper;
        if (lNd998w != null) {
            lNd998w.jAM6dcNA();
        }
        IDClkQ0 iDClkQ0 = this.eventFluxJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.isRefreshRequired) {
            fetchAccounts();
            this.isRefreshRequired = false;
        }
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public void passbookHeaderHandlerGeneric(int recScrollPosition, boolean isScrollingInUTH, boolean isSearchVisible, int dy) {
        super.passbookHeaderHandlerGeneric(recScrollPosition, isScrollingInUTH, isSearchVisible, dy);
        this.isScrollingInUTH = isScrollingInUTH;
        changeBgColor();
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public void playHideSound() {
        playHideSound(true);
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public void pullToRefreshStartState() {
        FragmentActivity activity = getActivity();
        if (activity != null && net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity)) {
            fetchAccounts();
            resetScratchCard();
        }
        super.pullToRefreshStartState();
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public void refreshOnValidChatEvent() {
        super.refreshOnValidChatEvent();
        getPassbookAccountViewModel().ywA25jds();
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.N1vNRFSd
    public void scratchCardUpdate(String txnId, boolean isScratchCardAvailable) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        if (isScratchCardAvailable && Intrinsics.areEqual(txnId, this.requestId)) {
            kotlinx.coroutines.H8UuVVi h8UuVVi = this.scratchGate;
            if (h8UuVVi != null) {
                h8UuVVi.uYRSwDm(Boolean.TRUE);
            }
            net.one97.paytm.vipcashback.pps.utils.LNd998w lNd998w = this.awardScratchCardOnEventHelper;
            String str = null;
            Triple tripleUTIfLNK0 = lNd998w != null ? lNd998w.uTIfLNK0(txnId) : null;
            int iIntValue = tripleUTIfLNK0 != null ? ((Number) tripleUTIfLNK0.getThird()).intValue() : 0;
            if (tripleUTIfLNK0 != null && (arrayList = (ArrayList) tripleUTIfLNK0.getSecond()) != null) {
                str = (String) arrayList.get(0);
            }
            net.one97.paytm.passbook.utility.ZKBAd zKBAd = net.one97.paytm.passbook.utility.ZKBAd.eszJ2B0a;
            boolean zNyeBEo = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.nyeBEo(String.valueOf(str));
            p716xi.RFQ3AA8 rfq3aa8 = (p716xi.RFQ3AA8) getPassbookAccountViewModel().get_scratchCardDetails().getValue();
            zKBAd.eszJ2B0a(iIntValue, zNyeBEo, rfq3aa8 != null ? rfq3aa8.eLbhX59K() : 0, net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a() - this.scratchCardStartTime);
            this.scratchCardStartTime = -1L;
            if (iIntValue <= 0 || str == null || str.length() == 0) {
                return;
            }
            getPassbookAccountViewModel().cSLNcU(new p716xi.RFQ3AA8(iIntValue, str));
        }
    }

    public final void setAwardScratchCardOnEventHelper(net.one97.paytm.vipcashback.pps.utils.LNd998w lNd998w) {
        this.awardScratchCardOnEventHelper = lNd998w;
    }

    public final void setRequestId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestId = str;
    }

    public final void setRolloutManager(Bh.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.rolloutManager = mY3jR;
    }

    public final void setTxnId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.txnId = str;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean showTxnTagInListing() {
        return true;
    }

    @Override // net.one97.paytm.vipcashback.pps.utils.N1vNRFSd
    public void updateScratchCardCountValue(int count) {
        getPassbookAccountViewModel().pOWyalWZ(count);
        net.one97.paytm.passbook.utility.ZKBAd.eszJ2B0a.eLbhX59K(count);
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    /* JADX INFO: renamed from: get3DotMenuBtn, reason: from getter */
    public ImageView getToolbar3DotButton() {
        return this.toolbar3DotButton;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public androidx.lifecycle.AfGFIA getPullToRefreshEnabledState() {
        return new androidx.lifecycle.AfGFIA(Boolean.TRUE);
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public androidx.lifecycle.AfGFIA getRightAnimationInSearchVisibleState() {
        return new androidx.lifecycle.AfGFIA(Boolean.valueOf(GTMLoader.eszJ2B0a.nMgzJAb()));
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public /* bridge */ /* synthetic */ String getTextForRootHeaderRecent() {
        return (String) m1987getTextForRootHeaderRecent();
    }

    public final void playHideSound(boolean startAnimation) {
        if (p477pi.HicDZW.eszJ2B0a.rjljd6i()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new SFMiYa(startAnimation, this, null), 3, null);
        }
    }

    private final void getUpiProfile() {
        final FragmentActivity activity = getActivity();
        if (activity != null) {
            net.one97.paytm.passbook.AAnYcst.eLbhX59K().aXYSYCVY(activity, vCeOCsg.DFsoS, "/uth_passbook_myaccounts", new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.TPlO3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PassbookHomeFragmentV2.getUpiProfile$lambda$28$lambda$27(activity, this, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements p506qh.MY3jR {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR
        public FragmentActivity rjljd6i() {
            return PassbookHomeFragmentV2.this.getActivity();
        }

        @Override // p506qh.MY3jR
        public void ivfTYNl() {
        }

        @Override // p506qh.MY3jR
        public void zDWsfFRp() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8 {
        public final /* synthetic */ Instrument aXYSYCVY;
        public final /* synthetic */ Pair eLbhX59K;

        public W7Cnq5(Instrument instrument, Pair pair) {
            this.aXYSYCVY = instrument;
            this.eLbhX59K = pair;
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void aXYSYCVY(String str, String str2, String accountType, String str3) {
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            PassbookHomeFragmentV2 passbookHomeFragmentV2 = PassbookHomeFragmentV2.this;
            if (str3 == null) {
                str3 = "";
            }
            passbookHomeFragmentV2.setRequestId(str3);
            PassbookHomeFragmentV2 passbookHomeFragmentV3 = PassbookHomeFragmentV2.this;
            Pair pair = this.eLbhX59K;
            Intrinsics.checkNotNull(pair);
            passbookHomeFragmentV3.onCheckBalanceSuccess(pair, str, str2);
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void eszJ2B0a(String str, String str2, Integer num) {
            String action;
            Info info;
            Meta meta;
            PassbookHomeFragmentV2.this.getPassbookAccountViewModel().xh7Miikf(false);
            if (Intrinsics.areEqual(str, "ERROR_BOTTOM_SHEET")) {
                PassbookHomeFragmentV2.this.getPassbookAccountViewModel().e6rmnLZn(str2, this.aXYSYCVY, (Integer) this.eLbhX59K.getFirst(), String.valueOf(num));
            }
            PassbookAccountsViewModel passbookAccountViewModel = PassbookHomeFragmentV2.this.getPassbookAccountViewModel();
            Instrument instrument = this.aXYSYCVY;
            passbookAccountViewModel.rjEcYLh((instrument == null || (meta = instrument.getMeta()) == null) ? null : meta.getAccRefId(), MY3jR.RFQ3AA8.eszJ2B0a);
            PassbookHomeFragmentV2 passbookHomeFragmentV2 = PassbookHomeFragmentV2.this;
            Instrument instrument2 = this.aXYSYCVY;
            if (instrument2 == null || (info = instrument2.getInfo()) == null || (action = info.getAction()) == null) {
                action = "";
            }
            String str3 = action;
            String strValueOf = String.valueOf(this.eLbhX59K.getFirst());
            Instrument instrument3 = this.aXYSYCVY;
            UTHBaseFragment.sendPulseEvent$default(passbookHomeFragmentV2, str3, CollectionsKt.arrayListOf(strValueOf, instrument3 != null ? instrument3.getTitle() : null, "PMS failure", String.valueOf(num), "carousel view"), null, 4, null);
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void onRequestStart() {
            Meta meta;
            PassbookHomeFragmentV2.this.getPassbookAccountViewModel().xh7Miikf(true);
            PassbookAccountsViewModel passbookAccountViewModel = PassbookHomeFragmentV2.this.getPassbookAccountViewModel();
            Instrument instrument = this.aXYSYCVY;
            passbookAccountViewModel.rjEcYLh((instrument == null || (meta = instrument.getMeta()) == null) ? null : meta.getAccRefId(), MY3jR.LNd998w.eszJ2B0a);
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void onRequestEnd() {
        }
    }
}
