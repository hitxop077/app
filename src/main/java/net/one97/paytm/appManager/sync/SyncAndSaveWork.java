package net.one97.paytm.appManager.sync;

import Ac.HicDZW;
import Sb.Data;
import Sb.MetaInfo;
import Sb.ResponseData;
import Vb.LNd998w;
import Yb.ItemTable;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.taskpilot.Task;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.H8UuVVi;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.RkdvoZ;
import net.one97.paytm.appManager.storage.db.AppManagerDb;
import net.one97.paytm.appManager.utility.AppManagerHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0007*\u00015\u0018\u0000 92\u00020\u0001:\u0001:B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R$\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010.\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u000b0/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006;"}, d2 = {"Lnet/one97/paytm/appManager/sync/SyncAndSaveWork;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onTimeout", "()V", "egsKh", "eszJ2B0a", "Landroid/content/Context;", "aXYSYCVY", "Landroidx/work/XR9Xco$MY3jR;", "getResult", "()Landroidx/work/XR9Xco$MY3jR;", "z3luKc", "(Landroidx/work/XR9Xco$MY3jR;)V", "result", "", "eLbhX59K", "J", "nyeBEo", "()J", "setCurrentDataVersion", "(J)V", "currentDataVersion", "", "zDWsfFRp", "I", "jdF33N", "()I", "fk0tr", "(I)V", "pageIndex", "ivfTYNl", "Ljava/lang/Long;", "eTQUrp", "()Ljava/lang/Long;", "gA0EO", "(Ljava/lang/Long;)V", "currentAPIDataVersion", "Lkotlinx/coroutines/H8UuVVi;", "osx7Pl0E", "Lkotlinx/coroutines/H8UuVVi;", "wtGiK9b", "()Lkotlinx/coroutines/H8UuVVi;", "deferredLock", "net/one97/paytm/appManager/sync/SyncAndSaveWork$RFQ3AA8", "dUI84", "Lnet/one97/paytm/appManager/sync/SyncAndSaveWork$RFQ3AA8;", "responseHandler", "oZ7qYn", "MY3jR", "appmanager_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SyncAndSaveWork extends Task {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public XR9Xco.MY3jR result;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public RFQ3AA8 responseHandler;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public long currentDataVersion;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final Context appContext;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public volatile Long currentAPIDataVersion;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final H8UuVVi deferredLock;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public volatile int pageIndex;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SyncAndSaveWork.this.doTask(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final QChIE25g njNibPNp = new AAnYcst(QChIE25g.mK94T, this);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends AbstractCoroutineContextElement implements QChIE25g {
            public final /* synthetic */ RFQ3AA8 njNibPNp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(QChIE25g.MY3jR mY3jR, RFQ3AA8 rfq3aa8) {
                super(mY3jR);
                this.njNibPNp = rfq3aa8;
            }

            @Override // kotlinx.coroutines.QChIE25g
            public void handleException(CoroutineContext coroutineContext, Throwable th2) {
                th2.getMessage();
                this.njNibPNp.aXYSYCVY(th2);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Data $data;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SyncAndSaveWork this$0;
            final /* synthetic */ RFQ3AA8 this$1;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Data data, SyncAndSaveWork syncAndSaveWork, RFQ3AA8 rfq3aa8, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$data = data;
                this.this$0 = syncAndSaveWork;
                this.this$1 = rfq3aa8;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$data, this.this$0, this.this$1, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MetaInfo metaData = this.$data.getMetaData();
                if (metaData != null) {
                    SyncAndSaveWork syncAndSaveWork = this.this$0;
                    RFQ3AA8 rfq3aa8 = this.this$1;
                    Data data = this.$data;
                    long version = metaData.getVersion();
                    syncAndSaveWork.getPageIndex();
                    syncAndSaveWork.getCurrentAPIDataVersion();
                    if (syncAndSaveWork.getPageIndex() == 1) {
                        syncAndSaveWork.gA0EO(Boxing.boxLong(version));
                    }
                    Long currentAPIDataVersion = syncAndSaveWork.getCurrentAPIDataVersion();
                    if (currentAPIDataVersion != null && currentAPIDataVersion.longValue() == version) {
                        syncAndSaveWork.getPageIndex();
                        syncAndSaveWork.getCurrentAPIDataVersion();
                        ItemTable[] list = data.getList();
                        if (list != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(list.length), 16));
                            for (ItemTable itemTable : list) {
                                Pair pair = TuplesKt.to(itemTable.getKeyValue(), itemTable.getValue());
                                linkedHashMap.put(pair.getFirst(), pair.getSecond());
                            }
                            Xb.MY3jR.eLbhX59K.eszJ2B0a().qLLw0g(linkedHashMap);
                        }
                        if (metaData.getHasNext()) {
                            syncAndSaveWork.getPageIndex();
                            syncAndSaveWork.fk0tr(syncAndSaveWork.getPageIndex() + 1);
                            syncAndSaveWork.egsKh();
                        } else {
                            ItemTable[] itemTableArr = (ItemTable[]) Xb.MY3jR.eLbhX59K.eszJ2B0a().dUI84().toArray(new ItemTable[0]);
                            AppManagerDb.jAM6dcNA(syncAndSaveWork.getApplicationContext()).rJCQt16().eLbhX59K((ItemTable[]) Arrays.copyOf(itemTableArr, itemTableArr.length));
                            Zb.MY3jR mY3jR = Zb.MY3jR.eszJ2B0a;
                            Context applicationContext = syncAndSaveWork.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            mY3jR.oZ7qYn(applicationContext, metaData);
                            syncAndSaveWork.fk0tr(0);
                            DataSyncManager.INSTANCE.setRUN_ATTAMPT_COUNT(0);
                            syncAndSaveWork.z3luKc(XR9Xco.MY3jR.eLbhX59K());
                            syncAndSaveWork.getDeferredLock().uYRSwDm(Unit.INSTANCE);
                        }
                    } else {
                        syncAndSaveWork.getPageIndex();
                        syncAndSaveWork.getCurrentAPIDataVersion();
                        AppManagerHelper.getImplListener().sendPageIndexChangeHawkEye(syncAndSaveWork.getCurrentAPIDataVersion(), version, Boxing.boxLong(syncAndSaveWork.getCurrentDataVersion()), syncAndSaveWork.getPageIndex());
                        RFQ3AA8.eLbhX59K(rfq3aa8, null, 1, null);
                    }
                } else {
                    RFQ3AA8.eLbhX59K(this.this$1, null, 1, null);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8() {
        }

        public static /* synthetic */ void eLbhX59K(RFQ3AA8 rfq3aa8, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                th2 = null;
            }
            rfq3aa8.aXYSYCVY(th2);
        }

        public final void aXYSYCVY(Throwable th2) {
            SyncAndSaveWork.this.getPageIndex();
            SyncAndSaveWork.this.getCurrentDataVersion();
            if (th2 != null) {
                th2.getMessage();
            }
            if (th2 != null) {
                HicDZW.zDWsfFRp(th2);
            }
            Xb.MY3jR.eLbhX59K.eszJ2B0a().eLbhX59K();
            SyncAndSaveWork.this.z3luKc(XR9Xco.MY3jR.eszJ2B0a());
            SyncAndSaveWork.this.getDeferredLock().uYRSwDm(Unit.INSTANCE);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            Objects.toString(networkCustomError);
            aXYSYCVY(networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel response) {
            ResponseData responseData;
            Integer status;
            Intrinsics.checkNotNullParameter(response, "response");
            if (!(response instanceof ResponseData) || (status = (responseData = (ResponseData) response).getStatus()) == null || status.intValue() != 200) {
                eLbhX59K(this, null, 1, null);
                Unit unit = Unit.INSTANCE;
                return;
            }
            Data data = responseData.getData();
            if (data != null) {
                if (Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY().plus(this.njNibPNp), null, new MY3jR(data, SyncAndSaveWork.this, this, null), 2, null) != null) {
                    return;
                }
            }
            eLbhX59K(this, null, 1, null);
            Unit unit2 = Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncAndSaveWork(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        this.appContext = appContext;
        this.pageIndex = 1;
        this.deferredLock = RkdvoZ.aXYSYCVY(null, 1, null);
        this.responseHandler = new RFQ3AA8();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.paytm.taskpilot.Task
    public Object doTask(Continuation continuation) {
        AAnYcst aAnYcst;
        SyncAndSaveWork syncAndSaveWork;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                getInputData().eLbhX59K("isForceRefresh", false);
                boolean zELbhX59K = getInputData().eLbhX59K("isForceRefresh", false);
                if (!zELbhX59K) {
                    DataSyncManager dataSyncManager = DataSyncManager.INSTANCE;
                    if (dataSyncManager.getRUN_ATTAMPT_COUNT() > 2 || Zb.MY3jR.eszJ2B0a.ivfTYNl()) {
                        dataSyncManager.getRUN_ATTAMPT_COUNT();
                        dataSyncManager.setRUN_ATTAMPT_COUNT(0);
                        Zb.MY3jR.eszJ2B0a.dUI84(true);
                        dataSyncManager.setSyncInProgress(false);
                        XR9Xco.MY3jR mY3jREszJ2B0a = XR9Xco.MY3jR.eszJ2B0a();
                        Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
                        return mY3jREszJ2B0a;
                    }
                }
                if (zELbhX59K) {
                    DataSyncManager.INSTANCE.setRUN_ATTAMPT_COUNT(0);
                    Zb.MY3jR.eszJ2B0a.dUI84(false);
                }
                DataSyncManager dataSyncManager2 = DataSyncManager.INSTANCE;
                dataSyncManager2.getRUN_ATTAMPT_COUNT();
                dataSyncManager2.setRUN_ATTAMPT_COUNT(dataSyncManager2.getRUN_ATTAMPT_COUNT() + 1);
                this.currentDataVersion = Zb.MY3jR.eszJ2B0a.zDWsfFRp(this.appContext);
                LNd998w.dUI84.eLbhX59K(true);
                if (this.currentDataVersion < 0) {
                    dataSyncManager2.setSyncInProgress(false);
                    XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
                    Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
                    return mY3jRELbhX59K;
                }
                egsKh();
                H8UuVVi h8UuVVi = this.deferredLock;
                aAnYcst.L$0 = this;
                aAnYcst.label = 1;
                if (h8UuVVi.rjljd6i(aAnYcst) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                syncAndSaveWork = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                syncAndSaveWork = (SyncAndSaveWork) aAnYcst.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Objects.toString(syncAndSaveWork.result);
            LNd998w.dUI84.eLbhX59K(false);
            XR9Xco.MY3jR mY3jREszJ2B0a2 = syncAndSaveWork.result;
            if (mY3jREszJ2B0a2 == null) {
                mY3jREszJ2B0a2 = XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a2, "failure(...)");
            }
            syncAndSaveWork.result = mY3jREszJ2B0a2;
            DataSyncManager.INSTANCE.setSyncInProgress(false);
            XR9Xco.MY3jR mY3jR = syncAndSaveWork.result;
            if (mY3jR != null) {
                return mY3jR;
            }
            XR9Xco.MY3jR mY3jREszJ2B0a3 = XR9Xco.MY3jR.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a3, "failure(...)");
            return mY3jREszJ2B0a3;
        } catch (Throwable th2) {
            HicDZW.zDWsfFRp(th2);
            th2.getMessage();
            DataSyncManager.INSTANCE.setSyncInProgress(false);
            XR9Xco.MY3jR mY3jREszJ2B0a4 = XR9Xco.MY3jR.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a4, "failure(...)");
            return mY3jREszJ2B0a4;
        }
    }

    /* JADX INFO: renamed from: eTQUrp, reason: from getter */
    public final Long getCurrentAPIDataVersion() {
        return this.currentAPIDataVersion;
    }

    public final void egsKh() {
        long jOsx7Pl0E = getInputData().osx7Pl0E("appmanager_page_size", 200L);
        long jOsx7Pl0E2 = getInputData().osx7Pl0E("appmanager_delta", 200L);
        long jOsx7Pl0E3 = getInputData().osx7Pl0E("app_manager_raw_data_version", 0L);
        Wb.AAnYcst aAnYcst = Wb.AAnYcst.eszJ2B0a;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = aAnYcst.eszJ2B0a(applicationContext, this.responseHandler, this.pageIndex, this.currentDataVersion, jOsx7Pl0E, jOsx7Pl0E2, jOsx7Pl0E3, (128 & 128) != 0 ? p015ac.AAnYcst.eszJ2B0a.aXYSYCVY() : null);
        if (cJRCommonNetworkCallEszJ2B0a != null) {
            cJRCommonNetworkCallEszJ2B0a.performNetworkRequest();
        }
    }

    public final void fk0tr(int i10) {
        this.pageIndex = i10;
    }

    public final void gA0EO(Long l10) {
        this.currentAPIDataVersion = l10;
    }

    /* JADX INFO: renamed from: jdF33N, reason: from getter */
    public final int getPageIndex() {
        return this.pageIndex;
    }

    /* JADX INFO: renamed from: nyeBEo, reason: from getter */
    public final long getCurrentDataVersion() {
        return this.currentDataVersion;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
        HicDZW.zDWsfFRp(new RuntimeException("SyncAndSaveWork timed out at page=" + this.pageIndex + ", version=" + this.currentDataVersion));
        Xb.MY3jR.eLbhX59K.eszJ2B0a().eLbhX59K();
        DataSyncManager.INSTANCE.setSyncInProgress(false);
        this.result = XR9Xco.MY3jR.eszJ2B0a();
        this.deferredLock.uYRSwDm(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: wtGiK9b, reason: from getter */
    public final H8UuVVi getDeferredLock() {
        return this.deferredLock;
    }

    public final void z3luKc(XR9Xco.MY3jR mY3jR) {
        this.result = mY3jR;
    }
}
