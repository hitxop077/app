package net.one97.storefront.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@ExcludeFromJacocoGeneratedReport
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 M2\u00020\u0001:\u0004MNOPB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ)\u0010\u0019\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010!\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010'\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0011¢\u0006\u0004\b)\u0010*J;\u00103\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J<\u00108\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00032\u000b\u00106\u001a\u000701¢\u0006\u0002\b52\b\u00107\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b8\u00109R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010:\u001a\u0004\b;\u0010<RB\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010:\u001a\u0004\b>\u0010<\"\u0004\b?\u0010\u0007R\u0016\u0010@\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001c\u0010C\u001a\b\u0012\u0004\u0012\u00020\b0B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000f0E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR.\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020H0\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010:\u001a\u0004\bJ\u0010<\"\u0004\bK\u0010\u0007R\u0016\u0010L\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010A¨\u0006Q"}, d2 = {"Lnet/one97/storefront/utils/SFPreInflateLayoutManager;", "", "Ljava/util/HashMap;", "", "Lnet/one97/storefront/utils/SFPerfEntrymodel;", "sfpreInflatelayoutMap", "<init>", "(Ljava/util/HashMap;)V", "", "askedPoolSize", "getPoolSize", "(I)I", "type", "getAdapterType", "(Ljava/lang/String;)I", "Lnet/one97/storefront/utils/SFPreInflateLayoutManager$MetaData;", "meta", "", "processMetaData", "(Lnet/one97/storefront/utils/SFPreInflateLayoutManager$MetaData;)V", "viewType", "getViewHolderFactoryItemType", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "viewHolder", "adapterType", "setViewTypeByReflection", "(Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;Ljava/lang/String;I)V", "Landroid/view/ViewGroup;", "parent", "count", "layoutId", "Lnet/one97/storefront/utils/SFPreInflateLayoutManager$OnCompleteListener;", "listener", "getMetaData", "(Landroid/view/ViewGroup;Ljava/lang/String;IILnet/one97/storefront/utils/SFPreInflateLayoutManager$OnCompleteListener;)Lnet/one97/storefront/utils/SFPreInflateLayoutManager$MetaData;", "", "value", "Landroidx/recyclerview/widget/RecyclerView;", "parentRV", "enableService", "(ZLandroidx/recyclerview/widget/RecyclerView;)V", "clear", "()V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/utils/SFPreInflateLayoutManager$ItemVHListener;", "vhListener", "prepareParentPool", "(Landroid/view/ViewGroup;Landroidx/fragment/app/FragmentManager;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/utils/SFPreInflateLayoutManager$ItemVHListener;)V", "Lorg/jetbrains/annotations/NotNull;", "itemVHListener", "secondRvType", "prepareChildPool", "(Landroid/view/ViewGroup;ILjava/lang/String;Lnet/one97/storefront/utils/SFPreInflateLayoutManager$ItemVHListener;Ljava/lang/String;)V", "Ljava/util/HashMap;", "getSfpreInflatelayoutMap", "()Ljava/util/HashMap;", "layoutTypeQuantityMap", "getLayoutTypeQuantityMap", "setLayoutTypeQuantityMap", "parentTaskCreated", "Z", "Ljava/util/HashSet;", "childTaskSet", "Ljava/util/HashSet;", "Ljava/util/LinkedList;", "jobList", "Ljava/util/LinkedList;", "Landroidx/recyclerview/widget/RecyclerView$JmXmcSi;", "poolMap", "getPoolMap", "setPoolMap", "isServiceEnabled", "Companion", "MetaData", "OnCompleteListener", "ItemVHListener", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFPreInflateLayoutManager {
    private static ExecutorService mExecutor;
    private HashSet<Integer> childTaskSet;
    private boolean isServiceEnabled;
    private LinkedList<MetaData> jobList;
    private HashMap<String, SFPerfEntrymodel> layoutTypeQuantityMap;
    private boolean parentTaskCreated;
    private HashMap<String, RecyclerView.JmXmcSi> poolMap;
    private final HashMap<String, SFPerfEntrymodel> sfpreInflatelayoutMap;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<String> TAG$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.KpPYc30
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFPreInflateLayoutManager.TAG_delegate$lambda$9();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005R#\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/utils/SFPreInflateLayoutManager$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "TAG$delegate", "Lkotlin/Lazy;", "mExecutor", "Ljava/util/concurrent/ExecutorService;", "logD", "", "msg", "getDummyView", "Lnet/one97/storefront/modal/sfcommon/View;", "type", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String getTAG() {
            return (String) SFPreInflateLayoutManager.TAG$delegate.getValue();
        }

        public final View getDummyView(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            View view = new View();
            view.setType(type);
            MetaLayout metaLayout = new MetaLayout();
            metaLayout.setmBoundaryColor("#FFFFFF");
            view.setMetaLayout(metaLayout);
            return view;
        }

        public final void logD(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (LogUtils.isLogsEnabled()) {
                LogUtils.d(getTAG(), msg);
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/one97/storefront/utils/SFPreInflateLayoutManager$ItemVHListener;", "", "", "itemType", "Landroidx/databinding/VI3TfJlk;", "binding", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "getItemVH", "(ILandroidx/databinding/VI3TfJlk;)Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ItemVHListener {
        SFBaseViewHolder getItemVH(int itemType, androidx.databinding.VI3TfJlk binding);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010%\u001a\u00020 H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lnet/one97/storefront/utils/SFPreInflateLayoutManager$MetaData;", "", "<init>", "()V", "parent", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "setParent", "(Landroid/view/ViewGroup;)V", "layoutId", "", "getLayoutId", "()I", "setLayoutId", "(I)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "count", "getCount", "setCount", "listener", "Lnet/one97/storefront/utils/SFPreInflateLayoutManager$OnCompleteListener;", "getListener", "()Lnet/one97/storefront/utils/SFPreInflateLayoutManager$OnCompleteListener;", "setListener", "(Lnet/one97/storefront/utils/SFPreInflateLayoutManager$OnCompleteListener;)V", "type", "", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MetaData {
        public static final int $stable = 8;
        private Context context;
        private int count;
        private int layoutId;
        private OnCompleteListener listener;
        private ViewGroup parent;
        private String type = "";

        public final Context getContext() {
            return this.context;
        }

        public final int getCount() {
            return this.count;
        }

        public final int getLayoutId() {
            return this.layoutId;
        }

        public final OnCompleteListener getListener() {
            return this.listener;
        }

        public final ViewGroup getParent() {
            return this.parent;
        }

        public final String getType() {
            return this.type;
        }

        public final void setContext(Context context) {
            this.context = context;
        }

        public final void setCount(int i10) {
            this.count = i10;
        }

        public final void setLayoutId(int i10) {
            this.layoutId = i10;
        }

        public final void setListener(OnCompleteListener onCompleteListener) {
            this.listener = onCompleteListener;
        }

        public final void setParent(ViewGroup viewGroup) {
            this.parent = viewGroup;
        }

        public final void setType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.type = str;
        }

        public String toString() {
            return this.layoutId + "," + this.type + "," + this.count;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lnet/one97/storefront/utils/SFPreInflateLayoutManager$OnCompleteListener;", "", "onComplete", "", SFConstants.VIEW, "Landroid/view/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnCompleteListener {
        void onComplete(android.view.View view);
    }

    public SFPreInflateLayoutManager(HashMap<String, SFPerfEntrymodel> sfpreInflatelayoutMap) {
        Intrinsics.checkNotNullParameter(sfpreInflatelayoutMap, "sfpreInflatelayoutMap");
        this.sfpreInflatelayoutMap = sfpreInflatelayoutMap;
        this.layoutTypeQuantityMap = sfpreInflatelayoutMap;
        this.childTaskSet = new HashSet<>();
        this.jobList = new LinkedList<>();
        this.poolMap = new HashMap<>();
        Set<String> setKeySet = this.layoutTypeQuantityMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String str : setKeySet) {
            HashMap<String, RecyclerView.JmXmcSi> map = this.poolMap;
            RecyclerView.JmXmcSi jmXmcSi = new RecyclerView.JmXmcSi();
            int viewType = ViewHolderFactory.getViewType(str);
            SFPerfEntrymodel sFPerfEntrymodel = this.layoutTypeQuantityMap.get(str);
            Intrinsics.checkNotNull(sFPerfEntrymodel);
            jmXmcSi.uYRSwDm(viewType, sFPerfEntrymodel.getChildVHCount());
            Unit unit = Unit.INSTANCE;
            map.put(str, jmXmcSi);
            Companion companion = INSTANCE;
            HashMap<String, RecyclerView.JmXmcSi> map2 = this.poolMap;
            SFPerfEntrymodel sFPerfEntrymodel2 = this.layoutTypeQuantityMap.get(str);
            Intrinsics.checkNotNull(sFPerfEntrymodel2);
            companion.logD("Made pool map with configuration " + map2 + " with poolSize " + sFPerfEntrymodel2.getChildVHCount());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TAG_delegate$lambda$9() {
        return SFPreInflateLayoutManager.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getAdapterType(String type) {
        return WidgetLayoutType.INSTANCE.getLayoutTypeIndexfromName(INSTANCE.getDummyView(type));
    }

    private final MetaData getMetaData(ViewGroup parent, String viewType, int count, int layoutId, OnCompleteListener listener) {
        MetaData metaData = new MetaData();
        metaData.setParent(parent);
        metaData.setLayoutId(layoutId);
        metaData.setType(viewType);
        metaData.setCount(count);
        metaData.setContext(parent.getContext());
        metaData.setListener(listener);
        return metaData;
    }

    private final int getPoolSize(int askedPoolSize) {
        return Math.max(askedPoolSize, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getViewHolderFactoryItemType(String viewType) {
        return ViewHolderFactory.parseViewType(viewType);
    }

    private final void processMetaData(MetaData meta) {
        final MetaData metaData;
        final ViewGroup parent = meta.getParent();
        Context context = meta.getContext();
        int count = meta.getCount();
        final int layoutId = meta.getLayoutId();
        final OnCompleteListener listener = meta.getListener();
        final LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        INSTANCE.logD("Recieved a request to inflate " + layoutId + " for viewType -> " + meta.getType() + " quantity = " + count + "}");
        int i10 = 0;
        while (i10 < count) {
            ExecutorService executorService = mExecutor;
            if (executorService != null) {
                metaData = meta;
                executorService.submit(new Runnable() { // from class: net.one97.storefront.utils.D4KLUvX
                    @Override // java.lang.Runnable
                    public final void run() {
                        SFPreInflateLayoutManager.processMetaData$lambda$5(layoutInflaterFrom, layoutId, parent, metaData, listener);
                    }
                });
            } else {
                metaData = meta;
            }
            i10++;
            meta = metaData;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processMetaData$lambda$5(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, MetaData metaData, OnCompleteListener onCompleteListener) {
        try {
            android.view.View viewInflate = layoutInflater.inflate(i10, viewGroup, false);
            INSTANCE.logD("Got callbabck after layout Inflation for " + i10 + " for type -> " + metaData.getType() + " listener : " + onCompleteListener);
            if (onCompleteListener != null) {
                Intrinsics.checkNotNull(viewInflate);
                onCompleteListener.onComplete(viewInflate);
            }
        } catch (Exception e10) {
            LogUtils.e("SFPreInflateLayoutManager", "processMetaData inflate", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setViewTypeByReflection(SFBaseViewHolder viewHolder, String viewType, int adapterType) {
        Field declaredField;
        if (viewHolder != null) {
            try {
                INSTANCE.logD("viewHolder found for viewType = " + viewType);
                Class<? super Object> superclass = viewHolder.getClass().getSuperclass();
                while (true) {
                    declaredField = null;
                    if (superclass == null || (superclass = superclass.getSuperclass()) == null) {
                        break;
                    }
                    try {
                        declaredField = superclass.getDeclaredField("mItemViewType");
                        break;
                    } catch (NoSuchFieldException e10) {
                        LogUtils.e("SFPreInflateLayoutManager", "Unexpected exception", e10);
                    }
                }
                if (declaredField == null) {
                    INSTANCE.logD("viewHolder's mItemViewType setting failed " + viewType);
                    return;
                }
                declaredField.setAccessible(true);
                declaredField.set(viewHolder, Integer.valueOf(adapterType));
                INSTANCE.logD("viewHolder's mItemViewType set " + viewType + " to " + adapterType);
            } catch (Exception e11) {
                LogUtils.e("SFPreInflateLayoutManager", "setViewTypeByReflection", e11);
            }
        }
    }

    public final void clear() {
        this.childTaskSet.clear();
        this.isServiceEnabled = false;
        this.parentTaskCreated = false;
        this.jobList.clear();
        ExecutorService executorService = mExecutor;
        if (executorService != null) {
            executorService.shutdown();
        }
        mExecutor = null;
    }

    public final void enableService(boolean value, RecyclerView parentRV) {
        Intrinsics.checkNotNullParameter(parentRV, "parentRV");
        if (value == this.isServiceEnabled && value) {
            INSTANCE.logD("Service is already enabled !!");
            return;
        }
        this.isServiceEnabled = value;
        if (value) {
            if (mExecutor == null) {
                mExecutor = Executors.newFixedThreadPool(5);
                INSTANCE.logD("Created executor");
            }
            if (this.jobList.size() > 0) {
                INSTANCE.logD("There are " + this.jobList.size() + " jobs in queue, starting processing for metaData");
                Iterator<MetaData> it2 = this.jobList.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    MetaData next = it2.next();
                    it2.remove();
                    processMetaData(next);
                }
            }
        }
        Set<String> setKeySet = this.layoutTypeQuantityMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String str : setKeySet) {
            Intrinsics.checkNotNull(str);
            int adapterType = getAdapterType(str);
            SFPerfEntrymodel sFPerfEntrymodel = this.layoutTypeQuantityMap.get(str);
            Intrinsics.checkNotNull(sFPerfEntrymodel);
            int poolSize = getPoolSize(sFPerfEntrymodel.getMainVHCount());
            parentRV.getRecycledViewPool().uYRSwDm(adapterType, poolSize);
            INSTANCE.logD("Parent pool size for type " + str + " with adapter type-> " + adapterType + " is " + poolSize);
        }
    }

    public final HashMap<String, SFPerfEntrymodel> getLayoutTypeQuantityMap() {
        return this.layoutTypeQuantityMap;
    }

    public final HashMap<String, RecyclerView.JmXmcSi> getPoolMap() {
        return this.poolMap;
    }

    public final HashMap<String, SFPerfEntrymodel> getSfpreInflatelayoutMap() {
        return this.sfpreInflatelayoutMap;
    }

    public final void prepareChildPool(ViewGroup parent, int type, String viewType, ItemVHListener itemVHListener, String secondRvType) {
        int secondaryChildVHCount;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(itemVHListener, "itemVHListener");
        try {
            boolean zIsEmpty = StringUtils.isEmpty(secondRvType);
            String str = !zIsEmpty ? secondRvType : viewType;
            if (this.childTaskSet.contains(Integer.valueOf(type))) {
                INSTANCE.logD("Job was already in config map, so skipping  for " + type + " " + str);
                return;
            }
            this.childTaskSet.add(Integer.valueOf(type));
            SFPerfEntrymodel sFPerfEntrymodel = this.layoutTypeQuantityMap.get(viewType);
            if (sFPerfEntrymodel != null) {
                secondaryChildVHCount = !zIsEmpty ? sFPerfEntrymodel.getSecondaryChildVHCount() : sFPerfEntrymodel.getChildVHCount();
            } else {
                secondaryChildVHCount = 0;
            }
            int i10 = secondaryChildVHCount;
            if (i10 <= 0) {
                INSTANCE.logD("No of VH for meta was 0 so no job made!!");
                return;
            }
            Integer num = ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP.get(str == null ? viewType : str);
            Intrinsics.checkNotNull(num);
            MetaData metaData = getMetaData(parent, viewType, i10, num.intValue(), new SFPreInflateLayoutManager$prepareChildPool$metaData$1(itemVHListener, type, parent, this, str, viewType));
            if (!this.isServiceEnabled) {
                INSTANCE.logD("Service is disabled, so creating meta data Job");
                this.jobList.add(metaData);
                return;
            }
            INSTANCE.logD("Service is enabled, so starting meta data processing " + metaData);
            processMetaData(metaData);
        } catch (Exception e10) {
            LogUtils.e("SFPreInflateLayoutManager", "prepareChildPool", e10);
        }
    }

    public final void prepareParentPool(ViewGroup parent, FragmentManager fragmentManager, IGAHandlerListener gaListener, CustomAction customAction, ItemVHListener vhListener) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(vhListener, "vhListener");
        if (!this.parentTaskCreated) {
            this.parentTaskCreated = true;
            Set<String> setKeySet = this.layoutTypeQuantityMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (String str : setKeySet) {
                SFPerfEntrymodel sFPerfEntrymodel = this.layoutTypeQuantityMap.get(str);
                int mainVHCount = sFPerfEntrymodel != null ? sFPerfEntrymodel.getMainVHCount() : 0;
                Intrinsics.checkNotNull(str);
                ViewGroup viewGroup = parent;
                MetaData metaData = getMetaData(viewGroup, str, mainVHCount, ViewHolderFactory.getWidgetLayout(str), new SFPreInflateLayoutManager$prepareParentPool$1$metaData$1(this, str, vhListener, parent));
                if (this.isServiceEnabled) {
                    INSTANCE.logD("Service is enabled, so starting meta data processing");
                    processMetaData(metaData);
                } else {
                    INSTANCE.logD("Service is disabled, so creating meta data Job");
                    this.jobList.add(metaData);
                }
                parent = viewGroup;
            }
        }
    }

    public final void setLayoutTypeQuantityMap(HashMap<String, SFPerfEntrymodel> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        HashMap<String, SFPerfEntrymodel> map = this.sfpreInflatelayoutMap;
        if (map == null || map.size() != 0) {
            return;
        }
        this.layoutTypeQuantityMap = value;
        Set<String> setKeySet = value.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String str : setKeySet) {
            HashMap<String, RecyclerView.JmXmcSi> map2 = this.poolMap;
            RecyclerView.JmXmcSi jmXmcSi = new RecyclerView.JmXmcSi();
            int viewType = ViewHolderFactory.getViewType(str);
            SFPerfEntrymodel sFPerfEntrymodel = this.layoutTypeQuantityMap.get(str);
            Intrinsics.checkNotNull(sFPerfEntrymodel);
            jmXmcSi.uYRSwDm(viewType, sFPerfEntrymodel.getChildVHCount());
            Unit unit = Unit.INSTANCE;
            map2.put(str, jmXmcSi);
            Companion companion = INSTANCE;
            HashMap<String, RecyclerView.JmXmcSi> map3 = this.poolMap;
            SFPerfEntrymodel sFPerfEntrymodel2 = this.layoutTypeQuantityMap.get(str);
            Intrinsics.checkNotNull(sFPerfEntrymodel2);
            companion.logD("Made pool map with configuration " + map3 + " with poolSize " + sFPerfEntrymodel2.getChildVHCount());
        }
    }

    public final void setPoolMap(HashMap<String, RecyclerView.JmXmcSi> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.poolMap = map;
    }
}
