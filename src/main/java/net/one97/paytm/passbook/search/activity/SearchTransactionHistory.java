package net.one97.paytm.passbook.search.activity;

import Fh.LksRT6;
import Hg.O5Z56VT6;
import Jg.SearchAutoCompleteListingApiParams;
import Jg.UthFilterValue;
import Jg.UthSearchFilterMetaDataModel;
import Mg.PaymentHistoryTransactionItems;
import Mj.UpiSinglePspBankAccount;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.compose.foundation.text.RkdvoZ;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.text.ECK8f;
import androidx.compose.ui.text.Kuh1mAB7;
import androidx.compose.ui.text.input.CWlPQz9u;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.design.element.BUkEd;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.beans.searchFilterV2.DateRange;
import net.one97.paytm.passbook.beans.searchFilterV2.FilterValidation;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;
import net.one97.paytm.passbook.config.DownloadStatementConfig;
import net.one97.paytm.passbook.receivemoney.ui.AXWzg4r;
import net.one97.paytm.passbook.search.SearchFilterMapHandler;
import net.one97.paytm.passbook.search.viewmodel.SearchTransactionHistoryViewModel;
import net.one97.paytm.passbook.upipassbook.UpiPassbookActivity;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.UvR31Td;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000î\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u008a\u00022\u00020\u00012\u00020\u0002:\u0002\u008b\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004JE\u0010\u0014\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0019\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u001f\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J!\u0010&\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010\u0004J\u0019\u0010.\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0005H\u0002¢\u0006\u0004\b0\u0010\u0004JK\u0010;\u001a\u00020\u00052\u0006\u00101\u001a\u00020\n2\f\u00104\u001a\b\u0012\u0004\u0012\u000203022\b\u00106\u001a\u0004\u0018\u0001052\u0006\u00107\u001a\u00020\u00122\n\b\u0002\u00109\u001a\u0004\u0018\u0001082\u0006\u0010:\u001a\u00020\u0012H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0005H\u0002¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0005H\u0002¢\u0006\u0004\b>\u0010\u0004JO\u0010E\u001a\u00020\u00052\"\u0010A\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0?j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`@2\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u0001022\b\b\u0002\u0010D\u001a\u00020\u0012H\u0002¢\u0006\u0004\bE\u0010FJ/\u0010M\u001a\u0004\u0018\u00010L2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G022\u0006\u0010I\u001a\u00020B2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bM\u0010NJ=\u0010S\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020\u00120Q2\u0006\u0010I\u001a\u00020B2\u0006\u0010O\u001a\u00020J2\b\u0010P\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bS\u0010TJ#\u0010X\u001a\u00020\n2\b\u0010V\u001a\u0004\u0018\u00010U2\b\u0010W\u001a\u0004\u0018\u00010UH\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020BH\u0002¢\u0006\u0004\b[\u0010\\J;\u0010^\u001a\u00020\u00052\"\u0010A\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0?j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`@2\u0006\u0010]\u001a\u00020BH\u0002¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u0005H\u0002¢\u0006\u0004\b`\u0010\u0004J\u000f\u0010a\u001a\u00020\u0005H\u0002¢\u0006\u0004\ba\u0010\u0004J\u000f\u0010b\u001a\u00020\u0005H\u0002¢\u0006\u0004\bb\u0010\u0004J\u000f\u0010c\u001a\u00020\u0005H\u0002¢\u0006\u0004\bc\u0010\u0004J\u0017\u0010e\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\nH\u0002¢\u0006\u0004\be\u0010/J\u0017\u0010f\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\nH\u0002¢\u0006\u0004\bf\u0010/J\u000f\u0010g\u001a\u00020\u0005H\u0002¢\u0006\u0004\bg\u0010\u0004J\u000f\u0010h\u001a\u00020\u0005H\u0002¢\u0006\u0004\bh\u0010\u0004J\u000f\u0010i\u001a\u00020\u0005H\u0002¢\u0006\u0004\bi\u0010\u0004J\u000f\u0010j\u001a\u00020\u0012H\u0002¢\u0006\u0004\bj\u0010kJ!\u0010n\u001a\u00020\u00052\u0006\u0010l\u001a\u0002052\b\b\u0002\u0010m\u001a\u00020\u0012H\u0002¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020\u00052\u0006\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\bp\u0010/J\u0017\u0010q\u001a\u00020\u00122\u0006\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\bq\u0010rJC\u0010u\u001a\u00020\u00052\u0006\u00101\u001a\u00020\n2\u0006\u00107\u001a\u00020\u00122\b\u0010s\u001a\u0004\u0018\u00010\n2\b\u00109\u001a\u0004\u0018\u0001082\u0006\u0010t\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u0012H\u0002¢\u0006\u0004\bu\u0010vJ\u001b\u0010w\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\bw\u0010xJ\u0019\u0010y\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020\u0005H\u0002¢\u0006\u0004\b{\u0010\u0004J\u0017\u0010~\u001a\u00020\u00052\u0006\u0010}\u001a\u00020|H\u0002¢\u0006\u0004\b~\u0010\u007fJ\u0012\u0010\u0080\u0001\u001a\u00020\rH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u000f\u0010\u0082\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0082\u0001\u0010kJ\u001e\u0010\u0085\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u0001H\u0014¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u000f\u0010\u0087\u0001\u001a\u00020\u0005¢\u0006\u0005\b\u0087\u0001\u0010\u0004J\u0013\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J<\u0010\u008f\u0001\u001a\u00020\u00052\u0007\u0010\u008b\u0001\u001a\u00020\n2!\u0010\u008e\u0001\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u008c\u0001j\r\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u0001`\u008d\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0019\u0010\u0092\u0001\u001a\u00020\u00052\u0007\u0010\u0091\u0001\u001a\u00020\u0012¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0011\u0010\u0095\u0001\u001a\u00020\u0005H\u0000¢\u0006\u0005\b\u0094\u0001\u0010\u0004J\u0011\u0010\u0096\u0001\u001a\u00020\u0005H\u0014¢\u0006\u0005\b\u0096\u0001\u0010\u0004JK\u0010\u0097\u0001\u001a\u00020\u00052\u0006\u00101\u001a\u00020\n2\b\b\u0002\u00107\u001a\u00020\u00122\b\u0010s\u001a\u0004\u0018\u00010\n2\n\b\u0002\u00109\u001a\u0004\u0018\u0001082\b\b\u0002\u0010t\u001a\u00020\u00122\b\b\u0002\u0010:\u001a\u00020\u0012¢\u0006\u0005\b\u0097\u0001\u0010vJ\u001c\u0010\u009a\u0001\u001a\u00020\u00052\b\u0010\u0099\u0001\u001a\u00030\u0098\u0001H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0011\u0010\u009c\u0001\u001a\u00020\u0005H\u0017¢\u0006\u0005\b\u009c\u0001\u0010\u0004J/\u0010 \u0001\u001a\u00020\u00052\u0007\u0010\u009d\u0001\u001a\u00020\r2\u0007\u0010\u009e\u0001\u001a\u00020\r2\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010$H\u0015¢\u0006\u0006\b \u0001\u0010¡\u0001J\u000f\u0010¢\u0001\u001a\u00020\u0005¢\u0006\u0005\b¢\u0001\u0010\u0004J\u0018\u0010£\u0001\u001a\n\u0012\u0004\u0012\u00020J\u0018\u000102¢\u0006\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010¦\u0001\u001a\u00030¥\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u001c\u0010¬\u0001\u001a\u0005\u0018\u00010«\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001c\u0010±\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010°\u0001R\u001c\u0010²\u0001\u001a\u0005\u0018\u00010«\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010\u00ad\u0001R,\u0010´\u0001\u001a\u0005\u0018\u00010³\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R,\u0010»\u0001\u001a\u0005\u0018\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001c\u0010Ä\u0001\u001a\u0005\u0018\u00010Ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R(\u0010Æ\u0001\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0005\bÈ\u0001\u0010k\"\u0006\bÉ\u0001\u0010\u0093\u0001R\u001a\u0010Ë\u0001\u001a\u00030Ê\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u001a\u0010Í\u0001\u001a\u00030Ê\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÍ\u0001\u0010Ì\u0001R\u001a\u0010Ï\u0001\u001a\u00030Î\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u001a\u0010Ñ\u0001\u001a\u00030Î\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÑ\u0001\u0010Ð\u0001R\u001c\u0010Ó\u0001\u001a\u0005\u0018\u00010Ò\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001a\u0010Õ\u0001\u001a\u00030«\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÕ\u0001\u0010\u00ad\u0001R\u001a\u0010×\u0001\u001a\u00030Ö\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u001a\u0010Ù\u0001\u001a\u00030¨\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÙ\u0001\u0010ª\u0001R\u001a\u0010Û\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u001a\u0010Þ\u0001\u001a\u00030Ý\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u001a\u0010à\u0001\u001a\u00030Î\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bà\u0001\u0010Ð\u0001R\u001a\u0010á\u0001\u001a\u00030Ö\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bá\u0001\u0010Ø\u0001R\u0018\u0010ã\u0001\u001a\u00030â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R*\u0010æ\u0001\u001a\u00030å\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0006\bê\u0001\u0010ë\u0001R*\u0010í\u0001\u001a\u00030ì\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bí\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001\"\u0006\bñ\u0001\u0010ò\u0001R*\u0010ô\u0001\u001a\u00030ó\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bô\u0001\u0010õ\u0001\u001a\u0006\bö\u0001\u0010÷\u0001\"\u0006\bø\u0001\u0010ù\u0001R \u0010þ\u0001\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bú\u0001\u0010û\u0001\u001a\u0006\bü\u0001\u0010ý\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R!\u0010\u0086\u0002\u001a\u00030\u0082\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0002\u0010û\u0001\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002R\u0019\u0010\u0087\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010Ç\u0001R\u0019\u0010\u0088\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010Ç\u0001R\u0019\u0010\u0089\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010Ç\u0001¨\u0006\u008e\u0002²\u0006\u000e\u0010\u008d\u0002\u001a\u00030\u008c\u00028\nX\u008a\u0084\u0002"}, d2 = {"Lnet/one97/paytm/passbook/search/activity/SearchTransactionHistory;", "Lnet/one97/paytm/passbook/base/BaseActivity;", "", "<init>", "()V", "", "initialiseViews", "setObserver", "observeSearchFilterMetaDataResponse", "observePassbookAccountErrorResponse", "", "message", "responseCode", "", "httpCode", "title", "LGh/MY3jR;", "errorType", "", "isRetryAble", "manageComposeView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILGh/MY3jR;Z)V", "initListUIHandler", "LJg/Bv3FS;", "it", "setDeeplinkQueryParamsAndFilterMap", "(LJg/Bv3FS;)V", "setupDefaultOptionsCompose", "optionId", "deeplink", "onDefaultSearchOptionClicked", "(Ljava/lang/String;Ljava/lang/String;)V", "setupSearchCompose", "observeSearchTextDebounce", "Lnet/one97/paytm/passbook/search/viewmodel/SearchTransactionHistoryViewModel;", "searchTransactionHistoryViewModel", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "fetchDataAndSetUi", "(Lnet/one97/paytm/passbook/search/viewmodel/SearchTransactionHistoryViewModel;Landroid/content/Intent;)V", "setFilterButtonVisibility", "fireDownloadIconVisibilityPulse", "handleSetHandlers", "handleSetTagHandler", "clearFilter", "searchedTag", "setSearchQueryTagText", "(Ljava/lang/String;)V", "handleSetSearchAutoSuggestionUIHandler", "queryString", "", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "dataList", "Lnet/one97/paytm/passbook/search/uiHandler/W7Cnq5;", "searchHistoryListUIHandler", "isFromAutoComplete", "LJg/XbU7b;", "listingApiParams", "fromAutoSuggest", "handleSearchParamForContactBookNumbers", "(Ljava/lang/String;Ljava/util/List;Lnet/one97/paytm/passbook/search/uiHandler/W7Cnq5;ZLJg/XbU7b;Z)V", "handleSetSearchListUIHandler", "handleSetSearchFilterMapHandler", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "params", "Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;", "filterList", "isFromToggle", "updateFilterParamsAndUpdateFilterUI", "(Ljava/util/HashMap;Ljava/util/List;Z)V", "LFh/MY3jR;", "currentList", "uthFilter", "LJg/Lx1jI;", "filterValue", "LFh/LNd998w;", "getPreviouslySelectedItem", "(Ljava/util/List;Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;LJg/Lx1jI;)LFh/LNd998w;", "uthFilterValue", "chipFilterData", "Lkotlin/Triple;", "LFh/XbU7b;", "getChipTitleTypeAndSelection", "(Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;LJg/Lx1jI;LFh/LNd998w;)Lkotlin/Triple;", "", "min", "max", "getFormattedAmount", "(Ljava/lang/Double;Ljava/lang/Double;)Ljava/lang/String;", "filterData", "isAmountFilterApplied", "(Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;)Z", Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE, "updateQuickFilterParamAndQuickFilterItem", "(Ljava/util/HashMap;Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;)V", "handleSetRecentSearchSuggestionsUI", "setListeners", "fireDownloadIconClickPulse", "openFilterBottomSheet", "text", "handleTextChange", "handleAutoSuggestionView", "clearSearch", "setAccessibilityDelegate", "setBackButtonAccessibilityDelegate", "isSearchParamEmpty", "()Z", "uiHandler", "autoSuggestShowFlag", "checkIfFilterParamEmpty", "(Lnet/one97/paytm/passbook/search/uiHandler/W7Cnq5;Z)V", "handleUIChanges", "shouldTriggerSearch", "(Ljava/lang/String;)Z", "phoneNumber", "isFromRecents", "triggerSearch", "(Ljava/lang/String;ZLjava/lang/String;LJg/XbU7b;ZZ)V", "getAccountFilters", "(LJg/Bv3FS;)LJg/Bv3FS;", "applyIntentDrivenUi", "(Landroid/content/Intent;)V", "applyHiddenSearchBarLayout", "LMg/GU39Hcg;", TooltipItemAddressModel.TYPE_ITEM, "finishWithSelectionResult", "(LMg/GU39Hcg;)V", "getStatusBarColor", "()I", "isSearchBarAndFilterVisible", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "deleteUthSearchListingPreferences", "Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/NUIvmoc;", "getItemViewHolderListener", "()Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/NUIvmoc;", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "sendEvent", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "enable", "showAccountShimmer", "(Z)V", "updateDefaultOptionsVisibility$passbook_release", "updateDefaultOptionsVisibility", "onDestroy", "triggerSearchRequest", "Landroidx/fragment/app/FragmentActivity;", "activity", "handleCloseKeyboard", "(Landroidx/fragment/app/FragmentActivity;)V", "onBackPressed", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "hideTransactionList", "fetchAccountsInstrumentList", "()Ljava/util/List;", "", "SEARCH_DEBOUNCE", "J", "Landroidx/appcompat/widget/AppCompatImageView;", "mIvSearchFilterIcon", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/view/View;", "mSearchView", "Landroid/view/View;", "Landroid/widget/ImageView;", "filterView", "Landroid/widget/ImageView;", "downloadView", "divider", "Lnet/one97/paytm/passbook/search/uiHandler/AAnYcst;", "mRecentSearchUIHandler", "Lnet/one97/paytm/passbook/search/uiHandler/AAnYcst;", "getMRecentSearchUIHandler", "()Lnet/one97/paytm/passbook/search/uiHandler/AAnYcst;", "setMRecentSearchUIHandler", "(Lnet/one97/paytm/passbook/search/uiHandler/AAnYcst;)V", "Lnet/one97/paytm/passbook/search/uiHandler/RFQ3AA8;", "mSearchAutoSuggestUIHandler", "Lnet/one97/paytm/passbook/search/uiHandler/RFQ3AA8;", "getMSearchAutoSuggestUIHandler", "()Lnet/one97/paytm/passbook/search/uiHandler/RFQ3AA8;", "setMSearchAutoSuggestUIHandler", "(Lnet/one97/paytm/passbook/search/uiHandler/RFQ3AA8;)V", "mSearchListUIHandler", "Lnet/one97/paytm/passbook/search/uiHandler/W7Cnq5;", "Lnet/one97/paytm/passbook/search/SearchFilterMapHandler;", "mSearchFilterMapHandler", "Lnet/one97/paytm/passbook/search/SearchFilterMapHandler;", "mIsFilterDeeplinkTriggered", "Z", "getMIsFilterDeeplinkTriggered", "setMIsFilterDeeplinkTriggered", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mRootView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mRootViewCL", "Landroidx/compose/ui/platform/ComposeView;", "searchComposeView", "Landroidx/compose/ui/platform/ComposeView;", "defaultOptionsComposeView", "Lnet/one97/paytm/design/element/PaytmTextView;", "tvTagTitle", "Lnet/one97/paytm/design/element/PaytmTextView;", "mSvCoverView", "Landroidx/recyclerview/widget/RecyclerView;", "mTransactionsRV", "Landroidx/recyclerview/widget/RecyclerView;", "imgBack", "Landroidx/appcompat/widget/AppCompatTextView;", "tvTitle", "Landroidx/appcompat/widget/AppCompatTextView;", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "mAccountShimmerLayout", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "errorComposeView", "chipRecyclerView", "LFh/LksRT6;", "chipFilterAdapter", "LFh/LksRT6;", "Lnet/one97/paytm/passbook/uthlisting/data/repo/MY3jR;", "historyRepository", "Lnet/one97/paytm/passbook/uthlisting/data/repo/MY3jR;", "getHistoryRepository", "()Lnet/one97/paytm/passbook/uthlisting/data/repo/MY3jR;", "setHistoryRepository", "(Lnet/one97/paytm/passbook/uthlisting/data/repo/MY3jR;)V", "Lnet/one97/paytm/passbook/uthlisting/data/repo/Bv3FS;", "uthMetadataRepository", "Lnet/one97/paytm/passbook/uthlisting/data/repo/Bv3FS;", "getUthMetadataRepository", "()Lnet/one97/paytm/passbook/uthlisting/data/repo/Bv3FS;", "setUthMetadataRepository", "(Lnet/one97/paytm/passbook/uthlisting/data/repo/Bv3FS;)V", "LBh/MY3jR;", "rolloutManager", "LBh/MY3jR;", "getRolloutManager", "()LBh/MY3jR;", "setRolloutManager", "(LBh/MY3jR;)V", "mSearchTransactionHistoryViewModel$delegate", "Lkotlin/Lazy;", "getMSearchTransactionHistoryViewModel", "()Lnet/one97/paytm/passbook/search/viewmodel/SearchTransactionHistoryViewModel;", "mSearchTransactionHistoryViewModel", "Lkotlinx/coroutines/QLaNltKD;", "scope", "Lkotlinx/coroutines/QLaNltKD;", "Lnet/one97/paytm/passbook/config/DownloadStatementConfig;", "downloadConfig$delegate", "getDownloadConfig", "()Lnet/one97/paytm/passbook/config/DownloadStatementConfig;", "downloadConfig", "isSelectionMode", "showSearchBarAndFilter", "areListenersSet", "Companion", "MY3jR", "Landroidx/compose/ui/text/input/CWlPQz9u;", "searchText", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@AndroidEntryPoint
public final class SearchTransactionHistory extends Hilt_SearchTransactionHistory {
    private static final String DateFilterInputFormat = "dd/MM/yyyy";
    private static final String DateFilterOutputFormat = "MMMM dd";
    public static final String EXTRA_PAGE_TITLE = "pageTitle";
    public static final String EXTRA_SELECTION_ENABLED = "selectionEnabled";
    public static final String EXTRA_SHOW_SEARCH = "showSearch";
    public static final String RESULT_EXTRA_PAYLOAD = "payload";
    public static final int SEARCH_REQUEST_CODE = 9001;
    private boolean areListenersSet;
    private RecyclerView chipRecyclerView;
    private ComposeView defaultOptionsComposeView;
    private View divider;
    private ImageView downloadView;
    private ComposeView errorComposeView;
    private ImageView filterView;
    public net.one97.paytm.passbook.uthlisting.data.repo.MY3jR historyRepository;
    private AppCompatImageView imgBack;
    private boolean isSelectionMode;
    private ShimmerFrameLayout mAccountShimmerLayout;
    private boolean mIsFilterDeeplinkTriggered;
    private AppCompatImageView mIvSearchFilterIcon;
    private net.one97.paytm.passbook.search.uiHandler.AAnYcst mRecentSearchUIHandler;
    private ConstraintLayout mRootView;
    private ConstraintLayout mRootViewCL;
    private net.one97.paytm.passbook.search.uiHandler.RFQ3AA8 mSearchAutoSuggestUIHandler;
    private SearchFilterMapHandler mSearchFilterMapHandler;
    private net.one97.paytm.passbook.search.uiHandler.W7Cnq5 mSearchListUIHandler;
    private View mSearchView;
    private View mSvCoverView;
    private RecyclerView mTransactionsRV;
    public Bh.MY3jR rolloutManager;
    private ComposeView searchComposeView;
    private PaytmTextView tvTagTitle;
    private AppCompatTextView tvTitle;
    public net.one97.paytm.passbook.uthlisting.data.repo.Bv3FS uthMetadataRepository;
    public static final int $stable = 8;
    private final long SEARCH_DEBOUNCE = 300;
    private final LksRT6 chipFilterAdapter = new LksRT6();

    /* JADX INFO: renamed from: mSearchTransactionHistoryViewModel$delegate, reason: from kotlin metadata */
    private final Lazy mSearchTransactionHistoryViewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(SearchTransactionHistoryViewModel.class), new Gyx10a(this), new VI3TfJlk(this), new NUIvmoc(null, this));
    private final QLaNltKD scope = YcaGN.eszJ2B0a(Q5YIo.eLbhX59K());

    /* JADX INFO: renamed from: downloadConfig$delegate, reason: from kotlin metadata */
    private final Lazy downloadConfig = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.search.activity.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SearchTransactionHistory.downloadConfig_delegate$lambda$0();
        }
    });
    private boolean showSearchBarAndFilter = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchTransactionHistory.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.search.uiHandler.AAnYcst mRecentSearchUIHandler = SearchTransactionHistory.this.getMRecentSearchUIHandler();
                if (mRecentSearchUIHandler != null) {
                    this.label = 1;
                    if (mRecentSearchUIHandler.rjljd6i(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public Bv3FS(Function1 function) {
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
    public static final class GU39Hcg implements Fh.RFQ3AA8 {
        public GU39Hcg() {
        }

        @Override // Fh.RFQ3AA8
        public void aXYSYCVY(Fh.LNd998w chipFilterData) {
            Object objM429constructorimpl;
            SearchFilterMapHandler searchFilterMapHandler;
            Intrinsics.checkNotNullParameter(chipFilterData, "chipFilterData");
            SearchTransactionHistory searchTransactionHistory = SearchTransactionHistory.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) searchTransactionHistory.getMSearchTransactionHistoryViewModel().rjEcYLh().getValue();
                List<UthFilter> filters = uthSearchFilterMetaDataModel != null ? uthSearchFilterMetaDataModel.getFilters() : null;
                List<UthFilter> list = filters;
                if (list != null && !list.isEmpty() && (searchFilterMapHandler = searchTransactionHistory.mSearchFilterMapHandler) != null) {
                    searchFilterMapHandler.f4bPf(chipFilterData, filters);
                }
                searchTransactionHistory.sendEvent("uth_filter_chip_removed", CollectionsKt.arrayListOf(chipFilterData.rjljd6i().getDisplayName(), chipFilterData.dUI84()));
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                thM432exceptionOrNullimpl.getMessage();
            }
        }

        @Override // Fh.RFQ3AA8
        public void eLbhX59K(Fh.LNd998w chipFilterData) {
            SearchFilterMapHandler searchFilterMapHandler;
            Intrinsics.checkNotNullParameter(chipFilterData, "chipFilterData");
            UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) SearchTransactionHistory.this.getMSearchTransactionHistoryViewModel().rjEcYLh().getValue();
            List<UthFilter> filters = uthSearchFilterMetaDataModel != null ? uthSearchFilterMetaDataModel.getFilters() : null;
            List<UthFilter> list = filters;
            if (list != null && !list.isEmpty() && (searchFilterMapHandler = SearchTransactionHistory.this.mSearchFilterMapHandler) != null) {
                searchFilterMapHandler.ydGaB1bU(chipFilterData, filters);
            }
            SearchTransactionHistory.this.sendEvent(chipFilterData.osx7Pl0E() ? "uth_filter_chip_selected" : "uth_filter_chip_deselected", CollectionsKt.arrayListOf(chipFilterData.rjljd6i().getDisplayName(), chipFilterData.dUI84()));
        }

        @Override // Fh.RFQ3AA8
        public void eszJ2B0a() {
            List<UthFilter> filters;
            SearchFilterMapHandler searchFilterMapHandler;
            UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) SearchTransactionHistory.this.getMSearchTransactionHistoryViewModel().rjEcYLh().getValue();
            if (uthSearchFilterMetaDataModel != null && (filters = uthSearchFilterMetaDataModel.getFilters()) != null && (searchFilterMapHandler = SearchTransactionHistory.this.mSearchFilterMapHandler) != null) {
                SearchFilterMapHandler.mK94T(searchFilterMapHandler, filters, false, false, 6, null);
            }
            SearchTransactionHistory.this.sendEvent("uth_filter_chip_all_cleared", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Function2 {
        public final /* synthetic */ p744yh.MY3jR njNibPNp;
        public final /* synthetic */ SearchTransactionHistory vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ p744yh.MY3jR njNibPNp;
            public final /* synthetic */ SearchTransactionHistory vo5p9AUA;

            public MY3jR(p744yh.MY3jR mY3jR, SearchTransactionHistory searchTransactionHistory) {
                this.njNibPNp = mY3jR;
                this.vo5p9AUA = searchTransactionHistory;
            }

            public static final Unit eLbhX59K(SearchTransactionHistory searchTransactionHistory) {
                if (GTMLoader.eszJ2B0a.xtQACAHT() || net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.rtsRj(searchTransactionHistory)) {
                    searchTransactionHistory.showAccountShimmer(true);
                    searchTransactionHistory.getMSearchTransactionHistoryViewModel().aJzbOa5L("/uth_search_filter");
                }
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-532336717, i10, -1, "net.one97.paytm.passbook.search.activity.SearchTransactionHistory.manageComposeView.<anonymous>.<anonymous> (SearchTransactionHistory.kt:401)");
                }
                p744yh.MY3jR mY3jR = this.njNibPNp;
                sFMiYa.rJCQt16(851693171);
                boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA);
                final SearchTransactionHistory searchTransactionHistory = this.vo5p9AUA;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.search.activity.JQAVH
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SearchTransactionHistory.HicDZW.MY3jR.eLbhX59K(searchTransactionHistory);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                AXWzg4r.osx7Pl0E(mY3jR, null, (Function0) objSgXstV, sFMiYa, 0, 2);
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

        public HicDZW(p744yh.MY3jR mY3jR, SearchTransactionHistory searchTransactionHistory) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = searchTransactionHistory;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(904727607, i10, -1, "net.one97.paytm.passbook.search.activity.SearchTransactionHistory.manageComposeView.<anonymous> (SearchTransactionHistory.kt:400)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-532336717, true, new MY3jR(this.njNibPNp, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 6);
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
    public static final class JQAVH implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.search.activity.SearchTransactionHistory$JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1755MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1755MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1755MY3jR c1755MY3jR;
                if (continuation instanceof C1755MY3jR) {
                    c1755MY3jR = (C1755MY3jR) continuation;
                    int i10 = c1755MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1755MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1755MY3jR = new C1755MY3jR(continuation);
                    }
                } else {
                    c1755MY3jR = new C1755MY3jR(continuation);
                }
                Object obj2 = c1755MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1755MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    String strOZ7qYn = ((CWlPQz9u) obj).oZ7qYn();
                    c1755MY3jR.label = 1;
                    if (jqavh.emit(strOZ7qYn, c1755MY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public JQAVH(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Lx1jI lx1jI = SearchTransactionHistory.this.new Lx1jI(continuation);
            lx1jI.L$0 = obj;
            return lx1jI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            net.one97.paytm.passbook.search.uiHandler.RFQ3AA8 mSearchAutoSuggestUIHandler = SearchTransactionHistory.this.getMSearchAutoSuggestUIHandler();
            if (mSearchAutoSuggestUIHandler != null) {
                mSearchAutoSuggestUIHandler.eszJ2B0a(str);
            }
            if (SearchTransactionHistory.this.shouldTriggerSearch(str)) {
                SearchTransactionHistory.triggerSearchRequest$default(SearchTransactionHistory.this, str, false, null, null, false, false, 58, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements net.one97.paytm.passbook.search.uiHandler.AAnYcst.MY3jR {
        public N1vNRFSd() {
        }

        @Override // net.one97.paytm.passbook.search.uiHandler.AAnYcst.MY3jR
        public void aXYSYCVY() {
            SearchTransactionHistory.this.updateDefaultOptionsVisibility$passbook_release();
        }

        @Override // net.one97.paytm.passbook.search.uiHandler.AAnYcst.MY3jR
        public void eszJ2B0a(String queryString, boolean z10, String str, String str2) {
            Intrinsics.checkNotNullParameter(queryString, "queryString");
            SearchTransactionHistory.this.getMSearchTransactionHistoryViewModel().vX83xAS8(new CWlPQz9u(queryString, ECK8f.eszJ2B0a(queryString.length()), (Kuh1mAB7) null, 4, (DefaultConstructorMarker) null));
            SearchTransactionHistory.this.handleTextChange(queryString);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(Function0 function0, ComponentActivity componentActivity) {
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
    public static final class RFQ3AA8 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((UthFilter) obj).getDisplayOrder(), ((UthFilter) obj2).getDisplayOrder());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ SearchTransactionHistory njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.search.activity.SearchTransactionHistory$SFMiYa$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1756MY3jR extends FunctionReferenceImpl implements Function2 {
                public C1756MY3jR(Object obj) {
                    super(2, obj, SearchTransactionHistory.class, "onDefaultSearchOptionClicked", "onDefaultSearchOptionClicked(Ljava/lang/String;Ljava/lang/String;)V", 0);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((String) obj, (String) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(String p10, String p11) {
                    Intrinsics.checkNotNullParameter(p10, "p0");
                    Intrinsics.checkNotNullParameter(p11, "p1");
                    ((SearchTransactionHistory) this.receiver).onDefaultSearchOptionClicked(p10, p11);
                }
            }

            public MY3jR(SearchTransactionHistory searchTransactionHistory) {
                this.njNibPNp = searchTransactionHistory;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1286925781, i10, -1, "net.one97.paytm.passbook.search.activity.SearchTransactionHistory.setupDefaultOptionsCompose.<anonymous>.<anonymous> (SearchTransactionHistory.kt:484)");
                }
                SearchTransactionHistory searchTransactionHistory = this.njNibPNp;
                sFMiYa.rJCQt16(940948703);
                boolean zANB31q = sFMiYa.aNB31q(searchTransactionHistory);
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new C1756MY3jR(searchTransactionHistory);
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                Hh.JQAVH.uTIfLNK0((Function2) ((KFunction) objSgXstV), null, sFMiYa, 0, 2);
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

        public SFMiYa() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-356071079, i10, -1, "net.one97.paytm.passbook.search.activity.SearchTransactionHistory.setupDefaultOptionsCompose.<anonymous> (SearchTransactionHistory.kt:483)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1286925781, true, new MY3jR(SearchTransactionHistory.this), sFMiYa, 54), sFMiYa, 6);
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
    public static final class U080F implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ SearchTransactionHistory njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.search.activity.SearchTransactionHistory$U080F$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1757MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ androidx.compose.ui.focus.LksRT6 $focusRequester;
                int label;
                final /* synthetic */ SearchTransactionHistory this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1757MY3jR(SearchTransactionHistory searchTransactionHistory, androidx.compose.ui.focus.LksRT6 lksRT6, Continuation<? super C1757MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = searchTransactionHistory;
                    this.$focusRequester = lksRT6;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1757MY3jR(this.this$0, this.$focusRequester, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object serializableExtra;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.getMIsFilterDeeplinkTriggered()) {
                        serializableExtra = this.this$0.getMSearchTransactionHistoryViewModel().getDeeplinkQueryParams();
                    } else {
                        Intent intent = this.this$0.getIntent();
                        serializableExtra = intent != null ? intent.getSerializableExtra(CJRConstants.PASS_FILTER_PARAM_KEY) : null;
                    }
                    if (serializableExtra == null) {
                        this.$focusRequester.dUI84();
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1757MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(SearchTransactionHistory searchTransactionHistory) {
                this.njNibPNp = searchTransactionHistory;
            }

            public static final Unit dUI84(SearchTransactionHistory searchTransactionHistory, CWlPQz9u newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                searchTransactionHistory.getMSearchTransactionHistoryViewModel().vX83xAS8(newValue);
                searchTransactionHistory.handleTextChange(newValue.oZ7qYn());
                return Unit.INSTANCE;
            }

            public static final CWlPQz9u ivfTYNl(QwG7ExJ qwG7ExJ) {
                return (CWlPQz9u) qwG7ExJ.getValue();
            }

            public static final Unit oZ7qYn(SearchTransactionHistory searchTransactionHistory) {
                searchTransactionHistory.clearSearch();
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(SearchTransactionHistory searchTransactionHistory, QwG7ExJ qwG7ExJ, androidx.compose.foundation.text.LksRT6 KeyboardActions) {
                Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
                if (ivfTYNl(qwG7ExJ).oZ7qYn().length() > 0) {
                    CuakH3s9.eszJ2B0a.eszJ2B0a(searchTransactionHistory, searchTransactionHistory.getMSearchTransactionHistoryViewModel().getPulseCategory(), "uth_search_triggered_keyboard", CollectionsKt.arrayListOf(ivfTYNl(qwG7ExJ).oZ7qYn()), null, "/uth_search_filter", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
                    if (net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.rtsRj(searchTransactionHistory)) {
                        SearchTransactionHistory.triggerSearchRequest$default(searchTransactionHistory, ivfTYNl(qwG7ExJ).oZ7qYn(), false, null, null, false, false, 58, null);
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-380986976, i10, -1, "net.one97.paytm.passbook.search.activity.SearchTransactionHistory.setupSearchCompose.<anonymous>.<anonymous> (SearchTransactionHistory.kt:518)");
                }
                sFMiYa.rJCQt16(-509864595);
                Object objSgXstV = sFMiYa.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new androidx.compose.ui.focus.LksRT6();
                    sFMiYa.z3luKc(objSgXstV);
                }
                androidx.compose.ui.focus.LksRT6 lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV;
                sFMiYa.uYRSwDm();
                final QwG7ExJ qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(this.njNibPNp.getMSearchTransactionHistoryViewModel().getSearchTextState(), null, sFMiYa, 0, 1);
                CWlPQz9u cWlPQz9uIvfTYNl = ivfTYNl(qwG7ExJAXYSYCVY);
                String string = this.njNibPNp.getString(net.one97.paytm.passbook.Gyx10a.passbook_search_here);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                BUkEd.AAnYcst aAnYcst = new BUkEd.AAnYcst(string);
                sFMiYa.rJCQt16(-509837130);
                boolean zMTWLV = sFMiYa.mTWLV(qwG7ExJAXYSYCVY) | sFMiYa.aNB31q(this.njNibPNp);
                final SearchTransactionHistory searchTransactionHistory = this.njNibPNp;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.search.activity.Lx1jI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SearchTransactionHistory.U080F.MY3jR.osx7Pl0E(searchTransactionHistory, qwG7ExJAXYSYCVY, (androidx.compose.foundation.text.LksRT6) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                RkdvoZ rkdvoZ = new RkdvoZ(null, null, null, null, (Function1) objSgXstV2, null, 47, null);
                sFMiYa.rJCQt16(-509855705);
                boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                final SearchTransactionHistory searchTransactionHistory2 = this.njNibPNp;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.search.activity.Bv3FS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SearchTransactionHistory.U080F.MY3jR.dUI84(searchTransactionHistory2, (CWlPQz9u) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                Function1 function1 = (Function1) objSgXstV3;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-509844653);
                boolean zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                final SearchTransactionHistory searchTransactionHistory3 = this.njNibPNp;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.passbook.search.activity.VVpVRy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SearchTransactionHistory.U080F.MY3jR.oZ7qYn(searchTransactionHistory3);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                sFMiYa.uYRSwDm();
                net.one97.paytm.design.v3.components.compose.Q5YIo.fk0tr(cWlPQz9uIvfTYNl, function1, null, aAnYcst, null, true, false, 0, 0, 0, null, lksRT6, (Function0) objSgXstV4, null, null, null, false, null, null, false, false, null, null, rkdvoZ, 0, null, false, 0L, null, false, sFMiYa, (BUkEd.AAnYcst.eLbhX59K << 9) | 196608, 48, 0, 1065347028);
                Unit unit = Unit.INSTANCE;
                sFMiYa.rJCQt16(-509801413);
                boolean zANB31q3 = sFMiYa.aNB31q(this.njNibPNp);
                SearchTransactionHistory searchTransactionHistory4 = this.njNibPNp;
                Object objSgXstV5 = sFMiYa.sgXstV();
                if (zANB31q3 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new C1757MY3jR(searchTransactionHistory4, lksRT6, null);
                    sFMiYa.z3luKc(objSgXstV5);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV5, sFMiYa, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public U080F() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1512192292, i10, -1, "net.one97.paytm.passbook.search.activity.SearchTransactionHistory.setupSearchCompose.<anonymous> (SearchTransactionHistory.kt:517)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-380986976, true, new MY3jR(SearchTransactionHistory.this), sFMiYa, 54), sFMiYa, 6);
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
    public static final class VI3TfJlk extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends View.AccessibilityDelegate {
        public VVpVRy() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, SearchTransactionHistory.this.getString(net.one97.paytm.passbook.Gyx10a.passbook_go_back)));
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
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<UthFilter> $uthFilterList;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ SearchFilterMapHandler $safeSearchFilterMapHandler;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(SearchFilterMapHandler searchFilterMapHandler, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$safeSearchFilterMapHandler = searchFilterMapHandler;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$safeSearchFilterMapHandler, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SearchFilterMapHandler searchFilterMapHandler = this.$safeSearchFilterMapHandler;
                return searchFilterMapHandler.fk0tr(searchFilterMapHandler.gA0EO(searchFilterMapHandler.bsO5Vo()));
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super HashMap<String, HashMap<String, ArrayList<String>>>> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(List<UthFilter> list, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$uthFilterList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchTransactionHistory.this.new W7Cnq5(this.$uthFilterList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SearchFilterMapHandler searchFilterMapHandler;
            List<UthFilter> list;
            SearchFilterMapHandler searchFilterMapHandler2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SearchFilterMapHandler searchFilterMapHandler3 = SearchTransactionHistory.this.mSearchFilterMapHandler;
                if (searchFilterMapHandler3 != null) {
                    List<UthFilter> list2 = this.$uthFilterList;
                    UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                    MY3jR mY3jR = new MY3jR(searchFilterMapHandler3, null);
                    this.L$0 = list2;
                    this.L$1 = searchFilterMapHandler3;
                    this.L$2 = searchFilterMapHandler3;
                    this.label = 1;
                    Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, mY3jR, this);
                    if (objDUI84 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    searchFilterMapHandler = searchFilterMapHandler3;
                    obj = objDUI84;
                    list = list2;
                    searchFilterMapHandler2 = searchFilterMapHandler;
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            searchFilterMapHandler = (SearchFilterMapHandler) this.L$2;
            searchFilterMapHandler2 = (SearchFilterMapHandler) this.L$1;
            list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            searchFilterMapHandler.sgXstV((HashMap) obj);
            SearchFilterMapHandler.q1ORKN(searchFilterMapHandler2, list, false, 2, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements SearchFilterMapHandler.MY3jR {
        public XbU7b() {
        }

        @Override // net.one97.paytm.passbook.search.SearchFilterMapHandler.MY3jR
        public void aXYSYCVY(HashMap map, List list, boolean z10) {
            SearchTransactionHistory searchTransactionHistory = SearchTransactionHistory.this;
            if (map == null) {
                map = new HashMap();
            }
            searchTransactionHistory.updateFilterParamsAndUpdateFilterUI(map, list, z10);
        }

        @Override // net.one97.paytm.passbook.search.SearchFilterMapHandler.MY3jR
        public void eszJ2B0a(HashMap params, List filterList, boolean z10) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(filterList, "filterList");
            SearchTransactionHistory.this.updateFilterParamsAndUpdateFilterUI(params, filterList, z10);
        }
    }

    private final void applyHiddenSearchBarLayout() {
        View view = this.mSearchView;
        if (view != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(view);
        }
        RecyclerView recyclerView = this.chipRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chipRecyclerView");
            recyclerView = null;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(recyclerView);
        View viewFindViewById = findViewById(net.one97.paytm.passbook.U080F.pleaseEnterThreeViewSearchV2);
        if (viewFindViewById != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(viewFindViewById);
        }
    }

    private final void applyIntentDrivenUi(Intent intent) {
        if (intent == null) {
            return;
        }
        this.isSelectionMode = intent.getBooleanExtra(EXTRA_SELECTION_ENABLED, false);
        this.showSearchBarAndFilter = intent.getBooleanExtra(EXTRA_SHOW_SEARCH, true);
        String stringExtra = intent.getStringExtra(EXTRA_PAGE_TITLE);
        AppCompatTextView appCompatTextView = null;
        String string = stringExtra != null ? StringsKt.trim((CharSequence) stringExtra).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() > 0) {
            AppCompatTextView appCompatTextView2 = this.tvTitle;
            if (appCompatTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            } else {
                appCompatTextView = appCompatTextView2;
            }
            appCompatTextView.setText(string);
        }
        if (this.showSearchBarAndFilter) {
            return;
        }
        applyHiddenSearchBarLayout();
    }

    private final void checkIfFilterParamEmpty(net.one97.paytm.passbook.search.uiHandler.W7Cnq5 uiHandler, boolean autoSuggestShowFlag) {
        if (uiHandler.sgXstV()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.scope, null, null, new AAnYcst(null), 3, null);
        } else {
            net.one97.paytm.passbook.search.uiHandler.W7Cnq5.sMxPLer(uiHandler, uiHandler.rJCQt16(), autoSuggestShowFlag, false, 4, null);
        }
    }

    public static /* synthetic */ void checkIfFilterParamEmpty$default(SearchTransactionHistory searchTransactionHistory, net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        searchTransactionHistory.checkIfFilterParamEmpty(w7Cnq5, z10);
    }

    private final void clearFilter() {
        List<UthFilter> filters;
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) getMSearchTransactionHistoryViewModel().rjEcYLh().getValue();
        if (uthSearchFilterMetaDataModel == null || (filters = uthSearchFilterMetaDataModel.getFilters()) == null) {
            return;
        }
        for (UthFilter uthFilter : filters) {
            List<UthFilterValue> values = uthFilter.getValues();
            if (values != null) {
                for (UthFilterValue uthFilterValue : values) {
                    uthFilterValue.setSelected(false);
                    uthFilterValue.setAmountValue(null);
                    FilterValidation validation = uthFilterValue.getValidation();
                    if (validation != null) {
                        validation.setShowError(false);
                    }
                }
            }
            uthFilter.setDateRange(null);
            uthFilter.setSelected(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearSearch() {
        String strLfkSI = getMSearchTransactionHistoryViewModel().lfkSI();
        if (strLfkSI.length() > 0) {
            getMSearchTransactionHistoryViewModel().vtWRdB6();
        }
        CuakH3s9.eszJ2B0a.eszJ2B0a(this, getMSearchTransactionHistoryViewModel().getPulseCategory(), "uth_search_text_cleared", CollectionsKt.arrayListOf(strLfkSI), null, "/uth_search_filter", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadStatementConfig downloadConfig_delegate$lambda$0() {
        return GTMLoader.eszJ2B0a.eImdmIyv();
    }

    private final void fetchDataAndSetUi(final SearchTransactionHistoryViewModel searchTransactionHistoryViewModel, Intent intent) {
        if (intent != null) {
            final String stringExtra = intent.getStringExtra("deeplinkQuery");
            net.one97.paytm.passbook.utility.NUIvmoc.gA0EO(stringExtra, new Function1() { // from class: net.one97.paytm.passbook.search.activity.N1vNRFSd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SearchTransactionHistory.fetchDataAndSetUi$lambda$10$lambda$9(searchTransactionHistoryViewModel, stringExtra, this, (String) obj);
                }
            }, null, 2, null);
            new Gson().fromJson(intent.getStringExtra(CJRConstants.PASS_UTH_METADATA_KEY), UthSearchFilterMetaDataModel.class);
            searchTransactionHistoryViewModel.bxY7oY(intent.getBooleanExtra(UpiPassbookActivity.EXTRA_IS_CC_UPI_PASSBOOK, false));
            String stringExtra2 = intent.getStringExtra(CJRConstants.PASS_UTH_SOURCE_SCREEN);
            if (stringExtra2 == null) {
                stringExtra2 = CJRConstants.PASS_UTH_SOURCE_SCREEN_PASSBOOK_LANDING;
            }
            searchTransactionHistoryViewModel.vvJ24K(stringExtra2);
            String stringExtra3 = intent.getStringExtra("uthUpiBankAccountPassbook");
            if (stringExtra3 != null && stringExtra3.length() != 0) {
                searchTransactionHistoryViewModel.qIyFhFZs((UpiSinglePspBankAccount) new Gson().fromJson(stringExtra3, UpiSinglePspBankAccount.class));
            }
            searchTransactionHistoryViewModel.ahGz5t(intent.getStringExtra("uthTransactionTagFilter"));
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
        } else if (!this.mIsFilterDeeplinkTriggered || !getShowSearchBarAndFilter()) {
            SearchTransactionHistoryViewModel.zqwV0(searchTransactionHistoryViewModel, false, false, this.mIsFilterDeeplinkTriggered, 3, null);
        } else {
            showAccountShimmer(true);
            searchTransactionHistoryViewModel.aJzbOa5L("/uth_search_filter");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchDataAndSetUi$lambda$10$lambda$9(SearchTransactionHistoryViewModel searchTransactionHistoryViewModel, String str, SearchTransactionHistory searchTransactionHistory, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        searchTransactionHistoryViewModel.p9kPGd(net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.sgCXktTD(str));
        searchTransactionHistory.mIsFilterDeeplinkTriggered = true;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishWithSelectionResult(PaymentHistoryTransactionItems item) {
        Intent intent = new Intent();
        intent.putExtra("payload", new Gson().toJson(O5Z56VT6.eszJ2B0a(item)));
        setResult(-1, intent);
        finish();
    }

    private final void fireDownloadIconClickPulse() {
        CuakH3s9.eszJ2B0a.eszJ2B0a(this, "uth_passbook", "uth_statement_icon_clicked", null, null, "/uth_search_filter", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    private final void fireDownloadIconVisibilityPulse() {
        CuakH3s9.eszJ2B0a.eszJ2B0a(this, "uth_passbook", "uth_statement_icon_visible", null, null, "/uth_search_filter", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    private final UthSearchFilterMetaDataModel getAccountFilters(UthSearchFilterMetaDataModel it2) {
        UthFilter uthFilter;
        List<UthFilter> filters;
        ArrayList arrayList;
        List<UthFilter> filters2;
        Object next;
        List<UthFilterValue> listFetchAccountsInstrumentList = GTMLoader.eszJ2B0a.rJZoEBN() ? fetchAccountsInstrumentList() : null;
        net.one97.paytm.passbook.v2.util.W7Cnq5 w7Cnq5 = net.one97.paytm.passbook.v2.util.W7Cnq5.eszJ2B0a;
        String string = getString(net.one97.paytm.passbook.Gyx10a.pb_payment_source);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        w7Cnq5.eLbhX59K(it2, listFetchAccountsInstrumentList, string);
        if (it2 == null || (filters2 = it2.getFilters()) == null) {
            uthFilter = null;
        } else {
            Iterator<T> it3 = filters2.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!Intrinsics.areEqual(((UthFilter) next).getRequestParam(), "date"));
            uthFilter = (UthFilter) next;
        }
        if (!GTMLoader.eszJ2B0a.jcL6PiUV() && uthFilter != null) {
            uthFilter.setActive(Boolean.FALSE);
        }
        if (it2 != null && (filters = it2.getFilters()) != null && !filters.isEmpty()) {
            List<UthFilter> filters3 = it2.getFilters();
            ArrayList arrayList2 = filters3 instanceof ArrayList ? (ArrayList) filters3 : null;
            if (arrayList2 != null) {
                arrayList = new ArrayList();
                for (Object obj : arrayList2) {
                    if (Intrinsics.areEqual(((UthFilter) obj).isActive(), Boolean.TRUE)) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            List<UthFilter> list = arrayList != null ? arrayList : null;
            if (list != null && list.size() > 1) {
                CollectionsKt.sortWith(list, new RFQ3AA8());
            }
            it2.setFilters(list);
        }
        return it2;
    }

    private final Triple<String, Fh.XbU7b, Boolean> getChipTitleTypeAndSelection(UthFilter uthFilter, UthFilterValue uthFilterValue, Fh.LNd998w chipFilterData) {
        String startDate;
        String endDate;
        UthFilterValue uthFilterValue2;
        Double amountValue;
        UthFilterValue uthFilterValue3;
        Double amountValue2;
        DateRange dateRangeELbhX59K = chipFilterData != null ? chipFilterData.eLbhX59K() : null;
        Double dIvfTYNl = chipFilterData != null ? chipFilterData.ivfTYNl() : null;
        Double dZDWsfFRp = chipFilterData != null ? chipFilterData.zDWsfFRp() : null;
        if (uthFilter.getDateRangeSelected() || dateRangeELbhX59K != null) {
            DateRange dateRange = uthFilter.getDateRange();
            if (dateRange == null || (startDate = dateRange.getStartDate()) == null) {
                startDate = dateRangeELbhX59K != null ? dateRangeELbhX59K.getStartDate() : null;
            }
            DateRange dateRange2 = uthFilter.getDateRange();
            if (dateRange2 == null || (endDate = dateRange2.getEndDate()) == null) {
                endDate = dateRangeELbhX59K != null ? dateRangeELbhX59K.getEndDate() : null;
            }
            return new Triple<>(p497q7.Lx1jI.akPTh9t(startDate, "dd/MM/yyyy", DateFilterOutputFormat, null, this) + " - " + p497q7.Lx1jI.akPTh9t(endDate, "dd/MM/yyyy", DateFilterOutputFormat, null, this), Fh.XbU7b.DATE_RANGE, Boolean.TRUE);
        }
        if (!isAmountFilterApplied(uthFilter) && (dIvfTYNl == null || dZDWsfFRp == null)) {
            return new Triple<>(uthFilterValue.getDisplayName(), Fh.XbU7b.OTHER, Boolean.valueOf(uthFilterValue.getSelected()));
        }
        List<UthFilterValue> values = uthFilter.getValues();
        if (values != null && (uthFilterValue3 = values.get(0)) != null && (amountValue2 = uthFilterValue3.getAmountValue()) != null) {
            dIvfTYNl = amountValue2;
        }
        List<UthFilterValue> values2 = uthFilter.getValues();
        if (values2 != null && (uthFilterValue2 = values2.get(1)) != null && (amountValue = uthFilterValue2.getAmountValue()) != null) {
            dZDWsfFRp = amountValue;
        }
        return new Triple<>(getFormattedAmount(dIvfTYNl, dZDWsfFRp), Fh.XbU7b.AMOUNT, Boolean.TRUE);
    }

    private final DownloadStatementConfig getDownloadConfig() {
        return (DownloadStatementConfig) this.downloadConfig.getValue();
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

    private final Fh.LNd998w getPreviouslySelectedItem(List<? extends Fh.MY3jR> currentList, UthFilter uthFilter, UthFilterValue filterValue) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (Object obj : currentList) {
            if (obj instanceof Fh.LNd998w) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            Fh.LNd998w lNd998w = (Fh.LNd998w) next;
            if (Intrinsics.areEqual(lNd998w.dUI84(), filterValue.getDisplayName()) || ((Intrinsics.areEqual(uthFilter.getRequestParam(), "amountRange") && Intrinsics.areEqual(uthFilter.getRequestParam(), lNd998w.rjljd6i().getRequestParam())) || (Intrinsics.areEqual(filterValue.getRequestParamValue(), "dateRange") && Intrinsics.areEqual(filterValue.getRequestParamValue(), lNd998w.zPJpxWz().getRequestParamValue())))) {
                return (Fh.LNd998w) next;
            }
        }
        next = null;
        return (Fh.LNd998w) next;
    }

    private final void handleAutoSuggestionView(String text) {
        net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5 = this.mSearchListUIHandler;
        if (w7Cnq5 != null) {
            w7Cnq5.ceTXybVl();
            text.length();
            if (text.length() != 0) {
                w7Cnq5.cn2fu(false);
                updateDefaultOptionsVisibility$passbook_release();
                return;
            }
            net.one97.paytm.passbook.search.uiHandler.RFQ3AA8 rfq3aa8 = this.mSearchAutoSuggestUIHandler;
            if (rfq3aa8 != null) {
                rfq3aa8.zDWsfFRp(false);
            }
            if (!w7Cnq5.ydGaB1bU()) {
                w7Cnq5.rjljd6i();
            }
            String tagSearchQuery = getMSearchTransactionHistoryViewModel().getTagSearchQuery();
            if (tagSearchQuery != null && tagSearchQuery.length() != 0) {
                w7Cnq5.oZ7qYn();
            }
            checkIfFilterParamEmpty(w7Cnq5, true);
            updateDefaultOptionsVisibility$passbook_release();
        }
    }

    public static /* synthetic */ void handleSearchParamForContactBookNumbers$default(SearchTransactionHistory searchTransactionHistory, String str, List list, net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5, boolean z10, SearchAutoCompleteListingApiParams searchAutoCompleteListingApiParams, boolean z11, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            searchAutoCompleteListingApiParams = null;
        }
        searchTransactionHistory.handleSearchParamForContactBookNumbers(str, list, w7Cnq5, z10, searchAutoCompleteListingApiParams, z11);
    }

    private final void handleSetHandlers() {
        handleSetRecentSearchSuggestionsUI();
        handleSetSearchFilterMapHandler();
        handleSetSearchListUIHandler();
        handleSetSearchAutoSuggestionUIHandler();
        handleSetTagHandler();
    }

    private final void handleSetRecentSearchSuggestionsUI() {
        Object serializableExtra;
        this.mRecentSearchUIHandler = new net.one97.paytm.passbook.search.uiHandler.AAnYcst(this, new N1vNRFSd());
        ConstraintLayout constraintLayout = null;
        if (this.mIsFilterDeeplinkTriggered) {
            serializableExtra = getMSearchTransactionHistoryViewModel().getDeeplinkQueryParams();
        } else {
            Intent intent = getIntent();
            serializableExtra = intent != null ? intent.getSerializableExtra(CJRConstants.PASS_FILTER_PARAM_KEY) : null;
        }
        net.one97.paytm.passbook.search.uiHandler.AAnYcst aAnYcst = this.mRecentSearchUIHandler;
        if (aAnYcst != null) {
            ConstraintLayout constraintLayout2 = this.mRootView;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            } else {
                constraintLayout = constraintLayout2;
            }
            aAnYcst.yxejkub(constraintLayout, serializableExtra == null && getMSearchTransactionHistoryViewModel().getSearchedTag() == null && this.showSearchBarAndFilter);
        }
    }

    private final void handleSetSearchAutoSuggestionUIHandler() {
        net.one97.paytm.passbook.search.uiHandler.RFQ3AA8 rfq3aa8 = new net.one97.paytm.passbook.search.uiHandler.RFQ3AA8(this);
        this.mSearchAutoSuggestUIHandler = rfq3aa8;
        ConstraintLayout constraintLayout = this.mRootView;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            constraintLayout = null;
        }
        rfq3aa8.aXYSYCVY(constraintLayout);
    }

    private final void handleSetSearchFilterMapHandler() {
        String stringExtra;
        ArrayList arrayList;
        List<UthFilter> filters;
        SearchFilterMapHandler searchFilterMapHandler;
        SearchFilterMapHandler searchFilterMapHandler2 = new SearchFilterMapHandler(getMSearchTransactionHistoryViewModel().getPulseCategory(), new XbU7b());
        this.mSearchFilterMapHandler = searchFilterMapHandler2;
        if (this.mIsFilterDeeplinkTriggered) {
            Map deeplinkFilterMap = getMSearchTransactionHistoryViewModel().getDeeplinkFilterMap();
            Intrinsics.checkNotNull(deeplinkFilterMap, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, java.util.HashMap<kotlin.String, java.util.ArrayList<kotlin.String?>?>>");
            stringExtra = searchFilterMapHandler2.gA0EO((HashMap) deeplinkFilterMap);
        } else {
            Intent intent = getIntent();
            stringExtra = intent != null ? intent.getStringExtra(CJRConstants.PASS_FILTER_MAP) : null;
        }
        if (stringExtra != null && stringExtra.length() != 0 && (searchFilterMapHandler = this.mSearchFilterMapHandler) != null) {
            searchFilterMapHandler.myMyVU(searchFilterMapHandler.fk0tr(stringExtra));
        }
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) getMSearchTransactionHistoryViewModel().rjEcYLh().getValue();
        if (uthSearchFilterMetaDataModel == null || (filters = uthSearchFilterMetaDataModel.getFilters()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : filters) {
                if (((UthFilter) obj).getSelected()) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.scope, null, null, new W7Cnq5(arrayList, null), 3, null);
    }

    private final void handleSetSearchListUIHandler() {
        Object serializableExtra;
        net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5;
        initListUIHandler();
        net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq6 = this.mSearchListUIHandler;
        if (w7Cnq6 != null) {
            ConstraintLayout constraintLayout = this.mRootView;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                constraintLayout = null;
            }
            w7Cnq6.f4bPf(constraintLayout);
        }
        try {
            if (this.mIsFilterDeeplinkTriggered) {
                serializableExtra = getMSearchTransactionHistoryViewModel().getDeeplinkQueryParams();
            } else {
                Intent intent = getIntent();
                serializableExtra = intent != null ? intent.getSerializableExtra(CJRConstants.PASS_FILTER_PARAM_KEY) : null;
            }
            HashMap map = serializableExtra instanceof HashMap ? (HashMap) serializableExtra : null;
            if (map == null || map.size() != 0 || (w7Cnq5 = this.mSearchListUIHandler) == null) {
                return;
            }
            net.one97.paytm.passbook.search.uiHandler.W7Cnq5.sMxPLer(w7Cnq5, map, false, false, 6, null);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    private final void handleSetTagHandler() {
        String searchedTag = getMSearchTransactionHistoryViewModel().getSearchedTag();
        if (searchedTag == null || searchedTag.length() == 0) {
            return;
        }
        clearFilter();
        View view = this.mSvCoverView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSvCoverView");
            view = null;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(view, false, 1, null);
        net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5 = this.mSearchListUIHandler;
        if (w7Cnq5 != null) {
            w7Cnq5.gbFHS2(true);
        }
        getMSearchTransactionHistoryViewModel().vOPeUOp(getMSearchTransactionHistoryViewModel().getSearchedTag());
        setSearchQueryTagText(getMSearchTransactionHistoryViewModel().getSearchedTag());
        View view3 = this.mSvCoverView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSvCoverView");
        } else {
            view2 = view3;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.search.activity.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                SearchTransactionHistory.handleSetTagHandler$lambda$12(this.njNibPNp, view4);
            }
        });
        net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq6 = this.mSearchListUIHandler;
        if (w7Cnq6 != null) {
            HashMap map = new HashMap();
            map.put("fromAutoComplete", "true");
            map.put(Item.KEY_TAG, String.valueOf(getMSearchTransactionHistoryViewModel().getSearchedTag()));
            net.one97.paytm.passbook.search.uiHandler.W7Cnq5.sMxPLer(w7Cnq6, map, false, false, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetTagHandler$lambda$12(SearchTransactionHistory searchTransactionHistory, View view) {
        View view2 = null;
        searchTransactionHistory.getMSearchTransactionHistoryViewModel().ahGz5t(null);
        searchTransactionHistory.clearFilter();
        View view3 = searchTransactionHistory.mSvCoverView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSvCoverView");
        } else {
            view2 = view3;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(view2);
        PaytmTextView paytmTextView = searchTransactionHistory.tvTagTitle;
        if (paytmTextView != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(paytmTextView);
        }
        searchTransactionHistory.clearSearch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleTextChange(String text) {
        handleAutoSuggestionView(text);
    }

    private final void handleUIChanges(String queryString) {
        if (shouldTriggerSearch(queryString)) {
            net.one97.paytm.passbook.search.uiHandler.RFQ3AA8 rfq3aa8 = this.mSearchAutoSuggestUIHandler;
            if (rfq3aa8 != null) {
                rfq3aa8.zDWsfFRp(false);
                return;
            }
            return;
        }
        net.one97.paytm.passbook.search.uiHandler.RFQ3AA8 rfq3aa9 = this.mSearchAutoSuggestUIHandler;
        if (rfq3aa9 != null) {
            rfq3aa9.eLbhX59K();
        }
    }

    private final void initListUIHandler() {
        if (this.mSearchListUIHandler == null) {
            this.mSearchListUIHandler = new net.one97.paytm.passbook.search.uiHandler.W7Cnq5(this);
        }
    }

    private final void initialiseViews() {
        this.mRootViewCL = (ConstraintLayout) findViewById(net.one97.paytm.passbook.U080F.rootViewCL);
        this.searchComposeView = (ComposeView) findViewById(net.one97.paytm.passbook.U080F.searchComposeView);
        this.defaultOptionsComposeView = (ComposeView) findViewById(net.one97.paytm.passbook.U080F.defaultOptionsComposeView);
        this.tvTagTitle = (PaytmTextView) findViewById(net.one97.paytm.passbook.U080F.tvTagTitle);
        this.mSvCoverView = findViewById(net.one97.paytm.passbook.U080F.svCoverView);
        this.mTransactionsRV = (RecyclerView) findViewById(net.one97.paytm.passbook.U080F.transactionsRV);
        this.imgBack = (AppCompatImageView) findViewById(net.one97.paytm.passbook.U080F.img_back);
        this.tvTitle = (AppCompatTextView) findViewById(net.one97.paytm.passbook.U080F.tvTitle);
        this.mAccountShimmerLayout = (ShimmerFrameLayout) findViewById(net.one97.paytm.passbook.U080F.accountShimmerLayout);
        this.errorComposeView = (ComposeView) findViewById(net.one97.paytm.passbook.U080F.errorComposeView);
        int i10 = net.one97.paytm.passbook.U080F.ivPaymentHistorySearchFilter;
        this.mIvSearchFilterIcon = (AppCompatImageView) findViewById(i10);
        this.mSearchView = findViewById(net.one97.paytm.passbook.U080F.searchView);
        this.filterView = (ImageView) findViewById(i10);
        this.downloadView = (ImageView) findViewById(net.one97.paytm.passbook.U080F.ivDownload);
        this.divider = findViewById(net.one97.paytm.passbook.U080F.dividerView);
        this.chipRecyclerView = (RecyclerView) findViewById(net.one97.paytm.passbook.U080F.rvFilterChip);
        ConstraintLayout constraintLayout = this.mRootViewCL;
        RecyclerView recyclerView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootViewCL");
            constraintLayout = null;
        }
        this.mRootView = constraintLayout;
        RecyclerView recyclerView2 = this.chipRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chipRecyclerView");
            recyclerView2 = null;
        }
        androidx.recyclerview.widget.HicDZW hicDZW = new androidx.recyclerview.widget.HicDZW();
        hicDZW.bsO5Vo(150L);
        hicDZW.sMxPLer(0L);
        hicDZW.eImdmIyv(200L);
        hicDZW.mK94T(100L);
        recyclerView2.setItemAnimator(hicDZW);
        RecyclerView recyclerView3 = this.chipRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chipRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(this.chipFilterAdapter);
        this.chipFilterAdapter.q1ORKN(new GU39Hcg());
        RecyclerView recyclerView4 = this.chipRecyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chipRecyclerView");
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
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

    private final boolean isSearchParamEmpty() {
        net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5 = this.mSearchListUIHandler;
        if (w7Cnq5 != null) {
            return w7Cnq5.ydGaB1bU();
        }
        return false;
    }

    private final void manageComposeView(String message, String responseCode, Integer httpCode, int title, Gh.MY3jR errorType, boolean isRetryAble) {
        p744yh.MY3jR mY3jR = new p744yh.MY3jR(message, isRetryAble, errorType, Integer.valueOf(errorType instanceof Gh.MY3jR.RFQ3AA8 ? net.one97.paytm.passbook.SFMiYa.no_network : net.one97.paytm.passbook.SFMiYa.placeholder_receive_money), Integer.valueOf(title), false, 0, 0, 192, null);
        ComposeView composeView = this.errorComposeView;
        ComposeView composeView2 = null;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
            composeView = null;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(composeView, false, 1, null);
        ComposeView composeView3 = this.errorComposeView;
        if (composeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
        } else {
            composeView2 = composeView3;
        }
        composeView2.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(904727607, true, new HicDZW(mY3jR, this)));
    }

    private final void observePassbookAccountErrorResponse() {
        getMSearchTransactionHistoryViewModel().mbqfW().observe(this, new Bv3FS(new Function1() { // from class: net.one97.paytm.passbook.search.activity.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchTransactionHistory.observePassbookAccountErrorResponse$lambda$3(this.njNibPNp, (p658vi.LNd998w) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observePassbookAccountErrorResponse$lambda$3(SearchTransactionHistory searchTransactionHistory, p658vi.LNd998w lNd998w) {
        searchTransactionHistory.showAccountShimmer(false);
        String string = lNd998w.aXYSYCVY() == -1 ? searchTransactionHistory.getString(net.one97.paytm.passbook.Gyx10a.passbook_search_filter_network_error_msg) : searchTransactionHistory.getString(net.one97.paytm.passbook.Gyx10a.passbook_payment_history_list_default_failure_msg);
        Intrinsics.checkNotNull(string);
        searchTransactionHistory.manageComposeView(string, null, null, net.one97.paytm.passbook.Gyx10a.pb_error_title, Gh.MY3jR.C0062MY3jR.eszJ2B0a, true);
        if (!searchTransactionHistory.areListenersSet) {
            searchTransactionHistory.areListenersSet = true;
            searchTransactionHistory.handleSetHandlers();
            searchTransactionHistory.setListeners();
            searchTransactionHistory.setFilterButtonVisibility();
        }
        return Unit.INSTANCE;
    }

    private final void observeSearchFilterMetaDataResponse() {
        getMSearchTransactionHistoryViewModel().rjEcYLh().observe(this, new Bv3FS(new Function1() { // from class: net.one97.paytm.passbook.search.activity.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchTransactionHistory.observeSearchFilterMetaDataResponse$lambda$2(this.njNibPNp, (UthSearchFilterMetaDataModel) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeSearchFilterMetaDataResponse$lambda$2(SearchTransactionHistory searchTransactionHistory, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel) {
        if (searchTransactionHistory.mIsFilterDeeplinkTriggered) {
            searchTransactionHistory.showAccountShimmer(false);
            searchTransactionHistory.setDeeplinkQueryParamsAndFilterMap(searchTransactionHistory.getAccountFilters(uthSearchFilterMetaDataModel));
        }
        if (searchTransactionHistory.areListenersSet) {
            searchTransactionHistory.handleSetSearchFilterMapHandler();
            searchTransactionHistory.setFilterButtonVisibility();
        } else {
            searchTransactionHistory.areListenersSet = true;
            searchTransactionHistory.handleSetHandlers();
            searchTransactionHistory.setListeners();
            searchTransactionHistory.setFilterButtonVisibility();
        }
        return Unit.INSTANCE;
    }

    private final void observeSearchTextDebounce() {
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.rJCQt16(kotlinx.coroutines.flow.Lx1jI.yxejkub(new JQAVH(getMSearchTransactionHistoryViewModel().getSearchTextState()), this.SEARCH_DEBOUNCE)), new Lx1jI(null)), IMpOqqn.eszJ2B0a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDefaultSearchOptionClicked(String optionId, String deeplink) {
        sendEvent("uth_search_default_option_clicked", CollectionsKt.arrayListOf(optionId));
        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().fireDeeplink(deeplink, this);
    }

    private final void openFilterBottomSheet() {
        List<UthFilter> filters;
        net.one97.paytm.passbook.utility.Lx1jI.eszJ2B0a.aXYSYCVY(this);
        CuakH3s9.eszJ2B0a.eszJ2B0a(this, getMSearchTransactionHistoryViewModel().getPulseCategory(), "uth_filtericon_clicked", null, null, "/uth_search_filter", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
        if (GTMLoader.eszJ2B0a.xtQACAHT() || net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.rtsRj(this)) {
            UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) getMSearchTransactionHistoryViewModel().rjEcYLh().getValue();
            net.one97.paytm.passbook.search.fragment.XbU7b xbU7bAXYSYCVY = (uthSearchFilterMetaDataModel == null || (filters = uthSearchFilterMetaDataModel.getFilters()) == null) ? null : net.one97.paytm.passbook.search.fragment.XbU7b.Companion.aXYSYCVY(net.one97.paytm.passbook.search.fragment.XbU7b.INSTANCE, filters, false, false, 6, null);
            if (xbU7bAXYSYCVY != null) {
                xbU7bAXYSYCVY.wfoNLtWI(this.mSearchFilterMapHandler);
            }
            if (xbU7bAXYSYCVY != null) {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                xbU7bAXYSYCVY.show(supportFragmentManager, xbU7bAXYSYCVY.getTag());
            }
        }
    }

    private final void setAccessibilityDelegate() {
        setBackButtonAccessibilityDelegate();
    }

    private final void setBackButtonAccessibilityDelegate() {
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(net.one97.paytm.passbook.U080F.ivClose);
        if (appCompatImageView != null) {
            appCompatImageView.setAccessibilityDelegate(new VVpVRy());
        }
    }

    private final void setDeeplinkQueryParamsAndFilterMap(UthSearchFilterMetaDataModel it2) {
        List listEmptyList;
        List<UthFilter> filters;
        Map deeplinkQueryParams = getMSearchTransactionHistoryViewModel().getDeeplinkQueryParams();
        Iterator it3 = deeplinkQueryParams.entrySet().iterator();
        if (it2 == null || (filters = it2.getFilters()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = new ArrayList();
            Iterator<T> it4 = filters.iterator();
            while (it4.hasNext()) {
                String requestParam = ((UthFilter) it4.next()).getRequestParam();
                if (requestParam != null) {
                    listEmptyList.add(requestParam);
                }
            }
        }
        if (deeplinkQueryParams.containsKey(p497q7.SFMiYa.INTENT_QUERY)) {
            String str = (String) deeplinkQueryParams.get(p497q7.SFMiYa.INTENT_QUERY);
            String str2 = str == null ? "" : str;
            getMSearchTransactionHistoryViewModel().vX83xAS8(new CWlPQz9u(str2, ECK8f.eszJ2B0a(str2.length()), (Kuh1mAB7) null, 4, (DefaultConstructorMarker) null));
            initListUIHandler();
            net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5 = this.mSearchListUIHandler;
            if (w7Cnq5 != null) {
                String str3 = (String) deeplinkQueryParams.get(p497q7.SFMiYa.INTENT_QUERY);
                w7Cnq5.wZvYQ(false, null, null, str3 != null ? str3 : "");
            }
        }
        while (it3.hasNext()) {
            Object next = it3.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Map.Entry entry = (Map.Entry) next;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            String str4 = (String) key;
            if (listEmptyList.contains(str4)) {
                ArrayList arrayList = new ArrayList();
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                Iterator it5 = StringsKt.split$default((CharSequence) value, new String[]{","}, false, 0, 6, (Object) null).iterator();
                while (it5.hasNext()) {
                    arrayList.add(new Pair((String) it5.next(), new ArrayList()));
                }
                Map deeplinkFilterMap = getMSearchTransactionHistoryViewModel().getDeeplinkFilterMap();
                Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                deeplinkFilterMap.put(str4, MapsKt.hashMapOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
            } else {
                it3.remove();
            }
        }
        getMSearchTransactionHistoryViewModel().l7N8t(it2);
    }

    private final void setFilterButtonVisibility() {
        String deeplink;
        List<UthFilter> filters;
        if (!this.showSearchBarAndFilter) {
            ImageView imageView = this.filterView;
            if (imageView != null) {
                net.one97.paytm.passbook.utility.NUIvmoc.c1pvtY(imageView, false);
            }
            ImageView imageView2 = this.downloadView;
            if (imageView2 != null) {
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(imageView2);
            }
            View view = this.divider;
            if (view != null) {
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(view);
                return;
            }
            return;
        }
        ImageView imageView3 = this.filterView;
        if (imageView3 != null) {
            UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) getMSearchTransactionHistoryViewModel().rjEcYLh().getValue();
            int size = (uthSearchFilterMetaDataModel == null || (filters = uthSearchFilterMetaDataModel.getFilters()) == null) ? 0 : filters.size();
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            if (size <= gTMLoader.mpAwBV() || !gTMLoader.wbdsoq()) {
                net.one97.paytm.passbook.utility.NUIvmoc.c1pvtY(imageView3, false);
            } else {
                net.one97.paytm.passbook.utility.NUIvmoc.c1pvtY(imageView3, true);
            }
        }
        if (!Intrinsics.areEqual(getMSearchTransactionHistoryViewModel().getMSourceScreen(), CJRConstants.PASS_UTH_SOURCE_SCREEN_PASSBOOK_LANDING) || !Intrinsics.areEqual(getDownloadConfig().getShowDownload(), Boolean.TRUE) || (deeplink = getDownloadConfig().getDeeplink()) == null || StringsKt.isBlank(deeplink)) {
            View view2 = this.divider;
            if (view2 != null) {
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(view2);
            }
            ImageView imageView4 = this.downloadView;
            if (imageView4 != null) {
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(imageView4);
                return;
            }
            return;
        }
        fireDownloadIconVisibilityPulse();
        ImageView imageView5 = this.downloadView;
        if (imageView5 != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(imageView5, false, 1, null);
        }
        View view3 = this.divider;
        if (view3 != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(view3, false, 1, null);
        }
    }

    private final void setListeners() {
        ImageView imageView = this.filterView;
        if (imageView != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.rjljd6i(imageView, 2000L, new Function0() { // from class: net.one97.paytm.passbook.search.activity.MY3jR
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SearchTransactionHistory.setListeners$lambda$31(this.njNibPNp);
                }
            });
        }
        AppCompatImageView appCompatImageView = this.imgBack;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imgBack");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.search.activity.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.onBackPressed();
            }
        });
        ImageView imageView2 = this.downloadView;
        if (imageView2 != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.zPJpxWz(imageView2, 0L, new Function0() { // from class: net.one97.paytm.passbook.search.activity.RFQ3AA8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SearchTransactionHistory.setListeners$lambda$34(this.njNibPNp);
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setListeners$lambda$31(SearchTransactionHistory searchTransactionHistory) {
        searchTransactionHistory.openFilterBottomSheet();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setListeners$lambda$34(SearchTransactionHistory searchTransactionHistory) {
        String deeplink;
        DownloadStatementConfig downloadConfig = searchTransactionHistory.getDownloadConfig();
        if (downloadConfig != null && (deeplink = downloadConfig.getDeeplink()) != null && !StringsKt.isBlank(deeplink)) {
            searchTransactionHistory.fireDownloadIconClickPulse();
            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().fireDeeplink(deeplink, searchTransactionHistory);
        }
        return Unit.INSTANCE;
    }

    private final void setObserver() {
        observeSearchFilterMetaDataResponse();
        observePassbookAccountErrorResponse();
    }

    private final void setSearchQueryTagText(String searchedTag) {
        String string = getString(net.one97.paytm.passbook.Gyx10a.passbook_tag_prefix_tags);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string + searchedTag);
        if (searchedTag != null) {
            spannableString.setSpan(new TextAppearanceSpan(this, UvR31Td.rjljd6i(this, net.one97.paytm.passbook.Bv3FS.paytmTextAppearanceBody)), 0, string.length(), 17);
            spannableString.setSpan(new TextAppearanceSpan(this, UvR31Td.rjljd6i(this, net.one97.paytm.passbook.Bv3FS.paytmTextAppearanceBodySemiBold)), string.length(), string.length() + searchedTag.length(), 17);
        }
        PaytmTextView paytmTextView = this.tvTagTitle;
        if (paytmTextView != null) {
            paytmTextView.setText(spannableString);
            paytmTextView.setTextColor(UvR31Td.dUI84(this, net.one97.paytm.passbook.Bv3FS.textNegativeStrong));
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(paytmTextView, false, 1, null);
        }
        getWindow().setSoftInputMode(3);
    }

    private final void setupDefaultOptionsCompose() {
        ComposeView composeView = this.defaultOptionsComposeView;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultOptionsComposeView");
            composeView = null;
        }
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-356071079, true, new SFMiYa()));
        updateDefaultOptionsVisibility$passbook_release();
        sendEvent("uth_search_default_option_visible", CollectionsKt.arrayListOf("4"));
    }

    private final void setupSearchCompose() {
        ComposeView composeView = this.searchComposeView;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchComposeView");
            composeView = null;
        }
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1512192292, true, new U080F()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldTriggerSearch(String queryString) {
        return queryString.length() >= GTMLoader.eszJ2B0a.xAepMXB();
    }

    private final void triggerSearch(String queryString, boolean isFromAutoComplete, String phoneNumber, SearchAutoCompleteListingApiParams listingApiParams, boolean isFromRecents, boolean fromAutoSuggest) {
        if ((phoneNumber == null || phoneNumber.length() == 0) && !isFromRecents) {
            List contacts = getMSearchTransactionHistoryViewModel().getContacts();
            if (contacts == null) {
                contacts = CollectionsKt.emptyList();
            }
            handleSearchParamForContactBookNumbers(queryString, contacts, this.mSearchListUIHandler, isFromAutoComplete, listingApiParams, fromAutoSuggest);
        } else {
            net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5 = this.mSearchListUIHandler;
            if (w7Cnq5 != null) {
                net.one97.paytm.passbook.search.uiHandler.W7Cnq5.jdF33N(w7Cnq5, queryString, isFromAutoComplete, phoneNumber, listingApiParams, false, 16, null);
            }
        }
        if (GTMLoader.eszJ2B0a.j7Fl83()) {
            return;
        }
        net.one97.paytm.passbook.utility.Lx1jI.eszJ2B0a.aXYSYCVY(this);
    }

    public static /* synthetic */ void triggerSearchRequest$default(SearchTransactionHistory searchTransactionHistory, String str, boolean z10, String str2, SearchAutoCompleteListingApiParams searchAutoCompleteListingApiParams, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            searchAutoCompleteListingApiParams = null;
        }
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        if ((i10 & 32) != 0) {
            z12 = false;
        }
        searchTransactionHistory.triggerSearchRequest(str, z10, str2, searchAutoCompleteListingApiParams, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0085  */
    public final void updateFilterParamsAndUpdateFilterUI(HashMap<String, String> params, List<UthFilter> filterList, boolean isFromToggle) {
        HashMap<String, String> map;
        int i10;
        DateRange dateRange;
        Double amountValue;
        UthFilterValue uthFilterValue;
        Double amountValue2;
        UthFilterValue uthFilterValue2;
        ArrayList arrayList = new ArrayList();
        List currentList = this.chipFilterAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        if (filterList != null) {
            for (UthFilter uthFilter : filterList) {
                boolean zIsAmountFilterApplied = isAmountFilterApplied(uthFilter);
                List<UthFilterValue> values = uthFilter.getValues();
                if (values != null) {
                    int i11 = 0;
                    boolean z10 = false;
                    boolean z11 = false;
                    for (UthFilterValue uthFilterValue3 : values) {
                        Fh.LNd998w previouslySelectedItem = isFromToggle ? getPreviouslySelectedItem(currentList, uthFilter, uthFilterValue3) : null;
                        if (uthFilterValue3.getSelected() || uthFilter.getDateRangeSelected() || zIsAmountFilterApplied || previouslySelectedItem != null) {
                            Triple<String, Fh.XbU7b, Boolean> chipTitleTypeAndSelection = getChipTitleTypeAndSelection(uthFilter, uthFilterValue3, previouslySelectedItem);
                            String strComponent1 = chipTitleTypeAndSelection.component1();
                            Fh.XbU7b xbU7bComponent2 = chipTitleTypeAndSelection.component2();
                            boolean zBooleanValue = chipTitleTypeAndSelection.component3().booleanValue();
                            if (strComponent1 == null || strComponent1.length() == 0) {
                                i10 = i11;
                            } else if (xbU7bComponent2 != Fh.XbU7b.AMOUNT || z10) {
                                i10 = i11;
                                if (xbU7bComponent2 == Fh.XbU7b.DATE_RANGE && Intrinsics.areEqual(uthFilterValue3.getRequestParamValue(), "dateRange") && !z11) {
                                    if (previouslySelectedItem == null || (dateRange = previouslySelectedItem.eLbhX59K()) == null) {
                                        dateRange = uthFilter.getDateRange();
                                    }
                                    arrayList.add(new Fh.LNd998w(uthFilter, uthFilterValue3, zBooleanValue, strComponent1, xbU7bComponent2, null, null, dateRange, 96, null));
                                    z11 = true;
                                } else if (xbU7bComponent2 == Fh.XbU7b.OTHER) {
                                    arrayList.add(new Fh.LNd998w(uthFilter, uthFilterValue3, zBooleanValue, strComponent1, xbU7bComponent2, null, null, null, 224, null));
                                }
                            } else {
                                if (previouslySelectedItem == null || (amountValue = previouslySelectedItem.ivfTYNl()) == null) {
                                    List<UthFilterValue> values2 = uthFilter.getValues();
                                    amountValue = (values2 == null || (uthFilterValue = values2.get(i11)) == null) ? null : uthFilterValue.getAmountValue();
                                }
                                if (previouslySelectedItem == null || (amountValue2 = previouslySelectedItem.zDWsfFRp()) == null) {
                                    List<UthFilterValue> values3 = uthFilter.getValues();
                                    amountValue2 = (values3 == null || (uthFilterValue2 = values3.get(1)) == null) ? null : uthFilterValue2.getAmountValue();
                                }
                                i10 = i11;
                                arrayList.add(new Fh.LNd998w(uthFilter, uthFilterValue3, zBooleanValue, strComponent1, xbU7bComponent2, amountValue, amountValue2, null, 128, null));
                                z10 = true;
                            }
                        } else {
                            i10 = i11;
                        }
                        i11 = i10;
                    }
                }
            }
        }
        this.chipFilterAdapter.submitList(arrayList);
        String searchedTag = getMSearchTransactionHistoryViewModel().getSearchedTag();
        if (searchedTag == null || searchedTag.length() == 0) {
            map = params;
        } else {
            map = params;
            map.put(Item.KEY_TAG, String.valueOf(getMSearchTransactionHistoryViewModel().getSearchedTag()));
        }
        net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5 = this.mSearchListUIHandler;
        if (w7Cnq5 != null) {
            net.one97.paytm.passbook.search.uiHandler.W7Cnq5.sMxPLer(w7Cnq5, map, false, true, 2, null);
        }
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) getMSearchTransactionHistoryViewModel().rjEcYLh().getValue();
        List listAsMutableList = TypeIntrinsics.asMutableList(uthSearchFilterMetaDataModel != null ? uthSearchFilterMetaDataModel.getFilters() : null);
        ArrayList arrayList2 = listAsMutableList != null ? new ArrayList(listAsMutableList) : null;
        if (filterList != null) {
            for (final UthFilter uthFilter2 : filterList) {
                if (arrayList2 != null) {
                    arrayList2.replaceAll(new UnaryOperator() { // from class: net.one97.paytm.passbook.search.activity.HicDZW
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return SearchTransactionHistory.updateFilterParamsAndUpdateFilterUI$lambda$27$lambda$26(uthFilter2, (UthFilter) obj);
                        }
                    });
                }
            }
        }
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel2 = (UthSearchFilterMetaDataModel) getMSearchTransactionHistoryViewModel().rjEcYLh().getValue();
        if (uthSearchFilterMetaDataModel2 != null) {
            uthSearchFilterMetaDataModel2.setFilters(arrayList2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateFilterParamsAndUpdateFilterUI$default(SearchTransactionHistory searchTransactionHistory, HashMap map, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        searchTransactionHistory.updateFilterParamsAndUpdateFilterUI(map, list, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UthFilter updateFilterParamsAndUpdateFilterUI$lambda$27$lambda$26(UthFilter uthFilter, UthFilter uthFilter2) {
        return Intrinsics.areEqual(uthFilter2.getRequestParam(), uthFilter.getRequestParam()) ? uthFilter : uthFilter2;
    }

    private final void updateQuickFilterParamAndQuickFilterItem(HashMap<String, String> params, UthFilter filter) {
        String searchedTag = getMSearchTransactionHistoryViewModel().getSearchedTag();
        if (searchedTag != null && searchedTag.length() != 0) {
            params.put(Item.KEY_TAG, String.valueOf(getMSearchTransactionHistoryViewModel().getSearchedTag()));
        }
        net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5 = this.mSearchListUIHandler;
        if (w7Cnq5 != null) {
            net.one97.paytm.passbook.search.uiHandler.W7Cnq5.sMxPLer(w7Cnq5, params, false, false, 6, null);
        }
    }

    public final void deleteUthSearchListingPreferences() {
        p477pi.HicDZW.eszJ2B0a.eLbhX59K();
    }

    public final List<UthFilterValue> fetchAccountsInstrumentList() {
        return net.one97.paytm.passbook.v2.util.W7Cnq5.eszJ2B0a.aXYSYCVY(getMSearchTransactionHistoryViewModel().eGN7m5());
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

    public final net.one97.paytm.passbook.search.uiHandler.AAnYcst getMRecentSearchUIHandler() {
        return this.mRecentSearchUIHandler;
    }

    public final net.one97.paytm.passbook.search.uiHandler.RFQ3AA8 getMSearchAutoSuggestUIHandler() {
        return this.mSearchAutoSuggestUIHandler;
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

    public void handleCloseKeyboard(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (getWindow() != null) {
            getWindow().setSoftInputMode(3);
            net.one97.paytm.passbook.utility.Lx1jI.eszJ2B0a.aXYSYCVY(activity);
        }
    }

    public final void hideTransactionList() {
        net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5 = this.mSearchListUIHandler;
        if (w7Cnq5 != null) {
            w7Cnq5.qCP0O(false);
        }
    }

    /* JADX INFO: renamed from: isSearchBarAndFilterVisible, reason: from getter */
    public final boolean getShowSearchBarAndFilter() {
        return this.showSearchBarAndFilter;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3 && resultCode == -1) {
            Intent intent = getIntent();
            Serializable serializableExtra = intent != null ? intent.getSerializableExtra(CJRConstants.PASS_FILTER_PARAM_KEY) : null;
            if (serializableExtra != null && (w7Cnq5 = this.mSearchListUIHandler) != null) {
                net.one97.paytm.passbook.search.uiHandler.W7Cnq5.sMxPLer(w7Cnq5, (HashMap) serializableExtra, false, false, 6, null);
            }
            handleSetTagHandler();
            getMSearchTransactionHistoryViewModel().vtWRdB6();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        deleteUthSearchListingPreferences();
        if (getMSearchTransactionHistoryViewModel().lfkSI().length() == 0) {
            super.onBackPressed();
        } else {
            getMSearchTransactionHistoryViewModel().vtWRdB6();
        }
        overridePendingTransition(net.one97.paytm.passbook.Lx1jI.slide_in_bottom, net.one97.paytm.passbook.Lx1jI.slide_out_bottom);
    }

    @Override // net.one97.paytm.passbook.search.activity.Hilt_SearchTransactionHistory, net.one97.paytm.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            finish();
        }
        setContentView(net.one97.paytm.passbook.VI3TfJlk.uth_search_filter_layout_v2);
        initialiseViews();
        setupDefaultOptionsCompose();
        applyIntentDrivenUi(getIntent());
        deleteUthSearchListingPreferences();
        getMSearchTransactionHistoryViewModel().pOWyalWZ();
        fetchDataAndSetUi(getMSearchTransactionHistoryViewModel(), getIntent());
        setObserver();
        if (this.showSearchBarAndFilter) {
            setupSearchCompose();
            observeSearchTextDebounce();
        }
        setAccessibilityDelegate();
        net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.rE2D9ww(this, GTMLoader.eszJ2B0a.ksKCnVS(), (LinearLayoutCompat) findViewById(net.one97.paytm.passbook.U080F.uth_footer), (AppCompatImageView) findViewById(net.one97.paytm.passbook.U080F.iv_uth_footer));
    }

    @Override // net.one97.paytm.passbook.search.activity.Hilt_SearchTransactionHistory, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        sendEvent("uth_search_cancelled", new ArrayList<>());
        super.onDestroy();
    }

    public final void sendEvent(String action, ArrayList<String> labels) {
        Intrinsics.checkNotNullParameter(action, "action");
        CuakH3s9.eszJ2B0a.eszJ2B0a(this, getMSearchTransactionHistoryViewModel().getPulseCategory(), action, labels, null, "/uth_search_filter", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public final void setHistoryRepository(net.one97.paytm.passbook.uthlisting.data.repo.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.historyRepository = mY3jR;
    }

    public final void setMIsFilterDeeplinkTriggered(boolean z10) {
        this.mIsFilterDeeplinkTriggered = z10;
    }

    public final void setMRecentSearchUIHandler(net.one97.paytm.passbook.search.uiHandler.AAnYcst aAnYcst) {
        this.mRecentSearchUIHandler = aAnYcst;
    }

    public final void setMSearchAutoSuggestUIHandler(net.one97.paytm.passbook.search.uiHandler.RFQ3AA8 rfq3aa8) {
        this.mSearchAutoSuggestUIHandler = rfq3aa8;
    }

    public final void setRolloutManager(Bh.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.rolloutManager = mY3jR;
    }

    public final void setUthMetadataRepository(net.one97.paytm.passbook.uthlisting.data.repo.Bv3FS bv3FS) {
        Intrinsics.checkNotNullParameter(bv3FS, "<set-?>");
        this.uthMetadataRepository = bv3FS;
    }

    public final void showAccountShimmer(boolean enable) {
        ShimmerFrameLayout shimmerFrameLayout = null;
        if (enable) {
            ShimmerFrameLayout shimmerFrameLayout2 = this.mAccountShimmerLayout;
            if (shimmerFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAccountShimmerLayout");
                shimmerFrameLayout2 = null;
            }
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(shimmerFrameLayout2, false, 1, null);
            shimmerFrameLayout2.yxejkub();
            return;
        }
        ShimmerFrameLayout shimmerFrameLayout3 = this.mAccountShimmerLayout;
        if (shimmerFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAccountShimmerLayout");
        } else {
            shimmerFrameLayout = shimmerFrameLayout3;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(shimmerFrameLayout);
        shimmerFrameLayout.mTWLV();
    }

    public final void triggerSearchRequest(String queryString, boolean isFromAutoComplete, String phoneNumber, SearchAutoCompleteListingApiParams listingApiParams, boolean isFromRecents, boolean fromAutoSuggest) {
        Intrinsics.checkNotNullParameter(queryString, "queryString");
        if (this.mSearchListUIHandler != null) {
            handleUIChanges(queryString);
            if (shouldTriggerSearch(queryString)) {
                triggerSearch(queryString, isFromAutoComplete, phoneNumber, listingApiParams, isFromRecents, fromAutoSuggest);
            }
        }
    }

    public final void updateDefaultOptionsVisibility$passbook_release() {
        String tagSearchQuery;
        ComposeView composeView = null;
        if (getMSearchTransactionHistoryViewModel().lfkSI().length() == 0 && isSearchParamEmpty() && ((tagSearchQuery = getMSearchTransactionHistoryViewModel().getTagSearchQuery()) == null || tagSearchQuery.length() == 0)) {
            ComposeView composeView2 = this.defaultOptionsComposeView;
            if (composeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultOptionsComposeView");
                composeView2 = null;
            }
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(composeView2, false, 1, null);
            return;
        }
        ComposeView composeView3 = this.defaultOptionsComposeView;
        if (composeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultOptionsComposeView");
        } else {
            composeView = composeView3;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(composeView);
    }

    private final void handleSearchParamForContactBookNumbers(String queryString, List<MPCChatChannel> dataList, net.one97.paytm.passbook.search.uiHandler.W7Cnq5 searchHistoryListUIHandler, boolean isFromAutoComplete, SearchAutoCompleteListingApiParams listingApiParams, boolean fromAutoSuggest) {
        String str;
        int i10 = 0;
        String str2 = "";
        for (Object obj : dataList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MPCChatChannel mPCChatChannel = (MPCChatChannel) obj;
            if (i10 == 0) {
                str = mPCChatChannel.phoneNumber;
                if (str == null) {
                    str = pJAFbdR.VTqFuqs;
                }
            } else {
                str = ((Object) str2) + "," + mPCChatChannel.phoneNumber;
            }
            str2 = str;
            i10 = i11;
        }
        if (searchHistoryListUIHandler != null) {
            searchHistoryListUIHandler.wtGiK9b(queryString, isFromAutoComplete, str2, listingApiParams, fromAutoSuggest);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc {
        public LNd998w() {
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void aXYSYCVY(String action, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(action, "action");
            SearchTransactionHistory.this.sendEvent(action, arrayList);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void dUI84(String tag, int i10, long j10) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void eLbhX59K(String str, String str2) {
            net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc.MY3jR.osx7Pl0E(this, str, str2);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void eszJ2B0a(int i10, PaymentHistoryTransactionItems paymentHistoryTransactionItems, ArrayList arrayList) {
            net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc.MY3jR.eszJ2B0a(this, i10, paymentHistoryTransactionItems, arrayList);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public FragmentActivity getContainerActivity() {
            return SearchTransactionHistory.this;
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void ivfTYNl(PaymentHistoryTransactionItems item, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (SearchTransactionHistory.this.isSelectionMode) {
                SearchTransactionHistory.this.finishWithSelectionResult(item);
                return;
            }
            net.one97.paytm.passbook.search.uiHandler.W7Cnq5 w7Cnq5 = SearchTransactionHistory.this.mSearchListUIHandler;
            if (w7Cnq5 != null) {
                w7Cnq5.sVizei(item, i10, (UthSearchFilterMetaDataModel) SearchTransactionHistory.this.getMSearchTransactionHistoryViewModel().rjEcYLh().getValue());
            }
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void oZ7qYn(Mg.U080F item, int i10, Function0 dragToHide) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(dragToHide, "dragToHide");
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public List rjljd6i() {
            return net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc.MY3jR.zDWsfFRp(this);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public String zDWsfFRp() {
            return net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc.MY3jR.eLbhX59K(this);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void osx7Pl0E(Mg.U080F u080f) {
        }
    }
}
