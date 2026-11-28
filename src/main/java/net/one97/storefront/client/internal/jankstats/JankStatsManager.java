package net.one97.storefront.client.internal.jankstats;

import android.app.Activity;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.O5Z56VT6;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import gr61j.Gyx10a;
import gr61j.RFQ3AA8;
import gr61j.U080F;
import gr61j.XbU7b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@ExcludeFromJacocoGeneratedReport
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001DB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u001c\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u0014J\u001d\u0010\u001f\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u001f\u0010\u0014J\u0087\u0001\u0010-\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010%2\b\u0010)\u001a\u0004\u0018\u00010%2\u0006\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b/\u0010\u000eJ\r\u00100\u001a\u00020\b¢\u0006\u0004\b0\u0010\nJ\u001d\u00104\u001a\u0012\u0012\f\u0012\n 3*\u0004\u0018\u00010202\u0018\u000101¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\b2\u0006\u00106\u001a\u00020%¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\b2\u0006\u00106\u001a\u00020%¢\u0006\u0004\b9\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lnet/one97/storefront/client/internal/jankstats/JankStatsManager;", "", "Landroid/app/Activity;", JankStatsManager.KEY_ACTIVITY, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "<init>", "(Landroid/app/Activity;Landroidx/recyclerview/widget/RecyclerView;)V", "", "onScrollingStarted", "()V", "", "totalScrollDy", "onScrollingStopped", "(I)V", "", "Lgr61j/Gyx10a;", "states", "", "isLaunchJank", "(Ljava/util/List;)Z", "", "Lgr61j/RFQ3AA8;", "copyOfFrames", "Lnet/one97/storefront/client/internal/jankstats/VHDetailModel;", "viewHolderDetailsList", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "logJankData", "(Ljava/util/List;Ljava/util/List;Lnet/one97/storefront/modal/sfcommon/View;I)V", "isScrolling", "hasScrollInfo", "customValue", "customValue1", "totalRoundTripTime", "responseTime", "metricConnectionTime", "", "uri", "flowName", "customMessage", "customMessage1", "customMessage2", "screenName", "responseSize", "logJankStatsOnHawkeye", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "onPause", "onResume", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "kotlin.jvm.PlatformType", "getClientAdapter", "()Lnet/one97/storefront/client/SFRVHybridAdapter;", "msg", "logData", "(Ljava/lang/String;)V", "logDetailData", "Landroid/app/Activity;", "Landroidx/recyclerview/widget/RecyclerView;", "Lgr61j/XbU7b;", "jankStats", "Lgr61j/XbU7b;", "Lgr61j/U080F$AAnYcst;", "performanceMetricsState", "Lgr61j/U080F$AAnYcst;", "frames", "Ljava/util/List;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JankStatsManager {
    private static final String DETAIL_TAG = "JANK_STATS_DETAILS";
    private static final String KEY_ACTIVITY = "activity";
    private static final String KEY_SCROLL_STATE = "scroll_state";
    private final Activity activity;
    private final List<RFQ3AA8> frames;
    private XbU7b jankStats;
    private U080F.AAnYcst performanceMetricsState;
    private final RecyclerView recyclerView;
    public static final int $stable = 8;
    private static final String TAG = JankStatsManager.class.getSimpleName();

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.jankstats.JankStatsManager$onPause$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.jankstats.JankStatsManager$onPause$1", f = "JankStatsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27521 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<RFQ3AA8> $copyOfFrames;
        final /* synthetic */ int $totalScrollDy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27521(List<RFQ3AA8> list, int i10, Continuation<? super C27521> continuation) {
            super(2, continuation);
            this.$copyOfFrames = list;
            this.$totalScrollDy = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JankStatsManager.this.new C27521(this.$copyOfFrames, this.$totalScrollDy, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<Object> currentList;
            List<VHDetailModel> viewHolderDetailsList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            JankStatsManager jankStatsManager = JankStatsManager.this;
            List<RFQ3AA8> list = this.$copyOfFrames;
            SFRVHybridAdapter<RecyclerView.GMtmhHQ> clientAdapter = jankStatsManager.getClientAdapter();
            List mutableList = (clientAdapter == null || (viewHolderDetailsList = clientAdapter.getViewHolderDetailsList()) == null) ? null : CollectionsKt.toMutableList((Collection) viewHolderDetailsList);
            SFRVHybridAdapter<RecyclerView.GMtmhHQ> clientAdapter2 = JankStatsManager.this.getClientAdapter();
            Object orNull = (clientAdapter2 == null || (currentList = clientAdapter2.getCurrentList()) == null) ? null : CollectionsKt.getOrNull(currentList, 0);
            jankStatsManager.logJankData(list, mutableList, orNull instanceof View ? (View) orNull : null, this.$totalScrollDy);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27521) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public JankStatsManager(Activity activity, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.activity = activity;
        this.recyclerView = recyclerView;
        this.frames = new ArrayList();
        XbU7b.MY3jR mY3jR = XbU7b.osx7Pl0E;
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        XbU7b xbU7bEszJ2B0a = mY3jR.eszJ2B0a(window, new XbU7b.AAnYcst() { // from class: net.one97.storefront.client.internal.jankstats.JankStatsManager.1
            @Override // gr61j.XbU7b.AAnYcst
            public void onFrame(RFQ3AA8 volatileFrameData) {
                Intrinsics.checkNotNullParameter(volatileFrameData, "volatileFrameData");
                JankStatsManager jankStatsManager = JankStatsManager.this;
                jankStatsManager.logDetailData("Frame recieved = " + jankStatsManager.frames.size());
                JankStatsManager.this.frames.add(volatileFrameData.eszJ2B0a());
            }
        });
        xbU7bEszJ2B0a.eLbhX59K(1.0f);
        this.jankStats = xbU7bEszJ2B0a;
        U080F.AAnYcst aAnYcstAXYSYCVY = U080F.osx7Pl0E.aXYSYCVY(recyclerView);
        this.performanceMetricsState = aAnYcstAXYSYCVY;
        U080F u080fEszJ2B0a = aAnYcstAXYSYCVY.eszJ2B0a();
        if (u080fEszJ2B0a != null) {
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            u080fEszJ2B0a.osx7Pl0E(KEY_ACTIVITY, simpleName);
        }
        recyclerView.addOnScrollListener(new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.client.internal.jankstats.JankStatsManager.3
            private boolean isScrolling;
            private int totalScrollDy;

            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, newState);
                JankStatsManager.this.logDetailData("Scroll state changed = " + newState);
                if (JankStatsManager.this.performanceMetricsState.eszJ2B0a() == null) {
                    JankStatsManager jankStatsManager = JankStatsManager.this;
                    jankStatsManager.logData(jankStatsManager.performanceMetricsState + " state is null");
                    JankStatsManager.this.performanceMetricsState = U080F.osx7Pl0E.aXYSYCVY(recyclerView2);
                    U080F u080fEszJ2B0a2 = JankStatsManager.this.performanceMetricsState.eszJ2B0a();
                    if (u080fEszJ2B0a2 != null) {
                        String simpleName2 = JankStatsManager.this.activity.getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                        u080fEszJ2B0a2.osx7Pl0E(JankStatsManager.KEY_ACTIVITY, simpleName2);
                    }
                    JankStatsManager jankStatsManager2 = JankStatsManager.this;
                    jankStatsManager2.logData(jankStatsManager2.performanceMetricsState + " with state = " + JankStatsManager.this.performanceMetricsState.eszJ2B0a());
                }
                U080F u080fEszJ2B0a3 = JankStatsManager.this.performanceMetricsState.eszJ2B0a();
                if (u080fEszJ2B0a3 != null) {
                    u080fEszJ2B0a3.osx7Pl0E(JankStatsManager.KEY_SCROLL_STATE, String.valueOf(newState));
                }
                if (newState == 0) {
                    this.isScrolling = false;
                    SFRVHybridAdapter<RecyclerView.GMtmhHQ> clientAdapter = JankStatsManager.this.getClientAdapter();
                    if (clientAdapter != null) {
                        clientAdapter.onScrollStop$storefront_release();
                    }
                    JankStatsManager.this.onScrollingStopped(this.totalScrollDy);
                    this.totalScrollDy = 0;
                    return;
                }
                if ((newState == 1 || newState == 2) && !this.isScrolling) {
                    this.isScrolling = true;
                    SFRVHybridAdapter<RecyclerView.GMtmhHQ> clientAdapter2 = JankStatsManager.this.getClientAdapter();
                    if (clientAdapter2 != null) {
                        clientAdapter2.onScrollStart$storefront_release();
                    }
                    JankStatsManager.this.onScrollingStarted();
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                this.totalScrollDy += dy;
            }
        });
    }

    private final boolean hasScrollInfo(List<Gyx10a> states) {
        for (Gyx10a gyx10a : states) {
            logDetailData("State = " + gyx10a.eszJ2B0a() + " : " + gyx10a.aXYSYCVY());
            if (KEY_SCROLL_STATE.equals(gyx10a.eszJ2B0a())) {
                return true;
            }
        }
        return false;
    }

    private final boolean isLaunchJank(List<Gyx10a> states) {
        Iterator<T> it2 = states.iterator();
        while (it2.hasNext()) {
            if (KEY_SCROLL_STATE.equals(((Gyx10a) it2.next()).eszJ2B0a())) {
                return false;
            }
        }
        return true;
    }

    private final boolean isScrolling(List<Gyx10a> states) {
        for (Gyx10a gyx10a : states) {
            logDetailData("State = " + gyx10a.eszJ2B0a() + " : " + gyx10a.aXYSYCVY());
            if (KEY_SCROLL_STATE.equals(gyx10a.eszJ2B0a())) {
                return gyx10a.aXYSYCVY().equals("1") || gyx10a.aXYSYCVY().equals("2");
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logJankData(List<RFQ3AA8> copyOfFrames, List<VHDetailModel> viewHolderDetailsList, View view, int totalScrollDy) {
        int i10;
        int i11;
        String str;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (RFQ3AA8 rfq3aa8 : copyOfFrames) {
            logDetailData("Frame = " + rfq3aa8.zDWsfFRp() + " " + (rfq3aa8.aXYSYCVY() / ((long) 1000000)));
            if (hasScrollInfo(rfq3aa8.zDWsfFRp())) {
                i13++;
                if (rfq3aa8.ivfTYNl()) {
                    i14++;
                }
            } else if (isLaunchJank(rfq3aa8.zDWsfFRp())) {
                rfq3aa8.ivfTYNl();
            }
        }
        int iMin = IntCompanionObject.MAX_VALUE;
        int i15 = Integer.MIN_VALUE;
        if (viewHolderDetailsList != null) {
            str = "";
            int iMax = Integer.MIN_VALUE;
            int i16 = 0;
            for (VHDetailModel vHDetailModel : viewHolderDetailsList) {
                if (vHDetailModel.getDataType() == 0) {
                    i12++;
                } else if (vHDetailModel.getDataType() == 1) {
                    i16++;
                    if (vHDetailModel.getPosition() != null) {
                        str = ((Object) str) + vHDetailModel.getItemViewType() + ",";
                        iMin = Math.min(iMin, vHDetailModel.getPosition().intValue());
                        iMax = Math.max(iMax, vHDetailModel.getPosition().intValue());
                    }
                }
            }
            i10 = i12;
            i11 = i16;
            i15 = iMax;
        } else {
            i10 = 0;
            i11 = 0;
            str = "";
        }
        int i17 = iMin;
        if (i13 > 0) {
            double d10 = (((double) i14) / ((double) i13)) * ((double) 100);
            logDetailData("Scroll jank % =  + " + d10 + "  %");
            if (i10 > 0 || i11 > 0) {
                String str2 = (view != null ? view.getGaKey() : null) + "_scroll";
                String adRequestId = view != null ? view.getAdRequestId() : null;
                String simpleName = this.activity.getClass().getSimpleName();
                Integer numValueOf = Integer.valueOf(i10);
                Integer numValueOf2 = Integer.valueOf(i11);
                Integer numValueOf3 = Integer.valueOf((int) Math.round(d10));
                Integer numValueOf4 = Integer.valueOf(i17);
                int i18 = i15;
                Integer numValueOf5 = Integer.valueOf(i18);
                Intrinsics.checkNotNull(simpleName);
                logJankStatsOnHawkeye(numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, "scroll_metrics", "perf_meta", str, adRequestId, simpleName, str2, totalScrollDy);
                logData("Scroll Jank Recorded = " + d10 + " %, VHCreated = " + i10 + ",  VHBind = " + i11 + ", VH bound range [" + i17 + " , " + i18 + "], viewTypes: " + ((Object) str));
            }
        }
    }

    private final void logJankStatsOnHawkeye(Integer customValue, Integer customValue1, Integer totalRoundTripTime, Integer responseTime, Integer metricConnectionTime, String uri, String flowName, String customMessage, String customMessage1, String customMessage2, String screenName, int responseSize) {
        try {
            JsonObject jsonObject = new JsonObject();
            if (flowName != null) {
                jsonObject.addProperty("flowName", flowName);
            }
            if (customValue != null) {
                jsonObject.addProperty("customValue", Integer.valueOf(customValue.intValue()));
            }
            if (customValue1 != null) {
                jsonObject.addProperty("customValue1", Integer.valueOf(customValue1.intValue()));
            }
            if (totalRoundTripTime != null) {
                jsonObject.addProperty("totalRoundTripTime", Integer.valueOf(totalRoundTripTime.intValue()));
            }
            if (responseTime != null) {
                jsonObject.addProperty("responseTime", Integer.valueOf(responseTime.intValue()));
            }
            if (metricConnectionTime != null) {
                jsonObject.addProperty("metricConnectionTime", Integer.valueOf(metricConnectionTime.intValue()));
            }
            if (uri != null) {
                jsonObject.addProperty("uri", uri);
            }
            if (customMessage != null) {
                jsonObject.addProperty("customMessage", customMessage);
            }
            if (customMessage1 != null) {
                jsonObject.addProperty("customMessage1", customMessage1);
            }
            if (customMessage2 != null) {
                jsonObject.addProperty("customMessage2", customMessage2);
            }
            if (screenName != null) {
                jsonObject.addProperty("screenName", screenName);
            }
            jsonObject.addProperty("responseSize", Integer.valueOf(responseSize));
            SFArtifact.getInstance().getCommunicationListener().logPayloadOnKibana(jsonObject.toString(), SDKConstants.EventType.LocalError);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static /* synthetic */ void logJankStatsOnHawkeye$default(JankStatsManager jankStatsManager, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, String str2, String str3, String str4, String str5, String str6, int i10, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            str = null;
        }
        if ((i11 & 64) != 0) {
            str2 = null;
        }
        if ((i11 & 128) != 0) {
            str3 = null;
        }
        jankStatsManager.logJankStatsOnHawkeye(num, num2, num3, num4, num5, str, str2, str3, str4, str5, str6, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onScrollingStarted() {
        logData("Scroll start detected, clearing old data");
        onResume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onScrollingStopped(int totalScrollDy) {
        logDetailData("onScrollingStopped called " + this.frames.size());
        logData("Scrolling has just stopped after " + totalScrollDy + " px, flushing data for computation");
        onPause(totalScrollDy);
    }

    public final SFRVHybridAdapter<RecyclerView.GMtmhHQ> getClientAdapter() {
        RecyclerView.GU39Hcg adapter = this.recyclerView.getAdapter();
        if (adapter instanceof SFRVHybridAdapter) {
            return (SFRVHybridAdapter) adapter;
        }
        return null;
    }

    public final void logData(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.d(TAG, msg);
    }

    public final void logDetailData(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.d(DETAIL_TAG, msg);
    }

    public final void onPause(int totalScrollDy) {
        O5Z56VT6 o5z56vt6EszJ2B0a;
        logDetailData("onPause called " + this.frames.size());
        this.jankStats.zDWsfFRp(false);
        List mutableList = CollectionsKt.toMutableList((Collection) this.frames);
        this.frames.clear();
        Activity activity = this.activity;
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null || (o5z56vt6EszJ2B0a = IMpOqqn.eszJ2B0a(fragmentActivity)) == null) {
            return;
        }
        Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, Q5YIo.eszJ2B0a(), null, new C27521(mutableList, totalScrollDy, null), 2, null);
    }

    public final void onResume() {
        logDetailData("onResume called " + this.frames.size());
        this.jankStats.zDWsfFRp(true);
    }
}
