package net.one97.paytm.nativesdk.network;

import android.os.Handler;
import android.os.Looper;
import com.android.volley.VolleyError;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.nativesdk.network.response.PollResponse;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0007*\u0001&\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R&\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lnet/one97/paytm/nativesdk/network/NativeSDKPollingHelper;", "", "Ljava/util/Queue;", "", "frequencyQueue", "Lkotlin/Function1;", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Callback;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "makeNetworkRequest", "<init>", "(Ljava/util/Queue;Lkotlin/jvm/functions/Function1;)V", "poll", "()V", "Lkotlinx/coroutines/flow/CWlPQz9u;", "Lnet/one97/paytm/nativesdk/network/response/PollResponse;", "startPolling", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "stopPolling", "Ljava/util/Queue;", "Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "pollResponse", "Lkotlinx/coroutines/flow/ItX6BnZf;", "", "pollingStopped", "Z", "Ljava/lang/Runnable;", "pollRunnable$delegate", "Lkotlin/Lazy;", "getPollRunnable", "()Ljava/lang/Runnable;", "pollRunnable", "Landroid/os/Handler;", "pollHandler$delegate", "getPollHandler", "()Landroid/os/Handler;", "pollHandler", "net/one97/paytm/nativesdk/network/NativeSDKPollingHelper$callback$2$1", "callback$delegate", "getCallback", "()Lnet/one97/paytm/nativesdk/network/NativeSDKPollingHelper$callback$2$1;", "callback", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeSDKPollingHelper {

    /* JADX INFO: renamed from: callback$delegate, reason: from kotlin metadata */
    private final Lazy callback;
    private final Queue<Long> frequencyQueue;
    private final Function1<NativeSDKRepository.Callback<IJRPaytmDataModel>, Unit> makeNetworkRequest;

    /* JADX INFO: renamed from: pollHandler$delegate, reason: from kotlin metadata */
    private final Lazy pollHandler;
    private final ItX6BnZf pollResponse;

    /* JADX INFO: renamed from: pollRunnable$delegate, reason: from kotlin metadata */
    private final Lazy pollRunnable;
    private boolean pollingStopped;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/network/NativeSDKPollingHelper$Companion;", "", "<init>", "()V", "toFrequencyQueue", "Ljava/util/Queue;", "", "frequencies", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Queue<Long> toFrequencyQueue(String frequencies) {
            Intrinsics.checkNotNullParameter(frequencies, "frequencies");
            try {
                List listSplit$default = StringsKt.split$default((CharSequence) frequencies, new String[]{","}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Long.valueOf(Long.parseLong((String) it2.next())));
                }
                return new LinkedList(arrayList);
            } catch (Exception unused) {
                return new LinkedList();
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NativeSDKPollingHelper(Queue<Long> frequencyQueue, Function1<? super NativeSDKRepository.Callback<IJRPaytmDataModel>, Unit> makeNetworkRequest) {
        Intrinsics.checkNotNullParameter(frequencyQueue, "frequencyQueue");
        Intrinsics.checkNotNullParameter(makeNetworkRequest, "makeNetworkRequest");
        this.frequencyQueue = frequencyQueue;
        this.makeNetworkRequest = makeNetworkRequest;
        this.pollResponse = FsJiNjAN.eszJ2B0a(PollResponse.PollingStarted.INSTANCE);
        this.pollRunnable = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.nativesdk.network.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NativeSDKPollingHelper.pollRunnable_delegate$lambda$1(this.njNibPNp);
            }
        });
        this.pollHandler = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.nativesdk.network.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NativeSDKPollingHelper.pollHandler_delegate$lambda$2();
            }
        });
        this.callback = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.nativesdk.network.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NativeSDKPollingHelper.callback_delegate$lambda$3(this.njNibPNp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [net.one97.paytm.nativesdk.network.NativeSDKPollingHelper$callback$2$1] */
    public static final NativeSDKPollingHelper$callback$2$1 callback_delegate$lambda$3(final NativeSDKPollingHelper nativeSDKPollingHelper) {
        return new NativeSDKRepository.Callback<IJRPaytmDataModel>() { // from class: net.one97.paytm.nativesdk.network.NativeSDKPollingHelper$callback$2$1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (this.this$0.pollingStopped) {
                    return;
                }
                this.this$0.pollResponse.setValue(new PollResponse.Error(error, errorInfo));
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(IJRPaytmDataModel response) {
                if (this.this$0.pollingStopped) {
                    return;
                }
                this.this$0.pollResponse.setValue(new PollResponse.Success(response));
            }
        };
    }

    private final NativeSDKPollingHelper$callback$2$1 getCallback() {
        return (NativeSDKPollingHelper$callback$2$1) this.callback.getValue();
    }

    private final Handler getPollHandler() {
        return (Handler) this.pollHandler.getValue();
    }

    private final Runnable getPollRunnable() {
        return (Runnable) this.pollRunnable.getValue();
    }

    private final void poll() {
        if (this.frequencyQueue.isEmpty()) {
            stopPolling();
            return;
        }
        Long lPoll = this.frequencyQueue.poll();
        if (lPoll != null) {
            long jLongValue = lPoll.longValue();
            if (this.pollingStopped) {
                return;
            }
            getPollHandler().postDelayed(getPollRunnable(), jLongValue * ((long) 1000));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler pollHandler_delegate$lambda$2() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Runnable pollRunnable_delegate$lambda$1(final NativeSDKPollingHelper nativeSDKPollingHelper) {
        return new Runnable() { // from class: net.one97.paytm.nativesdk.network.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                NativeSDKPollingHelper.pollRunnable_delegate$lambda$1$lambda$0(this.njNibPNp);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pollRunnable_delegate$lambda$1$lambda$0(NativeSDKPollingHelper nativeSDKPollingHelper) {
        nativeSDKPollingHelper.makeNetworkRequest.invoke(nativeSDKPollingHelper.getCallback());
        nativeSDKPollingHelper.poll();
    }

    public final CWlPQz9u startPolling() {
        if (this.pollingStopped) {
            this.pollResponse.setValue(PollResponse.PollingStarted.INSTANCE);
        }
        this.pollingStopped = false;
        poll();
        return this.pollResponse;
    }

    public final void stopPolling() {
        getPollHandler().removeCallbacksAndMessages(null);
        if (!this.pollingStopped) {
            this.pollResponse.setValue(PollResponse.PollingFinished.INSTANCE);
        }
        this.pollingStopped = true;
    }
}
