package net.one97.storefront.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFInitEventModel;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.client.internal.SFRVObserver;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.SFCallbackListener;
import net.one97.storefront.network.SFDataCallbackListener;
import net.one97.storefront.room.CTItem;
import net.one97.storefront.view.util.TimerUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ð\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002Î\u0002B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J©\u0001\u0010-\u001a\u00020,2\u0006\u0010\u0015\u001a\u00020\r2\"\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0016j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\u0012\b\u0002\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"2\b\b\u0002\u0010%\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b-\u0010.J7\u00103\u001a\u00020,2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010/\u001a\u00020\u001e2\b\u00101\u001a\u0004\u0018\u0001002\n\b\u0002\u00102\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b3\u00104J7\u00106\u001a\u00020,2&\u00105\u001a\"\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016j\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0017H\u0007¢\u0006\u0004\b6\u00107J!\u0010;\u001a\u00020,2\b\u00109\u001a\u0004\u0018\u0001082\u0006\u0010:\u001a\u00020\rH\u0007¢\u0006\u0004\b;\u0010<J\u001b\u0010?\u001a\u0004\u0018\u00010\r2\b\u0010>\u001a\u0004\u0018\u00010=H\u0007¢\u0006\u0004\b?\u0010@J'\u0010B\u001a\u00020,2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\r2\b\u0010E\u001a\u0004\u0018\u00010DH\u0007¢\u0006\u0004\bF\u0010GJ\u0019\u0010H\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0007¢\u0006\u0004\bH\u0010IJ\u0019\u0010J\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u000108H\u0007¢\u0006\u0004\bJ\u0010KJ\u0019\u0010L\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u000108H\u0007¢\u0006\u0004\bL\u0010KJ\u001f\u0010O\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u0004H\u0007¢\u0006\u0004\bO\u0010PJ\u001f\u0010Q\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u0004H\u0007¢\u0006\u0004\bQ\u0010PJ\u001f\u0010O\u001a\u00020\u00062\u0006\u0010M\u001a\u0002082\u0006\u0010N\u001a\u000208H\u0001¢\u0006\u0004\bR\u0010SJ\u001f\u0010T\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u0004H\u0007¢\u0006\u0004\bT\u0010PJ\u001f\u0010T\u001a\u00020\u00062\u0006\u0010M\u001a\u0002082\u0006\u0010N\u001a\u000208H\u0001¢\u0006\u0004\bU\u0010SJ\u0019\u0010V\u001a\u00020\u001e2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\bV\u0010WJ\u0019\u0010X\u001a\u00020\u001e2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\bX\u0010WJ\u0019\u0010Z\u001a\u00020\u001e2\b\u0010Y\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\bZ\u0010[J2\u0010b\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\\2\u0006\u0010_\u001a\u00020^2\b\b\u0002\u0010a\u001a\u00020`H\u0087@¢\u0006\u0004\bb\u0010cJ#\u0010e\u001a\u00020\r2\b\u0010d\u001a\u0004\u0018\u00010\r2\b\u0010Y\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\be\u0010fJ*\u0010g\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\\2\u0006\u0010a\u001a\u00020`H\u0082@¢\u0006\u0004\bg\u0010hJ\u0019\u0010i\u001a\u00020\u00062\b\u0010A\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bi\u0010jJ\u0017\u0010k\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bk\u0010\bJ\u0017\u0010l\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bl\u0010\bJ\u0017\u0010m\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bm\u0010\bJ\u0017\u0010n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bn\u0010\bJ\u0015\u0010p\u001a\u00020\u00062\u0006\u0010o\u001a\u00020\u001e¢\u0006\u0004\bp\u0010qJ\u001d\u0010r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00109\u001a\u000208¢\u0006\u0004\br\u0010sJ\u0015\u0010v\u001a\u00020\u00062\u0006\u0010u\u001a\u00020t¢\u0006\u0004\bv\u0010wJ\u0015\u0010x\u001a\u00020\u00062\u0006\u00109\u001a\u000208¢\u0006\u0004\bx\u0010KJ*\u0010|\u001a\u0012\u0012\u0004\u0012\u00020\u00040zj\b\u0012\u0004\u0012\u00020\u0004`{2\b\u0010y\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0004\b|\u0010}J\u0010\u0010~\u001a\u00020,H\u0086@¢\u0006\u0004\b~\u0010\u007fJ\u001e\u0010\u0081\u0001\u001a\u00020,2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001b\u0010\u0084\u0001\u001a\u00020\u00062\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001b\u0010\u0086\u0001\u001a\u00020\u00062\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0085\u0001J&\u0010\u0088\u0001\u001a\u00020\u00062\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00012\t\b\u0002\u0010\u0087\u0001\u001a\u00020\u0006¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001a\u0010\u008b\u0001\u001a\u00020\u00062\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\r¢\u0006\u0005\b\u008b\u0001\u0010jJ\u0017\u0010\u008c\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0005\b\u008c\u0001\u0010\bJ\u0017\u0010\u008d\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0005\b\u008d\u0001\u0010\bJ\u001a\u0010\u008f\u0001\u001a\u00020\u00062\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\r¢\u0006\u0005\b\u008f\u0001\u0010jJ'\u0010\u0093\u0001\u001a\u00020#2\b\u0010\u0091\u0001\u001a\u00030\u0090\u00012\t\b\u0002\u0010\u0092\u0001\u001a\u00020\u0006H\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u008c\u0001\u0010\u0093\u0001\u001a\u00020#2\b\u0010\u0091\u0001\u001a\u00030\u0090\u00012\t\b\u0002\u0010\u0092\u0001\u001a\u00020\u00062\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\u0096\u0001\u001a\u00030\u0095\u00012\n\b\u0002\u0010\u0098\u0001\u001a\u00030\u0097\u00012\b\b\u0002\u0010'\u001a\u00020&2\u000b\b\u0002\u0010\u0099\u0001\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010%\u001a\u00020\u00062\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0006\b\u0093\u0001\u0010\u009a\u0001Jq\u0010\u009f\u0001\u001a\u00020,2\u000e\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u0002080\u009b\u00012\t\b\u0002\u0010\u009d\u0001\u001a\u00020\u00062)\b\u0002\u0010\u009e\u0001\u001a\"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u000208\u0018\u00010\u0016j\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u000208\u0018\u0001`\u00172\u000b\b\u0002\u0010\u0099\u0001\u001a\u0004\u0018\u00010#2\f\b\u0002\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u0001¢\u0006\u0006\b\u009f\u0001\u0010 \u0001Je\u0010¢\u0001\u001a\u00020\u00062\u000e\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u0002080\u009b\u00012#\u0010¡\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002080\u0016j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u000208`\u00172\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010#2\b\u0010\u0091\u0001\u001a\u00030\u0090\u00012\t\b\u0002\u0010\u0092\u0001\u001a\u00020\u0006¢\u0006\u0006\b¢\u0001\u0010£\u0001Jd\u0010©\u0001\u001a\u00020,2\u0007\u0010¤\u0001\u001a\u0002082\u0007\u0010¥\u0001\u001a\u00020\u00012'\u0010¦\u0001\u001a\"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u000208\u0018\u00010\u0016j\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u000208\u0018\u0001`\u00172\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010#2\n\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u0001H\u0000¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0019\u0010«\u0001\u001a\u00020\u00062\u0006\u00109\u001a\u000208H\u0000¢\u0006\u0005\bª\u0001\u0010KJ!\u0010®\u0001\u001a\u00020\u00062\u0007\u0010¬\u0001\u001a\u0002082\u0007\u0010\u00ad\u0001\u001a\u000208¢\u0006\u0005\b®\u0001\u0010SJ\u0083\u0001\u0010°\u0001\u001a\u00020,2\u0006\u0010\u0015\u001a\u00020\r2\"\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0016j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0007\u0010\u001c\u001a\u00030¯\u00012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0006\b°\u0001\u0010±\u0001J¦\u0001\u0010°\u0001\u001a\u00020,2\u0006\u0010\u0015\u001a\u00020\r2\"\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0016j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010%\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020&2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0006\b°\u0001\u0010²\u0001J½\u0001\u0010¶\u0001\u001a\u00020,2\u0006\u0010\u0015\u001a\u00020\r2\"\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0016j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\u0012\b\u0002\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"2\b\b\u0002\u0010%\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020&2\u000b\b\u0002\u0010³\u0001\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0006\b´\u0001\u0010µ\u0001Jo\u0010·\u0001\u001a\u00020,2\u0006\u0010\u0015\u001a\u00020\r2\"\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0016j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0007\u0010\u001c\u001a\u00030¯\u00012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u0080\u0001\u0010¼\u0001\u001a\u00020,2\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010¹\u00012\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0012\b\u0002\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"2\b\b\u0002\u0010%\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\n\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u00012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0006\bº\u0001\u0010»\u0001J[\u0010À\u0001\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0016j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`\u00172\u0006\u0010]\u001a\u00020\\2#\u0010½\u0001\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0016j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`\u0017H\u0000¢\u0006\u0006\b¾\u0001\u0010¿\u0001J9\u0010Ä\u0001\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\t\b\u0002\u0010Á\u0001\u001a\u00020\r2\t\b\u0002\u0010Â\u0001\u001a\u00020\r2\t\b\u0002\u0010Ã\u0001\u001a\u00020\r¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u0017\u0010Æ\u0001\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\r¢\u0006\u0005\bÆ\u0001\u0010jJ\u0017\u0010Ç\u0001\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\r¢\u0006\u0005\bÇ\u0001\u0010jJ\u0019\u0010É\u0001\u001a\u00020,2\u0007\u0010È\u0001\u001a\u00020\r¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u0010\u0010Ë\u0001\u001a\u00020\r¢\u0006\u0006\bË\u0001\u0010Ì\u0001J,\u0010Ï\u0001\u001a\u00020,2\b\u0010]\u001a\u0004\u0018\u00010\\2\u0007\u0010Í\u0001\u001a\u00020\u00012\u0007\u0010Î\u0001\u001a\u00020\r¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J%\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u00012\b\u0010]\u001a\u0004\u0018\u00010\\2\u0007\u0010Î\u0001\u001a\u00020\r¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u001a\u0010Ó\u0001\u001a\u00020,2\b\u0010]\u001a\u0004\u0018\u00010\\¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J(\u0010Õ\u0001\u001a\u00020,2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00040zj\b\u0012\u0004\u0012\u00020\u0004`{¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001JD\u0010Û\u0001\u001a\u00020,2\u000b\b\u0002\u0010×\u0001\u001a\u0004\u0018\u00010\r2\u000b\b\u0002\u0010Ø\u0001\u001a\u0004\u0018\u00010\r2\u000b\b\u0002\u0010Ù\u0001\u001a\u0004\u0018\u00010\r2\u000b\b\u0002\u0010Ú\u0001\u001a\u0004\u0018\u00010\r¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J#\u0010Þ\u0001\u001a\u00020,2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0007\u0010Ý\u0001\u001a\u00020\r¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J/\u0010â\u0001\u001a\u00020\r2\u000b\b\u0002\u0010Ý\u0001\u001a\u0004\u0018\u00010\r2\u0007\u0010à\u0001\u001a\u00020\r2\u0007\u0010á\u0001\u001a\u00020\r¢\u0006\u0006\bâ\u0001\u0010ã\u0001J\u0010\u0010ä\u0001\u001a\u00020\r¢\u0006\u0006\bä\u0001\u0010Ì\u0001J\u0010\u0010å\u0001\u001a\u00020\u0006¢\u0006\u0006\bå\u0001\u0010æ\u0001J7\u0010è\u0001\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0016j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001`\u00172\t\u0010ç\u0001\u001a\u0004\u0018\u000108¢\u0006\u0006\bè\u0001\u0010é\u0001Jv\u0010ñ\u0001\u001a\u00020,2'\u0010í\u0001\u001a\"\u0012\u0004\u0012\u00020\u001e\u0012\u0005\u0012\u00030ë\u00010ê\u0001j\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0005\u0012\u00030ë\u0001`ì\u00012;\u0010ð\u0001\u001a6\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0007\u0012\u0005\u0018\u00010ï\u00010î\u0001\u0018\u00010zj\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0007\u0012\u0005\u0018\u00010ï\u00010î\u0001\u0018\u0001`{¢\u0006\u0006\bñ\u0001\u0010ò\u0001J0\u0010õ\u0001\u001a\u00020,2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\t\u0010ó\u0001\u001a\u0004\u0018\u00010\r2\t\u0010ô\u0001\u001a\u0004\u0018\u00010\r¢\u0006\u0006\bõ\u0001\u0010ö\u0001J`\u0010ø\u0001\u001a&\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0016j\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\u00172\b\u0010o\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\t\u0010ó\u0001\u001a\u0004\u0018\u00010\r2\u000b\b\u0002\u0010÷\u0001\u001a\u0004\u0018\u00010\r¢\u0006\u0006\bø\u0001\u0010ù\u0001J\u001d\u0010û\u0001\u001a\u0004\u0018\u00010\r2\t\u0010ú\u0001\u001a\u0004\u0018\u00010\r¢\u0006\u0006\bû\u0001\u0010ü\u0001J!\u0010þ\u0001\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u00042\u0007\u0010ý\u0001\u001a\u00020\u0004¢\u0006\u0006\bþ\u0001\u0010ÿ\u0001J\"\u0010\u0082\u0002\u001a\u00020=2\u0007\u0010\u0080\u0002\u001a\u00020=2\u0007\u0010\u0081\u0002\u001a\u00020=¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J\u001b\u0010\u0085\u0002\u001a\u00030\u0084\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002J\u001a\u0010\u0087\u0002\u001a\u00020,2\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002J)\u0010\u008c\u0002\u001a\u00020,2\b\u0010\u008a\u0002\u001a\u00030\u0089\u00022\r\u0010\u008b\u0002\u001a\b\u0012\u0004\u0012\u00020,0\"¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002J\u0017\u0010\u008e\u0002\u001a\u00020\u00062\u0006\u00109\u001a\u000208¢\u0006\u0005\b\u008e\u0002\u0010KJÂ\u0001\u0010\u009a\u0002\u001a\u00020,2\t\u0010\u008f\u0002\u001a\u0004\u0018\u00010D2\b\u0010\u0091\u0002\u001a\u00030\u0090\u00022X\b\u0002\u0010\u0096\u0002\u001aQ\u0012\u0016\u0012\u00140\u0090\u0002¢\u0006\u000e\b\u0093\u0002\u0012\t\bd\u0012\u0005\b\b(\u0091\u0002\u0012\u0015\u0012\u00130\u001e¢\u0006\u000e\b\u0093\u0002\u0012\t\bd\u0012\u0005\b\b(\u0094\u0002\u0012\u0015\u0012\u00130\u001e¢\u0006\u000e\b\u0093\u0002\u0012\t\bd\u0012\u0005\b\b(\u0095\u0002\u0012\u0004\u0012\u00020,\u0018\u00010\u0092\u00022A\b\u0002\u0010\u0099\u0002\u001a:\u0012\u0016\u0012\u00140\u0090\u0002¢\u0006\u000e\b\u0093\u0002\u0012\t\bd\u0012\u0005\b\b(\u0091\u0002\u0012\u0015\u0012\u00130\u001e¢\u0006\u000e\b\u0093\u0002\u0012\t\bd\u0012\u0005\b\b(\u0098\u0002\u0012\u0004\u0012\u00020,\u0018\u00010\u0097\u0002¢\u0006\u0006\b\u009a\u0002\u0010\u009b\u0002J*\u0010\u009e\u0002\u001a\u00020\u001e2\u0018\u0010\u009d\u0002\u001a\r\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u009c\u0002\"\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u009e\u0002\u0010\u009f\u0002J#\u0010 \u0002\u001a\u00020\u00062\b\u0010M\u001a\u0004\u0018\u00010\u00042\b\u0010N\u001a\u0004\u0018\u00010\u0004¢\u0006\u0005\b \u0002\u0010PJ!\u0010 \u0002\u001a\u00020\u00062\u0007\u0010¡\u0002\u001a\u0002082\u0007\u0010¤\u0001\u001a\u000208¢\u0006\u0005\b \u0002\u0010SJ,\u0010¤\u0002\u001a\u00020\u000f2\u0007\u0010¢\u0002\u001a\u00020\u000f2\u0007\u0010£\u0002\u001a\u00020\u001e2\b\u0010Y\u001a\u0004\u0018\u00010\r¢\u0006\u0006\b¤\u0002\u0010¥\u0002J#\u0010¦\u0002\u001a\u00020\u000f2\u0007\u0010¢\u0002\u001a\u00020\u000f2\b\u0010Y\u001a\u0004\u0018\u00010\r¢\u0006\u0006\b¦\u0002\u0010§\u0002JD\u0010ª\u0002\u001a\u00020\u001e2\b\u0010Y\u001a\u0004\u0018\u00010\r2\t\u0010¨\u0002\u001a\u0004\u0018\u00010\r2\b\u0010d\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\t\u0010©\u0002\u001a\u0004\u0018\u00010\r¢\u0006\u0006\bª\u0002\u0010«\u0002J'\u0010¯\u0002\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\t\u0010¬\u0002\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0006\b\u00ad\u0002\u0010®\u0002J1\u0010±\u0002\u001a\u00020,2\u0017\u0010°\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040zj\b\u0012\u0004\u0012\u00020\u0004`{2\u0006\u00109\u001a\u000208¢\u0006\u0006\b±\u0002\u0010²\u0002J\u0018\u0010³\u0002\u001a\u00020\u00062\u0007\u0010\u008e\u0001\u001a\u00020\r¢\u0006\u0005\b³\u0002\u0010jJ\u0018\u0010µ\u0002\u001a\u00020\u00062\u0007\u0010´\u0002\u001a\u00020\u001e¢\u0006\u0005\bµ\u0002\u0010qJ\u0018\u0010¶\u0002\u001a\u00020\u00062\u0007\u0010´\u0002\u001a\u00020\u001e¢\u0006\u0005\b¶\u0002\u0010qJ0\u0010¸\u0002\u001a\u00020\u00062\r\u0010°\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u000f\u0010·\u0002\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\t¢\u0006\u0006\b¸\u0002\u0010¹\u0002J\u0019\u0010»\u0002\u001a\u00020\r2\u0007\u0010º\u0002\u001a\u00020\u001e¢\u0006\u0006\b»\u0002\u0010¼\u0002J\u001f\u0010¾\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u00042\u0007\u0010½\u0002\u001a\u00020\u001e¢\u0006\u0006\b¾\u0002\u0010¿\u0002J\u0016\u0010À\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0006\bÀ\u0002\u0010Á\u0002J\u0013\u0010Â\u0002\u001a\u00020\u0006*\u00020\u0004¢\u0006\u0005\bÂ\u0002\u0010\bJ\u0018\u0010Ã\u0002\u001a\u00020,2\u0006\u00109\u001a\u000208¢\u0006\u0006\bÃ\u0002\u0010\u0088\u0002J\u001f\u0010Å\u0002\u001a\u00020,2\r\u0010Ä\u0002\u001a\b\u0012\u0004\u0012\u0002080\t¢\u0006\u0006\bÅ\u0002\u0010Æ\u0002J\u0017\u0010Ç\u0002\u001a\u00020\u00062\u0006\u00109\u001a\u000208¢\u0006\u0005\bÇ\u0002\u0010KJ=\u0010È\u0002\u001a\u00020,2\u0006\u00109\u001a\u0002082#\u0010¦\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002080\u0016j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u000208`\u0017¢\u0006\u0006\bÈ\u0002\u0010É\u0002R)\u0010Ì\u0002\u001a\u0014\u0012\u0004\u0012\u00020\r0Ê\u0002j\t\u0012\u0004\u0012\u00020\r`Ë\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0002\u0010Í\u0002R)\u0010\u008c\u0001\u001a\u0014\u0012\u0004\u0012\u00020\r0Ê\u0002j\t\u0012\u0004\u0012\u00020\r`Ë\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010Í\u0002R)\u0010\u008d\u0001\u001a\u0014\u0012\u0004\u0012\u00020\r0Ê\u0002j\t\u0012\u0004\u0012\u00020\r`Ë\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010Í\u0002¨\u0006Ï\u0002"}, d2 = {"Lnet/one97/storefront/utils/SFUtils;", "", "<init>", "()V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "isReccoCacheItem", "(Lnet/one97/storefront/modal/sfcommon/Item;)Z", "", "items", "hasReccoCacheItems", "(Ljava/util/List;)Z", "", "value", "", "toLong", "(Ljava/lang/String;)J", "", "toFloat", "(Ljava/lang/String;)F", "url", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", SFAsyncDataSourceManager.DESTINATION_HEADER, "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lnet/one97/storefront/network/SFDataCallbackListener;", "listener", "verticalName", "", "clientType", "Lnet/one97/storefront/listeners/IGAEnableListener;", "gaEnableListener", "Lkotlin/Function0;", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "previousResponseModel", "isRefresh", "Lnet/one97/storefront/utils/RecoUtils;", "recoUtils", "Lnet/one97/storefront/client/SFInitEventModel;", "sfInitEventModel", "Lnet/one97/storefront/client/VRequestModel;", "vRequestModel", "", "getStorefrontResponseNetwork", "(Ljava/lang/String;Ljava/util/HashMap;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/storefront/network/SFDataCallbackListener;Ljava/lang/String;ILnet/one97/storefront/listeners/IGAEnableListener;Lkotlin/jvm/functions/Function0;ZLnet/one97/storefront/utils/RecoUtils;Lnet/one97/storefront/client/SFInitEventModel;Lnet/one97/storefront/client/VRequestModel;)V", "position", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "igaHandlerListener", "path", "handleGAImpression", "(Lnet/one97/storefront/modal/sfcommon/Item;ILnet/one97/storefront/listeners/IGAHandlerListener;Ljava/lang/String;)V", "hashMap", "sendCustomEventForCrash", "(Ljava/util/HashMap;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "triggerReason", "fireConfigWidgetDeletedTracking", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;)V", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "metaData", "getVpaFromMeta", "(Lnet/one97/storefront/modal/sfcommon/SFJsonObject;)Ljava/lang/String;", "string", "logPulseJourney", "(Ljava/lang/String;Lnet/one97/storefront/modal/sfcommon/Item;)V", "Lnet/one97/storefront/widgets/callback/CustomAction;", "mCustomAction", "getStorefrontUIType", "(Lnet/one97/storefront/widgets/callback/CustomAction;)Ljava/lang/String;", "isDarkUIType", "(Lnet/one97/storefront/widgets/callback/CustomAction;)Z", "isReminderAnimationAllowed", "(Lnet/one97/storefront/modal/sfcommon/View;)Z", "isReccoPresent", "oldItem", "newItem", "areItemsSame", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/Item;)Z", "isNoGAUpdate", "areItemsSame$storefront_release", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/View;)Z", "areUIComponentSame", "areUIComponentSame$storefront_release", "getImageDownloadState", "(Ljava/lang/Object;)I", "getViewportPosition", "title", "getAscii", "(Ljava/lang/String;)I", "Landroid/content/Context;", "context", "Landroid/widget/TextView;", "textView", "Lkotlinx/coroutines/UjGBKKw;", "ioDispatcher", "setContactDisplayNameByNumber", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/content/Context;Landroid/widget/TextView;Lkotlinx/coroutines/UjGBKKw;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "name", "getRecoTitle", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getDisplayName", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/content/Context;Lkotlinx/coroutines/UjGBKKw;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isGainOrLoss", "(Ljava/lang/String;)Z", "shouldAnimateLeftSideItem", "checkAddMoneyAnimationFlag", "checkLowBalanceAnimationFlag", "isHighPriorityItem", "viewType", "isReminderFamilyViewType", "(I)Z", "setExpIds", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/View;)Lnet/one97/storefront/modal/sfcommon/Item;", "Lffhdx/Lx1jI;", "drawable", "isGif", "(Lffhdx/Lx1jI;)Z", "isHeader4xnSubViewValid", Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getSmartReminderWithCategory", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllCachedCTItems", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", SFConstants.PAGE_ID, "deletePageCTItems", "(Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "model", "parseObject", "(Ljava/lang/Object;)Z", "parseObjectToBoolean", "defValue", "parseObjectWithDefaultValue", "(Ljava/lang/Object;Z)Z", "expiry", "isExpiredView", "isPulseNonOptimizedWidget", "isPulseOptimizationNotRequired", "type", "isWidgetWhitelistedForPulseCompliance", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "response", "isCacheResponse", "getSanitizedResponse", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;Z)Lnet/one97/storefront/modal/SanitizedResponseModel;", "Lnet/one97/storefront/utils/SFUtils$BannerOrientation;", "orientation", "Lnet/one97/storefront/utils/RecentsManager;", "recentManager", "previousResponse", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;ZLjava/lang/String;ILnet/one97/storefront/listeners/IGAEnableListener;Lnet/one97/storefront/utils/SFUtils$BannerOrientation;Lnet/one97/storefront/utils/RecentsManager;Lnet/one97/storefront/utils/RecoUtils;Lnet/one97/storefront/modal/SanitizedResponseModel;ZLnet/one97/storefront/client/VRequestModel;)Lnet/one97/storefront/modal/SanitizedResponseModel;", "", SFAsyncDataSourceManager.DESTINATION_VIEWS, "isSubView", "previousResponseSubViewMap", "copyDestinationField", "(Ljava/util/List;ZLjava/util/HashMap;Lnet/one97/storefront/modal/SanitizedResponseModel;Lnet/one97/storefront/view/viewmodel/HomeResponse;)V", "previousResponseMap", "isValidWidget", "(Ljava/util/List;Ljava/util/HashMap;Lnet/one97/storefront/modal/SanitizedResponseModel;Lnet/one97/storefront/view/viewmodel/HomeResponse;Z)Z", "newView", "config", Item.CTA_URL_TYPE_MAP, "setupCopyOver$storefront_release", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/Object;Ljava/util/HashMap;Lnet/one97/storefront/modal/SanitizedResponseModel;Lnet/one97/storefront/view/viewmodel/HomeResponse;)V", "setupCopyOver", "isValidSmartStatus2xn$storefront_release", "isValidSmartStatus2xn", "parentView", "subView", "validSubView", "Lnet/one97/storefront/network/SFCallbackListener;", "getStoreFrontReponse", "(Ljava/lang/String;Ljava/util/HashMap;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/storefront/network/SFCallbackListener;Ljava/lang/String;ILnet/one97/storefront/listeners/IGAEnableListener;Lnet/one97/storefront/client/SFInitEventModel;Lnet/one97/storefront/client/VRequestModel;)V", "(Ljava/lang/String;Ljava/util/HashMap;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/storefront/network/SFDataCallbackListener;Ljava/lang/String;ILnet/one97/storefront/listeners/IGAEnableListener;Lnet/one97/storefront/modal/SanitizedResponseModel;ZLnet/one97/storefront/utils/RecoUtils;Lnet/one97/storefront/client/SFInitEventModel;Lnet/one97/storefront/client/VRequestModel;)V", "forcedUIType", "getStoreFrontReponseInternal$storefront_release", "(Ljava/lang/String;Ljava/util/HashMap;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/storefront/network/SFDataCallbackListener;Ljava/lang/String;ILnet/one97/storefront/listeners/IGAEnableListener;Lkotlin/jvm/functions/Function0;ZLnet/one97/storefront/utils/RecoUtils;Ljava/lang/String;Lnet/one97/storefront/client/SFInitEventModel;Lnet/one97/storefront/client/VRequestModel;)V", "getStoreFrontReponseInternal", "getRefreshableResponse", "(Ljava/lang/String;Ljava/util/HashMap;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/storefront/network/SFCallbackListener;Ljava/lang/String;ILnet/one97/storefront/listeners/IGAEnableListener;)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "handleApiResponse$storefront_release", "(Lcom/paytm/network/model/IJRPaytmDataModel;Lnet/one97/storefront/network/SFDataCallbackListener;Ljava/lang/String;ILnet/one97/storefront/listeners/IGAEnableListener;Lkotlin/jvm/functions/Function0;ZLnet/one97/storefront/utils/RecoUtils;Lnet/one97/storefront/view/viewmodel/HomeResponse;Lnet/one97/storefront/client/VRequestModel;)V", "handleApiResponse", "clientHeader", "getRequestHeaders$storefront_release", "(Landroid/content/Context;Ljava/util/HashMap;)Ljava/util/HashMap;", "getRequestHeaders", "hostNameToBeReplaced", "replacingHostName", "gtmKeyInitial", "validateAndModifyUrlForHttp3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "isCallerVerticalHome", "isStoreFrontUrl", "uniqueOrderID", SFConstants.ACTION_REFRESH_HOME, "(Ljava/lang/String;)V", "getDefaultStorefrontUiType", "()Ljava/lang/String;", "obj", "filename", "writeObjectToDisk", "(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/String;)V", "readObjectFromDisk", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;", "deleteAllFilesInCacheDir", "(Landroid/content/Context;)V", "fireFilteredItemImpression", "(Ljava/util/ArrayList;)V", "customMessage", "customMessage1", "customMessage2", "eventDescription", "logInterstitialStateOnHawkeye", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "detail", "logEventToHawkeye", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;)V", "requestId", "itemId", "getDetails", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getCurrentTime", "logHomeHawkeyeLogging", "()Z", "sfPopupView", "getCustomTraceMap", "(Lnet/one97/storefront/modal/sfcommon/View;)Ljava/util/HashMap;", "Ljava/util/LinkedHashMap;", "Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", "Lkotlin/collections/LinkedHashMap;", "sfWidgets", "Lkotlin/Pair;", "Landroid/view/View;", "obstructionViewList", "setObstructionViewForTooltips", "(Ljava/util/LinkedHashMap;Ljava/util/ArrayList;)V", "eventAction", "reason", "fireCustomEventForSFPopup", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Ljava/lang/String;)V", "eventValue", "getCustomEventMapForPDSPopup", "(Ljava/lang/String;Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;", "itemTitle", "handleCommas", "(Ljava/lang/String;)Ljava/lang/String;", "programmaticItem", "mergeDisplayMetadata", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/Item;)V", "baseJson", "overrideJson", "mergeJsonObjects", "(Lnet/one97/storefront/modal/sfcommon/SFJsonObject;Lnet/one97/storefront/modal/sfcommon/SFJsonObject;)Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "Lnet/one97/storefront/utils/SFConstants$BANNER_CASE;", "checkBannerCase", "(Lnet/one97/storefront/modal/sfcommon/Item;)Lnet/one97/storefront/utils/SFConstants$BANNER_CASE;", "updateDeattachChildren", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Landroidx/fragment/app/FragmentActivity;", "activity", "run", "launchWhenResumed", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function0;)V", "isValidBottomNavData", "action", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "dx", "dy", "onScrolledListener", "Lkotlin/Function2;", "newState", "onScrollStateChangedListener", "setScrollObserverForImpression", "(Lnet/one97/storefront/widgets/callback/CustomAction;Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;)V", "", "values", "hash", "([Ljava/lang/Object;)I", "isImageDownloaded", "oldView", "viewId", "pos", "getViewId", "(JILjava/lang/String;)J", "getAsciiViewId", "(JLjava/lang/String;)J", "subtitle", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "getAsciiItemId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "getItem$storefront_release", "(Ljava/lang/String;Ljava/lang/String;)Lnet/one97/storefront/modal/sfcommon/Item;", "getItem", "list", "addSmartReminderIcons", "(Ljava/util/ArrayList;Lnet/one97/storefront/modal/sfcommon/View;)V", "shouldFireItemCreatedImpression", "widgetType", "isScroll4xnV2", "isScroll4xn", "widgets", "isStorefrontRefreshNeeded", "(Ljava/util/List;Ljava/util/List;)Z", "state", "imageDownloadStateToString", "(I)Ljava/lang/String;", "span", "setSpanInStateMap", "(Lnet/one97/storefront/modal/sfcommon/Item;I)Ljava/lang/Object;", "getSpanFromStateMap", "(Lnet/one97/storefront/modal/sfcommon/Item;)Ljava/lang/Object;", "isDarkModeEnabled", "getFilteredItemList", "viewList", "validateConfig", "(Ljava/util/List;)V", "isWidgetSupportedForUiType", "setUpCopyVideoStateOver", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/HashMap;)V", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "pulseComplianceList", "Ljava/util/HashSet;", "BannerOrientation", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFUtils {
    public static final int $stable;
    public static final SFUtils INSTANCE = new SFUtils();
    private static final HashSet<String> isPulseNonOptimizedWidget;
    private static final HashSet<String> isPulseOptimizationNotRequired;
    private static final HashSet<String> pulseComplianceList;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/storefront/utils/SFUtils$BannerOrientation;", "", "<init>", "(Ljava/lang/String;I)V", "HORIZONTAL", "VERTICAL", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum BannerOrientation {
        HORIZONTAL,
        VERTICAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<BannerOrientation> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFUtils$getDisplayName$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFUtils$getDisplayName$2", f = "SFUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super String>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Item $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Item item, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$item = item;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$item, this.$context, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x004f A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #0 {all -> 0x0047, blocks: (B:6:0x0031, B:8:0x0037, B:10:0x0042, B:13:0x004a, B:14:0x004f), top: B:23:0x0031 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Uri uriWithAppendedPath = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(this.$item.getmTitle()));
            ContentResolver contentResolver = this.$context.getContentResolver();
            Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
            Cursor cursorQuery = contentResolver.query(uriWithAppendedPath, null, null, null, null);
            Item item = this.$item;
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToNext();
                        int columnIndex = cursorQuery.getColumnIndex("display_name");
                        string = columnIndex >= 0 ? cursorQuery.getString(columnIndex) : item.getmTitle();
                    } else {
                        string = item.getmTitle();
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(cursorQuery, th2);
                        throw th3;
                    }
                }
            } else {
                string = item.getmTitle();
            }
            CloseableKt.closeFinally(cursorQuery, null);
            return string;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFUtils$getSmartReminderWithCategory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.utils.SFUtils", f = "SFUtils.kt", i = {0, 0}, l = {94}, m = "getSmartReminderWithCategory", n = {Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE, Item.CTA_URL_TYPE_MAP}, s = {"L$0", "L$1"})
    public static final class C27801 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C27801(Continuation<? super C27801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SFUtils.this.getSmartReminderWithCategory(null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFUtils$launchWhenResumed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.utils.SFUtils$launchWhenResumed$1", f = "SFUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27821 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $run;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27821(Function0<Unit> function0, Continuation<? super C27821> continuation) {
            super(2, continuation);
            this.$run = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27821(this.$run, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$run.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27821) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.SFUtils$setContactDisplayNameByNumber$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.utils.SFUtils", f = "SFUtils.kt", i = {0, 0}, l = {793}, m = "setContactDisplayNameByNumber", n = {TooltipItemAddressModel.TYPE_ITEM, "textView"}, s = {"L$0", "L$1"})
    public static final class C27831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C27831(Continuation<? super C27831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SFUtils.setContactDisplayNameByNumber(null, null, null, null, this);
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(ViewHolderFactory.TYPE_BANNER_2);
        hashSet.add(ViewHolderFactory.TYPE_BANNER_3);
        hashSet.add(ViewHolderFactory.TYPE_THIN_SMALL_BANNER);
        hashSet.add(ViewHolderFactory.TYPE_PORTRAIT_3XN);
        pulseComplianceList = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        hashSet2.add(ViewHolderFactory.TYPE_BANNER_2XN);
        hashSet2.add(ViewHolderFactory.TYPE_BANNER_3XN);
        hashSet2.add(ViewHolderFactory.TYPE_NATIVE_VIDEO_INLINE);
        hashSet2.add(ViewHolderFactory.TYPE_YOUTUBE_VIDEO_WIDGET);
        hashSet2.add(ViewHolderFactory.TYPE_SEARCH_WIDGET);
        hashSet2.add(ViewHolderFactory.THIN_SMALL_V2);
        hashSet2.add(ViewHolderFactory.TYPE_ACTON_WIDGET);
        isPulseNonOptimizedWidget = hashSet2;
        HashSet<String> hashSet3 = new HashSet<>();
        hashSet3.add(ViewHolderFactory.TYPE_H1_BANNER);
        hashSet3.add(ViewHolderFactory.TYPE_H1_FULL_BANNER);
        isPulseOptimizationNotRequired = hashSet3;
        $stable = 8;
    }

    private SFUtils() {
    }

    @JvmStatic
    public static final boolean areItemsSame(Item oldItem, Item newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return areUIComponentSame(oldItem, newItem) && isNoGAUpdate(oldItem, newItem) && INSTANCE.isImageDownloaded(oldItem, newItem);
    }

    @JvmStatic
    public static final boolean areItemsSame$storefront_release(View oldItem, View newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return areUIComponentSame$storefront_release(oldItem, newItem) && oldItem.getAdRequestId() != null && oldItem.getAdRequestId().equals(newItem.getAdRequestId()) && !oldItem.isCacheResponse();
    }

    @JvmStatic
    public static final boolean areUIComponentSame(Item oldItem, Item newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (oldItem == newItem) {
            return oldItem.isSameObjUpdated(newItem);
        }
        return oldItem.hashCode() == newItem.hashCode();
    }

    @JvmStatic
    public static final boolean areUIComponentSame$storefront_release(View oldItem, View newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return oldItem.getComputedHash() == newItem.getComputedHash();
    }

    @JvmStatic
    public static final boolean checkAddMoneyAnimationFlag(Item item) {
        String label;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getCta() != null && (label = item.getCta().getLabel()) != null && label.length() != 0) {
            Object obj = item.getStateMap().get(SFConstants.ADD_MONEY_ANIMATION);
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool != null ? bool.booleanValue() : false) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean checkLowBalanceAnimationFlag(Item item) {
        String itemSubtitle;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemSubtitle() != null && (itemSubtitle = item.getItemSubtitle()) != null && itemSubtitle.length() != 0) {
            Object obj = item.getStateMap().get(SFConstants.LOW_BALANCE_ANIMATION);
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool != null ? bool.booleanValue() : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void copyDestinationField$default(SFUtils sFUtils, List list, boolean z10, HashMap map, SanitizedResponseModel sanitizedResponseModel, HomeResponse homeResponse, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        sFUtils.copyDestinationField(list, z10, (i10 & 4) != 0 ? null : map, (i10 & 8) != 0 ? null : sanitizedResponseModel, (i10 & 16) != 0 ? null : homeResponse);
    }

    @JvmStatic
    public static final void fireConfigWidgetDeletedTracking(View view, String triggerReason) {
        Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
        SFAnalyticsHelper.INSTANCE.fireConfigWidgetDeletedTrackingImpl(view, triggerReason);
    }

    private final int getAscii(String title) {
        if (title != null) {
            byte[] bytes = title.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes != null) {
                int i10 = 0;
                for (byte b10 : bytes) {
                    i10 += b10;
                }
                return i10;
            }
        }
        return 0;
    }

    public static /* synthetic */ HashMap getCustomEventMapForPDSPopup$default(SFUtils sFUtils, String str, Item item, String str2, String str3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        return sFUtils.getCustomEventMapForPDSPopup(str, item, str2, str3);
    }

    public static /* synthetic */ String getDetails$default(SFUtils sFUtils, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return sFUtils.getDetails(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getDisplayName(Item item, Context context, kotlinx.coroutines.UjGBKKw ujGBKKw, Continuation<? super String> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, new AnonymousClass2(item, context, null), continuation);
    }

    @JvmStatic
    public static final int getImageDownloadState(Object value) {
        if (value instanceof Integer) {
            return ((Number) value).intValue();
        }
        return 1001;
    }

    @JvmStatic
    public static final String getRecoTitle(String name, String title) {
        if (name == null || name.length() == 0 || title == null || title.length() == 0) {
            if (name == null || name.length() == 0) {
                return (title == null || title.length() == 0) ? "" : title;
            }
            return name;
        }
        return name + " - " + title;
    }

    public static /* synthetic */ void getRefreshableResponse$default(SFUtils sFUtils, String str, HashMap map, CJRCommonNetworkCall.VerticalId verticalId, SFCallbackListener sFCallbackListener, String str2, int i10, IGAEnableListener iGAEnableListener, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        if ((i11 & 32) != 0) {
            i10 = 1004;
        }
        if ((i11 & 64) != 0) {
            iGAEnableListener = null;
        }
        sFUtils.getRefreshableResponse(str, map, verticalId, sFCallbackListener, str2, i10, iGAEnableListener);
    }

    public static /* synthetic */ SanitizedResponseModel getSanitizedResponse$default(SFUtils sFUtils, HomeResponse homeResponse, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return sFUtils.getSanitizedResponse(homeResponse, z10);
    }

    public static /* synthetic */ void getStoreFrontReponse$default(SFUtils sFUtils, String str, HashMap map, CJRCommonNetworkCall.VerticalId verticalId, SFCallbackListener sFCallbackListener, String str2, int i10, IGAEnableListener iGAEnableListener, SFInitEventModel sFInitEventModel, VRequestModel vRequestModel, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        if ((i11 & 32) != 0) {
            i10 = 1004;
        }
        if ((i11 & 64) != 0) {
            iGAEnableListener = null;
        }
        sFUtils.getStoreFrontReponse(str, map, verticalId, sFCallbackListener, str2, i10, iGAEnableListener, sFInitEventModel, vRequestModel);
    }

    private final void getStorefrontResponseNetwork(String url, HashMap<String, String> header, CJRCommonNetworkCall.VerticalId verticalId, SFDataCallbackListener listener, String verticalName, int clientType, IGAEnableListener gaEnableListener, Function0<SanitizedResponseModel> previousResponseModel, boolean isRefresh, RecoUtils recoUtils, SFInitEventModel sfInitEventModel, VRequestModel vRequestModel) {
        SFNetworkHelper.INSTANCE.fetchStorefrontResponse(url, header, verticalId, listener, verticalName, clientType, gaEnableListener, previousResponseModel, isRefresh, recoUtils, sfInitEventModel, vRequestModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getStorefrontResponseNetwork$default(SFUtils sFUtils, String str, HashMap map, CJRCommonNetworkCall.VerticalId verticalId, SFDataCallbackListener sFDataCallbackListener, String str2, int i10, IGAEnableListener iGAEnableListener, Function0 function0, boolean z10, RecoUtils recoUtils, SFInitEventModel sFInitEventModel, VRequestModel vRequestModel, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        if ((i11 & 32) != 0) {
            i10 = 1004;
        }
        if ((i11 & 64) != 0) {
            iGAEnableListener = null;
        }
        if ((i11 & 128) != 0) {
            function0 = null;
        }
        if ((i11 & 256) != 0) {
            z10 = false;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            recoUtils = new RecoUtils();
        }
        sFUtils.getStorefrontResponseNetwork(str, map, verticalId, sFDataCallbackListener, str2, i10, iGAEnableListener, function0, z10, recoUtils, sFInitEventModel, vRequestModel);
    }

    @JvmStatic
    public static final String getStorefrontUIType(CustomAction mCustomAction) {
        ISFContainerDataProvider isfContainerDataProvider;
        String storefrontUIType;
        if ((mCustomAction != null ? mCustomAction.getIsfContainerDataProvider() : null) != null && (isfContainerDataProvider = mCustomAction.getIsfContainerDataProvider()) != null && (storefrontUIType = isfContainerDataProvider.getStorefrontUIType()) != null) {
            String lowerCase = storefrontUIType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                return lowerCase;
            }
        }
        return "v1";
    }

    @JvmStatic
    public static final int getViewportPosition(Object value) {
        if (value instanceof Integer) {
            return ((Number) value).intValue();
        }
        return -1;
    }

    @JvmStatic
    public static final String getVpaFromMeta(SFJsonObject metaData) {
        return SFAnalyticsHelper.INSTANCE.getVpaFromMetaImpl(metaData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleApiResponse$storefront_release$default(SFUtils sFUtils, IJRPaytmDataModel iJRPaytmDataModel, SFDataCallbackListener sFDataCallbackListener, String str, int i10, IGAEnableListener iGAEnableListener, Function0 function0, boolean z10, RecoUtils recoUtils, HomeResponse homeResponse, VRequestModel vRequestModel, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            function0 = null;
        }
        if ((i11 & 64) != 0) {
            z10 = false;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            vRequestModel = null;
        }
        sFUtils.handleApiResponse$storefront_release(iJRPaytmDataModel, sFDataCallbackListener, str, i10, iGAEnableListener, function0, z10, recoUtils, homeResponse, vRequestModel);
    }

    @JvmStatic
    public static final void handleGAImpression(Item item, int position, IGAHandlerListener igaHandlerListener, String path) {
        SFAnalyticsHelper.INSTANCE.handleGAImpressionImpl(item, position, igaHandlerListener, path);
    }

    public static /* synthetic */ void handleGAImpression$default(Item item, int i10, IGAHandlerListener iGAHandlerListener, String str, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str = null;
        }
        handleGAImpression(item, i10, iGAHandlerListener, str);
    }

    @JvmStatic
    public static final boolean hasReccoCacheItems(List<? extends Item> items) {
        if (items != null) {
            List<? extends Item> list = items;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (isReccoCacheItem((Item) it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isDarkUIType(CustomAction mCustomAction) {
        ISFContainerDataProvider isfContainerDataProvider;
        if (mCustomAction != null ? CustomActionHelper.INSTANCE.isPaytmColorSupported(mCustomAction) : false) {
            if ((mCustomAction == null || (isfContainerDataProvider = mCustomAction.getIsfContainerDataProvider()) == null) ? false : isfContainerDataProvider.isPaytmDarkEnabled()) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isGainOrLoss(String string) {
        if (string != null) {
            return StringsKt.startsWith$default(string, ku.XbU7b.ANY_NON_NULL_MARKER, false, 2, (Object) null);
        }
        return false;
    }

    @JvmStatic
    public static final boolean isNoGAUpdate(Item oldItem, Item newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        String adRequestId = oldItem.getAdRequestId();
        return (adRequestId == null || !adRequestId.equals(newItem.getAdRequestId()) || oldItem.isCacheResponse()) ? false : true;
    }

    @JvmStatic
    public static final boolean isReccoCacheItem(Item item) {
        SFJsonObject customProperties;
        return INSTANCE.parseObject((item == null || (customProperties = item.getCustomProperties()) == null) ? null : customProperties.get(SFConstants.IS_CACHE));
    }

    @JvmStatic
    public static final boolean isReccoPresent(View view) {
        if ((view != null ? view.getItems() : null) != null && !view.getItems().isEmpty()) {
            List<Item> items = view.getItems();
            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
            Iterator<T> it2 = items.iterator();
            while (it2.hasNext()) {
                if (StringsKt.equals(SFConstants.RECCO_TYPE, ((Item) it2.next()).getItemType(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isReminderAnimationAllowed(View view) {
        return view != null && view.getPropertiesMap() != null && view.getPropertiesMap().containsKey(SFConstants.ALLOW_REMINDER) && INSTANCE.parseObject(view.getPropertiesMap().get(SFConstants.ALLOW_REMINDER)) && isReccoPresent(view);
    }

    public static /* synthetic */ boolean isValidWidget$default(SFUtils sFUtils, List list, HashMap map, SanitizedResponseModel sanitizedResponseModel, HomeResponse homeResponse, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        return sFUtils.isValidWidget(list, map, sanitizedResponseModel, homeResponse, z10);
    }

    public static /* synthetic */ void logInterstitialStateOnHawkeye$default(SFUtils sFUtils, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        sFUtils.logInterstitialStateOnHawkeye(str, str2, str3, str4);
    }

    public static /* synthetic */ void logPulseJourney$default(String str, Item item, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            item = null;
        }
        logPulseJourney(str, item);
    }

    public static /* synthetic */ boolean parseObjectWithDefaultValue$default(SFUtils sFUtils, Object obj, boolean z10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return sFUtils.parseObjectWithDefaultValue(obj, z10);
    }

    @JvmStatic
    public static final void sendCustomEventForCrash(HashMap<String, Object> hashMap) {
        SFAnalyticsHelper.INSTANCE.sendCustomEventForCrashImpl(hashMap);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @JvmStatic
    public static final Object setContactDisplayNameByNumber(Item item, Context context, TextView textView, kotlinx.coroutines.UjGBKKw ujGBKKw, Continuation<? super Unit> continuation) {
        C27831 c27831;
        Item item2;
        String str;
        TextView textView2;
        if (continuation instanceof C27831) {
            c27831 = (C27831) continuation;
            int i10 = c27831.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c27831.label = i10 - Integer.MIN_VALUE;
            } else {
                c27831 = new C27831(continuation);
            }
        } else {
            c27831 = new C27831(continuation);
        }
        Object obj = c27831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c27831.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                String str2 = item.getmName();
                SFUtils sFUtils = INSTANCE;
                c27831.L$0 = item;
                c27831.L$1 = textView;
                c27831.L$2 = textView;
                c27831.L$3 = str2;
                c27831.label = 1;
                Object displayName = sFUtils.getDisplayName(item, context, ujGBKKw, c27831);
                if (displayName == coroutine_suspended) {
                    return coroutine_suspended;
                }
                item2 = item;
                str = str2;
                obj = displayName;
                textView2 = textView;
            } catch (Exception unused) {
                textView.setText(getRecoTitle(item.getmName(), item.getmTitle()));
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c27831.L$3;
            textView = (TextView) c27831.L$2;
            textView2 = (TextView) c27831.L$1;
            item2 = (Item) c27831.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused2) {
                textView = textView2;
                item = item2;
                textView.setText(getRecoTitle(item.getmName(), item.getmTitle()));
            }
        }
        textView.setText(getRecoTitle(str, (String) obj));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object setContactDisplayNameByNumber$default(Item item, Context context, TextView textView, kotlinx.coroutines.UjGBKKw ujGBKKw, Continuation continuation, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            ujGBKKw = kotlinx.coroutines.Q5YIo.aXYSYCVY();
        }
        return setContactDisplayNameByNumber(item, context, textView, ujGBKKw, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setScrollObserverForImpression$default(SFUtils sFUtils, CustomAction customAction, RecyclerView recyclerView, Function3 function3, Function2 function2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function3 = null;
        }
        if ((i10 & 8) != 0) {
            function2 = null;
        }
        sFUtils.setScrollObserverForImpression(customAction, recyclerView, function3, function2);
    }

    @JvmStatic
    public static final boolean shouldAnimateLeftSideItem(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return !item.isCacheResponse() && Intrinsics.areEqual(item.getStateMap().get(SFConstants.SHOW_ANIMATION), Boolean.TRUE);
    }

    @JvmStatic
    public static final float toFloat(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return Float.parseFloat(value);
        } catch (Exception e10) {
            LogUtils.e("SFUtils", "Error parsing toFloat: " + value, e10);
            return 0.0f;
        }
    }

    @JvmStatic
    public static final long toLong(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return Long.parseLong(value);
        } catch (Exception e10) {
            LogUtils.e("SFUtils", "Error parsing toLong: " + value, e10);
            return 0L;
        }
    }

    public static /* synthetic */ String validateAndModifyUrlForHttp3$default(SFUtils sFUtils, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "storefront.paytm.com";
        }
        if ((i10 & 4) != 0) {
            str3 = "api.paytm.com/storefront";
        }
        if ((i10 & 8) != 0) {
            str4 = "sf";
        }
        return sFUtils.validateAndModifyUrlForHttp3(str, str2, str3, str4);
    }

    public final void addSmartReminderIcons(ArrayList<Item> list, View view) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(view, "view");
        List<Item> list2 = view.getmViewItems();
        if (list2 == null || list2.isEmpty() || !Intrinsics.areEqual(view.getViewItemsType(), ViewHolderFactory.SMART_REMINDER_ICON) || !Intrinsics.areEqual(view.getType(), ViewHolderFactory.TYPE_CAROUSEL_ICON_4X)) {
            return;
        }
        List<Item> list3 = view.getmViewItems();
        Intrinsics.checkNotNullExpressionValue(list3, "getmViewItems(...)");
        for (Item item : list3) {
            if (Intrinsics.areEqual(item.getItemType(), ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)) {
                list.add(item);
            }
        }
    }

    public final SFConstants.BANNER_CASE checkBannerCase(Item item) {
        SFConstants.BANNER_CASE banner_caseCheckBannerCaseImpl = SFAnalyticsHelper.INSTANCE.checkBannerCaseImpl(item);
        Objects.toString(banner_caseCheckBannerCaseImpl);
        return banner_caseCheckBannerCaseImpl;
    }

    public final void copyDestinationField(List<View> views, boolean isSubView, HashMap<Long, View> previousResponseSubViewMap, SanitizedResponseModel previousResponse, HomeResponse response) {
        Intrinsics.checkNotNullParameter(views, "views");
        SFSanitizationHelper.INSTANCE.copyDestinationFieldImpl(views, isSubView, previousResponseSubViewMap, previousResponse, response);
    }

    public final Object deleteAllCachedCTItems(Continuation<? super Unit> continuation) {
        Object objDeleteCTItems = SFArtifact.getInstance().getSfCacheManager().deleteCTItems(continuation);
        return objDeleteCTItems == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteCTItems : Unit.INSTANCE;
    }

    public final void deleteAllFilesInCacheDir(Context context) {
        SFDiskHelper.INSTANCE.deleteAllFilesInCacheDir(context);
    }

    public final Object deletePageCTItems(Long l10, Continuation<? super Unit> continuation) {
        Object objDeleteCTItemForPageId = SFArtifact.getInstance().getSfCacheManager().deleteCTItemForPageId(l10, continuation);
        return objDeleteCTItemForPageId == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteCTItemForPageId : Unit.INSTANCE;
    }

    public final void fireCustomEventForSFPopup(Item item, String eventAction, String reason) {
        SFAnalyticsHelper.INSTANCE.fireCustomEventForSFPopupImpl(item, eventAction, reason);
    }

    public final void fireFilteredItemImpression(ArrayList<Item> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        SFAnalyticsHelper.INSTANCE.fireFilteredItemImpressionImpl(items);
    }

    public final int getAsciiItemId(String title, String subtitle, String name, String url, String imageUrl) {
        return getAscii(title) + getAscii(subtitle) + getAscii(name) + getAscii(url) + getAscii(imageUrl);
    }

    public final long getAsciiViewId(long viewId, String title) {
        return viewId + ((long) getAscii(title));
    }

    public final String getCurrentTime() {
        return SFAnalyticsHelper.INSTANCE.getCurrentTimeImpl();
    }

    public final HashMap<String, Object> getCustomEventMapForPDSPopup(String viewType, Item item, String eventAction, String eventValue) {
        return SFAnalyticsHelper.INSTANCE.getCustomEventMapForPDSPopupImpl(viewType, item, eventAction, eventValue);
    }

    public final HashMap<String, Object> getCustomTraceMap(View sfPopupView) {
        return SFAnalyticsHelper.INSTANCE.getCustomTraceMapImpl(sfPopupView);
    }

    public final String getDefaultStorefrontUiType() {
        return "v1";
    }

    public final String getDetails(String detail, String requestId, String itemId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return SFAnalyticsHelper.INSTANCE.getDetailsImpl(detail, requestId, itemId);
    }

    public final void getFilteredItemList(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SFSanitizationHelper.INSTANCE.getFilteredItemListImpl$storefront_release(view);
    }

    public final Item getItem$storefront_release(String url, String urlType) {
        Item item = new Item();
        item.setmUrl(url);
        item.setUrlType(urlType);
        item.getStateMap().put(SFConstants.IMAGE_STATE, 1003);
        return item;
    }

    public final void getRefreshableResponse(String url, HashMap<String, String> header, CJRCommonNetworkCall.VerticalId verticalId, SFCallbackListener listener, String verticalName, int clientType, IGAEnableListener gaEnableListener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strAppendQueryParameter = UrlUtils.appendQueryParameter(url, Item.KEY_TAG, "refreshable");
        Intrinsics.checkNotNullExpressionValue(strAppendQueryParameter, "appendQueryParameter(...)");
        getStorefrontResponseNetwork$default(this, strAppendQueryParameter, header, verticalId, new SFDataCallbackListener() { // from class: net.one97.storefront.utils.SFUtils.getRefreshableResponse.1
            {
                super(this.$listener);
            }

            @Override // net.one97.storefront.network.SFDataCallbackListener
            public void onSuccess(Pair<? extends HomeResponse, SanitizedResponseModel> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.$listener.onSuccess(data.getSecond());
            }
        }, verticalName, clientType, gaEnableListener, null, true, null, null, null, 640, null);
    }

    public final HashMap<String, String> getRequestHeaders$storefront_release(Context context, HashMap<String, String> clientHeader) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientHeader, "clientHeader");
        return SFNetworkHelper.INSTANCE.getRequestHeadersImpl(context, clientHeader);
    }

    @Deprecated(message = "Please start using SFInterface.getSanitizedResponse")
    public final SanitizedResponseModel getSanitizedResponse(HomeResponse response, boolean isCacheResponse) {
        Intrinsics.checkNotNullParameter(response, "response");
        return getSanitizedResponse$default(this, response, isCacheResponse, null, 1004, null, null, null, null, null, false, null, 2016, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSmartReminderWithCategory(String str, Continuation<? super ArrayList<Item>> continuation) {
        C27801 c27801;
        HashMap map;
        Object cTItemList;
        Exception e10;
        HashMap map2;
        ArrayList<Item> arrayList;
        if (continuation instanceof C27801) {
            c27801 = (C27801) continuation;
            int i10 = c27801.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c27801.label = i10 - Integer.MIN_VALUE;
            } else {
                c27801 = new C27801(continuation);
            }
        } else {
            c27801 = new C27801(continuation);
        }
        Object obj = c27801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c27801.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            map = new HashMap();
            try {
                SFCacheManager sfCacheManager = SFArtifact.getInstance().getSfCacheManager();
                c27801.L$0 = str;
                c27801.L$1 = map;
                c27801.label = 1;
                cTItemList = sfCacheManager.getCTItemList(c27801);
                if (cTItemList == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e11) {
                HashMap map3 = map;
                e10 = e11;
                map2 = map3;
                LogUtils.e("SFUtils", "Exception while fetching reminders " + e10);
                map = map2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map2 = (HashMap) c27801.L$1;
            String str2 = (String) c27801.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                map = map2;
                str = str2;
                cTItemList = obj;
            } catch (Exception e12) {
                e10 = e12;
                LogUtils.e("SFUtils", "Exception while fetching reminders " + e10);
                map = map2;
            }
        }
        for (CTItem cTItem : (Iterable) cTItemList) {
            if (cTItem.getItems() instanceof ArrayList) {
                RecoUtils recoUtils = new RecoUtils();
                List<Item> items = cTItem.getItems();
                Intrinsics.checkNotNull(items, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
                arrayList = RecoUtils.getFilteredItemList$default(recoUtils, (ArrayList) items, false, 2, null);
            } else {
                arrayList = new ArrayList();
            }
            if (str != null) {
                for (Item item : arrayList) {
                    String filter = item.getFilter();
                    if (filter != null && filter.equals(str)) {
                        map.put(RecoUtilsKt.uniqueId(item), item);
                    }
                }
            } else {
                for (Item item2 : arrayList) {
                    map.put(RecoUtilsKt.uniqueId(item2), item2);
                }
            }
        }
        return new ArrayList(map.values());
    }

    public final Object getSpanFromStateMap(Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        return item.getStateMap().get(SFConstants.SPAN_SIZE);
    }

    public final void getStoreFrontReponse(String url, HashMap<String, String> header, CJRCommonNetworkCall.VerticalId verticalId, SFCallbackListener listener, String verticalName, int clientType, IGAEnableListener gaEnableListener, SFInitEventModel sfInitEventModel, VRequestModel vRequestModel) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        getStorefrontResponseNetwork$default(this, url, header, verticalId, new SFDataCallbackListener() { // from class: net.one97.storefront.utils.SFUtils.getStoreFrontReponse.1
            {
                super(this.$listener);
            }

            @Override // net.one97.storefront.network.SFDataCallbackListener
            public void onSuccess(Pair<? extends HomeResponse, SanitizedResponseModel> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.$listener.onSuccess(data.getSecond());
            }
        }, verticalName, clientType, gaEnableListener, null, false, null, sfInitEventModel, vRequestModel, 896, null);
    }

    public final void getStoreFrontReponseInternal$storefront_release(String url, HashMap<String, String> header, CJRCommonNetworkCall.VerticalId verticalId, SFDataCallbackListener listener, String verticalName, int clientType, IGAEnableListener gaEnableListener, Function0<SanitizedResponseModel> previousResponseModel, boolean isRefresh, RecoUtils recoUtils, String forcedUIType, SFInitEventModel sfInitEventModel, VRequestModel vRequestModel) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(recoUtils, "recoUtils");
        getStorefrontResponseNetwork(url, header, verticalId, listener, verticalName, clientType, gaEnableListener, previousResponseModel, isRefresh, recoUtils, sfInitEventModel, vRequestModel);
    }

    public final long getViewId(long viewId, int pos, String title) {
        long j10 = viewId + ((long) pos);
        if (title != null) {
            char[] charArray = title.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            if (charArray != null) {
                for (char c10 : charArray) {
                    j10 += (long) c10;
                }
            }
        }
        return j10;
    }

    public final void handleApiResponse$storefront_release(IJRPaytmDataModel model, SFDataCallbackListener listener, String verticalName, int clientType, IGAEnableListener gaEnableListener, Function0<SanitizedResponseModel> previousResponseModel, boolean isRefresh, RecoUtils recoUtils, HomeResponse response, VRequestModel vRequestModel) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(recoUtils, "recoUtils");
        SFNetworkHelper.INSTANCE.handleApiResponseImpl(model, listener, verticalName, clientType, gaEnableListener, previousResponseModel, isRefresh, recoUtils, response, vRequestModel);
    }

    public final String handleCommas(String itemTitle) {
        return SFAnalyticsHelper.INSTANCE.handleCommasImpl(itemTitle);
    }

    public final int hash(Object... values) {
        Intrinsics.checkNotNullParameter(values, "values");
        return Arrays.hashCode(values);
    }

    public final String imageDownloadStateToString(int state) {
        if (state == 1001) {
            return "pending";
        }
        if (state != 1003) {
            return state != 1004 ? SDKConstants.UNKNOWN : "failed";
        }
        return "success";
    }

    public final boolean isCallerVerticalHome(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return SFNetworkHelper.INSTANCE.isCallerVerticalHomeImpl(url);
    }

    public final boolean isDarkModeEnabled(Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        Object obj = item.getStateMap().get(SFConstants.SF_META_DETAILS);
        MetaDetails metaDetails = obj instanceof MetaDetails ? (MetaDetails) obj : null;
        return metaDetails != null && metaDetails.getDarkModeEnabled();
    }

    public final boolean isExpiredView(String expiry) {
        return (expiry == null || expiry.length() == 0 || TimerUtils.INSTANCE.getTimeDifference(expiry) > 0) ? false : true;
    }

    public final boolean isGif(ffhdx.Lx1jI drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        return drawable.osx7Pl0E() > 1;
    }

    public final boolean isHeader4xnSubViewValid(View view) {
        List<Item> items;
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList<View> subViews = view.getSubViews();
        if (subViews != null) {
            for (View view2 : subViews) {
                if (StringsKt.equals(SFConstants.HEADER_4XN, view2.getType(), false) && (items = view2.getItems()) != null && !items.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isHighPriorityItem(Item item) {
        SFJsonObject customProperties;
        return parseObject((item == null || (customProperties = item.getCustomProperties()) == null) ? null : customProperties.get("isHaptic"));
    }

    public final boolean isImageDownloaded(Item oldItem, Item newItem) {
        HashMap<Object, Object> stateMap;
        HashMap<Object, Object> stateMap2;
        HashMap<Object, Object> stateMap3;
        Object obj = 1004;
        Object obj2 = (oldItem == null || (stateMap3 = oldItem.getStateMap()) == null || !stateMap3.containsKey(SFConstants.IMAGE_STATE)) ? obj : oldItem.getStateMap().get(SFConstants.IMAGE_STATE);
        if (newItem != null && (stateMap2 = newItem.getStateMap()) != null && stateMap2.containsKey(SFConstants.IMAGE_STATE)) {
            obj = newItem.getStateMap().get(SFConstants.IMAGE_STATE);
        }
        if (Intrinsics.areEqual(obj2, obj)) {
            return Intrinsics.areEqual(obj, (Object) 1003);
        }
        if (newItem != null && (stateMap = newItem.getStateMap()) != null) {
            stateMap.put(SFConstants.IMAGE_STATE, obj2);
        }
        return Intrinsics.areEqual(obj2, (Object) 1003);
    }

    public final boolean isPulseNonOptimizedWidget(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return isPulseNonOptimizedWidget.contains(item.getParentType());
    }

    public final boolean isPulseOptimizationNotRequired(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return isPulseOptimizationNotRequired.contains(item.getParentType());
    }

    public final boolean isReminderFamilyViewType(int viewType) {
        Iterator<String> it2 = RecoUtils.INSTANCE.reminderWidgetView$storefront_release().iterator();
        while (it2.hasNext()) {
            if (viewType == ViewHolderFactory.parseViewType(it2.next())) {
                return true;
            }
        }
        return false;
    }

    public final boolean isScroll4xn(int widgetType) {
        return widgetType == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN);
    }

    public final boolean isScroll4xnV2(int widgetType) {
        return widgetType == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN_V2);
    }

    public final boolean isStoreFrontUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return SFNetworkHelper.INSTANCE.isStoreFrontUrlImpl(url);
    }

    public final boolean isStorefrontRefreshNeeded(List<String> list, List<? extends View> widgets) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!(widgets instanceof SmartArrayList)) {
            return false;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            if (((SmartArrayList) widgets).getRefreshTags().containsKey((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00b4  */
    public final boolean isValidBottomNavData(View view) {
        List<Item> items;
        String str;
        String mUrl;
        String urlType;
        String str2;
        String str3;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        List<Item> items2 = view.getItems();
        boolean z10 = false;
        int size = items2 != null ? items2.size() : 0;
        if (size == 0) {
            z10 = true;
        } else if (3 <= size && size <= Integer.MAX_VALUE && (items = view.getItems()) != null) {
            List<Item> list = items;
            if ((list instanceof Collection) && list.isEmpty()) {
                obj = view.getPropertiesMap().get("theme");
                if (obj == null) {
                    z10 = true;
                } else {
                    z10 = true;
                }
            } else {
                for (Item item : list) {
                    if (item == null || (str = item.getmName()) == null || str.length() <= 0 || item == null || (mUrl = item.getMUrl()) == null || mUrl.length() <= 0 || item == null || (urlType = item.getUrlType()) == null || urlType.length() <= 0 || item == null || (str2 = item.getmImageUrl()) == null || str2.length() <= 0 || item == null || (str3 = item.getmAltImageUrl()) == null || str3.length() <= 0) {
                    }
                }
                obj = view.getPropertiesMap().get("theme");
                if ((obj == null && obj.equals(SFConstants.UI_TYPE_DARK)) || ((obj2 = view.getPropertiesMap().get("theme")) != null && obj2.equals("light"))) {
                    z10 = true;
                }
            }
        }
        Objects.toString(view.getPropertiesMap().get("theme"));
        return z10;
    }

    public final boolean isValidSmartStatus2xn$storefront_release(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return SFSanitizationHelper.INSTANCE.isValidSmartStatus2xnImpl(view);
    }

    public final boolean isValidWidget(List<View> views, HashMap<Long, View> previousResponseMap, SanitizedResponseModel previousResponse, HomeResponse response, boolean isCacheResponse) {
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(previousResponseMap, "previousResponseMap");
        Intrinsics.checkNotNullParameter(response, "response");
        return SFSanitizationHelper.INSTANCE.isValidWidgetImpl(views, previousResponseMap, previousResponse, response, isCacheResponse);
    }

    public final boolean isWidgetSupportedForUiType(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return SFSanitizationHelper.INSTANCE.isWidgetSupportedForUiType$storefront_release(view);
    }

    public final boolean isWidgetWhitelistedForPulseCompliance(String type) {
        return CollectionsKt.contains(pulseComplianceList, type);
    }

    public final void launchWhenResumed(FragmentActivity activity, Function0<Unit> run) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(run, "run");
        androidx.lifecycle.IMpOqqn.eszJ2B0a(activity).eLbhX59K(new C27821(run, null));
    }

    public final void logEventToHawkeye(Item item, String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        SFAnalyticsHelper.INSTANCE.logEventToHawkeyeImpl(item, detail);
    }

    public final boolean logHomeHawkeyeLogging() {
        return SFAnalyticsHelper.INSTANCE.getHomeHawkeyeLogging();
    }

    public final void logInterstitialStateOnHawkeye(String customMessage, String customMessage1, String customMessage2, String eventDescription) {
        SFAnalyticsHelper.INSTANCE.logInterstitialStateOnHawkeyeImpl(customMessage, customMessage1, customMessage2, eventDescription);
    }

    public final void mergeDisplayMetadata(Item item, Item programmaticItem) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(programmaticItem, "programmaticItem");
        SFAnalyticsHelper.INSTANCE.mergeDisplayMetadataImpl(item, programmaticItem);
    }

    public final SFJsonObject mergeJsonObjects(SFJsonObject baseJson, SFJsonObject overrideJson) {
        Intrinsics.checkNotNullParameter(baseJson, "baseJson");
        Intrinsics.checkNotNullParameter(overrideJson, "overrideJson");
        return SFAnalyticsHelper.INSTANCE.mergeJsonObjectsImpl(baseJson, overrideJson);
    }

    public final boolean parseObject(Object model) {
        if (model instanceof Boolean) {
            return ((Boolean) model).booleanValue();
        }
        if (model instanceof Double) {
            return Intrinsics.areEqual((Double) model, 1.0d);
        }
        if (model instanceof Integer) {
            return Intrinsics.areEqual(model, (Object) 1);
        }
        if (model instanceof String) {
            return (Intrinsics.areEqual(model, "1") || Intrinsics.areEqual(model, "0")) ? Intrinsics.areEqual(model, "1") : StringsKt.equals((String) model, "true", true);
        }
        return false;
    }

    public final boolean parseObjectToBoolean(Object model) {
        if (model instanceof Boolean) {
            return ((Boolean) model).booleanValue();
        }
        if (model instanceof Double) {
            return ((Number) model).doubleValue() > 0.0d;
        }
        if (model instanceof Integer) {
            return ((Number) model).intValue() > 0;
        }
        if (!(model instanceof String)) {
            return false;
        }
        try {
            return Integer.parseInt((String) model) > 0;
        } catch (Exception e10) {
            e10.getMessage();
            return StringsKt.equals((String) model, "true", true);
        }
    }

    public final boolean parseObjectWithDefaultValue(Object model, boolean defValue) {
        if (model instanceof Boolean) {
            return ((Boolean) model).booleanValue();
        }
        if (model instanceof Double) {
            return Intrinsics.areEqual((Double) model, 1.0d);
        }
        if (model instanceof Integer) {
            return Intrinsics.areEqual(model, (Object) 1);
        }
        if (!(model instanceof String)) {
            return defValue;
        }
        if (Intrinsics.areEqual(model, "1") || Intrinsics.areEqual(model, "0")) {
            return Intrinsics.areEqual(model, "1");
        }
        return ((CharSequence) model).length() == 0 ? defValue : StringsKt.equals((String) model, "true", true);
    }

    public final Object readObjectFromDisk(Context context, String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        return SFDiskHelper.INSTANCE.readObjectFromDisk(context, filename);
    }

    public final void refreshHome(String uniqueOrderID) {
        Intrinsics.checkNotNullParameter(uniqueOrderID, "uniqueOrderID");
        SFInterface.INSTANCE.log("In SFutils calling HomeUtils.setForceRefreshLiveData(" + uniqueOrderID + ")");
        HomeUtils.INSTANCE.setForceRefreshLiveData(uniqueOrderID);
    }

    public final Item setExpIds(Item item, View view) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getPageExp() != null) {
            item.setPageExp(view.getPageExp());
        }
        if (view.getViewExp() != null) {
            item.setViewExp(view.getViewExp());
        }
        return item;
    }

    public final void setObstructionViewForTooltips(LinkedHashMap<Integer, IWidgetProvider> sfWidgets, ArrayList<Pair<Integer, android.view.View>> obstructionViewList) {
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        SFAnalyticsHelper.INSTANCE.setObstructionViewForTooltipsImpl(sfWidgets, obstructionViewList);
    }

    public final void setScrollObserverForImpression(CustomAction action, RecyclerView recyclerView, final Function3<? super RecyclerView, ? super Integer, ? super Integer, Unit> onScrolledListener, final Function2<? super RecyclerView, ? super Integer, Unit> onScrollStateChangedListener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final SFRVObserver hostRVObserver = CustomActionHelper.INSTANCE.getHostRVObserver(action);
        recyclerView.addOnScrollListener(new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.utils.SFUtils.setScrollObserverForImpression.1
            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                RecyclerView.AXWzg4r scrollListener;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, newState);
                SFRVObserver sFRVObserver = hostRVObserver;
                if (sFRVObserver != null && (scrollListener = sFRVObserver.getScrollListener()) != null) {
                    scrollListener.onScrollStateChanged(recyclerView2, newState);
                }
                Function2<RecyclerView, Integer, Unit> function2 = onScrollStateChangedListener;
                if (function2 != null) {
                    function2.invoke(recyclerView2, Integer.valueOf(newState));
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                RecyclerView.AXWzg4r scrollListener;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                SFRVObserver sFRVObserver = hostRVObserver;
                if (sFRVObserver != null && (scrollListener = sFRVObserver.getScrollListener()) != null) {
                    scrollListener.onScrolled(recyclerView2, dx, dy);
                }
                Function3<RecyclerView, Integer, Integer, Unit> function3 = onScrolledListener;
                if (function3 != null) {
                    function3.invoke(recyclerView2, Integer.valueOf(dx), Integer.valueOf(dy));
                }
            }
        });
    }

    public final Object setSpanInStateMap(Item item, int i10) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        return item.getStateMap().put(SFConstants.SPAN_SIZE, Integer.valueOf(i10));
    }

    public final void setUpCopyVideoStateOver(View view, HashMap<Long, View> map) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(map, "map");
        SFSanitizationHelper.INSTANCE.setUpCopyVideoStateOver$storefront_release(view, map);
    }

    public final void setupCopyOver$storefront_release(View newView, Object config, HashMap<Long, View> map, SanitizedResponseModel previousResponse, HomeResponse response) {
        Intrinsics.checkNotNullParameter(newView, "newView");
        Intrinsics.checkNotNullParameter(config, "config");
        SFSanitizationHelper.INSTANCE.setupCopyOverImpl(newView, config, map, previousResponse, response);
    }

    public final boolean shouldFireItemCreatedImpression(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ViewHolderFactory.isReminderFamilyType(type);
    }

    public final void updateDeattachChildren(View view) {
        List<Item> items;
        if (view == null || (items = view.getItems()) == null) {
            return;
        }
        for (Item item : items) {
            logPulseJourney("De-attaching for item", item);
            if (item != null) {
                item.setViewPortPosition(-1);
            }
        }
    }

    public final boolean validSubView(View parentView, View subView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(subView, "subView");
        return SFSanitizationHelper.INSTANCE.validSubViewImpl(parentView, subView);
    }

    public final String validateAndModifyUrlForHttp3(String url, String hostNameToBeReplaced, String replacingHostName, String gtmKeyInitial) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(hostNameToBeReplaced, "hostNameToBeReplaced");
        Intrinsics.checkNotNullParameter(replacingHostName, "replacingHostName");
        Intrinsics.checkNotNullParameter(gtmKeyInitial, "gtmKeyInitial");
        return SFNetworkHelper.INSTANCE.validateAndModifyUrlForHttp3Impl(url, hostNameToBeReplaced, replacingHostName, gtmKeyInitial);
    }

    public final void validateConfig(List<? extends View> viewList) {
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        SFSanitizationHelper.INSTANCE.validateConfig$storefront_release(viewList);
    }

    public final void writeObjectToDisk(Context context, Object obj, String filename) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(filename, "filename");
        SFDiskHelper.INSTANCE.writeObjectToDisk(context, obj, filename);
    }

    public static /* synthetic */ SanitizedResponseModel getSanitizedResponse$default(SFUtils sFUtils, HomeResponse homeResponse, boolean z10, String str, int i10, IGAEnableListener iGAEnableListener, BannerOrientation bannerOrientation, RecentsManager recentsManager, RecoUtils recoUtils, SanitizedResponseModel sanitizedResponseModel, boolean z11, VRequestModel vRequestModel, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            i10 = 1004;
        }
        if ((i11 & 16) != 0) {
            iGAEnableListener = null;
        }
        if ((i11 & 32) != 0) {
            bannerOrientation = BannerOrientation.HORIZONTAL;
        }
        if ((i11 & 64) != 0) {
            recentsManager = RecentsManager.INSTANCE;
        }
        if ((i11 & 128) != 0) {
            recoUtils = new RecoUtils();
        }
        if ((i11 & 256) != 0) {
            sanitizedResponseModel = null;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            z11 = false;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            vRequestModel = null;
        }
        return sFUtils.getSanitizedResponse(homeResponse, z10, str, i10, iGAEnableListener, bannerOrientation, recentsManager, recoUtils, sanitizedResponseModel, z11, vRequestModel);
    }

    public static /* synthetic */ void getStoreFrontReponse$default(SFUtils sFUtils, String str, HashMap map, CJRCommonNetworkCall.VerticalId verticalId, SFDataCallbackListener sFDataCallbackListener, String str2, int i10, IGAEnableListener iGAEnableListener, SanitizedResponseModel sanitizedResponseModel, boolean z10, RecoUtils recoUtils, SFInitEventModel sFInitEventModel, VRequestModel vRequestModel, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        if ((i11 & 32) != 0) {
            i10 = 1004;
        }
        if ((i11 & 64) != 0) {
            iGAEnableListener = null;
        }
        if ((i11 & 128) != 0) {
            sanitizedResponseModel = null;
        }
        if ((i11 & 256) != 0) {
            z10 = false;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            recoUtils = new RecoUtils();
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            sFInitEventModel = null;
        }
        if ((i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            vRequestModel = null;
        }
        sFUtils.getStoreFrontReponse(str, map, verticalId, sFDataCallbackListener, str2, i10, iGAEnableListener, sanitizedResponseModel, z10, recoUtils, sFInitEventModel, vRequestModel);
    }

    public final SanitizedResponseModel getSanitizedResponse(HomeResponse response, boolean isCacheResponse, String verticalName, int clientType, IGAEnableListener gaEnableListener, BannerOrientation orientation, RecentsManager recentManager, RecoUtils recoUtils, SanitizedResponseModel previousResponse, boolean isRefresh, VRequestModel vRequestModel) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(recentManager, "recentManager");
        Intrinsics.checkNotNullParameter(recoUtils, "recoUtils");
        return SFSanitizationHelper.INSTANCE.sanitize(response, isCacheResponse, verticalName, clientType, gaEnableListener, orientation, recentManager, recoUtils, previousResponse, isRefresh, vRequestModel);
    }

    public final void getStoreFrontReponse(String url, HashMap<String, String> header, CJRCommonNetworkCall.VerticalId verticalId, SFDataCallbackListener listener, String verticalName, int clientType, IGAEnableListener gaEnableListener, final SanitizedResponseModel previousResponseModel, boolean isRefresh, RecoUtils recoUtils, SFInitEventModel sfInitEventModel, VRequestModel vRequestModel) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(recoUtils, "recoUtils");
        getStorefrontResponseNetwork(url, header, verticalId, listener, verticalName, clientType, gaEnableListener, new Function0() { // from class: net.one97.storefront.utils.BcXKTU
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFUtils.getStoreFrontReponse$lambda$8(previousResponseModel);
            }
        }, isRefresh, recoUtils, sfInitEventModel, vRequestModel);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    public final boolean isImageDownloaded(View oldView, View newView) {
        Intrinsics.checkNotNullParameter(oldView, "oldView");
        Intrinsics.checkNotNullParameter(newView, "newView");
        List<Item> items = oldView.getItems();
        int size = items != null ? items.size() : 0;
        List<Item> items2 = newView.getItems();
        if ((items2 != null ? items2.size() : 0) != size || size < 0) {
            return true;
        }
        int i10 = 0;
        boolean z10 = true;
        while (true) {
            if (z10) {
                List<Item> items3 = oldView.getItems();
                Intrinsics.checkNotNullExpressionValue(items3, "getItems(...)");
                Item item = (Item) CollectionsKt.getOrNull(items3, i10);
                List<Item> items4 = newView.getItems();
                Intrinsics.checkNotNullExpressionValue(items4, "getItems(...)");
                if (isImageDownloaded(item, (Item) CollectionsKt.getOrNull(items4, i10))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (i10 == size) {
                return z10;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SanitizedResponseModel getStoreFrontReponse$lambda$8(SanitizedResponseModel sanitizedResponseModel) {
        return sanitizedResponseModel;
    }

    @JvmStatic
    public static final void logPulseJourney(String string, Item item) {
    }
}
