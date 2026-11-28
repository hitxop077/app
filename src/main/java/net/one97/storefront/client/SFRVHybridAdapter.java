package net.one97.storefront.client;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.Gyx10a;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.GMtmhHQ;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.client.internal.AdapterUpdatePriority;
import net.one97.storefront.client.internal.GlobalCustomWidgetRegistry;
import net.one97.storefront.client.internal.SFAdapterManager;
import net.one97.storefront.client.internal.SfDiffCallback;
import net.one97.storefront.client.internal.Task;
import net.one97.storefront.client.internal.jankstats.VHDetailModel;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.threading.WorkExecutorImpl;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.view.viewholder.interfaces.ISFVHMetaCallbackListener;
import net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.callback.SFListener;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import p012a8.QSF.unxpZGuGQEiNMG;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u0000 ¬\u0001*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00052\u00020\u0006:\u0002¬\u0001B\u0017\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020\u001a*\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u00028\u00002\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u001aH\u0016¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020\r2\u0006\u00103\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b4\u00105J-\u00104\u001a\u00020\r2\u0006\u00103\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000406H\u0016¢\u0006\u0004\b4\u00108J-\u00109\u001a\u00020\r2\u0006\u00103\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000406H\u0004¢\u0006\u0004\b9\u00108J'\u0010:\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b:\u0010\u0019J3\u0010:\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b:\u0010<J)\u0010?\u001a\u00020\r2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001062\b\u0010>\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b?\u0010\u0019J\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000406H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\r2\u0006\u00103\u001a\u00028\u0000H\u0016¢\u0006\u0004\bB\u0010CJ!\u0010B\u001a\u00020\r2\u0006\u00103\u001a\u00028\u00002\b\u0010D\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bB\u0010EJ!\u0010F\u001a\u00020\r2\u0006\u00103\u001a\u00028\u00002\b\u0010D\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bF\u0010EJ\u0017\u0010F\u001a\u00020\r2\u0006\u00103\u001a\u00028\u0000H\u0016¢\u0006\u0004\bF\u0010CJ\u0017\u0010G\u001a\u00020\r2\u0006\u00103\u001a\u00028\u0000H\u0016¢\u0006\u0004\bG\u0010CJ\u0017\u0010J\u001a\u00020\r2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\r2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bL\u0010KJ\u0011\u0010M\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bM\u0010NJ\u0015\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000406H\u0016¢\u0006\u0004\bO\u0010AJ\u000f\u0010P\u001a\u00020\rH\u0016¢\u0006\u0004\bP\u0010%J\u0017\u0010R\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u001aH\u0017¢\u0006\u0004\bR\u0010\u001dJ!\u0010S\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u001a2\b\u0010D\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u001aH\u0016¢\u0006\u0004\bU\u0010\u001dJ%\u0010X\u001a\u00020\r2\u0006\u0010V\u001a\u00020\u001a2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020&0\u0012H\u0016¢\u0006\u0004\bX\u0010YJ%\u0010\\\u001a\u00020\r2\u0006\u0010Z\u001a\u00020\u00042\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0016¢\u0006\u0004\b\\\u0010]J/\u0010\\\u001a\u00020\r2\u0006\u0010Z\u001a\u00020\u00042\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\\\u0010^J\r\u0010_\u001a\u00020\r¢\u0006\u0004\b_\u0010%J\u001f\u0010`\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b`\u0010aJ\u001f\u0010b\u001a\u00028\u00002\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u001aH&¢\u0006\u0004\bb\u00102J\u0017\u00109\u001a\u00020\r2\u0006\u00103\u001a\u00028\u0000H&¢\u0006\u0004\b9\u0010CJ\u001f\u0010_\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00103\u001a\u00028\u0000H\u0016¢\u0006\u0004\b_\u0010cJ%\u0010h\u001a\u00020\r2\u0006\u0010e\u001a\u00020d2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\r0fH\u0016¢\u0006\u0004\bh\u0010iJ\u0015\u0010l\u001a\u00020\r2\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bl\u0010mJ!\u0010\u0011\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010#J\u000f\u0010o\u001a\u00020\rH\u0000¢\u0006\u0004\bn\u0010%J\u000f\u0010q\u001a\u00020\rH\u0000¢\u0006\u0004\bp\u0010%J\u0015\u0010t\u001a\b\u0012\u0004\u0012\u00020r06H\u0000¢\u0006\u0004\bs\u0010AJ#\u0010x\u001a\u00020\r2\u0014\u0010w\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010v0u¢\u0006\u0004\bx\u0010yR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010zR5\u0010}\u001a\u0012\u0012\u0004\u0012\u00020\u00040{j\b\u0012\u0004\u0012\u00020\u0004`|8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001f\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\r0f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R(\u0010\u0088\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0005\b\u008c\u0001\u0010\u001dRI\u0010\u008e\u0001\u001a#\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010v0uj\u0011\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010v`\u008d\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0005\b\u0092\u0001\u0010yR7\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00012\t\u0010k\u001a\u0005\u0018\u00010\u0093\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R,\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R\u0019\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bI\u0010¡\u0001R,\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R!\u0010©\u0001\u001a\b\u0012\u0004\u0012\u00020r068\u0006¢\u0006\u000f\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0005\b«\u0001\u0010A¨\u0006\u00ad\u0001"}, d2 = {"Lnet/one97/storefront/client/SFRVHybridAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "V", "Landroidx/recyclerview/widget/Gyx10a;", "", "Lnet/one97/storefront/widgets/callback/SFListener;", "Lnet/one97/storefront/client/internal/SFAdapterManager$TaskCallback;", "Landroidx/recyclerview/widget/JQAVH$XbU7b;", "diffcallback", "<init>", "(Landroidx/recyclerview/widget/JQAVH$XbU7b;)V", "", "msg", "", "logGCW", "(Ljava/lang/String;)V", "s", "logD", "", "data", "fireItemCreatedImpression", "(Ljava/util/List;)V", "Ljava/lang/Runnable;", "callback", "updateAdapterInternal", "(Ljava/util/List;Ljava/lang/Runnable;)V", "", "position", "removeItem", "(I)V", "removeItemInternal", "getModel", "(I)Ljava/lang/Object;", Item.KEY_TAG, "loge", "(Ljava/lang/String;Ljava/lang/String;)V", "invokeAdapterQueue", "()V", "Lnet/one97/storefront/modal/sfcommon/View;", "getGlobalWidgetType", "(Lnet/one97/storefront/modal/sfcommon/View;)I", "getItemViewType", "(I)I", "type", "getCustomViewItemType", "(Ljava/lang/String;I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;ILjava/util/List;)V", "bindViewHolderFromVertical", "updateAdapter", "preRunningCallback", "(Ljava/util/List;Ljava/lang/Runnable;Ljava/lang/Runnable;)V", "list", "commitCallback", "submitList", "getCurrentList", "()Ljava/util/List;", "onViewAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;)V", "model", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;Ljava/lang/Object;)V", "onViewDetachedFromWindow", "onViewRecycled", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "getAttachedRV", "()Landroidx/recyclerview/widget/RecyclerView;", "getModelList", "notifyModelListChanged", "pos", "notifyModelRemoved", "notifyModelRemovedWithModel", "(ILjava/lang/Object;)V", "notifyModelChanged", "positionStart", "payload", "notifyModelRangeInserted", "(ILjava/util/List;)V", "oldObj", "newObj", "performModelReplaceWithList", "(Ljava/lang/Object;Ljava/util/List;)V", "(Ljava/lang/Object;Ljava/util/List;Ljava/lang/Runnable;)V", "resetWidgetState", "getItemViewTypeFromVertical", "(Ljava/lang/Object;I)I", "getViewHolderFromVertical", "(ILandroidx/recyclerview/widget/RecyclerView$GMtmhHQ;)V", "Lnet/one97/storefront/client/internal/Task;", "task", "Lkotlin/Function0;", "onTaskComplete", "onStartTask", "(Lnet/one97/storefront/client/internal/Task;Lkotlin/jvm/functions/Function0;)V", "", "value", "setWalkthroughEnabledValue", "(Z)V", "onScrollStart$storefront_release", "onScrollStart", "onScrollStop$storefront_release", "onScrollStop", "Lnet/one97/storefront/client/internal/jankstats/VHDetailModel;", "fetchRenderingData$storefront_release", "fetchRenderingData", "Ljava/util/HashMap;", "Lnet/one97/storefront/client/GlobalCustomWidgetHandler;", "globalWidgetMap", "setupGlobalVHProvider", "(Ljava/util/HashMap;)V", "Landroidx/recyclerview/widget/JQAVH$XbU7b;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "lastCommandList", "Ljava/util/ArrayList;", "getLastCommandList", "()Ljava/util/ArrayList;", "setLastCommandList", "(Ljava/util/ArrayList;)V", "callbackListener", "Lkotlin/jvm/functions/Function0;", "Lnet/one97/storefront/client/internal/SFAdapterManager;", "SFAdapterManager", "Lnet/one97/storefront/client/internal/SFAdapterManager;", "v2Multiplier", "I", "getV2Multiplier", "()I", "setV2Multiplier", "Lkotlin/collections/HashMap;", "globalCustomWidgetRegistryMap", "Ljava/util/HashMap;", "getGlobalCustomWidgetRegistryMap", "()Ljava/util/HashMap;", "setGlobalCustomWidgetRegistryMap", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "setGaListener", "(Lnet/one97/storefront/listeners/IGAHandlerListener;)V", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "setFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "viewHolderDetailsList", "Ljava/util/List;", "getViewHolderDetailsList", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SFRVHybridAdapter<V extends RecyclerView.GMtmhHQ> extends Gyx10a implements SFListener, SFAdapterManager.TaskCallback {
    public static final int MODEL_NULL_TYPE = -2501;
    public static final int hybridMultiplier = 1000;
    private final SFAdapterManager SFAdapterManager;
    private Function0<Unit> callbackListener;
    private CustomAction customAction;
    private final androidx.recyclerview.widget.JQAVH.XbU7b diffcallback;
    private FragmentManager fragmentManager;
    private IGAHandlerListener gaListener;
    public HashMap<String, GlobalCustomWidgetHandler> globalCustomWidgetRegistryMap;
    private ArrayList<Object> lastCommandList;
    private RecyclerView recyclerView;
    private int v2Multiplier;
    private final List<VHDetailModel> viewHolderDetailsList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = SFRVHybridAdapter.class.getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lnet/one97/storefront/client/SFRVHybridAdapter$Companion;", "", "<init>", "()V", "MODEL_NULL_TYPE", "", "hybridMultiplier", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return SFRVHybridAdapter.TAG;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.SFRVHybridAdapter$updateAdapter$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.SFRVHybridAdapter$updateAdapter$1", f = "SFRVHybridAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Object> $data;
        int label;
        final /* synthetic */ SFRVHybridAdapter<V> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SFRVHybridAdapter<V> sFRVHybridAdapter, List<? extends Object> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = sFRVHybridAdapter;
            this.$data = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @ExcludeFromJacocoGeneratedReport
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.fireItemCreatedImpression(CollectionsKt.toList(this.$data));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SFRVHybridAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireItemCreatedImpression(List<? extends Object> data) {
        View view;
        String type;
        int i10 = 0;
        for (Object obj : data) {
            int i11 = i10 + 1;
            if ((obj instanceof View) && (type = (view = (View) obj).getType()) != null && type.length() != 0) {
                SFUtils sFUtils = SFUtils.INSTANCE;
                String type2 = view.getType();
                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                if (sFUtils.shouldFireItemCreatedImpression(type2)) {
                    if (ViewHolderFactory.isReminderFamilyType(view.getType())) {
                        View view2 = (View) SFGsonUtils.INSTANCE.getSFPojoWithoutCoroutine(obj, View.class);
                        if (view2 != null && ViewHolderFactory.isReminderFamilyType(view2.getType())) {
                            List<Item> items = view2.getItems();
                            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                            if (!items.isEmpty()) {
                                ArrayList<Item> arrayList = new ArrayList<>();
                                arrayList.addAll(view2.getItems());
                                sFUtils.addSmartReminderIcons(arrayList, view2);
                                view2.setItems(RecoUtils.getFilteredItemList$default(new RecoUtils(), arrayList, false, 2, null));
                                IGAHandlerListener iGAHandlerListener = this.gaListener;
                                if (iGAHandlerListener != null) {
                                    iGAHandlerListener.fireImpressionItemCreated(view2, i10);
                                }
                                sFUtils.fireFilteredItemImpression(new RecoUtils().getFilteredItemList(arrayList, true));
                            }
                        }
                    } else {
                        IGAHandlerListener iGAHandlerListener2 = this.gaListener;
                        if (iGAHandlerListener2 != null) {
                            iGAHandlerListener2.fireImpressionItemCreated(view, i10);
                        }
                    }
                }
            }
            i10 = i11;
        }
    }

    private final int getGlobalWidgetType(View view) {
        String string = view.getPropertiesMap().getString("custom_type");
        if (StringUtils.isEmpty(string)) {
            return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
        }
        HashMap<String, GlobalCustomWidgetHandler> globalCustomWidgetRegistryMap = getGlobalCustomWidgetRegistryMap();
        Intrinsics.checkNotNull(string);
        return globalCustomWidgetRegistryMap.get(string) != null ? GlobalCustomWidgetRegistry.INSTANCE.idFor(string, false) : ViewHolderFactory.CUSTOM_WIDGET_TYPE;
    }

    private final Object getModel(int position) {
        return CollectionsKt.getOrNull(getCurrentList(), position);
    }

    private final void invokeAdapterQueue() {
        this.callbackListener.invoke();
    }

    private final void logGCW(String msg) {
        GlobalCustomWidgetRegistry.INSTANCE.logMsg(msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyModelChanged$lambda$19(final SFRVHybridAdapter sFRVHybridAdapter, final int i10) {
        RecyclerView recyclerView = sFRVHybridAdapter.recyclerView;
        if (recyclerView != null) {
            recyclerView.post(new Runnable() { // from class: net.one97.storefront.client.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    SFRVHybridAdapter.notifyModelChanged$lambda$19$lambda$18(this.njNibPNp, i10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyModelChanged$lambda$19$lambda$18(SFRVHybridAdapter sFRVHybridAdapter, int i10) {
        sFRVHybridAdapter.notifyItemChanged(i10);
        Unit unit = Unit.INSTANCE;
        sFRVHybridAdapter.callbackListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyModelListChanged$lambda$14(final SFRVHybridAdapter sFRVHybridAdapter) {
        sFRVHybridAdapter.updateAdapterInternal(new ArrayList(sFRVHybridAdapter.getCurrentList()), new Runnable() { // from class: net.one97.storefront.client.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                SFRVHybridAdapter.notifyModelListChanged$lambda$14$lambda$13(this.njNibPNp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyModelListChanged$lambda$14$lambda$13(SFRVHybridAdapter sFRVHybridAdapter) {
        sFRVHybridAdapter.callbackListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyModelRangeInserted$lambda$21(final SFRVHybridAdapter sFRVHybridAdapter, int i10, List list) {
        List<? extends Object> mutableList = CollectionsKt.toMutableList((Collection) sFRVHybridAdapter.getCurrentList());
        mutableList.addAll(i10, list);
        sFRVHybridAdapter.updateAdapterInternal(mutableList, new Runnable() { // from class: net.one97.storefront.client.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                SFRVHybridAdapter.notifyModelRangeInserted$lambda$21$lambda$20(this.njNibPNp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyModelRangeInserted$lambda$21$lambda$20(SFRVHybridAdapter sFRVHybridAdapter) {
        sFRVHybridAdapter.callbackListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyModelRemovedWithModel$lambda$16(SFRVHybridAdapter sFRVHybridAdapter, Ref.IntRef intRef) {
        sFRVHybridAdapter.removeItem(intRef.element);
        Unit unit = Unit.INSTANCE;
        sFRVHybridAdapter.loge("SFAdapterManager", "notifyModelRemovedWithModel called , removed at modifiedPos " + intRef.element + " , " + unit);
        sFRVHybridAdapter.callbackListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void performModelReplaceWithList$lambda$23(SFRVHybridAdapter sFRVHybridAdapter, Object obj, List list, Runnable runnable) {
        List<? extends Object> mutableList = CollectionsKt.toMutableList((Collection) sFRVHybridAdapter.getCurrentList());
        int iIndexOf = mutableList.indexOf(obj);
        if (iIndexOf != -1) {
            mutableList.remove(iIndexOf);
            mutableList.addAll(iIndexOf, list);
            sFRVHybridAdapter.updateAdapterInternal(mutableList, runnable);
            Unit unit = Unit.INSTANCE;
            sFRVHybridAdapter.callbackListener.invoke();
        }
    }

    private final void removeItem(int position) {
        removeItemInternal(position);
    }

    private final void removeItemInternal(int position) {
        if (position == -1 || position >= getItemCount() || getCurrentList().size() <= position) {
            return;
        }
        List<? extends Object> mutableList = CollectionsKt.toMutableList((Collection) getCurrentList());
        mutableList.remove(position);
        updateAdapterInternal(mutableList, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void resetWidgetState$lambda$24(Ref.ObjectRef objectRef, Object obj, SFRVHybridAdapter sFRVHybridAdapter, int i10) {
        Object obj2 = objectRef.element;
        if ((obj2 instanceof SFBaseViewHolder) && (obj instanceof View)) {
            LogUtils.e(TAG, "SF VH reset state for -> " + obj2);
            ((SFBaseViewHolder) objectRef.element).resetWidgetState();
            return;
        }
        LogUtils.e(TAG, "Custom or Vertical VH reset state for -> " + obj2);
        T t10 = objectRef.element;
        Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type V of net.one97.storefront.client.SFRVHybridAdapter");
        sFRVHybridAdapter.resetWidgetState(i10, (RecyclerView.GMtmhHQ) t10);
    }

    public static /* synthetic */ void updateAdapter$default(SFRVHybridAdapter sFRVHybridAdapter, List list, Runnable runnable, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateAdapter");
        }
        if ((i10 & 2) != 0) {
            runnable = null;
        }
        sFRVHybridAdapter.updateAdapter(list, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAdapter$lambda$10(final SFRVHybridAdapter sFRVHybridAdapter, List list, final Runnable runnable) {
        sFRVHybridAdapter.updateAdapterInternal(list, new Runnable() { // from class: net.one97.storefront.client.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                SFRVHybridAdapter.updateAdapter$lambda$10$lambda$9(runnable, sFRVHybridAdapter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAdapter$lambda$10$lambda$9(Runnable runnable, SFRVHybridAdapter sFRVHybridAdapter) {
        if (runnable != null) {
            runnable.run();
        }
        sFRVHybridAdapter.callbackListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAdapter$lambda$11(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    private final void updateAdapterInternal(List<? extends Object> data, Runnable callback) {
        loge("SFAdapterManager", "updateAdapterInternal called");
        List<? extends Object> list = data;
        if (!list.isEmpty()) {
            submitList(new ArrayList(list), callback);
        } else {
            loge("SFAdapterManager", "updateAdapterInternal called, data is empty invoke adapterQueue");
            invokeAdapterQueue();
        }
    }

    public abstract void bindViewHolderFromVertical(V holder);

    public final void bindViewHolderFromVertical(V holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        bindViewHolderFromVertical(holder);
    }

    public final List<VHDetailModel> fetchRenderingData$storefront_release() {
        return this.viewHolderDetailsList;
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    /* JADX INFO: renamed from: getAttachedRV, reason: from getter */
    public RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    @Override // androidx.recyclerview.widget.Gyx10a
    public List<Object> getCurrentList() {
        return this.lastCommandList;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public int getCustomViewItemType(String type, int position) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
    }

    public final FragmentManager getFragmentManager() {
        return this.fragmentManager;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final HashMap<String, GlobalCustomWidgetHandler> getGlobalCustomWidgetRegistryMap() {
        HashMap<String, GlobalCustomWidgetHandler> map = this.globalCustomWidgetRegistryMap;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalCustomWidgetRegistryMap");
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        String customType;
        Object item = getItem(position);
        if (item == null) {
            return -2501000;
        }
        if (item instanceof View) {
            View view = (View) item;
            int layoutTypeIndexfromName = WidgetLayoutType.INSTANCE.getLayoutTypeIndexfromName(view, this.v2Multiplier);
            if (layoutTypeIndexfromName != ViewHolderFactory.getCustomTypeIndex()) {
                return layoutTypeIndexfromName;
            }
            if (SFRVHybridAdapterKt.isGlobalCustomWidget(view)) {
                return getGlobalWidgetType(view);
            }
            Properties properties = view.getProperties();
            if (properties == null || (customType = properties.getCustomType()) == null) {
                customType = "";
            }
            return getCustomViewItemType(customType, position) * 1000;
        }
        int itemViewTypeFromVertical = getItemViewTypeFromVertical(item, position) * 1000;
        String layoutTypeNameNameFromIndex = WidgetLayoutType.INSTANCE.getLayoutTypeNameNameFromIndex(itemViewTypeFromVertical, 1);
        if (StringsKt.equals(ViewHolderFactory.TYPE_IGNORE_WIDGET, layoutTypeNameNameFromIndex, true) || !SFArtifact.getInstance().getCommunicationListener().isDebug()) {
            return itemViewTypeFromVertical;
        }
        throw new RuntimeException(itemViewTypeFromVertical + " value not allowed!! This corresponds to " + layoutTypeNameNameFromIndex + " ");
    }

    public int getItemViewTypeFromVertical(Object model, int position) {
        Intrinsics.checkNotNullParameter(model, "model");
        return -2501;
    }

    public final ArrayList<Object> getLastCommandList() {
        return this.lastCommandList;
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public List<Object> getModelList() {
        return getCurrentList();
    }

    public final int getV2Multiplier() {
        return this.v2Multiplier;
    }

    public final List<VHDetailModel> getViewHolderDetailsList() {
        return this.viewHolderDetailsList;
    }

    public abstract V getViewHolderFromVertical(ViewGroup parent, int viewType);

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void notifyModelChanged(final int pos) {
        loge("SFAdapterManager", "notifyModelChanged called for pos " + pos + " , " + this);
        this.SFAdapterManager.addTask(new Task(CollectionsKt.getOrNull(getCurrentList(), pos), new Runnable() { // from class: net.one97.storefront.client.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                SFRVHybridAdapter.notifyModelChanged$lambda$19(this.njNibPNp, pos);
            }
        }, AdapterUpdatePriority.UPDATE, null, Integer.valueOf(pos), false, 40, null));
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void notifyModelListChanged() {
        loge("SFAdapterManager", "notifyModelListChanged called , " + this);
        this.SFAdapterManager.addTask(new Task(null, new Runnable() { // from class: net.one97.storefront.client.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                SFRVHybridAdapter.notifyModelListChanged$lambda$14(this.njNibPNp);
            }
        }, AdapterUpdatePriority.UPDATE, null, null, false, 56, null));
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void notifyModelRangeInserted(final int positionStart, final List<? extends View> payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        loge("SFAdapterManager", "notifyModelRangeInserted called for pos " + positionStart + " , " + this);
        this.SFAdapterManager.addTask(new Task(CollectionsKt.getOrNull(getCurrentList(), positionStart), new Runnable() { // from class: net.one97.storefront.client.VVpVRy
            @Override // java.lang.Runnable
            public final void run() {
                SFRVHybridAdapter.notifyModelRangeInserted$lambda$21(this.njNibPNp, positionStart, payload);
            }
        }, AdapterUpdatePriority.ADD, null, Integer.valueOf(positionStart), false, 40, null));
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    @Deprecated(message = "Please Use notifyModelRemovedWithModel(pos: Int,model: Any?)", replaceWith = @ReplaceWith(expression = "notifyModelRemovedWithModel(pos, model)", imports = {}))
    public void notifyModelRemoved(int pos) {
        notifyModelRemovedWithModel(pos, null);
    }

    public void notifyModelRemovedWithModel(int pos, Object model) {
        loge("SFAdapterManager", "notifyModelRemovedWithModel called for pos " + pos + " , " + this);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = pos;
        if (model != null) {
            int iIndexOf = CollectionsKt.toMutableList((Collection) getCurrentList()).indexOf(model);
            if (iIndexOf == -1) {
                loge("SFAdapterManager", "notifyModelRemovedWithModel called view not found in list");
                return;
            }
            if (iIndexOf != pos) {
                loge("SFAdapterManager", "notifyModelRemovedWithModel called modifying position = " + pos + " to " + iIndexOf);
                intRef.element = iIndexOf;
            }
        }
        this.SFAdapterManager.addTask(new Task(CollectionsKt.getOrNull(getCurrentList(), intRef.element), new Runnable() { // from class: net.one97.storefront.client.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                SFRVHybridAdapter.notifyModelRemovedWithModel$lambda$16(this.njNibPNp, intRef);
            }
        }, AdapterUpdatePriority.REMOVE, null, Integer.valueOf(intRef.element), false, 40, null));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerView = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b9  */
    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(V holder, int position) {
        V v10;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.viewHolderDetailsList.add(SFRVHybridAdapterKt.getDetails(holder, 1, Integer.valueOf(position)));
        Object model = getModel(position);
        View view = model instanceof View ? (View) model : null;
        SFConstants.logMsg(holder + " bound for " + position + " " + (view != null ? Boolean.valueOf(view.isCacheResponse()) : null));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SFRVAdapter bindHolder for Pos ");
        sb2.append(position);
        sb2.append(" start");
        logD(sb2.toString());
        Object item = getItem(position);
        boolean z10 = item instanceof View;
        if (z10) {
            HashMap map = new HashMap();
            map.put(SFConstants.WIDGET_BIND_POSITION, Integer.valueOf(position));
            ((View) item).setGaData(map);
        }
        if ((holder instanceof SFBaseViewHolder) && z10) {
            View view2 = (View) item;
            view2.getType();
            view2.isCacheResponse();
            holder.getClass();
            ((SFBaseViewHolder) holder).bind(view2, null);
            v10 = holder;
        } else {
            if (z10) {
                View view3 = (View) item;
                if (SFRVHybridAdapterKt.isGlobalCustomWidget(view3)) {
                    GlobalCustomWidgetHandler widgetHandler = SFRVHybridAdapterKt.getWidgetHandler(view3, (HashMap<String, GlobalCustomWidgetHandler>) getGlobalCustomWidgetRegistryMap());
                    if (widgetHandler != null) {
                        v10 = holder;
                        GlobalCustomWidgetHandler.DefaultImpls.bindViewHolderFromVertical$default(widgetHandler, v10, view3, null, 4, null);
                    } else {
                        v10 = holder;
                    }
                } else {
                    v10 = holder;
                    bindViewHolderFromVertical(v10);
                }
            } else {
                v10 = holder;
                bindViewHolderFromVertical(v10);
            }
            if ((z10 ? (View) item : null) != null) {
                IToolTipViewHolder iToolTipViewHolder = v10 instanceof IToolTipViewHolder ? (IToolTipViewHolder) v10 : null;
                if (iToolTipViewHolder != null) {
                    SFBaseViewHolder.handleTooltipForView((View) item, position, iToolTipViewHolder, this.customAction);
                }
            }
        }
        logD("SFRVAdapter bindHolder for Pos " + position + " end " + v10.getClass().getSimpleName());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public V onCreateViewHolder(ViewGroup parent, int viewType) {
        ViewGroup viewGroup;
        int i10;
        Intrinsics.checkNotNullParameter(parent, "parent");
        logD("SFRVAdapter onCreateVieHolder for " + viewType + " start");
        int viewType2 = ViewHolderFactory.parseViewType(WidgetLayoutType.INSTANCE.getLayoutTypeNameNameFromIndex(viewType, this.v2Multiplier));
        if (viewType2 == -1) {
            String strStringFor = GlobalCustomWidgetRegistry.INSTANCE.stringFor(viewType);
            if (StringUtils.isEmpty(strStringFor)) {
                viewGroup = parent;
                i10 = viewType;
            } else {
                logGCW("Global custom widget with viewType " + viewType2 + " being created");
                GlobalCustomWidgetHandler globalCustomWidgetHandler = getGlobalCustomWidgetRegistryMap().get(strStringFor);
                if (globalCustomWidgetHandler != null) {
                    viewGroup = parent;
                    i10 = viewType;
                    RecyclerView.GMtmhHQ gMtmhHQFetchViewHolderFromVertical = globalCustomWidgetHandler.fetchViewHolderFromVertical(viewGroup, i10, strStringFor, this.fragmentManager, this.gaListener, this.customAction);
                    V v10 = gMtmhHQFetchViewHolderFromVertical != null ? (V) gMtmhHQFetchViewHolderFromVertical : null;
                    if (v10 != null) {
                        this.viewHolderDetailsList.add(SFRVHybridAdapterKt.getDetails$default(v10, 0, null, 2, null));
                        return v10;
                    }
                    String str = "Global custom widget handler returned " + gMtmhHQFetchViewHolderFromVertical.getClass().getSimpleName() + ", but adapter expects is not compatible with it. Handler must return a ViewHolder compatible with adapter's generic type.";
                    if (SFArtifact.getInstance().getCommunicationListener().isDebug()) {
                        throw new ClassCastException(str);
                    }
                    LogUtils.e(TAG, str + " Falling back to default custom widget.");
                } else {
                    viewGroup = parent;
                    i10 = viewType;
                    logGCW("No handler found for global custom widget with viewType " + viewType2 + " this should not happen, will create fallback VH");
                }
            }
            viewType2 = i10 / 1000;
            if (viewType2 != -2500 && viewType2 != -2501) {
                V v11 = (V) getViewHolderFromVertical(viewGroup, viewType2);
                this.viewHolderDetailsList.add(SFRVHybridAdapterKt.getDetails$default(v11, 0, null, 2, null));
                return v11;
            }
        } else {
            viewGroup = parent;
        }
        SFBaseViewHolder viewHolderFromExtension = ViewHolderFactory.getViewHolderFromExtension(viewGroup, viewType2, this.fragmentManager, this.gaListener, this.customAction);
        if (viewHolderFromExtension != null) {
            this.viewHolderDetailsList.add(SFRVHybridAdapterKt.getDetails$default(viewHolderFromExtension, 0, null, 2, null));
            return viewHolderFromExtension;
        }
        SFBaseViewHolder viewHolder = ViewHolderFactory.getViewHolder(viewGroup, viewType2, this.fragmentManager, this.gaListener, this.customAction);
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type V of net.one97.storefront.client.SFRVHybridAdapter");
        this.viewHolderDetailsList.add(SFRVHybridAdapterKt.getDetails$default(viewHolder, 0, null, 2, null));
        return viewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.recyclerView = null;
    }

    public final void onScrollStart$storefront_release() {
        this.viewHolderDetailsList.clear();
    }

    @Override // net.one97.storefront.client.internal.SFAdapterManager.TaskCallback
    public void onStartTask(Task task, Function0<Unit> onTaskComplete) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onTaskComplete, "onTaskComplete");
        this.callbackListener = onTaskComplete;
        Runnable preRunCallback = task.getPreRunCallback();
        if (preRunCallback != null) {
            preRunCallback.run();
        }
        logD("SFAdapterManager", "onStartTask Called with task " + task.getPriority());
        task.getObj().run();
    }

    public void onViewAttachedToWindow(V holder, Object model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public void onViewDetachedFromWindow(V holder, Object model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewRecycled(V holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        Object model = getModel(holder.getAdapterPosition());
        if (holder instanceof ISFVHMetaCallbackListener) {
            ((ISFVHMetaCallbackListener) holder).onRecycled(holder, model);
        }
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void performModelReplaceWithList(Object oldObj, List<? extends Object> newObj) {
        Intrinsics.checkNotNullParameter(oldObj, "oldObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        performModelReplaceWithList(oldObj, newObj, null);
    }

    public void resetWidgetState(int position, V holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = new CustomAction.Builder().clone$storefront_release(customAction, new Function1<CustomAction.Builder, Unit>(this) { // from class: net.one97.storefront.client.SFRVHybridAdapter$customAction$1
            final /* synthetic */ SFRVHybridAdapter<V> this$0;

            {
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomAction.Builder builder) {
                invoke2(builder);
                return Unit.INSTANCE;
            }

            @ExcludeFromJacocoGeneratedReport
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CustomAction.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.hostSFListener(this.this$0);
            }
        });
    }

    public final void setFragmentManager(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    public final void setGaListener(IGAHandlerListener iGAHandlerListener) {
        this.gaListener = iGAHandlerListener;
    }

    public final void setGlobalCustomWidgetRegistryMap(HashMap<String, GlobalCustomWidgetHandler> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.globalCustomWidgetRegistryMap = map;
    }

    public final void setV2Multiplier(int i10) {
        this.v2Multiplier = i10;
    }

    public final void setWalkthroughEnabledValue(boolean value) {
        ISFContainerDataProvider isfContainerDataProvider;
        ITooltipManager tooltipManager;
        SFAdapterManager sFAdapterManager = this.SFAdapterManager;
        CustomAction customAction = this.customAction;
        boolean z10 = false;
        if (customAction != null && (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) != null && (tooltipManager = isfContainerDataProvider.getTooltipManager()) != null && tooltipManager.fetchWalkthroughRunningStatus()) {
            z10 = true;
        }
        sFAdapterManager.setWalkthroughEnabledValue(z10);
    }

    public final void setupGlobalVHProvider(HashMap<String, GlobalCustomWidgetHandler> globalWidgetMap) {
        Intrinsics.checkNotNullParameter(globalWidgetMap, "globalWidgetMap");
        setGlobalCustomWidgetRegistryMap(new HashMap<>(globalWidgetMap));
        androidx.recyclerview.widget.JQAVH.XbU7b xbU7b = this.diffcallback;
        SfDiffCallback sfDiffCallback = xbU7b instanceof SfDiffCallback ? (SfDiffCallback) xbU7b : null;
        if (sfDiffCallback != null) {
            sfDiffCallback.setGlobalCustomWidgetRegistryMap(getGlobalCustomWidgetRegistryMap());
        }
    }

    @Override // androidx.recyclerview.widget.Gyx10a
    public void submitList(List<Object> list, Runnable commitCallback) {
        this.lastCommandList.clear();
        ArrayList<Object> arrayList = this.lastCommandList;
        Intrinsics.checkNotNull(list);
        arrayList.addAll(list);
        super.submitList(list, commitCallback);
    }

    public final void updateAdapter(List<? extends Object> data, Runnable callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        updateAdapter(data, callback, null);
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void updateCache() {
        SFListener.DefaultImpls.updateCache(this);
    }

    public /* synthetic */ SFRVHybridAdapter(androidx.recyclerview.widget.JQAVH.XbU7b xbU7b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new SfDiffCallback() : xbU7b);
    }

    private final void logD(String s10) {
        LogUtils.d(TAG, s10);
    }

    public static /* synthetic */ void updateAdapter$default(SFRVHybridAdapter sFRVHybridAdapter, List list, Runnable runnable, Runnable runnable2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateAdapter");
        }
        if ((i10 & 2) != 0) {
            runnable = null;
        }
        if ((i10 & 4) != 0) {
            runnable2 = null;
        }
        sFRVHybridAdapter.updateAdapter(list, runnable, runnable2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewAttachedToWindow(V holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        Object model = getModel(holder.getAdapterPosition());
        if (holder instanceof ISFVHMetaCallbackListener) {
            ((ISFVHMetaCallbackListener) holder).onAttach(holder, model);
        } else {
            onViewAttachedToWindow(holder, model);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewDetachedFromWindow(V holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        Object model = getModel(holder.getAdapterPosition());
        if (holder instanceof ISFVHMetaCallbackListener) {
            ((ISFVHMetaCallbackListener) holder).onDetach(holder, model);
        } else {
            onViewDetachedFromWindow(holder, model);
        }
    }

    @Override // net.one97.storefront.widgets.callback.SFListener
    public void performModelReplaceWithList(final Object oldObj, final List<? extends Object> newObj, final Runnable callback) {
        Intrinsics.checkNotNullParameter(oldObj, "oldObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        loge("SFAdapterManager", "performModelReplaceWithList called , " + this);
        this.SFAdapterManager.addTask(new Task(null, new Runnable() { // from class: net.one97.storefront.client.U080F
            @Override // java.lang.Runnable
            public final void run() {
                SFRVHybridAdapter.performModelReplaceWithList$lambda$23(this.njNibPNp, oldObj, newObj, callback);
            }
        }, AdapterUpdatePriority.REMOVE, null, null, false, 56, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void resetWidgetState() {
        RecyclerView.GU39Hcg adapter;
        int size = getModelList().size() + 1;
        for (final int i10 = 0; i10 < size; i10++) {
            final Object model = getModel(i10);
            RecyclerView recyclerView = getRecyclerView();
            int itemCount = (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) ? 0 : adapter.getItemCount();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (itemCount > 0 && i10 < itemCount) {
                try {
                    RecyclerView recyclerView2 = getRecyclerView();
                    objectRef.element = recyclerView2 != null ? recyclerView2.findViewHolderForAdapterPosition(i10) : 0;
                } catch (Exception e10) {
                    LogUtils.e("SFRVHybridAdapter", "Unexpected exception", e10);
                }
            }
            LogUtils.e(TAG, "Reset scroll state for pos -> " + i10 + " && VH -> " + objectRef.element + " && model -> " + model);
            if (objectRef.element != 0) {
                WorkExecutorImpl.getInstance().executeOnMainThread(new Runnable() { // from class: net.one97.storefront.client.HicDZW
                    @Override // java.lang.Runnable
                    public final void run() {
                        SFRVHybridAdapter.resetWidgetState$lambda$24(objectRef, model, this, i10);
                    }
                });
            } else if (model != null && (model instanceof View)) {
                HashMap<Object, Object> stateMap = ((View) model).getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                stateMap.put(SFConstants.IS_RESET_STATE, Boolean.TRUE);
            }
        }
    }

    public final void setLastCommandList(ArrayList<Object> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, unxpZGuGQEiNMG.kPdmMLtGTsWZPKw);
        this.lastCommandList = arrayList;
    }

    public final void updateAdapter(final List<? extends Object> data, final Runnable callback, final Runnable preRunningCallback) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.isEmpty()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new AnonymousClass1(this, data, null), 3, null);
        }
        loge("SFAdapterManager", "updateAdapter called " + this);
        this.SFAdapterManager.addTask(new Task(null, new Runnable() { // from class: net.one97.storefront.client.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                SFRVHybridAdapter.updateAdapter$lambda$10(this.njNibPNp, data, callback);
            }
        }, AdapterUpdatePriority.ADD, new Runnable() { // from class: net.one97.storefront.client.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                SFRVHybridAdapter.updateAdapter$lambda$11(preRunningCallback);
            }
        }, null, false, 48, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFRVHybridAdapter(androidx.recyclerview.widget.JQAVH.XbU7b diffcallback) {
        super(O7.N1vNRFSd.eszJ2B0a(CJRCommonNetworkCall.VerticalId.JARVIS, diffcallback));
        Intrinsics.checkNotNullParameter(diffcallback, "diffcallback");
        this.diffcallback = diffcallback;
        this.lastCommandList = new ArrayList<>();
        this.callbackListener = new Function0<Unit>() { // from class: net.one97.storefront.client.SFRVHybridAdapter$callbackListener$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            @ExcludeFromJacocoGeneratedReport
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        };
        SFAdapterManager sFAdapterManager = new SFAdapterManager();
        this.SFAdapterManager = sFAdapterManager;
        this.v2Multiplier = 1;
        sFAdapterManager.setTaskCallback(this);
        this.viewHolderDetailsList = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00dc  */
    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(V holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object model = getModel(position);
        View view = model instanceof View ? (View) model : null;
        SFConstants.logMsg(holder + " bound with payload for " + position + " " + (view != null ? Boolean.valueOf(view.isCacheResponse()) : null));
        if (payloads.size() != 0 && (payloads.get(0) instanceof Bundle)) {
            Object obj = payloads.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
            Bundle bundle = (Bundle) obj;
            Object item = getItem(position);
            if ((holder instanceof SFBaseViewHolder) && (item instanceof View)) {
                logD("SFRVAdapter bindHolder with payload for Pos " + position + " start");
                View view2 = (View) item;
                view2.getType();
                view2.isCacheResponse();
                holder.getClass();
                HashMap map = new HashMap();
                map.put(SFConstants.WIDGET_BIND_POSITION, Integer.valueOf(position));
                view2.setGaData(map);
                Unit unit = Unit.INSTANCE;
                ((SFBaseViewHolder) holder).rebind(bundle, view2, null);
            } else {
                logD("SFRVAdapter bindHolder for vertical VH {payload} for Pos " + position + " start");
                if (item instanceof View) {
                    View view3 = (View) item;
                    if (SFRVHybridAdapterKt.isGlobalCustomWidget(view3)) {
                        GlobalCustomWidgetHandler widgetHandler = SFRVHybridAdapterKt.getWidgetHandler(view3, (HashMap<String, GlobalCustomWidgetHandler>) getGlobalCustomWidgetRegistryMap());
                        if (widgetHandler != null) {
                            widgetHandler.bindViewHolderFromVertical(holder, view3, payloads);
                        }
                    } else {
                        bindViewHolderFromVertical(holder, position, payloads);
                    }
                } else {
                    bindViewHolderFromVertical(holder, position, payloads);
                }
            }
            logD("SFRVAdapter bindHolder for Pos with payload" + position + " end " + holder.getClass().getSimpleName());
            return;
        }
        logD("SFRVAdapter bindHolder with payload empty for Pos " + position + " start");
        super.onBindViewHolder(holder, position, payloads);
    }

    public final void onScrollStop$storefront_release() {
    }

    private final void loge(String tag, String msg) {
    }

    public final void logD(String tag, String msg) {
    }
}
