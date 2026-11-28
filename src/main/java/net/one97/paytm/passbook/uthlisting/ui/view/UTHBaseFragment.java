package net.one97.paytm.passbook.uthlisting.ui.view;

import Jg.Search;
import Jg.SearchField;
import Jg.UthFilterValue;
import Jg.UthSearchFilterMetaDataModel;
import Mg.PaymentHistoryTransactionItems;
import Mj.UpiSinglePspBankAccount;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.BgOcqi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.YcaGN;
import androidx.lifecycle.ZKBAd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.ZTkvew3;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.UnaryOperator;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.chat.ChatEnrichedData;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.eventflux.model.passbook.OfflineTransactionStatusUIUpdate;
import net.one97.paytm.eventflux.model.passbook.PassbookTagUpdate;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.base.BaseActivity;
import net.one97.paytm.passbook.beans.searchFilterV2.Entry;
import net.one97.paytm.passbook.beans.searchFilterV2.PassbookSettingsItem;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;
import net.one97.paytm.passbook.refresh.PBSwipeRefreshLayout;
import net.one97.paytm.passbook.search.SearchFilterMapHandler;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.passbook.upipassbook.UpiPassbookActivity;
import net.one97.paytm.passbook.upipassbook.UpiPassbookFragment;
import net.one97.paytm.passbook.upipassbook.viewmodel.UpiPassbookSharedViewModel;
import net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHSharedViewModel;
import net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel;
import net.one97.paytm.passbook.utility.B7egvu;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.PBPullToRefreshAnimationView;
import net.one97.paytm.passbook.utility.UvR31Td;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p386mh.HideUnHideResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000â\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\tJ\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0019\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001f\u0010\u0016J\u0013\u0010!\u001a\u00020\u0007*\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010\u0004J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020$H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u001aH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u001aH\u0002¢\u0006\u0004\b/\u0010-J\u001f\u00102\u001a\u00020\u00072\u0006\u00100\u001a\u00020$2\u0006\u00101\u001a\u00020$H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u001aH\u0002¢\u0006\u0004\b4\u0010-J\u000f\u00105\u001a\u00020\u0013H\u0002¢\u0006\u0004\b5\u00106J)\u0010:\u001a\u00020\u00072\b\b\u0002\u00107\u001a\u00020$2\u0006\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u00020$H\u0002¢\u0006\u0004\b:\u0010;Jé\u0001\u0010A\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130<j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`?2»\u0001\u0010@\u001a¶\u0001\u0012\u0004\u0012\u00020\u0013\u0012P\u0012N\u0012\u0004\u0012\u00020\u0013\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010=j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u0001`>0<j&\u0012\u0004\u0012\u00020\u0013\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010=j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u0001`>`?0<jZ\u0012\u0004\u0012\u00020\u0013\u0012P\u0012N\u0012\u0004\u0012\u00020\u0013\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010=j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u0001`>0<j&\u0012\u0004\u0012\u00020\u0013\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010=j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u0001`>`?`?H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u0004\u0018\u00010\u00132\u0006\u0010C\u001a\u00020\u0013H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\u00072\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0007H\u0002¢\u0006\u0004\bJ\u0010\u0004J\u001f\u0010M\u001a\u00020\u00072\u0006\u0010K\u001a\u00020$2\u0006\u0010L\u001a\u00020\u001aH\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0007H\u0002¢\u0006\u0004\bO\u0010\u0004J\u000f\u0010P\u001a\u00020\u0007H\u0002¢\u0006\u0004\bP\u0010\u0004J\u000f\u0010Q\u001a\u00020\u0007H\u0002¢\u0006\u0004\bQ\u0010\u0004J\u000f\u0010R\u001a\u00020\u0007H\u0002¢\u0006\u0004\bR\u0010\u0004J'\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0S2\u000e\u0010U\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010SH\u0002¢\u0006\u0004\bW\u0010XJ\u001f\u0010Y\u001a\u00020\u00072\u000e\u0010U\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010SH\u0002¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u00020\u00072\b\b\u0002\u0010[\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\\\u0010-J-\u0010^\u001a\u00020\u00072\u0006\u0010(\u001a\u00020$2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u001aH\u0002¢\u0006\u0004\b`\u0010\u001cJ\u000f\u0010a\u001a\u00020\u0007H\u0002¢\u0006\u0004\ba\u0010\u0004J\u000f\u0010b\u001a\u00020\u0007H\u0002¢\u0006\u0004\bb\u0010\u0004J\u0011\u0010d\u001a\u0004\u0018\u00010cH&¢\u0006\u0004\bd\u0010eJ\u0011\u0010f\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\bf\u00106J\u001d\u0010h\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00130gH&¢\u0006\u0004\bh\u0010iJ\u0011\u0010j\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\bj\u00106J\u000f\u0010k\u001a\u00020$H\u0016¢\u0006\u0004\bk\u0010&J\u0011\u0010m\u001a\u0004\u0018\u00010lH\u0016¢\u0006\u0004\bm\u0010nJ\u0011\u0010o\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\u001aH&¢\u0006\u0004\bq\u0010\u001cJ\u0011\u0010s\u001a\u0004\u0018\u00010rH\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u001aH\u0016¢\u0006\u0004\bu\u0010\u001cJ\u0011\u0010v\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bv\u0010pJ\u0011\u0010w\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bw\u00106J\u001f\u0010y\u001a\u00020\u00072\u000e\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0SH\u0016¢\u0006\u0004\by\u0010ZJ\u000f\u0010z\u001a\u00020$H'¢\u0006\u0004\bz\u0010&J\u000f\u0010{\u001a\u00020\u001aH&¢\u0006\u0004\b{\u0010\u001cJ\u000f\u0010|\u001a\u00020\u001aH&¢\u0006\u0004\b|\u0010\u001cJ\u000f\u0010}\u001a\u00020\u001aH&¢\u0006\u0004\b}\u0010\u001cJ\u000f\u0010~\u001a\u00020\u001aH&¢\u0006\u0004\b~\u0010\u001cJ\u000f\u0010\u007f\u001a\u00020\u001aH&¢\u0006\u0004\b\u007f\u0010\u001cJ\u0013\u0010\u0081\u0001\u001a\u00030\u0080\u0001H&¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0019\u0010\u0083\u0001\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0005\b\u0083\u0001\u0010\tJ/\u0010\u0087\u0001\u001a\u001f\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001a\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00010g\u0018\u00010\u0084\u0001H&¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0015\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H&¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0015\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u0001H&¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0011\u0010\u008f\u0001\u001a\u00020\u001aH&¢\u0006\u0005\b\u008f\u0001\u0010\u001cJ\u0011\u0010\u0090\u0001\u001a\u00020\u001aH&¢\u0006\u0005\b\u0090\u0001\u0010\u001cJ\u0011\u0010\u0091\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0091\u0001\u0010\u001cJ\u0011\u0010\u0092\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u001cJ\u0011\u0010\u0093\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0093\u0001\u0010\u001cJ\u001b\u0010\u0094\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0084\u0001H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0088\u0001J\u0013\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0005\b\u0095\u0001\u00106J\u001b\u0010\u0096\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0084\u0001H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0088\u0001J\u0011\u0010\u0097\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0097\u0001\u0010\u001cJ\u0011\u0010\u0098\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0098\u0001\u0010\u001cJ\u001b\u0010\u009a\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0099\u0001\u0018\u00010SH\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0011\u0010\u009c\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u009c\u0001\u0010\u0004J\u0011\u0010\u009d\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0004J\u0011\u0010\u009e\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u009e\u0001\u0010\u001cJ\u0011\u0010\u009f\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u009f\u0001\u0010\u0004J\u0011\u0010¡\u0001\u001a\u00030 \u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001J6\u0010©\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010¤\u0001\u001a\u00030£\u00012\n\u0010¦\u0001\u001a\u0005\u0018\u00010¥\u00012\n\u0010¨\u0001\u001a\u0005\u0018\u00010§\u0001H\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001J&\u0010«\u0001\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010¨\u0001\u001a\u0005\u0018\u00010§\u0001H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u000f\u0010\u00ad\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u00ad\u0001\u0010\u0004J\u001a\u0010¯\u0001\u001a\u00020\u00072\u0007\u0010®\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b¯\u0001\u0010-J\u0011\u0010°\u0001\u001a\u00020\u0007H\u0004¢\u0006\u0005\b°\u0001\u0010\u0004J\u0011\u0010±\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b±\u0001\u0010\u0004J\u0011\u0010²\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b²\u0001\u0010\u0004J\u0018\u0010´\u0001\u001a\u00020\u00072\u0007\u0010³\u0001\u001a\u00020\u001a¢\u0006\u0005\b´\u0001\u0010-J#\u0010µ\u0001\u001a\u00020\u00072\b\b\u0002\u00109\u001a\u00020$2\b\b\u0002\u0010[\u001a\u00020\u001a¢\u0006\u0005\bµ\u0001\u0010NJ\u000f\u0010¶\u0001\u001a\u00020\u0007¢\u0006\u0005\b¶\u0001\u0010\u0004J\u000f\u0010·\u0001\u001a\u00020\u0007¢\u0006\u0005\b·\u0001\u0010\u0004J\u000f\u0010¸\u0001\u001a\u00020\u0007¢\u0006\u0005\b¸\u0001\u0010\u0004J\u000f\u0010¹\u0001\u001a\u00020\u0007¢\u0006\u0005\b¹\u0001\u0010\u0004JH\u0010¼\u0001\u001a\u00020\u00072#\u0010º\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130<j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`?2\u0011\b\u0002\u0010x\u001a\u000b\u0012\u0005\u0012\u00030»\u0001\u0018\u00010S¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u0011\u0010¾\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b¾\u0001\u0010\u0004J\u0011\u0010¿\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b¿\u0001\u0010\u0004J\u001a\u0010Á\u0001\u001a\u00020\u00072\u0007\u0010À\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\bÁ\u0001\u0010\u0016J\u0019\u0010Â\u0001\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0013¢\u0006\u0005\bÂ\u0001\u0010\u0016J\u001a\u0010Ã\u0001\u001a\u00020\u00072\t\u0010À\u0001\u001a\u0004\u0018\u00010\u0013¢\u0006\u0005\bÃ\u0001\u0010\u0016J\"\u0010\\\u001a\u00020\u00072\b\b\u0002\u0010[\u001a\u00020\u001a2\b\b\u0002\u00109\u001a\u00020$¢\u0006\u0005\b\\\u0010Ä\u0001JF\u0010Ç\u0001\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00132!\b\u0002\u0010Å\u0001\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010=j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u0001`>2\t\b\u0002\u0010Æ\u0001\u001a\u00020\u0013¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0013\u0010Ê\u0001\u001a\u0005\u0018\u00010É\u0001¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J/\u0010Ï\u0001\u001a\u00020\u00072\u0007\u0010Ì\u0001\u001a\u00020$2\u0007\u0010Í\u0001\u001a\u00020$2\t\u0010Î\u0001\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J)\u0010Ñ\u0001\u001a\u00020\u00072\u0006\u00107\u001a\u00020$2\u0006\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u00020$H\u0016¢\u0006\u0005\bÑ\u0001\u0010;J\u001a\u0010Ó\u0001\u001a\u00020\u00072\u0007\u0010Ò\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\bÓ\u0001\u0010\u0016J\u0019\u0010Ô\u0001\u001a\u00020\u00072\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0005\bÔ\u0001\u0010IJ\u001a\u0010Õ\u0001\u001a\u00020\u00072\u0007\u0010À\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\bÕ\u0001\u0010\u0016J$\u0010Ö\u0001\u001a\u00020\u00072\u0006\u0010G\u001a\u00020F2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u001c\u0010Ø\u0001\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u00010F¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u0011\u0010Ú\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\bÚ\u0001\u0010\u0004J\u0011\u0010Û\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\bÛ\u0001\u0010\u0004J\u0015\u0010Ý\u0001\u001a\u0005\u0018\u00010Ü\u0001H\u0016¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u000f\u0010ß\u0001\u001a\u00020\u0007¢\u0006\u0005\bß\u0001\u0010\u0004J:\u0010ä\u0001\u001a\u00020\u00072\b\u0010à\u0001\u001a\u00030\u0086\u00012\u000e\u0010â\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070á\u00012\u000e\u0010ã\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070á\u0001¢\u0006\u0006\bä\u0001\u0010å\u0001J\u001e\u0010æ\u0001\u001a\u00020\u00072\f\b\u0002\u0010à\u0001\u001a\u0005\u0018\u00010\u0086\u0001¢\u0006\u0006\bæ\u0001\u0010ç\u0001J3\u0010é\u0001\u001a\u00020\u00072\u0006\u0010K\u001a\u00020$2\u0006\u0010L\u001a\u00020\u001a2\u0007\u0010è\u0001\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020$H\u0016¢\u0006\u0006\bé\u0001\u0010ê\u0001J\u001c\u0010ì\u0001\u001a\u00020\u00072\t\b\u0001\u0010ë\u0001\u001a\u00020$H\u0016¢\u0006\u0005\bì\u0001\u0010*R\u001b\u0010í\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R\u0019\u0010ï\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R*\u0010ò\u0001\u001a\u00030ñ\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bò\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001\"\u0006\bö\u0001\u0010÷\u0001R\u001a\u0010ù\u0001\u001a\u00030ø\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u001a\u0010ü\u0001\u001a\u00030û\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\u001c\u0010ÿ\u0001\u001a\u0005\u0018\u00010þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R\u001c\u0010\u0082\u0002\u001a\u0005\u0018\u00010\u0081\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R\u0019\u0010\u0084\u0002\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010ð\u0001R\u0019\u0010\u0085\u0002\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010ð\u0001R\u001b\u0010\u0086\u0002\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001a\u0010#\u001a\u0005\u0018\u00010\u0088\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b#\u0010\u0089\u0002R\u001c\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u008a\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R\u0019\u0010\u008d\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0019\u0010\u008f\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u008e\u0002R\u0019\u0010\u0090\u0002\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010ð\u0001R\u0019\u0010\u0091\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u008e\u0002R\u0019\u0010¯\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010ð\u0001R\u0019\u0010\u0092\u0002\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0002\u0010ð\u0001R\u0019\u0010\u0093\u0002\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010ð\u0001R%\u0010K\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bK\u0010\u008e\u0002\u001a\u0005\b\u0094\u0002\u0010&\"\u0005\b\u0095\u0002\u0010*R!\u0010\u009b\u0002\u001a\u00030\u0096\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0097\u0002\u0010\u0098\u0002\u001a\u0006\b\u0099\u0002\u0010\u009a\u0002R!\u0010\u009e\u0002\u001a\u00030 \u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009c\u0002\u0010\u0098\u0002\u001a\u0006\b\u009d\u0002\u0010¢\u0001R\u001c\u0010\u009f\u0002\u001a\u0005\u0018\u00010É\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0002\u0010 \u0002R\u0019\u0010¡\u0002\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010ð\u0001R\u001c\u0010¢\u0002\u001a\u0005\u0018\u00010\u008a\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0002\u0010\u008c\u0002R\u001c\u0010¤\u0002\u001a\u0005\u0018\u00010£\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010¥\u0002R\u0019\u0010¦\u0002\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0002\u0010ð\u0001R'\u0010§\u0002\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b§\u0002\u0010ð\u0001\u001a\u0005\b§\u0002\u0010\u001c\"\u0005\b¨\u0002\u0010-R\u001c\u0010©\u0002\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R!\u0010\u00ad\u0002\u001a\n\u0012\u0005\u0012\u00030¬\u00020«\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R\u0019\u0010¯\u0002\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010ð\u0001R\u001c\u0010±\u0002\u001a\u0005\u0018\u00010°\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0002\u0010²\u0002R\u001c\u0010´\u0002\u001a\u0005\u0018\u00010³\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0002\u0010µ\u0002¨\u0006¶\u0002"}, d2 = {"Lnet/one97/paytm/passbook/uthlisting/ui/view/UTHBaseFragment;", "Lsd/HicDZW;", "Lni/MY3jR$MY3jR;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "setStatusBar", "(Landroid/view/View;)V", "setupToolbar", "setAnimations", "initialiseView", "initialisePullToRefresh", "initialiseUTHView", "LGh/AAnYcst;", "hideUnHideResponseState", "handleHideUnHideResponse", "(LGh/AAnYcst;)V", "", "msg", "openErrorBottomSheet", "(Ljava/lang/String;)V", "mapperItemVisibleEvent", "initStickyItemDecorator", "setupTransactionHistoryRecyclerView", "", "hasNoVisibleUthItems", "()Z", "onFetchMore", "action", "firePulseForSearchClick", "Landroid/content/Intent;", "addInstrumentPassbookSpecificBundleFor", "(Landroid/content/Intent;)V", "searchFilterMapHandler", "", "getTransactionItemPosition", "()I", "logBacktoTopPulseEvent", "dy", "backToTopValidator", "(I)V", "isScrollingDown", "backToTopCtaVisibilityHandler", "(Z)V", "enable", "setBackToTopCtaState", "getItemType", "verticalScroll", "updateCounterForScrollHeader", "(II)V", "handleLoaderState", "getCategoryForEvent", "()Ljava/lang/String;", "position", "onRefresh", "refreshDelay", "refreshPage", "(IZI)V", "Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "searchFilterMap", "generateSearchFilterParamsFromMap", "(Ljava/util/HashMap;)Ljava/util/HashMap;", "requestParamKey", "getIdentifierKey", "(Ljava/lang/String;)Ljava/lang/String;", "LJg/Bv3FS;", "uthSearchFilterMetaDataResponse", "processMetadata", "(LJg/Bv3FS;)V", "registerEvents", "recScrollPosition", "isScrollingInUTH", "uthHeaderHandlerGeneric", "(IZ)V", "hideRefreshCTA", "showTxnUpdateCTA", "showSuccessSnackBar", "manage3DotMenuVisibility", "", "Lnet/one97/paytm/passbook/beans/searchFilterV2/PassbookSettingsItem;", "menuSection", "Lnet/one97/paytm/passbook/beans/searchFilterV2/Entry;", "fetchTooltipData", "(Ljava/util/List;)Ljava/util/List;", "openMenuBottomSheet", "(Ljava/util/List;)V", "isPulledToRefresh", "fetchTransactionHistory", "menu3dotView", "beginHeaderAnimationScroll", "(ILandroid/view/View;Landroid/view/View;)V", "isCustomStatusBarEnabled", "buildAccountQuickFilters", "syncQuickFilterToFilterMap", "Landroid/widget/TextView;", "getTitleOfToolbarForStickyHeader", "()Landroid/widget/TextView;", "getToolbarTitleDefault", "Lkotlin/Pair;", "getTitleDataUTHSection", "()Lkotlin/Pair;", "getTitleUpperSection", "getStickyToolbarOffset", "Landroid/widget/ImageView;", "getStickyHeaderToolbarRightButton", "()Landroid/widget/ImageView;", "getStickyHeaderToolbarSettings", "()Landroid/view/View;", "getGenericUTHState", "Lcom/google/gson/JsonObject;", "getParamsUTH", "()Lcom/google/gson/JsonObject;", "isCCupi", "get3DotMenuBtn", "getOpenSourcePassbook", "filterList", "generateTooltipUI", "getToolbarResourceId", "getUTHSearchBarEnabledState", "getUTHSearchBarFilterEnabledState", "getUTHSearchLogoEnabledState", "getUTHFilterLogoEnabledState", "getToNotShowFirstMonthLabelState", "Lnet/one97/paytm/passbook/uthlisting/ui/view/MY3jR;", "getPassbookSourceScreen", "()Lnet/one97/paytm/passbook/uthlisting/ui/view/MY3jR;", "initialiseViews", "Landroidx/lifecycle/ZKBAd;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "LMg/U080F;", "getListForUpperWidget", "()Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/MY3jR$MY3jR;", "getListenerFirstWidget", "()Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/MY3jR$MY3jR;", "Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/NUIvmoc;", "getListenerItemViewHolder", "()Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/NUIvmoc;", "getBackToTopState", "getUTHCacheEnabledState", "showTxnTagInListing", "isSwipeEnabledInListing", "getUthFooterEnabledState", "getPullToRefreshEnabledState", "getTextForRootHeaderRecent", "getRightAnimationInSearchVisibleState", "getIsUpiCCPassbook", "isChatEventEnabled", "LJg/Lx1jI;", "fetchAccountsInstrumentList", "()Ljava/util/List;", "refreshOnValidChatEvent", "playHideSound", "isOpenedInHomeTab", "initialiseInstrumentPassbook", "Lnet/one97/paytm/passbook/uthlisting/domain/viewmodel/UTHSharedViewModel;", "getUTHSharedViewModel", "()Lnet/one97/paytm/passbook/uthlisting/domain/viewmodel/UTHSharedViewModel;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "getUTHMetaData", "isLoaded", "accountsLoadedState", "refreshPageAfterTagUpdate", "pullToRefreshStartState", "pullToRefreshEndState", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setPullToRefreshState", "refreshData", "showNoInternetError", "scrollToTop", "showLoaderView", "hideLoaderView", "params", "Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;", "updateDataForSearchFilter", "(Ljava/util/HashMap;Ljava/util/List;)V", "handleDownloadButtonVisible", "onRetryClicked", "deeplink", "onMapperItemClicked", "launchSearch", "fireDeeplink", "(ZI)V", "labels", TxnTagBottomSheetV3.EVENT_CATEGORY, "sendPulseEvent", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "getPoweredByLogo", "()Landroid/graphics/drawable/Drawable;", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "refreshUTH", "headerDate", "handleSpendMoneyRefresh", "handleOnFilterMetaDataClicked", "handleDownloadClick", "handleOnSearchClicked", "(LJg/Bv3FS;Ljava/lang/String;)V", "handleMetadata", "(LJg/Bv3FS;)LJg/Bv3FS;", "onResume", "onDestroyView", "Landroidx/fragment/app/FragmentActivity;", "getContainerActivity", "()Landroidx/fragment/app/FragmentActivity;", "handleSessionTimeout", TooltipItemAddressModel.TYPE_ITEM, "Lkotlin/Function0;", "dragToHide", "closeBtmSheet", "hideTxn", "(LMg/U080F;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "removePaymentHistoryItem", "(LMg/U080F;)V", "isSearchVisible", "passbookHeaderHandlerGeneric", "(IZZI)V", "color", "setCustomStatusBarColor", "statusBarView", "Landroid/view/View;", "mapperItemVisibleEventPublished", "Z", "Lni/MY3jR;", "uthAdapter", "Lni/MY3jR;", "getUthAdapter", "()Lni/MY3jR;", "setUthAdapter", "(Lni/MY3jR;)V", "Landroidx/recyclerview/widget/RecyclerView;", "passbookEntriesRV", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/airbnb/lottie/LottieAnimationView;", "bottomLoaderView", "Lcom/airbnb/lottie/LottieAnimationView;", "Ljh/MY3jR;", "centralLoaderView", "Ljh/MY3jR;", "Lnet/one97/paytm/passbook/refresh/PBSwipeRefreshLayout;", "pbSwipeRefreshLayout", "Lnet/one97/paytm/passbook/refresh/PBSwipeRefreshLayout;", "isRefreshingState", "isLoadingFromPullToRefresh", "uthSearchFilterMetaDataModel", "LJg/Bv3FS;", "Lnet/one97/paytm/passbook/search/SearchFilterMapHandler;", "Lnet/one97/paytm/passbook/search/SearchFilterMapHandler;", "Landroid/widget/Button;", "backToTopBT", "Landroid/widget/Button;", "txnHeaderCount", "I", "txnItemPosition", "isBackToTopCtaEnabled", "backToCtaDefaultPosition", "txnLoadedState", "sessionExpiredState", "getRecScrollPosition", "setRecScrollPosition", "Lnet/one97/paytm/passbook/uthlisting/domain/viewmodel/UTHViewModel;", "uthViewModel$delegate", "Lkotlin/Lazy;", "getUthViewModel", "()Lnet/one97/paytm/passbook/uthlisting/domain/viewmodel/UTHViewModel;", "uthViewModel", "uthSharedViewModel$delegate", "getUthSharedViewModel", "uthSharedViewModel", "logoPoweredBy", "Landroid/graphics/drawable/Drawable;", "isToShowRefreshCTA", "txnUpdateCTA", "LMg/HicDZW;", "refreshSource", "LMg/HicDZW;", "isTagUpdated", "isOldTransScroll", "setOldTransScroll", "itemToRemove", "LMg/U080F;", "Lcom/airbnb/lottie/ZTkvew3;", "Lcom/airbnb/lottie/HicDZW;", "compositionTask", "Lcom/airbnb/lottie/ZTkvew3;", "isFirstListingLoadComplete", "Loi/Lx1jI;", "stickyHeaderItemDecorator", "Loi/Lx1jI;", "Lkotlinx/coroutines/IDClkQ0;", "eventFluxJob", "Lkotlinx/coroutines/IDClkQ0;", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@AndroidEntryPoint
public abstract class UTHBaseFragment extends Hilt_UTHBaseFragment implements p418ni.MY3jR.InterfaceC2132MY3jR {
    public static final int $stable = 8;
    private boolean accountsLoadedState;
    private Button backToTopBT;
    private LottieAnimationView bottomLoaderView;
    private p293jh.MY3jR centralLoaderView;
    private ZTkvew3 compositionTask;
    private IDClkQ0 eventFluxJob;
    private boolean isBackToTopCtaEnabled;
    private boolean isFirstListingLoadComplete;
    private boolean isLoadingFromPullToRefresh;
    private boolean isOldTransScroll;
    private boolean isRefreshingState;
    private boolean isTagUpdated;
    private boolean isToShowRefreshCTA;
    private Mg.U080F itemToRemove;
    private Drawable logoPoweredBy;
    private boolean mapperItemVisibleEventPublished;
    private RecyclerView passbookEntriesRV;
    private PBSwipeRefreshLayout pbSwipeRefreshLayout;
    private int recScrollPosition;
    private Mg.HicDZW refreshSource;
    private SearchFilterMapHandler searchFilterMapHandler;
    private boolean sessionExpiredState;
    private View statusBarView;
    private p447oi.Lx1jI stickyHeaderItemDecorator;
    private int txnItemPosition;
    private boolean txnLoadedState;
    private Button txnUpdateCTA;
    public p418ni.MY3jR uthAdapter;
    private UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel;
    private int txnHeaderCount = 1;
    private int backToCtaDefaultPosition = 20;

