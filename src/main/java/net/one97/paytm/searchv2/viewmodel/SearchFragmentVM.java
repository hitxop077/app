package net.one97.paytm.searchv2.viewmodel;

import android.app.Application;
import android.graphics.Typeface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.EY5bX;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.VaiTyLF;
import androidx.lifecycle.ZKBAd;
import com.google.gson.internal.LinkedTreeMap;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.searchv2.storage.db.RecentSearchDatabase;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.view.viewmodel.UserContext;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 à\u00022\u00020\u0001:\u0002á\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0010J3\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\"0!j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\"`#2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010%JG\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\"0!j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\"`#2\u0010\u0010'\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010&2\b\b\u0002\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+JC\u0010.\u001a\u00020\f22\u0010\u0018\u001a.\u0012\u0004\u0012\u00020\u0013\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010,0!j\u0016\u0012\u0004\u0012\u00020\u0013\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010,`#H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u001dH\u0002¢\u0006\u0004\b0\u0010\u001fJ\u001a\u00103\u001a\u0004\u0018\u00010\f2\u0006\u00102\u001a\u000201H\u0082@¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\fH\u0002¢\u0006\u0004\b5\u0010\u0010J\u0019\u00107\u001a\u00020\f2\b\u00106\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b7\u0010\u001aJ\u0019\u00108\u001a\u00020\f2\b\u00106\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b8\u0010\u001aJ!\u0010:\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u00109\u001a\u00020\u001dH\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\f2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0002¢\u0006\u0004\b=\u0010>J!\u0010B\u001a\u0004\u0018\u00010A2\u0006\u00102\u001a\u0002012\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u0004\u0018\u00010A2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\bD\u0010EJ\u001d\u0010G\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u00010A0FH\u0002¢\u0006\u0004\bG\u0010HJ!\u0010K\u001a\u00020J2\u0006\u00102\u001a\u0002012\b\u0010I\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00132\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\bM\u0010NJ5\u0010R\u001a\u00020\f2\b\u0010O\u001a\u0004\u0018\u00010\u00132\u0006\u00109\u001a\u00020\u001d2\b\u0010P\u001a\u0004\u0018\u00010\u00132\b\u0010Q\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bR\u0010SJ\u0015\u0010U\u001a\u00020\f2\u0006\u0010T\u001a\u00020\"¢\u0006\u0004\bU\u0010VJ\u0015\u0010X\u001a\u00020\f2\u0006\u0010W\u001a\u00020\u0013¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\f2\b\u0010I\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bZ\u0010YJ\u0015\u0010[\u001a\u00020\f2\u0006\u0010W\u001a\u00020\u0013¢\u0006\u0004\b[\u0010YJ\u0015\u0010]\u001a\u00020\f2\u0006\u0010\\\u001a\u000201¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u000201¢\u0006\u0004\b_\u0010`J\r\u0010a\u001a\u00020\f¢\u0006\u0004\ba\u0010\u0010J\r\u0010b\u001a\u00020\f¢\u0006\u0004\bb\u0010\u0010JM\u0010c\u001a\u00020\f22\u0010\u0018\u001a.\u0012\u0004\u0012\u00020\u0013\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010,0!j\u0016\u0012\u0004\u0012\u00020\u0013\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010,`#2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bc\u0010dJ\u0015\u0010f\u001a\u00020\f2\u0006\u0010e\u001a\u00020\u0013¢\u0006\u0004\bf\u0010YJ\u000f\u0010g\u001a\u00020\fH\u0014¢\u0006\u0004\bg\u0010\u0010J\r\u0010h\u001a\u00020\f¢\u0006\u0004\bh\u0010\u0010J\u0015\u0010j\u001a\u00020\f2\u0006\u0010i\u001a\u00020\u0013¢\u0006\u0004\bj\u0010YJ\u0017\u0010l\u001a\u00020\f2\b\b\u0002\u0010k\u001a\u00020\u001d¢\u0006\u0004\bl\u0010mJ\u0015\u0010n\u001a\u00020\f2\u0006\u0010e\u001a\u00020\u0013¢\u0006\u0004\bn\u0010YJ\u0015\u0010o\u001a\u00020\f2\u0006\u0010W\u001a\u00020\u0013¢\u0006\u0004\bo\u0010YJ\u0017\u0010q\u001a\u00020\f2\b\b\u0002\u0010p\u001a\u00020\u001d¢\u0006\u0004\bq\u0010mJ\r\u0010r\u001a\u00020\f¢\u0006\u0004\br\u0010\u0010J\u0015\u0010s\u001a\u00020\f2\u0006\u0010W\u001a\u00020\u0013¢\u0006\u0004\bs\u0010YJ-\u0010w\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0016\u0010v\u001a\u0012\u0012\u0004\u0012\u00020-0tj\b\u0012\u0004\u0012\u00020-`u¢\u0006\u0004\bw\u0010xJ\u0015\u0010y\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\by\u0010zJG\u0010}\u001a\u0012\u0012\u0004\u0012\u00020|0tj\b\u0012\u0004\u0012\u00020|`u2\u0006\u0010\u0012\u001a\u00020\u00112\u0016\u0010v\u001a\u0012\u0012\u0004\u0012\u00020-0tj\b\u0012\u0004\u0012\u00020-`u2\b\b\u0002\u0010{\u001a\u00020\u001d¢\u0006\u0004\b}\u0010~J/\u0010\u007f\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0016\u0010v\u001a\u0012\u0012\u0004\u0012\u00020-0tj\b\u0012\u0004\u0012\u00020-`uH\u0000¢\u0006\u0004\b\u007f\u0010xJ\u0017\u0010\u0080\u0001\u001a\u00020\f2\u0006\u0010i\u001a\u00020\u0013¢\u0006\u0005\b\u0080\u0001\u0010YJ\u0018\u0010\u0082\u0001\u001a\u00020\f2\u0007\u0010\u0081\u0001\u001a\u00020\u0013¢\u0006\u0005\b\u0082\u0001\u0010YJ6\u0010\u0087\u0001\u001a\u00020\f2\u0007\u0010\u0083\u0001\u001a\u00020\u00132\u0007\u0010\u0084\u0001\u001a\u00020(2\u0007\u0010\u0085\u0001\u001a\u00020\u00132\u0007\u0010\u0086\u0001\u001a\u00020\u0013H\u0000¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J&\u0010\u008a\u0001\u001a\u00020\f2\u0007\u0010\u0083\u0001\u001a\u00020\u00132\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001b\u0010\u008d\u0001\u001a\u00020\f2\u0007\u0010\u008c\u0001\u001a\u00020-H\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001a\u0010\u0090\u0001\u001a\u00020\f2\u0007\u0010\u008f\u0001\u001a\u00020\u0013H\u0000¢\u0006\u0005\b\u0090\u0001\u0010YJ9\u0010\u0092\u0001\u001a\u00020\u001d2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00132\u001a\u0010v\u001a\u0016\u0012\u0004\u0012\u00020-\u0018\u00010tj\n\u0012\u0004\u0012\u00020-\u0018\u0001`uH\u0000¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J+\u0010\u0094\u0001\u001a\u00020\f2\u0007\u0010\u008c\u0001\u001a\u00020-2\u0006\u0010W\u001a\u00020\u00132\u0006\u0010i\u001a\u00020\u0013H\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0017\u0010\u0096\u0001\u001a\u00020\f2\u0006\u0010i\u001a\u00020\u0013¢\u0006\u0005\b\u0096\u0001\u0010YJ\u0018\u0010\u0098\u0001\u001a\u00020\f2\u0007\u0010\u0097\u0001\u001a\u00020\u0013¢\u0006\u0005\b\u0098\u0001\u0010YJ;\u0010\u009a\u0001\u001a\"\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010|0!j\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010|`#2\u0007\u0010\u0018\u001a\u00030\u0099\u0001H\u0000¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001b\u0010\u009c\u0001\u001a\u00020\f2\u0007\u0010\u0018\u001a\u00030\u0099\u0001H\u0000¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0011\u0010\u009e\u0001\u001a\u00020\fH\u0000¢\u0006\u0005\b\u009e\u0001\u0010\u0010J/\u0010 \u0001\u001a\u00020\f2\u0015\u0010\u009f\u0001\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u00010A0F2\u0006\u0010@\u001a\u00020?¢\u0006\u0006\b \u0001\u0010¡\u0001J\"\u0010¤\u0001\u001a\u00020\f2\u0006\u00102\u001a\u0002012\b\u0010£\u0001\u001a\u00030¢\u0001¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\"\u0010¨\u0001\u001a\u00020\f2\u0006\u00102\u001a\u0002012\b\u0010§\u0001\u001a\u00030¦\u0001¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u000f\u0010ª\u0001\u001a\u00020\f¢\u0006\u0005\bª\u0001\u0010\u0010J\u0017\u0010«\u0001\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0011¢\u0006\u0005\b«\u0001\u0010zJ9\u0010°\u0001\u001a\u00020\f2\n\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¬\u00012\u0007\u0010\u008c\u0001\u001a\u00020-2\t\u0010®\u0001\u001a\u0004\u0018\u00010\u00132\u0007\u0010¯\u0001\u001a\u00020\u001d¢\u0006\u0006\b°\u0001\u0010±\u0001R\u001b\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0010\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R\u0019\u0010\u0081\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0018\u0010i\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¸\u0001\u0010·\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¹\u0001\u0010·\u0001R\u001b\u0010»\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010·\u0001R\u0019\u0010½\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010·\u0001R\u001a\u0010I\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010·\u0001R\u0019\u0010À\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¿\u0001\u0010·\u0001R\"\u0010Ä\u0001\u001a\u000b Á\u0001*\u0004\u0018\u00010\"0\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0019\u0010Ç\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0018\u0010Ë\u0001\u001a\u00030È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R#\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ì\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R#\u0010Ô\u0001\u001a\u0005\u0018\u00010Ì\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÒ\u0001\u0010Î\u0001\u001a\u0006\bÓ\u0001\u0010Ð\u0001R)\u0010Û\u0001\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0006\bÙ\u0001\u0010Ú\u0001R(\u0010à\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÜ\u0001\u0010·\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0005\bß\u0001\u0010YR'\u0010å\u0001\u001a\t\u0012\u0004\u0012\u00020(0á\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bâ\u0001\u0010Î\u0001\u001a\u0006\bã\u0001\u0010ä\u0001R)\u0010ë\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0æ\u00018\u0006¢\u0006\u0010\n\u0006\bç\u0001\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001R#\u0010ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170ì\u00018\u0006¢\u0006\u0010\n\u0006\bí\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001RH\u0010÷\u0001\u001a\"\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010\u00170!j\u0010\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010\u0017`#8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bò\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001\"\u0005\bö\u0001\u0010/RC\u0010ú\u0001\u001a)\u0012$\u0012\"\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010\u00170!j\u0010\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010\u0017`#0ì\u00018\u0006¢\u0006\u0010\n\u0006\bø\u0001\u0010î\u0001\u001a\u0006\bù\u0001\u0010ð\u0001R#\u0010þ\u0001\u001a\t\u0012\u0004\u0012\u00020\b0á\u00018\u0006¢\u0006\u0010\n\u0006\bû\u0001\u0010ü\u0001\u001a\u0006\bý\u0001\u0010ä\u0001R#\u0010\u0081\u0002\u001a\t\u0012\u0004\u0012\u00020\u001d0á\u00018\u0006¢\u0006\u0010\n\u0006\bÿ\u0001\u0010ü\u0001\u001a\u0006\b\u0080\u0002\u0010ä\u0001R\u001b\u0010\u0084\u0002\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R\u0019\u0010\u0086\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010Ö\u0001R\u0019\u0010\u0088\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010Ö\u0001R\u001b\u0010\u008a\u0002\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u0083\u0002R\u001b\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010·\u0001R\u001b\u0010\u008e\u0002\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u0083\u0002R\u0019\u0010\u0090\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010Æ\u0001R\u001b\u0010\u0092\u0002\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010·\u0001R#\u0010\u0095\u0002\u001a\t\u0012\u0004\u0012\u00020\u001d0ì\u00018\u0006¢\u0006\u0010\n\u0006\b\u0093\u0002\u0010î\u0001\u001a\u0006\b\u0094\u0002\u0010ð\u0001R0\u0010\u009a\u0002\u001a\t\u0012\u0004\u0012\u00020\u00170æ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0002\u0010è\u0001\u001a\u0006\b\u0097\u0002\u0010ê\u0001\"\u0006\b\u0098\u0002\u0010\u0099\u0002R\u001b\u0010\u009d\u0002\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u009c\u0002R)\u0010 \u0002\u001a\u0012\u0012\u0004\u0012\u00020-0tj\b\u0012\u0004\u0012\u00020-`u8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u009f\u0002R\u001b\u0010¢\u0002\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010·\u0001R\u001b\u0010¤\u0002\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0002\u0010·\u0001R\u001c\u0010§\u0002\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002RD\u0010«\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\"0!j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\"`#8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¨\u0002\u0010ó\u0001\u001a\u0006\b©\u0002\u0010õ\u0001\"\u0005\bª\u0002\u0010/R1\u0010±\u0002\u001a\n\u0012\u0005\u0012\u00030¬\u00020á\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0002\u0010ü\u0001\u001a\u0006\b®\u0002\u0010ä\u0001\"\u0006\b¯\u0002\u0010°\u0002R1\u0010¶\u0002\u001a\n\u0012\u0005\u0012\u00030²\u00020á\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b³\u0002\u0010ü\u0001\u001a\u0006\b´\u0002\u0010ä\u0001\"\u0006\bµ\u0002\u0010°\u0002R@\u0010º\u0002\u001a\u0019\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020-0tj\b\u0012\u0004\u0012\u00020-`u0á\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b·\u0002\u0010ü\u0001\u001a\u0006\b¸\u0002\u0010ä\u0001\"\u0006\b¹\u0002\u0010°\u0002R'\u0010¾\u0002\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b»\u0002\u0010Æ\u0001\u001a\u0005\b¼\u0002\u0010\u001f\"\u0005\b½\u0002\u0010mR*\u0010Ä\u0002\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¿\u0002\u0010À\u0002\u001a\u0006\bÁ\u0002\u0010Â\u0002\"\u0005\bÃ\u0002\u0010\u001aR*\u0010È\u0002\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÅ\u0002\u0010À\u0002\u001a\u0006\bÆ\u0002\u0010Â\u0002\"\u0005\bÇ\u0002\u0010\u001aR'\u0010Í\u0002\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÉ\u0002\u0010Ê\u0002\u001a\u0005\bË\u0002\u0010`\"\u0005\bÌ\u0002\u0010^R0\u0010Ñ\u0002\u001a\t\u0012\u0004\u0012\u00020\u001d0á\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÎ\u0002\u0010ü\u0001\u001a\u0006\bÏ\u0002\u0010ä\u0001\"\u0006\bÐ\u0002\u0010°\u0002R8\u0010Ù\u0002\u001a\u0011\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010\b0Ò\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÓ\u0002\u0010Ô\u0002\u001a\u0006\bÕ\u0002\u0010Ö\u0002\"\u0006\b×\u0002\u0010Ø\u0002R'\u0010\u009f\u0001\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u00010A0F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0002\u0010Û\u0002R)\u0010ß\u0002\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÜ\u0002\u0010Ö\u0001\u001a\u0006\bÝ\u0002\u0010Ø\u0001\"\u0006\bÞ\u0002\u0010Ú\u0001¨\u0006â\u0002"}, d2 = {"Lnet/one97/paytm/searchv2/viewmodel/SearchFragmentVM;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "LWm/MY3jR;", "repo", "<init>", "(Landroid/app/Application;LWm/MY3jR;)V", "Lnet/one97/storefront/modal/sfcommon/View;", p497q7.SFMiYa.CST_WIDGET, "Lnet/one97/paytm/searchv2/model/AAnYcst;", "titleOverride", "", "aaT6EaG", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/paytm/searchv2/model/AAnYcst;)V", "uahdTd", "()V", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "sanitizedResponse", "", Item.KEY_TAG, "pVONR3", "(Lnet/one97/storefront/modal/SanitizedResponseModel;Ljava/lang/String;)V", "Lnet/one97/paytm/searchv2/utils/Lx1jI;", "data", "c8t6q", "(Lnet/one97/paytm/searchv2/utils/Lx1jI;)V", "sjlceay", "kYt7w", "", "smw6jwGK", "()Z", "nTsRtF9", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "m8rcW6", "(Lnet/one97/storefront/modal/sfcommon/View;)Ljava/util/HashMap;", "", "config", "", "fallbackMaxItems", "cS1hSU", "(Ljava/util/Map;I)Ljava/util/HashMap;", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "rGuJugJ", "(Ljava/util/HashMap;)V", "p7HVIC", "Lyc/AAnYcst$N1vNRFSd$AAnYcst;", Ac.RFQ3AA8.GTM_KEY_PAGE, "xh7Miikf", "(Lyc/AAnYcst$N1vNRFSd$AAnYcst;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sgsBv", "it", "mam7B", "rJf1uA1G", "showKeyboard", "m9CVKvQy", "(Lnet/one97/storefront/modal/SanitizedResponseModel;Z)V", "items", "cD2sVQK", "(Ljava/util/List;)V", "Landroidx/lifecycle/VaiTyLF;", "viewModelStoreOwner", "Lnet/one97/storefront/client/SFContainer;", "tsmgBj0M", "(Lyc/AAnYcst$N1vNRFSd$AAnYcst;Landroidx/lifecycle/VaiTyLF;)Lnet/one97/storefront/client/SFContainer;", "nMgzJAb", "(Lyc/AAnYcst$N1vNRFSd$AAnYcst;)Lnet/one97/storefront/client/SFContainer;", "", "nuVNgEgU", "()Ljava/util/Map;", "storefrontUiType", "Lnet/one97/storefront/client/SFContainerModel;", "e6rmnLZn", "(Lyc/AAnYcst$N1vNRFSd$AAnYcst;Ljava/lang/String;)Lnet/one97/storefront/client/SFContainerModel;", "xtQACAHT", "(Lyc/AAnYcst$N1vNRFSd$AAnYcst;)Ljava/lang/String;", "screenName", "adRequestId", SFConstants.PAGE_ID, "uGNMI", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Long;)V", "timeout", "eexffCIX", "(J)V", "url", "bx8pGa", "(Ljava/lang/String;)V", "x2wCHV", "jU0WYe", "source", "dalcauvV", "(Lyc/AAnYcst$N1vNRFSd$AAnYcst;)V", "o8XBpFs", "()Lyc/AAnYcst$N1vNRFSd$AAnYcst;", "qIyFhFZs", "mVdmkF", "ahGz5t", "(Ljava/util/HashMap;Lnet/one97/paytm/searchv2/model/AAnYcst;)V", p497q7.SFMiYa.INTENT_QUERY, "mVyDwN", "onCleared", "lJEvO", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "p9kPGd", "clearRetention", "kwniG", "(Z)V", "puVo4fuE", "vvJ24K", "flag", "eeLOeo0r", "l7N8t", "um2Aw", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "topSearches", "ahxwvx7", "(Lnet/one97/storefront/modal/SanitizedResponseModel;Ljava/util/ArrayList;)V", "mnnFu", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "topRecentEnabled", "", "adXMZ", "(Lnet/one97/storefront/modal/SanitizedResponseModel;Ljava/util/ArrayList;Z)Ljava/util/ArrayList;", "dQccS3", "jbLylZb7", "vertical", "i79wcYC", "itemText", "searchType", GAUtil.EVENT, "eventName", "mHsPVeZ1", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "sanitizedResponseGlobal", "iu8f9oI", "(Ljava/lang/String;Lnet/one97/storefront/modal/SanitizedResponseModel;)V", TooltipItemAddressModel.TYPE_ITEM, "gQqCm", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "eventAction", "gSaZIdj", "searchText", "vtWRdB6", "(Ljava/lang/String;Ljava/util/ArrayList;)Z", "rOicYIrx", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Ljava/lang/String;)V", "gUh8W", "s", "yTRok27e", "Lnet/one97/paytm/searchv2/model/LNd998w;", "rJZoEBN", "(Lnet/one97/paytm/searchv2/model/LNd998w;)Ljava/util/HashMap;", "bJqVw", "(Lnet/one97/paytm/searchv2/model/LNd998w;)V", "vX83xAS8", "sfContainerMap", "vZVj6pRS", "(Ljava/util/Map;Landroidx/lifecycle/VaiTyLF;)V", "Lnet/one97/storefront/client/SFLifeCycleDataModel;", "lifecycleModel", "f65E22u", "(Lyc/AAnYcst$N1vNRFSd$AAnYcst;Lnet/one97/storefront/client/SFLifeCycleDataModel;)V", "Lnet/one97/storefront/client/SFDataObserver;", "observer", "ovlLw", "(Lyc/AAnYcst$N1vNRFSd$AAnYcst;Lnet/one97/storefront/client/SFDataObserver;)V", "jeZdGEk", "jHZuq", "Landroidx/fragment/app/FragmentActivity;", "activity", "deeplink", "isValidDeeplink", "vOPeUOp", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Z)V", "njNibPNp", "LWm/MY3jR;", "lfkSI", "()LWm/MY3jR;", "vo5p9AUA", "Ljava/lang/String;", "gmzPK", "zYD7SXW6", "xINpNt2d", "actualSearchedString", "fdmP9GD", "noresulturl", "vskcqLTQ", "pz7TsV", "landingurl", "kotlin.jvm.PlatformType", "dNE3s", "Ljava/lang/Long;", "mtTimeOut", "i2VlO", "Z", "shouldReadPills", "Lnet/one97/paytm/searchv2/storage/db/RecentSearchDatabase;", "zigsCJW", "Lnet/one97/paytm/searchv2/storage/db/RecentSearchDatabase;", "db", "Landroid/graphics/Typeface;", "ca3iT", "Lkotlin/Lazy;", "ywA25jds", "()Landroid/graphics/Typeface;", "queryHighlightTypeface", "bBHqyf", "mtvoSHYx", "mtTitleMediumTypeface", "xnFvJEz", "I", "rFPiQv6", "()I", "setRecentSearchIndex", "(I)V", "recentSearchIndex", "cOkM2", "mbqfW", "()Ljava/lang/String;", "setItemBgColor", "itemBgColor", "Landroidx/lifecycle/AfGFIA;", "sRtu3PUY", "jcL6PiUV", "()Landroidx/lifecycle/AfGFIA;", "displayCountIndexLiveData", "Landroidx/lifecycle/ZKBAd;", "ytgMq", "Landroidx/lifecycle/ZKBAd;", "pOWyalWZ", "()Landroidx/lifecycle/ZKBAd;", "topRecent", "Landroidx/lifecycle/EY5bX;", "lw3QOa", "Landroidx/lifecycle/EY5bX;", "cSLNcU", "()Landroidx/lifecycle/EY5bX;", "verticalWidgetLiveData", "qLTwSRg", "Ljava/util/HashMap;", "getMapResources", "()Ljava/util/HashMap;", "setMapResources", "mapResources", "kEFka3", "yFlnvGrD", "searchMapperWidgetLiveData", "nhkrxQ", "Landroidx/lifecycle/AfGFIA;", "ytuWpJ", "moneyTransferOnlyLiveData", "gzG2nSGx", "mpAwBV", "moneyTransferOnlyLandingFallbackLiveData", "aunfN", "Lnet/one97/storefront/modal/sfcommon/View;", "cachedMoneyTransferWidget", "lxTJQA", "activeMoneyTransferOnlyEpoch", "c7YX1WU9", "moneyTransferOnlyEpoch", "unpHX", "moneyTransferOnlyWidget", "jac3rpKK", "lastSuccessfulMoneyTransferOnlyQuery", "egwiL", "lastMoneyTransferOnlyFilledWidget", "hPPIn", "moneyTransferOnlyHadResults", "tEbMphw", "cachedMtWidgetTitle", "vzUOf", "b1ka9", "isCachedNoResult", "tsE7SX", "rjEcYLh", "lOS5q", "(Landroidx/lifecycle/ZKBAd;)V", "searchResponseLivedata", "rNBr2J6", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "response", "gWHlGdCk", "Ljava/util/ArrayList;", "pillsMenuList", "mmRtg", "searchResponseScreenName", "iAc5tE", "searchScreenSource", "jjhZYMmG", "Lnet/one97/paytm/searchv2/model/LNd998w;", "searchResponsse", "xDFeab8G", "aJzbOa5L", "setMMap", "mMap", "Lnet/one97/storefront/modal/sfcommon/Properties;", "kTQyJgB", "wbdsoq", "setSearchPlaceHolderLiveData", "(Landroidx/lifecycle/AfGFIA;)V", "searchPlaceHolderLiveData", "Lnet/one97/paytm/searchv2/voicesearch/LNd998w;", "qfNLGfG", "hLnhOuCL", "setVoiceSearchLiveData", "voiceSearchLiveData", "iKLSkMU1", "j7Fl83", "setPillsLiveData", "pillsLiveData", "pl7gz", "getNoSearchData", "dPwO8aR", "noSearchData", "dUMDR3", "Lnet/one97/paytm/searchv2/utils/Lx1jI;", "roOlr", "()Lnet/one97/paytm/searchv2/utils/Lx1jI;", "setSearchNoResult", "searchNoResult", "utI2b6", "kD6QDVn", "hvhb3", "voiceSearchNoResult", "qIFPdAS", "Lyc/AAnYcst$N1vNRFSd$AAnYcst;", "zqwV0", "setCurrentSearchPage", "currentSearchPage", "rIHX3", "jG8vLKI", "setSearchKeyboardLiveData", "searchKeyboardLiveData", "Ljava/util/concurrent/ConcurrentHashMap;", "rVVCuD", "Ljava/util/concurrent/ConcurrentHashMap;", "getShimmerPositionMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "setShimmerPositionMap", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "shimmerPositionMap", "jG3Kcwxd", "Ljava/util/Map;", "pLwVUFgf", "ygu2r", "setMapperposition", "mapperposition", "x7Pg0Y", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchFragmentVM extends AndroidViewModel {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public View cachedMoneyTransferWidget;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy mtTitleMediumTypeface;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public int moneyTransferOnlyEpoch;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String itemBgColor;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy queryHighlightTypeface;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Long mtTimeOut;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public net.one97.paytm.searchv2.utils.Lx1jI searchNoResult;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public View lastMoneyTransferOnlyFilledWidget;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String noresulturl;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public ArrayList pillsMenuList;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String verticalId;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final AfGFIA moneyTransferOnlyLandingFallbackLiveData;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public boolean moneyTransferOnlyHadResults;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean shouldReadPills;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public String searchScreenSource;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public AfGFIA pillsLiveData;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public Map sfContainerMap;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public String lastSuccessfulMoneyTransferOnlyQuery;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public net.one97.paytm.searchv2.model.LNd998w searchResponsse;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final EY5bX searchMapperWidgetLiveData;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public AfGFIA searchPlaceHolderLiveData;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final EY5bX verticalWidgetLiveData;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public int activeMoneyTransferOnlyEpoch;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public String searchResponseScreenName;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final AfGFIA moneyTransferOnlyLiveData;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Wm.MY3jR repo;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public int mapperposition;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public boolean noSearchData;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String landingurl;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst currentSearchPage;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public HashMap mapResources;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public AfGFIA voiceSearchLiveData;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public AfGFIA searchKeyboardLiveData;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public SanitizedResponseModel response;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public ConcurrentHashMap shimmerPositionMap;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy displayCountIndexLiveData;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public String cachedMtWidgetTitle;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public ZKBAd searchResponseLivedata;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public View moneyTransferOnlyWidget;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public net.one97.paytm.searchv2.utils.Lx1jI voiceSearchNoResult;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String vertical;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String storefrontUiType;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final EY5bX isCachedNoResult;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public HashMap mMap;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String actualSearchedString;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public int recentSearchIndex;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final ZKBAd topRecent;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String searchText;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final RecentSearchDatabase db;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int lMYBjm1Z = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[net.one97.paytm.searchv2.model.AAnYcst.values().length];
            try {
                iArr[net.one97.paytm.searchv2.model.AAnYcst.InYourContactList.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[net.one97.paytm.searchv2.model.AAnYcst.NotInYourContactList.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.values().length];
            try {
                iArr2[yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.NO_RESULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        int label;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFragmentVM.this.new Bv3FS(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SearchFragmentVM.cC1u7(SearchFragmentVM.this, false, 1, null);
                SearchFragmentVM searchFragmentVM = SearchFragmentVM.this;
                yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING;
                this.label = 1;
                if (searchFragmentVM.xh7Miikf(enumC2361AAnYcst, this) == coroutine_suspended) {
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
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(SearchFragmentVM searchFragmentVM, net.one97.paytm.searchv2.utils.Lx1jI lx1jI) {
            searchFragmentVM.hvhb3(lx1jI);
            searchFragmentVM.mam7B(searchFragmentVM.getVoiceSearchNoResult());
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFragmentVM.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EY5bX eY5bX;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (SearchFragmentVM.this.getVoiceSearchNoResult() == null) {
                    EY5bX verticalWidgetLiveData = SearchFragmentVM.this.getVerticalWidgetLiveData();
                    Wm.MY3jR repo = SearchFragmentVM.this.getRepo();
                    String str = SearchFragmentVM.this.noresulturl;
                    this.L$0 = verticalWidgetLiveData;
                    this.label = 1;
                    Object objOsx7Pl0E = repo.osx7Pl0E(str, this);
                    if (objOsx7Pl0E == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    eY5bX = verticalWidgetLiveData;
                    obj = objOsx7Pl0E;
                } else {
                    SearchFragmentVM searchFragmentVM = SearchFragmentVM.this;
                    searchFragmentVM.mam7B(searchFragmentVM.getVoiceSearchNoResult());
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eY5bX = (EY5bX) this.L$0;
            ResultKt.throwOnFailure(obj);
            final SearchFragmentVM searchFragmentVM2 = SearchFragmentVM.this;
            eY5bX.addSource((ZKBAd) obj, new VVpVRy(new Function1() { // from class: net.one97.paytm.searchv2.viewmodel.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SearchFragmentVM.GU39Hcg.invokeSuspend$lambda$0(searchFragmentVM2, (net.one97.paytm.searchv2.utils.Lx1jI) obj2);
                }
            }));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ String $url;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(String str, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(SearchFragmentVM searchFragmentVM, net.one97.paytm.searchv2.utils.Lx1jI lx1jI) {
            Intrinsics.checkNotNull(lx1jI);
            searchFragmentVM.sjlceay(lx1jI);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFragmentVM.this.new HicDZW(this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HicDZW hicDZW;
            SearchFragmentVM searchFragmentVM;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SearchFragmentVM.this.shouldReadPills = false;
                SearchFragmentVM.this.getVerticalWidgetLiveData().removeSource(SearchFragmentVM.this.getSearchResponseLivedata());
                SearchFragmentVM searchFragmentVM2 = SearchFragmentVM.this;
                Wm.MY3jR repo = searchFragmentVM2.getRepo();
                String str = this.$url;
                this.L$0 = searchFragmentVM2;
                this.label = 1;
                hicDZW = this;
                Object objEszJ2B0a = Wm.MY3jR.C0223MY3jR.eszJ2B0a(repo, str, null, null, hicDZW, 6, null);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                searchFragmentVM = searchFragmentVM2;
                obj = objEszJ2B0a;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                searchFragmentVM = (SearchFragmentVM) this.L$0;
                ResultKt.throwOnFailure(obj);
                hicDZW = this;
            }
            searchFragmentVM.lOS5q((ZKBAd) obj);
            EY5bX verticalWidgetLiveData = SearchFragmentVM.this.getVerticalWidgetLiveData();
            ZKBAd searchResponseLivedata = SearchFragmentVM.this.getSearchResponseLivedata();
            final SearchFragmentVM searchFragmentVM3 = SearchFragmentVM.this;
            verticalWidgetLiveData.addSource(searchResponseLivedata, new VVpVRy(new Function1() { // from class: net.one97.paytm.searchv2.viewmodel.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SearchFragmentVM.HicDZW.invokeSuspend$lambda$0(searchFragmentVM3, (net.one97.paytm.searchv2.utils.Lx1jI) obj2);
                }
            }));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ String $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String str, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$verticalId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(SearchFragmentVM searchFragmentVM, List list) {
            ((EY5bX) searchFragmentVM.getTopRecent()).setValue(list);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFragmentVM.this.new JQAVH(this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ZKBAd topRecent = SearchFragmentVM.this.getTopRecent();
            Intrinsics.checkNotNull(topRecent, "null cannot be cast to non-null type androidx.lifecycle.MediatorLiveData<kotlin.collections.List<net.one97.storefront.modal.sfcommon.Item>>");
            ZKBAd zKBAdEszJ2B0a = SearchFragmentVM.this.db.bsO5Vo().eszJ2B0a(this.$verticalId);
            final SearchFragmentVM searchFragmentVM = SearchFragmentVM.this;
            ((EY5bX) topRecent).addSource(zKBAdEszJ2B0a, new VVpVRy(new Function1() { // from class: net.one97.paytm.searchv2.viewmodel.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SearchFragmentVM.JQAVH.invokeSuspend$lambda$0(searchFragmentVM, (List) obj2);
                }
            }));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFragmentVM.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Wm.MY3jR repo = SearchFragmentVM.this.getRepo();
                String str = SearchFragmentVM.this.actualSearchedString;
                HashMap mMap = SearchFragmentVM.this.getMMap();
                net.one97.paytm.searchv2.model.LNd998w lNd998w = SearchFragmentVM.this.searchResponsse;
                net.one97.paytm.searchv2.model.RFQ3AA8 data = lNd998w != null ? lNd998w.getData() : null;
                String str2 = SearchFragmentVM.this.searchScreenSource;
                this.label = 1;
                if (repo.eszJ2B0a(str, mMap, data, str2, this) == coroutine_suspended) {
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
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ String $query;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String str, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(SearchFragmentVM searchFragmentVM, net.one97.paytm.searchv2.utils.Lx1jI lx1jI) {
            Intrinsics.checkNotNull(lx1jI);
            searchFragmentVM.c8t6q(lx1jI);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFragmentVM.this.new Lx1jI(this.$query, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Lx1jI lx1jI;
            SearchFragmentVM searchFragmentVM;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SearchFragmentVM.this.shouldReadPills = true;
                SearchFragmentVM.this.getVerticalWidgetLiveData().removeSource(SearchFragmentVM.this.getSearchResponseLivedata());
                SearchFragmentVM searchFragmentVM2 = SearchFragmentVM.this;
                Wm.MY3jR repo = searchFragmentVM2.getRepo();
                String str = this.$query;
                String str2 = SearchFragmentVM.this.verticalId;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
                    str2 = null;
                }
                this.L$0 = searchFragmentVM2;
                this.label = 1;
                lx1jI = this;
                Object objEszJ2B0a = Wm.MY3jR.C0223MY3jR.eszJ2B0a(repo, null, str, str2, lx1jI, 1, null);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                searchFragmentVM = searchFragmentVM2;
                obj = objEszJ2B0a;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                searchFragmentVM = (SearchFragmentVM) this.L$0;
                ResultKt.throwOnFailure(obj);
                lx1jI = this;
            }
            searchFragmentVM.lOS5q((ZKBAd) obj);
            EY5bX verticalWidgetLiveData = SearchFragmentVM.this.getVerticalWidgetLiveData();
            ZKBAd searchResponseLivedata = SearchFragmentVM.this.getSearchResponseLivedata();
            final SearchFragmentVM searchFragmentVM3 = SearchFragmentVM.this;
            verticalWidgetLiveData.addSource(searchResponseLivedata, new VVpVRy(new Function1() { // from class: net.one97.paytm.searchv2.viewmodel.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SearchFragmentVM.Lx1jI.invokeSuspend$lambda$0(searchFragmentVM3, (net.one97.paytm.searchv2.utils.Lx1jI) obj2);
                }
            }));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.searchv2.viewmodel.SearchFragmentVM$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a(String str) {
            return (str == null || str.length() == 0) ? "v1" : str;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$verticalId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFragmentVM.this.new N1vNRFSd(this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SearchFragmentVM.this.db.bsO5Vo().eLbhX59K(this.$verticalId);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Item $item;
        final /* synthetic */ String $url;
        final /* synthetic */ String $verticalId;
        int label;
        final /* synthetic */ SearchFragmentVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Item item, String str, String str2, SearchFragmentVM searchFragmentVM, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$item = item;
            this.$verticalId = str;
            this.$url = str2;
            this.this$0 = searchFragmentVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$item, this.$verticalId, this.$url, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$item.getmId().equals("KIBANA_ID")) {
                this.this$0.db.bsO5Vo().zDWsfFRp(new Xm.MY3jR(this.$verticalId + this.$item.getmId() + this.$item.getmName(), this.$url, this.$verticalId, this.$item, System.currentTimeMillis()));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ int $epoch;
        final /* synthetic */ String $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(int i10, String str, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$epoch = i10;
            this.$query = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFragmentVM.this.new SFMiYa(this.$epoch, this.$query, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                View viewELbhX59K = SearchFragmentVM.this.cachedMoneyTransferWidget;
                if (viewELbhX59K == null) {
                    viewELbhX59K = net.one97.paytm.searchv2.utils.N1vNRFSd.eszJ2B0a.eLbhX59K(SearchFragmentVM.this.getApplication());
                    SearchFragmentVM.this.cachedMoneyTransferWidget = viewELbhX59K;
                }
                if (viewELbhX59K == null) {
                    SearchFragmentVM.eeGvX4e(SearchFragmentVM.this, false, 1, null);
                    return Unit.INSTANCE;
                }
                if (this.$epoch != SearchFragmentVM.this.activeMoneyTransferOnlyEpoch) {
                    return Unit.INSTANCE;
                }
                SearchFragmentVM.this.moneyTransferOnlyWidget = viewELbhX59K;
                HashMap mapM8rcW6 = SearchFragmentVM.this.m8rcW6(viewELbhX59K);
                String str = SearchFragmentVM.this.searchScreenSource;
                if (str == null) {
                    str = "Search";
                }
                String str2 = str;
                Wm.MY3jR repo = SearchFragmentVM.this.getRepo();
                String str3 = this.$query;
                this.label = 1;
                if (repo.eszJ2B0a(str3, mapM8rcW6, null, str2, this) == coroutine_suspended) {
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
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public VVpVRy(Function1 function) {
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
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFragmentVM.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (SearchFragmentVM.this.getSearchNoResult() == null) {
                    if (p497q7.LNd998w.dhljW(SearchFragmentVM.this.getApplication())) {
                        SearchFragmentVM.this.getVerticalWidgetLiveData().postValue(new net.one97.paytm.searchv2.utils.Lx1jI.AAnYcst());
                    } else {
                        SearchFragmentVM.this.getVerticalWidgetLiveData().postValue(new net.one97.paytm.searchv2.utils.Lx1jI.N1vNRFSd());
                    }
                    SearchFragmentVM searchFragmentVM = SearchFragmentVM.this;
                    yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.NO_RESULT;
                    this.label = 1;
                    obj = searchFragmentVM.xh7Miikf(enumC2361AAnYcst, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    SearchFragmentVM.this.getIsCachedNoResult().postValue(Boxing.boxBoolean(true));
                    SearchFragmentVM searchFragmentVM2 = SearchFragmentVM.this;
                    searchFragmentVM2.rJf1uA1G(searchFragmentVM2.getSearchNoResult());
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst $page;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$page = enumC2361AAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = SearchFragmentVM.this.new XbU7b(this.$page, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            SFContainer sFContainerNMgzJAb = SearchFragmentVM.this.nMgzJAb(this.$page);
            if (sFContainerNMgzJAb == null) {
                return null;
            }
            SFContainer.DefaultImpls.getStoreFrontReponse$default(sFContainerNMgzJAb, null, qLaNltKD, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFragmentVM(Application application, Wm.MY3jR repo) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.repo = repo;
        this.noresulturl = "";
        this.mtTimeOut = yc.AAnYcst.N1vNRFSd.aXYSYCVY;
        this.db = RecentSearchDatabase.INSTANCE.eLbhX59K(application);
        this.queryHighlightTypeface = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.searchv2.viewmodel.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SearchFragmentVM.aVvcBYIN(this.njNibPNp);
            }
        });
        this.mtTitleMediumTypeface = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.searchv2.viewmodel.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SearchFragmentVM.sisiEl(this.njNibPNp);
            }
        });
        this.recentSearchIndex = -1;
        this.itemBgColor = "";
        this.displayCountIndexLiveData = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.searchv2.viewmodel.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SearchFragmentVM.eGN7m5();
            }
        });
        this.topRecent = new EY5bX();
        this.verticalWidgetLiveData = new EY5bX();
        this.mapResources = new HashMap();
        this.searchMapperWidgetLiveData = new EY5bX();
        this.moneyTransferOnlyLiveData = new AfGFIA();
        this.moneyTransferOnlyLandingFallbackLiveData = new AfGFIA();
        this.isCachedNoResult = new EY5bX();
        this.searchResponseLivedata = new EY5bX();
        this.pillsMenuList = new ArrayList();
        this.mMap = new HashMap();
        this.searchPlaceHolderLiveData = new AfGFIA();
        this.voiceSearchLiveData = new AfGFIA();
        this.pillsLiveData = new AfGFIA();
        this.currentSearchPage = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING;
        this.searchKeyboardLiveData = new AfGFIA();
        this.shimmerPositionMap = new ConcurrentHashMap();
        this.sfContainerMap = new HashMap(3);
        mVdmkF();
        qIyFhFZs();
    }

    public static final Typeface aVvcBYIN(SearchFragmentVM searchFragmentVM) {
        try {
            return p016ad.AAnYcst.eszJ2B0a.eszJ2B0a(searchFragmentVM.getApplication(), p016ad.MY3jR.INTER_SEMI_BOLD);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static final Unit bxY7oY(SearchFragmentVM searchFragmentVM, Boolean bool) {
        List<View> rvWidgets;
        if (searchFragmentVM.activeMoneyTransferOnlyEpoch != 0) {
            return Unit.INSTANCE;
        }
        if (!searchFragmentVM.smw6jwGK()) {
            return Unit.INSTANCE;
        }
        SanitizedResponseModel sanitizedResponseModel = searchFragmentVM.response;
        if (sanitizedResponseModel != null && (rvWidgets = sanitizedResponseModel.getRvWidgets()) != null && (!rvWidgets.isEmpty())) {
            SanitizedResponseModel sanitizedResponseModel2 = searchFragmentVM.response;
            List<View> rvWidgets2 = sanitizedResponseModel2 != null ? sanitizedResponseModel2.getRvWidgets() : null;
            Intrinsics.checkNotNull(rvWidgets2, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.View>");
            ListIterator listIterator = ((ArrayList) rvWidgets2).listIterator();
            Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
            while (listIterator.hasNext()) {
                int iNextIndex = listIterator.nextIndex();
                Object next = listIterator.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                View view = (View) next;
                if (view.getExternalConfig() != null) {
                    Object externalConfig = view.getExternalConfig();
                    Intrinsics.checkNotNull(externalConfig, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                    if (Intrinsics.areEqual(((Map) externalConfig).get("method"), "search-mt")) {
                        searchFragmentVM.shimmerPositionMap.put(Integer.valueOf(iNextIndex), view);
                        Objects.toString(view.getStateMap());
                        HashMap<Object, Object> stateMap = view.getStateMap();
                        Boolean bool2 = Boolean.TRUE;
                        stateMap.put(SFConstants.SHOW_SHIMMER, bool2);
                        view.getStateMap().put(SFConstants.VERTICAL_OWNED_CONFIG_ENABLED, bool2);
                    }
                }
            }
        }
        SanitizedResponseModel sanitizedResponseModel3 = searchFragmentVM.response;
        List<View> rvWidgets3 = sanitizedResponseModel3 != null ? sanitizedResponseModel3.getRvWidgets() : null;
        if (rvWidgets3 == null || rvWidgets3.isEmpty()) {
            searchFragmentVM.pillsMenuList.clear();
            searchFragmentVM.pillsLiveData.postValue(searchFragmentVM.pillsMenuList);
            searchFragmentVM.sgsBv();
        } else {
            SanitizedResponseModel sanitizedResponseModel4 = searchFragmentVM.response;
            if (sanitizedResponseModel4 != null) {
                searchFragmentVM.mnnFu(sanitizedResponseModel4);
            }
            EY5bX eY5bX = searchFragmentVM.verticalWidgetLiveData;
            SanitizedResponseModel sanitizedResponseModel5 = searchFragmentVM.response;
            eY5bX.postValue(sanitizedResponseModel5 != null ? new net.one97.paytm.searchv2.utils.Lx1jI.XbU7b(sanitizedResponseModel5.getRvWidgets()) : null);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void cC1u7(SearchFragmentVM searchFragmentVM, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        searchFragmentVM.eeLOeo0r(z10);
    }

    public static final AfGFIA eGN7m5() {
        return new AfGFIA();
    }

    public static /* synthetic */ void eeGvX4e(SearchFragmentVM searchFragmentVM, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        searchFragmentVM.kwniG(z10);
    }

    public static final Unit ewis9(SearchFragmentVM searchFragmentVM, net.one97.paytm.searchv2.model.MY3jR mY3jR) {
        Objects.toString(mY3jR);
        Objects.toString(mY3jR);
        if (mY3jR == null) {
            return Unit.INSTANCE;
        }
        if (searchFragmentVM.activeMoneyTransferOnlyEpoch != 0) {
            searchFragmentVM.rGuJugJ(mY3jR.eszJ2B0a());
        } else if (searchFragmentVM.smw6jwGK()) {
            searchFragmentVM.ahGz5t(mY3jR.eszJ2B0a(), mY3jR.aXYSYCVY());
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ HashMap hOufK(SearchFragmentVM searchFragmentVM, Map map, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 8;
        }
        return searchFragmentVM.cS1hSU(map, i10);
    }

    public static /* synthetic */ ArrayList lyNDS(SearchFragmentVM searchFragmentVM, SanitizedResponseModel sanitizedResponseModel, ArrayList arrayList, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return searchFragmentVM.adXMZ(sanitizedResponseModel, arrayList, z10);
    }

    public static final Typeface sisiEl(SearchFragmentVM searchFragmentVM) {
        try {
            return p016ad.AAnYcst.eszJ2B0a.eszJ2B0a(searchFragmentVM.getApplication(), p016ad.MY3jR.INTER_MEDIUM);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static final Unit ziEMq(net.one97.paytm.searchv2.model.MY3jR mY3jR) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: aJzbOa5L, reason: from getter */
    public final HashMap getMMap() {
        return this.mMap;
    }

    public final void aaT6EaG(View widget, net.one97.paytm.searchv2.model.AAnYcst titleOverride) {
        String string;
        if (titleOverride == null) {
            String str = this.cachedMtWidgetTitle;
            if (str != null) {
                widget.setTitle(str);
            }
            widget.setSpannableTitle(null);
            return;
        }
        if (this.cachedMtWidgetTitle == null) {
            this.cachedMtWidgetTitle = widget.getTitle();
        }
        Application application = getApplication();
        String string2 = application.getString(p229he.JQAVH.search_mt_widget_title_new_number);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        int i10 = AAnYcst.eszJ2B0a[titleOverride.ordinal()];
        if (i10 == 1) {
            string = application.getString(p229he.JQAVH.search_mt_widget_subtitle_in_contact_list);
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            string = application.getString(p229he.JQAVH.search_mt_widget_subtitle_not_in_contact_list);
        }
        Intrinsics.checkNotNull(string);
        widget.setSpannableTitle(net.one97.paytm.searchv2.utils.AAnYcst.eszJ2B0a.eszJ2B0a(string2, string, mtvoSHYx()));
    }

    public final ArrayList adXMZ(SanitizedResponseModel sanitizedResponse, ArrayList topSearches, boolean topRecentEnabled) {
        Intrinsics.checkNotNullParameter(sanitizedResponse, "sanitizedResponse");
        Intrinsics.checkNotNullParameter(topSearches, "topSearches");
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (View view : sanitizedResponse.getRvWidgets()) {
            int i11 = i10 + 1;
            if (view.getType().equals(ViewHolderFactory.TYPE_SHORTCUT_WIDGET)) {
                if (view.getExternalConfig() != null) {
                    Object externalConfig = view.getExternalConfig();
                    View.ExternalProcessingState externalState = view.getExternalState();
                    Objects.toString(externalConfig);
                    Objects.toString(externalState);
                    this.recentSearchIndex = i10;
                    Object externalConfig2 = view.getExternalConfig();
                    Intrinsics.checkNotNull(externalConfig2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                    if (Intrinsics.areEqual(((Map) externalConfig2).get("method"), SFConstants.RECENT_SEARCH)) {
                        if (!topSearches.isEmpty()) {
                            view.setItems(topSearches);
                        }
                        if (view.getPropertiesMap().containsKey((Object) "vertical_properties")) {
                            Object obj = view.getPropertiesMap().get((Object) "vertical_properties");
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.google.gson.internal.LinkedTreeMap<*, *>");
                            if (((LinkedTreeMap) obj).containsKey("item_bg")) {
                                Object obj2 = view.getPropertiesMap().get((Object) "vertical_properties");
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.google.gson.internal.LinkedTreeMap<*, *>");
                                this.itemBgColor = String.valueOf(((LinkedTreeMap) obj2).get("item_bg"));
                            }
                        }
                    }
                }
                if (!topRecentEnabled) {
                    arrayList.add(view);
                } else if (!topSearches.isEmpty()) {
                    arrayList.add(view);
                }
            } else {
                arrayList.add(view);
                if (view.getExternalConfig() != null) {
                    Object externalConfig3 = view.getExternalConfig();
                    Intrinsics.checkNotNull(externalConfig3, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                    Map map = (Map) externalConfig3;
                    if (Intrinsics.areEqual(map.get("method"), "search-mt")) {
                        this.mMap.putAll(hOufK(this, map, 0, 2, null));
                    }
                }
            }
            i10 = i11;
        }
        return arrayList;
    }

    public final void ahGz5t(HashMap data, net.one97.paytm.searchv2.model.AAnYcst titleOverride) {
        List<View> rvWidgets;
        int size;
        List<View> rvWidgets2;
        net.one97.paytm.searchv2.model.RFQ3AA8 data2;
        net.one97.paytm.searchv2.model.N1vNRFSd digital;
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap map = new HashMap(data);
        HashMap map2 = new HashMap(this.shimmerPositionMap);
        map.toString();
        Objects.toString(titleOverride);
        map2.toString();
        map.toString();
        map2.toString();
        SanitizedResponseModel sanitizedResponseModel = this.response;
        if (sanitizedResponseModel != null && (rvWidgets = sanitizedResponseModel.getRvWidgets()) != null && (!rvWidgets.isEmpty())) {
            SanitizedResponseModel sanitizedResponseModel2 = this.response;
            List<View> rvWidgets3 = sanitizedResponseModel2 != null ? sanitizedResponseModel2.getRvWidgets() : null;
            Intrinsics.checkNotNull(rvWidgets3, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.View>");
            ListIterator listIterator = ((ArrayList) rvWidgets3).listIterator();
            Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
            int i10 = -1;
            View view = null;
            while (true) {
                size = 0;
                if (!listIterator.hasNext()) {
                    break;
                }
                int iNextIndex = listIterator.nextIndex();
                Object next = listIterator.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                View view2 = (View) next;
                view2.getType();
                Objects.toString(view2.getExternalConfig());
                if (view2.getExternalConfig() != null) {
                    Object externalConfig = view2.getExternalConfig();
                    Intrinsics.checkNotNull(externalConfig, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                    Map map3 = (Map) externalConfig;
                    if (Intrinsics.areEqual(map3.get("method"), "search-mt")) {
                        Collection collection = (Collection) data.get("search-mt");
                        if (collection == null || collection.isEmpty()) {
                            if (view2.getmViewTag() != null) {
                                SanitizedResponseModel sanitizedResponseModel3 = this.response;
                                String str = view2.getmViewTag();
                                Intrinsics.checkNotNullExpressionValue(str, "getmViewTag(...)");
                                pVONR3(sanitizedResponseModel3, str);
                            }
                            if (data.get("search-mt") != null || view2.getSubViews() == null || view2.getSubViews().size() <= 0) {
                                listIterator.remove();
                            } else {
                                listIterator.set(view2.getSubViews().get(0));
                            }
                        } else {
                            Objects.toString(view2.getStateMap());
                            view = (View) SFGsonUtils.INSTANCE.getSFPojoWithoutCoroutine(view2, View.class);
                            if (view != null) {
                                List listEmptyList = (List) data.get("search-mt");
                                if (listEmptyList == null) {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                view.setItems(new ArrayList(listEmptyList));
                                view2.getStateMap().put(SFConstants.SHOW_SHIMMER, Boolean.FALSE);
                                aaT6EaG(view, titleOverride);
                                net.one97.paytm.searchv2.utils.MY3jR mY3jR = net.one97.paytm.searchv2.utils.MY3jR.eszJ2B0a;
                                int iAXYSYCVY = mY3jR.aXYSYCVY(map3, 8);
                                HashMap<Object, Object> stateMap = view.getStateMap();
                                List<Item> items = view.getItems();
                                if (items != null) {
                                    items.size();
                                }
                                Objects.toString(stateMap);
                                mY3jR.eszJ2B0a(view, iAXYSYCVY);
                                cD2sVQK(view.getItems());
                                net.one97.paytm.searchv2.model.LNd998w lNd998w = this.searchResponsse;
                                if (lNd998w != null && (data2 = lNd998w.getData()) != null && (digital = data2.getDigital()) != null) {
                                    digital.setItemCount(digital.getItemCount() + view.getItems().size());
                                }
                            }
                            i10 = iNextIndex;
                        }
                    } else {
                        Objects.toString(map3.get("method"));
                    }
                }
            }
            if (i10 != -1 && view != null) {
                SanitizedResponseModel sanitizedResponseModel4 = this.response;
                if ((sanitizedResponseModel4 != null ? sanitizedResponseModel4.getRvWidgets() : null) instanceof ArrayList) {
                    SanitizedResponseModel sanitizedResponseModel5 = this.response;
                    if (sanitizedResponseModel5 != null && (rvWidgets2 = sanitizedResponseModel5.getRvWidgets()) != null) {
                        size = rvWidgets2.size();
                    }
                    if (size > i10) {
                        SanitizedResponseModel sanitizedResponseModel6 = this.response;
                        List<View> rvWidgets4 = sanitizedResponseModel6 != null ? sanitizedResponseModel6.getRvWidgets() : null;
                        Intrinsics.checkNotNull(rvWidgets4, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.View>");
                        ((ArrayList) rvWidgets4).set(i10, view);
                    }
                }
            }
        }
        SanitizedResponseModel sanitizedResponseModel7 = this.response;
        List<View> rvWidgets5 = sanitizedResponseModel7 != null ? sanitizedResponseModel7.getRvWidgets() : null;
        ArrayList arrayList = rvWidgets5 instanceof ArrayList ? (ArrayList) rvWidgets5 : null;
        ListIterator listIterator2 = arrayList != null ? arrayList.listIterator() : null;
        while (listIterator2 != null && listIterator2.hasNext()) {
            Object next2 = listIterator2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            View view3 = (View) next2;
            view3.getType();
            Objects.toString(view3.getStateMap());
        }
        SanitizedResponseModel sanitizedResponseModel8 = this.response;
        List<View> rvWidgets6 = sanitizedResponseModel8 != null ? sanitizedResponseModel8.getRvWidgets() : null;
        if (rvWidgets6 == null || rvWidgets6.isEmpty()) {
            this.pillsMenuList.clear();
            this.pillsLiveData.postValue(this.pillsMenuList);
            sgsBv();
            return;
        }
        SanitizedResponseModel sanitizedResponseModel9 = this.response;
        if (sanitizedResponseModel9 != null) {
            mnnFu(sanitizedResponseModel9);
            net.one97.paytm.searchv2.model.LNd998w lNd998w2 = this.searchResponsse;
            if (lNd998w2 != null) {
                bJqVw(lNd998w2);
            }
        }
        EY5bX eY5bX = this.verticalWidgetLiveData;
        SanitizedResponseModel sanitizedResponseModel10 = this.response;
        eY5bX.postValue(sanitizedResponseModel10 != null ? new net.one97.paytm.searchv2.utils.Lx1jI.XbU7b(sanitizedResponseModel10.getRvWidgets()) : null);
    }

    public final void ahxwvx7(SanitizedResponseModel sanitizedResponse, ArrayList topSearches) {
        Object next;
        Intrinsics.checkNotNullParameter(sanitizedResponse, "sanitizedResponse");
        Intrinsics.checkNotNullParameter(topSearches, "topSearches");
        this.mMap.clear();
        this.response = sanitizedResponse;
        dQccS3(sanitizedResponse, topSearches);
        LinkedHashMap<Integer, IWidgetProvider> sfWidgets = sanitizedResponse.getSfWidgets();
        if (!sfWidgets.isEmpty() && sfWidgets.containsKey(107) && yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING == this.currentSearchPage) {
            IWidgetProvider iWidgetProvider = sfWidgets.get(107);
            if (iWidgetProvider instanceof BaseWidgetProvider) {
                net.one97.paytm.searchv2.utils.Bv3FS bv3FS = net.one97.paytm.searchv2.utils.Bv3FS.eszJ2B0a;
                BaseWidgetProvider baseWidgetProvider = (BaseWidgetProvider) iWidgetProvider;
                bv3FS.uYRSwDm(baseWidgetProvider.getView(), this.searchPlaceHolderLiveData);
                bv3FS.yxejkub(sanitizedResponse, baseWidgetProvider.getView(), this.voiceSearchLiveData);
                List<Item> items = baseWidgetProvider.getView().getItems();
                Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                Iterator<T> it2 = items.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((Item) next).getTag(), "keyboard"));
                Item item = (Item) next;
                boolean z10 = !StringsKt.equals(item != null ? item.getmTitle() : null, SDKConstants.FALSE, true);
                if (sanitizedResponse.getIsCacheResponse()) {
                    m9CVKvQy(sanitizedResponse, z10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b1ka9, reason: from getter */
    public final EY5bX getIsCachedNoResult() {
        return this.isCachedNoResult;
    }

    public final void bJqVw(net.one97.paytm.searchv2.model.LNd998w data) {
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap mapRJZoEBN = rJZoEBN(data);
        mapRJZoEBN.put("eventName", "page_details");
        p740yc.RFQ3AA8.aXYSYCVY().sendCustomEventWithMap("custom_event", mapRJZoEBN, getApplication());
    }

    public final void bx8pGa(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.noresulturl = url;
    }

    public final void c8t6q(net.one97.paytm.searchv2.utils.Lx1jI data) {
        net.one97.paytm.searchv2.model.N1vNRFSd digital;
        net.one97.paytm.searchv2.model.N1vNRFSd digital2;
        String gaKey;
        if (smw6jwGK()) {
            Long pageId = null;
            if (data instanceof net.one97.paytm.searchv2.utils.Lx1jI.RFQ3AA8) {
                Object objEszJ2B0a = ((net.one97.paytm.searchv2.utils.Lx1jI.RFQ3AA8) data).eszJ2B0a();
                Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.searchv2.model.SearchResponse");
                bJqVw((net.one97.paytm.searchv2.model.LNd998w) objEszJ2B0a);
                this.searchResponsse = null;
                this.pillsMenuList.clear();
                this.pillsLiveData.postValue(this.pillsMenuList);
                sgsBv();
                return;
            }
            if (!(data instanceof net.one97.paytm.searchv2.utils.Lx1jI.XbU7b)) {
                if (!(data instanceof net.one97.paytm.searchv2.utils.Lx1jI.MY3jR)) {
                    this.verticalWidgetLiveData.setValue(data);
                    return;
                }
                this.pillsMenuList.clear();
                this.pillsLiveData.postValue(this.pillsMenuList);
                this.verticalWidgetLiveData.setValue(data);
                return;
            }
            net.one97.paytm.searchv2.utils.Lx1jI.XbU7b xbU7b = (net.one97.paytm.searchv2.utils.Lx1jI.XbU7b) data;
            if (xbU7b.eszJ2B0a() instanceof net.one97.paytm.searchv2.model.LNd998w) {
                this.searchResponsse = (net.one97.paytm.searchv2.model.LNd998w) xbU7b.eszJ2B0a();
                this.response = null;
                uahdTd();
                net.one97.paytm.searchv2.model.RFQ3AA8 data2 = ((net.one97.paytm.searchv2.model.LNd998w) xbU7b.eszJ2B0a()).getData();
                if (data2 != null && (digital2 = data2.getDigital()) != null && (gaKey = digital2.getGaKey()) != null) {
                    this.searchResponseScreenName = gaKey;
                }
                net.one97.paytm.searchv2.model.RFQ3AA8 data3 = ((net.one97.paytm.searchv2.model.LNd998w) xbU7b.eszJ2B0a()).getData();
                if (data3 != null && (digital = data3.getDigital()) != null) {
                    pageId = digital.getPageId();
                }
                this.searchScreenSource = this.searchResponseScreenName + " | " + pageId;
                SFContainer sFContainerNMgzJAb = nMgzJAb(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH);
                if (sFContainerNMgzJAb != null) {
                    SFContainer.DefaultImpls.getSanitizedResponse$default(sFContainerNMgzJAb, ((net.one97.paytm.searchv2.model.LNd998w) xbU7b.eszJ2B0a()).getData().getDigital(), false, null, 4, null);
                }
            }
        }
    }

    public final void cD2sVQK(List items) {
        List list = items;
        if (list == null || list.isEmpty()) {
            return;
        }
        String str = this.actualSearchedString;
        Typeface typefaceYwA25jds = ywA25jds();
        Iterator it2 = items.iterator();
        while (it2.hasNext()) {
            Item item = (Item) it2.next();
            net.one97.paytm.searchv2.utils.JQAVH jqavh = net.one97.paytm.searchv2.utils.JQAVH.eszJ2B0a;
            item.setSpannableName(jqavh.eszJ2B0a(item.getmName(), str, typefaceYwA25jds));
            if (Intrinsics.areEqual(item.getmId(), "3212")) {
                item.setSpannableTitle(null);
            } else {
                item.setSpannableTitle(jqavh.eszJ2B0a(item.getmTitle(), str, typefaceYwA25jds));
            }
        }
    }

    public final HashMap cS1hSU(Map config, int fallbackMaxItems) {
        HashMap map = new HashMap();
        long jAXYSYCVY = net.one97.paytm.searchv2.utils.MY3jR.eszJ2B0a.aXYSYCVY(config, fallbackMaxItems) + 1;
        map.put("max_items_recent", Long.valueOf(jAXYSYCVY));
        map.put("max_items_contact", Long.valueOf(jAXYSYCVY));
        return map;
    }

    /* JADX INFO: renamed from: cSLNcU, reason: from getter */
    public final EY5bX getVerticalWidgetLiveData() {
        return this.verticalWidgetLiveData;
    }

    public final void dPwO8aR(boolean z10) {
        this.noSearchData = z10;
    }

    public final void dQccS3(SanitizedResponseModel sanitizedResponse, ArrayList topSearches) {
        Intrinsics.checkNotNullParameter(sanitizedResponse, "sanitizedResponse");
        Intrinsics.checkNotNullParameter(topSearches, "topSearches");
        ArrayList arrayListLyNDS = lyNDS(this, sanitizedResponse, topSearches, false, 4, null);
        if (this.mMap.size() > 0) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new LNd998w(null), 3, null);
            return;
        }
        mnnFu(sanitizedResponse);
        net.one97.paytm.searchv2.model.LNd998w lNd998w = this.searchResponsse;
        if (lNd998w != null) {
            bJqVw(lNd998w);
        }
        this.verticalWidgetLiveData.setValue(new net.one97.paytm.searchv2.utils.Lx1jI.XbU7b(arrayListLyNDS));
    }

    public final void dalcauvV(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.currentSearchPage = source;
    }

    public final SFContainerModel e6rmnLZn(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst page, String storefrontUiType) {
        int i10;
        boolean z10 = false;
        VRequestModel vRequestModel = new VRequestModel(null, false, null, null, 15, null);
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        if (mY3jRAXYSYCVY != null && mY3jRAXYSYCVY.isDarkThemeEnabled(getApplication())) {
            z10 = true;
        }
        int i11 = AAnYcst.aXYSYCVY[page.ordinal()];
        if (i11 == 1) {
            vRequestModel.setVerticalUsingSFBgColor(true);
            vRequestModel.setVerticalScreenDefaultBgColor(z10 ? SFConstants.SF_DARK_COLOR_CONSTANT : SFConstants.SF_WHITE_COLOR_CONSTANT);
            i10 = 1010;
        } else if (i11 == 2) {
            i10 = 1011;
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = 1012;
        }
        int i12 = i10;
        vRequestModel.setForcedStoreFrontUiType(INSTANCE.eszJ2B0a(storefrontUiType));
        vRequestModel.setHomeExpEnabled(true);
        vRequestModel.setPaytmColorsSupported(true);
        MetaDetails metaDetails = new MetaDetails("Search");
        metaDetails.setDarkModeEnabled(z10);
        vRequestModel.setMetaDetails(metaDetails);
        return new SFContainerModel(xtQACAHT(page), "/h/search-screen-clpid-13745", CJRCommonNetworkCall.VerticalId.HOME, (SFUtils.BannerOrientation) null, i12, vRequestModel, 8, (DefaultConstructorMarker) null);
    }

    public final void eeLOeo0r(boolean flag) {
        if (this.landingurl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingurl");
        }
        net.one97.paytm.searchv2.utils.N1vNRFSd n1vNRFSd = net.one97.paytm.searchv2.utils.N1vNRFSd.eszJ2B0a;
        Application application = getApplication();
        String str = this.landingurl;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingurl");
            str = null;
        }
        yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING;
        HomeResponse homeResponseEszJ2B0a = n1vNRFSd.eszJ2B0a(application, str, nMgzJAb(enumC2361AAnYcst));
        if (homeResponseEszJ2B0a != null) {
            SFContainer sFContainerNMgzJAb = nMgzJAb(enumC2361AAnYcst);
            if (sFContainerNMgzJAb != null) {
                SFContainer.DefaultImpls.getSanitizedResponse$default(sFContainerNMgzJAb, homeResponseEszJ2B0a, true, null, 4, null);
                return;
            }
            return;
        }
        m9CVKvQy(null, true);
        if (p497q7.LNd998w.dhljW(getApplication())) {
            this.verticalWidgetLiveData.postValue(new net.one97.paytm.searchv2.utils.Lx1jI.AAnYcst());
        } else {
            this.verticalWidgetLiveData.postValue(new net.one97.paytm.searchv2.utils.Lx1jI.N1vNRFSd());
        }
    }

    public final void eexffCIX(long timeout) {
        this.mtTimeOut = Long.valueOf(timeout);
    }

    public final void f65E22u(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst page, SFLifeCycleDataModel lifecycleModel) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(lifecycleModel, "lifecycleModel");
        SFContainer sFContainer = (SFContainer) getSfContainerMap().get(page);
        if (sFContainer != null) {
            sFContainer.setLifecycleComponents(lifecycleModel);
        }
    }

    public final void gQqCm(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        HashMap map = new HashMap();
        map.put("event_action", "pill_clicked");
        map.put("vertical_name", "Search");
        String strOZ7qYn = p497q7.LNd998w.oZ7qYn(getApplication());
        if (strOZ7qYn != null) {
            map.put("Advertising_ID", strOZ7qYn);
        }
        Object objOyaOvpOs = p740yc.RFQ3AA8.eLbhX59K().oyaOvpOs(getApplication());
        if (objOyaOvpOs != null) {
            map.put(GAUtil.CUSTOMER_ID, objOyaOvpOs);
        }
        String str = this.searchResponseScreenName;
        if (str != null) {
            map.put("screenName", str);
        }
        map.put(GAUtil.EVENT, "custom_event");
        String str2 = this.actualSearchedString;
        if (str2 == null) {
            str2 = "";
        }
        map.put("search_term", str2);
        if (item.getmName() != null) {
            map.put(GAUtil.CREATIVE, item.getmName());
        }
        if (item.getmId() != null) {
            map.put("view_id", item.getmId());
        }
        if (item.getStorefrontId() != null) {
            map.put(GAUtil.STOREFRONT_ID, item.getStorefrontId());
        }
        if (item.getAdRequestId() != null) {
            map.put("request_id", item.getAdRequestId());
        }
        if (item.getViewExp() != null) {
            map.put(GAUtil.KEY_VIEW_EXP, item.getViewExp());
        }
        if (item.getPageExp() != null) {
            map.put(GAUtil.KEY_PAGE_EXP, item.getPageExp());
        }
        if (item.getItemExp() != null) {
            map.put(GAUtil.KEY_ITEM_EXP, item.getItemExp());
        }
        if (item.getTag() != null) {
            map.put("event_label", item.getmTag());
        }
        if (item.getStorefrontUiType() != null) {
            map.put("storefront_ui_type", item.getStorefrontUiType());
        }
        p740yc.RFQ3AA8.aXYSYCVY().sendCustomEventWithMap("custom_event", map, getApplication());
    }

    public final void gSaZIdj(String eventAction) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        HashMap map = new HashMap();
        map.put("event_category", "voice_search");
        map.put("event_label", "microphone_permission");
        SanitizedResponseModel sanitizedResponseModel = this.response;
        if (sanitizedResponseModel != null) {
            Long pageId = sanitizedResponseModel.getPageId();
            if (pageId != null) {
                map.put(GAUtil.STOREFRONT_ID, Long.valueOf(pageId.longValue()));
            }
            String screenNameKey = sanitizedResponseModel.getScreenNameKey();
            if (screenNameKey != null) {
                map.put("screenName", screenNameKey);
            }
            String verticalName = sanitizedResponseModel.getVerticalName();
            if (verticalName != null) {
                map.put("vertical_name", verticalName);
            }
            String adRequestId = sanitizedResponseModel.getAdRequestId();
            if (adRequestId != null) {
                map.put("request_id", adRequestId);
            }
        }
        map.put("event_action", eventAction);
        Object objOyaOvpOs = p740yc.RFQ3AA8.eLbhX59K().oyaOvpOs(getApplication());
        if (objOyaOvpOs == null) {
            objOyaOvpOs = "";
        }
        map.put(GAUtil.CUSTOMER_ID, objOyaOvpOs);
        p740yc.RFQ3AA8.aXYSYCVY().sendCustomEventWithMap("custom_event", map, getApplication());
    }

    public final void gUh8W(String verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), null, new N1vNRFSd(verticalId, null), 2, null);
    }

    /* JADX INFO: renamed from: hLnhOuCL, reason: from getter */
    public final AfGFIA getVoiceSearchLiveData() {
        return this.voiceSearchLiveData;
    }

    public final void hvhb3(net.one97.paytm.searchv2.utils.Lx1jI lx1jI) {
        this.voiceSearchNoResult = lx1jI;
    }

    public final void i79wcYC(String vertical) {
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        this.vertical = vertical;
    }

    public final void iu8f9oI(String itemText, SanitizedResponseModel sanitizedResponseGlobal) {
        String verticalName;
        Long pageId;
        String screenNameKey;
        Intrinsics.checkNotNullParameter(itemText, "itemText");
        HashMap map = new HashMap();
        String str = "Search";
        if (sanitizedResponseGlobal == null || (verticalName = sanitizedResponseGlobal.getVerticalName()) == null) {
            verticalName = "Search";
        }
        map.put("vertical_name", verticalName);
        if (sanitizedResponseGlobal != null && (screenNameKey = sanitizedResponseGlobal.getScreenNameKey()) != null) {
            str = screenNameKey;
        }
        map.put("screenName", str);
        map.put("eventName", "search_type_start");
        map.put("search_term", itemText);
        if (sanitizedResponseGlobal != null && (pageId = sanitizedResponseGlobal.getPageId()) != null) {
            map.put(GAUtil.STOREFRONT_ID, Long.valueOf(pageId.longValue()));
        }
        p740yc.RFQ3AA8.aXYSYCVY().sendCustomEventWithMap("custom_event", map, getApplication());
    }

    /* JADX INFO: renamed from: j7Fl83, reason: from getter */
    public final AfGFIA getPillsLiveData() {
        return this.pillsLiveData;
    }

    /* JADX INFO: renamed from: jG8vLKI, reason: from getter */
    public final AfGFIA getSearchKeyboardLiveData() {
        return this.searchKeyboardLiveData;
    }

    public final void jHZuq(SanitizedResponseModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        net.one97.paytm.searchv2.utils.Lx1jI xbU7b = !data.getRvWidgets().isEmpty() ? new net.one97.paytm.searchv2.utils.Lx1jI.XbU7b(data) : new net.one97.paytm.searchv2.utils.Lx1jI.RFQ3AA8(new Object());
        this.searchNoResult = xbU7b;
        rJf1uA1G(xbU7b);
    }

    public final void jU0WYe(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.landingurl = url;
    }

    public final void jbLylZb7(String verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.verticalId = verticalId;
    }

    public final AfGFIA jcL6PiUV() {
        return (AfGFIA) this.displayCountIndexLiveData.getValue();
    }

    public final void jeZdGEk() {
        this.verticalWidgetLiveData.setValue(new net.one97.paytm.searchv2.utils.Lx1jI.MY3jR(new Object(), new NetworkCustomError(), -1, null));
    }

    /* JADX INFO: renamed from: kD6QDVn, reason: from getter */
    public final net.one97.paytm.searchv2.utils.Lx1jI getVoiceSearchNoResult() {
        return this.voiceSearchNoResult;
    }

    public final void kYt7w() {
        this.verticalWidgetLiveData.removeSource(this.searchResponseLivedata);
    }

    public final void kwniG(boolean clearRetention) {
        this.moneyTransferOnlyEpoch++;
        this.activeMoneyTransferOnlyEpoch = 0;
        this.moneyTransferOnlyWidget = null;
        this.moneyTransferOnlyLandingFallbackLiveData.postValue(Boolean.FALSE);
        if (clearRetention) {
            nTsRtF9();
        }
    }

    public final void l7N8t() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(null), 3, null);
    }

    public final void lJEvO() {
        this.repo.zPJpxWz();
    }

    public final void lOS5q(ZKBAd zKBAd) {
        Intrinsics.checkNotNullParameter(zKBAd, "<set-?>");
        this.searchResponseLivedata = zKBAd;
    }

    /* JADX INFO: renamed from: lfkSI, reason: from getter */
    public final Wm.MY3jR getRepo() {
        return this.repo;
    }

    public final HashMap m8rcW6(View widget) {
        Object externalConfig = widget.getExternalConfig();
        return cS1hSU(externalConfig instanceof Map ? (Map) externalConfig : null, 20);
    }

    public final void m9CVKvQy(SanitizedResponseModel sanitizedResponse, boolean showKeyboard) {
        String screenNameKey;
        this.searchKeyboardLiveData.postValue(Boolean.valueOf(showKeyboard));
        if (sanitizedResponse == null || (screenNameKey = sanitizedResponse.getScreenNameKey()) == null) {
            screenNameKey = "Search";
        }
        uGNMI(screenNameKey, showKeyboard, sanitizedResponse != null ? sanitizedResponse.getAdRequestId() : null, sanitizedResponse != null ? sanitizedResponse.getPageId() : null);
    }

    public final void mHsPVeZ1(String itemText, int searchType, String event, String eventName) {
        Intrinsics.checkNotNullParameter(itemText, "itemText");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap map = new HashMap();
        map.put("app_language", "en");
        map.put("vertical_name", "Search");
        Object objOyaOvpOs = p740yc.RFQ3AA8.eLbhX59K().oyaOvpOs(getApplication());
        if (objOyaOvpOs == null) {
            objOyaOvpOs = "";
        }
        map.put(GAUtil.CUSTOMER_ID, objOyaOvpOs);
        String str = this.actualSearchedString;
        map.put("search_term", str != null ? str : "");
        map.put("screenName", "/h/search-screen-clpid-13745");
        if (itemText.length() != 0) {
            map.put("event_label", itemText);
        }
        map.put(GAUtil.EVENT, event);
        map.put("eventName", eventName);
        if (searchType == 3) {
            map.put(Ac.RFQ3AA8.GTM_KEY_HOT_SEARCH_TERM, itemText);
        }
        p740yc.RFQ3AA8.aXYSYCVY().sendCustomEventWithMap("custom_event", map, getApplication());
    }

    public final void mVdmkF() {
        this.repo.dUI84().observeForever(new VVpVRy(new Function1() { // from class: net.one97.paytm.searchv2.viewmodel.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchFragmentVM.ewis9(this.njNibPNp, (net.one97.paytm.searchv2.model.MY3jR) obj);
            }
        }));
    }

    public final void mVyDwN(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        kwniG(false);
        this.moneyTransferOnlyLandingFallbackLiveData.postValue(Boolean.FALSE);
        uahdTd();
        this.actualSearchedString = query;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new Lx1jI(query, null), 3, null);
    }

    public final void mam7B(net.one97.paytm.searchv2.utils.Lx1jI it2) {
        if (!(it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.XbU7b)) {
            if (it2 != null) {
                this.verticalWidgetLiveData.setValue(it2);
                return;
            }
            return;
        }
        net.one97.paytm.searchv2.utils.Lx1jI.XbU7b xbU7b = (net.one97.paytm.searchv2.utils.Lx1jI.XbU7b) it2;
        Object objEszJ2B0a = xbU7b.eszJ2B0a();
        Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.searchv2.model.SearchSFResponse");
        ((net.one97.paytm.searchv2.model.N1vNRFSd) objEszJ2B0a).setApiSource(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.NO_RESULT);
        if (((net.one97.paytm.searchv2.model.N1vNRFSd) xbU7b.eszJ2B0a()).getPage() == null || ((net.one97.paytm.searchv2.model.N1vNRFSd) xbU7b.eszJ2B0a()).getPage().size() <= 0) {
            return;
        }
        this.verticalWidgetLiveData.setValue(new net.one97.paytm.searchv2.utils.Lx1jI.XbU7b(SFUtils.INSTANCE.getSanitizedResponse((HomeResponse) xbU7b.eszJ2B0a(), false).getRvWidgets()));
    }

    /* JADX INFO: renamed from: mbqfW, reason: from getter */
    public final String getItemBgColor() {
        return this.itemBgColor;
    }

    public final void mnnFu(SanitizedResponseModel sanitizedResponse) {
        Intrinsics.checkNotNullParameter(sanitizedResponse, "sanitizedResponse");
        if (getCurrentSearchPage() == yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH && this.shouldReadPills) {
            LinkedHashMap<Integer, IWidgetProvider> sfWidgets = sanitizedResponse.getSfWidgets();
            if (sfWidgets.isEmpty() || !sfWidgets.containsKey(107)) {
                this.pillsMenuList.clear();
                this.pillsLiveData.postValue(this.pillsMenuList);
                return;
            }
            IWidgetProvider iWidgetProvider = sfWidgets.get(107);
            if (iWidgetProvider instanceof BaseWidgetProvider) {
                BaseWidgetProvider baseWidgetProvider = (BaseWidgetProvider) iWidgetProvider;
                if (baseWidgetProvider.getView().getItems() != null) {
                    this.pillsMenuList.clear();
                    List<Item> items = baseWidgetProvider.getView().getItems();
                    Intrinsics.checkNotNull(items, "null cannot be cast to non-null type java.util.ArrayList<@[FlexibleNullability] net.one97.storefront.modal.sfcommon.Item?>");
                    Iterator it2 = ((ArrayList) items).iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        Item item = (Item) it2.next();
                        SFUtils sFUtils = SFUtils.INSTANCE;
                        Intrinsics.checkNotNull(item);
                        sFUtils.setExpIds(item, baseWidgetProvider.getView());
                    }
                    ArrayList arrayList = this.pillsMenuList;
                    List<Item> items2 = baseWidgetProvider.getView().getItems();
                    Intrinsics.checkNotNull(items2, "null cannot be cast to non-null type java.util.ArrayList<@[FlexibleNullability] net.one97.storefront.modal.sfcommon.Item?>");
                    arrayList.addAll((ArrayList) items2);
                    this.pillsLiveData.postValue(this.pillsMenuList);
                }
            }
        }
    }

    /* JADX INFO: renamed from: mpAwBV, reason: from getter */
    public final AfGFIA getMoneyTransferOnlyLandingFallbackLiveData() {
        return this.moneyTransferOnlyLandingFallbackLiveData;
    }

    public final Typeface mtvoSHYx() {
        return (Typeface) this.mtTitleMediumTypeface.getValue();
    }

    public final SFContainer nMgzJAb(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst page) {
        return (SFContainer) getSfContainerMap().get(page);
    }

    public final void nTsRtF9() {
        this.lastSuccessfulMoneyTransferOnlyQuery = null;
        this.lastMoneyTransferOnlyFilledWidget = null;
        this.moneyTransferOnlyHadResults = false;
    }

    /* JADX INFO: renamed from: nuVNgEgU, reason: from getter */
    public final Map getSfContainerMap() {
        return this.sfContainerMap;
    }

    /* JADX INFO: renamed from: o8XBpFs, reason: from getter */
    public final yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst getCurrentSearchPage() {
        return this.currentSearchPage;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        this.response = null;
        p740yc.RFQ3AA8.eLbhX59K().eLbhX59K();
        this.repo.dUI84().removeObserver(new VVpVRy(new Function1() { // from class: net.one97.paytm.searchv2.viewmodel.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchFragmentVM.ziEMq((net.one97.paytm.searchv2.model.MY3jR) obj);
            }
        }));
    }

    public final void ovlLw(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst page, SFDataObserver observer) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(observer, "observer");
        SFContainer sFContainer = (SFContainer) getSfContainerMap().get(page);
        if (sFContainer != null) {
            sFContainer.attachObserver(observer, true);
        }
    }

    public final boolean p7HVIC() {
        if (this.moneyTransferOnlyHadResults && this.lastMoneyTransferOnlyFilledWidget != null) {
            String str = this.lastSuccessfulMoneyTransferOnlyQuery;
            String str2 = this.actualSearchedString;
            if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && StringsKt.startsWith$default(str2, str, false, 2, (Object) null) && str2.length() > str.length()) {
                return true;
            }
        }
        return false;
    }

    public final void p9kPGd(String verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new JQAVH(verticalId, null), 3, null);
    }

    /* JADX INFO: renamed from: pOWyalWZ, reason: from getter */
    public final ZKBAd getTopRecent() {
        return this.topRecent;
    }

    public final void pVONR3(SanitizedResponseModel sanitizedResponse, String tag) {
        if (sanitizedResponse != null) {
            LinkedHashMap<Integer, IWidgetProvider> sfWidgets = sanitizedResponse.getSfWidgets();
            if (sfWidgets.isEmpty() || !sfWidgets.containsKey(107)) {
                return;
            }
            IWidgetProvider iWidgetProvider = sfWidgets.get(107);
            if (iWidgetProvider instanceof BaseWidgetProvider) {
                BaseWidgetProvider baseWidgetProvider = (BaseWidgetProvider) iWidgetProvider;
                if (baseWidgetProvider.getView().getItems() == null || baseWidgetProvider.getView().getItems().size() <= 0) {
                    return;
                }
                List<Item> items = baseWidgetProvider.getView().getItems();
                Intrinsics.checkNotNull(items, "null cannot be cast to non-null type java.util.ArrayList<@[FlexibleNullability] net.one97.storefront.modal.sfcommon.Item?>");
                int size = ((ArrayList) items).size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (baseWidgetProvider.getView().getItems().get(i10).getTag() != null && StringsKt.equals(baseWidgetProvider.getView().getItems().get(i10).getTag(), tag, true)) {
                        baseWidgetProvider.getView().getItems().remove(i10);
                        return;
                    }
                }
            }
        }
    }

    public final void puVo4fuE(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        int i10 = this.moneyTransferOnlyEpoch + 1;
        this.moneyTransferOnlyEpoch = i10;
        this.activeMoneyTransferOnlyEpoch = i10;
        this.actualSearchedString = query;
        this.moneyTransferOnlyLandingFallbackLiveData.postValue(Boolean.FALSE);
        lJEvO();
        kYt7w();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new SFMiYa(i10, query, null), 3, null);
    }

    public final void qIyFhFZs() {
        this.repo.aXYSYCVY().observeForever(new VVpVRy(new Function1() { // from class: net.one97.paytm.searchv2.viewmodel.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchFragmentVM.bxY7oY(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: rFPiQv6, reason: from getter */
    public final int getRecentSearchIndex() {
        return this.recentSearchIndex;
    }

    public final void rGuJugJ(HashMap data) {
        if (this.activeMoneyTransferOnlyEpoch == 0) {
            return;
        }
        View view = this.moneyTransferOnlyWidget;
        if (view == null && (view = this.cachedMoneyTransferWidget) == null) {
            return;
        }
        List list = (List) data.get("search-mt");
        if (list == null || list.isEmpty()) {
            if (p7HVIC()) {
                View view2 = this.lastMoneyTransferOnlyFilledWidget;
                if (view2 != null) {
                    this.moneyTransferOnlyLiveData.postValue(view2);
                    return;
                }
                return;
            }
            if (this.moneyTransferOnlyHadResults) {
                this.moneyTransferOnlyLiveData.postValue(view);
                return;
            } else {
                this.moneyTransferOnlyLandingFallbackLiveData.postValue(Boolean.TRUE);
                return;
            }
        }
        View view3 = (View) SFGsonUtils.INSTANCE.getSFPojoWithoutCoroutine(view, View.class);
        if (view3 != null) {
            view = view3;
        }
        view.setItems(new ArrayList(list));
        net.one97.paytm.searchv2.utils.MY3jR mY3jR = net.one97.paytm.searchv2.utils.MY3jR.eszJ2B0a;
        Object externalConfig = view.getExternalConfig();
        mY3jR.eszJ2B0a(view, mY3jR.aXYSYCVY(externalConfig instanceof Map ? (Map) externalConfig : null, 20));
        cD2sVQK(view.getItems());
        this.moneyTransferOnlyWidget = view;
        this.moneyTransferOnlyHadResults = true;
        this.lastSuccessfulMoneyTransferOnlyQuery = this.actualSearchedString;
        this.lastMoneyTransferOnlyFilledWidget = view;
        this.moneyTransferOnlyLiveData.postValue(view);
    }

    public final HashMap rJZoEBN(net.one97.paytm.searchv2.model.LNd998w data) {
        net.one97.paytm.searchv2.model.N1vNRFSd digital;
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap map = new HashMap();
        if (data.getData() != null && (digital = data.getData().getDigital()) != null) {
            String verticalName = digital.getVerticalName();
            if (verticalName != null) {
                map.put("vertical_name", verticalName);
            }
            Object objOyaOvpOs = p740yc.RFQ3AA8.eLbhX59K().oyaOvpOs(getApplication());
            if (objOyaOvpOs == null) {
                objOyaOvpOs = "";
            }
            map.put(GAUtil.CUSTOMER_ID, objOyaOvpOs);
            String userQuery = data.getData().getUserQuery();
            if (userQuery != null) {
                map.put("search_term", userQuery);
            }
            map.put(GAUtil.STOREFRONT_ID, digital.getPageId());
            map.put(GAUtil.ITEM_COUNT, Integer.valueOf(digital.getItemCount()));
            UserContext context = digital.getContext();
            if (context != null && context.getMrequestid() != null) {
                UserContext context2 = digital.getContext();
                String mrequestid = context2 != null ? context2.getMrequestid() : null;
                Intrinsics.checkNotNull(mrequestid, "null cannot be cast to non-null type kotlin.String");
                map.put("request_id", mrequestid);
            }
            if (digital.getPageExp() != null) {
                SFJsonObject pageExp = digital.getPageExp();
                Intrinsics.checkNotNull(pageExp, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.SFJsonObject");
                map.put(GAUtil.KEY_PAGE_EXP, pageExp);
            }
            if (digital.getGaKey() != null) {
                map.put("screenName", digital.getGaKey());
            }
        }
        return map;
    }

    public final void rJf1uA1G(net.one97.paytm.searchv2.utils.Lx1jI it2) {
        if (!(it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.XbU7b)) {
            if (it2 != null) {
                this.verticalWidgetLiveData.postValue(it2);
            }
        } else {
            net.one97.paytm.searchv2.utils.Lx1jI.XbU7b xbU7b = (net.one97.paytm.searchv2.utils.Lx1jI.XbU7b) it2;
            if (!(xbU7b.eszJ2B0a() instanceof SanitizedResponseModel) || ((SanitizedResponseModel) xbU7b.eszJ2B0a()).getRvWidgets().isEmpty()) {
                return;
            }
            this.verticalWidgetLiveData.postValue(new net.one97.paytm.searchv2.utils.Lx1jI.XbU7b(((SanitizedResponseModel) xbU7b.eszJ2B0a()).getRvWidgets()));
        }
    }

    public final void rOicYIrx(Item item, String url, String verticalId) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), null, new RFQ3AA8(item, verticalId, url, this, null), 2, null);
    }

    /* JADX INFO: renamed from: rjEcYLh, reason: from getter */
    public final ZKBAd getSearchResponseLivedata() {
        return this.searchResponseLivedata;
    }

    /* JADX INFO: renamed from: roOlr, reason: from getter */
    public final net.one97.paytm.searchv2.utils.Lx1jI getSearchNoResult() {
        return this.searchNoResult;
    }

    public final void sgsBv() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new W7Cnq5(null), 2, null);
    }

    public final void sjlceay(net.one97.paytm.searchv2.utils.Lx1jI data) {
        if (data instanceof net.one97.paytm.searchv2.utils.Lx1jI.RFQ3AA8) {
            Object objEszJ2B0a = ((net.one97.paytm.searchv2.utils.Lx1jI.RFQ3AA8) data).eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.searchv2.model.SearchResponse");
            bJqVw((net.one97.paytm.searchv2.model.LNd998w) objEszJ2B0a);
            this.verticalWidgetLiveData.postValue(new net.one97.paytm.searchv2.utils.Lx1jI.LNd998w());
            return;
        }
        if (!(data instanceof net.one97.paytm.searchv2.utils.Lx1jI.XbU7b)) {
            this.verticalWidgetLiveData.setValue(data);
            return;
        }
        net.one97.paytm.searchv2.utils.Lx1jI.XbU7b xbU7b = (net.one97.paytm.searchv2.utils.Lx1jI.XbU7b) data;
        if (xbU7b.eszJ2B0a() instanceof net.one97.paytm.searchv2.model.LNd998w) {
            this.response = null;
            this.searchResponsse = (net.one97.paytm.searchv2.model.LNd998w) xbU7b.eszJ2B0a();
            SFContainer sFContainerNMgzJAb = nMgzJAb(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH);
            if (sFContainerNMgzJAb != null) {
                SFContainer.DefaultImpls.getSanitizedResponse$default(sFContainerNMgzJAb, ((net.one97.paytm.searchv2.model.LNd998w) xbU7b.eszJ2B0a()).getData().getDigital(), false, null, 4, null);
            }
        }
    }

    public final boolean smw6jwGK() {
        String str = this.actualSearchedString;
        return (str != null ? str.length() : 0) >= 3;
    }

    public final SFContainer tsmgBj0M(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst page, VaiTyLF viewModelStoreOwner) {
        if (getSfContainerMap().get(page) == null) {
            getSfContainerMap().put(page, SFManager.INSTANCE.getInstance(viewModelStoreOwner, e6rmnLZn(page, this.storefrontUiType), true));
            SFContainer sFContainer = (SFContainer) getSfContainerMap().get(page);
            if (sFContainer != null) {
                sFContainer.enableCache(true);
            }
        }
        return (SFContainer) getSfContainerMap().get(page);
    }

    public final void uahdTd() {
        this.cachedMtWidgetTitle = null;
    }

    public final void um2Aw(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() > 0) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new HicDZW(url, null), 3, null);
        }
    }

    public final void vOPeUOp(FragmentActivity activity, Item item, String deeplink, boolean isValidDeeplink) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (isValidDeeplink) {
            p740yc.RFQ3AA8.aXYSYCVY().checkDeepLinking(activity, deeplink);
        }
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        HashMap map = new HashMap();
        map.put("vertical_name", "Search");
        map.put("screenName", item.getScreenName());
        if (!isValidDeeplink) {
            deeplink = "default";
        }
        map.put("event_label", deeplink);
        map.put("event_action", "voice_search_click");
        map.put("Advertising_ID", item.getAdRequestId());
        Object objOyaOvpOs = p740yc.RFQ3AA8.eLbhX59K().oyaOvpOs(activity);
        if (objOyaOvpOs == null) {
            objOyaOvpOs = "";
        }
        map.put(GAUtil.CUSTOMER_ID, objOyaOvpOs);
        map.put(GAUtil.STOREFRONT_ID, item.getStorefrontId());
        Unit unit = Unit.INSTANCE;
        mY3jRAXYSYCVY.sendCustomEventWithMap("custom_event", map, getApplication());
    }

    public final void vX83xAS8() {
        net.one97.paytm.searchv2.model.LNd998w lNd998w = this.searchResponsse;
        if (lNd998w != null) {
            HashMap mapRJZoEBN = rJZoEBN(lNd998w);
            mapRJZoEBN.put("eventName", "query_instance");
            p740yc.RFQ3AA8.aXYSYCVY().sendCustomEventWithMap("custom_event", mapRJZoEBN, getApplication());
        }
    }

    public final void vZVj6pRS(Map sfContainerMap, VaiTyLF viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(sfContainerMap, "sfContainerMap");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        this.sfContainerMap = sfContainerMap;
        tsmgBj0M(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING, viewModelStoreOwner);
        tsmgBj0M(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH, viewModelStoreOwner);
        tsmgBj0M(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.NO_RESULT, viewModelStoreOwner);
    }

    public final boolean vtWRdB6(String searchText, ArrayList topSearches) {
        if (searchText != null && topSearches != null) {
            int size = topSearches.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (StringsKt.equals(searchText, ((Item) topSearches.get(i10)).getmName(), true)) {
                    topSearches.remove(i10);
                    jcL6PiUV().setValue(Integer.valueOf(i10));
                    return false;
                }
            }
        }
        return false;
    }

    public final void vvJ24K(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new Bv3FS(null), 2, null);
    }

    /* JADX INFO: renamed from: wbdsoq, reason: from getter */
    public final AfGFIA getSearchPlaceHolderLiveData() {
        return this.searchPlaceHolderLiveData;
    }

    public final void x2wCHV(String storefrontUiType) {
        this.storefrontUiType = storefrontUiType;
    }

    public final Object xh7Miikf(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eszJ2B0a(), new XbU7b(enumC2361AAnYcst, null), continuation);
    }

    public final String xtQACAHT(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst page) {
        if (page != yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING) {
            if (page != yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.NO_RESULT) {
                return "";
            }
            return this.noresulturl + p497q7.Bv3FS.eLbhX59K(getApplication(), false);
        }
        String str = this.landingurl;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingurl");
            str = null;
        }
        return str + p497q7.Bv3FS.eLbhX59K(getApplication(), false);
    }

    /* JADX INFO: renamed from: yFlnvGrD, reason: from getter */
    public final EY5bX getSearchMapperWidgetLiveData() {
        return this.searchMapperWidgetLiveData;
    }

    public final void yTRok27e(String s10) {
        Intrinsics.checkNotNullParameter(s10, "s");
        this.searchText = s10;
    }

    /* JADX INFO: renamed from: ygu2r, reason: from getter */
    public final int getMapperposition() {
        return this.mapperposition;
    }

    /* JADX INFO: renamed from: ytuWpJ, reason: from getter */
    public final AfGFIA getMoneyTransferOnlyLiveData() {
        return this.moneyTransferOnlyLiveData;
    }

    public final Typeface ywA25jds() {
        return (Typeface) this.queryHighlightTypeface.getValue();
    }

    public final yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst zqwV0() {
        return this.currentSearchPage;
    }

    public final void uGNMI(String screenName, boolean showKeyboard, String adRequestId, Long pageId) {
        String str;
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        HashMap map = new HashMap();
        map.put("vertical_name", "Search");
        map.put("screenName", screenName);
        if (showKeyboard) {
            str = "shown";
        } else {
            str = "hidden";
        }
        map.put("event_label", str);
        map.put("event_action", "keyboard_state");
        Object objOyaOvpOs = p740yc.RFQ3AA8.eLbhX59K().oyaOvpOs(getApplication());
        if (objOyaOvpOs == null) {
            objOyaOvpOs = LwAUqfUpxBRxY.NyHOiEs;
        }
        map.put(GAUtil.CUSTOMER_ID, objOyaOvpOs);
        if (adRequestId != null) {
            map.put("Advertising_ID", adRequestId);
        }
        if (pageId != null) {
            map.put(GAUtil.STOREFRONT_ID, pageId);
        }
        Unit unit = Unit.INSTANCE;
        mY3jRAXYSYCVY.sendCustomEventWithMap("custom_event", map, getApplication());
    }
}
