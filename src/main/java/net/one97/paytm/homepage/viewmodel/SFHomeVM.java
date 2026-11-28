package net.one97.paytm.homepage.viewmodel;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.O5Z56VT6;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.common.entity.home.ITabFragment;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;
import net.one97.paytm.homepage.helper.XR9Xco;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.User;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.network.Resource;
import net.one97.storefront.network.Status;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.view.viewmodel.SingleEventLiveData;
import net.one97.storefront.view.viewmodel.UserContext;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.model.TooltipViewAddressModel;
import net.one97.storefront.widgets.factory.SFWidgetFactory;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000æ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\f*\u0002Ã\u0003\b\u0017\u0018\u0000 Ì\u00032\u00020\u0001:\u0002Í\u0003B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\r2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010*\u001a\u00020\u00152\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0(H\u0002¢\u0006\u0004\b*\u0010+J%\u0010-\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u00062\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0(H\u0002¢\u0006\u0004\b-\u0010.J)\u00105\u001a\u0002042\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u00152\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u001fH\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u001fH\u0002¢\u0006\u0004\b9\u00108J\u0019\u0010;\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b;\u0010<J%\u0010@\u001a\u00020\r2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0(2\u0006\u0010?\u001a\u00020\u0015H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\r2\u0006\u0010B\u001a\u00020=H\u0002¢\u0006\u0004\bC\u0010DJI\u0010J\u001a\b\u0012\u0004\u0012\u00020=0(2\"\u0010G\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020=0Ej\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020=`F2\u0006\u0010H\u001a\u00020\u00152\u0006\u0010I\u001a\u00020\u0015H\u0002¢\u0006\u0004\bJ\u0010KJ1\u0010R\u001a\u00020\r2\b\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020\u000bH\u0002¢\u0006\u0004\bR\u0010SJ'\u0010V\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010U\u001a\u00020\u0015H\u0002¢\u0006\u0004\bV\u0010WJ+\u0010\\\u001a\u00020[2\u0006\u0010Y\u001a\u00020X2\b\b\u0002\u0010Z\u001a\u00020\u00152\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\b\\\u0010]J%\u0010_\u001a\u0004\u0018\u00010\u000b2\b\u0010^\u001a\u0004\u0018\u00010N2\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\b_\u0010`J!\u0010c\u001a\u00020\r2\u0006\u0010b\u001a\u00020a2\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bc\u0010dJ!\u0010f\u001a\u00020\r2\b\u0010e\u001a\u0004\u0018\u00010[2\u0006\u0010Q\u001a\u00020\u000bH\u0003¢\u0006\u0004\bf\u0010gJM\u0010k\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u000b2\b\u0010h\u001a\u0004\u0018\u00010\u000b2\b\u0010i\u001a\u0004\u0018\u00010\u00152\b\u0010M\u001a\u0004\u0018\u00010L2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bk\u0010lJ+\u0010n\u001a\u00020\r2\u0006\u0010m\u001a\u00020\u000b2\b\u0010T\u001a\u0004\u0018\u00010\u000b2\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bn\u0010oJ\u0017\u0010r\u001a\u00020\r2\u0006\u0010q\u001a\u00020pH\u0002¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020p2\u0006\u0010t\u001a\u000202H\u0002¢\u0006\u0004\bu\u0010vJ\u0019\u0010x\u001a\u00020\u000b2\b\u0010w\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bx\u0010yJ\u0019\u0010z\u001a\u00020\r2\b\u0010t\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bz\u0010{JB\u0010\u0080\u0001\u001a\u00020\r2\u0018\u0010~\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0(0}0|2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u001f0(H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J>\u0010\u0082\u0001\u001a\u00020\r2\u0018\u0010~\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0(0}0|2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001a\u0010\u0084\u0001\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u001fH\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001d\u0010\u0087\u0001\u001a\u0004\u0018\u0001022\u0007\u0010\u0086\u0001\u001a\u000202H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J7\u0010\u008b\u0001\u001a\u00020\r2\t\u0010\u0086\u0001\u001a\u0004\u0018\u0001022\u0006\u0010)\u001a\u00020\u001f2\u0007\u0010\u0089\u0001\u001a\u00020\u000b2\u0007\u0010\u008a\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J-\u0010\u008f\u0001\u001a\u00020\u00152\u0010\u0010\u008e\u0001\u001a\u000b\u0012\u0004\u0012\u00020L\u0018\u00010\u008d\u00012\u0007\u0010\u0089\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J-\u0010\u0093\u0001\u001a\u00020\r2\u0007\u0010\u0091\u0001\u001a\u00020\u00152\u0007\u0010\u0092\u0001\u001a\u00020\u000b2\u0007\u0010\u008a\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001c\u0010\u0096\u0001\u001a\u00020\r2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0005\b\u0096\u0001\u0010<J\u0012\u0010\u0097\u0001\u001a\u00020\rH\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001a\u0010\u0099\u0001\u001a\u00020\r2\u0006\u0010t\u001a\u00020/H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0012\u0010\u009b\u0001\u001a\u00020\rH\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u0098\u0001J\"\u0010\u009c\u0001\u001a\u00020\u00152\u000f\u0010\u008e\u0001\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010(H\u0002¢\u0006\u0005\b\u009c\u0001\u0010+J3\u0010\u009f\u0001\u001a\u00020\u00152\u000f\u0010\u008e\u0001\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010(2\u000e\u0010\u009e\u0001\u001a\t\u0012\u0005\u0012\u00030\u009d\u00010(H\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J$\u0010£\u0001\u001a\u00020\r2\u0007\u0010¡\u0001\u001a\u00020\u000b2\u0007\u0010¢\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J%\u0010¦\u0001\u001a\u00020\u00152\u0007\u0010¥\u0001\u001a\u00020\u00152\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001c\u0010©\u0001\u001a\u00020\r2\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0005\b©\u0001\u0010<J\u0014\u0010ª\u0001\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001J\u001c\u0010¬\u0001\u001a\u00020\r2\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0005\b¬\u0001\u0010<J5\u0010°\u0001\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00142\u0007\u0010\u00ad\u0001\u001a\u00020\u00062\u0010\u0010¯\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010®\u0001H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0010\u0010²\u0001\u001a\u00020\r¢\u0006\u0006\b²\u0001\u0010\u0098\u0001J\u0017\u0010³\u0001\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0014¢\u0006\u0005\b³\u0001\u0010\u001dJ\u0010\u0010´\u0001\u001a\u00020\u0015¢\u0006\u0006\b´\u0001\u0010µ\u0001J)\u0010·\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u000102\u0012\u0004\u0012\u00020\r0¶\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0006\b·\u0001\u0010¸\u0001J$\u0010»\u0001\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010º\u0001\u001a\u00030¹\u0001H\u0016¢\u0006\u0006\b»\u0001\u0010¼\u0001JC\u0010¾\u0001\u001a\u00020\r2\r\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0(2\"\u0010G\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020=0Ej\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020=`F¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u001a\u0010À\u0001\u001a\u00020\r2\b\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u001a\u0010Â\u0001\u001a\u00020\r2\b\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0006\bÂ\u0001\u0010Á\u0001J\u0010\u0010Ã\u0001\u001a\u00020\r¢\u0006\u0006\bÃ\u0001\u0010\u0098\u0001J\u0010\u0010Ä\u0001\u001a\u00020\r¢\u0006\u0006\bÄ\u0001\u0010\u0098\u0001J\u0010\u0010Å\u0001\u001a\u00020\r¢\u0006\u0006\bÅ\u0001\u0010\u0098\u0001J\u0018\u0010Æ\u0001\u001a\u00020\u00152\u0006\u0010M\u001a\u00020L¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u001a\u0010È\u0001\u001a\u0004\u0018\u00010N2\u0006\u0010^\u001a\u00020\u000b¢\u0006\u0006\bÈ\u0001\u0010É\u0001J\u0018\u0010Ê\u0001\u001a\u00020\u00152\u0006\u0010M\u001a\u00020L¢\u0006\u0006\bÊ\u0001\u0010Ç\u0001J\u0010\u0010Ë\u0001\u001a\u00020\r¢\u0006\u0006\bË\u0001\u0010\u0098\u0001J\u001b\u0010Í\u0001\u001a\u00020\u00152\t\u0010Ì\u0001\u001a\u0004\u0018\u00010\u000b¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\"\u0010Ð\u0001\u001a\u00020\r2\u0007\u0010Ï\u0001\u001a\u00020a2\b\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0005\bÐ\u0001\u0010dJ\u0012\u0010Ñ\u0001\u001a\u00020\rH\u0016¢\u0006\u0006\bÑ\u0001\u0010\u0098\u0001J\u001a\u0010Ò\u0001\u001a\u00020\r2\t\b\u0002\u0010¡\u0001\u001a\u00020\u000b¢\u0006\u0005\bÒ\u0001\u0010<J#\u0010Ô\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0(0}0Ó\u0001¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J\u0019\u0010×\u0001\u001a\u00020\r2\u0007\u0010Ö\u0001\u001a\u00020\u0006¢\u0006\u0006\b×\u0001\u0010Ø\u0001J\u0012\u0010Ù\u0001\u001a\u00020\rH\u0014¢\u0006\u0006\bÙ\u0001\u0010\u0098\u0001J\u001a\u0010Ü\u0001\u001a\u00020\r2\b\u0010Û\u0001\u001a\u00030Ú\u0001¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J#\u0010Þ\u0001\u001a\u00020\r2\t\u0010\u0086\u0001\u001a\u0004\u0018\u0001022\u0006\u0010t\u001a\u00020/¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J&\u0010à\u0001\u001a\u00020\r2\t\u0010\u0086\u0001\u001a\u0004\u0018\u0001022\u0006\u0010t\u001a\u00020/H\u0086@¢\u0006\u0006\bà\u0001\u0010á\u0001J\"\u0010ä\u0001\u001a\u00020\r2\u0007\u0010â\u0001\u001a\u00020\u000b2\u0007\u0010ã\u0001\u001a\u00020\u000b¢\u0006\u0006\bä\u0001\u0010¤\u0001J\u001b\u0010å\u0001\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0014H\u0086@¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u001a\u0010ç\u0001\u001a\u00020\r2\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u000b¢\u0006\u0005\bç\u0001\u0010<J\u001c\u0010è\u0001\u001a\u00020\r2\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0005\bè\u0001\u0010<J\u0010\u0010é\u0001\u001a\u00020\u0015¢\u0006\u0006\bé\u0001\u0010µ\u0001J8\u0010î\u0001\u001a\u00020\r2\n\u0010ë\u0001\u001a\u0005\u0018\u00010ê\u00012\u0006\u0010M\u001a\u00020L2\t\u0010ì\u0001\u001a\u0004\u0018\u00010\u000b2\u0007\u0010í\u0001\u001a\u00020\u0015¢\u0006\u0006\bî\u0001\u0010ï\u0001R\u001a\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000f\n\u0005\b$\u0010ð\u0001\u001a\u0006\bñ\u0001\u0010ò\u0001R\u001b\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001R\u0018\u0010÷\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010ö\u0001R\u0019\u0010ø\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010ö\u0001Rr\u0010ü\u0001\u001a^\u0012'\u0012%\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020a ú\u0001*\u0011\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020a\u0018\u00010ù\u00010ù\u0001 ú\u0001*-\u0012'\u0012%\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020a ú\u0001*\u0011\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020a\u0018\u00010ù\u00010ù\u0001\u0018\u00010(0\u008d\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010û\u0001R+\u0010\u0082\u0002\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001\"\u0006\b\u0080\u0002\u0010\u0081\u0002R\u0019\u0010\u0083\u0002\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010ö\u0001R\u0019\u0010\u0084\u0002\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010ö\u0001R,\u0010\u008c\u0002\u001a\u0005\u0018\u00010\u0085\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002\"\u0006\b\u008a\u0002\u0010\u008b\u0002R\"\u0010\u0091\u0002\u001a\b\u0012\u0004\u0012\u00020N0|8\u0006¢\u0006\u0010\n\u0006\b\u008d\u0002\u0010\u008e\u0002\u001a\u0006\b\u008f\u0002\u0010\u0090\u0002R)\u0010\u0096\u0002\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0092\u0002\u0010ö\u0001\u001a\u0006\b\u0093\u0002\u0010µ\u0001\"\u0006\b\u0094\u0002\u0010\u0095\u0002R#\u0010\u009a\u0002\u001a\t\u0012\u0005\u0012\u00030\u0097\u00020|8\u0006¢\u0006\u0010\n\u0006\b\u0098\u0002\u0010\u008e\u0002\u001a\u0006\b\u0099\u0002\u0010\u0090\u0002R\"\u0010\u009d\u0002\u001a\b\u0012\u0004\u0012\u00020p0|8\u0006¢\u0006\u0010\n\u0006\b\u009b\u0002\u0010\u008e\u0002\u001a\u0006\b\u009c\u0002\u0010\u0090\u0002R#\u0010£\u0002\u001a\t\u0012\u0004\u0012\u00020\u00060\u009e\u00028\u0006¢\u0006\u0010\n\u0006\b\u009f\u0002\u0010 \u0002\u001a\u0006\b¡\u0002\u0010¢\u0002R\"\u0010¦\u0002\u001a\b\u0012\u0004\u0012\u00020=0|8\u0006¢\u0006\u0010\n\u0006\b¤\u0002\u0010\u008e\u0002\u001a\u0006\b¥\u0002\u0010\u0090\u0002R\"\u0010©\u0002\u001a\b\u0012\u0004\u0012\u00020=0|8\u0006¢\u0006\u0010\n\u0006\b§\u0002\u0010\u008e\u0002\u001a\u0006\b¨\u0002\u0010\u0090\u0002R\"\u0010¬\u0002\u001a\b\u0012\u0004\u0012\u0002040|8\u0006¢\u0006\u0010\n\u0006\bª\u0002\u0010\u008e\u0002\u001a\u0006\b«\u0002\u0010\u0090\u0002R\"\u0010¯\u0002\u001a\b\u0012\u0004\u0012\u00020/0|8\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010\u008e\u0002\u001a\u0006\b®\u0002\u0010\u0090\u0002R\"\u0010²\u0002\u001a\b\u0012\u0004\u0012\u00020/0|8\u0006¢\u0006\u0010\n\u0006\b°\u0002\u0010\u008e\u0002\u001a\u0006\b±\u0002\u0010\u0090\u0002R)\u0010¶\u0002\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b³\u0002\u0010ö\u0001\u001a\u0006\b´\u0002\u0010µ\u0001\"\u0006\bµ\u0002\u0010\u0095\u0002R+\u0010»\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u000b0·\u0002j\t\u0012\u0004\u0012\u00020\u000b`¸\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0002\u0010º\u0002RG\u0010Ä\u0002\u001a \u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020[0¼\u0002j\u000f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020[`½\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¾\u0002\u0010¿\u0002\u001a\u0006\bÀ\u0002\u0010Á\u0002\"\u0006\bÂ\u0002\u0010Ã\u0002R(\u0010ì\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÅ\u0002\u0010Æ\u0002\u001a\u0006\bÇ\u0002\u0010«\u0001\"\u0005\bÈ\u0002\u0010<R(\u0010Ì\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÉ\u0002\u0010Æ\u0002\u001a\u0006\bÊ\u0002\u0010«\u0001\"\u0005\bË\u0002\u0010<R(\u0010Ï\u0002\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÌ\u0002\u0010Æ\u0002\u001a\u0006\bÍ\u0002\u0010«\u0001\"\u0005\bÎ\u0002\u0010<R+\u0010Õ\u0002\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÐ\u0002\u0010Ñ\u0002\u001a\u0006\bÒ\u0002\u0010Ó\u0002\"\u0006\bÔ\u0002\u0010Á\u0001R)\u0010Ø\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0(0\u009e\u00028\u0006¢\u0006\u0010\n\u0006\bÖ\u0002\u0010 \u0002\u001a\u0006\b×\u0002\u0010¢\u0002R#\u0010Û\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0\u009e\u00028\u0006¢\u0006\u0010\n\u0006\bÙ\u0002\u0010 \u0002\u001a\u0006\bÚ\u0002\u0010¢\u0002R\u001d\u0010á\u0002\u001a\u00030Ü\u00028\u0006¢\u0006\u0010\n\u0006\bÝ\u0002\u0010Þ\u0002\u001a\u0006\bß\u0002\u0010à\u0002R\u001d\u0010ç\u0002\u001a\u00030â\u00028\u0006¢\u0006\u0010\n\u0006\bã\u0002\u0010ä\u0002\u001a\u0006\bå\u0002\u0010æ\u0002R)\u0010ë\u0002\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bè\u0002\u0010ó\u0001\u001a\u0006\bé\u0002\u0010õ\u0001\"\u0006\bê\u0002\u0010Ø\u0001R*\u0010ð\u0002\u001a\u00030â\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bì\u0002\u0010ä\u0002\u001a\u0006\bí\u0002\u0010æ\u0002\"\u0006\bî\u0002\u0010ï\u0002R:\u0010ù\u0002\u001a \u0012\n\u0012\b0ò\u0002j\u0003`ó\u00020ñ\u0002j\u000f\u0012\n\u0012\b0ò\u0002j\u0003`ó\u0002`ô\u00028\u0006¢\u0006\u0010\n\u0006\bõ\u0002\u0010ö\u0002\u001a\u0006\b÷\u0002\u0010ø\u0002R)\u0010ý\u0002\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bú\u0002\u0010ö\u0001\u001a\u0006\bû\u0002\u0010µ\u0001\"\u0006\bü\u0002\u0010\u0095\u0002R)\u0010\u0081\u0003\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bþ\u0002\u0010ö\u0001\u001a\u0006\bÿ\u0002\u0010µ\u0001\"\u0006\b\u0080\u0003\u0010\u0095\u0002R2\u0010\u0085\u0003\u001a\u00020\u00152\u0007\u0010ã\u0001\u001a\u00020\u00158\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0003\u0010ö\u0001\u001a\u0006\b\u0083\u0003\u0010µ\u0001\"\u0006\b\u0084\u0003\u0010\u0095\u0002R)\u0010\u0089\u0003\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0003\u0010ö\u0001\u001a\u0006\b\u0087\u0003\u0010µ\u0001\"\u0006\b\u0088\u0003\u0010\u0095\u0002R2\u0010\u008b\u0003\u001a\u00020\u00152\u0007\u0010ã\u0001\u001a\u00020\u00158\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u008a\u0003\u0010ö\u0001\u001a\u0006\b\u008b\u0003\u0010µ\u0001\"\u0006\b\u008c\u0003\u0010\u0095\u0002R)\u0010\u008e\u0003\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008d\u0003\u0010ö\u0001\u001a\u0006\b\u008e\u0003\u0010µ\u0001\"\u0006\b\u008f\u0003\u0010\u0095\u0002R#\u0010\u0092\u0003\u001a\t\u0012\u0004\u0012\u00020\u00150\u009e\u00028\u0006¢\u0006\u0010\n\u0006\b\u0090\u0003\u0010 \u0002\u001a\u0006\b\u0091\u0003\u0010¢\u0002R\u001b\u0010\u0095\u0003\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0003\u0010\u0094\u0003R)\u0010\u0099\u0003\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0003\u0010ö\u0001\u001a\u0006\b\u0097\u0003\u0010µ\u0001\"\u0006\b\u0098\u0003\u0010\u0095\u0002R)\u0010\u009d\u0003\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0003\u0010ö\u0001\u001a\u0006\b\u009b\u0003\u0010µ\u0001\"\u0006\b\u009c\u0003\u0010\u0095\u0002R\u001b\u0010 \u0003\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0003\u0010\u009f\u0003R*\u0010¤\u0003\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¡\u0003\u0010Æ\u0002\u001a\u0006\b¢\u0003\u0010«\u0001\"\u0005\b£\u0003\u0010<R$\u0010¨\u0003\u001a\n\u0012\u0005\u0012\u00030â\u00020\u008d\u00018\u0006¢\u0006\u0010\n\u0006\b¥\u0003\u0010û\u0001\u001a\u0006\b¦\u0003\u0010§\u0003R*\u0010¬\u0003\u001a\u00030â\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b©\u0003\u0010ä\u0002\u001a\u0006\bª\u0003\u0010æ\u0002\"\u0006\b«\u0003\u0010ï\u0002R(\u0010°\u0003\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u00ad\u0003\u0010Æ\u0002\u001a\u0006\b®\u0003\u0010«\u0001\"\u0005\b¯\u0003\u0010<R(\u0010´\u0003\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b±\u0003\u0010Æ\u0002\u001a\u0006\b²\u0003\u0010«\u0001\"\u0005\b³\u0003\u0010<R*\u0010¶\u0003\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0ù\u00010|8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0003\u0010\u008e\u0002R\u0019\u0010¸\u0003\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0003\u0010ö\u0001R0\u0010¾\u0003\u001a\t\u0012\u0005\u0012\u00030¹\u00030|8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bº\u0003\u0010\u008e\u0002\u001a\u0006\b»\u0003\u0010\u0090\u0002\"\u0006\b¼\u0003\u0010½\u0003R/\u0010Â\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0|8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¿\u0003\u0010\u008e\u0002\u001a\u0006\bÀ\u0003\u0010\u0090\u0002\"\u0006\bÁ\u0003\u0010½\u0003R\u001a\u0010º\u0001\u001a\u00030Ã\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0003\u0010Å\u0003R2\u0010É\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0(0}0|8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÆ\u0003\u0010Ç\u0003\u001a\u0006\bÈ\u0003\u0010\u0090\u0002R(\u0010Ë\u0003\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0ù\u00010Ó\u00018F¢\u0006\b\u001a\u0006\bÊ\u0003\u0010Õ\u0001¨\u0006Î\u0003"}, d2 = {"Lnet/one97/paytm/homepage/viewmodel/SFHomeVM;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "Lnet/one97/paytm/homepage/repository/LNd998w;", "repository", "", p497q7.SFMiYa.CST_FRAGMENT_POSITION, "<init>", "(Landroid/app/Application;Lnet/one97/paytm/homepage/repository/LNd998w;I)V", "height", "", "color", "", "xINpNt2d", "(ILjava/lang/String;)V", "Lnet/one97/storefront/network/RequestType;", "requestType", "", AddMoneyConstants.THIRD_PARTY_ERROR, "Landroid/content/Context;", "", "lJEvO", "(Lnet/one97/storefront/network/RequestType;Ljava/lang/Throwable;Landroid/content/Context;)Z", "statusCode", "dPwO8aR", "(Ljava/lang/Integer;Landroid/content/Context;)Z", "context", "quq9gmL", "(Landroid/content/Context;)V", "", "Lnet/one97/storefront/modal/sfcommon/View;", "iterator", "jbLylZb7", "(Ljava/util/ListIterator;)V", "isSanitizationSuccess", "njNibPNp", "(Lnet/one97/storefront/network/RequestType;Z)V", "gmzPK", "(Lnet/one97/storefront/network/RequestType;)V", "", SFConstants.VIEW, "bx8pGa", "(Ljava/util/List;)Z", "pos", "zqwV0", "(ILjava/util/List;)Z", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "sanitizedResponseModel", "isCacheble", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "lastSFResponse", "LNd/AAnYcst;", "nTsRtF9", "(Lnet/one97/storefront/modal/SanitizedResponseModel;ZLnet/one97/storefront/view/viewmodel/HomeResponse;)LNd/AAnYcst;", "jU0WYe", "(Lnet/one97/storefront/modal/sfcommon/View;)Z", "f65E22u", "storefrontUiType", "xAtQNfA", "(Ljava/lang/String;)V", "Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", "pullWidgets", "isApiHitResult", "uahdTd", "(Ljava/util/List;Z)V", "iWidgetProvider", "vOPeUOp", "(Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "sfWidgets", "isNetworkResult", "isCacheResponse", "jHZuq", "(Ljava/util/LinkedHashMap;ZZ)Ljava/util/List;", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "LM7/LNd998w;", "pdsPopId", "campaignId", "eventAction", "ldrPnFf5", "(Lnet/one97/storefront/modal/sfcommon/Item;LM7/LNd998w;Ljava/lang/String;Ljava/lang/String;)V", "widgetType", "isApiWidget", "ahGz5t", "(Ljava/lang/String;ZZ)Ljava/lang/String;", "Lnet/one97/storefront/widgets/providers/BaseWidgetProvider;", "widgetProvider", "isBypass", "LOd/MY3jR;", "vvJ24K", "(Lnet/one97/storefront/widgets/providers/BaseWidgetProvider;ZLnet/one97/storefront/modal/sfcommon/Item;)LOd/MY3jR;", SFConstants.IS_POPUP_TYPE, "sjlceay", "(LM7/LNd998w;Lnet/one97/storefront/modal/sfcommon/Item;)Ljava/lang/String;", "Lcom/paytm/utility/pds/eventflux/HicDZW;", "resultError", "ahxwvx7", "(Lcom/paytm/utility/pds/eventflux/HicDZW;Lnet/one97/storefront/modal/sfcommon/Item;)V", "homeActionModel", "ioVdxLDA", "(LOd/MY3jR;Ljava/lang/String;)V", "type", "isCacheItem", "eventValue", "xtQACAHT", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Ljava/lang/String;)V", "customMessage", "lOS5q", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/modal/sfcommon/Item;)V", "LOd/AAnYcst;", "actionModel", "rq4qoQ", "(LOd/AAnYcst;)V", "data", "roOlr", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;)LOd/AAnYcst;", "itemUrl", "yFlnvGrD", "(Ljava/lang/String;)Ljava/lang/String;", "jZtQfzH", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;)V", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/storefront/network/Resource;", "liveData", "sanitizedList", "aJzbOa5L", "(Landroidx/lifecycle/AfGFIA;Lnet/one97/storefront/network/RequestType;Ljava/util/List;)V", "mbqfW", "(Landroidx/lifecycle/AfGFIA;Lnet/one97/storefront/network/RequestType;Ljava/lang/Throwable;)V", "m8rcW6", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "response", "c8t6q", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;)Lnet/one97/storefront/view/viewmodel/HomeResponse;", "theme", "url", "vskcqLTQ", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;Ljava/lang/String;)V", "", "items", "mHsPVeZ1", "(Ljava/util/List;Ljava/lang/String;)Z", "isBottomTabUser", "mode", "hob1ko", "(ZLjava/lang/String;Ljava/lang/String;)V", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "mpAwBV", "fdmP9GD", "()V", "vo5p9AUA", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "gUh8W", "o8XBpFs", "LNd/N1vNRFSd;", "homeTabs", "eeGvX4e", "(Ljava/util/List;Ljava/util/List;)Z", Item.KEY_TAG, "msg", "tsmgBj0M", "(Ljava/lang/String;Ljava/lang/String;)V", "isOverruleInterstitialWidget", "rJZoEBN", "(ZLnet/one97/storefront/modal/sfcommon/Item;)Z", "id", "iAHTCl", "vZVj6pRS", "()Ljava/lang/String;", "p7HVIC", "fragmentPos", "", "mBgGradient", "gW1Jxr", "(Landroid/content/Context;I[Ljava/lang/String;)V", "fgJ48", "jcL6PiUV", "jeZdGEk", "()Z", "Lkotlin/Function1;", "nuVNgEgU", "(Landroid/app/Application;)Lkotlin/jvm/functions/Function1;", "Lnet/one97/storefront/client/SFDataObserver;", "sfDataObserver", "i79wcYC", "(Lnet/one97/paytm/homepage/repository/LNd998w;Lnet/one97/storefront/client/SFDataObserver;)V", "rvWidgets", "hOufK", "(Ljava/util/List;Ljava/util/LinkedHashMap;)V", "mtvoSHYx", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "ytuWpJ", "lyNDS", "pVONR3", "adXMZ", "gSaZIdj", "(Lnet/one97/storefront/modal/sfcommon/Item;)Z", "kD6QDVn", "(Ljava/lang/String;)LM7/LNd998w;", "uGNMI", "puVo4fuE", "customProperties", "ygu2r", "(Ljava/lang/String;)Z", "resultSuccess", "mnnFu", "x2wCHV", "ywA25jds", "Landroidx/lifecycle/ZKBAd;", "b1ka9", "()Landroidx/lifecycle/ZKBAd;", "visibility", "w3z30k", "(I)V", "onCleared", "Lnet/one97/storefront/client/SFLifeCycleDataModel;", "sfLifeCycleDataModel", "zYD7SXW6", "(Lnet/one97/storefront/client/SFLifeCycleDataModel;)V", "sisiEl", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "ziEMq", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;Lnet/one97/storefront/modal/SanitizedResponseModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "value", "nDrscDv", "pz7TsV", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "csdTuPIG", "hvhb3", "dalcauvV", "Landroidx/fragment/app/FragmentActivity;", "activity", "deeplink", "isValidDeeplink", "yTRok27e", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Z)V", "Lnet/one97/paytm/homepage/repository/LNd998w;", "rJf1uA1G", "()Lnet/one97/paytm/homepage/repository/LNd998w;", "I", "wbdsoq", "()I", "Z", "bgFgOverridePopupSubmitted", "isResubmissionPDS", "Lkotlin/Pair;", "kotlin.jvm.PlatformType", "Ljava/util/List;", "resubmitPopUpList", "LOd/MY3jR;", "getBgFgOverridePopup", "()LOd/MY3jR;", "dqdxF", "(LOd/MY3jR;)V", "bgFgOverridePopup", "renderCompleted", "tabbed1Present", "Landroidx/lifecycle/RkdvoZ;", "dNE3s", "Landroidx/lifecycle/RkdvoZ;", "pOWyalWZ", "()Landroidx/lifecycle/RkdvoZ;", "sTQ00MK", "(Landroidx/lifecycle/RkdvoZ;)V", "lifecycle", "i2VlO", "Landroidx/lifecycle/AfGFIA;", "nMgzJAb", "()Landroidx/lifecycle/AfGFIA;", "forceCloseLiveData", "zigsCJW", "getPrewarmResponseFetchInitiated", "z4RQA", "(Z)V", "prewarmResponseFetchInitiated", "LOd/RFQ3AA8;", "ca3iT", "lfkSI", "actionLiveData", "bBHqyf", "jG8vLKI", "categoryActionLiveData", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "xnFvJEz", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "cSLNcU", "()Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "noNetworkLiveData", "cOkM2", "e6rmnLZn", "floatingNavLiveData", "sRtu3PUY", "sgsBv", "scrollIndicatorLiveData", "ytgMq", "rjEcYLh", "homeHeaderStatusLiveData", "lw3QOa", "mVdmkF", "sanitizeModelLiveData", "qLTwSRg", "hLnhOuCL", "onRenderCompleteLiveData", "kEFka3", "eexffCIX", "kbvYIwF", "isSFCacheResponse", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "nhkrxQ", "Ljava/util/HashSet;", "pdsViewIdSubmitted", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "gzG2nSGx", "Ljava/util/HashMap;", "getMapSfPopUP", "()Ljava/util/HashMap;", "setMapSfPopUP", "(Ljava/util/HashMap;)V", "mapSfPopUP", "aunfN", "Ljava/lang/String;", "getDeeplink", "setDeeplink", "lxTJQA", "getCustomProperties", "setCustomProperties", "c7YX1WU9", "getUrlType", "setUrlType", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "unpHX", "Lnet/one97/storefront/modal/sfcommon/Item;", "getCustomItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "setCustomItem", "customItem", "jac3rpKK", "mam7B", "reminderItemsLiveData", "egwiL", "p9kPGd", "sfInvisibleWidgetViewLiveData", "LNd/RFQ3AA8;", "hPPIn", "LNd/RFQ3AA8;", "getHomeRenderingMetaModel", "()LNd/RFQ3AA8;", "homeRenderingMetaModel", "", "tEbMphw", "J", "getHomeVMInitTs", "()J", "homeVMInitTs", "vzUOf", "getReloadCount", "setReloadCount", "reloadCount", "tsE7SX", "getHomeFirstRenderingTs", "setHomeFirstRenderingTs", "(J)V", "homeFirstRenderingTs", "Ljava/util/ArrayList;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "Lkotlin/collections/ArrayList;", "rNBr2J6", "Ljava/util/ArrayList;", "getHomeSettleRunnableList", "()Ljava/util/ArrayList;", "homeSettleRunnableList", "gWHlGdCk", "qIyFhFZs", "setShouldShowMessageCount", "shouldShowMessageCount", "mmRtg", "bxY7oY", "setShouldShowPaymentPopup", "shouldShowPaymentPopup", "iAc5tE", "vX83xAS8", "fRUMnd", "isHomeSettled", "jjhZYMmG", "bJqVw", "d1Kf5", OAuthDataProviderImpl.IS_DARK_MODE, "xDFeab8G", "isHomeFullySettled", "c7h0nDNJ", "kTQyJgB", "isFinalWalkthroughListUpdated", "setFinalWalkthroughListUpdated", "qfNLGfG", "ovlLw", "isWalkthroughOverOrAborted", "iKLSkMU1", "Lnet/one97/storefront/modal/sfcommon/View;", "cacheHeaderView", "pl7gz", "gQqCm", "wAaBOFLE", "isDelayForAPIInAction", "dUMDR3", "iu8f9oI", "setCacheRenderTriggered", "isCacheRenderTriggered", "utI2b6", "LNd/AAnYcst;", "homeStatus", "qIFPdAS", "mVyDwN", "nimiGA", "sfUiType", "rIHX3", "ewis9", "()Ljava/util/List;", "sanitizeTimeList", "rVVCuD", "m9CVKvQy", "hE6Cgm", SFConstants.PAGE_ID, "jG3Kcwxd", "getScreenName", "mK94T", "screenName", "pLwVUFgf", "eeLOeo0r", "pdXyh7Bq", "verticalName", "x7Pg0Y", "_separatorData", "lMYBjm1Z", "autoRenderingEnable", "Lnet/one97/paytm/searchv2/voicesearch/LNd998w;", "fhDfH", "cC1u7", "setVoiceSearchLiveData", "(Landroidx/lifecycle/AfGFIA;)V", "voiceSearchLiveData", "xKNXp", "l7N8t", "setSearchPlaceHolderLiveData", "searchPlaceHolderLiveData", "net/one97/paytm/homepage/viewmodel/SFHomeVM$U080F", "w8CBmK", "Lnet/one97/paytm/homepage/viewmodel/SFHomeVM$U080F;", "yTL1Gt", "Lkotlin/Lazy;", "smw6jwGK", "responseLiveData", "um2Aw", "separatorData", "cYUiV", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SFHomeVM extends AndroidViewModel {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public String deeplink;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final AfGFIA categoryActionLiveData;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public String urlType;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final AfGFIA floatingNavLiveData;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final AfGFIA actionLiveData;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public RkdvoZ lifecycle;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public boolean isCacheRenderTriggered;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final SingleEventLiveData sfInvisibleWidgetViewLiveData;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Od.MY3jR bgFgOverridePopup;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public AfGFIA voiceSearchLiveData;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public boolean shouldShowMessageCount;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean bgFgOverridePopupSubmitted;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public HashMap mapSfPopUP;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final Nd.RFQ3AA8 homeRenderingMetaModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final AfGFIA forceCloseLiveData;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public boolean isHomeSettled;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public View cacheHeaderView;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public String screenName;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final SingleEventLiveData reminderItemsLiveData;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public boolean isDarkMode;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public boolean isSFCacheResponse;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public volatile boolean isFinalWalkthroughListUpdated;

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public boolean autoRenderingEnable;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final AfGFIA sanitizeModelLiveData;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public String customProperties;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public boolean shouldShowPaymentPopup;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public HashSet pdsViewIdSubmitted;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final net.one97.paytm.homepage.repository.LNd998w repository;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public String verticalName;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public boolean isDelayForAPIInAction;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean tabbed1Present;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public String sfUiType;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final AfGFIA onRenderCompleteLiveData;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public final SingleEventLiveData isWalkthroughOverOrAborted;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public final List sanitizeTimeList;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final ArrayList homeSettleRunnableList;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public long pageId;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final AfGFIA scrollIndicatorLiveData;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final long homeVMInitTs;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public long homeFirstRenderingTs;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public Item customItem;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public Nd.AAnYcst homeStatus;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int fragmentPosition;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean renderCompleted;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public int reloadCount;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public U080F sfDataObserver;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public final AfGFIA _separatorData;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public boolean isHomeFullySettled;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final List resubmitPopUpList;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public AfGFIA searchPlaceHolderLiveData;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final SingleEventLiveData noNetworkLiveData;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public final Lazy responseLiveData;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final AfGFIA homeHeaderStatusLiveData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isResubmissionPDS;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean prewarmResponseFetchInitiated;

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int v89owQ = 8;
    public static long pJRO5 = 450;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[com.paytm.utility.pds.eventflux.GU39Hcg.values().length];
            try {
                iArr[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_SHOW_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_DISCARD_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_REQUEST_REJECTED_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_FORCE_CLOSE_EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ String $key;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(String str, String str2, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$value = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFHomeVM.this.new Bv3FS(this.$key, this.$value, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Application application = SFHomeVM.this.getApplication();
            C6.AAnYcst.aXYSYCVY.dUI84(application, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).wtGiK9b(this.$key, this.$value, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class GU39Hcg implements Runnable {
        public final /* synthetic */ String vo5p9AUA;

        public GU39Hcg(String str) {
            this.vo5p9AUA = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SFHomeVM.this.p7HVIC(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(Context context, Continuation<? super Gyx10a> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Gyx10a(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C6.AAnYcst.aXYSYCVY.osx7Pl0E(this.$context, CJRCommonNetworkCall.VerticalId.HOME).wtGiK9b("sf_widget_spacing_config", yc.AAnYcst.XbU7b.eszJ2B0a(this.$context).toString(), true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Gyx10a) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class HicDZW implements Runnable {
        public HicDZW() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SFHomeVM.this.pVONR3();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class JQAVH extends SFDataObserver {
        public final /* synthetic */ SFContainer vo5p9AUA;

        public JQAVH(SFContainer sFContainer) {
            this.vo5p9AUA = sFContainer;
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public boolean isAutoRenderEnabled() {
            return false;
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationFailure(RequestType requestType, Throwable th2) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            requestType.name();
            if (th2 != null) {
                th2.getMessage();
            }
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            SFHomeVM.this.sisiEl(this.vo5p9AUA.getPreviousHomeResponse(), data);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Context context, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFHomeVM.this.new LNd998w(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.homepage.utils.MY3jR.eLbhX59K().osx7Pl0E(null);
                net.one97.paytm.homepage.utils.Lx1jI lx1jIRjljd6i = Jg4Z0Io9.eszJ2B0a.sVizei(SFHomeVM.this).rjljd6i();
                Context context = this.$context;
                this.label = 1;
                if (lx1jIRjljd6i.qLLw0g(context, this) == coroutine_suspended) {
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
    /* JADX INFO: loaded from: classes6.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $fragmentPos;
        final /* synthetic */ String[] $mBgGradient;
        int label;
        final /* synthetic */ SFHomeVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String[] strArr, Context context, SFHomeVM sFHomeVM, int i10, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$mBgGradient = strArr;
            this.$context = context;
            this.this$0 = sFHomeVM;
            this.$fragmentPos = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Lx1jI(this.$mBgGradient, this.$context, this.this$0, this.$fragmentPos, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String[] strArr = this.$mBgGradient;
            String strJoinToString$default = strArr != null ? ArraysKt.joinToString$default(strArr, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null;
            String strMTWLV = Jg4Z0Io9.eszJ2B0a.mTWLV("gradient_bg_color", net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.uTIfLNK0(this.$context), "-1", this.this$0.getRepository().zPJpxWz());
            Context context = this.$context;
            if (context != null) {
                C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).wtGiK9b(strMTWLV, strJoinToString$default, false);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.homepage.viewmodel.SFHomeVM$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class SFMiYa implements Runnable {
        public final /* synthetic */ String vo5p9AUA;

        public SFMiYa(String str) {
            this.vo5p9AUA = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SFHomeVM.this.csdTuPIG(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class U080F extends SFDataObserver {
        public final /* synthetic */ Application vo5p9AUA;

        public U080F(Application application) {
            this.vo5p9AUA = application;
        }

        public static final void dUI84(SFHomeVM sFHomeVM, SanitizedResponseModel sanitizedResponseModel, RequestType requestType, HomeResponse homeResponse) {
            boolean z10 = false;
            List listJHZuq = sFHomeVM.jHZuq(sanitizedResponseModel.getSfWidgets(), !sFHomeVM.getIsSFCacheResponse() && requestType == RequestType.REFRESH, sFHomeVM.getIsSFCacheResponse());
            if (!sFHomeVM.getIsSFCacheResponse() && requestType == RequestType.REFRESH) {
                z10 = true;
            }
            sFHomeVM.uahdTd(listJHZuq, z10);
            if (homeResponse != null) {
                sFHomeVM.rq4qoQ(sFHomeVM.roOlr(homeResponse));
            }
        }

        public static final void ivfTYNl(U080F u080f, RequestType requestType) {
            u080f.zDWsfFRp(requestType);
        }

        public static final void osx7Pl0E(RequestType requestType, SFHomeVM sFHomeVM) {
            String rawResponse;
            if (requestType == RequestType.REFRESH) {
                net.one97.paytm.homepage.utils.Lx1jI.MY3jR.osx7Pl0E(net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl, "Sanitization was valid and request type was from API, hence saving in file + controller of client", false, 2, null);
                HomeResponse previousHomeResponse = sFHomeVM.getRepository().zPJpxWz().getPreviousHomeResponse();
                if (previousHomeResponse == null || (rawResponse = previousHomeResponse.getRawResponse()) == null) {
                    return;
                }
                HomeResponse homeResponse = (HomeResponse) SFGsonUtils.getPojoFromJsonWithoutCoroutine$default(SFGsonUtils.INSTANCE, rawResponse, HomeResponse.class, false, 4, null);
                net.one97.paytm.homepage.utils.MY3jR.eLbhX59K().osx7Pl0E(homeResponse);
                if (homeResponse != null) {
                    Jg4Z0Io9.eszJ2B0a.sVizei(sFHomeVM).rjljd6i().f4bPf(sFHomeVM.getApplication(), homeResponse);
                }
                sFHomeVM.jZtQfzH(homeResponse);
            }
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public boolean isAutoRenderEnabled() {
            return SFHomeVM.this.autoRenderingEnable;
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(final RequestType requestType, final SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            SFHomeVM.INSTANCE.eszJ2B0a("onRenderComplete called " + requestType);
            net.one97.paytm.homepage.utils.Lx1jI.MY3jR.osx7Pl0E(net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl, "RenderComplete called fragpos = " + SFHomeVM.this.getFragmentPosition() + " || isDarkUser = " + Jg4Z0Io9.eszJ2B0a.baBvqf() + " || this = " + this, false, 2, null);
            SFHomeVM.this.getOnRenderCompleteLiveData().postValue(data);
            if (requestType == RequestType.REFRESH) {
                SFHomeVM.this.renderCompleted = true;
                SFHomeVM.this.fdmP9GD();
            }
            final HomeResponse previousHomeResponse = SFHomeVM.this.getRepository().zPJpxWz().getPreviousHomeResponse();
            SFHomeVM sFHomeVM = SFHomeVM.this;
            sFHomeVM.aJzbOa5L(sFHomeVM.smw6jwGK(), requestType, data.getRvWidgets());
            LogUtils.d("SFHomeVM", "Render complete for " + SFHomeVM.this.getFragmentPosition() + " " + requestType);
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.viewmodel.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    SFHomeVM.U080F.ivfTYNl(this.njNibPNp, requestType);
                }
            }, 200L);
            try {
                final SFHomeVM sFHomeVM2 = SFHomeVM.this;
                net.one97.paytm.homepage.utils.GU39Hcg.eszJ2B0a(new Runnable() { // from class: net.one97.paytm.homepage.viewmodel.GU39Hcg
                    @Override // java.lang.Runnable
                    public final void run() {
                        SFHomeVM.U080F.osx7Pl0E(requestType, sFHomeVM2);
                    }
                });
                final SFHomeVM sFHomeVM3 = SFHomeVM.this;
                net.one97.paytm.homepage.utils.GU39Hcg.aXYSYCVY(new Runnable() { // from class: net.one97.paytm.homepage.viewmodel.HicDZW
                    @Override // java.lang.Runnable
                    public final void run() {
                        SFHomeVM.U080F.dUI84(sFHomeVM3, data, requestType, previousHomeResponse);
                    }
                }, true);
            } catch (Error | Exception unused) {
            }
            if (requestType == RequestType.REFRESH) {
                Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                jg4Z0Io9.sVizei(SFHomeVM.this).mK94T("Network Response recieved & Rendered");
                jg4Z0Io9.sVizei(SFHomeVM.this).jdF33N(false);
                if (SFHomeVM.this.jeZdGEk() || !p497q7.LNd998w.iQPti(this.vo5p9AUA)) {
                    return;
                }
                SFHomeVM sFHomeVM4 = SFHomeVM.this;
                sFHomeVM4.sisiEl(sFHomeVM4.getRepository().rjljd6i(), data);
            }
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationFailure(RequestType requestType, Throwable th2) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            SFHomeVM.INSTANCE.eszJ2B0a("onSanitizationFailure called " + requestType);
            List sanitizeTimeList = SFHomeVM.this.getSanitizeTimeList();
            HomeResponse previousHomeResponse = SFHomeVM.this.getRepository().zPJpxWz().getPreviousHomeResponse();
            sanitizeTimeList.add(Long.valueOf(previousHomeResponse != null ? previousHomeResponse.getSfParseTime() : 0L));
            LogUtils.d("SFHomeVM", "Sanitization failure for " + SFHomeVM.this.getFragmentPosition() + " " + requestType);
            SFHomeVM.this.njNibPNp(requestType, false);
            zDWsfFRp(requestType);
            SFHomeVM sFHomeVM = SFHomeVM.this;
            sFHomeVM.mbqfW(sFHomeVM.smw6jwGK(), requestType, th2);
            if (RequestType.REFRESH == requestType) {
                Jg4Z0Io9.eszJ2B0a.sVizei(SFHomeVM.this).z3luKc(false);
            }
            if (SFHomeVM.this.lJEvO(requestType, th2, this.vo5p9AUA)) {
                SFHomeVM.this.quq9gmL(this.vo5p9AUA);
            }
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            SFHomeVM.INSTANCE.eszJ2B0a("onSanitizationSuccess called " + requestType);
            List sanitizeTimeList = SFHomeVM.this.getSanitizeTimeList();
            HomeResponse previousHomeResponse = SFHomeVM.this.getRepository().zPJpxWz().getPreviousHomeResponse();
            sanitizeTimeList.add(Long.valueOf(previousHomeResponse != null ? previousHomeResponse.getSfParseTime() : 0L));
            net.one97.paytm.homepage.utils.Lx1jI.MY3jR mY3jR = net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl;
            int fragmentPosition = SFHomeVM.this.getFragmentPosition();
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            net.one97.paytm.homepage.utils.Lx1jI.MY3jR.osx7Pl0E(mY3jR, "Home level sanitization start " + requestType + " || fragpos = " + fragmentPosition + " || isDarkUser = " + jg4Z0Io9.baBvqf() + " || this = " + this, false, 2, null);
            SFHomeVM.this.njNibPNp(requestType, true);
            SFHomeVM.this.kbvYIwF(requestType == RequestType.FRESH);
            SFHomeVM.this.getSanitizeModelLiveData().setValue(data);
            SFHomeVM sFHomeVM = SFHomeVM.this;
            Integer separatorHeight = data.getPageDataModel().getSeparatorHeight();
            int iIntValue = separatorHeight != null ? separatorHeight.intValue() : 0;
            String separatorColor = data.getPageDataModel().getSeparatorColor();
            if (separatorColor == null) {
                separatorColor = "";
            }
            sFHomeVM.xINpNt2d(iIntValue, separatorColor);
            if (requestType != RequestType.RELOAD) {
                SFHomeVM sFHomeVM2 = SFHomeVM.this;
                sFHomeVM2.homeStatus = sFHomeVM2.nTsRtF9(data, sFHomeVM2.getIsSFCacheResponse(), SFHomeVM.this.getRepository().zPJpxWz().getPreviousHomeResponse());
                SFHomeVM.this.gmzPK(requestType);
                SFHomeVM.this.fdmP9GD();
                if (SFHomeVM.this.getFragmentPosition() == -1 && !SFHomeVM.this.tabbed1Present) {
                    SFHomeVM.this.hOufK(data.getRvWidgets(), data.getSfWidgets());
                }
                if (requestType == RequestType.REFRESH) {
                    if (!SFHomeVM.this.getIsCacheRenderTriggered()) {
                        jg4Z0Io9.sVizei(SFHomeVM.this).ivfTYNl("first_render_source", SFHomeVM.this.getIsDelayForAPIInAction() ? "network_delay" : "network");
                    }
                    SFHomeVM.this.wAaBOFLE(false);
                    jg4Z0Io9.sVizei(SFHomeVM.this).ceTXybVl(SFCacheUtils.INSTANCE.isDbReadDone());
                    jg4Z0Io9.sVizei(SFHomeVM.this).egsKh();
                    jg4Z0Io9.sVizei(SFHomeVM.this).z3luKc(true);
                }
            } else {
                List<View> rvWidgets = data.getRvWidgets();
                LinkedHashMap<Integer, IWidgetProvider> sfWidgets = data.getSfWidgets();
                if (sfWidgets.containsKey(107)) {
                    IWidgetProvider iWidgetProvider = sfWidgets.get(107);
                    if (iWidgetProvider instanceof BaseWidgetProvider) {
                        BaseWidgetProvider baseWidgetProvider = (BaseWidgetProvider) iWidgetProvider;
                        List<Item> items = baseWidgetProvider.getView().getItems();
                        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                        if (!items.isEmpty()) {
                            SFJsonObject propertiesMap = baseWidgetProvider.getView().getPropertiesMap();
                            Object obj = propertiesMap != null ? propertiesMap.get((Object) "show_reminder") : null;
                            String str = obj instanceof String ? (String) obj : null;
                            if (str != null && Boolean.parseBoolean(str)) {
                                Intrinsics.checkNotNull(rvWidgets, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.View>");
                                ListIterator listIterator = ((ArrayList) rvWidgets).listIterator();
                                Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
                                SFHomeVM.this.jbLylZb7(listIterator);
                            }
                        }
                    }
                }
            }
            SFHomeVM sFHomeVM3 = SFHomeVM.this;
            Long pageId = data.getPageId();
            sFHomeVM3.hE6Cgm(pageId != null ? pageId.longValue() : 0L);
            SFHomeVM sFHomeVM4 = SFHomeVM.this;
            String screenNameKey = data.getScreenNameKey();
            if (screenNameKey == null) {
                screenNameKey = "";
            }
            sFHomeVM4.mK94T(screenNameKey);
            SFHomeVM sFHomeVM5 = SFHomeVM.this;
            String verticalName = data.getVerticalName();
            sFHomeVM5.pdXyh7Bq(verticalName != null ? verticalName : "");
        }

        public final void zDWsfFRp(RequestType requestType) {
            String str;
            if (SFHomeVM.this.jeZdGEk()) {
                str = "secondary tab as fragment pos = " + SFHomeVM.this.getFragmentPosition() + ", DO NOTHING!!";
            } else {
                RequestType requestType2 = RequestType.FRESH;
                if (requestType == requestType2 && p497q7.LNd998w.dhljW(this.vo5p9AUA)) {
                    str = "Not a secondary tab  at fragment pos " + SFHomeVM.this.getFragmentPosition() + ", hitting api";
                    SFHomeVM.this.x2wCHV();
                    SFHomeVM.this.getRepository().zPJpxWz().enableRefreshableApi(true);
                } else if (requestType == requestType2) {
                    str = "Primary tab OR PROD " + SFHomeVM.this.getFragmentPosition() + " but network NA";
                    SFHomeVM.this.getRepository().zPJpxWz().enableRefreshableApi(true);
                } else {
                    str = "not cache render cycle, so do nothing";
                }
            }
            LogUtils.d("SFHomeVM", str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        final /* synthetic */ String $campaignId;
        final /* synthetic */ String $eventAction;
        final /* synthetic */ Item $item;
        final /* synthetic */ M7.LNd998w $pdsPopId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(String str, Item item, M7.LNd998w lNd998w, String str2, Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
            this.$eventAction = str;
            this.$item = item;
            this.$pdsPopId = lNd998w;
            this.$campaignId = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$lambda$0(SFHomeVM sFHomeVM, Item item, com.paytm.utility.pds.eventflux.HicDZW hicDZW) {
            sFHomeVM.mnnFu(hicDZW, item);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$lambda$1(SFHomeVM sFHomeVM, Item item, com.paytm.utility.pds.eventflux.HicDZW hicDZW) {
            sFHomeVM.ahxwvx7(hicDZW, item);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFHomeVM.this.new VI3TfJlk(this.$eventAction, this.$item, this.$pdsPopId, this.$campaignId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HashMap<Object, Object> stateMap;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SFHomeVM sFHomeVM = SFHomeVM.this;
            String str = this.$eventAction;
            Item item = this.$item;
            String parentType = item != null ? item.getParentType() : null;
            Item item2 = this.$item;
            SFHomeVM.j7Fl83(sFHomeVM, str, parentType, item2 != null ? Boxing.boxBoolean(item2.isCacheResponse()) : null, this.$item, null, null, 48, null);
            SFHomeVM sFHomeVM2 = SFHomeVM.this;
            Item item3 = this.$item;
            sFHomeVM2.lOS5q(SFConstants.SUBMITTED_TO_PDS, item3 != null ? item3.getParentType() : null, this.$item);
            Item item4 = this.$item;
            Object obj2 = (item4 == null || (stateMap = item4.getStateMap()) == null) ? null : stateMap.get(SFConstants.SF_WIDGET_OVERRULE);
            if (Intrinsics.areEqual(obj2 instanceof Boolean ? (Boolean) obj2 : null, Boxing.boxBoolean(true))) {
                SFHomeVM.this.iAHTCl(this.$item.getmId());
            }
            RkdvoZ lifecycle = SFHomeVM.this.getLifecycle();
            if (lifecycle != null) {
                M7.LNd998w lNd998w = this.$pdsPopId;
                String str2 = this.$campaignId;
                final SFHomeVM sFHomeVM3 = SFHomeVM.this;
                final Item item5 = this.$item;
                new M7.U080F.MY3jR().oZ7qYn(M7.JQAVH.AJRMainActivity).uYRSwDm(CJRCommonNetworkCall.VerticalId.HOME).qLLw0g(lNd998w).uTIfLNK0(str2).rjljd6i(lifecycle).q1ORKN("Home").dUI84(new Function1() { // from class: net.one97.paytm.homepage.viewmodel.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return SFHomeVM.VI3TfJlk.invokeSuspend$lambda$2$lambda$0(sFHomeVM3, item5, (com.paytm.utility.pds.eventflux.HicDZW) obj3);
                    }
                }).osx7Pl0E(new Function1() { // from class: net.one97.paytm.homepage.viewmodel.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return SFHomeVM.VI3TfJlk.invokeSuspend$lambda$2$lambda$1(sFHomeVM3, item5, (com.paytm.utility.pds.eventflux.HicDZW) obj3);
                    }
                }).zDWsfFRp();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ String $storefrontUiType;
        int label;
        final /* synthetic */ SFHomeVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(String str, SFHomeVM sFHomeVM, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$storefrontUiType = str;
            this.this$0 = sFHomeVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$storefrontUiType, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$storefrontUiType;
            if (str != null) {
                SFHomeVM sFHomeVM = this.this$0;
                String strUTIfLNK0 = sFHomeVM.getFragmentPosition() == -1 ? net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.uTIfLNK0(sFHomeVM.getApplication()) : ((Nd.N1vNRFSd) Jg4Z0Io9.eszJ2B0a.ceTXybVl().get(sFHomeVM.getFragmentPosition())).getUrl();
                net.one97.paytm.homepage.utils.Lx1jI.MY3jR mY3jR = net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl;
                mY3jR.mK94T(sFHomeVM.getApplication(), mY3jR.jAM6dcNA(strUTIfLNK0, sFHomeVM.getFragmentPosition()), str);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class W7Cnq5 extends AfGFIA {
        @Override // androidx.lifecycle.AfGFIA, androidx.lifecycle.ZKBAd
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void postValue(Nd.AAnYcst aAnYcst) {
            if (Intrinsics.areEqual(getValue(), aAnYcst)) {
                return;
            }
            super.postValue(aAnYcst);
        }

        @Override // androidx.lifecycle.AfGFIA, androidx.lifecycle.ZKBAd
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void setValue(Nd.AAnYcst aAnYcst) {
            if (Intrinsics.areEqual(getValue(), aAnYcst)) {
                return;
            }
            super.setValue(aAnYcst);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ SanitizedResponseModel $data;
        final /* synthetic */ HomeResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(HomeResponse homeResponse, SanitizedResponseModel sanitizedResponseModel, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$response = homeResponse;
            this.$data = sanitizedResponseModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFHomeVM.this.new XbU7b(this.$response, this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SFHomeVM sFHomeVM = SFHomeVM.this;
                HomeResponse homeResponse = this.$response;
                SanitizedResponseModel sanitizedResponseModel = this.$data;
                this.label = 1;
                if (sFHomeVM.ziEMq(homeResponse, sanitizedResponseModel, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFHomeVM(final Application application, net.one97.paytm.homepage.repository.LNd998w repository, int i10) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
        this.fragmentPosition = i10;
        this.resubmitPopUpList = Collections.synchronizedList(new LinkedList());
        this.forceCloseLiveData = new AfGFIA();
        this.actionLiveData = new SingleEventLiveData();
        this.categoryActionLiveData = new SingleEventLiveData();
        this.noNetworkLiveData = new SingleEventLiveData();
        this.floatingNavLiveData = new AfGFIA();
        this.scrollIndicatorLiveData = new AfGFIA();
        this.homeHeaderStatusLiveData = new W7Cnq5();
        this.sanitizeModelLiveData = new AfGFIA();
        this.onRenderCompleteLiveData = new AfGFIA();
        this.isSFCacheResponse = true;
        this.pdsViewIdSubmitted = new HashSet();
        this.mapSfPopUP = new HashMap();
        this.deeplink = "";
        this.customProperties = "";
        this.urlType = "";
        this.reminderItemsLiveData = new SingleEventLiveData();
        this.sfInvisibleWidgetViewLiveData = new SingleEventLiveData();
        this.homeRenderingMetaModel = new Nd.RFQ3AA8(0, 0, null, null, null, null, 63, null);
        this.homeVMInitTs = System.currentTimeMillis();
        this.homeSettleRunnableList = new ArrayList();
        this.shouldShowMessageCount = true;
        this.isWalkthroughOverOrAborted = new SingleEventLiveData();
        this.sanitizeTimeList = new ArrayList();
        this.screenName = "";
        this.verticalName = "";
        this._separatorData = new AfGFIA();
        this.autoRenderingEnable = true;
        this.voiceSearchLiveData = new AfGFIA();
        this.searchPlaceHolderLiveData = new AfGFIA();
        this.sfDataObserver = new U080F(application);
        this.responseLiveData = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.viewmodel.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFHomeVM.cD2sVQK(this.njNibPNp, application);
            }
        });
        repository.rJCQt16(i10);
        i79wcYC(repository, this.sfDataObserver);
    }

    public static final void aVvcBYIN(Ref.BooleanRef booleanRef, Od.MY3jR mY3jR, BaseWidgetProvider baseWidgetProvider, Item item, SFHomeVM sFHomeVM) {
        String str;
        String ctCampaignId;
        booleanRef.element = true;
        List<Item> items = baseWidgetProvider.getView().getItems();
        Item item2 = items != null ? (Item) CollectionsKt.firstOrNull((List) items) : null;
        if (item2 != null && ((ctCampaignId = item2.getCtCampaignId()) == null || ctCampaignId.length() == 0)) {
            item2.setCtCampaignId(item2.getParentId() + "_" + item2.getmId());
        }
        if (item != null && (str = item.getmId()) != null) {
            sFHomeVM.pdsViewIdSubmitted.add(str);
        }
        sFHomeVM.bgFgOverridePopup = mY3jR;
        sFHomeVM.iAHTCl(item2 != null ? item2.getmId() : null);
        sFHomeVM.actionLiveData.postValue(mY3jR);
    }

    public static final AfGFIA cD2sVQK(SFHomeVM sFHomeVM, Application application) {
        net.one97.paytm.homepage.utils.Lx1jI.MY3jR.osx7Pl0E(net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl, "Fragment wants to observe data from Repo, load initalPage called", false, 2, null);
        if (p740yc.RFQ3AA8.aXYSYCVY().eszJ2B0a()) {
            pJRO5 = 0L;
        }
        AfGFIA afGFIA = new AfGFIA();
        sFHomeVM.repository.q1ORKN(sFHomeVM.prewarmResponseFetchInitiated, sFHomeVM.nuVNgEgU(application));
        return afGFIA;
    }

    public static final void eGN7m5(SFHomeVM sFHomeVM) {
        sFHomeVM.repository.zPJpxWz().getTooltipManager().enableTooltipFromVertical();
    }

    public static /* synthetic */ void j7Fl83(SFHomeVM sFHomeVM, String str, String str2, Boolean bool, Item item, String str3, String str4, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fireCustomEventForPopup");
        }
        if ((i10 & 16) != 0) {
            str3 = null;
        }
        if ((i10 & 32) != 0) {
            str4 = null;
        }
        sFHomeVM.xtQACAHT(str, str2, bool, item, str3, str4);
    }

    public static final void kYt7w(SFHomeVM sFHomeVM) {
        sFHomeVM.repository.zPJpxWz().getTooltipManager().enableTooltipFromVertical();
    }

    public static final void kwniG(SFHomeVM sFHomeVM) {
        sFHomeVM.repository.zPJpxWz().getTooltipManager().enableTooltipFromVertical();
    }

    public static /* synthetic */ void rFPiQv6(SFHomeVM sFHomeVM, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceReloadHome");
        }
        if ((i10 & 1) != 0) {
            str = "";
        }
        sFHomeVM.ywA25jds(str);
    }

    public static final Unit xh7Miikf(SFHomeVM sFHomeVM, HomeResponse homeResponse) {
        Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
        jg4Z0Io9.sVizei(sFHomeVM).mK94T("Cache response read : home helper " + jg4Z0Io9.sVizei(sFHomeVM) + " : isHomeLoading : " + jg4Z0Io9.sVizei(sFHomeVM).n84TFkA9() + "}");
        jg4Z0Io9.sVizei(sFHomeVM).mK94T("Consuming Cache Response because API prepone is removed");
        jg4Z0Io9.sVizei(sFHomeVM).ivfTYNl("first_render_source", SDKConstants.KEY_PRODUCTION_API);
        sFHomeVM.isCacheRenderTriggered = true;
        sFHomeVM.repository.qLLw0g(homeResponse);
        return Unit.INSTANCE;
    }

    public final void aJzbOa5L(AfGFIA liveData, RequestType requestType, List sanitizedList) {
        liveData.setValue(new Resource.Builder().status(Status.SUCCESS).requestType(requestType).body(sanitizedList).build());
    }

    public final void adXMZ() {
        Od.MY3jR mY3jR;
        if (this.bgFgOverridePopupSubmitted || (mY3jR = this.bgFgOverridePopup) == null) {
            return;
        }
        Object obj = mY3jR.eszJ2B0a().get("popup_item");
        Item item = obj instanceof Item ? (Item) obj : null;
        j7Fl83(this, "pds_popup_with_override_served_resubmitted", item != null ? item.getParentType() : null, Boolean.FALSE, item, null, SFConstants.PDS_POPUP_OVERRIDE, 16, null);
        this.actionLiveData.postValue(mY3jR);
        this.bgFgOverridePopup = null;
        this.bgFgOverridePopupSubmitted = true;
    }

    public final String ahGz5t(String widgetType, boolean isCacheResponse, boolean isApiWidget) {
        if (widgetType.equals(SFWidgetFactory.TYPE_INTERSTITIAL_V2) || widgetType.equals(SFWidgetFactory.TYPE_INTERSTITIAL_FLOATING)) {
            widgetType = SFWidgetFactory.TYPE_INTERSTETIAL;
        }
        if (!isCacheResponse || !isApiWidget) {
            return widgetType;
        }
        return widgetType + "_cache";
    }

    public final void ahxwvx7(com.paytm.utility.pds.eventflux.HicDZW resultError, Item item) {
        String str;
        String adRequestId;
        String str2;
        String adRequestId2;
        int i10 = AAnYcst.eszJ2B0a[resultError.eLbhX59K().ordinal()];
        if (i10 == 2) {
            j7Fl83(this, !resultError.eszJ2B0a() ? "pds_popup_discard" : "pds_popup_discard_bg", item != null ? item.getParentType() : null, item != null ? Boolean.valueOf(item.isCacheResponse()) : null, item, null, null, 48, null);
            if (item != null && resultError.osx7Pl0E()) {
                this.resubmitPopUpList.add(new Pair(item, resultError));
            }
            SFUtils sFUtils = SFUtils.INSTANCE;
            SFUtils.logInterstitialStateOnHawkeye$default(sFUtils, SFConstants.PDS_CALLBACK_DISCARDED, item != null ? item.getParentType() : null, SFUtils.getDetails$default(sFUtils, null, (item == null || (adRequestId = item.getAdRequestId()) == null) ? "" : adRequestId, (item == null || (str = item.getmId()) == null) ? "" : str, 1, null), null, 8, null);
            return;
        }
        if (i10 == 3) {
            j7Fl83(this, "pds_popup_reject", item != null ? item.getParentType() : null, item != null ? Boolean.valueOf(item.isCacheResponse()) : null, item, null, null, 48, null);
            if (item != null && resultError.osx7Pl0E()) {
                this.resubmitPopUpList.add(new Pair(item, resultError));
            }
            SFUtils sFUtils2 = SFUtils.INSTANCE;
            SFUtils.logInterstitialStateOnHawkeye$default(sFUtils2, SFConstants.PDS_CALLBACK_REJECTED, item != null ? item.getParentType() : null, SFUtils.getDetails$default(sFUtils2, null, (item == null || (adRequestId2 = item.getAdRequestId()) == null) ? "" : adRequestId2, (item == null || (str2 = item.getmId()) == null) ? "" : str2, 1, null), null, 8, null);
            return;
        }
        if (i10 != 4) {
            return;
        }
        if (M7.LNd998w.SF_POWERED_INTERSTITIAL_WIDGET.equals(resultError.zDWsfFRp()) && item != null) {
            String str3 = item.isCacheResponse() ? SFConstants.DISMISS_INTERSTITIAL_ID_CACHE : SFConstants.DISMISS_INTERSTITIAL_ID_NETWORK;
            SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
            String str4 = item.getmId();
            Intrinsics.checkNotNullExpressionValue(str4, "getmId(...)");
            companion.updateVerticalData(new SFVerticalCacheData(str3, new SFCacheDataType.StringTypeSF(str4), false));
            j7Fl83(this, "pds_popup_force_close", item.getParentType(), Boolean.valueOf(item.isCacheResponse()), item, null, null, 48, null);
        }
        M7.LNd998w lNd998wZDWsfFRp = resultError.zDWsfFRp();
        if (lNd998wZDWsfFRp != null) {
            this.forceCloseLiveData.postValue(lNd998wZDWsfFRp);
        }
    }

    public final ZKBAd b1ka9() {
        return smw6jwGK();
    }

    /* JADX INFO: renamed from: bJqVw, reason: from getter */
    public final boolean getIsDarkMode() {
        return this.isDarkMode;
    }

    public final boolean bx8pGa(List view) {
        return (!view.isEmpty() && zqwV0(0, view)) || (view.size() >= 2 && zqwV0(1, view)) || (view.size() >= 3 && zqwV0(2, view));
    }

    /* JADX INFO: renamed from: bxY7oY, reason: from getter */
    public final boolean getShouldShowPaymentPopup() {
        return this.shouldShowPaymentPopup;
    }

    public final void c7h0nDNJ(boolean z10) {
        this.isHomeFullySettled = z10;
        if (!z10 || this.isSFCacheResponse) {
            return;
        }
        gUh8W();
    }

    public final synchronized HomeResponse c8t6q(HomeResponse response) {
        return (HomeResponse) SFGsonUtils.INSTANCE.getSFPojoWithoutCoroutine(response, HomeResponse.class);
    }

    /* JADX INFO: renamed from: cC1u7, reason: from getter */
    public final AfGFIA getVoiceSearchLiveData() {
        return this.voiceSearchLiveData;
    }

    /* JADX INFO: renamed from: cSLNcU, reason: from getter */
    public final SingleEventLiveData getNoNetworkLiveData() {
        return this.noNetworkLiveData;
    }

    public final void csdTuPIG(String id2) {
        p740yc.RFQ3AA8.aXYSYCVY().dUI84(getApplication()).wtGiK9b("sf_rejected_popup_id", id2, true);
    }

    public final void d1Kf5(boolean z10) {
        this.isDarkMode = z10;
    }

    public final boolean dPwO8aR(Integer statusCode, Context application) {
        if (statusCode == null) {
            return false;
        }
        String strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(application, "home_retry_error");
        try {
            Intrinsics.checkNotNull(strOZ7qYn);
            List listSplit$default = StringsKt.split$default((CharSequence) strOZ7qYn, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
            }
            return ArraysKt.contains(CollectionsKt.toIntArray(arrayList), statusCode.intValue());
        } catch (NumberFormatException e10) {
            e10.getMessage();
            return false;
        }
    }

    public final boolean dalcauvV() {
        return !jeZdGEk();
    }

    public final void dqdxF(Od.MY3jR mY3jR) {
        this.bgFgOverridePopup = mY3jR;
    }

    /* JADX INFO: renamed from: e6rmnLZn, reason: from getter */
    public final AfGFIA getFloatingNavLiveData() {
        return this.floatingNavLiveData;
    }

    public final boolean eeGvX4e(List items, List homeTabs) {
        if (items == null || items.size() != homeTabs.size()) {
            return false;
        }
        List list = homeTabs;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            Item item = ((Nd.N1vNRFSd) obj).getItem();
            linkedHashMap.put(item != null ? item.getmId() : null, obj);
        }
        Iterator it2 = items.iterator();
        while (it2.hasNext()) {
            if (linkedHashMap.get(((Item) it2.next()).getmId()) == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: eeLOeo0r, reason: from getter */
    public final String getVerticalName() {
        return this.verticalName;
    }

    /* JADX INFO: renamed from: eexffCIX, reason: from getter */
    public final boolean getIsSFCacheResponse() {
        return this.isSFCacheResponse;
    }

    /* JADX INFO: renamed from: ewis9, reason: from getter */
    public final List getSanitizeTimeList() {
        return this.sanitizeTimeList;
    }

    public final boolean f65E22u(View view) {
        if (net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.c1pvtY(view)) {
            ArrayList<View> subViews = view.getSubViews();
            if (SFUtils.isReminderAnimationAllowed(subViews != null ? (View) CollectionsKt.getOrNull(subViews, 0) : null)) {
                return true;
            }
        }
        return false;
    }

    public final void fRUMnd(boolean z10) {
        this.isHomeSettled = z10;
        if (z10) {
            gmzPK(null);
            gUh8W();
        }
    }

    public final void fdmP9GD() {
        gUh8W();
    }

    public final void fgJ48() {
        this.homeSettleRunnableList.size();
        Iterator it2 = this.homeSettleRunnableList.iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        this.homeSettleRunnableList.clear();
    }

    /* JADX INFO: renamed from: gQqCm, reason: from getter */
    public final boolean getIsDelayForAPIInAction() {
        return this.isDelayForAPIInAction;
    }

    public final boolean gSaZIdj(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!Jg4Z0Io9.eszJ2B0a.sVizei(this).rjljd6i().jdF33N(item)) {
            return uGNMI(item);
        }
        this.customItem = item;
        return true;
    }

    public final void gUh8W() {
        View view;
        if (this.isSFCacheResponse) {
            tsmgBj0M("SfTooltipPopupManager", "checkAndShowTooltips() returning as its not network response");
            return;
        }
        if (!this.renderCompleted) {
            tsmgBj0M("SfTooltipPopupManager", "checkAndShowTooltips() returning as home is not renderCompleted");
            return;
        }
        if (!this.isHomeSettled) {
            tsmgBj0M("SfTooltipPopupManager", "checkAndShowTooltips() returning as home is not settled");
            return;
        }
        if (!this.isHomeFullySettled && !jeZdGEk()) {
            tsmgBj0M("SfTooltipPopupManager", "checkAndShowTooltips() returning as home is not fully settled");
            return;
        }
        Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
        if (jg4Z0Io9.cn2fu() && jg4Z0Io9.zlPyDfl()) {
            tsmgBj0M("SfTooltipPopupManager", "checkAndShowTooltips() returning as this is bottom Tab user and its language change flow");
            return;
        }
        if (this.isFinalWalkthroughListUpdated) {
            tsmgBj0M("SfTooltipPopupManager", "updateHeaderFooterWalkthrough() returning as final walkthrough list is already updated");
            return;
        }
        this.isFinalWalkthroughListUpdated = true;
        tsmgBj0M("SfTooltipPopupManager", "checkAndShowTooltips() showing tooltip");
        SanitizedResponseModel previousSanitizeModel = this.repository.zPJpxWz().getPreviousSanitizeModel();
        if (previousSanitizeModel != null) {
            vo5p9AUA(previousSanitizeModel);
        }
        List<Item> items = null;
        LinkedHashMap<Integer, IWidgetProvider> sfWidgets = previousSanitizeModel != null ? previousSanitizeModel.getSfWidgets() : null;
        IWidgetProvider iWidgetProvider = sfWidgets != null ? sfWidgets.get(110) : null;
        BaseWidgetProvider baseWidgetProvider = iWidgetProvider instanceof BaseWidgetProvider ? (BaseWidgetProvider) iWidgetProvider : null;
        if (baseWidgetProvider != null && (view = baseWidgetProvider.getView()) != null) {
            items = view.getItems();
        }
        if (jg4Z0Io9.cn2fu()) {
            if (!o8XBpFs(items)) {
                new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.viewmodel.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        SFHomeVM.eGN7m5(this.njNibPNp);
                    }
                }, 0L);
                return;
            } else if (eeGvX4e(items, jg4Z0Io9.ceTXybVl())) {
                new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.viewmodel.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        SFHomeVM.kYt7w(this.njNibPNp);
                    }
                }, 0L);
                return;
            } else {
                tsmgBj0M("SfTooltipPopupManager", "checkAndShowTooltips() not enabling walkthrough,giving homeSettleCallback");
                this.isWalkthroughOverOrAborted.setValue(Boolean.TRUE);
                return;
            }
        }
        List<Item> list = items;
        if (list == null || list.isEmpty() || !o8XBpFs(items)) {
            tsmgBj0M("SfTooltipPopupManager", "checkAndShowTooltips() showing tooltip case 3");
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.homepage.viewmodel.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    SFHomeVM.kwniG(this.njNibPNp);
                }
            }, 0L);
        } else {
            tsmgBj0M("SfTooltipPopupManager", "checkAndShowTooltips() not enabling walkthrough,giving homeSettleCallback");
            this.isWalkthroughOverOrAborted.setValue(Boolean.TRUE);
        }
    }

    public final void gW1Jxr(Context context, int fragmentPos, String[] mBgGradient) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new Lx1jI(mBgGradient, context, this, fragmentPos, null), 3, null);
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final void gmzPK(RequestType requestType) {
        Nd.AAnYcst aAnYcst;
        if (!this.isHomeSettled || (aAnYcst = this.homeStatus) == null) {
            return;
        }
        this.homeHeaderStatusLiveData.setValue(aAnYcst);
        this.homeStatus = null;
    }

    public final void hE6Cgm(long j10) {
        this.pageId = j10;
    }

    /* JADX INFO: renamed from: hLnhOuCL, reason: from getter */
    public final AfGFIA getOnRenderCompleteLiveData() {
        return this.onRenderCompleteLiveData;
    }

    public final void hOufK(List rvWidgets, LinkedHashMap sfWidgets) {
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
    }

    public final void hob1ko(boolean isBottomTabUser, String mode, String url) {
        String str = mode.equals("_dark") ? "key_dark_bottom_tab_user" : "key_light_bottom_tab_user";
        Context context = SFArtifact.getInstance().getContext();
        if (context != null) {
            C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).wtGiK9b("key_bottom_tab_url", url, false);
        }
        Context context2 = SFArtifact.getInstance().getContext();
        if (context2 != null) {
            C6.AAnYcst.aXYSYCVY.dUI84(context2, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).eImdmIyv(str, isBottomTabUser, false);
        }
    }

    public final void hvhb3(String id2) {
        Task.runOnIOThread(new GU39Hcg(id2));
    }

    public void i79wcYC(net.one97.paytm.homepage.repository.LNd998w repository, SFDataObserver sfDataObserver) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(sfDataObserver, "sfDataObserver");
        repository.mTWLV(sfDataObserver);
    }

    public final void iAHTCl(String id2) {
        Task.runOnIOThread(new SFMiYa(id2));
    }

    public final void ioVdxLDA(Od.MY3jR homeActionModel, String eventAction) {
        if (homeActionModel != null && (homeActionModel.eszJ2B0a().get(SFConstants.POPUP_WIDGET) instanceof IWidgetProvider)) {
            Object obj = homeActionModel.eszJ2B0a().get(SFConstants.POPUP_WIDGET);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.storefront.widgets.blueprints.IWidgetProvider");
            IWidgetProvider iWidgetProvider = (IWidgetProvider) obj;
            if (iWidgetProvider instanceof BaseWidgetProvider) {
                List<Item> items = ((BaseWidgetProvider) iWidgetProvider).getView().getItems();
                Item item = items != null ? (Item) CollectionsKt.getOrNull(items, 0) : null;
                j7Fl83(this, eventAction, item != null ? item.getParentType() : null, item != null ? Boolean.valueOf(item.isCacheResponse()) : null, item, null, null, 48, null);
                lOS5q(SFConstants.PDS_CALLBACK_WINNER, item != null ? item.getParentType() : null, item);
            }
        }
    }

    /* JADX INFO: renamed from: iu8f9oI, reason: from getter */
    public final boolean getIsCacheRenderTriggered() {
        return this.isCacheRenderTriggered;
    }

    /* JADX INFO: renamed from: jG8vLKI, reason: from getter */
    public final AfGFIA getCategoryActionLiveData() {
        return this.categoryActionLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List jHZuq(LinkedHashMap sfWidgets, boolean isNetworkResult, boolean isCacheResponse) {
        String str;
        boolean z10;
        BaseWidgetProvider baseWidgetProvider;
        SFHomeVM sFHomeVM;
        HashMap<Object, Object> stateMap;
        String str2;
        ArrayList arrayList = new ArrayList();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean z11 = (isNetworkResult || isCacheResponse) ? false : true;
        Collection<IWidgetProvider> collectionValues = sfWidgets.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (IWidgetProvider iWidgetProvider : collectionValues) {
            BaseWidgetProvider baseWidgetProvider2 = iWidgetProvider instanceof BaseWidgetProvider ? (BaseWidgetProvider) iWidgetProvider : null;
            if (baseWidgetProvider2 != null) {
                String type = baseWidgetProvider2.getView().getType();
                List<Item> items = baseWidgetProvider2.getView().getItems();
                final Item item = items != null ? (Item) CollectionsKt.firstOrNull((List) items) : null;
                SFJsonObject propertiesMap = baseWidgetProvider2.getView().getPropertiesMap();
                boolean z12 = propertiesMap != null ? propertiesMap.getBoolean(SFConstants.OVERRIDE_PDS) : false;
                boolean z13 = !z11 && z12;
                if (z13) {
                    str = type;
                    baseWidgetProvider = baseWidgetProvider2;
                    z10 = z13;
                    SFHomeVM sFHomeVM2 = this;
                    j7Fl83(sFHomeVM2, "pds_popup_with_override_served", item != null ? item.getParentType() : null, item != null ? Boolean.valueOf(item.isCacheResponse()) : null, item, null, SFConstants.PDS_POPUP_OVERRIDE, 16, null);
                    sFHomeVM2.lOS5q("pds_popup_with_override_served", str, item);
                    sFHomeVM = sFHomeVM2;
                } else {
                    str = type;
                    z10 = z13;
                    baseWidgetProvider = baseWidgetProvider2;
                    SFHomeVM sFHomeVM3 = this;
                    if (isNetworkResult) {
                        j7Fl83(sFHomeVM3, "pds_popup_received", item != null ? item.getParentType() : null, item != null ? Boolean.valueOf(item.isCacheResponse()) : null, item, null, null, 48, null);
                        sFHomeVM3.lOS5q(SFConstants.RECEIVED_IN_SF_API, str, item);
                        sFHomeVM = sFHomeVM3;
                    } else if (isCacheResponse) {
                        j7Fl83(sFHomeVM3, "pds_popup_received_relaunch", item != null ? item.getParentType() : null, Boolean.TRUE, item, null, null, 48, null);
                        sFHomeVM3.lOS5q("pds_popup_received_relaunch", str, item);
                        sFHomeVM = sFHomeVM3;
                    } else {
                        j7Fl83(sFHomeVM3, "pds_popup_received_bg_fg", item != null ? item.getParentType() : null, Boolean.FALSE, item, z12 ? "pds_override " : null, null, 32, null);
                        sFHomeVM3.lOS5q("pds_popup_received_bg_fg", str, item);
                        sFHomeVM = sFHomeVM3;
                    }
                }
                boolean zIsApiOnlyWidget = SFWidgetFactory.isApiOnlyWidget(str);
                boolean zIsSFPopupWidget = SFWidgetFactory.isSFPopupWidget(str);
                Intrinsics.checkNotNull(str);
                String strAhGz5t = sFHomeVM.ahGz5t(str, isCacheResponse, zIsApiOnlyWidget);
                boolean zIsOverruleInterstitialWidget = SFWidgetFactory.isOverruleInterstitialWidget(baseWidgetProvider.getView());
                boolean z14 = (zIsOverruleInterstitialWidget || z10) && (Intrinsics.areEqual(strAhGz5t, SFWidgetFactory.TYPE_INTERSTETIAL) || Intrinsics.areEqual(strAhGz5t, "interstitial_cache"));
                boolean z15 = !CollectionsKt.contains(sFHomeVM.pdsViewIdSubmitted, item != null ? item.getmId() : null) && (!sFHomeVM.mapSfPopUP.containsKey(strAhGz5t) || z10);
                if ((isNetworkResult && z15 && zIsApiOnlyWidget) || (z15 && sFHomeVM.rJZoEBN(z14, item))) {
                    boolean zBsO5Vo = p740yc.RFQ3AA8.aXYSYCVY().bsO5Vo();
                    boolean z16 = baseWidgetProvider.getWidgetType() == 109;
                    boolean z17 = baseWidgetProvider.getWidgetType() == 108;
                    Properties properties = baseWidgetProvider.getView().getProperties();
                    boolean z18 = z17;
                    boolean zAreEqual = Intrinsics.areEqual(properties != null ? properties.getPopupType() : null, GAUtil.KEY_GENERIC_BLOCKING);
                    Properties properties2 = baseWidgetProvider.getView().getProperties();
                    boolean zAreEqual2 = Intrinsics.areEqual(properties2 != null ? properties2.getPopupType() : null, "security_shield");
                    boolean z19 = z18 && item != null && sFHomeVM.gSaZIdj(item);
                    if ((z16 && zAreEqual2 && !zBsO5Vo) || ((z16 && zAreEqual) || z19 || (!z16 && !z18))) {
                        final BaseWidgetProvider baseWidgetProvider3 = baseWidgetProvider;
                        final Od.MY3jR mY3jRVvJ24K = sFHomeVM.vvJ24K(baseWidgetProvider3, z10, item);
                        if (z18 && sFHomeVM.customItem != null) {
                            sFHomeVM.actionLiveData.postValue(mY3jRVvJ24K);
                        } else if (z10) {
                            Runnable runnable = new Runnable() { // from class: net.one97.paytm.homepage.viewmodel.XbU7b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    SFHomeVM.aVvcBYIN(booleanRef, mY3jRVvJ24K, baseWidgetProvider3, item, this);
                                }
                            };
                            if (booleanRef.element) {
                                xtQACAHT(SFConstants.INTERSTITIAL_DROPPED, item != null ? item.getParentType() : null, Boolean.FALSE, item, "pds_popup_with_override_dropped", SFConstants.PDS_POPUP_OVERRIDE);
                                lOS5q(SFConstants.INTERSTITIAL_DROPPED, str, item);
                            } else if (this.isHomeSettled) {
                                runnable.run();
                            } else {
                                this.homeSettleRunnableList.add(runnable);
                            }
                        } else {
                            if (item != null && (str2 = item.getmId()) != null) {
                                sFHomeVM.pdsViewIdSubmitted.add(str2);
                            }
                            sFHomeVM.mapSfPopUP.put(strAhGz5t, mY3jRVvJ24K);
                            if (zIsSFPopupWidget) {
                                List<Item> items2 = baseWidgetProvider3.getView().getItems();
                                Item item2 = items2 != null ? (Item) CollectionsKt.firstOrNull((List) items2) : null;
                                String ctCampaignId = item2 != null ? item2.getCtCampaignId() : null;
                                if (ctCampaignId == null || ctCampaignId.length() == 0) {
                                    ctCampaignId = (item2 != null ? item2.getParentId() : null) + "_" + (item2 != null ? item2.getmId() : null);
                                }
                                M7.LNd998w lNd998wKD6QDVn = sFHomeVM.kD6QDVn(str);
                                if (lNd998wKD6QDVn != null) {
                                    List<Item> items3 = baseWidgetProvider3.getView().getItems();
                                    Item item3 = items3 != null ? (Item) CollectionsKt.firstOrNull((List) items3) : null;
                                    if (zIsOverruleInterstitialWidget && item3 != 0 && (stateMap = item3.getStateMap()) != null) {
                                        stateMap.put(SFConstants.SF_WIDGET_OVERRULE, Boolean.TRUE);
                                    }
                                    sFHomeVM.ldrPnFf5(item3, lNd998wKD6QDVn, ctCampaignId, !isCacheResponse ? "pds_popup_submitted" : "pds_popup_relaunch");
                                }
                            } else {
                                sFHomeVM.actionLiveData.postValue(mY3jRVvJ24K);
                            }
                        }
                    }
                } else {
                    BaseWidgetProvider baseWidgetProvider4 = baseWidgetProvider;
                    if (zIsSFPopupWidget && !z15 && !z11) {
                        sFHomeVM.xtQACAHT(SFConstants.INTERSTITIAL_DROPPED, item != null ? item.getParentType() : null, item != null ? Boolean.valueOf(item.isCacheResponse()) : null, item, sFHomeVM.mapSfPopUP.containsKey(strAhGz5t) ? "pds_popup_dropped" : "pds_popup_already_submitted", z12 ? SFConstants.PDS_POPUP_OVERRIDE : zIsOverruleInterstitialWidget ? SFConstants.PDS_POPUP_OVERRULE : SFConstants.PDS_POPUP_NORMAL);
                        if (z12 && isNetworkResult) {
                            if (CollectionsKt.contains(sFHomeVM.pdsViewIdSubmitted, item != null ? item.getmId() : null)) {
                                sFHomeVM.iAHTCl(item != null ? item.getmId() : null);
                            }
                        }
                        sFHomeVM.lOS5q(SFConstants.INTERSTITIAL_DROPPED, str, item);
                    } else if (!zIsApiOnlyWidget) {
                        arrayList.add(baseWidgetProvider4);
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean jU0WYe(View view) {
        return (ViewHolderFactory.TYPE_SCROLL_REMINDER.equals(view.getType()) || ViewHolderFactory.TYPE_CAROUSEL_TICKER.equals(view.getType())) && SFUtils.isReminderAnimationAllowed(view);
    }

    public final void jZtQfzH(HomeResponse data) {
        String experimentId;
        UserContext context;
        User user;
        if (data == null || (context = data.getContext()) == null || (user = context.getUser()) == null || (experimentId = user.getExperimentId()) == null) {
            experimentId = p497q7.SFMiYa.EXPERIMENT_ID;
        }
        p497q7.SFMiYa.setExperimentId(experimentId);
    }

    public final void jbLylZb7(ListIterator iterator) {
        boolean z10 = false;
        int i10 = 0;
        while (iterator.hasNext()) {
            try {
                Object next = iterator.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                View view = (View) next;
                if (StringsKt.equals(ViewHolderFactory.TYPE_CAROUSEL_ICON_4X, view.getType(), false)) {
                    this.reminderItemsLiveData.postValue(view.getItems());
                    iterator.remove();
                    this.repository.zPJpxWz().getTooltipManager().updateTooltipOnUpdate(i10);
                    z10 = true;
                }
                i10++;
            } catch (Exception e10) {
                e10.getMessage();
                return;
            }
        }
        if (z10) {
            return;
        }
        this.reminderItemsLiveData.postValue(new ArrayList());
    }

    public final void jcL6PiUV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY().plus(new RFQ3AA8(QChIE25g.mK94T)), null, new LNd998w(context, null), 2, null);
    }

    public final boolean jeZdGEk() {
        int i10 = this.fragmentPosition;
        return (i10 == 0 || i10 == -1) ? false : true;
    }

    public final M7.LNd998w kD6QDVn(String popupType) {
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        if (SFWidgetFactory.TYPE_BLOCKING_INTERSTITIAL.equals(popupType)) {
            return M7.LNd998w.MANDATORY_SECURITY_SHIELD;
        }
        if (SFWidgetFactory.TYPE_CUSTOM_POPUP.equals(popupType)) {
            return M7.LNd998w.SMS_CONSENT_NUDGE;
        }
        if (SFWidgetFactory.TYPE_INTERSTETIAL.equals(popupType)) {
            return M7.LNd998w.SF_POWERED_INTERSTITIAL_WIDGET;
        }
        if (SFWidgetFactory.TYPE_INTERSTITIAL_V2.equals(popupType)) {
            return M7.LNd998w.SF_POWERED_INTERSTITIAL_WIDGET;
        }
        if (SFWidgetFactory.TYPE_INTERSTITIAL_FLOATING.equals(popupType)) {
            return M7.LNd998w.SF_POWERED_INTERSTITIAL_WIDGET;
        }
        return null;
    }

    public final void kbvYIwF(boolean z10) {
        this.isSFCacheResponse = z10;
    }

    /* JADX INFO: renamed from: l7N8t, reason: from getter */
    public final AfGFIA getSearchPlaceHolderLiveData() {
        return this.searchPlaceHolderLiveData;
    }

    public final boolean lJEvO(RequestType requestType, Throwable error, Context application) {
        NetworkCustomError networkCustomError = error instanceof NetworkCustomError ? (NetworkCustomError) error : null;
        return RequestType.REFRESH == requestType && this.fragmentPosition == 0 && p497q7.LNd998w.iQPti(application) && dPwO8aR(networkCustomError != null ? Integer.valueOf(networkCustomError.getStatusCode()) : null, application);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void lOS5q(String customMessage, String widgetType, Item item) {
        String adRequestId;
        String str;
        SFUtils sFUtils = SFUtils.INSTANCE;
        if (!sFUtils.logHomeHawkeyeLogging() || widgetType == null) {
            return;
        }
        switch (widgetType.hashCode()) {
            case -2054529596:
                if (!widgetType.equals(SFWidgetFactory.TYPE_BLOCKING_INTERSTITIAL)) {
                    return;
                }
                break;
            case -1963200323:
                if (!widgetType.equals(SFWidgetFactory.TYPE_INTERSTITIAL_V2)) {
                    return;
                }
                break;
            case 604727084:
                if (!widgetType.equals(SFWidgetFactory.TYPE_INTERSTETIAL)) {
                    return;
                }
                break;
            case 1229944199:
                if (!widgetType.equals(SFWidgetFactory.TYPE_INTERSTITIAL_FLOATING)) {
                    return;
                }
                break;
            default:
                return;
        }
        if (item == null || (adRequestId = item.getAdRequestId()) == null) {
            adRequestId = "";
        }
        SFUtils.logInterstitialStateOnHawkeye$default(sFUtils, customMessage, widgetType, SFUtils.getDetails$default(sFUtils, null, adRequestId, (item == null || (str = item.getmId()) == null) ? "" : str, 1, null), null, 8, null);
    }

    public final void ldrPnFf5(Item item, M7.LNd998w pdsPopId, String campaignId, String eventAction) {
        O5Z56VT6 o5z56vt6EszJ2B0a;
        RkdvoZ rkdvoZ = this.lifecycle;
        if (rkdvoZ == null || (o5z56vt6EszJ2B0a = IMpOqqn.eszJ2B0a(rkdvoZ)) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, new VI3TfJlk(eventAction, item, pdsPopId, campaignId, null), 3, null);
    }

    /* JADX INFO: renamed from: lfkSI, reason: from getter */
    public final AfGFIA getActionLiveData() {
        return this.actionLiveData;
    }

    public final void lyNDS() {
        net.one97.paytm.homepage.utils.GU39Hcg.aXYSYCVY(new HicDZW(), true);
    }

    public final void m8rcW6(View view) {
        Map map;
        List<Item> items;
        if (view.getExternalConfig() instanceof Map) {
            Object externalConfig = view.getExternalConfig();
            Intrinsics.checkNotNull(externalConfig, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
            map = (Map) externalConfig;
        } else {
            map = new HashMap();
        }
        new Pair(new ArrayList(), Boolean.FALSE);
        if (view.isRequireExternalItems() && StringsKt.equals(SFAsyncDataSourceManager.SF_CACHE_MANAGER, (String) map.get(SFConstants.EXTERNAL_DATA_SOURCE_TYPE), true) && StringsKt.equals("items", (String) map.get(SFConstants.DESTINATION_FIELD), true)) {
            SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
            Pair<ArrayList<Item>, Boolean> pairFetchItemSync = companion.fetchItemSync(view.getStorefrontId());
            if (pairFetchItemSync.getSecond().booleanValue()) {
                view.setRequireExternalItems(false);
                List<Item> items2 = view.getItems();
                Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
                items = companion.mergeCtAndCacheList(items2, pairFetchItemSync.getFirst());
            } else {
                items = view.getItems();
            }
        } else {
            items = view.getItems();
        }
        view.setItems(items);
    }

    /* JADX INFO: renamed from: m9CVKvQy, reason: from getter */
    public final long getPageId() {
        return this.pageId;
    }

    public final boolean mHsPVeZ1(List items, String theme) {
        int i10 = 0;
        byte b10 = 0;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Item item = items != null ? (Item) CollectionsKt.getOrNull(items, 0) : null;
        if (!aOrlEQzSQza.DPXaDNC.equals(item != null ? item.getUrlType() : null)) {
            if (!"homepage_dark".equals(item != null ? item.getUrlType() : null)) {
                if (!"method".equals(item != null ? item.getUrlType() : null)) {
                    return true;
                }
            }
        }
        if (items != null) {
            Iterator it2 = items.iterator();
            int i11 = 0;
            while (it2.hasNext()) {
                Item item2 = (Item) it2.next();
                if ("_light".equals(theme)) {
                    if ("homepage_dark".equals(item2 != null ? item2.getUrlType() : null)) {
                        return true;
                    }
                }
                if ("_dark".equals(theme)) {
                    if ("homepage_dark".equals(item2 != null ? item2.getUrlType() : null) && (i11 = i11 + 1) > 1) {
                        return true;
                    }
                }
                Nd.N1vNRFSd n1vNRFSd = new Nd.N1vNRFSd(i10, b10 == true ? 1 : 0, 2, defaultConstructorMarker);
                n1vNRFSd.setUrlType(item2.getUrlType());
                n1vNRFSd.setShowBottomNav(item2.getShowBottomNav());
                if (Jg4Z0Io9.eszJ2B0a.sMxPLer(n1vNRFSd, null, 0) == null) {
                    ITabFragment iTabFragmentC1pvtY = p740yc.RFQ3AA8.aXYSYCVY().c1pvtY(n1vNRFSd, 0);
                    Intrinsics.checkNotNullExpressionValue(iTabFragmentC1pvtY, "getTabFragment(...)");
                    if (iTabFragmentC1pvtY instanceof Jg4Z0Io9.MY3jR) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void mK94T(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenName = str;
    }

    /* JADX INFO: renamed from: mVdmkF, reason: from getter */
    public final AfGFIA getSanitizeModelLiveData() {
        return this.sanitizeModelLiveData;
    }

    /* JADX INFO: renamed from: mVyDwN, reason: from getter */
    public final String getSfUiType() {
        return this.sfUiType;
    }

    /* JADX INFO: renamed from: mam7B, reason: from getter */
    public final SingleEventLiveData getReminderItemsLiveData() {
        return this.reminderItemsLiveData;
    }

    public final void mbqfW(AfGFIA liveData, RequestType requestType, Throwable error) {
        liveData.setValue(new Resource.Builder().status(Status.FAIL).requestType(requestType).error(error).build());
    }

    public final void mnnFu(com.paytm.utility.pds.eventflux.HicDZW resultSuccess, Item item) {
        HashMap<Object, Object> stateMap;
        Intrinsics.checkNotNullParameter(resultSuccess, "resultSuccess");
        if (AAnYcst.eszJ2B0a[resultSuccess.eLbhX59K().ordinal()] == 1) {
            String strSjlceay = sjlceay(resultSuccess.ivfTYNl(), item);
            if (SFWidgetFactory.TYPE_CUSTOM_POPUP.equals(strSjlceay) && p740yc.RFQ3AA8.aXYSYCVY().eLbhX59K(getApplication()).booleanValue()) {
                M7.U080F.eszJ2B0a.n84TFkA9();
                return;
            }
            Od.MY3jR mY3jR = (Od.MY3jR) this.mapSfPopUP.get(strSjlceay);
            if (mY3jR != null) {
                if (resultSuccess.aXYSYCVY() == 0) {
                    ioVdxLDA(mY3jR, "pds_popup_approved");
                } else {
                    ioVdxLDA(mY3jR, "pds_popup_approved_over_time");
                }
                this.actionLiveData.postValue(mY3jR);
                Object obj = (item == null || (stateMap = item.getStateMap()) == null) ? null : stateMap.get(SFConstants.SF_WIDGET_OVERRULE);
                if (Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
                    hvhb3(item.getmId());
                    HashMap<Object, Object> stateMap2 = item.getStateMap();
                    if (stateMap2 != null) {
                        stateMap2.put(SFConstants.SF_WIDGET_OVERRULE, Boolean.FALSE);
                    }
                    HashMap<Object, Object> stateMap3 = item.getStateMap();
                    if (stateMap3 != null) {
                        stateMap3.put("resubmitted_popup", Boolean.FALSE);
                    }
                }
            }
        }
    }

    public final void mpAwBV(String imageUrl) {
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(getApplication()), imageUrl, null, 2, null).gbFHS2(null, new N1vNRFSd());
    }

    public final void mtvoSHYx(Item item) {
        j7Fl83(this, "pds_popup_with_override_deeplink_not_fired", item != null ? item.getParentType() : null, item != null ? Boolean.valueOf(item.isCacheResponse()) : null, item, null, SFConstants.PDS_POPUP_OVERRIDE, 16, null);
        lOS5q("pds_popup_with_override_deeplink_not_fired", item != null ? item.getParentType() : null, item);
    }

    public final void nDrscDv(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new Bv3FS(key, value, null), 3, null);
    }

    /* JADX INFO: renamed from: nMgzJAb, reason: from getter */
    public final AfGFIA getForceCloseLiveData() {
        return this.forceCloseLiveData;
    }

    /* JADX WARN: Code duplicated, block: B:181:0x0334  */
    /* JADX WARN: Code duplicated, block: B:268:0x04b7  */
    public final Nd.AAnYcst nTsRtF9(SanitizedResponseModel sanitizedResponseModel, boolean isCacheble, HomeResponse lastSFResponse) {
        List<Item> items;
        View view;
        SFJsonObject propertiesMap;
        boolean z10;
        ArrayList arrayList;
        String itemType;
        boolean zEquals;
        ArrayList<View> subViews;
        View view2;
        BaseWidgetProvider baseWidgetProvider;
        View view3;
        List<Item> items2;
        char c10;
        char c11;
        String tag;
        String[] strArr;
        String[] mBgGradient;
        String[] mBgGradient2;
        String[] mBgGradient3;
        boolean z11 = true;
        String str = this.sfUiType;
        if (str == null || str.length() == 0 || dalcauvV()) {
            String strUTIfLNK0 = this.fragmentPosition == -1 ? net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.uTIfLNK0(getApplication()) : ((Nd.N1vNRFSd) Jg4Z0Io9.eszJ2B0a.ceTXybVl().get(this.fragmentPosition)).getUrl();
            net.one97.paytm.homepage.utils.Lx1jI.MY3jR mY3jR = net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl;
            String strOyaOvpOs = net.one97.paytm.homepage.utils.Lx1jI.MY3jR.oyaOvpOs(mY3jR, getApplication(), mY3jR.jAM6dcNA(strUTIfLNK0, this.fragmentPosition), null, 4, null);
            if (strOyaOvpOs == null) {
                strOyaOvpOs = "v1";
            }
            this.sfUiType = strOyaOvpOs;
        }
        xAtQNfA(sanitizedResponseModel.getStorefrontUiType());
        List<View> rvWidgets = sanitizedResponseModel.getRvWidgets();
        sanitizedResponseModel.getGaListener();
        LinkedHashMap<Integer, IWidgetProvider> sfWidgets = sanitizedResponseModel.getSfWidgets();
        Nd.AAnYcst aAnYcst = new Nd.AAnYcst();
        Intrinsics.checkNotNull(rvWidgets, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.View>");
        ListIterator listIterator = ((ArrayList) rvWidgets).listIterator();
        Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
        aAnYcst.n84TFkA9(isCacheble);
        String pageBgColor = sanitizedResponseModel.getPageBgColor();
        aAnYcst.eTQUrp((pageBgColor == null || pageBgColor.length() == 0) ? "#FFFFFF" : sanitizedResponseModel.getPageBgColor());
        aAnYcst.gA0EO(bx8pGa(rvWidgets));
        boolean z12 = false;
        if (sfWidgets.containsKey(107)) {
            IWidgetProvider iWidgetProvider = sfWidgets.get(107);
            if (iWidgetProvider instanceof BaseWidgetProvider) {
                BaseWidgetProvider baseWidgetProvider2 = (BaseWidgetProvider) iWidgetProvider;
                List<Item> items3 = baseWidgetProvider2.getView().getItems();
                Intrinsics.checkNotNullExpressionValue(items3, "getItems(...)");
                if (!items3.isEmpty()) {
                    View view4 = baseWidgetProvider2.getView();
                    MetaLayout metaLayout = view4.getmMetaLayout();
                    Integer numValueOf = (metaLayout == null || (mBgGradient3 = metaLayout.getMBgGradient()) == null) ? null : Integer.valueOf(mBgGradient3.length);
                    if (numValueOf != null && numValueOf.intValue() > 0 && numValueOf.intValue() < 3) {
                        MetaLayout metaLayout2 = view4.getmMetaLayout();
                        List mutableList = (metaLayout2 == null || (mBgGradient2 = metaLayout2.getMBgGradient()) == null) ? null : ArraysKt.toMutableList(mBgGradient2);
                        MetaLayout metaLayout3 = view4.getmMetaLayout();
                        String str2 = (metaLayout3 == null || (mBgGradient = metaLayout3.getMBgGradient()) == null) ? null : (String) ArraysKt.last(mBgGradient);
                        if (numValueOf.intValue() == 1) {
                            if (mutableList != null) {
                                mutableList.add(str2);
                            }
                            if (mutableList != null) {
                                mutableList.add(str2);
                            }
                        } else if (numValueOf.intValue() == 2 && mutableList != null) {
                            mutableList.add(str2);
                        }
                        MetaLayout metaLayout4 = view4.getmMetaLayout();
                        if (metaLayout4 != null) {
                            metaLayout4.setmBgGradient(mutableList != null ? (String[]) mutableList.toArray(new String[0]) : null);
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                    aAnYcst.sgXstV(view4.getSeourl());
                    aAnYcst.ydGaB1bU(view4.getId());
                    SFJsonObject propertiesMap2 = view4.getPropertiesMap();
                    aAnYcst.fk0tr(Long.valueOf(propertiesMap2 != null ? propertiesMap2.getInt("reminderDismissTime") : -1L));
                    SFJsonObject propertiesMap3 = view4.getPropertiesMap();
                    Object obj = propertiesMap3 != null ? propertiesMap3.get((Object) "show_reminder") : null;
                    String str3 = obj instanceof String ? (String) obj : null;
                    aAnYcst.sMxPLer(str3 != null && Boolean.parseBoolean(str3));
                    SFUtils sFUtils = SFUtils.INSTANCE;
                    SFJsonObject propertiesMap4 = view4.getPropertiesMap();
                    this.shouldShowPaymentPopup = sFUtils.parseObject(propertiesMap4 != null ? propertiesMap4.get((Object) "show_payment_popup") : null);
                    aAnYcst.aNB31q(view4);
                    SFJsonObject propertiesMap5 = view4.getPropertiesMap();
                    Object obj2 = propertiesMap5 != null ? propertiesMap5.get((Object) "theme") : null;
                    String str4 = obj2 instanceof String ? (String) obj2 : null;
                    if (str4 == null) {
                        str4 = SFConstants.UI_TYPE_DARK;
                    }
                    aAnYcst.c1pvtY(str4);
                    List<Item> items4 = view4.getItems();
                    if (items4 != null) {
                        int i10 = 0;
                        boolean z13 = false;
                        boolean z14 = false;
                        for (Object obj3 : items4) {
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Item item = (Item) obj3;
                            if (StringsKt.equals(ViewHolderFactory.TYPE_SEARCH_WIDGET, item != null ? item.getTag() : null, true)) {
                                aAnYcst.d3penA(item);
                                aAnYcst.ceTXybVl(i10);
                            } else if (ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON.equals(item != null ? item.getItemType() : null)) {
                                aAnYcst.wtGiK9b(item);
                                aAnYcst.jdF33N(i10);
                            } else if (!StringsKt.equals(SFConstants.TYPE_T1, item != null ? item.getItemType() : null, true)) {
                                if (StringsKt.equals(SFConstants.TYPE_T2, item != null ? item.getItemType() : null, true)) {
                                    aAnYcst.f4bPf(item);
                                } else if (StringsKt.equals("t3", item != null ? item.getItemType() : null, true)) {
                                    aAnYcst.eImdmIyv(item);
                                    aAnYcst.mK94T(i10);
                                }
                            } else if (StringsKt.equals(item.getTag(), "PAYTM_GOLD_COINS", true)) {
                                if (!z13) {
                                    this.shouldShowMessageCount = false;
                                    if (SFConstants.SF_CACHE_VIEW_TAG.equals(item.getViewTag())) {
                                        SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
                                        String tag2 = item.getTag();
                                        Intrinsics.checkNotNullExpressionValue(tag2, "getTag(...)");
                                        Object verticalData = companion.getVerticalData(tag2);
                                        if (verticalData instanceof String) {
                                            HashMap<Object, Object> stateMap = item.getStateMap();
                                            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                                            stateMap.put(item.getTag(), verticalData);
                                        }
                                    }
                                    aAnYcst.bsO5Vo(item);
                                    aAnYcst.oyaOvpOs(null);
                                    z13 = true;
                                }
                            } else if (StringsKt.equals(item.getTag(), "notification", true) && !z13) {
                                this.shouldShowMessageCount = true;
                                aAnYcst.oyaOvpOs(item);
                                aAnYcst.bsO5Vo(null);
                            } else if (!z13) {
                                this.shouldShowMessageCount = false;
                                aAnYcst.oyaOvpOs(item);
                                aAnYcst.bsO5Vo(null);
                            }
                            if (z14 || item == null || (tag = item.getTag()) == null || !StringsKt.equals(tag, "page-gradient", true)) {
                                c10 = 2;
                                c11 = 3;
                            } else {
                                Item.LayoutData layout = item.getLayout();
                                String[] mBgGradient4 = layout != null ? layout.getMBgGradient() : null;
                                if (mBgGradient4 == null) {
                                    c10 = 2;
                                    c11 = 3;
                                } else if (mBgGradient4.length == 0) {
                                    c10 = 2;
                                    c11 = 3;
                                } else {
                                    int length = mBgGradient4.length;
                                    if (length != 1) {
                                        c10 = 2;
                                        if (length != 2) {
                                            c11 = 3;
                                        } else {
                                            c11 = 3;
                                            strArr = new String[]{mBgGradient4[0], mBgGradient4[1], (String) ArraysKt.last(mBgGradient4)};
                                        }
                                        aAnYcst.nyeBEo(mBgGradient4);
                                    } else {
                                        c10 = 2;
                                        c11 = 3;
                                        String str5 = (String) ArraysKt.last(mBgGradient4);
                                        strArr = new String[]{mBgGradient4[0], str5, str5};
                                    }
                                    mBgGradient4 = strArr;
                                    aAnYcst.nyeBEo(mBgGradient4);
                                }
                                z14 = true;
                            }
                            i10 = i11;
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                    if (!isCacheble) {
                        String[] strArrDUI84 = aAnYcst.dUI84();
                        if (strArrDUI84 == null) {
                            MetaLayout metaLayout5 = view4.getmMetaLayout();
                            strArrDUI84 = metaLayout5 != null ? metaLayout5.getMBgGradient() : null;
                        }
                        Context context = SFArtifact.getInstance().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        gW1Jxr(context, this.fragmentPosition, strArrDUI84);
                    }
                    this.searchPlaceHolderLiveData.postValue(view4);
                    net.one97.paytm.searchv2.utils.Bv3FS.eszJ2B0a.yxejkub(sanitizedResponseModel, view4, this.voiceSearchLiveData);
                    if (aAnYcst.eszJ2B0a() == null) {
                        this.shouldShowMessageCount = true;
                    }
                }
            }
        }
        if (sfWidgets.containsKey(117)) {
            IWidgetProvider iWidgetProvider2 = sfWidgets.get(117);
            if ((iWidgetProvider2 instanceof BaseWidgetProvider) && (view3 = (baseWidgetProvider = (BaseWidgetProvider) iWidgetProvider2).getView()) != null && (items2 = view3.getItems()) != null && (!items2.isEmpty())) {
                aAnYcst.z3luKc(baseWidgetProvider.getView());
            }
        }
        if (this.fragmentPosition == -1) {
            net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.uTIfLNK0(getApplication());
        } else {
            ((Nd.N1vNRFSd) Jg4Z0Io9.eszJ2B0a.ceTXybVl().get(this.fragmentPosition)).getUrl();
        }
        while (listIterator.hasNext()) {
            try {
                Object next = listIterator.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                View view5 = (View) next;
                if (StringsKt.equals(ViewHolderFactory.TYPE_CAROUSEL_ICON_4X, view5.getType(), false)) {
                    if (aAnYcst.rtsRj()) {
                        aAnYcst.egsKh(view5);
                        aAnYcst.gA0EO(false);
                        m8rcW6(view5);
                    }
                } else if (aAnYcst.rtsRj() && (f65E22u(view5) || jU0WYe(view5))) {
                    ArrayList<View> arrayList2 = new ArrayList();
                    if (jU0WYe(view5)) {
                        arrayList2.add(view5);
                    }
                    if (f65E22u(view5) && (subViews = view5.getSubViews()) != null && (view2 = (View) CollectionsKt.getOrNull(subViews, 0)) != null) {
                        arrayList2.add(view2);
                    }
                    for (View view6 : arrayList2) {
                        List<Item> items5 = view6.getItems();
                        if (items5 != null) {
                            arrayList = new ArrayList();
                            for (Object obj4 : items5) {
                                Item item2 = (Item) obj4;
                                if (item2 != null) {
                                    try {
                                        itemType = item2.getItemType();
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    itemType = null;
                                }
                                if (itemType == null || itemType.length() == 0) {
                                    zEquals = false;
                                } else if (StringsKt.equals(item2 != null ? item2.getItemType() : null, SFConstants.RECCO_TYPE, true)) {
                                    SFJsonObject customProperties = item2 != null ? item2.getCustomProperties() : null;
                                    if (customProperties == null || customProperties.isEmpty()) {
                                        zEquals = false;
                                    } else {
                                        zEquals = StringsKt.equals(new JSONObject(customProperties).optString("show_popup", SDKConstants.FALSE), "true", true);
                                    }
                                } else {
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    arrayList.add(obj4);
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        if (!(arrayList == null || arrayList.isEmpty())) {
                            View view7 = new View();
                            view7.setId(view6.getId());
                            view7.setParentId(view6.getParentId());
                            view7.setType(view6.getType());
                            view7.setItems(arrayList);
                            aAnYcst.egsKh(view7);
                        }
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        List<View> list = rvWidgets;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                if (StringsKt.equals(((View) it2.next()).getType(), ViewHolderFactory.TYPE_ITEM_TABBED, true)) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        this.tabbed1Present = z10;
        Unit unit3 = Unit.INSTANCE;
        if (aAnYcst.q1ORKN() == null && lastSFResponse != null) {
            List<Page> page = lastSFResponse.getPage();
            if (page != null) {
                Iterator<T> it3 = page.iterator();
                while (it3.hasNext()) {
                    List<View> views = ((Page) it3.next()).getViews();
                    if (views != null) {
                        for (View view8 : views) {
                            if (ViewHolderFactory.TYPE_CAROUSEL_ICON_4X.equals(view8.getType())) {
                                aAnYcst.egsKh(view8);
                                aAnYcst.gA0EO(false);
                            }
                        }
                        Unit unit4 = Unit.INSTANCE;
                    }
                }
                Unit unit5 = Unit.INSTANCE;
            }
            aAnYcst.q1ORKN();
        }
        if (this.cacheHeaderView == null) {
            this.cacheHeaderView = aAnYcst.rJCQt16();
        }
        if (sfWidgets.containsKey(104)) {
            IWidgetProvider iWidgetProvider3 = sfWidgets.get(104);
            boolean z15 = iWidgetProvider3 instanceof BaseWidgetProvider;
            BaseWidgetProvider baseWidgetProvider3 = z15 ? (BaseWidgetProvider) iWidgetProvider3 : null;
            View view9 = baseWidgetProvider3 != null ? baseWidgetProvider3.getView() : null;
            BaseWidgetProvider baseWidgetProvider4 = z15 ? (BaseWidgetProvider) iWidgetProvider3 : null;
            Object obj5 = (baseWidgetProvider4 == null || (view = baseWidgetProvider4.getView()) == null || (propertiesMap = view.getPropertiesMap()) == null) ? null : propertiesMap.get((Object) SFConstants.NAV_BAR_TYPE);
            if (Intrinsics.areEqual(obj5 instanceof String ? (String) obj5 : null, "v4") && view9 != null && (items = view9.getItems()) != null) {
                List<Item> list2 = items;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it4 = list2.iterator();
                    do {
                        if (!it4.hasNext()) {
                            z11 = false;
                            break;
                        }
                    } while (!StringsKt.equals("search", ((Item) it4.next()).getTag(), true));
                } else {
                    z11 = false;
                    break;
                }
                Unit unit6 = Unit.INSTANCE;
                z12 = z11;
            }
            if (z12) {
                aAnYcst.myMyVU(Boolean.TRUE);
                LogUtils.e("Mandloi", "marking from  searchTabIsPresent to true");
            } else {
                LogUtils.e("Mandloi", "Marking searchTabIsPresent value to false");
            }
        }
        return aAnYcst;
    }

    public final void nimiGA(String str) {
        this.sfUiType = str;
    }

    public final void njNibPNp(RequestType requestType, boolean isSanitizationSuccess) {
        Context context = SFArtifact.getInstance().getContext();
        if (context != null && p740yc.RFQ3AA8.aXYSYCVY().sMxPLer(context, "should_log_home_meta", true) && CollectionsKt.arrayListOf(RequestType.REFRESH, RequestType.FRESH).contains(requestType)) {
            if (this.homeFirstRenderingTs == 0) {
                this.homeFirstRenderingTs = System.currentTimeMillis();
            }
            if (isSanitizationSuccess) {
                Nd.RFQ3AA8 rfq3aa8 = this.homeRenderingMetaModel;
                rfq3aa8.osx7Pl0E(rfq3aa8.aXYSYCVY() + 1);
            } else {
                Nd.RFQ3AA8 rfq3aa9 = this.homeRenderingMetaModel;
                rfq3aa9.ivfTYNl(rfq3aa9.eszJ2B0a() + 1);
            }
            if (this.homeRenderingMetaModel.aXYSYCVY() + this.homeRenderingMetaModel.eszJ2B0a() == 1) {
                this.homeRenderingMetaModel.zDWsfFRp(requestType.name());
                this.homeRenderingMetaModel.eLbhX59K(String.valueOf(this.homeFirstRenderingTs - this.homeVMInitTs));
            } else if (this.homeRenderingMetaModel.aXYSYCVY() + this.homeRenderingMetaModel.eszJ2B0a() == 2) {
                this.homeRenderingMetaModel.oZ7qYn(requestType.name());
                this.homeRenderingMetaModel.dUI84(String.valueOf(System.currentTimeMillis() - this.homeFirstRenderingTs));
            }
        }
    }

    public Function1 nuVNgEgU(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return new Function1() { // from class: net.one97.paytm.homepage.viewmodel.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFHomeVM.xh7Miikf(this.njNibPNp, (HomeResponse) obj);
            }
        };
    }

    public final boolean o8XBpFs(List items) {
        if (items == null) {
            return false;
        }
        Iterator it2 = items.iterator();
        while (it2.hasNext()) {
            HashMap<String, ArrayList<Item>> tooltipMap = ((Item) it2.next()).getTooltipMap();
            if (tooltipMap != null && !tooltipMap.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        this.repository.ivfTYNl(this.sfDataObserver, true);
    }

    /* JADX INFO: renamed from: ovlLw, reason: from getter */
    public final SingleEventLiveData getIsWalkthroughOverOrAborted() {
        return this.isWalkthroughOverOrAborted;
    }

    public final void p7HVIC(String id2) {
        C6.AAnYcst aAnYcstDUI84 = p740yc.RFQ3AA8.aXYSYCVY().dUI84(getApplication());
        if (Intrinsics.areEqual(aAnYcstDUI84.bsO5Vo("sf_rejected_popup_id", null, true), id2)) {
            aAnYcstDUI84.wtGiK9b("sf_rejected_popup_id", null, true);
        }
    }

    /* JADX INFO: renamed from: p9kPGd, reason: from getter */
    public final SingleEventLiveData getSfInvisibleWidgetViewLiveData() {
        return this.sfInvisibleWidgetViewLiveData;
    }

    /* JADX INFO: renamed from: pOWyalWZ, reason: from getter */
    public final RkdvoZ getLifecycle() {
        return this.lifecycle;
    }

    public final void pVONR3() {
        List resubmitPopUpList = this.resubmitPopUpList;
        Intrinsics.checkNotNullExpressionValue(resubmitPopUpList, "resubmitPopUpList");
        if (resubmitPopUpList.isEmpty()) {
            return;
        }
        List resubmitPopUpList2 = this.resubmitPopUpList;
        Intrinsics.checkNotNullExpressionValue(resubmitPopUpList2, "resubmitPopUpList");
        synchronized (resubmitPopUpList2) {
            try {
                this.isResubmissionPDS = true;
                ArrayList<Pair> arrayList = new ArrayList();
                arrayList.addAll(this.resubmitPopUpList);
                this.resubmitPopUpList.clear();
                for (Pair pair : arrayList) {
                    M7.LNd998w lNd998wZDWsfFRp = ((com.paytm.utility.pds.eventflux.HicDZW) pair.getSecond()).zDWsfFRp();
                    String ctCampaignId = ((Item) pair.getFirst()).getCtCampaignId();
                    if (lNd998wZDWsfFRp != null) {
                        Item item = (Item) pair.getFirst();
                        Intrinsics.checkNotNull(ctCampaignId);
                        ldrPnFf5(item, lNd998wZDWsfFRp, ctCampaignId, "pds_popup_resubmitted");
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void pdXyh7Bq(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.verticalName = str;
    }

    public final void puVo4fuE() {
        this.deeplink = "";
        this.customProperties = "";
        this.urlType = "";
    }

    public final Object pz7TsV(Context context, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new Gyx10a(context, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: qIyFhFZs, reason: from getter */
    public final boolean getShouldShowMessageCount() {
        return this.shouldShowMessageCount;
    }

    public final void quq9gmL(Context context) {
        String str = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, SFConstants.KEY_NEW_HOME_URL) + p497q7.Bv3FS.eLbhX59K(context, false) + "&device=android&resolution=" + p497q7.LNd998w.zDWsfFRp(context);
        RkdvoZ rkdvoZ = this.lifecycle;
        if (rkdvoZ != null) {
            SFContainer lifecycleComponents = SFManager.INSTANCE.getInstance(new XR9Xco(), new SFContainerModel(str, "Home", CJRCommonNetworkCall.VerticalId.HOME, (SFUtils.BannerOrientation) null, 1001, 8, (DefaultConstructorMarker) null)).setLifecycleComponents(new SFLifeCycleDataModel(rkdvoZ, new RecyclerView(context), null, null, null, null, null, 44, null));
            SFContainer.DefaultImpls.attachObserver$default(lifecycleComponents, new JQAVH(lifecycleComponents), false, 2, null);
            SFContainer.DefaultImpls.getStoreFrontReponse$default(lifecycleComponents, null, null, 3, null);
        }
    }

    public final boolean rJZoEBN(boolean isOverruleInterstitialWidget, Item item) {
        if (!isOverruleInterstitialWidget) {
            return false;
        }
        try {
            String strVZVj6pRS = vZVj6pRS();
            if (strVZVj6pRS != null && strVZVj6pRS.length() != 0) {
                if (Intrinsics.areEqual(strVZVj6pRS, item != null ? item.getmId() : null)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    /* JADX INFO: renamed from: rJf1uA1G, reason: from getter */
    public final net.one97.paytm.homepage.repository.LNd998w getRepository() {
        return this.repository;
    }

    /* JADX INFO: renamed from: rjEcYLh, reason: from getter */
    public final AfGFIA getHomeHeaderStatusLiveData() {
        return this.homeHeaderStatusLiveData;
    }

    public final Od.AAnYcst roOlr(HomeResponse data) {
        List<Page> page;
        Long id2;
        List<View> views;
        List<Item> items;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (!an89d.W7Cnq5.eszJ2B0a(data.getPage()) && (page = data.getPage()) != null) {
            for (Page page2 : page) {
                if (page2 != null && (id2 = page2.getId()) != null && id2.longValue() == 9367 && (views = page2.getViews()) != null) {
                    for (View view : views) {
                        if (view != null && (items = view.getItems()) != null) {
                            for (Item item : items) {
                                String strYFlnvGrD = yFlnvGrD(item.getUrl());
                                if (!TextUtils.isEmpty(strYFlnvGrD)) {
                                    map.put(strYFlnvGrD, item.getUrl());
                                    map2.put(strYFlnvGrD, item.getUrlType());
                                }
                            }
                        }
                    }
                }
            }
        }
        net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.ivfTYNl("CategoryExtraction done on Thread", true);
        int i10 = SharedHomeVM.c7YX1WU9;
        HashMap map3 = new HashMap();
        map3.put(SFConstants.CATEGORY_URL_MAP, map);
        map3.put(SFConstants.CATEGORY_URLTYPE_MAP, map2);
        Unit unit = Unit.INSTANCE;
        return new Od.AAnYcst(i10, map3);
    }

    public final void rq4qoQ(Od.AAnYcst actionModel) {
        net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.ivfTYNl("Updating livedata for action ", true);
        this.categoryActionLiveData.postValue(actionModel);
    }

    public final void sTQ00MK(RkdvoZ rkdvoZ) {
        this.lifecycle = rkdvoZ;
    }

    /* JADX INFO: renamed from: sgsBv, reason: from getter */
    public final AfGFIA getScrollIndicatorLiveData() {
        return this.scrollIndicatorLiveData;
    }

    public final void sisiEl(HomeResponse response, SanitizedResponseModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new XbU7b(response, data, null), 3, null);
    }

    public final AfGFIA smw6jwGK() {
        return (AfGFIA) this.responseLiveData.getValue();
    }

    public final boolean uGNMI(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.urlType = item.getUrlType();
        this.deeplink = item.getUrl();
        String string = item.getCustomProperties() != null ? item.getCustomProperties().toString() : "";
        this.customProperties = string;
        if (ygu2r(string)) {
            return true;
        }
        puVo4fuE();
        return false;
    }

    public final void uahdTd(List pullWidgets, boolean isApiHitResult) {
        if (pullWidgets.size() > 0) {
            int size = pullWidgets.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((IWidgetProvider) pullWidgets.get(i10)).getWidgetType() == 104 && !Jg4Z0Io9.eszJ2B0a.cn2fu()) {
                    this.floatingNavLiveData.postValue(pullWidgets.get(i10));
                } else if (isApiHitResult && ((IWidgetProvider) pullWidgets.get(i10)).getWidgetType() == 113) {
                    this.scrollIndicatorLiveData.postValue(pullWidgets.get(i10));
                } else if (isApiHitResult && ((IWidgetProvider) pullWidgets.get(i10)).getWidgetType() == 116) {
                    vOPeUOp((IWidgetProvider) pullWidgets.get(i10));
                }
            }
        }
    }

    public final ZKBAd um2Aw() {
        return this._separatorData;
    }

    public final void vOPeUOp(IWidgetProvider iWidgetProvider) {
        if (iWidgetProvider instanceof BaseWidgetProvider) {
            BaseWidgetProvider baseWidgetProvider = (BaseWidgetProvider) iWidgetProvider;
            List<Item> items = baseWidgetProvider.getView().getItems();
            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
            if (items.isEmpty()) {
                return;
            }
            this.sfInvisibleWidgetViewLiveData.postValue(baseWidgetProvider.getView());
        }
    }

    /* JADX INFO: renamed from: vX83xAS8, reason: from getter */
    public final boolean getIsHomeSettled() {
        return this.isHomeSettled;
    }

    public final String vZVj6pRS() {
        return p740yc.RFQ3AA8.aXYSYCVY().dUI84(getApplication()).bsO5Vo("sf_rejected_popup_id", null, true);
    }

    public final void vo5p9AUA(SanitizedResponseModel data) {
        int size;
        if (data.getSfWidgets().containsKey(107)) {
            IWidgetProvider iWidgetProvider = data.getSfWidgets().get(107);
            if (iWidgetProvider instanceof BaseWidgetProvider) {
                BaseWidgetProvider baseWidgetProvider = (BaseWidgetProvider) iWidgetProvider;
                List<Item> items = baseWidgetProvider.getView().getItems();
                Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                if (!items.isEmpty()) {
                    View view = baseWidgetProvider.getView();
                    Object obj = view.getStateMap().get(SFConstants.VIEW_WALKTHROUGH_INDEX_LIST);
                    List list = obj instanceof List ? (List) obj : null;
                    List list2 = list;
                    if (list2 != null && !list2.isEmpty() && (size = list.size() - 1) >= 0) {
                        while (true) {
                            int i10 = size - 1;
                            TooltipItemAddressModel tooltipItemAddressModel = (TooltipItemAddressModel) list.get(size);
                            List<TooltipViewAddressModel> pageWalkthroughIndexList = data.getPageWalkthroughIndexList();
                            if (pageWalkthroughIndexList != null) {
                                pageWalkthroughIndexList.add(0, new TooltipViewAddressModel(-3, view, tooltipItemAddressModel));
                            }
                            if (i10 < 0) {
                                break;
                            } else {
                                size = i10;
                            }
                        }
                    }
                    tsmgBj0M("tooltip", "final walkthrough list after updateWalkthroughForHeader= " + data.getPageWalkthroughIndexList());
                }
            }
        }
        if (data.getSfWidgets().containsKey(110)) {
            IWidgetProvider iWidgetProvider2 = data.getSfWidgets().get(110);
            if (iWidgetProvider2 instanceof BaseWidgetProvider) {
                BaseWidgetProvider baseWidgetProvider2 = (BaseWidgetProvider) iWidgetProvider2;
                List<Item> items2 = baseWidgetProvider2.getView().getItems();
                Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
                if (items2.isEmpty()) {
                    return;
                }
                View view2 = baseWidgetProvider2.getView();
                Object obj2 = view2.getStateMap().get(SFConstants.VIEW_WALKTHROUGH_INDEX_LIST);
                List<TooltipItemAddressModel> list3 = obj2 instanceof List ? (List) obj2 : null;
                List list4 = list3;
                if (list4 != null && !list4.isEmpty()) {
                    for (TooltipItemAddressModel tooltipItemAddressModel2 : list3) {
                        List<TooltipViewAddressModel> pageWalkthroughIndexList2 = data.getPageWalkthroughIndexList();
                        if (pageWalkthroughIndexList2 != null) {
                            pageWalkthroughIndexList2.add(new TooltipViewAddressModel(-1, view2, tooltipItemAddressModel2));
                        }
                    }
                }
                tsmgBj0M("tooltip", "final walkthrough list after updateWalkthroughForFooter= " + data.getPageWalkthroughIndexList());
            }
        }
    }

    public final void vskcqLTQ(HomeResponse response, View view, String theme, String url) {
        Boolean boolValueOf;
        List<View> views;
        List<Item> items = view.getItems();
        if (items == null || items.size() == 0) {
            hob1ko(false, theme, url);
            return;
        }
        if (mHsPVeZ1(items, theme)) {
            return;
        }
        try {
            String lastPathSegment = Uri.parse(url).getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = "";
            }
            String strMTWLV = new p502qd.N1vNRFSd().mTWLV(true, lastPathSegment, theme);
            Boolean boolValueOf2 = null;
            if (response != null) {
                List<Page> page = response.getPage();
                if (page != null) {
                    for (Page page2 : page) {
                        if (page2 != null && (views = page2.getViews()) != null) {
                            int i10 = 0;
                            for (Object obj : views) {
                                int i11 = i10 + 1;
                                if (i10 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                i10 = i11;
                            }
                        }
                    }
                }
                net.one97.paytm.homepage.utils.N1vNRFSd n1vNRFSd = net.one97.paytm.homepage.utils.N1vNRFSd.eszJ2B0a;
                Context context = SFArtifact.getInstance().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                boolValueOf = Boolean.valueOf(n1vNRFSd.osx7Pl0E(context, response, strMTWLV, "bottomTabprimary"));
            } else {
                boolValueOf = null;
            }
            String strMTWLV2 = new p502qd.N1vNRFSd().mTWLV(false, lastPathSegment, theme);
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(boolValueOf, bool2)) {
                if (response != null) {
                    net.one97.paytm.homepage.utils.N1vNRFSd n1vNRFSd2 = net.one97.paytm.homepage.utils.N1vNRFSd.eszJ2B0a;
                    Context context2 = SFArtifact.getInstance().getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    boolValueOf2 = Boolean.valueOf(n1vNRFSd2.osx7Pl0E(context2, response, strMTWLV2, "bottomTabsecondary"));
                }
                bool = boolValueOf2;
            }
            if (Intrinsics.areEqual(boolValueOf, bool2) && Intrinsics.areEqual(bool, bool2)) {
                hob1ko(true, theme, url);
                Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                if (jg4Z0Io9.zlPyDfl()) {
                    jg4Z0Io9.wZvYQ(true, "SFHomeFragment hitBottomTab() language change case");
                }
                for (Item item : items) {
                    mpAwBV(item.getmImageUrl());
                    mpAwBV(item.getmAltImageUrl());
                }
            }
        } catch (Exception unused) {
        }
    }

    public final Od.MY3jR vvJ24K(BaseWidgetProvider widgetProvider, boolean isBypass, Item item) {
        HashMap map = new HashMap();
        map.put(SFConstants.POPUP_WIDGET, widgetProvider);
        map.put("is_popup_bypass", Boolean.valueOf(isBypass));
        if (item != null) {
            map.put("popup_item", item);
        }
        Unit unit = Unit.INSTANCE;
        return new Od.MY3jR(2001, map);
    }

    public final void w3z30k(int visibility) {
        if (visibility == 0 || visibility == 8) {
            this.noNetworkLiveData.setValue(Integer.valueOf(visibility));
        }
    }

    public final void wAaBOFLE(boolean z10) {
        this.isDelayForAPIInAction = z10;
    }

    /* JADX INFO: renamed from: wbdsoq, reason: from getter */
    public final int getFragmentPosition() {
        return this.fragmentPosition;
    }

    public void x2wCHV() {
        this.repository.oZ7qYn();
    }

    public final void xAtQNfA(String storefrontUiType) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new VVpVRy(storefrontUiType, this, null), 2, null);
    }

    public final void xINpNt2d(int height, String color) {
        this._separatorData.setValue(new Pair(Integer.valueOf(height), color));
    }

    public final void xtQACAHT(String eventAction, String type, Boolean isCacheItem, Item item, String eventValue, String popupType) {
        HashMap<String, Object> customEventMapForPDSPopup = SFUtils.INSTANCE.getCustomEventMapForPDSPopup(type, item, eventAction, eventValue);
        if (customEventMapForPDSPopup != null) {
            if (Intrinsics.areEqual(isCacheItem, Boolean.TRUE)) {
                customEventMapForPDSPopup.put("event_label2", SFConstants.RESUBMITTED_RELAUNCH);
            } else if (this.isResubmissionPDS) {
                customEventMapForPDSPopup.put("event_label2", "resubmitted");
            }
            if (popupType != null && popupType.length() != 0) {
                customEventMapForPDSPopup.put("event_label3", popupType);
                if (item == null || !item.isCacheResponse()) {
                    customEventMapForPDSPopup.put("event_label4", "NetworkResponse");
                } else {
                    customEventMapForPDSPopup.put("event_label4", "CacheResponse");
                }
                if (this.bgFgOverridePopupSubmitted) {
                    customEventMapForPDSPopup.put("event_label5", "override_resubmitted");
                }
            }
        }
        if (customEventMapForPDSPopup != null) {
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", customEventMapForPDSPopup, SFArtifact.getInstance().getContext());
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    public final String yFlnvGrD(String itemUrl) {
        String strSubstring;
        String str = itemUrl == null ? "" : itemUrl;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            String strSubstring2 = str.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) strSubstring2, "/", 0, false, 6, (Object) null) + 1;
            if (iLastIndexOf$default < strSubstring2.length()) {
                strSubstring = strSubstring2.substring(iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = "";
            }
        } else {
            strSubstring = "";
        }
        try {
            return String.valueOf(Integer.parseInt(strSubstring));
        } catch (NumberFormatException unused) {
            return "";
        }
    }

    public final void yTRok27e(FragmentActivity activity, Item item, String deeplink, boolean isValidDeeplink) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (isValidDeeplink) {
            p740yc.RFQ3AA8.aXYSYCVY().checkDeepLinking(activity, deeplink);
        }
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        HashMap map = new HashMap();
        map.put("vertical_name", "/");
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

    public final boolean ygu2r(String customProperties) {
        int i10;
        int i11;
        if (TextUtils.isEmpty(customProperties)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(customProperties);
            i10 = jSONObject.getInt("day_limit");
            try {
                i11 = jSONObject.getInt("global_limit");
            } catch (JSONException unused) {
                i11 = 0;
            }
        } catch (JSONException unused2) {
            i10 = 0;
        }
        Context context = SFArtifact.getInstance().getContext();
        if (context == null) {
            return false;
        }
        Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
        return jg4Z0Io9.sVizei(this).rjljd6i().mK94T(context) < i11 && jg4Z0Io9.sVizei(this).rjljd6i().eImdmIyv(context) < i10;
    }

    public final void ytuWpJ(Item item) {
        j7Fl83(this, "pds_popup_action_model_received", item != null ? item.getParentType() : null, item != null ? Boolean.valueOf(item.isCacheResponse()) : null, item, null, SFConstants.PDS_POPUP_OVERRIDE, 16, null);
    }

    public final void ywA25jds(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.repository.osx7Pl0E(tag);
        this.reloadCount++;
    }

    public final void z4RQA(boolean z10) {
        this.prewarmResponseFetchInitiated = z10;
    }

    public final void zYD7SXW6(SFLifeCycleDataModel sfLifeCycleDataModel) {
        Intrinsics.checkNotNullParameter(sfLifeCycleDataModel, "sfLifeCycleDataModel");
        this.repository.jAM6dcNA(sfLifeCycleDataModel);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e7  */
    public final Object ziEMq(HomeResponse homeResponse, SanitizedResponseModel sanitizedResponseModel, Continuation continuation) {
        int i10;
        SFJsonObject propertiesMap;
        Object obj;
        SFJsonObject propertiesMap2;
        List<Page> page;
        List<Page> page2;
        List<View> views;
        int i11;
        SFJsonObject propertiesMap3;
        Object obj2;
        SFJsonObject propertiesMap4;
        List<Page> page3;
        String strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(SFArtifact.getInstance().getContext(), SFConstants.KEY_NEW_HOME_URL);
        if (strOZ7qYn == null) {
            strOZ7qYn = "https://storefront.paytm.com/v2/h/paytm-homepage";
        }
        HashSet hashSet = new HashSet();
        int i12 = 110;
        IWidgetProvider iWidgetProvider = sanitizedResponseModel.getSfWidgets().get(Boxing.boxInt(110));
        if (iWidgetProvider != null && iWidgetProvider.getWidgetType() == 110) {
            Intrinsics.checkNotNull(iWidgetProvider, "null cannot be cast to non-null type net.one97.storefront.widgets.providers.BaseWidgetProvider");
            View view = ((BaseWidgetProvider) iWidgetProvider).getView();
            if (homeResponse != null) {
                HomeResponse homeResponseC8t6q = c8t6q(homeResponse);
                ListIterator<Page> listIterator = (homeResponseC8t6q == null || (page3 = homeResponseC8t6q.getPage()) == null) ? null : page3.listIterator();
                if (listIterator != null) {
                    while (listIterator.hasNext()) {
                        List<View> views2 = listIterator.next().getViews();
                        Intrinsics.checkNotNullExpressionValue(views2, "getViews(...)");
                        int i13 = 0;
                        for (Object obj3 : views2) {
                            int i14 = i13 + 1;
                            if (i13 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            View view2 = (View) obj3;
                            if (Intrinsics.areEqual(view2 != null ? view2.getType() : null, "smart-icon-bottom-nav")) {
                                if (((view2 == null || (propertiesMap4 = view2.getPropertiesMap()) == null) ? null : propertiesMap4.get((Object) "theme")) != null) {
                                    if (view2 == null || (propertiesMap3 = view2.getPropertiesMap()) == null || (obj2 = propertiesMap3.get((Object) "theme")) == null) {
                                        i11 = i12;
                                    } else {
                                        i11 = i12;
                                        if (!obj2.equals("light")) {
                                        }
                                    }
                                    if (!hashSet.contains(Boxing.boxInt(i11))) {
                                        if (SFUtils.INSTANCE.isValidBottomNavData(view2)) {
                                            Boxing.boxBoolean(hashSet.add(Boxing.boxInt(i11)));
                                        }
                                    }
                                } else {
                                    i11 = i12;
                                }
                                listIterator.remove();
                            } else {
                                i11 = i12;
                                listIterator.remove();
                            }
                            i12 = i11;
                            i13 = i14;
                        }
                    }
                }
                if (homeResponseC8t6q != null && (page2 = homeResponseC8t6q.getPage()) != null) {
                    for (Page page4 : page2) {
                        if (page4 != null && (views = page4.getViews()) != null) {
                            int i15 = 0;
                            for (Object obj4 : views) {
                                int i16 = i15 + 1;
                                if (i15 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                i15 = i16;
                            }
                        }
                    }
                }
                vskcqLTQ(homeResponseC8t6q, view, "_light", strOZ7qYn);
            }
        }
        int i17 = 114;
        IWidgetProvider iWidgetProvider2 = sanitizedResponseModel.getSfWidgets().get(Boxing.boxInt(114));
        if (iWidgetProvider2 != null && iWidgetProvider2.getWidgetType() == 114) {
            Intrinsics.checkNotNull(iWidgetProvider2, "null cannot be cast to non-null type net.one97.storefront.widgets.providers.BaseWidgetProvider");
            View view3 = ((BaseWidgetProvider) iWidgetProvider2).getView();
            if (homeResponse != null) {
                HomeResponse homeResponseC8t6q2 = c8t6q(homeResponse);
                ListIterator<Page> listIterator2 = (homeResponseC8t6q2 == null || (page = homeResponseC8t6q2.getPage()) == null) ? null : page.listIterator();
                if (listIterator2 != null) {
                    while (listIterator2.hasNext()) {
                        List<View> views3 = listIterator2.next().getViews();
                        Intrinsics.checkNotNullExpressionValue(views3, "getViews(...)");
                        int i18 = 0;
                        for (Object obj5 : views3) {
                            int i19 = i18 + 1;
                            if (i18 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            View view4 = (View) obj5;
                            if (Intrinsics.areEqual(view4 != null ? view4.getType() : null, "smart-icon-bottom-nav")) {
                                if (((view4 == null || (propertiesMap2 = view4.getPropertiesMap()) == null) ? null : propertiesMap2.get((Object) "theme")) != null) {
                                    if (view4 == null || (propertiesMap = view4.getPropertiesMap()) == null || (obj = propertiesMap.get((Object) "theme")) == null) {
                                        i10 = i17;
                                    } else {
                                        i10 = i17;
                                        if (!obj.equals(SFConstants.UI_TYPE_DARK)) {
                                        }
                                    }
                                    if (!hashSet.contains(Boxing.boxInt(i10))) {
                                        if (SFUtils.INSTANCE.isValidBottomNavData(view4)) {
                                            Boxing.boxBoolean(hashSet.add(Boxing.boxInt(i10)));
                                        }
                                    }
                                } else {
                                    i10 = i17;
                                }
                                listIterator2.remove();
                            } else {
                                i10 = i17;
                                listIterator2.remove();
                            }
                            i17 = i10;
                            i18 = i19;
                        }
                    }
                }
                vskcqLTQ(homeResponseC8t6q2, view3, "_dark", strOZ7qYn);
            }
        }
        return Unit.INSTANCE;
    }

    public final boolean zqwV0(int pos, List view) {
        return ViewHolderFactory.TYPE_CAROUSEL_ICON_4X.equals(((View) view.get(pos)).getType());
    }

    public final String sjlceay(M7.LNd998w popupType, Item item) {
        String str;
        if (M7.LNd998w.MANDATORY_SECURITY_SHIELD.equals(popupType)) {
            str = SFWidgetFactory.TYPE_BLOCKING_INTERSTITIAL;
        } else if (M7.LNd998w.SMS_CONSENT_NUDGE.equals(popupType)) {
            str = SFWidgetFactory.TYPE_CUSTOM_POPUP;
        } else {
            str = M7.LNd998w.SF_POWERED_INTERSTITIAL_WIDGET.equals(popupType) ? gVZkz.fpisFgvowprrifb : null;
        }
        if (item == null || !item.isCacheResponse() || str == null) {
            return str;
        }
        return str + "_cache";
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class N1vNRFSd implements B7.RFQ3AA8 {
        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class RFQ3AA8 extends AbstractCoroutineContextElement implements QChIE25g {
        public RFQ3AA8(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
        }
    }

    private final void tsmgBj0M(String tag, String msg) {
    }
}