    /* JADX INFO: renamed from: uthViewModel$delegate, reason: from kotlin metadata */
    private final Lazy uthViewModel = BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(UTHViewModel.class), new U080F(this), new VI3TfJlk(null, this), new Gyx10a(this));

    /* JADX INFO: renamed from: uthSharedViewModel$delegate, reason: from kotlin metadata */
    private final Lazy uthSharedViewModel = BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(UTHSharedViewModel.class), new NUIvmoc(this), new O5Z56VT6(null, this), new AXWzg4r(this));

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((UthFilter) obj).getDisplayOrder(), ((UthFilter) obj2).getDisplayOrder());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AXWzg4r(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements SearchFilterMapHandler.MY3jR {
        public Bv3FS() {
        }

        @Override // net.one97.paytm.passbook.search.SearchFilterMapHandler.MY3jR
        public void aXYSYCVY(HashMap map, List list, boolean z10) {
            UTHBaseFragment.this.getUthViewModel().uvpAZ();
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0022  */
        @Override // net.one97.paytm.passbook.search.SearchFilterMapHandler.MY3jR
        public void eszJ2B0a(HashMap params, List filterList, boolean z10) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(filterList, "filterList");
            if (UTHBaseFragment.this.getPassbookSourceScreen() != net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.UPI_PASSBOOK) {
                if (UTHBaseFragment.this.getPassbookSourceScreen() == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME) {
                    return;
                } else {
                    return;
                }
            }
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            if (!gTMLoader.ewis9() || !gTMLoader.smw6jwGK()) {
                if (UTHBaseFragment.this.getPassbookSourceScreen() == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME || !GTMLoader.eszJ2B0a.wbdsoq()) {
                    return;
                }
            }
            UTHBaseFragment.this.updateDataForSearchFilter(params, filterList);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHBaseFragment.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UTHViewModel uthViewModel = UTHBaseFragment.this.getUthViewModel();
                String string = UTHBaseFragment.this.getString(net.one97.paytm.passbook.Gyx10a.passbook_no_internet_msg);
                int i11 = net.one97.paytm.passbook.Gyx10a.passbook_no_connection;
                Gh.MY3jR.RFQ3AA8 rfq3aa8 = Gh.MY3jR.RFQ3AA8.eszJ2B0a;
                JsonObject queryParamDefault = UTHBaseFragment.this.getUthViewModel().getQueryParamDefault();
                this.label = 1;
                if (UTHViewModel.aVvcBYIN(uthViewModel, string, null, null, i11, rfq3aa8, true, false, queryParamDefault, this, 64, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            UTHBaseFragment.this.getUthViewModel().gCEutX();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements net.one97.paytm.passbook.ptl.domain.AAnYcst {
        public HicDZW() {
        }

        @Override // net.one97.paytm.passbook.ptl.domain.AAnYcst
        public void eszJ2B0a() {
            UTHBaseFragment.this.getUthViewModel().jLPNJQ();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements com.paytm.eventflux.sdk.Lx1jI {
        @Override // com.paytm.eventflux.sdk.Lx1jI
        public String getSubscriberName() {
            return net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().name();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $closeBtmSheet;
        final /* synthetic */ Function0<Unit> $dragToHide;
        final /* synthetic */ Mg.U080F $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Mg.U080F u080f, Function0<Unit> function0, Function0<Unit> function1, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$item = u080f;
            this.$dragToHide = function0;
            this.$closeBtmSheet = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHBaseFragment.this.new LNd998w(this.$item, this.$dragToHide, this.$closeBtmSheet, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UTHBaseFragment.this.itemToRemove = this.$item;
            Mg.U080F u080f = UTHBaseFragment.this.itemToRemove;
            if (u080f != null) {
                Mg.JmXmcSi jmXmcSiELbhX59K = u080f.eLbhX59K();
                Intrinsics.checkNotNull(jmXmcSiELbhX59K, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
                ((PaymentHistoryTransactionItems) jmXmcSiELbhX59K).setStartDragAnim(true);
            }
            UTHBaseFragment.this.getUthViewModel().mmRtg(this.$item, this.$dragToHide, this.$closeBtmSheet);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public Lx1jI(Function1 function) {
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
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Mg.JQAVH.values().length];
            try {
                iArr[Mg.JQAVH.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mg.JQAVH.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Mg.JQAVH.FAILED_WITH_RETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Ah.LNd998w {
        public N1vNRFSd() {
        }

        @Override // Ah.LNd998w
        public void gOqrBax() {
            UTHBaseFragment.this.pullToRefreshStartState();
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
        public final PNhZ1c invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(Function0 function0, Fragment fragment) {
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
    public static final class RFQ3AA8 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((SearchField) obj).getDisplayOrder(), ((SearchField) obj2).getDisplayOrder());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements View.OnLayoutChangeListener {
        public SFMiYa() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            Pair pair;
            CopyOnWriteArrayList copyOnWriteArrayList;
            boolean z10;
            String str;
            if (UTHBaseFragment.this.isFirstListingLoadComplete || (pair = (Pair) UTHBaseFragment.this.getUthViewModel().zYD7SXW6().getValue()) == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) pair.getSecond()) == null) {
                return;
            }
            UTHBaseFragment uTHBaseFragment = UTHBaseFragment.this;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                boolean z11 = true;
                if (ArraysKt.contains(new Integer[]{1, 4, 5}, Integer.valueOf(((Mg.U080F) it2.next()).zDWsfFRp()))) {
                    RecyclerView recyclerView = uTHBaseFragment.passbookEntriesRV;
                    RecyclerView recyclerView2 = null;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
                        recyclerView = null;
                    }
                    RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager != null) {
                        int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                        int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                        if (iFindFirstCompletelyVisibleItemPosition == -1 || iFindLastCompletelyVisibleItemPosition == -1) {
                            return;
                        }
                        RecyclerView recyclerView3 = uTHBaseFragment.passbookEntriesRV;
                        if (recyclerView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
                        } else {
                            recyclerView2 = recyclerView3;
                        }
                        recyclerView2.removeOnLayoutChangeListener(this);
                        uTHBaseFragment.isFirstListingLoadComplete = true;
                        int iQLLw0g = uTHBaseFragment.getUthAdapter().qLLw0g(1, iFindFirstCompletelyVisibleItemPosition, iFindLastCompletelyVisibleItemPosition + 1);
                        if (!copyOnWriteArrayList.isEmpty()) {
                            Iterator it3 = copyOnWriteArrayList.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    z10 = false;
                                    break;
                                } else if (((Mg.U080F) it3.next()).zDWsfFRp() == 4) {
                                    z10 = true;
                                    break;
                                }
                            }
                        } else {
                            z10 = false;
                            break;
                        }
                        if (!copyOnWriteArrayList.isEmpty()) {
                            Iterator it4 = copyOnWriteArrayList.iterator();
                            do {
                                if (!it4.hasNext()) {
                                    z11 = false;
                                    break;
                                }
                            } while (((Mg.U080F) it4.next()).zDWsfFRp() != 5);
                        } else {
                            z11 = false;
                            break;
                        }
                        String strValueOf = String.valueOf(iQLLw0g);
                        if (iQLLw0g != 0) {
                            str = "txn visible";
                        } else if (z10) {
                            str = "no txn";
                        } else {
                            str = z11 ? AddMoneyConstants.THIRD_PARTY_ERROR : "txn not visible";
                        }
                        UTHBaseFragment.sendPulseEvent$default(uTHBaseFragment, "passbook_txn_history_loaded", CollectionsKt.arrayListOf(strValueOf, str), null, 4, null);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(Function0 function0, Fragment fragment) {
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
    public static final class VVpVRy extends RecyclerView.AXWzg4r {
        public final /* synthetic */ Ref.IntRef aXYSYCVY;

        public VVpVRy(Ref.IntRef intRef) {
            this.aXYSYCVY = intRef;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            Button button;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i10);
            if (!recyclerView.canScrollVertically(-1) && (button = UTHBaseFragment.this.backToTopBT) != null) {
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(button);
            }
            if (recyclerView.canScrollVertically(1)) {
                return;
            }
            UTHBaseFragment.this.onFetchMore();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            if (UTHBaseFragment.this.getRecScrollPosition() < 0) {
                UTHBaseFragment.this.setRecScrollPosition(0);
            }
            UTHBaseFragment uTHBaseFragment = UTHBaseFragment.this;
            uTHBaseFragment.setRecScrollPosition(uTHBaseFragment.getRecScrollPosition() + i11);
            RecyclerView recyclerView2 = UTHBaseFragment.this.passbookEntriesRV;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
                recyclerView2 = null;
            }
            RecyclerView.VI3TfJlk layoutManager = recyclerView2.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
            PBSwipeRefreshLayout pBSwipeRefreshLayout = UTHBaseFragment.this.pbSwipeRefreshLayout;
            if (pBSwipeRefreshLayout != null) {
                pBSwipeRefreshLayout.setCanRefresh(iFindFirstCompletelyVisibleItemPosition < 1);
            }
            int itemViewType = UTHBaseFragment.this.getUthAdapter().getItemViewType(iFindFirstCompletelyVisibleItemPosition);
            boolean zSMxPLer = UTHBaseFragment.this.getUthAdapter().sMxPLer(itemViewType, iFindFirstCompletelyVisibleItemPosition);
            UTHBaseFragment.this.getUthAdapter().nyeBEo(zSMxPLer);
            UTHBaseFragment uTHBaseFragment2 = UTHBaseFragment.this;
            uTHBaseFragment2.passbookHeaderHandlerGeneric(uTHBaseFragment2.getRecScrollPosition(), zSMxPLer, true, i11);
            UTHBaseFragment uTHBaseFragment3 = UTHBaseFragment.this;
            uTHBaseFragment3.uthHeaderHandlerGeneric(uTHBaseFragment3.getRecScrollPosition(), zSMxPLer);
            if (UTHBaseFragment.this.getBackToTopState()) {
                if (iFindFirstCompletelyVisibleItemPosition == -1) {
                    this.aXYSYCVY.element = 0;
                    return;
                }
                this.aXYSYCVY.element = iFindFirstCompletelyVisibleItemPosition;
                UTHBaseFragment.this.txnItemPosition = iFindFirstCompletelyVisibleItemPosition;
                if (iFindFirstCompletelyVisibleItemPosition <= UTHBaseFragment.this.backToCtaDefaultPosition) {
                    UTHBaseFragment.this.txnHeaderCount = 1;
                    UTHBaseFragment.this.setOldTransScroll(false);
                    Button button = UTHBaseFragment.this.backToTopBT;
                    if (button != null) {
                        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(button);
                    }
                    UTHBaseFragment.this.setBackToTopCtaState(false);
                } else {
                    UTHBaseFragment.this.setOldTransScroll(true);
                    UTHBaseFragment.this.backToTopValidator(i11);
                }
                if (itemViewType == 0 || itemViewType == 1) {
                    UTHBaseFragment.this.updateCounterForScrollHeader(itemViewType, i11);
                } else {
                    UTHBaseFragment.this.txnHeaderCount = 1;
                }
            }
            if (recyclerView.canScrollVertically(1)) {
                return;
            }
            UTHBaseFragment.this.onFetchMore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ UTHBaseFragment this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1789MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ UTHBaseFragment njNibPNp;

                public C1789MY3jR(UTHBaseFragment uTHBaseFragment) {
                    this.njNibPNp = uTHBaseFragment;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(String str, Continuation continuation) {
                    UTHBaseFragment.sendPulseEvent$default(this.njNibPNp, "uth_pps_offline_pending_txn_count", CollectionsKt.arrayListOf(String.valueOf(str)), null, 4, null);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UTHBaseFragment uTHBaseFragment, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = uTHBaseFragment;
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
                    Qq2TyU2J ppsOfflinePendingTxnCntPulse = this.this$0.getUthViewModel().getPpsOfflinePendingTxnCntPulse();
                    C1789MY3jR c1789MY3jR = new C1789MY3jR(this.this$0);
                    this.label = 1;
                    if (ppsOfflinePendingTxnCntPulse.collect(c1789MY3jR, this) == coroutine_suspended) {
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

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHBaseFragment.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UTHBaseFragment uTHBaseFragment = UTHBaseFragment.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED;
                MY3jR mY3jR = new MY3jR(uTHBaseFragment, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(uTHBaseFragment, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ UTHBaseFragment this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1790MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ UTHBaseFragment njNibPNp;

                public C1790MY3jR(UTHBaseFragment uTHBaseFragment) {
                    this.njNibPNp = uTHBaseFragment;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Pair pair, Continuation continuation) {
                    if (pair != null) {
                        UTHBaseFragment.sendPulseEvent$default(this.njNibPNp, (String) pair.getFirst(), (ArrayList) pair.getSecond(), null, 4, null);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UTHBaseFragment uTHBaseFragment, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = uTHBaseFragment;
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
                    CWlPQz9u cWlPQz9uCa3iT = this.this$0.getUthViewModel().ca3iT();
                    C1790MY3jR c1790MY3jR = new C1790MY3jR(this.this$0);
                    this.label = 1;
                    if (cWlPQz9uCa3iT.collect(c1790MY3jR, this) == coroutine_suspended) {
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
            return UTHBaseFragment.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UTHBaseFragment uTHBaseFragment = UTHBaseFragment.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED;
                MY3jR mY3jR = new MY3jR(uTHBaseFragment, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(uTHBaseFragment, aAnYcst, mY3jR, this) == coroutine_suspended) {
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

    private final void addInstrumentPassbookSpecificBundleFor(Intent intent) {
        UpiPassbookFragment upiPassbookFragment;
        UpiPassbookSharedViewModel upiViewModel;
        ZKBAd zKBAdPRC4y;
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        if (getPassbookSourceScreen() != net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.UPI_PASSBOOK || !(this instanceof UpiPassbookFragment) || (upiViewModel = (upiPassbookFragment = (UpiPassbookFragment) this).getUpiViewModel()) == null || (zKBAdPRC4y = upiViewModel.pRC4y()) == null || (upiSinglePspBankAccount = (UpiSinglePspBankAccount) zKBAdPRC4y.getValue()) == null) {
            return;
        }
        intent.putExtra("uthUpiBankAccountPassbook", new Gson().toJson(upiSinglePspBankAccount));
        intent.putExtra(CJRConstants.PASS_UTH_SOURCE_SCREEN, CJRConstants.PASS_UTH_SOURCE_SCREEN_UPI_PASSBOOK);
        intent.putExtra(UpiPassbookActivity.EXTRA_IS_CC_UPI_PASSBOOK, upiPassbookFragment.getIsUpiCCPassbook());
    }

    private final void backToTopCtaVisibilityHandler(boolean isScrollingDown) {
        Button button;
        Button button2;
        Button button3;
        Button button4;
        if (!isScrollingDown) {
            Button button5 = this.backToTopBT;
            if (button5 == null || !net.one97.paytm.passbook.utility.NUIvmoc.egsKh(button5) || (button = this.backToTopBT) == null) {
                return;
            }
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(button);
            return;
        }
        if (!this.isBackToTopCtaEnabled || (button2 = this.backToTopBT) == null || net.one97.paytm.passbook.utility.NUIvmoc.egsKh(button2) || (button3 = this.txnUpdateCTA) == null || net.one97.paytm.passbook.utility.NUIvmoc.egsKh(button3) || (button4 = this.backToTopBT) == null) {
            return;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(button4, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void backToTopValidator(int dy) {
        if (getTransactionItemPosition() > this.backToCtaDefaultPosition && !this.isBackToTopCtaEnabled) {
            setBackToTopCtaState(true);
        }
        backToTopCtaVisibilityHandler(dy < 0);
    }

    private final void beginHeaderAnimationScroll(int dy, View view, View menu3dotView) {
        FragmentActivity activity;
        if (dy >= 0 && (activity = getActivity()) != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, net.one97.paytm.passbook.Lx1jI.pass_text_scroll_bottom_to_up);
            if (view != null) {
                view.startAnimation(animationLoadAnimation);
            }
            if (menu3dotView != null) {
                menu3dotView.startAnimation(animationLoadAnimation);
            }
        }
    }

    public static /* synthetic */ void beginHeaderAnimationScroll$default(UTHBaseFragment uTHBaseFragment, int i10, View view, View view2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: beginHeaderAnimationScroll");
        }
        if ((i11 & 4) != 0) {
            view2 = null;
        }
        uTHBaseFragment.beginHeaderAnimationScroll(i10, view, view2);
    }

    private final void buildAccountQuickFilters() {
        List<UthFilterValue> listFetchAccountsInstrumentList;
        if (!GTMLoader.eszJ2B0a.qLLw0g() || (listFetchAccountsInstrumentList = fetchAccountsInstrumentList()) == null) {
            return;
        }
        getUthViewModel().pShAnnp(listFetchAccountsInstrumentList);
    }

    private final List<Entry> fetchTooltipData(List<PassbookSettingsItem> menuSection) {
        Collection collectionEmptyList;
        String deeplink;
        String type;
        if (menuSection == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : menuSection) {
            if (StringsKt.equals(((PassbookSettingsItem) obj).getSectionItemKey(), "passbook.menu.section.payment.history", true)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            List<Entry> entries = ((PassbookSettingsItem) it2.next()).getEntries();
            if (entries != null) {
                collectionEmptyList = new ArrayList();
                for (Object obj2 : entries) {
                    Entry entry = (Entry) obj2;
                    String label = entry != null ? entry.getLabel() : null;
                    if (label != null && label.length() != 0 && (((deeplink = entry.getDeeplink()) != null && deeplink.length() != 0) || ((type = entry.getType()) != null && type.length() != 0))) {
                        collectionEmptyList.add(obj2);
                    }
                }
            } else {
                collectionEmptyList = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList2, collectionEmptyList);
        }
        return arrayList2;
    }

    public static /* synthetic */ void fetchTransactionHistory$default(UTHBaseFragment uTHBaseFragment, boolean z10, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTransactionHistory");
        }
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        uTHBaseFragment.fetchTransactionHistory(z10, i10);
    }

    private final void firePulseForSearchClick(String action) {
        sendPulseEvent$default(this, String.valueOf(action), null, null, 4, null);
    }

    private final HashMap<String, String> generateSearchFilterParamsFromMap(HashMap<String, HashMap<String, ArrayList<String>>> searchFilterMap) {
        String str;
        HashMap<String, String> map = new HashMap<>();
        Iterator<Map.Entry<String, HashMap<String, ArrayList<String>>>> it2 = searchFilterMap.entrySet().iterator();
        while (true) {
            int i10 = 0;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, HashMap<String, ArrayList<String>>> next = it2.next();
            String key = next.getKey();
            HashMap<String, ArrayList<String>> value = next.getValue();
            if (!Intrinsics.areEqual(key, "accountFilter") && !value.isEmpty()) {
                map.put(key, "");
                Set<Map.Entry<String, ArrayList<String>>> setEntrySet = value.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                for (Object obj : setEntrySet) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    String str2 = map.get(key);
                    map.put(key, ((Object) str2) + (i10 == 0 ? (String) entry.getKey() : "," + entry.getKey()));
                    i10 = i11;
                }
            }
        }
        for (Map.Entry<String, HashMap<String, ArrayList<String>>> entry2 : searchFilterMap.entrySet()) {
            String key2 = entry2.getKey();
            HashMap<String, ArrayList<String>> value2 = entry2.getValue();
            if (!Intrinsics.areEqual(key2, "accountFilter") && !value2.isEmpty()) {
                Set<Map.Entry<String, ArrayList<String>>> setEntrySet2 = value2.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
                Iterator<T> it3 = setEntrySet2.iterator();
                while (it3.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it3.next();
                    Collection collection = (Collection) entry3.getValue();
                    if (collection != null && !collection.isEmpty()) {
                        Object key3 = entry3.getKey();
                        Intrinsics.checkNotNullExpressionValue(key3, "<get-key>(...)");
                        String identifierKey = getIdentifierKey((String) key3);
                        if (identifierKey != null) {
                            String str3 = map.get(identifierKey);
                            if (str3 == null || str3.length() == 0) {
                                map.put(identifierKey, "");
                            }
                            ArrayList arrayList = (ArrayList) entry3.getValue();
                            if (arrayList != null) {
                                int i12 = 0;
                                for (Object obj2 : arrayList) {
                                    int i13 = i12 + 1;
                                    if (i12 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    String str4 = (String) obj2;
                                    String str5 = map.get(identifierKey);
                                    if (i12 != 0 || ((str = map.get(identifierKey)) != null && str.length() != 0)) {
                                        str4 = "," + str4;
                                    } else if (str4 == null) {
                                        str4 = "";
                                    }
                                    map.put(identifierKey, ((Object) str5) + str4);
                                    i12 = i13;
                                }
                            }
                        }
                    }
                }
            }
        }
        return map;
    }

    private final String getCategoryForEvent() {
        return "uth_passbook";
    }

    private final String getIdentifierKey(String requestParamKey) {
        int iHashCode = requestParamKey.hashCode();
        if (iHashCode == -2128880438) {
            if (requestParamKey.equals("paytm_postpaid")) {
                return "paytm_postpaidIdentifier";
            }
            return null;
        }
        if (iHashCode == 3262) {
            if (requestParamKey.equals("fd")) {
                return "fdIdentifier";
            }
            return null;
        }
        if (iHashCode == 116014) {
            if (requestParamKey.equals("upi")) {
                return "upiIdentifier";
            }
            return null;
        }
        if (iHashCode == 2128497413 && requestParamKey.equals("upi_credit_card")) {
            return "upiIdentifier";
        }
        return null;
    }

    private final int getTransactionItemPosition() {
        return getUthAdapter().eLbhX59K(this.txnItemPosition) ? (this.txnItemPosition - this.txnHeaderCount) + 1 : this.txnItemPosition - this.txnHeaderCount;
    }

    private final UTHSharedViewModel getUthSharedViewModel() {
        return (UTHSharedViewModel) this.uthSharedViewModel.getValue();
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
                String txnTag = paymentHistoryTransactionItems.getTxnTag();
                Double amount = paymentHistoryTransactionItems.getAmount();
                getUthAdapter().jdF33N(u080f);
                sendPulseEvent$default(this, "hide_result", CollectionsKt.arrayListOf("success", null, strValueOf, txnTag, String.valueOf(amount)), null, 4, null);
            }
            playHideSound();
            return;
        }
        if (hideUnHideResponseState instanceof Gh.AAnYcst.MY3jR) {
            Gh.AAnYcst.MY3jR mY3jR = (Gh.AAnYcst.MY3jR) hideUnHideResponseState;
            mY3jR.eszJ2B0a().invoke();
            Gh.MY3jR mY3jRAXYSYCVY = mY3jR.aXYSYCVY();
            Object objELbhX59K = mY3jR.eLbhX59K();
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

    private final void handleLoaderState(boolean enable) {
        LottieAnimationView lottieAnimationView = null;
        if (enable) {
            LottieAnimationView lottieAnimationView2 = this.bottomLoaderView;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLoaderView");
                lottieAnimationView2 = null;
            }
            lottieAnimationView2.setVisibility(0);
            net.one97.paytm.passbook.utility.RFQ3AA8 rfq3aa8 = net.one97.paytm.passbook.utility.RFQ3AA8.eszJ2B0a;
            LottieAnimationView lottieAnimationView3 = this.bottomLoaderView;
            if (lottieAnimationView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLoaderView");
            } else {
                lottieAnimationView = lottieAnimationView3;
            }
            rfq3aa8.aXYSYCVY(lottieAnimationView);
            return;
        }
        LottieAnimationView lottieAnimationView4 = this.bottomLoaderView;
        if (lottieAnimationView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLoaderView");
            lottieAnimationView4 = null;
        }
        lottieAnimationView4.setVisibility(8);
        net.one97.paytm.passbook.utility.RFQ3AA8 rfq3aa9 = net.one97.paytm.passbook.utility.RFQ3AA8.eszJ2B0a;
        LottieAnimationView lottieAnimationView5 = this.bottomLoaderView;
        if (lottieAnimationView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLoaderView");
        } else {
            lottieAnimationView = lottieAnimationView5;
        }
        rfq3aa9.eLbhX59K(lottieAnimationView);
    }

    private final boolean hasNoVisibleUthItems() {
        Pair pair = (Pair) getUthViewModel().zYD7SXW6().getValue();
        CopyOnWriteArrayList copyOnWriteArrayList = pair != null ? (CopyOnWriteArrayList) pair.getSecond() : null;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty() || (copyOnWriteArrayList != null && copyOnWriteArrayList.isEmpty())) {
            return true;
        }
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            if (((Mg.U080F) it2.next()).zDWsfFRp() == 1) {
                return false;
            }
        }
        return true;
    }

    private final void hideRefreshCTA() {
        Button button = this.txnUpdateCTA;
        if (button == null || !net.one97.paytm.passbook.utility.NUIvmoc.egsKh(button)) {
            return;
        }
        refreshOnValidChatEvent();
        Button button2 = this.txnUpdateCTA;
        if (button2 != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(button2);
        }
    }

    private final void initStickyItemDecorator(View view) {
        p447oi.Lx1jI lx1jI;
        p447oi.Lx1jI lx1jI2 = this.stickyHeaderItemDecorator;
        if (lx1jI2 != null) {
            lx1jI2.dUI84();
        }
        RecyclerView recyclerView = null;
        this.stickyHeaderItemDecorator = null;
        this.stickyHeaderItemDecorator = new p447oi.Lx1jI();
        RecyclerView recyclerView2 = this.passbookEntriesRV;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
        } else {
            recyclerView = recyclerView2;
        }
        Object adapter = recyclerView.getAdapter();
        if (!(adapter instanceof p418ni.MY3jR) || (lx1jI = this.stickyHeaderItemDecorator) == null) {
            return;
        }
        lx1jI.ivfTYNl((oi.Lx1jI.MY3jR) adapter, recyclerView, (p418ni.MY3jR) adapter, view);
    }

    private final void initialisePullToRefresh(final View view) {
        View viewFindViewById = view.findViewById(net.one97.paytm.passbook.U080F.ptr_container);
        if (viewFindViewById != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(viewFindViewById);
        }
        PBSwipeRefreshLayout pBSwipeRefreshLayout = (PBSwipeRefreshLayout) view.findViewById(net.one97.paytm.passbook.U080F.pull_to_refresh_view);
        if (pBSwipeRefreshLayout != null) {
            pBSwipeRefreshLayout.setCanRefresh(false);
        }
        ZKBAd pullToRefreshEnabledState = getPullToRefreshEnabledState();
        if (pullToRefreshEnabledState != null) {
            pullToRefreshEnabledState.observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.JmXmcSi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UTHBaseFragment.initialisePullToRefresh$lambda$5(this.njNibPNp, view, (Boolean) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialisePullToRefresh$lambda$5(UTHBaseFragment uTHBaseFragment, View view, Boolean bool) {
        if (bool.booleanValue()) {
            PBSwipeRefreshLayout pBSwipeRefreshLayout = (PBSwipeRefreshLayout) view.findViewById(net.one97.paytm.passbook.U080F.pull_to_refresh_view);
            uTHBaseFragment.pbSwipeRefreshLayout = pBSwipeRefreshLayout;
            if (pBSwipeRefreshLayout != null) {
                pBSwipeRefreshLayout.setCanRefresh(true);
                pBSwipeRefreshLayout.setOnRefreshListener(uTHBaseFragment.new N1vNRFSd());
                PBPullToRefreshAnimationView pBPullToRefreshAnimationView = (PBPullToRefreshAnimationView) view.findViewById(net.one97.paytm.passbook.U080F.ptr_container);
                if (pBPullToRefreshAnimationView != null) {
                    pBPullToRefreshAnimationView.setPullToRefreshAnimation();
                    pBPullToRefreshAnimationView.oyaOvpOs(pBSwipeRefreshLayout);
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final void initialiseUTHView(View view) {
        ZKBAd zKBAdQ621agW;
        FragmentActivity activity;
        if (getBackToTopState()) {
            this.backToCtaDefaultPosition = GTMLoader.eszJ2B0a.zPJpxWz();
        }
        if (getUthFooterEnabledState() && (activity = getActivity()) != null) {
            net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.rE2D9ww(activity, GTMLoader.eszJ2B0a.ksKCnVS(), (LinearLayoutCompat) view.findViewById(net.one97.paytm.passbook.U080F.uth_footer), (AppCompatImageView) view.findViewById(net.one97.paytm.passbook.U080F.iv_uth_footer));
        }
        Button button = (Button) view.findViewById(net.one97.paytm.passbook.U080F.cta_back_to_top);
        this.backToTopBT = button;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.Jg4Z0Io9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UTHBaseFragment.initialiseUTHView$lambda$7(this.njNibPNp, view2);
                }
            });
        }
        Button button2 = (Button) view.findViewById(net.one97.paytm.passbook.U080F.cta_txn_update);
        if (button2 != null) {
            this.txnUpdateCTA = button2;
            button2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.LksRT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UTHBaseFragment.initialiseUTHView$lambda$9$lambda$8(this.njNibPNp, view2);
                }
            });
        }
        this.passbookEntriesRV = (RecyclerView) view.findViewById(net.one97.paytm.passbook.U080F.rv_uth);
        this.bottomLoaderView = (LottieAnimationView) view.findViewById(net.one97.paytm.passbook.U080F.loader_bottom);
        setupTransactionHistoryRecyclerView();
        initStickyItemDecorator(view);
        getUthViewModel().jbJcSKo(getUTHSearchBarFilterEnabledState());
        getUthViewModel().jbJcSKo(getUTHSearchBarFilterEnabledState());
        getUthViewModel().zYD7SXW6().observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UTHBaseFragment.initialiseUTHView$lambda$12(this.njNibPNp, (Pair) obj);
            }
        }));
        getUthViewModel().utI2b6().observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UTHBaseFragment.initialiseUTHView$lambda$13(this.njNibPNp, (Boolean) obj);
            }
        }));
        getUthViewModel().pz7TsV().observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UTHBaseFragment.initialiseUTHView$lambda$14(this.njNibPNp, (ArrayList) obj);
            }
        }));
        getUthViewModel().njNibPNp().observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UTHBaseFragment.initialiseUTHView$lambda$15(this.njNibPNp, (NetworkCustomError) obj);
            }
        }));
        getUthViewModel().rVVCuD().observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UTHBaseFragment.initialiseUTHView$lambda$16(this.njNibPNp, (Boolean) obj);
            }
        }));
        UTHSharedViewModel uthSharedViewModel = getUthSharedViewModel();
        if (uthSharedViewModel != null && (zKBAdQ621agW = uthSharedViewModel.q621agW()) != null) {
            zKBAdQ621agW.observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UTHBaseFragment.initialiseUTHView$lambda$17(this.njNibPNp, (Pair) obj);
                }
            }));
        }
        getUthViewModel().zigsCJW().observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UTHBaseFragment.initialiseUTHView$lambda$18(this.njNibPNp, (Boolean) obj);
            }
        }));
        getUthViewModel().pdXyh7Bq().observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UTHBaseFragment.initialiseUTHView$lambda$20(this.njNibPNp, (Mg.JQAVH) obj);
            }
        }));
        getUthViewModel().jHUNSAOY(getUTHSearchBarEnabledState());
        ZKBAd rightAnimationInSearchVisibleState = getRightAnimationInSearchVisibleState();
        if (rightAnimationInSearchVisibleState != null) {
            rightAnimationInSearchVisibleState.observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.XR9Xco
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UTHBaseFragment.initialiseUTHView$lambda$21(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        getUthViewModel().mOqPmzTu(getUTHSearchLogoEnabledState());
        getUthViewModel().f6F84m(getUTHFilterLogoEnabledState());
        getUTHMetaData();
        getUthViewModel().ldrPnFf5().observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UTHBaseFragment.initialiseUTHView$lambda$22(this.njNibPNp, (Gh.AAnYcst) obj);
            }
        }));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new XbU7b(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new W7Cnq5(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseUTHView$lambda$12(UTHBaseFragment uTHBaseFragment, Pair pair) {
        Iterable iterable = (Iterable) pair.getSecond();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((Mg.U080F) obj).eLbhX59K() instanceof Mg.W7Cnq5) {
                arrayList.add(obj);
            }
        }
        arrayList.toString();
        try {
            Collection collection = (Collection) pair.getSecond();
            if (collection != null && !collection.isEmpty() && ((CopyOnWriteArrayList) pair.getSecond()).size() > 0) {
                try {
                    if (((Mg.U080F) ((CopyOnWriteArrayList) pair.getSecond()).get(1)).zDWsfFRp() == 24) {
                        uTHBaseFragment.mapperItemVisibleEvent();
                    }
                } catch (Exception unused) {
                }
            }
            p418ni.MY3jR uthAdapter = uTHBaseFragment.getUthAdapter();
            List list = CollectionsKt.toList((Iterable) pair.getSecond());
            net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc listenerItemViewHolder = uTHBaseFragment.getListenerItemViewHolder();
            ZTkvew3 zTkvew3 = uTHBaseFragment.compositionTask;
            if (zTkvew3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("compositionTask");
                zTkvew3 = null;
            }
            uthAdapter.mTWLV(list, listenerItemViewHolder, zTkvew3);
            p447oi.Lx1jI lx1jI = uTHBaseFragment.stickyHeaderItemDecorator;
            if (lx1jI != null) {
                lx1jI.uTIfLNK0();
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseUTHView$lambda$13(UTHBaseFragment uTHBaseFragment, Boolean bool) {
        uTHBaseFragment.txnLoadedState = bool.booleanValue();
        if (!bool.booleanValue()) {
            uTHBaseFragment.pullToRefreshEndState();
            uTHBaseFragment.registerEvents();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseUTHView$lambda$14(UTHBaseFragment uTHBaseFragment, ArrayList arrayList) {
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            p294ji.MY3jR mY3jR = (p294ji.MY3jR) next;
            String str = mY3jR.osx7Pl0E() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jR.eLbhX59K();
            String str2 = mY3jR.ivfTYNl() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jR.aXYSYCVY();
            CuakH3s9.eszJ2B0a.eszJ2B0a(uTHBaseFragment.getContext(), "uth_passbook", "UTH_DEDUPE", CollectionsKt.arrayListOf(str, str2, mY3jR.zDWsfFRp(), mY3jR.eszJ2B0a()), null, "/uth_passbook_myaccounts", (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
            net.one97.paytm.passbook.MY3jR.C1718MY3jR.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY(), "UTH_DEDUPE", String.valueOf(mY3jR.dUI84()), str, str2, mY3jR.zDWsfFRp(), mY3jR.eszJ2B0a(), null, null, 192, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseUTHView$lambda$15(UTHBaseFragment uTHBaseFragment, NetworkCustomError networkCustomError) {
        uTHBaseFragment.handleSessionTimeout();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseUTHView$lambda$16(UTHBaseFragment uTHBaseFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        uTHBaseFragment.handleLoaderState(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseUTHView$lambda$17(UTHBaseFragment uTHBaseFragment, Pair pair) {
        if (((Boolean) pair.getFirst()).booleanValue()) {
            uTHBaseFragment.launchSearch((String) pair.getSecond());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseUTHView$lambda$18(UTHBaseFragment uTHBaseFragment, Boolean bool) {
        boolean z10 = uTHBaseFragment.isToShowRefreshCTA;
        if (bool.booleanValue()) {
            if (uTHBaseFragment.isToShowRefreshCTA) {
                uTHBaseFragment.showTxnUpdateCTA();
            } else {
                uTHBaseFragment.refreshSource = Mg.HicDZW.AUTOMATIC;
                uTHBaseFragment.refreshOnValidChatEvent();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseUTHView$lambda$20(UTHBaseFragment uTHBaseFragment, Mg.JQAVH jqavh) {
        Ig.LNd998w uthRefreshEventModel = uTHBaseFragment.getUthViewModel().getUthRefreshEventModel();
        int i10 = jqavh == null ? -1 : MY3jR.eszJ2B0a[jqavh.ordinal()];
        if (i10 == 1) {
            Mg.HicDZW hicDZW = uTHBaseFragment.refreshSource;
            sendPulseEvent$default(uTHBaseFragment, "uth_passbook_refreshhistory_done", CollectionsKt.arrayListOf("success", String.valueOf(hicDZW != null ? hicDZW.getLabel() : null), String.valueOf(uthRefreshEventModel.eLbhX59K()), String.valueOf(uthRefreshEventModel.eszJ2B0a())), null, 4, null);
        } else if (i10 == 2 || i10 == 3) {
            Mg.HicDZW hicDZW2 = uTHBaseFragment.refreshSource;
            sendPulseEvent$default(uTHBaseFragment, "uth_passbook_refreshhistory_done", CollectionsKt.arrayListOf("failed", String.valueOf(hicDZW2 != null ? hicDZW2.getLabel() : null)), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseUTHView$lambda$21(UTHBaseFragment uTHBaseFragment, Boolean bool) {
        UTHViewModel uthViewModel = uTHBaseFragment.getUthViewModel();
        Intrinsics.checkNotNull(bool);
        uthViewModel.zmu1x(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseUTHView$lambda$22(UTHBaseFragment uTHBaseFragment, Gh.AAnYcst aAnYcst) {
        Intrinsics.checkNotNull(aAnYcst);
        uTHBaseFragment.handleHideUnHideResponse(aAnYcst);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialiseUTHView$lambda$7(UTHBaseFragment uTHBaseFragment, final View view) {
        uTHBaseFragment.logBacktoTopPulseEvent();
        uTHBaseFragment.recScrollPosition = 0;
        RecyclerView recyclerView = uTHBaseFragment.passbookEntriesRV;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
            recyclerView = null;
        }
        recyclerView.scrollToPosition(0);
        view.postDelayed(new Runnable() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                UTHBaseFragment.initialiseUTHView$lambda$7$lambda$6(view);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialiseUTHView$lambda$7$lambda$6(View view) {
        Intrinsics.checkNotNull(view);
        net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialiseUTHView$lambda$9$lambda$8(UTHBaseFragment uTHBaseFragment, View view) {
        uTHBaseFragment.recScrollPosition = 0;
        RecyclerView recyclerView = uTHBaseFragment.passbookEntriesRV;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
            recyclerView = null;
        }
        recyclerView.scrollToPosition(0);
        uTHBaseFragment.refreshSource = Mg.HicDZW.FLOATING_CTA;
        sendPulseEvent$default(uTHBaseFragment, "uth_passbook_refreshhistory_clicked", null, null, 6, null);
    }

    private final void initialiseView(View view) {
        try {
            if (getActivity() != null) {
                initialiseViews(view);
                initialisePullToRefresh(view);
                initialiseUTHView(view);
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    private final boolean isCustomStatusBarEnabled() {
        return Build.VERSION.SDK_INT >= 35 && isOpenedInHomeTab();
    }

    private final void logBacktoTopPulseEvent() {
        sendPulseEvent$default(this, "go_to_top_clicked", CollectionsKt.arrayListOf(String.valueOf(getTransactionItemPosition())), null, 4, null);
    }

    private final void manage3DotMenuVisibility() {
        getUthViewModel().xINpNt2d().observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UTHBaseFragment.manage3DotMenuVisibility$lambda$71(this.njNibPNp, (UthSearchFilterMetaDataModel) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit manage3DotMenuVisibility$lambda$71(UTHBaseFragment uTHBaseFragment, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel) {
        final UTHBaseFragment uTHBaseFragment2;
        final List<PassbookSettingsItem> passbookMenuSections = uthSearchFilterMetaDataModel != null ? uthSearchFilterMetaDataModel.getPassbookMenuSections() : null;
        List<PassbookSettingsItem> list = passbookMenuSections;
        if (list != null && !list.isEmpty()) {
            View view = uTHBaseFragment.get3DotMenuBtn();
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = uTHBaseFragment.get3DotMenuBtn();
            if (view2 != null ? Intrinsics.areEqual(view2.getTag(), (Object) 1) : false) {
                uTHBaseFragment2 = uTHBaseFragment;
            } else {
                uTHBaseFragment2 = uTHBaseFragment;
                sendPulseEvent$default(uTHBaseFragment2, "uth_passbook_menu_visible", CollectionsKt.arrayListOf(null, null, null, null, "carousel view"), null, 4, null);
            }
            View view3 = uTHBaseFragment2.get3DotMenuBtn();
            if (view3 != null) {
                view3.setTag(1);
            }
            uTHBaseFragment2.generateTooltipUI(uTHBaseFragment2.fetchTooltipData(passbookMenuSections));
            View view4 = uTHBaseFragment2.get3DotMenuBtn();
            if (view4 != null) {
                view4.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.AXWzg4r
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        UTHBaseFragment.manage3DotMenuVisibility$lambda$71$lambda$70(this.njNibPNp, passbookMenuSections, view5);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void manage3DotMenuVisibility$lambda$71$lambda$70(UTHBaseFragment uTHBaseFragment, List list, View view) {
        p355lh.N1vNRFSd.eszJ2B0a.q1ORKN(lh.N1vNRFSd.MY3jR.ThreeDotMenu);
        uTHBaseFragment.openMenuBottomSheet(list);
    }

    private final void mapperItemVisibleEvent() {
        if (this.mapperItemVisibleEventPublished) {
            return;
        }
        sendPulseEvent$default(this, "uth_mapper_link_widget_visible", null, "uth_passbook", 2, null);
        this.mapperItemVisibleEventPublished = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFetchMore() {
        if (getUTHCacheEnabledState()) {
            UTHViewModel uthViewModel = getUthViewModel();
            FragmentActivity activity = getActivity();
            uthViewModel.adXMZ(activity != null ? net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity) : false);
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity2)) {
            getUthViewModel().lyNDS();
            return;
        }
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new GU39Hcg(null), 3, null);
    }

    private final void openErrorBottomSheet(String msg) {
        long jAdXMZ;
        final net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR = new net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR();
        String string = getString(net.one97.paytm.passbook.Gyx10a.pb_cannot_hide_this_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        mY3jR.osx7Pl0E(string, msg);
        String string2 = getString(net.one97.paytm.passbook.Gyx10a.pb_got_it);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        mY3jR.ivfTYNl(string2);
        mY3jR.eLbhX59K(false);
        mY3jR.aXYSYCVY(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UTHBaseFragment.openErrorBottomSheet$lambda$28$lambda$27(mY3jR, (net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg) obj);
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
            sendPulseEvent$default(this, "hide_result", CollectionsKt.arrayListOf("failure", msg, String.valueOf(jAdXMZ), paymentHistoryTransactionItems.getTxnTag(), String.valueOf(paymentHistoryTransactionItems.getAmount())), null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openErrorBottomSheet$lambda$28$lambda$27(net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!Intrinsics.areEqual(action, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.MY3jR.eszJ2B0a)) {
            if (!Intrinsics.areEqual(action, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.AAnYcst.eszJ2B0a)) {
                throw new NoWhenBranchMatchedException();
            }
            mY3jR.zDWsfFRp();
        }
        return Unit.INSTANCE;
    }

    private final void openMenuBottomSheet(List<PassbookSettingsItem> menuSection) {
        if (menuSection != null) {
            sendPulseEvent$default(this, "uth_passbook_menu_clicked", CollectionsKt.arrayListOf(p477pi.HicDZW.eszJ2B0a.rjljd6i() ? "sound on" : "sound muted", null, null, null, "carousel view"), null, 4, null);
            Ih.AAnYcst.Companion mY3jR = Ih.AAnYcst.INSTANCE;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            mY3jR.eszJ2B0a(childFragmentManager, menuSection);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    private final void processMetadata(UthSearchFilterMetaDataModel uthSearchFilterMetaDataResponse) {
        List<UthFilter> filters;
        SearchFilterMapHandler searchFilterMapHandler;
        this.uthSearchFilterMetaDataModel = handleMetadata(uthSearchFilterMetaDataResponse.clone());
        if (getPassbookSourceScreen() != net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.UPI_PASSBOOK) {
            if (getPassbookSourceScreen() == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME) {
                return;
            } else {
                return;
            }
        }
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        if (!gTMLoader.ewis9() || !gTMLoader.smw6jwGK()) {
            if (getPassbookSourceScreen() == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME || !GTMLoader.eszJ2B0a.wbdsoq()) {
                return;
            }
        }
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = this.uthSearchFilterMetaDataModel;
        if (uthSearchFilterMetaDataModel == null || (filters = uthSearchFilterMetaDataModel.getFilters()) == null || (searchFilterMapHandler = this.searchFilterMapHandler) == null) {
            return;
        }
        searchFilterMapHandler.eTQUrp(filters);
    }

    public static /* synthetic */ void refreshData$default(UTHBaseFragment uTHBaseFragment, int i10, boolean z10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshData");
        }
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        uTHBaseFragment.refreshData(i10, z10);
    }

    private final void refreshPage(int position, boolean onRefresh, int refreshDelay) {
        UTHViewModel.p6iT88D(getUthViewModel(), false, 1, null);
        getUthViewModel().pWVfDNv(position);
        fetchTransactionHistory(onRefresh, refreshDelay);
        getUTHMetaData();
    }

    public static /* synthetic */ void refreshPage$default(UTHBaseFragment uTHBaseFragment, int i10, boolean z10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshPage");
        }
        if ((i12 & 1) != 0) {
            i10 = -1;
        }
        uTHBaseFragment.refreshPage(i10, z10, i11);
    }

    private final void registerEvents() {
        if (this.eventFluxJob == null) {
            ArrayList arrayList = new ArrayList();
            if (isChatEventEnabled() && Intrinsics.areEqual(getUthViewModel().gW1Jxr().getAutoRefreshEnabled(), Boolean.TRUE)) {
                arrayList.add(EventType.CHAT_EVENT);
            }
            if (GTMLoader.eszJ2B0a.mtvoSHYx()) {
                arrayList.add(EventType.PASSBOOK_OFFLINE_TRANSACTION_STATUS_UI_EVENT);
            }
            arrayList.add(EventType.PB_TAG_UPDATE);
            this.eventFluxJob = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.rJCQt16(new JQAVH(), arrayList, new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.VVpVRy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(UTHBaseFragment.registerEvents$lambda$65((com.paytm.eventflux.sdk.MY3jR) obj));
                }
            }, new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.U080F
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(UTHBaseFragment.registerEvents$lambda$67(this.njNibPNp, (com.paytm.eventflux.sdk.MY3jR) obj));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean registerEvents$lambda$65(com.paytm.eventflux.sdk.MY3jR it2) {
        ChatEnrichedData enrichedData;
        Intrinsics.checkNotNullParameter(it2, "it");
        com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = it2.eszJ2B0a();
        ChatEventModel chatEventModel = gU39HcgEszJ2B0a instanceof ChatEventModel ? (ChatEventModel) gU39HcgEszJ2B0a : null;
        return !(chatEventModel == null || (enrichedData = chatEventModel.getEnrichedData()) == null || enrichedData.isCurrentUserSender()) || it2.eLbhX59K() == EventType.PB_TAG_UPDATE || it2.eLbhX59K() == EventType.PASSBOOK_OFFLINE_TRANSACTION_STATUS_UI_EVENT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean registerEvents$lambda$67(UTHBaseFragment uTHBaseFragment, com.paytm.eventflux.sdk.MY3jR it2) {
        androidx.lifecycle.VI3TfJlk lifecycle;
        androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcstAXYSYCVY;
        String sourceTxnID;
        androidx.lifecycle.VI3TfJlk lifecycle2;
        androidx.lifecycle.VI3TfJlk lifecycle3;
        androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcstAXYSYCVY2;
        Intrinsics.checkNotNullParameter(it2, "it");
        Objects.toString(it2);
        com.paytm.eventflux.sdk.HicDZW hicDZWELbhX59K = it2.eLbhX59K();
        if (hicDZWELbhX59K == EventType.PB_TAG_UPDATE) {
            com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = it2.eszJ2B0a();
            Intrinsics.checkNotNull(gU39HcgEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.passbook.PassbookTagUpdate");
            if (((PassbookTagUpdate) gU39HcgEszJ2B0a).isTagUpdated()) {
                uTHBaseFragment.isTagUpdated = true;
            }
        } else {
            if (hicDZWELbhX59K == EventType.CHAT_EVENT) {
                FragmentActivity activity = uTHBaseFragment.getActivity();
                if (activity != null && (lifecycle3 = activity.getLifecycle()) != null && (aAnYcstAXYSYCVY2 = lifecycle3.aXYSYCVY()) != null && aAnYcstAXYSYCVY2.isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED)) {
                    UTHViewModel uthViewModel = uTHBaseFragment.getUthViewModel();
                    com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a2 = it2.eszJ2B0a();
                    uthViewModel.xnFvJEz(gU39HcgEszJ2B0a2 instanceof ChatEventModel ? (ChatEventModel) gU39HcgEszJ2B0a2 : null);
                }
            } else if (hicDZWELbhX59K == EventType.PASSBOOK_OFFLINE_TRANSACTION_STATUS_UI_EVENT) {
                FragmentActivity activity2 = uTHBaseFragment.getActivity();
                Objects.toString((activity2 == null || (lifecycle2 = activity2.getLifecycle()) == null) ? null : lifecycle2.aXYSYCVY());
                FragmentActivity activity3 = uTHBaseFragment.getActivity();
                if (activity3 != null && (lifecycle = activity3.getLifecycle()) != null && (aAnYcstAXYSYCVY = lifecycle.aXYSYCVY()) != null && aAnYcstAXYSYCVY.isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED)) {
                    com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a3 = it2.eszJ2B0a();
                    OfflineTransactionStatusUIUpdate offlineTransactionStatusUIUpdate = gU39HcgEszJ2B0a3 instanceof OfflineTransactionStatusUIUpdate ? (OfflineTransactionStatusUIUpdate) gU39HcgEszJ2B0a3 : null;
                    if (offlineTransactionStatusUIUpdate != null && (sourceTxnID = offlineTransactionStatusUIUpdate.getSourceTxnID()) != null) {
                        p657vh.MY3jR.eszJ2B0a.oZ7qYn(sourceTxnID);
                        uTHBaseFragment.getUthViewModel().kEFka3(sourceTxnID);
                    }
                }
            }
        }
        return true;
    }

    public static /* synthetic */ void removePaymentHistoryItem$default(UTHBaseFragment uTHBaseFragment, Mg.U080F u080f, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removePaymentHistoryItem");
        }
        if ((i10 & 1) != 0) {
            u080f = uTHBaseFragment.itemToRemove;
        }
        uTHBaseFragment.removePaymentHistoryItem(u080f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removePaymentHistoryItem$lambda$69(UTHBaseFragment uTHBaseFragment, Mg.U080F u080f) {
        net.one97.paytm.passbook.v2.util.Lx1jI.eszJ2B0a.osx7Pl0E(true);
        uTHBaseFragment.showSuccessSnackBar();
        if (u080f != null) {
            uTHBaseFragment.getUthAdapter().eImdmIyv(u080f);
        }
        uTHBaseFragment.getUthViewModel().gCEutX();
        uTHBaseFragment.getUthViewModel().fUgw8K(u080f);
    }

    private final void searchFilterMapHandler() {
        this.searchFilterMapHandler = new SearchFilterMapHandler(getPassbookSourceScreen() == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.UPI_PASSBOOK ? p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK : "uth_passbook", new Bv3FS());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendPulseEvent$default(UTHBaseFragment uTHBaseFragment, String str, ArrayList arrayList, String str2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendPulseEvent");
        }
        if ((i10 & 2) != 0) {
            arrayList = null;
        }
        if ((i10 & 4) != 0) {
            str2 = p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK;
        }
        uTHBaseFragment.sendPulseEvent(str, arrayList, str2);
    }

    private final void setAnimations() {
        this.compositionTask = com.airbnb.lottie.AXWzg4r.fk0tr(getContext(), GTMLoader.eszJ2B0a.dhljW());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBackToTopCtaState(boolean enable) {
        this.isBackToTopCtaEnabled = enable;
    }

    private final void setStatusBar(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (isCustomStatusBarEnabled()) {
            View viewFindViewById = view.findViewById(net.one97.paytm.passbook.U080F.uth_status_bar);
            this.statusBarView = viewFindViewById;
            if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
                layoutParams.height = Ac.XbU7b.eszJ2B0a.eszJ2B0a(getActivity(), false);
                View view2 = this.statusBarView;
                if (view2 != null) {
                    view2.setLayoutParams(layoutParams);
                }
            }
            View view3 = this.statusBarView;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        }
    }

    private final void setupToolbar(View view) {
        FrameLayout frameLayout = (FrameLayout) view.findViewById(net.one97.paytm.passbook.U080F.pb_toolbar_container);
        if (frameLayout != null) {
            frameLayout.addView(getLayoutInflater().inflate(getToolbarResourceId(), (ViewGroup) null));
        }
    }

    private final void setupTransactionHistoryRecyclerView() {
        RecyclerView recyclerView;
        LottieAnimationView lottieAnimationView;
        final Ref.IntRef intRef = new Ref.IntRef();
        getUthViewModel().dq5uT66(getPassbookSourceScreen());
        setUthAdapter(new p418ni.MY3jR(this, getUthViewModel().getIsGenericUTHPassbook(), false, getToNotShowFirstMonthLabelState(), getPassbookSourceScreen() == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.UPI_PASSBOOK ? CJRConstants.PASS_UTH_SOURCE_SCREEN_UPI_PASSBOOK : CJRConstants.PASS_UTH_SOURCE_SCREEN_PASSBOOK_LANDING, showTxnTagInListing(), isSwipeEnabledInListing(), 4, null));
        RecyclerView recyclerView2 = this.passbookEntriesRV;
        RecyclerView recyclerView3 = null;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        RecyclerView recyclerView4 = this.passbookEntriesRV;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
            recyclerView4 = null;
        }
        recyclerView4.setAdapter(getUthAdapter());
        RecyclerView recyclerView5 = this.passbookEntriesRV;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
            recyclerView = null;
        } else {
            recyclerView = recyclerView5;
        }
        p418ni.MY3jR uthAdapter = getUthAdapter();
        LottieAnimationView lottieAnimationView2 = this.bottomLoaderView;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLoaderView");
            lottieAnimationView = null;
        } else {
            lottieAnimationView = lottieAnimationView2;
        }
        p447oi.GU39Hcg.eLbhX59K(recyclerView, uthAdapter, new p447oi.XbU7b(lottieAnimationView, null, true, 2, null), false, 8, null);
        ZKBAd listForUpperWidget = getListForUpperWidget();
        if (listForUpperWidget != null) {
            listForUpperWidget.observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.NUIvmoc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UTHBaseFragment.setupTransactionHistoryRecyclerView$lambda$34(this.njNibPNp, intRef, (Pair) obj);
                }
            }));
        }
        getUthViewModel().xINpNt2d().observe(getViewLifecycleOwner(), new Lx1jI(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UTHBaseFragment.setupTransactionHistoryRecyclerView$lambda$35(this.njNibPNp, (UthSearchFilterMetaDataModel) obj);
            }
        }));
        this.recScrollPosition = 0;
        RecyclerView recyclerView6 = this.passbookEntriesRV;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
            recyclerView6 = null;
        }
        recyclerView6.addOnScrollListener(new VVpVRy(intRef));
        SFMiYa sFMiYa = new SFMiYa();
        RecyclerView recyclerView7 = this.passbookEntriesRV;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
        } else {
            recyclerView3 = recyclerView7;
        }
        recyclerView3.addOnLayoutChangeListener(sFMiYa);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupTransactionHistoryRecyclerView$lambda$34(UTHBaseFragment uTHBaseFragment, Ref.IntRef intRef, Pair pair) {
        if (pair != null) {
            p418ni.MY3jR uthAdapter = uTHBaseFragment.getUthAdapter();
            List mutableList = CollectionsKt.toMutableList((Collection) pair.getSecond());
            ArrayList arrayList = mutableList instanceof ArrayList ? (ArrayList) mutableList : null;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            uthAdapter.wtGiK9b(arrayList, uTHBaseFragment.getListenerFirstWidget());
            if (((Boolean) pair.getFirst()).booleanValue()) {
                uTHBaseFragment.scrollToTop();
                intRef.element = 0;
                uTHBaseFragment.buildAccountQuickFilters();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupTransactionHistoryRecyclerView$lambda$35(UTHBaseFragment uTHBaseFragment, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel) {
        uTHBaseFragment.buildAccountQuickFilters();
        return Unit.INSTANCE;
    }

    private final void showSuccessSnackBar() {
        FragmentActivity activity = getActivity();
        PaytmActivity paytmActivity = activity instanceof PaytmActivity ? (PaytmActivity) activity : null;
        if (paytmActivity != null) {
            B7egvu b7egvu = B7egvu.eszJ2B0a;
            String string = getString(net.one97.paytm.passbook.Gyx10a.pb_payment_hidden_successfully);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int i10 = net.one97.paytm.passbook.SFMiYa.txn_success_inverse_themed;
            int iDUI84 = UvR31Td.dUI84(paytmActivity, net.one97.paytm.passbook.Bv3FS.backgroundPositiveStrong);
            boolean z10 = true;
            if (!isCustomStatusBarEnabled()) {
                BaseActivity baseActivity = paytmActivity instanceof BaseActivity ? (BaseActivity) paytmActivity : null;
                if (baseActivity == null || !baseActivity.customStatusbarEnabled()) {
                    z10 = false;
                }
            }
            b7egvu.osx7Pl0E(paytmActivity, string, i10, iDUI84, z10);
        }
    }

    private final void showTxnUpdateCTA() {
        Button button = this.backToTopBT;
        if (button != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(button);
        }
        Button button2 = this.txnUpdateCTA;
        if (button2 != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(button2, false, 1, null);
        }
        sendPulseEvent$default(this, "uth_passbook_refreshhistory_available", null, null, 6, null);
    }

    private final void syncQuickFilterToFilterMap() {
        List<UthFilter> filters;
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel;
        List<UthFilter> filters2;
        Object next;
        UthFilterValue uthFilterValueRq4qoQ = getUthViewModel().rq4qoQ();
        Object obj = null;
        if (uthFilterValueRq4qoQ == null) {
            SearchFilterMapHandler searchFilterMapHandler = this.searchFilterMapHandler;
            if (searchFilterMapHandler != null) {
                searchFilterMapHandler.bsO5Vo().remove("accountFilter");
                UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel2 = this.uthSearchFilterMetaDataModel;
                if (uthSearchFilterMetaDataModel2 == null || (filters = uthSearchFilterMetaDataModel2.getFilters()) == null) {
                    return;
                }
                for (Object obj2 : filters) {
                    if (Intrinsics.areEqual(((UthFilter) obj2).getRequestParam(), "accountFilter")) {
                        obj = obj2;
                        break;
                    }
                }
                UthFilter uthFilter = (UthFilter) obj;
                if (uthFilter != null) {
                    List<UthFilterValue> values = uthFilter.getValues();
                    if (values != null) {
                        Iterator<T> it2 = values.iterator();
                        while (it2.hasNext()) {
                            ((UthFilterValue) it2.next()).setSelected(false);
                        }
                    }
                    uthFilter.setSelected(false);
                    return;
                }
                return;
            }
            return;
        }
        SearchFilterMapHandler searchFilterMapHandler2 = this.searchFilterMapHandler;
        if (searchFilterMapHandler2 == null || (uthSearchFilterMetaDataModel = this.uthSearchFilterMetaDataModel) == null || (filters2 = uthSearchFilterMetaDataModel.getFilters()) == null) {
            return;
        }
        Iterator<T> it3 = filters2.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (!Intrinsics.areEqual(((UthFilter) next).getRequestParam(), "accountFilter"));
        UthFilter uthFilter2 = (UthFilter) next;
        if (uthFilter2 != null) {
            String strEszJ2B0a = p477pi.Lx1jI.eszJ2B0a.eszJ2B0a(uthFilterValueRq4qoQ);
            List<UthFilterValue> values2 = uthFilter2.getValues();
            if (values2 != null) {
                for (Object obj3 : values2) {
                    UthFilterValue uthFilterValue = (UthFilterValue) obj3;
                    if (uthFilterValue.getFilterIdentifier() != null && Intrinsics.areEqual(p477pi.Lx1jI.eszJ2B0a.eszJ2B0a(uthFilterValue), strEszJ2B0a)) {
                        obj = obj3;
                        break;
                    }
                }
                UthFilterValue uthFilterValue2 = (UthFilterValue) obj;
                if (uthFilterValue2 != null) {
                    searchFilterMapHandler2.sgXstV(searchFilterMapHandler2.fk0tr(searchFilterMapHandler2.gA0EO(searchFilterMapHandler2.bsO5Vo())));
                    List<UthFilterValue> values3 = uthFilter2.getValues();
                    if (values3 != null) {
                        Iterator<T> it4 = values3.iterator();
                        while (it4.hasNext()) {
                            ((UthFilterValue) it4.next()).setSelected(false);
                        }
                    }
                    uthFilterValue2.setSelected(true);
                    uthFilter2.setSelected(true);
                    searchFilterMapHandler2.ceTXybVl(uthFilter2, uthFilterValue2);
                    searchFilterMapHandler2.myMyVU(searchFilterMapHandler2.fk0tr(searchFilterMapHandler2.gA0EO(searchFilterMapHandler2.sMxPLer())));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCounterForScrollHeader(int getItemType, int verticalScroll) {
        if (getItemType == 0 || getItemType == 1) {
            int i10 = this.txnHeaderCount;
            this.txnHeaderCount = verticalScroll > 0 ? i10 + 1 : i10 - 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateDataForSearchFilter$default(UTHBaseFragment uTHBaseFragment, HashMap map, List list, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateDataForSearchFilter");
        }
        if ((i10 & 2) != 0) {
            list = null;
        }
        uTHBaseFragment.updateDataForSearchFilter(map, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UthFilter updateDataForSearchFilter$lambda$42$lambda$38$lambda$37(UthFilter uthFilter, UthFilter it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.getRequestParam(), uthFilter.getRequestParam()) ? uthFilter : it2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uthHeaderHandlerGeneric(int recScrollPosition, boolean isScrollingInUTH) {
        boolean z10 = this.isToShowRefreshCTA;
        if (z10 && (recScrollPosition <= 0 || !isScrollingInUTH)) {
            this.isToShowRefreshCTA = false;
            hideRefreshCTA();
        } else {
            if (z10 || recScrollPosition <= 0 || !isScrollingInUTH) {
                return;
            }
            this.isToShowRefreshCTA = true;
        }
    }

    public void accountsLoadedState(boolean isLoaded) {
        this.accountsLoadedState = isLoaded;
    }

    public List<UthFilterValue> fetchAccountsInstrumentList() {
        return null;
    }

    public final void fetchTransactionHistory(boolean isPulledToRefresh, int refreshDelay) {
        if (getUTHCacheEnabledState()) {
            UTHViewModel uthViewModel = getUthViewModel();
            FragmentActivity activity = getActivity();
            uthViewModel.quq9gmL(isPulledToRefresh, activity != null ? net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity) : false);
        } else {
            UTHViewModel uthViewModel2 = getUthViewModel();
            FragmentActivity activity2 = getActivity();
            uthViewModel2.fgJ48(activity2 != null ? net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity2) : false, refreshDelay);
        }
    }

    public final void fireDeeplink(String deeplink) {
        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().fireDeeplink(deeplink, getActivity());
    }

    public void generateTooltipUI(List<Entry> filterList) {
        Intrinsics.checkNotNullParameter(filterList, "filterList");
    }

    public View get3DotMenuBtn() {
        return null;
    }

    public abstract boolean getBackToTopState();

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public FragmentActivity getContainerActivity() {
        return getActivity();
    }

    public abstract boolean getGenericUTHState();

    public boolean getIsUpiCCPassbook() {
        return false;
    }

    public abstract ZKBAd getListForUpperWidget();

    public abstract net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR getListenerFirstWidget();

    public abstract net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc getListenerItemViewHolder();

    public String getOpenSourcePassbook() {
        return null;
    }

    public JsonObject getParamsUTH() {
        return null;
    }

    public abstract net.one97.paytm.passbook.uthlisting.ui.view.MY3jR getPassbookSourceScreen();

    /* JADX INFO: renamed from: getPoweredByLogo, reason: from getter */
    public final Drawable getLogoPoweredBy() {
        return this.logoPoweredBy;
    }

    public ZKBAd getPullToRefreshEnabledState() {
        return null;
    }

    public final int getRecScrollPosition() {
        return this.recScrollPosition;
    }

    public ZKBAd getRightAnimationInSearchVisibleState() {
        return null;
    }

    public ImageView getStickyHeaderToolbarRightButton() {
        return null;
    }

    public View getStickyHeaderToolbarSettings() {
        return null;
    }

    public int getStickyToolbarOffset() {
        return 0;
    }

    public String getTextForRootHeaderRecent() {
        return null;
    }

    public abstract Pair<Boolean, String> getTitleDataUTHSection();

    /* JADX INFO: renamed from: getTitleOfToolbarForStickyHeader */
    public abstract TextView getTvToolbar();

    /* JADX INFO: renamed from: getTitleUpperSection */
    public abstract String getBankName();

    public abstract boolean getToNotShowFirstMonthLabelState();

    public abstract int getToolbarResourceId();

    public abstract String getToolbarTitleDefault();

    public abstract boolean getUTHCacheEnabledState();

    public abstract boolean getUTHFilterLogoEnabledState();

    public final void getUTHMetaData() {
        if (getUTHSearchBarEnabledState() || getUTHSearchLogoEnabledState()) {
            searchFilterMapHandler();
            UTHViewModel uthViewModel = getUthViewModel();
            String textForRootHeaderRecent = getTextForRootHeaderRecent();
            if (textForRootHeaderRecent == null) {
                textForRootHeaderRecent = "";
            }
            uthViewModel.idA9qq(textForRootHeaderRecent);
            UTHViewModel.gmzPK(getUthViewModel(), false, false, 3, null);
        }
    }

    public abstract boolean getUTHSearchBarEnabledState();

    public abstract boolean getUTHSearchBarFilterEnabledState();

    public abstract boolean getUTHSearchLogoEnabledState();

    public final UTHSharedViewModel getUTHSharedViewModel() {
        return getUthSharedViewModel();
    }

    public final p418ni.MY3jR getUthAdapter() {
        p418ni.MY3jR mY3jR = this.uthAdapter;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uthAdapter");
        return null;
    }

    public boolean getUthFooterEnabledState() {
        return false;
    }

    public final UTHViewModel getUthViewModel() {
        return (UTHViewModel) this.uthViewModel.getValue();
    }

    public void handleDownloadButtonVisible() {
        CuakH3s9.eszJ2B0a.eszJ2B0a(getContext(), "uth_passbook", "uth_statement_icon_visible", null, null, "/uth_passbook_myaccounts", (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void handleDownloadClick(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        CuakH3s9.eszJ2B0a.eszJ2B0a(getContext(), "uth_passbook", "uth_statement_icon_clicked", null, null, "/uth_passbook_myaccounts", (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().fireDeeplink(deeplink, getActivity());
    }

    public final UthSearchFilterMetaDataModel handleMetadata(UthSearchFilterMetaDataModel uthSearchFilterMetaDataResponse) {
        UthFilter uthFilter;
        Search search;
        Search search2;
        List<UthFilter> filters;
        Object next;
        ArrayList arrayList;
        try {
            List<SearchField> searchFields = null;
            if (!(this instanceof UpiPassbookFragment)) {
                List<UthFilterValue> listFetchAccountsInstrumentList = GTMLoader.eszJ2B0a.rJZoEBN() ? fetchAccountsInstrumentList() : null;
                net.one97.paytm.passbook.v2.util.W7Cnq5 w7Cnq5 = net.one97.paytm.passbook.v2.util.W7Cnq5.eszJ2B0a;
                String string = getString(net.one97.paytm.passbook.Gyx10a.pb_payment_source);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                w7Cnq5.eLbhX59K(uthSearchFilterMetaDataResponse, listFetchAccountsInstrumentList, string);
            } else if (uthSearchFilterMetaDataResponse != null) {
                List<UthFilter> filters2 = uthSearchFilterMetaDataResponse.getFilters();
                if (filters2 != null) {
                    arrayList = new ArrayList();
                    for (Object obj : filters2) {
                        if (!Intrinsics.areEqual(((UthFilter) obj).getRequestParam(), "accountFilter")) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                uthSearchFilterMetaDataResponse.setFilters(arrayList);
            }
            if (uthSearchFilterMetaDataResponse == null || (filters = uthSearchFilterMetaDataResponse.getFilters()) == null) {
                uthFilter = null;
            } else {
                Iterator<T> it2 = filters.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((UthFilter) next).getRequestParam(), "date"));
                uthFilter = (UthFilter) next;
            }
            if (!GTMLoader.eszJ2B0a.jcL6PiUV() && uthFilter != null) {
                uthFilter.setActive(Boolean.FALSE);
            }
            List<UthFilter> filters3 = uthSearchFilterMetaDataResponse != null ? uthSearchFilterMetaDataResponse.getFilters() : null;
            if (filters3 != null && !filters3.isEmpty()) {
                List<UthFilter> filters4 = uthSearchFilterMetaDataResponse != null ? uthSearchFilterMetaDataResponse.getFilters() : null;
                Intrinsics.checkNotNull(filters4, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.passbook.beans.searchFilterV2.UthFilter>");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : (ArrayList) filters4) {
                    if (Intrinsics.areEqual(((UthFilter) obj2).isActive(), Boolean.TRUE)) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.size() > 1) {
                    CollectionsKt.sortWith(arrayList2, new AAnYcst());
                }
                uthSearchFilterMetaDataResponse.setFilters(arrayList2);
            }
            List<SearchField> searchFields2 = (uthSearchFilterMetaDataResponse == null || (search2 = uthSearchFilterMetaDataResponse.getSearch()) == null) ? null : search2.getSearchFields();
            if (searchFields2 != null && !searchFields2.isEmpty()) {
                if (uthSearchFilterMetaDataResponse != null && (search = uthSearchFilterMetaDataResponse.getSearch()) != null) {
                    searchFields = search.getSearchFields();
                }
                Intrinsics.checkNotNull(searchFields, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.passbook.beans.searchFilterV2.SearchField>");
                ArrayList arrayList3 = (ArrayList) searchFields;
                if (arrayList3.size() > 1) {
                    CollectionsKt.sortWith(arrayList3, new RFQ3AA8());
                }
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        if (uthSearchFilterMetaDataResponse != null) {
            net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a.oyaOvpOs(uthSearchFilterMetaDataResponse);
        }
        return uthSearchFilterMetaDataResponse;
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void handleOnFilterMetaDataClicked(UthSearchFilterMetaDataModel uthSearchFilterMetaDataResponse) {
        List<UthFilter> filters;
        Intrinsics.checkNotNullParameter(uthSearchFilterMetaDataResponse, "uthSearchFilterMetaDataResponse");
        sendPulseEvent$default(this, "uth_filtericon_clicked", null, null, 6, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (!GTMLoader.eszJ2B0a.xtQACAHT() && !net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity)) {
                showNoInternetError();
                return;
            }
            processMetadata(uthSearchFilterMetaDataResponse);
            syncQuickFilterToFilterMap();
            UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = this.uthSearchFilterMetaDataModel;
            net.one97.paytm.passbook.search.fragment.XbU7b xbU7bAXYSYCVY = (uthSearchFilterMetaDataModel == null || (filters = uthSearchFilterMetaDataModel.getFilters()) == null) ? null : net.one97.paytm.passbook.search.fragment.XbU7b.Companion.aXYSYCVY(net.one97.paytm.passbook.search.fragment.XbU7b.INSTANCE, filters, false, false, 6, null);
            if (xbU7bAXYSYCVY != null) {
                xbU7bAXYSYCVY.wfoNLtWI(this.searchFilterMapHandler);
            }
            if (xbU7bAXYSYCVY != null) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                xbU7bAXYSYCVY.show(childFragmentManager, xbU7bAXYSYCVY.getTag());
            }
        }
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void handleOnSearchClicked(UthSearchFilterMetaDataModel uthSearchFilterMetaDataResponse, String action) {
        UthFilter uthFilter;
        List<UthFilter> filters;
        Object next;
        Intrinsics.checkNotNullParameter(uthSearchFilterMetaDataResponse, "uthSearchFilterMetaDataResponse");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            firePulseForSearchClick(action);
            processMetadata(uthSearchFilterMetaDataResponse);
            if (getUthViewModel().rq4qoQ() == null) {
                Intent intent = new Intent(activity, (Class<?>) SearchTransactionHistory.class);
                addInstrumentPassbookSpecificBundleFor(intent);
                startActivity(intent);
                activity.overridePendingTransition(net.one97.paytm.passbook.Lx1jI.slide_in_up, net.one97.paytm.passbook.Lx1jI.slide_out_up);
                return;
            }
            syncQuickFilterToFilterMap();
            SearchFilterMapHandler searchFilterMapHandler = this.searchFilterMapHandler;
            if (searchFilterMapHandler != null) {
                HashMap mapGenerateSearchFilterParamsFromMap = generateSearchFilterParamsFromMap(searchFilterMapHandler.bsO5Vo());
                UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = this.uthSearchFilterMetaDataModel;
                if (uthSearchFilterMetaDataModel == null || (filters = uthSearchFilterMetaDataModel.getFilters()) == null) {
                    uthFilter = null;
                } else {
                    Iterator<T> it2 = filters.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(((UthFilter) next).getRequestParam(), "accountFilter"));
                    uthFilter = (UthFilter) next;
                }
                if (uthFilter != null) {
                    mapGenerateSearchFilterParamsFromMap = p477pi.Lx1jI.eszJ2B0a.eLbhX59K(mapGenerateSearchFilterParamsFromMap, CollectionsKt.listOf(uthFilter));
                }
                updateDataForSearchFilter(mapGenerateSearchFilterParamsFromMap, uthFilter != null ? CollectionsKt.listOf(uthFilter) : null);
            }
        }
    }

    public final void handleSessionTimeout() {
        if (this.sessionExpiredState) {
            return;
        }
        this.sessionExpiredState = true;
        net.one97.paytm.passbook.utility.JQAVH.rtsRj.pVONR3(getActivity(), null, null, false, true);
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void handleSpendMoneyRefresh(String headerDate) {
        Intrinsics.checkNotNullParameter(headerDate, "headerDate");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity)) {
                getUthViewModel().t6vEnjR(headerDate);
            } else {
                showNoInternetError();
            }
        }
    }

    public final void hideLoaderView() {
        p293jh.MY3jR mY3jR = this.centralLoaderView;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
    }

    public final void hideTxn(Mg.U080F item, Function0<Unit> dragToHide, Function0<Unit> closeBtmSheet) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(dragToHide, "dragToHide");
        Intrinsics.checkNotNullParameter(closeBtmSheet, "closeBtmSheet");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new LNd998w(item, dragToHide, closeBtmSheet, null), 3, null);
    }

    public abstract void initialiseViews(View view);

    /* JADX INFO: renamed from: isCCupi */
    public boolean getIsCCupi() {
        return false;
    }

    public boolean isChatEventEnabled() {
        return false;
    }

    /* JADX INFO: renamed from: isOldTransScroll, reason: from getter */
    public final boolean getIsOldTransScroll() {
        return this.isOldTransScroll;
    }

    public boolean isOpenedInHomeTab() {
        return false;
    }

    public boolean isSwipeEnabledInListing() {
        return false;
    }

    public final void launchSearch(String action) {
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) getUthViewModel().xINpNt2d().getValue();
        if (uthSearchFilterMetaDataModel != null) {
            handleOnSearchClicked(uthSearchFilterMetaDataModel, action);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (data != null) {
            data.getStringExtra("error_msg");
        }
        if (requestCode == 3) {
            this.sessionExpiredState = false;
            fetchTransactionHistory$default(this, false, 1, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.passbook.VI3TfJlk.fragment_uth_base, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        net.one97.paytm.passbook.ptl.domain.MY3jR.eszJ2B0a.aXYSYCVY(null);
        IDClkQ0 iDClkQ0 = this.eventFluxJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        super.onDestroyView();
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void onMapperItemClicked(String deeplink) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        if (deeplink.length() == 0 || (activity = getActivity()) == null || activity.isFinishing() || !isAdded()) {
            return;
        }
        sendPulseEvent$default(this, "uth_mapper_link_widget_clicked", null, "uth_passbook", 2, null);
        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().fireDeeplink(deeplink, getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isTagUpdated) {
            this.isTagUpdated = false;
            refreshPageAfterTagUpdate();
        }
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void onRetryClicked() {
        FragmentActivity activity = getActivity();
        if (activity == null || !net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity)) {
            showNoInternetError();
            return;
        }
        this.refreshSource = Mg.HicDZW.RETRY_CTA;
        getUthViewModel().sKXAQ1t(false, getUthViewModel().getQueryParamDefault());
        sendPulseEvent$default(this, "uth_passbook_refreshhistory_retried", null, null, 6, null);
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void onShowMoreClicked() {
        p418ni.MY3jR.InterfaceC2132MY3jR.C2133MY3jR.eszJ2B0a(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String strUTIfLNK0;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        UTHViewModel uthViewModel = getUthViewModel();
        FragmentActivity activity = getActivity();
        if (activity == null || (strUTIfLNK0 = net.one97.paytm.passbook.utility.NUIvmoc.uTIfLNK0(activity)) == null) {
            strUTIfLNK0 = "";
        }
        uthViewModel.pnM8H(strUTIfLNK0);
        getUthViewModel().fl0uGCpi(p497q7.BgOcqi.zDWsfFRp());
        getUthViewModel().mC2esWGU(getGenericUTHState());
        getUthViewModel().oXeC8(getPassbookSourceScreen());
        initialiseInstrumentPassbook();
        getUthViewModel().s7zrvy2V(getIsCCupi());
        getUthViewModel().gTWZq6s(getParamsUTH());
        getUthViewModel().cVesuPTl(getOpenSourcePassbook());
        setStatusBar(view);
        setupToolbar(view);
        initialiseView(view);
        fetchTransactionHistory$default(this, false, 1, null);
        p355lh.N1vNRFSd.eszJ2B0a.zPJpxWz();
        manage3DotMenuVisibility();
        net.one97.paytm.passbook.ptl.domain.MY3jR.eszJ2B0a.aXYSYCVY(new HicDZW());
        setAnimations();
    }

    public void passbookHeaderHandlerGeneric(int recScrollPosition, boolean isScrollingInUTH, boolean isSearchVisible, int dy) {
        CharSequence text;
        View stickyHeaderToolbarSettings;
        TextView titleOfToolbarForStickyHeader = getTvToolbar();
        String text2 = titleOfToolbarForStickyHeader != null ? titleOfToolbarForStickyHeader.getText() : null;
        if (recScrollPosition <= getStickyToolbarOffset()) {
            text2 = getToolbarTitleDefault();
            ImageView stickyHeaderToolbarRightButton = getStickyHeaderToolbarRightButton();
            if (stickyHeaderToolbarRightButton != null) {
                stickyHeaderToolbarRightButton.setVisibility(8);
            }
        } else if (isScrollingInUTH) {
            String second = getTitleDataUTHSection().getSecond();
            if (second != null && second.length() != 0) {
                text2 = getTitleDataUTHSection().getSecond();
                if (getTitleDataUTHSection().getFirst().booleanValue() && isSearchVisible) {
                    ImageView stickyHeaderToolbarRightButton2 = getStickyHeaderToolbarRightButton();
                    if (stickyHeaderToolbarRightButton2 == null || stickyHeaderToolbarRightButton2.getVisibility() != 0) {
                        ImageView stickyHeaderToolbarRightButton3 = getStickyHeaderToolbarRightButton();
                        if (stickyHeaderToolbarRightButton3 != null) {
                            stickyHeaderToolbarRightButton3.setVisibility(0);
                        }
                        View stickyHeaderToolbarSettings2 = getStickyHeaderToolbarSettings();
                        if (stickyHeaderToolbarSettings2 != null) {
                            stickyHeaderToolbarSettings2.setVisibility(8);
                        }
                        beginHeaderAnimationScroll$default(this, dy, getStickyHeaderToolbarRightButton(), null, 4, null);
                    }
                } else {
                    ImageView stickyHeaderToolbarRightButton4 = getStickyHeaderToolbarRightButton();
                    if (stickyHeaderToolbarRightButton4 != null) {
                        stickyHeaderToolbarRightButton4.setVisibility(8);
                    }
                }
            }
        } else {
            text2 = getBankName();
            if (text2 == null) {
                text2 = getToolbarTitleDefault();
            }
            ImageView stickyHeaderToolbarRightButton5 = getStickyHeaderToolbarRightButton();
            if (stickyHeaderToolbarRightButton5 != null) {
                stickyHeaderToolbarRightButton5.setVisibility(8);
            }
        }
        Objects.toString(text2);
        TextView titleOfToolbarForStickyHeader2 = getTvToolbar();
        if (titleOfToolbarForStickyHeader2 == null || (text = titleOfToolbarForStickyHeader2.getText()) == null) {
            return;
        }
        if (text.equals(text2)) {
            return;
        }
        beginHeaderAnimationScroll$default(this, dy, getTvToolbar(), null, 4, null);
        TextView titleOfToolbarForStickyHeader3 = getTvToolbar();
        if (titleOfToolbarForStickyHeader3 != null) {
            titleOfToolbarForStickyHeader3.setText(text2);
        }
        if (text2 == null || !text2.equals(getString(net.one97.paytm.passbook.Gyx10a.passbook_ac_bal_history)) || (stickyHeaderToolbarSettings = getStickyHeaderToolbarSettings()) == null) {
            return;
        }
        stickyHeaderToolbarSettings.setVisibility(0);
    }

    public void pullToRefreshEndState() {
        if (this.isRefreshingState) {
            Pair pair = (Pair) getUthViewModel().zYD7SXW6().getValue();
            CopyOnWriteArrayList copyOnWriteArrayList = pair != null ? (CopyOnWriteArrayList) pair.getSecond() : null;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty() || this.accountsLoadedState || this.txnLoadedState) {
                return;
            }
            this.isRefreshingState = false;
            scrollToTop();
            PBSwipeRefreshLayout pBSwipeRefreshLayout = this.pbSwipeRefreshLayout;
            if (pBSwipeRefreshLayout != null) {
                pBSwipeRefreshLayout.setSuccess();
            }
            Ig.LNd998w uthRefreshEventModel = getUthViewModel().getUthRefreshEventModel();
            sendPulseEvent$default(this, "pull_down_to_refresh", CollectionsKt.arrayListOf(String.valueOf(uthRefreshEventModel.eszJ2B0a()), String.valueOf(uthRefreshEventModel.aXYSYCVY())), null, 4, null);
        }
    }

    public void pullToRefreshStartState() {
        FragmentActivity activity = getActivity();
        if (activity != null && net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity)) {
            getUthViewModel().j22Ow9vN();
            this.isRefreshingState = true;
            this.isLoadingFromPullToRefresh = true;
            refreshData$default(this, 0, false, 3, null);
            return;
        }
        this.isRefreshingState = false;
        PBSwipeRefreshLayout pBSwipeRefreshLayout = this.pbSwipeRefreshLayout;
        if (pBSwipeRefreshLayout != null) {
            pBSwipeRefreshLayout.setCancelled();
        }
        showNoInternetError();
    }

    public final void refreshData(int refreshDelay, boolean isPulledToRefresh) {
        getUthAdapter().eTQUrp(true);
        refreshPage$default(this, 0, isPulledToRefresh, refreshDelay, 1, null);
    }

    public void refreshOnValidChatEvent() {
        getUthViewModel().vuQglJb(getUthViewModel().getQueryParamDefault());
    }

    public final void refreshPageAfterTagUpdate() {
        refreshPage$default(this, 0, false, 500, 1, null);
    }

    @Override // p418ni.MY3jR.InterfaceC2132MY3jR
    public void refreshUTH(int position, boolean onRefresh, int refreshDelay) {
        if (!hasNoVisibleUthItems()) {
            onFetchMore();
            return;
        }
        UTHViewModel.p6iT88D(getUthViewModel(), false, 1, null);
        getUthViewModel().pWVfDNv(position);
        fetchTransactionHistory(onRefresh, refreshDelay);
        getUTHMetaData();
    }

    public final void removePaymentHistoryItem(final Mg.U080F item) {
        RecyclerView recyclerView = this.passbookEntriesRV;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
            recyclerView = null;
        }
        recyclerView.post(new Runnable() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                UTHBaseFragment.removePaymentHistoryItem$lambda$69(this.njNibPNp, item);
            }
        });
    }

    public final void scrollToTop() {
        RecyclerView recyclerView = this.passbookEntriesRV;
        if (recyclerView != null) {
            this.recScrollPosition = 0;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("passbookEntriesRV");
                recyclerView = null;
            }
            recyclerView.smoothScrollToPosition(0);
        }
    }

    public final void sendPulseEvent(String action, ArrayList<String> labels, String eventCategory) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        if (getPassbookSourceScreen() == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.UPI_PASSBOOK) {
            CuakH3s9.eszJ2B0a.eszJ2B0a(getActivity(), eventCategory, action, labels, null, "/upi_passbook", (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
        } else {
            CuakH3s9.eszJ2B0a.eszJ2B0a(getActivity(), getCategoryForEvent(), action, labels, null, "/uth_passbook_myaccounts", (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
        }
    }

    public void setCustomStatusBarColor(int color) {
        Window window;
        if (isCustomStatusBarEnabled()) {
            View view = this.statusBarView;
            if (view != null) {
                view.setBackgroundColor(color);
                return;
            }
            return;
        }
        if (getActivity() instanceof BaseActivity) {
            FragmentActivity activity = getActivity();
            BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
            if (baseActivity != null) {
                baseActivity.setCustomStatusBarColor(color);
                return;
            }
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (window = activity2.getWindow()) == null) {
            return;
        }
        window.setStatusBarColor(color);
    }

    public final void setOldTransScroll(boolean z10) {
        this.isOldTransScroll = z10;
    }

    public final void setPullToRefreshState(boolean enabled) {
        PBSwipeRefreshLayout pBSwipeRefreshLayout = this.pbSwipeRefreshLayout;
        if (pBSwipeRefreshLayout != null) {
            pBSwipeRefreshLayout.setCanRefresh(enabled);
        }
    }

    public final void setRecScrollPosition(int i10) {
        this.recScrollPosition = i10;
    }

    public final void setUthAdapter(p418ni.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.uthAdapter = mY3jR;
    }

    public final void showLoaderView() {
        if (this.centralLoaderView == null && getActivity() != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            this.centralLoaderView = new p293jh.MY3jR(fragmentActivityRequireActivity);
        }
        p293jh.MY3jR mY3jR = this.centralLoaderView;
        if (mY3jR != null) {
            mY3jR.aXYSYCVY();
        }
    }

    public final void showNoInternetError() {
        FragmentActivity activity;
        if (!isAdded() || isStateSaved() || (activity = getActivity()) == null) {
            return;
        }
        net.one97.paytm.passbook.utility.JQAVH.rtsRj.xAtQNfA(activity);
    }

    public boolean showTxnTagInListing() {
        return false;
    }

    public final void updateDataForSearchFilter(HashMap<String, String> params, List<UthFilter> filterList) {
        HashMap mapBsO5Vo;
        SearchFilterMapHandler searchFilterMapHandler;
        Intrinsics.checkNotNullParameter(params, "params");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (!GTMLoader.eszJ2B0a.xtQACAHT() && !net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity)) {
                showNoInternetError();
                return;
            }
            UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = this.uthSearchFilterMetaDataModel;
            String strGA0EO = null;
            List<UthFilter> listAsMutableList = TypeIntrinsics.asMutableList(uthSearchFilterMetaDataModel != null ? uthSearchFilterMetaDataModel.getFilters() : null);
            if (filterList != null) {
                for (final UthFilter uthFilter : filterList) {
                    if (listAsMutableList != null) {
                        listAsMutableList.replaceAll(new UnaryOperator() { // from class: net.one97.paytm.passbook.uthlisting.ui.view.RFQ3AA8
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return UTHBaseFragment.updateDataForSearchFilter$lambda$42$lambda$38$lambda$37(uthFilter, (UthFilter) obj);
                            }
                        });
                    }
                }
            }
            UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel2 = this.uthSearchFilterMetaDataModel;
            if (uthSearchFilterMetaDataModel2 != null) {
                uthSearchFilterMetaDataModel2.setFilters(listAsMutableList);
            }
            UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel3 = this.uthSearchFilterMetaDataModel;
            if (uthSearchFilterMetaDataModel3 != null) {
                net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a.oyaOvpOs(uthSearchFilterMetaDataModel3);
            }
            Intent intent = new Intent(activity, (Class<?>) SearchTransactionHistory.class);
            SearchFilterMapHandler searchFilterMapHandler2 = this.searchFilterMapHandler;
            if (searchFilterMapHandler2 != null && (mapBsO5Vo = searchFilterMapHandler2.bsO5Vo()) != null && (searchFilterMapHandler = this.searchFilterMapHandler) != null) {
                strGA0EO = searchFilterMapHandler.gA0EO(mapBsO5Vo);
            }
            intent.putExtra(CJRConstants.PASS_FILTER_MAP, strGA0EO);
            if (params.isEmpty()) {
                params = new HashMap<>();
            }
            intent.putExtra(CJRConstants.PASS_FILTER_PARAM_KEY, params);
            addInstrumentPassbookSpecificBundleFor(intent);
            startActivity(intent);
        }
    }

    public static /* synthetic */ void fetchTransactionHistory$default(UTHBaseFragment uTHBaseFragment, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTransactionHistory");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        uTHBaseFragment.fetchTransactionHistory(z10);
    }

    private final void fetchTransactionHistory(boolean isPulledToRefresh) {
        getUthViewModel().lCjgB6Qn(getUTHCacheEnabledState());
        if (getUTHCacheEnabledState()) {
            UTHViewModel uthViewModel = getUthViewModel();
            FragmentActivity activity = getActivity();
            uthViewModel.quq9gmL(isPulledToRefresh, activity != null ? net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity) : false);
        } else {
            UTHViewModel uthViewModel2 = getUthViewModel();
            FragmentActivity activity2 = getActivity();
            uthViewModel2.fgJ48(activity2 != null ? net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity2) : false, 0);
        }
    }

    public void initialiseInstrumentPassbook() {
    }

    public void playHideSound() {
    }
}
